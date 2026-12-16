/* Standalone profile registry; not yet connected to legacy UI or storage. */
(function(root){
"use strict";
const profiles = {
 chess:{label:"Chess",fields:["points"],result:"explicit"},
 cricket:{label:"Cricket",fields:["runs","wickets","legalBalls"],result:"explicit"},
 football:{label:"Football",fields:["goals"],result:"explicit"},
 badminton:{label:"Badminton",fields:["games"],result:"explicit"},
 tennis:{label:"Tennis",fields:["sets"],result:"explicit"},
 basketball:{label:"Basketball",fields:["points"],result:"explicit"},
 volleyball:{label:"Volleyball",fields:["sets"],result:"explicit"},
 tabletennis:{label:"Table Tennis",fields:["games"],result:"explicit"},
 carrom:{label:"Carrom",fields:["points"],result:"explicit"},
 ludo:{label:"Ludo",fields:["rank"],result:"explicit"},
 custom:{label:"Custom",fields:[],result:"explicit"}
};
function getProfile(id){
 if(!Object.prototype.hasOwnProperty.call(profiles,id)) throw new RangeError("Unknown sport");
 const p=profiles[id];return {id,label:p.label,fields:p.fields.slice(),result:p.result};
}
function listProfiles(){return Object.keys(profiles).map(getProfile);}
function validateScore(id,score){
 const p=getProfile(id);
 if(!score||typeof score!=="object"||id==="custom")return false;
 return p.fields.every(k=>Number.isFinite(score[k])&&score[k]>=0&&(id==="chess"?Number.isSafeInteger(score[k]*2):Number.isSafeInteger(score[k]))) && (id!=="cricket"||score.wickets<=10) && (id!=="ludo"||score.rank>=1);
}
const api={getProfile,listProfiles,validateScore};
if(typeof module==="object"&&module.exports)module.exports=api;else root.ShogunSports=api;
})(typeof globalThis!=="undefined"?globalThis:this);

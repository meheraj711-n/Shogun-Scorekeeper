const {test}=require("node:test");
const assert=require("node:assert/strict");
const {getProfile,listProfiles,validateScore}=require("../app/src/main/assets/sport-profiles.js");
test("registry",()=>{assert.equal(listProfiles().length,11);assert.throws(()=>getProfile("unknown"),RangeError);assert.throws(()=>getProfile("toString"),RangeError);});
test("football",()=>{assert.equal(validateScore("football",{goals:2}),true);assert.equal(validateScore("football",{goals:-1}),false);assert.equal(validateScore("football",{goals:1.5}),false);});
test("cricket",()=>{assert.equal(validateScore("cricket",{runs:120,wickets:5,legalBalls:119}),true);assert.equal(validateScore("cricket",{runs:120,wickets:11,legalBalls:119}),false);});
test("chess half points",()=>{assert.equal(validateScore("chess",{points:0.5}),true);assert.equal(validateScore("chess",{points:0.25}),false);});
test("custom remains unsupported until schema exists",()=>assert.equal(validateScore("custom",{}),false));
test("profile copies",()=>{getProfile("football").fields.push("bad");assert.deepEqual(getProfile("football").fields,["goals"]);});

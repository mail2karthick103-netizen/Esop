package com.jsp.esop.controller;


import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDTO;
import com.jsp.esop.service.GrantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.List;

@RestController
public class GrantController {

    @Autowired
    private GrantService grantService;

@RequestMapping(value = "/uploadGrants")
public @ResponseBody AppResponseDTO uploadGrants(@RequestBody List<GrantDTO> grantDTOList){
    return  grantService.processUploadGrant(grantDTOList);

}
@RequestMapping(value = "/getGrants")
public  AppResponseDTO getGrants(){
    return grantService.processGetAllRecords();

}

@RequestMapping(value = "getGrantsById/{altKey}")
public  @ResponseBody AppResponseDTO getGrantById(@PathVariable("altKey") BigInteger altKay){
    return grantService.processGetGrantById(altKay);
}
@RequestMapping(value = "getGrantByPlanId/{planId}")
public  @ResponseBody AppResponseDTO getGrantByPlanId(@RequestBody@PathVariable("planId") BigInteger planId){
 return  grantService.processGetGrantPlanId(planId);
}
    @RequestMapping(value = "getGrantsById/{planId}/{grantStatus}/{as}")
    public  @ResponseBody AppResponseDTO getGrantByPlanIdAndGsAndAs(@PathVariable("planId")  BigInteger planId,
                                                                    @PathVariable("grantStatus") String grantStatus,
                                                      @PathVariable("as") String allocationStatus)
    {
        return grantService.processGetPlanIdAndGsAndAs(planId, grantStatus, allocationStatus);
    }

    @RequestMapping(value = "getGrantsByAltKey")
    public  @ResponseBody AppResponseDTO UpdateGrantStatusAndGrantDate(@RequestBody List<BigInteger> altKey)
                                                                       {
        return grantService.processupdateValue(altKey);
    }
    @RequestMapping(value = "getGrantsApprovalByAltKey")
    public  @ResponseBody AppResponseDTO UpdateApprovalGrantStatusAndGrantDate(@RequestBody List<BigInteger> altKey)
    {
        return grantService.processUpdateApproval(altKey);
    }

    @RequestMapping(value = "getAllocationStatus" )
    public  @ResponseBody AppResponseDTO getAllocationStatus (@RequestBody List<BigInteger> altKey)
    {
        return grantService.processGetAllocationStatus(altKey);
    }
}

package com.sample


import ir.moke.microfox.api.http.annotation.Path
import ir.moke.orchestra.api.ModuleLogger
import ir.moke.orchestra.api.annotation.Rest

@Rest
@Path("/api/")
class CommissionResources {
    private static final ModuleLogger logger = ModuleLogger.getLogger(CommissionResources)

    @Path("/commission")
    static String sayHello() {
        return "Commission service called"
    }
}

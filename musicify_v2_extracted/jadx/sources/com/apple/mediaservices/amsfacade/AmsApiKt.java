package com.apple.mediaservices.amsfacade;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"sAmsApiInstance", "Lcom/apple/mediaservices/amsfacade/AmsApi;", "getAmsApi", "setAmsApiInstance", "", "instance", "app_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AmsApiKt {
    private static AmsApi sAmsApiInstance;

    public static final AmsApi getAmsApi() {
        AmsApi amsApi;
        synchronized (G.f62970a.b(AmsApi.class)) {
            amsApi = sAmsApiInstance;
            if (amsApi == null) {
                throw new IllegalStateException("AmsApi not initialized. Call AmsApiBuilder.build() first.");
            }
        }
        return amsApi;
    }

    public static final void setAmsApiInstance(AmsApi instance) {
        l.g(instance, "instance");
        synchronized (G.f62970a.b(AmsApi.class)) {
            sAmsApiInstance = instance;
            Unit unit = Unit.f62964a;
        }
    }
}

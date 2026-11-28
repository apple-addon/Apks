package com.apple.mediaservices.amsfacade;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m26487d2 = {"sAmsApiInstance", "Lcom/apple/mediaservices/amsfacade/AmsApi;", "getAmsApi", "setAmsApiInstance", "", "instance", "app_fuseRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AmsApiKt {
    private static AmsApi sAmsApiInstance;

    public static final AmsApi getAmsApi() {
        AmsApi amsApi;
        synchronized (C19965G.f64588a.mo26494b(AmsApi.class)) {
            amsApi = sAmsApiInstance;
            if (amsApi == null) {
                throw new IllegalStateException("AmsApi not initialized. Call AmsApiBuilder.build() first.");
            }
        }
        return amsApi;
    }

    public static final void setAmsApiInstance(AmsApi instance) {
        C19981l.m26525g(instance, "instance");
        synchronized (C19965G.f64588a.mo26494b(AmsApi.class)) {
            sAmsApiInstance = instance;
            Unit unit = Unit.f64582a;
        }
    }
}

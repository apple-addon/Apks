package com.google.android.gms.internal.measurement;

import java.util.List;
import p371Re.CallableC5164K0;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17142d6 extends AbstractC17201m {

    /* JADX INFO: renamed from: c */
    public final CallableC5164K0 f55159c;

    public C17142d6(CallableC5164K0 callableC5164K0) {
        super("internal.appMetadata");
        this.f55159c = callableC5164K0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17201m
    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q mo21220a(C17204m2 c17204m2, List<InterfaceC17229q> list) {
        try {
            return C17100Y2.m21386b(this.f55159c.call());
        } catch (Exception unused) {
            return InterfaceC17229q.f55292v;
        }
    }
}

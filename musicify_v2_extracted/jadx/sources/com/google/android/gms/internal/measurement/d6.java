package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d6 extends AbstractC4643m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Re.K0 f53715c;

    public d6(Re.K0 k10) {
        super("internal.appMetadata");
        this.f53715c = k10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m
    public final InterfaceC4671q a(C4646m2 c4646m2, List<InterfaceC4671q> list) {
        try {
            return Y2.b(this.f53715c.call());
        } catch (Exception unused) {
            return InterfaceC4671q.f53848v;
        }
    }
}

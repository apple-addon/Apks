package com.google.android.gms.internal.cast;

import C3.C0984b;
import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A0 extends R0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ve.l f52863f;

    public A0(C0 c10, Ve.l lVar) {
        this.f52863f = lVar;
        Objects.requireNonNull(c10);
    }

    @Override // com.google.android.gms.internal.cast.R0, com.google.android.gms.internal.cast.N0
    public final void Q0(Status status, K0 k10) {
        Q0 q2 = new Q0(Status.f52822e, k10);
        D0 d10 = new D0();
        d10.f52886a = q2;
        C0984b.m(status, d10, this.f52863f);
    }
}

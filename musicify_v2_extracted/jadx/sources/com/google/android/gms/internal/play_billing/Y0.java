package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W0 f54059a;

    public Y0(W0 w10) {
        this.f54059a = w10;
        w10.f54048a = this;
    }

    public final void a(int i10, Object obj, T1 t9) throws IOException {
        K0 k10 = (K0) obj;
        W0 w10 = this.f54059a;
        w10.q(i10, 2);
        w10.s(k10.c(t9));
        t9.f(k10, this);
    }
}

package com.google.android.gms.internal.cast;

import com.google.android.gms.common.api.Status;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q0 implements p227ke.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Status f52970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K0 f52971b;

    public Q0(Status status, K0 k10) {
        this.f52970a = status;
        this.f52971b = k10;
    }

    @Override // p227ke.k
    public final Status d() {
        return this.f52970a;
    }

    public final String toString() {
        K0 k10 = this.f52971b;
        C5538m.h(k10);
        return "OptInOptionsResultImpl[" + (k10.f52937a == 1) + "]";
    }
}

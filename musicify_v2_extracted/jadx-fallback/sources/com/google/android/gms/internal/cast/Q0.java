package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q0 implements p227ke.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.common.api.Status f52970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.K0 f52971b;

    public Q0(com.google.android.gms.common.api.Status r1, com.google.android.gms.internal.cast.K0 r2) {
            r0 = this;
            r0.<init>()
            r0.f52970a = r1
            r0.f52971b = r2
            return
    }

    @Override // p227ke.k
    public final com.google.android.gms.common.api.Status d() {
            r0 = this;
            com.google.android.gms.common.api.Status r0 = r0.f52970a
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            com.google.android.gms.internal.cast.K0 r2 = r2.f52971b
            p283ne.C5538m.h(r2)
            int r2 = r2.f52937a
            r0 = 1
            if (r2 != r0) goto Lb
            goto Lc
        Lb:
            r0 = 0
        Lc:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r1 = "OptInOptionsResultImpl["
            r2.<init>(r1)
            r2.append(r0)
            java.lang.String r0 = "]"
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }
}

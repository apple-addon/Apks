package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f53944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f53945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f53946c;

    public E(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            r0.<init>()
            r0.f53944a = r1
            r0.f53945b = r2
            r0.f53946c = r3
            return
    }

    public final java.lang.IllegalArgumentException a() {
            r7 = this;
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.Object r1 = r7.f53944a
            java.lang.String r2 = java.lang.String.valueOf(r1)
            java.lang.Object r3 = r7.f53945b
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.Object r7 = r7.f53946c
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r4 = "Multiple entries with same key: "
            java.lang.String r5 = "="
            java.lang.String r6 = " and "
            java.lang.StringBuilder r2 = A6.m.b(r4, r2, r5, r3, r6)
            java.lang.String r7 = F9.k.c(r2, r1, r5, r7)
            r0.<init>(r7)
            return r0
    }
}

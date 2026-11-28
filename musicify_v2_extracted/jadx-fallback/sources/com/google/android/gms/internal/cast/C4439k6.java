package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.k6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4439k6 extends p060ce.AbstractC3213m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.cast.G6 f53183a;

    public C4439k6(com.google.android.gms.internal.cast.G6 r1) {
            r0 = this;
            r0.f53183a = r1
            r0.<init>()
            return
    }

    @Override // p060ce.AbstractC3213m
    public final void onTransferFailed(int r2, int r3) {
            r1 = this;
            com.google.android.gms.internal.cast.l0 r2 = new com.google.android.gms.internal.cast.l0
            r0 = 11
            r2.<init>(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.f53185a = r3
            com.google.android.gms.internal.cast.G6 r1 = r1.f53183a
            com.google.android.gms.internal.cast.F r3 = r1.f52915b
            int r3 = r3.f52899g
            r0 = 2
            if (r3 != r0) goto L18
            r3 = 1
            goto L19
        L18:
            r3 = 0
        L19:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r2.f53186b = r3
            com.google.android.gms.internal.cast.m0 r3 = new com.google.android.gms.internal.cast.m0
            r3.<init>(r2)
            r1.a(r3)
            return
    }

    @Override // p060ce.AbstractC3213m
    public final void onTransferred(int r1, p038be.C3128q r2) {
            r0 = this;
            return
    }

    @Override // p060ce.AbstractC3213m
    public final void onTransferring(int r4) {
            r3 = this;
            com.google.android.gms.internal.cast.l0 r0 = new com.google.android.gms.internal.cast.l0
            r1 = 10
            r0.<init>(r1)
            com.google.android.gms.internal.cast.G6 r3 = r3.f53183a
            com.google.android.gms.internal.cast.F r1 = r3.f52915b
            int r1 = r1.f52899g
            r2 = 2
            if (r1 != r2) goto L12
            r1 = 1
            goto L13
        L12:
            r1 = 0
        L13:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.f53186b = r1
            com.google.android.gms.internal.cast.m0 r1 = new com.google.android.gms.internal.cast.m0
            r1.<init>(r0)
            r3.a(r1)
            com.google.android.gms.internal.cast.b r3 = r3.b()
            com.google.android.gms.internal.cast.x r0 = new com.google.android.gms.internal.cast.x
            r0.<init>(r4)
            com.google.android.gms.internal.cast.C r4 = new com.google.android.gms.internal.cast.C
            r4.<init>(r0)
            long r0 = r3.f53072h
            r4.f52874c = r0
            java.util.List r3 = r3.f53067c
            r3.add(r4)
            return
    }
}

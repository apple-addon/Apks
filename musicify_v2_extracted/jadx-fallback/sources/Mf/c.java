package Mf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements p060ce.InterfaceC3211k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f12486a;

    public c(android.content.Context r4) {
            r3 = this;
            r3.<init>()
            lh.f r0 = new lh.f
            r0.<init>(r4)
            Fd.d r4 = Mf.h.f12493a
            Rf.p r4 = Rf.p.a(r4)
            I.k1 r1 = new I.k1
            r1.<init>(r0)
            Kc.s r2 = new Kc.s
            r2.<init>(r0, r4, r1)
            Rf.p r4 = Rf.p.a(r2)
            Ck.b0 r0 = new Ck.b0
            r0.<init>(r4)
            Rf.p r0 = Rf.p.a(r0)
            L0.u r1 = new L0.u
            r1.<init>(r4, r0)
            Rf.p r4 = Rf.p.a(r1)
            r3.f12486a = r4
            return
    }

    public /* synthetic */ c(java.lang.Object r1) {
            r0 = this;
            r0.f12486a = r1
            r0.<init>()
            return
    }

    public int a() {
            r4 = this;
            java.lang.Object r4 = r4.f12486a
            java.lang.Enum[] r4 = (java.lang.Enum[]) r4
            int r4 = r4.length
            double r0 = (double) r4
            double r0 = java.lang.Math.log(r0)
            r2 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r2 = java.lang.Math.log(r2)
            double r0 = r0 / r2
            int r4 = (int) r0
            int r4 = 31 - r4
            return r4
    }

    @Override // p060ce.InterfaceC3211k
    public void onSessionEnded(p060ce.AbstractC3209i r2, int r3) {
            r1 = this;
            ce.e r2 = (p060ce.C3205e) r2
            com.google.android.gms.internal.cast.l0 r2 = new com.google.android.gms.internal.cast.l0
            r0 = 9
            r2.<init>(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.f53185a = r3
            java.lang.Object r1 = r1.f12486a
            com.google.android.gms.internal.cast.G6 r1 = (com.google.android.gms.internal.cast.G6) r1
            com.google.android.gms.internal.cast.F r3 = r1.f52915b
            int r3 = r3.f52899g
            r0 = 2
            if (r3 != r0) goto L1c
            r3 = 1
            goto L1d
        L1c:
            r3 = 0
        L1d:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r2.f53186b = r3
            com.google.android.gms.internal.cast.m0 r3 = new com.google.android.gms.internal.cast.m0
            r3.<init>(r2)
            r1.a(r3)
            r1.c()
            return
    }

    @Override // p060ce.InterfaceC3211k
    public /* bridge */ /* synthetic */ void onSessionEnding(p060ce.AbstractC3209i r1) {
            r0 = this;
            ce.e r1 = (p060ce.C3205e) r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public void onSessionResumeFailed(p060ce.AbstractC3209i r2, int r3) {
            r1 = this;
            ce.e r2 = (p060ce.C3205e) r2
            com.google.android.gms.internal.cast.l0 r2 = new com.google.android.gms.internal.cast.l0
            r0 = 8
            r2.<init>(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.f53185a = r3
            com.google.android.gms.internal.cast.m0 r3 = new com.google.android.gms.internal.cast.m0
            r3.<init>(r2)
            java.lang.Object r1 = r1.f12486a
            com.google.android.gms.internal.cast.G6 r1 = (com.google.android.gms.internal.cast.G6) r1
            r1.a(r3)
            r1.c()
            return
    }

    @Override // p060ce.InterfaceC3211k
    public /* synthetic */ void onSessionResumed(p060ce.AbstractC3209i r2, boolean r3) {
            r1 = this;
            ce.e r2 = (p060ce.C3205e) r2
            com.google.android.gms.internal.cast.l0 r3 = new com.google.android.gms.internal.cast.l0
            r0 = 4
            r3.<init>(r0)
            com.google.android.gms.internal.cast.m0 r0 = new com.google.android.gms.internal.cast.m0
            r0.<init>(r3)
            java.lang.Object r1 = r1.f12486a
            com.google.android.gms.internal.cast.G6 r1 = (com.google.android.gms.internal.cast.G6) r1
            r1.a(r0)
            com.google.android.gms.internal.cast.b r1 = r1.f52917d
            p283ne.C5538m.h(r1)
            r1.a(r2)
            return
    }

    @Override // p060ce.InterfaceC3211k
    public void onSessionResuming(p060ce.AbstractC3209i r3, java.lang.String r4) {
            r2 = this;
            ce.e r3 = (p060ce.C3205e) r3
            com.google.android.gms.internal.cast.l0 r0 = new com.google.android.gms.internal.cast.l0
            r1 = 7
            r0.<init>(r1)
            com.google.android.gms.internal.cast.m0 r1 = new com.google.android.gms.internal.cast.m0
            r1.<init>(r0)
            java.lang.Object r2 = r2.f12486a
            com.google.android.gms.internal.cast.G6 r2 = (com.google.android.gms.internal.cast.G6) r2
            r2.a(r1)
            com.google.android.gms.internal.cast.b r0 = r2.f52917d
            p283ne.C5538m.h(r0)
            r0.a(r3)
            com.google.android.gms.internal.cast.b r2 = r2.f52917d
            p283ne.C5538m.h(r2)
            java.lang.String r3 = r2.f53075k
            if (r3 != 0) goto L28
            r2.f53075k = r4
            return
        L28:
            boolean r3 = android.text.TextUtils.equals(r4, r3)
            if (r3 != 0) goto L32
            r3 = 4
            r2.b(r3)
        L32:
            return
    }

    @Override // p060ce.InterfaceC3211k
    public void onSessionStartFailed(p060ce.AbstractC3209i r2, int r3) {
            r1 = this;
            ce.e r2 = (p060ce.C3205e) r2
            com.google.android.gms.internal.cast.l0 r2 = new com.google.android.gms.internal.cast.l0
            r0 = 5
            r2.<init>(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.f53185a = r3
            com.google.android.gms.internal.cast.m0 r3 = new com.google.android.gms.internal.cast.m0
            r3.<init>(r2)
            java.lang.Object r1 = r1.f12486a
            com.google.android.gms.internal.cast.G6 r1 = (com.google.android.gms.internal.cast.G6) r1
            r1.a(r3)
            r1.c()
            return
    }

    @Override // p060ce.InterfaceC3211k
    public void onSessionStarted(p060ce.AbstractC3209i r4, java.lang.String r5) {
            r3 = this;
            ce.e r4 = (p060ce.C3205e) r4
            com.google.android.gms.internal.cast.l0 r0 = new com.google.android.gms.internal.cast.l0
            r1 = 4
            r0.<init>(r1)
            com.google.android.gms.internal.cast.m0 r2 = new com.google.android.gms.internal.cast.m0
            r2.<init>(r0)
            java.lang.Object r3 = r3.f12486a
            com.google.android.gms.internal.cast.G6 r3 = (com.google.android.gms.internal.cast.G6) r3
            r3.a(r2)
            com.google.android.gms.internal.cast.b r0 = r3.f52917d
            p283ne.C5538m.h(r0)
            r0.a(r4)
            com.google.android.gms.internal.cast.b r3 = r3.f52917d
            p283ne.C5538m.h(r3)
            java.lang.String r4 = r3.f53075k
            if (r4 != 0) goto L28
            r3.f53075k = r5
            return
        L28:
            boolean r4 = android.text.TextUtils.equals(r5, r4)
            if (r4 != 0) goto L31
            r3.b(r1)
        L31:
            return
    }

    @Override // p060ce.InterfaceC3211k
    public void onSessionStarting(p060ce.AbstractC3209i r4) {
            r3 = this;
            ce.e r4 = (p060ce.C3205e) r4
            com.google.android.gms.internal.cast.l0 r0 = new com.google.android.gms.internal.cast.l0
            r1 = 2
            r0.<init>(r1)
            java.lang.Object r3 = r3.f12486a
            com.google.android.gms.internal.cast.G6 r3 = (com.google.android.gms.internal.cast.G6) r3
            com.google.android.gms.internal.cast.F r2 = r3.f52915b
            int r2 = r2.f52899g
            if (r2 != r1) goto L14
            r1 = 1
            goto L15
        L14:
            r1 = 0
        L15:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.f53186b = r1
            com.google.android.gms.internal.cast.m0 r1 = new com.google.android.gms.internal.cast.m0
            r1.<init>(r0)
            r3.a(r1)
            com.google.android.gms.internal.cast.b r0 = r3.f52917d
            p283ne.C5538m.h(r0)
            r0.a(r4)
            com.google.android.gms.internal.cast.n5 r3 = r3.f52918e
            r4.f37267m = r3
            return
    }

    @Override // p060ce.InterfaceC3211k
    public void onSessionSuspended(p060ce.AbstractC3209i r3, int r4) {
            r2 = this;
            ce.e r3 = (p060ce.C3205e) r3
            com.google.android.gms.internal.cast.l0 r0 = new com.google.android.gms.internal.cast.l0
            r1 = 6
            r0.<init>(r1)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0.f53185a = r4
            com.google.android.gms.internal.cast.m0 r4 = new com.google.android.gms.internal.cast.m0
            r4.<init>(r0)
            java.lang.Object r2 = r2.f12486a
            com.google.android.gms.internal.cast.G6 r2 = (com.google.android.gms.internal.cast.G6) r2
            r2.a(r4)
            com.google.android.gms.internal.cast.b r2 = r2.f52917d
            p283ne.C5538m.h(r2)
            r2.a(r3)
            return
    }
}

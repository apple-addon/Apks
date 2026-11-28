package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f38765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38766d;

    public /* synthetic */ K0(Nj.G r2, com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r3, p308oi.l r4) {
            r1 = this;
            r0 = 0
            r1.f38763a = r0
            r1.<init>()
            r1.f38764b = r2
            r1.f38765c = r4
            r1.f38766d = r3
            return
    }

    public /* synthetic */ K0(Q7.e r1, U5.C2449x r2, com.apple.android.music.collection.mediaapi.fragment.U0 r3, int r4) {
            r0 = this;
            r4 = 1
            r0.f38763a = r4
            r0.<init>()
            r0.f38764b = r1
            r0.f38765c = r2
            r0.f38766d = r3
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            java.lang.Object r0 = r8.f38764b
            java.lang.Object r1 = r8.f38766d
            int r2 = r8.f38763a
            switch(r2) {
                case 0: goto L23;
                default: goto L9;
            }
        L9:
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            r10 = 1
            int r10 = com.apple.android.music.library3.librarypin.o.m(r10)
            oi.l r8 = r8.f38765c
            U5.x r8 = (U5.C2449x) r8
            com.apple.android.music.collection.mediaapi.fragment.U0 r1 = (com.apple.android.music.collection.mediaapi.fragment.U0) r1
            Q7.e r0 = (Q7.e) r0
            com.apple.android.music.library3.C3716v0.e(r0, r8, r1, r9, r10)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L23:
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r3 = r9.intValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r7 = r10.booleanValue()
            java.util.HashMap<java.lang.String, java.lang.String> r9 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.z1 r2 = new com.apple.android.music.collection.mediaapi.fragment.z1
            oi.l r6 = r8.f38765c
            r4 = r1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r4 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r4
            r5 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            r8 = 3
            Nj.G r0 = (Nj.G) r0
            r9 = 0
            Nj.C1699g.c(r0, r9, r9, r2, r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}

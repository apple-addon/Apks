package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f38753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38754d;

    public /* synthetic */ J0(Nj.G r2, com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r3, p308oi.l r4) {
            r1 = this;
            r0 = 0
            r1.f38751a = r0
            r1.<init>()
            r1.f38752b = r2
            r1.f38753c = r4
            r1.f38754d = r3
            return
    }

    public /* synthetic */ J0(p200j8.C5094c r1, p308oi.a r2, p308oi.a r3, int r4) {
            r0 = this;
            r4 = 1
            r0.f38751a = r4
            r0.<init>()
            r0.f38752b = r1
            r0.f38753c = r2
            r0.f38754d = r3
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11) {
            r9 = this;
            java.lang.Object r0 = r9.f38752b
            java.lang.Object r1 = r9.f38754d
            ai.f r2 = r9.f38753c
            int r9 = r9.f38751a
            switch(r9) {
                case 0: goto L23;
                default: goto Lb;
            }
        Lb:
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            java.lang.Integer r11 = (java.lang.Integer) r11
            r11.getClass()
            r9 = 1
            int r9 = com.apple.android.music.library3.librarypin.o.m(r9)
            oi.a r2 = (p308oi.a) r2
            oi.a r1 = (p308oi.a) r1
            j8.c r0 = (p200j8.C5094c) r0
            p221k8.C5202k1.c(r0, r2, r1, r10, r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L23:
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r4 = r10.intValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r8 = r11.booleanValue()
            java.util.HashMap<java.lang.String, java.lang.String> r9 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.A1 r3 = new com.apple.android.music.collection.mediaapi.fragment.A1
            r7 = r2
            oi.l r7 = (p308oi.l) r7
            r5 = r1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r5 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r5
            r6 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            r9 = 3
            Nj.G r0 = (Nj.G) r0
            r10 = 0
            Nj.C1699g.c(r0, r10, r10, r3, r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}

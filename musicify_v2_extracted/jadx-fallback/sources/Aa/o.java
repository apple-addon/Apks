package Aa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f409b;

    public /* synthetic */ o(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f408a = r2
            r0.f409b = r1
            r0.<init>()
            return
    }

    public /* synthetic */ o(p251m0.q r1, int r2) {
            r0 = this;
            r2 = 1
            r0.f408a = r2
            r0.<init>()
            r0.f409b = r1
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r26, java.lang.Object r27) {
            r25 = this;
            r0 = r25
            java.lang.String r1 = "entities"
            r2 = 0
            r3 = 1
            java.lang.Object r4 = r0.f409b
            int r0 = r0.f408a
            switch(r0) {
                case 0: goto Lcb;
                case 1: goto Lb4;
                case 2: goto L88;
                case 3: goto L6f;
                case 4: goto L57;
                default: goto Ld;
            }
        Ld:
            r0 = r26
            z0.n r0 = (p506z0.InterfaceC6988n) r0
            r1 = r27
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r2 = r1 & 3
            r5 = 2
            if (r2 == r5) goto L20
            r2 = r3
            goto L21
        L20:
            r2 = 0
        L21:
            r1 = r1 & r3
            boolean r1 = r0.s(r1, r2)
            if (r1 == 0) goto L4f
            q0.E0 r4 = (p331q0.E0) r4
            java.lang.String r5 = r4.getMessage()
            r20 = 0
            r22 = 0
            r6 = 0
            r7 = 0
            r9 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r23 = 0
            r24 = 131070(0x1fffe, float:1.83668E-40)
            r21 = r0
            p331q0.g1.b(r5, r6, r7, r9, r11, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            goto L54
        L4f:
            r21 = r0
            r21.I()
        L54:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L57:
            r0 = r26
            java.lang.Integer r0 = (java.lang.Integer) r0
            r0.intValue()
            r1 = r27
            java.util.List r1 = (java.util.List) r1
            java.lang.String r3 = "entitiesInShelf"
            kotlin.jvm.internal.l.g(r1, r3)
            oi.q r4 = (p308oi.q) r4
            r4.invoke(r0, r1, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L6f:
            r0 = r26
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r3 = r27
            java.util.List r3 = (java.util.List) r3
            int r5 = com.apple.android.music.concerts.ConcertHubRoomFragment.f42801e
            kotlin.jvm.internal.l.g(r3, r1)
            com.apple.android.music.concerts.ConcertHubRoomFragment r4 = (com.apple.android.music.concerts.ConcertHubRoomFragment) r4
            r4.onLockupLongClicked(r0, r3, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L88:
            r0 = r26
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            r1 = r27
            Nj.G r1 = (Nj.G) r1
            int r2 = com.apple.android.music.common.fragment.TopNavigationEpoxyFragment.f41512e
            java.lang.String r2 = "cause"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r0 = "lifecycleScope"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = Nj.H.g(r1)
            if (r0 == 0) goto Lb1
            com.apple.android.music.common.fragment.TopNavigationEpoxyFragment r4 = (com.apple.android.music.common.fragment.TopNavigationEpoxyFragment) r4
            boolean r0 = r4.canLoadContent()
            if (r0 == 0) goto Lae
            r4.showResponseErrorPage(r3)
            goto Lb1
        Lae:
            r4.showNetworkErrorPage()
        Lb1:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Lb4:
            r0 = r26
            z0.n r0 = (p506z0.InterfaceC6988n) r0
            r1 = r27
            java.lang.Integer r1 = (java.lang.Integer) r1
            r1.getClass()
            int r1 = com.apple.android.music.library3.librarypin.o.m(r3)
            m0.q r4 = (p251m0.q) r4
            p024b0.J.f(r4, r0, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Lcb:
            r0 = r26
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r3 = r27
            java.util.List r3 = (java.util.List) r3
            kotlin.jvm.internal.l.g(r3, r1)
            com.apple.android.music.room2.PathRoomFragment r4 = (com.apple.android.music.room2.PathRoomFragment) r4
            com.apple.android.music.room2.PathRoomFragment.access$onLockupLongClicked(r4, r0, r3, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}

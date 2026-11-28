package p200j8;

/* JADX INFO: renamed from: j8.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5101j implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f60315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f60316c;

    public /* synthetic */ C5101j(S.R0 r2, H0.h r3) {
            r1 = this;
            r0 = 1
            r1.f60314a = r0
            r1.<init>()
            r1.f60315b = r2
            r1.f60316c = r3
            return
    }

    public /* synthetic */ C5101j(com.apple.android.music.concerts.ConcertHubRoomFragment r1, com.apple.android.music.concerts.x r2, int r3) {
            r0 = this;
            r3 = 0
            r0.f60314a = r3
            r0.<init>()
            r0.f60315b = r1
            r0.f60316c = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            java.lang.Object r0 = r4.f60315b
            java.lang.Object r1 = r4.f60316c
            r2 = 1
            int r4 = r4.f60314a
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            switch(r4) {
                case 0: goto L47;
                default: goto Le;
            }
        Le:
            int r4 = r6.intValue()
            r6 = r4 & 3
            r3 = 2
            if (r6 == r3) goto L19
            r6 = r2
            goto L1a
        L19:
            r6 = 0
        L1a:
            r4 = r4 & r2
            boolean r4 = r5.s(r4, r6)
            if (r4 == 0) goto L41
            z0.E1 r4 = p331q0.i1.f69200b
            java.lang.Object r4 = r5.y(r4)
            q0.h1 r4 = (p331q0.h1) r4
            z1.X r4 = r4.f69191k
            W.w0 r6 = new W.w0
            H0.h r1 = (H0.h) r1
            S.R0 r0 = (S.R0) r0
            r6.<init>(r0, r1)
            r0 = 165539859(0x9ddf013, float:5.342958E-33)
            H0.h r6 = H0.i.c(r0, r2, r6, r5)
            r0 = 48
            p331q0.g1.a(r4, r6, r5, r0)
            goto L44
        L41:
            r5.I()
        L44:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L47:
            r6.getClass()
            int r4 = com.apple.android.music.concerts.ConcertHubRoomFragment.f42801e
            int r4 = com.apple.android.music.library3.librarypin.o.m(r2)
            com.apple.android.music.concerts.ConcertHubRoomFragment r0 = (com.apple.android.music.concerts.ConcertHubRoomFragment) r0
            com.apple.android.music.concerts.x r1 = (com.apple.android.music.concerts.x) r1
            r0.t1(r1, r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}

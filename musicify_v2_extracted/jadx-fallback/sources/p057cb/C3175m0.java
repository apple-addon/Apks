package p057cb;

/* JADX INFO: renamed from: cb.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3175m0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f37071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f37072c;

    public /* synthetic */ C3175m0(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f37070a = r2
            r0.f37071b = r3
            r0.f37072c = r4
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            java.lang.Object r0 = r3.f37072c
            java.lang.Object r1 = r3.f37071b
            r2 = 1
            int r3 = r3.f37070a
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            switch(r3) {
                case 0: goto L21;
                default: goto L11;
            }
        L11:
            int r3 = com.apple.android.music.concerts.ConcertHubRoomFragment.f42801e
            int r3 = com.apple.android.music.library3.librarypin.o.m(r2)
            com.apple.android.music.concerts.ConcertHubRoomFragment r1 = (com.apple.android.music.concerts.ConcertHubRoomFragment) r1
            com.apple.android.music.concerts.x r0 = (com.apple.android.music.concerts.x) r0
            r1.t1(r0, r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L21:
            int r3 = com.apple.android.music.library3.librarypin.o.m(r2)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = (java.lang.String) r0
            p057cb.C3177n0.b(r1, r0, r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}

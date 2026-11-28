package J4;

/* JADX INFO: renamed from: J4.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1425l0 implements J4.C1391e1.c, p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f8698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8699b;

    public /* synthetic */ C1425l0(java.lang.Object r1, boolean r2) {
            r0 = this;
            r0.f8699b = r1
            r0.f8698a = r2
            r0.<init>()
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r2, int r3) {
            r1 = this;
            java.lang.Object r0 = r1.f8699b
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            boolean r1 = r1.f8698a
            r2.a0(r0, r3, r1)
            return
    }

    @Override // p522zh.p
    public void subscribe(p522zh.n r2) {
            r1 = this;
            java.lang.Object r0 = r1.f8699b
            com.apple.android.music.player.mediarouter.cast.MusicTokenProvider r0 = (com.apple.android.music.player.mediarouter.cast.MusicTokenProvider) r0
            boolean r1 = r1.f8698a
            Mh.a$a r2 = (Mh.a.C0120a) r2
            com.apple.android.music.player.mediarouter.cast.MusicTokenProvider.a(r0, r1, r2)
            return
    }
}

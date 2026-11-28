package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X2 implements J4.C1373a3.g, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f8342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8343b;

    public /* synthetic */ X2(java.lang.Object r1, long r2) {
            r0 = this;
            r0.f8343b = r1
            r0.f8342a = r2
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r5) {
            r4 = this;
            com.apple.android.medialibrary.results.l r5 = (com.apple.android.medialibrary.results.l) r5
            java.lang.String r0 = "results"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.getItemCount()
            if (r0 <= 0) goto L54
            r0 = 0
            com.apple.android.music.model.CollectionItemView r5 = r5.getItemAtIndex(r0)
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            boolean r5 = r5.isDownloaded()
            if (r5 == 0) goto L54
            java.lang.Object r5 = r4.f8343b
            com.apple.android.music.AppleMusicApplication$d r5 = (com.apple.android.music.AppleMusicApplication.d) r5
            r5.getClass()
            long r0 = r4.f8342a
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L54
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            java.lang.Long[] r4 = new java.lang.Long[]{r4}
            java.util.ArrayList r4 = p042bi.o.v(r4)
            r0 = 4
            zh.m r4 = com.apple.android.music.AppleMusicApplication.d.e(r0, r4)
            I3.J r0 = new I3.J
            r1 = 2
            r0.<init>(r5, r1)
            com.apple.android.music.common.D0 r1 = new com.apple.android.music.common.D0
            r1.<init>()
            com.apple.android.music.common.D0$a r1 = r1.a()
            Hh.f r4 = r4.j(r0, r1)
            com.apple.android.music.AppleMusicApplication r5 = r5.f37896a
            Ah.a r5 = r5.f37889x
            r5.c(r4)
        L54:
            return
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r3) {
            r2 = this;
            java.lang.Object r3 = r2.f8343b
            J4.a3 r3 = (J4.C1373a3) r3
            J4.G2 r3 = r3.f8389f
            J4.n4 r3 = r3.f8095t
            long r0 = r2.f8342a
            r3.seekTo(r0)
            return
    }
}

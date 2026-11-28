package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H2 implements Zf.l<J4.C1452q2.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J4.C1452q2.e f8122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z3.F.a f8124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ J4.G2 f8125d;

    public H2(J4.G2 r1, J4.C1452q2.e r2, boolean r3, z3.F.a r4) {
            r0 = this;
            r0.<init>()
            r0.f8125d = r1
            r0.f8122a = r2
            r0.f8123b = r3
            r0.f8124c = r4
            return
    }

    @Override // Zf.l
    public final void a(java.lang.Throwable r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.lang.UnsupportedOperationException
            if (r0 == 0) goto La
            java.lang.String r0 = "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService."
            C3.C1005x.h(r0, r3)
            goto L1f
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failure calling MediaSession.Callback.onPlaybackResumption(): "
            r0.<init>(r1)
            java.lang.String r1 = r3.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.e(r0, r3)
        L1f:
            J4.G2 r3 = r2.f8125d
            J4.n4 r0 = r3.f8095t
            C3.d0.E(r0)
            boolean r0 = r2.f8123b
            if (r0 == 0) goto L31
            z3.F$a r0 = r2.f8124c
            J4.q2$e r2 = r2.f8122a
            r3.w(r2, r0)
        L31:
            return
    }

    @Override // Zf.l
    public final void onSuccess(J4.C1452q2.f r4) {
            r3 = this;
            J4.q2$f r4 = (J4.C1452q2.f) r4
            z3.F$a r0 = r3.f8124c
            J4.G2 r1 = r3.f8125d
            r1.getClass()
            J4.n4 r2 = r1.f8095t
            J4.k4.f(r2, r4)
            J4.n4 r4 = r1.f8095t
            C3.d0.E(r4)
            boolean r4 = r3.f8123b
            if (r4 == 0) goto L1c
            J4.q2$e r3 = r3.f8122a
            r1.w(r3, r0)
        L1c:
            return
    }
}

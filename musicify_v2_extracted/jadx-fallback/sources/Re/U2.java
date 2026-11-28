package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f17651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f17652c;

    public U2(com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r2, com.google.android.gms.internal.measurement.InterfaceC4665p0 r3) {
            r1 = this;
            r0 = 0
            r1.f17650a = r0
            r1.<init>()
            r1.f17651b = r3
            r1.f17652c = r2
            return
    }

    public /* synthetic */ U2(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f17650a = r2
            r0.f17651b = r1
            r0.f17652c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f17650a
            switch(r0) {
                case 0: goto L58;
                case 1: goto L37;
                default: goto L5;
            }
        L5:
            java.lang.Object r4 = r4.f17652c
            com.apple.android.music.player.fragment.PlayerSongViewFragment r4 = (com.apple.android.music.player.fragment.PlayerSongViewFragment) r4
            com.apple.android.music.player.E0 r0 = r4.f46691c0
            if (r0 == 0) goto L36
            q8.la r1 = r4.f46690b0
            if (r1 == 0) goto L2f
            com.apple.android.music.player.Y0 r2 = r4.f46817b
            int r2 = r2.f46307d
            J4.x r3 = r4.getMediaBrowser()
            if (r3 == 0) goto L20
            boolean r3 = r3.getPlayWhenReady()
            goto L21
        L20:
            r3 = 0
        L21:
            int r2 = com.apple.android.music.player.f1.b(r2, r3)
            com.apple.android.music.player.Y0 r4 = r4.f46817b
            boolean r4 = r4.f46310g
            com.google.android.material.card.MaterialCardView r1 = r1.f72886g0
            r0.P(r1, r2, r4)
            goto L36
        L2f:
            java.lang.String r4 = "songViewBinding"
            kotlin.jvm.internal.l.m(r4)
            r4 = 0
            throw r4
        L36:
            return
        L37:
            java.lang.Object r0 = r4.f17651b
            Ve.F r0 = (Ve.F) r0
            java.lang.Object r4 = r4.f17652c     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L49
            java.util.concurrent.Callable r4 = (java.util.concurrent.Callable) r4     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L49
            java.lang.Object r4 = r4.call()     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L49
            r0.r(r4)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L49
            goto L57
        L47:
            r4 = move-exception
            goto L4b
        L49:
            r4 = move-exception
            goto L54
        L4b:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r4)
            r0.t(r1)
            goto L57
        L54:
            r0.t(r4)
        L57:
            return
        L58:
            java.lang.Object r0 = r4.f17652c
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r0 = (com.google.android.gms.measurement.internal.AppMeasurementDynamiteService) r0
            Re.R0 r1 = r0.f54212f
            Re.o4 r1 = r1.f17602x
            Re.R0.g(r1)
            Re.R0 r0 = r0.f54212f
            java.lang.Boolean r2 = r0.f17590d0
            if (r2 == 0) goto L73
            java.lang.Boolean r0 = r0.f17590d0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L73
            r0 = 1
            goto L74
        L73:
            r0 = 0
        L74:
            java.lang.Object r4 = r4.f17651b
            com.google.android.gms.internal.measurement.p0 r4 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r4
            r1.J(r4, r0)
            return
    }
}

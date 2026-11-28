package R1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16308b;

    public /* synthetic */ a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f16307a = r2
            r0.f16308b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r11 = this;
            r0 = 0
            int r1 = r11.f16307a
            switch(r1) {
                case 0: goto L9e;
                case 1: goto L91;
                case 2: goto L41;
                case 3: goto L37;
                case 4: goto L2f;
                case 5: goto L19;
                case 6: goto L11;
                default: goto L6;
            }
        L6:
            java.lang.Object r11 = r11.f16308b
            com.apple.android.music.replay.ReplayFragment r11 = (com.apple.android.music.replay.ReplayFragment) r11
            r11.e1()
            com.apple.android.music.utils.ExtensionsKt.w(r11)
            return
        L11:
            java.lang.Object r11 = r11.f16308b
            v0.f r11 = (p428v0.f) r11
            p428v0.f.a(r11)
            return
        L19:
            java.lang.Object r11 = r11.f16308b
            r1 = r11
            o6.e r1 = (p296o6.e) r1
            java.lang.String r11 = "this$0"
            kotlin.jvm.internal.l.g(r1, r11)
            monitor-enter(r1)
            java.util.ArrayList<com.airbnb.epoxy.w<?>> r11 = r1.f66864d     // Catch: java.lang.Throwable -> L2b
            java.util.Collections.fill(r11, r0)     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r1)
            return
        L2b:
            r0 = move-exception
            r11 = r0
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2b
            throw r11
        L2f:
            java.lang.Object r11 = r11.f16308b
            com.apple.android.music.model.notifications.CloudPayload r11 = (com.apple.android.music.model.notifications.CloudPayload) r11
            com.apple.android.music.pushnotifications.controllers.PushNotificationsService.e(r11)
            return
        L37:
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            java.lang.Object r11 = r11.f16308b
            com.apple.android.music.player.fragment.PlayerSongViewFragment r11 = (com.apple.android.music.player.fragment.PlayerSongViewFragment) r11
            r11.O1()
            return
        L41:
            java.lang.Object r11 = r11.f16308b
            com.apple.android.music.mli.MLIFragment r11 = (com.apple.android.music.mli.MLIFragment) r11
            r11.e1()
            com.apple.android.music.utils.ExtensionsKt.w(r11)
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.metrics.c.i(r11, r0)
            com.apple.android.music.mli.MLIViewModel r1 = r11.d1()
            java.lang.String r1 = r1.getSessionId()
            if (r1 == 0) goto L90
            androidx.fragment.app.t r2 = r11.getActivity()
            boolean r3 = r2 instanceof com.apple.android.music.mli.MLIViewModel.a
            if (r3 == 0) goto L65
            com.apple.android.music.mli.MLIViewModel$a r2 = (com.apple.android.music.mli.MLIViewModel.a) r2
            goto L66
        L65:
            r2 = r0
        L66:
            if (r2 == 0) goto L90
            com.apple.android.music.mli.MLIViewModel r3 = r11.d1()
            r3.startProgressBanner(r1, r2)
            com.apple.android.music.navigation.deeplink.b r4 = new com.apple.android.music.navigation.deeplink.b
            com.apple.android.music.common.z r7 = com.apple.android.music.common.EnumC3570z.LIBRARY
            r6 = 0
            r10 = 26
            r5 = 2131361928(0x7f0a0088, float:1.8343622E38)
            r8 = 0
            r9 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            Pj.c r1 = M9.p.f12363f
            r1.e(r4)
            android.content.Context r11 = r11.getContext()
            if (r11 == 0) goto L90
            r1 = 2131361927(0x7f0a0087, float:1.834362E38)
            r2 = 6
            M9.p.d(r11, r1, r0, r2)
        L90:
            return
        L91:
            java.lang.Object r11 = r11.f16308b
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r11 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r11
            com.google.android.material.appbar.AppBarLayout r11 = r11.f43813h0
            if (r11 == 0) goto L9d
            r0 = 1
            r11.f(r0, r0, r0)
        L9d:
            return
        L9e:
            java.lang.Object r11 = r11.f16308b
            R1.b$p r11 = (R1.b.p) r11
            r11.invoke()
            return
    }
}

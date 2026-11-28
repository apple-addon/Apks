package I6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements G6.k, C3.C1004w.a, Dh.e, Xg.f.a, p326pg.d {
    public static float a(float r0, float r1, float r2, float r3) {
            float r0 = r0 - r1
            float r0 = r0 * r2
            float r0 = r0 + r3
            return r0
    }

    public static com.apple.android.music.commerce.fragments.C3368b.c d(java.util.ArrayList r0, com.apple.android.music.commerce.fragments.C3368b.d r1) {
            r0.add(r1)
            com.apple.android.music.commerce.fragments.b$c r0 = new com.apple.android.music.commerce.fragments.b$c
            r0.<init>()
            return r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            com.apple.android.medialibrary.results.SVMediaError r3 = (com.apple.android.medialibrary.results.SVMediaError) r3
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            lh.b r2 = p248lh.b.b()
            java.util.concurrent.ConcurrentHashMap r3 = r2.f64486c
            monitor-enter(r3)
            java.util.concurrent.ConcurrentHashMap r2 = r2.f64486c     // Catch: java.lang.Throwable -> L27
            r2.clear()     // Catch: java.lang.Throwable -> L27
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            r2.clearBlocking()
            ja.c r2 = p202ja.C5107c.f60731a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ja.d r3 = new ja.d
            r0 = 2
            r1 = 0
            r3.<init>(r0, r1)
            Nj.C1699g.d(r2, r3)
            return
        L27:
            r2 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            throw r2
    }

    @Override // G6.k
    public void b(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1) {
            r0 = this;
            int r0 = I6.Q.l
            return
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r1) {
            r0 = this;
            pg.p<java.util.concurrent.ScheduledExecutorService> r0 = com.google.firebase.concurrent.ExecutorsRegistrar.f55547b
            java.lang.Object r0 = r0.get()
            java.util.concurrent.ScheduledExecutorService r0 = (java.util.concurrent.ScheduledExecutorService) r0
            return r0
    }

    @Override // Xg.f.a
    public java.lang.String e(android.content.Context r2) {
            r1 = this;
            android.content.pm.PackageManager r1 = r2.getPackageManager()
            java.lang.String r0 = "android.hardware.type.television"
            boolean r1 = r1.hasSystemFeature(r0)
            if (r1 == 0) goto Lf
            java.lang.String r1 = "tv"
            return r1
        Lf:
            android.content.pm.PackageManager r1 = r2.getPackageManager()
            java.lang.String r0 = "android.hardware.type.watch"
            boolean r1 = r1.hasSystemFeature(r0)
            if (r1 == 0) goto L1e
            java.lang.String r1 = "watch"
            return r1
        L1e:
            android.content.pm.PackageManager r1 = r2.getPackageManager()
            java.lang.String r0 = "android.hardware.type.automotive"
            boolean r1 = r1.hasSystemFeature(r0)
            if (r1 == 0) goto L2d
            java.lang.String r1 = "auto"
            return r1
        L2d:
            android.content.pm.PackageManager r1 = r2.getPackageManager()
            java.lang.String r2 = "android.hardware.type.embedded"
            boolean r1 = r1.hasSystemFeature(r2)
            if (r1 == 0) goto L3c
            java.lang.String r1 = "embedded"
            return r1
        L3c:
            java.lang.String r1 = ""
            return r1
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}

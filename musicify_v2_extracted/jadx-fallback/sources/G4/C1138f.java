package G4;

/* JADX INFO: renamed from: G4.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1138f implements Z3.r, C3.C1004w.a, Dh.e, Dh.g, com.airbnb.epoxy.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4749a;

    public /* synthetic */ C1138f(int r1) {
            r0 = this;
            r0.f4749a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ C1138f(J3.InterfaceC1328b.a r1, R3.C1869t r2) {
            r0 = this;
            r1 = 1
            r0.f4749a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ C1138f(com.apple.android.music.C4060s r1) {
            r0 = this;
            r1 = 7
            r0.f4749a = r1
            r0.<init>()
            return
    }

    public static tb.c.a b(java.lang.Object r0) {
            p020ai.r.b(r0)
            tb.c$a r0 = new tb.c$a
            r0.<init>()
            return r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r8) {
            r7 = this;
            int r7 = r7.f4749a
            switch(r7) {
                case 2: goto L83;
                case 5: goto L7e;
                default: goto L5;
            }
        L5:
            java.lang.Integer r8 = (java.lang.Integer) r8
            java.lang.Class<s8.k> r7 = p379s8.k.class
            monitor-enter(r7)
            com.apple.android.medialibrary.library.MediaLibrary r8 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Throwable -> L54
            if (r8 == 0) goto L78
            com.apple.android.medialibrary.library.MediaLibrary r8 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Throwable -> L54
            com.apple.android.medialibrary.library.a r8 = (com.apple.android.medialibrary.library.a) r8     // Catch: java.lang.Throwable -> L54
            boolean r8 = r8.isReady()     // Catch: java.lang.Throwable -> L54
            if (r8 != 0) goto L1d
            goto L78
        L1d:
            com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Throwable -> L54
            android.content.Context r8 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Throwable -> L54
            java.lang.String r0 = "1"
            java.io.File r0 = p379s8.k.a(r0)     // Catch: java.lang.Throwable -> L54
            if (r0 == 0) goto L76
            java.io.File[] r1 = r0.listFiles()     // Catch: java.lang.Throwable -> L54
            if (r1 != 0) goto L32
            goto L76
        L32:
            java.io.File[] r0 = r0.listFiles()     // Catch: java.lang.Throwable -> L54
            int r1 = r0.length     // Catch: java.lang.Throwable -> L54
            r2 = 0
            r3 = r2
        L39:
            if (r3 >= r1) goto L5c
            r4 = r0[r3]     // Catch: java.lang.Throwable -> L54
            java.lang.String r5 = r4.getName()     // Catch: java.lang.Throwable -> L54
            java.lang.String r6 = "."
            boolean r6 = r5.contains(r6)     // Catch: java.lang.Throwable -> L54
            if (r6 == 0) goto L56
            java.lang.String r6 = "."
            int r6 = r5.indexOf(r6)     // Catch: java.lang.Throwable -> L54
            java.lang.String r5 = r5.substring(r2, r6)     // Catch: java.lang.Throwable -> L54
            goto L56
        L54:
            r8 = move-exception
            goto L7c
        L56:
            p379s8.k.d(r8, r4, r5)     // Catch: java.lang.Throwable -> L54
            int r3 = r3 + 1
            goto L39
        L5c:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L54
            Mh.k r8 = p522zh.m.g(r8)     // Catch: java.lang.Throwable -> L54
            Oh.f r0 = Wh.a.f25062c     // Catch: java.lang.Throwable -> L54
            Mh.m r8 = r8.i(r0)     // Catch: java.lang.Throwable -> L54
            G4.c r0 = new G4.c     // Catch: java.lang.Throwable -> L54
            r0.<init>()     // Catch: java.lang.Throwable -> L54
            Fh.a$j r1 = Fh.a.f4432e     // Catch: java.lang.Throwable -> L54
            r8.j(r0, r1)     // Catch: java.lang.Throwable -> L54
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L54
            goto L79
        L76:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L54
            goto L79
        L78:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L54
        L79:
            com.apple.android.music.AppleMusicApplication r7 = com.apple.android.music.AppleMusicApplication.f37873Q
            return
        L7c:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L54
            throw r8
        L7e:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            int r7 = com.apple.android.music.library.fragments.Y.f43965Z
            return
        L83:
            com.apple.android.music.figarometrics.events.Event r8 = (com.apple.android.music.figarometrics.events.Event) r8
            Hd.b r7 = N8.j.f13269h
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            v6.e r1 = (p434v6.e) r1
            java.lang.String r0 = r1.f77409b
            return r0
    }

    @Override // Z3.r
    public Z3.InterfaceC2806n[] createExtractors() {
            r2 = this;
            G4.g r2 = new G4.g
            r2.<init>()
            r0 = 1
            Z3.n[] r0 = new Z3.InterfaceC2806n[r0]
            r1 = 0
            r0[r1] = r2
            return r0
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.p r1 = (com.apple.android.music.C3843p) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.m(r1, r2)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}

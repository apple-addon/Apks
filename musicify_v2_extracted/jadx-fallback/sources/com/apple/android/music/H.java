package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H implements p522zh.k<com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.AppleMusicApplication f38008a;

    public H(com.apple.android.music.AppleMusicApplication r1) {
            r0 = this;
            r0.<init>()
            r0.f38008a = r1
            return
    }

    @Override // p522zh.k
    public final void a(Ah.b r1) {
            r0 = this;
            java.lang.String r0 = "d"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            return
    }

    @Override // p522zh.k
    public final void b() {
            r0 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            return
    }

    @Override // p522zh.k
    public final void c(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r9) {
            r8 = this;
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r9 = (com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent) r9
            java.lang.String r0 = "updateLibraryEvent"
            kotlin.jvm.internal.l.g(r9, r0)
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            r9.toString()
            com.apple.android.music.AppleMusicApplication r8 = r8.f38008a
            r8.getClass()
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L3c
            r1 = r0
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            boolean r1 = r1.isReady()
            if (r1 == 0) goto L3c
            ja.J r1 = p202ja.J.f60481a
            r1.getClass()
            ja.E0 r1 = p202ja.J.g()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r3 = p202ja.J.f60490j
            java.lang.Object r1 = r1.d(r3, r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L3c
            com.apple.android.music.download.controller.a.s()
        L3c:
            r9.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "onUpdateLibraryEvent: "
            r1.<init>(r2)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "AppleMusicApplication"
            r3 = 0
            R6.b.f(r2, r1, r3)
            boolean r9 = r9.a()
            if (r9 == 0) goto L158
            if (r0 == 0) goto L158
            r9 = r0
            com.apple.android.medialibrary.library.a r9 = (com.apple.android.medialibrary.library.a) r9
            boolean r1 = r9.isReady()
            if (r1 == 0) goto L158
            r1 = 1
            p202ja.Y.x(r1)
            boolean r1 = r9.r()
            E6.a r2 = r9.f37775d
            E5.b r4 = r9.f37776e
            if (r1 == 0) goto Lb1
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r1 = r9.f37778g
            F6.j r5 = new F6.j
            java.lang.Object r6 = r4.f3194a
            java.util.concurrent.atomic.AtomicInteger r6 = (java.util.concurrent.atomic.AtomicInteger) r6
            int r6 = r6.getAndIncrement()
            java.lang.String r7 = "j"
            r5.<init>(r6, r7, r9)
            r5.f3932f = r1
            java.util.concurrent.ExecutorService r1 = F6.n.f3939e
            Oh.o r6 = Wh.a.f25060a
            Oh.d r6 = new Oh.d
            r6.<init>(r1)
            Mh.o r1 = r5.l(r6)
            G6.i r6 = new G6.i
            r6.<init>(r5, r2)
            Mh.f r7 = new Mh.f
            r7.<init>(r1, r6)
            G6.h r1 = new G6.h
            r1.<init>(r5, r2)
            Mh.d r6 = new Mh.d
            r6.<init>(r7, r1)
            G6.j r1 = new G6.j
            r1.<init>(r5, r2)
            Mh.g r5 = new Mh.g
            r5.<init>(r6, r1)
            goto Lca
        Lb1:
            A6.b r1 = new A6.b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "getAddToPlaylistBehavior error, state = "
            r5.<init>(r6)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r6 = r9.f37779h
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r1.<init>(r5)
            Mh.h r5 = p522zh.m.e(r1)
        Lca:
            J3.w r1 = new J3.w
            r6 = 2
            r1.<init>(r6)
            Dh.e r6 = F9.o.e()
            Hh.f r1 = r5.j(r1, r6)
            Ah.a r5 = r8.f37889x
            r5.c(r1)
            boolean r1 = r9.r()
            if (r1 == 0) goto L12f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r1 = r9.f37778g
            int r6 = F6.i.f3930g
            java.lang.String r6 = "library"
            kotlin.jvm.internal.l.g(r1, r6)
            java.lang.String r6 = "operationManager"
            kotlin.jvm.internal.l.g(r2, r6)
            java.lang.String r6 = "idGenerator"
            kotlin.jvm.internal.l.g(r4, r6)
            F6.i r6 = new F6.i
            java.lang.Object r4 = r4.f3194a
            java.util.concurrent.atomic.AtomicInteger r4 = (java.util.concurrent.atomic.AtomicInteger) r4
            int r4 = r4.getAndIncrement()
            r6.<init>(r1, r9, r4)
            java.util.concurrent.ExecutorService r9 = F6.n.f3939e
            Oh.o r1 = Wh.a.f25060a
            Oh.d r1 = new Oh.d
            r1.<init>(r9)
            Mh.o r9 = r6.l(r1)
            G6.i r1 = new G6.i
            r1.<init>(r6, r2)
            Mh.f r4 = new Mh.f
            r4.<init>(r9, r1)
            G6.h r9 = new G6.h
            r9.<init>(r6, r2)
            Mh.d r1 = new Mh.d
            r1.<init>(r4, r9)
            G6.j r9 = new G6.j
            r9.<init>(r6, r2)
            Mh.g r2 = new Mh.g
            r2.<init>(r1, r9)
            goto L148
        L12f:
            A6.b r1 = new A6.b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "getAddToFavoritesBehavior error, state = "
            r2.<init>(r4)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r9 = r9.f37779h
            r2.append(r9)
            java.lang.String r9 = r2.toString()
            r1.<init>(r9)
            Mh.h r2 = p522zh.m.e(r1)
        L148:
            B3.b r9 = new B3.b
            r9.<init>()
            Dh.e r1 = F9.o.e()
            Hh.f r9 = r2.j(r9, r1)
            r5.c(r9)
        L158:
            boolean r9 = r8.f37879a
            if (r9 == 0) goto L19f
            if (r0 == 0) goto L19f
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r9 = r0.isReady()
            if (r9 == 0) goto L19f
            boolean r9 = A.b.g()
            if (r9 == 0) goto L19f
            r8.f37879a = r3
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            Mh.k r8 = p522zh.m.g(r8)
            Oh.f r9 = Wh.a.f25062c
            Mh.m r8 = r8.i(r9)
            J3.C r0 = new J3.C
            r0.<init>()
            Fh.a$j r1 = Fh.a.f4432e
            r8.j(r0, r1)
            com.apple.android.music.s r8 = new com.apple.android.music.s
            r8.<init>()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            Mh.k r0 = p522zh.m.g(r0)
            Mh.m r9 = r0.i(r9)
            G4.f r0 = new G4.f
            r0.<init>(r8)
            r9.j(r0, r1)
        L19f:
            return
    }

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            return
    }
}

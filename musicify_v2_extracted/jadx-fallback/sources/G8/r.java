package G8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements Dh.e, C3.C1004w.a, J4.C1373a3.g, C3.InterfaceC0997o, p152h.b, Pg.a.InterfaceC0161a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5118b;

    public /* synthetic */ r(J3.InterfaceC1328b.a r1, I3.C1284e r2) {
            r0 = this;
            r1 = 2
            r0.f5117a = r1
            r0.<init>()
            r0.f5118b = r2
            return
    }

    public /* synthetic */ r(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5117a = r2
            r0.f5118b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r6) {
            r5 = this;
            int r0 = r5.f5117a
            switch(r0) {
                case 0: goto L19;
                case 5: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Object r5 = r5.f5118b
            com.apple.android.music.library.LibraryBaseViewModel r5 = (com.apple.android.music.library.LibraryBaseViewModel) r5
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            com.apple.android.music.library.LibraryBaseViewModel.j(r5, r6)
            return
        Lf:
            J4.n4 r6 = (J4.n4) r6
            java.lang.Object r5 = r5.f5118b
            z3.E r5 = (p509z3.E) r5
            r6.b(r5)
            return
        L19:
            com.apple.android.medialibrary.results.l r6 = (com.apple.android.medialibrary.results.l) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.Object r5 = r5.f5118b
            G8.x r5 = (G8.x) r5
            android.database.sqlite.SQLiteDatabase r0 = r5.getWritableDatabase()
            boolean r0 = r0.isOpen()
            if (r0 == 0) goto L7b
            r6.getItemCount()
            boolean r0 = r6 instanceof com.apple.android.medialibrary.results.d
            if (r0 == 0) goto L75
            com.apple.android.medialibrary.results.d r6 = (com.apple.android.medialibrary.results.d) r6
            com.apple.android.music.model.CollectionItemView r0 = r6.f37818f
            boolean r1 = r0 instanceof com.apple.android.music.model.ArtistCollectionItem
            if (r1 == 0) goto L63
            com.apple.android.medialibrary.results.l r1 = r6.f37819g
            int r2 = r1.getItemCount()
            r3 = 0
        L44:
            if (r3 >= r2) goto L54
            com.apple.android.music.model.CollectionItemView r4 = r1.getItemAtIndex(r3)
            if (r4 == 0) goto L51
            com.apple.android.music.model.BasePlaybackItem r4 = (com.apple.android.music.model.BasePlaybackItem) r4
            r5.w(r4)
        L51:
            int r3 = r3 + 1
            goto L44
        L54:
            com.apple.android.music.model.ArtistCollectionItem r0 = (com.apple.android.music.model.ArtistCollectionItem) r0
            r0.getPersistentId()
            r0.getTitle()
            r0.getItemCount()
            r6.release()
            goto L80
        L63:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "removeDownloadableArtist ERROR invalid collection EntityType "
            r6.<init>(r1)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.k(r6)
            goto L80
        L75:
            java.lang.String r6 = "removeDownloadableArtist ERROR invalid collection results type"
            r5.k(r6)
            goto L80
        L7b:
            java.lang.String r6 = "removeDownloadableArtist ERROR writeDatabase is not open"
            r5.k(r6)
        L80:
            return
    }

    @Override // p152h.b
    public void c(java.lang.Object r2) {
            r1 = this;
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            java.lang.String r0 = "granted"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.f5118b
            com.apple.android.music.social.fragments.SocialPrivacyConsentFragment r1 = (com.apple.android.music.social.fragments.SocialPrivacyConsentFragment) r1
            com.apple.android.music.social.viewmodel.SocialProfilePrivacyConfirmationViewModel r1 = r1.g1()
            r0 = 1
            boolean r2 = r2.booleanValue()
            r1.updateUserPrivacyPreference(r0, r2)
            return
    }

    @Override // Pg.a.InterfaceC0161a
    public void d(Pg.b r5) {
            r4 = this;
            java.lang.Object r4 = r4.f5118b
            rg.a r4 = (p366rg.a) r4
            r4.getClass()
            java.lang.String r0 = "FirebaseCrashlytics"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            java.lang.Object r5 = r5.get()
            mg.a r5 = (p267mg.a) r5
            B5.c r0 = new B5.c
            r2 = 5
            r0.<init>(r5, r2)
            B1.e r2 = new B1.e
            r2.<init>()
            java.lang.String r3 = "clx"
            G4.L r3 = r5.b(r3, r2)
            if (r3 != 0) goto L31
            java.lang.String r3 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r3, r1)
            java.lang.String r3 = "crash"
            G4.L r3 = r5.b(r3, r2)
        L31:
            if (r3 == 0) goto L69
            java.lang.String r5 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r5, r1)
            tg.d r5 = new tg.d
            r5.<init>()
            tg.c r1 = new tg.c
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            r1.<init>(r0)
            monitor-enter(r4)
            java.util.ArrayList r0 = r4.f75137c     // Catch: java.lang.Throwable -> L5b
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L5b
        L4b:
            boolean r3 = r0.hasNext()     // Catch: java.lang.Throwable -> L5b
            if (r3 == 0) goto L5d
            java.lang.Object r3 = r0.next()     // Catch: java.lang.Throwable -> L5b
            ug.a r3 = (ug.a) r3     // Catch: java.lang.Throwable -> L5b
            r5.a(r3)     // Catch: java.lang.Throwable -> L5b
            goto L4b
        L5b:
            r5 = move-exception
            goto L67
        L5d:
            r2.f783b = r5     // Catch: java.lang.Throwable -> L5b
            r2.f782a = r1     // Catch: java.lang.Throwable -> L5b
            r4.f75136b = r5     // Catch: java.lang.Throwable -> L5b
            r4.f75135a = r1     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L5b
            return
        L67:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L5b
            throw r5
        L69:
            return
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r1) {
            r0 = this;
            java.lang.Object r0 = r0.f5118b
            J4.a3 r0 = (J4.C1373a3) r0
            J4.G2 r0 = r0.f8389f
            J4.n4 r1 = r0.f8095t
            boolean r0 = r0.f8091p
            boolean r0 = C3.d0.X(r1, r0)
            if (r0 == 0) goto L14
            C3.d0.E(r1)
            return
        L14:
            if (r1 == 0) goto L20
            r0 = 1
            boolean r0 = r1.h(r0)
            if (r0 == 0) goto L20
            r1.pause()
        L20:
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f5117a
            switch(r0) {
                case 1: goto L1b;
                case 2: goto L11;
                default: goto L5;
            }
        L5:
            z3.F$c r2 = (z3.F.c) r2
            java.lang.Object r1 = r1.f5118b
            J4.m4 r1 = (J4.m4) r1
            z3.Q r1 = r1.f8795F
            r2.onTracksChanged(r1)
            return
        L11:
            J3.b r2 = (J3.InterfaceC1328b) r2
            java.lang.Object r1 = r1.f5118b
            I3.e r1 = (I3.C1284e) r1
            r2.a(r1)
            return
        L1b:
            z3.F$c r2 = (z3.F.c) r2
            java.lang.Object r1 = r1.f5118b
            z3.y r1 = (p509z3.y) r1
            r2.onMediaMetadataChanged(r1)
            return
    }
}

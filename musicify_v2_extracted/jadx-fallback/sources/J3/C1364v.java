package J3;

/* JADX INFO: renamed from: J3.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1364v implements C3.C1004w.a, C3.InterfaceC0997o, Dh.e, Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7974a;

    public /* synthetic */ C1364v(int r1) {
            r0 = this;
            r0.f7974a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ C1364v(J3.InterfaceC1328b.a r1, R3.C1867q r2, R3.C1869t r3, int r4) {
            r0 = this;
            r1 = 0
            r0.f7974a = r1
            r0.<init>()
            return
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r2) {
            r1 = this;
            int r1 = r1.f7974a
            switch(r1) {
                case 1: goto L1e;
                case 2: goto La;
                default: goto L5;
            }
        L5:
            com.apple.android.music.model.social.SocialBadgeResponse r2 = (com.apple.android.music.model.social.SocialBadgeResponse) r2
            boolean r1 = com.apple.android.music.common.activity.TopNavigationActivity.f41292a1
            return
        La:
            com.apple.android.music.model.AccountNotificationsStateResponse r2 = (com.apple.android.music.model.AccountNotificationsStateResponse) r2
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            if (r2 == 0) goto L1d
            ja.t0 r1 = p202ja.C5141t0.f60939a
            ja.E0 r1 = p202ja.C5141t0.a()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r0 = p202ja.C5141t0.f60941c
            r1.h(r0, r2)
        L1d:
            return
        L1e:
            J4.n4 r2 = (J4.n4) r2
            r2.w()
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r10) {
            r9 = this;
            com.apple.android.music.common.O r10 = (com.apple.android.music.common.O) r10
            boolean r9 = r10.f40604h
            if (r9 == 0) goto L7
            goto L6a
        L7:
            r9 = 1
            r10.f40604h = r9
            com.apple.android.music.model.CollectionItemView r0 = r10.f40600d
            com.apple.android.music.model.ArtworkVariantType r1 = r10.f40599c
            java.lang.String r2 = r0.getImageUrl(r1)
            boolean r2 = p338q8.G0.h(r2, r0)
            r3 = 0
            if (r2 == 0) goto L6b
            java.util.concurrent.CountDownLatch r1 = new java.util.concurrent.CountDownLatch
            r1.<init>(r9)
            M6.d r9 = F9.o.j(r0)
            java.util.List r0 = java.util.Collections.singletonList(r9)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            boolean r4 = F9.o.t()
            if (r4 == 0) goto L50
            if (r0 == 0) goto L50
            boolean r4 = r0.isEmpty()
            if (r4 == 0) goto L3a
            goto L50
        L3a:
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.MediaLibrary$c r5 = com.apple.android.medialibrary.library.MediaLibrary.c.Unknown
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            zh.m r3 = r4.w(r0, r5, r3)
            F9.n r4 = new F9.n
            r4.<init>(r0, r2)
            Mh.l r0 = r3.h(r4)
            goto L54
        L50:
            Mh.k r0 = p522zh.m.g(r2)
        L54:
            J4.X0 r2 = new J4.X0
            r3 = 2
            r2.<init>(r10, r3, r1)
            Fh.a$j r3 = Fh.a.f4432e
            r0.j(r2, r3)
            r1.await()     // Catch: java.lang.InterruptedException -> L66
            r9.d()     // Catch: java.lang.InterruptedException -> L66
            return r10
        L66:
            r9 = move-exception
            r9.printStackTrace()
        L6a:
            return r10
        L6b:
            com.apple.android.music.common.K r2 = new com.apple.android.music.common.K
            r2.<init>()
            r0.getId()
            r2.f40494h = r1
            r1 = 4
            boolean r1 = com.apple.android.music.model.Album.isRepresentingMediaType(r0, r1)
            boolean r4 = com.apple.android.music.model.Album.isRepresentingMediaType(r0, r9)
            if (r4 != 0) goto L82
            if (r1 == 0) goto L83
        L82:
            r3 = r9
        L83:
            int r4 = r0.getContentType()
            if (r4 == r9) goto Lc3
            int r4 = r0.getContentType()
            r5 = 36
            if (r4 != r5) goto L92
            goto Lc3
        L92:
            if (r3 == 0) goto Lb6
            boolean r4 = r0 instanceof com.apple.android.music.model.extensions.Delegator
            if (r4 == 0) goto La0
            r4 = r0
            com.apple.android.music.model.extensions.Delegator r4 = (com.apple.android.music.model.extensions.Delegator) r4
            java.lang.Object r4 = r4.getDelegate()
            goto La1
        La0:
            r4 = r0
        La1:
            boolean r5 = r4 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r5 == 0) goto Lad
            com.apple.android.music.model.AlbumCollectionItem r4 = (com.apple.android.music.model.AlbumCollectionItem) r4
            long r4 = r4.getRepresentativeItemPersistentID()
            r2.f40487a = r4
        Lad:
            if (r1 == 0) goto Lb2
            r1 = 30
            goto Lb3
        Lb2:
            r1 = 2
        Lb3:
            r2.f40489c = r1
            goto Ld2
        Lb6:
            long r4 = r0.getPersistentId()
            r2.f40487a = r4
            int r1 = r0.getContentType()
            r2.f40489c = r1
            goto Ld2
        Lc3:
            long r4 = r0.getCollectionPersistentId()
            r2.f40487a = r4
            long r4 = r0.getPersistentId()
            r2.f40488b = r4
            r1 = 3
            r2.f40489c = r1
        Ld2:
            int r1 = r2.f40489c
            java.util.ArrayList r4 = r10.f40601e
            r5 = 27
            if (r1 != r5) goto Le0
            r2.f40491e = r9
            r4.add(r2)
            return r10
        Le0:
            r9 = 33
            if (r1 == r9) goto L120
            r9 = 26
            if (r1 != r9) goto Le9
            goto L120
        Le9:
            java.lang.String r9 = r0.getArtworkToken()
            if (r9 != 0) goto L113
            if (r3 == 0) goto Lfa
            long r5 = r2.f40487a
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 == 0) goto Lfa
            goto L113
        Lfa:
            int r9 = r0.getContentType()
            r1 = 6
            if (r9 != r1) goto L105
            r4.add(r2)
            return r10
        L105:
            r0.getTitle()
            r0.getContentType()
            java.lang.String r9 = "error url"
            com.apple.android.music.model.ArtworkVariantType r1 = r2.f40494h
            r0.setImageUrl(r9, r1)
            return r10
        L113:
            r0.getTitle()
            r0.getContentType()
            r0.getArtworkToken()
            r4.add(r2)
            return r10
        L120:
            r4.add(r2)
            return r10
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}

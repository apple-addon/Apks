package G8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v implements Dh.e, C3.C1004w.a, J4.C1391e1.c, J4.C1373a3.g, androidx.fragment.app.M, Dh.g, p522zh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5125a;

    public /* synthetic */ v(J3.InterfaceC1328b.a r1, R3.C1867q r2, R3.C1869t r3, java.io.IOException r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f5125a = r3
            return
    }

    public /* synthetic */ v(java.lang.Object r1) {
            r0 = this;
            r0.f5125a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r6) {
            r5 = this;
            com.apple.android.medialibrary.results.l r6 = (com.apple.android.medialibrary.results.l) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.Object r5 = r5.f5125a
            G8.x r5 = (G8.x) r5
            android.database.sqlite.SQLiteDatabase r0 = r5.getWritableDatabase()
            boolean r0 = r0.isOpen()
            if (r0 == 0) goto L62
            r6.getItemCount()
            boolean r0 = r6 instanceof com.apple.android.medialibrary.results.d
            if (r0 == 0) goto L5c
            com.apple.android.medialibrary.results.d r6 = (com.apple.android.medialibrary.results.d) r6
            com.apple.android.music.model.CollectionItemView r0 = r6.f37818f
            boolean r1 = r0 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r1 == 0) goto L4a
            com.apple.android.medialibrary.results.l r1 = r6.f37819g
            int r2 = r1.getItemCount()
            r3 = 0
        L2b:
            if (r3 >= r2) goto L3b
            com.apple.android.music.model.CollectionItemView r4 = r1.getItemAtIndex(r3)
            if (r4 == 0) goto L38
            com.apple.android.music.model.BasePlaybackItem r4 = (com.apple.android.music.model.BasePlaybackItem) r4
            r5.w(r4)
        L38:
            int r3 = r3 + 1
            goto L2b
        L3b:
            com.apple.android.music.model.AlbumCollectionItem r0 = (com.apple.android.music.model.AlbumCollectionItem) r0
            r0.getPersistentId()
            r0.getTitle()
            r0.getItemCount()
            r6.release()
            return
        L4a:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "removeDownloadableAlbum ERROR invalid collection EntityType "
            r6.<init>(r1)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.k(r6)
            return
        L5c:
            java.lang.String r6 = "removeDownloadableAlbum ERROR invalid collection results type"
            r5.k(r6)
            return
        L62:
            java.lang.String r6 = "removeDownloadableAlbum ERROR writeDatabase is not open"
            r5.k(r6)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.Object r0 = r0.f5125a
            com.apple.android.music.common.N r0 = (com.apple.android.music.common.N) r0
            r0.getClass()
            int r0 = p522zh.c.f87519a
            Ih.f r0 = Ih.f.f7702b
            return r0
    }

    @Override // androidx.fragment.app.M
    public void b(java.lang.String r3, android.os.Bundle r4) {
            r2 = this;
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r0 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = "endCollab"
            r4.getBoolean(r3)
            boolean r0 = r4.containsKey(r3)
            java.lang.Object r2 = r2.f5125a
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r2
            if (r0 == 0) goto L2d
            boolean r3 = r4.getBoolean(r3)
            if (r3 == 0) goto L2d
            java.lang.String r3 = "collab_new_PID"
            long r3 = r4.getLong(r3)
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L72
            r0 = 0
            r2.K1(r3, r0)
            return
        L2d:
            java.lang.String r3 = "leaveCollab"
            boolean r0 = r4.containsKey(r3)
            if (r0 == 0) goto L61
            boolean r3 = r4.getBoolean(r3)
            if (r3 == 0) goto L61
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r3 = r2.B1()
            com.apple.android.music.mediaapi.models.Playlist r3 = r3.getData()
            if (r3 == 0) goto L48
            r3.getPersistentId()
        L48:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r3 = r2.B1()
            com.apple.android.music.mediaapi.models.Playlist r3 = r3.getData()
            if (r3 == 0) goto L72
            java.lang.Long r3 = r3.getPersistentId()
            if (r3 == 0) goto L72
            long r3 = r3.longValue()
            r0 = 1
            r2.K1(r3, r0)
            return
        L61:
            java.lang.String r3 = "refresh_pl_metadata"
            boolean r0 = r4.containsKey(r3)
            if (r0 == 0) goto L72
            boolean r3 = r4.getBoolean(r3)
            if (r3 == 0) goto L72
            r2.L1()
        L72:
            return
    }

    @Override // p522zh.e
    public void d(Ih.e.b r2) {
            r1 = this;
            java.lang.Object r1 = r1.f5125a
            s8.a r1 = (p379s8.a) r1
            java.lang.String r0 = r1.f75458d
            r1.f75457c = r2
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f5125a
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            r1.F1(r0, r2)
            return
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r1) {
            r0 = this;
            java.lang.Object r0 = r0.f5125a
            J4.a3 r0 = (J4.C1373a3) r0
            J4.G2 r0 = r0.f8389f
            J4.n4 r0 = r0.f8095t
            r0.w()
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            java.lang.Object r0 = r0.f5125a
            R3.t r0 = (R3.C1869t) r0
            r1.d(r0)
            return
    }
}

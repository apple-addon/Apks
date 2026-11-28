package G8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements Dh.e, C3.C1004w.a, Tf.e, Dh.g, ug.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5114b;

    public /* synthetic */ p(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5113a = r2
            r0.f5114b = r1
            r0.<init>()
            return
    }

    @Override // ug.b
    public void a(ug.a r2) {
            r1 = this;
            java.lang.Object r1 = r1.f5114b
            rg.a r1 = (p366rg.a) r1
            monitor-enter(r1)
            ug.b r0 = r1.f75136b     // Catch: java.lang.Throwable -> L11
            boolean r0 = r0 instanceof ug.c     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L13
            java.util.ArrayList r0 = r1.f75137c     // Catch: java.lang.Throwable -> L11
            r0.add(r2)     // Catch: java.lang.Throwable -> L11
            goto L13
        L11:
            r2 = move-exception
            goto L1a
        L13:
            ug.b r0 = r1.f75136b     // Catch: java.lang.Throwable -> L11
            r0.a(r2)     // Catch: java.lang.Throwable -> L11
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L11
            return
        L1a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L11
            throw r2
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            r0 = 0
            java.lang.Object r1 = r2.f5114b
            int r2 = r2.f5113a
            switch(r2) {
                case 0: goto L89;
                case 1: goto L8;
                case 2: goto L8;
                case 3: goto L8;
                case 4: goto L6a;
                case 5: goto L2c;
                case 6: goto L24;
                case 7: goto L16;
                default: goto L8;
            }
        L8:
            com.apple.android.medialibrary.results.l r3 = (com.apple.android.medialibrary.results.l) r3
            int r2 = r3.getItemCount()
            int[] r1 = (int[]) r1
            r1[r0] = r2
            r3.release()
            return
        L16:
            com.apple.android.medialibrary.results.SVMediaError r3 = (com.apple.android.medialibrary.results.SVMediaError) r3
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment$a r1 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment.a) r1
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r2 = r1.f43828a
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r2 = r2.f43803X
            if (r2 == 0) goto L23
            r2.setRefreshing(r0)
        L23:
            return
        L24:
            com.apple.android.music.library.LibraryBaseViewModel r1 = (com.apple.android.music.library.LibraryBaseViewModel) r1
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            com.apple.android.music.library.LibraryBaseViewModel.i(r1, r3)
            return
        L2c:
            com.apple.android.music.model.ConnectPostResponse r3 = (com.apple.android.music.model.ConnectPostResponse) r3
            int r2 = com.apple.android.music.connect.activity.ConnectPostDetailPageActivity.f42904W0
            com.apple.android.music.connect.activity.ConnectPostDetailPageActivity r1 = (com.apple.android.music.connect.activity.ConnectPostDetailPageActivity) r1
            r1.getClass()
            if (r3 == 0) goto L69
            com.apple.android.music.model.ConnectPost r2 = r3.getPost()
            if (r2 == 0) goto L69
            java.util.Map r2 = r3.getStorePlatformData()
            if (r2 == 0) goto L69
            com.apple.android.music.model.ConnectPost r2 = r3.getPost()
            r1.f42906T0 = r2
            java.util.Map r2 = r3.getStorePlatformData()
            com.apple.android.music.model.ConnectPost r3 = r1.f42906T0
            java.lang.String r3 = r3.targetId
            java.lang.Object r2 = r2.get(r3)
            com.apple.android.music.model.BaseCollectionItemView r2 = (com.apple.android.music.model.BaseCollectionItemView) r2
            if (r2 == 0) goto L64
            com.apple.android.music.model.ConnectPost r3 = r1.f42906T0
            r3.setPostItem(r2)
            java.lang.String r2 = r2.getUrl()
            r1.f42905S0 = r2
        L64:
            com.apple.android.music.model.ConnectPost r2 = r1.f42906T0
            r1.Y0(r2)
        L69:
            return
        L6a:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            com.apple.android.music.common.activity.PlayerActivity$m r2 = com.apple.android.music.common.activity.PlayerActivity.f41235p1
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r0 = "com.apple.android.music.playback.command.COMMAND_ARGUMENT_OVERWRITE_CAST_REMOTE_QUEUE"
            boolean r3 = r3.booleanValue()
            r2.putBoolean(r0, r3)
            J4.r4 r3 = new J4.r4
            java.lang.String r0 = "com.apple.android.music.playback.command.COMMAND_OVERWRITE_CAST_REMOTE_QUEUE"
            r3.<init>(r0, r2)
            J4.B r1 = (J4.B) r1
            r1.q0(r3, r2)
            return
        L89:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            java.lang.String r2 = "it"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "handleContainerItemDownloadComplete query operation resulted in ERROR"
            G8.x r1 = (G8.x) r1
            r1.k(r2)
            return
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f5113a
            java.lang.Object r3 = r3.f5114b
            switch(r0) {
                case 2: goto L10;
                default: goto L7;
            }
        L7:
            com.apple.android.music.common.N r3 = (com.apple.android.music.common.N) r3
            com.apple.android.music.common.O r4 = (com.apple.android.music.common.O) r4
            Ih.j r3 = com.apple.android.music.common.N.g(r3, r4)
            return r3
        L10:
            J4.z4 r3 = (J4.z4) r3
            android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
            r3.getClass()
            int r0 = r4.getWidth()
            int r3 = r3.f9157b
            if (r0 > r3) goto L25
            int r0 = r4.getHeight()
            if (r0 <= r3) goto L40
        L25:
            int r0 = r4.getWidth()
            int r1 = r4.getHeight()
            float r3 = (float) r3
            float r0 = (float) r0
            float r2 = r3 / r0
            float r1 = (float) r1
            float r3 = r3 / r1
            float r3 = java.lang.Math.min(r2, r3)
            float r0 = r0 * r3
            int r0 = (int) r0
            float r1 = r1 * r3
            int r3 = (int) r1
            r1 = 1
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createScaledBitmap(r4, r0, r3, r1)
        L40:
            int r3 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            if (r3 < r0) goto L4a
            android.graphics.Bitmap r4 = C3.D.b(r4)
        L4a:
            return r4
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f5114b
            z3.D r0 = (p509z3.D) r0
            r1.onPlayerErrorChanged(r0)
            return
    }
}

package J6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9209d;

    public /* synthetic */ m(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f9206a = r4
            r0.f9207b = r1
            r0.f9208c = r2
            r0.f9209d = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r11 = this;
            int r0 = r11.f9206a
            switch(r0) {
                case 0: goto L7d;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r11.f9207b
            android.media.AudioTrack r0 = (android.media.AudioTrack) r0
            java.lang.Object r1 = r11.f9208c
            android.os.Handler r1 = (android.os.Handler) r1
            java.lang.Object r11 = r11.f9209d
            C3.w r11 = (C3.C1004w) r11
            r2 = 0
            r0.flush()     // Catch: java.lang.Throwable -> L4a
            r0.release()     // Catch: java.lang.Throwable -> L4a
            android.os.Looper r0 = r1.getLooper()
            java.lang.Thread r0 = r0.getThread()
            boolean r0 = r0.isAlive()
            if (r0 == 0) goto L2e
            K3.w r0 = new K3.w
            r0.<init>(r11)
            r1.post(r0)
        L2e:
            java.lang.Object r0 = K3.C1620x.f10442q
            monitor-enter(r0)
            int r11 = K3.C1620x.f10444s     // Catch: java.lang.Throwable -> L44
            int r11 = r11 + (-1)
            K3.C1620x.f10444s = r11     // Catch: java.lang.Throwable -> L44
            if (r11 != 0) goto L46
            java.util.concurrent.ScheduledExecutorService r11 = K3.C1620x.f10443r     // Catch: java.lang.Throwable -> L44
            r11.getClass()     // Catch: java.lang.Throwable -> L44
            r11.shutdown()     // Catch: java.lang.Throwable -> L44
            K3.C1620x.f10443r = r2     // Catch: java.lang.Throwable -> L44
            goto L46
        L44:
            r11 = move-exception
            goto L48
        L46:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L44
            return
        L48:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L44
            throw r11
        L4a:
            r0 = move-exception
            android.os.Looper r3 = r1.getLooper()
            java.lang.Thread r3 = r3.getThread()
            boolean r3 = r3.isAlive()
            if (r3 == 0) goto L61
            K3.w r3 = new K3.w
            r3.<init>(r11)
            r1.post(r3)
        L61:
            java.lang.Object r1 = K3.C1620x.f10442q
            monitor-enter(r1)
            int r11 = K3.C1620x.f10444s     // Catch: java.lang.Throwable -> L77
            int r11 = r11 + (-1)
            K3.C1620x.f10444s = r11     // Catch: java.lang.Throwable -> L77
            if (r11 != 0) goto L79
            java.util.concurrent.ScheduledExecutorService r11 = K3.C1620x.f10443r     // Catch: java.lang.Throwable -> L77
            r11.getClass()     // Catch: java.lang.Throwable -> L77
            r11.shutdown()     // Catch: java.lang.Throwable -> L77
            K3.C1620x.f10443r = r2     // Catch: java.lang.Throwable -> L77
            goto L79
        L77:
            r11 = move-exception
            goto L7b
        L79:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L77
            throw r0
        L7b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L77
            throw r11
        L7d:
            java.lang.System.currentTimeMillis()
            java.lang.Object r0 = r11.f9207b
            J6.q r0 = (J6.q) r0
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r1 = r0.f9226g
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r1 = r1.get()
            if (r1 != 0) goto L91
            java.lang.String r1 = "addEntity 1"
            J6.q.d(r1)
        L91:
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r1 = r0.f9226g
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r2 = r1.get()
            java.lang.Object r3 = r11.f9208c
            M6.d r3 = (M6.d) r3
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r3 = r3.f12307a
            java.lang.Object r11 = r11.f9209d
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr r11 = (com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr) r11
            r2.addEntity(r3, r11)
            java.lang.System.currentTimeMillis()
            java.lang.System.currentTimeMillis()
            boolean r11 = J6.q.f9219o
            if (r11 == 0) goto Lb0
            goto L141
        Lb0:
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r11 = r1.get()
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorPtr r11 = r11.getItemsPersistentIDs()
            r2 = 0
            if (r11 == 0) goto Lc0
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r3 = r11.get()
            goto Lc1
        Lc0:
            r3 = r2
        Lc1:
            if (r3 == 0) goto L13b
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r3 = r11.get()
            long r3 = r3.size()
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r5 = r1.get()
            if (r5 != 0) goto Ld6
            java.lang.String r5 = "addEntity 2"
            J6.q.d(r5)
        Ld6:
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r5 = r1.get()
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r11 = r11.get()
            r6 = 0
            r5.setIdsToAdd(r11, r6)
            r5 = 0
            int r11 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r11 > 0) goto L138
            r7 = r5
        Le9:
            boolean r11 = J6.q.f9219o
            if (r11 == 0) goto Lf7
            r11 = 10
            long r9 = (long) r11
            long r9 = r7 % r9
            int r11 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r11 != 0) goto Lf7
            goto L141
        Lf7:
            int r11 = (int) r7
            boolean r9 = r0.c()
            if (r9 == 0) goto L120
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r9 = r1.get()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef r11 = r9.getItemAtIdx(r11)
            if (r11 == 0) goto L10d
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r9 = r11.get()
            goto L10e
        L10d:
            r9 = r2
        L10e:
            if (r9 == 0) goto L11e
            com.apple.android.music.model.BasePlaybackItem r9 = C6.a.g(r11)     // Catch: A6.b -> L115
            goto L11a
        L115:
            r9 = move-exception
            r9.printStackTrace()
            r9 = r2
        L11a:
            r11.deallocate()
            goto L126
        L11e:
            r9 = r2
            goto L126
        L120:
            java.lang.String r11 = "getEntityAtIdx"
            J6.q.d(r11)
            goto L11e
        L126:
            if (r9 == 0) goto L130
            J6.a r11 = new J6.a
            r11.<init>(r9, r2)
            r0.b(r11)
        L130:
            int r11 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r11 == 0) goto L138
            r9 = 1
            long r7 = r7 + r9
            goto Le9
        L138:
            java.lang.System.currentTimeMillis()
        L13b:
            r0.saveActiveSession()
            r0.e()
        L141:
            return
    }
}

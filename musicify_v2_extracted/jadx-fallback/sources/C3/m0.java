package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1788c;

    public /* synthetic */ m0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1786a = r2
            r0.f1787b = r1
            r0.f1788c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r8 = this;
            int r0 = r8.f1786a
            switch(r0) {
                case 0: goto Le6;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r8.f1787b
            J6.q r0 = (J6.q) r0
            boolean r1 = r0.c()
            if (r1 == 0) goto Le0
            java.lang.System.currentTimeMillis()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.Object r8 = r8.f1788c
            java.util.List r8 = (java.util.List) r8
            java.util.Iterator r2 = r8.iterator()
        L1f:
            boolean r3 = r2.hasNext()
            r4 = 0
            if (r3 == 0) goto L3f
            java.lang.Object r3 = r2.next()
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            long r6 = r3.getPersistentId()
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 != 0) goto L1f
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr r3 = com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.a.a(r3)
            if (r3 == 0) goto L1f
            r1.add(r3)
            goto L1f
        L3f:
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto Le5
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtrVector r2 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtrVector
            r3 = 0
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr[] r6 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr[r3]
            java.lang.Object[] r1 = r1.toArray(r6)
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr[] r1 = (com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr[]) r1
            int r6 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r6)
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr[] r1 = (com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr[]) r1
            r2.<init>(r1)
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r1 = r0.f9226g
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r1 = r1.get()
            com.apple.android.mediaservices.javanative.common.StringIntUnorderedMap$StringIntUnorderedMapPtr r1 = r1.importItems(r2)
            com.apple.android.mediaservices.javanative.common.StringIntUnorderedMap$StringIntUnorderedMapNative r2 = r1.get()
            long r6 = r2.size()
            com.apple.android.mediaservices.javanative.common.StringIntUnorderedMap$StringIntUnorderedMapNative r2 = r1.get()
            r2.size()
            int r2 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r2 <= 0) goto Ld5
            java.util.Iterator r8 = r8.iterator()
        L7b:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto Ld5
            java.lang.Object r2 = r8.next()
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            com.apple.android.mediaservices.javanative.common.StringIntUnorderedMap$StringIntUnorderedMapNative r4 = r1.get()     // Catch: java.lang.Exception -> La8
            java.lang.String r5 = r2.getId()     // Catch: java.lang.Exception -> La8
            long r4 = r4.at(r5)     // Catch: java.lang.Exception -> La8
            java.lang.String r6 = r2.getId()     // Catch: java.lang.Exception -> La8
            if (r6 == 0) goto L7b
            J6.d r7 = r0.f9231m     // Catch: java.lang.Exception -> La8
            r7.getClass()     // Catch: java.lang.Exception -> La8
            J6.b r7 = r7.f9179a     // Catch: java.lang.Exception -> La8
            J6.r r7 = r7.f9176e     // Catch: java.lang.Exception -> La8
            r7.b(r3, r6, r4)     // Catch: java.lang.Exception -> La8
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> La8
            goto L7b
        La8:
            r4 = move-exception
            java.lang.String r2 = r2.getId()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Exception while trying to get the persistentId of the item imported "
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r2 = " "
            r5.append(r2)
            r5.append(r4)
            java.lang.String r2 = r5.toString()
            if (r2 == 0) goto Ld2
            com.google.firebase.crashlytics.FirebaseCrashlytics r4 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r4 == 0) goto Ld2
            com.google.firebase.crashlytics.FirebaseCrashlytics r4 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r4.log(r2)
        Ld2:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            goto L7b
        Ld5:
            java.lang.System.currentTimeMillis()
            java.lang.Thread r8 = java.lang.Thread.currentThread()
            r8.getName()
            goto Le5
        Le0:
            java.lang.String r8 = "importItems"
            J6.q.d(r8)
        Le5:
            return
        Le6:
            java.lang.Object r0 = r8.f1787b
            C3.n0$a r0 = (C3.n0.a) r0
            java.lang.Object r8 = r8.f1788c
            java.util.concurrent.atomic.AtomicBoolean r8 = (java.util.concurrent.atomic.AtomicBoolean) r8
            monitor-enter(r0)
            boolean r8 = r8.get()     // Catch: java.lang.Throwable -> Lfd
            if (r8 == 0) goto Lff
            android.net.wifi.WifiManager$WifiLock r8 = r0.f1797b     // Catch: java.lang.Throwable -> Lfd
            if (r8 == 0) goto Lff
            r8.release()     // Catch: java.lang.Throwable -> Lfd
            goto Lff
        Lfd:
            r8 = move-exception
            goto L101
        Lff:
            monitor-exit(r0)
            return
        L101:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lfd
            throw r8
    }
}

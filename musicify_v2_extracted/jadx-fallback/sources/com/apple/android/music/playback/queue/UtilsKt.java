package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t\u001a\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\u000b\u001a&\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/apple/android/medialibrary/results/l;", "queryResults", "", "index", "", "collectDebugInformation", "(Lcom/apple/android/medialibrary/results/l;I)Ljava/lang/String;", "Lcom/apple/android/music/model/PlaybackItem;", "item", "(Lcom/apple/android/music/model/PlaybackItem;)Ljava/lang/String;", "Lcom/apple/android/music/playback/model/LibraryMediaItem;", "(Lcom/apple/android/music/playback/model/LibraryMediaItem;)Ljava/lang/String;", "type", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "items", "", "enrichMediaItems", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/model/RadioStation;", "radioStation", "Lcom/apple/android/music/playback/model/PlayerRadioStation;", "convertToPlaybackRadioStation", "(Lcom/apple/android/music/model/RadioStation;)Lcom/apple/android/music/playback/model/PlayerRadioStation;", "containerType", "itemType", "convertTypesForQueueItemsAdded", "(II)I", "app_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UtilsKt {

    /* JADX INFO: renamed from: com.apple.android.music.playback.queue.UtilsKt$enrichMediaItems$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.queue.UtilsKt", f = "Utils.kt", l = {88}, m = "enrichMediaItems")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;

        public AnonymousClass1(kotlin.coroutines.Continuation<? super com.apple.android.music.playback.queue.UtilsKt.AnonymousClass1> r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                r2 = 0
                java.lang.Object r1 = com.apple.android.music.playback.queue.UtilsKt.enrichMediaItems(r2, r2, r1)
                return r1
        }
    }

    public static final java.lang.String collectDebugInformation(com.apple.android.medialibrary.results.l r1, int r2) {
            java.lang.String r0 = "queryResults"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.model.CollectionItemView r1 = r1.getItemAtIndex(r2)
            java.lang.String r2 = "getItemAtIndex(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            boolean r2 = r1 instanceof com.apple.android.music.model.PlaybackItem
            if (r2 == 0) goto L19
            com.apple.android.music.model.PlaybackItem r1 = (com.apple.android.music.model.PlaybackItem) r1
            java.lang.String r1 = collectDebugInformation(r1)
            return r1
        L19:
            r1 = 0
            return r1
    }

    public static final java.lang.String collectDebugInformation(com.apple.android.music.model.PlaybackItem r16) {
            java.lang.String r0 = "item"
            r1 = r16
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1.isAvailable()
            boolean r2 = r1.isInLibrary()
            boolean r3 = r1.isDownloaded()
            long r4 = r1.getCloudId()
            java.lang.String r10 = r1.getCloudLibraryUniversalId()
            java.lang.String r14 = r1.getSubscriptionStoreId()
            long r6 = r1.getReportingAdamId()
            if (r2 != 0) goto L38
            kotlin.jvm.internal.l.d(r14)
            int r8 = r14.length()
            if (r8 <= 0) goto L38
            r8 = 0
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 != 0) goto L38
            long r6 = java.lang.Long.parseLong(r14)
        L38:
            boolean r1 = r1.shouldReportPlayActivity()
            com.apple.android.medialibrary.library.MediaLibrary r8 = com.apple.android.medialibrary.library.a.d0()
            r9 = 0
            if (r8 == 0) goto L4f
            r11 = r8
            com.apple.android.medialibrary.library.a r11 = (com.apple.android.medialibrary.library.a) r11
            long r11 = r11.q0()
            java.lang.Long r11 = java.lang.Long.valueOf(r11)
            goto L50
        L4f:
            r11 = r9
        L50:
            if (r8 == 0) goto L5c
            com.apple.android.medialibrary.library.a r8 = (com.apple.android.medialibrary.library.a) r8
            long r8 = r8.h0()
            java.lang.Long r9 = java.lang.Long.valueOf(r8)
        L5c:
            r12 = r9
            java.util.Locale r8 = java.util.Locale.getDefault()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.Long r9 = java.lang.Long.valueOf(r4)
            java.lang.Long r13 = java.lang.Long.valueOf(r6)
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r1)
            r6 = r0
            r7 = r2
            r0 = r8
            r8 = r3
            java.lang.Object[] r1 = new java.lang.Object[]{r6, r7, r8, r9, r10, r11, r12, r13, r14, r15}
            r2 = 10
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r2 = "cloud-asset-available:%b,in-library:%b,is-downloaded:%b,cloud-id:%d,universal-cloud-id:%s,cloud-revision:%d,last-cloud-sync-date:%d,reporting-adam-id:%d,adam-id:%s,needs-reporting:%b"
            java.lang.String r0 = java.lang.String.format(r0, r2, r1)
            return r0
    }

    public static final java.lang.String collectDebugInformation(com.apple.android.music.playback.model.LibraryMediaItem r17) {
            java.lang.String r0 = "item"
            r1 = r17
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1.isAvailable()
            boolean r2 = r1.inLibrary()
            boolean r3 = r1.isDownloaded()
            long r4 = r1.getCloudId()
            java.lang.String r10 = r1.getCloudLibraryUniversalId()
            long r6 = r1.getReportingAdamId()
            java.lang.String r14 = r1.getSubscriptionStoreId()
            boolean r1 = r1.shouldReportPlayActivity()
            com.apple.android.medialibrary.library.MediaLibrary r8 = com.apple.android.medialibrary.library.a.d0()
            r11 = 0
            if (r8 == 0) goto L37
            r9 = r8
            com.apple.android.medialibrary.library.a r9 = (com.apple.android.medialibrary.library.a) r9
            long r15 = r9.q0()
            goto L38
        L37:
            r15 = r11
        L38:
            if (r8 == 0) goto L40
            com.apple.android.medialibrary.library.a r8 = (com.apple.android.medialibrary.library.a) r8
            long r11 = r8.h0()
        L40:
            java.util.Locale r8 = java.util.Locale.getDefault()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.Long r9 = java.lang.Long.valueOf(r4)
            java.lang.Long r4 = java.lang.Long.valueOf(r15)
            java.lang.Long r12 = java.lang.Long.valueOf(r11)
            java.lang.Long r13 = java.lang.Long.valueOf(r6)
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r1)
            r6 = r0
            r7 = r2
            r11 = r4
            r0 = r8
            r8 = r3
            java.lang.Object[] r1 = new java.lang.Object[]{r6, r7, r8, r9, r10, r11, r12, r13, r14, r15}
            r2 = 10
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r2 = "cloud-asset-available:%b,in-library:%b,is-downloaded:%b,cloud-id:%d,universal-cloud-id:%s,cloud-revision:%d,last-cloud-sync-date:%d,reporting-adam-id:%d,adam-id:%s,needs-reporting:%b"
            java.lang.String r0 = java.lang.String.format(r0, r2, r1)
            return r0
    }

    public static final com.apple.android.music.playback.model.PlayerRadioStation convertToPlaybackRadioStation(com.apple.android.music.model.RadioStation r12) {
            java.lang.String r0 = "radioStation"
            kotlin.jvm.internal.l.g(r12, r0)
            com.apple.android.music.playback.model.PlayerRadioStation r1 = new com.apple.android.music.playback.model.PlayerRadioStation
            java.lang.String r2 = r12.getId()
            java.lang.String r3 = r12.getTitle()
            java.lang.String r4 = r12.getUrl()
            java.lang.String r5 = r12.getImageUrl()
            java.lang.String r6 = r12.getStationProviderName()
            boolean r7 = r12.isExplicit()
            boolean r8 = r12.getIsMediaKindVideo()
            boolean r9 = r12.hasWidevineEncryption()
            boolean r10 = r12.isLiveRadio()
            java.lang.String r11 = r12.getStreamingRadioSubType()
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r1
    }

    public static final int convertTypesForQueueItemsAdded(int r2, int r3) {
            r0 = 1
            if (r2 == r0) goto L1e
            r1 = 2
            if (r2 == r1) goto L1c
            switch(r3) {
                case 1: goto L1b;
                case 2: goto L1a;
                case 3: goto L17;
                case 4: goto L14;
                case 5: goto L11;
                case 6: goto Le;
                case 7: goto Lb;
                default: goto L9;
            }
        L9:
            r2 = 0
            return r2
        Lb:
            r2 = 31
            return r2
        Le:
            r2 = 14
            return r2
        L11:
            r2 = 42
            return r2
        L14:
            r2 = 27
            return r2
        L17:
            r2 = 30
            return r2
        L1a:
            return r1
        L1b:
            return r0
        L1c:
            r2 = 4
            return r2
        L1e:
            r2 = 3
            return r2
    }

    public static final java.lang.Object enrichMediaItems(java.lang.String r8, java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            boolean r0 = r10 instanceof com.apple.android.music.playback.queue.UtilsKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.apple.android.music.playback.queue.UtilsKt$enrichMediaItems$1 r0 = (com.apple.android.music.playback.queue.UtilsKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.playback.queue.UtilsKt$enrichMediaItems$1 r0 = new com.apple.android.music.playback.queue.UtilsKt$enrichMediaItems$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r8 = r0.L$0
            r9 = r8
            java.util.List r9 = (java.util.List) r9
            p020ai.r.b(r10)
            goto L91
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            p020ai.r.b(r10)
            boolean r10 = r9.isEmpty()
            if (r10 == 0) goto L40
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L40:
            r10 = r9
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.ArrayList r2 = new java.util.ArrayList
            r4 = 10
            int r4 = p042bi.p.A(r10, r4)
            r2.<init>(r4)
            java.util.Iterator r10 = r10.iterator()
        L52:
            boolean r4 = r10.hasNext()
            if (r4 == 0) goto L66
            java.lang.Object r4 = r10.next()
            com.apple.android.music.playback.model.StoreMediaItem r4 = (com.apple.android.music.playback.model.StoreMediaItem) r4
            java.lang.String r4 = r4.getPlaybackStoreId()
            r2.add(r4)
            goto L52
        L66:
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r4 = "fields[albums]"
            java.lang.String r5 = "editorialVideo"
            r10.<init>(r4, r5)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "include[songs]"
            java.lang.String r6 = "albums"
            r4.<init>(r5, r6)
            kotlin.Pair[] r10 = new kotlin.Pair[]{r10, r4}
            java.util.Map r10 = p042bi.H.s(r10)
            w9.a r4 = E.a.h()
            r0.L$0 = r9
            r0.label = r3
            w9.Q r4 = (p455w9.Q) r4
            java.lang.Object r10 = r4.H(r8, r2, r10, r0)
            if (r10 != r1) goto L91
            return r1
        L91:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r8 = r9.iterator()
        L99:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Ldf
            java.lang.Object r9 = r8.next()
            com.apple.android.music.playback.model.StoreMediaItem r9 = (com.apple.android.music.playback.model.StoreMediaItem) r9
            r0 = 0
            if (r10 == 0) goto Lc8
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r10.getData()
            if (r1 == 0) goto Lc8
            int r2 = r1.length
            r3 = 0
            r4 = r3
        Lb1:
            if (r4 >= r2) goto Lc8
            r5 = r1[r4]
            java.lang.String r6 = r5.getId()
            java.lang.String r7 = r9.getPlaybackStoreId()
            boolean r6 = Gj.w.y(r6, r7, r3)
            if (r6 == 0) goto Lc5
            r0 = r5
            goto Lc8
        Lc5:
            int r4 = r4 + 1
            goto Lb1
        Lc8:
            if (r0 == 0) goto Ld3
            java.util.Map r1 = r0.getEditorialVideos()
            if (r1 == 0) goto Ld3
            com.apple.android.music.playback.model.StoreMediaItemConverter.applyEditorialVideo(r9, r1)
        Ld3:
            if (r0 == 0) goto L99
            java.lang.String[] r0 = r0.getArtworkJoeColors()
            if (r0 == 0) goto L99
            com.apple.android.music.playback.model.StoreMediaItemConverter.applyArtworkJoeColors(r9, r0)
            goto L99
        Ldf:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}

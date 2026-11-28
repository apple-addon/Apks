package p031b7;

/* JADX INFO: renamed from: b7.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3071i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f35286f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p031b7.H f35287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p455w9.InterfaceC6589a f35288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.LinkedHashMap f35289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashMap f35290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.LinkedHashMap f35291e;

    public C3071i(com.apple.android.music.player.MediaPlaybackService r1, p031b7.H r2, p455w9.InterfaceC6589a r3, java.util.LinkedHashMap r4, java.util.LinkedHashMap r5) {
            r0 = this;
            java.lang.String r1 = "mediaItemGenerator"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "mMediaApi"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "homeRecommendationIdsMap"
            kotlin.jvm.internal.l.g(r4, r1)
            java.lang.String r1 = "homePlaylistVersionHashMap"
            kotlin.jvm.internal.l.g(r5, r1)
            r0.<init>()
            r0.f35287a = r2
            r0.f35288b = r3
            r0.f35289c = r4
            r0.f35290d = r5
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f35291e = r1
            return
    }

    public final java.io.Serializable a(java.util.List r12, p150gi.c r13) {
            r11 = this;
            boolean r0 = r13 instanceof p031b7.C3065c
            if (r0 == 0) goto L13
            r0 = r13
            b7.c r0 = (p031b7.C3065c) r0
            int r1 = r0.f35260g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35260g = r1
            goto L18
        L13:
            b7.c r0 = new b7.c
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.f35258e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35260g
            r3 = 0
            java.lang.String r4 = "getString(...)"
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 != r5) goto L37
            java.util.ArrayList r11 = r0.f35257d
            android.content.Context r12 = r0.f35256c
            java.util.List r1 = r0.f35255b
            java.util.List r1 = (java.util.List) r1
            b7.i r0 = r0.f35254a
            p020ai.r.b(r13)
            r2 = r11
            r11 = r0
            r6 = r1
            goto L99
        L37:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3f:
            p020ai.r.b(r13)
            com.apple.android.music.AppleMusicApplication r13 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r13 = com.apple.android.music.AppleMusicApplication.a.a()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.apple.android.music.utils.i r6 = com.apple.android.music.utils.C4153i.f51285a
            r6.getClass()
            lb.b r6 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r6 = r6.d()
            com.apple.android.music.storeapi.model.BagConfig r6 = r6.lastBagConfig()
            if (r6 == 0) goto L65
            java.lang.String r6 = r6.getCountryCode()
            goto L66
        L65:
            r6 = r3
        L66:
            android.content.res.Resources r7 = r13.getResources()
            if (r6 != 0) goto L6e
            java.lang.String r6 = "us"
        L6e:
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            r8 = 2132019134(0x7f1407be, float:1.9676594E38)
            java.lang.String r6 = r7.getString(r8, r6)
            kotlin.jvm.internal.l.f(r6, r4)
            w9.a r7 = E.a.h()
            r0.f35254a = r11
            r8 = r12
            java.util.List r8 = (java.util.List) r8
            r0.f35255b = r8
            r0.f35256c = r13
            r0.f35257d = r2
            r0.f35260g = r5
            w9.Q r7 = (p455w9.Q) r7
            java.lang.Object r0 = r7.t0(r6, r0)
            if (r0 != r1) goto L96
            return r1
        L96:
            r6 = r12
            r12 = r13
            r13 = r0
        L99:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r13
            if (r13 == 0) goto L10d
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r13.getData()
            if (r0 == 0) goto L10d
            int r0 = r0.length
            if (r0 != 0) goto La7
            goto L10d
        La7:
            com.apple.android.music.mediaapi.models.MediaEntity[] r13 = r13.getData()
            r0 = 0
            if (r13 == 0) goto Lb1
            r13 = r13[r0]
            goto Lb2
        Lb1:
            r13 = r3
        Lb2:
            if (r13 == 0) goto L10d
            com.apple.android.music.model.RadioStation r1 = new com.apple.android.music.model.RadioStation
            r1.<init>()
            java.lang.String r5 = r13.getId()
            r1.setId(r5)
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r13.getAttributes()
            if (r5 == 0) goto Lcb
            java.lang.String r5 = r5.getUrl()
            goto Lcc
        Lcb:
            r5 = r3
        Lcc:
            r1.setUrl(r5)
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r13.getAttributes()
            if (r13 == 0) goto Ld9
            java.lang.String r3 = r13.getName()
        Ld9:
            r1.setTitle(r3)
            b7.H r5 = r11.f35287a
            java.lang.String r11 = r1.getId()
            java.lang.String r13 = "personalized_radio_station-"
            java.lang.String r7 = A.b.e(r13, r11)
            lb.b r11 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r11 = r11.a()
            java.lang.String r11 = r11.userFirstName()
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            r13 = 2132019133(0x7f1407bd, float:1.9676592E38)
            java.lang.String r8 = r12.getString(r13, r11)
            kotlin.jvm.internal.l.f(r8, r4)
            r10 = 224(0xe0, float:3.14E-43)
            r9 = 0
            z3.w r11 = p031b7.H.f(r5, r6, r7, r8, r9, r10)
            r2.add(r0, r11)
            return r2
        L10d:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            return r11
    }

    public final java.io.Serializable b(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, kotlin.coroutines.Continuation r12) {
            r7 = this;
            boolean r0 = r12 instanceof p031b7.C3066d
            if (r0 == 0) goto L13
            r0 = r12
            b7.d r0 = (p031b7.C3066d) r0
            int r1 = r0.f35264d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35264d = r1
            goto L18
        L13:
            b7.d r0 = new b7.d
            r0.<init>(r7, r12)
        L18:
            java.lang.Object r12 = r0.f35262b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35264d
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L34
            if (r2 != r5) goto L2c
            java.lang.String r10 = r0.f35261a
            p020ai.r.b(r12)
            goto Lae
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            p020ai.r.b(r12)
            Gj.n r12 = new Gj.n
            java.lang.String r2 = "-"
            r12.<init>(r2)
            r2 = 2
            java.util.List r8 = r12.h(r2, r8)
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.String[] r12 = new java.lang.String[r4]
            java.lang.Object[] r8 = r8.toArray(r12)
            java.lang.String[] r8 = (java.lang.String[]) r8
            int r12 = r8.length
            if (r12 >= r2) goto L52
            goto L11f
        L52:
            java.lang.Object r12 = p042bi.n.Q(r8)
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r2 = p042bi.n.c0(r8)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r6 = "personalized_radio_station"
            boolean r6 = kotlin.jvm.internal.l.c(r12, r6)
            if (r6 == 0) goto L84
            com.apple.android.music.model.RadioStation r7 = new com.apple.android.music.model.RadioStation
            r7.<init>()
            r7.setId(r2)
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r8 = new com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder
            r8.<init>()
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r7 = r8.sourceItem(r7)
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider$Builder r7 = r7.playActivityFeatureName(r10)
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider$Builder r7 = r7.recommendationId(r9)
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider r7 = r7.build()
            return r7
        L84:
            b7.H r7 = r7.f35287a
            r7.getClass()
            boolean r7 = p031b7.H.j(r12)
            if (r7 == 0) goto Ldd
            com.apple.android.medialibrary.library.MediaLibrary r7 = com.apple.android.medialibrary.library.a.d0()
            if (r7 != 0) goto L97
            goto L11f
        L97:
            java.util.LinkedHashMap r8 = p031b7.C3064b.f35243g
            M6.d r8 = p031b7.C3064b.a.b(r2, r12)
            com.apple.android.medialibrary.library.a r7 = (com.apple.android.medialibrary.library.a) r7
            zh.m r7 = r7.C(r8, r3)
            r0.f35261a = r10
            r0.f35264d = r5
            java.lang.Object r12 = com.apple.android.music.utils.P0.a(r7, r0)
            if (r12 != r1) goto Lae
            return r1
        Lae:
            java.lang.String r7 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r12, r7)
            com.apple.android.medialibrary.results.l r12 = (com.apple.android.medialibrary.results.l) r12
            int r7 = r12.getItemCount()     // Catch: java.lang.Throwable -> Ld3
            if (r7 <= 0) goto Ld5
            com.apple.android.music.model.CollectionItemView r7 = r12.getItemAtIndex(r4)     // Catch: java.lang.Throwable -> Ld3
            if (r7 == 0) goto Ld5
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r7 = new com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder     // Catch: java.lang.Throwable -> Ld3
            com.apple.android.music.model.CollectionItemView r8 = r12.getItemAtIndex(r4)     // Catch: java.lang.Throwable -> Ld3
            r7.<init>(r8)     // Catch: java.lang.Throwable -> Ld3
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r7 = r7.playActivityFeatureName(r10)     // Catch: java.lang.Throwable -> Ld3
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3 = r7.build()     // Catch: java.lang.Throwable -> Ld3
            goto Ld5
        Ld3:
            r7 = move-exception
            goto Ld9
        Ld5:
            r12.release()
            return r3
        Ld9:
            r12.release()
            throw r7
        Ldd:
            int r7 = java.lang.Integer.parseInt(r12)     // Catch: java.lang.NumberFormatException -> L11f
            r12 = 9
            if (r7 != r12) goto L103
            com.apple.android.music.model.RadioStation r7 = new com.apple.android.music.model.RadioStation     // Catch: java.lang.NumberFormatException -> L11f
            r7.<init>()     // Catch: java.lang.NumberFormatException -> L11f
            r7.setId(r2)     // Catch: java.lang.NumberFormatException -> L11f
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r8 = new com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder     // Catch: java.lang.NumberFormatException -> L11f
            r8.<init>()     // Catch: java.lang.NumberFormatException -> L11f
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r7 = r8.sourceItem(r7)     // Catch: java.lang.NumberFormatException -> L11f
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider$Builder r7 = r7.playActivityFeatureName(r10)     // Catch: java.lang.NumberFormatException -> L11f
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider$Builder r7 = r7.recommendationId(r9)     // Catch: java.lang.NumberFormatException -> L11f
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider r7 = r7.build()     // Catch: java.lang.NumberFormatException -> L11f
            return r7
        L103:
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r7 = new com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder     // Catch: java.lang.NumberFormatException -> L11f
            r8 = r8[r5]     // Catch: java.lang.NumberFormatException -> L11f
            java.lang.String[] r8 = new java.lang.String[]{r8}     // Catch: java.lang.NumberFormatException -> L11f
            r7.<init>(r8)     // Catch: java.lang.NumberFormatException -> L11f
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r7 = r7.playActivityFeatureName(r10)     // Catch: java.lang.NumberFormatException -> L11f
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r7 = r7.recommendationId(r9)     // Catch: java.lang.NumberFormatException -> L11f
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r7 = r7.playlistVersionHash(r11)     // Catch: java.lang.NumberFormatException -> L11f
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r7 = r7.build()     // Catch: java.lang.NumberFormatException -> L11f
            return r7
        L11f:
            return r3
    }

    public final java.io.Serializable c(p150gi.c r10, java.lang.String r11, java.util.List r12) {
            r9 = this;
            boolean r0 = r10 instanceof p031b7.C3067e
            if (r0 == 0) goto L13
            r0 = r10
            b7.e r0 = (p031b7.C3067e) r0
            int r1 = r0.f35272h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35272h = r1
            goto L18
        L13:
            b7.e r0 = new b7.e
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.f35270f
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35272h
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            android.os.Bundle r9 = r0.f35269e
            java.util.Iterator r11 = r0.f35268d
            java.util.ArrayList r12 = r0.f35267c
            java.util.List r2 = r0.f35266b
            java.util.List r2 = (java.util.List) r2
            b7.i r4 = r0.f35265a
            p020ai.r.b(r10)
            r8 = r4
            r4 = r9
            r9 = r8
            goto Lf1
        L37:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3f:
            p020ai.r.b(r10)
            java.util.LinkedHashMap r10 = r9.f35291e
            java.lang.Object r10 = r10.get(r11)
            com.apple.android.music.mediaapi.models.MediaEntity[] r10 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r10
            if (r10 == 0) goto L52
            int r11 = r10.length
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r11)
        L52:
            if (r10 == 0) goto L103
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.lang.String r2 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            r4 = 5
            android.os.Bundle r2 = F9.f.b(r4, r2)
            kotlin.jvm.internal.b r10 = D1.c.s(r10)
            r8 = r11
            r11 = r10
            r10 = r12
            r12 = r8
        L68:
            boolean r4 = r11.hasNext()
            if (r4 == 0) goto Lfc
            java.lang.Object r4 = r11.next()
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            int r5 = r4.getContentType()
            r6 = 11
            if (r5 == r6) goto L68
            r6 = 12
            if (r5 == r6) goto L68
            r6 = 15
            if (r5 == r6) goto L68
            r6 = 16
            if (r5 == r6) goto L68
            r6 = 30
            if (r5 == r6) goto L68
            r6 = 33
            if (r5 == r6) goto L68
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r4.getAttributes()
            if (r6 != 0) goto L97
            goto L68
        L97:
            boolean r6 = C9.G.j(r4)
            if (r6 == 0) goto Laf
            com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
            if (r6 == 0) goto Laf
            com.apple.android.medialibrary.library.a r6 = (com.apple.android.medialibrary.library.a) r6
            boolean r6 = r6.r()
            if (r6 != 0) goto Laf
            r4.getTitle()
            goto L68
        Laf:
            r4.getTitle()
            r6 = 4
            if (r5 != r6) goto Ld5
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r4.getAttributes()
            if (r5 == 0) goto Lc6
            com.apple.android.music.mediaapi.models.internals.PlayParams r5 = r5.getPlayParams()
            if (r5 == 0) goto Lc6
            java.lang.String r5 = r5.getVersionHash()
            goto Lc7
        Lc6:
            r5 = 0
        Lc7:
            b7.H r6 = r9.f35287a
            r6.getClass()
            java.lang.String r6 = p031b7.H.i(r4)
            java.util.LinkedHashMap r7 = r9.f35290d
            r7.put(r6, r5)
        Ld5:
            b7.H r5 = r9.f35287a
            r0.f35265a = r9
            r6 = r10
            java.util.List r6 = (java.util.List) r6
            r0.f35266b = r6
            r0.f35267c = r12
            r0.f35268d = r11
            r0.f35269e = r2
            r0.f35272h = r3
            java.lang.Object r4 = r5.d(r4, r2, r10, r0)
            if (r4 != r1) goto Led
            return r1
        Led:
            r8 = r2
            r2 = r10
            r10 = r4
            r4 = r8
        Lf1:
            z3.w r10 = (p509z3.C7059w) r10
            if (r10 == 0) goto Lf8
            r12.add(r10)
        Lf8:
            r10 = r2
            r2 = r4
            goto L68
        Lfc:
            boolean r9 = r12.isEmpty()
            if (r9 != 0) goto L103
            return r12
        L103:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            return r9
    }

    public final java.io.Serializable d(p150gi.c r9) {
            r8 = this;
            boolean r0 = r9 instanceof p031b7.C3068f
            if (r0 == 0) goto L13
            r0 = r9
            b7.f r0 = (p031b7.C3068f) r0
            int r1 = r0.f35276d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35276d = r1
            goto L18
        L13:
            b7.f r0 = new b7.f
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f35274b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35276d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            b7.i r8 = r0.f35273a
            p020ai.r.b(r9)
            goto L7c
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            p020ai.r.b(r9)
            lb.b r9 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r9 = r9.d()
            java.util.Objects.toString(r9)
            java.util.Calendar r9 = java.util.Calendar.getInstance()
            java.util.TimeZone r9 = r9.getTimeZone()
            int r9 = r9.getRawOffset()
            long r4 = (long) r9
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.HOURS
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r4 = r9.convert(r4, r2)
            r6 = 0
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 < 0) goto L61
            java.lang.String r9 = "+"
            java.lang.String r9 = C3.J.b(r4, r9)
            goto L65
        L61:
            java.lang.String r9 = java.lang.String.valueOf(r4)
        L65:
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r2 = r2.d()
            java.lang.String r2 = r2.storeFrontLanguageOrDefault()
            r0.f35273a = r8
            r0.f35276d = r3
            java.io.Serializable r9 = r8.e(r2, r9, r0)
            if (r9 != r1) goto L7c
            return r1
        L7c:
            java.util.List r9 = (java.util.List) r9
            if (r9 == 0) goto L89
            int r0 = r9.size()
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r0)
        L89:
            r0 = 0
            r1 = 0
            if (r9 == 0) goto Lef
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r9 = r9.iterator()
        L98:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto Lea
            java.lang.Object r4 = r9.next()
            r5 = r4
            com.apple.android.music.mediaapi.models.Recommendation r5 = (com.apple.android.music.mediaapi.models.Recommendation) r5
            if (r5 == 0) goto Lac
            java.lang.String r6 = r5.getRecommendationKind()
            goto Lad
        Lac:
            r6 = r1
        Lad:
            java.lang.String r7 = "recommended-friends"
            boolean r6 = Gj.w.y(r6, r7, r0)
            if (r6 != 0) goto L98
            if (r5 == 0) goto Lbc
            java.lang.String r6 = r5.getRecommendationKind()
            goto Lbd
        Lbc:
            r6 = r1
        Lbd:
            java.lang.String r7 = "your-favorites"
            boolean r6 = Gj.w.y(r6, r7, r0)
            if (r6 != 0) goto L98
            if (r5 == 0) goto Lcc
            java.lang.String r6 = r5.getRecommendationKind()
            goto Lcd
        Lcc:
            r6 = r1
        Lcd:
            java.lang.String r7 = "concerts-for-you"
            boolean r6 = Gj.w.y(r6, r7, r0)
            if (r6 != 0) goto L98
            if (r5 == 0) goto Le6
            java.lang.String r5 = r5.getRecommendationKind()
            if (r5 == 0) goto Le6
            java.lang.String r6 = "concerts"
            boolean r5 = Gj.A.F(r5, r6, r0)
            if (r5 != r3) goto Le6
            goto L98
        Le6:
            r2.add(r4)
            goto L98
        Lea:
            java.util.ArrayList r9 = p042bi.v.Z(r2)
            goto Lf0
        Lef:
            r9 = r1
        Lf0:
            java.util.LinkedHashMap r2 = r8.f35291e
            r2.clear()
            if (r9 == 0) goto L148
            java.util.Iterator r2 = r9.iterator()
        Lfb:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L148
            java.lang.Object r3 = r2.next()
            com.apple.android.music.mediaapi.models.Recommendation r3 = (com.apple.android.music.mediaapi.models.Recommendation) r3
            java.util.Map r4 = r3.getRelationships()
            if (r4 == 0) goto L11c
            java.util.Collection r4 = r4.values()
            if (r4 == 0) goto L11c
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.lang.Object r4 = p042bi.v.Y(r4, r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            goto L11d
        L11c:
            r4 = r1
        L11d:
            if (r4 == 0) goto L124
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            goto L125
        L124:
            r4 = r1
        L125:
            if (r4 == 0) goto Lfb
            java.lang.String r3 = r3.getTitle()
            if (r3 == 0) goto L141
            java.util.Locale r5 = java.util.Locale.ROOT
            java.lang.String r3 = r3.toLowerCase(r5)
            java.lang.String r5 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            java.lang.String r5 = " "
            java.lang.String r6 = "_"
            java.lang.String r3 = Gj.w.B(r3, r5, r6)
            goto L142
        L141:
            r3 = r1
        L142:
            java.util.LinkedHashMap r5 = r8.f35291e
            r5.put(r3, r4)
            goto Lfb
        L148:
            java.util.ArrayList r8 = new java.util.ArrayList
            if (r9 == 0) goto L153
            r8.<init>()
            p042bi.v.J0(r9, r8)
            goto L156
        L153:
            r8.<init>()
        L156:
            r8.size()
            return r8
    }

    public final java.io.Serializable e(java.lang.String r15, java.lang.String r16, p150gi.c r17) {
            r14 = this;
            r0 = r17
            boolean r1 = r0 instanceof p031b7.C3069g
            if (r1 == 0) goto L15
            r1 = r0
            b7.g r1 = (p031b7.C3069g) r1
            int r2 = r1.f35279c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f35279c = r2
            goto L1a
        L15:
            b7.g r1 = new b7.g
            r1.<init>(r14, r0)
        L1a:
            java.lang.Object r0 = r1.f35277a
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f35279c
            r4 = 1
            if (r3 == 0) goto L31
            if (r3 != r4) goto L29
            p020ai.r.b(r0)
            goto L96
        L29:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L31:
            p020ai.r.b(r0)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r0 = "name"
            java.lang.String r3 = "listen-now"
            r5.<init>(r0, r3)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r0 = "l"
            r6.<init>(r0, r15)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r0 = "platform"
            java.lang.String r3 = "android"
            r7.<init>(r0, r3)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r0 = "timezone"
            r3 = r16
            r8.<init>(r0, r3)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r0 = "relate[editorial-items]"
            java.lang.String r3 = "contents"
            r9.<init>(r0, r3)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r0 = "include"
            java.lang.String r3 = "catalog"
            r10.<init>(r0, r3)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r0 = "with"
            java.lang.String r3 = "library,friendsMix,social"
            r11.<init>(r0, r3)
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.String r0 = "extend"
            java.lang.String r3 = "editorialArtwork,editorialCard,editorialVideo"
            r12.<init>(r0, r3)
            kotlin.Pair r13 = new kotlin.Pair
            java.lang.String r0 = "extend[playlists]"
            java.lang.String r3 = "artistNames"
            r13.<init>(r0, r3)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r5, r6, r7, r8, r9, r10, r11, r12, r13}
            java.util.LinkedHashMap r0 = p042bi.H.t(r0)
            r1.f35279c = r4
            w9.a r14 = r14.f35288b
            java.lang.Object r0 = r14.b(r0, r1)
            if (r0 != r2) goto L96
            return r2
        L96:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            r14 = 0
            if (r0 == 0) goto Lbc
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getData()
            if (r0 == 0) goto Lbc
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.length
            r1.<init>(r2)
            int r2 = r0.length
            r3 = 0
        La9:
            if (r3 >= r2) goto Lbb
            r4 = r0[r3]
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.Recommendation
            if (r5 == 0) goto Lb4
            com.apple.android.music.mediaapi.models.Recommendation r4 = (com.apple.android.music.mediaapi.models.Recommendation) r4
            goto Lb5
        Lb4:
            r4 = r14
        Lb5:
            r1.add(r4)
            int r3 = r3 + 1
            goto La9
        Lbb:
            return r1
        Lbc:
            return r14
    }

    public final java.lang.Object f(int r18, p150gi.c r19, java.util.List r20) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            boolean r4 = r2 instanceof p031b7.C3070h
            if (r4 == 0) goto L1b
            r4 = r2
            b7.h r4 = (p031b7.C3070h) r4
            int r5 = r4.f35285f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.f35285f = r5
            goto L20
        L1b:
            b7.h r4 = new b7.h
            r4.<init>(r0, r2)
        L20:
            java.lang.Object r2 = r4.f35283d
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f35285f
            java.lang.String r7 = "_"
            java.lang.String r8 = " "
            r9 = 3
            r10 = 2
            r11 = 1
            if (r6 == 0) goto L5a
            if (r6 == r11) goto L4e
            if (r6 == r10) goto L41
            if (r6 != r9) goto L39
            p020ai.r.b(r2)
            return r2
        L39:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L41:
            java.util.ArrayList r0 = r4.f35282c
            java.util.List r1 = r4.f35281b
            java.util.List r1 = (java.util.List) r1
            b7.i r3 = r4.f35280a
            p020ai.r.b(r2)
            r10 = r1
            goto L90
        L4e:
            java.util.List r0 = r4.f35281b
            java.util.List r0 = (java.util.List) r0
            b7.i r1 = r4.f35280a
            p020ai.r.b(r2)
            r3 = r0
            r0 = r1
            goto L77
        L5a:
            p020ai.r.b(r2)
            r3.size()
            int r2 = r3.size()
            if (r1 < r2) goto Le5
            r4.f35280a = r0
            r1 = r3
            java.util.List r1 = (java.util.List) r1
            r4.f35281b = r1
            r4.f35285f = r11
            java.io.Serializable r2 = r0.d(r4)
            if (r2 != r5) goto L77
            goto L13d
        L77:
            r1 = r2
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r4.f35280a = r0
            r2 = r3
            java.util.List r2 = (java.util.List) r2
            r4.f35281b = r2
            r4.f35282c = r1
            r4.f35285f = r10
            java.io.Serializable r2 = r0.a(r3, r4)
            if (r2 != r5) goto L8d
            goto L13d
        L8d:
            r10 = r3
            r3 = r0
            r0 = r1
        L90:
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.size()
            java.util.Iterator r0 = r0.iterator()
        L9e:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Le4
            java.lang.Object r2 = r0.next()
            com.apple.android.music.mediaapi.models.Recommendation r2 = (com.apple.android.music.mediaapi.models.Recommendation) r2
            java.lang.String r12 = r2.getTitle()
            if (r12 == 0) goto L9e
            boolean r4 = Gj.A.Q(r12)
            if (r4 == 0) goto Lb7
            goto L9e
        Lb7:
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r4 = r12.toLowerCase(r4)
            java.lang.String r5 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            java.lang.String r11 = Gj.w.B(r4, r8, r7)
            b7.H r4 = r3.f35287a
            r4.getClass()
            r9 = 0
            r13 = 2
            r14 = 2
            r15 = 0
            r16 = 0
            z3.w r4 = p031b7.H.e(r9, r10, r11, r12, r13, r14, r15, r16)
            java.lang.String r2 = r2.getRecommendationId()
            if (r2 == 0) goto Le0
            java.util.LinkedHashMap r5 = r3.f35289c
            r5.put(r11, r2)
        Le0:
            r1.add(r4)
            goto L9e
        Le4:
            return r1
        Le5:
            java.lang.Object r2 = r3.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            int r6 = p042bi.o.s(r3)
            if (r1 != r6) goto Lf2
            goto L135
        Lf2:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r2)
            r2 = r3
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            int r1 = r1 + r11
            java.util.List r1 = p042bi.v.V(r2, r1)
            java.util.Iterator r1 = r1.iterator()
        L103:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L118
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r10 = "/"
            r6.append(r10)
            r6.append(r2)
            goto L103
        L118:
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r7)
            java.lang.String r2 = "compile(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.util.regex.Matcher r1 = r1.matcher(r6)
            java.lang.String r1 = r1.replaceAll(r8)
            java.lang.String r2 = "replaceAll(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.String r2 = r6.toString()
            kotlin.jvm.internal.l.d(r2)
        L135:
            r4.f35285f = r9
            java.io.Serializable r0 = r0.c(r4, r2, r3)
            if (r0 != r5) goto L13e
        L13d:
            return r5
        L13e:
            return r0
    }
}

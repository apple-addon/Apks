package p031b7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f35236e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.player.MediaPlaybackService f35237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p031b7.H f35238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p455w9.InterfaceC6589a f35239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> f35240d;

    public Y(com.apple.android.music.player.MediaPlaybackService r2, p031b7.H r3, p455w9.InterfaceC6589a r4) {
            r1 = this;
            java.lang.String r0 = "mediaItemGenerator"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "mediaApi"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f35237a = r2
            r1.f35238b = r3
            r1.f35239c = r4
            return
    }

    public final java.lang.Object a(com.apple.android.music.mediaapi.models.MediaEntity r9, java.util.List r10, p150gi.c r11) {
            r8 = this;
            boolean r0 = r11 instanceof p031b7.I
            if (r0 == 0) goto L13
            r0 = r11
            b7.I r0 = (p031b7.I) r0
            int r1 = r0.f35149h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35149h = r1
            goto L18
        L13:
            b7.I r0 = new b7.I
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.f35147f
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35149h
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            java.util.Iterator r8 = r0.f35146e
            android.os.Bundle r9 = r0.f35145d
            java.util.List r10 = r0.f35144c
            java.util.List r10 = (java.util.List) r10
            java.util.List r2 = r0.f35143b
            java.util.List r2 = (java.util.List) r2
            b7.Y r4 = r0.f35142a
            p020ai.r.b(r11)
            r7 = r4
            r4 = r9
            r9 = r7
            goto Le1
        L39:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L41:
            p020ai.r.b(r11)
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Map r9 = r9.getRelationships()
            if (r9 == 0) goto L89
            java.lang.String r2 = "children"
            java.lang.Object r9 = r9.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            if (r9 == 0) goto L89
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getEntities()
            if (r9 == 0) goto L89
            int r2 = r9.length
            r4 = 0
        L61:
            if (r4 >= r2) goto L89
            r5 = r9[r4]
            java.util.Map r5 = r5.getRelationships()
            if (r5 == 0) goto L86
            java.lang.String r6 = "contents"
            java.lang.Object r5 = r5.get(r6)
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            if (r5 == 0) goto L86
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getEntities()
            if (r5 == 0) goto L86
            java.lang.Object r5 = p042bi.n.S(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            if (r5 == 0) goto L86
            r11.add(r5)
        L86:
            int r4 = r4 + 1
            goto L61
        L89:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.lang.String r2 = "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT"
            r4 = 2
            android.os.Bundle r2 = F9.f.b(r4, r2)
            com.apple.android.music.player.MediaPlaybackService r4 = r8.f35237a
            r5 = 2132017632(0x7f1401e0, float:1.9673548E38)
            java.lang.String r4 = r4.getString(r5)
            java.lang.String r5 = "android.media.browse.CONTENT_STYLE_GROUP_TITLE_HINT"
            r2.putString(r5, r4)
            java.util.Iterator r11 = r11.iterator()
            java.lang.String r4 = "iterator(...)"
            kotlin.jvm.internal.l.f(r11, r4)
            r7 = r9
            r9 = r8
            r8 = r11
            r11 = r10
            r10 = r7
        Lb1:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto Leb
            java.lang.Object r4 = r8.next()
            java.lang.String r5 = "next(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            b7.H r5 = r9.f35238b
            r0.f35142a = r9
            r6 = r11
            java.util.List r6 = (java.util.List) r6
            r0.f35143b = r6
            r6 = r10
            java.util.List r6 = (java.util.List) r6
            r0.f35144c = r6
            r0.f35145d = r2
            r0.f35146e = r8
            r0.f35149h = r3
            java.lang.Object r4 = r5.d(r4, r2, r11, r0)
            if (r4 != r1) goto Ldd
            return r1
        Ldd:
            r7 = r2
            r2 = r11
            r11 = r4
            r4 = r7
        Le1:
            z3.w r11 = (p509z3.C7059w) r11
            if (r11 == 0) goto Le8
            r10.add(r11)
        Le8:
            r11 = r2
            r2 = r4
            goto Lb1
        Leb:
            r10.size()
            return r10
    }

    public final java.lang.Object b(java.util.List r9, p150gi.c r10) {
            r8 = this;
            boolean r0 = r10 instanceof p031b7.J
            if (r0 == 0) goto L13
            r0 = r10
            b7.J r0 = (p031b7.J) r0
            int r1 = r0.f35157h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35157h = r1
            goto L18
        L13:
            b7.J r0 = new b7.J
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f35155f
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35157h
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L4c
            if (r2 == r3) goto L41
            if (r2 != r4) goto L39
            android.os.Bundle r8 = r0.f35154e
            java.util.Iterator r9 = r0.f35153d
            java.util.List r2 = r0.f35152c
            java.util.List r2 = (java.util.List) r2
            java.util.List r3 = r0.f35151b
            java.util.List r3 = (java.util.List) r3
            b7.Y r5 = r0.f35150a
            p020ai.r.b(r10)
            goto Lb9
        L39:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L41:
            java.util.List r8 = r0.f35151b
            r9 = r8
            java.util.List r9 = (java.util.List) r9
            b7.Y r8 = r0.f35150a
            p020ai.r.b(r10)
            goto L62
        L4c:
            p020ai.r.b(r10)
            java.util.Objects.toString(r9)
            r0.f35150a = r8
            r10 = r9
            java.util.List r10 = (java.util.List) r10
            r0.f35151b = r10
            r0.f35157h = r3
            java.io.Serializable r10 = r8.i(r0)
            if (r10 != r1) goto L62
            goto Lb8
        L62:
            com.apple.android.music.mediaapi.models.MediaEntity[] r10 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r10
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            if (r10 == 0) goto Lc7
            android.os.Bundle r3 = new android.os.Bundle
            r5 = 3
            r3.<init>(r5)
            java.lang.String r5 = "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT"
            r3.putInt(r5, r4)
            com.apple.android.music.player.MediaPlaybackService r5 = r8.f35237a
            r6 = 2132019301(0x7f140865, float:1.9676933E38)
            java.lang.String r5 = r5.getString(r6)
            java.lang.String r6 = "android.media.browse.CONTENT_STYLE_GROUP_TITLE_HINT"
            r3.putString(r6, r5)
            java.lang.String r5 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            r6 = 5
            r3.putInt(r5, r6)
            kotlin.jvm.internal.b r10 = D1.c.s(r10)
            r5 = r8
            r8 = r3
            r3 = r9
            r9 = r10
        L92:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto Lc7
            java.lang.Object r10 = r9.next()
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            b7.H r6 = r5.f35238b
            r0.f35150a = r5
            r7 = r3
            java.util.List r7 = (java.util.List) r7
            r0.f35151b = r7
            r7 = r2
            java.util.List r7 = (java.util.List) r7
            r0.f35152c = r7
            r0.f35153d = r9
            r0.f35154e = r8
            r0.f35157h = r4
            java.lang.Object r10 = r6.d(r10, r8, r3, r0)
            if (r10 != r1) goto Lb9
        Lb8:
            return r1
        Lb9:
            z3.w r10 = (p509z3.C7059w) r10
            if (r10 == 0) goto Lc0
            r2.add(r10)
        Lc0:
            int r10 = r2.size()
            r6 = 6
            if (r10 != r6) goto L92
        Lc7:
            r2.size()
            return r2
    }

    public final java.io.Serializable c(java.lang.String r8, java.lang.String r9, kotlin.coroutines.Continuation r10) {
            r7 = this;
            boolean r0 = r10 instanceof p031b7.K
            if (r0 == 0) goto L13
            r0 = r10
            b7.K r0 = (p031b7.K) r0
            int r1 = r0.f35163f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35163f = r1
            goto L18
        L13:
            b7.K r0 = new b7.K
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f35161d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35163f
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 != r5) goto L2f
            java.lang.String r7 = r0.f35160c
            java.lang.String[] r8 = r0.f35159b
            java.lang.String r9 = r0.f35158a
            p020ai.r.b(r10)     // Catch: java.lang.NumberFormatException -> La4
            goto L72
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            p020ai.r.b(r10)
            Gj.n r10 = new Gj.n
            java.lang.String r2 = "-"
            r10.<init>(r2)
            r2 = 2
            java.util.List r8 = r10.h(r2, r8)
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.String[] r10 = new java.lang.String[r4]
            java.lang.Object[] r8 = r8.toArray(r10)
            java.lang.String[] r8 = (java.lang.String[]) r8
            int r10 = r8.length
            if (r10 >= r2) goto L54
            return r3
        L54:
            r10 = r8[r4]     // Catch: java.lang.NumberFormatException -> La4
            int r10 = java.lang.Integer.parseInt(r10)     // Catch: java.lang.NumberFormatException -> La4
            r2 = 9
            if (r10 != r2) goto L90
            r10 = r8[r5]     // Catch: java.lang.NumberFormatException -> La4
            r0.f35158a = r9     // Catch: java.lang.NumberFormatException -> La4
            r0.f35159b = r8     // Catch: java.lang.NumberFormatException -> La4
            r0.f35160c = r10     // Catch: java.lang.NumberFormatException -> La4
            r0.f35163f = r5     // Catch: java.lang.NumberFormatException -> La4
            java.io.Serializable r7 = r7.j(r10, r0)     // Catch: java.lang.NumberFormatException -> La4
            if (r7 != r1) goto L6f
            return r1
        L6f:
            r6 = r10
            r10 = r7
            r7 = r6
        L72:
            com.apple.android.music.model.RadioStation r10 = (com.apple.android.music.model.RadioStation) r10     // Catch: java.lang.NumberFormatException -> La4
            if (r10 != 0) goto L7e
            com.apple.android.music.model.RadioStation r10 = new com.apple.android.music.model.RadioStation     // Catch: java.lang.NumberFormatException -> La4
            r10.<init>()     // Catch: java.lang.NumberFormatException -> La4
            r10.setId(r7)     // Catch: java.lang.NumberFormatException -> La4
        L7e:
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r7 = new com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder     // Catch: java.lang.NumberFormatException -> La4
            r7.<init>()     // Catch: java.lang.NumberFormatException -> La4
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r7 = r7.sourceItem(r10)     // Catch: java.lang.NumberFormatException -> La4
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider$Builder r7 = r7.playActivityFeatureName(r9)     // Catch: java.lang.NumberFormatException -> La4
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider r7 = r7.build()     // Catch: java.lang.NumberFormatException -> La4
            return r7
        L90:
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r7 = new com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder     // Catch: java.lang.NumberFormatException -> La4
            r10 = r8[r5]     // Catch: java.lang.NumberFormatException -> La4
            java.lang.String[] r10 = new java.lang.String[]{r10}     // Catch: java.lang.NumberFormatException -> La4
            r7.<init>(r10)     // Catch: java.lang.NumberFormatException -> La4
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r7 = r7.playActivityFeatureName(r9)     // Catch: java.lang.NumberFormatException -> La4
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r7 = r7.build()     // Catch: java.lang.NumberFormatException -> La4
            return r7
        La4:
            r7 = r8[r4]
            return r3
    }

    public final java.io.Serializable d(java.lang.String r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof p031b7.L
            if (r0 == 0) goto L13
            r0 = r6
            b7.L r0 = (p031b7.L) r0
            int r1 = r0.f35168e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35168e = r1
            goto L18
        L13:
            b7.L r0 = new b7.L
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f35166c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35168e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.String r5 = r0.f35165b
            b7.H r4 = r0.f35164a
            p020ai.r.b(r6)
            goto L4a
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r6)
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r6 = r4.f35240d
            b7.H r2 = r4.f35238b
            if (r6 != 0) goto L4d
            r0.f35164a = r2
            r0.f35165b = r5
            r0.f35168e = r3
            java.lang.Object r6 = r4.g(r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            r4 = r2
        L4a:
            java.util.List r6 = (java.util.List) r6
            r2 = r4
        L4d:
            r2.getClass()
            java.lang.String r4 = "title"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "response"
            kotlin.jvm.internal.l.g(r6, r4)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r4 = r6.iterator()
        L60:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L78
            java.lang.Object r6 = r4.next()
            r0 = r6
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            java.lang.String r0 = r0.getTitle()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r5)
            if (r0 == 0) goto L60
            goto L79
        L78:
            r6 = 0
        L79:
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            return r6
    }

    public final java.io.Serializable e(p150gi.c r12, java.lang.String r13, java.util.List r14) {
            r11 = this;
            boolean r0 = r12 instanceof p031b7.M
            if (r0 == 0) goto L13
            r0 = r12
            b7.M r0 = (p031b7.M) r0
            int r1 = r0.f35178k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35178k = r1
            goto L18
        L13:
            b7.M r0 = new b7.M
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.f35176h
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35178k
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L5c
            if (r2 == r6) goto L51
            if (r2 == r5) goto L47
            if (r2 != r4) goto L3f
            int r11 = r0.f35175g
            int r13 = r0.f35174f
            com.apple.android.music.mediaapi.models.MediaEntity[] r14 = r0.f35173e
            android.os.Bundle r2 = r0.f35172d
            java.util.ArrayList r3 = r0.f35171c
            java.util.List r5 = r0.f35170b
            java.util.List r5 = (java.util.List) r5
            b7.Y r7 = r0.f35169a
            p020ai.r.b(r12)
            goto L10e
        L3f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L47:
            java.util.List r11 = r0.f35170b
            java.util.List r11 = (java.util.List) r11
            b7.Y r13 = r0.f35169a
            p020ai.r.b(r12)
            goto L9d
        L51:
            java.util.List r11 = r0.f35170b
            r14 = r11
            java.util.List r14 = (java.util.List) r14
            b7.Y r11 = r0.f35169a
            p020ai.r.b(r12)
            goto L75
        L5c:
            p020ai.r.b(r12)
            java.util.Objects.toString(r14)
            z9.b r12 = p515z9.b.f87289a
            r0.f35169a = r11
            r2 = r14
            java.util.List r2 = (java.util.List) r2
            r0.f35170b = r2
            r0.f35178k = r6
            java.lang.Object r12 = r12.c(r13, r0)
            if (r12 != r1) goto L75
            goto L109
        L75:
            z9.b$b r12 = (p515z9.b.C0923b) r12
            if (r12 == 0) goto Lc6
            r12.toString()
            w9.a r13 = E.a.h()
            java.lang.String r12 = r12.f87296b
            if (r12 != 0) goto L86
            java.lang.String r12 = ""
        L86:
            bi.y r2 = p042bi.y.f36259a
            r0.f35169a = r11
            r7 = r14
            java.util.List r7 = (java.util.List) r7
            r0.f35170b = r7
            r0.f35178k = r5
            w9.Q r13 = (p455w9.Q) r13
            java.lang.Object r12 = r13.o0(r0, r12, r2)
            if (r12 != r1) goto L9b
            goto L109
        L9b:
            r13 = r11
            r11 = r14
        L9d:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r12 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r12
            if (r12 == 0) goto Lc4
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r12.getData()
            if (r12 == 0) goto Lc4
            java.lang.Object r12 = p042bi.n.W(r3, r12)
            com.apple.android.music.mediaapi.models.MediaEntity r12 = (com.apple.android.music.mediaapi.models.MediaEntity) r12
            if (r12 == 0) goto Lc4
            java.util.Map r12 = r12.getRelationships()
            if (r12 == 0) goto Lc4
            java.lang.String r14 = "contents"
            java.lang.Object r12 = r12.get(r14)
            com.apple.android.music.mediaapi.models.internals.Relationship r12 = (com.apple.android.music.mediaapi.models.internals.Relationship) r12
            if (r12 == 0) goto Lc4
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r12.getEntities()
            goto Lc9
        Lc4:
            r14 = r11
            r11 = r13
        Lc6:
            r12 = 0
            r13 = r11
            r11 = r14
        Lc9:
            if (r12 == 0) goto Ld4
            int r14 = r12.length
            if (r14 != 0) goto Ld4
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            return r11
        Ld4:
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.lang.String r2 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            r5 = 5
            android.os.Bundle r2 = F9.f.b(r5, r2)
            if (r12 == 0) goto L11c
            int r5 = r12.length
            r7 = r5
            r5 = r11
            r11 = r7
            r7 = r14
            r14 = r12
            r12 = r7
            r7 = r13
        Lea:
            if (r3 >= r11) goto L11b
            r13 = r14[r3]
            b7.H r8 = r7.f35238b
            r0.f35169a = r7
            r9 = r5
            java.util.List r9 = (java.util.List) r9
            r0.f35170b = r9
            r0.f35171c = r12
            r0.f35172d = r2
            r0.f35173e = r14
            r0.f35174f = r3
            r0.f35175g = r11
            r0.f35178k = r4
            java.lang.Object r13 = r8.d(r13, r2, r5, r0)
            if (r13 != r1) goto L10a
        L109:
            return r1
        L10a:
            r10 = r3
            r3 = r12
            r12 = r13
            r13 = r10
        L10e:
            z3.w r12 = (p509z3.C7059w) r12
            if (r12 == 0) goto L115
            r3.add(r12)
        L115:
            int r12 = r13 + 1
            r10 = r3
            r3 = r12
            r12 = r10
            goto Lea
        L11b:
            return r12
        L11c:
            return r14
    }

    public final java.io.Serializable f(java.util.List r21, p150gi.c r22) {
            r20 = this;
            r0 = r20
            r1 = r22
            boolean r2 = r1 instanceof p031b7.N
            if (r2 == 0) goto L17
            r2 = r1
            b7.N r2 = (p031b7.N) r2
            int r3 = r2.f35188k
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f35188k = r3
            goto L1c
        L17:
            b7.N r2 = new b7.N
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.f35186h
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f35188k
            r5 = 1
            java.lang.String r7 = "grouping"
            java.lang.String r8 = "auto"
            java.lang.String r9 = "platform"
            r10 = 3
            r11 = 2
            if (r4 == 0) goto L7c
            if (r4 == r5) goto L6a
            if (r4 == r11) goto L55
            if (r4 != r10) goto L4d
            int r0 = r2.f35185g
            int r4 = r2.f35184f
            java.util.ArrayList r7 = r2.f35183e
            com.apple.android.music.mediaapi.models.MediaEntity[] r13 = r2.f35182d
            java.util.ArrayList r14 = r2.f35181c
            java.util.List r15 = r2.f35180b
            java.util.List r15 = (java.util.List) r15
            b7.Y r6 = r2.f35179a
            p020ai.r.b(r1)
            r17 = r8
            r18 = r9
            r9 = r10
            goto L22d
        L4d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L55:
            int r0 = r2.f35185g
            int r4 = r2.f35184f
            java.util.ArrayList r6 = r2.f35183e
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r2.f35182d
            java.util.ArrayList r13 = r2.f35181c
            java.util.List r14 = r2.f35180b
            java.util.List r14 = (java.util.List) r14
            b7.Y r15 = r2.f35179a
            p020ai.r.b(r1)
            goto L160
        L6a:
            java.util.ArrayList r0 = r2.f35181c
            java.util.List r4 = r2.f35180b
            java.util.List r4 = (java.util.List) r4
            b7.Y r6 = r2.f35179a
            p020ai.r.b(r1)
            r19 = r1
            r1 = r0
            r0 = r6
            r6 = r19
            goto Lb7
        L7c:
            p020ai.r.b(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.Object r4 = p042bi.v.l0(r21)
            java.lang.String r4 = (java.lang.String) r4
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r9, r8)
            kotlin.Pair r13 = new kotlin.Pair
            java.lang.String r14 = "include"
            r13.<init>(r14, r7)
            kotlin.Pair[] r6 = new kotlin.Pair[]{r6, r13}
            java.util.LinkedHashMap r6 = p042bi.H.t(r6)
            r2.f35179a = r0
            r13 = r21
            java.util.List r13 = (java.util.List) r13
            r2.f35180b = r13
            r2.f35181c = r1
            r2.f35188k = r5
            w9.a r13 = r0.f35239c
            java.lang.Object r4 = r13.d0(r2, r4, r6)
            if (r4 != r3) goto Lb4
            goto L229
        Lb4:
            r6 = r4
            r4 = r21
        Lb7:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
            java.util.Objects.toString(r4)
            if (r6 == 0) goto Le7
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getData()
            if (r6 == 0) goto Le7
            java.lang.Object r6 = p042bi.n.S(r6)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            if (r6 == 0) goto Le7
            java.util.Map r6 = r6.getRelationships()
            if (r6 == 0) goto Le7
            java.lang.Object r6 = r6.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
            if (r6 == 0) goto Le7
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
            if (r6 == 0) goto Le7
            java.lang.Object r6 = p042bi.n.S(r6)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            goto Le8
        Le7:
            r6 = 0
        Le8:
            if (r6 == 0) goto L107
            java.util.Map r6 = r6.getRelationships()
            if (r6 == 0) goto L107
            java.lang.String r7 = "tabs"
            java.lang.Object r6 = r6.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
            if (r6 == 0) goto L107
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
            if (r6 == 0) goto L107
            java.lang.Object r6 = p042bi.n.S(r6)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            goto L108
        L107:
            r6 = 0
        L108:
            if (r6 == 0) goto L251
            java.util.Map r6 = r6.getRelationships()
            if (r6 == 0) goto L251
            java.lang.String r7 = "children"
            java.lang.Object r6 = r6.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
            if (r6 == 0) goto L251
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
            if (r6 == 0) goto L251
            int r7 = r6.length
            r15 = r0
            r13 = r1
            r14 = r4
            r0 = r7
            r4 = 0
            r7 = r6
        L127:
            if (r4 >= r0) goto L24c
            r1 = r7[r4]
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.String r1 = r1.getId()
            if (r1 == 0) goto L176
            w9.a r12 = r15.f35239c
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r9, r8)
            kotlin.Pair[] r10 = new kotlin.Pair[]{r10}
            java.util.LinkedHashMap r10 = p042bi.H.t(r10)
            r2.f35179a = r15
            r5 = r14
            java.util.List r5 = (java.util.List) r5
            r2.f35180b = r5
            r2.f35181c = r13
            r2.f35182d = r7
            r2.f35183e = r6
            r2.f35184f = r4
            r2.f35185g = r0
            r2.f35188k = r11
            java.lang.Object r1 = r12.o0(r2, r1, r10)
            if (r1 != r3) goto L160
            goto L229
        L160:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            if (r1 == 0) goto L176
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getData()
            if (r1 == 0) goto L176
            java.lang.Object r1 = p042bi.n.S(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            r19 = r13
            r13 = r7
            r7 = r19
            goto L17a
        L176:
            r1 = r13
            r13 = r7
            r7 = r1
            r1 = 0
        L17a:
            kotlin.jvm.internal.F r5 = new kotlin.jvm.internal.F
            r5.<init>()
            android.os.Bundle r10 = new android.os.Bundle
            r10.<init>()
            r5.f62969a = r10
            if (r1 == 0) goto L1f5
            java.util.Map r10 = r1.getRelationships()
            if (r10 == 0) goto L1f5
            java.lang.String r12 = "contents"
            java.lang.Object r10 = r10.get(r12)
            com.apple.android.music.mediaapi.models.internals.Relationship r10 = (com.apple.android.music.mediaapi.models.internals.Relationship) r10
            if (r10 == 0) goto L1f5
            com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r10.getEntities()
            if (r10 == 0) goto L1f5
            int r12 = r10.length
            r11 = 0
        L1a0:
            if (r11 >= r12) goto L1f5
            r20 = r1
            r1 = r10[r11]
            r15.getClass()
            r17 = r8
            int r8 = r1.getContentType()
            r18 = r9
            r9 = 1
            if (r8 == r9) goto L1d3
            r9 = 2
            if (r8 == r9) goto L1d0
            r9 = 3
            if (r8 == r9) goto L1d3
            r9 = 4
            if (r8 == r9) goto L1d3
            r9 = 5
            if (r8 == r9) goto L1d3
            r9 = 9
            if (r8 == r9) goto L1d3
            r9 = 14
            if (r8 == r9) goto L1d0
            r9 = 27
            if (r8 == r9) goto L1d0
            r9 = 42
            if (r8 == r9) goto L1d3
        L1d0:
            r21 = r10
            goto L1ea
        L1d3:
            java.lang.String r8 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            r9 = 5
            android.os.Bundle r8 = F9.f.b(r9, r8)
            java.lang.String r9 = "android.media.browse.CONTENT_STYLE_GROUP_TITLE_HINT"
            r21 = r10
            java.lang.String r10 = r20.getEditorialTitle()
            r8.putString(r9, r10)
            r5.f62969a = r8
            r6.add(r1)
        L1ea:
            int r11 = r11 + 1
            r1 = r20
            r10 = r21
            r8 = r17
            r9 = r18
            goto L1a0
        L1f5:
            r20 = r1
            r17 = r8
            r18 = r9
            if (r20 == 0) goto L200
            r20.getEditorialTitle()
        L200:
            r6.size()
            boolean r1 = r6.isEmpty()
            if (r1 != 0) goto L239
            b7.H r1 = r15.f35238b
            T r5 = r5.f62969a
            android.os.Bundle r5 = (android.os.Bundle) r5
            r2.f35179a = r15
            r8 = r14
            java.util.List r8 = (java.util.List) r8
            r2.f35180b = r8
            r2.f35181c = r7
            r2.f35182d = r13
            r2.f35183e = r7
            r2.f35184f = r4
            r2.f35185g = r0
            r9 = 3
            r2.f35188k = r9
            java.io.Serializable r1 = r1.c(r6, r5, r14, r2)
            if (r1 != r3) goto L22a
        L229:
            return r3
        L22a:
            r6 = r15
            r15 = r14
            r14 = r7
        L22d:
            java.util.Collection r1 = (java.util.Collection) r1
            r7.addAll(r1)
            r7 = r13
            r13 = r14
            r14 = r15
            r15 = r6
        L236:
            r16 = 1
            goto L240
        L239:
            r9 = 3
            r16 = r13
            r13 = r7
            r7 = r16
            goto L236
        L240:
            int r4 = r4 + 1
            r10 = r9
            r5 = r16
            r8 = r17
            r9 = r18
            r11 = 2
            goto L127
        L24c:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            r1 = r13
            r4 = r14
            goto L252
        L251:
            r12 = 0
        L252:
            if (r12 != 0) goto L25a
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
        L25a:
            r1.size()
            java.util.Objects.toString(r4)
            return r1
    }

    public final java.lang.Object g(p150gi.c r5) {
            r4 = this;
            boolean r0 = r5 instanceof p031b7.O
            if (r0 == 0) goto L13
            r0 = r5
            b7.O r0 = (p031b7.O) r0
            int r1 = r0.f35193e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35193e = r1
            goto L18
        L13:
            b7.O r0 = new b7.O
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f35191c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35193e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            b7.Y r4 = r0.f35190b
            b7.Y r0 = r0.f35189a
            p020ai.r.b(r5)
            goto L54
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r5)
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r5 = r4.f35240d
            java.util.Collection r5 = (java.util.Collection) r5
            if (r5 == 0) goto L42
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L59
        L42:
            r0.f35189a = r4
            r0.f35190b = r4
            r0.f35193e = r3
            b7.H r5 = r4.f35238b
            java.lang.String r2 = "radio"
            java.io.Serializable r5 = r5.g(r2, r0)
            if (r5 != r1) goto L53
            return r1
        L53:
            r0 = r4
        L54:
            java.util.List r5 = (java.util.List) r5
            r4.f35240d = r5
            r4 = r0
        L59:
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r4 = r4.f35240d
            if (r4 != 0) goto L5f
            bi.x r4 = p042bi.x.f36258a
        L5f:
            return r4
    }

    public final java.io.Serializable h(p150gi.c r6) {
            r5 = this;
            boolean r0 = r6 instanceof p031b7.P
            if (r0 == 0) goto L13
            r0 = r6
            b7.P r0 = (p031b7.P) r0
            int r1 = r0.f35196c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35196c = r1
            goto L18
        L13:
            b7.P r0 = new b7.P
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f35194a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35196c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L4c
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p020ai.r.b(r6)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r2 = "platform"
            java.lang.String r4 = "auto"
            r6.<init>(r2, r4)
            java.util.Map r6 = p042bi.G.o(r6)
            r0.f35196c = r3
            w9.a r5 = r5.f35239c
            java.lang.String r2 = "radio"
            java.lang.Object r6 = r5.w(r0, r2, r6)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
            r5 = 0
            if (r6 == 0) goto Lc0
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getData()
            if (r6 == 0) goto Lc0
            java.lang.Object r6 = p042bi.n.W(r5, r6)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            if (r6 == 0) goto Lc0
            java.util.Map r6 = r6.getRelationships()
            if (r6 == 0) goto Lc0
            java.lang.String r0 = "tabs"
            java.lang.Object r6 = r6.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
            if (r6 == 0) goto Lc0
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
            if (r6 == 0) goto Lc0
            java.lang.Object r6 = p042bi.n.W(r5, r6)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            if (r6 == 0) goto Lc0
            java.util.Map r6 = r6.getRelationships()
            if (r6 == 0) goto Lc0
            java.lang.String r0 = "children"
            java.lang.Object r6 = r6.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
            if (r6 == 0) goto Lc0
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
            if (r6 == 0) goto Lc0
            int r0 = r6.length
            r1 = r5
        L95:
            r2 = 0
            if (r1 >= r0) goto Lb1
            r3 = r6[r1]
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto La4
            java.lang.String r2 = r4.getEditorialElementKind()
        La4:
            java.lang.String r4 = "391"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 == 0) goto Lae
            r2 = r3
            goto Lb1
        Lae:
            int r1 = r1 + 1
            goto L95
        Lb1:
            if (r2 == 0) goto Lc0
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r2.getAttributes()
            if (r6 == 0) goto Lc0
            com.apple.android.music.mediaapi.models.Link[] r6 = r6.getLinks()
            if (r6 == 0) goto Lc0
            return r6
        Lc0:
            com.apple.android.music.mediaapi.models.Link[] r5 = new com.apple.android.music.mediaapi.models.Link[r5]
            return r5
    }

    public final java.io.Serializable i(p150gi.c r5) {
            r4 = this;
            boolean r0 = r5 instanceof p031b7.Q
            if (r0 == 0) goto L13
            r0 = r5
            b7.Q r0 = (p031b7.Q) r0
            int r1 = r0.f35199c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35199c = r1
            goto L18
        L13:
            b7.Q r0 = new b7.Q
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f35197a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35199c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L3f
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            r0.f35199c = r3
            bi.y r5 = p042bi.y.f36259a
            w9.a r4 = r4.f35239c
            java.lang.Object r5 = r4.d(r5, r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            if (r5 == 0) goto L4f
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r5.getData()
            if (r4 == 0) goto L4f
            int r4 = r4.length
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r4)
        L4f:
            if (r5 == 0) goto L56
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r5.getData()
            return r4
        L56:
            r4 = 0
            return r4
    }

    public final java.io.Serializable j(java.lang.String r6, p150gi.c r7) {
            r5 = this;
            boolean r0 = r7 instanceof p031b7.S
            if (r0 == 0) goto L13
            r0 = r7
            b7.S r0 = (p031b7.S) r0
            int r1 = r0.f35202c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35202c = r1
            goto L18
        L13:
            b7.S r0 = new b7.S
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f35200a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35202c
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L28
            goto L44
        L28:
            r5 = move-exception
            goto L66
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            p020ai.r.b(r7)
            w9.a r5 = r5.f35239c     // Catch: java.lang.Exception -> L28
            r0.f35202c = r3     // Catch: java.lang.Exception -> L28
            bi.y r7 = p042bi.y.f36259a     // Catch: java.lang.Exception -> L28
            java.lang.String r2 = "stations"
            java.lang.Object r7 = r5.b0(r0, r2, r6, r7)     // Catch: java.lang.Exception -> L28
            if (r7 != r1) goto L44
            return r1
        L44:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7     // Catch: java.lang.Exception -> L28
            if (r7 == 0) goto L55
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r7.getData()     // Catch: java.lang.Exception -> L28
            if (r5 == 0) goto L55
            java.lang.Object r5 = p042bi.n.S(r5)     // Catch: java.lang.Exception -> L28
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5     // Catch: java.lang.Exception -> L28
            goto L56
        L55:
            r5 = r4
        L56:
            if (r5 == 0) goto L5d
            com.apple.android.music.model.CollectionItemView r5 = r5.toCollectionItemView(r4)     // Catch: java.lang.Exception -> L28
            goto L5e
        L5d:
            r5 = r4
        L5e:
            boolean r6 = r5 instanceof com.apple.android.music.model.RadioStation     // Catch: java.lang.Exception -> L28
            if (r6 == 0) goto L65
            com.apple.android.music.model.RadioStation r5 = (com.apple.android.music.model.RadioStation) r5     // Catch: java.lang.Exception -> L28
            return r5
        L65:
            return r4
        L66:
            r5.getMessage()
            return r4
    }

    public final java.io.Serializable k(com.apple.android.music.mediaapi.models.MediaEntity r7, p150gi.c r8) {
            r6 = this;
            boolean r0 = r8 instanceof p031b7.T
            if (r0 == 0) goto L13
            r0 = r8
            b7.T r0 = (p031b7.T) r0
            int r1 = r0.f35206d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35206d = r1
            goto L18
        L13:
            b7.T r0 = new b7.T
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f35204b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35206d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            java.util.ArrayList r6 = r0.f35203a
            p020ai.r.b(r8)
            goto L79
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            p020ai.r.b(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            if (r7 == 0) goto La6
            java.util.Map r7 = r7.getRelationships()
            if (r7 == 0) goto La6
            java.lang.String r2 = "room"
            java.lang.Object r7 = r7.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r7 = (com.apple.android.music.mediaapi.models.internals.Relationship) r7
            if (r7 == 0) goto La6
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getEntities()
            if (r7 == 0) goto La6
            java.lang.Object r7 = p042bi.n.S(r7)
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            if (r7 == 0) goto L5f
            java.lang.String r7 = r7.getId()
            goto L60
        L5f:
            r7 = r3
        L60:
            if (r7 == 0) goto La6
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r0.f35203a = r8
            r0.f35206d = r4
            w9.a r6 = r6.f35239c
            java.lang.String r4 = "auto"
            java.lang.Object r6 = r6.R(r7, r4, r2, r0)
            if (r6 != r1) goto L76
            return r1
        L76:
            r5 = r8
            r8 = r6
            r6 = r5
        L79:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            if (r8 == 0) goto L8a
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r8.getData()
            if (r7 == 0) goto L8a
            java.lang.Object r7 = p042bi.n.S(r7)
            r3 = r7
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
        L8a:
            if (r3 == 0) goto La5
            java.util.Map r7 = r3.getRelationships()
            if (r7 == 0) goto La5
            java.lang.String r8 = "contents"
            java.lang.Object r7 = r7.get(r8)
            com.apple.android.music.mediaapi.models.internals.Relationship r7 = (com.apple.android.music.mediaapi.models.internals.Relationship) r7
            if (r7 == 0) goto La5
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getEntities()
            if (r7 == 0) goto La5
            p042bi.s.E(r6, r7)
        La5:
            return r6
        La6:
            return r8
    }

    public final java.lang.Object l(java.util.List r11, int r12, java.lang.String r13, p150gi.c r14) {
            r10 = this;
            boolean r0 = r14 instanceof p031b7.U
            if (r0 == 0) goto L13
            r0 = r14
            b7.U r0 = (p031b7.U) r0
            int r1 = r0.f35213g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35213g = r1
            goto L18
        L13:
            b7.U r0 = new b7.U
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.f35211e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35213g
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L50
            if (r2 == r5) goto L43
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            p020ai.r.b(r14)
            return r14
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            android.os.Bundle r10 = r0.f35210d
            java.util.List r11 = r0.f35208b
            java.util.List r11 = (java.util.List) r11
            b7.Y r12 = r0.f35207a
            p020ai.r.b(r14)
            r2 = r10
        L41:
            r3 = r11
            goto L98
        L43:
            java.lang.String r13 = r0.f35209c
            java.util.List r10 = r0.f35208b
            r11 = r10
            java.util.List r11 = (java.util.List) r11
            b7.Y r10 = r0.f35207a
            p020ai.r.b(r14)
            goto L70
        L50:
            p020ai.r.b(r14)
            java.util.Objects.toString(r11)
            int r14 = r11.size()
            int r12 = r12 + r5
            if (r14 > r12) goto Le7
            r0.f35207a = r10
            r12 = r11
            java.util.List r12 = (java.util.List) r12
            r0.f35208b = r12
            r0.f35209c = r13
            r0.f35213g = r5
            java.io.Serializable r14 = r10.d(r13, r0)
            if (r14 != r1) goto L70
            goto Lef
        L70:
            com.apple.android.music.mediaapi.models.MediaEntity r14 = (com.apple.android.music.mediaapi.models.MediaEntity) r14
            java.lang.String r12 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            r2 = 5
            android.os.Bundle r12 = F9.f.b(r2, r12)
            if (r14 != 0) goto L81
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            return r10
        L81:
            r0.f35207a = r10
            r2 = r11
            java.util.List r2 = (java.util.List) r2
            r0.f35208b = r2
            r0.f35209c = r13
            r0.f35210d = r12
            r0.f35213g = r4
            java.io.Serializable r14 = r10.k(r14, r0)
            if (r14 != r1) goto L95
            goto Lef
        L95:
            r2 = r12
            r12 = r10
            goto L41
        L98:
            java.util.ArrayList r14 = (java.util.ArrayList) r14
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r11 = r14.iterator()
        La3:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto Le3
            java.lang.Object r13 = r11.next()
            com.apple.android.music.mediaapi.models.MediaEntity r13 = (com.apple.android.music.mediaapi.models.MediaEntity) r13
            java.lang.String r14 = r13.getUrl()
            java.lang.String r0 = "com.apple.android.music.CONTENT_BROWSABLE_URL"
            r2.putString(r0, r14)
            b7.H r14 = r12.f35238b
            java.lang.String r4 = r13.getId()
            java.lang.String r5 = r13.getTitle()
            java.lang.String r13 = r13.getImageUrl()
            b7.H r0 = r12.f35238b
            r0.getClass()
            r0 = 150(0x96, float:2.1E-43)
            android.net.Uri r13 = p031b7.H.b(r0, r0, r13)
            java.lang.String r9 = java.lang.String.valueOf(r13)
            r14.getClass()
            r6 = 2
            r7 = 2
            r8 = 0
            z3.w r13 = p031b7.H.e(r2, r3, r4, r5, r6, r7, r8, r9)
            r10.add(r13)
            goto La3
        Le3:
            r10.size()
            return r10
        Le7:
            r0.f35213g = r3
            java.io.Serializable r10 = r10.f(r11, r0)
            if (r10 != r1) goto Lf0
        Lef:
            return r1
        Lf0:
            return r10
    }

    public final java.io.Serializable m(p150gi.c r9, java.lang.String r10, java.util.List r11) {
            r8 = this;
            boolean r0 = r9 instanceof p031b7.V
            if (r0 == 0) goto L13
            r0 = r9
            b7.V r0 = (p031b7.V) r0
            int r1 = r0.f35220g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35220g = r1
            goto L18
        L13:
            b7.V r0 = new b7.V
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f35218e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35220g
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L59
            if (r2 == r5) goto L4a
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r8 = r0.f35214a
            java.lang.String r8 = (java.lang.String) r8
            p020ai.r.b(r9)
            goto Lb3
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            android.os.Bundle r8 = r0.f35217d
            java.lang.String r10 = r0.f35216c
            java.util.List r11 = r0.f35215b
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r2 = r0.f35214a
            b7.Y r2 = (p031b7.Y) r2
            p020ai.r.b(r9)
            goto L9d
        L4a:
            java.lang.String r10 = r0.f35216c
            java.util.List r8 = r0.f35215b
            r11 = r8
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r8 = r0.f35214a
            b7.Y r8 = (p031b7.Y) r8
            p020ai.r.b(r9)
            goto L6e
        L59:
            p020ai.r.b(r9)
            r0.f35214a = r8
            r9 = r11
            java.util.List r9 = (java.util.List) r9
            r0.f35215b = r9
            r0.f35216c = r10
            r0.f35220g = r5
            java.io.Serializable r9 = r8.d(r10, r0)
            if (r9 != r1) goto L6e
            goto Lb2
        L6e:
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            java.util.Objects.toString(r9)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r5 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            r6 = 5
            r2.putInt(r5, r6)
            if (r9 != 0) goto L86
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            return r8
        L86:
            r0.f35214a = r8
            r5 = r11
            java.util.List r5 = (java.util.List) r5
            r0.f35215b = r5
            r0.f35216c = r10
            r0.f35217d = r2
            r0.f35220g = r4
            java.io.Serializable r9 = r8.k(r9, r0)
            if (r9 != r1) goto L9a
            goto Lb2
        L9a:
            r7 = r2
            r2 = r8
            r8 = r7
        L9d:
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            b7.H r2 = r2.f35238b
            r0.f35214a = r10
            r10 = 0
            r0.f35215b = r10
            r0.f35216c = r10
            r0.f35217d = r10
            r0.f35220g = r3
            java.io.Serializable r9 = r2.c(r9, r8, r11, r0)
            if (r9 != r1) goto Lb3
        Lb2:
            return r1
        Lb3:
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            r9.size()
            return r9
    }

    public final java.lang.Object n(int r22, p150gi.c r23, java.util.List r24) {
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r23
            r3 = r24
            boolean r4 = r2 instanceof p031b7.W
            if (r4 == 0) goto L1b
            r4 = r2
            b7.W r4 = (p031b7.W) r4
            int r5 = r4.f35229j
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.f35229j = r5
            goto L20
        L1b:
            b7.W r4 = new b7.W
            r4.<init>(r0, r2)
        L20:
            java.lang.Object r2 = r4.f35227g
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f35229j
            r7 = 2132019283(0x7f140853, float:1.9676897E38)
            r8 = 2132019284(0x7f140854, float:1.9676899E38)
            r10 = 488(0x1e8, float:6.84E-43)
            r11 = 332(0x14c, float:4.65E-43)
            switch(r6) {
                case 0: goto L77;
                case 1: goto L60;
                case 2: goto L4b;
                case 3: goto L47;
                case 4: goto L43;
                case 5: goto L3f;
                case 6: goto L3b;
                default: goto L33;
            }
        L33:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3b:
            p020ai.r.b(r2)
            return r2
        L3f:
            p020ai.r.b(r2)
            return r2
        L43:
            p020ai.r.b(r2)
            return r2
        L47:
            p020ai.r.b(r2)
            return r2
        L4b:
            java.util.ArrayList r0 = r4.f35226f
            java.util.Iterator r1 = r4.f35225e
            java.util.Collection r3 = r4.f35224d
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.ArrayList r6 = r4.f35223c
            java.util.List r12 = r4.f35222b
            java.util.List r12 = (java.util.List) r12
            b7.Y r13 = r4.f35221a
            p020ai.r.b(r2)
            goto L156
        L60:
            java.util.Collection r0 = r4.f35224d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.ArrayList r1 = r4.f35223c
            java.util.List r3 = r4.f35222b
            java.util.List r3 = (java.util.List) r3
            b7.Y r6 = r4.f35221a
            p020ai.r.b(r2)
            r20 = r1
            r1 = r0
            r0 = r6
            r6 = r2
            r2 = r20
            goto La0
        L77:
            p020ai.r.b(r2)
            java.util.Objects.toString(r3)
            int r2 = r3.size()
            if (r1 < r2) goto L1d8
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4.f35221a = r0
            r2 = r3
            java.util.List r2 = (java.util.List) r2
            r4.f35222b = r2
            r4.f35223c = r1
            r4.f35224d = r1
            r2 = 1
            r4.f35229j = r2
            java.lang.Object r2 = r0.g(r4)
            if (r2 != r5) goto L9e
            goto L24c
        L9e:
            r6 = r2
            r2 = r1
        La0:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.Iterator r6 = r6.iterator()
        Lab:
            boolean r13 = r6.hasNext()
            if (r13 == 0) goto Le7
            java.lang.Object r13 = r6.next()
            r14 = r13
            com.apple.android.music.mediaapi.models.MediaEntity r14 = (com.apple.android.music.mediaapi.models.MediaEntity) r14
            java.lang.Integer r15 = new java.lang.Integer
            r15.<init>(r11)
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r10)
            java.lang.Integer[] r9 = new java.lang.Integer[]{r15, r9}
            java.util.List r9 = p042bi.o.t(r9)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.lang.String r14 = r14.getKind()
            if (r14 == 0) goto Ldc
            int r14 = java.lang.Integer.parseInt(r14)
            java.lang.Integer r15 = new java.lang.Integer
            r15.<init>(r14)
            goto Ldd
        Ldc:
            r15 = 0
        Ldd:
            boolean r9 = p042bi.v.T(r9, r15)
            if (r9 == 0) goto Lab
            r12.add(r13)
            goto Lab
        Le7:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r9 = r12.iterator()
            r13 = r3
            r3 = r6
            r6 = r2
            r2 = r0
            r0 = r1
            r1 = r9
        Lf6:
            boolean r9 = r1.hasNext()
            if (r9 == 0) goto L15e
            java.lang.Object r9 = r1.next()
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            r4.f35221a = r2
            r12 = r13
            java.util.List r12 = (java.util.List) r12
            r4.f35222b = r12
            r4.f35223c = r6
            r12 = r3
            java.util.Collection r12 = (java.util.Collection) r12
            r4.f35224d = r12
            r4.f35225e = r1
            r4.f35226f = r0
            r12 = 2
            r4.f35229j = r12
            r2.getClass()
            r9.getKind()
            java.util.Objects.toString(r13)
            java.lang.String r12 = r9.getKind()
            if (r12 == 0) goto L130
            int r12 = java.lang.Integer.parseInt(r12)
            java.lang.Integer r14 = new java.lang.Integer
            r14.<init>(r12)
            goto L131
        L130:
            r14 = 0
        L131:
            if (r14 != 0) goto L134
            goto L13f
        L134:
            int r12 = r14.intValue()
            if (r12 != r11) goto L13f
            java.lang.Object r9 = r2.b(r13, r4)
            goto L14f
        L13f:
            if (r14 != 0) goto L142
            goto L14d
        L142:
            int r12 = r14.intValue()
            if (r12 != r10) goto L14d
            java.lang.Object r9 = r2.a(r9, r13, r4)
            goto L14f
        L14d:
            bi.x r9 = p042bi.x.f36258a
        L14f:
            if (r9 != r5) goto L153
            goto L24c
        L153:
            r12 = r13
            r13 = r2
            r2 = r9
        L156:
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            p042bi.s.D(r2, r3)
            r2 = r13
            r13 = r12
            goto Lf6
        L15e:
            java.util.List r3 = (java.util.List) r3
            java.util.Collection r3 = (java.util.Collection) r3
            r0.addAll(r3)
            r6.size()
            r2.getClass()
            java.util.Objects.toString(r13)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.apple.android.music.player.MediaPlaybackService r1 = r2.f35237a
            r3 = 2132017689(0x7f140219, float:1.9673664E38)
            java.lang.String r15 = r1.getString(r3)
            b7.H r2 = r2.f35238b
            r2.getClass()
            r12 = 0
            java.lang.String r14 = "audio_on_demand"
            r16 = 2
            r17 = 2
            r18 = 0
            r19 = 0
            z3.w r3 = p031b7.H.e(r12, r13, r14, r15, r16, r17, r18, r19)
            r0.add(r3)
            r3 = 2132019278(0x7f14084e, float:1.9676886E38)
            java.lang.String r15 = r1.getString(r3)
            r2.getClass()
            java.lang.String r14 = "radio_by_genres"
            r16 = 1
            r17 = 1
            z3.w r3 = p031b7.H.e(r12, r13, r14, r15, r16, r17, r18, r19)
            r0.add(r3)
            java.lang.String r15 = r1.getString(r8)
            r2.getClass()
            java.lang.String r14 = "radio_local_broadcasters"
            r16 = 2
            r17 = 2
            z3.w r3 = p031b7.H.e(r12, r13, r14, r15, r16, r17, r18, r19)
            r0.add(r3)
            java.lang.String r15 = r1.getString(r7)
            r2.getClass()
            java.lang.String r14 = "radio_international_broadcasters"
            z3.w r1 = p031b7.H.e(r12, r13, r14, r15, r16, r17, r18, r19)
            r0.add(r1)
            r0.size()
            r6.addAll(r0)
            r6.size()
            return r6
        L1d8:
            java.lang.Object r2 = r3.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            int r6 = r2.hashCode()
            com.apple.android.music.player.MediaPlaybackService r9 = r0.f35237a
            java.lang.String r10 = "getString(...)"
            switch(r6) {
                case -679866339: goto L22e;
                case 238719874: goto L218;
                case 801336794: goto L1fd;
                case 1422616820: goto L1ea;
                default: goto L1e9;
            }
        L1e9:
            goto L236
        L1ea:
            java.lang.String r6 = "radio_by_genres"
            boolean r2 = r2.equals(r6)
            if (r2 == 0) goto L236
            r2 = 3
            r4.f35229j = r2
            java.lang.Object r0 = r0.o(r1, r4, r3)
            if (r0 != r5) goto L1fc
            goto L24c
        L1fc:
            return r0
        L1fd:
            java.lang.String r1 = "radio_international_broadcasters"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L206
            goto L236
        L206:
            java.lang.String r1 = r9.getString(r7)
            kotlin.jvm.internal.l.f(r1, r10)
            r2 = 6
            r4.f35229j = r2
            java.io.Serializable r0 = r0.m(r4, r1, r3)
            if (r0 != r5) goto L217
            goto L24c
        L217:
            return r0
        L218:
            java.lang.String r6 = "audio_on_demand"
            boolean r2 = r2.equals(r6)
            if (r2 != 0) goto L221
            goto L236
        L221:
            r2 = 4
            r4.f35229j = r2
            java.lang.String r2 = "All Shows"
            java.lang.Object r0 = r0.l(r3, r1, r2, r4)
            if (r0 != r5) goto L22d
            goto L24c
        L22d:
            return r0
        L22e:
            java.lang.String r1 = "radio_local_broadcasters"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L23c
        L236:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
        L23c:
            java.lang.String r1 = r9.getString(r8)
            kotlin.jvm.internal.l.f(r1, r10)
            r2 = 5
            r4.f35229j = r2
            java.io.Serializable r0 = r0.m(r4, r1, r3)
            if (r0 != r5) goto L24d
        L24c:
            return r5
        L24d:
            return r0
    }

    public final java.lang.Object o(int r26, p150gi.c r27, java.util.List r28) {
            r25 = this;
            r0 = r25
            r1 = r27
            r2 = 1
            boolean r3 = r1 instanceof p031b7.X
            if (r3 == 0) goto L18
            r3 = r1
            b7.X r3 = (p031b7.X) r3
            int r4 = r3.f35235f
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L18
            int r4 = r4 - r5
            r3.f35235f = r4
            goto L1d
        L18:
            b7.X r3 = new b7.X
            r3.<init>(r0, r1)
        L1d:
            java.lang.Object r1 = r3.f35233d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f35235f
            r6 = 2
            if (r5 == 0) goto L48
            if (r5 == r2) goto L36
            if (r5 != r6) goto L2e
            p020ai.r.b(r1)
            return r1
        L2e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L36:
            int r0 = r3.f35232c
            java.util.List r5 = r3.f35231b
            java.util.List r5 = (java.util.List) r5
            b7.Y r7 = r3.f35230a
            p020ai.r.b(r1)
            r24 = r1
            r1 = r0
            r0 = r7
            r7 = r24
            goto L64
        L48:
            p020ai.r.b(r1)
            r3.f35230a = r0
            r1 = r28
            java.util.List r1 = (java.util.List) r1
            r3.f35231b = r1
            r1 = r26
            r3.f35232c = r1
            r3.f35235f = r2
            java.io.Serializable r5 = r0.h(r3)
            if (r5 != r4) goto L61
            goto L13b
        L61:
            r7 = r5
            r5 = r28
        L64:
            com.apple.android.music.mediaapi.models.Link[] r7 = (com.apple.android.music.mediaapi.models.Link[]) r7
            int r8 = r7.length
            java.util.Objects.toString(r5)
            int r8 = r5.size()
            int r1 = r1 + r2
            if (r8 <= r1) goto L78
            java.lang.Object r1 = J3.C1366x.b(r2, r5)
            java.lang.String r1 = (java.lang.String) r1
            goto L79
        L78:
            r1 = 0
        L79:
            java.lang.String r8 = "android.media.browse.CONTENT_STYLE_BROWSABLE_HINT"
            android.os.Bundle r10 = F9.f.b(r2, r8)
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            int r12 = r7.length
            r13 = 0
        L86:
            if (r13 >= r12) goto L12a
            r14 = r7[r13]
            b7.H r15 = r0.f35238b
            r15.getClass()
            java.lang.String r15 = ""
            if (r14 != 0) goto L97
            r16 = r2
            r9 = 0
            goto L105
        L97:
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>(r10)
            r9.putInt(r8, r2)
            r16 = r2
            java.lang.String r2 = "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT"
            r9.putInt(r2, r6)
            java.lang.String r2 = "com.apple.android.music.CONTENT_BROWSABLE_URL"
            java.lang.String r6 = r14.getUrl()
            r9.putString(r2, r6)
            java.lang.String r2 = r14.getLabel()
            if (r2 != 0) goto Lb6
            r2 = r15
        Lb6:
            z3.y$a r6 = new z3.y$a
            r6.<init>()
            r6.f87203a = r2
            r26 = r2
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r6.f87219r = r2
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r6.f87220s = r2
            r6.f87201I = r9
            z3.y r2 = new z3.y
            r2.<init>(r6)
            z3.w$c$a r6 = new z3.w$c$a
            r6.<init>()
            Uf.m0 r9 = Uf.m0.f22823g
            Uf.E$b r9 = Uf.E.f22670b
            Uf.l0 r9 = Uf.l0.f22820e
            java.util.List r9 = java.util.Collections.EMPTY_LIST
            z3.w$f$a r9 = new z3.w$f$a
            r9.<init>()
            z3.w$h r23 = p509z3.C7059w.h.f87090d
            java.util.LinkedHashMap r17 = p031b7.C3064b.f35243g
            r22 = r2
            java.lang.String r2 = p031b7.C3064b.a.c(r26)
            java.lang.String r18 = p031b7.H.a(r2, r5)
            z3.w r17 = new z3.w
            z3.w$d r2 = new z3.w$d
            r2.<init>(r6)
            z3.w$f r6 = new z3.w$f
            r6.<init>(r9)
            r20 = 0
            r19 = r2
            r21 = r6
            r17.<init>(r18, r19, r20, r21, r22, r23)
            r9 = r17
        L105:
            if (r9 == 0) goto L10a
            r11.add(r9)
        L10a:
            java.util.LinkedHashMap r2 = p031b7.C3064b.f35243g
            java.lang.String r2 = r14.getLabel()
            if (r2 != 0) goto L113
            goto L114
        L113:
            r15 = r2
        L114:
            java.lang.String r2 = p031b7.C3064b.a.c(r15)
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            if (r2 == 0) goto L123
            java.lang.String r1 = r14.getUrl()
            goto L12b
        L123:
            int r13 = r13 + 1
            r2 = r16
            r6 = 2
            goto L86
        L12a:
            r1 = 0
        L12b:
            if (r1 == 0) goto L13d
            r2 = 0
            r3.f35230a = r2
            r3.f35231b = r2
            r2 = 2
            r3.f35235f = r2
            java.io.Serializable r0 = r0.e(r3, r1, r5)
            if (r0 != r4) goto L13c
        L13b:
            return r4
        L13c:
            return r0
        L13d:
            return r11
    }
}

package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements J9.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f7394A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f7395B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nj.G f7396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f7399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> f7400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ee.f f7401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f7402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final I9.y f7403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final K9.j f7404i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Nj.C1706j0 f7405j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Xj.b f7406k;
    public final Nj.C1706j0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistSessionSRef f7407m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f7408n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Uj.C2505d f7409o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Pj.c f7410p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Nj.J0 f7411q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Nj.J0 f7412r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Nj.J0 f7413s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Nj.AbstractC1687a f7414t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Nj.InterfaceC1721r0 f7415u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Nj.O f7416v;
    public final java.util.concurrent.atomic.AtomicReference<J9.a.c> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final G9.g f7417x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f7418y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f7419z;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7420a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f7421b = null;

        static {
                J9.a$b[] r0 = J9.a.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                J9.a$b r2 = J9.a.b.NEW     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                J9.a$b r3 = J9.a.b.EXISTING     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                I9.d.a.f7420a = r0
                K9.a[] r0 = K9.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                K9.a r3 = K9.a.INIT     // Catch: java.lang.NoSuchFieldError -> L2a
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2a
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L2a
            L2a:
                K9.a r1 = K9.a.QUERY     // Catch: java.lang.NoSuchFieldError -> L32
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L32
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L32
            L32:
                K9.a r1 = K9.a.ADD     // Catch: java.lang.NoSuchFieldError -> L3b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3b
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3b
            L3b:
                K9.a r1 = K9.a.REFRESH     // Catch: java.lang.NoSuchFieldError -> L44
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                K9.a r1 = K9.a.REORDER     // Catch: java.lang.NoSuchFieldError -> L4d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4d
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4d
            L4d:
                K9.a r1 = K9.a.TITLE     // Catch: java.lang.NoSuchFieldError -> L56
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L56
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L56
            L56:
                I9.d.a.f7421b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$release$1", f = "MediaApiPlaylistSessionImpl.kt", l = {774, 797}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ I9.d f7423b;

        public b(I9.d r1, kotlin.coroutines.Continuation<? super I9.d.b> r2) {
                r0 = this;
                r0.f7423b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                I9.d$b r1 = new I9.d$b
                I9.d r0 = r0.f7423b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                I9.d$b r0 = (I9.d.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f7422a
                r2 = 0
                r3 = 2
                r4 = 1
                I9.d r5 = r6.f7423b
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                p020ai.r.b(r7)
                goto L79
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                p020ai.r.b(r7)
                goto L39
            L1f:
                p020ai.r.b(r7)
                Nj.O r7 = r5.f7416v
                if (r7 == 0) goto L39
                boolean r7 = r7.isActive()
                if (r7 != r4) goto L39
                Nj.O r7 = r5.f7416v
                if (r7 == 0) goto L39
                r6.f7422a = r4
                java.lang.Object r7 = r7.L(r6)
                if (r7 != r0) goto L39
                goto L78
            L39:
                java.lang.String r7 = r5.f7402g
                J6.q.f9219o = r4
                boolean r7 = r5.T()
                if (r7 == 0) goto L88
                com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r7 = r5.f7407m
                boolean r7 = r7.isNull()
                if (r7 != 0) goto L8d
                com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r7 = r5.f7407m
                com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r7 = r7.get()
                r7.cancel()
                Nj.J0 r7 = r5.f7413s
                if (r7 == 0) goto L5b
                r7.isActive()
            L5b:
                Nj.J0 r7 = r5.f7413s
                if (r7 == 0) goto L7b
                boolean r7 = r7.isActive()
                if (r7 != r4) goto L7b
                Nj.J0 r7 = r5.f7413s
                if (r7 == 0) goto L6c
                r7.a(r2)
            L6c:
                Nj.J0 r7 = r5.f7413s
                if (r7 == 0) goto L79
                r6.f7422a = r3
                java.lang.Object r6 = r7.L(r6)
                if (r6 != r0) goto L79
            L78:
                return r0
            L79:
                java.lang.String r6 = r5.f7402g
            L7b:
                java.lang.String r6 = r5.f7402g
                com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r6 = r5.f7407m
                r6.deallocate()
                com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r6 = r5.f7407m
                r6.setNull()
                goto L8d
            L88:
                java.lang.String r6 = "release"
                I9.d.V(r6)
            L8d:
                K9.j r6 = r5.f7404i
                r6.a()
                I9.y r6 = r5.f7403h
                r6.getClass()
                K9.h r7 = new K9.h
                r0 = 63
                r7.<init>(r2, r2, r2, r0)
                r6.f7547a = r7
                Nj.J0 r6 = r5.f7413s
                if (r6 == 0) goto La7
                r6.a(r2)
            La7:
                G9.g r6 = r5.f7417x
                java.util.LinkedHashMap r7 = r6.f5159b
                r7.clear()
                java.util.ArrayList r7 = r6.f5160c
                r7.clear()
                G9.s r6 = r6.f5161d
                java.util.concurrent.atomic.AtomicReference<java.lang.String> r7 = r6.f5221b
                r7.set(r2)
                java.util.concurrent.atomic.AtomicReference<java.lang.String> r6 = r6.f5222c
                r6.set(r2)
                Uj.d r6 = r5.f7409o
                Nj.H.d(r6, r2)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$removeContainer$1", f = "MediaApiPlaylistSessionImpl.kt", l = {427}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public I9.d f7424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ I9.d f7426c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiResponse f7427d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$removeContainer$1$1", f = "MediaApiPlaylistSessionImpl.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ I9.d f7428a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiResponse f7429b;

            public a(I9.d r1, com.apple.android.music.mediaapi.repository.MediaApiResponse r2, kotlin.coroutines.Continuation<? super I9.d.c.a> r3) {
                    r0 = this;
                    r0.f7428a = r1
                    r0.f7429b = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    I9.d$c$a r2 = new I9.d$c$a
                    I9.d r0 = r1.f7428a
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r1.f7429b
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    r1.booleanValue()
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    I9.d$c$a r0 = (I9.d.c.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                    r13 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r14)
                    I9.d r14 = r13.f7428a
                    K9.j r0 = r14.f7404i
                    r0.getClass()
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = r13.f7429b
                    java.lang.String r1 = "mediaApiResponse"
                    kotlin.jvm.internal.l.g(r13, r1)
                    com.apple.android.medialibrary.results.l r1 = r13.getSvQueryResults()
                    r2 = 0
                    if (r1 == 0) goto L1f
                    long[] r3 = r1.b()
                    goto L20
                L1f:
                    r3 = r2
                L20:
                    if (r1 == 0) goto L27
                    long[] r1 = r1.i()
                    goto L28
                L27:
                    r1 = r2
                L28:
                    com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r13.getData()
                    r5 = 14
                    Ee.f r6 = r0.f10731a
                    if (r4 == 0) goto L15d
                    int r4 = r4.length
                    if (r4 != 0) goto L37
                    goto L15d
                L37:
                    com.apple.android.music.mediaapi.models.MediaEntity[] r13 = r13.getData()
                    kotlin.jvm.internal.l.d(r13)
                    r4 = 0
                    r13 = r13[r4]
                    if (r13 == 0) goto L48
                    java.lang.String r7 = r13.catalogId()
                    goto L49
                L48:
                    r7 = r2
                L49:
                    if (r7 == 0) goto L5b
                    int r7 = r7.length()
                    if (r7 != 0) goto L52
                    goto L5b
                L52:
                    if (r13 == 0) goto L59
                    java.lang.String r7 = r13.catalogId()
                    goto L61
                L59:
                    r7 = r2
                    goto L61
                L5b:
                    if (r13 == 0) goto L59
                    java.lang.String r7 = r13.getUniversalCloudLibraryId()
                L61:
                    if (r7 == 0) goto L155
                    boolean r8 = Gj.A.Q(r7)
                    if (r8 == 0) goto L6b
                    goto L155
                L6b:
                    boolean r8 = r13 instanceof com.apple.android.music.mediaapi.models.Playlist
                    if (r8 == 0) goto L90
                    if (r3 == 0) goto L77
                    int r9 = r3.length
                    java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
                    goto L78
                L77:
                    r9 = r2
                L78:
                    if (r1 == 0) goto L80
                    int r10 = r1.length
                    java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
                    goto L81
                L80:
                    r10 = r2
                L81:
                    boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
                    if (r9 != 0) goto L90
                    if (r6 == 0) goto L164
                    java.lang.String r13 = "Ids and Pids are not the same size"
                    Ee.f.b(r6, r13, r2, r5)
                    goto L164
                L90:
                    boolean r9 = r13 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
                    if (r9 == 0) goto L9f
                    if (r1 != 0) goto L9f
                    if (r6 == 0) goto L164
                    java.lang.String r13 = "persistentIds are null"
                    Ee.f.b(r6, r13, r2, r5)
                    goto L164
                L9f:
                    if (r8 != 0) goto Lc5
                    boolean r1 = r13 instanceof com.apple.android.music.mediaapi.models.Album
                    if (r1 == 0) goto La6
                    goto Lc5
                La6:
                    if (r3 == 0) goto Lb4
                    int r13 = r3.length
                    if (r13 != 0) goto Lb4
                    if (r6 == 0) goto L14f
                    java.lang.String r13 = "ids cannot be 0  zero from query results"
                    Ee.f.b(r6, r13, r2, r5)
                    goto L14f
                Lb4:
                    if (r3 == 0) goto L14f
                    int r13 = r3.length
                Lb7:
                    if (r4 >= r13) goto L14f
                    r1 = r3[r4]
                    java.lang.String r1 = java.lang.String.valueOf(r1)
                    r0.e(r1, r7)
                    int r4 = r4 + 1
                    goto Lb7
                Lc5:
                    java.util.Map r1 = r13.getRelationships()
                    if (r1 == 0) goto Lda
                    java.lang.String r8 = "tracks"
                    java.lang.Object r1 = r1.get(r8)
                    com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
                    if (r1 == 0) goto Lda
                    com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
                    goto Ldb
                Lda:
                    r1 = r2
                Ldb:
                    if (r1 == 0) goto Le3
                    int r8 = r1.length
                    java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
                    goto Le4
                Le3:
                    r8 = r2
                Le4:
                    if (r3 == 0) goto Lec
                    int r9 = r3.length
                    java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
                    goto Led
                Lec:
                    r9 = r2
                Led:
                    boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
                    java.lang.String r9 = "Id cannot be 0 or empty in an playlist "
                    java.lang.String r10 = "0"
                    if (r8 == 0) goto L127
                    boolean r13 = r13 instanceof com.apple.android.music.mediaapi.models.Playlist
                    if (r13 != 0) goto L127
                    if (r3 == 0) goto L14f
                    int r13 = r3.length
                Lfe:
                    if (r4 >= r13) goto L14f
                    r11 = r3[r4]
                    java.lang.String r1 = java.lang.String.valueOf(r11)
                    boolean r1 = android.text.TextUtils.isEmpty(r1)
                    if (r1 != 0) goto L11f
                    java.lang.String r1 = java.lang.String.valueOf(r11)
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r10)
                    if (r1 == 0) goto L117
                    goto L11f
                L117:
                    java.lang.String r1 = java.lang.String.valueOf(r11)
                    r0.e(r1, r7)
                    goto L124
                L11f:
                    if (r6 == 0) goto L124
                    Ee.f.b(r6, r9, r2, r5)
                L124:
                    int r4 = r4 + 1
                    goto Lfe
                L127:
                    if (r1 == 0) goto L14f
                    int r13 = r1.length
                L12a:
                    if (r4 >= r13) goto L14f
                    r3 = r1[r4]
                    java.lang.String r3 = r3.getId()
                    boolean r8 = android.text.TextUtils.isEmpty(r3)
                    if (r8 != 0) goto L147
                    boolean r8 = kotlin.jvm.internal.l.c(r3, r10)
                    if (r8 == 0) goto L13f
                    goto L147
                L13f:
                    java.lang.String r3 = java.lang.String.valueOf(r3)
                    r0.e(r3, r7)
                    goto L14c
                L147:
                    if (r6 == 0) goto L14c
                    Ee.f.b(r6, r9, r2, r5)
                L14c:
                    int r4 = r4 + 1
                    goto L12a
                L14f:
                    java.util.HashMap r13 = r0.f10734d
                    r13.remove(r7)
                    goto L164
                L155:
                    if (r6 == 0) goto L164
                    java.lang.String r13 = "containerId cannot be 0"
                    Ee.f.b(r6, r13, r2, r5)
                    goto L164
                L15d:
                    if (r6 == 0) goto L164
                    java.lang.String r13 = "removeContainer mediaresponse is null or empty"
                    Ee.f.b(r6, r13, r2, r5)
                L164:
                    r14.Z()
                    kotlin.Unit r13 = kotlin.Unit.f62964a
                    return r13
            }
        }

        public c(I9.d r1, com.apple.android.music.mediaapi.repository.MediaApiResponse r2, kotlin.coroutines.Continuation<? super I9.d.c> r3) {
                r0 = this;
                r0.f7426c = r1
                r0.f7427d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                I9.d$c r2 = new I9.d$c
                I9.d r0 = r1.f7426c
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r1.f7427d
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                I9.d$c r0 = (I9.d.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f7425b
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                I9.d r7 = r7.f7424a
                p020ai.r.b(r8)
                goto L34
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L17:
                p020ai.r.b(r8)
                I9.d r8 = r7.f7426c
                Uj.d r1 = r8.f7409o
                I9.d$c$a r3 = new I9.d$c$a
                com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = r7.f7427d
                r5 = 0
                r3.<init>(r8, r4, r5)
                r7.f7424a = r8
                r7.f7425b = r2
                java.lang.Object r7 = r4.loadAll(r1, r3, r7)
                if (r7 != r0) goto L31
                return r0
            L31:
                r6 = r8
                r8 = r7
                r7 = r6
            L34:
                Nj.r0 r8 = (Nj.InterfaceC1721r0) r8
                r7.f7415u = r8
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: renamed from: I9.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$removeItem$1", f = "MediaApiPlaylistSessionImpl.kt", l = {}, m = "invokeSuspend")
    public static final class C0067d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I9.d f7430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f7431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f7432c;

        public C0067d(I9.d r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.mediaapi.models.MediaEntity r3, kotlin.coroutines.Continuation<? super I9.d.C0067d> r4) {
                r0 = this;
                r0.f7430a = r1
                r0.f7431b = r2
                r0.f7432c = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                I9.d$d r3 = new I9.d$d
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.f7431b
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f7432c
                I9.d r2 = r2.f7430a
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                I9.d$d r0 = (I9.d.C0067d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r7)
                com.apple.android.music.mediaapi.models.MediaEntity r7 = r6.f7431b
                java.util.List r7 = Bd.c.l(r7)
                I9.d r0 = r6.f7430a
                r0.getClass()
                r7.size()
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                r1.getName()
                r1 = r7
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                if (r1 != 0) goto L8e
                r1 = 0
                com.apple.android.music.mediaapi.models.MediaEntity r6 = r6.f7432c
                if (r6 == 0) goto L2d
                java.lang.String r2 = r6.catalogId()
                goto L2e
            L2d:
                r2 = r1
            L2e:
                if (r2 == 0) goto L40
                int r2 = r2.length()
                if (r2 != 0) goto L37
                goto L40
            L37:
                if (r6 == 0) goto L3e
                java.lang.String r6 = r6.catalogId()
                goto L46
            L3e:
                r6 = r1
                goto L46
            L40:
                if (r6 == 0) goto L3e
                java.lang.String r6 = r6.getUniversalCloudLibraryId()
            L46:
                java.lang.Iterable r7 = (java.lang.Iterable) r7
                java.util.Iterator r7 = r7.iterator()
            L4c:
                boolean r2 = r7.hasNext()
                if (r2 == 0) goto L8b
                java.lang.Object r2 = r7.next()
                com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
                java.lang.String r3 = r2.getId()
                r4 = 14
                if (r3 == 0) goto L83
                if (r6 != 0) goto L67
                java.lang.String r3 = r2.getId()
                goto L68
            L67:
                r3 = r6
            L68:
                if (r3 == 0) goto L4c
                K9.j r5 = r0.f7404i
                r5.getClass()
                java.lang.String r2 = r2.getId()
                if (r2 == 0) goto L79
                r5.e(r2, r3)
                goto L4c
            L79:
                Ee.f r2 = r5.f10731a
                if (r2 == 0) goto L4c
                java.lang.String r3 = "Id cannot be null when removing to selection"
                Ee.f.b(r2, r3, r1, r4)
                goto L4c
            L83:
                Ee.f r2 = r0.f7401f
                java.lang.String r3 = "Id cannot be null in removeEntities"
                Ee.f.b(r2, r3, r1, r4)
                goto L4c
            L8b:
                r0.Z()
            L8e:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl", f = "MediaApiPlaylistSessionImpl.kt", l = {752}, m = "save")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f7433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ I9.d f7434b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7435c;

        public e(I9.d r1, kotlin.coroutines.Continuation<? super I9.d.e> r2) {
                r0 = this;
                r0.f7434b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f7433a = r2
                int r2 = r1.f7435c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f7435c = r2
                I9.d r2 = r1.f7434b
                java.lang.Object r1 = r2.x(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$save$2", f = "MediaApiPlaylistSessionImpl.kt", l = {680, 682, 684, 686, 705, 718}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.c>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.medialibrary.results.c f7436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.ArrayList f7437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7438c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ I9.d f7439d;

        public f(I9.d r1, kotlin.coroutines.Continuation<? super I9.d.f> r2) {
                r0 = this;
                r0.f7439d = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                I9.d$f r1 = new I9.d$f
                I9.d r0 = r0.f7439d
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.c> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                I9.d$f r0 = (I9.d.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                java.lang.String r0 = "exception while saving playlist "
                java.lang.String r1 = "save() Save current thread "
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                int r3 = r10.f7438c
                r4 = 1
                r5 = 0
                I9.d r6 = r10.f7439d
                switch(r3) {
                    case 0: goto L4b;
                    case 1: goto L45;
                    case 2: goto L3f;
                    case 3: goto L38;
                    case 4: goto L2e;
                    case 5: goto L23;
                    case 6: goto L17;
                    default: goto Lf;
                }
            Lf:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L17:
                java.util.ArrayList r2 = r10.f7437b
                com.apple.android.medialibrary.results.c r10 = r10.f7436a
                p020ai.r.b(r11)     // Catch: java.lang.Exception -> L20
                goto L172
            L20:
                r11 = move-exception
                goto L1c3
            L23:
                com.apple.android.medialibrary.results.c r3 = r10.f7436a
                p020ai.r.b(r11)     // Catch: java.lang.Exception -> L2a
                goto L105
            L2a:
                r11 = move-exception
            L2b:
                r10 = r3
                goto L1c3
            L2e:
                com.apple.android.medialibrary.results.c r3 = r10.f7436a
                p020ai.r.b(r11)     // Catch: java.lang.Exception -> L35
                goto Lc6
            L35:
                r10 = move-exception
                goto L215
            L38:
                com.apple.android.medialibrary.results.c r3 = r10.f7436a
                p020ai.r.b(r11)     // Catch: java.lang.Exception -> L35
                goto Lb3
            L3f:
                com.apple.android.medialibrary.results.c r3 = r10.f7436a
                p020ai.r.b(r11)     // Catch: java.lang.Exception -> L35
                goto La0
            L45:
                com.apple.android.medialibrary.results.c r3 = r10.f7436a
                p020ai.r.b(r11)     // Catch: java.lang.Exception -> L35
                goto L8d
            L4b:
                p020ai.r.b(r11)
                com.apple.android.medialibrary.results.c r3 = new com.apple.android.medialibrary.results.c
                com.apple.android.medialibrary.results.SVMediaError r11 = new com.apple.android.medialibrary.results.SVMediaError
                com.apple.android.medialibrary.results.SVMediaError$a r7 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
                r11.<init>(r7)
                r3.<init>(r11)
                java.lang.String r11 = r6.f7402g
                java.util.concurrent.atomic.AtomicReference<J9.a$c> r11 = r6.w
                r6.d()
                java.util.Objects.toString(r11)
                java.util.concurrent.atomic.AtomicReference<J9.a$c> r11 = r6.w
                java.lang.Object r11 = r11.get()
                J9.a$c r7 = J9.a.c.IDLE
                if (r11 != r7) goto L22d
                com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r11 = r6.f7407m
                boolean r11 = r11.isNull()
                if (r11 != 0) goto L22d
                java.util.concurrent.atomic.AtomicReference<J9.a$c> r11 = r6.w
                J9.a$c r7 = J9.a.c.SAVING
                r11.set(r7)
                Nj.J0 r11 = r6.f7412r     // Catch: java.lang.Exception -> L35
                if (r11 == 0) goto L8d
                r10.f7436a = r3     // Catch: java.lang.Exception -> L35
                r10.f7438c = r4     // Catch: java.lang.Exception -> L35
                java.lang.Object r11 = r11.L(r10)     // Catch: java.lang.Exception -> L35
                if (r11 != r2) goto L8d
                goto L16f
            L8d:
                java.lang.String r11 = r6.f7402g     // Catch: java.lang.Exception -> L35
                Nj.a r11 = r6.f7414t     // Catch: java.lang.Exception -> L35
                if (r11 == 0) goto La0
                r10.f7436a = r3     // Catch: java.lang.Exception -> L35
                r7 = 2
                r10.f7438c = r7     // Catch: java.lang.Exception -> L35
                java.lang.Object r11 = r11.L(r10)     // Catch: java.lang.Exception -> L35
                if (r11 != r2) goto La0
                goto L16f
            La0:
                java.lang.String r11 = r6.f7402g     // Catch: java.lang.Exception -> L35
                Nj.r0 r11 = r6.f7415u     // Catch: java.lang.Exception -> L35
                if (r11 == 0) goto Lb3
                r10.f7436a = r3     // Catch: java.lang.Exception -> L35
                r7 = 3
                r10.f7438c = r7     // Catch: java.lang.Exception -> L35
                java.lang.Object r11 = r11.L(r10)     // Catch: java.lang.Exception -> L35
                if (r11 != r2) goto Lb3
                goto L16f
            Lb3:
                java.lang.String r11 = r6.f7402g     // Catch: java.lang.Exception -> L35
                Nj.J0 r11 = r6.f7413s     // Catch: java.lang.Exception -> L35
                if (r11 == 0) goto Lc6
                r10.f7436a = r3     // Catch: java.lang.Exception -> L35
                r7 = 4
                r10.f7438c = r7     // Catch: java.lang.Exception -> L35
                java.lang.Object r11 = r11.L(r10)     // Catch: java.lang.Exception -> L35
                if (r11 != r2) goto Lc6
                goto L16f
            Lc6:
                java.lang.String r11 = r6.f7402g     // Catch: java.lang.Exception -> L35
                Nj.G r11 = r6.f7396a     // Catch: java.lang.Exception -> L35
                Nj.H.g(r11)     // Catch: java.lang.Exception -> L35
                Xj.b r11 = r6.f7406k     // Catch: java.lang.Exception -> L35
                Nj.C1727u0.m(r11)     // Catch: java.lang.Exception -> L35
                Nj.j0 r11 = r6.l     // Catch: java.lang.Exception -> L35
                Nj.C1727u0.m(r11)     // Catch: java.lang.Exception -> L35
                Nj.j0 r11 = r6.f7405j     // Catch: java.lang.Exception -> L35
                Nj.C1727u0.m(r11)     // Catch: java.lang.Exception -> L35
                java.lang.String r11 = r6.d()     // Catch: java.lang.Exception -> L2a
                if (r11 == 0) goto Led
                int r7 = r11.length()     // Catch: java.lang.Exception -> L2a
                if (r7 <= 0) goto Led
                J6.f$a r7 = J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID     // Catch: java.lang.Exception -> L2a
                r6.setPlaylistProperty(r7, r11)     // Catch: java.lang.Exception -> L2a
            Led:
                java.lang.Thread r11 = java.lang.Thread.currentThread()     // Catch: java.lang.Exception -> L2a
                r11.getName()     // Catch: java.lang.Exception -> L2a
                boolean r11 = r6.f7399d     // Catch: java.lang.Exception -> L2a
                if (r11 == 0) goto L108
                r10.f7436a = r3     // Catch: java.lang.Exception -> L2a
                r11 = 5
                r10.f7438c = r11     // Catch: java.lang.Exception -> L2a
                java.lang.Object r11 = I9.d.N(r6, r10)     // Catch: java.lang.Exception -> L2a
                if (r11 != r2) goto L105
                goto L16f
            L105:
                java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.Exception -> L2a
                goto L109
            L108:
                r11 = r5
            L109:
                boolean r7 = r6.f7399d     // Catch: java.lang.Exception -> L2a
                if (r7 == 0) goto L12c
                if (r11 != 0) goto L12c
                java.lang.String r10 = "save() collaborative playlist NOT saved: the signed-in user has no social profile id"
                I9.d.U(r10)     // Catch: java.lang.Exception -> L2a
                Ee.f r11 = r6.f7401f     // Catch: java.lang.Exception -> L2a
                K6.a r1 = K6.a.SESSION     // Catch: java.lang.Exception -> L2a
                r2 = 12
                Ee.f.b(r11, r10, r1, r2)     // Catch: java.lang.Exception -> L2a
                com.apple.android.medialibrary.results.c r10 = new com.apple.android.medialibrary.results.c     // Catch: java.lang.Exception -> L2a
                com.apple.android.medialibrary.results.SVMediaError r11 = new com.apple.android.medialibrary.results.SVMediaError     // Catch: java.lang.Exception -> L2a
                com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity     // Catch: java.lang.Exception -> L2a
                r11.<init>(r1)     // Catch: java.lang.Exception -> L2a
                r10.<init>(r11)     // Catch: java.lang.Exception -> L2a
            L129:
                r3 = r10
                goto L1de
            L12c:
                java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Exception -> L2a
                I9.y r8 = r6.f7403h     // Catch: java.lang.Exception -> L2a
                java.util.ArrayList r8 = r8.c()     // Catch: java.lang.Exception -> L2a
                r7.<init>(r8)     // Catch: java.lang.Exception -> L2a
                if (r11 == 0) goto L151
                I9.d.O(r6, r7)     // Catch: java.lang.Exception -> L2a
                boolean r8 = r6.T()     // Catch: java.lang.Exception -> L14f
                if (r8 == 0) goto L151
                com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r8 = r6.f7407m     // Catch: java.lang.Exception -> L14f
                com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r8 = r8.get()     // Catch: java.lang.Exception -> L14f
                r8.setSocialProfileID(r11)     // Catch: java.lang.Exception -> L14f
                goto L151
            L14c:
                r11 = r10
                goto L2b
            L14f:
                r10 = move-exception
                goto L14c
            L151:
                r7.size()     // Catch: java.lang.Exception -> L2a
                com.apple.android.medialibrary.library.MediaLibrary r11 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Exception -> L2a
                if (r11 == 0) goto L1a6
                com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r8 = r6.f7407m     // Catch: java.lang.Exception -> L2a
                com.apple.android.medialibrary.library.a r11 = (com.apple.android.medialibrary.library.a) r11     // Catch: java.lang.Exception -> L1a4
                Mh.g r11 = r11.r0(r8, r7)     // Catch: java.lang.Exception -> L1a4
                r10.f7436a = r3     // Catch: java.lang.Exception -> L2a
                r10.f7437b = r7     // Catch: java.lang.Exception -> L2a
                r8 = 6
                r10.f7438c = r8     // Catch: java.lang.Exception -> L2a
                java.lang.Object r11 = com.apple.android.music.utils.P0.a(r11, r10)     // Catch: java.lang.Exception -> L2a
                if (r11 != r2) goto L170
            L16f:
                return r2
            L170:
                r10 = r3
                r2 = r7
            L172:
                com.apple.android.medialibrary.results.c r11 = (com.apple.android.medialibrary.results.c) r11     // Catch: java.lang.Exception -> L20
                java.lang.String r10 = r6.f7402g     // Catch: java.lang.Exception -> L19f
                java.lang.Thread r3 = java.lang.Thread.currentThread()     // Catch: java.lang.Exception -> L19f
                java.lang.String r3 = r3.getName()     // Catch: java.lang.Exception -> L19f
                int r2 = r2.size()     // Catch: java.lang.Exception -> L19f
                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L19f
                r7.<init>(r1)     // Catch: java.lang.Exception -> L19f
                r7.append(r3)     // Catch: java.lang.Exception -> L19f
                java.lang.String r1 = " number of persistent ids to save "
                r7.append(r1)     // Catch: java.lang.Exception -> L19f
                r7.append(r2)     // Catch: java.lang.Exception -> L19f
                java.lang.String r1 = r7.toString()     // Catch: java.lang.Exception -> L19f
                int r10 = android.util.Log.d(r10, r1)     // Catch: java.lang.Exception -> L19f
                Nj.K.c(r10)     // Catch: java.lang.Exception -> L19f
                r3 = r11
                goto L1de
            L19f:
                r10 = move-exception
                r9 = r11
                r11 = r10
                r10 = r9
                goto L1c3
            L1a4:
                r10 = move-exception
                goto L14c
            L1a6:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L2a
                java.lang.String r11 = r6.f7402g     // Catch: java.lang.Exception -> L2a
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2a
                r1.<init>()     // Catch: java.lang.Exception -> L2a
                r1.append(r11)     // Catch: java.lang.Exception -> L2a
                java.lang.String r11 = " : save: MediaLibrary is null"
                r1.append(r11)     // Catch: java.lang.Exception -> L2a
                java.lang.String r11 = r1.toString()     // Catch: java.lang.Exception -> L2a
                java.lang.String r11 = r11.toString()     // Catch: java.lang.Exception -> L2a
                r10.<init>(r11)     // Catch: java.lang.Exception -> L2a
                throw r10     // Catch: java.lang.Exception -> L2a
            L1c3:
                java.util.concurrent.atomic.AtomicReference<J9.a$c> r1 = r6.w     // Catch: java.lang.Exception -> L213
                J9.a$c r2 = J9.a.c.IDLE     // Catch: java.lang.Exception -> L213
                r1.set(r2)     // Catch: java.lang.Exception -> L213
                r11.toString()     // Catch: java.lang.Exception -> L213
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L213
                r1.<init>(r0)     // Catch: java.lang.Exception -> L213
                r1.append(r11)     // Catch: java.lang.Exception -> L213
                java.lang.String r11 = r1.toString()     // Catch: java.lang.Exception -> L213
                I9.d.U(r11)     // Catch: java.lang.Exception -> L213
                goto L129
            L1de:
                java.lang.String r10 = r6.f7402g     // Catch: java.lang.Exception -> L35
                java.lang.Thread r10 = java.lang.Thread.currentThread()     // Catch: java.lang.Exception -> L35
                r10.getName()     // Catch: java.lang.Exception -> L35
                java.util.concurrent.atomic.AtomicReference<J9.a$c> r10 = r6.w     // Catch: java.lang.Exception -> L35
                java.lang.Object r10 = r10.get()     // Catch: java.lang.Exception -> L35
                J9.a$c r11 = J9.a.c.SAVING     // Catch: java.lang.Exception -> L35
                if (r10 != r11) goto L20d
                com.apple.android.medialibrary.results.SVMediaError r10 = r3.f37816a     // Catch: java.lang.Exception -> L35
                if (r10 == 0) goto L1fa
                com.apple.android.medialibrary.results.SVMediaError$a r10 = r10.code()     // Catch: java.lang.Exception -> L35
                goto L1fb
            L1fa:
                r10 = r5
            L1fb:
                com.apple.android.medialibrary.results.SVMediaError$a r11 = com.apple.android.medialibrary.results.SVMediaError.a.NoError     // Catch: java.lang.Exception -> L35
                if (r10 != r11) goto L200
                goto L201
            L200:
                r4 = 0
            L201:
                java.util.concurrent.atomic.AtomicReference<J9.a$c> r10 = r6.w     // Catch: java.lang.Exception -> L35
                if (r4 == 0) goto L208
                J9.a$c r11 = J9.a.c.SAVED     // Catch: java.lang.Exception -> L35
                goto L20a
            L208:
                J9.a$c r11 = J9.a.c.IDLE     // Catch: java.lang.Exception -> L35
            L20a:
                r10.set(r11)     // Catch: java.lang.Exception -> L35
            L20d:
                kotlin.Unit r10 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L35
                goto L25e
            L210:
                r3 = r10
                r10 = r11
                goto L215
            L213:
                r11 = move-exception
                goto L210
            L215:
                java.lang.String r11 = r6.f7402g
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "exception in with context while saving playlist "
                r0.<init>(r1)
                r0.append(r10)
                java.lang.String r10 = r0.toString()
                int r10 = android.util.Log.e(r11, r10)
                Nj.K.c(r10)
                goto L25e
            L22d:
                java.util.concurrent.atomic.AtomicReference<J9.a$c> r10 = r6.w
                java.lang.StringBuilder r11 = new java.lang.StringBuilder
                java.lang.String r0 = "save error, state = "
                r11.<init>(r0)
                r11.append(r10)
                java.lang.String r10 = r11.toString()
                java.util.concurrent.atomic.AtomicReference<J9.a$c> r11 = r6.w
                java.lang.Object r11 = r11.get()
                J9.a$c r0 = J9.a.c.SAVING
                if (r11 != r0) goto L255
                com.apple.android.medialibrary.results.c r3 = new com.apple.android.medialibrary.results.c
                com.apple.android.medialibrary.results.SVMediaError r10 = new com.apple.android.medialibrary.results.SVMediaError
                com.apple.android.medialibrary.results.SVMediaError$a r11 = com.apple.android.medialibrary.results.SVMediaError.a.SavingPlaylistBusy
                r10.<init>(r11)
                r3.<init>(r10)
                java.lang.String r10 = "save error because there is already a saving playlist task in progress"
            L255:
                java.lang.String r11 = r6.f7402g
                int r10 = android.util.Log.d(r11, r10)
                Nj.K.c(r10)
            L25e:
                java.lang.String r10 = r6.f7402g
                com.apple.android.medialibrary.results.SVMediaError r10 = r3.f37816a
                if (r10 == 0) goto L268
                com.apple.android.medialibrary.results.SVMediaError$a r5 = r10.code()
            L268:
                java.util.Objects.toString(r5)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectContainer$1", f = "MediaApiPlaylistSessionImpl.kt", l = {404}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ I9.d.i f7441b;

        public g(I9.d.i r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f7441b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                I9.d$g r1 = new I9.d$g
                I9.d$i r0 = r0.f7441b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                I9.d$g r0 = (I9.d.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f7440a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Boolean r4 = java.lang.Boolean.TRUE
                r3.f7440a = r2
                I9.d$i r1 = r3.f7441b
                java.lang.Object r3 = r1.invoke(r4, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectContainer$2", f = "MediaApiPlaylistSessionImpl.kt", l = {416}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public I9.d f7442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ I9.d f7444c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiResponse f7445d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ I9.d.i f7446e;

        public h(I9.d r1, com.apple.android.music.mediaapi.repository.MediaApiResponse r2, I9.d.i r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f7444c = r1
                r0.f7445d = r2
                r0.f7446e = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                I9.d$h r3 = new I9.d$h
                I9.d$i r0 = r2.f7446e
                I9.d r1 = r2.f7444c
                com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = r2.f7445d
                r3.<init>(r1, r2, r0, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                I9.d$h r0 = (I9.d.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f7443b
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                I9.d r5 = r5.f7442a
                p020ai.r.b(r6)
                goto L30
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                p020ai.r.b(r6)
                I9.d r6 = r5.f7444c
                Uj.d r1 = r6.f7409o
                r5.f7442a = r6
                r5.f7443b = r2
                I9.d$i r2 = r5.f7446e
                com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = r5.f7445d
                java.lang.Object r5 = r3.loadAll(r1, r2, r5)
                if (r5 != r0) goto L2d
                return r0
            L2d:
                r4 = r6
                r6 = r5
                r5 = r4
            L30:
                Nj.r0 r6 = (Nj.InterfaceC1721r0) r6
                r5.f7415u = r6
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectContainer$callback$1", f = "MediaApiPlaylistSessionImpl.kt", l = {1741}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public K9.h f7447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.List f7448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7449c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ I9.d f7450d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiResponse f7451e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f7452f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f7453g;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectContainer$callback$1$1", f = "MediaApiPlaylistSessionImpl.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ I9.d f7454a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> f7455b;

            public a(I9.d r1, java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r2, kotlin.coroutines.Continuation<? super I9.d.i.a> r3) {
                    r0 = this;
                    r0.f7454a = r1
                    r0.f7455b = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    I9.d$i$a r2 = new I9.d$i$a
                    I9.d r0 = r1.f7454a
                    java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f7455b
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    I9.d$i$a r0 = (I9.d.i.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    I9.d r2 = r1.f7454a
                    java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f7455b
                    I9.d.M(r2, r1)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ I9.d f7456a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Nj.C1709l f7457b;

            public b(I9.d r1, Nj.C1709l r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f7456a = r1
                    r0.f7457b = r2
                    return
            }

            @Override // com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.a
            public final void a(boolean r2) {
                    r1 = this;
                    I9.d r0 = r1.f7456a
                    java.lang.String r0 = r0.f7402g
                    java.lang.Thread r0 = java.lang.Thread.currentThread()
                    r0.getName()
                    java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                    Nj.l r1 = r1.f7457b
                    r1.resumeWith(r2)
                    return
            }
        }

        public i(I9.d r1, com.apple.android.music.mediaapi.repository.MediaApiResponse r2, com.apple.android.music.mediaapi.models.MediaEntity r3, boolean r4, kotlin.coroutines.Continuation<? super I9.d.i> r5) {
                r0 = this;
                r0.f7450d = r1
                r0.f7451e = r2
                r0.f7452f = r3
                r0.f7453g = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                I9.d$i r0 = new I9.d$i
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r6.f7452f
                I9.d r1 = r6.f7450d
                com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = r6.f7451e
                boolean r4 = r6.f7453g
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                r1.booleanValue()
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                I9.d$i r0 = (I9.d.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f7449c
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r11.f7452f
                r3 = 0
                boolean r4 = r11.f7453g
                r5 = 1
                I9.d r6 = r11.f7450d
                if (r1 == 0) goto L23
                if (r1 != r5) goto L1b
                java.util.List r0 = r11.f7448b
                java.util.List r0 = (java.util.List) r0
                K9.h r11 = r11.f7447a
                p020ai.r.b(r12)
                goto Ldd
            L1b:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L23:
                p020ai.r.b(r12)
                java.lang.String r12 = r6.f7402g
                java.lang.Thread r12 = java.lang.Thread.currentThread()
                r12.getName()
                com.apple.android.music.mediaapi.repository.MediaApiResponse r12 = r11.f7451e
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r12.getData()
                if (r1 == 0) goto L58
                r7 = 0
                r1 = r1[r7]
                if (r1 == 0) goto L58
                java.util.Map r1 = r1.getRelationships()
                if (r1 == 0) goto L58
                java.lang.String r7 = "tracks"
                java.lang.Object r1 = r1.get(r7)
                com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
                if (r1 == 0) goto L58
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
                if (r1 == 0) goto L58
                int r1 = r1.length
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r1)
            L58:
                K9.f r1 = K9.f.f10716a
                Ee.f r7 = r6.f7401f
                boolean r8 = r6.f7399d
                r1.getClass()
                K9.h r12 = K9.f.b(r12, r7, r8)
                java.util.ArrayList r1 = r12.a()
                java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r7 = r12.f10726e
                r7.size()
                boolean r8 = r7.isEmpty()
                if (r8 != 0) goto L84
                Xj.b r8 = r6.f7406k
                I9.d$i$a r9 = new I9.d$i$a
                r9.<init>(r6, r7, r3)
                r7 = 2
                Uj.d r10 = r6.f7409o
                Nj.J0 r7 = Nj.C1699g.c(r10, r8, r3, r9, r7)
                r6.f7413s = r7
            L84:
                kotlin.Pair r1 = r6.S(r1)
                java.lang.Object r7 = r1.getSecond()
                java.util.List r7 = (java.util.List) r7
                java.lang.Object r1 = r1.getFirst()
                java.util.List r1 = (java.util.List) r1
                int r1 = r1.size()
                if (r1 <= 0) goto Lf9
                boolean r8 = r6.D(r2)
                if (r8 == 0) goto La3
                java.util.Objects.toString(r2)
            La3:
                java.lang.Thread r8 = java.lang.Thread.currentThread()
                r8.getName()
                r11.f7447a = r12
                r8 = r7
                java.util.List r8 = (java.util.List) r8
                r11.f7448b = r8
                r11.f7449c = r5
                Nj.l r8 = new Nj.l
                kotlin.coroutines.Continuation r11 = com.apple.android.music.library3.W.c(r11)
                r8.<init>(r5, r11)
                r8.s()
                com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r11 = new com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent
                int r5 = r7.size()
                I9.d$i$b r9 = new I9.d$i$b
                r9.<init>(r6, r8)
                r11.<init>(r5, r1, r9)
                androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> r1 = r6.f7400e
                r1.postValue(r11)
                java.lang.Object r11 = r8.r()
                if (r11 != r0) goto Ld9
                return r0
            Ld9:
                r0 = r12
                r12 = r11
                r11 = r0
                r0 = r7
            Ldd:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 == 0) goto Leb
                K9.j r12 = r6.f7404i
                r12.d(r11, r3)
                goto Lf0
            Leb:
                K9.j r12 = r6.f7404i
                r12.d(r11, r0)
            Lf0:
                java.lang.String r11 = r6.f7402g
                r6.D(r2)
                r6.Y(r4)
                goto L108
            Lf9:
                java.lang.Thread r11 = java.lang.Thread.currentThread()
                r11.getName()
                K9.j r11 = r6.f7404i
                r11.d(r12, r3)
                r6.Y(r4)
            L108:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    public d() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public d(J9.a.b r6, Nj.G r7, com.apple.android.music.mediaapi.repository.MediaApiResponse r8, long r9, com.apple.android.music.mediaapi.models.MediaEntity r11, java.util.ArrayList r12, com.apple.android.medialibrary.library.MediaLibrary r13, int r14) {
            r5 = this;
            r0 = r14 & 4
            r1 = 0
            if (r0 == 0) goto L6
            r8 = r1
        L6:
            r0 = r14 & 8
            if (r0 == 0) goto Lc
            r9 = 0
        Lc:
            r0 = r14 & 16
            if (r0 == 0) goto L11
            r11 = r1
        L11:
            r14 = r14 & 32
            if (r14 == 0) goto L1a
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
        L1a:
            java.lang.String r14 = "sessionType"
            kotlin.jvm.internal.l.g(r6, r14)
            java.lang.String r14 = "scope"
            kotlin.jvm.internal.l.g(r7, r14)
            r5.<init>()
            r5.f7396a = r7
            r5.f7397b = r9
            androidx.lifecycle.MutableLiveData r14 = new androidx.lifecycle.MutableLiveData
            r14.<init>()
            r5.f7400e = r14
            Ee.f r0 = new Ee.f
            r0.<init>(r14)
            r5.f7401f = r0
            java.lang.Class<J9.a> r14 = J9.a.class
            java.lang.String r14 = r14.getSimpleName()
            r5.f7402g = r14
            K9.j r14 = new K9.j
            r14.<init>(r0)
            r5.f7404i = r14
            java.util.concurrent.ExecutorService r14 = java.util.concurrent.Executors.newSingleThreadExecutor()
            java.lang.String r0 = "newSingleThreadExecutor(...)"
            kotlin.jvm.internal.l.f(r14, r0)
            Nj.j0 r2 = new Nj.j0
            r2.<init>(r14)
            r5.f7405j = r2
            Xj.c r14 = Nj.Y.f13596a
            Xj.b r14 = Xj.b.f26480b
            r5.f7406k = r14
            java.util.concurrent.ExecutorService r2 = java.util.concurrent.Executors.newSingleThreadExecutor()
            kotlin.jvm.internal.l.f(r2, r0)
            Nj.j0 r0 = new Nj.j0
            r0.<init>(r2)
            r5.l = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r2 = 0
            r0.<init>(r2)
            r5.f7408n = r0
            Nj.L0 r0 = Gj.p.c()
            ei.e r14 = ei.e.a.C0675a.c(r0, r14)
            I9.x r0 = new I9.x
            r0.<init>(r5)
            ei.e r14 = r14.plus(r0)
            Uj.d r14 = Nj.H.a(r14)
            r5.f7409o = r14
            r0 = 2147483647(0x7fffffff, float:NaN)
            r3 = 6
            Pj.c r0 = Pj.k.a(r0, r3, r1)
            I9.o r3 = new I9.o
            r3.<init>(r0, r1)
            r4 = 3
            Nj.C1699g.c(r7, r1, r1, r3, r4)
            r5.f7410p = r0
            java.util.concurrent.atomic.AtomicReference r7 = new java.util.concurrent.atomic.AtomicReference
            J9.a$c r0 = J9.a.c.IDLE
            r7.<init>(r0)
            r5.w = r7
            r7 = 60
            r5.f7395B = r7
            J9.a$a r7 = J9.a.EnumC0078a.START
            java.lang.System.currentTimeMillis()
            if (r13 == 0) goto L179
            int[] r7 = I9.d.a.f7420a
            int r6 = r6.ordinal()
            r6 = r7[r6]
            r7 = 1
            if (r6 == r7) goto L13f
            r7 = 2
            if (r6 != r7) goto L139
            I9.y r6 = new I9.y
            r6.<init>(r8, r7)
            r5.f7403h = r6
            if (r8 == 0) goto Ld6
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r8.getData()
            if (r6 == 0) goto Ld6
            java.lang.Object r6 = p042bi.n.S(r6)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            goto Ld7
        Ld6:
            r6 = r1
        Ld7:
            if (r6 == 0) goto L131
            boolean r7 = r6 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r7 == 0) goto L131
            com.apple.android.music.mediaapi.models.Playlist r6 = (com.apple.android.music.mediaapi.models.Playlist) r6
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r6.getLibraryAttributes()
            boolean r8 = r7 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r8 == 0) goto Lea
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r7 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r7
            goto Leb
        Lea:
            r7 = r1
        Leb:
            if (r7 == 0) goto Lf2
            boolean r7 = r7.isSmart()
            goto Lf3
        Lf2:
            r7 = r2
        Lf3:
            r5.f7398c = r7
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r6.getLibraryAttributes()
            boolean r8 = r7 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r8 == 0) goto L100
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r7 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r7
            goto L101
        L100:
            r7 = r1
        L101:
            if (r7 == 0) goto L108
            boolean r7 = r7.isCollaborative()
            goto L109
        L108:
            r7 = r2
        L109:
            r5.f7399d = r7
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r6.getLibraryAttributes()
            boolean r7 = r6 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r7 == 0) goto L116
            r1 = r6
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
        L116:
            if (r1 == 0) goto L11c
            boolean r2 = r1.isSharedPlaylist()
        L11c:
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r6 = r13.n()
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r6 = com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistEditSession.create(r6, r9)
            r5.f7407m = r6
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r6 = r6.get()
            r6.init()
            r5.makePlaylistVisible(r2)
            goto L169
        L131:
            java.lang.Exception r5 = new java.lang.Exception
            java.lang.String r6 = "Init existing playlist, mediaApiResponse has no playlist inside the response"
            r5.<init>(r6)
            throw r5
        L139:
            ai.n r5 = new ai.n
            r5.<init>()
            throw r5
        L13f:
            I9.y r6 = new I9.y
            r6.<init>(r1, r4)
            r5.f7403h = r6
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r6 = r13.n()
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r6 = com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistCreateSession.create(r6, r9, r7)
            r5.f7407m = r6
            if (r11 == 0) goto L15a
            I9.b r6 = new I9.b
            r6.<init>(r5, r11, r1)
            Nj.C1699g.c(r14, r1, r1, r6, r4)
        L15a:
            boolean r6 = r12.isEmpty()
            if (r6 == 0) goto L161
            goto L169
        L161:
            I9.c r6 = new I9.c
            r6.<init>(r5, r12, r1)
            Nj.C1699g.c(r14, r1, r1, r6, r4)
        L169:
            G9.g r6 = new G9.g
            r6.<init>()
            r5.f7417x = r6
            java.lang.System.currentTimeMillis()
            I9.y r5 = r5.f7403h
            r5.g()
            return
        L179:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "MediaApiPlaylistSessionImpl: MediaLibrary is null"
            r5.<init>(r6)
            throw r5
    }

    public static final void H(I9.d r3, G9.a r4, java.lang.String r5) {
            r3.getClass()
            ci.c r5 = r3.P(r5, r4)     // Catch: java.lang.Exception -> L35 java.util.concurrent.CancellationException -> L4b
            r5.toString()     // Catch: java.lang.Exception -> L35 java.util.concurrent.CancellationException -> L4b
            I9.y r0 = r3.f7403h
            G9.e r4 = r4.f5147c
            if (r4 != 0) goto L14
            r0.i(r5)     // Catch: java.lang.Exception -> L35 java.util.concurrent.CancellationException -> L4b
            return
        L14:
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.MediaEntity> r1 = r4.f5153b     // Catch: java.lang.Exception -> L35 java.util.concurrent.CancellationException -> L4b
            o8.h<K9.g> r4 = r4.f5152a     // Catch: java.lang.Exception -> L35 java.util.concurrent.CancellationException -> L4b
            java.util.List<o8.a<T>> r2 = r4.f67094b     // Catch: java.lang.Exception -> L35 java.util.concurrent.CancellationException -> L4b
            r2.size()     // Catch: java.lang.Exception -> L35 java.util.concurrent.CancellationException -> L4b
            r1.size()     // Catch: java.lang.Exception -> L35 java.util.concurrent.CancellationException -> L4b
            r0.b(r4, r5)     // Catch: java.lang.Exception -> L35 java.util.concurrent.CancellationException -> L4b
            Uj.d r4 = r3.f7409o     // Catch: java.lang.Exception -> L35 java.util.concurrent.CancellationException -> L4b
            Xj.b r5 = r3.f7406k     // Catch: java.lang.Exception -> L35 java.util.concurrent.CancellationException -> L4b
            I9.e r0 = new I9.e     // Catch: java.lang.Exception -> L35 java.util.concurrent.CancellationException -> L4b
            r2 = 0
            r0.<init>(r3, r1, r2)     // Catch: java.lang.Exception -> L35 java.util.concurrent.CancellationException -> L4b
            r1 = 2
            Nj.J0 r4 = Nj.C1699g.c(r4, r5, r2, r0, r1)     // Catch: java.lang.Exception -> L35 java.util.concurrent.CancellationException -> L4b
            r3.f7413s = r4     // Catch: java.lang.Exception -> L35 java.util.concurrent.CancellationException -> L4b
            return
        L35:
            r4 = move-exception
            r4.toString()
            K6.a r5 = K6.a.ANTHEM_QUERY
            java.lang.String r4 = r4.getMessage()
            if (r4 != 0) goto L43
            java.lang.String r4 = ""
        L43:
            Ee.f r3 = r3.f7401f
            r0 = 12
            Ee.f.b(r3, r4, r5, r0)
            return
        L4b:
            r3 = move-exception
            throw r3
    }

    public static final java.lang.Object I(I9.d r4, p150gi.c r5) {
            r4.getClass()
            boolean r0 = r5 instanceof I9.f
            if (r0 == 0) goto L16
            r0 = r5
            I9.f r0 = (I9.f) r0
            int r1 = r0.f7463d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f7463d = r1
            goto L1b
        L16:
            I9.f r0 = new I9.f
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f7461b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f7463d
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            I9.d r4 = r0.f7460a
            p020ai.r.b(r5)
            goto L49
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            p020ai.r.b(r5)
            java.lang.System.currentTimeMillis()
            Nj.J0 r5 = r4.f7411q
            if (r5 == 0) goto L49
            r0.f7460a = r4
            r0.f7463d = r3
            java.lang.Object r5 = r5.L(r0)
            if (r5 != r1) goto L49
            return r1
        L49:
            java.lang.System.currentTimeMillis()
            java.lang.String r4 = r4.f7402g
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public static final java.lang.Object J(I9.d r16, K9.a r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, p150gi.c r22) {
            r1 = r16
            r0 = r22
            r1.getClass()
            boolean r2 = r0 instanceof I9.g
            if (r2 == 0) goto L1b
            r2 = r0
            I9.g r2 = (I9.g) r2
            int r3 = r2.f7467d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.f7467d = r3
        L19:
            r11 = r2
            goto L21
        L1b:
            I9.g r2 = new I9.g
            r2.<init>(r1, r0)
            goto L19
        L21:
            java.lang.Object r0 = r11.f7465b
            fi.a r12 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r11.f7467d
            r13 = 1
            r14 = 0
            if (r2 == 0) goto L42
            if (r2 != r13) goto L3a
            I9.d r1 = r11.f7464a
            p020ai.r.b(r0)     // Catch: Nj.Q0 -> L36
            r22 = r14
            goto Lc4
        L36:
            r22 = r14
            goto Lc7
        L3a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L42:
            p020ai.r.b(r0)
            I9.y r0 = r1.f7403h
            K9.h r2 = r0.f7547a     // Catch: Nj.Q0 -> L36
            o8.b<K9.g> r2 = r2.f10723b     // Catch: Nj.Q0 -> L36
            java.util.List r7 = r2.b()     // Catch: Nj.Q0 -> L36
            K9.h r2 = r0.f7547a     // Catch: Nj.Q0 -> L36
            o8.b<K9.g> r2 = r2.f10723b     // Catch: Nj.Q0 -> L36
            java.util.List r2 = r2.a(r14)     // Catch: Nj.Q0 -> L36
            G9.g r3 = r1.f7417x     // Catch: Nj.Q0 -> L36
            r3.getClass()     // Catch: Nj.Q0 -> L36
            java.lang.String r4 = "revisions"
            kotlin.jvm.internal.l.g(r2, r4)     // Catch: Nj.Q0 -> L36
            bi.J r2 = p042bi.s.F(r2)     // Catch: Nj.Q0 -> L36
            java.util.Iterator r2 = r2.iterator()     // Catch: Nj.Q0 -> L36
        L69:
            r4 = r2
            bi.J$a r4 = (bi.J.a) r4     // Catch: Nj.Q0 -> L36
            java.util.ListIterator<T> r4 = r4.f36218a     // Catch: Nj.Q0 -> L36
            boolean r5 = r4.hasPrevious()     // Catch: Nj.Q0 -> L36
            if (r5 == 0) goto L86
            java.lang.Object r4 = r4.previous()     // Catch: Nj.Q0 -> L36
            r5 = r4
            o8.h r5 = (p298o8.h) r5     // Catch: Nj.Q0 -> L36
            java.util.LinkedHashMap r6 = r3.f5159b     // Catch: Nj.Q0 -> L36
            java.lang.String r5 = r5.f67093a     // Catch: Nj.Q0 -> L36
            boolean r5 = r6.containsKey(r5)     // Catch: Nj.Q0 -> L36
            if (r5 == 0) goto L69
            goto L87
        L86:
            r4 = r14
        L87:
            r8 = r4
            o8.h r8 = (p298o8.h) r8     // Catch: Nj.Q0 -> L36
            if (r8 == 0) goto L8f
            java.lang.String r2 = r8.f67093a     // Catch: Nj.Q0 -> L36
            goto L90
        L8f:
            r2 = r14
        L90:
            K9.h r0 = r0.f7547a     // Catch: Nj.Q0 -> L36
            o8.b<K9.g> r0 = r0.f10723b     // Catch: Nj.Q0 -> L36
            java.util.List r9 = r0.a(r2)     // Catch: Nj.Q0 -> L36
            r7.size()     // Catch: Nj.Q0 -> L36
            r9.size()     // Catch: Nj.Q0 -> L36
            int r0 = r1.f7395B     // Catch: Nj.Q0 -> L36
            Hj.c r2 = Hj.c.SECONDS     // Catch: Nj.Q0 -> L36
            long r2 = Gj.C1149a.u(r0, r2)     // Catch: Nj.Q0 -> L36
            I9.h r0 = new I9.h     // Catch: Nj.Q0 -> L36
            r10 = 0
            r4 = r19
            r5 = r20
            r6 = r21
            r22 = r14
            r14 = r2
            r2 = r17
            r3 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: Nj.Q0 -> Lc7
            r11.f7464a = r1     // Catch: Nj.Q0 -> Lc7
            r11.f7467d = r13     // Catch: Nj.Q0 -> Lc7
            java.lang.Object r0 = Nj.S0.c(r14, r0, r11)     // Catch: Nj.Q0 -> Lc7
            if (r0 != r12) goto Lc4
            return r12
        Lc4:
            G9.a r0 = (G9.a) r0     // Catch: Nj.Q0 -> Lc7
            return r0
        Lc7:
            java.lang.String r0 = r1.f7402g
            return r22
    }

    public static final void K(I9.d r3, K9.a r4, G9.b r5) {
            r3.getClass()
            java.util.Objects.toString(r4)
            java.util.Objects.toString(r5)
            int[] r0 = I9.d.a.f7421b
            int r4 = r4.ordinal()
            r4 = r0[r4]
            switch(r4) {
                case 1: goto L1d;
                case 2: goto L1a;
                case 3: goto L1a;
                case 4: goto L1a;
                case 5: goto L1a;
                case 6: goto L1a;
                default: goto L14;
            }
        L14:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L1a:
            K9.b r4 = K9.b.QUERY
            goto L1f
        L1d:
            K9.b r4 = K9.b.INITIALIZE
        L1f:
            K6.a r0 = r5.f5148a
            java.lang.String r5 = r5.f5149b
            if (r5 != 0) goto L27
            java.lang.String r5 = ""
        L27:
            Ee.f r1 = r3.f7401f
            r2 = 12
            Ee.f.b(r1, r5, r0, r2)
            r5 = 14
            r0 = 0
            X(r3, r4, r0, r0, r5)
            return
    }

    public static final java.lang.Object L(I9.d r5, com.apple.android.music.mediaapi.models.MediaEntity r6, p150gi.c r7) {
            r5.getClass()
            boolean r0 = r7 instanceof I9.k
            if (r0 == 0) goto L16
            r0 = r7
            I9.k r0 = (I9.k) r0
            int r1 = r0.f7489e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f7489e = r1
            goto L1b
        L16:
            I9.k r0 = new I9.k
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r7 = r0.f7487c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f7489e
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            kotlin.jvm.internal.B r5 = r0.f7486b
            I9.d r6 = r0.f7485a
            p020ai.r.b(r7)
            r7 = r5
            r5 = r6
            goto L80
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            p020ai.r.b(r7)
            kotlin.jvm.internal.B r7 = new kotlin.jvm.internal.B
            r7.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r2.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r2.forEntity(r6)
            java.lang.Integer r2 = new java.lang.Integer
            r4 = 2
            r2.<init>(r4)
            java.lang.Integer[] r2 = new java.lang.Integer[]{r2}
            java.util.LinkedHashSet r2 = p042bi.L.q(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r6.withSources(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r6.withQueryResults(r3)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r2 = r2.getInstance()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r6 = r6.build()
            Qj.g r6 = r2.queryEntityWithFlow(r6)
            I9.l r2 = new I9.l
            r4 = 0
            r2.<init>(r7, r4)
            r0.f7485a = r5
            r0.f7486b = r7
            r0.f7489e = r3
            java.lang.Object r6 = r6.collect(r2, r0)
            if (r6 != r1) goto L80
            return r1
        L80:
            java.lang.String r5 = r5.f7402g
            boolean r5 = r7.f62965a
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
    }

    public static final void M(I9.d r9, java.util.List r10) {
            boolean r0 = r9.T()
            if (r0 == 0) goto L131
            java.lang.System.currentTimeMillis()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r10.size()
            java.util.Iterator r1 = r10.iterator()
        L15:
            boolean r2 = r1.hasNext()
            r3 = 0
            r4 = 0
            r6 = 1
            if (r2 == 0) goto L48
            java.lang.Object r2 = r1.next()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            java.lang.Long r7 = r2.getPersistentId()
            if (r7 == 0) goto L3a
            java.lang.Long r7 = r2.getPersistentId()
            if (r7 != 0) goto L32
            goto L15
        L32:
            long r7 = r7.longValue()
            int r4 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r4 != 0) goto L15
        L3a:
            com.apple.android.music.model.CollectionItemView r2 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r2, r3, r6, r3)
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr r2 = com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.a.a(r2)
            if (r2 == 0) goto L15
            r0.add(r2)
            goto L15
        L48:
            Nj.J0 r1 = r9.f7413s
            if (r1 == 0) goto L54
            boolean r1 = r1.e0()
            if (r1 != r6) goto L54
            goto L130
        L54:
            r0.size()
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L130
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtrVector r1 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtrVector
            r2 = 0
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr[] r2 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr[r2]
            java.lang.Object[] r0 = r0.toArray(r2)
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr[] r0 = (com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr[]) r0
            int r2 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr[] r0 = (com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr[]) r0
            r1.<init>(r0)
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r0 = r9.f7407m
            boolean r2 = r0.isNull()
            if (r2 == 0) goto L7c
            goto L130
        L7c:
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r2 = r0.get()
            if (r2 != 0) goto L84
            goto L130
        L84:
            Nj.J0 r2 = r9.f7413s
            if (r2 == 0) goto L90
            boolean r2 = r2.e0()
            if (r2 != r6) goto L90
            goto L130
        L90:
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r0 = r0.get()
            com.apple.android.mediaservices.javanative.common.StringIntUnorderedMap$StringIntUnorderedMapPtr r0 = r0.importItems(r1)
            com.apple.android.mediaservices.javanative.common.StringIntUnorderedMap$StringIntUnorderedMapNative r1 = r0.get()
            if (r1 != 0) goto La0
            goto L130
        La0:
            com.apple.android.mediaservices.javanative.common.StringIntUnorderedMap$StringIntUnorderedMapNative r1 = r0.get()
            long r1 = r1.size()
            com.apple.android.mediaservices.javanative.common.StringIntUnorderedMap$StringIntUnorderedMapNative r6 = r0.get()
            r6.size()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 <= 0) goto L126
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.Iterator r10 = r10.iterator()
        Lbc:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L113
            java.lang.Object r2 = r10.next()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            com.apple.android.mediaservices.javanative.common.StringIntUnorderedMap$StringIntUnorderedMapNative r4 = r0.get()     // Catch: java.lang.Exception -> Le9
            java.lang.String r5 = r2.getId()     // Catch: java.lang.Exception -> Le9
            long r4 = r4.at(r5)     // Catch: java.lang.Exception -> Le9
            java.lang.String r6 = r2.getId()     // Catch: java.lang.Exception -> Le9
            if (r6 == 0) goto Leb
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Exception -> Le9
            java.lang.String r5 = r2.getId()     // Catch: java.lang.Exception -> Le9
            kotlin.jvm.internal.l.d(r5)     // Catch: java.lang.Exception -> Le9
            r1.put(r5, r4)     // Catch: java.lang.Exception -> Le9
            goto Lbc
        Le9:
            r4 = move-exception
            goto Lf5
        Leb:
            Ee.f r4 = r9.f7401f     // Catch: java.lang.Exception -> Le9
            java.lang.String r5 = "Import - importItems oid canot be null"
            r6 = 14
            Ee.f.b(r4, r5, r3, r6)     // Catch: java.lang.Exception -> Le9
            goto Lbc
        Lf5:
            java.lang.String r2 = r2.getId()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Import - Exception while trying to get the persistentId of the item imported "
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r2 = " "
            r5.append(r2)
            r5.append(r4)
            java.lang.String r2 = r5.toString()
            U(r2)
            goto Lbc
        L113:
            I9.y r9 = r9.f7403h
            K9.h r10 = r9.f7547a
            java.util.HashMap r10 = r10.f10725d
            r10.putAll(r1)
            r1.size()
            K9.h r9 = r9.f7547a
            java.util.HashMap r9 = r9.f10725d
            r9.size()
        L126:
            java.lang.System.currentTimeMillis()
            java.lang.Thread r9 = java.lang.Thread.currentThread()
            r9.getName()
        L130:
            return
        L131:
            java.lang.String r9 = "Import - importItems"
            V(r9)
            return
    }

    public static final java.lang.Object N(I9.d r8, p150gi.c r9) {
            r8.getClass()
            boolean r0 = r9 instanceof I9.q
            if (r0 == 0) goto L16
            r0 = r9
            I9.q r0 = (I9.q) r0
            int r1 = r0.f7515e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f7515e = r1
            goto L1b
        L16:
            I9.q r0 = new I9.q
            r0.<init>(r8, r9)
        L1b:
            java.lang.Object r9 = r0.f7513c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f7515e
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            lb.b r8 = r0.f7512b
            I9.d r0 = r0.f7511a
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> La4
            goto L83
        L2f:
            r9 = move-exception
            r7 = r9
            r9 = r8
            r8 = r0
            r0 = r7
            goto L87
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3d:
            p020ai.r.b(r9)
            com.apple.android.music.AppleMusicApplication r9 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.storeapi.model.UserProfile r9 = Xa.c.c()
            if (r9 == 0) goto L50
            java.lang.String r9 = r9.getSocialProfileId()
            goto L51
        L50:
            r9 = r4
        L51:
            if (r9 == 0) goto L5b
            boolean r2 = Gj.A.Q(r9)
            if (r2 == 0) goto L5a
            goto L5b
        L5a:
            return r9
        L5b:
            lb.b r9 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r9.a()
            boolean r2 = r2.isLoggedIn()
            if (r2 != 0) goto L6a
            return r4
        L6a:
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r9.a()     // Catch: java.lang.Exception -> L86 java.util.concurrent.CancellationException -> La4
            long r5 = r2.dsid()     // Catch: java.lang.Exception -> L86 java.util.concurrent.CancellationException -> La4
            r0.f7511a = r8     // Catch: java.lang.Exception -> L86 java.util.concurrent.CancellationException -> La4
            r0.f7512b = r9     // Catch: java.lang.Exception -> L86 java.util.concurrent.CancellationException -> La4
            r0.f7515e = r3     // Catch: java.lang.Exception -> L86 java.util.concurrent.CancellationException -> La4
            java.lang.Object r0 = p516zb.q.a(r5, r0)     // Catch: java.lang.Exception -> L86 java.util.concurrent.CancellationException -> La4
            if (r0 != r1) goto L7f
            return r1
        L7f:
            r7 = r0
            r0 = r8
            r8 = r9
            r9 = r7
        L83:
            com.apple.android.music.storeapi.model.UserProfile r9 = (com.apple.android.music.storeapi.model.UserProfile) r9     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> La4
            goto L8e
        L86:
            r0 = move-exception
        L87:
            java.lang.String r8 = r8.f7402g
            r0.toString()
            r8 = r9
            r9 = r4
        L8e:
            if (r9 != 0) goto L91
            goto La3
        L91:
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r8 = r8.i()
            r8.addProfile(r9)
            java.lang.String r8 = r9.getSocialProfileId()
            boolean r9 = Gj.A.Q(r8)
            if (r9 != 0) goto La3
            r4 = r8
        La3:
            return r4
        La4:
            r8 = move-exception
            throw r8
    }

    public static final void O(I9.d r7, java.util.ArrayList r8) {
            boolean r0 = r7.T()
            if (r0 == 0) goto La7
            I9.y r0 = r7.f7403h
            java.util.ArrayList r1 = r0.f7548b
            java.util.Set r2 = p042bi.v.R0(r1)
            java.util.ArrayList r0 = r0.c()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r0 = r0.iterator()
        L1b:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L3a
            java.lang.Object r4 = r0.next()
            r5 = r4
            java.lang.Number r5 = (java.lang.Number) r5
            long r5 = r5.longValue()
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            boolean r5 = r2.contains(r5)
            if (r5 != 0) goto L1b
            r3.add(r4)
            goto L1b
        L3a:
            boolean r0 = r1.isEmpty()
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r7 = r7.f7407m
            if (r0 != 0) goto L8e
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r1.iterator()
        L4b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L6a
            java.lang.Object r2 = r1.next()
            r4 = r2
            java.lang.Number r4 = (java.lang.Number) r4
            long r4 = r4.longValue()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            boolean r4 = r8.contains(r4)
            if (r4 != 0) goto L4b
            r0.add(r2)
            goto L4b
        L6a:
            r0.size()
            r3.size()
            boolean r8 = r0.isEmpty()
            if (r8 == 0) goto L7c
            boolean r8 = r3.isEmpty()
            if (r8 != 0) goto La7
        L7c:
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r7 = r7.get()
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r8 = new com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative
            r8.<init>(r0)
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r0 = new com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative
            r0.<init>(r3)
            r7.setChangedPids(r8, r0)
            return
        L8e:
            boolean r8 = r3.isEmpty()
            if (r8 != 0) goto La7
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r7 = r7.get()
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r8 = new com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative
            bi.x r0 = p042bi.x.f36258a
            r8.<init>(r0)
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r0 = new com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative
            r0.<init>(r3)
            r7.setChangedPids(r8, r0)
        La7:
            return
    }

    public static void Q(I9.d r1) {
            boolean r1 = r1.f7398c
            if (r1 != 0) goto L5
            return
        L5:
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r0 = "Import - SmartPlaylist cannot be edited"
            r1.<init>(r0)
            throw r1
    }

    public static void U(java.lang.String r1) {
            if (r1 == 0) goto Lf
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r0 == 0) goto Lf
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r0.log(r1)
        Lf:
            return
    }

    public static void V(java.lang.String r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "playlist session ref is invalid release "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            U(r2)
            return
    }

    public static void X(I9.d r11, K9.b r12, java.util.List r13, java.lang.String r14, int r15) {
            r0 = 2
            r1 = r15 & 2
            bi.x r6 = p042bi.x.f36258a
            if (r1 == 0) goto L9
            r5 = r6
            goto La
        L9:
            r5 = r13
        La:
            r13 = r15 & 8
            r15 = 0
            if (r13 == 0) goto L11
            r8 = r15
            goto L12
        L11:
            r8 = r14
        L12:
            I9.y r13 = r11.f7403h
            java.lang.String r14 = "playlist_name_key"
            java.lang.String r14 = r13.e(r14)
            java.lang.String r1 = ""
            if (r14 != 0) goto L1f
            r14 = r1
        L1f:
            J6.f$a r2 = J6.f.a.PLAYLIST_NAME
            r11.setPlaylistProperty(r2, r14)
            java.lang.String r14 = "playlist_rationale_key"
            java.lang.String r13 = r13.e(r14)
            if (r13 != 0) goto L2e
            r7 = r1
            goto L2f
        L2e:
            r7 = r13
        L2f:
            K6.b r9 = r11.R()
            r5.size()
            java.lang.Thread r13 = java.lang.Thread.currentThread()
            r13.getName()
            java.util.Objects.toString(r12)
            Xj.c r13 = Nj.Y.f13596a
            Oj.e r13 = Uj.q.f22955a
            I9.w r2 = new I9.w
            r10 = 0
            r3 = r11
            r4 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            Nj.G r11 = r3.f7396a
            Nj.C1699g.c(r11, r13, r15, r2, r0)
            return
    }

    @Override // J9.a
    public final void A(com.apple.android.music.mediaapi.repository.MediaApiResponse r2) {
            r1 = this;
            java.lang.String r0 = "mediaApiResponse"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            r1.W(r2, r0)
            return
    }

    @Override // J9.a
    public final boolean B() {
            r0 = this;
            I9.y r0 = r0.f7403h
            K9.h r0 = r0.f7547a
            o8.b<K9.g> r0 = r0.f10723b
            boolean r0 = r0.c()
            return r0
    }

    @Override // J9.a
    public final boolean C() {
            r0 = this;
            boolean r0 = r0.f7399d
            return r0
    }

    @Override // J9.a
    public final boolean D(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r2 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = r3.catalogId()
            if (r0 == 0) goto L17
            int r0 = r0.length()
            if (r0 != 0) goto L12
            goto L17
        L12:
            java.lang.String r3 = r3.catalogId()
            goto L1b
        L17:
            java.lang.String r3 = r3.getUniversalCloudLibraryId()
        L1b:
            if (r3 == 0) goto L29
            K9.j r2 = r2.f7404i
            r2.getClass()
            java.util.HashMap r2 = r2.f10734d
            boolean r2 = r2.containsKey(r3)
            return r2
        L29:
            Ee.f r2 = r2.f7401f
            java.lang.String r3 = "Id cannot be null in isContainerSelected"
            r0 = 0
            r1 = 14
            Ee.f.b(r2, r3, r0, r1)
            r2 = 0
            return r2
    }

    @Override // J9.a
    public final void E(com.apple.android.music.mediaapi.models.MediaEntity r9, com.apple.android.music.mediaapi.models.MediaEntity r10, int r11) {
            r8 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r9, r0)
            Q(r8)
            Nj.j0 r0 = r8.f7405j
            I9.v r1 = new I9.v
            r7 = 0
            r5 = 0
            r2 = r8
            r3 = r9
            r4 = r10
            r6 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8 = 0
            Uj.d r9 = r2.f7409o
            r10 = 2
            Nj.C1699g.c(r9, r0, r8, r1, r10)
            return
    }

    @Override // J9.a
    public final void F(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r5, r0)
            J6.f$a r0 = J6.f.a.PLAYLIST_NAME
            java.lang.String r1 = r4.getPlaylistProperty(r0)
            boolean r1 = r5.equals(r1)
            if (r1 == 0) goto L12
            goto L3e
        L12:
            I9.y r1 = r4.f7403h     // Catch: java.lang.Exception -> L29
            ci.c r2 = new ci.c     // Catch: java.lang.Exception -> L29
            r2.<init>()     // Catch: java.lang.Exception -> L29
            java.lang.String r3 = "playlist_name_key"
            r2.put(r3, r5)     // Catch: java.lang.Exception -> L29
            ci.c r2 = r2.b()     // Catch: java.lang.Exception -> L29
            r1.i(r2)     // Catch: java.lang.Exception -> L29
            r4.setPlaylistProperty(r0, r5)     // Catch: java.lang.Exception -> L29
            return
        L29:
            r5 = move-exception
            r5.toString()
            K6.a r0 = K6.a.SESSION
            java.lang.String r5 = r5.getMessage()
            if (r5 != 0) goto L37
            java.lang.String r5 = ""
        L37:
            r1 = 12
            Ee.f r4 = r4.f7401f
            Ee.f.b(r4, r5, r0, r1)
        L3e:
            return
    }

    @Override // J9.a
    public final void G() {
            r2 = this;
            Xj.b r0 = r2.f7406k
            r1 = 0
            Nj.C1727u0.e(r0, r1)
            Nj.j0 r0 = r2.f7405j
            Nj.C1727u0.e(r0, r1)
            K9.j r2 = r2.f7404i
            r2.a()
            return
    }

    public final p064ci.c P(java.lang.String r4, G9.a r5) {
            r3 = this;
            ci.c r0 = new ci.c
            r0.<init>()
            int r1 = r4.length()
            if (r1 <= 0) goto L10
            java.lang.String r1 = "playlist_name_key"
            r0.put(r1, r4)
        L10:
            G9.g r4 = r3.f7417x
            java.util.ArrayList r4 = r4.f5160c
            java.lang.Object r4 = p042bi.v.m0(r4)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r1 = ""
            if (r4 != 0) goto L1f
            r4 = r1
        L1f:
            int r2 = r4.length()
            if (r2 <= 0) goto L2a
            java.lang.String r2 = "playlist_rationale_key"
            r0.put(r2, r4)
        L2a:
            K6.b r3 = r3.R()
            G9.f r4 = r5.f5146b
            r5 = 0
            if (r3 != 0) goto L41
            if (r4 == 0) goto L38
            java.lang.String r2 = r4.f5154a
            goto L39
        L38:
            r2 = r5
        L39:
            if (r2 == 0) goto L41
            int r2 = r2.length()
            if (r2 != 0) goto L51
        L41:
            if (r3 == 0) goto L46
            java.lang.String r3 = r3.f10692a
            goto L47
        L46:
            r3 = r5
        L47:
            if (r4 == 0) goto L4b
            java.lang.String r5 = r4.f5154a
        L4b:
            boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
            if (r3 != 0) goto L67
        L51:
            if (r4 == 0) goto L62
            gk.c$a r3 = gk.AbstractC5005c.f58899d
            r3.getClass()
            G9.f$b r5 = G9.f.Companion
            bk.c r5 = r5.serializer()
            java.lang.String r1 = r3.d(r5, r4)
        L62:
            java.lang.String r3 = "playlist_safety_key"
            r0.put(r3, r1)
        L67:
            ci.c r3 = r0.b()
            return r3
    }

    public final K6.b R() {
            r3 = this;
            I9.y r3 = r3.f7403h
            java.lang.String r0 = "playlist_safety_key"
            java.lang.String r3 = r3.e(r0)
            if (r3 == 0) goto L32
            int r0 = r3.length()     // Catch: java.lang.Exception -> L2e
            if (r0 != 0) goto L11
            goto L32
        L11:
            gk.c$a r0 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Exception -> L2e
            r0.getClass()     // Catch: java.lang.Exception -> L2e
            G9.f$b r1 = G9.f.Companion     // Catch: java.lang.Exception -> L2e
            bk.c r1 = r1.serializer()     // Catch: java.lang.Exception -> L2e
            java.lang.Object r3 = r0.b(r1, r3)     // Catch: java.lang.Exception -> L2e
            G9.f r3 = (G9.f) r3     // Catch: java.lang.Exception -> L2e
            K6.b r0 = new K6.b     // Catch: java.lang.Exception -> L2e
            java.lang.String r1 = r3.f5154a     // Catch: java.lang.Exception -> L2e
            java.lang.String r2 = r3.f5155b     // Catch: java.lang.Exception -> L2e
            java.lang.String r3 = r3.f5156c     // Catch: java.lang.Exception -> L2e
            r0.<init>(r1, r2, r3)     // Catch: java.lang.Exception -> L2e
            return r0
        L2e:
            r3 = move-exception
            r3.toString()
        L32:
            r3 = 0
            return r3
    }

    public final kotlin.Pair S(java.util.ArrayList r9) {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r9 = r9.iterator()
        Le:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L95
            java.lang.Object r2 = r9.next()
            java.lang.String r2 = (java.lang.String) r2
            I9.y r3 = r8.f7403h
            r3.getClass()
            java.lang.String r4 = "id"
            kotlin.jvm.internal.l.g(r2, r4)
            K9.h r3 = r3.f7547a
            o8.b<K9.g> r3 = r3.f10723b
            java.util.List r3 = r3.b()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r4 = r3 instanceof java.util.Collection
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L3f
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L3f
        L3d:
            r3 = r6
            goto L70
        L3f:
            java.util.Iterator r3 = r3.iterator()
        L43:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3d
            java.lang.Object r4 = r3.next()
            K9.g r4 = (K9.g) r4
            java.lang.String r7 = r4.f10719c
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L6c
            java.lang.Long r4 = r4.f10720d
            if (r4 == 0) goto L66
            java.lang.String r4 = r4.toString()
            if (r4 == 0) goto L66
            boolean r4 = r2.equals(r4)
            goto L67
        L66:
            r4 = r6
        L67:
            if (r4 == 0) goto L6a
            goto L6c
        L6a:
            r4 = r6
            goto L6d
        L6c:
            r4 = r5
        L6d:
            if (r4 == 0) goto L43
            r3 = r5
        L70:
            if (r3 != 0) goto L90
            K9.j r3 = r8.f7404i
            r3.getClass()
            java.util.LinkedHashMap<java.lang.String, K9.j$a> r3 = r3.f10733c
            java.lang.Object r3 = r3.get(r2)
            K9.j$a r3 = (K9.j.a) r3
            if (r3 == 0) goto L84
            int r3 = r3.f10738d
            goto L85
        L84:
            r3 = r6
        L85:
            if (r3 <= 0) goto L88
            goto L89
        L88:
            r5 = r6
        L89:
            if (r5 != 0) goto L90
            r0.add(r2)
            goto Le
        L90:
            r1.add(r2)
            goto Le
        L95:
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r1, r0)
            return r8
    }

    public final boolean T() {
            r1 = this;
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r1 = r1.f7407m
            boolean r0 = r1.isNull()
            if (r0 != 0) goto L10
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r1 = r1.get()
            if (r1 == 0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    public final void W(com.apple.android.music.mediaapi.repository.MediaApiResponse r10, boolean r11) {
            r9 = this;
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r10.getData()
            if (r0 == 0) goto L106
            int r0 = r0.length
            if (r0 != 0) goto Lb
            goto L106
        Lb:
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r10.getData()
            r1 = 0
            if (r0 == 0) goto L17
            r2 = 0
            r0 = r0[r2]
            r5 = r0
            goto L18
        L17:
            r5 = r1
        L18:
            if (r5 == 0) goto L1f
            java.lang.String r0 = r5.catalogId()
            goto L20
        L1f:
            r0 = r1
        L20:
            if (r0 == 0) goto L32
            int r0 = r0.length()
            if (r0 != 0) goto L29
            goto L32
        L29:
            if (r5 == 0) goto L30
            java.lang.String r0 = r5.catalogId()
            goto L38
        L30:
            r0 = r1
            goto L38
        L32:
            if (r5 == 0) goto L30
            java.lang.String r0 = r5.getUniversalCloudLibraryId()
        L38:
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            r2.getName()
            if (r5 == 0) goto L44
            r5.getPersistentId()
        L44:
            if (r5 == 0) goto L4f
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r5.getLibraryAttributes()
            if (r2 == 0) goto L4f
            r2.getUniversalCloudId()
        L4f:
            if (r5 == 0) goto L54
            r5.getId()
        L54:
            if (r5 == 0) goto L59
            r5.catalogId()
        L59:
            if (r5 == 0) goto L64
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r5.getLibraryAttributes()
            if (r2 == 0) goto L64
            r2.getCloudId()
        L64:
            java.util.Objects.toString(r5)
            r8 = 14
            if (r5 == 0) goto Lfe
            if (r0 == 0) goto Lfe
            boolean r0 = Gj.A.Q(r0)
            if (r0 == 0) goto L75
            goto Lfe
        L75:
            boolean r0 = r9.f7398c
            if (r0 == 0) goto L84
            if (r11 == 0) goto L7c
            goto L84
        L7c:
            java.lang.Exception r9 = new java.lang.Exception
            java.lang.String r10 = "Import - SmartPlaylist cannot be edited"
            r9.<init>(r10)
            throw r9
        L84:
            boolean r0 = r9.D(r5)
            if (r0 == 0) goto L91
            r5.toString()
            r9.Z()
            return
        L91:
            I9.d$i r2 = new I9.d$i
            r7 = 0
            r3 = r9
            r4 = r10
            r6 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            boolean r9 = r5 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
            r10 = 3
            Uj.d r11 = r3.f7409o
            if (r9 == 0) goto Lc3
            com.apple.android.medialibrary.playlist.events.e r9 = new com.apple.android.medialibrary.playlist.events.e
            com.apple.android.medialibrary.playlist.events.f$a r0 = com.apple.android.medialibrary.playlist.events.f.a.START_PROCESSING_ITEMS
            r9.<init>(r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> r0 = r3.f7400e
            r0.postValue(r9)
            com.apple.android.medialibrary.results.l r9 = r4.getSvQueryResults()
            if (r9 == 0) goto Lb7
            long[] r9 = r9.i()
        Lb7:
            I9.d$g r9 = new I9.d$g
            r9.<init>(r2, r1)
            Nj.J0 r9 = Nj.C1699g.c(r11, r1, r1, r9, r10)
            r3.f7414t = r9
            return
        Lc3:
            boolean r9 = r5 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r9 != 0) goto Le4
            boolean r0 = r5 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r0 != 0) goto Le4
            boolean r0 = r5 instanceof com.apple.android.music.mediaapi.models.Album
            if (r0 == 0) goto Ld0
            goto Le4
        Ld0:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Not supported container "
            r9.<init>(r10)
            r9.append(r5)
            java.lang.String r9 = r9.toString()
            Ee.f r10 = r3.f7401f
            Ee.f.b(r10, r9, r1, r8)
            return
        Le4:
            if (r9 == 0) goto Lf2
            com.apple.android.medialibrary.playlist.events.e r9 = new com.apple.android.medialibrary.playlist.events.e
            com.apple.android.medialibrary.playlist.events.f$a r0 = com.apple.android.medialibrary.playlist.events.f.a.START_PROCESSING_ITEMS
            r9.<init>(r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> r0 = r3.f7400e
            r0.postValue(r9)
        Lf2:
            I9.d$h r9 = new I9.d$h
            r9.<init>(r3, r4, r2, r1)
            Nj.J0 r9 = Nj.C1699g.c(r11, r1, r1, r9, r10)
            r3.f7414t = r9
            return
        Lfe:
            r3 = r9
            Ee.f r9 = r3.f7401f
            java.lang.String r10 = "selectContainer container is null"
            Ee.f.b(r9, r10, r1, r8)
        L106:
            return
    }

    public final void Y(boolean r2) {
            r1 = this;
            if (r2 == 0) goto L17
            r1.a()
            com.apple.android.medialibrary.playlist.events.d r2 = new com.apple.android.medialibrary.playlist.events.d
            com.apple.android.medialibrary.playlist.events.f$a r0 = com.apple.android.medialibrary.playlist.events.f.a.PROCESSING_COMPLETE
            r2.<init>(r0)
            I9.y r0 = r1.f7403h
            r0.g()
            androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> r1 = r1.f7400e
            r1.postValue(r2)
            return
        L17:
            r1.Z()
            return
    }

    public final void Z() {
            r3 = this;
            K9.j r0 = r3.f7404i
            K9.i r0 = r0.b()
            int r0 = r0.a()
            I9.y r1 = r3.f7403h
            r1.g()
            r1.g()
            com.apple.android.medialibrary.playlist.events.c r2 = new com.apple.android.medialibrary.playlist.events.c
            int r1 = r1.g()
            int r1 = r1 + r0
            r2.<init>(r1)
            androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> r3 = r3.f7400e
            r3.postValue(r2)
            return
    }

    @Override // J9.a
    public final void a() {
            r4 = this;
            K9.j r0 = r4.f7404i
            I9.y r1 = r4.f7403h     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            r1.a(r0)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            com.apple.android.medialibrary.playlist.events.d r1 = new com.apple.android.medialibrary.playlist.events.d     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            com.apple.android.medialibrary.playlist.events.f$a r2 = com.apple.android.medialibrary.playlist.events.f.a.PROCESSING_COMPLETE     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            I9.y r2 = r4.f7403h     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            r2.g()     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> r2 = r4.f7400e     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            r2.postValue(r1)     // Catch: java.lang.Throwable -> L1c java.lang.Exception -> L1e
            r0.a()
            return
        L1c:
            r4 = move-exception
            goto L37
        L1e:
            r1 = move-exception
            r1.toString()     // Catch: java.lang.Throwable -> L1c
            Ee.f r4 = r4.f7401f     // Catch: java.lang.Throwable -> L1c
            K6.a r2 = K6.a.SESSION     // Catch: java.lang.Throwable -> L1c
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L1c
            if (r1 != 0) goto L2e
            java.lang.String r1 = ""
        L2e:
            r3 = 12
            Ee.f.b(r4, r1, r2, r3)     // Catch: java.lang.Throwable -> L1c
            r0.a()
            return
        L37:
            r0.a()
            throw r4
    }

    @Override // J9.a
    public final kotlin.Unit b() {
            r3 = this;
            I9.j r0 = new I9.j
            r1 = 0
            r0.<init>(r3, r1)
            r2 = 3
            Uj.d r3 = r3.f7409o
            Nj.C1699g.c(r3, r1, r1, r0, r2)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    @Override // J9.a
    public final kotlin.Unit c() {
            r4 = this;
            I9.m r0 = new I9.m
            r1 = 0
            r0.<init>(r4, r1)
            r2 = 3
            Uj.d r3 = r4.f7409o
            Nj.J0 r0 = Nj.C1699g.c(r3, r1, r1, r0, r2)
            r4.f7411q = r0
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    @Override // J9.a
    public final java.lang.String d() {
            r0 = this;
            G9.g r0 = r0.f7417x
            G9.s r0 = r0.f5161d
            java.util.concurrent.atomic.AtomicReference<java.lang.String> r0 = r0.f5221b
            java.lang.Object r0 = r0.get()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // J9.a
    public final boolean f(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r2, r0)
            K9.j r1 = r1.f7404i
            r1.getClass()
            java.util.LinkedHashMap<java.lang.String, K9.j$a> r1 = r1.f10733c
            java.lang.String r2 = r2.getId()
            java.lang.Object r1 = r1.get(r2)
            K9.j$a r1 = (K9.j.a) r1
            r2 = 0
            if (r1 == 0) goto L1c
            int r1 = r1.f10738d
            goto L1d
        L1c:
            r1 = r2
        L1d:
            if (r1 <= 0) goto L21
            r1 = 1
            return r1
        L21:
            return r2
    }

    @Override // J9.a
    public final void g(com.apple.android.music.mediaapi.repository.MediaApiResponse r4) {
            r3 = this;
            java.lang.String r0 = "mediaApiResponse"
            kotlin.jvm.internal.l.g(r4, r0)
            I9.d$c r0 = new I9.d$c
            r1 = 0
            r0.<init>(r3, r4, r1)
            r4 = 3
            Uj.d r2 = r3.f7409o
            Nj.O r4 = Nj.C1699g.a(r2, r1, r1, r0, r4)
            r3.f7414t = r4
            return
    }

    @Override // J9.a
    public final java.lang.String getPlaylistProperty(J6.f.a r7) {
            r6 = this;
            java.lang.String r0 = "propertyType"
            kotlin.jvm.internal.l.g(r7, r0)
            r7.toString()
            boolean r0 = r6.T()
            java.lang.String r1 = ""
            if (r0 == 0) goto L43
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r6 = r6.f7407m
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r6 = r6.get()
            int r7 = r7.a()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r6 = r6.getPlaylistProperty(r7)
            if (r6 == 0) goto L25
            com.apple.android.mediaservices.javanative.common.Data$DataNative r7 = r6.get()
            goto L26
        L25:
            r7 = 0
        L26:
            if (r7 == 0) goto L42
            com.apple.android.mediaservices.javanative.common.Data$DataNative r7 = r6.get()
            long r2 = r7.getLength()
            r4 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 <= 0) goto L42
            com.apple.android.mediaservices.javanative.common.Data$DataNative r7 = r6.get()
            java.lang.String r7 = r7.toString()
            r6.deallocate()
            return r7
        L42:
            return r1
        L43:
            java.lang.String r6 = "getPlaylistProperty"
            V(r6)
            return r1
    }

    @Override // J9.a
    public final java.lang.String h() {
            r0 = this;
            G9.g r0 = r0.f7417x
            G9.s r0 = r0.f5161d
            java.util.concurrent.atomic.AtomicReference<java.lang.String> r0 = r0.f5222c
            java.lang.Object r0 = r0.get()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // J9.a
    public final java.lang.Long i() {
            r8 = this;
            I9.y r8 = r8.f7403h
            int r0 = r8.g()
            r1 = 0
            r3 = 0
            r4 = r1
        La:
            if (r3 >= r0) goto L34
            K9.h r6 = r8.f7547a
            o8.b<K9.g> r6 = r6.f10723b
            java.lang.Object r6 = r6.d(r3)
            K9.g r6 = (K9.g) r6
            if (r6 == 0) goto L1b
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r6.f10721e
            goto L1c
        L1b:
            r6 = 0
        L1c:
            if (r6 == 0) goto L2f
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto L2f
            java.lang.Long r6 = r6.getDurationInMillis()
            if (r6 == 0) goto L2f
            long r6 = r6.longValue()
            goto L30
        L2f:
            r6 = r1
        L30:
            long r4 = r4 + r6
            int r3 = r3 + 1
            goto La
        L34:
            r8 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r8
            long r4 = r4 / r0
            java.lang.Long r8 = new java.lang.Long
            r8.<init>(r4)
            return r8
    }

    @Override // J9.a
    public final boolean isPlaylistVisible() {
            r1 = this;
            boolean r0 = r1.T()
            if (r0 == 0) goto L11
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r1 = r1.f7407m
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r1 = r1.get()
            boolean r1 = r1.isPlaylistVisible()
            return r1
        L11:
            java.lang.String r1 = "isPlaylistVisible"
            V(r1)
            r1 = 0
            return r1
    }

    @Override // J9.a
    public final kotlin.Unit j(java.lang.String r5, K9.a r6) {
            r4 = this;
            java.lang.Thread.currentThread()
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r0.getThread()
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            Pj.c r0 = r4.f7410p
            Nj.I r1 = Nj.I.LAZY
            I9.n r2 = new I9.n
            r3 = 0
            r2.<init>(r4, r6, r5, r3)
            r5 = 1
            Uj.d r4 = r4.f7409o
            Nj.J0 r4 = Nj.C1699g.c(r4, r3, r1, r2, r5)
            r0.e(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    @Override // J9.a
    public final com.apple.android.music.mediaapi.models.MediaEntity k(int r3) {
            r2 = this;
            boolean r0 = r2.T()
            r1 = 0
            if (r0 == 0) goto L18
            I9.y r2 = r2.f7403h
            K9.h r2 = r2.f7547a
            o8.b<K9.g> r2 = r2.f10723b
            java.lang.Object r2 = r2.d(r3)
            K9.g r2 = (K9.g) r2
            if (r2 == 0) goto L18
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f10721e
            return r2
        L18:
            return r1
    }

    @Override // J9.a
    public final java.lang.Object l(com.apple.android.music.mediaapi.models.MediaEntity r4, com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.l r5) {
            r3 = this;
            Q(r3)
            Nj.j0 r0 = r3.f7405j
            I9.u r1 = new I9.u
            r2 = 0
            r1.<init>(r3, r4, r2)
            r4 = 2
            Uj.d r3 = r3.f7409o
            Nj.O r3 = Nj.C1699g.a(r3, r0, r2, r1, r4)
            java.lang.Object r3 = r3.O(r5)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L1b
            return r3
        L1b:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    @Override // J9.a
    public final java.lang.Object m(java.util.ArrayList r21, com.apple.android.music.mediaapi.models.MediaEntity r22, boolean r23, int r24, int r25, boolean r26, p150gi.c r27) {
            r20 = this;
            r1 = r20
            r6 = r21
            r0 = r27
            Ee.f r2 = r1.f7401f
            boolean r3 = r0 instanceof I9.r
            if (r3 == 0) goto L1c
            r3 = r0
            I9.r r3 = (I9.r) r3
            int r4 = r3.l
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r4 & r5
            if (r7 == 0) goto L1c
            int r4 = r4 - r5
            r3.l = r4
        L1a:
            r7 = r3
            goto L22
        L1c:
            I9.r r3 = new I9.r
            r3.<init>(r1, r0)
            goto L1a
        L22:
            java.lang.Object r0 = r7.f7524j
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r7.l
            r9 = 14
            r10 = 0
            r13 = 0
            r14 = 1
            if (r3 == 0) goto L59
            if (r3 != r14) goto L51
            int r1 = r7.f7523h
            boolean r2 = r7.f7521f
            int r3 = r7.f7522g
            boolean r4 = r7.f7520e
            kotlin.jvm.internal.B r5 = r7.f7519d
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r7.f7518c
            java.util.List r8 = r7.f7517b
            java.util.List r8 = (java.util.List) r8
            I9.d r7 = r7.f7516a
            p020ai.r.b(r0)
            r11 = r1
            r13 = r2
            r12 = r3
            r2 = r5
            r1 = r7
            r16 = 0
            r5 = r4
            r4 = r6
            goto L1ce
        L51:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L59:
            p020ai.r.b(r0)
            r6.size()
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            r6.size()
            java.util.Iterator r0 = r6.iterator()
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L77:
            boolean r5 = r0.hasNext()
            r15 = 2
            if (r5 == 0) goto L110
            java.lang.Object r5 = r0.next()
            r16 = 0
            java.lang.String r11 = "next(...)"
            kotlin.jvm.internal.l.f(r5, r11)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r5.getLibraryAttributes()
            boolean r12 = r11 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r12 == 0) goto L96
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r11
            goto L97
        L96:
            r11 = r10
        L97:
            if (r11 == 0) goto La7
            java.lang.Integer r12 = r11.getEndPointType()
            if (r12 != 0) goto La0
            goto La7
        La0:
            int r12 = r12.intValue()
            if (r12 != r15) goto La7
            goto Lb6
        La7:
            if (r11 == 0) goto Lb8
            java.lang.Integer r12 = r11.getEndPointType()
            if (r12 != 0) goto Lb0
            goto Lb8
        Lb0:
            int r12 = r12.intValue()
            if (r12 != r14) goto Lb8
        Lb6:
            r12 = r14
            goto Lb9
        Lb8:
            r12 = r13
        Lb9:
            boolean r15 = r1.f7399d
            if (r15 == 0) goto Ld7
            if (r11 == 0) goto Ld7
            long r18 = r11.getAssetAdamId()
            int r11 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r11 != 0) goto Ld7
            if (r12 == 0) goto Ld7
            int r11 = r6.size()
            if (r11 != r14) goto Ld7
            java.lang.String r0 = "trying to add uploaded item to collaborative playlist."
            Ee.f.b(r2, r0, r10, r9)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Ld7:
            if (r12 == 0) goto Le2
            java.lang.Long r11 = r5.getPersistentId()
            java.lang.String r11 = java.lang.String.valueOf(r11)
            goto Le6
        Le2:
            java.lang.String r11 = r5.getId()
        Le6:
            if (r11 == 0) goto L10b
            r5.getPersistentId()
            r4.add(r11)
            if (r12 != 0) goto Lf6
            java.lang.Long r12 = r5.getPersistentId()
            if (r12 == 0) goto L106
        Lf6:
            java.lang.Long r12 = r5.getPersistentId()
            if (r12 != 0) goto Lfe
            goto L77
        Lfe:
            long r18 = r12.longValue()
            int r12 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r12 != 0) goto L77
        L106:
            r3.put(r11, r5)
            goto L77
        L10b:
            r0.remove()
            goto L77
        L110:
            r16 = 0
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L120
            java.lang.String r0 = "mediaEntities list is empty"
            Ee.f.b(r2, r0, r10, r9)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L120:
            r6.size()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Set r2 = r3.keySet()
            java.util.Collection r2 = (java.util.Collection) r2
            r0.addAll(r2)
            Xj.b r0 = r1.f7406k
            I9.s r2 = new I9.s
            r2.<init>(r1, r3, r6, r10)
            Uj.d r3 = r1.f7409o
            Nj.J0 r0 = Nj.C1699g.c(r3, r0, r10, r2, r15)
            r1.f7413s = r0
            kotlin.Pair r3 = r1.S(r4)
            java.lang.Object r0 = r3.getFirst()
            java.util.List r0 = (java.util.List) r0
            int r11 = r0.size()
            kotlin.jvm.internal.B r2 = new kotlin.jvm.internal.B
            r2.<init>()
            r2.f62965a = r14
            if (r11 <= 0) goto L1ae
            java.util.concurrent.Semaphore r5 = new java.util.concurrent.Semaphore
            r5.<init>(r13)
            java.lang.Object r0 = r3.getSecond()
            java.util.List r0 = (java.util.List) r0
            com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r12 = new com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent
            int r15 = r0.size()
            int r0 = r6.size()
            r4 = r0
            I9.a r0 = new I9.a
            r13 = r4
            r4 = r24
            r0.<init>(r1, r2, r3, r4, r5)
            r12.<init>(r15, r13, r0)
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> r0 = r1.f7400e
            r0.postValue(r12)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            I9.t r3 = new I9.t
            r3.<init>(r5, r10)
            r7.f7516a = r1
            r7.f7517b = r6
            r4 = r22
            r7.f7518c = r4
            r7.f7519d = r2
            r5 = r23
            r7.f7520e = r5
            r12 = r25
            r7.f7522g = r12
            r13 = r26
            r7.f7521f = r13
            r7.f7523h = r11
            r7.l = r14
            java.lang.Object r0 = Nj.C1699g.f(r0, r3, r7)
            if (r0 != r8) goto L1cd
            return r8
        L1ae:
            r4 = r22
            r5 = r23
            r12 = r25
            r13 = r26
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.String r0 = r0.getName()
            java.lang.String r3 = "Select entity"
            java.lang.String r0 = A.b.e(r3, r0)
            java.lang.String r3 = r1.f7402g
            int r0 = android.util.Log.d(r3, r0)
            Nj.K.c(r0)
        L1cd:
            r8 = r6
        L1ce:
            if (r11 == 0) goto L1d6
            boolean r0 = r2.f62965a
            if (r0 == 0) goto L1d5
            goto L1d6
        L1d5:
            r14 = 0
        L1d6:
            java.lang.String r0 = r1.f7402g
            if (r14 == 0) goto L260
            if (r4 == 0) goto L1e1
            java.lang.String r0 = r4.catalogId()
            goto L1e2
        L1e1:
            r0 = r10
        L1e2:
            if (r0 == 0) goto L1f4
            int r0 = r0.length()
            if (r0 != 0) goto L1eb
            goto L1f4
        L1eb:
            if (r4 == 0) goto L1f2
            java.lang.String r0 = r4.catalogId()
            goto L1fa
        L1f2:
            r0 = r10
            goto L1fa
        L1f4:
            if (r4 == 0) goto L1f2
            java.lang.String r0 = r4.getUniversalCloudLibraryId()
        L1fa:
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r2 = r8.iterator()
        L200:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L25b
            java.lang.Object r3 = r2.next()
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            java.lang.String r4 = r3.getId()
            if (r4 == 0) goto L253
            if (r0 != 0) goto L21c
            java.lang.String r4 = r3.getId()
            kotlin.jvm.internal.l.d(r4)
            goto L21d
        L21c:
            r4 = r0
        L21d:
            K9.j r6 = r1.f7404i
            r6.getClass()
            java.lang.String r7 = r3.getId()
            if (r7 == 0) goto L248
            java.lang.Long r8 = r3.getPersistentId()
            if (r8 == 0) goto L23f
            long r14 = r8.longValue()
            r23 = r14
        L234:
            r25 = r3
            r22 = r4
            r20 = r6
            r21 = r7
            r26 = r12
            goto L242
        L23f:
            r23 = r16
            goto L234
        L242:
            r20.c(r21, r22, r23, r25, r26)
            r12 = r26
            goto L200
        L248:
            r3 = r6
            Ee.f r3 = r3.f10731a
            if (r3 == 0) goto L200
            java.lang.String r4 = "Id cannot be null when inserting to selection"
            Ee.f.b(r3, r4, r10, r9)
            goto L200
        L253:
            Ee.f r3 = r1.f7401f
            java.lang.String r4 = "Id cannot be null in addEntities"
            Ee.f.b(r3, r4, r10, r9)
            goto L200
        L25b:
            if (r13 == 0) goto L260
            r1.Y(r5)
        L260:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // J9.a
    public final void makePlaylistVisible(boolean r2) {
            r1 = this;
            boolean r0 = r1.T()
            if (r0 == 0) goto L27
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r1 = r1.f7407m     // Catch: java.lang.Exception -> L10
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r1 = r1.get()     // Catch: java.lang.Exception -> L10
            r1.makePlaylistVisible(r2)     // Catch: java.lang.Exception -> L10
            return
        L10:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "makePlaylistVisible I believe faulting not implemented message: "
            r2.<init>(r0)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            V(r1)
            return
        L27:
            java.lang.String r1 = "makePlaylistVisible"
            V(r1)
            return
    }

    @Override // J9.a
    public final void moveItemToIdx(int r2, int r3) {
            r1 = this;
            Q(r1)     // Catch: java.lang.Exception -> L11
            I9.y r0 = r1.f7403h     // Catch: java.lang.Exception -> L11
            r0.f(r2, r3)     // Catch: java.lang.Exception -> L11
            K9.b r2 = K9.b.MOVE     // Catch: java.lang.Exception -> L11
            r3 = 14
            r0 = 0
            X(r1, r2, r0, r0, r3)     // Catch: java.lang.Exception -> L11
            return
        L11:
            r2 = move-exception
            r2.toString()
            K6.a r3 = K6.a.SESSION
            java.lang.String r2 = r2.getMessage()
            if (r2 != 0) goto L1f
            java.lang.String r2 = ""
        L1f:
            r0 = 12
            Ee.f r1 = r1.f7401f
            Ee.f.b(r1, r2, r3, r0)
            return
    }

    @Override // J9.a
    public final void n(com.apple.android.music.mediaapi.models.MediaEntity r4, com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r3 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r4, r0)
            Nj.j0 r0 = r3.f7405j
            I9.d$d r1 = new I9.d$d
            r2 = 0
            r1.<init>(r3, r4, r5, r2)
            r4 = 2
            Uj.d r3 = r3.f7409o
            Nj.C1699g.c(r3, r0, r2, r1, r4)
            return
    }

    @Override // J9.a
    public final int numOfItems() {
            r0 = this;
            I9.y r0 = r0.f7403h
            int r0 = r0.g()
            return r0
    }

    @Override // J9.a
    public final boolean o(java.lang.String r2) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L1a
            K9.j r1 = r1.f7404i
            r1.getClass()
            java.util.LinkedHashMap<java.lang.String, K9.j$a> r1 = r1.f10733c
            java.lang.Object r1 = r1.get(r2)
            K9.j$a r1 = (K9.j.a) r1
            if (r1 == 0) goto L15
            int r1 = r1.f10738d
            goto L16
        L15:
            r1 = r0
        L16:
            if (r1 <= 0) goto L1a
            r1 = 1
            return r1
        L1a:
            return r0
    }

    @Override // J9.a
    public final boolean p() {
            r0 = this;
            I9.y r0 = r0.f7403h
            K9.h r0 = r0.f7547a
            o8.b<K9.g> r0 = r0.f10723b
            boolean r0 = r0.g()
            return r0
    }

    @Override // J9.a
    public final long playlistPersistentID() {
            r2 = this;
            boolean r0 = r2.T()
            if (r0 == 0) goto L11
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r2 = r2.f7407m
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r2 = r2.get()
            long r0 = r2.persistentID()
            return r0
        L11:
            long r0 = r2.f7397b
            return r0
    }

    @Override // J9.a
    public final void q(java.util.List<java.lang.Integer> r3) {
            r2 = this;
            r3.size()
            Q(r2)
            I9.y r0 = r2.f7403h     // Catch: java.lang.Exception -> Lc
            r0.h(r3)     // Catch: java.lang.Exception -> Lc
            return
        Lc:
            r3 = move-exception
            r3.toString()
            K6.a r0 = K6.a.SESSION
            java.lang.String r3 = r3.getMessage()
            if (r3 != 0) goto L1a
            java.lang.String r3 = ""
        L1a:
            r1 = 12
            Ee.f r2 = r2.f7401f
            Ee.f.b(r2, r3, r0, r1)
            return
    }

    @Override // J9.a
    public final kotlin.Unit r(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.m r4) {
            r3 = this;
            I9.y r0 = r3.f7403h
            K9.h r1 = r0.f7547a     // Catch: java.lang.Exception -> L2a
            o8.b<K9.g> r1 = r1.f10723b     // Catch: java.lang.Exception -> L2a
            boolean r1 = r1.g()     // Catch: java.lang.Exception -> L2a
            if (r1 == 0) goto L1a
            K9.h r1 = r0.f7547a     // Catch: java.lang.Exception -> L2a
            o8.b<K9.g> r1 = r1.f10723b     // Catch: java.lang.Exception -> L2a
            r1.h()     // Catch: java.lang.Exception -> L2a
            K9.h r1 = r0.f7547a     // Catch: java.lang.Exception -> L2a
            o8.b<K9.g> r1 = r1.f10723b     // Catch: java.lang.Exception -> L2a
            I9.y.d(r1)     // Catch: java.lang.Exception -> L2a
        L1a:
            r0.g()     // Catch: java.lang.Exception -> L2a
            r0 = 1
            r3.Y(r0)     // Catch: java.lang.Exception -> L2a
            K9.b r0 = K9.b.REDO     // Catch: java.lang.Exception -> L2a
            r1 = 14
            r2 = 0
            X(r3, r0, r2, r2, r1)     // Catch: java.lang.Exception -> L2a
            goto L46
        L2a:
            r0 = move-exception
            ei.e r4 = r4.getContext()
            Nj.C1727u0.i(r4)
            r0.toString()
            K6.a r4 = K6.a.SESSION
            java.lang.String r0 = r0.getMessage()
            if (r0 != 0) goto L3f
            java.lang.String r0 = ""
        L3f:
            r1 = 12
            Ee.f r3 = r3.f7401f
            Ee.f.b(r3, r0, r4, r1)
        L46:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    @Override // J9.a
    public final void release() {
            r5 = this;
            java.util.concurrent.atomic.AtomicReference<J9.a$c> r0 = r5.w
            java.util.Objects.toString(r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.f7408n
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 != 0) goto L10
            return
        L10:
            Nj.j0 r0 = r5.l
            I9.d$b r1 = new I9.d$b
            r2 = 0
            r1.<init>(r5, r2)
            r3 = 2
            Nj.G r4 = r5.f7396a
            Nj.J0 r0 = Nj.C1699g.c(r4, r0, r2, r1, r3)
            C9.k r1 = new C9.k
            r2 = 2
            r1.<init>(r5, r2)
            r0.G(r1)
            return
    }

    @Override // J9.a
    public final void removeItemAtIdx(int r1) {
            r0 = this;
            Q(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r1}
            java.util.ArrayList r1 = p042bi.o.p(r1)
            r0.q(r1)
            return
    }

    @Override // J9.a
    public final java.lang.String s() {
            r1 = this;
            J6.f$a r0 = J6.f.a.PLAYLIST_NAME
            java.lang.String r1 = r1.getPlaylistProperty(r0)
            return r1
    }

    @Override // J9.a
    public final androidx.lifecycle.MutableLiveData sessionLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> r0 = r0.f7400e
            return r0
    }

    @Override // J9.a
    public final com.apple.android.medialibrary.results.SVMediaError setPlaylistProperty(J6.f.a r4, java.lang.String r5) {
            r3 = this;
            java.lang.String r0 = "propertyType"
            kotlin.jvm.internal.l.g(r4, r0)
            r4.toString()
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            r0.<init>(r1)
            if (r5 == 0) goto L4f
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r1 = r3.f7407m
            boolean r2 = r1.isNull()
            if (r2 != 0) goto L4f
            boolean r3 = r3.T()
            if (r3 == 0) goto L49
            java.nio.charset.Charset r3 = Gj.C1150b.f5517b
            byte[] r3 = r5.getBytes(r3)
            java.lang.String r5 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            int r5 = r3.length
            r0 = 1
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r3 = com.apple.android.mediaservices.javanative.common.Data.DataPtr.create(r3, r5, r0)
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r5 = r1.get()
            int r4 = r4.a()
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r4 = r5.setPlaylistProperty(r4, r3)
            r3.deallocate()
            com.apple.android.medialibrary.results.SVMediaError r3 = new com.apple.android.medialibrary.results.SVMediaError
            int r4 = r4.errorCode()
            r3.<init>(r4)
            return r3
        L49:
            java.lang.String r3 = "setPlaylistProperty"
            V(r3)
            return r0
        L4f:
            java.lang.String r3 = "setPlaylistProperty maybe session null"
            V(r3)
            return r0
    }

    @Override // J9.a
    public final void t(J9.a.EnumC0078a r1) {
            r0 = this;
            java.lang.String r0 = "moveState"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.toString()
            J9.a$a r0 = J9.a.EnumC0078a.END
            if (r1 != r0) goto Le
            J9.a$a r0 = J9.a.EnumC0078a.START
        Le:
            return
    }

    @Override // J9.a
    public final kotlin.Unit u(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.s r4) {
            r3 = this;
            I9.y r0 = r3.f7403h
            K9.h r1 = r0.f7547a     // Catch: java.lang.Exception -> L2a
            o8.b<K9.g> r1 = r1.f10723b     // Catch: java.lang.Exception -> L2a
            boolean r1 = r1.c()     // Catch: java.lang.Exception -> L2a
            if (r1 == 0) goto L1a
            K9.h r1 = r0.f7547a     // Catch: java.lang.Exception -> L2a
            o8.b<K9.g> r1 = r1.f10723b     // Catch: java.lang.Exception -> L2a
            r1.i()     // Catch: java.lang.Exception -> L2a
            K9.h r1 = r0.f7547a     // Catch: java.lang.Exception -> L2a
            o8.b<K9.g> r1 = r1.f10723b     // Catch: java.lang.Exception -> L2a
            I9.y.d(r1)     // Catch: java.lang.Exception -> L2a
        L1a:
            r0.g()     // Catch: java.lang.Exception -> L2a
            r0 = 1
            r3.Y(r0)     // Catch: java.lang.Exception -> L2a
            K9.b r0 = K9.b.UNDO     // Catch: java.lang.Exception -> L2a
            r1 = 14
            r2 = 0
            X(r3, r0, r2, r2, r1)     // Catch: java.lang.Exception -> L2a
            goto L46
        L2a:
            r0 = move-exception
            ei.e r4 = r4.getContext()
            Nj.C1727u0.i(r4)
            r0.toString()
            K6.a r4 = K6.a.SESSION
            java.lang.String r0 = r0.getMessage()
            if (r0 != 0) goto L3f
            java.lang.String r0 = ""
        L3f:
            r1 = 12
            Ee.f r3 = r3.f7401f
            Ee.f.b(r3, r0, r4, r1)
        L46:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    @Override // J9.a
    public final com.apple.android.music.model.CoverArtworkRecipe v() {
            r2 = this;
            com.apple.android.music.model.CoverArtworkRecipe$Companion r0 = com.apple.android.music.model.CoverArtworkRecipe.Companion
            J6.f$a r1 = J6.f.a.PLAYLIST_COVER_ARTWORK_RECIPE
            java.lang.String r2 = r2.getPlaylistProperty(r1)
            com.apple.android.music.model.CoverArtworkRecipe r2 = r0.createCoverArtworkRecipe(r2)
            return r2
    }

    @Override // J9.a
    public final void w(com.apple.android.music.model.CoverArtworkRecipe r3) {
            r2 = this;
            java.lang.String r0 = "recipe"
            kotlin.jvm.internal.l.g(r3, r0)
            J6.f$a r0 = J6.f.a.PLAYLIST_COVER_ARTWORK_RECIPE
            java.lang.String r1 = r3.pack()
            r2.setPlaylistProperty(r0, r1)
            r3.toString()
            return
    }

    @Override // J9.a
    public final java.lang.Object x(kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.c> r8) {
            r7 = this;
            boolean r0 = r8 instanceof I9.d.e
            if (r0 == 0) goto L13
            r0 = r8
            I9.d$e r0 = (I9.d.e) r0
            int r1 = r0.f7435c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f7435c = r1
            goto L18
        L13:
            I9.d$e r0 = new I9.d$e
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f7433a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f7435c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r8)
            goto L4c
        L27:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L2f:
            p020ai.r.b(r8)
            Nj.j0 r8 = r7.l
            I9.d$f r2 = new I9.d$f
            r4 = 0
            r2.<init>(r7, r4)
            r5 = 2
            Nj.G r6 = r7.f7396a
            Nj.O r8 = Nj.C1699g.a(r6, r8, r4, r2, r5)
            r7.f7416v = r8
            r0.f7435c = r3
            java.lang.Object r8 = r8.O(r0)
            if (r8 != r1) goto L4c
            return r1
        L4c:
            com.apple.android.medialibrary.results.c r8 = (com.apple.android.medialibrary.results.c) r8
            if (r8 != 0) goto L5d
            com.apple.android.medialibrary.results.c r7 = new com.apple.android.medialibrary.results.c
            com.apple.android.medialibrary.results.SVMediaError r8 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.SavingPlaylistBusy
            r8.<init>(r0)
            r7.<init>(r8)
            return r7
        L5d:
            return r8
    }

    @Override // J9.a
    public final J9.a.c y() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<J9.a$c> r1 = r1.w
            java.lang.Object r1 = r1.get()
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            J9.a$c r1 = (J9.a.c) r1
            return r1
    }

    @Override // J9.a
    public final K9.i z() {
            r0 = this;
            K9.j r0 = r0.f7404i
            K9.i r0 = r0.b()
            return r0
    }
}

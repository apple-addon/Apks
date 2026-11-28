package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum N extends java.lang.Enum<com.apple.android.music.common.N> {
    private static final /* synthetic */ com.apple.android.music.common.N[] $VALUES = null;
    public static final com.apple.android.music.common.N INSTANCE = null;
    private static final int MAX_ALLOWED_ML_REQUEST_AT_A_TIME = 200;
    private static final int MIN_BUFFER_TIMEOUT = 200;
    private final java.lang.String TAG;
    private final java.util.Set<java.lang.Long> artistPidsWithoutArtwork;
    private final Dh.g<java.lang.Throwable, p522zh.c<com.apple.android.music.common.K>> artworkErrorHandling;
    private Ch.a<com.apple.android.music.common.K> artworkResultStream;
    private p522zh.d<com.apple.android.music.common.N.b> bindStreamInput;
    private final Dh.g<java.util.List<com.apple.android.music.common.O>, p522zh.c<com.apple.android.music.common.O>> capNumberOfRequests;
    private final Dh.g<com.apple.android.music.common.O, p522zh.c<com.apple.android.music.common.O>> initMLArtworkRequest;
    private final Dh.h<java.util.List<com.apple.android.music.common.K>> isArtworkNotEmpty;
    private final Dh.h<java.util.List<com.apple.android.music.common.O>> isNotEmpty;
    private final Dh.h<com.apple.android.music.common.O> networkCheck;
    private final Dh.g<com.apple.android.music.common.O, p522zh.c<com.apple.android.music.common.K>> processMLArtworkAndObserveResult;
    private final Dh.g<java.util.List<com.apple.android.music.common.K>, p522zh.c<com.apple.android.music.common.K>> queryAndSaveImageUrlsFromLibrary;
    private final Dh.g<java.util.List<com.apple.android.music.common.K>, p522zh.c<com.apple.android.music.common.K>> queryImageUrlsFromLibraryInternal;
    private p522zh.d<com.apple.android.music.common.O> streamInput;
    private final Dh.h<com.apple.android.music.common.O> unsatisfied4UpArtworkRequest;
    private final Dh.h<com.apple.android.music.common.O> unsatisfiedArtworkRequest;
    private final Dh.g<com.apple.android.music.common.O, com.apple.android.music.common.O> usePlaceholderOnRequest;
    private final Dh.g<com.apple.android.music.common.O, com.apple.android.music.common.O> useValidCached4UpArtwork;
    private final Dh.g<com.apple.android.music.common.O, com.apple.android.music.common.O> useValidCachedArtwork;
    private final Dh.g<java.lang.Throwable, p522zh.c<com.apple.android.music.common.O>> wrapperErrorHandling;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        java.lang.String getImageUrl(com.apple.android.music.model.ArtworkVariantType r1);

        void setImageUrl(java.lang.String r1, com.apple.android.music.model.ArtworkVariantType r2);

        void setImageUrlCacheKey(java.lang.String r1, com.apple.android.music.model.ArtworkVariantType r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.apple.android.music.common.N.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.common.O f40566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f40567b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f40568c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f40569d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.lang.String f40570e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f40571f;

        public b(com.apple.android.music.common.O r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f40566a = r1
                r0.f40567b = r2
                return
        }

        @Override // com.apple.android.music.common.N.a
        public final java.lang.String getImageUrl(com.apple.android.music.model.ArtworkVariantType r1) {
                r0 = this;
                boolean r1 = r0.f40569d
                if (r1 == 0) goto L7
                java.lang.String r0 = r0.f40568c
                return r0
            L7:
                java.lang.String r0 = r0.f40567b
                return r0
        }

        @Override // com.apple.android.music.common.N.a
        public final void setImageUrl(java.lang.String r1, com.apple.android.music.model.ArtworkVariantType r2) {
                r0 = this;
                r0.f40568c = r1
                r1 = 1
                r0.f40569d = r1
                return
        }

        @Override // com.apple.android.music.common.N.a
        public final void setImageUrlCacheKey(java.lang.String r1, com.apple.android.music.model.ArtworkVariantType r2) {
                r0 = this;
                r0.f40570e = r1
                r1 = 1
                r0.f40571f = r1
                return
        }
    }

    static {
            com.apple.android.music.common.N r0 = new com.apple.android.music.common.N
            r0.<init>()
            com.apple.android.music.common.N.INSTANCE = r0
            com.apple.android.music.common.N[] r0 = new com.apple.android.music.common.N[]{r0}
            com.apple.android.music.common.N.$VALUES = r0
            return
    }

    public N() {
            r19 = this;
            r0 = r19
            java.lang.String r2 = "INSTANCE"
            r3 = 0
            r0.<init>(r2, r3)
            java.lang.Class<com.apple.android.music.common.N> r2 = com.apple.android.music.common.N.class
            java.lang.String r2 = r2.getSimpleName()
            r0.TAG = r2
            java.util.concurrent.ConcurrentHashMap$KeySetView r2 = java.util.concurrent.ConcurrentHashMap.newKeySet()
            r0.artistPidsWithoutArtwork = r2
            G8.e r2 = new G8.e
            r4 = 2
            r2.<init>(r0, r4)
            r0.useValidCachedArtwork = r2
            G8.g r5 = new G8.g
            r6 = 5
            r5.<init>(r0, r6)
            r0.unsatisfiedArtworkRequest = r5
            J4.S r7 = new J4.S
            r8 = 6
            r7.<init>(r0, r8)
            r0.isNotEmpty = r7
            G8.i r9 = new G8.i
            r10 = 3
            r9.<init>(r0, r10)
            r0.capNumberOfRequests = r9
            J4.U r11 = new J4.U
            r11.<init>(r0)
            r0.wrapperErrorHandling = r11
            G8.k r11 = new G8.k
            r11.<init>(r0)
            r0.initMLArtworkRequest = r11
            G8.l r12 = new G8.l
            r12.<init>(r0, r10)
            r0.useValidCached4UpArtwork = r12
            J4.N0 r13 = new J4.N0
            r13.<init>(r0, r8)
            r0.usePlaceholderOnRequest = r13
            J4.Y r14 = new J4.Y
            r14.<init>(r0, r8)
            r0.unsatisfied4UpArtworkRequest = r14
            J3.t r8 = new J3.t
            r8.<init>()
            r0.networkCheck = r8
            G8.p r15 = new G8.p
            r15.<init>(r0, r10)
            r0.processMLArtworkAndObserveResult = r15
            r16 = r3
            B3.b r3 = new B3.b
            r3.<init>()
            r0.isArtworkNotEmpty = r3
            I6.t r1 = new I6.t
            r1.<init>(r0, r4)
            r0.queryImageUrlsFromLibraryInternal = r1
            G8.v r1 = new G8.v
            r1.<init>(r0)
            r0.artworkErrorHandling = r1
            G8.w r4 = new G8.w
            r4.<init>(r0, r10)
            r0.queryAndSaveImageUrlsFromLibrary = r4
            I3.u r10 = new I3.u
            r10.<init>(r0)
            zh.a r6 = p522zh.a.LATEST
            Ih.e r6 = p522zh.c.c(r10, r6)
            Ih.m r10 = new Ih.m
            r10.<init>(r6, r2)
            I3.v r2 = new I3.v
            r6 = 5
            r2.<init>(r0, r6)
            zh.a r6 = p522zh.a.BUFFER
            Ih.e r2 = p522zh.c.c(r2, r6)
            Oh.f r6 = Wh.a.f25062c
            Ih.n r2 = r2.e(r6)
            I3.w r6 = new I3.w
            r18 = r10
            r10 = 1
            r6.<init>(r0, r10)
            Ih.m r10 = new Ih.m
            r10.<init>(r2, r6)
            zh.l r2 = p502yh.a.a()
            Ih.n r2 = r10.e(r2)
            I.B0 r6 = new I.B0
            r6.<init>()
            Ih.m r10 = new Ih.m
            r10.<init>(r2, r6)
            r2 = 2
            zk.a[] r6 = new zk.a[r2]
            r6[r16] = r18
            r17 = 1
            r6[r17] = r10
            Ih.i r10 = new Ih.i
            r10.<init>(r6)
            Fh.a$h r6 = Fh.a.f4428a
            r16 = r1
            int r1 = p522zh.c.f87519a
            zh.c r2 = r10.d(r6, r2, r1)
            r2.getClass()
            Ih.g r6 = new Ih.g
            r6.<init>(r2, r5)
            Ih.p r2 = new Ih.p
            r2.<init>(r6)
            J3.n r5 = new J3.n
            r6 = 5
            r5.<init>(r0, r6)
            Ih.o r6 = new Ih.o
            r6.<init>(r2, r5)
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            r2 = r4
            r4 = 200(0xc8, double:9.9E-322)
            Ih.c r4 = r6.b(r4)
            Ih.g r5 = new Ih.g
            r5.<init>(r4, r7)
            zh.c r4 = r5.d(r9, r1, r1)
            zh.c r4 = r4.d(r11, r1, r1)
            r4.getClass()
            Ih.m r5 = new Ih.m
            r5.<init>(r4, r12)
            Ih.m r4 = new Ih.m
            r4.<init>(r5, r13)
            Ih.g r5 = new Ih.g
            r5.<init>(r4, r14)
            Ih.g r4 = new Ih.g
            r4.<init>(r5, r8)
            zh.c r4 = r4.d(r15, r1, r1)
            r5 = 100
            Ih.c r4 = r4.b(r5)
            Ih.g r5 = new Ih.g
            r5.<init>(r4, r3)
            zh.c r1 = r5.d(r2, r1, r1)
            r1.getClass()
            Ih.q r2 = new Ih.q
            r3 = r16
            r2.<init>(r1, r3)
            zh.l r1 = p502yh.a.a()
            Ih.n r1 = r2.e(r1)
            Ih.r r1 = r1.f()
            r0.artworkResultStream = r1
            Rh.d r0 = new Rh.d
            r0.<init>()
            r1.i(r0)
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.common.N r0, Ih.e.b r1) {
            r0.streamInput = r1
            return
    }

    public static void e(com.apple.android.music.common.N r1, Ih.e.b r2) {
            r1.getClass()
            Ih.e$i r0 = new Ih.e$i
            r0.<init>(r2)
            r1.bindStreamInput = r0
            return
    }

    public static Ih.j g(com.apple.android.music.common.N r1, com.apple.android.music.common.O r2) {
            r1.getClass()
            java.util.ArrayList r0 = r2.f40601e
            r0.size()
            Ch.a<com.apple.android.music.common.K> r1 = r1.artworkResultStream
            r1.g(r2)
            java.util.ArrayList r1 = r2.f40601e
            java.lang.String r2 = "source is null"
            java.util.Objects.requireNonNull(r1, r2)
            Ih.j r2 = new Ih.j
            r2.<init>(r1)
            return r2
    }

    public static void n(com.apple.android.music.common.N r15, java.util.List r16, boolean r17, java.util.ArrayList r18, java.util.concurrent.CountDownLatch r19, java.util.Map r20) {
            r0 = r20
            r15.getClass()
            java.util.Iterator r1 = r16.iterator()
        L9:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L11a
            java.lang.Object r2 = r1.next()
            com.apple.android.music.common.K r2 = (com.apple.android.music.common.K) r2
            long r3 = r2.f40487a
            java.lang.String r3 = java.lang.String.valueOf(r3)
            boolean r4 = r0.containsKey(r3)
            r5 = 0
            r6 = 1
            r7 = 6
            if (r4 == 0) goto L7a
            java.lang.Object r4 = r0.get(r3)     // Catch: java.io.IOException -> L7a
            java.util.Vector r4 = (java.util.Vector) r4     // Catch: java.io.IOException -> L7a
            java.util.Iterator r4 = r4.iterator()     // Catch: java.io.IOException -> L7a
        L2e:
            boolean r8 = r4.hasNext()     // Catch: java.io.IOException -> L7a
            if (r8 == 0) goto L9
            java.lang.Object r8 = r4.next()     // Catch: java.io.IOException -> L7a
            v6.a$a r8 = (p434v6.a.C0853a) r8     // Catch: java.io.IOException -> L7a
            java.lang.String r9 = r8.f77396b     // Catch: java.io.IOException -> L7a
            com.apple.android.music.model.ArtworkVariantType r10 = r8.f77397c
            java.lang.String r9 = p179i7.e.b(r9, r6)     // Catch: java.io.IOException -> L7a
            java.lang.String r11 = r8.f77395a     // Catch: java.io.IOException -> L7a
            com.apple.android.music.model.ArtworkVariantType r12 = r2.f40494h     // Catch: java.io.IOException -> L7a
            java.util.Objects.toString(r10)     // Catch: java.io.IOException -> L7a
            java.util.Objects.toString(r12)     // Catch: java.io.IOException -> L7a
            java.lang.String r8 = r8.f77396b     // Catch: java.io.IOException -> L7a
            if (r8 == 0) goto L58
            boolean r8 = android.webkit.URLUtil.isValidUrl(r8)     // Catch: java.io.IOException -> L7a
            if (r8 == 0) goto L58
            r8 = r6
            goto L59
        L58:
            r8 = r5
        L59:
            if (r8 == 0) goto L2e
            long r13 = r2.f40487a     // Catch: java.io.IOException -> L7a
            java.lang.String r8 = q(r13, r11, r10)     // Catch: java.io.IOException -> L7a
            if (r8 == 0) goto L68
            i7.j r11 = p179i7.j.INSTANCE     // Catch: java.io.IOException -> L7a
            r11.g(r8, r9)     // Catch: java.io.IOException -> L7a
        L68:
            int r8 = r2.f40489c     // Catch: java.io.IOException -> L7a
            if (r8 != r7) goto L75
            com.apple.android.music.model.ArtworkVariantType r8 = com.apple.android.music.model.ArtworkVariantType.DEFAULT     // Catch: java.io.IOException -> L7a
            if (r10 != r8) goto L75
            i7.j r8 = p179i7.j.INSTANCE     // Catch: java.io.IOException -> L7a
            r8.n(r3, r9)     // Catch: java.io.IOException -> L7a
        L75:
            if (r10 != r12) goto L2e
            r2.f40490d = r9     // Catch: java.io.IOException -> L7a
            goto L2e
        L7a:
            int r4 = r2.f40489c
            r8 = 3
            if (r4 != r8) goto Lf9
            long r8 = r2.f40488b
            r10 = 0
            int r4 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r4 == 0) goto Lf9
            M6.d r4 = F9.o.h(r6, r8)
            java.util.List r8 = java.util.Collections.singletonList(r4)     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            zh.m r8 = z(r8, r5)     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            java.lang.Object r8 = r8.d()     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            java.util.Map r8 = (java.util.Map) r8     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            long r9 = r2.f40488b     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            boolean r10 = r8.containsKey(r9)     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            if (r10 == 0) goto Lf1
            java.lang.Object r8 = r8.get(r9)     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            java.util.Vector r8 = (java.util.Vector) r8     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
        Laf:
            boolean r9 = r8.hasNext()     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            if (r9 == 0) goto Lec
            java.lang.Object r9 = r8.next()     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            v6.a$a r9 = (p434v6.a.C0853a) r9     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            java.lang.String r10 = r9.f77396b     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            com.apple.android.music.model.ArtworkVariantType r11 = r9.f77397c
            java.lang.String r10 = p179i7.e.b(r10, r6)     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            com.apple.android.music.model.ArtworkVariantType r12 = r2.f40494h     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            java.util.Objects.toString(r11)     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            java.lang.String r13 = r9.f77396b     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            if (r13 == 0) goto Ld4
            boolean r13 = android.webkit.URLUtil.isValidUrl(r13)     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            if (r13 == 0) goto Ld4
            r13 = r6
            goto Ld5
        Ld4:
            r13 = r5
        Ld5:
            if (r13 == 0) goto Laf
            long r13 = r2.f40488b     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            java.lang.String r9 = r9.f77395a     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            java.lang.String r9 = q(r13, r9, r11)     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            i7.j r13 = p179i7.j.INSTANCE     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            r13.g(r9, r10)     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            if (r11 != r12) goto Laf
            r2.f40490d = r10     // Catch: java.lang.Throwable -> Le9 java.lang.Exception -> Lf1
            goto Laf
        Le9:
            r0 = move-exception
            r15 = r0
            goto Lf5
        Lec:
            r4.d()
            goto L9
        Lf1:
            r4.d()
            goto Lf9
        Lf5:
            r4.d()
            throw r15
        Lf9:
            if (r17 == 0) goto L116
            boolean r3 = r0.containsKey(r3)
            if (r3 != 0) goto L116
            int r3 = r2.f40489c
            if (r3 != r7) goto L116
            com.apple.android.music.model.ArtworkVariantType r3 = r2.f40494h
            com.apple.android.music.model.ArtworkVariantType r4 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            if (r3 != r4) goto L116
            java.util.Set<java.lang.Long> r3 = r15.artistPidsWithoutArtwork
            long r6 = r2.f40487a
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
            r3.add(r4)
        L116:
            r2.f40492f = r5
            goto L9
        L11a:
            java.util.Iterator r15 = r18.iterator()
        L11e:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L12e
            java.lang.Object r0 = r15.next()
            M6.d r0 = (M6.d) r0
            r0.d()
            goto L11e
        L12e:
            r19.countDown()
            return
    }

    public static Ih.q o(com.apple.android.music.common.N r2, com.apple.android.music.common.O r3) {
            r2.getClass()
            com.apple.android.music.model.CollectionItemView r0 = r3.f40600d
            r0.getId()
            com.apple.android.music.model.CollectionItemView r0 = r3.f40600d
            r0.getTitle()
            r0.getContentType()
            Ih.l r0 = new Ih.l
            r0.<init>(r3)
            Oh.f r3 = Wh.a.f25062c
            Ih.n r3 = r0.e(r3)
            J3.v r0 = new J3.v
            r1 = 3
            r0.<init>(r1)
            Ih.m r1 = new Ih.m
            r1.<init>(r3, r0)
            Dh.g<java.lang.Throwable, zh.c<com.apple.android.music.common.O>> r2 = r2.wrapperErrorHandling
            java.lang.String r3 = "fallbackSupplier is null"
            java.util.Objects.requireNonNull(r2, r3)
            Ih.q r3 = new Ih.q
            r3.<init>(r1, r2)
            return r3
    }

    public static Ih.q p(com.apple.android.music.common.N r2, java.util.List r3) {
            r2.getClass()
            java.lang.String r0 = "item is null"
            java.util.Objects.requireNonNull(r3, r0)
            Ih.l r0 = new Ih.l
            r0.<init>(r3)
            Oh.f r3 = Wh.a.f25062c
            Ih.n r3 = r0.e(r3)
            Dh.g<java.util.List<com.apple.android.music.common.K>, zh.c<com.apple.android.music.common.K>> r0 = r2.queryImageUrlsFromLibraryInternal
            int r1 = p522zh.c.f87519a
            zh.c r3 = r3.d(r0, r1, r1)
            Dh.g<java.lang.Throwable, zh.c<com.apple.android.music.common.K>> r2 = r2.artworkErrorHandling
            r3.getClass()
            java.lang.String r0 = "fallbackSupplier is null"
            java.util.Objects.requireNonNull(r2, r0)
            Ih.q r0 = new Ih.q
            r0.<init>(r3, r2)
            return r0
    }

    public static java.lang.String q(long r1, java.lang.String r3, com.apple.android.music.model.ArtworkVariantType r4) {
            if (r3 == 0) goto La
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            java.lang.String r1 = r(r0, r1, r3, r4)
            return r1
    }

    public static java.lang.String r(boolean r0, long r1, java.lang.String r3, com.apple.android.music.model.ArtworkVariantType r4) {
            if (r0 == 0) goto L25
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = "_"
            r0.append(r1)
            int r2 = r3.hashCode()
            r0.append(r2)
            r0.append(r1)
            int r1 = r4.getValue()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        L25:
            r0 = 0
            return r0
    }

    public static java.lang.String s(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            if (r1 != 0) goto L3
            goto L10
        L3:
            java.lang.String r1 = t(r1)     // Catch: java.io.IOException -> L10
            if (r1 == 0) goto L10
            i7.j r0 = p179i7.j.INSTANCE     // Catch: java.io.IOException -> L10
            java.lang.String r1 = r0.q(r1)     // Catch: java.io.IOException -> L10
            return r1
        L10:
            r1 = 0
            return r1
    }

    public static java.lang.String t(com.apple.android.music.mediaapi.models.MediaEntity r6) {
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = r6.getFetchableArtworkToken()
            com.apple.android.music.model.CollectionItemView r0 = r6.toCollectionItemView(r0)
            r2 = 1
            boolean r3 = com.apple.android.music.model.Album.isRepresentingMediaType(r0, r2)
            r4 = 0
            if (r3 != 0) goto L2c
            r3 = 4
            boolean r0 = com.apple.android.music.model.Album.isRepresentingMediaType(r0, r3)
            if (r0 == 0) goto L1d
            goto L2c
        L1d:
            java.lang.Long r0 = r6.getPersistentId()
            if (r0 == 0) goto L49
            java.lang.Long r6 = r6.getPersistentId()
            long r4 = r6.longValue()
            goto L49
        L2c:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r6.getLibraryAttributes()
            boolean r3 = r0 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r3 == 0) goto L3b
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r0
            long r4 = r0.getRepresentativeItemPersistentId()
            goto L49
        L3b:
            java.lang.Long r0 = r6.getPersistentId()
            if (r0 == 0) goto L49
            java.lang.Long r6 = r6.getPersistentId()
            long r4 = r6.longValue()
        L49:
            if (r1 == 0) goto L52
            boolean r6 = r1.isEmpty()
            if (r6 != 0) goto L52
            goto L53
        L52:
            r2 = 0
        L53:
            com.apple.android.music.model.ArtworkVariantType r6 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            java.lang.String r6 = r(r2, r4, r1, r6)
            return r6
    }

    public static void u(com.apple.android.music.model.CollectionItemView r1, com.apple.android.music.model.ArtworkVariantType r2) {
            r1.getId()
            java.util.Objects.toString(r2)
            r1.getTitle()
            r1.getImageUrl()
            r1.getPersistentId()
            java.util.Map r1 = r1.getAllArtworkTokens()
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L1b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r0 = r2.getKey()
            java.util.Objects.toString(r0)
            java.lang.Object r0 = r2.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r0.getClass()
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            goto L1b
        L3e:
            return
    }

    public static com.apple.android.music.common.N valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.common.N> r0 = com.apple.android.music.common.N.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.common.N r1 = (com.apple.android.music.common.N) r1
            return r1
    }

    public static com.apple.android.music.common.N[] values() {
            com.apple.android.music.common.N[] r0 = com.apple.android.music.common.N.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.common.N[] r0 = (com.apple.android.music.common.N[]) r0
            return r0
    }

    public static p522zh.m z(java.util.List r3, boolean r4) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            boolean r1 = F9.o.t()
            if (r1 == 0) goto L31
            if (r3 == 0) goto L31
            boolean r1 = r3.isEmpty()
            if (r1 == 0) goto L14
            goto L31
        L14:
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r4 == 0) goto L1d
            com.apple.android.medialibrary.library.MediaLibrary$c r4 = com.apple.android.medialibrary.library.MediaLibrary.c.Screenshot
            goto L1f
        L1d:
            com.apple.android.medialibrary.library.MediaLibrary$c r4 = com.apple.android.medialibrary.library.MediaLibrary.c.Unknown
        L1f:
            r2 = 1
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            zh.m r4 = r1.w(r3, r4, r2)
            H6.b r1 = new H6.b
            r2 = 4
            r1.<init>(r3, r2, r0)
            Mh.l r3 = r4.h(r1)
            return r3
        L31:
            Mh.k r3 = p522zh.m.g(r0)
            return r3
    }

    public final void v(com.apple.android.music.common.O r18, com.apple.android.music.common.N.a r19) {
            r17 = this;
            r0 = r18
            r1 = r19
            java.lang.String r2 = "error url"
            com.apple.android.music.model.CollectionItemView r3 = r0.f40600d
            com.apple.android.music.model.ArtworkVariantType r0 = r0.f40599c
            java.lang.String r4 = r1.getImageUrl(r0)
            boolean r4 = p338q8.G0.h(r4, r3)
            if (r4 == 0) goto L1b
            r3.getId()
            r3.getTitle()
            return
        L1b:
            int r4 = r3.getContentType()
            r5 = 1
            r6 = 36
            if (r4 == r5) goto L30
            int r4 = r3.getContentType()
            if (r4 != r6) goto L2b
            goto L30
        L2b:
            long r7 = r3.getPersistentId()
            goto L34
        L30:
            long r7 = r3.getCollectionPersistentId()
        L34:
            r3.getTitle()
            r3.getContentType()
            boolean r4 = com.apple.android.music.model.Album.isRepresentingMediaType(r3, r5)
            r9 = 4
            if (r4 != 0) goto L47
            boolean r4 = com.apple.android.music.model.Album.isRepresentingMediaType(r3, r9)
            if (r4 == 0) goto L5e
        L47:
            boolean r4 = r3 instanceof com.apple.android.music.model.extensions.Delegator
            if (r4 == 0) goto L53
            r4 = r3
            com.apple.android.music.model.extensions.Delegator r4 = (com.apple.android.music.model.extensions.Delegator) r4
            java.lang.Object r4 = r4.getDelegate()
            goto L54
        L53:
            r4 = r3
        L54:
            boolean r10 = r4 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r10 == 0) goto L5e
            com.apple.android.music.model.AlbumCollectionItem r4 = (com.apple.android.music.model.AlbumCollectionItem) r4
            long r7 = r4.getRepresentativeItemPersistentID()
        L5e:
            int r4 = r3.getContentType()
            r10 = 0
            if (r4 != r9) goto La3
            gc.d r4 = p144gc.d.d()
            com.apple.android.music.AppleMusicApplication r11 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r11 = com.apple.android.music.AppleMusicApplication.a.a()
            r4.getClass()
            boolean r4 = p144gc.d.f(r11)
            if (r4 != 0) goto La3
            java.util.Map r4 = r3.getAllArtworkTokens()     // Catch: java.io.IOException -> L9d
            java.lang.Object r4 = r4.get(r0)     // Catch: java.io.IOException -> L9d
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.io.IOException -> L9d
            if (r4 == 0) goto L8c
            boolean r11 = r4.isEmpty()     // Catch: java.io.IOException -> L9d
            if (r11 != 0) goto L8c
            r11 = r5
            goto L8d
        L8c:
            r11 = r10
        L8d:
            java.lang.String r4 = r(r11, r7, r4, r0)     // Catch: java.io.IOException -> L9d
            if (r4 == 0) goto La0
            i7.j r11 = p179i7.j.INSTANCE     // Catch: java.io.IOException -> L9d
            java.lang.String r4 = r11.q(r4)     // Catch: java.io.IOException -> L9d
            if (r4 == 0) goto La0
            r4 = r5
            goto La1
        L9d:
            r3.getTitle()
        La0:
            r4 = r10
        La1:
            r4 = r4 ^ r5
            goto La4
        La3:
            r4 = r10
        La4:
            int r11 = r3.getContentType()
            if (r11 != r9) goto Lac
            if (r4 == 0) goto Lbd
        Lac:
            boolean r4 = p179i7.a.i(r7)
            if (r4 == 0) goto Lbd
            java.lang.String r2 = p179i7.a.f(r7)
            r3.getTitle()
            r1.setImageUrl(r2, r0)
            return
        Lbd:
            r4 = 0
            java.util.Map r9 = r3.getAllArtworkTokens()     // Catch: java.io.IOException -> L16c
            java.lang.Object r9 = r9.get(r0)     // Catch: java.io.IOException -> L16c
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.io.IOException -> L16c
            if (r9 == 0) goto Ld2
            boolean r11 = r9.isEmpty()     // Catch: java.io.IOException -> L16c
            if (r11 != 0) goto Ld2
            r11 = r5
            goto Ld3
        Ld2:
            r11 = r10
        Ld3:
            java.lang.String r12 = r(r11, r7, r9, r0)     // Catch: java.io.IOException -> L16c
            if (r12 == 0) goto Le0
            i7.j r13 = p179i7.j.INSTANCE     // Catch: java.io.IOException -> L16c
            java.lang.String r13 = r13.q(r12)     // Catch: java.io.IOException -> L16c
            goto Le1
        Le0:
            r13 = r4
        Le1:
            if (r13 == 0) goto Lf1
            boolean r14 = android.webkit.URLUtil.isValidUrl(r13)     // Catch: java.io.IOException -> L16c
            if (r14 == 0) goto Lf1
            r1.setImageUrl(r13, r0)     // Catch: java.io.IOException -> L16c
            r1.setImageUrlCacheKey(r12, r0)     // Catch: java.io.IOException -> L16c
            goto L16f
        Lf1:
            com.apple.android.music.model.ArtworkVariantType r13 = com.apple.android.music.model.ArtworkVariantType.DEFAULT     // Catch: java.io.IOException -> L16c
            if (r0 != r13) goto Lfc
            i7.j r14 = p179i7.j.INSTANCE     // Catch: java.io.IOException -> L16c
            java.lang.String r14 = r14.p(r7)     // Catch: java.io.IOException -> L16c
            goto Lfd
        Lfc:
            r14 = r4
        Lfd:
            boolean r15 = android.webkit.URLUtil.isValidUrl(r14)     // Catch: java.io.IOException -> L16c
            if (r15 != 0) goto L10b
            if (r12 == 0) goto L10b
            i7.j r14 = p179i7.j.INSTANCE     // Catch: java.io.IOException -> L16c
            java.lang.String r14 = r14.q(r12)     // Catch: java.io.IOException -> L16c
        L10b:
            r15 = 6
            if (r14 == 0) goto L133
            boolean r16 = android.webkit.URLUtil.isValidUrl(r14)     // Catch: java.io.IOException -> L16c
            if (r16 == 0) goto L133
            r1.setImageUrl(r14, r0)     // Catch: java.io.IOException -> L16c
            if (r12 != 0) goto L124
            int r9 = r3.getContentType()     // Catch: java.io.IOException -> L16c
            if (r9 != r15) goto L124
            java.lang.String r9 = java.lang.String.valueOf(r7)     // Catch: java.io.IOException -> L16c
            goto L125
        L124:
            r9 = r12
        L125:
            r1.setImageUrlCacheKey(r9, r0)     // Catch: java.io.IOException -> L16c
            if (r11 == 0) goto L16f
            i7.j r9 = p179i7.j.INSTANCE     // Catch: java.io.IOException -> L16c
            r9.u(r7)     // Catch: java.io.IOException -> L16c
            r9.g(r12, r14)     // Catch: java.io.IOException -> L16c
            goto L16f
        L133:
            if (r11 == 0) goto L152
            android.net.Uri r11 = android.net.Uri.parse(r9)     // Catch: java.io.IOException -> L16c
            if (r11 == 0) goto L148
            java.lang.String r12 = "file"
            java.lang.String r11 = r11.getScheme()     // Catch: java.io.IOException -> L16c
            boolean r11 = r12.equalsIgnoreCase(r11)     // Catch: java.io.IOException -> L16c
            if (r11 == 0) goto L148
            goto L14e
        L148:
            boolean r11 = android.webkit.URLUtil.isValidUrl(r9)     // Catch: java.io.IOException -> L16c
            if (r11 == 0) goto L152
        L14e:
            r1.setImageUrl(r9, r0)     // Catch: java.io.IOException -> L16c
            goto L16f
        L152:
            int r9 = r3.getContentType()     // Catch: java.io.IOException -> L16c
            if (r9 != r15) goto L16f
            if (r0 != r13) goto L16f
            r9 = r17
            java.util.Set<java.lang.Long> r9 = r9.artistPidsWithoutArtwork     // Catch: java.io.IOException -> L16c
            java.lang.Long r11 = java.lang.Long.valueOf(r7)     // Catch: java.io.IOException -> L16c
            boolean r9 = r9.contains(r11)     // Catch: java.io.IOException -> L16c
            if (r9 == 0) goto L16f
            r1.setImageUrl(r2, r0)     // Catch: java.io.IOException -> L16c
            goto L16f
        L16c:
            r1.setImageUrl(r2, r0)
        L16f:
            java.lang.String r2 = r1.getImageUrl(r0)
            if (r2 != 0) goto L1ce
            int r2 = r3.getContentType()
            if (r2 == r5) goto L181
            int r2 = r3.getContentType()
            if (r2 != r6) goto L1ce
        L181:
            long r11 = r3.getPersistentId()
            r13 = 0
            int r2 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r2 == 0) goto L1ce
            int r2 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r2 == 0) goto L1ce
            boolean r2 = p179i7.a.i(r11)
            if (r2 == 0) goto L1a0
            java.lang.String r2 = p179i7.a.f(r11)
            r3.getTitle()
            r1.setImageUrl(r2, r0)
            return
        L1a0:
            java.util.Map r2 = r3.getAllArtworkTokens()     // Catch: java.io.IOException -> L1ce
            java.lang.Object r2 = r2.get(r0)     // Catch: java.io.IOException -> L1ce
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.io.IOException -> L1ce
            if (r2 == 0) goto L1b3
            boolean r3 = r2.isEmpty()     // Catch: java.io.IOException -> L1ce
            if (r3 != 0) goto L1b3
            goto L1b4
        L1b3:
            r5 = r10
        L1b4:
            java.lang.String r2 = r(r5, r11, r2, r0)     // Catch: java.io.IOException -> L1ce
            if (r2 == 0) goto L1c0
            i7.j r3 = p179i7.j.INSTANCE     // Catch: java.io.IOException -> L1ce
            java.lang.String r4 = r3.q(r2)     // Catch: java.io.IOException -> L1ce
        L1c0:
            if (r4 == 0) goto L1ce
            boolean r3 = android.webkit.URLUtil.isValidUrl(r4)     // Catch: java.io.IOException -> L1ce
            if (r3 == 0) goto L1ce
            r1.setImageUrl(r4, r0)     // Catch: java.io.IOException -> L1ce
            r1.setImageUrlCacheKey(r2, r0)     // Catch: java.io.IOException -> L1ce
        L1ce:
            return
    }

    public final void w(com.apple.android.music.model.extensions.DelegatingCollectionItemView r2) {
            r1 = this;
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            r1.x(r2, r0)
            return
    }

    public final void x(com.apple.android.music.model.extensions.DelegatingCollectionItemView r2, com.apple.android.music.model.ArtworkVariantType r3) {
            r1 = this;
            u(r2, r3)
            zh.d<com.apple.android.music.common.O> r1 = r1.streamInput
            com.apple.android.music.common.O r0 = new com.apple.android.music.common.O
            r0.<init>(r2, r3)
            r1.c(r0)
            return
    }

    public final void y(com.apple.android.music.model.CollectionItemView r3, com.apple.android.music.model.ArtworkVariantType r4) {
            r2 = this;
            u(r3, r4)
            zh.d<com.apple.android.music.common.N$b> r2 = r2.bindStreamInput
            com.apple.android.music.common.N$b r0 = new com.apple.android.music.common.N$b
            com.apple.android.music.common.O r1 = new com.apple.android.music.common.O
            r1.<init>(r3, r4)
            java.lang.String r3 = r3.getImageUrl(r4)
            r0.<init>(r1, r3)
            r2.c(r0)
            return
    }
}

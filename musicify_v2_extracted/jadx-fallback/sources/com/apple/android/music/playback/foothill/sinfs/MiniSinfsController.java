package com.apple.android.music.playback.foothill.sinfs;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ4\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0086@¢\u0006\u0002\u0010\u000fJV\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00110\u0011j\u0002`\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0082@¢\u0006\u0002\u0010\u0015J,\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0007J\u0018\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u0007H\u0007J\b\u0010\u001a\u001a\u00020\u0007H\u0007J.\u0010\u001b\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;", "", "<init>", "()V", "TAG", "", "getMiniSinfsMetadata", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMiniSinfs", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;", "adamIds", "", "flavors", "miniSinfsMetadata", "(Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestMiniSinfs", "", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsResponseData;", "metadata", "guid", "(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createJsonBody", "Lorg/json/JSONObject;", "createResponseMiniSinfs", "miniSinfs", "getMiniSinfConfigBlocking", "getMiniSinfsBlocking", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MiniSinfsController {
    public static final com.apple.android.music.playback.foothill.sinfs.MiniSinfsController INSTANCE = null;
    public static final java.lang.String TAG = "MiniSinfsController";

    /* JADX INFO: renamed from: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfConfigBlocking$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfConfigBlocking$1", f = "MiniSinfsController.kt", l = {148}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata>, java.lang.Object> {
        int label;

        public AnonymousClass1(kotlin.coroutines.Continuation<? super com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.AnonymousClass1> r2) {
                r1 = this;
                r0 = 2
                r1.<init>(r0, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfConfigBlocking$1 r0 = new com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfConfigBlocking$1
                r0.<init>(r2)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfConfigBlocking$1 r0 = (com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.playback.foothill.sinfs.MiniSinfsController r4 = com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.INSTANCE
                r3.label = r2
                java.lang.Object r3 = r4.getMiniSinfsMetadata(r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.foothill.sinfs.MiniSinfsController", f = "MiniSinfsController.kt", l = {44, 59}, m = "getMiniSinfs")
    public static final class C38521 extends p150gi.c {
        int I$0;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.foothill.sinfs.MiniSinfsController this$0;

        public C38521(com.apple.android.music.playback.foothill.sinfs.MiniSinfsController r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.C38521> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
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
                com.apple.android.music.playback.foothill.sinfs.MiniSinfsController r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.getMiniSinfs(r0, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfsBlocking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfsBlocking$1", f = "MiniSinfsController.kt", l = {156}, m = "invokeSuspend")
    public static final class C38531 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.foothill.sinfs.MiniSinfsData>, java.lang.Object> {
        final /* synthetic */ java.util.List<java.lang.String> $adamIds;
        final /* synthetic */ java.util.List<java.lang.String> $flavors;
        final /* synthetic */ com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata $miniSinfsMetadata;
        int label;

        public C38531(java.util.List<java.lang.String> r1, java.util.List<java.lang.String> r2, com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r3, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.C38531> r4) {
                r0 = this;
                r0.$adamIds = r1
                r0.$flavors = r2
                r0.$miniSinfsMetadata = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfsBlocking$1 r3 = new com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfsBlocking$1
                java.util.List<java.lang.String> r0 = r2.$adamIds
                java.util.List<java.lang.String> r1 = r2.$flavors
                com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r2 = r2.$miniSinfsMetadata
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.foothill.sinfs.MiniSinfsData> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfsBlocking$1 r0 = (com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.C38531) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.foothill.sinfs.MiniSinfsData> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                return r6
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                com.apple.android.music.playback.foothill.sinfs.MiniSinfsController r6 = com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.INSTANCE
                java.util.List<java.lang.String> r1 = r5.$adamIds
                java.util.List<java.lang.String> r3 = r5.$flavors
                com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r4 = r5.$miniSinfsMetadata
                r5.label = r2
                java.lang.Object r5 = r6.getMiniSinfs(r1, r3, r4, r5)
                if (r5 != r0) goto L29
                return r0
            L29:
                return r5
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfsMetadata$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.foothill.sinfs.MiniSinfsController", f = "MiniSinfsController.kt", l = {24}, m = "getMiniSinfsMetadata")
    public static final class C38541 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.foothill.sinfs.MiniSinfsController this$0;

        public C38541(com.apple.android.music.playback.foothill.sinfs.MiniSinfsController r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.C38541> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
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
                com.apple.android.music.playback.foothill.sinfs.MiniSinfsController r2 = r1.this$0
                java.lang.Object r1 = r2.getMiniSinfsMetadata(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$requestMiniSinfs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.foothill.sinfs.MiniSinfsController", f = "MiniSinfsController.kt", l = {94}, m = "requestMiniSinfs")
    public static final class C38551 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.foothill.sinfs.MiniSinfsController this$0;

        public C38551(com.apple.android.music.playback.foothill.sinfs.MiniSinfsController r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.C38551> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                r6.result = r7
                int r7 = r6.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r7 = r7 | r0
                r6.label = r7
                com.apple.android.music.playback.foothill.sinfs.MiniSinfsController r0 = r6.this$0
                r3 = 0
                r4 = 0
                r1 = 0
                r2 = 0
                r5 = r6
                java.lang.Object r6 = com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.access$requestMiniSinfs(r0, r1, r2, r3, r4, r5)
                return r6
        }
    }

    static {
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsController r0 = new com.apple.android.music.playback.foothill.sinfs.MiniSinfsController
            r0.<init>()
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.INSTANCE = r0
            return
    }

    private MiniSinfsController() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.lang.Object access$requestMiniSinfs(com.apple.android.music.playback.foothill.sinfs.MiniSinfsController r0, com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r1, java.lang.String r2, java.util.List r3, java.util.List r4, kotlin.coroutines.Continuation r5) {
            java.lang.Object r0 = r0.requestMiniSinfs(r1, r2, r3, r4, r5)
            return r0
    }

    public static final com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata getMiniSinfConfigBlocking() {
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L1d
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfConfigBlocking$1 r0 = new com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfConfigBlocking$1
            r1 = 0
            r0.<init>(r1)
            ei.f r1 = p108ei.f.f57341a
            java.lang.Object r0 = Nj.C1699g.d(r1, r0)
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r0 = (com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata) r0
            return r0
        L1d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This function cannot be called from the main thread."
            r0.<init>(r1)
            throw r0
    }

    public static final com.apple.android.music.playback.foothill.sinfs.MiniSinfsData getMiniSinfsBlocking(java.util.List<java.lang.String> r2, java.util.List<java.lang.String> r3, com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r4) {
            java.lang.String r0 = "adamIds"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "flavors"
            kotlin.jvm.internal.l.g(r3, r0)
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            java.lang.Thread r0 = r0.getThread()
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            kotlin.jvm.internal.l.c(r0, r1)
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfsBlocking$1 r0 = new com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfsBlocking$1
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            ei.f r2 = p108ei.f.f57341a
            java.lang.Object r2 = Nj.C1699g.d(r2, r0)
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsData r2 = (com.apple.android.music.playback.foothill.sinfs.MiniSinfsData) r2
            return r2
    }

    private final java.lang.Object requestMiniSinfs(com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r5, java.lang.String r6, java.util.List<java.lang.String> r7, java.util.List<java.lang.String> r8, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, ? extends java.util.Map<java.lang.String, java.lang.String>>> r9) {
            r4 = this;
            boolean r0 = r9 instanceof com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.C38551
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$requestMiniSinfs$1 r0 = (com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.C38551) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$requestMiniSinfs$1 r0 = new com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$requestMiniSinfs$1
            r0.<init>(r4, r9)
        L18:
            java.lang.Object r9 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> Lb0
            goto L8d
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r9)
            java.lang.String r9 = r5.getFetchUrl()
            android.net.Uri r9 = android.net.Uri.parse(r9)
            java.lang.String r2 = r9.getScheme()
            if (r2 == 0) goto Lba
            java.lang.String r2 = r9.getHost()
            if (r2 == 0) goto Lba
            java.lang.String r2 = r9.getPath()
            if (r2 != 0) goto L4d
            goto Lba
        L4d:
            org.json.JSONObject r4 = r4.createJsonBody(r6, r7, r8)
            tb.c$a r6 = new tb.c$a     // Catch: java.lang.Exception -> Lb0
            r6.<init>()     // Catch: java.lang.Exception -> Lb0
            java.lang.String r5 = r5.getFetchUrl()     // Catch: java.lang.Exception -> Lb0
            r6.f(r5)     // Catch: java.lang.Exception -> Lb0
            com.apple.android.music.storeapi.modelprivate.Request$Method r5 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST     // Catch: java.lang.Exception -> Lb0
            r6.e(r5)     // Catch: java.lang.Exception -> Lb0
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Exception -> Lb0
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.l.f(r4, r5)     // Catch: java.lang.Exception -> Lb0
            java.nio.charset.Charset r5 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> Lb0
            byte[] r4 = r4.getBytes(r5)     // Catch: java.lang.Exception -> Lb0
            java.lang.String r5 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r4, r5)     // Catch: java.lang.Exception -> Lb0
            r6.b(r4)     // Catch: java.lang.Exception -> Lb0
            java.lang.String r4 = "Content-Type"
            java.lang.String r5 = "application/json"
            r6.c(r4, r5)     // Catch: java.lang.Exception -> Lb0
            tb.b r4 = r6.a()     // Catch: java.lang.Exception -> Lb0
            r0.label = r3     // Catch: java.lang.Exception -> Lb0
            java.lang.Object r9 = p400tb.c.a(r4, r0)     // Catch: java.lang.Exception -> Lb0
            if (r9 != r1) goto L8d
            return r1
        L8d:
            tb.f r9 = (p400tb.f) r9     // Catch: java.lang.Exception -> Lb0
            H1.n.i(r9)     // Catch: java.lang.Exception -> Lb0
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$requestMiniSinfs$responseType$1 r4 = new com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$requestMiniSinfs$responseType$1     // Catch: java.lang.Exception -> Lb0
            r4.<init>()     // Catch: java.lang.Exception -> Lb0
            java.lang.reflect.Type r4 = r4.getType()     // Catch: java.lang.Exception -> Lb0
            com.google.gson.Gson r5 = new com.google.gson.Gson     // Catch: java.lang.Exception -> Lb0
            r5.<init>()     // Catch: java.lang.Exception -> Lb0
            B extends com.apple.android.music.storeapi.modelprivate.Response r6 = r9.f76211b     // Catch: java.lang.Exception -> Lb0
            java.lang.String r6 = r6.bodyAsString()     // Catch: java.lang.Exception -> Lb0
            java.lang.Object r4 = r5.fromJson(r6, r4)     // Catch: java.lang.Exception -> Lb0
            kotlin.jvm.internal.l.d(r4)     // Catch: java.lang.Exception -> Lb0
            java.util.Map r4 = (java.util.Map) r4     // Catch: java.lang.Exception -> Lb0
            return r4
        Lb0:
            r4 = move-exception
            r4.toString()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            return r4
        Lba:
            r9.toString()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            return r4
    }

    public final org.json.JSONObject createJsonBody(java.lang.String r4, java.util.List<java.lang.String> r5, java.util.List<java.lang.String> r6) {
            r3 = this;
            java.lang.String r3 = "guid"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r0 = "adamIds"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r1 = "flavors"
            kotlin.jvm.internal.l.g(r6, r1)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            r2.put(r3, r4)
            org.json.JSONArray r3 = new org.json.JSONArray
            r3.<init>()
            java.util.Iterator r4 = r6.iterator()
        L20:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L30
            java.lang.Object r6 = r4.next()
            java.lang.String r6 = (java.lang.String) r6
            r3.put(r6)
            goto L20
        L30:
            r2.put(r1, r3)
            org.json.JSONArray r3 = new org.json.JSONArray
            r3.<init>()
            java.util.Iterator r4 = r5.iterator()
        L3c:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L4c
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            r3.put(r5)
            goto L3c
        L4c:
            r2.put(r0, r3)
            return r2
    }

    public final com.apple.android.music.playback.foothill.sinfs.MiniSinfsData createResponseMiniSinfs(org.json.JSONObject r10, com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r11) {
            r9 = this;
            java.lang.String r9 = "miniSinfs"
            kotlin.jvm.internal.l.g(r10, r9)
            java.lang.String r9 = "miniSinfsMetadata"
            kotlin.jvm.internal.l.g(r11, r9)
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            java.util.Iterator r0 = r10.keys()
            java.lang.String r1 = "keys(...)"
            kotlin.jvm.internal.l.f(r0, r1)
        L18:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L61
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.Object r4 = r10.get(r2)
            java.lang.String r5 = "null cannot be cast to non-null type org.json.JSONObject"
            kotlin.jvm.internal.l.e(r4, r5)
            org.json.JSONObject r4 = (org.json.JSONObject) r4
            java.util.Iterator r5 = r4.keys()
            kotlin.jvm.internal.l.f(r5, r1)
        L3b:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L5d
            java.lang.Object r6 = r5.next()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r4.get(r6)
            java.lang.String r8 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.l.e(r7, r8)
            java.lang.String r7 = (java.lang.String) r7
            r3.put(r6, r7)
            java.lang.Object r6 = r4.get(r6)
            java.util.Objects.toString(r6)
            goto L3b
        L5d:
            r9.put(r2, r3)
            goto L18
        L61:
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsData r10 = new com.apple.android.music.playback.foothill.sinfs.MiniSinfsData
            r10.<init>(r11)
            r10.addMiniSinfsResponseData(r9)
            return r10
    }

    public final java.lang.Object getMiniSinfs(java.util.List<java.lang.String> r11, java.util.List<java.lang.String> r12, com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r13, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.foothill.sinfs.MiniSinfsData> r14) {
            r10 = this;
            boolean r0 = r14 instanceof com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.C38521
            if (r0 == 0) goto L13
            r0 = r14
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfs$1 r0 = (com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.C38521) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfs$1 r0 = new com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfs$1
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L65
            if (r2 == r4) goto L53
            if (r2 != r3) goto L4b
            int r10 = r0.I$0
            java.lang.Object r11 = r0.L$4
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsData r11 = (com.apple.android.music.playback.foothill.sinfs.MiniSinfsData) r11
            java.lang.Object r12 = r0.L$3
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r12 = (com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata) r12
            java.lang.Object r13 = r0.L$2
            java.util.List r13 = (java.util.List) r13
            java.lang.Object r2 = r0.L$1
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = r0.L$0
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsController r4 = (com.apple.android.music.playback.foothill.sinfs.MiniSinfsController) r4
            p020ai.r.b(r14)     // Catch: java.lang.Exception -> L47
            r5 = r2
            r2 = r10
            r10 = r5
            r5 = r12
            r8 = r13
            r9 = r0
            goto Ld6
        L47:
            r0 = move-exception
            r10 = r0
            goto Ldd
        L4b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L53:
            java.lang.Object r10 = r0.L$2
            r12 = r10
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r10 = r0.L$1
            r11 = r10
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r10 = r0.L$0
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsController r10 = (com.apple.android.music.playback.foothill.sinfs.MiniSinfsController) r10
            p020ai.r.b(r14)
            goto L83
        L65:
            p020ai.r.b(r14)
            if (r13 == 0) goto L74
            java.lang.String r14 = r13.getFetchUrl()
            int r14 = r14.length()
            if (r14 != 0) goto L86
        L74:
            r0.L$0 = r10
            r0.L$1 = r11
            r0.L$2 = r12
            r0.label = r4
            java.lang.Object r14 = r10.getMiniSinfsMetadata(r0)
            if (r14 != r1) goto L83
            goto Ld4
        L83:
            r13 = r14
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r13 = (com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata) r13
        L86:
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsData r14 = new com.apple.android.music.playback.foothill.sinfs.MiniSinfsData
            r14.<init>(r13)
            int r2 = r13.getSize()
            if (r2 > 0) goto L92
            return r14
        L92:
            r2 = 0
            r4 = r10
            r10 = r11
            r8 = r12
            r5 = r13
            r11 = r14
            r9 = r0
        L99:
            int r12 = r10.size()     // Catch: java.lang.Exception -> L47
            if (r2 >= r12) goto Ldc
            int r12 = r5.getSize()     // Catch: java.lang.Exception -> L47
            int r12 = r12 + r2
            int r13 = r10.size()     // Catch: java.lang.Exception -> L47
            if (r12 <= r13) goto Laf
            int r13 = r10.size()     // Catch: java.lang.Exception -> L47
            goto Lb0
        Laf:
            r13 = r12
        Lb0:
            java.util.List r7 = r10.subList(r2, r13)     // Catch: java.lang.Exception -> L47
            P8.a r13 = p242la.C5335f0.z()     // Catch: java.lang.Exception -> L47
            com.apple.android.music.foothill.impl.d r13 = r13.a()     // Catch: java.lang.Exception -> L47
            java.lang.String r6 = r13.a()     // Catch: java.lang.Exception -> L47
            r9.L$0 = r4     // Catch: java.lang.Exception -> L47
            r9.L$1 = r10     // Catch: java.lang.Exception -> L47
            r9.L$2 = r8     // Catch: java.lang.Exception -> L47
            r9.L$3 = r5     // Catch: java.lang.Exception -> L47
            r9.L$4 = r11     // Catch: java.lang.Exception -> L47
            r9.I$0 = r12     // Catch: java.lang.Exception -> L47
            r9.label = r3     // Catch: java.lang.Exception -> L47
            java.lang.Object r14 = r4.requestMiniSinfs(r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L47
            if (r14 != r1) goto Ld5
        Ld4:
            return r1
        Ld5:
            r2 = r12
        Ld6:
            java.util.Map r14 = (java.util.Map) r14     // Catch: java.lang.Exception -> L47
            r11.addMiniSinfsResponseData(r14)     // Catch: java.lang.Exception -> L47
            goto L99
        Ldc:
            return r11
        Ldd:
            r10.toString()
            return r11
    }

    public final java.lang.Object getMiniSinfsMetadata(kotlin.coroutines.Continuation<? super com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata> r7) {
            r6 = this;
            java.lang.String r0 = "version or size was not found "
            boolean r1 = r7 instanceof com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.C38541
            if (r1 == 0) goto L15
            r1 = r7
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfsMetadata$1 r1 = (com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.C38541) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfsMetadata$1 r1 = new com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfsMetadata$1
            r1.<init>(r6, r7)
        L1a:
            java.lang.Object r6 = r1.result
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r1.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            p020ai.r.b(r6)     // Catch: java.lang.Exception -> L7f
            goto L43
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            p020ai.r.b(r6)
            lb.b r6 = D1.v.e()     // Catch: java.lang.Exception -> L7f
            r1.label = r3     // Catch: java.lang.Exception -> L7f
            r2 = 0
            r3 = 3
            java.lang.Object r6 = p243lb.b.b(r6, r2, r1, r3)     // Catch: java.lang.Exception -> L7f
            if (r6 != r7) goto L43
            return r7
        L43:
            com.apple.android.music.storeapi.model.Bag r6 = (com.apple.android.music.storeapi.model.Bag) r6     // Catch: java.lang.Exception -> L7f
            java.lang.String r7 = "fetchSinfs"
            java.lang.String r7 = r6.urlFromKey(r7)     // Catch: java.lang.Exception -> L7f
            java.lang.String r1 = "mini-sinf-version"
            r2 = 0
            int r1 = r6.intFromKey(r1, r2)     // Catch: java.lang.Exception -> L7f
            java.lang.String r3 = "max-mini-sinf-batch-size"
            int r6 = r6.intFromKey(r3, r2)     // Catch: java.lang.Exception -> L7f
            if (r1 == 0) goto L65
            if (r6 == 0) goto L65
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r0 = new com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata     // Catch: java.lang.Exception -> L7f
            kotlin.jvm.internal.l.d(r7)     // Catch: java.lang.Exception -> L7f
            r0.<init>(r1, r6, r7)     // Catch: java.lang.Exception -> L7f
            return r0
        L65:
            java.lang.Exception r7 = new java.lang.Exception     // Catch: java.lang.Exception -> L7f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7f
            r2.<init>(r0)     // Catch: java.lang.Exception -> L7f
            r2.append(r1)     // Catch: java.lang.Exception -> L7f
            java.lang.String r0 = " "
            r2.append(r0)     // Catch: java.lang.Exception -> L7f
            r2.append(r6)     // Catch: java.lang.Exception -> L7f
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Exception -> L7f
            r7.<init>(r6)     // Catch: java.lang.Exception -> L7f
            throw r7     // Catch: java.lang.Exception -> L7f
        L7f:
            r0 = move-exception
            r6 = r0
            r6.toString()
            com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r0 = new com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata
            r2 = 0
            r3 = 0
            r1 = 0
            r4 = 7
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }
}

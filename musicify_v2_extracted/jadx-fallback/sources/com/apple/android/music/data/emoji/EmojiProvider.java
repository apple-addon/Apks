package com.apple.android.music.data.emoji;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJQ\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015JW\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018JM\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t2\b\b\u0002\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!¨\u0006#"}, d2 = {"Lcom/apple/android/music/data/emoji/EmojiProvider;", "", "Lcom/apple/android/music/data/emoji/repository/EmojiRepository;", "emojiRepository", "<init>", "(Lcom/apple/android/music/data/emoji/repository/EmojiRepository;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;)V", "", "", "names", "", "groupIds", "", "withSubGroups", "withEmojis", "combination", "LQj/g;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "getGroups", "([Ljava/lang/String;[Ljava/lang/Integer;ZZLjava/lang/String;)LQj/g;", "subGroupIds", "getSubGroups", "([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;ZLjava/lang/String;)LQj/g;", "getEmojis", "([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;Ljava/lang/String;)LQj/g;", "codePoint", "", "saveEmojiAsRecentlyUsed", "(Ljava/lang/String;)V", "getRecentlyUsed", "()LQj/g;", "Lcom/apple/android/music/data/emoji/repository/EmojiRepository;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiProvider {
    public static final int $stable = 0;
    public static final com.apple.android.music.data.emoji.EmojiProvider.Companion Companion = null;
    public static final int PROVIDER_FAILED = 4;
    public static final int PROVIDER_IN_PROGRESS = 1;
    public static final int PROVIDER_NOT_READY = 0;
    private static final int PROVIDER_ON_FAILURE_RETRY = 3;
    public static final int PROVIDER_READY = 2;
    public static final java.lang.String QUERY_AND = "AND";
    public static final java.lang.String QUERY_OR = "OR";
    private static final java.lang.String TAG = null;
    private static com.apple.android.music.data.emoji.EmojiProvider$Companion$emojiLifeCycleObserver$1 emojiLifeCycleObserver;
    private static Nj.D handler;
    private static androidx.lifecycle.C providerLifecycleOwner;
    private static androidx.lifecycle.MutableLiveData<java.lang.Integer> providerStatus;
    private static int retryInitializationCount;
    private static Nj.G scope;
    private final com.apple.android.music.data.emoji.repository.EmojiRepository emojiRepository;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001(\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ)\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0015\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R\u0014\u0010\u001e\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R\u0016\u0010\u001f\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018R\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/apple/android/music/data/emoji/EmojiProvider$Companion;", "", "<init>", "()V", "Landroidx/lifecycle/C;", "lifecycleOwner", "Lcom/apple/android/music/data/emoji/repository/EmojiRepository;", "emojiRepository", "", "initialize", "(Landroidx/lifecycle/C;Lcom/apple/android/music/data/emoji/repository/EmojiRepository;)V", "Landroid/content/Context;", "context", "init", "(Landroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/data/emoji/repository/EmojiRepository;)V", "Landroidx/lifecycle/H;", "", "getProviderStatus", "()Landroidx/lifecycle/H;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "PROVIDER_NOT_READY", "I", "PROVIDER_IN_PROGRESS", "PROVIDER_READY", "PROVIDER_ON_FAILURE_RETRY", "PROVIDER_FAILED", "QUERY_AND", "QUERY_OR", "retryInitializationCount", "providerLifecycleOwner", "Landroidx/lifecycle/C;", "Landroidx/lifecycle/MutableLiveData;", "providerStatus", "Landroidx/lifecycle/MutableLiveData;", "LNj/G;", "scope", "LNj/G;", "com/apple/android/music/data/emoji/EmojiProvider$Companion$emojiLifeCycleObserver$1", "emojiLifeCycleObserver", "Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$emojiLifeCycleObserver$1;", "LNj/D;", "handler", "LNj/D;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ void a(com.apple.android.music.data.emoji.repository.EmojiRepository r0, java.lang.Integer r1) {
                init$lambda$0(r0, r1)
                return
        }

        public static /* synthetic */ void init$default(com.apple.android.music.data.emoji.EmojiProvider.Companion r0, android.content.Context r1, androidx.lifecycle.C r2, com.apple.android.music.data.emoji.repository.EmojiRepository r3, int r4, java.lang.Object r5) {
                r4 = r4 & 4
                if (r4 == 0) goto Lb
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r3 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl
                r4 = 2
                r5 = 0
                r3.<init>(r1, r5, r4, r5)
            Lb:
                r0.init(r1, r2, r3)
                return
        }

        private static final void init$lambda$0(com.apple.android.music.data.emoji.repository.EmojiRepository r3, java.lang.Integer r4) {
                int r0 = com.apple.android.music.data.emoji.EmojiProvider.access$getRetryInitializationCount$cp()
                r1 = 3
                if (r0 < r1) goto L20
                r0 = 4
                if (r4 != 0) goto Lb
                goto L11
            Lb:
                int r2 = r4.intValue()
                if (r2 == r0) goto L20
            L11:
                com.apple.android.music.data.emoji.EmojiProvider.access$getTAG$cp()
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.data.emoji.EmojiProvider.access$getProviderStatus$cp()
                java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
                r3.postValue(r4)
                return
            L20:
                if (r4 != 0) goto L23
                goto L29
            L23:
                int r0 = r4.intValue()
                if (r0 == 0) goto L34
            L29:
                if (r4 != 0) goto L2c
                goto L33
            L2c:
                int r4 = r4.intValue()
                if (r4 != r1) goto L33
                goto L34
            L33:
                return
            L34:
                int r4 = com.apple.android.music.data.emoji.EmojiProvider.access$getRetryInitializationCount$cp()
                int r4 = r4 + 1
                com.apple.android.music.data.emoji.EmojiProvider.access$setRetryInitializationCount$cp(r4)
                com.apple.android.music.data.emoji.EmojiProvider$Companion r4 = com.apple.android.music.data.emoji.EmojiProvider.Companion
                androidx.lifecycle.C r0 = com.apple.android.music.data.emoji.EmojiProvider.access$getProviderLifecycleOwner$cp()
                if (r0 == 0) goto L49
                r4.initialize(r0, r3)
                return
            L49:
                java.lang.String r3 = "providerLifecycleOwner"
                kotlin.jvm.internal.l.m(r3)
                r3 = 0
                throw r3
        }

        private final void initialize(androidx.lifecycle.C r3, com.apple.android.music.data.emoji.repository.EmojiRepository r4) {
                r2 = this;
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.data.emoji.EmojiProvider.access$getProviderStatus$cp()
                r0 = 1
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r2.postValue(r0)
                androidx.lifecycle.u r2 = r3.getLifecycle()
                com.apple.android.music.data.emoji.EmojiProvider$Companion$emojiLifeCycleObserver$1 r0 = com.apple.android.music.data.emoji.EmojiProvider.access$getEmojiLifeCycleObserver$cp()
                r2.a(r0)
                androidx.lifecycle.x r2 = E.a.g(r3)
                com.apple.android.music.data.emoji.EmojiProvider.access$setScope$cp(r2)
                Nj.G r2 = com.apple.android.music.data.emoji.EmojiProvider.access$getScope$cp()
                if (r2 == 0) goto L3a
                Xj.c r3 = Nj.Y.f13596a
                Xj.b r3 = Xj.b.f26480b
                Nj.D r0 = com.apple.android.music.data.emoji.EmojiProvider.access$getHandler$cp()
                ei.e r3 = r3.plus(r0)
                com.apple.android.music.data.emoji.EmojiProvider$Companion$initialize$1 r0 = new com.apple.android.music.data.emoji.EmojiProvider$Companion$initialize$1
                r1 = 0
                r0.<init>(r4, r1)
                r4 = 2
                Nj.C1699g.c(r2, r3, r1, r0, r4)
            L3a:
                return
        }

        public final androidx.lifecycle.H<java.lang.Integer> getProviderStatus() {
                r0 = this;
                androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.data.emoji.EmojiProvider.access$getProviderStatus$cp()
                return r0
        }

        public final void init(android.content.Context r8, androidx.lifecycle.C r9) {
                r7 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r8, r0)
                java.lang.String r0 = "lifecycleOwner"
                kotlin.jvm.internal.l.g(r9, r0)
                r5 = 4
                r6 = 0
                r4 = 0
                r1 = r7
                r2 = r8
                r3 = r9
                init$default(r1, r2, r3, r4, r5, r6)
                return
        }

        public final void init(android.content.Context r2, androidx.lifecycle.C r3, com.apple.android.music.data.emoji.repository.EmojiRepository r4) {
                r1 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "lifecycleOwner"
                kotlin.jvm.internal.l.g(r3, r2)
                java.lang.String r2 = "emojiRepository"
                kotlin.jvm.internal.l.g(r4, r2)
                com.apple.android.music.data.emoji.EmojiProvider.access$setProviderLifecycleOwner$cp(r3)
                androidx.lifecycle.H r1 = r1.getProviderStatus()
                androidx.lifecycle.C r2 = com.apple.android.music.data.emoji.EmojiProvider.access$getProviderLifecycleOwner$cp()
                if (r2 == 0) goto L26
                com.apple.android.music.commerce.activities.l r3 = new com.apple.android.music.commerce.activities.l
                r0 = 1
                r3.<init>(r4, r0)
                r1.observe(r2, r3)
                return
            L26:
                java.lang.String r1 = "providerLifecycleOwner"
                kotlin.jvm.internal.l.m(r1)
                r1 = 0
                throw r1
        }
    }

    static {
            com.apple.android.music.data.emoji.EmojiProvider$Companion r0 = new com.apple.android.music.data.emoji.EmojiProvider$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.data.emoji.EmojiProvider.Companion = r0
            r0 = 8
            com.apple.android.music.data.emoji.EmojiProvider.$stable = r0
            java.lang.Class<com.apple.android.music.data.emoji.EmojiProvider$Companion> r0 = com.apple.android.music.data.emoji.EmojiProvider.Companion.class
            java.lang.String r0 = r0.getSimpleName()
            com.apple.android.music.data.emoji.EmojiProvider.TAG = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r1)
            com.apple.android.music.data.emoji.EmojiProvider.providerStatus = r0
            com.apple.android.music.data.emoji.EmojiProvider$Companion$emojiLifeCycleObserver$1 r0 = new com.apple.android.music.data.emoji.EmojiProvider$Companion$emojiLifeCycleObserver$1
            r0.<init>()
            com.apple.android.music.data.emoji.EmojiProvider.emojiLifeCycleObserver = r0
            Nj.D$a r0 = Nj.D.a.f13561a
            com.apple.android.music.data.emoji.EmojiProvider$special$$inlined$CoroutineExceptionHandler$1 r1 = new com.apple.android.music.data.emoji.EmojiProvider$special$$inlined$CoroutineExceptionHandler$1
            r1.<init>(r0)
            com.apple.android.music.data.emoji.EmojiProvider.handler = r1
            return
    }

    public EmojiProvider(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r0 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl
            r1 = 0
            r2 = 2
            r0.<init>(r4, r1, r2, r1)
            r3.<init>(r0)
            return
    }

    public EmojiProvider(com.apple.android.music.data.emoji.repository.EmojiRepository r2) {
            r1 = this;
            java.lang.String r0 = "emojiRepository"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.emojiRepository = r2
            return
    }

    public static final /* synthetic */ com.apple.android.music.data.emoji.EmojiProvider$Companion$emojiLifeCycleObserver$1 access$getEmojiLifeCycleObserver$cp() {
            com.apple.android.music.data.emoji.EmojiProvider$Companion$emojiLifeCycleObserver$1 r0 = com.apple.android.music.data.emoji.EmojiProvider.emojiLifeCycleObserver
            return r0
    }

    public static final /* synthetic */ Nj.D access$getHandler$cp() {
            Nj.D r0 = com.apple.android.music.data.emoji.EmojiProvider.handler
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.C access$getProviderLifecycleOwner$cp() {
            androidx.lifecycle.C r0 = com.apple.android.music.data.emoji.EmojiProvider.providerLifecycleOwner
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getProviderStatus$cp() {
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = com.apple.android.music.data.emoji.EmojiProvider.providerStatus
            return r0
    }

    public static final /* synthetic */ int access$getRetryInitializationCount$cp() {
            int r0 = com.apple.android.music.data.emoji.EmojiProvider.retryInitializationCount
            return r0
    }

    public static final /* synthetic */ Nj.G access$getScope$cp() {
            Nj.G r0 = com.apple.android.music.data.emoji.EmojiProvider.scope
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.data.emoji.EmojiProvider.TAG
            return r0
    }

    public static final /* synthetic */ void access$setProviderLifecycleOwner$cp(androidx.lifecycle.C r0) {
            com.apple.android.music.data.emoji.EmojiProvider.providerLifecycleOwner = r0
            return
    }

    public static final /* synthetic */ void access$setRetryInitializationCount$cp(int r0) {
            com.apple.android.music.data.emoji.EmojiProvider.retryInitializationCount = r0
            return
    }

    public static final /* synthetic */ void access$setScope$cp(Nj.G r0) {
            com.apple.android.music.data.emoji.EmojiProvider.scope = r0
            return
    }

    public static /* synthetic */ Qj.InterfaceC1832g getEmojis$default(com.apple.android.music.data.emoji.EmojiProvider r1, java.lang.String[] r2, java.lang.Integer[] r3, java.lang.Integer[] r4, java.lang.String r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L7
            java.lang.String[] r2 = new java.lang.String[r0]
        L7:
            r7 = r6 & 2
            if (r7 == 0) goto Ld
            java.lang.Integer[] r3 = new java.lang.Integer[r0]
        Ld:
            r7 = r6 & 4
            if (r7 == 0) goto L13
            java.lang.Integer[] r4 = new java.lang.Integer[r0]
        L13:
            r6 = r6 & 8
            if (r6 == 0) goto L19
            java.lang.String r5 = "OR"
        L19:
            Qj.g r1 = r1.getEmojis(r2, r3, r4, r5)
            return r1
    }

    public static /* synthetic */ Qj.InterfaceC1832g getGroups$default(com.apple.android.music.data.emoji.EmojiProvider r1, java.lang.String[] r2, java.lang.Integer[] r3, boolean r4, boolean r5, java.lang.String r6, int r7, java.lang.Object r8) {
            r8 = r7 & 1
            r0 = 0
            if (r8 == 0) goto L7
            java.lang.String[] r2 = new java.lang.String[r0]
        L7:
            r8 = r7 & 2
            if (r8 == 0) goto Ld
            java.lang.Integer[] r3 = new java.lang.Integer[r0]
        Ld:
            r8 = r7 & 4
            if (r8 == 0) goto L12
            r4 = r0
        L12:
            r8 = r7 & 8
            if (r8 == 0) goto L17
            r5 = r0
        L17:
            r7 = r7 & 16
            if (r7 == 0) goto L1d
            java.lang.String r6 = "OR"
        L1d:
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            Qj.g r1 = r3.getGroups(r4, r5, r6, r7, r8)
            return r1
    }

    public static final androidx.lifecycle.H<java.lang.Integer> getProviderStatus() {
            com.apple.android.music.data.emoji.EmojiProvider$Companion r0 = com.apple.android.music.data.emoji.EmojiProvider.Companion
            androidx.lifecycle.H r0 = r0.getProviderStatus()
            return r0
    }

    public static /* synthetic */ Qj.InterfaceC1832g getSubGroups$default(com.apple.android.music.data.emoji.EmojiProvider r1, java.lang.String[] r2, java.lang.Integer[] r3, java.lang.Integer[] r4, boolean r5, java.lang.String r6, int r7, java.lang.Object r8) {
            r8 = r7 & 1
            r0 = 0
            if (r8 == 0) goto L7
            java.lang.String[] r2 = new java.lang.String[r0]
        L7:
            r8 = r7 & 2
            if (r8 == 0) goto Ld
            java.lang.Integer[] r3 = new java.lang.Integer[r0]
        Ld:
            r8 = r7 & 4
            if (r8 == 0) goto L13
            java.lang.Integer[] r4 = new java.lang.Integer[r0]
        L13:
            r8 = r7 & 8
            if (r8 == 0) goto L18
            r5 = r0
        L18:
            r7 = r7 & 16
            if (r7 == 0) goto L1e
            java.lang.String r6 = "OR"
        L1e:
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            Qj.g r1 = r3.getSubGroups(r4, r5, r6, r7, r8)
            return r1
    }

    public static final void init(android.content.Context r1, androidx.lifecycle.C r2) {
            com.apple.android.music.data.emoji.EmojiProvider$Companion r0 = com.apple.android.music.data.emoji.EmojiProvider.Companion
            r0.init(r1, r2)
            return
    }

    public static final void init(android.content.Context r1, androidx.lifecycle.C r2, com.apple.android.music.data.emoji.repository.EmojiRepository r3) {
            com.apple.android.music.data.emoji.EmojiProvider$Companion r0 = com.apple.android.music.data.emoji.EmojiProvider.Companion
            r0.init(r1, r2, r3)
            return
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.data.emoji.providermodel.EmojiResult> getEmojis(java.lang.String[] r2, java.lang.Integer[] r3, java.lang.Integer[] r4, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "names"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "subGroupIds"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "groupIds"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "combination"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.data.emoji.repository.EmojiRepository r1 = r1.emojiRepository
            Qj.g r1 = r1.getEmojis(r2, r4, r3, r5)
            return r1
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.data.emoji.providermodel.EmojiResult> getGroups(java.lang.String[] r2, java.lang.Integer[] r3, boolean r4, boolean r5, java.lang.String r6) {
            r1 = this;
            java.lang.String r0 = "names"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "groupIds"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "combination"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.android.music.data.emoji.repository.EmojiRepository r1 = r1.emojiRepository
            Qj.g r1 = r1.getEmojiGroups(r2, r3, r4, r5, r6)
            return r1
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.data.emoji.providermodel.EmojiResult> getRecentlyUsed() {
            r0 = this;
            com.apple.android.music.data.emoji.repository.EmojiRepository r0 = r0.emojiRepository
            Qj.g r0 = r0.getRecentlyUsed()
            return r0
    }

    public final Qj.InterfaceC1832g<com.apple.android.music.data.emoji.providermodel.EmojiResult> getSubGroups(java.lang.String[] r3, java.lang.Integer[] r4, java.lang.Integer[] r5, boolean r6, java.lang.String r7) {
            r2 = this;
            java.lang.String r0 = "names"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "subGroupIds"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "groupIds"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "combination"
            kotlin.jvm.internal.l.g(r7, r0)
            com.apple.android.music.data.emoji.repository.EmojiRepository r2 = r2.emojiRepository
            r1 = r5
            r5 = r4
            r4 = r1
            Qj.g r2 = r2.getEmojiSubGroups(r3, r4, r5, r6, r7)
            return r2
    }

    public final void saveEmojiAsRecentlyUsed(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "codePoint"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.data.emoji.repository.EmojiRepository r1 = r1.emojiRepository
            r1.insertRecentlyUsed(r2)
            return
    }
}

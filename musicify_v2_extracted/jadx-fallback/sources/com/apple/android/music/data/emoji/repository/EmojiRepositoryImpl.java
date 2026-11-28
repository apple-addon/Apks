package com.apple.android.music.data.emoji.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JI\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJO\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJG\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\bH\u0096@¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\rH\u0016¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\bH\u0096@¢\u0006\u0004\b(\u0010\"J\u0018\u0010)\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b)\u0010\fJ\u000f\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u001c\u0010/\u001a\n .*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00066"}, d2 = {"Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;", "Lcom/apple/android/music/data/emoji/repository/EmojiRepository;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/data/emoji/remote/EmojiCollector;", "emojiCollector", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/data/emoji/remote/EmojiCollector;)V", "", "fromLocalAsset", "", "fetchEmoji", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "query", "sanitizeQuery", "(Ljava/lang/String;)Ljava/lang/String;", "", "names", "", "groupIds", "withSubGroups", "withEmojis", "combination", "LQj/g;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "getEmojiGroups", "([Ljava/lang/String;[Ljava/lang/Integer;ZZLjava/lang/String;)LQj/g;", "subGroupIds", "getEmojiSubGroups", "([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;ZLjava/lang/String;)LQj/g;", "getEmojis", "([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;Ljava/lang/String;)LQj/g;", "isLastEmojiFetchComplete", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "codePoint", "insertRecentlyUsed", "(Ljava/lang/String;)V", "getRecentlyUsed", "()LQj/g;", "isEmojiAvailableLocally", "importEmojis", "ensureEmojiWorkerIsRunning", "()V", "Landroid/content/Context;", "Lcom/apple/android/music/data/emoji/remote/EmojiCollector;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isFetchingRemoteEmoji", "Ljava/util/concurrent/atomic/AtomicBoolean;", "retryFetchEmojiCount", "I", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiRepositoryImpl implements com.apple.android.music.data.emoji.repository.EmojiRepository {
    public static final int $stable = 8;
    private final java.lang.String TAG;
    private final android.content.Context context;
    private final com.apple.android.music.data.emoji.remote.EmojiCollector emojiCollector;
    private java.util.concurrent.atomic.AtomicBoolean isFetchingRemoteEmoji;
    private int retryFetchEmojiCount;

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl", f = "EmojiRepositoryImpl.kt", l = {294, 368, 374}, m = "fetchEmoji")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl this$0;

        public AnonymousClass1(com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.AnonymousClass1> r2) {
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
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$fetchEmoji(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2<T> implements Qj.InterfaceC1833h {
        final /* synthetic */ kotlin.jvm.internal.B $hasTableBeenCleared;
        final /* synthetic */ java.util.HashMap<java.lang.String, java.lang.Integer> $insertedGroups;
        final /* synthetic */ com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl this$0;

        public AnonymousClass2(kotlin.jvm.internal.B r1, com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r2, java.util.HashMap<java.lang.String, java.lang.Integer> r3) {
                r0 = this;
                r0.$hasTableBeenCleared = r1
                r0.this$0 = r2
                r0.$insertedGroups = r3
                r0.<init>()
                return
        }

        public final java.lang.Object emit(com.apple.android.music.data.emoji.remote.model.EmojiWebResult r28, kotlin.coroutines.Continuation<? super kotlin.Unit> r29) {
                r27 = this;
                r0 = r27
                r1 = r29
                boolean r2 = r1 instanceof com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2$emit$1
                if (r2 == 0) goto L17
                r2 = r1
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2$emit$1 r2 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2$emit$1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L17
                int r3 = r3 - r4
                r2.label = r3
                goto L1c
            L17:
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2$emit$1 r2 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2$emit$1
                r2.<init>(r0, r1)
            L1c:
                java.lang.Object r1 = r2.result
                fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
                int r4 = r2.label
                r5 = 1
                switch(r4) {
                    case 0: goto Lb2;
                    case 1: goto La1;
                    case 2: goto L95;
                    case 3: goto L88;
                    case 4: goto L7b;
                    case 5: goto L6c;
                    case 6: goto L53;
                    case 7: goto L33;
                    case 8: goto L2e;
                    default: goto L26;
                }
            L26:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L2e:
                p020ai.r.b(r1)
                goto L306
            L33:
                long r6 = r2.J$0
                int r0 = r2.I$1
                int r4 = r2.I$0
                java.lang.Object r8 = r2.L$3
                java.util.Iterator r8 = (java.util.Iterator) r8
                java.lang.Object r9 = r2.L$2
                java.util.Iterator r9 = (java.util.Iterator) r9
                java.lang.Object r10 = r2.L$1
                com.apple.android.music.data.emoji.remote.model.EmojiWebResult r10 = (com.apple.android.music.data.emoji.remote.model.EmojiWebResult) r10
                java.lang.Object r11 = r2.L$0
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2 r11 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.AnonymousClass2) r11
                p020ai.r.b(r1)
                r21 = r6
                r7 = r9
                r1 = r10
                r9 = r11
                goto L273
            L53:
                int r0 = r2.I$1
                int r4 = r2.I$0
                java.lang.Object r6 = r2.L$3
                com.apple.android.music.data.emoji.remote.model.EmojiWebData r6 = (com.apple.android.music.data.emoji.remote.model.EmojiWebData) r6
                java.lang.Object r7 = r2.L$2
                java.util.Iterator r7 = (java.util.Iterator) r7
                java.lang.Object r8 = r2.L$1
                com.apple.android.music.data.emoji.remote.model.EmojiWebResult r8 = (com.apple.android.music.data.emoji.remote.model.EmojiWebResult) r8
                java.lang.Object r9 = r2.L$0
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2 r9 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.AnonymousClass2) r9
                p020ai.r.b(r1)
                goto L252
            L6c:
                int r0 = r2.I$0
                java.lang.Object r4 = r2.L$1
                com.apple.android.music.data.emoji.remote.model.EmojiWebResult r4 = (com.apple.android.music.data.emoji.remote.model.EmojiWebResult) r4
                java.lang.Object r6 = r2.L$0
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2 r6 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.AnonymousClass2) r6
                p020ai.r.b(r1)
                goto L1dc
            L7b:
                java.lang.Object r0 = r2.L$1
                com.apple.android.music.data.emoji.remote.model.EmojiWebResult r0 = (com.apple.android.music.data.emoji.remote.model.EmojiWebResult) r0
                java.lang.Object r4 = r2.L$0
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2 r4 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.AnonymousClass2) r4
                p020ai.r.b(r1)
                goto L194
            L88:
                java.lang.Object r0 = r2.L$1
                com.apple.android.music.data.emoji.remote.model.EmojiWebResult r0 = (com.apple.android.music.data.emoji.remote.model.EmojiWebResult) r0
                java.lang.Object r4 = r2.L$0
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2 r4 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.AnonymousClass2) r4
                p020ai.r.b(r1)
                goto L11e
            L95:
                java.lang.Object r0 = r2.L$1
                com.apple.android.music.data.emoji.remote.model.EmojiWebResult r0 = (com.apple.android.music.data.emoji.remote.model.EmojiWebResult) r0
                java.lang.Object r4 = r2.L$0
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2 r4 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.AnonymousClass2) r4
                p020ai.r.b(r1)
                goto Lff
            La1:
                java.lang.Object r0 = r2.L$1
                com.apple.android.music.data.emoji.remote.model.EmojiWebResult r0 = (com.apple.android.music.data.emoji.remote.model.EmojiWebResult) r0
                java.lang.Object r4 = r2.L$0
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2 r4 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.AnonymousClass2) r4
                p020ai.r.b(r1)
                r26 = r4
                r4 = r0
                r0 = r26
                goto Ldb
            Lb2:
                p020ai.r.b(r1)
                kotlin.jvm.internal.B r1 = r0.$hasTableBeenCleared
                boolean r1 = r1.f62965a
                if (r1 != 0) goto L128
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r1 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r4 = r0.this$0
                android.content.Context r4 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r4)
                com.apple.android.music.data.emoji.db.EmojiDatabase r1 = r1.get(r4)
                com.apple.android.music.data.emoji.db.dao.EmojiGroupDao r1 = r1.emojiGroupDao()
                r2.L$0 = r0
                r4 = r28
                r2.L$1 = r4
                r2.label = r5
                java.lang.Object r1 = r1.deleteAll(r2)
                if (r1 != r3) goto Ldb
                goto L305
            Ldb:
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r1 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r6 = r0.this$0
                android.content.Context r6 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r6)
                com.apple.android.music.data.emoji.db.EmojiDatabase r1 = r1.get(r6)
                com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r1 = r1.emojiSubGroupDao()
                r2.L$0 = r0
                r2.L$1 = r4
                r6 = 2
                r2.label = r6
                java.lang.Object r1 = r1.deleteAll(r2)
                if (r1 != r3) goto Lfa
                goto L305
            Lfa:
                r26 = r4
                r4 = r0
                r0 = r26
            Lff:
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r1 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r6 = r4.this$0
                android.content.Context r6 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r6)
                com.apple.android.music.data.emoji.db.EmojiDatabase r1 = r1.get(r6)
                com.apple.android.music.data.emoji.db.dao.EmojiDao r1 = r1.emojiDao()
                r2.L$0 = r4
                r2.L$1 = r0
                r6 = 3
                r2.label = r6
                java.lang.Object r1 = r1.deleteAll(r2)
                if (r1 != r3) goto L11e
                goto L305
            L11e:
                kotlin.jvm.internal.B r1 = r4.$hasTableBeenCleared
                r1.f62965a = r5
                r26 = r4
                r4 = r0
                r0 = r26
                goto L12a
            L128:
                r4 = r28
            L12a:
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1 = r0.this$0
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getTAG$p(r1)
                r4.getEmojiWebGroupName()
                r4.getEmojiWebSubGroupName()
                java.util.List r1 = r4.getEmojiWebEmojiList()
                r1.size()
                java.util.HashMap<java.lang.String, java.lang.Integer> r1 = r0.$insertedGroups
                java.lang.String r6 = r4.getEmojiWebGroupName()
                boolean r1 = r1.containsKey(r6)
                if (r1 == 0) goto L163
                java.util.HashMap<java.lang.String, java.lang.Integer> r1 = r0.$insertedGroups
                java.lang.String r6 = r4.getEmojiWebGroupName()
                java.lang.Object r1 = r1.get(r6)
                if (r1 != 0) goto L15a
                java.lang.Integer r1 = new java.lang.Integer
                r6 = 0
                r1.<init>(r6)
            L15a:
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r6 = r0
            L161:
                r0 = r1
                goto L1ac
            L163:
                com.apple.android.music.data.emoji.db.entities.EmojiGroup r6 = new com.apple.android.music.data.emoji.db.entities.EmojiGroup
                java.lang.String r8 = r4.getEmojiWebGroupName()
                r7 = 0
                r9 = 0
                r10 = 4
                r11 = 0
                r6.<init>(r7, r8, r9, r10, r11)
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r1 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r7 = r0.this$0
                android.content.Context r7 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r7)
                com.apple.android.music.data.emoji.db.EmojiDatabase r1 = r1.get(r7)
                com.apple.android.music.data.emoji.db.dao.EmojiGroupDao r1 = r1.emojiGroupDao()
                r2.L$0 = r0
                r2.L$1 = r4
                r7 = 4
                r2.label = r7
                java.lang.Object r1 = r1.insert(r6, r2)
                if (r1 != r3) goto L18f
                goto L305
            L18f:
                r26 = r4
                r4 = r0
                r0 = r26
            L194:
                java.lang.Number r1 = (java.lang.Number) r1
                long r6 = r1.longValue()
                int r1 = (int) r6
                java.lang.Integer r6 = new java.lang.Integer
                r6.<init>(r1)
                java.util.HashMap<java.lang.String, java.lang.Integer> r7 = r4.$insertedGroups
                java.lang.String r8 = r0.getEmojiWebGroupName()
                r7.put(r8, r6)
                r6 = r4
                r4 = r0
                goto L161
            L1ac:
                com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r7 = new com.apple.android.music.data.emoji.db.entities.EmojiSubGroup
                long r9 = (long) r0
                java.lang.String r11 = r4.getEmojiWebSubGroupName()
                r8 = 0
                r12 = 0
                r13 = 8
                r14 = 0
                r7.<init>(r8, r9, r11, r12, r13, r14)
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r1 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r8 = r6.this$0
                android.content.Context r8 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r8)
                com.apple.android.music.data.emoji.db.EmojiDatabase r1 = r1.get(r8)
                com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r1 = r1.emojiSubGroupDao()
                r2.L$0 = r6
                r2.L$1 = r4
                r2.I$0 = r0
                r8 = 5
                r2.label = r8
                java.lang.Object r1 = r1.insert(r7, r2)
                if (r1 != r3) goto L1dc
                goto L305
            L1dc:
                java.lang.Number r1 = (java.lang.Number) r1
                long r7 = r1.longValue()
                int r1 = (int) r7
                java.util.List r7 = r4.getEmojiWebEmojiList()
                java.util.Iterator r7 = r7.iterator()
                r8 = r4
                r9 = r6
                r4 = r0
                r0 = r1
            L1ef:
                boolean r1 = r7.hasNext()
                if (r1 == 0) goto L2d0
                java.lang.Object r1 = r7.next()
                r6 = r1
                com.apple.android.music.data.emoji.remote.model.EmojiWebData r6 = (com.apple.android.music.data.emoji.remote.model.EmojiWebData) r6
                com.apple.android.music.data.emoji.db.entities.Emoji r10 = new com.apple.android.music.data.emoji.db.entities.Emoji
                java.lang.String r13 = r6.getCodePoint()
                long r14 = (long) r4
                long r11 = (long) r0
                com.apple.android.music.data.emoji.remote.model.EmojiStatus r1 = r6.getStatus()
                java.lang.String r18 = r1.name()
                java.lang.String r19 = r6.getName()
                java.util.List r1 = r6.getEmojiVariations()
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                r20 = r1 ^ 1
                r21 = 0
                r23 = 0
                r16 = r11
                r11 = 0
                r24 = 256(0x100, float:3.59E-43)
                r25 = 0
                r10.<init>(r11, r13, r14, r16, r18, r19, r20, r21, r23, r24, r25)
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r1 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r11 = r9.this$0
                android.content.Context r11 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r11)
                com.apple.android.music.data.emoji.db.EmojiDatabase r1 = r1.get(r11)
                com.apple.android.music.data.emoji.db.dao.EmojiDao r1 = r1.emojiDao()
                r2.L$0 = r9
                r2.L$1 = r8
                r2.L$2 = r7
                r2.L$3 = r6
                r2.I$0 = r4
                r2.I$1 = r0
                r11 = 6
                r2.label = r11
                java.lang.Object r1 = r1.insert(r10, r2)
                if (r1 != r3) goto L252
                goto L305
            L252:
                java.lang.Number r1 = (java.lang.Number) r1
                long r10 = r1.longValue()
                java.util.List r1 = r6.getEmojiVariations()
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                if (r1 != 0) goto L1ef
                java.util.List r1 = r6.getEmojiVariations()
                java.util.Iterator r1 = r1.iterator()
                r21 = r8
                r8 = r1
                r1 = r21
            L271:
                r21 = r10
            L273:
                boolean r6 = r8.hasNext()
                if (r6 == 0) goto L2cd
                java.lang.Object r6 = r8.next()
                com.apple.android.music.data.emoji.remote.model.EmojiWebData r6 = (com.apple.android.music.data.emoji.remote.model.EmojiWebData) r6
                com.apple.android.music.data.emoji.db.entities.Emoji r10 = new com.apple.android.music.data.emoji.db.entities.Emoji
                java.lang.String r13 = r6.getCodePoint()
                long r14 = (long) r4
                long r11 = (long) r0
                com.apple.android.music.data.emoji.remote.model.EmojiStatus r16 = r6.getStatus()
                java.lang.String r18 = r16.name()
                java.lang.String r19 = r6.getName()
                r20 = 0
                r23 = 0
                r16 = r11
                r11 = 0
                r24 = 256(0x100, float:3.59E-43)
                r25 = 0
                r10.<init>(r11, r13, r14, r16, r18, r19, r20, r21, r23, r24, r25)
                r6 = r10
                r10 = r21
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r12 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r13 = r9.this$0
                android.content.Context r13 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r13)
                com.apple.android.music.data.emoji.db.EmojiDatabase r12 = r12.get(r13)
                com.apple.android.music.data.emoji.db.dao.EmojiDao r12 = r12.emojiDao()
                r2.L$0 = r9
                r2.L$1 = r1
                r2.L$2 = r7
                r2.L$3 = r8
                r2.I$0 = r4
                r2.I$1 = r0
                r2.J$0 = r10
                r13 = 7
                r2.label = r13
                java.lang.Object r6 = r12.insert(r6, r2)
                if (r6 != r3) goto L271
                goto L305
            L2cd:
                r8 = r1
                goto L1ef
            L2d0:
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r0 = r9.this$0
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getTAG$p(r0)
                r8.isEOF()
                boolean r0 = r8.isEOF()
                if (r0 == 0) goto L309
                ja.c r0 = p202ja.C5107c.f60731a
                r1 = 0
                r2.L$0 = r1
                r2.L$1 = r1
                r2.L$2 = r1
                r2.L$3 = r1
                r1 = 8
                r2.label = r1
                r0.getClass()
                ja.E0 r0 = p202ja.C5107c.f()
                java.lang.Boolean r1 = java.lang.Boolean.TRUE
                O2.e$a<java.lang.Boolean> r4 = p202ja.C5107c.f60722R
                java.lang.Object r0 = r0.g(r4, r1, r2)
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                if (r0 != r1) goto L301
                goto L303
            L301:
                kotlin.Unit r0 = kotlin.Unit.f62964a
            L303:
                if (r0 != r3) goto L306
            L305:
                return r3
            L306:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L309:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // Qj.InterfaceC1833h
        public /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                com.apple.android.music.data.emoji.remote.model.EmojiWebResult r1 = (com.apple.android.music.data.emoji.remote.model.EmojiWebResult) r1
                java.lang.Object r0 = r0.emit(r1, r2)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$1", f = "EmojiRepositoryImpl.kt", l = {41, 43, 46, 48, 51, 54, 61}, m = "invokeSuspend")
    public static final class C35741 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.String $combination;
        final /* synthetic */ boolean $withEmojis;
        final /* synthetic */ boolean $withSubGroups;
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        java.lang.Object L$5;
        java.lang.Object L$6;
        java.lang.Object L$7;
        int label;
        final /* synthetic */ com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl this$0;

        public C35741(com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1, boolean r2, boolean r3, java.lang.String r4, kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35741> r5) {
                r0 = this;
                r0.this$0 = r1
                r0.$withSubGroups = r2
                r0.$withEmojis = r3
                r0.$combination = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$1 r0 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$1
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1 = r6.this$0
                boolean r2 = r6.$withSubGroups
                boolean r3 = r6.$withEmojis
                java.lang.String r4 = r6.$combination
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.L$0 = r7
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$1 r0 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35741) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.label
                switch(r1) {
                    case 0: goto Laf;
                    case 1: goto La6;
                    case 2: goto L96;
                    case 3: goto L80;
                    case 4: goto L69;
                    case 5: goto L4f;
                    case 6: goto L27;
                    case 7: goto Lf;
                    default: goto L7;
                }
            L7:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            Lf:
                java.lang.Object r1 = r13.L$3
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r2 = r13.L$2
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r3 = r13.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r3 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r3
                java.lang.Object r4 = r13.L$0
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                p020ai.r.b(r14)
                r9 = r13
                r14 = r2
                r2 = r1
                goto L178
            L27:
                java.lang.Object r1 = r13.L$7
                com.apple.android.music.data.emoji.db.entities.Emoji r1 = (com.apple.android.music.data.emoji.db.entities.Emoji) r1
                java.lang.Object r2 = r13.L$6
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r3 = r13.L$5
                java.util.List r3 = (java.util.List) r3
                java.lang.Object r4 = r13.L$4
                com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r4 = (com.apple.android.music.data.emoji.db.entities.EmojiSubGroup) r4
                java.lang.Object r5 = r13.L$3
                java.util.Iterator r5 = (java.util.Iterator) r5
                java.lang.Object r6 = r13.L$2
                java.util.Iterator r6 = (java.util.Iterator) r6
                java.lang.Object r7 = r13.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r7 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r7
                java.lang.Object r8 = r13.L$0
                Qj.h r8 = (Qj.InterfaceC1833h) r8
                p020ai.r.b(r14)
                r9 = r13
                r13 = r4
                r4 = r7
                goto L217
            L4f:
                java.lang.Object r1 = r13.L$4
                com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r1 = (com.apple.android.music.data.emoji.db.entities.EmojiSubGroup) r1
                java.lang.Object r2 = r13.L$3
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r3 = r13.L$2
                java.util.Iterator r3 = (java.util.Iterator) r3
                java.lang.Object r4 = r13.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r4 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r4
                java.lang.Object r5 = r13.L$0
                Qj.h r5 = (Qj.InterfaceC1833h) r5
                p020ai.r.b(r14)
                r9 = r13
                goto L1cd
            L69:
                java.lang.Object r1 = r13.L$3
                java.util.List r1 = (java.util.List) r1
                java.lang.Object r2 = r13.L$2
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r3 = r13.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r3 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r3
                java.lang.Object r4 = r13.L$0
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                p020ai.r.b(r14)
                r9 = r13
            L7d:
                r14 = r2
                goto L16f
            L80:
                java.lang.Object r1 = r13.L$3
                com.apple.android.music.data.emoji.db.entities.EmojiGroup r1 = (com.apple.android.music.data.emoji.db.entities.EmojiGroup) r1
                java.lang.Object r2 = r13.L$2
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r3 = r13.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r3 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r3
                java.lang.Object r4 = r13.L$0
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                p020ai.r.b(r14)
                r9 = r13
                goto L153
            L96:
                java.lang.Object r1 = r13.L$2
                com.apple.android.music.data.emoji.providermodel.EmojiResult r1 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r1
                java.lang.Object r2 = r13.L$1
                java.util.List r2 = (java.util.List) r2
                java.lang.Object r3 = r13.L$0
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                p020ai.r.b(r14)
                goto Lf4
            La6:
                java.lang.Object r1 = r13.L$0
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r14)
                r3 = r1
                goto Ld5
            Laf:
                p020ai.r.b(r14)
                java.lang.Object r14 = r13.L$0
                Qj.h r14 = (Qj.InterfaceC1833h) r14
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r1 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r2 = r13.this$0
                android.content.Context r2 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r2)
                com.apple.android.music.data.emoji.db.EmojiDatabase r1 = r1.get(r2)
                com.apple.android.music.data.emoji.db.dao.EmojiGroupDao r1 = r1.emojiGroupDao()
                r13.L$0 = r14
                r2 = 1
                r13.label = r2
                java.lang.Object r1 = r1.getAllGroups(r13)
                if (r1 != r0) goto Ld3
                goto L247
            Ld3:
                r3 = r14
                r14 = r1
            Ld5:
                r5 = r14
                java.util.List r5 = (java.util.List) r5
                com.apple.android.music.data.emoji.providermodel.EmojiResult r4 = new com.apple.android.music.data.emoji.providermodel.EmojiResult
                r8 = 6
                r9 = 0
                r6 = 0
                r7 = 0
                r4.<init>(r5, r6, r7, r8, r9)
                r13.L$0 = r3
                r13.L$1 = r5
                r13.L$2 = r4
                r14 = 2
                r13.label = r14
                java.lang.Object r14 = r3.emit(r4, r13)
                if (r14 != r0) goto Lf2
                goto L247
            Lf2:
                r1 = r4
                r2 = r5
            Lf4:
                boolean r14 = r13.$withSubGroups
                if (r14 != 0) goto Lfc
                boolean r14 = r13.$withEmojis
                if (r14 == 0) goto L254
            Lfc:
                java.util.Iterator r14 = r2.iterator()
            L100:
                boolean r2 = r14.hasNext()
                if (r2 == 0) goto L254
                java.lang.Object r2 = r14.next()
                com.apple.android.music.data.emoji.db.entities.EmojiGroup r2 = (com.apple.android.music.data.emoji.db.entities.EmojiGroup) r2
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r4 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r5 = r13.this$0
                android.content.Context r5 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r5)
                com.apple.android.music.data.emoji.db.EmojiDatabase r4 = r4.get(r5)
                com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r5 = r4.emojiSubGroupDao()
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                int r4 = r2.getId()
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r4)
                java.lang.Integer[] r4 = new java.lang.Integer[]{r7}
                java.util.ArrayList r7 = p042bi.o.p(r4)
                java.util.ArrayList r8 = new java.util.ArrayList
                r8.<init>()
                java.lang.String r9 = r13.$combination
                r13.L$0 = r3
                r13.L$1 = r1
                r13.L$2 = r14
                r13.L$3 = r2
                r4 = 3
                r13.label = r4
                r10 = r13
                java.lang.Object r13 = r5.getSubGroups(r6, r7, r8, r9, r10)
                r9 = r10
                if (r13 != r0) goto L14e
                goto L247
            L14e:
                r4 = r3
                r3 = r1
                r1 = r2
                r2 = r14
                r14 = r13
            L153:
                r13 = r14
                java.util.List r13 = (java.util.List) r13
                r1.setSubGroups(r13)
                r9.L$0 = r4
                r9.L$1 = r3
                r9.L$2 = r2
                r9.L$3 = r13
                r14 = 4
                r9.label = r14
                java.lang.Object r14 = r4.emit(r3, r9)
                if (r14 != r0) goto L16c
                goto L247
            L16c:
                r1 = r13
                goto L7d
            L16f:
                boolean r13 = r9.$withEmojis
                if (r13 == 0) goto L251
                java.util.Iterator r13 = r1.iterator()
                r2 = r13
            L178:
                r1 = r3
                r3 = r4
            L17a:
                boolean r13 = r2.hasNext()
                if (r13 == 0) goto L24e
                java.lang.Object r13 = r2.next()
                com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r13 = (com.apple.android.music.data.emoji.db.entities.EmojiSubGroup) r13
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r4 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r5 = r9.this$0
                android.content.Context r5 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r5)
                com.apple.android.music.data.emoji.db.EmojiDatabase r4 = r4.get(r5)
                com.apple.android.music.data.emoji.db.dao.EmojiDao r4 = r4.emojiDao()
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                int r7 = r13.getId()
                java.lang.Integer r8 = new java.lang.Integer
                r8.<init>(r7)
                java.lang.Integer[] r7 = new java.lang.Integer[]{r8}
                java.util.ArrayList r7 = p042bi.o.p(r7)
                java.lang.String r8 = r9.$combination
                r9.L$0 = r3
                r9.L$1 = r1
                r9.L$2 = r14
                r9.L$3 = r2
                r9.L$4 = r13
                r10 = 5
                r9.label = r10
                java.lang.Object r4 = r4.getEmojis(r5, r6, r7, r8, r9)
                if (r4 != r0) goto L1c8
                goto L247
            L1c8:
                r5 = r3
                r3 = r14
                r14 = r4
                r4 = r1
                r1 = r13
            L1cd:
                java.util.List r14 = (java.util.List) r14
                java.util.Iterator r13 = r14.iterator()
                r12 = r2
                r2 = r13
                r13 = r1
                r1 = r12
            L1d7:
                boolean r6 = r2.hasNext()
                if (r6 == 0) goto L22a
                java.lang.Object r6 = r2.next()
                com.apple.android.music.data.emoji.db.entities.Emoji r6 = (com.apple.android.music.data.emoji.db.entities.Emoji) r6
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r7 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r8 = r9.this$0
                android.content.Context r8 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r8)
                com.apple.android.music.data.emoji.db.EmojiDatabase r7 = r7.get(r8)
                com.apple.android.music.data.emoji.db.dao.EmojiDao r7 = r7.emojiDao()
                long r10 = r6.getId()
                r9.L$0 = r5
                r9.L$1 = r4
                r9.L$2 = r3
                r9.L$3 = r1
                r9.L$4 = r13
                r9.L$5 = r14
                r9.L$6 = r2
                r9.L$7 = r6
                r8 = 6
                r9.label = r8
                java.lang.Object r7 = r7.getVariationsOfEmoji(r10, r9)
                if (r7 != r0) goto L211
                goto L247
            L211:
                r8 = r5
                r5 = r1
                r1 = r6
                r6 = r3
                r3 = r14
                r14 = r7
            L217:
                java.util.List r14 = (java.util.List) r14
                r7 = r14
                java.util.Collection r7 = (java.util.Collection) r7
                boolean r7 = r7.isEmpty()
                if (r7 != 0) goto L225
                r1.setVariationList(r14)
            L225:
                r14 = r3
                r1 = r5
                r3 = r6
                r5 = r8
                goto L1d7
            L22a:
                r13.setEmojis(r14)
                r9.L$0 = r5
                r9.L$1 = r4
                r9.L$2 = r3
                r9.L$3 = r1
                r13 = 0
                r9.L$4 = r13
                r9.L$5 = r13
                r9.L$6 = r13
                r9.L$7 = r13
                r13 = 7
                r9.label = r13
                java.lang.Object r13 = r5.emit(r4, r9)
                if (r13 != r0) goto L248
            L247:
                return r0
            L248:
                r2 = r1
                r14 = r3
                r1 = r4
                r3 = r5
                goto L17a
            L24e:
                r13 = r9
                goto L100
            L251:
                r1 = r3
                r3 = r4
                goto L24e
            L254:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$2", f = "EmojiRepositoryImpl.kt", l = {71, 73, 76, 78, 81, 84, 90}, m = "invokeSuspend")
    public static final class C35752 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.String $combination;
        final /* synthetic */ java.util.List<java.lang.Integer> $filteredGroupIds;
        final /* synthetic */ java.util.List<java.lang.String> $filteredGroupNames;
        final /* synthetic */ boolean $withEmojis;
        final /* synthetic */ boolean $withSubGroups;
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        java.lang.Object L$5;
        java.lang.Object L$6;
        java.lang.Object L$7;
        int label;
        final /* synthetic */ com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl this$0;

        public C35752(com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1, java.util.List<java.lang.String> r2, java.util.List<java.lang.Integer> r3, java.lang.String r4, boolean r5, boolean r6, kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35752> r7) {
                r0 = this;
                r0.this$0 = r1
                r0.$filteredGroupNames = r2
                r0.$filteredGroupIds = r3
                r0.$combination = r4
                r0.$withSubGroups = r5
                r0.$withEmojis = r6
                r1 = 2
                r0.<init>(r1, r7)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
                r8 = this;
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$2 r0 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$2
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1 = r8.this$0
                java.util.List<java.lang.String> r2 = r8.$filteredGroupNames
                java.util.List<java.lang.Integer> r3 = r8.$filteredGroupIds
                java.lang.String r4 = r8.$combination
                boolean r5 = r8.$withSubGroups
                boolean r6 = r8.$withEmojis
                r7 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                r0.L$0 = r9
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$2 r0 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35752) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.label
                switch(r1) {
                    case 0: goto Laf;
                    case 1: goto La6;
                    case 2: goto L96;
                    case 3: goto L80;
                    case 4: goto L69;
                    case 5: goto L4f;
                    case 6: goto L27;
                    case 7: goto Lf;
                    default: goto L7;
                }
            L7:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            Lf:
                java.lang.Object r1 = r13.L$3
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r2 = r13.L$2
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r3 = r13.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r3 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r3
                java.lang.Object r4 = r13.L$0
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                p020ai.r.b(r14)
                r9 = r13
                r14 = r2
                r2 = r1
                goto L17e
            L27:
                java.lang.Object r1 = r13.L$7
                com.apple.android.music.data.emoji.db.entities.Emoji r1 = (com.apple.android.music.data.emoji.db.entities.Emoji) r1
                java.lang.Object r2 = r13.L$6
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r3 = r13.L$5
                java.util.List r3 = (java.util.List) r3
                java.lang.Object r4 = r13.L$4
                com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r4 = (com.apple.android.music.data.emoji.db.entities.EmojiSubGroup) r4
                java.lang.Object r5 = r13.L$3
                java.util.Iterator r5 = (java.util.Iterator) r5
                java.lang.Object r6 = r13.L$2
                java.util.Iterator r6 = (java.util.Iterator) r6
                java.lang.Object r7 = r13.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r7 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r7
                java.lang.Object r8 = r13.L$0
                Qj.h r8 = (Qj.InterfaceC1833h) r8
                p020ai.r.b(r14)
                r9 = r13
                r13 = r4
                r4 = r7
                goto L21d
            L4f:
                java.lang.Object r1 = r13.L$4
                com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r1 = (com.apple.android.music.data.emoji.db.entities.EmojiSubGroup) r1
                java.lang.Object r2 = r13.L$3
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r3 = r13.L$2
                java.util.Iterator r3 = (java.util.Iterator) r3
                java.lang.Object r4 = r13.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r4 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r4
                java.lang.Object r5 = r13.L$0
                Qj.h r5 = (Qj.InterfaceC1833h) r5
                p020ai.r.b(r14)
                r9 = r13
                goto L1d3
            L69:
                java.lang.Object r1 = r13.L$3
                java.util.List r1 = (java.util.List) r1
                java.lang.Object r2 = r13.L$2
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r3 = r13.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r3 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r3
                java.lang.Object r4 = r13.L$0
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                p020ai.r.b(r14)
                r9 = r13
            L7d:
                r14 = r2
                goto L175
            L80:
                java.lang.Object r1 = r13.L$3
                com.apple.android.music.data.emoji.db.entities.EmojiGroup r1 = (com.apple.android.music.data.emoji.db.entities.EmojiGroup) r1
                java.lang.Object r2 = r13.L$2
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r3 = r13.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r3 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r3
                java.lang.Object r4 = r13.L$0
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                p020ai.r.b(r14)
                r9 = r13
                goto L159
            L96:
                java.lang.Object r1 = r13.L$2
                com.apple.android.music.data.emoji.providermodel.EmojiResult r1 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r1
                java.lang.Object r2 = r13.L$1
                java.util.List r2 = (java.util.List) r2
                java.lang.Object r3 = r13.L$0
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                p020ai.r.b(r14)
                goto Lfa
            La6:
                java.lang.Object r1 = r13.L$0
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r14)
                r3 = r1
                goto Ldb
            Laf:
                p020ai.r.b(r14)
                java.lang.Object r14 = r13.L$0
                Qj.h r14 = (Qj.InterfaceC1833h) r14
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r1 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r2 = r13.this$0
                android.content.Context r2 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r2)
                com.apple.android.music.data.emoji.db.EmojiDatabase r1 = r1.get(r2)
                com.apple.android.music.data.emoji.db.dao.EmojiGroupDao r1 = r1.emojiGroupDao()
                java.util.List<java.lang.String> r2 = r13.$filteredGroupNames
                java.util.List<java.lang.Integer> r3 = r13.$filteredGroupIds
                java.lang.String r4 = r13.$combination
                r13.L$0 = r14
                r5 = 1
                r13.label = r5
                java.lang.Object r1 = r1.getGroups(r2, r3, r4, r13)
                if (r1 != r0) goto Ld9
                goto L24d
            Ld9:
                r3 = r14
                r14 = r1
            Ldb:
                r5 = r14
                java.util.List r5 = (java.util.List) r5
                com.apple.android.music.data.emoji.providermodel.EmojiResult r4 = new com.apple.android.music.data.emoji.providermodel.EmojiResult
                r8 = 6
                r9 = 0
                r6 = 0
                r7 = 0
                r4.<init>(r5, r6, r7, r8, r9)
                r13.L$0 = r3
                r13.L$1 = r5
                r13.L$2 = r4
                r14 = 2
                r13.label = r14
                java.lang.Object r14 = r3.emit(r4, r13)
                if (r14 != r0) goto Lf8
                goto L24d
            Lf8:
                r1 = r4
                r2 = r5
            Lfa:
                boolean r14 = r13.$withSubGroups
                if (r14 != 0) goto L102
                boolean r14 = r13.$withEmojis
                if (r14 == 0) goto L25a
            L102:
                java.util.Iterator r14 = r2.iterator()
            L106:
                boolean r2 = r14.hasNext()
                if (r2 == 0) goto L25a
                java.lang.Object r2 = r14.next()
                com.apple.android.music.data.emoji.db.entities.EmojiGroup r2 = (com.apple.android.music.data.emoji.db.entities.EmojiGroup) r2
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r4 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r5 = r13.this$0
                android.content.Context r5 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r5)
                com.apple.android.music.data.emoji.db.EmojiDatabase r4 = r4.get(r5)
                com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r5 = r4.emojiSubGroupDao()
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                int r4 = r2.getId()
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r4)
                java.lang.Integer[] r4 = new java.lang.Integer[]{r7}
                java.util.ArrayList r7 = p042bi.o.p(r4)
                java.util.ArrayList r8 = new java.util.ArrayList
                r8.<init>()
                java.lang.String r9 = r13.$combination
                r13.L$0 = r3
                r13.L$1 = r1
                r13.L$2 = r14
                r13.L$3 = r2
                r4 = 3
                r13.label = r4
                r10 = r13
                java.lang.Object r13 = r5.getSubGroups(r6, r7, r8, r9, r10)
                r9 = r10
                if (r13 != r0) goto L154
                goto L24d
            L154:
                r4 = r3
                r3 = r1
                r1 = r2
                r2 = r14
                r14 = r13
            L159:
                r13 = r14
                java.util.List r13 = (java.util.List) r13
                r1.setSubGroups(r13)
                r9.L$0 = r4
                r9.L$1 = r3
                r9.L$2 = r2
                r9.L$3 = r13
                r14 = 4
                r9.label = r14
                java.lang.Object r14 = r4.emit(r3, r9)
                if (r14 != r0) goto L172
                goto L24d
            L172:
                r1 = r13
                goto L7d
            L175:
                boolean r13 = r9.$withEmojis
                if (r13 == 0) goto L257
                java.util.Iterator r13 = r1.iterator()
                r2 = r13
            L17e:
                r1 = r3
                r3 = r4
            L180:
                boolean r13 = r2.hasNext()
                if (r13 == 0) goto L254
                java.lang.Object r13 = r2.next()
                com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r13 = (com.apple.android.music.data.emoji.db.entities.EmojiSubGroup) r13
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r4 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r5 = r9.this$0
                android.content.Context r5 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r5)
                com.apple.android.music.data.emoji.db.EmojiDatabase r4 = r4.get(r5)
                com.apple.android.music.data.emoji.db.dao.EmojiDao r4 = r4.emojiDao()
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                int r7 = r13.getId()
                java.lang.Integer r8 = new java.lang.Integer
                r8.<init>(r7)
                java.lang.Integer[] r7 = new java.lang.Integer[]{r8}
                java.util.ArrayList r7 = p042bi.o.p(r7)
                java.lang.String r8 = r9.$combination
                r9.L$0 = r3
                r9.L$1 = r1
                r9.L$2 = r14
                r9.L$3 = r2
                r9.L$4 = r13
                r10 = 5
                r9.label = r10
                java.lang.Object r4 = r4.getEmojis(r5, r6, r7, r8, r9)
                if (r4 != r0) goto L1ce
                goto L24d
            L1ce:
                r5 = r3
                r3 = r14
                r14 = r4
                r4 = r1
                r1 = r13
            L1d3:
                java.util.List r14 = (java.util.List) r14
                java.util.Iterator r13 = r14.iterator()
                r12 = r2
                r2 = r13
                r13 = r1
                r1 = r12
            L1dd:
                boolean r6 = r2.hasNext()
                if (r6 == 0) goto L230
                java.lang.Object r6 = r2.next()
                com.apple.android.music.data.emoji.db.entities.Emoji r6 = (com.apple.android.music.data.emoji.db.entities.Emoji) r6
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r7 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r8 = r9.this$0
                android.content.Context r8 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r8)
                com.apple.android.music.data.emoji.db.EmojiDatabase r7 = r7.get(r8)
                com.apple.android.music.data.emoji.db.dao.EmojiDao r7 = r7.emojiDao()
                long r10 = r6.getId()
                r9.L$0 = r5
                r9.L$1 = r4
                r9.L$2 = r3
                r9.L$3 = r1
                r9.L$4 = r13
                r9.L$5 = r14
                r9.L$6 = r2
                r9.L$7 = r6
                r8 = 6
                r9.label = r8
                java.lang.Object r7 = r7.getVariationsOfEmoji(r10, r9)
                if (r7 != r0) goto L217
                goto L24d
            L217:
                r8 = r5
                r5 = r1
                r1 = r6
                r6 = r3
                r3 = r14
                r14 = r7
            L21d:
                java.util.List r14 = (java.util.List) r14
                r7 = r14
                java.util.Collection r7 = (java.util.Collection) r7
                boolean r7 = r7.isEmpty()
                if (r7 != 0) goto L22b
                r1.setVariationList(r14)
            L22b:
                r14 = r3
                r1 = r5
                r3 = r6
                r5 = r8
                goto L1dd
            L230:
                r13.setEmojis(r14)
                r9.L$0 = r5
                r9.L$1 = r4
                r9.L$2 = r3
                r9.L$3 = r1
                r13 = 0
                r9.L$4 = r13
                r9.L$5 = r13
                r9.L$6 = r13
                r9.L$7 = r13
                r13 = 7
                r9.label = r13
                java.lang.Object r13 = r5.emit(r4, r9)
                if (r13 != r0) goto L24e
            L24d:
                return r0
            L24e:
                r2 = r1
                r14 = r3
                r1 = r4
                r3 = r5
                goto L180
            L254:
                r13 = r9
                goto L106
            L257:
                r1 = r3
                r3 = r4
                goto L254
            L25a:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$3", f = "EmojiRepositoryImpl.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int label;

        public AnonymousClass3(kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.AnonymousClass3> r2) {
                r1 = this;
                r0 = 2
                r1.<init>(r0, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$3 r0 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$3
                r0.<init>(r2)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$3 r0 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.AnonymousClass3) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r1.label
                if (r1 != 0) goto Lc
                p020ai.r.b(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
            Lc:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$1", f = "EmojiRepositoryImpl.kt", l = {120, 122, 125, 128, 135}, m = "invokeSuspend")
    public static final class C35761 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ boolean $withEmojis;
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        java.lang.Object L$5;
        java.lang.Object L$6;
        int label;
        final /* synthetic */ com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl this$0;

        public C35761(com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35761> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$withEmojis = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$1 r0 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$1
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1 = r2.this$0
                boolean r2 = r2.$withEmojis
                r0.<init>(r1, r2, r4)
                r0.L$0 = r3
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$1 r0 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35761) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                r17 = this;
                r5 = r17
                fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r5.label
                r7 = 5
                r8 = 4
                r9 = 3
                r1 = 2
                r2 = 1
                if (r0 == 0) goto L8c
                if (r0 == r2) goto L82
                if (r0 == r1) goto L72
                if (r0 == r9) goto L5a
                if (r0 == r8) goto L33
                if (r0 != r7) goto L2b
                java.lang.Object r0 = r5.L$2
                java.util.Iterator r0 = (java.util.Iterator) r0
                java.lang.Object r1 = r5.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r1 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r1
                java.lang.Object r2 = r5.L$0
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r18)
                r11 = r1
                r12 = r2
            L28:
                r10 = r0
                goto Ld9
            L2b:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L33:
                java.lang.Object r0 = r5.L$6
                com.apple.android.music.data.emoji.db.entities.Emoji r0 = (com.apple.android.music.data.emoji.db.entities.Emoji) r0
                java.lang.Object r1 = r5.L$5
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r2 = r5.L$4
                java.util.List r2 = (java.util.List) r2
                java.lang.Object r3 = r5.L$3
                com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r3 = (com.apple.android.music.data.emoji.db.entities.EmojiSubGroup) r3
                java.lang.Object r4 = r5.L$2
                java.util.Iterator r4 = (java.util.Iterator) r4
                java.lang.Object r10 = r5.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r10 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r10
                java.lang.Object r11 = r5.L$0
                Qj.h r11 = (Qj.InterfaceC1833h) r11
                p020ai.r.b(r18)
                r13 = r3
                r3 = r2
                r2 = r10
                r10 = r11
                r11 = r18
                goto L172
            L5a:
                java.lang.Object r0 = r5.L$3
                com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r0 = (com.apple.android.music.data.emoji.db.entities.EmojiSubGroup) r0
                java.lang.Object r1 = r5.L$2
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r2 = r5.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r2 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r2
                java.lang.Object r3 = r5.L$0
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                p020ai.r.b(r18)
                r13 = r0
                r0 = r18
                goto L128
            L72:
                java.lang.Object r0 = r5.L$2
                com.apple.android.music.data.emoji.providermodel.EmojiResult r0 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r0
                java.lang.Object r1 = r5.L$1
                java.util.List r1 = (java.util.List) r1
                java.lang.Object r2 = r5.L$0
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r18)
                goto Lce
            L82:
                java.lang.Object r0 = r5.L$0
                Qj.h r0 = (Qj.InterfaceC1833h) r0
                p020ai.r.b(r18)
                r2 = r18
                goto Laf
            L8c:
                p020ai.r.b(r18)
                java.lang.Object r0 = r5.L$0
                Qj.h r0 = (Qj.InterfaceC1833h) r0
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r3 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r4 = r5.this$0
                android.content.Context r4 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r4)
                com.apple.android.music.data.emoji.db.EmojiDatabase r3 = r3.get(r4)
                com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r3 = r3.emojiSubGroupDao()
                r5.L$0 = r0
                r5.label = r2
                java.lang.Object r2 = r3.getAllSubGroups(r5)
                if (r2 != r6) goto Laf
                goto L19d
            Laf:
                r12 = r2
                java.util.List r12 = (java.util.List) r12
                com.apple.android.music.data.emoji.providermodel.EmojiResult r10 = new com.apple.android.music.data.emoji.providermodel.EmojiResult
                r14 = 5
                r15 = 0
                r11 = 0
                r13 = 0
                r10.<init>(r11, r12, r13, r14, r15)
                r5.L$0 = r0
                r5.L$1 = r12
                r5.L$2 = r10
                r5.label = r1
                java.lang.Object r1 = r0.emit(r10, r5)
                if (r1 != r6) goto Lcb
                goto L19d
            Lcb:
                r2 = r0
                r0 = r10
                r1 = r12
            Lce:
                boolean r3 = r5.$withEmojis
                if (r3 == 0) goto L1a2
                java.util.Iterator r1 = r1.iterator()
                r11 = r0
                r10 = r1
                r12 = r2
            Ld9:
                boolean r0 = r10.hasNext()
                if (r0 == 0) goto L1a2
                java.lang.Object r0 = r10.next()
                r13 = r0
                com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r13 = (com.apple.android.music.data.emoji.db.entities.EmojiSubGroup) r13
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r0 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1 = r5.this$0
                android.content.Context r1 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r1)
                com.apple.android.music.data.emoji.db.EmojiDatabase r0 = r0.get(r1)
                com.apple.android.music.data.emoji.db.dao.EmojiDao r0 = r0.emojiDao()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                int r3 = r13.getId()
                java.lang.Integer r4 = new java.lang.Integer
                r4.<init>(r3)
                java.lang.Integer[] r3 = new java.lang.Integer[]{r4}
                java.util.ArrayList r3 = p042bi.o.p(r3)
                r5.L$0 = r12
                r5.L$1 = r11
                r5.L$2 = r10
                r5.L$3 = r13
                r5.label = r9
                java.lang.String r4 = "OR"
                java.lang.Object r0 = r0.getEmojis(r1, r2, r3, r4, r5)
                if (r0 != r6) goto L125
                goto L19d
            L125:
                r1 = r10
                r2 = r11
                r3 = r12
            L128:
                java.util.List r0 = (java.util.List) r0
                java.util.Iterator r4 = r0.iterator()
                r16 = r3
                r3 = r0
                r0 = r1
                r1 = r4
                r4 = r16
            L135:
                boolean r10 = r1.hasNext()
                if (r10 == 0) goto L183
                java.lang.Object r10 = r1.next()
                com.apple.android.music.data.emoji.db.entities.Emoji r10 = (com.apple.android.music.data.emoji.db.entities.Emoji) r10
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r11 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r12 = r5.this$0
                android.content.Context r12 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r12)
                com.apple.android.music.data.emoji.db.EmojiDatabase r11 = r11.get(r12)
                com.apple.android.music.data.emoji.db.dao.EmojiDao r11 = r11.emojiDao()
                long r14 = r10.getId()
                r5.L$0 = r4
                r5.L$1 = r2
                r5.L$2 = r0
                r5.L$3 = r13
                r5.L$4 = r3
                r5.L$5 = r1
                r5.L$6 = r10
                r5.label = r8
                java.lang.Object r11 = r11.getVariationsOfEmoji(r14, r5)
                if (r11 != r6) goto L16c
                goto L19d
            L16c:
                r16 = r4
                r4 = r0
                r0 = r10
                r10 = r16
            L172:
                java.util.List r11 = (java.util.List) r11
                r12 = r11
                java.util.Collection r12 = (java.util.Collection) r12
                boolean r12 = r12.isEmpty()
                if (r12 != 0) goto L180
                r0.setVariationList(r11)
            L180:
                r0 = r4
                r4 = r10
                goto L135
            L183:
                r13.setEmojis(r3)
                r5.L$0 = r4
                r5.L$1 = r2
                r5.L$2 = r0
                r1 = 0
                r5.L$3 = r1
                r5.L$4 = r1
                r5.L$5 = r1
                r5.L$6 = r1
                r5.label = r7
                java.lang.Object r1 = r4.emit(r2, r5)
                if (r1 != r6) goto L19e
            L19d:
                return r6
            L19e:
                r11 = r2
                r12 = r4
                goto L28
            L1a2:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$2", f = "EmojiRepositoryImpl.kt", l = {143, 145, 148, 152, 159}, m = "invokeSuspend")
    public static final class C35772 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.String $combination;
        final /* synthetic */ java.util.List<java.lang.Integer> $filteredGroupIds;
        final /* synthetic */ java.util.List<java.lang.Integer> $filteredSubGroupIds;
        final /* synthetic */ java.util.List<java.lang.String> $filteredSubGroupNames;
        final /* synthetic */ boolean $withEmojis;
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        java.lang.Object L$5;
        java.lang.Object L$6;
        int label;
        final /* synthetic */ com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl this$0;

        public C35772(com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1, java.util.List<java.lang.String> r2, java.util.List<java.lang.Integer> r3, java.util.List<java.lang.Integer> r4, java.lang.String r5, boolean r6, kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35772> r7) {
                r0 = this;
                r0.this$0 = r1
                r0.$filteredSubGroupNames = r2
                r0.$filteredGroupIds = r3
                r0.$filteredSubGroupIds = r4
                r0.$combination = r5
                r0.$withEmojis = r6
                r1 = 2
                r0.<init>(r1, r7)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
                r8 = this;
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$2 r0 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$2
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1 = r8.this$0
                java.util.List<java.lang.String> r2 = r8.$filteredSubGroupNames
                java.util.List<java.lang.Integer> r3 = r8.$filteredGroupIds
                java.util.List<java.lang.Integer> r4 = r8.$filteredSubGroupIds
                java.lang.String r5 = r8.$combination
                boolean r6 = r8.$withEmojis
                r7 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                r0.L$0 = r9
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$2 r0 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35772) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                r18 = this;
                r5 = r18
                fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r5.label
                r7 = 5
                r8 = 4
                r9 = 3
                r10 = 2
                r1 = 1
                if (r0 == 0) goto L8d
                if (r0 == r1) goto L82
                if (r0 == r10) goto L72
                if (r0 == r9) goto L5a
                if (r0 == r8) goto L33
                if (r0 != r7) goto L2b
                java.lang.Object r0 = r5.L$2
                java.util.Iterator r0 = (java.util.Iterator) r0
                java.lang.Object r1 = r5.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r1 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r1
                java.lang.Object r2 = r5.L$0
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r19)
                r11 = r1
                r12 = r2
            L28:
                r10 = r0
                goto Le8
            L2b:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L33:
                java.lang.Object r0 = r5.L$6
                com.apple.android.music.data.emoji.db.entities.Emoji r0 = (com.apple.android.music.data.emoji.db.entities.Emoji) r0
                java.lang.Object r1 = r5.L$5
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r2 = r5.L$4
                java.util.List r2 = (java.util.List) r2
                java.lang.Object r3 = r5.L$3
                com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r3 = (com.apple.android.music.data.emoji.db.entities.EmojiSubGroup) r3
                java.lang.Object r4 = r5.L$2
                java.util.Iterator r4 = (java.util.Iterator) r4
                java.lang.Object r10 = r5.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r10 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r10
                java.lang.Object r11 = r5.L$0
                Qj.h r11 = (Qj.InterfaceC1833h) r11
                p020ai.r.b(r19)
                r13 = r3
                r3 = r2
                r2 = r10
                r10 = r11
                r11 = r19
                goto L181
            L5a:
                java.lang.Object r0 = r5.L$3
                com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r0 = (com.apple.android.music.data.emoji.db.entities.EmojiSubGroup) r0
                java.lang.Object r1 = r5.L$2
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r2 = r5.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r2 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r2
                java.lang.Object r3 = r5.L$0
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                p020ai.r.b(r19)
                r13 = r0
                r0 = r19
                goto L137
            L72:
                java.lang.Object r0 = r5.L$2
                com.apple.android.music.data.emoji.providermodel.EmojiResult r0 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r0
                java.lang.Object r1 = r5.L$1
                java.util.List r1 = (java.util.List) r1
                java.lang.Object r2 = r5.L$0
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r19)
                goto Ldd
            L82:
                java.lang.Object r0 = r5.L$0
                Qj.h r0 = (Qj.InterfaceC1833h) r0
                p020ai.r.b(r19)
                r2 = r0
                r0 = r19
                goto Lbe
            L8d:
                p020ai.r.b(r19)
                java.lang.Object r0 = r5.L$0
                r11 = r0
                Qj.h r11 = (Qj.InterfaceC1833h) r11
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r0 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r2 = r5.this$0
                android.content.Context r2 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r2)
                com.apple.android.music.data.emoji.db.EmojiDatabase r0 = r0.get(r2)
                com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r0 = r0.emojiSubGroupDao()
                java.util.List<java.lang.String> r2 = r5.$filteredSubGroupNames
                r3 = r2
                java.util.List<java.lang.Integer> r2 = r5.$filteredGroupIds
                r4 = r3
                java.util.List<java.lang.Integer> r3 = r5.$filteredSubGroupIds
                r12 = r4
                java.lang.String r4 = r5.$combination
                r5.L$0 = r11
                r5.label = r1
                r1 = r12
                java.lang.Object r0 = r0.getSubGroups(r1, r2, r3, r4, r5)
                if (r0 != r6) goto Lbd
                goto L1ac
            Lbd:
                r2 = r11
            Lbe:
                r13 = r0
                java.util.List r13 = (java.util.List) r13
                com.apple.android.music.data.emoji.providermodel.EmojiResult r11 = new com.apple.android.music.data.emoji.providermodel.EmojiResult
                r15 = 5
                r16 = 0
                r12 = 0
                r14 = 0
                r11.<init>(r12, r13, r14, r15, r16)
                r5.L$0 = r2
                r5.L$1 = r13
                r5.L$2 = r11
                r5.label = r10
                java.lang.Object r0 = r2.emit(r11, r5)
                if (r0 != r6) goto Ldb
                goto L1ac
            Ldb:
                r0 = r11
                r1 = r13
            Ldd:
                boolean r3 = r5.$withEmojis
                if (r3 == 0) goto L1b1
                java.util.Iterator r1 = r1.iterator()
                r11 = r0
                r10 = r1
                r12 = r2
            Le8:
                boolean r0 = r10.hasNext()
                if (r0 == 0) goto L1b1
                java.lang.Object r0 = r10.next()
                r13 = r0
                com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r13 = (com.apple.android.music.data.emoji.db.entities.EmojiSubGroup) r13
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r0 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1 = r5.this$0
                android.content.Context r1 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r1)
                com.apple.android.music.data.emoji.db.EmojiDatabase r0 = r0.get(r1)
                com.apple.android.music.data.emoji.db.dao.EmojiDao r0 = r0.emojiDao()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                int r3 = r13.getId()
                java.lang.Integer r4 = new java.lang.Integer
                r4.<init>(r3)
                java.lang.Integer[] r3 = new java.lang.Integer[]{r4}
                java.util.ArrayList r3 = p042bi.o.p(r3)
                r5.L$0 = r12
                r5.L$1 = r11
                r5.L$2 = r10
                r5.L$3 = r13
                r5.label = r9
                java.lang.String r4 = "OR"
                java.lang.Object r0 = r0.getEmojis(r1, r2, r3, r4, r5)
                if (r0 != r6) goto L134
                goto L1ac
            L134:
                r1 = r10
                r2 = r11
                r3 = r12
            L137:
                java.util.List r0 = (java.util.List) r0
                java.util.Iterator r4 = r0.iterator()
                r17 = r3
                r3 = r0
                r0 = r1
                r1 = r4
                r4 = r17
            L144:
                boolean r10 = r1.hasNext()
                if (r10 == 0) goto L192
                java.lang.Object r10 = r1.next()
                com.apple.android.music.data.emoji.db.entities.Emoji r10 = (com.apple.android.music.data.emoji.db.entities.Emoji) r10
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r11 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r12 = r5.this$0
                android.content.Context r12 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r12)
                com.apple.android.music.data.emoji.db.EmojiDatabase r11 = r11.get(r12)
                com.apple.android.music.data.emoji.db.dao.EmojiDao r11 = r11.emojiDao()
                long r14 = r10.getId()
                r5.L$0 = r4
                r5.L$1 = r2
                r5.L$2 = r0
                r5.L$3 = r13
                r5.L$4 = r3
                r5.L$5 = r1
                r5.L$6 = r10
                r5.label = r8
                java.lang.Object r11 = r11.getVariationsOfEmoji(r14, r5)
                if (r11 != r6) goto L17b
                goto L1ac
            L17b:
                r17 = r4
                r4 = r0
                r0 = r10
                r10 = r17
            L181:
                java.util.List r11 = (java.util.List) r11
                r12 = r11
                java.util.Collection r12 = (java.util.Collection) r12
                boolean r12 = r12.isEmpty()
                if (r12 != 0) goto L18f
                r0.setVariationList(r11)
            L18f:
                r0 = r4
                r4 = r10
                goto L144
            L192:
                r13.setEmojis(r3)
                r5.L$0 = r4
                r5.L$1 = r2
                r5.L$2 = r0
                r1 = 0
                r5.L$3 = r1
                r5.L$4 = r1
                r5.L$5 = r1
                r5.L$6 = r1
                r5.label = r7
                java.lang.Object r1 = r4.emit(r2, r5)
                if (r1 != r6) goto L1ad
            L1ac:
                return r6
            L1ad:
                r11 = r2
                r12 = r4
                goto L28
            L1b1:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$1", f = "EmojiRepositoryImpl.kt", l = {180, 182, 184, 187}, m = "invokeSuspend")
    public static final class C35781 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        final /* synthetic */ com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl this$0;

        public C35781(com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35781> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$1 r0 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$1
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1 = r1.this$0
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$1 r0 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35781) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L5e
                if (r1 == r5) goto L55
                if (r1 == r4) goto L45
                if (r1 == r3) goto L2d
                if (r1 != r2) goto L25
                java.lang.Object r1 = r13.L$2
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r4 = r13.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r4 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r4
                java.lang.Object r5 = r13.L$0
                Qj.h r5 = (Qj.InterfaceC1833h) r5
                p020ai.r.b(r14)
                r14 = r1
                r1 = r4
                goto La4
            L25:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L2d:
                java.lang.Object r1 = r13.L$3
                com.apple.android.music.data.emoji.db.entities.Emoji r1 = (com.apple.android.music.data.emoji.db.entities.Emoji) r1
                java.lang.Object r4 = r13.L$2
                java.util.Iterator r4 = (java.util.Iterator) r4
                java.lang.Object r5 = r13.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r5 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r5
                java.lang.Object r6 = r13.L$0
                Qj.h r6 = (Qj.InterfaceC1833h) r6
                p020ai.r.b(r14)
                r12 = r5
                r5 = r1
                r1 = r12
                goto Lda
            L45:
                java.lang.Object r1 = r13.L$2
                com.apple.android.music.data.emoji.providermodel.EmojiResult r1 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r1
                java.lang.Object r4 = r13.L$1
                java.util.List r4 = (java.util.List) r4
                java.lang.Object r5 = r13.L$0
                Qj.h r5 = (Qj.InterfaceC1833h) r5
                p020ai.r.b(r14)
                goto La0
            L55:
                java.lang.Object r1 = r13.L$0
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r14)
                r5 = r1
                goto L83
            L5e:
                p020ai.r.b(r14)
                java.lang.Object r14 = r13.L$0
                Qj.h r14 = (Qj.InterfaceC1833h) r14
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r1 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r6 = r13.this$0
                android.content.Context r6 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r6)
                com.apple.android.music.data.emoji.db.EmojiDatabase r1 = r1.get(r6)
                com.apple.android.music.data.emoji.db.dao.EmojiDao r1 = r1.emojiDao()
                r13.L$0 = r14
                r13.label = r5
                java.lang.Object r1 = r1.getAllEmojis(r13)
                if (r1 != r0) goto L81
                goto Lf9
            L81:
                r5 = r14
                r14 = r1
            L83:
                r9 = r14
                java.util.List r9 = (java.util.List) r9
                com.apple.android.music.data.emoji.providermodel.EmojiResult r6 = new com.apple.android.music.data.emoji.providermodel.EmojiResult
                r10 = 3
                r11 = 0
                r7 = 0
                r8 = 0
                r6.<init>(r7, r8, r9, r10, r11)
                r13.L$0 = r5
                r13.L$1 = r9
                r13.L$2 = r6
                r13.label = r4
                java.lang.Object r14 = r5.emit(r6, r13)
                if (r14 != r0) goto L9e
                goto Lf9
            L9e:
                r1 = r6
                r4 = r9
            La0:
                java.util.Iterator r14 = r4.iterator()
            La4:
                boolean r4 = r14.hasNext()
                if (r4 == 0) goto Lfd
                java.lang.Object r4 = r14.next()
                com.apple.android.music.data.emoji.db.entities.Emoji r4 = (com.apple.android.music.data.emoji.db.entities.Emoji) r4
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r6 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r7 = r13.this$0
                android.content.Context r7 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r7)
                com.apple.android.music.data.emoji.db.EmojiDatabase r6 = r6.get(r7)
                com.apple.android.music.data.emoji.db.dao.EmojiDao r6 = r6.emojiDao()
                long r7 = r4.getId()
                r13.L$0 = r5
                r13.L$1 = r1
                r13.L$2 = r14
                r13.L$3 = r4
                r13.label = r3
                java.lang.Object r6 = r6.getVariationsOfEmoji(r7, r13)
                if (r6 != r0) goto Ld5
                goto Lf9
            Ld5:
                r12 = r4
                r4 = r14
                r14 = r6
                r6 = r5
                r5 = r12
            Lda:
                java.util.List r14 = (java.util.List) r14
                r7 = r14
                java.util.Collection r7 = (java.util.Collection) r7
                boolean r7 = r7.isEmpty()
                if (r7 != 0) goto Lfa
                r5.setVariationList(r14)
                r13.L$0 = r6
                r13.L$1 = r1
                r13.L$2 = r4
                r14 = 0
                r13.L$3 = r14
                r13.label = r2
                java.lang.Object r14 = r6.emit(r1, r13)
                if (r14 != r0) goto Lfa
            Lf9:
                return r0
            Lfa:
                r14 = r4
                r5 = r6
                goto La4
            Lfd:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$2", f = "EmojiRepositoryImpl.kt", l = {194, 196, 198, 201}, m = "invokeSuspend")
    public static final class C35792 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.String $combination;
        final /* synthetic */ java.util.List<java.lang.String> $filteredEmojiNames;
        final /* synthetic */ java.util.List<java.lang.Integer> $filteredGroupIds;
        final /* synthetic */ java.util.List<java.lang.Integer> $filteredSubGroupIds;
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        final /* synthetic */ com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl this$0;

        public C35792(com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1, java.util.List<java.lang.String> r2, java.util.List<java.lang.Integer> r3, java.util.List<java.lang.Integer> r4, java.lang.String r5, kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35792> r6) {
                r0 = this;
                r0.this$0 = r1
                r0.$filteredEmojiNames = r2
                r0.$filteredGroupIds = r3
                r0.$filteredSubGroupIds = r4
                r0.$combination = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$2 r0 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$2
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1 = r7.this$0
                java.util.List<java.lang.String> r2 = r7.$filteredEmojiNames
                java.util.List<java.lang.Integer> r3 = r7.$filteredGroupIds
                java.util.List<java.lang.Integer> r4 = r7.$filteredSubGroupIds
                java.lang.String r5 = r7.$combination
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                r0.L$0 = r8
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$2 r0 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35792) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                r17 = this;
                r5 = r17
                fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r5.label
                r7 = 4
                r8 = 3
                r9 = 2
                r1 = 1
                if (r0 == 0) goto L68
                if (r0 == r1) goto L5d
                if (r0 == r9) goto L4d
                if (r0 == r8) goto L32
                if (r0 != r7) goto L2a
                java.lang.Object r0 = r5.L$2
                java.util.Iterator r0 = (java.util.Iterator) r0
                java.lang.Object r1 = r5.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r1 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r1
                java.lang.Object r2 = r5.L$0
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r18)
                r16 = r1
                r1 = r0
                r0 = r16
                goto Lba
            L2a:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L32:
                java.lang.Object r0 = r5.L$3
                com.apple.android.music.data.emoji.db.entities.Emoji r0 = (com.apple.android.music.data.emoji.db.entities.Emoji) r0
                java.lang.Object r1 = r5.L$2
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r2 = r5.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r2 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r2
                java.lang.Object r3 = r5.L$0
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                p020ai.r.b(r18)
                r4 = r3
                r3 = r0
                r0 = r2
                r2 = r4
                r4 = r18
                goto Leb
            L4d:
                java.lang.Object r0 = r5.L$2
                com.apple.android.music.data.emoji.providermodel.EmojiResult r0 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r0
                java.lang.Object r1 = r5.L$1
                java.util.List r1 = (java.util.List) r1
                java.lang.Object r2 = r5.L$0
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r18)
                goto Lb6
            L5d:
                java.lang.Object r0 = r5.L$0
                Qj.h r0 = (Qj.InterfaceC1833h) r0
                p020ai.r.b(r18)
                r2 = r0
                r0 = r18
                goto L99
            L68:
                p020ai.r.b(r18)
                java.lang.Object r0 = r5.L$0
                r10 = r0
                Qj.h r10 = (Qj.InterfaceC1833h) r10
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r0 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r2 = r5.this$0
                android.content.Context r2 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r2)
                com.apple.android.music.data.emoji.db.EmojiDatabase r0 = r0.get(r2)
                com.apple.android.music.data.emoji.db.dao.EmojiDao r0 = r0.emojiDao()
                java.util.List<java.lang.String> r2 = r5.$filteredEmojiNames
                r3 = r2
                java.util.List<java.lang.Integer> r2 = r5.$filteredGroupIds
                r4 = r3
                java.util.List<java.lang.Integer> r3 = r5.$filteredSubGroupIds
                r11 = r4
                java.lang.String r4 = r5.$combination
                r5.L$0 = r10
                r5.label = r1
                r1 = r11
                java.lang.Object r0 = r0.getEmojis(r1, r2, r3, r4, r5)
                if (r0 != r6) goto L98
                goto L10a
            L98:
                r2 = r10
            L99:
                r13 = r0
                java.util.List r13 = (java.util.List) r13
                com.apple.android.music.data.emoji.providermodel.EmojiResult r10 = new com.apple.android.music.data.emoji.providermodel.EmojiResult
                r14 = 3
                r15 = 0
                r11 = 0
                r12 = 0
                r10.<init>(r11, r12, r13, r14, r15)
                r5.L$0 = r2
                r5.L$1 = r13
                r5.L$2 = r10
                r5.label = r9
                java.lang.Object r0 = r2.emit(r10, r5)
                if (r0 != r6) goto Lb4
                goto L10a
            Lb4:
                r0 = r10
                r1 = r13
            Lb6:
                java.util.Iterator r1 = r1.iterator()
            Lba:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto L10b
                java.lang.Object r3 = r1.next()
                com.apple.android.music.data.emoji.db.entities.Emoji r3 = (com.apple.android.music.data.emoji.db.entities.Emoji) r3
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r4 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r9 = r5.this$0
                android.content.Context r9 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r9)
                com.apple.android.music.data.emoji.db.EmojiDatabase r4 = r4.get(r9)
                com.apple.android.music.data.emoji.db.dao.EmojiDao r4 = r4.emojiDao()
                long r9 = r3.getId()
                r5.L$0 = r2
                r5.L$1 = r0
                r5.L$2 = r1
                r5.L$3 = r3
                r5.label = r8
                java.lang.Object r4 = r4.getVariationsOfEmoji(r9, r5)
                if (r4 != r6) goto Leb
                goto L10a
            Leb:
                java.util.List r4 = (java.util.List) r4
                r9 = r4
                java.util.Collection r9 = (java.util.Collection) r9
                boolean r9 = r9.isEmpty()
                if (r9 != 0) goto Lba
                r3.setVariationList(r4)
                r5.L$0 = r2
                r5.L$1 = r0
                r5.L$2 = r1
                r3 = 0
                r5.L$3 = r3
                r5.label = r7
                java.lang.Object r3 = r2.emit(r0, r5)
                if (r3 != r6) goto Lba
            L10a:
                return r6
            L10b:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getRecentlyUsed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getRecentlyUsed$1", f = "EmojiRepositoryImpl.kt", l = {248, 250, 254, 256, 259}, m = "invokeSuspend")
    public static final class C35801 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        final /* synthetic */ com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl this$0;

        public C35801(com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35801> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getRecentlyUsed$1 r0 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getRecentlyUsed$1
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1 = r1.this$0
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getRecentlyUsed$1 r0 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35801) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.data.emoji.providermodel.EmojiResult> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.label
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L6a
                if (r1 == r6) goto L62
                if (r1 == r5) goto L59
                if (r1 == r4) goto L48
                if (r1 == r3) goto L30
                if (r1 != r2) goto L28
                java.lang.Object r1 = r13.L$2
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r4 = r13.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r4 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r4
                java.lang.Object r5 = r13.L$0
                Qj.h r5 = (Qj.InterfaceC1833h) r5
                p020ai.r.b(r14)
                r14 = r1
                r1 = r4
                goto Lde
            L28:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L30:
                java.lang.Object r1 = r13.L$3
                com.apple.android.music.data.emoji.db.entities.Emoji r1 = (com.apple.android.music.data.emoji.db.entities.Emoji) r1
                java.lang.Object r4 = r13.L$2
                java.util.Iterator r4 = (java.util.Iterator) r4
                java.lang.Object r5 = r13.L$1
                com.apple.android.music.data.emoji.providermodel.EmojiResult r5 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r5
                java.lang.Object r6 = r13.L$0
                Qj.h r6 = (Qj.InterfaceC1833h) r6
                p020ai.r.b(r14)
                r12 = r5
                r5 = r1
                r1 = r12
                goto L114
            L48:
                java.lang.Object r1 = r13.L$2
                com.apple.android.music.data.emoji.providermodel.EmojiResult r1 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r1
                java.lang.Object r4 = r13.L$1
                java.util.List r4 = (java.util.List) r4
                java.lang.Object r5 = r13.L$0
                Qj.h r5 = (Qj.InterfaceC1833h) r5
                p020ai.r.b(r14)
                goto Lda
            L59:
                java.lang.Object r1 = r13.L$0
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r14)
            L60:
                r5 = r1
                goto Lb5
            L62:
                java.lang.Object r1 = r13.L$0
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r14)
                goto L8e
            L6a:
                p020ai.r.b(r14)
                java.lang.Object r14 = r13.L$0
                r1 = r14
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r14 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r7 = r13.this$0
                android.content.Context r7 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r7)
                com.apple.android.music.data.emoji.db.EmojiDatabase r14 = r14.get(r7)
                com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao r14 = r14.emojiRecentlyUsedDao()
                r13.L$0 = r1
                r13.label = r6
                java.lang.Object r14 = r14.getAll(r13)
                if (r14 != r0) goto L8e
                goto L133
            L8e:
                java.util.List r14 = (java.util.List) r14
                r6 = r14
                java.util.Collection r6 = (java.util.Collection) r6
                boolean r6 = r6.isEmpty()
                if (r6 != 0) goto L137
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r6 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r7 = r13.this$0
                android.content.Context r7 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r7)
                com.apple.android.music.data.emoji.db.EmojiDatabase r6 = r6.get(r7)
                com.apple.android.music.data.emoji.db.dao.EmojiDao r6 = r6.emojiDao()
                r13.L$0 = r1
                r13.label = r5
                java.lang.Object r14 = r6.getEmojiByCodePoints(r14, r13)
                if (r14 != r0) goto L60
                goto L133
            Lb5:
                r9 = r14
                java.util.List r9 = (java.util.List) r9
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r14 = r13.this$0
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getTAG$p(r14)
                r9.size()
                com.apple.android.music.data.emoji.providermodel.EmojiResult r6 = new com.apple.android.music.data.emoji.providermodel.EmojiResult
                r10 = 3
                r11 = 0
                r7 = 0
                r8 = 0
                r6.<init>(r7, r8, r9, r10, r11)
                r13.L$0 = r5
                r13.L$1 = r9
                r13.L$2 = r6
                r13.label = r4
                java.lang.Object r14 = r5.emit(r6, r13)
                if (r14 != r0) goto Ld8
                goto L133
            Ld8:
                r1 = r6
                r4 = r9
            Lda:
                java.util.Iterator r14 = r4.iterator()
            Lde:
                boolean r4 = r14.hasNext()
                if (r4 == 0) goto L137
                java.lang.Object r4 = r14.next()
                com.apple.android.music.data.emoji.db.entities.Emoji r4 = (com.apple.android.music.data.emoji.db.entities.Emoji) r4
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r6 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r7 = r13.this$0
                android.content.Context r7 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r7)
                com.apple.android.music.data.emoji.db.EmojiDatabase r6 = r6.get(r7)
                com.apple.android.music.data.emoji.db.dao.EmojiDao r6 = r6.emojiDao()
                long r7 = r4.getId()
                r13.L$0 = r5
                r13.L$1 = r1
                r13.L$2 = r14
                r13.L$3 = r4
                r13.label = r3
                java.lang.Object r6 = r6.getVariationsOfEmoji(r7, r13)
                if (r6 != r0) goto L10f
                goto L133
            L10f:
                r12 = r4
                r4 = r14
                r14 = r6
                r6 = r5
                r5 = r12
            L114:
                java.util.List r14 = (java.util.List) r14
                r7 = r14
                java.util.Collection r7 = (java.util.Collection) r7
                boolean r7 = r7.isEmpty()
                if (r7 != 0) goto L134
                r5.setVariationList(r14)
                r13.L$0 = r6
                r13.L$1 = r1
                r13.L$2 = r4
                r14 = 0
                r13.L$3 = r14
                r13.label = r2
                java.lang.Object r14 = r6.emit(r1, r13)
                if (r14 != r0) goto L134
            L133:
                return r0
            L134:
                r14 = r4
                r5 = r6
                goto Lde
            L137:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$importEmojis$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl", f = "EmojiRepositoryImpl.kt", l = {282, 283}, m = "importEmojis")
    public static final class C35811 extends p150gi.c {
        java.lang.Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl this$0;

        public C35811(com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35811> r2) {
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
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.importEmojis(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$insertRecentlyUsed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$insertRecentlyUsed$1", f = "EmojiRepositoryImpl.kt", l = {225, 228, 232, 238, 240}, m = "invokeSuspend")
    public static final class C35821 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.String $codePoint;
        long J$0;
        int label;
        final /* synthetic */ com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl this$0;

        public C35821(com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35821> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$codePoint = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$insertRecentlyUsed$1 r2 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$insertRecentlyUsed$1
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r0 = r1.this$0
                java.lang.String r1 = r1.$codePoint
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$insertRecentlyUsed$1 r0 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35821) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
                r16 = this;
                r0 = r16
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 0
                r5 = 5
                r6 = 4
                r7 = 3
                r8 = 2
                r9 = 1
                if (r2 == 0) goto L41
                if (r2 == r9) goto L3b
                if (r2 == r8) goto L34
                if (r2 == r7) goto L2d
                if (r2 == r6) goto L28
                if (r2 != r5) goto L20
                p020ai.r.b(r17)
                r2 = r17
                goto L95
            L20:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L28:
                p020ai.r.b(r17)
                goto L131
            L2d:
                long r8 = r0.J$0
                p020ai.r.b(r17)
                goto L103
            L34:
                p020ai.r.b(r17)
                r2 = r17
                goto Ld1
            L3b:
                p020ai.r.b(r17)
                r2 = r17
                goto L65
            L41:
                p020ai.r.b(r17)
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r2 = r0.this$0
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getTAG$p(r2)
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r2 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r10 = r0.this$0
                android.content.Context r10 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r10)
                com.apple.android.music.data.emoji.db.EmojiDatabase r2 = r2.get(r10)
                com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao r2 = r2.emojiRecentlyUsedDao()
                java.lang.String r10 = r0.$codePoint
                r0.label = r9
                java.lang.Object r2 = r2.get(r10, r0)
                if (r2 != r1) goto L65
                goto L130
            L65:
                java.lang.String r2 = (java.lang.String) r2
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r9 = r0.this$0
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getTAG$p(r9)
                if (r2 == 0) goto Lb8
                int r2 = r2.length()
                if (r2 != 0) goto L75
                goto Lb8
            L75:
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r2 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r3 = r0.this$0
                android.content.Context r3 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r3)
                com.apple.android.music.data.emoji.db.EmojiDatabase r2 = r2.get(r3)
                com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao r2 = r2.emojiRecentlyUsedDao()
                java.lang.String r3 = r0.$codePoint
                long r6 = java.lang.System.currentTimeMillis()
                r0.label = r5
                java.lang.Object r2 = r2.update(r3, r6, r0)
                if (r2 != r1) goto L95
                goto L130
            L95:
                java.lang.Number r2 = (java.lang.Number) r2
                int r1 = r2.intValue()
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r0 = r0.this$0
                java.lang.String r0 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getTAG$p(r0)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "insertRecentlyUsed() update value is "
                r2.<init>(r3)
                r2.append(r1)
                java.lang.String r1 = r2.toString()
                int r0 = android.util.Log.d(r0, r1)
                Nj.K.c(r0)
                goto L131
            Lb8:
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r2 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r5 = r0.this$0
                android.content.Context r5 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r5)
                com.apple.android.music.data.emoji.db.EmojiDatabase r2 = r2.get(r5)
                com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao r2 = r2.emojiRecentlyUsedDao()
                r0.label = r8
                java.lang.Object r2 = r2.size(r0)
                if (r2 != r1) goto Ld1
                goto L130
            Ld1:
                java.lang.Number r2 = (java.lang.Number) r2
                long r8 = r2.longValue()
                r2 = 30
                long r10 = (long) r2
                long r8 = r8 - r10
                int r2 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                if (r2 < 0) goto L107
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r2 = r0.this$0
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getTAG$p(r2)
            Le4:
                int r2 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                if (r2 < 0) goto L107
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r2 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r5 = r0.this$0
                android.content.Context r5 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r5)
                com.apple.android.music.data.emoji.db.EmojiDatabase r2 = r2.get(r5)
                com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao r2 = r2.emojiRecentlyUsedDao()
                r0.J$0 = r8
                r0.label = r7
                java.lang.Object r2 = r2.deleteEarliestUsed(r0)
                if (r2 != r1) goto L103
                goto L130
            L103:
                r10 = -1
                long r8 = r8 + r10
                goto Le4
            L107:
                long r12 = java.lang.System.currentTimeMillis()
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r2 = r0.this$0
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getTAG$p(r2)
                com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r2 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r3 = r0.this$0
                android.content.Context r3 = com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.access$getContext$p(r3)
                com.apple.android.music.data.emoji.db.EmojiDatabase r2 = r2.get(r3)
                com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao r2 = r2.emojiRecentlyUsedDao()
                com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed r10 = new com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed
                java.lang.String r11 = r0.$codePoint
                r14 = r12
                r10.<init>(r11, r12, r14)
                r0.label = r6
                java.lang.Object r0 = r2.insert(r10, r0)
                if (r0 != r1) goto L131
            L130:
                return r1
            L131:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$isEmojiAvailableLocally$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl", f = "EmojiRepositoryImpl.kt", l = {267}, m = "isEmojiAvailableLocally")
    public static final class C35831 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl this$0;

        public C35831(com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35831> r2) {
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
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r2 = r1.this$0
                java.lang.Object r1 = r2.isEmojiAvailableLocally(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$isLastEmojiFetchComplete$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl", f = "EmojiRepositoryImpl.kt", l = {209}, m = "isLastEmojiFetchComplete")
    public static final class C35841 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl this$0;

        public C35841(com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35841> r2) {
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
                com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r2 = r1.this$0
                java.lang.Object r1 = r2.isLastEmojiFetchComplete(r1)
                return r1
        }
    }

    public EmojiRepositoryImpl(android.content.Context r2, com.apple.android.music.data.emoji.remote.EmojiCollector r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "emojiCollector"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.context = r2
            r1.emojiCollector = r3
            java.lang.String r2 = "EmojiRepositoryImpl"
            r1.TAG = r2
            java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
            r3 = 0
            r2.<init>(r3)
            r1.isFetchingRemoteEmoji = r2
            return
    }

    public /* synthetic */ EmojiRepositoryImpl(android.content.Context r1, com.apple.android.music.data.emoji.remote.EmojiCollector r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L9
            com.apple.android.music.data.emoji.remote.EmojiCollector r2 = new com.apple.android.music.data.emoji.remote.EmojiCollector
            r2.<init>(r1)
        L9:
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ java.lang.Object access$fetchEmoji(com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r0, boolean r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.fetchEmoji(r1, r2)
            return r0
    }

    public static final /* synthetic */ android.content.Context access$getContext$p(com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r0) {
            android.content.Context r0 = r0.context
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$p(com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r0) {
            java.lang.String r0 = r0.TAG
            return r0
    }

    private final java.lang.Object fetchEmoji(boolean r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r8 = this;
            boolean r0 = r10 instanceof com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$1 r0 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$1 r0 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L42
            if (r2 == r5) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            goto L32
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            p020ai.r.b(r10)
            goto La4
        L36:
            boolean r9 = r0.Z$0
            java.lang.Object r8 = r0.L$0
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r8 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl) r8
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            goto La4
        L40:
            r10 = move-exception
            goto L67
        L42:
            p020ai.r.b(r10)
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            kotlin.jvm.internal.B r2 = new kotlin.jvm.internal.B
            r2.<init>()
            com.apple.android.music.data.emoji.remote.EmojiCollector r6 = r8.emojiCollector     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            Qj.g r6 = r6.fetchData(r9)     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2 r7 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            r7.<init>(r2, r8, r10)     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            r0.L$0 = r8     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            r0.Z$0 = r9     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            r0.label = r5     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            java.lang.Object r8 = r6.collect(r7, r0)     // Catch: java.lang.Exception -> L40 java.util.concurrent.CancellationException -> La7
            if (r8 != r1) goto La4
            goto L9a
        L67:
            java.lang.String r2 = r8.TAG
            r10.getMessage()
            int r10 = r8.retryFetchEmojiCount
            r2 = 0
            if (r10 >= r4) goto L7f
            int r10 = r10 + r5
            r8.retryFetchEmojiCount = r10
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r8 = r8.fetchEmoji(r9, r0)
            if (r8 != r1) goto La4
            goto L9a
        L7f:
            java.lang.String r10 = r8.TAG
            if (r9 != 0) goto L9b
            com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r9 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
            android.content.Context r10 = r8.context
            r9.recreateDatabase(r10)
            java.util.concurrent.atomic.AtomicBoolean r9 = r8.isFetchingRemoteEmoji
            r10 = 0
            r9.compareAndSet(r5, r10)
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r8 = r8.importEmojis(r5, r0)
            if (r8 != r1) goto La4
        L9a:
            return r1
        L9b:
            java.lang.String r8 = "fetching emojis() crashed while loading from local asset."
            int r8 = android.util.Log.d(r10, r8)
            Nj.K.c(r8)
        La4:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        La7:
            r8 = move-exception
            throw r8
    }

    private final java.lang.String sanitizeQuery(java.lang.String r2) {
            r1 = this;
            if (r2 != 0) goto L5
            java.lang.String r1 = ""
            return r1
        L5:
            Gj.q r1 = Gj.q.LITERAL
            java.lang.String r0 = "option"
            kotlin.jvm.internal.l.g(r1, r0)
            int r1 = r1.a()
            r0 = r1 & 2
            if (r0 == 0) goto L16
            r1 = r1 | 64
        L16:
            java.lang.String r0 = "\""
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r0, r1)
            java.lang.String r0 = "compile(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            java.util.regex.Matcher r1 = r1.matcher(r2)
            java.lang.String r2 = "\"\""
            java.lang.String r1 = r1.replaceAll(r2)
            java.lang.String r2 = "replaceAll(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "\"*"
            r2.<init>(r0)
            r2.append(r1)
            java.lang.String r1 = "*\""
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toLowerCase(r2)
            java.lang.String r2 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public void ensureEmojiWorkerIsRunning() {
            r13 = this;
            androidx.work.impl.utils.h r0 = new androidx.work.impl.utils.h
            M5.s r0 = M5.s.NOT_REQUIRED
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            M5.s r3 = M5.s.CONNECTED
            java.lang.String r1 = "networkType"
            kotlin.jvm.internal.l.g(r3, r1)
            androidx.work.impl.utils.h r2 = new androidx.work.impl.utils.h
            r1 = 0
            r2.<init>(r1)
            java.util.Set r12 = p042bi.v.R0(r0)
            M5.e r1 = new M5.e
            r5 = 0
            r8 = -1
            r4 = 0
            r6 = 0
            r7 = 0
            r10 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r10, r12)
            M5.B$a r0 = new M5.B$a
            com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker$Companion r2 = com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.Companion
            long r3 = r2.getREPEAT_DOWNLOAD_DAYS()
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.DAYS
            java.lang.Class<com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker> r6 = com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.class
            r0.<init>(r6, r3, r5)
            U5.z r3 = r0.f12244b
            r3.f22178j = r1
            M5.E r0 = r0.a()
            M5.B r0 = (M5.B) r0
            android.content.Context r13 = r13.context
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.g(r13, r1)
            N5.Z r13 = N5.Z.f(r13)
            java.lang.String r1 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r13, r1)
            java.lang.String r1 = r2.getTAG()
            M5.i r2 = M5.EnumC1649i.KEEP
            r13.d(r1, r2, r0)
            return
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public Qj.InterfaceC1832g<com.apple.android.music.data.emoji.providermodel.EmojiResult> getEmojiGroups(java.lang.String[] r10, java.lang.Integer[] r11, boolean r12, boolean r13, java.lang.String r14) {
            r9 = this;
            java.lang.String r0 = "names"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "groupIds"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "combination"
            kotlin.jvm.internal.l.g(r14, r0)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r0 = r11.length
            r1 = 0
            r2 = r1
        L17:
            if (r2 >= r0) goto L27
            r3 = r11[r2]
            int r6 = r3.intValue()
            if (r6 == 0) goto L24
            r4.add(r3)
        L24:
            int r2 = r2 + 1
            goto L17
        L27:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            int r0 = r10.length
            r2 = r1
        L2e:
            if (r2 >= r0) goto L3e
            r3 = r10[r2]
            int r6 = r3.length()
            if (r6 <= 0) goto L3b
            r11.add(r3)
        L3b:
            int r2 = r2 + 1
            goto L2e
        L3e:
            java.util.ArrayList r3 = new java.util.ArrayList
            r10 = 10
            int r10 = p042bi.p.A(r11, r10)
            r3.<init>(r10)
            java.util.Iterator r10 = r11.iterator()
        L4d:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L61
            java.lang.Object r11 = r10.next()
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r11 = r9.sanitizeQuery(r11)
            r3.add(r11)
            goto L4d
        L61:
            java.lang.String[] r10 = new java.lang.String[r1]
            java.lang.Object[] r10 = r3.toArray(r10)
            java.lang.String r10 = java.util.Arrays.toString(r10)
            java.lang.String r11 = "toString(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            java.lang.Integer[] r10 = new java.lang.Integer[r1]
            java.lang.Object[] r10 = r4.toArray(r10)
            java.lang.String r10 = java.util.Arrays.toString(r10)
            kotlin.jvm.internal.l.f(r10, r11)
            boolean r10 = r3.isEmpty()
            if (r10 == 0) goto L99
            boolean r10 = r4.isEmpty()
            if (r10 == 0) goto L99
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$1 r1 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$1
            r6 = 0
            r2 = r9
            r3 = r12
            r4 = r13
            r5 = r14
            r1.<init>(r2, r3, r4, r5, r6)
            Qj.m0 r9 = new Qj.m0
            r9.<init>(r1)
            return r9
        L99:
            boolean r10 = r3.isEmpty()
            if (r10 == 0) goto Lb2
            boolean r10 = r4.isEmpty()
            if (r10 != 0) goto La6
            goto Lb2
        La6:
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$3 r9 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$3
            r10 = 0
            r9.<init>(r10)
            Qj.m0 r10 = new Qj.m0
            r10.<init>(r9)
            return r10
        Lb2:
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$2 r1 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiGroups$2
            r8 = 0
            r2 = r9
            r6 = r12
            r7 = r13
            r5 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            Qj.m0 r9 = new Qj.m0
            r9.<init>(r1)
            return r9
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public Qj.InterfaceC1832g<com.apple.android.music.data.emoji.providermodel.EmojiResult> getEmojiSubGroups(java.lang.String[] r10, java.lang.Integer[] r11, java.lang.Integer[] r12, boolean r13, java.lang.String r14) {
            r9 = this;
            java.lang.String r0 = "names"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "groupIds"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "subGroupIds"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "combination"
            kotlin.jvm.internal.l.g(r14, r0)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r0 = r11.length
            r1 = 0
            r2 = r1
        L1c:
            if (r2 >= r0) goto L2c
            r3 = r11[r2]
            int r5 = r3.intValue()
            if (r5 == 0) goto L29
            r4.add(r3)
        L29:
            int r2 = r2 + 1
            goto L1c
        L2c:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r11 = r12.length
            r0 = r1
        L33:
            if (r0 >= r11) goto L43
            r2 = r12[r0]
            int r3 = r2.intValue()
            if (r3 == 0) goto L40
            r5.add(r2)
        L40:
            int r0 = r0 + 1
            goto L33
        L43:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            int r12 = r10.length
            r0 = r1
        L4a:
            if (r0 >= r12) goto L5a
            r2 = r10[r0]
            int r3 = r2.length()
            if (r3 <= 0) goto L57
            r11.add(r2)
        L57:
            int r0 = r0 + 1
            goto L4a
        L5a:
            java.util.ArrayList r3 = new java.util.ArrayList
            r10 = 10
            int r10 = p042bi.p.A(r11, r10)
            r3.<init>(r10)
            java.util.Iterator r10 = r11.iterator()
        L69:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L7d
            java.lang.Object r11 = r10.next()
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r11 = r9.sanitizeQuery(r11)
            r3.add(r11)
            goto L69
        L7d:
            java.lang.String[] r10 = new java.lang.String[r1]
            java.lang.Object[] r10 = r3.toArray(r10)
            java.lang.String r10 = java.util.Arrays.toString(r10)
            java.lang.String r11 = "toString(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            java.lang.Integer[] r10 = new java.lang.Integer[r1]
            java.lang.Object[] r10 = r4.toArray(r10)
            java.lang.String r10 = java.util.Arrays.toString(r10)
            kotlin.jvm.internal.l.f(r10, r11)
            java.lang.Integer[] r10 = new java.lang.Integer[r1]
            java.lang.Object[] r10 = r5.toArray(r10)
            java.lang.String r10 = java.util.Arrays.toString(r10)
            kotlin.jvm.internal.l.f(r10, r11)
            boolean r10 = r3.isEmpty()
            if (r10 == 0) goto Lc4
            boolean r10 = r4.isEmpty()
            if (r10 == 0) goto Lc4
            boolean r10 = r5.isEmpty()
            if (r10 == 0) goto Lc4
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$1 r10 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$1
            r11 = 0
            r10.<init>(r9, r13, r11)
            Qj.m0 r9 = new Qj.m0
            r9.<init>(r10)
            return r9
        Lc4:
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$2 r1 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojiSubGroups$2
            r8 = 0
            r2 = r9
            r7 = r13
            r6 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            Qj.m0 r9 = new Qj.m0
            r9.<init>(r1)
            return r9
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public Qj.InterfaceC1832g<com.apple.android.music.data.emoji.providermodel.EmojiResult> getEmojis(java.lang.String[] r9, java.lang.Integer[] r10, java.lang.Integer[] r11, java.lang.String r12) {
            r8 = this;
            java.lang.String r0 = "names"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "groupIds"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "subGroupIds"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "combination"
            kotlin.jvm.internal.l.g(r12, r0)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r0 = r10.length
            r1 = 0
            r2 = r1
        L1c:
            if (r2 >= r0) goto L2c
            r3 = r10[r2]
            int r5 = r3.intValue()
            if (r5 == 0) goto L29
            r4.add(r3)
        L29:
            int r2 = r2 + 1
            goto L1c
        L2c:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r10 = r11.length
            r0 = r1
        L33:
            if (r0 >= r10) goto L43
            r2 = r11[r0]
            int r3 = r2.intValue()
            if (r3 == 0) goto L40
            r5.add(r2)
        L40:
            int r0 = r0 + 1
            goto L33
        L43:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            int r11 = r9.length
        L49:
            if (r1 >= r11) goto L59
            r0 = r9[r1]
            int r2 = r0.length()
            if (r2 <= 0) goto L56
            r10.add(r0)
        L56:
            int r1 = r1 + 1
            goto L49
        L59:
            java.util.ArrayList r3 = new java.util.ArrayList
            r9 = 10
            int r9 = p042bi.p.A(r10, r9)
            r3.<init>(r9)
            java.util.Iterator r9 = r10.iterator()
        L68:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L7c
            java.lang.Object r10 = r9.next()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r10 = r8.sanitizeQuery(r10)
            r3.add(r10)
            goto L68
        L7c:
            boolean r9 = r3.isEmpty()
            if (r9 == 0) goto L9a
            boolean r9 = r4.isEmpty()
            if (r9 == 0) goto L9a
            boolean r9 = r5.isEmpty()
            if (r9 == 0) goto L9a
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$1 r9 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$1
            r10 = 0
            r9.<init>(r8, r10)
            Qj.m0 r8 = new Qj.m0
            r8.<init>(r9)
            return r8
        L9a:
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$2 r1 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getEmojis$2
            r7 = 0
            r2 = r8
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            Qj.m0 r8 = new Qj.m0
            r8.<init>(r1)
            return r8
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public Qj.InterfaceC1832g<com.apple.android.music.data.emoji.providermodel.EmojiResult> getRecentlyUsed() {
            r2 = this;
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getRecentlyUsed$1 r0 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$getRecentlyUsed$1
            r1 = 0
            r0.<init>(r2, r1)
            Qj.m0 r2 = new Qj.m0
            r2.<init>(r0)
            return r2
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public java.lang.Object importEmojis(boolean r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            r7 = this;
            boolean r0 = r9 instanceof com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35811
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$importEmojis$1 r0 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35811) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$importEmojis$1 r0 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$importEmojis$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L43
            if (r2 == r5) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r7 = r0.L$0
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r7 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl) r7
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L2f
            goto L7d
        L2f:
            r8 = move-exception
            goto L85
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            boolean r8 = r0.Z$0
            java.lang.Object r7 = r0.L$0
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r7 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl) r7
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L2f
            goto L72
        L43:
            p020ai.r.b(r9)
            java.util.concurrent.atomic.AtomicBoolean r9 = r7.isFetchingRemoteEmoji
            boolean r9 = r9.getAndSet(r5)
            if (r9 == 0) goto L51
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L51:
            r7.retryFetchEmojiCount = r4
            ja.c r9 = p202ja.C5107c.f60731a     // Catch: java.lang.Throwable -> L2f
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L2f
            r0.Z$0 = r8     // Catch: java.lang.Throwable -> L2f
            r0.label = r5     // Catch: java.lang.Throwable -> L2f
            r9.getClass()     // Catch: java.lang.Throwable -> L2f
            ja.E0 r9 = p202ja.C5107c.f()     // Catch: java.lang.Throwable -> L2f
            java.lang.Boolean r2 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L2f
            O2.e$a<java.lang.Boolean> r6 = p202ja.C5107c.f60722R     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r9 = r9.g(r6, r2, r0)     // Catch: java.lang.Throwable -> L2f
            if (r9 != r1) goto L6d
            goto L6f
        L6d:
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2f
        L6f:
            if (r9 != r1) goto L72
            goto L7c
        L72:
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L2f
            r0.label = r3     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = r7.fetchEmoji(r8, r0)     // Catch: java.lang.Throwable -> L2f
            if (r8 != r1) goto L7d
        L7c:
            return r1
        L7d:
            java.util.concurrent.atomic.AtomicBoolean r7 = r7.isFetchingRemoteEmoji
            r7.compareAndSet(r5, r4)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L85:
            java.util.concurrent.atomic.AtomicBoolean r7 = r7.isFetchingRemoteEmoji
            r7.compareAndSet(r5, r4)
            throw r8
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public void insertRecentlyUsed(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "codePoint"
            kotlin.jvm.internal.l.g(r5, r0)
            Nj.L0 r0 = Gj.p.c()
            Uj.d r0 = Nj.H.a(r0)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$insertRecentlyUsed$1 r2 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$insertRecentlyUsed$1
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public java.lang.Object isEmojiAvailableLocally(kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
            r6 = this;
            boolean r0 = r7 instanceof com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35831
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$isEmojiAvailableLocally$1 r0 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35831) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$isEmojiAvailableLocally$1 r0 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$isEmojiAvailableLocally$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r6 = r0.L$0
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r6 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl) r6
            p020ai.r.b(r7)
            goto L4d
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p020ai.r.b(r7)
            com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r7 = com.apple.android.music.data.emoji.db.EmojiDatabase.Companion
            android.content.Context r2 = r6.context
            com.apple.android.music.data.emoji.db.EmojiDatabase r7 = r7.get(r2)
            com.apple.android.music.data.emoji.db.dao.EmojiDao r7 = r7.emojiDao()
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = r7.size(r0)
            if (r7 != r1) goto L4d
            return r1
        L4d:
            java.lang.Number r7 = (java.lang.Number) r7
            long r0 = r7.longValue()
            r4 = 0
            int r7 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r7 <= 0) goto L5a
            goto L5b
        L5a:
            r3 = 0
        L5b:
            java.lang.String r6 = r6.TAG
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r3)
            return r6
    }

    @Override // com.apple.android.music.data.emoji.repository.EmojiRepository
    public java.lang.Object isLastEmojiFetchComplete(kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35841
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$isLastEmojiFetchComplete$1 r0 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.C35841) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$isLastEmojiFetchComplete$1 r0 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$isLastEmojiFetchComplete$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.lang.Object r5 = r0.L$0
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r5 = (com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl) r5
            p020ai.r.b(r6)     // Catch: java.lang.Exception -> L56 java.util.concurrent.CancellationException -> L5d
            goto L4d
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            p020ai.r.b(r6)
            ja.c r6 = p202ja.C5107c.f60731a     // Catch: java.lang.Exception -> L56 java.util.concurrent.CancellationException -> L5d
            r0.L$0 = r5     // Catch: java.lang.Exception -> L56 java.util.concurrent.CancellationException -> L5d
            r0.label = r4     // Catch: java.lang.Exception -> L56 java.util.concurrent.CancellationException -> L5d
            r6.getClass()     // Catch: java.lang.Exception -> L56 java.util.concurrent.CancellationException -> L5d
            ja.E0 r6 = p202ja.C5107c.f()     // Catch: java.lang.Exception -> L56 java.util.concurrent.CancellationException -> L5d
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5107c.f60722R     // Catch: java.lang.Exception -> L56 java.util.concurrent.CancellationException -> L5d
            java.lang.Object r6 = r6.f(r2, r0)     // Catch: java.lang.Exception -> L56 java.util.concurrent.CancellationException -> L5d
            if (r6 != r1) goto L4d
            return r1
        L4d:
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Exception -> L56 java.util.concurrent.CancellationException -> L5d
            if (r6 == 0) goto L58
            boolean r3 = r6.booleanValue()     // Catch: java.lang.Exception -> L56 java.util.concurrent.CancellationException -> L5d
            goto L58
        L56:
            java.lang.String r5 = r5.TAG
        L58:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        L5d:
            r5 = move-exception
            throw r5
    }
}

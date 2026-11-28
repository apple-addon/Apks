package com.apple.android.music.data.emoji.db.dao;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\u0005\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H§@¢\u0006\u0004\b\u0005\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004H§@¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H§@¢\u0006\u0004\b\r\u0010\fJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0004H§@¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007H§@¢\u0006\u0004\b\u0013\u0010\nJ\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H§@¢\u0006\u0004\b\u0016\u0010\u0017JH\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00072\u0006\u0010\u001c\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0016\u0010\u001dJA\u0010\u001e\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00072\u0006\u0010\u001c\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ$\u0010\"\u001a\u00020\t2\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020 \"\u00020\u0002H§@¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0002H§@¢\u0006\u0004\b$\u0010\u0006J\u0010\u0010%\u001a\u00020\tH§@¢\u0006\u0004\b%\u0010\fJ\u0010\u0010&\u001a\u00020\tH§@¢\u0006\u0004\b&\u0010\fJ\u0010\u0010'\u001a\u00020\tH\u0096@¢\u0006\u0004\b'\u0010\fR\u0014\u0010*\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+À\u0006\u0003"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;", "", "Lcom/apple/android/music/data/emoji/db/entities/Emoji;", "emoji", "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "emojiList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "size", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllEmojis", "emojiId", "getVariationsOfEmoji", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "codePoints", "getEmojiByCodePoints", "Lp5/a;", "completeQuery", "getEmojis", "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "names", "", "groupIds", "subGroupIds", "combination", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildFinalQuery", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lp5/a;", "", "emojiGroup", "update", "([Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "deleteAllRecord", "resetAutoIncrementNumber", "deleteAll", "getTAG", "()Ljava/lang/String;", "TAG", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface EmojiDao {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static p316p5.a buildFinalQuery(com.apple.android.music.data.emoji.db.dao.EmojiDao r1, java.util.List<java.lang.String> r2, java.util.List<java.lang.Integer> r3, java.util.List<java.lang.Integer> r4, java.lang.String r5) {
                java.lang.String r0 = "names"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "groupIds"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "subGroupIds"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "combination"
                kotlin.jvm.internal.l.g(r5, r0)
                p5.a r1 = com.apple.android.music.data.emoji.db.dao.EmojiDao.access$buildFinalQuery$jd(r1, r2, r3, r4, r5)
                return r1
        }

        @java.lang.Deprecated
        public static java.lang.Object deleteAll(com.apple.android.music.data.emoji.db.dao.EmojiDao r0, kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
                java.lang.Object r0 = com.apple.android.music.data.emoji.db.dao.EmojiDao.access$deleteAll$jd(r0, r1)
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                if (r0 != r1) goto L9
                return r0
            L9:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @java.lang.Deprecated
        public static java.lang.Object getEmojis(com.apple.android.music.data.emoji.db.dao.EmojiDao r0, java.util.List<java.lang.String> r1, java.util.List<java.lang.Integer> r2, java.util.List<java.lang.Integer> r3, java.lang.String r4, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji>> r5) {
                java.lang.Object r0 = com.apple.android.music.data.emoji.db.dao.EmojiDao.access$getEmojis$jd(r0, r1, r2, r3, r4, r5)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.db.dao.EmojiDao$deleteAll$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.data.emoji.db.dao.EmojiDao", f = "EmojiDao.kt", l = {99, 100}, m = "deleteAll$suspendImpl")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.data.emoji.db.dao.EmojiDao this$0;

        public AnonymousClass1(com.apple.android.music.data.emoji.db.dao.EmojiDao r1, kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.db.dao.EmojiDao.AnonymousClass1> r2) {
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
                com.apple.android.music.data.emoji.db.dao.EmojiDao r2 = r1.this$0
                java.lang.Object r1 = com.apple.android.music.data.emoji.db.dao.EmojiDao.deleteAll$suspendImpl(r2, r1)
                return r1
        }
    }

    static /* synthetic */ java.lang.CharSequence a(java.lang.String r0) {
            java.lang.CharSequence r0 = buildFinalQuery$lambda$0(r0)
            return r0
    }

    static /* synthetic */ p316p5.a access$buildFinalQuery$jd(com.apple.android.music.data.emoji.db.dao.EmojiDao r0, java.util.List r1, java.util.List r2, java.util.List r3, java.lang.String r4) {
            p5.a r0 = super.buildFinalQuery(r1, r2, r3, r4)
            return r0
    }

    static /* synthetic */ java.lang.Object access$deleteAll$jd(com.apple.android.music.data.emoji.db.dao.EmojiDao r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = super.deleteAll(r1)
            return r0
    }

    static /* synthetic */ java.lang.Object access$getEmojis$jd(com.apple.android.music.data.emoji.db.dao.EmojiDao r0, java.util.List r1, java.util.List r2, java.util.List r3, java.lang.String r4, kotlin.coroutines.Continuation r5) {
            java.lang.Object r0 = super.getEmojis(r1, r2, r3, r4, r5)
            return r0
    }

    static /* synthetic */ java.lang.CharSequence b(int r0) {
            java.lang.CharSequence r0 = buildFinalQuery$lambda$2(r0)
            return r0
    }

    private static java.lang.CharSequence buildFinalQuery$lambda$0(java.lang.String r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            return r1
    }

    private static java.lang.CharSequence buildFinalQuery$lambda$1(int r0) {
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
    }

    private static java.lang.CharSequence buildFinalQuery$lambda$2(int r0) {
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
    }

    static /* synthetic */ java.lang.CharSequence c(int r0) {
            java.lang.CharSequence r0 = buildFinalQuery$lambda$1(r0)
            return r0
    }

    static java.lang.Object deleteAll$suspendImpl(com.apple.android.music.data.emoji.db.dao.EmojiDao r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            boolean r0 = r6 instanceof com.apple.android.music.data.emoji.db.dao.EmojiDao.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.data.emoji.db.dao.EmojiDao$deleteAll$1 r0 = (com.apple.android.music.data.emoji.db.dao.EmojiDao.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.data.emoji.db.dao.EmojiDao$deleteAll$1 r0 = new com.apple.android.music.data.emoji.db.dao.EmojiDao$deleteAll$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r6)
            goto L54
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            java.lang.Object r5 = r0.L$0
            com.apple.android.music.data.emoji.db.dao.EmojiDao r5 = (com.apple.android.music.data.emoji.db.dao.EmojiDao) r5
            p020ai.r.b(r6)
            goto L48
        L3a:
            p020ai.r.b(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r5.deleteAllRecord(r0)
            if (r6 != r1) goto L48
            goto L53
        L48:
            r6 = 0
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r5 = r5.resetAutoIncrementNumber(r0)
            if (r5 != r1) goto L54
        L53:
            return r1
        L54:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }

    static java.lang.Object getEmojis$suspendImpl(com.apple.android.music.data.emoji.db.dao.EmojiDao r1, java.util.List<java.lang.String> r2, java.util.List<java.lang.Integer> r3, java.util.List<java.lang.Integer> r4, java.lang.String r5, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji>> r6) {
            r1.getTAG()
            p5.a r0 = r1.buildFinalQuery(r2, r3, r4, r5)
            java.lang.String r0 = r0.f68095a
            p5.a r2 = r1.buildFinalQuery(r2, r3, r4, r5)
            java.lang.Object r1 = r1.getEmojis(r2, r6)
            return r1
    }

    private default java.lang.String getTAG() {
            r0 = this;
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            return r0
    }

    default p316p5.a buildFinalQuery(java.util.List<java.lang.String> r9, java.util.List<java.lang.Integer> r10, java.util.List<java.lang.Integer> r11, java.lang.String r12) {
            r8 = this;
            java.lang.String r8 = "names"
            kotlin.jvm.internal.l.g(r9, r8)
            java.lang.String r8 = "groupIds"
            kotlin.jvm.internal.l.g(r10, r8)
            java.lang.String r8 = "subGroupIds"
            kotlin.jvm.internal.l.g(r11, r8)
            java.lang.String r8 = "combination"
            kotlin.jvm.internal.l.g(r12, r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "SELECT * FROM emoji JOIN emoji_fts ON emoji.id==emoji_fts.rowid WHERE emoji.variation_of_emoji_id = 0"
            r8.<init>(r0)
            r0 = r9
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L41
            java.lang.String r1 = " AND emoji_fts MATCH"
            r8.append(r1)
            r2 = r9
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            Nj.B r6 = new Nj.B
            r9 = 4
            r6.<init>(r9)
            java.lang.String r4 = " '("
            java.lang.String r5 = ")' "
            java.lang.String r3 = " OR "
            r7 = 24
            java.lang.String r9 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
            r8.append(r9)
        L41:
            boolean r9 = r0.isEmpty()
            if (r9 != 0) goto L53
            r9 = r10
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L53
            r8.append(r12)
        L53:
            r9 = r10
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r1 = r9.isEmpty()
            if (r1 != 0) goto L82
            r2 = r10
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            K.Z0 r6 = new K.Z0
            r10 = 2
            r6.<init>(r10)
            java.lang.String r4 = "("
            java.lang.String r5 = ") "
            java.lang.String r3 = ","
            r7 = 24
            java.lang.String r10 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = " AND emoji.emoji_group_id IN "
            r1.<init>(r2)
            r1.append(r10)
            java.lang.String r10 = r1.toString()
            r8.append(r10)
        L82:
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L95
            r9 = r11
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L95
            r8.append(r12)
            goto La7
        L95:
            boolean r9 = r0.isEmpty()
            if (r9 != 0) goto La7
            r9 = r11
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto La7
            r8.append(r12)
        La7:
            r9 = r11
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto Ld6
            r0 = r11
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            com.apple.android.music.collection.mediaapi.fragment.h0 r4 = new com.apple.android.music.collection.mediaapi.fragment.h0
            r9 = 1
            r4.<init>(r9)
            java.lang.String r2 = "("
            java.lang.String r3 = ") "
            java.lang.String r1 = ","
            r5 = 24
            java.lang.String r9 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = " AND emoji.emoji_subgroup_id IN "
            r10.<init>(r11)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r8.append(r9)
        Ld6:
            p5.a r9 = new p5.a
            java.lang.String r8 = r8.toString()
            java.lang.String r10 = "toString(...)"
            kotlin.jvm.internal.l.f(r8, r10)
            java.lang.CharSequence r8 = Gj.A.k0(r8)
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            return r9
    }

    java.lang.Object delete(com.apple.android.music.data.emoji.db.entities.Emoji r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2);

    default java.lang.Object deleteAll(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            java.lang.Object r0 = deleteAll$suspendImpl(r0, r1)
            return r0
    }

    java.lang.Object deleteAllRecord(kotlin.coroutines.Continuation<? super kotlin.Unit> r1);

    java.lang.Object getAllEmojis(kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji>> r1);

    java.lang.Object getEmojiByCodePoints(java.util.List<java.lang.String> r1, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji>> r2);

    default java.lang.Object getEmojis(java.util.List<java.lang.String> r1, java.util.List<java.lang.Integer> r2, java.util.List<java.lang.Integer> r3, java.lang.String r4, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji>> r5) {
            r0 = this;
            java.lang.Object r0 = getEmojis$suspendImpl(r0, r1, r2, r3, r4, r5)
            return r0
    }

    java.lang.Object getEmojis(p316p5.a r1, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji>> r2);

    java.lang.Object getVariationsOfEmoji(long r1, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji>> r3);

    java.lang.Object insert(com.apple.android.music.data.emoji.db.entities.Emoji r1, kotlin.coroutines.Continuation<? super java.lang.Long> r2);

    java.lang.Object insert(java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2);

    java.lang.Object resetAutoIncrementNumber(kotlin.coroutines.Continuation<? super kotlin.Unit> r1);

    java.lang.Object size(kotlin.coroutines.Continuation<? super java.lang.Long> r1);

    java.lang.Object update(com.apple.android.music.data.emoji.db.entities.Emoji[] r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2);
}

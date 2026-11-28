package com.apple.android.music.data.emoji.db.dao;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0011\bg\u0018\u00002\u00020\u0001JA\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u000f\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H§@¢\u0006\u0004\b\u000f\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H§@¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u0010\u0016\u001a\u00020\tH§@¢\u0006\u0004\b\u0017\u0010\u0018JH\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u0017\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0012H§@¢\u0006\u0004\b\u001d\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\u0012H§@¢\u0006\u0004\b\u001e\u0010\u0015J\u0010\u0010\u001f\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u001f\u0010\u0015R\u0014\u0010\"\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;", "", "", "", "names", "", "groupIds", "subGroupIds", "combination", "Lp5/a;", "buildFinalQuery", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lp5/a;", "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;", "emojiSubGroup", "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emojiSubGroupList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllSubGroups", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeQuery", "getSubGroups", "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;)V", "delete", "deleteAllRecord", "resetAutoIncrementNumber", "deleteAll", "getTAG", "()Ljava/lang/String;", "TAG", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface EmojiSubGroupDao {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static java.lang.Object deleteAll(com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r0, kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
                java.lang.Object r0 = com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao.access$deleteAll$jd(r0, r1)
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                if (r0 != r1) goto L9
                return r0
            L9:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @java.lang.Deprecated
        public static java.lang.Object getSubGroups(com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r0, java.util.List<java.lang.String> r1, java.util.List<java.lang.Integer> r2, java.util.List<java.lang.Integer> r3, java.lang.String r4, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup>> r5) {
                java.lang.Object r0 = com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao.access$getSubGroups$jd(r0, r1, r2, r3, r4, r5)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao$deleteAll$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao", f = "EmojiSubGroupDao.kt", l = {74, 75}, m = "deleteAll$suspendImpl")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao this$0;

        public AnonymousClass1(com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r1, kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao.AnonymousClass1> r2) {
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
                com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r2 = r1.this$0
                java.lang.Object r1 = com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao.deleteAll$suspendImpl(r2, r1)
                return r1
        }
    }

    static /* synthetic */ java.lang.CharSequence a(int r0) {
            java.lang.CharSequence r0 = buildFinalQuery$lambda$2(r0)
            return r0
    }

    static /* synthetic */ java.lang.Object access$deleteAll$jd(com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = super.deleteAll(r1)
            return r0
    }

    static /* synthetic */ java.lang.Object access$getSubGroups$jd(com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r0, java.util.List r1, java.util.List r2, java.util.List r3, java.lang.String r4, kotlin.coroutines.Continuation r5) {
            java.lang.Object r0 = super.getSubGroups(r1, r2, r3, r4, r5)
            return r0
    }

    static /* synthetic */ java.lang.CharSequence b(java.lang.String r0) {
            java.lang.CharSequence r0 = buildFinalQuery$lambda$0(r0)
            return r0
    }

    private default p316p5.a buildFinalQuery(java.util.List<java.lang.String> r10, java.util.List<java.lang.Integer> r11, java.util.List<java.lang.Integer> r12, java.lang.String r13) {
            r9 = this;
            r9 = r10
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r0 = r9.isEmpty()
            java.lang.String r1 = "SELECT * FROM emoji_sub_group WHERE"
            if (r0 != 0) goto L24
            r2 = r10
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            Sb.A2 r6 = new Sb.A2
            r10 = 3
            r6.<init>(r10)
            java.lang.String r4 = " ( "
            java.lang.String r5 = ")"
            java.lang.String r3 = " OR "
            r7 = 24
            java.lang.String r10 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
            java.lang.String r1 = A.b.e(r1, r10)
        L24:
            boolean r10 = r9.isEmpty()
            java.lang.String r0 = " "
            if (r10 != 0) goto L39
            r10 = r11
            java.util.Collection r10 = (java.util.Collection) r10
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto L39
            java.lang.String r1 = I3.C1283d.d(r1, r0, r13, r0)
        L39:
            r10 = r11
            java.util.Collection r10 = (java.util.Collection) r10
            boolean r2 = r10.isEmpty()
            if (r2 != 0) goto L5d
            r3 = r11
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            E7.b r7 = new E7.b
            r11 = 3
            r7.<init>(r11)
            java.lang.String r5 = "("
            java.lang.String r6 = ")"
            java.lang.String r4 = ","
            r8 = 24
            java.lang.String r11 = p042bi.v.j0(r3, r4, r5, r6, r7, r8)
            java.lang.String r2 = " emoji_group_id IN "
            java.lang.String r1 = J3.C1334e.a(r1, r2, r11)
        L5d:
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto L70
            r10 = r12
            java.util.Collection r10 = (java.util.Collection) r10
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto L70
            java.lang.String r1 = I3.C1283d.d(r1, r0, r13, r0)
        L70:
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L83
            r9 = r12
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L83
            java.lang.String r1 = I3.C1283d.d(r1, r0, r13, r0)
        L83:
            r9 = r12
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto La7
            r2 = r12
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            O.d r6 = new O.d
            r9 = 5
            r6.<init>(r9)
            java.lang.String r4 = "("
            java.lang.String r5 = ")"
            java.lang.String r3 = ","
            r7 = 24
            java.lang.String r9 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
            java.lang.String r10 = " id IN "
            java.lang.String r1 = J3.C1334e.a(r1, r10, r9)
        La7:
            p5.a r9 = new p5.a
            r9.<init>(r1)
            return r9
    }

    private static java.lang.CharSequence buildFinalQuery$lambda$0(java.lang.String r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "name LIKE "
            java.lang.String r1 = r0.concat(r1)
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

    static java.lang.Object deleteAll$suspendImpl(com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            boolean r0 = r6 instanceof com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao$deleteAll$1 r0 = (com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao$deleteAll$1 r0 = new com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao$deleteAll$1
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
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r5 = (com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao) r5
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

    static java.lang.Object getSubGroups$suspendImpl(com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r1, java.util.List<java.lang.String> r2, java.util.List<java.lang.Integer> r3, java.util.List<java.lang.Integer> r4, java.lang.String r5, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup>> r6) {
            r1.getTAG()
            p5.a r0 = r1.buildFinalQuery(r2, r3, r4, r5)
            java.lang.String r0 = r0.f68095a
            p5.a r2 = r1.buildFinalQuery(r2, r3, r4, r5)
            java.lang.Object r1 = r1.getSubGroups(r2, r6)
            return r1
    }

    private default java.lang.String getTAG() {
            r0 = this;
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            return r0
    }

    void delete(com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r1);

    default java.lang.Object deleteAll(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            java.lang.Object r0 = deleteAll$suspendImpl(r0, r1)
            return r0
    }

    java.lang.Object deleteAllRecord(kotlin.coroutines.Continuation<? super kotlin.Unit> r1);

    java.lang.Object getAllSubGroups(kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup>> r1);

    default java.lang.Object getSubGroups(java.util.List<java.lang.String> r1, java.util.List<java.lang.Integer> r2, java.util.List<java.lang.Integer> r3, java.lang.String r4, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup>> r5) {
            r0 = this;
            java.lang.Object r0 = getSubGroups$suspendImpl(r0, r1, r2, r3, r4, r5)
            return r0
    }

    java.lang.Object getSubGroups(p316p5.a r1, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup>> r2);

    java.lang.Object insert(com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r1, kotlin.coroutines.Continuation<? super java.lang.Long> r2);

    java.lang.Object insert(java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2);

    java.lang.Object resetAutoIncrementNumber(kotlin.coroutines.Continuation<? super kotlin.Unit> r1);

    void update(com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r1);
}

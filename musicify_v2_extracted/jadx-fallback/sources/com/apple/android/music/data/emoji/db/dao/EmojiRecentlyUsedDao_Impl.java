package com.apple.android.music.data.emoji.db.dao;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0096@¢\u0006\u0004\b\u000f\u0010\fJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u0018\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;", "Landroidx/room/w;", "__db", "<init>", "(Landroidx/room/w;)V", "Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;", "recentlyUsed", "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "size", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "getAll", "codePoint", "get", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentTimeInMillis", "", "update", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "deleteEarliestUsed", "Landroidx/room/w;", "Landroidx/room/f;", "__insertAdapterOfEmojiRecentlyUsed", "Landroidx/room/f;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiRecentlyUsedDao_Impl implements com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao {
    public static final int $stable = 0;
    public static final com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl.Companion Companion = null;
    private final androidx.room.w __db;
    private final androidx.room.AbstractC2972f<com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed> __insertAdapterOfEmojiRecentlyUsed;


    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl$Companion;", "", "<init>", "()V", "", "Lvi/d;", "getRequiredConverters", "()Ljava/util/List;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final java.util.List<p445vi.d<?>> getRequiredConverters() {
                r0 = this;
                bi.x r0 = p042bi.x.f36258a
                return r0
        }
    }

    static {
            com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl$Companion r0 = new com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl.Companion = r0
            r0 = 8
            com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl.$stable = r0
            return
    }

    public EmojiRecentlyUsedDao_Impl(androidx.room.w r2) {
            r1 = this;
            java.lang.String r0 = "__db"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.__db = r2
            com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl$1 r2 = new com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl$1
            r2.<init>()
            r1.__insertAdapterOfEmojiRecentlyUsed = r2
            return
    }

    public static /* synthetic */ kotlin.Unit a(p295o5.a r1) {
            java.lang.String r0 = "DELETE FROM emoji_recently_used WHERE emoji_code_point = (SELECT emoji_code_point FROM emoji_recently_used WHERE last_time_used_in_millis = (SELECT MIN(last_time_used_in_millis) FROM emoji_recently_used))"
            kotlin.Unit r1 = deleteEarliestUsed$lambda$5(r0, r1)
            return r1
    }

    public static /* synthetic */ long b(com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl r0, com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed r1, p295o5.a r2) {
            long r0 = insert$lambda$0(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ int c(java.lang.String r1, long r2, p295o5.a r4) {
            java.lang.String r0 = "UPDATE emoji_recently_used SET last_time_used_in_millis = ? WHERE emoji_code_point = ? "
            int r1 = update$lambda$4(r0, r2, r1, r4)
            return r1
    }

    public static /* synthetic */ java.lang.String d(java.lang.String r1, p295o5.a r2) {
            java.lang.String r0 = "SELECT  emoji_code_point FROM emoji_recently_used WHERE emoji_code_point = ?"
            java.lang.String r1 = get$lambda$3(r0, r1, r2)
            return r1
    }

    private static final kotlin.Unit deleteEarliestUsed$lambda$5(java.lang.String r1, p295o5.a r2) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r2, r0)
            o5.c r1 = r2.J0(r1)
            r1.H0()     // Catch: java.lang.Throwable -> L12
            r1.close()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L12:
            r2 = move-exception
            r1.close()
            throw r2
    }

    public static /* synthetic */ java.util.List e(p295o5.a r1) {
            java.lang.String r0 = "SELECT emoji_code_point FROM emoji_recently_used ORDER BY last_time_used_in_millis DESC"
            java.util.List r1 = getAll$lambda$2(r0, r1)
            return r1
    }

    public static /* synthetic */ long f(p295o5.a r2) {
            java.lang.String r0 = "SELECT COUNT(*) FROM emoji_recently_used"
            long r0 = size$lambda$1(r0, r2)
            return r0
    }

    private static final java.lang.String get$lambda$3(java.lang.String r1, java.lang.String r2, p295o5.a r3) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            o5.c r1 = r3.J0(r1)
            r3 = 1
            r1.J(r3, r2)     // Catch: java.lang.Throwable -> L21
            boolean r2 = r1.H0()     // Catch: java.lang.Throwable -> L21
            r3 = 0
            if (r2 == 0) goto L23
            r2 = 0
            boolean r0 = r1.N(r2)     // Catch: java.lang.Throwable -> L21
            if (r0 == 0) goto L1c
            goto L23
        L1c:
            java.lang.String r3 = r1.y0(r2)     // Catch: java.lang.Throwable -> L21
            goto L23
        L21:
            r2 = move-exception
            goto L27
        L23:
            r1.close()
            return r3
        L27:
            r1.close()
            throw r2
    }

    private static final java.util.List getAll$lambda$2(java.lang.String r1, p295o5.a r2) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r2, r0)
            o5.c r1 = r2.J0(r1)
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1d
            r2.<init>()     // Catch: java.lang.Throwable -> L1d
        Le:
            boolean r0 = r1.H0()     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1f
            r0 = 0
            java.lang.String r0 = r1.y0(r0)     // Catch: java.lang.Throwable -> L1d
            r2.add(r0)     // Catch: java.lang.Throwable -> L1d
            goto Le
        L1d:
            r2 = move-exception
            goto L23
        L1f:
            r1.close()
            return r2
        L23:
            r1.close()
            throw r2
    }

    private static final long insert$lambda$0(com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl r1, com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed r2, p295o5.a r3) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.room.f<com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed> r1 = r1.__insertAdapterOfEmojiRecentlyUsed
            long r1 = r1.insertAndReturnId(r3, r2)
            return r1
    }

    private static final long size$lambda$1(java.lang.String r2, p295o5.a r3) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            o5.c r2 = r3.J0(r2)
            boolean r3 = r2.H0()     // Catch: java.lang.Throwable -> L15
            if (r3 == 0) goto L17
            r3 = 0
            long r0 = r2.n0(r3)     // Catch: java.lang.Throwable -> L15
            goto L19
        L15:
            r3 = move-exception
            goto L1d
        L17:
            r0 = 0
        L19:
            r2.close()
            return r0
        L1d:
            r2.close()
            throw r3
    }

    private static final int update$lambda$4(java.lang.String r1, long r2, java.lang.String r4, p295o5.a r5) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r5, r0)
            o5.c r1 = r5.J0(r1)
            r0 = 1
            r1.y(r0, r2)     // Catch: java.lang.Throwable -> L1c
            r2 = 2
            r1.J(r2, r4)     // Catch: java.lang.Throwable -> L1c
            r1.H0()     // Catch: java.lang.Throwable -> L1c
            int r2 = D0.n.g(r5)     // Catch: java.lang.Throwable -> L1c
            r1.close()
            return r2
        L1c:
            r2 = move-exception
            r1.close()
            throw r2
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao
    public java.lang.Object deleteEarliestUsed(kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r3 = this;
            androidx.room.w r3 = r3.__db
            Ck.J r0 = new Ck.J
            r1 = 6
            r0.<init>(r1)
            r1 = 0
            r2 = 1
            java.lang.Object r3 = p423ue.a.k(r3, r4, r0, r1, r2)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao
    public java.lang.Object get(java.lang.String r3, kotlin.coroutines.Continuation<? super java.lang.String> r4) {
            r2 = this;
            androidx.room.w r2 = r2.__db
            Gj.l r0 = new Gj.l
            r1 = 5
            r0.<init>(r3, r1)
            r3 = 1
            r1 = 0
            java.lang.Object r2 = p423ue.a.k(r2, r4, r0, r3, r1)
            return r2
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao
    public java.lang.Object getAll(kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r4) {
            r3 = this;
            androidx.room.w r3 = r3.__db
            K.o r0 = new K.o
            r1 = 6
            r0.<init>(r1)
            r1 = 1
            r2 = 0
            java.lang.Object r3 = p423ue.a.k(r3, r4, r0, r1, r2)
            return r3
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao
    public java.lang.Object insert(com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed r4, kotlin.coroutines.Continuation<? super java.lang.Long> r5) {
            r3 = this;
            androidx.room.w r0 = r3.__db
            com.apple.android.music.data.emoji.db.dao.b r1 = new com.apple.android.music.data.emoji.db.dao.b
            r2 = 0
            r1.<init>(r3, r2, r4)
            r3 = 0
            r4 = 1
            java.lang.Object r3 = p423ue.a.k(r0, r5, r1, r3, r4)
            return r3
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao
    public java.lang.Object size(kotlin.coroutines.Continuation<? super java.lang.Long> r4) {
            r3 = this;
            androidx.room.w r3 = r3.__db
            Sa.T r0 = new Sa.T
            r1 = 6
            r0.<init>(r1)
            r1 = 1
            r2 = 0
            java.lang.Object r3 = p423ue.a.k(r3, r4, r0, r1, r2)
            return r3
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao
    public java.lang.Object update(java.lang.String r2, long r3, kotlin.coroutines.Continuation<? super java.lang.Integer> r5) {
            r1 = this;
            androidx.room.w r1 = r1.__db
            com.apple.android.music.data.emoji.db.dao.c r0 = new com.apple.android.music.data.emoji.db.dao.c
            r0.<init>(r3, r2)
            r2 = 0
            r3 = 1
            java.lang.Object r1 = p423ue.a.k(r1, r5, r0, r2, r3)
            return r1
    }
}

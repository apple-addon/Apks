package com.apple.android.music.data.emoji.db.dao;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\r\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\r\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0013\u0010\u000eJ$\u0010\u0015\u001a\u00020\u00112\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0014\"\u00020\bH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u001a\u0010\u0018J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010%¨\u0006("}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;", "Landroidx/room/w;", "__db", "<init>", "(Landroidx/room/w;)V", "Lo5/c;", "statement", "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;", "__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiGroup", "(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;", "emojiGroup", "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "emojiGroupList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "", "update", "([Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllGroups", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAllRecord", "resetAutoIncrementNumber", "Lp5/a;", "completeQuery", "getGroups", "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/w;", "Landroidx/room/f;", "__insertAdapterOfEmojiGroup", "Landroidx/room/f;", "Landroidx/room/e;", "__deleteAdapterOfEmojiGroup", "Landroidx/room/e;", "__updateAdapterOfEmojiGroup", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiGroupDao_Impl implements com.apple.android.music.data.emoji.db.dao.EmojiGroupDao {
    public static final int $stable = 0;
    public static final com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.Companion Companion = null;
    private final androidx.room.w __db;
    private final androidx.room.AbstractC2971e<com.apple.android.music.data.emoji.db.entities.EmojiGroup> __deleteAdapterOfEmojiGroup;
    private final androidx.room.AbstractC2972f<com.apple.android.music.data.emoji.db.entities.EmojiGroup> __insertAdapterOfEmojiGroup;
    private final androidx.room.AbstractC2971e<com.apple.android.music.data.emoji.db.entities.EmojiGroup> __updateAdapterOfEmojiGroup;




    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl$Companion;", "", "<init>", "()V", "", "Lvi/d;", "getRequiredConverters", "()Ljava/util/List;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl$Companion r0 = new com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.Companion = r0
            r0 = 8
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.$stable = r0
            return
    }

    public EmojiGroupDao_Impl(androidx.room.w r2) {
            r1 = this;
            java.lang.String r0 = "__db"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.__db = r2
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl$1 r2 = new com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl$1
            r2.<init>()
            r1.__insertAdapterOfEmojiGroup = r2
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl$2 r2 = new com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl$2
            r2.<init>()
            r1.__deleteAdapterOfEmojiGroup = r2
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl$3 r2 = new com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl$3
            r2.<init>()
            r1.__updateAdapterOfEmojiGroup = r2
            return
    }

    private final com.apple.android.music.data.emoji.db.entities.EmojiGroup __entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiGroup(p295o5.c r9) {
            r8 = this;
            java.lang.String r8 = "id"
            int r8 = Bi.e.e(r9, r8)
            java.lang.String r0 = "name"
            int r0 = Bi.e.e(r9, r0)
            r1 = -1
            if (r8 != r1) goto L12
            r8 = 0
        L10:
            r3 = r8
            goto L18
        L12:
            long r2 = r9.n0(r8)
            int r8 = (int) r2
            goto L10
        L18:
            if (r0 == r1) goto L27
            java.lang.String r4 = r9.y0(r0)
            com.apple.android.music.data.emoji.db.entities.EmojiGroup r2 = new com.apple.android.music.data.emoji.db.entities.EmojiGroup
            r6 = 4
            r7 = 0
            r5 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        L27:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Missing value for a NON-NULL column 'name', found NULL value instead."
            r8.<init>(r9)
            throw r8
    }

    public static /* synthetic */ kotlin.Unit c(com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r0, com.apple.android.music.data.emoji.db.entities.EmojiGroup[] r1, p295o5.a r2) {
            kotlin.Unit r0 = update$lambda$3(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r0, com.apple.android.music.data.emoji.db.entities.EmojiGroup r1, p295o5.a r2) {
            kotlin.Unit r0 = delete$lambda$2(r0, r1, r2)
            return r0
    }

    private static final kotlin.Unit delete$lambda$2(com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r1, com.apple.android.music.data.emoji.db.entities.EmojiGroup r2, p295o5.a r3) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.room.e<com.apple.android.music.data.emoji.db.entities.EmojiGroup> r1 = r1.__deleteAdapterOfEmojiGroup
            r1.handle(r3, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit deleteAllRecord$lambda$5(java.lang.String r1, p295o5.a r2) {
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

    public static /* synthetic */ kotlin.Unit e(p295o5.a r1) {
            java.lang.String r0 = "DELETE FROM sqlite_sequence WHERE name='emoji_group'"
            kotlin.Unit r1 = resetAutoIncrementNumber$lambda$6(r0, r1)
            return r1
    }

    public static /* synthetic */ java.util.List f(java.lang.String r0, androidx.room.z r1, com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r2, p295o5.a r3) {
            java.util.List r0 = getGroups$lambda$7(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ kotlin.Unit g(p295o5.a r1) {
            java.lang.String r0 = "DELETE FROM emoji_group"
            kotlin.Unit r1 = deleteAllRecord$lambda$5(r0, r1)
            return r1
    }

    private static final java.util.List getAllGroups$lambda$4(java.lang.String r10, p295o5.a r11) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r11, r0)
            o5.c r10 = r11.J0(r10)
            java.lang.String r11 = "id"
            int r11 = Bi.e.f(r10, r11)     // Catch: java.lang.Throwable -> L35
            java.lang.String r0 = "name"
            int r0 = Bi.e.f(r10, r0)     // Catch: java.lang.Throwable -> L35
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L35
            r1.<init>()     // Catch: java.lang.Throwable -> L35
        L1a:
            boolean r2 = r10.H0()     // Catch: java.lang.Throwable -> L35
            if (r2 == 0) goto L38
            long r2 = r10.n0(r11)     // Catch: java.lang.Throwable -> L35
            int r5 = (int) r2     // Catch: java.lang.Throwable -> L35
            java.lang.String r6 = r10.y0(r0)     // Catch: java.lang.Throwable -> L35
            com.apple.android.music.data.emoji.db.entities.EmojiGroup r4 = new com.apple.android.music.data.emoji.db.entities.EmojiGroup     // Catch: java.lang.Throwable -> L35
            r9 = 0
            r7 = 0
            r8 = 4
            r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L35
            r1.add(r4)     // Catch: java.lang.Throwable -> L35
            goto L1a
        L35:
            r0 = move-exception
            r11 = r0
            goto L3c
        L38:
            r10.close()
            return r1
        L3c:
            r10.close()
            throw r11
    }

    private static final java.util.List getGroups$lambda$7(java.lang.String r1, androidx.room.z r2, com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r3, p295o5.a r4) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r4, r0)
            o5.c r1 = r4.J0(r1)
            W.n r2 = r2.f33848a     // Catch: java.lang.Throwable -> L21
            r2.invoke(r1)     // Catch: java.lang.Throwable -> L21
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L21
            r2.<init>()     // Catch: java.lang.Throwable -> L21
        L13:
            boolean r4 = r1.H0()     // Catch: java.lang.Throwable -> L21
            if (r4 == 0) goto L23
            com.apple.android.music.data.emoji.db.entities.EmojiGroup r4 = r3.__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiGroup(r1)     // Catch: java.lang.Throwable -> L21
            r2.add(r4)     // Catch: java.lang.Throwable -> L21
            goto L13
        L21:
            r2 = move-exception
            goto L27
        L23:
            r1.close()
            return r2
        L27:
            r1.close()
            throw r2
    }

    public static /* synthetic */ kotlin.Unit h(com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r0, java.util.List r1, p295o5.a r2) {
            kotlin.Unit r0 = insert$lambda$1(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ long i(com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r0, com.apple.android.music.data.emoji.db.entities.EmojiGroup r1, p295o5.a r2) {
            long r0 = insert$lambda$0(r0, r1, r2)
            return r0
    }

    private static final long insert$lambda$0(com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r1, com.apple.android.music.data.emoji.db.entities.EmojiGroup r2, p295o5.a r3) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.room.f<com.apple.android.music.data.emoji.db.entities.EmojiGroup> r1 = r1.__insertAdapterOfEmojiGroup
            long r1 = r1.insertAndReturnId(r3, r2)
            return r1
    }

    private static final kotlin.Unit insert$lambda$1(com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r1, java.util.List r2, p295o5.a r3) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.room.f<com.apple.android.music.data.emoji.db.entities.EmojiGroup> r1 = r1.__insertAdapterOfEmojiGroup
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r1.insert(r3, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static /* synthetic */ java.util.List j(p295o5.a r1) {
            java.lang.String r0 = "SELECT * FROM emoji_group ORDER BY id ASC"
            java.util.List r1 = getAllGroups$lambda$4(r0, r1)
            return r1
    }

    private static final kotlin.Unit resetAutoIncrementNumber$lambda$6(java.lang.String r1, p295o5.a r2) {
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

    private static final kotlin.Unit update$lambda$3(com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r1, com.apple.android.music.data.emoji.db.entities.EmojiGroup[] r2, p295o5.a r3) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.room.e<com.apple.android.music.data.emoji.db.entities.EmojiGroup> r1 = r1.__updateAdapterOfEmojiGroup
            r1.handleMultiple(r3, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiGroupDao
    public java.lang.Object delete(com.apple.android.music.data.emoji.db.entities.EmojiGroup r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r3 = this;
            androidx.room.w r0 = r3.__db
            Q5.c r1 = new Q5.c
            r2 = 2
            r1.<init>(r3, r2, r4)
            r3 = 0
            r4 = 1
            java.lang.Object r3 = p423ue.a.k(r0, r5, r1, r3, r4)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiGroupDao
    public java.lang.Object deleteAllRecord(kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r3 = this;
            androidx.room.w r3 = r3.__db
            I.e1 r0 = new I.e1
            r1 = 4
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

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiGroupDao
    public java.lang.Object getAllGroups(kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiGroup>> r4) {
            r3 = this;
            androidx.room.w r3 = r3.__db
            Dc.a r0 = new Dc.a
            r1 = 5
            r0.<init>(r1)
            r1 = 1
            r2 = 0
            java.lang.Object r3 = p423ue.a.k(r3, r4, r0, r1, r2)
            return r3
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiGroupDao
    public java.lang.Object getGroups(p316p5.a r5, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiGroup>> r6) {
            r4 = this;
            r0 = 2
            java.util.TreeMap<java.lang.Integer, androidx.room.B> r1 = androidx.room.B.f33607h
            androidx.room.B r5 = androidx.room.B.a.a(r5)
            androidx.room.z r1 = new androidx.room.z
            java.lang.String r2 = r5.b()
            Ck.i0 r3 = new Ck.i0
            r3.<init>(r5, r0)
            r1.<init>(r2, r3)
            androidx.room.w r5 = r4.__db
            Y9.c r3 = new Y9.c
            r3.<init>(r2, r1, r4, r0)
            r4 = 1
            r0 = 0
            java.lang.Object r4 = p423ue.a.k(r5, r6, r3, r4, r0)
            return r4
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiGroupDao
    public java.lang.Object insert(com.apple.android.music.data.emoji.db.entities.EmojiGroup r4, kotlin.coroutines.Continuation<? super java.lang.Long> r5) {
            r3 = this;
            androidx.room.w r0 = r3.__db
            Sa.P r1 = new Sa.P
            r2 = 4
            r1.<init>(r3, r2, r4)
            r3 = 0
            r4 = 1
            java.lang.Object r3 = p423ue.a.k(r0, r5, r1, r3, r4)
            return r3
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiGroupDao
    public java.lang.Object insert(java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiGroup> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r3 = this;
            androidx.room.w r0 = r3.__db
            S.u1 r1 = new S.u1
            r2 = 2
            r1.<init>(r3, r2, r4)
            r3 = 0
            r4 = 1
            java.lang.Object r3 = p423ue.a.k(r0, r5, r1, r3, r4)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiGroupDao
    public java.lang.Object resetAutoIncrementNumber(kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r3 = this;
            androidx.room.w r3 = r3.__db
            I.d1 r0 = new I.d1
            r1 = 5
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

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiGroupDao
    public java.lang.Object update(com.apple.android.music.data.emoji.db.entities.EmojiGroup[] r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r3 = this;
            androidx.room.w r0 = r3.__db
            com.apple.android.music.collection.mediaapi.fragment.a1 r1 = new com.apple.android.music.collection.mediaapi.fragment.a1
            r2 = 1
            r1.<init>(r3, r2, r4)
            r3 = 0
            r4 = 1
            java.lang.Object r3 = p423ue.a.k(r0, r5, r1, r3, r4)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}

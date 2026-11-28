package com.apple.android.music.data.emoji.db.dao;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\r\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\r\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0019\u0010\u0017J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$¨\u0006'"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;", "Landroidx/room/w;", "__db", "<init>", "(Landroidx/room/w;)V", "Lo5/c;", "statement", "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;", "__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiSubGroup", "(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;", "emojiSubGroup", "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "emojiSubGroupList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;)V", "update", "getAllSubGroups", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAllRecord", "resetAutoIncrementNumber", "Lp5/a;", "completeQuery", "getSubGroups", "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/w;", "Landroidx/room/f;", "__insertAdapterOfEmojiSubGroup", "Landroidx/room/f;", "Landroidx/room/e;", "__deleteAdapterOfEmojiSubGroup", "Landroidx/room/e;", "__updateAdapterOfEmojiSubGroup", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiSubGroupDao_Impl implements com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao {
    public static final int $stable = 0;
    public static final com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.Companion Companion = null;
    private final androidx.room.w __db;
    private final androidx.room.AbstractC2971e<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> __deleteAdapterOfEmojiSubGroup;
    private final androidx.room.AbstractC2972f<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> __insertAdapterOfEmojiSubGroup;
    private final androidx.room.AbstractC2971e<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> __updateAdapterOfEmojiSubGroup;




    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl$Companion;", "", "<init>", "()V", "", "Lvi/d;", "getRequiredConverters", "()Ljava/util/List;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl$Companion r0 = new com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.Companion = r0
            r0 = 8
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.$stable = r0
            return
    }

    public EmojiSubGroupDao_Impl(androidx.room.w r2) {
            r1 = this;
            java.lang.String r0 = "__db"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.__db = r2
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl$1 r2 = new com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl$1
            r2.<init>()
            r1.__insertAdapterOfEmojiSubGroup = r2
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl$2 r2 = new com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl$2
            r2.<init>()
            r1.__deleteAdapterOfEmojiSubGroup = r2
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl$3 r2 = new com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl$3
            r2.<init>()
            r1.__updateAdapterOfEmojiSubGroup = r2
            return
    }

    private final com.apple.android.music.data.emoji.db.entities.EmojiSubGroup __entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiSubGroup(p295o5.c r12) {
            r11 = this;
            java.lang.String r11 = "id"
            int r11 = Bi.e.e(r12, r11)
            java.lang.String r0 = "emoji_group_id"
            int r0 = Bi.e.e(r12, r0)
            java.lang.String r1 = "name"
            int r1 = Bi.e.e(r12, r1)
            r2 = -1
            if (r11 != r2) goto L18
            r11 = 0
        L16:
            r4 = r11
            goto L1e
        L18:
            long r3 = r12.n0(r11)
            int r11 = (int) r3
            goto L16
        L1e:
            if (r0 != r2) goto L23
            r5 = 0
            goto L27
        L23:
            long r5 = r12.n0(r0)
        L27:
            if (r1 == r2) goto L37
            java.lang.String r7 = r12.y0(r1)
            com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r3 = new com.apple.android.music.data.emoji.db.entities.EmojiSubGroup
            r9 = 8
            r10 = 0
            r8 = 0
            r3.<init>(r4, r5, r7, r8, r9, r10)
            return r3
        L37:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "Missing value for a NON-NULL column 'name', found NULL value instead."
            r11.<init>(r12)
            throw r11
    }

    public static /* synthetic */ long d(com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r0, com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r1, p295o5.a r2) {
            long r0 = insert$lambda$0(r0, r1, r2)
            return r0
    }

    private static final kotlin.Unit delete$lambda$2(com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r1, com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r2, p295o5.a r3) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.room.e<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r1 = r1.__deleteAdapterOfEmojiSubGroup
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

    public static /* synthetic */ java.util.List e(java.lang.String r0, androidx.room.z r1, com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r2, p295o5.a r3) {
            java.util.List r0 = getSubGroups$lambda$7(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ java.util.List f(p295o5.a r1) {
            java.lang.String r0 = "SELECT * FROM emoji_sub_group"
            java.util.List r1 = getAllSubGroups$lambda$4(r0, r1)
            return r1
    }

    public static /* synthetic */ kotlin.Unit g(p295o5.a r1) {
            java.lang.String r0 = "DELETE FROM sqlite_sequence WHERE name='emoji_sub_group'"
            kotlin.Unit r1 = resetAutoIncrementNumber$lambda$6(r0, r1)
            return r1
    }

    private static final java.util.List getAllSubGroups$lambda$4(java.lang.String r13, p295o5.a r14) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r14, r0)
            o5.c r13 = r14.J0(r13)
            java.lang.String r14 = "id"
            int r14 = Bi.e.f(r13, r14)     // Catch: java.lang.Throwable -> L40
            java.lang.String r0 = "emoji_group_id"
            int r0 = Bi.e.f(r13, r0)     // Catch: java.lang.Throwable -> L40
            java.lang.String r1 = "name"
            int r1 = Bi.e.f(r13, r1)     // Catch: java.lang.Throwable -> L40
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L40
            r2.<init>()     // Catch: java.lang.Throwable -> L40
        L20:
            boolean r3 = r13.H0()     // Catch: java.lang.Throwable -> L40
            if (r3 == 0) goto L43
            long r3 = r13.n0(r14)     // Catch: java.lang.Throwable -> L40
            int r6 = (int) r3     // Catch: java.lang.Throwable -> L40
            long r7 = r13.n0(r0)     // Catch: java.lang.Throwable -> L40
            java.lang.String r9 = r13.y0(r1)     // Catch: java.lang.Throwable -> L40
            com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r5 = new com.apple.android.music.data.emoji.db.entities.EmojiSubGroup     // Catch: java.lang.Throwable -> L40
            r12 = 0
            r10 = 0
            r11 = 8
            r5.<init>(r6, r7, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L40
            r2.add(r5)     // Catch: java.lang.Throwable -> L40
            goto L20
        L40:
            r0 = move-exception
            r14 = r0
            goto L47
        L43:
            r13.close()
            return r2
        L47:
            r13.close()
            throw r14
    }

    private static final java.util.List getSubGroups$lambda$7(java.lang.String r1, androidx.room.z r2, com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r3, p295o5.a r4) {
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
            com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r4 = r3.__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiSubGroup(r1)     // Catch: java.lang.Throwable -> L21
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

    public static /* synthetic */ kotlin.Unit h(com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r0, com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r1, p295o5.a r2) {
            kotlin.Unit r0 = delete$lambda$2(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit i(p295o5.a r1) {
            java.lang.String r0 = "DELETE FROM emoji_sub_group"
            kotlin.Unit r1 = deleteAllRecord$lambda$5(r0, r1)
            return r1
    }

    private static final long insert$lambda$0(com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r1, com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r2, p295o5.a r3) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.room.f<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r1 = r1.__insertAdapterOfEmojiSubGroup
            long r1 = r1.insertAndReturnId(r3, r2)
            return r1
    }

    private static final kotlin.Unit insert$lambda$1(com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r1, java.util.List r2, p295o5.a r3) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.room.f<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r1 = r1.__insertAdapterOfEmojiSubGroup
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r1.insert(r3, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static /* synthetic */ kotlin.Unit j(com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r0, java.util.List r1, p295o5.a r2) {
            kotlin.Unit r0 = insert$lambda$1(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit k(com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r0, com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r1, p295o5.a r2) {
            kotlin.Unit r0 = update$lambda$3(r0, r1, r2)
            return r0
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

    private static final kotlin.Unit update$lambda$3(com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r1, com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r2, p295o5.a r3) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.room.e<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r1 = r1.__updateAdapterOfEmojiSubGroup
            r1.handle(r3, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao
    public void delete(com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r4) {
            r3 = this;
            java.lang.String r0 = "emojiSubGroup"
            kotlin.jvm.internal.l.g(r4, r0)
            androidx.room.w r0 = r3.__db
            O.r r1 = new O.r
            r2 = 2
            r1.<init>(r3, r2, r4)
            r3 = 0
            r4 = 1
            p423ue.a.j(r0, r3, r4, r1)
            return
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao
    public java.lang.Object deleteAllRecord(kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r3 = this;
            androidx.room.w r3 = r3.__db
            O.u r0 = new O.u
            r1 = 1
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

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao
    public java.lang.Object getAllSubGroups(kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup>> r4) {
            r3 = this;
            androidx.room.w r3 = r3.__db
            Bc.b r0 = new Bc.b
            r1 = 1
            r0.<init>(r1)
            r1 = 1
            r2 = 0
            java.lang.Object r3 = p423ue.a.k(r3, r4, r0, r1, r2)
            return r3
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao
    public java.lang.Object getSubGroups(p316p5.a r6, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup>> r7) {
            r5 = this;
            r0 = 1
            java.util.TreeMap<java.lang.Integer, androidx.room.B> r1 = androidx.room.B.f33607h
            androidx.room.B r6 = androidx.room.B.a.a(r6)
            androidx.room.z r1 = new androidx.room.z
            java.lang.String r2 = r6.b()
            Ck.i0 r3 = new Ck.i0
            r4 = 2
            r3.<init>(r6, r4)
            r1.<init>(r2, r3)
            androidx.room.w r6 = r5.__db
            Xb.b r3 = new Xb.b
            r3.<init>(r2, r1, r5, r0)
            r5 = 0
            java.lang.Object r5 = p423ue.a.k(r6, r7, r3, r0, r5)
            return r5
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao
    public java.lang.Object insert(com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r4, kotlin.coroutines.Continuation<? super java.lang.Long> r5) {
            r3 = this;
            androidx.room.w r0 = r3.__db
            Sa.v r1 = new Sa.v
            r2 = 1
            r1.<init>(r3, r2, r4)
            r3 = 0
            r4 = 1
            java.lang.Object r3 = p423ue.a.k(r0, r5, r1, r3, r4)
            return r3
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao
    public java.lang.Object insert(java.util.List<com.apple.android.music.data.emoji.db.entities.EmojiSubGroup> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r3 = this;
            androidx.room.w r0 = r3.__db
            K.H r1 = new K.H
            r2 = 4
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

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao
    public java.lang.Object resetAutoIncrementNumber(kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r3 = this;
            androidx.room.w r3 = r3.__db
            com.apple.android.music.data.emoji.db.dao.d r0 = new com.apple.android.music.data.emoji.db.dao.d
            r1 = 0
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

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao
    public void update(com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r4) {
            r3 = this;
            java.lang.String r0 = "emojiSubGroup"
            kotlin.jvm.internal.l.g(r4, r0)
            androidx.room.w r0 = r3.__db
            Q7.j r1 = new Q7.j
            r2 = 2
            r1.<init>(r3, r2, r4)
            r3 = 0
            r4 = 1
            p423ue.a.j(r0, r3, r4, r1)
            return
    }
}

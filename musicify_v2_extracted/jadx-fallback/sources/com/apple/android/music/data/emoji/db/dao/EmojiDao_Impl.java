package com.apple.android.music.data.emoji.db.dao;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\r\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\r\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0014\u0010\u000eJ$\u0010\u0016\u001a\u00020\u00112\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0015\"\u00020\bH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\u001a\u0010\u0019J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\u001b\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ$\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000fH\u0096@¢\u0006\u0004\b \u0010\u0012J\u0010\u0010!\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b!\u0010\u0019J\u0010\u0010\"\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\"\u0010\u0019J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010$\u001a\u00020#H\u0096@¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-¨\u00060"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;", "Landroidx/room/w;", "__db", "<init>", "(Landroidx/room/w;)V", "Lo5/c;", "statement", "Lcom/apple/android/music/data/emoji/db/entities/Emoji;", "__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmoji", "(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/Emoji;", "emoji", "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "emojiList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emojiGroup", "delete", "", "update", "([Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "size", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllEmojis", "emojiId", "getVariationsOfEmoji", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "codePoints", "getEmojiByCodePoints", "deleteAllRecord", "resetAutoIncrementNumber", "Lp5/a;", "completeQuery", "getEmojis", "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/w;", "Landroidx/room/f;", "__insertAdapterOfEmoji", "Landroidx/room/f;", "Landroidx/room/e;", "__deleteAdapterOfEmoji", "Landroidx/room/e;", "__updateAdapterOfEmoji", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiDao_Impl implements com.apple.android.music.data.emoji.db.dao.EmojiDao {
    public static final int $stable = 0;
    public static final com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.Companion Companion = null;
    private final androidx.room.w __db;
    private final androidx.room.AbstractC2971e<com.apple.android.music.data.emoji.db.entities.Emoji> __deleteAdapterOfEmoji;
    private final androidx.room.AbstractC2972f<com.apple.android.music.data.emoji.db.entities.Emoji> __insertAdapterOfEmoji;
    private final androidx.room.AbstractC2971e<com.apple.android.music.data.emoji.db.entities.Emoji> __updateAdapterOfEmoji;




    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl$Companion;", "", "<init>", "()V", "", "Lvi/d;", "getRequiredConverters", "()Ljava/util/List;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl$Companion r0 = new com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.Companion = r0
            r0 = 8
            com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.$stable = r0
            return
    }

    public EmojiDao_Impl(androidx.room.w r2) {
            r1 = this;
            java.lang.String r0 = "__db"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.__db = r2
            com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl$1 r2 = new com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl$1
            r2.<init>()
            r1.__insertAdapterOfEmoji = r2
            com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl$2 r2 = new com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl$2
            r2.<init>()
            r1.__deleteAdapterOfEmoji = r2
            com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl$3 r2 = new com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl$3
            r2.<init>()
            r1.__updateAdapterOfEmoji = r2
            return
    }

    private final com.apple.android.music.data.emoji.db.entities.Emoji __entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmoji(p295o5.c r31) {
            r30 = this;
            r0 = r31
            java.lang.String r1 = "id"
            int r1 = Bi.e.e(r0, r1)
            java.lang.String r2 = "code_point"
            int r2 = Bi.e.e(r0, r2)
            java.lang.String r3 = "emoji_group_id"
            int r3 = Bi.e.e(r0, r3)
            java.lang.String r4 = "emoji_subgroup_id"
            int r4 = Bi.e.e(r0, r4)
            java.lang.String r5 = "status"
            int r5 = Bi.e.e(r0, r5)
            java.lang.String r6 = "name"
            int r6 = Bi.e.e(r0, r6)
            java.lang.String r7 = "has_variation"
            int r7 = Bi.e.e(r0, r7)
            java.lang.String r8 = "variation_of_emoji_id"
            int r8 = Bi.e.e(r0, r8)
            r9 = 0
            r11 = -1
            if (r1 != r11) goto L39
            r15 = r9
            goto L3e
        L39:
            long r12 = r0.n0(r1)
            r15 = r12
        L3e:
            if (r2 == r11) goto L9b
            java.lang.String r17 = r0.y0(r2)
            if (r3 != r11) goto L49
            r18 = r9
            goto L4f
        L49:
            long r1 = r0.n0(r3)
            r18 = r1
        L4f:
            if (r4 != r11) goto L54
            r20 = r9
            goto L5a
        L54:
            long r1 = r0.n0(r4)
            r20 = r1
        L5a:
            if (r5 == r11) goto L93
            java.lang.String r22 = r0.y0(r5)
            if (r6 == r11) goto L8b
            java.lang.String r23 = r0.y0(r6)
            r1 = 0
            if (r7 != r11) goto L6c
        L69:
            r24 = r1
            goto L75
        L6c:
            long r2 = r0.n0(r7)
            int r2 = (int) r2
            if (r2 == 0) goto L69
            r1 = 1
            goto L69
        L75:
            if (r8 != r11) goto L7a
        L77:
            r25 = r9
            goto L7f
        L7a:
            long r9 = r0.n0(r8)
            goto L77
        L7f:
            com.apple.android.music.data.emoji.db.entities.Emoji r14 = new com.apple.android.music.data.emoji.db.entities.Emoji
            r28 = 256(0x100, float:3.59E-43)
            r29 = 0
            r27 = 0
            r14.<init>(r15, r17, r18, r20, r22, r23, r24, r25, r27, r28, r29)
            return r14
        L8b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Missing value for a NON-NULL column 'name', found NULL value instead."
            r0.<init>(r1)
            throw r0
        L93:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Missing value for a NON-NULL column 'status', found NULL value instead."
            r0.<init>(r1)
            throw r0
        L9b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Missing value for a NON-NULL column 'code_point', found NULL value instead."
            r0.<init>(r1)
            throw r0
    }

    public static /* synthetic */ kotlin.Unit d(com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r0, com.apple.android.music.data.emoji.db.entities.Emoji r1, p295o5.a r2) {
            kotlin.Unit r0 = delete$lambda$2(r0, r1, r2)
            return r0
    }

    private static final kotlin.Unit delete$lambda$2(com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r1, com.apple.android.music.data.emoji.db.entities.Emoji r2, p295o5.a r3) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.room.e<com.apple.android.music.data.emoji.db.entities.Emoji> r1 = r1.__deleteAdapterOfEmoji
            r1.handle(r3, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit deleteAllRecord$lambda$8(java.lang.String r1, p295o5.a r2) {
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

    public static /* synthetic */ kotlin.Unit e(com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r0, java.util.List r1, p295o5.a r2) {
            kotlin.Unit r0 = insert$lambda$1(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ java.util.List f(p295o5.a r1) {
            java.lang.String r0 = "SELECT * FROM emoji WHERE variation_of_emoji_id = 0"
            java.util.List r1 = getAllEmojis$lambda$5(r0, r1)
            return r1
    }

    public static /* synthetic */ kotlin.Unit g(p295o5.a r1) {
            java.lang.String r0 = "DELETE FROM emoji"
            kotlin.Unit r1 = deleteAllRecord$lambda$8(r0, r1)
            return r1
    }

    private static final java.util.List getAllEmojis$lambda$5(java.lang.String r27, p295o5.a r28) {
            r0 = r28
            java.lang.String r1 = "_connection"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = r27
            o5.c r1 = r0.J0(r1)
            java.lang.String r0 = "id"
            int r0 = Bi.e.f(r1, r0)     // Catch: java.lang.Throwable -> L80
            java.lang.String r2 = "code_point"
            int r2 = Bi.e.f(r1, r2)     // Catch: java.lang.Throwable -> L80
            java.lang.String r3 = "emoji_group_id"
            int r3 = Bi.e.f(r1, r3)     // Catch: java.lang.Throwable -> L80
            java.lang.String r4 = "emoji_subgroup_id"
            int r4 = Bi.e.f(r1, r4)     // Catch: java.lang.Throwable -> L80
            java.lang.String r5 = "status"
            int r5 = Bi.e.f(r1, r5)     // Catch: java.lang.Throwable -> L80
            java.lang.String r6 = "name"
            int r6 = Bi.e.f(r1, r6)     // Catch: java.lang.Throwable -> L80
            java.lang.String r7 = "has_variation"
            int r7 = Bi.e.f(r1, r7)     // Catch: java.lang.Throwable -> L80
            java.lang.String r8 = "variation_of_emoji_id"
            int r8 = Bi.e.f(r1, r8)     // Catch: java.lang.Throwable -> L80
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L80
            r9.<init>()     // Catch: java.lang.Throwable -> L80
        L42:
            boolean r10 = r1.H0()     // Catch: java.lang.Throwable -> L80
            if (r10 == 0) goto L82
            long r12 = r1.n0(r0)     // Catch: java.lang.Throwable -> L80
            java.lang.String r14 = r1.y0(r2)     // Catch: java.lang.Throwable -> L80
            long r15 = r1.n0(r3)     // Catch: java.lang.Throwable -> L80
            long r17 = r1.n0(r4)     // Catch: java.lang.Throwable -> L80
            java.lang.String r19 = r1.y0(r5)     // Catch: java.lang.Throwable -> L80
            java.lang.String r20 = r1.y0(r6)     // Catch: java.lang.Throwable -> L80
            long r10 = r1.n0(r7)     // Catch: java.lang.Throwable -> L80
            int r10 = (int) r10     // Catch: java.lang.Throwable -> L80
            if (r10 == 0) goto L6b
            r10 = 1
        L68:
            r21 = r10
            goto L6d
        L6b:
            r10 = 0
            goto L68
        L6d:
            long r22 = r1.n0(r8)     // Catch: java.lang.Throwable -> L80
            com.apple.android.music.data.emoji.db.entities.Emoji r11 = new com.apple.android.music.data.emoji.db.entities.Emoji     // Catch: java.lang.Throwable -> L80
            r26 = 0
            r24 = 0
            r25 = 256(0x100, float:3.59E-43)
            r11.<init>(r12, r14, r15, r17, r19, r20, r21, r22, r24, r25, r26)     // Catch: java.lang.Throwable -> L80
            r9.add(r11)     // Catch: java.lang.Throwable -> L80
            goto L42
        L80:
            r0 = move-exception
            goto L86
        L82:
            r1.close()
            return r9
        L86:
            r1.close()
            throw r0
    }

    private static final java.util.List getEmojiByCodePoints$lambda$7(java.lang.String r28, java.util.List r29, p295o5.a r30) {
            r0 = r30
            java.lang.String r1 = "_connection"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = r28
            o5.c r1 = r0.J0(r1)
            java.util.Iterator r0 = r29.iterator()     // Catch: java.lang.Throwable -> L25
            r2 = 1
            r3 = r2
        L13:
            boolean r4 = r0.hasNext()     // Catch: java.lang.Throwable -> L25
            if (r4 == 0) goto L28
            java.lang.Object r4 = r0.next()     // Catch: java.lang.Throwable -> L25
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L25
            r1.J(r3, r4)     // Catch: java.lang.Throwable -> L25
            int r3 = r3 + 1
            goto L13
        L25:
            r0 = move-exception
            goto L9f
        L28:
            java.lang.String r0 = "id"
            int r0 = Bi.e.f(r1, r0)     // Catch: java.lang.Throwable -> L25
            java.lang.String r3 = "code_point"
            int r3 = Bi.e.f(r1, r3)     // Catch: java.lang.Throwable -> L25
            java.lang.String r4 = "emoji_group_id"
            int r4 = Bi.e.f(r1, r4)     // Catch: java.lang.Throwable -> L25
            java.lang.String r5 = "emoji_subgroup_id"
            int r5 = Bi.e.f(r1, r5)     // Catch: java.lang.Throwable -> L25
            java.lang.String r6 = "status"
            int r6 = Bi.e.f(r1, r6)     // Catch: java.lang.Throwable -> L25
            java.lang.String r7 = "name"
            int r7 = Bi.e.f(r1, r7)     // Catch: java.lang.Throwable -> L25
            java.lang.String r8 = "has_variation"
            int r8 = Bi.e.f(r1, r8)     // Catch: java.lang.Throwable -> L25
            java.lang.String r9 = "variation_of_emoji_id"
            int r9 = Bi.e.f(r1, r9)     // Catch: java.lang.Throwable -> L25
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L25
            r10.<init>()     // Catch: java.lang.Throwable -> L25
        L5d:
            boolean r11 = r1.H0()     // Catch: java.lang.Throwable -> L25
            if (r11 == 0) goto L9b
            long r13 = r1.n0(r0)     // Catch: java.lang.Throwable -> L25
            java.lang.String r15 = r1.y0(r3)     // Catch: java.lang.Throwable -> L25
            long r16 = r1.n0(r4)     // Catch: java.lang.Throwable -> L25
            long r18 = r1.n0(r5)     // Catch: java.lang.Throwable -> L25
            java.lang.String r20 = r1.y0(r6)     // Catch: java.lang.Throwable -> L25
            java.lang.String r21 = r1.y0(r7)     // Catch: java.lang.Throwable -> L25
            long r11 = r1.n0(r8)     // Catch: java.lang.Throwable -> L25
            int r11 = (int) r11     // Catch: java.lang.Throwable -> L25
            if (r11 == 0) goto L85
            r22 = r2
            goto L88
        L85:
            r11 = 0
            r22 = r11
        L88:
            long r23 = r1.n0(r9)     // Catch: java.lang.Throwable -> L25
            com.apple.android.music.data.emoji.db.entities.Emoji r12 = new com.apple.android.music.data.emoji.db.entities.Emoji     // Catch: java.lang.Throwable -> L25
            r27 = 0
            r25 = 0
            r26 = 256(0x100, float:3.59E-43)
            r12.<init>(r13, r15, r16, r18, r20, r21, r22, r23, r25, r26, r27)     // Catch: java.lang.Throwable -> L25
            r10.add(r12)     // Catch: java.lang.Throwable -> L25
            goto L5d
        L9b:
            r1.close()
            return r10
        L9f:
            r1.close()
            throw r0
    }

    private static final java.util.List getEmojis$lambda$10(java.lang.String r1, androidx.room.z r2, com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r3, p295o5.a r4) {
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
            com.apple.android.music.data.emoji.db.entities.Emoji r4 = r3.__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmoji(r1)     // Catch: java.lang.Throwable -> L21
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

    private static final java.util.List getVariationsOfEmoji$lambda$6(java.lang.String r28, long r29, p295o5.a r31) {
            r0 = r31
            java.lang.String r1 = "_connection"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = r28
            o5.c r1 = r0.J0(r1)
            r0 = 1
            r2 = r29
            r1.y(r0, r2)     // Catch: java.lang.Throwable -> L86
            java.lang.String r2 = "id"
            int r2 = Bi.e.f(r1, r2)     // Catch: java.lang.Throwable -> L86
            java.lang.String r3 = "code_point"
            int r3 = Bi.e.f(r1, r3)     // Catch: java.lang.Throwable -> L86
            java.lang.String r4 = "emoji_group_id"
            int r4 = Bi.e.f(r1, r4)     // Catch: java.lang.Throwable -> L86
            java.lang.String r5 = "emoji_subgroup_id"
            int r5 = Bi.e.f(r1, r5)     // Catch: java.lang.Throwable -> L86
            java.lang.String r6 = "status"
            int r6 = Bi.e.f(r1, r6)     // Catch: java.lang.Throwable -> L86
            java.lang.String r7 = "name"
            int r7 = Bi.e.f(r1, r7)     // Catch: java.lang.Throwable -> L86
            java.lang.String r8 = "has_variation"
            int r8 = Bi.e.f(r1, r8)     // Catch: java.lang.Throwable -> L86
            java.lang.String r9 = "variation_of_emoji_id"
            int r9 = Bi.e.f(r1, r9)     // Catch: java.lang.Throwable -> L86
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L86
            r10.<init>()     // Catch: java.lang.Throwable -> L86
        L48:
            boolean r11 = r1.H0()     // Catch: java.lang.Throwable -> L86
            if (r11 == 0) goto L88
            long r13 = r1.n0(r2)     // Catch: java.lang.Throwable -> L86
            java.lang.String r15 = r1.y0(r3)     // Catch: java.lang.Throwable -> L86
            long r16 = r1.n0(r4)     // Catch: java.lang.Throwable -> L86
            long r18 = r1.n0(r5)     // Catch: java.lang.Throwable -> L86
            java.lang.String r20 = r1.y0(r6)     // Catch: java.lang.Throwable -> L86
            java.lang.String r21 = r1.y0(r7)     // Catch: java.lang.Throwable -> L86
            long r11 = r1.n0(r8)     // Catch: java.lang.Throwable -> L86
            int r11 = (int) r11     // Catch: java.lang.Throwable -> L86
            if (r11 == 0) goto L70
            r22 = r0
            goto L73
        L70:
            r11 = 0
            r22 = r11
        L73:
            long r23 = r1.n0(r9)     // Catch: java.lang.Throwable -> L86
            com.apple.android.music.data.emoji.db.entities.Emoji r12 = new com.apple.android.music.data.emoji.db.entities.Emoji     // Catch: java.lang.Throwable -> L86
            r27 = 0
            r25 = 0
            r26 = 256(0x100, float:3.59E-43)
            r12.<init>(r13, r15, r16, r18, r20, r21, r22, r23, r25, r26, r27)     // Catch: java.lang.Throwable -> L86
            r10.add(r12)     // Catch: java.lang.Throwable -> L86
            goto L48
        L86:
            r0 = move-exception
            goto L8c
        L88:
            r1.close()
            return r10
        L8c:
            r1.close()
            throw r0
    }

    public static /* synthetic */ long h(p295o5.a r2) {
            java.lang.String r0 = "SELECT COUNT(*) FROM emoji"
            long r0 = size$lambda$4(r0, r2)
            return r0
    }

    public static /* synthetic */ long i(com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r0, com.apple.android.music.data.emoji.db.entities.Emoji r1, p295o5.a r2) {
            long r0 = insert$lambda$0(r0, r1, r2)
            return r0
    }

    private static final long insert$lambda$0(com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r1, com.apple.android.music.data.emoji.db.entities.Emoji r2, p295o5.a r3) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.room.f<com.apple.android.music.data.emoji.db.entities.Emoji> r1 = r1.__insertAdapterOfEmoji
            long r1 = r1.insertAndReturnId(r3, r2)
            return r1
    }

    private static final kotlin.Unit insert$lambda$1(com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r1, java.util.List r2, p295o5.a r3) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.room.f<com.apple.android.music.data.emoji.db.entities.Emoji> r1 = r1.__insertAdapterOfEmoji
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r1.insert(r3, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static /* synthetic */ java.util.List j(java.lang.String r0, java.util.List r1, p295o5.a r2) {
            java.util.List r0 = getEmojiByCodePoints$lambda$7(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ java.util.List k(long r1, p295o5.a r3) {
            java.lang.String r0 = "SELECT * FROM emoji WHERE variation_of_emoji_id = ?"
            java.util.List r1 = getVariationsOfEmoji$lambda$6(r0, r1, r3)
            return r1
    }

    public static /* synthetic */ kotlin.Unit l(p295o5.a r1) {
            java.lang.String r0 = "DELETE FROM sqlite_sequence WHERE name='emoji'"
            kotlin.Unit r1 = resetAutoIncrementNumber$lambda$9(r0, r1)
            return r1
    }

    public static /* synthetic */ java.util.List m(java.lang.String r0, androidx.room.z r1, com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r2, p295o5.a r3) {
            java.util.List r0 = getEmojis$lambda$10(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ kotlin.Unit n(com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r0, com.apple.android.music.data.emoji.db.entities.Emoji[] r1, p295o5.a r2) {
            kotlin.Unit r0 = update$lambda$3(r0, r1, r2)
            return r0
    }

    private static final kotlin.Unit resetAutoIncrementNumber$lambda$9(java.lang.String r1, p295o5.a r2) {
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

    private static final long size$lambda$4(java.lang.String r2, p295o5.a r3) {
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

    private static final kotlin.Unit update$lambda$3(com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r1, com.apple.android.music.data.emoji.db.entities.Emoji[] r2, p295o5.a r3) {
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.room.e<com.apple.android.music.data.emoji.db.entities.Emoji> r1 = r1.__updateAdapterOfEmoji
            r1.handleMultiple(r3, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public java.lang.Object delete(com.apple.android.music.data.emoji.db.entities.Emoji r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r3 = this;
            androidx.room.w r0 = r3.__db
            O.z1 r1 = new O.z1
            r2 = 6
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

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public java.lang.Object deleteAllRecord(kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r3 = this;
            androidx.room.w r3 = r3.__db
            Ba.q r0 = new Ba.q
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

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public java.lang.Object getAllEmojis(kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji>> r4) {
            r3 = this;
            androidx.room.w r3 = r3.__db
            I.W0 r0 = new I.W0
            r1 = 4
            r0.<init>(r1)
            r1 = 1
            r2 = 0
            java.lang.Object r3 = p423ue.a.k(r3, r4, r0, r1, r2)
            return r3
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public java.lang.Object getEmojiByCodePoints(java.util.List<java.lang.String> r4, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji>> r5) {
            r3 = this;
            java.lang.String r0 = "SELECT * FROM emoji WHERE code_point IN ("
            java.lang.StringBuilder r0 = G3.f.c(r0)
            int r1 = r4.size()
            D1.b.c(r1, r0)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.room.w r3 = r3.__db
            com.apple.android.music.collection.mediaapi.fragment.k0 r1 = new com.apple.android.music.collection.mediaapi.fragment.k0
            r2 = 2
            r1.<init>(r0, r2, r4)
            r4 = 1
            r0 = 0
            java.lang.Object r3 = p423ue.a.k(r3, r5, r1, r4, r0)
            return r3
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public java.lang.Object getEmojis(p316p5.a r5, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji>> r6) {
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
            b0.Q1 r3 = new b0.Q1
            r3.<init>(r2, r1, r4, r0)
            r4 = 1
            r0 = 0
            java.lang.Object r4 = p423ue.a.k(r5, r6, r3, r4, r0)
            return r4
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public java.lang.Object getVariationsOfEmoji(long r2, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji>> r4) {
            r1 = this;
            androidx.room.w r1 = r1.__db
            com.apple.android.music.data.emoji.db.dao.a r0 = new com.apple.android.music.data.emoji.db.dao.a
            r0.<init>(r2)
            r2 = 1
            r3 = 0
            java.lang.Object r1 = p423ue.a.k(r1, r4, r0, r2, r3)
            return r1
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public java.lang.Object insert(com.apple.android.music.data.emoji.db.entities.Emoji r4, kotlin.coroutines.Continuation<? super java.lang.Long> r5) {
            r3 = this;
            androidx.room.w r0 = r3.__db
            com.apple.android.music.common.e0 r1 = new com.apple.android.music.common.e0
            r2 = 1
            r1.<init>(r3, r2, r4)
            r3 = 0
            r4 = 1
            java.lang.Object r3 = p423ue.a.k(r0, r5, r1, r3, r4)
            return r3
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public java.lang.Object insert(java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r3 = this;
            androidx.room.w r0 = r3.__db
            Aa.h r1 = new Aa.h
            r2 = 6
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

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public java.lang.Object resetAutoIncrementNumber(kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r3 = this;
            androidx.room.w r3 = r3.__db
            I.U0 r0 = new I.U0
            r1 = 3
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

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public java.lang.Object size(kotlin.coroutines.Continuation<? super java.lang.Long> r4) {
            r3 = this;
            androidx.room.w r3 = r3.__db
            Ck.o r0 = new Ck.o
            r1 = 3
            r0.<init>(r1)
            r1 = 1
            r2 = 0
            java.lang.Object r3 = p423ue.a.k(r3, r4, r0, r1, r2)
            return r3
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public java.lang.Object update(com.apple.android.music.data.emoji.db.entities.Emoji[] r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r3 = this;
            androidx.room.w r0 = r3.__db
            V.z r1 = new V.z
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
}

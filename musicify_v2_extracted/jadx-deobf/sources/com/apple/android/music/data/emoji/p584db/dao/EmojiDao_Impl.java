package com.apple.android.music.data.emoji.p584db.dao;

import androidx.room.AbstractC9486e;
import androidx.room.AbstractC9487f;
import androidx.room.AbstractC9504w;
import androidx.room.C9459B;
import androidx.room.C9507z;
import bi.C10085x;
import com.apple.android.music.collection.mediaapi.fragment.C10996k0;
import com.apple.android.music.common.C11841e0;
import com.apple.android.music.data.emoji.p584db.entities.Emoji;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.playback.util.PlayerConstants;
import fi.EnumC18475a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0102h;
import p032Ba.C0331q;
import p040Bi.C0414e;
import p064Ck.C0695i0;
import p064Ck.C0706o;
import p067D1.C0747b;
import p133G3.C1491f;
import p170I.C2081U0;
import p170I.C2085W0;
import p293O.C4271z1;
import p437V.C6954z;
import p558b0.C9631Q1;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p812p5.C21517a;
import p899ue.C23512a;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\r\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\r\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0014\u0010\u000eJ$\u0010\u0016\u001a\u00020\u00112\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0015\"\u00020\bH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\u001a\u0010\u0019J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\u001b\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ$\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000fH\u0096@¢\u0006\u0004\b \u0010\u0012J\u0010\u0010!\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b!\u0010\u0019J\u0010\u0010\"\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\"\u0010\u0019J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010$\u001a\u00020#H\u0096@¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-¨\u00060"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;", "Landroidx/room/w;", "__db", "<init>", "(Landroidx/room/w;)V", "Lo5/c;", "statement", "Lcom/apple/android/music/data/emoji/db/entities/Emoji;", "__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmoji", "(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/Emoji;", EmojiClass.TABLE_NAME, "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "emojiList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emojiGroup", "delete", "", "update", "([Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllEmojis", "emojiId", "getVariationsOfEmoji", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "codePoints", "getEmojiByCodePoints", "deleteAllRecord", "resetAutoIncrementNumber", "Lp5/a;", "completeQuery", "getEmojis", "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/w;", "Landroidx/room/f;", "__insertAdapterOfEmoji", "Landroidx/room/f;", "Landroidx/room/e;", "__deleteAdapterOfEmoji", "Landroidx/room/e;", "__updateAdapterOfEmoji", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EmojiDao_Impl implements EmojiDao {
    private final AbstractC9504w __db;
    private final AbstractC9486e<Emoji> __deleteAdapterOfEmoji;
    private final AbstractC9487f<Emoji> __insertAdapterOfEmoji;
    private final AbstractC9486e<Emoji> __updateAdapterOfEmoji;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl$Companion;", "", "<init>", "()V", "", "Lvi/d;", "getRequiredConverters", "()Ljava/util/List;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final List<InterfaceC23815d<?>> getRequiredConverters() {
            return C10085x.f36819a;
        }

        private Companion() {
        }
    }

    public EmojiDao_Impl(AbstractC9504w __db) {
        C19981l.m26525g(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfEmoji = new AbstractC9487f<Emoji>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.1
            @Override // androidx.room.AbstractC9487f
            public String createQuery() {
                return "INSERT OR REPLACE INTO `emoji` (`id`,`code_point`,`emoji_group_id`,`emoji_subgroup_id`,`status`,`name`,`has_variation`,`variation_of_emoji_id`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.AbstractC9487f
            public void bind(InterfaceC21052c statement, Emoji entity) {
                C19981l.m26525g(statement, "statement");
                C19981l.m26525g(entity, "entity");
                statement.mo13848y(1, entity.getId());
                statement.mo13840J(2, entity.getCodePoint());
                statement.mo13848y(3, entity.getEmojiGroupId());
                statement.mo13848y(4, entity.getEmojiSubGroupId());
                statement.mo13840J(5, entity.getStatus());
                statement.mo13840J(6, entity.getName());
                statement.mo13848y(7, entity.getHasVariation() ? 1L : 0L);
                statement.mo13848y(8, entity.getVariationOf());
            }
        };
        this.__deleteAdapterOfEmoji = new AbstractC9486e<Emoji>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.2
            @Override // androidx.room.AbstractC9486e
            public String createQuery() {
                return "DELETE FROM `emoji` WHERE `id` = ?";
            }

            @Override // androidx.room.AbstractC9486e
            public void bind(InterfaceC21052c statement, Emoji entity) {
                C19981l.m26525g(statement, "statement");
                C19981l.m26525g(entity, "entity");
                statement.mo13848y(1, entity.getId());
            }
        };
        this.__updateAdapterOfEmoji = new AbstractC9486e<Emoji>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.3
            @Override // androidx.room.AbstractC9486e
            public String createQuery() {
                return "UPDATE OR ABORT `emoji` SET `id` = ?,`code_point` = ?,`emoji_group_id` = ?,`emoji_subgroup_id` = ?,`status` = ?,`name` = ?,`has_variation` = ?,`variation_of_emoji_id` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.AbstractC9486e
            public void bind(InterfaceC21052c statement, Emoji entity) {
                C19981l.m26525g(statement, "statement");
                C19981l.m26525g(entity, "entity");
                statement.mo13848y(1, entity.getId());
                statement.mo13840J(2, entity.getCodePoint());
                statement.mo13848y(3, entity.getEmojiGroupId());
                statement.mo13848y(4, entity.getEmojiSubGroupId());
                statement.mo13840J(5, entity.getStatus());
                statement.mo13840J(6, entity.getName());
                statement.mo13848y(7, entity.getHasVariation() ? 1L : 0L);
                statement.mo13848y(8, entity.getVariationOf());
                statement.mo13848y(9, entity.getId());
            }
        };
    }

    /* JADX INFO: renamed from: __entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmoji */
    private final Emoji m16243xc036ac25(InterfaceC21052c statement) {
        int iM736e = C0414e.m736e(statement, "id");
        int iM736e2 = C0414e.m736e(statement, EmojiClass.COLUMN_EMOJI_CODE_POINT);
        int iM736e3 = C0414e.m736e(statement, "emoji_group_id");
        int iM736e4 = C0414e.m736e(statement, EmojiClass.COLUMN_EMOJI_SUBGROUP_ID);
        int iM736e5 = C0414e.m736e(statement, EmojiClass.COLUMN_EMOJI_STATUS);
        int iM736e6 = C0414e.m736e(statement, "name");
        int iM736e7 = C0414e.m736e(statement, EmojiClass.COLUMN_EMOJI_HAS_VARIATION);
        int iM736e8 = C0414e.m736e(statement, EmojiClass.COLUMN_VARIATION_OF);
        long jMo13845n0 = iM736e == -1 ? 0L : statement.mo13845n0(iM736e);
        if (iM736e2 == -1) {
            throw new IllegalStateException("Missing value for a NON-NULL column 'code_point', found NULL value instead.");
        }
        String strMo13849y0 = statement.mo13849y0(iM736e2);
        long jMo13845n1 = iM736e3 == -1 ? 0L : statement.mo13845n0(iM736e3);
        long jMo13845n2 = iM736e4 == -1 ? 0L : statement.mo13845n0(iM736e4);
        if (iM736e5 == -1) {
            throw new IllegalStateException("Missing value for a NON-NULL column 'status', found NULL value instead.");
        }
        String strMo13849y1 = statement.mo13849y0(iM736e5);
        if (iM736e6 == -1) {
            throw new IllegalStateException("Missing value for a NON-NULL column 'name', found NULL value instead.");
        }
        String strMo13849y2 = statement.mo13849y0(iM736e6);
        boolean z10 = false;
        if (iM736e7 != -1 && ((int) statement.mo13845n0(iM736e7)) != 0) {
            z10 = true;
        }
        return new Emoji(jMo13845n0, strMo13849y0, jMo13845n1, jMo13845n2, strMo13849y1, strMo13849y2, z10, iM736e8 != -1 ? statement.mo13845n0(iM736e8) : 0L, null, 256, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit delete$lambda$2(EmojiDao_Impl emojiDao_Impl, Emoji emoji, InterfaceC21050a _connection) {
        C19981l.m26525g(_connection, "_connection");
        emojiDao_Impl.__deleteAdapterOfEmoji.handle(_connection, emoji);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteAllRecord$lambda$8(String str, InterfaceC21050a _connection) throws Exception {
        C19981l.m26525g(_connection, "_connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0(str);
        try {
            interfaceC21052cMo24558J0.mo13839H0();
            return Unit.f64582a;
        } finally {
            interfaceC21052cMo24558J0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getAllEmojis$lambda$5(String str, InterfaceC21050a _connection) throws Exception {
        C19981l.m26525g(_connection, "_connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0(str);
        try {
            int iM737f = C0414e.m737f(interfaceC21052cMo24558J0, "id");
            int iM737f2 = C0414e.m737f(interfaceC21052cMo24558J0, EmojiClass.COLUMN_EMOJI_CODE_POINT);
            int iM737f3 = C0414e.m737f(interfaceC21052cMo24558J0, "emoji_group_id");
            int iM737f4 = C0414e.m737f(interfaceC21052cMo24558J0, EmojiClass.COLUMN_EMOJI_SUBGROUP_ID);
            int iM737f5 = C0414e.m737f(interfaceC21052cMo24558J0, EmojiClass.COLUMN_EMOJI_STATUS);
            int iM737f6 = C0414e.m737f(interfaceC21052cMo24558J0, "name");
            int iM737f7 = C0414e.m737f(interfaceC21052cMo24558J0, EmojiClass.COLUMN_EMOJI_HAS_VARIATION);
            int iM737f8 = C0414e.m737f(interfaceC21052cMo24558J0, EmojiClass.COLUMN_VARIATION_OF);
            ArrayList arrayList = new ArrayList();
            while (interfaceC21052cMo24558J0.mo13839H0()) {
                arrayList.add(new Emoji(interfaceC21052cMo24558J0.mo13845n0(iM737f), interfaceC21052cMo24558J0.mo13849y0(iM737f2), interfaceC21052cMo24558J0.mo13845n0(iM737f3), interfaceC21052cMo24558J0.mo13845n0(iM737f4), interfaceC21052cMo24558J0.mo13849y0(iM737f5), interfaceC21052cMo24558J0.mo13849y0(iM737f6), ((int) interfaceC21052cMo24558J0.mo13845n0(iM737f7)) != 0, interfaceC21052cMo24558J0.mo13845n0(iM737f8), null, 256, null));
            }
            interfaceC21052cMo24558J0.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC21052cMo24558J0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getEmojiByCodePoints$lambda$7(String str, List list, InterfaceC21050a _connection) throws Exception {
        C19981l.m26525g(_connection, "_connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0(str);
        try {
            Iterator it = list.iterator();
            int i10 = 1;
            while (it.hasNext()) {
                interfaceC21052cMo24558J0.mo13840J(i10, (String) it.next());
                i10++;
            }
            int iM737f = C0414e.m737f(interfaceC21052cMo24558J0, "id");
            int iM737f2 = C0414e.m737f(interfaceC21052cMo24558J0, EmojiClass.COLUMN_EMOJI_CODE_POINT);
            int iM737f3 = C0414e.m737f(interfaceC21052cMo24558J0, "emoji_group_id");
            int iM737f4 = C0414e.m737f(interfaceC21052cMo24558J0, EmojiClass.COLUMN_EMOJI_SUBGROUP_ID);
            int iM737f5 = C0414e.m737f(interfaceC21052cMo24558J0, EmojiClass.COLUMN_EMOJI_STATUS);
            int iM737f6 = C0414e.m737f(interfaceC21052cMo24558J0, "name");
            int iM737f7 = C0414e.m737f(interfaceC21052cMo24558J0, EmojiClass.COLUMN_EMOJI_HAS_VARIATION);
            int iM737f8 = C0414e.m737f(interfaceC21052cMo24558J0, EmojiClass.COLUMN_VARIATION_OF);
            ArrayList arrayList = new ArrayList();
            while (interfaceC21052cMo24558J0.mo13839H0()) {
                arrayList.add(new Emoji(interfaceC21052cMo24558J0.mo13845n0(iM737f), interfaceC21052cMo24558J0.mo13849y0(iM737f2), interfaceC21052cMo24558J0.mo13845n0(iM737f3), interfaceC21052cMo24558J0.mo13845n0(iM737f4), interfaceC21052cMo24558J0.mo13849y0(iM737f5), interfaceC21052cMo24558J0.mo13849y0(iM737f6), ((int) interfaceC21052cMo24558J0.mo13845n0(iM737f7)) != 0, interfaceC21052cMo24558J0.mo13845n0(iM737f8), null, 256, null));
            }
            return arrayList;
        } finally {
            interfaceC21052cMo24558J0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getEmojis$lambda$10(String str, C9507z c9507z, EmojiDao_Impl emojiDao_Impl, InterfaceC21050a _connection) throws Exception {
        C19981l.m26525g(_connection, "_connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0(str);
        try {
            c9507z.f34364a.invoke(interfaceC21052cMo24558J0);
            ArrayList arrayList = new ArrayList();
            while (interfaceC21052cMo24558J0.mo13839H0()) {
                arrayList.add(emojiDao_Impl.m16243xc036ac25(interfaceC21052cMo24558J0));
            }
            interfaceC21052cMo24558J0.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC21052cMo24558J0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getVariationsOfEmoji$lambda$6(String str, long j10, InterfaceC21050a _connection) throws Exception {
        C19981l.m26525g(_connection, "_connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0(str);
        try {
            interfaceC21052cMo24558J0.mo13848y(1, j10);
            int iM737f = C0414e.m737f(interfaceC21052cMo24558J0, "id");
            int iM737f2 = C0414e.m737f(interfaceC21052cMo24558J0, EmojiClass.COLUMN_EMOJI_CODE_POINT);
            int iM737f3 = C0414e.m737f(interfaceC21052cMo24558J0, "emoji_group_id");
            int iM737f4 = C0414e.m737f(interfaceC21052cMo24558J0, EmojiClass.COLUMN_EMOJI_SUBGROUP_ID);
            int iM737f5 = C0414e.m737f(interfaceC21052cMo24558J0, EmojiClass.COLUMN_EMOJI_STATUS);
            int iM737f6 = C0414e.m737f(interfaceC21052cMo24558J0, "name");
            int iM737f7 = C0414e.m737f(interfaceC21052cMo24558J0, EmojiClass.COLUMN_EMOJI_HAS_VARIATION);
            int iM737f8 = C0414e.m737f(interfaceC21052cMo24558J0, EmojiClass.COLUMN_VARIATION_OF);
            ArrayList arrayList = new ArrayList();
            while (interfaceC21052cMo24558J0.mo13839H0()) {
                arrayList.add(new Emoji(interfaceC21052cMo24558J0.mo13845n0(iM737f), interfaceC21052cMo24558J0.mo13849y0(iM737f2), interfaceC21052cMo24558J0.mo13845n0(iM737f3), interfaceC21052cMo24558J0.mo13845n0(iM737f4), interfaceC21052cMo24558J0.mo13849y0(iM737f5), interfaceC21052cMo24558J0.mo13849y0(iM737f6), ((int) interfaceC21052cMo24558J0.mo13845n0(iM737f7)) != 0, interfaceC21052cMo24558J0.mo13845n0(iM737f8), null, 256, null));
            }
            interfaceC21052cMo24558J0.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC21052cMo24558J0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insert$lambda$0(EmojiDao_Impl emojiDao_Impl, Emoji emoji, InterfaceC21050a _connection) {
        C19981l.m26525g(_connection, "_connection");
        return emojiDao_Impl.__insertAdapterOfEmoji.insertAndReturnId(_connection, emoji);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insert$lambda$1(EmojiDao_Impl emojiDao_Impl, List list, InterfaceC21050a _connection) {
        C19981l.m26525g(_connection, "_connection");
        emojiDao_Impl.__insertAdapterOfEmoji.insert(_connection, list);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resetAutoIncrementNumber$lambda$9(String str, InterfaceC21050a _connection) throws Exception {
        C19981l.m26525g(_connection, "_connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0(str);
        try {
            interfaceC21052cMo24558J0.mo13839H0();
            return Unit.f64582a;
        } finally {
            interfaceC21052cMo24558J0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long size$lambda$4(String str, InterfaceC21050a _connection) throws Exception {
        C19981l.m26525g(_connection, "_connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0(str);
        try {
            return interfaceC21052cMo24558J0.mo13839H0() ? interfaceC21052cMo24558J0.mo13845n0(0) : 0L;
        } finally {
            interfaceC21052cMo24558J0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit update$lambda$3(EmojiDao_Impl emojiDao_Impl, Emoji[] emojiArr, InterfaceC21050a _connection) {
        C19981l.m26525g(_connection, "_connection");
        emojiDao_Impl.__updateAdapterOfEmoji.handleMultiple(_connection, emojiArr);
        return Unit.f64582a;
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiDao
    public Object delete(Emoji emoji, Continuation<? super Unit> continuation) throws Throwable {
        Object objM29831k = C23512a.m29831k(this.__db, continuation, new C4271z1(this, 6, emoji), false, true);
        return objM29831k == EnumC18475a.COROUTINE_SUSPENDED ? objM29831k : Unit.f64582a;
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiDao
    public Object deleteAllRecord(Continuation<? super Unit> continuation) throws Throwable {
        Object objM29831k = C23512a.m29831k(this.__db, continuation, new C0331q(4), false, true);
        return objM29831k == EnumC18475a.COROUTINE_SUSPENDED ? objM29831k : Unit.f64582a;
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiDao
    public Object getAllEmojis(Continuation<? super List<Emoji>> continuation) {
        return C23512a.m29831k(this.__db, continuation, new C2085W0(4), true, false);
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiDao
    public Object getEmojiByCodePoints(List<String> list, Continuation<? super List<Emoji>> continuation) {
        StringBuilder sbM2562c = C1491f.m2562c("SELECT * FROM emoji WHERE code_point IN (");
        C0747b.m1360c(list.size(), sbM2562c);
        sbM2562c.append(")");
        String string = sbM2562c.toString();
        C19981l.m26524f(string, "toString(...)");
        return C23512a.m29831k(this.__db, continuation, new C10996k0(string, 2, list), true, false);
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiDao
    public Object getEmojis(C21517a c21517a, Continuation<? super List<Emoji>> continuation) {
        int i10 = 2;
        TreeMap<Integer, C9459B> treeMap = C9459B.f34120h;
        C9459B c9459bM13811a = C9459B.a.m13811a(c21517a);
        String strMo13810b = c9459bM13811a.mo13810b();
        return C23512a.m29831k(this.__db, continuation, new C9631Q1(strMo13810b, new C9507z(strMo13810b, new C0695i0(c9459bM13811a, i10)), this, i10), true, false);
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiDao
    public Object getVariationsOfEmoji(final long j10, Continuation<? super List<Emoji>> continuation) {
        return C23512a.m29831k(this.__db, continuation, new InterfaceC21233l() { // from class: com.apple.android.music.data.emoji.db.dao.a
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                return EmojiDao_Impl.getVariationsOfEmoji$lambda$6("SELECT * FROM emoji WHERE variation_of_emoji_id = ?", j10, (InterfaceC21050a) obj);
            }
        }, true, false);
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiDao
    public Object insert(Emoji emoji, Continuation<? super Long> continuation) {
        return C23512a.m29831k(this.__db, continuation, new C11841e0(this, 1, emoji), false, true);
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiDao
    public Object resetAutoIncrementNumber(Continuation<? super Unit> continuation) throws Throwable {
        Object objM29831k = C23512a.m29831k(this.__db, continuation, new C2081U0(3), false, true);
        return objM29831k == EnumC18475a.COROUTINE_SUSPENDED ? objM29831k : Unit.f64582a;
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiDao
    public Object size(Continuation<? super Long> continuation) {
        return C23512a.m29831k(this.__db, continuation, new C0706o(3), true, false);
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiDao
    public Object update(Emoji[] emojiArr, Continuation<? super Unit> continuation) throws Throwable {
        Object objM29831k = C23512a.m29831k(this.__db, continuation, new C6954z(this, 2, emojiArr), false, true);
        return objM29831k == EnumC18475a.COROUTINE_SUSPENDED ? objM29831k : Unit.f64582a;
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiDao
    public Object insert(List<Emoji> list, Continuation<? super Unit> continuation) throws Throwable {
        Object objM29831k = C23512a.m29831k(this.__db, continuation, new C0102h(this, 6, list), false, true);
        return objM29831k == EnumC18475a.COROUTINE_SUSPENDED ? objM29831k : Unit.f64582a;
    }
}

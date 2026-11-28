package com.apple.android.music.data.emoji.db.dao;

import Aa.h;
import Ba.C0974q;
import Bi.e;
import Ck.C1030o;
import Ck.i0;
import G3.f;
import I.U0;
import I.W0;
import O.z1;
import V.C2534z;
import androidx.room.AbstractC2971e;
import androidx.room.AbstractC2972f;
import androidx.room.B;
import androidx.room.w;
import androidx.room.z;
import com.apple.android.music.collection.mediaapi.fragment.C3295k0;
import com.apple.android.music.common.C3457e0;
import com.apple.android.music.data.emoji.db.entities.Emoji;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.playback.util.PlayerConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p024b0.Q1;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\r\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\r\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0014\u0010\u000eJ$\u0010\u0016\u001a\u00020\u00112\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0015\"\u00020\bH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\u001a\u0010\u0019J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\u001b\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ$\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000fH\u0096@¢\u0006\u0004\b \u0010\u0012J\u0010\u0010!\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b!\u0010\u0019J\u0010\u0010\"\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\"\u0010\u0019J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010$\u001a\u00020#H\u0096@¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-¨\u00060"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;", "Landroidx/room/w;", "__db", "<init>", "(Landroidx/room/w;)V", "Lo5/c;", "statement", "Lcom/apple/android/music/data/emoji/db/entities/Emoji;", "__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmoji", "(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/Emoji;", EmojiClass.TABLE_NAME, "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "emojiList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emojiGroup", "delete", "", "update", "([Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllEmojis", "emojiId", "getVariationsOfEmoji", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "codePoints", "getEmojiByCodePoints", "deleteAllRecord", "resetAutoIncrementNumber", "Lp5/a;", "completeQuery", "getEmojis", "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/w;", "Landroidx/room/f;", "__insertAdapterOfEmoji", "Landroidx/room/f;", "Landroidx/room/e;", "__deleteAdapterOfEmoji", "Landroidx/room/e;", "__updateAdapterOfEmoji", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiDao_Impl implements EmojiDao {
    private final w __db;
    private final AbstractC2971e<Emoji> __deleteAdapterOfEmoji;
    private final AbstractC2972f<Emoji> __insertAdapterOfEmoji;
    private final AbstractC2971e<Emoji> __updateAdapterOfEmoji;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl$Companion;", "", "<init>", "()V", "", "Lvi/d;", "getRequiredConverters", "()Ljava/util/List;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final List<p445vi.d<?>> getRequiredConverters() {
            return x.f36258a;
        }

        private Companion() {
        }
    }

    public EmojiDao_Impl(w __db) {
        l.g(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfEmoji = new AbstractC2972f<Emoji>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.1
            @Override // androidx.room.AbstractC2972f
            public String createQuery() {
                return "INSERT OR REPLACE INTO `emoji` (`id`,`code_point`,`emoji_group_id`,`emoji_subgroup_id`,`status`,`name`,`has_variation`,`variation_of_emoji_id`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.AbstractC2972f
            public void bind(p295o5.c statement, Emoji entity) {
                l.g(statement, "statement");
                l.g(entity, "entity");
                statement.y(1, entity.getId());
                statement.J(2, entity.getCodePoint());
                statement.y(3, entity.getEmojiGroupId());
                statement.y(4, entity.getEmojiSubGroupId());
                statement.J(5, entity.getStatus());
                statement.J(6, entity.getName());
                statement.y(7, entity.getHasVariation() ? 1L : 0L);
                statement.y(8, entity.getVariationOf());
            }
        };
        this.__deleteAdapterOfEmoji = new AbstractC2971e<Emoji>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.2
            @Override // androidx.room.AbstractC2971e
            public String createQuery() {
                return "DELETE FROM `emoji` WHERE `id` = ?";
            }

            @Override // androidx.room.AbstractC2971e
            public void bind(p295o5.c statement, Emoji entity) {
                l.g(statement, "statement");
                l.g(entity, "entity");
                statement.y(1, entity.getId());
            }
        };
        this.__updateAdapterOfEmoji = new AbstractC2971e<Emoji>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.3
            @Override // androidx.room.AbstractC2971e
            public String createQuery() {
                return "UPDATE OR ABORT `emoji` SET `id` = ?,`code_point` = ?,`emoji_group_id` = ?,`emoji_subgroup_id` = ?,`status` = ?,`name` = ?,`has_variation` = ?,`variation_of_emoji_id` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.AbstractC2971e
            public void bind(p295o5.c statement, Emoji entity) {
                l.g(statement, "statement");
                l.g(entity, "entity");
                statement.y(1, entity.getId());
                statement.J(2, entity.getCodePoint());
                statement.y(3, entity.getEmojiGroupId());
                statement.y(4, entity.getEmojiSubGroupId());
                statement.J(5, entity.getStatus());
                statement.J(6, entity.getName());
                statement.y(7, entity.getHasVariation() ? 1L : 0L);
                statement.y(8, entity.getVariationOf());
                statement.y(9, entity.getId());
            }
        };
    }

    private final Emoji __entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmoji(p295o5.c statement) {
        int iE = e.e(statement, "id");
        int iE2 = e.e(statement, EmojiClass.COLUMN_EMOJI_CODE_POINT);
        int iE3 = e.e(statement, "emoji_group_id");
        int iE4 = e.e(statement, EmojiClass.COLUMN_EMOJI_SUBGROUP_ID);
        int iE5 = e.e(statement, EmojiClass.COLUMN_EMOJI_STATUS);
        int iE6 = e.e(statement, "name");
        int iE7 = e.e(statement, EmojiClass.COLUMN_EMOJI_HAS_VARIATION);
        int iE8 = e.e(statement, EmojiClass.COLUMN_VARIATION_OF);
        long jN0 = iE == -1 ? 0L : statement.n0(iE);
        if (iE2 == -1) {
            throw new IllegalStateException("Missing value for a NON-NULL column 'code_point', found NULL value instead.");
        }
        String strY0 = statement.y0(iE2);
        long jN1 = iE3 == -1 ? 0L : statement.n0(iE3);
        long jN2 = iE4 == -1 ? 0L : statement.n0(iE4);
        if (iE5 == -1) {
            throw new IllegalStateException("Missing value for a NON-NULL column 'status', found NULL value instead.");
        }
        String strY1 = statement.y0(iE5);
        if (iE6 == -1) {
            throw new IllegalStateException("Missing value for a NON-NULL column 'name', found NULL value instead.");
        }
        String strY2 = statement.y0(iE6);
        boolean z10 = false;
        if (iE7 != -1 && ((int) statement.n0(iE7)) != 0) {
            z10 = true;
        }
        return new Emoji(jN0, strY0, jN1, jN2, strY1, strY2, z10, iE8 != -1 ? statement.n0(iE8) : 0L, null, 256, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit delete$lambda$2(EmojiDao_Impl emojiDao_Impl, Emoji emoji, p295o5.a _connection) {
        l.g(_connection, "_connection");
        emojiDao_Impl.__deleteAdapterOfEmoji.handle(_connection, emoji);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteAllRecord$lambda$8(String str, p295o5.a _connection) throws Exception {
        l.g(_connection, "_connection");
        p295o5.c cVarJ0 = _connection.J0(str);
        try {
            cVarJ0.H0();
            return Unit.f62964a;
        } finally {
            cVarJ0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getAllEmojis$lambda$5(String str, p295o5.a _connection) throws Exception {
        l.g(_connection, "_connection");
        p295o5.c cVarJ0 = _connection.J0(str);
        try {
            int iF = e.f(cVarJ0, "id");
            int iF2 = e.f(cVarJ0, EmojiClass.COLUMN_EMOJI_CODE_POINT);
            int iF3 = e.f(cVarJ0, "emoji_group_id");
            int iF4 = e.f(cVarJ0, EmojiClass.COLUMN_EMOJI_SUBGROUP_ID);
            int iF5 = e.f(cVarJ0, EmojiClass.COLUMN_EMOJI_STATUS);
            int iF6 = e.f(cVarJ0, "name");
            int iF7 = e.f(cVarJ0, EmojiClass.COLUMN_EMOJI_HAS_VARIATION);
            int iF8 = e.f(cVarJ0, EmojiClass.COLUMN_VARIATION_OF);
            ArrayList arrayList = new ArrayList();
            while (cVarJ0.H0()) {
                arrayList.add(new Emoji(cVarJ0.n0(iF), cVarJ0.y0(iF2), cVarJ0.n0(iF3), cVarJ0.n0(iF4), cVarJ0.y0(iF5), cVarJ0.y0(iF6), ((int) cVarJ0.n0(iF7)) != 0, cVarJ0.n0(iF8), null, 256, null));
            }
            cVarJ0.close();
            return arrayList;
        } catch (Throwable th2) {
            cVarJ0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getEmojiByCodePoints$lambda$7(String str, List list, p295o5.a _connection) throws Exception {
        l.g(_connection, "_connection");
        p295o5.c cVarJ0 = _connection.J0(str);
        try {
            Iterator it = list.iterator();
            int i10 = 1;
            while (it.hasNext()) {
                cVarJ0.J(i10, (String) it.next());
                i10++;
            }
            int iF = e.f(cVarJ0, "id");
            int iF2 = e.f(cVarJ0, EmojiClass.COLUMN_EMOJI_CODE_POINT);
            int iF3 = e.f(cVarJ0, "emoji_group_id");
            int iF4 = e.f(cVarJ0, EmojiClass.COLUMN_EMOJI_SUBGROUP_ID);
            int iF5 = e.f(cVarJ0, EmojiClass.COLUMN_EMOJI_STATUS);
            int iF6 = e.f(cVarJ0, "name");
            int iF7 = e.f(cVarJ0, EmojiClass.COLUMN_EMOJI_HAS_VARIATION);
            int iF8 = e.f(cVarJ0, EmojiClass.COLUMN_VARIATION_OF);
            ArrayList arrayList = new ArrayList();
            while (cVarJ0.H0()) {
                arrayList.add(new Emoji(cVarJ0.n0(iF), cVarJ0.y0(iF2), cVarJ0.n0(iF3), cVarJ0.n0(iF4), cVarJ0.y0(iF5), cVarJ0.y0(iF6), ((int) cVarJ0.n0(iF7)) != 0, cVarJ0.n0(iF8), null, 256, null));
            }
            return arrayList;
        } finally {
            cVarJ0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getEmojis$lambda$10(String str, z zVar, EmojiDao_Impl emojiDao_Impl, p295o5.a _connection) throws Exception {
        l.g(_connection, "_connection");
        p295o5.c cVarJ0 = _connection.J0(str);
        try {
            zVar.f33848a.invoke(cVarJ0);
            ArrayList arrayList = new ArrayList();
            while (cVarJ0.H0()) {
                arrayList.add(emojiDao_Impl.__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmoji(cVarJ0));
            }
            cVarJ0.close();
            return arrayList;
        } catch (Throwable th2) {
            cVarJ0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getVariationsOfEmoji$lambda$6(String str, long j10, p295o5.a _connection) throws Exception {
        l.g(_connection, "_connection");
        p295o5.c cVarJ0 = _connection.J0(str);
        try {
            cVarJ0.y(1, j10);
            int iF = e.f(cVarJ0, "id");
            int iF2 = e.f(cVarJ0, EmojiClass.COLUMN_EMOJI_CODE_POINT);
            int iF3 = e.f(cVarJ0, "emoji_group_id");
            int iF4 = e.f(cVarJ0, EmojiClass.COLUMN_EMOJI_SUBGROUP_ID);
            int iF5 = e.f(cVarJ0, EmojiClass.COLUMN_EMOJI_STATUS);
            int iF6 = e.f(cVarJ0, "name");
            int iF7 = e.f(cVarJ0, EmojiClass.COLUMN_EMOJI_HAS_VARIATION);
            int iF8 = e.f(cVarJ0, EmojiClass.COLUMN_VARIATION_OF);
            ArrayList arrayList = new ArrayList();
            while (cVarJ0.H0()) {
                arrayList.add(new Emoji(cVarJ0.n0(iF), cVarJ0.y0(iF2), cVarJ0.n0(iF3), cVarJ0.n0(iF4), cVarJ0.y0(iF5), cVarJ0.y0(iF6), ((int) cVarJ0.n0(iF7)) != 0, cVarJ0.n0(iF8), null, 256, null));
            }
            cVarJ0.close();
            return arrayList;
        } catch (Throwable th2) {
            cVarJ0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insert$lambda$0(EmojiDao_Impl emojiDao_Impl, Emoji emoji, p295o5.a _connection) {
        l.g(_connection, "_connection");
        return emojiDao_Impl.__insertAdapterOfEmoji.insertAndReturnId(_connection, emoji);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insert$lambda$1(EmojiDao_Impl emojiDao_Impl, List list, p295o5.a _connection) {
        l.g(_connection, "_connection");
        emojiDao_Impl.__insertAdapterOfEmoji.insert(_connection, list);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resetAutoIncrementNumber$lambda$9(String str, p295o5.a _connection) throws Exception {
        l.g(_connection, "_connection");
        p295o5.c cVarJ0 = _connection.J0(str);
        try {
            cVarJ0.H0();
            return Unit.f62964a;
        } finally {
            cVarJ0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long size$lambda$4(String str, p295o5.a _connection) throws Exception {
        l.g(_connection, "_connection");
        p295o5.c cVarJ0 = _connection.J0(str);
        try {
            return cVarJ0.H0() ? cVarJ0.n0(0) : 0L;
        } finally {
            cVarJ0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit update$lambda$3(EmojiDao_Impl emojiDao_Impl, Emoji[] emojiArr, p295o5.a _connection) {
        l.g(_connection, "_connection");
        emojiDao_Impl.__updateAdapterOfEmoji.handleMultiple(_connection, emojiArr);
        return Unit.f62964a;
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public Object delete(Emoji emoji, Continuation<? super Unit> continuation) throws Throwable {
        Object objK = p423ue.a.k(this.__db, continuation, new z1(this, 6, emoji), false, true);
        return objK == p129fi.a.COROUTINE_SUSPENDED ? objK : Unit.f62964a;
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public Object deleteAllRecord(Continuation<? super Unit> continuation) throws Throwable {
        Object objK = p423ue.a.k(this.__db, continuation, new C0974q(4), false, true);
        return objK == p129fi.a.COROUTINE_SUSPENDED ? objK : Unit.f62964a;
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public Object getAllEmojis(Continuation<? super List<Emoji>> continuation) {
        return p423ue.a.k(this.__db, continuation, new W0(4), true, false);
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public Object getEmojiByCodePoints(List<String> list, Continuation<? super List<Emoji>> continuation) {
        StringBuilder sbC = f.c("SELECT * FROM emoji WHERE code_point IN (");
        D1.b.c(list.size(), sbC);
        sbC.append(")");
        String string = sbC.toString();
        l.f(string, "toString(...)");
        return p423ue.a.k(this.__db, continuation, new C3295k0(string, 2, list), true, false);
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public Object getEmojis(p316p5.a aVar, Continuation<? super List<Emoji>> continuation) {
        int i10 = 2;
        TreeMap<Integer, B> treeMap = B.f33607h;
        B bA = B.a.a(aVar);
        String strB = bA.b();
        return p423ue.a.k(this.__db, continuation, new Q1(strB, new z(strB, new i0(bA, i10)), this, i10), true, false);
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public Object getVariationsOfEmoji(final long j10, Continuation<? super List<Emoji>> continuation) {
        return p423ue.a.k(this.__db, continuation, new p308oi.l() { // from class: com.apple.android.music.data.emoji.db.dao.a
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                return EmojiDao_Impl.getVariationsOfEmoji$lambda$6("SELECT * FROM emoji WHERE variation_of_emoji_id = ?", j10, (p295o5.a) obj);
            }
        }, true, false);
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public Object insert(Emoji emoji, Continuation<? super Long> continuation) {
        return p423ue.a.k(this.__db, continuation, new C3457e0(this, 1, emoji), false, true);
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public Object resetAutoIncrementNumber(Continuation<? super Unit> continuation) throws Throwable {
        Object objK = p423ue.a.k(this.__db, continuation, new U0(3), false, true);
        return objK == p129fi.a.COROUTINE_SUSPENDED ? objK : Unit.f62964a;
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public Object size(Continuation<? super Long> continuation) {
        return p423ue.a.k(this.__db, continuation, new C1030o(3), true, false);
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public Object update(Emoji[] emojiArr, Continuation<? super Unit> continuation) throws Throwable {
        Object objK = p423ue.a.k(this.__db, continuation, new C2534z(this, 2, emojiArr), false, true);
        return objK == p129fi.a.COROUTINE_SUSPENDED ? objK : Unit.f62964a;
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiDao
    public Object insert(List<Emoji> list, Continuation<? super Unit> continuation) throws Throwable {
        Object objK = p423ue.a.k(this.__db, continuation, new h(this, 6, list), false, true);
        return objK == p129fi.a.COROUTINE_SUSPENDED ? objK : Unit.f62964a;
    }
}

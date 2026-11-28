package com.apple.android.music.data.emoji.db.dao;

import Bi.e;
import Ck.i0;
import K.H;
import O.C1777u;
import O.r;
import Q7.j;
import Sa.C2147v;
import androidx.room.AbstractC2971e;
import androidx.room.AbstractC2972f;
import androidx.room.B;
import androidx.room.w;
import androidx.room.z;
import com.apple.android.music.data.emoji.db.entities.EmojiSubGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\r\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\r\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0019\u0010\u0017J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$¨\u0006'"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;", "Landroidx/room/w;", "__db", "<init>", "(Landroidx/room/w;)V", "Lo5/c;", "statement", "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;", "__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiSubGroup", "(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;", "emojiSubGroup", "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "emojiSubGroupList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;)V", "update", "getAllSubGroups", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAllRecord", "resetAutoIncrementNumber", "Lp5/a;", "completeQuery", "getSubGroups", "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/w;", "Landroidx/room/f;", "__insertAdapterOfEmojiSubGroup", "Landroidx/room/f;", "Landroidx/room/e;", "__deleteAdapterOfEmojiSubGroup", "Landroidx/room/e;", "__updateAdapterOfEmojiSubGroup", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiSubGroupDao_Impl implements EmojiSubGroupDao {
    private final w __db;
    private final AbstractC2971e<EmojiSubGroup> __deleteAdapterOfEmojiSubGroup;
    private final AbstractC2972f<EmojiSubGroup> __insertAdapterOfEmojiSubGroup;
    private final AbstractC2971e<EmojiSubGroup> __updateAdapterOfEmojiSubGroup;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl$Companion;", "", "<init>", "()V", "", "Lvi/d;", "getRequiredConverters", "()Ljava/util/List;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    public EmojiSubGroupDao_Impl(w __db) {
        l.g(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfEmojiSubGroup = new AbstractC2972f<EmojiSubGroup>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.1
            @Override // androidx.room.AbstractC2972f
            public String createQuery() {
                return "INSERT OR REPLACE INTO `emoji_sub_group` (`id`,`emoji_group_id`,`name`) VALUES (nullif(?, 0),?,?)";
            }

            @Override // androidx.room.AbstractC2972f
            public void bind(p295o5.c statement, EmojiSubGroup entity) {
                l.g(statement, "statement");
                l.g(entity, "entity");
                statement.y(1, entity.getId());
                statement.y(2, entity.getEmojiGroupId());
                statement.J(3, entity.getName());
            }
        };
        this.__deleteAdapterOfEmojiSubGroup = new AbstractC2971e<EmojiSubGroup>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.2
            @Override // androidx.room.AbstractC2971e
            public String createQuery() {
                return "DELETE FROM `emoji_sub_group` WHERE `id` = ?";
            }

            @Override // androidx.room.AbstractC2971e
            public void bind(p295o5.c statement, EmojiSubGroup entity) {
                l.g(statement, "statement");
                l.g(entity, "entity");
                statement.y(1, entity.getId());
            }
        };
        this.__updateAdapterOfEmojiSubGroup = new AbstractC2971e<EmojiSubGroup>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.3
            @Override // androidx.room.AbstractC2971e
            public String createQuery() {
                return "UPDATE OR ABORT `emoji_sub_group` SET `id` = ?,`emoji_group_id` = ?,`name` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.AbstractC2971e
            public void bind(p295o5.c statement, EmojiSubGroup entity) {
                l.g(statement, "statement");
                l.g(entity, "entity");
                statement.y(1, entity.getId());
                statement.y(2, entity.getEmojiGroupId());
                statement.J(3, entity.getName());
                statement.y(4, entity.getId());
            }
        };
    }

    private final EmojiSubGroup __entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiSubGroup(p295o5.c statement) {
        int iE = e.e(statement, "id");
        int iE2 = e.e(statement, "emoji_group_id");
        int iE3 = e.e(statement, "name");
        int iN0 = iE == -1 ? 0 : (int) statement.n0(iE);
        long jN0 = iE2 == -1 ? 0L : statement.n0(iE2);
        if (iE3 != -1) {
            return new EmojiSubGroup(iN0, jN0, statement.y0(iE3), null, 8, null);
        }
        throw new IllegalStateException("Missing value for a NON-NULL column 'name', found NULL value instead.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit delete$lambda$2(EmojiSubGroupDao_Impl emojiSubGroupDao_Impl, EmojiSubGroup emojiSubGroup, p295o5.a _connection) {
        l.g(_connection, "_connection");
        emojiSubGroupDao_Impl.__deleteAdapterOfEmojiSubGroup.handle(_connection, emojiSubGroup);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteAllRecord$lambda$5(String str, p295o5.a _connection) throws Exception {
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
    public static final List getAllSubGroups$lambda$4(String str, p295o5.a _connection) throws Exception {
        l.g(_connection, "_connection");
        p295o5.c cVarJ0 = _connection.J0(str);
        try {
            int iF = e.f(cVarJ0, "id");
            int iF2 = e.f(cVarJ0, "emoji_group_id");
            int iF3 = e.f(cVarJ0, "name");
            ArrayList arrayList = new ArrayList();
            while (cVarJ0.H0()) {
                arrayList.add(new EmojiSubGroup((int) cVarJ0.n0(iF), cVarJ0.n0(iF2), cVarJ0.y0(iF3), null, 8, null));
            }
            cVarJ0.close();
            return arrayList;
        } catch (Throwable th2) {
            cVarJ0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getSubGroups$lambda$7(String str, z zVar, EmojiSubGroupDao_Impl emojiSubGroupDao_Impl, p295o5.a _connection) throws Exception {
        l.g(_connection, "_connection");
        p295o5.c cVarJ0 = _connection.J0(str);
        try {
            zVar.f33848a.invoke(cVarJ0);
            ArrayList arrayList = new ArrayList();
            while (cVarJ0.H0()) {
                arrayList.add(emojiSubGroupDao_Impl.__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiSubGroup(cVarJ0));
            }
            cVarJ0.close();
            return arrayList;
        } catch (Throwable th2) {
            cVarJ0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insert$lambda$0(EmojiSubGroupDao_Impl emojiSubGroupDao_Impl, EmojiSubGroup emojiSubGroup, p295o5.a _connection) {
        l.g(_connection, "_connection");
        return emojiSubGroupDao_Impl.__insertAdapterOfEmojiSubGroup.insertAndReturnId(_connection, emojiSubGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insert$lambda$1(EmojiSubGroupDao_Impl emojiSubGroupDao_Impl, List list, p295o5.a _connection) {
        l.g(_connection, "_connection");
        emojiSubGroupDao_Impl.__insertAdapterOfEmojiSubGroup.insert(_connection, list);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resetAutoIncrementNumber$lambda$6(String str, p295o5.a _connection) throws Exception {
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
    public static final Unit update$lambda$3(EmojiSubGroupDao_Impl emojiSubGroupDao_Impl, EmojiSubGroup emojiSubGroup, p295o5.a _connection) {
        l.g(_connection, "_connection");
        emojiSubGroupDao_Impl.__updateAdapterOfEmojiSubGroup.handle(_connection, emojiSubGroup);
        return Unit.f62964a;
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao
    public void delete(EmojiSubGroup emojiSubGroup) {
        l.g(emojiSubGroup, "emojiSubGroup");
        p423ue.a.j(this.__db, false, true, new r(this, 2, emojiSubGroup));
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao
    public Object deleteAllRecord(Continuation<? super Unit> continuation) throws Throwable {
        Object objK = p423ue.a.k(this.__db, continuation, new C1777u(1), false, true);
        return objK == p129fi.a.COROUTINE_SUSPENDED ? objK : Unit.f62964a;
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao
    public Object getAllSubGroups(Continuation<? super List<EmojiSubGroup>> continuation) {
        return p423ue.a.k(this.__db, continuation, new Bc.b(1), true, false);
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao
    public Object getSubGroups(p316p5.a aVar, Continuation<? super List<EmojiSubGroup>> continuation) {
        TreeMap<Integer, B> treeMap = B.f33607h;
        B bA = B.a.a(aVar);
        String strB = bA.b();
        return p423ue.a.k(this.__db, continuation, new Xb.b(strB, new z(strB, new i0(bA, 2)), this, 1), true, false);
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao
    public Object insert(EmojiSubGroup emojiSubGroup, Continuation<? super Long> continuation) {
        return p423ue.a.k(this.__db, continuation, new C2147v(this, 1, emojiSubGroup), false, true);
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao
    public Object resetAutoIncrementNumber(Continuation<? super Unit> continuation) throws Throwable {
        Object objK = p423ue.a.k(this.__db, continuation, new d(0), false, true);
        return objK == p129fi.a.COROUTINE_SUSPENDED ? objK : Unit.f62964a;
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao
    public void update(EmojiSubGroup emojiSubGroup) {
        l.g(emojiSubGroup, "emojiSubGroup");
        p423ue.a.j(this.__db, false, true, new j(this, 2, emojiSubGroup));
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao
    public Object insert(List<EmojiSubGroup> list, Continuation<? super Unit> continuation) throws Throwable {
        Object objK = p423ue.a.k(this.__db, continuation, new H(this, 4, list), false, true);
        return objK == p129fi.a.COROUTINE_SUSPENDED ? objK : Unit.f62964a;
    }
}

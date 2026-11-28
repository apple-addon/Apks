package com.apple.android.music.data.emoji.db.dao;

import Bi.e;
import Ck.i0;
import I.d1;
import I.e1;
import S.u1;
import Sa.P;
import androidx.room.AbstractC2971e;
import androidx.room.AbstractC2972f;
import androidx.room.B;
import androidx.room.w;
import androidx.room.z;
import com.apple.android.music.collection.mediaapi.fragment.C3266a1;
import com.apple.android.music.data.emoji.db.entities.EmojiGroup;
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
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\r\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\r\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0013\u0010\u000eJ$\u0010\u0015\u001a\u00020\u00112\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0014\"\u00020\bH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u001a\u0010\u0018J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010%¨\u0006("}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;", "Landroidx/room/w;", "__db", "<init>", "(Landroidx/room/w;)V", "Lo5/c;", "statement", "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;", "__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiGroup", "(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;", "emojiGroup", "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "emojiGroupList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "", "update", "([Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllGroups", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAllRecord", "resetAutoIncrementNumber", "Lp5/a;", "completeQuery", "getGroups", "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/w;", "Landroidx/room/f;", "__insertAdapterOfEmojiGroup", "Landroidx/room/f;", "Landroidx/room/e;", "__deleteAdapterOfEmojiGroup", "Landroidx/room/e;", "__updateAdapterOfEmojiGroup", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiGroupDao_Impl implements EmojiGroupDao {
    private final w __db;
    private final AbstractC2971e<EmojiGroup> __deleteAdapterOfEmojiGroup;
    private final AbstractC2972f<EmojiGroup> __insertAdapterOfEmojiGroup;
    private final AbstractC2971e<EmojiGroup> __updateAdapterOfEmojiGroup;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl$Companion;", "", "<init>", "()V", "", "Lvi/d;", "getRequiredConverters", "()Ljava/util/List;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    public EmojiGroupDao_Impl(w __db) {
        l.g(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfEmojiGroup = new AbstractC2972f<EmojiGroup>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.1
            @Override // androidx.room.AbstractC2972f
            public String createQuery() {
                return "INSERT OR REPLACE INTO `emoji_group` (`id`,`name`) VALUES (nullif(?, 0),?)";
            }

            @Override // androidx.room.AbstractC2972f
            public void bind(p295o5.c statement, EmojiGroup entity) {
                l.g(statement, "statement");
                l.g(entity, "entity");
                statement.y(1, entity.getId());
                statement.J(2, entity.getName());
            }
        };
        this.__deleteAdapterOfEmojiGroup = new AbstractC2971e<EmojiGroup>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.2
            @Override // androidx.room.AbstractC2971e
            public String createQuery() {
                return "DELETE FROM `emoji_group` WHERE `id` = ?";
            }

            @Override // androidx.room.AbstractC2971e
            public void bind(p295o5.c statement, EmojiGroup entity) {
                l.g(statement, "statement");
                l.g(entity, "entity");
                statement.y(1, entity.getId());
            }
        };
        this.__updateAdapterOfEmojiGroup = new AbstractC2971e<EmojiGroup>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.3
            @Override // androidx.room.AbstractC2971e
            public String createQuery() {
                return "UPDATE OR ABORT `emoji_group` SET `id` = ?,`name` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.AbstractC2971e
            public void bind(p295o5.c statement, EmojiGroup entity) {
                l.g(statement, "statement");
                l.g(entity, "entity");
                statement.y(1, entity.getId());
                statement.J(2, entity.getName());
                statement.y(3, entity.getId());
            }
        };
    }

    private final EmojiGroup __entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiGroup(p295o5.c statement) {
        int iE = e.e(statement, "id");
        int iE2 = e.e(statement, "name");
        int iN0 = iE == -1 ? 0 : (int) statement.n0(iE);
        if (iE2 != -1) {
            return new EmojiGroup(iN0, statement.y0(iE2), null, 4, null);
        }
        throw new IllegalStateException("Missing value for a NON-NULL column 'name', found NULL value instead.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit delete$lambda$2(EmojiGroupDao_Impl emojiGroupDao_Impl, EmojiGroup emojiGroup, p295o5.a _connection) {
        l.g(_connection, "_connection");
        emojiGroupDao_Impl.__deleteAdapterOfEmojiGroup.handle(_connection, emojiGroup);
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
    public static final List getAllGroups$lambda$4(String str, p295o5.a _connection) throws Exception {
        l.g(_connection, "_connection");
        p295o5.c cVarJ0 = _connection.J0(str);
        try {
            int iF = e.f(cVarJ0, "id");
            int iF2 = e.f(cVarJ0, "name");
            ArrayList arrayList = new ArrayList();
            while (cVarJ0.H0()) {
                arrayList.add(new EmojiGroup((int) cVarJ0.n0(iF), cVarJ0.y0(iF2), null, 4, null));
            }
            cVarJ0.close();
            return arrayList;
        } catch (Throwable th2) {
            cVarJ0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getGroups$lambda$7(String str, z zVar, EmojiGroupDao_Impl emojiGroupDao_Impl, p295o5.a _connection) throws Exception {
        l.g(_connection, "_connection");
        p295o5.c cVarJ0 = _connection.J0(str);
        try {
            zVar.f33848a.invoke(cVarJ0);
            ArrayList arrayList = new ArrayList();
            while (cVarJ0.H0()) {
                arrayList.add(emojiGroupDao_Impl.__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiGroup(cVarJ0));
            }
            cVarJ0.close();
            return arrayList;
        } catch (Throwable th2) {
            cVarJ0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insert$lambda$0(EmojiGroupDao_Impl emojiGroupDao_Impl, EmojiGroup emojiGroup, p295o5.a _connection) {
        l.g(_connection, "_connection");
        return emojiGroupDao_Impl.__insertAdapterOfEmojiGroup.insertAndReturnId(_connection, emojiGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insert$lambda$1(EmojiGroupDao_Impl emojiGroupDao_Impl, List list, p295o5.a _connection) {
        l.g(_connection, "_connection");
        emojiGroupDao_Impl.__insertAdapterOfEmojiGroup.insert(_connection, list);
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
    public static final Unit update$lambda$3(EmojiGroupDao_Impl emojiGroupDao_Impl, EmojiGroup[] emojiGroupArr, p295o5.a _connection) {
        l.g(_connection, "_connection");
        emojiGroupDao_Impl.__updateAdapterOfEmojiGroup.handleMultiple(_connection, emojiGroupArr);
        return Unit.f62964a;
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiGroupDao
    public Object delete(EmojiGroup emojiGroup, Continuation<? super Unit> continuation) throws Throwable {
        Object objK = p423ue.a.k(this.__db, continuation, new Q5.c(this, 2, emojiGroup), false, true);
        return objK == p129fi.a.COROUTINE_SUSPENDED ? objK : Unit.f62964a;
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiGroupDao
    public Object deleteAllRecord(Continuation<? super Unit> continuation) throws Throwable {
        Object objK = p423ue.a.k(this.__db, continuation, new e1(4), false, true);
        return objK == p129fi.a.COROUTINE_SUSPENDED ? objK : Unit.f62964a;
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiGroupDao
    public Object getAllGroups(Continuation<? super List<EmojiGroup>> continuation) {
        return p423ue.a.k(this.__db, continuation, new Dc.a(5), true, false);
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiGroupDao
    public Object getGroups(p316p5.a aVar, Continuation<? super List<EmojiGroup>> continuation) {
        int i10 = 2;
        TreeMap<Integer, B> treeMap = B.f33607h;
        B bA = B.a.a(aVar);
        String strB = bA.b();
        return p423ue.a.k(this.__db, continuation, new Y9.c(strB, new z(strB, new i0(bA, i10)), this, i10), true, false);
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiGroupDao
    public Object insert(EmojiGroup emojiGroup, Continuation<? super Long> continuation) {
        return p423ue.a.k(this.__db, continuation, new P(this, 4, emojiGroup), false, true);
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiGroupDao
    public Object resetAutoIncrementNumber(Continuation<? super Unit> continuation) throws Throwable {
        Object objK = p423ue.a.k(this.__db, continuation, new d1(5), false, true);
        return objK == p129fi.a.COROUTINE_SUSPENDED ? objK : Unit.f62964a;
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiGroupDao
    public Object update(EmojiGroup[] emojiGroupArr, Continuation<? super Unit> continuation) throws Throwable {
        Object objK = p423ue.a.k(this.__db, continuation, new C3266a1(this, 1, emojiGroupArr), false, true);
        return objK == p129fi.a.COROUTINE_SUSPENDED ? objK : Unit.f62964a;
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiGroupDao
    public Object insert(List<EmojiGroup> list, Continuation<? super Unit> continuation) throws Throwable {
        Object objK = p423ue.a.k(this.__db, continuation, new u1(this, 2, list), false, true);
        return objK == p129fi.a.COROUTINE_SUSPENDED ? objK : Unit.f62964a;
    }
}

package com.apple.android.music.data.emoji.p584db.dao;

import androidx.room.AbstractC9486e;
import androidx.room.AbstractC9487f;
import androidx.room.AbstractC9504w;
import androidx.room.C9459B;
import androidx.room.C9507z;
import bi.C10085x;
import com.apple.android.music.data.emoji.p584db.entities.EmojiSubGroup;
import fi.EnumC18475a;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p034Bc.C0349b;
import p040Bi.C0414e;
import p064Ck.C0695i0;
import p212K.C2955H;
import p293O.C4245r;
import p293O.C4254u;
import p343Q7.C4751j;
import p388Sa.C5817v;
import p488Xb.C7778b;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p812p5.C21517a;
import p899ue.C23512a;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\r\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\r\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0019\u0010\u0017J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$¨\u0006'"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;", "Landroidx/room/w;", "__db", "<init>", "(Landroidx/room/w;)V", "Lo5/c;", "statement", "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;", "__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiSubGroup", "(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;", "emojiSubGroup", "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "emojiSubGroupList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;)V", "update", "getAllSubGroups", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAllRecord", "resetAutoIncrementNumber", "Lp5/a;", "completeQuery", "getSubGroups", "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/w;", "Landroidx/room/f;", "__insertAdapterOfEmojiSubGroup", "Landroidx/room/f;", "Landroidx/room/e;", "__deleteAdapterOfEmojiSubGroup", "Landroidx/room/e;", "__updateAdapterOfEmojiSubGroup", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EmojiSubGroupDao_Impl implements EmojiSubGroupDao {
    private final AbstractC9504w __db;
    private final AbstractC9486e<EmojiSubGroup> __deleteAdapterOfEmojiSubGroup;
    private final AbstractC9487f<EmojiSubGroup> __insertAdapterOfEmojiSubGroup;
    private final AbstractC9486e<EmojiSubGroup> __updateAdapterOfEmojiSubGroup;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl$Companion;", "", "<init>", "()V", "", "Lvi/d;", "getRequiredConverters", "()Ljava/util/List;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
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

    public EmojiSubGroupDao_Impl(AbstractC9504w __db) {
        C19981l.m26525g(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfEmojiSubGroup = new AbstractC9487f<EmojiSubGroup>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.1
            @Override // androidx.room.AbstractC9487f
            public String createQuery() {
                return "INSERT OR REPLACE INTO `emoji_sub_group` (`id`,`emoji_group_id`,`name`) VALUES (nullif(?, 0),?,?)";
            }

            @Override // androidx.room.AbstractC9487f
            public void bind(InterfaceC21052c statement, EmojiSubGroup entity) {
                C19981l.m26525g(statement, "statement");
                C19981l.m26525g(entity, "entity");
                statement.mo13848y(1, entity.getId());
                statement.mo13848y(2, entity.getEmojiGroupId());
                statement.mo13840J(3, entity.getName());
            }
        };
        this.__deleteAdapterOfEmojiSubGroup = new AbstractC9486e<EmojiSubGroup>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.2
            @Override // androidx.room.AbstractC9486e
            public String createQuery() {
                return "DELETE FROM `emoji_sub_group` WHERE `id` = ?";
            }

            @Override // androidx.room.AbstractC9486e
            public void bind(InterfaceC21052c statement, EmojiSubGroup entity) {
                C19981l.m26525g(statement, "statement");
                C19981l.m26525g(entity, "entity");
                statement.mo13848y(1, entity.getId());
            }
        };
        this.__updateAdapterOfEmojiSubGroup = new AbstractC9486e<EmojiSubGroup>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.3
            @Override // androidx.room.AbstractC9486e
            public String createQuery() {
                return "UPDATE OR ABORT `emoji_sub_group` SET `id` = ?,`emoji_group_id` = ?,`name` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.AbstractC9486e
            public void bind(InterfaceC21052c statement, EmojiSubGroup entity) {
                C19981l.m26525g(statement, "statement");
                C19981l.m26525g(entity, "entity");
                statement.mo13848y(1, entity.getId());
                statement.mo13848y(2, entity.getEmojiGroupId());
                statement.mo13840J(3, entity.getName());
                statement.mo13848y(4, entity.getId());
            }
        };
    }

    /* JADX INFO: renamed from: __entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiSubGroup */
    private final EmojiSubGroup m16275x19424b64(InterfaceC21052c statement) {
        int iM736e = C0414e.m736e(statement, "id");
        int iM736e2 = C0414e.m736e(statement, "emoji_group_id");
        int iM736e3 = C0414e.m736e(statement, "name");
        int iMo13845n0 = iM736e == -1 ? 0 : (int) statement.mo13845n0(iM736e);
        long jMo13845n0 = iM736e2 == -1 ? 0L : statement.mo13845n0(iM736e2);
        if (iM736e3 != -1) {
            return new EmojiSubGroup(iMo13845n0, jMo13845n0, statement.mo13849y0(iM736e3), null, 8, null);
        }
        throw new IllegalStateException("Missing value for a NON-NULL column 'name', found NULL value instead.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit delete$lambda$2(EmojiSubGroupDao_Impl emojiSubGroupDao_Impl, EmojiSubGroup emojiSubGroup, InterfaceC21050a _connection) {
        C19981l.m26525g(_connection, "_connection");
        emojiSubGroupDao_Impl.__deleteAdapterOfEmojiSubGroup.handle(_connection, emojiSubGroup);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteAllRecord$lambda$5(String str, InterfaceC21050a _connection) throws Exception {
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
    public static final List getAllSubGroups$lambda$4(String str, InterfaceC21050a _connection) throws Exception {
        C19981l.m26525g(_connection, "_connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0(str);
        try {
            int iM737f = C0414e.m737f(interfaceC21052cMo24558J0, "id");
            int iM737f2 = C0414e.m737f(interfaceC21052cMo24558J0, "emoji_group_id");
            int iM737f3 = C0414e.m737f(interfaceC21052cMo24558J0, "name");
            ArrayList arrayList = new ArrayList();
            while (interfaceC21052cMo24558J0.mo13839H0()) {
                arrayList.add(new EmojiSubGroup((int) interfaceC21052cMo24558J0.mo13845n0(iM737f), interfaceC21052cMo24558J0.mo13845n0(iM737f2), interfaceC21052cMo24558J0.mo13849y0(iM737f3), null, 8, null));
            }
            interfaceC21052cMo24558J0.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC21052cMo24558J0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getSubGroups$lambda$7(String str, C9507z c9507z, EmojiSubGroupDao_Impl emojiSubGroupDao_Impl, InterfaceC21050a _connection) throws Exception {
        C19981l.m26525g(_connection, "_connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0(str);
        try {
            c9507z.f34364a.invoke(interfaceC21052cMo24558J0);
            ArrayList arrayList = new ArrayList();
            while (interfaceC21052cMo24558J0.mo13839H0()) {
                arrayList.add(emojiSubGroupDao_Impl.m16275x19424b64(interfaceC21052cMo24558J0));
            }
            interfaceC21052cMo24558J0.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC21052cMo24558J0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insert$lambda$0(EmojiSubGroupDao_Impl emojiSubGroupDao_Impl, EmojiSubGroup emojiSubGroup, InterfaceC21050a _connection) {
        C19981l.m26525g(_connection, "_connection");
        return emojiSubGroupDao_Impl.__insertAdapterOfEmojiSubGroup.insertAndReturnId(_connection, emojiSubGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insert$lambda$1(EmojiSubGroupDao_Impl emojiSubGroupDao_Impl, List list, InterfaceC21050a _connection) {
        C19981l.m26525g(_connection, "_connection");
        emojiSubGroupDao_Impl.__insertAdapterOfEmojiSubGroup.insert(_connection, list);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resetAutoIncrementNumber$lambda$6(String str, InterfaceC21050a _connection) throws Exception {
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
    public static final Unit update$lambda$3(EmojiSubGroupDao_Impl emojiSubGroupDao_Impl, EmojiSubGroup emojiSubGroup, InterfaceC21050a _connection) {
        C19981l.m26525g(_connection, "_connection");
        emojiSubGroupDao_Impl.__updateAdapterOfEmojiSubGroup.handle(_connection, emojiSubGroup);
        return Unit.f64582a;
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao
    public void delete(EmojiSubGroup emojiSubGroup) {
        C19981l.m26525g(emojiSubGroup, "emojiSubGroup");
        C23512a.m29830j(this.__db, false, true, new C4245r(this, 2, emojiSubGroup));
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao
    public Object deleteAllRecord(Continuation<? super Unit> continuation) throws Throwable {
        Object objM29831k = C23512a.m29831k(this.__db, continuation, new C4254u(1), false, true);
        return objM29831k == EnumC18475a.COROUTINE_SUSPENDED ? objM29831k : Unit.f64582a;
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao
    public Object getAllSubGroups(Continuation<? super List<EmojiSubGroup>> continuation) {
        return C23512a.m29831k(this.__db, continuation, new C0349b(1), true, false);
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao
    public Object getSubGroups(C21517a c21517a, Continuation<? super List<EmojiSubGroup>> continuation) {
        TreeMap<Integer, C9459B> treeMap = C9459B.f34120h;
        C9459B c9459bM13811a = C9459B.a.m13811a(c21517a);
        String strMo13810b = c9459bM13811a.mo13810b();
        return C23512a.m29831k(this.__db, continuation, new C7778b(strMo13810b, new C9507z(strMo13810b, new C0695i0(c9459bM13811a, 2)), this, 1), true, false);
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao
    public Object insert(EmojiSubGroup emojiSubGroup, Continuation<? super Long> continuation) {
        return C23512a.m29831k(this.__db, continuation, new C5817v(this, 1, emojiSubGroup), false, true);
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao
    public Object resetAutoIncrementNumber(Continuation<? super Unit> continuation) throws Throwable {
        Object objM29831k = C23512a.m29831k(this.__db, continuation, new C12327d(0), false, true);
        return objM29831k == EnumC18475a.COROUTINE_SUSPENDED ? objM29831k : Unit.f64582a;
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao
    public void update(EmojiSubGroup emojiSubGroup) {
        C19981l.m26525g(emojiSubGroup, "emojiSubGroup");
        C23512a.m29830j(this.__db, false, true, new C4751j(this, 2, emojiSubGroup));
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao
    public Object insert(List<EmojiSubGroup> list, Continuation<? super Unit> continuation) throws Throwable {
        Object objM29831k = C23512a.m29831k(this.__db, continuation, new C2955H(this, 4, list), false, true);
        return objM29831k == EnumC18475a.COROUTINE_SUSPENDED ? objM29831k : Unit.f64582a;
    }
}

package com.apple.android.music.data.emoji.p584db.dao;

import androidx.room.AbstractC9486e;
import androidx.room.AbstractC9487f;
import androidx.room.AbstractC9504w;
import androidx.room.C9459B;
import androidx.room.C9507z;
import bi.C10085x;
import com.apple.android.music.collection.mediaapi.fragment.C10957a1;
import com.apple.android.music.data.emoji.p584db.entities.EmojiGroup;
import fi.EnumC18475a;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0414e;
import p064Ck.C0695i0;
import p078Dc.C0844a;
import p170I.C2103d1;
import p170I.C2106e1;
import p341Q5.C4730c;
import p377S.C5634u1;
import p388Sa.C5779P;
import p507Y9.C7952c;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p812p5.C21517a;
import p899ue.C23512a;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\r\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\r\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0013\u0010\u000eJ$\u0010\u0015\u001a\u00020\u00112\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0014\"\u00020\bH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u001a\u0010\u0018J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010%¨\u0006("}, m26487d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;", "Landroidx/room/w;", "__db", "<init>", "(Landroidx/room/w;)V", "Lo5/c;", "statement", "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;", "__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiGroup", "(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;", "emojiGroup", "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "emojiGroupList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "", "update", "([Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllGroups", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAllRecord", "resetAutoIncrementNumber", "Lp5/a;", "completeQuery", "getGroups", "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/w;", "Landroidx/room/f;", "__insertAdapterOfEmojiGroup", "Landroidx/room/f;", "Landroidx/room/e;", "__deleteAdapterOfEmojiGroup", "Landroidx/room/e;", "__updateAdapterOfEmojiGroup", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EmojiGroupDao_Impl implements EmojiGroupDao {
    private final AbstractC9504w __db;
    private final AbstractC9486e<EmojiGroup> __deleteAdapterOfEmojiGroup;
    private final AbstractC9487f<EmojiGroup> __insertAdapterOfEmojiGroup;
    private final AbstractC9486e<EmojiGroup> __updateAdapterOfEmojiGroup;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl$Companion;", "", "<init>", "()V", "", "Lvi/d;", "getRequiredConverters", "()Ljava/util/List;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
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

    public EmojiGroupDao_Impl(AbstractC9504w __db) {
        C19981l.m26525g(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfEmojiGroup = new AbstractC9487f<EmojiGroup>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.1
            @Override // androidx.room.AbstractC9487f
            public String createQuery() {
                return "INSERT OR REPLACE INTO `emoji_group` (`id`,`name`) VALUES (nullif(?, 0),?)";
            }

            @Override // androidx.room.AbstractC9487f
            public void bind(InterfaceC21052c statement, EmojiGroup entity) {
                C19981l.m26525g(statement, "statement");
                C19981l.m26525g(entity, "entity");
                statement.mo13848y(1, entity.getId());
                statement.mo13840J(2, entity.getName());
            }
        };
        this.__deleteAdapterOfEmojiGroup = new AbstractC9486e<EmojiGroup>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.2
            @Override // androidx.room.AbstractC9486e
            public String createQuery() {
                return "DELETE FROM `emoji_group` WHERE `id` = ?";
            }

            @Override // androidx.room.AbstractC9486e
            public void bind(InterfaceC21052c statement, EmojiGroup entity) {
                C19981l.m26525g(statement, "statement");
                C19981l.m26525g(entity, "entity");
                statement.mo13848y(1, entity.getId());
            }
        };
        this.__updateAdapterOfEmojiGroup = new AbstractC9486e<EmojiGroup>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.3
            @Override // androidx.room.AbstractC9486e
            public String createQuery() {
                return "UPDATE OR ABORT `emoji_group` SET `id` = ?,`name` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.AbstractC9486e
            public void bind(InterfaceC21052c statement, EmojiGroup entity) {
                C19981l.m26525g(statement, "statement");
                C19981l.m26525g(entity, "entity");
                statement.mo13848y(1, entity.getId());
                statement.mo13840J(2, entity.getName());
                statement.mo13848y(3, entity.getId());
            }
        };
    }

    /* JADX INFO: renamed from: __entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiGroup */
    private final EmojiGroup m16257xb656295a(InterfaceC21052c statement) {
        int iM736e = C0414e.m736e(statement, "id");
        int iM736e2 = C0414e.m736e(statement, "name");
        int iMo13845n0 = iM736e == -1 ? 0 : (int) statement.mo13845n0(iM736e);
        if (iM736e2 != -1) {
            return new EmojiGroup(iMo13845n0, statement.mo13849y0(iM736e2), null, 4, null);
        }
        throw new IllegalStateException("Missing value for a NON-NULL column 'name', found NULL value instead.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit delete$lambda$2(EmojiGroupDao_Impl emojiGroupDao_Impl, EmojiGroup emojiGroup, InterfaceC21050a _connection) {
        C19981l.m26525g(_connection, "_connection");
        emojiGroupDao_Impl.__deleteAdapterOfEmojiGroup.handle(_connection, emojiGroup);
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
    public static final List getAllGroups$lambda$4(String str, InterfaceC21050a _connection) throws Exception {
        C19981l.m26525g(_connection, "_connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0(str);
        try {
            int iM737f = C0414e.m737f(interfaceC21052cMo24558J0, "id");
            int iM737f2 = C0414e.m737f(interfaceC21052cMo24558J0, "name");
            ArrayList arrayList = new ArrayList();
            while (interfaceC21052cMo24558J0.mo13839H0()) {
                arrayList.add(new EmojiGroup((int) interfaceC21052cMo24558J0.mo13845n0(iM737f), interfaceC21052cMo24558J0.mo13849y0(iM737f2), null, 4, null));
            }
            interfaceC21052cMo24558J0.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC21052cMo24558J0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getGroups$lambda$7(String str, C9507z c9507z, EmojiGroupDao_Impl emojiGroupDao_Impl, InterfaceC21050a _connection) throws Exception {
        C19981l.m26525g(_connection, "_connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0(str);
        try {
            c9507z.f34364a.invoke(interfaceC21052cMo24558J0);
            ArrayList arrayList = new ArrayList();
            while (interfaceC21052cMo24558J0.mo13839H0()) {
                arrayList.add(emojiGroupDao_Impl.m16257xb656295a(interfaceC21052cMo24558J0));
            }
            interfaceC21052cMo24558J0.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC21052cMo24558J0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insert$lambda$0(EmojiGroupDao_Impl emojiGroupDao_Impl, EmojiGroup emojiGroup, InterfaceC21050a _connection) {
        C19981l.m26525g(_connection, "_connection");
        return emojiGroupDao_Impl.__insertAdapterOfEmojiGroup.insertAndReturnId(_connection, emojiGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insert$lambda$1(EmojiGroupDao_Impl emojiGroupDao_Impl, List list, InterfaceC21050a _connection) {
        C19981l.m26525g(_connection, "_connection");
        emojiGroupDao_Impl.__insertAdapterOfEmojiGroup.insert(_connection, list);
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
    public static final Unit update$lambda$3(EmojiGroupDao_Impl emojiGroupDao_Impl, EmojiGroup[] emojiGroupArr, InterfaceC21050a _connection) {
        C19981l.m26525g(_connection, "_connection");
        emojiGroupDao_Impl.__updateAdapterOfEmojiGroup.handleMultiple(_connection, emojiGroupArr);
        return Unit.f64582a;
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao
    public Object delete(EmojiGroup emojiGroup, Continuation<? super Unit> continuation) throws Throwable {
        Object objM29831k = C23512a.m29831k(this.__db, continuation, new C4730c(this, 2, emojiGroup), false, true);
        return objM29831k == EnumC18475a.COROUTINE_SUSPENDED ? objM29831k : Unit.f64582a;
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao
    public Object deleteAllRecord(Continuation<? super Unit> continuation) throws Throwable {
        Object objM29831k = C23512a.m29831k(this.__db, continuation, new C2106e1(4), false, true);
        return objM29831k == EnumC18475a.COROUTINE_SUSPENDED ? objM29831k : Unit.f64582a;
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao
    public Object getAllGroups(Continuation<? super List<EmojiGroup>> continuation) {
        return C23512a.m29831k(this.__db, continuation, new C0844a(5), true, false);
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao
    public Object getGroups(C21517a c21517a, Continuation<? super List<EmojiGroup>> continuation) {
        int i10 = 2;
        TreeMap<Integer, C9459B> treeMap = C9459B.f34120h;
        C9459B c9459bM13811a = C9459B.a.m13811a(c21517a);
        String strMo13810b = c9459bM13811a.mo13810b();
        return C23512a.m29831k(this.__db, continuation, new C7952c(strMo13810b, new C9507z(strMo13810b, new C0695i0(c9459bM13811a, i10)), this, i10), true, false);
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao
    public Object insert(EmojiGroup emojiGroup, Continuation<? super Long> continuation) {
        return C23512a.m29831k(this.__db, continuation, new C5779P(this, 4, emojiGroup), false, true);
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao
    public Object resetAutoIncrementNumber(Continuation<? super Unit> continuation) throws Throwable {
        Object objM29831k = C23512a.m29831k(this.__db, continuation, new C2103d1(5), false, true);
        return objM29831k == EnumC18475a.COROUTINE_SUSPENDED ? objM29831k : Unit.f64582a;
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao
    public Object update(EmojiGroup[] emojiGroupArr, Continuation<? super Unit> continuation) throws Throwable {
        Object objM29831k = C23512a.m29831k(this.__db, continuation, new C10957a1(this, 1, emojiGroupArr), false, true);
        return objM29831k == EnumC18475a.COROUTINE_SUSPENDED ? objM29831k : Unit.f64582a;
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao
    public Object insert(List<EmojiGroup> list, Continuation<? super Unit> continuation) throws Throwable {
        Object objM29831k = C23512a.m29831k(this.__db, continuation, new C5634u1(this, 2, list), false, true);
        return objM29831k == EnumC18475a.COROUTINE_SUSPENDED ? objM29831k : Unit.f64582a;
    }
}

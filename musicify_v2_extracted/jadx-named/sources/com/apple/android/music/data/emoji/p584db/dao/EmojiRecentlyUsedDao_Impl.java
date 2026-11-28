package com.apple.android.music.data.emoji.p584db.dao;

import androidx.room.AbstractC9487f;
import androidx.room.AbstractC9504w;
import bi.C10085x;
import com.apple.android.music.data.emoji.p584db.entities.EmojiRecentlyUsed;
import com.apple.android.music.playback.util.PlayerConstants;
import fi.EnumC18475a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0662J;
import p066D0.C0744n;
import p149Gj.C1721l;
import p212K.C3034o;
import p388Sa.C5782T;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p899ue.C23512a;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0096@¢\u0006\u0004\b\u000f\u0010\fJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u0018\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;", "Landroidx/room/w;", "__db", "<init>", "(Landroidx/room/w;)V", "Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;", "recentlyUsed", "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "getAll", "codePoint", "get", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentTimeInMillis", "", "update", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "deleteEarliestUsed", "Landroidx/room/w;", "Landroidx/room/f;", "__insertAdapterOfEmojiRecentlyUsed", "Landroidx/room/f;", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EmojiRecentlyUsedDao_Impl implements EmojiRecentlyUsedDao {
    private final AbstractC9504w __db;
    private final AbstractC9487f<EmojiRecentlyUsed> __insertAdapterOfEmojiRecentlyUsed;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl$Companion;", "", "<init>", "()V", "", "Lvi/d;", "getRequiredConverters", "()Ljava/util/List;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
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

    public EmojiRecentlyUsedDao_Impl(AbstractC9504w __db) {
        C19981l.m26525g(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfEmojiRecentlyUsed = new AbstractC9487f<EmojiRecentlyUsed>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl.1
            @Override // androidx.room.AbstractC9487f
            public String createQuery() {
                return "INSERT OR IGNORE INTO `emoji_recently_used` (`emoji_code_point`,`first_time_used_in_millis`,`last_time_used_in_millis`) VALUES (?,?,?)";
            }

            @Override // androidx.room.AbstractC9487f
            public void bind(InterfaceC21052c statement, EmojiRecentlyUsed entity) {
                C19981l.m26525g(statement, "statement");
                C19981l.m26525g(entity, "entity");
                statement.mo13840J(1, entity.getCodePoint());
                statement.mo13848y(2, entity.getFirstTimeUsedInMillis());
                statement.mo13848y(3, entity.getLastTimeUsedInMillis());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteEarliestUsed$lambda$5(String str, InterfaceC21050a _connection) throws Exception {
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
    public static final String get$lambda$3(String str, String str2, InterfaceC21050a _connection) throws Exception {
        C19981l.m26525g(_connection, "_connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0(str);
        try {
            interfaceC21052cMo24558J0.mo13840J(1, str2);
            String strMo13849y0 = null;
            if (interfaceC21052cMo24558J0.mo13839H0() && !interfaceC21052cMo24558J0.mo13841N(0)) {
                strMo13849y0 = interfaceC21052cMo24558J0.mo13849y0(0);
            }
            return strMo13849y0;
        } finally {
            interfaceC21052cMo24558J0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getAll$lambda$2(String str, InterfaceC21050a _connection) throws Exception {
        C19981l.m26525g(_connection, "_connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0(str);
        try {
            ArrayList arrayList = new ArrayList();
            while (interfaceC21052cMo24558J0.mo13839H0()) {
                arrayList.add(interfaceC21052cMo24558J0.mo13849y0(0));
            }
            interfaceC21052cMo24558J0.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC21052cMo24558J0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insert$lambda$0(EmojiRecentlyUsedDao_Impl emojiRecentlyUsedDao_Impl, EmojiRecentlyUsed emojiRecentlyUsed, InterfaceC21050a _connection) {
        C19981l.m26525g(_connection, "_connection");
        return emojiRecentlyUsedDao_Impl.__insertAdapterOfEmojiRecentlyUsed.insertAndReturnId(_connection, emojiRecentlyUsed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long size$lambda$1(String str, InterfaceC21050a _connection) throws Exception {
        C19981l.m26525g(_connection, "_connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0(str);
        try {
            return interfaceC21052cMo24558J0.mo13839H0() ? interfaceC21052cMo24558J0.mo13845n0(0) : 0L;
        } finally {
            interfaceC21052cMo24558J0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int update$lambda$4(String str, long j10, String str2, InterfaceC21050a _connection) throws Exception {
        C19981l.m26525g(_connection, "_connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0(str);
        try {
            interfaceC21052cMo24558J0.mo13848y(1, j10);
            interfaceC21052cMo24558J0.mo13840J(2, str2);
            interfaceC21052cMo24558J0.mo13839H0();
            return C0744n.m1356g(_connection);
        } finally {
            interfaceC21052cMo24558J0.close();
        }
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiRecentlyUsedDao
    public Object deleteEarliestUsed(Continuation<? super Unit> continuation) throws Throwable {
        Object objM29831k = C23512a.m29831k(this.__db, continuation, new C0662J(6), false, true);
        return objM29831k == EnumC18475a.COROUTINE_SUSPENDED ? objM29831k : Unit.f64582a;
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiRecentlyUsedDao
    public Object get(String str, Continuation<? super String> continuation) {
        return C23512a.m29831k(this.__db, continuation, new C1721l(str, 5), true, false);
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiRecentlyUsedDao
    public Object getAll(Continuation<? super List<String>> continuation) {
        return C23512a.m29831k(this.__db, continuation, new C3034o(6), true, false);
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiRecentlyUsedDao
    public Object insert(EmojiRecentlyUsed emojiRecentlyUsed, Continuation<? super Long> continuation) {
        return C23512a.m29831k(this.__db, continuation, new C12325b(this, 0, emojiRecentlyUsed), false, true);
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiRecentlyUsedDao
    public Object size(Continuation<? super Long> continuation) {
        return C23512a.m29831k(this.__db, continuation, new C5782T(6), true, false);
    }

    @Override // com.apple.android.music.data.emoji.p584db.dao.EmojiRecentlyUsedDao
    public Object update(final String str, final long j10, Continuation<? super Integer> continuation) {
        return C23512a.m29831k(this.__db, continuation, new InterfaceC21233l() { // from class: com.apple.android.music.data.emoji.db.dao.c
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                return Integer.valueOf(EmojiRecentlyUsedDao_Impl.update$lambda$4("UPDATE emoji_recently_used SET last_time_used_in_millis = ? WHERE emoji_code_point = ? ", j10, str, (InterfaceC21050a) obj));
            }
        }, false, true);
    }
}

package com.apple.android.music.data.emoji.db.dao;

import Ck.J;
import D0.n;
import K.C1550o;
import Sa.T;
import androidx.room.AbstractC2972f;
import androidx.room.w;
import com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed;
import com.apple.android.music.playback.util.PlayerConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0096@¢\u0006\u0004\b\u000f\u0010\fJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u0018\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;", "Landroidx/room/w;", "__db", "<init>", "(Landroidx/room/w;)V", "Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;", "recentlyUsed", "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "getAll", "codePoint", "get", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentTimeInMillis", "", "update", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "deleteEarliestUsed", "Landroidx/room/w;", "Landroidx/room/f;", "__insertAdapterOfEmojiRecentlyUsed", "Landroidx/room/f;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiRecentlyUsedDao_Impl implements EmojiRecentlyUsedDao {
    private final w __db;
    private final AbstractC2972f<EmojiRecentlyUsed> __insertAdapterOfEmojiRecentlyUsed;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl$Companion;", "", "<init>", "()V", "", "Lvi/d;", "getRequiredConverters", "()Ljava/util/List;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    public EmojiRecentlyUsedDao_Impl(w __db) {
        l.g(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfEmojiRecentlyUsed = new AbstractC2972f<EmojiRecentlyUsed>() { // from class: com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl.1
            @Override // androidx.room.AbstractC2972f
            public String createQuery() {
                return "INSERT OR IGNORE INTO `emoji_recently_used` (`emoji_code_point`,`first_time_used_in_millis`,`last_time_used_in_millis`) VALUES (?,?,?)";
            }

            @Override // androidx.room.AbstractC2972f
            public void bind(p295o5.c statement, EmojiRecentlyUsed entity) {
                l.g(statement, "statement");
                l.g(entity, "entity");
                statement.J(1, entity.getCodePoint());
                statement.y(2, entity.getFirstTimeUsedInMillis());
                statement.y(3, entity.getLastTimeUsedInMillis());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteEarliestUsed$lambda$5(String str, p295o5.a _connection) throws Exception {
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
    public static final String get$lambda$3(String str, String str2, p295o5.a _connection) throws Exception {
        l.g(_connection, "_connection");
        p295o5.c cVarJ0 = _connection.J0(str);
        try {
            cVarJ0.J(1, str2);
            String strY0 = null;
            if (cVarJ0.H0() && !cVarJ0.N(0)) {
                strY0 = cVarJ0.y0(0);
            }
            return strY0;
        } finally {
            cVarJ0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getAll$lambda$2(String str, p295o5.a _connection) throws Exception {
        l.g(_connection, "_connection");
        p295o5.c cVarJ0 = _connection.J0(str);
        try {
            ArrayList arrayList = new ArrayList();
            while (cVarJ0.H0()) {
                arrayList.add(cVarJ0.y0(0));
            }
            cVarJ0.close();
            return arrayList;
        } catch (Throwable th2) {
            cVarJ0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insert$lambda$0(EmojiRecentlyUsedDao_Impl emojiRecentlyUsedDao_Impl, EmojiRecentlyUsed emojiRecentlyUsed, p295o5.a _connection) {
        l.g(_connection, "_connection");
        return emojiRecentlyUsedDao_Impl.__insertAdapterOfEmojiRecentlyUsed.insertAndReturnId(_connection, emojiRecentlyUsed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long size$lambda$1(String str, p295o5.a _connection) throws Exception {
        l.g(_connection, "_connection");
        p295o5.c cVarJ0 = _connection.J0(str);
        try {
            return cVarJ0.H0() ? cVarJ0.n0(0) : 0L;
        } finally {
            cVarJ0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int update$lambda$4(String str, long j10, String str2, p295o5.a _connection) throws Exception {
        l.g(_connection, "_connection");
        p295o5.c cVarJ0 = _connection.J0(str);
        try {
            cVarJ0.y(1, j10);
            cVarJ0.J(2, str2);
            cVarJ0.H0();
            return n.g(_connection);
        } finally {
            cVarJ0.close();
        }
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao
    public Object deleteEarliestUsed(Continuation<? super Unit> continuation) throws Throwable {
        Object objK = p423ue.a.k(this.__db, continuation, new J(6), false, true);
        return objK == p129fi.a.COROUTINE_SUSPENDED ? objK : Unit.f62964a;
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao
    public Object get(String str, Continuation<? super String> continuation) {
        return p423ue.a.k(this.__db, continuation, new Gj.l(str, 5), true, false);
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao
    public Object getAll(Continuation<? super List<String>> continuation) {
        return p423ue.a.k(this.__db, continuation, new C1550o(6), true, false);
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao
    public Object insert(EmojiRecentlyUsed emojiRecentlyUsed, Continuation<? super Long> continuation) {
        return p423ue.a.k(this.__db, continuation, new b(this, 0, emojiRecentlyUsed), false, true);
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao
    public Object size(Continuation<? super Long> continuation) {
        return p423ue.a.k(this.__db, continuation, new T(6), true, false);
    }

    @Override // com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao
    public Object update(final String str, final long j10, Continuation<? super Integer> continuation) {
        return p423ue.a.k(this.__db, continuation, new p308oi.l() { // from class: com.apple.android.music.data.emoji.db.dao.c
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(EmojiRecentlyUsedDao_Impl.update$lambda$4("UPDATE emoji_recently_used SET last_time_used_in_millis = ? WHERE emoji_code_point = ? ", j10, str, (p295o5.a) obj));
            }
        }, false, true);
    }
}

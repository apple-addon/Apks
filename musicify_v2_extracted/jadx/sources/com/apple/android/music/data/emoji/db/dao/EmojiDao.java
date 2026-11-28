package com.apple.android.music.data.emoji.db.dao;

import Gj.A;
import K.Z0;
import Nj.B;
import com.apple.android.music.collection.mediaapi.fragment.C3286h0;
import com.apple.android.music.data.emoji.db.entities.Emoji;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.playback.util.PlayerConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p042bi.v;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\u0005\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H§@¢\u0006\u0004\b\u0005\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004H§@¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H§@¢\u0006\u0004\b\r\u0010\fJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0004H§@¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007H§@¢\u0006\u0004\b\u0013\u0010\nJ\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H§@¢\u0006\u0004\b\u0016\u0010\u0017JH\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00072\u0006\u0010\u001c\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0016\u0010\u001dJA\u0010\u001e\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00072\u0006\u0010\u001c\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ$\u0010\"\u001a\u00020\t2\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020 \"\u00020\u0002H§@¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0002H§@¢\u0006\u0004\b$\u0010\u0006J\u0010\u0010%\u001a\u00020\tH§@¢\u0006\u0004\b%\u0010\fJ\u0010\u0010&\u001a\u00020\tH§@¢\u0006\u0004\b&\u0010\fJ\u0010\u0010'\u001a\u00020\tH\u0096@¢\u0006\u0004\b'\u0010\fR\u0014\u0010*\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+À\u0006\u0003"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;", "", "Lcom/apple/android/music/data/emoji/db/entities/Emoji;", EmojiClass.TABLE_NAME, "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "emojiList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllEmojis", "emojiId", "getVariationsOfEmoji", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "codePoints", "getEmojiByCodePoints", "Lp5/a;", "completeQuery", "getEmojis", "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "names", "", "groupIds", "subGroupIds", "combination", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildFinalQuery", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lp5/a;", "", "emojiGroup", "update", "([Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "deleteAllRecord", "resetAutoIncrementNumber", "deleteAll", "getTAG", "()Ljava/lang/String;", "TAG", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface EmojiDao {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static p316p5.a buildFinalQuery(EmojiDao emojiDao, List<String> names, List<Integer> groupIds, List<Integer> subGroupIds, String combination) {
            l.g(names, "names");
            l.g(groupIds, "groupIds");
            l.g(subGroupIds, "subGroupIds");
            l.g(combination, "combination");
            return EmojiDao.super.buildFinalQuery(names, groupIds, subGroupIds, combination);
        }

        @Deprecated
        public static Object deleteAll(EmojiDao emojiDao, Continuation<? super Unit> continuation) {
            Object objDeleteAll = EmojiDao.super.deleteAll(continuation);
            return objDeleteAll == p129fi.a.COROUTINE_SUSPENDED ? objDeleteAll : Unit.f62964a;
        }

        @Deprecated
        public static Object getEmojis(EmojiDao emojiDao, List<String> list, List<Integer> list2, List<Integer> list3, String str, Continuation<? super List<Emoji>> continuation) {
            return EmojiDao.super.getEmojis(list, list2, list3, str, continuation);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.db.dao.EmojiDao$deleteAll$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.data.emoji.db.dao.EmojiDao", f = "EmojiDao.kt", l = {99, 100}, m = "deleteAll$suspendImpl")
    public static final class AnonymousClass1 extends p150gi.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EmojiDao.deleteAll$suspendImpl(EmojiDao.this, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static CharSequence buildFinalQuery$lambda$0(String it) {
        l.g(it, "it");
        return it;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r5.resetAutoIncrementNumber(r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static java.lang.Object deleteAll$suspendImpl(com.apple.android.music.data.emoji.db.dao.EmojiDao r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            boolean r0 = r6 instanceof com.apple.android.music.data.emoji.db.dao.EmojiDao.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.data.emoji.db.dao.EmojiDao$deleteAll$1 r0 = (com.apple.android.music.data.emoji.db.dao.EmojiDao.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.data.emoji.db.dao.EmojiDao$deleteAll$1 r0 = new com.apple.android.music.data.emoji.db.dao.EmojiDao$deleteAll$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r6)
            goto L54
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            java.lang.Object r5 = r0.L$0
            com.apple.android.music.data.emoji.db.dao.EmojiDao r5 = (com.apple.android.music.data.emoji.db.dao.EmojiDao) r5
            p020ai.r.b(r6)
            goto L48
        L3a:
            p020ai.r.b(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r5.deleteAllRecord(r0)
            if (r6 != r1) goto L48
            goto L53
        L48:
            r6 = 0
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r5 = r5.resetAutoIncrementNumber(r0)
            if (r5 != r1) goto L54
        L53:
            return r1
        L54:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.db.dao.EmojiDao.deleteAll$suspendImpl(com.apple.android.music.data.emoji.db.dao.EmojiDao, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static Object getEmojis$suspendImpl(EmojiDao emojiDao, List<String> list, List<Integer> list2, List<Integer> list3, String str, Continuation<? super List<Emoji>> continuation) {
        emojiDao.getTAG();
        String str2 = emojiDao.buildFinalQuery(list, list2, list3, str).f68095a;
        return emojiDao.getEmojis(emojiDao.buildFinalQuery(list, list2, list3, str), continuation);
    }

    private default String getTAG() {
        return getClass().getSimpleName();
    }

    default p316p5.a buildFinalQuery(List<String> names, List<Integer> groupIds, List<Integer> subGroupIds, String combination) {
        l.g(names, "names");
        l.g(groupIds, "groupIds");
        l.g(subGroupIds, "subGroupIds");
        l.g(combination, "combination");
        StringBuilder sb2 = new StringBuilder("SELECT * FROM emoji JOIN emoji_fts ON emoji.id==emoji_fts.rowid WHERE emoji.variation_of_emoji_id = 0");
        List<String> list = names;
        if (!list.isEmpty()) {
            sb2.append(" AND emoji_fts MATCH");
            sb2.append(v.j0(names, " OR ", " '(", ")' ", new B(4), 24));
        }
        if (!list.isEmpty() && !groupIds.isEmpty()) {
            sb2.append(combination);
        }
        List<Integer> list2 = groupIds;
        if (!list2.isEmpty()) {
            sb2.append(" AND emoji.emoji_group_id IN " + v.j0(groupIds, ",", "(", ") ", new Z0(2), 24));
        }
        if (!list2.isEmpty() && !subGroupIds.isEmpty()) {
            sb2.append(combination);
        } else if (!list.isEmpty() && !subGroupIds.isEmpty()) {
            sb2.append(combination);
        }
        if (!subGroupIds.isEmpty()) {
            sb2.append(" AND emoji.emoji_subgroup_id IN " + v.j0(subGroupIds, ",", "(", ") ", new C3286h0(1), 24));
        }
        String string = sb2.toString();
        l.f(string, "toString(...)");
        return new p316p5.a(A.k0(string).toString());
    }

    Object delete(Emoji emoji, Continuation<? super Unit> continuation);

    default Object deleteAll(Continuation<? super Unit> continuation) {
        return deleteAll$suspendImpl(this, continuation);
    }

    Object deleteAllRecord(Continuation<? super Unit> continuation);

    Object getAllEmojis(Continuation<? super List<Emoji>> continuation);

    Object getEmojiByCodePoints(List<String> list, Continuation<? super List<Emoji>> continuation);

    default Object getEmojis(List<String> list, List<Integer> list2, List<Integer> list3, String str, Continuation<? super List<Emoji>> continuation) {
        return getEmojis$suspendImpl(this, list, list2, list3, str, continuation);
    }

    Object getEmojis(p316p5.a aVar, Continuation<? super List<Emoji>> continuation);

    Object getVariationsOfEmoji(long j10, Continuation<? super List<Emoji>> continuation);

    Object insert(Emoji emoji, Continuation<? super Long> continuation);

    Object insert(List<Emoji> list, Continuation<? super Unit> continuation);

    Object resetAutoIncrementNumber(Continuation<? super Unit> continuation);

    Object size(Continuation<? super Long> continuation);

    Object update(Emoji[] emojiArr, Continuation<? super Unit> continuation);
}

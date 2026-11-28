package com.apple.android.music.data.emoji.db.dao;

import I.b1;
import I.c1;
import I3.C1283d;
import J3.C1334e;
import com.apple.android.music.data.emoji.db.entities.EmojiGroup;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p042bi.v;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\n\bg\u0018\u00002\u00020\u0001J3\u0010\t\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH§@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u000e\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002H§@¢\u0006\u0004\b\u000e\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002H§@¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\u0006\u0010\u0015\u001a\u00020\bH§@¢\u0006\u0004\b\u0016\u0010\u0017J:\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u0016\u0010\u0018J$\u0010\u001a\u001a\u00020\u00112\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0019\"\u00020\u000bH§@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000bH§@¢\u0006\u0004\b\u001c\u0010\u000fJ\u0010\u0010\u001d\u001a\u00020\u0011H§@¢\u0006\u0004\b\u001d\u0010\u0014J\u0010\u0010\u001e\u001a\u00020\u0011H§@¢\u0006\u0004\b\u001e\u0010\u0014J\u0010\u0010\u001f\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u001f\u0010\u0014R\u0014\u0010\"\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;", "", "", "", "names", "", "groupIds", "combination", "Lp5/a;", "buildFinalQuery", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lp5/a;", "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;", "emojiGroup", "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emojiGroupList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllGroups", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeQuery", "getGroups", "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "update", "([Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "deleteAllRecord", "resetAutoIncrementNumber", "deleteAll", "getTAG", "()Ljava/lang/String;", "TAG", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface EmojiGroupDao {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Object deleteAll(EmojiGroupDao emojiGroupDao, Continuation<? super Unit> continuation) {
            Object objDeleteAll = EmojiGroupDao.super.deleteAll(continuation);
            return objDeleteAll == p129fi.a.COROUTINE_SUSPENDED ? objDeleteAll : Unit.f62964a;
        }

        @Deprecated
        public static Object getGroups(EmojiGroupDao emojiGroupDao, List<String> list, List<Integer> list2, String str, Continuation<? super List<EmojiGroup>> continuation) {
            return EmojiGroupDao.super.getGroups(list, list2, str, continuation);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.db.dao.EmojiGroupDao$deleteAll$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.data.emoji.db.dao.EmojiGroupDao", f = "EmojiGroupDao.kt", l = {64, 65}, m = "deleteAll$suspendImpl")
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
            return EmojiGroupDao.deleteAll$suspendImpl(EmojiGroupDao.this, this);
        }
    }

    private default p316p5.a buildFinalQuery(List<String> names, List<Integer> groupIds, String combination) {
        List<String> list = names;
        String strE = list.isEmpty() ? "SELECT * FROM emoji_group WHERE" : A.b.e("SELECT * FROM emoji_group WHERE", v.j0(names, " OR ", " ( ", ")", new b1(4), 24));
        if (!list.isEmpty() && !groupIds.isEmpty()) {
            strE = C1283d.d(strE, " ", combination, " ");
        }
        if (!groupIds.isEmpty()) {
            strE = C1334e.a(strE, " id IN ", v.j0(groupIds, ",", "(", ")", new c1(5), 24));
        }
        return new p316p5.a(strE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static CharSequence buildFinalQuery$lambda$0(String it) {
        l.g(it, "it");
        return "name LIKE ".concat(it);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r5.resetAutoIncrementNumber(r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static java.lang.Object deleteAll$suspendImpl(com.apple.android.music.data.emoji.db.dao.EmojiGroupDao r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            boolean r0 = r6 instanceof com.apple.android.music.data.emoji.db.dao.EmojiGroupDao.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao$deleteAll$1 r0 = (com.apple.android.music.data.emoji.db.dao.EmojiGroupDao.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao$deleteAll$1 r0 = new com.apple.android.music.data.emoji.db.dao.EmojiGroupDao$deleteAll$1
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
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao r5 = (com.apple.android.music.data.emoji.db.dao.EmojiGroupDao) r5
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
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.db.dao.EmojiGroupDao.deleteAll$suspendImpl(com.apple.android.music.data.emoji.db.dao.EmojiGroupDao, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object getGroups$suspendImpl(EmojiGroupDao emojiGroupDao, List<String> list, List<Integer> list2, String str, Continuation<? super List<EmojiGroup>> continuation) {
        emojiGroupDao.getTAG();
        Objects.toString(emojiGroupDao.buildFinalQuery(list, list2, str));
        return emojiGroupDao.getGroups(emojiGroupDao.buildFinalQuery(list, list2, str), continuation);
    }

    private default String getTAG() {
        return getClass().getSimpleName();
    }

    Object delete(EmojiGroup emojiGroup, Continuation<? super Unit> continuation);

    default Object deleteAll(Continuation<? super Unit> continuation) {
        return deleteAll$suspendImpl(this, continuation);
    }

    Object deleteAllRecord(Continuation<? super Unit> continuation);

    Object getAllGroups(Continuation<? super List<EmojiGroup>> continuation);

    default Object getGroups(List<String> list, List<Integer> list2, String str, Continuation<? super List<EmojiGroup>> continuation) {
        return getGroups$suspendImpl(this, list, list2, str, continuation);
    }

    Object getGroups(p316p5.a aVar, Continuation<? super List<EmojiGroup>> continuation);

    Object insert(EmojiGroup emojiGroup, Continuation<? super Long> continuation);

    Object insert(List<EmojiGroup> list, Continuation<? super Unit> continuation);

    Object resetAutoIncrementNumber(Continuation<? super Unit> continuation);

    Object update(EmojiGroup[] emojiGroupArr, Continuation<? super Unit> continuation);
}

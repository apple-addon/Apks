package com.apple.android.music.data.emoji.db.dao;

import I3.C1283d;
import J3.C1334e;
import O.C1744d;
import Sb.A2;
import com.apple.android.music.data.emoji.db.entities.EmojiSubGroup;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p042bi.v;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0011\bg\u0018\u00002\u00020\u0001JA\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u000f\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H§@¢\u0006\u0004\b\u000f\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H§@¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u0010\u0016\u001a\u00020\tH§@¢\u0006\u0004\b\u0017\u0010\u0018JH\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u0017\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0012H§@¢\u0006\u0004\b\u001d\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\u0012H§@¢\u0006\u0004\b\u001e\u0010\u0015J\u0010\u0010\u001f\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u001f\u0010\u0015R\u0014\u0010\"\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;", "", "", "", "names", "", "groupIds", "subGroupIds", "combination", "Lp5/a;", "buildFinalQuery", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lp5/a;", "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;", "emojiSubGroup", "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emojiSubGroupList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllSubGroups", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeQuery", "getSubGroups", "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;)V", "delete", "deleteAllRecord", "resetAutoIncrementNumber", "deleteAll", "getTAG", "()Ljava/lang/String;", "TAG", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface EmojiSubGroupDao {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Object deleteAll(EmojiSubGroupDao emojiSubGroupDao, Continuation<? super Unit> continuation) {
            Object objDeleteAll = EmojiSubGroupDao.super.deleteAll(continuation);
            return objDeleteAll == p129fi.a.COROUTINE_SUSPENDED ? objDeleteAll : Unit.f62964a;
        }

        @Deprecated
        public static Object getSubGroups(EmojiSubGroupDao emojiSubGroupDao, List<String> list, List<Integer> list2, List<Integer> list3, String str, Continuation<? super List<EmojiSubGroup>> continuation) {
            return EmojiSubGroupDao.super.getSubGroups(list, list2, list3, str, continuation);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao$deleteAll$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao", f = "EmojiSubGroupDao.kt", l = {74, 75}, m = "deleteAll$suspendImpl")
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
            return EmojiSubGroupDao.deleteAll$suspendImpl(EmojiSubGroupDao.this, this);
        }
    }

    private default p316p5.a buildFinalQuery(List<String> names, List<Integer> groupIds, List<Integer> subGroupIds, String combination) {
        List<String> list = names;
        String strE = list.isEmpty() ? "SELECT * FROM emoji_sub_group WHERE" : A.b.e("SELECT * FROM emoji_sub_group WHERE", v.j0(names, " OR ", " ( ", ")", new A2(3), 24));
        if (!list.isEmpty() && !groupIds.isEmpty()) {
            strE = C1283d.d(strE, " ", combination, " ");
        }
        List<Integer> list2 = groupIds;
        if (!list2.isEmpty()) {
            strE = C1334e.a(strE, " emoji_group_id IN ", v.j0(groupIds, ",", "(", ")", new E7.b(3), 24));
        }
        if (!list2.isEmpty() && !subGroupIds.isEmpty()) {
            strE = C1283d.d(strE, " ", combination, " ");
        }
        if (!list.isEmpty() && !subGroupIds.isEmpty()) {
            strE = C1283d.d(strE, " ", combination, " ");
        }
        if (!subGroupIds.isEmpty()) {
            strE = C1334e.a(strE, " id IN ", v.j0(subGroupIds, ",", "(", ")", new C1744d(5), 24));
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
    static java.lang.Object deleteAll$suspendImpl(com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            boolean r0 = r6 instanceof com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao$deleteAll$1 r0 = (com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao$deleteAll$1 r0 = new com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao$deleteAll$1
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
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r5 = (com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao) r5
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
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao.deleteAll$suspendImpl(com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static Object getSubGroups$suspendImpl(EmojiSubGroupDao emojiSubGroupDao, List<String> list, List<Integer> list2, List<Integer> list3, String str, Continuation<? super List<EmojiSubGroup>> continuation) {
        emojiSubGroupDao.getTAG();
        String str2 = emojiSubGroupDao.buildFinalQuery(list, list2, list3, str).f68095a;
        return emojiSubGroupDao.getSubGroups(emojiSubGroupDao.buildFinalQuery(list, list2, list3, str), continuation);
    }

    private default String getTAG() {
        return getClass().getSimpleName();
    }

    void delete(EmojiSubGroup emojiSubGroup);

    default Object deleteAll(Continuation<? super Unit> continuation) {
        return deleteAll$suspendImpl(this, continuation);
    }

    Object deleteAllRecord(Continuation<? super Unit> continuation);

    Object getAllSubGroups(Continuation<? super List<EmojiSubGroup>> continuation);

    default Object getSubGroups(List<String> list, List<Integer> list2, List<Integer> list3, String str, Continuation<? super List<EmojiSubGroup>> continuation) {
        return getSubGroups$suspendImpl(this, list, list2, list3, str, continuation);
    }

    Object getSubGroups(p316p5.a aVar, Continuation<? super List<EmojiSubGroup>> continuation);

    Object insert(EmojiSubGroup emojiSubGroup, Continuation<? super Long> continuation);

    Object insert(List<EmojiSubGroup> list, Continuation<? super Unit> continuation);

    Object resetAutoIncrementNumber(Continuation<? super Unit> continuation);

    void update(EmojiSubGroup emojiSubGroup);
}

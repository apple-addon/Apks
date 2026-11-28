package com.apple.android.music.data.emoji.p584db.dao;

import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.data.emoji.p584db.entities.EmojiSubGroup;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p095E7.C1005b;
import p174I3.C2212d;
import p195J3.C2495e;
import p293O.C4203d;
import p389Sb.C5825A2;
import p812p5.C21517a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0011\bg\u0018\u00002\u00020\u0001JA\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u000f\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H§@¢\u0006\u0004\b\u000f\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H§@¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u0010\u0016\u001a\u00020\tH§@¢\u0006\u0004\b\u0017\u0010\u0018JH\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u0017\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0012H§@¢\u0006\u0004\b\u001d\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\u0012H§@¢\u0006\u0004\b\u001e\u0010\u0015J\u0010\u0010\u001f\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u001f\u0010\u0015R\u0014\u0010\"\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#À\u0006\u0003"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;", "", "", "", "names", "", "groupIds", "subGroupIds", "combination", "Lp5/a;", "buildFinalQuery", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lp5/a;", "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;", "emojiSubGroup", "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emojiSubGroupList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllSubGroups", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeQuery", "getSubGroups", "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;)V", "delete", "deleteAllRecord", "resetAutoIncrementNumber", "deleteAll", "getTAG", "()Ljava/lang/String;", "TAG", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface EmojiSubGroupDao {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Object deleteAll(EmojiSubGroupDao emojiSubGroupDao, Continuation<? super Unit> continuation) {
            Object objDeleteAll = EmojiSubGroupDao.super.deleteAll(continuation);
            return objDeleteAll == EnumC18475a.COROUTINE_SUSPENDED ? objDeleteAll : Unit.f64582a;
        }

        @Deprecated
        public static Object getSubGroups(EmojiSubGroupDao emojiSubGroupDao, List<String> list, List<Integer> list2, List<Integer> list3, String str, Continuation<? super List<EmojiSubGroup>> continuation) {
            return EmojiSubGroupDao.super.getSubGroups(list, list2, list3, str, continuation);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao$deleteAll$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao", m24904f = "EmojiSubGroupDao.kt", m24905l = {74, 75}, m24906m = "deleteAll$suspendImpl")
    public static final class C123201 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C123201(Continuation<? super C123201> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EmojiSubGroupDao.deleteAll$suspendImpl(EmojiSubGroupDao.this, this);
        }
    }

    private default C21517a buildFinalQuery(List<String> names, List<Integer> groupIds, List<Integer> subGroupIds, String combination) {
        List<String> list = names;
        String strM5e = list.isEmpty() ? "SELECT * FROM emoji_sub_group WHERE" : C0001b.m5e("SELECT * FROM emoji_sub_group WHERE", C10083v.m14454j0(names, " OR ", " ( ", ")", new C5825A2(3), 24));
        if (!list.isEmpty() && !groupIds.isEmpty()) {
            strM5e = C2212d.m3577d(strM5e, " ", combination, " ");
        }
        List<Integer> list2 = groupIds;
        if (!list2.isEmpty()) {
            strM5e = C2495e.m3980a(strM5e, " emoji_group_id IN ", C10083v.m14454j0(groupIds, ",", "(", ")", new C1005b(3), 24));
        }
        if (!list2.isEmpty() && !subGroupIds.isEmpty()) {
            strM5e = C2212d.m3577d(strM5e, " ", combination, " ");
        }
        if (!list.isEmpty() && !subGroupIds.isEmpty()) {
            strM5e = C2212d.m3577d(strM5e, " ", combination, " ");
        }
        if (!subGroupIds.isEmpty()) {
            strM5e = C2495e.m3980a(strM5e, " id IN ", C10083v.m14454j0(subGroupIds, ",", "(", ")", new C4203d(5), 24));
        }
        return new C21517a(strM5e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static CharSequence buildFinalQuery$lambda$0(String it) {
        C19981l.m26525g(it, "it");
        return "name LIKE ".concat(it);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r5.resetAutoIncrementNumber(r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Object deleteAll$suspendImpl(EmojiSubGroupDao emojiSubGroupDao, Continuation<? super Unit> continuation) {
        C123201 c123201;
        if (continuation instanceof C123201) {
            c123201 = (C123201) continuation;
            int i10 = c123201.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c123201.label = i10 - Integer.MIN_VALUE;
            } else {
                c123201 = emojiSubGroupDao.new C123201(continuation);
            }
        } else {
            c123201 = emojiSubGroupDao.new C123201(continuation);
        }
        Object obj = c123201.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c123201.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c123201.L$0 = emojiSubGroupDao;
            c123201.label = 1;
            if (emojiSubGroupDao.deleteAllRecord(c123201) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            emojiSubGroupDao = (EmojiSubGroupDao) c123201.L$0;
            C8541r.m11034b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        c123201.L$0 = null;
        c123201.label = 2;
    }

    static Object getSubGroups$suspendImpl(EmojiSubGroupDao emojiSubGroupDao, List<String> list, List<Integer> list2, List<Integer> list3, String str, Continuation<? super List<EmojiSubGroup>> continuation) {
        emojiSubGroupDao.getTAG();
        String str2 = emojiSubGroupDao.buildFinalQuery(list, list2, list3, str).f69782a;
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

    Object getSubGroups(C21517a c21517a, Continuation<? super List<EmojiSubGroup>> continuation);

    Object insert(EmojiSubGroup emojiSubGroup, Continuation<? super Long> continuation);

    Object insert(List<EmojiSubGroup> list, Continuation<? super Unit> continuation);

    Object resetAutoIncrementNumber(Continuation<? super Unit> continuation);

    void update(EmojiSubGroup emojiSubGroup);
}

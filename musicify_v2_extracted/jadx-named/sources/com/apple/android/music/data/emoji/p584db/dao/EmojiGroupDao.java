package com.apple.android.music.data.emoji.p584db.dao;

import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.data.emoji.p584db.entities.EmojiGroup;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p170I.C2097b1;
import p170I.C2100c1;
import p174I3.C2212d;
import p195J3.C2495e;
import p812p5.C21517a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\n\bg\u0018\u00002\u00020\u0001J3\u0010\t\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH§@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u000e\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002H§@¢\u0006\u0004\b\u000e\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002H§@¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\u0006\u0010\u0015\u001a\u00020\bH§@¢\u0006\u0004\b\u0016\u0010\u0017J:\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u0016\u0010\u0018J$\u0010\u001a\u001a\u00020\u00112\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0019\"\u00020\u000bH§@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000bH§@¢\u0006\u0004\b\u001c\u0010\u000fJ\u0010\u0010\u001d\u001a\u00020\u0011H§@¢\u0006\u0004\b\u001d\u0010\u0014J\u0010\u0010\u001e\u001a\u00020\u0011H§@¢\u0006\u0004\b\u001e\u0010\u0014J\u0010\u0010\u001f\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u001f\u0010\u0014R\u0014\u0010\"\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#À\u0006\u0003"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;", "", "", "", "names", "", "groupIds", "combination", "Lp5/a;", "buildFinalQuery", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lp5/a;", "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;", "emojiGroup", "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emojiGroupList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllGroups", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeQuery", "getGroups", "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "update", "([Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "deleteAllRecord", "resetAutoIncrementNumber", "deleteAll", "getTAG", "()Ljava/lang/String;", "TAG", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface EmojiGroupDao {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Object deleteAll(EmojiGroupDao emojiGroupDao, Continuation<? super Unit> continuation) {
            Object objDeleteAll = EmojiGroupDao.super.deleteAll(continuation);
            return objDeleteAll == EnumC18475a.COROUTINE_SUSPENDED ? objDeleteAll : Unit.f64582a;
        }

        @Deprecated
        public static Object getGroups(EmojiGroupDao emojiGroupDao, List<String> list, List<Integer> list2, String str, Continuation<? super List<EmojiGroup>> continuation) {
            return EmojiGroupDao.super.getGroups(list, list2, str, continuation);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.db.dao.EmojiGroupDao$deleteAll$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.db.dao.EmojiGroupDao", m24904f = "EmojiGroupDao.kt", m24905l = {64, 65}, m24906m = "deleteAll$suspendImpl")
    public static final class C123151 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C123151(Continuation<? super C123151> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EmojiGroupDao.deleteAll$suspendImpl(EmojiGroupDao.this, this);
        }
    }

    private default C21517a buildFinalQuery(List<String> names, List<Integer> groupIds, String combination) {
        List<String> list = names;
        String strM5e = list.isEmpty() ? "SELECT * FROM emoji_group WHERE" : C0001b.m5e("SELECT * FROM emoji_group WHERE", C10083v.m14454j0(names, " OR ", " ( ", ")", new C2097b1(4), 24));
        if (!list.isEmpty() && !groupIds.isEmpty()) {
            strM5e = C2212d.m3577d(strM5e, " ", combination, " ");
        }
        if (!groupIds.isEmpty()) {
            strM5e = C2495e.m3980a(strM5e, " id IN ", C10083v.m14454j0(groupIds, ",", "(", ")", new C2100c1(5), 24));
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
    static Object deleteAll$suspendImpl(EmojiGroupDao emojiGroupDao, Continuation<? super Unit> continuation) {
        C123151 c123151;
        if (continuation instanceof C123151) {
            c123151 = (C123151) continuation;
            int i10 = c123151.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c123151.label = i10 - Integer.MIN_VALUE;
            } else {
                c123151 = emojiGroupDao.new C123151(continuation);
            }
        } else {
            c123151 = emojiGroupDao.new C123151(continuation);
        }
        Object obj = c123151.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c123151.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c123151.L$0 = emojiGroupDao;
            c123151.label = 1;
            if (emojiGroupDao.deleteAllRecord(c123151) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            emojiGroupDao = (EmojiGroupDao) c123151.L$0;
            C8541r.m11034b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        c123151.L$0 = null;
        c123151.label = 2;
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

    Object getGroups(C21517a c21517a, Continuation<? super List<EmojiGroup>> continuation);

    Object insert(EmojiGroup emojiGroup, Continuation<? super Long> continuation);

    Object insert(List<EmojiGroup> list, Continuation<? super Unit> continuation);

    Object resetAutoIncrementNumber(Continuation<? super Unit> continuation);

    Object update(EmojiGroup[] emojiGroupArr, Continuation<? super Unit> continuation);
}

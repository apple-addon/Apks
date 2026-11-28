package com.apple.android.music.data.emoji.p584db.dao;

import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.collection.mediaapi.fragment.C10984h0;
import com.apple.android.music.data.emoji.p584db.entities.Emoji;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.playback.util.PlayerConstants;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p212K.C2991Z0;
import p292Nj.C4042B;
import p812p5.C21517a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\u0005\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H§@¢\u0006\u0004\b\u0005\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004H§@¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H§@¢\u0006\u0004\b\r\u0010\fJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0004H§@¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007H§@¢\u0006\u0004\b\u0013\u0010\nJ\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H§@¢\u0006\u0004\b\u0016\u0010\u0017JH\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00072\u0006\u0010\u001c\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0016\u0010\u001dJA\u0010\u001e\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00072\u0006\u0010\u001c\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ$\u0010\"\u001a\u00020\t2\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020 \"\u00020\u0002H§@¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0002H§@¢\u0006\u0004\b$\u0010\u0006J\u0010\u0010%\u001a\u00020\tH§@¢\u0006\u0004\b%\u0010\fJ\u0010\u0010&\u001a\u00020\tH§@¢\u0006\u0004\b&\u0010\fJ\u0010\u0010'\u001a\u00020\tH\u0096@¢\u0006\u0004\b'\u0010\fR\u0014\u0010*\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+À\u0006\u0003"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;", "", "Lcom/apple/android/music/data/emoji/db/entities/Emoji;", EmojiClass.TABLE_NAME, "", "insert", "(Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "emojiList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllEmojis", "emojiId", "getVariationsOfEmoji", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "codePoints", "getEmojiByCodePoints", "Lp5/a;", "completeQuery", "getEmojis", "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "names", "", "groupIds", "subGroupIds", "combination", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildFinalQuery", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lp5/a;", "", "emojiGroup", "update", "([Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "deleteAllRecord", "resetAutoIncrementNumber", "deleteAll", "getTAG", "()Ljava/lang/String;", "TAG", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface EmojiDao {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static C21517a buildFinalQuery(EmojiDao emojiDao, List<String> names, List<Integer> groupIds, List<Integer> subGroupIds, String combination) {
            C19981l.m26525g(names, "names");
            C19981l.m26525g(groupIds, "groupIds");
            C19981l.m26525g(subGroupIds, "subGroupIds");
            C19981l.m26525g(combination, "combination");
            return EmojiDao.super.buildFinalQuery(names, groupIds, subGroupIds, combination);
        }

        @Deprecated
        public static Object deleteAll(EmojiDao emojiDao, Continuation<? super Unit> continuation) {
            Object objDeleteAll = EmojiDao.super.deleteAll(continuation);
            return objDeleteAll == EnumC18475a.COROUTINE_SUSPENDED ? objDeleteAll : Unit.f64582a;
        }

        @Deprecated
        public static Object getEmojis(EmojiDao emojiDao, List<String> list, List<Integer> list2, List<Integer> list3, String str, Continuation<? super List<Emoji>> continuation) {
            return EmojiDao.super.getEmojis(list, list2, list3, str, continuation);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.db.dao.EmojiDao$deleteAll$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.data.emoji.db.dao.EmojiDao", m24904f = "EmojiDao.kt", m24905l = {99, 100}, m24906m = "deleteAll$suspendImpl")
    public static final class C123111 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C123111(Continuation<? super C123111> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EmojiDao.deleteAll$suspendImpl(EmojiDao.this, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static CharSequence buildFinalQuery$lambda$0(String it) {
        C19981l.m26525g(it, "it");
        return it;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r5.resetAutoIncrementNumber(r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Object deleteAll$suspendImpl(EmojiDao emojiDao, Continuation<? super Unit> continuation) {
        C123111 c123111;
        if (continuation instanceof C123111) {
            c123111 = (C123111) continuation;
            int i10 = c123111.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c123111.label = i10 - Integer.MIN_VALUE;
            } else {
                c123111 = emojiDao.new C123111(continuation);
            }
        } else {
            c123111 = emojiDao.new C123111(continuation);
        }
        Object obj = c123111.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c123111.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c123111.L$0 = emojiDao;
            c123111.label = 1;
            if (emojiDao.deleteAllRecord(c123111) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            emojiDao = (EmojiDao) c123111.L$0;
            C8541r.m11034b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        c123111.L$0 = null;
        c123111.label = 2;
    }

    static Object getEmojis$suspendImpl(EmojiDao emojiDao, List<String> list, List<Integer> list2, List<Integer> list3, String str, Continuation<? super List<Emoji>> continuation) {
        emojiDao.getTAG();
        String str2 = emojiDao.buildFinalQuery(list, list2, list3, str).f69782a;
        return emojiDao.getEmojis(emojiDao.buildFinalQuery(list, list2, list3, str), continuation);
    }

    private default String getTAG() {
        return getClass().getSimpleName();
    }

    default C21517a buildFinalQuery(List<String> names, List<Integer> groupIds, List<Integer> subGroupIds, String combination) {
        C19981l.m26525g(names, "names");
        C19981l.m26525g(groupIds, "groupIds");
        C19981l.m26525g(subGroupIds, "subGroupIds");
        C19981l.m26525g(combination, "combination");
        StringBuilder sb2 = new StringBuilder("SELECT * FROM emoji JOIN emoji_fts ON emoji.id==emoji_fts.rowid WHERE emoji.variation_of_emoji_id = 0");
        List<String> list = names;
        if (!list.isEmpty()) {
            sb2.append(" AND emoji_fts MATCH");
            sb2.append(C10083v.m14454j0(names, " OR ", " '(", ")' ", new C4042B(4), 24));
        }
        if (!list.isEmpty() && !groupIds.isEmpty()) {
            sb2.append(combination);
        }
        List<Integer> list2 = groupIds;
        if (!list2.isEmpty()) {
            sb2.append(" AND emoji.emoji_group_id IN " + C10083v.m14454j0(groupIds, ",", "(", ") ", new C2991Z0(2), 24));
        }
        if (!list2.isEmpty() && !subGroupIds.isEmpty()) {
            sb2.append(combination);
        } else if (!list.isEmpty() && !subGroupIds.isEmpty()) {
            sb2.append(combination);
        }
        if (!subGroupIds.isEmpty()) {
            sb2.append(" AND emoji.emoji_subgroup_id IN " + C10083v.m14454j0(subGroupIds, ",", "(", ") ", new C10984h0(1), 24));
        }
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return new C21517a(C1708A.m2880k0(string).toString());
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

    Object getEmojis(C21517a c21517a, Continuation<? super List<Emoji>> continuation);

    Object getVariationsOfEmoji(long j10, Continuation<? super List<Emoji>> continuation);

    Object insert(Emoji emoji, Continuation<? super Long> continuation);

    Object insert(List<Emoji> list, Continuation<? super Unit> continuation);

    Object resetAutoIncrementNumber(Continuation<? super Unit> continuation);

    Object size(Continuation<? super Long> continuation);

    Object update(Emoji[] emojiArr, Continuation<? super Unit> continuation);
}

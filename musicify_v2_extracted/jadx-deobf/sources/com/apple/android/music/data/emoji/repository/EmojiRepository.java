package com.apple.android.music.data.emoji.repository;

import com.apple.android.music.data.emoji.EmojiProvider;
import com.apple.android.music.data.emoji.providermodel.EmojiResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4864g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJS\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\fH&¢\u0006\u0004\b\u0015\u0010\u0016JY\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\fH&¢\u0006\u0004\b\u0018\u0010\u0019JO\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\fH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u001c\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\fH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H&¢\u0006\u0004\b \u0010!¨\u0006\"À\u0006\u0003"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/repository/EmojiRepository;", "", "", "isEmojiAvailableLocally", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fromLocalAsset", "", "importEmojis", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureEmojiWorkerIsRunning", "()V", "", "", "names", "", "groupIds", "withSubGroups", "withEmojis", "combination", "LQj/g;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "getEmojiGroups", "([Ljava/lang/String;[Ljava/lang/Integer;ZZLjava/lang/String;)LQj/g;", "subGroupIds", "getEmojiSubGroups", "([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;ZLjava/lang/String;)LQj/g;", "getEmojis", "([Ljava/lang/String;[Ljava/lang/Integer;[Ljava/lang/Integer;Ljava/lang/String;)LQj/g;", "isLastEmojiFetchComplete", "codePoint", "insertRecentlyUsed", "(Ljava/lang/String;)V", "getRecentlyUsed", "()LQj/g;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface EmojiRepository {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ InterfaceC4864g getEmojiGroups$default(EmojiRepository emojiRepository, String[] strArr, Integer[] numArr, boolean z10, boolean z11, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEmojiGroups");
        }
        if ((i10 & 1) != 0) {
            strArr = new String[0];
        }
        if ((i10 & 2) != 0) {
            numArr = new Integer[0];
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        if ((i10 & 16) != 0) {
            str = EmojiProvider.QUERY_OR;
        }
        String str2 = str;
        return emojiRepository.getEmojiGroups(strArr, numArr, z10, z11, str2);
    }

    static /* synthetic */ InterfaceC4864g getEmojiSubGroups$default(EmojiRepository emojiRepository, String[] strArr, Integer[] numArr, Integer[] numArr2, boolean z10, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEmojiSubGroups");
        }
        if ((i10 & 1) != 0) {
            strArr = new String[0];
        }
        if ((i10 & 2) != 0) {
            numArr = new Integer[0];
        }
        if ((i10 & 4) != 0) {
            numArr2 = new Integer[0];
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        if ((i10 & 16) != 0) {
            str = EmojiProvider.QUERY_OR;
        }
        String str2 = str;
        return emojiRepository.getEmojiSubGroups(strArr, numArr, numArr2, z10, str2);
    }

    static /* synthetic */ InterfaceC4864g getEmojis$default(EmojiRepository emojiRepository, String[] strArr, Integer[] numArr, Integer[] numArr2, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEmojis");
        }
        if ((i10 & 1) != 0) {
            strArr = new String[0];
        }
        if ((i10 & 2) != 0) {
            numArr = new Integer[0];
        }
        if ((i10 & 4) != 0) {
            numArr2 = new Integer[0];
        }
        if ((i10 & 8) != 0) {
            str = EmojiProvider.QUERY_OR;
        }
        return emojiRepository.getEmojis(strArr, numArr, numArr2, str);
    }

    void ensureEmojiWorkerIsRunning();

    InterfaceC4864g<EmojiResult> getEmojiGroups(String[] names, Integer[] groupIds, boolean withSubGroups, boolean withEmojis, String combination);

    InterfaceC4864g<EmojiResult> getEmojiSubGroups(String[] names, Integer[] groupIds, Integer[] subGroupIds, boolean withEmojis, String combination);

    InterfaceC4864g<EmojiResult> getEmojis(String[] names, Integer[] groupIds, Integer[] subGroupIds, String combination);

    InterfaceC4864g<EmojiResult> getRecentlyUsed();

    Object importEmojis(boolean z10, Continuation<? super Unit> continuation);

    void insertRecentlyUsed(String codePoint);

    Object isEmojiAvailableLocally(Continuation<? super Boolean> continuation);

    Object isLastEmojiFetchComplete(Continuation<? super Boolean> continuation);
}

package com.apple.android.music.data.emoji.p584db.dao;

import com.apple.android.music.data.emoji.p584db.entities.EmojiRecentlyUsed;
import com.apple.android.music.playback.util.PlayerConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH§@¢\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H§@¢\u0006\u0002\u0010\bJ\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\u0017H§@¢\u0006\u0002\u0010\bR\u0014\u0010\u0002\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0018À\u0006\u0003"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;", "", "TAG", "", "getTAG", "()Ljava/lang/String;", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "recentlyUsed", "Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "", "codePoint", "currentTimeInMillis", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAll", "", "get", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteEarliestUsed", "", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface EmojiRecentlyUsedDao {
    private default String getTAG() {
        return getClass().getSimpleName();
    }

    Object deleteEarliestUsed(Continuation<? super Unit> continuation);

    Object get(String str, Continuation<? super String> continuation);

    Object getAll(Continuation<? super List<String>> continuation);

    Object insert(EmojiRecentlyUsed emojiRecentlyUsed, Continuation<? super Long> continuation);

    Object size(Continuation<? super Long> continuation);

    Object update(String str, long j10, Continuation<? super Integer> continuation);
}

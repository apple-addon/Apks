package com.apple.android.music.data.emoji.db.dao;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH§@¢\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H§@¢\u0006\u0002\u0010\bJ\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\u0017H§@¢\u0006\u0002\u0010\bR\u0014\u0010\u0002\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;", "", "TAG", "", "getTAG", "()Ljava/lang/String;", "size", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "recentlyUsed", "Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;", "(Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "", "codePoint", "currentTimeInMillis", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAll", "", "get", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteEarliestUsed", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface EmojiRecentlyUsedDao {
    private default java.lang.String getTAG() {
            r0 = this;
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            return r0
    }

    java.lang.Object deleteEarliestUsed(kotlin.coroutines.Continuation<? super kotlin.Unit> r1);

    java.lang.Object get(java.lang.String r1, kotlin.coroutines.Continuation<? super java.lang.String> r2);

    java.lang.Object getAll(kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r1);

    java.lang.Object insert(com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed r1, kotlin.coroutines.Continuation<? super java.lang.Long> r2);

    java.lang.Object size(kotlin.coroutines.Continuation<? super java.lang.Long> r1);

    java.lang.Object update(java.lang.String r1, long r2, kotlin.coroutines.Continuation<? super java.lang.Integer> r4);
}

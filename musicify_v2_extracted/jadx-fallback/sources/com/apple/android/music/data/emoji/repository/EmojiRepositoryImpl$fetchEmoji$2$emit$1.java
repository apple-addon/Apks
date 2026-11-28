package com.apple.android.music.data.emoji.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p150gi.e(c = "com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2", f = "EmojiRepositoryImpl.kt", l = {297, 298, 299, 311, 319, 335, 348, 355}, m = "emit")
public final class EmojiRepositoryImpl$fetchEmoji$2$emit$1 extends p150gi.c {
    int I$0;
    int I$1;
    long J$0;
    java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    java.lang.Object L$3;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.AnonymousClass2<T> this$0;

    public EmojiRepositoryImpl$fetchEmoji$2$emit$1(com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl.AnonymousClass2<? super T> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2$emit$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.result = r2
            int r2 = r1.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.label = r2
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl$fetchEmoji$2<T> r2 = r1.this$0
            r0 = 0
            java.lang.Object r1 = r2.emit(r0, r1)
            return r1
    }
}

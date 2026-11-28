package com.apple.android.music.data.emoji;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/apple/android/music/data/emoji/EmojiProvider$special$$inlined$CoroutineExceptionHandler$1", "Lei/a;", "LNj/D;", "Lei/e;", "context", "", "exception", "", "handleException", "(Lei/e;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiProvider$special$$inlined$CoroutineExceptionHandler$1 extends p108ei.a implements Nj.D {
    public EmojiProvider$special$$inlined$CoroutineExceptionHandler$1(Nj.D.a r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // Nj.D
    public void handleException(p108ei.e r1, java.lang.Throwable r2) {
            r0 = this;
            com.apple.android.music.data.emoji.EmojiProvider.access$getTAG$cp()
            r2.getMessage()
            com.apple.android.music.data.emoji.EmojiProvider$Companion r0 = com.apple.android.music.data.emoji.EmojiProvider.Companion
            androidx.lifecycle.H r0 = r0.getProviderStatus()
            androidx.lifecycle.C r1 = com.apple.android.music.data.emoji.EmojiProvider.access$getProviderLifecycleOwner$cp()
            if (r1 == 0) goto L18
            com.apple.android.music.data.emoji.EmojiProvider$Companion$handler$1$1<T> r2 = com.apple.android.music.data.emoji.EmojiProvider$Companion$handler$1$1.INSTANCE
            r0.observe(r1, r2)
            return
        L18:
            java.lang.String r0 = "providerLifecycleOwner"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }
}

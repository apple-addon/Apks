package com.apple.android.music.playback.configuration;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$refreshAccountFlags$$inlined$CoroutineExceptionHandler$1", "Lei/a;", "LNj/D;", "Lei/e;", "context", "", "exception", "", "handleException", "(Lei/e;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaybackStoreConfigurationImpl$refreshAccountFlags$$inlined$CoroutineExceptionHandler$1 extends p108ei.a implements Nj.D {
    final /* synthetic */ p308oi.l $callback$inlined;
    final /* synthetic */ com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl this$0;

    public PlaybackStoreConfigurationImpl$refreshAccountFlags$$inlined$CoroutineExceptionHandler$1(Nj.D.a r1, com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl r2, p308oi.l r3) {
            r0 = this;
            r0.this$0 = r2
            r0.$callback$inlined = r3
            r0.<init>(r1)
            return
    }

    @Override // Nj.D
    public void handleException(p108ei.e r1, java.lang.Throwable r2) {
            r0 = this;
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl r1 = r0.this$0
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl.access$getTAG$p(r1)
            java.util.Objects.toString(r2)
            oi.l r0 = r0.$callback$inlined
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.invoke(r1)
            return
    }
}

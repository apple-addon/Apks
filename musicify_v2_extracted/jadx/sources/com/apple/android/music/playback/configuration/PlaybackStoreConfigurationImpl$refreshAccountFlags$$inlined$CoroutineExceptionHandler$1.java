package com.apple.android.music.playback.configuration;

import Nj.D;
import java.util.Objects;
import kotlin.Metadata;
import p108ei.a;
import p108ei.e;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$refreshAccountFlags$$inlined$CoroutineExceptionHandler$1", "Lei/a;", "LNj/D;", "Lei/e;", "context", "", "exception", "", "handleException", "(Lei/e;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaybackStoreConfigurationImpl$refreshAccountFlags$$inlined$CoroutineExceptionHandler$1 extends a implements D {
    final /* synthetic */ l $callback$inlined;
    final /* synthetic */ PlaybackStoreConfigurationImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackStoreConfigurationImpl$refreshAccountFlags$$inlined$CoroutineExceptionHandler$1(D.a aVar, PlaybackStoreConfigurationImpl playbackStoreConfigurationImpl, l lVar) {
        super(aVar);
        this.this$0 = playbackStoreConfigurationImpl;
        this.$callback$inlined = lVar;
    }

    @Override // Nj.D
    public void handleException(e context, Throwable exception) {
        String unused = this.this$0.TAG;
        Objects.toString(exception);
        this.$callback$inlined.invoke(Boolean.FALSE);
    }
}

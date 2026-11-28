package com.apple.android.music.playback.configuration;

import java.util.Objects;
import kotlin.Metadata;
import p292Nj.InterfaceC4046D;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$refreshAccountFlags$$inlined$CoroutineExceptionHandler$1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m26487d2 = {"com/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$refreshAccountFlags$$inlined$CoroutineExceptionHandler$1", "Lei/a;", "LNj/D;", "Lei/e;", "context", "", "exception", "", "handleException", "(Lei/e;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C13452xbba8a8e6 extends AbstractC18306a implements InterfaceC4046D {
    final /* synthetic */ InterfaceC21233l $callback$inlined;
    final /* synthetic */ PlaybackStoreConfigurationImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13452xbba8a8e6(InterfaceC4046D.a aVar, PlaybackStoreConfigurationImpl playbackStoreConfigurationImpl, InterfaceC21233l interfaceC21233l) {
        super(aVar);
        this.this$0 = playbackStoreConfigurationImpl;
        this.$callback$inlined = interfaceC21233l;
    }

    @Override // p292Nj.InterfaceC4046D
    public void handleException(InterfaceC18310e context, Throwable exception) {
        String unused = this.this$0.TAG;
        Objects.toString(exception);
        this.$callback$inlined.invoke(Boolean.FALSE);
    }
}

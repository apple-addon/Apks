package com.apple.android.music.data.emoji;

import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4046D;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m26487d2 = {"com/apple/android/music/data/emoji/EmojiProvider$special$$inlined$CoroutineExceptionHandler$1", "Lei/a;", "LNj/D;", "Lei/e;", "context", "", "exception", "", "handleException", "(Lei/e;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EmojiProvider$special$$inlined$CoroutineExceptionHandler$1 extends AbstractC18306a implements InterfaceC4046D {
    public EmojiProvider$special$$inlined$CoroutineExceptionHandler$1(InterfaceC4046D.a aVar) {
        super(aVar);
    }

    @Override // p292Nj.InterfaceC4046D
    public void handleException(InterfaceC18310e context, Throwable exception) {
        String unused = EmojiProvider.TAG;
        exception.getMessage();
        AbstractC9138H<Integer> providerStatus = EmojiProvider.INSTANCE.getProviderStatus();
        InterfaceC9131C interfaceC9131C = EmojiProvider.providerLifecycleOwner;
        if (interfaceC9131C != null) {
            providerStatus.observe(interfaceC9131C, new InterfaceC9141K() { // from class: com.apple.android.music.data.emoji.EmojiProvider$Companion$handler$1$1
                @Override // androidx.lifecycle.InterfaceC9141K
                public final void onChanged(Integer num) {
                    if (num != null && num.intValue() == 2) {
                        return;
                    }
                    EmojiProvider.providerStatus.postValue(3);
                }
            });
        } else {
            C19981l.m26531m("providerLifecycleOwner");
            throw null;
        }
    }
}

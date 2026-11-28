package com.apple.android.music.data.emoji;

import Nj.D;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import androidx.lifecycle.K;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p108ei.a;
import p108ei.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/apple/android/music/data/emoji/EmojiProvider$special$$inlined$CoroutineExceptionHandler$1", "Lei/a;", "LNj/D;", "Lei/e;", "context", "", "exception", "", "handleException", "(Lei/e;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiProvider$special$$inlined$CoroutineExceptionHandler$1 extends a implements D {
    public EmojiProvider$special$$inlined$CoroutineExceptionHandler$1(D.a aVar) {
        super(aVar);
    }

    @Override // Nj.D
    public void handleException(e context, Throwable exception) {
        String unused = EmojiProvider.TAG;
        exception.getMessage();
        H<Integer> providerStatus = EmojiProvider.INSTANCE.getProviderStatus();
        C c10 = EmojiProvider.providerLifecycleOwner;
        if (c10 != null) {
            providerStatus.observe(c10, new K() { // from class: com.apple.android.music.data.emoji.EmojiProvider$Companion$handler$1$1
                @Override // androidx.lifecycle.K
                public final void onChanged(Integer num) {
                    if (num != null && num.intValue() == 2) {
                        return;
                    }
                    EmojiProvider.providerStatus.postValue(3);
                }
            });
        } else {
            l.m("providerLifecycleOwner");
            throw null;
        }
    }
}

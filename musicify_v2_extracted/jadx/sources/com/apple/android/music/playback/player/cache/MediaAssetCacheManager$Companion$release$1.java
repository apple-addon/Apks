package com.apple.android.music.playback.player.cache;

import Nj.G;
import Nj.InterfaceC1721r0;
import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion$release$1", f = "MediaAssetCacheManager.kt", l = {BR.isPiP}, m = "invokeSuspend")
public final class MediaAssetCacheManager$Companion$release$1 extends i implements p<G, Continuation<? super Unit>, Object> {
    int label;

    public MediaAssetCacheManager$Companion$release$1(Continuation<? super MediaAssetCacheManager$Companion$release$1> continuation) {
        super(2, continuation);
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaAssetCacheManager$Companion$release$1(continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((MediaAssetCacheManager$Companion$release$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC1721r0 interfaceC1721r0;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            r.b(obj);
            MediaAssetCacheManager mediaAssetCacheManager = MediaAssetCacheManager.instance;
            if (mediaAssetCacheManager == null || (interfaceC1721r0 = mediaAssetCacheManager.scanJob) == null) {
                return null;
            }
            this.label = 1;
            if (interfaceC1721r0.L(this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}

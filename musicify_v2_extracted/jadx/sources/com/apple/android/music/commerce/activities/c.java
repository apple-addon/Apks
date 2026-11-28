package com.apple.android.music.commerce.activities;

import Nj.G;
import com.apple.android.music.commerce.SonosViewModel;
import com.apple.android.music.commerce.model.TpTokenResponse;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.activities.SonosAppleFragment$getSonosToken$1", f = "SonosAppleFragment.kt", l = {BR.isDownloading}, m = "invokeSuspend")
public final class c extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SonosAppleFragment f39987b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(SonosAppleFragment sonosAppleFragment, Continuation<? super c> continuation) {
        super(2, continuation);
        this.f39987b = sonosAppleFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c(this.f39987b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f39986a;
        SonosAppleFragment sonosAppleFragment = this.f39987b;
        if (i10 == 0) {
            r.b(obj);
            SonosViewModel sonosViewModelE1 = sonosAppleFragment.e1();
            this.f39986a = 1;
            obj = sonosViewModelE1.getTpToken(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        TpTokenResponse tpTokenResponse = (TpTokenResponse) obj;
        if (tpTokenResponse != null) {
            tpTokenResponse.getToken();
        }
        if ((tpTokenResponse != null ? tpTokenResponse.getToken() : null) != null) {
            SonosViewModel sonosViewModelE2 = sonosAppleFragment.e1();
            String token = tpTokenResponse.getToken();
            kotlin.jvm.internal.l.d(token);
            sonosAppleFragment.d1(-1, sonosViewModelE2.getSuccessIntent(token));
        } else {
            sonosAppleFragment.d1(0, sonosAppleFragment.e1().getErrorIntent("Error getting token"));
        }
        return Unit.f62964a;
    }
}

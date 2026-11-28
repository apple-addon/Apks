package com.apple.android.music.commerce.fragments;

import J3.C1344j;
import android.util.Log;
import com.apple.android.music.commerce.jsinterface.ITunes;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.StorePageFragment$checkSubscriptionRequest$1", f = "StorePageFragment.kt", l = {1038}, m = "invokeSuspend")
public final class N extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f40093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f40094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StorePageFragment f40095d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(boolean z10, String str, StorePageFragment storePageFragment, Continuation<? super N> continuation) {
        super(2, continuation);
        this.f40093b = z10;
        this.f40094c = str;
        this.f40095d = storePageFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new N(this.f40093b, this.f40094c, this.f40095d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((N) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f40092a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Qb.a aVar2 = Qb.a.f15781a;
            this.f40092a = 1;
            obj = Qb.a.d(aVar2, this.f40093b, this, 2);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        SubscriptionStatus subscriptionStatus = (SubscriptionStatus) obj;
        MusicStatus.Companion companion = MusicStatus.INSTANCE;
        SubscriptionStatusMusic music = subscriptionStatus.getMusic();
        MusicStatus musicStatusFromString$default = MusicStatus.Companion.fromString$default(companion, music != null ? music.getStatus() : null, null, 2, null);
        String str = this.f40094c;
        StorePageFragment storePageFragment = this.f40095d;
        if (str != null) {
            storePageFragment.M1(C1344j.e("javascript:", str, "( '", ITunes.getSubscriptionResponseWrapped(subscriptionStatus), "');"));
        }
        MusicStatus musicStatus = storePageFragment.A1().getMusicStatus();
        storePageFragment.isVisible();
        storePageFragment.A1().getUrl();
        Objects.toString(storePageFragment);
        Objects.toString(musicStatusFromString$default);
        Objects.toString(musicStatus);
        if (musicStatusFromString$default != musicStatus) {
            storePageFragment.showLoader(false);
            Objects.toString(musicStatusFromString$default);
            Objects.toString(musicStatus);
            storePageFragment.P1(subscriptionStatus);
        } else {
            Nj.K.c(Log.d("StorePageFragment", "onEvent: no change in subscription status.. status = " + musicStatus));
        }
        storePageFragment.A1().setMusicStatus(musicStatusFromString$default);
        return Unit.f62964a;
    }
}

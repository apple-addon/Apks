package com.apple.android.music.commerce.fragments;

import ai.C8541r;
import android.util.Log;
import com.apple.android.music.commerce.jsinterface.ITunes;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p195J3.C2505j;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p347Qb.C4777a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.commerce.fragments.StorePageFragment$checkSubscriptionRequest$1", m24904f = "StorePageFragment.kt", m24905l = {1038}, m24906m = "invokeSuspend")
public final class C11331N extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f41272a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f41273b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f41274c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ StorePageFragment f41275d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11331N(boolean z10, String str, StorePageFragment storePageFragment, Continuation<? super C11331N> continuation) {
        super(2, continuation);
        this.f41273b = z10;
        this.f41274c = str;
        this.f41275d = storePageFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11331N(this.f41273b, this.f41274c, this.f41275d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11331N) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f41272a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4777a c4777a = C4777a.f15977a;
            this.f41272a = 1;
            obj = C4777a.m7050d(c4777a, this.f41273b, this, 2);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        SubscriptionStatus subscriptionStatus = (SubscriptionStatus) obj;
        MusicStatus.Companion companion = MusicStatus.INSTANCE;
        SubscriptionStatusMusic music = subscriptionStatus.getMusic();
        MusicStatus musicStatusFromString$default = MusicStatus.Companion.fromString$default(companion, music != null ? music.getStatus() : null, null, 2, null);
        String str = this.f41274c;
        StorePageFragment storePageFragment = this.f41275d;
        if (str != null) {
            storePageFragment.m15707M1(C2505j.m3999e("javascript:", str, "( '", ITunes.getSubscriptionResponseWrapped(subscriptionStatus), "');"));
        }
        MusicStatus musicStatus = storePageFragment.mo15664A1().getMusicStatus();
        storePageFragment.isVisible();
        storePageFragment.mo15664A1().getUrl();
        Objects.toString(storePageFragment);
        Objects.toString(musicStatusFromString$default);
        Objects.toString(musicStatus);
        if (musicStatusFromString$default != musicStatus) {
            storePageFragment.showLoader(false);
            Objects.toString(musicStatusFromString$default);
            Objects.toString(musicStatus);
            storePageFragment.m15710P1(subscriptionStatus);
        } else {
            C4060K.m6151c(Log.d("StorePageFragment", "onEvent: no change in subscription status.. status = " + musicStatus));
        }
        storePageFragment.mo15664A1().setMusicStatus(musicStatusFromString$default);
        return Unit.f64582a;
    }
}

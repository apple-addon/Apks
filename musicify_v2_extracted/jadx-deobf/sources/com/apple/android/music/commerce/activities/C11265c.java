package com.apple.android.music.commerce.activities;

import ai.C8541r;
import com.apple.android.music.commerce.SonosViewModel;
import com.apple.android.music.commerce.model.TpTokenResponse;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.commerce.activities.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.commerce.activities.SonosAppleFragment$getSonosToken$1", m24904f = "SonosAppleFragment.kt", m24905l = {C13449BR.isDownloading}, m24906m = "invokeSuspend")
public final class C11265c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f41166a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SonosAppleFragment f41167b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11265c(SonosAppleFragment sonosAppleFragment, Continuation<? super C11265c> continuation) {
        super(2, continuation);
        this.f41167b = sonosAppleFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11265c(this.f41167b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11265c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f41166a;
        SonosAppleFragment sonosAppleFragment = this.f41167b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            SonosViewModel sonosViewModelM15631e1 = sonosAppleFragment.m15631e1();
            this.f41166a = 1;
            obj = sonosViewModelM15631e1.getTpToken(this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        TpTokenResponse tpTokenResponse = (TpTokenResponse) obj;
        if (tpTokenResponse != null) {
            tpTokenResponse.getToken();
        }
        if ((tpTokenResponse != null ? tpTokenResponse.getToken() : null) != null) {
            SonosViewModel sonosViewModelM15631e2 = sonosAppleFragment.m15631e1();
            String token = tpTokenResponse.getToken();
            C19981l.m26522d(token);
            sonosAppleFragment.m15630d1(-1, sonosViewModelM15631e2.getSuccessIntent(token));
        } else {
            sonosAppleFragment.m15630d1(0, sonosAppleFragment.m15631e1().getErrorIntent("Error getting token"));
        }
        return Unit.f64582a;
    }
}

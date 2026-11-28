package com.apple.android.music.profiles;

import ai.C8541r;
import com.apple.android.music.viewmodel.EnumC15621h;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.profiles.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.profiles.CuratorLabelFragment$PageContent$1$1$1$1", m24904f = "CuratorLabelFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C14031C extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CuratorLabelFragment f48842a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC14074W.d f48843b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14031C(CuratorLabelFragment curatorLabelFragment, AbstractC14074W.d dVar, Continuation<? super C14031C> continuation) {
        super(2, continuation);
        this.f48842a = curatorLabelFragment;
        this.f48843b = dVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C14031C(this.f48842a, this.f48843b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C14031C) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC15621h enumC15621h;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        int i10 = CuratorLabelFragment.f48844c;
        FloatingElementsViewModel floatingElementsViewModel = this.f48842a.getFloatingElementsViewModel();
        C14085d0 c14085d0 = this.f48843b.f48970c;
        if (c14085d0.f49005f) {
            enumC15621h = c14085d0.f49007h ? EnumC15621h.DARK : EnumC15621h.LIGHT;
        } else {
            enumC15621h = EnumC15621h.AUTO;
        }
        floatingElementsViewModel.setSystemBarAppearance(enumC15621h);
        return Unit.f64582a;
    }
}

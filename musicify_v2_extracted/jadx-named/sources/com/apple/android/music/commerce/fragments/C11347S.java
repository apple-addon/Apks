package com.apple.android.music.commerce.fragments;

import ai.C8541r;
import android.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p347Qb.C4777a;
import p347Qb.EnumC4783g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.commerce.fragments.StorePageFragment$handleProtocolActionEvent$2", m24904f = "StorePageFragment.kt", m24905l = {1484}, m24906m = "invokeSuspend")
public final class C11347S extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f41312a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f41313b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ StorePageFragment f41314c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11347S(StorePageFragment storePageFragment, Continuation<? super C11347S> continuation) {
        super(2, continuation);
        this.f41314c = storePageFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C11347S c11347s = new C11347S(this.f41314c, continuation);
        c11347s.f41313b = obj;
        return c11347s;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11347S) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        StorePageFragment storePageFragment;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f41312a;
        StorePageFragment storePageFragment2 = this.f41314c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f41313b;
            if (storePageFragment2.mo15667G1()) {
                Objects.toString(interfaceC4052G);
                storePageFragment2.m15706L1();
                String buyParams = storePageFragment2.mo15664A1().getBuyParams();
                if (buyParams != null) {
                    C4777a c4777a = C4777a.f15977a;
                    this.f41313b = storePageFragment2;
                    this.f41312a = 1;
                    c4777a.getClass();
                    obj = C4777a.m7058l(buyParams, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                    storePageFragment = storePageFragment2;
                }
                storePageFragment2.showLoader(false);
            } else {
                C4060K.m6151c(Log.w("StorePageFragment", "Purchase was not in process, Nothing to do"));
            }
            return Unit.f64582a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        storePageFragment = (StorePageFragment) this.f41313b;
        C8541r.m11034b(obj);
        StorePageFragment.m15698l1(storePageFragment, (EnumC4783g) obj);
        storePageFragment2.showLoader(false);
        return Unit.f64582a;
    }
}

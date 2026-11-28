package com.apple.android.music.commerce.fragments;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p347Qb.C4777a;
import p347Qb.EnumC4783g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.commerce.fragments.StorePageFragment$continueWithPurchase$1", m24904f = "StorePageFragment.kt", m24905l = {1618}, m24906m = "invokeSuspend")
public final class C11332O extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public StorePageFragment f41276a;

    /* JADX INFO: renamed from: b */
    public int f41277b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ StorePageFragment f41278c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11332O(StorePageFragment storePageFragment, Continuation<? super C11332O> continuation) {
        super(2, continuation);
        this.f41278c = storePageFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11332O(this.f41278c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11332O) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        StorePageFragment storePageFragment;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f41277b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            StorePageFragment storePageFragment2 = this.f41278c;
            String buyParams = storePageFragment2.mo15664A1().getBuyParams();
            if (buyParams != null) {
                C4777a c4777a = C4777a.f15977a;
                this.f41276a = storePageFragment2;
                this.f41277b = 1;
                c4777a.getClass();
                Object objM7058l = C4777a.m7058l(buyParams, this);
                if (objM7058l == enumC18475a) {
                    return enumC18475a;
                }
                obj = objM7058l;
                storePageFragment = storePageFragment2;
            }
            return Unit.f64582a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        storePageFragment = this.f41276a;
        C8541r.m11034b(obj);
        StorePageFragment.m15698l1(storePageFragment, (EnumC4783g) obj);
        return Unit.f64582a;
    }
}

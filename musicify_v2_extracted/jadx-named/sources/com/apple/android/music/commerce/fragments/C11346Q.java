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

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.commerce.fragments.StorePageFragment$handleProtocolActionEvent$1", m24904f = "StorePageFragment.kt", m24905l = {1469}, m24906m = "invokeSuspend")
public final class C11346Q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f41309a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f41310b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ StorePageFragment f41311c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11346Q(String str, StorePageFragment storePageFragment, Continuation<? super C11346Q> continuation) {
        super(2, continuation);
        this.f41310b = str;
        this.f41311c = storePageFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11346Q(this.f41310b, this.f41311c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11346Q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f41309a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4777a c4777a = C4777a.f15977a;
            this.f41309a = 1;
            String str = this.f41310b;
            c4777a.getClass();
            obj = C4777a.m7058l(str, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        StorePageFragment.m15698l1(this.f41311c, (EnumC4783g) obj);
        return Unit.f64582a;
    }
}

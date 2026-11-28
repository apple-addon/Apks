package com.apple.android.music.common.fragment;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4125s;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.MusicContentFragment$awaitNavigationMenuPopulated$2", m24904f = "MusicContentFragment.kt", m24905l = {672}, m24906m = "invokeSuspend")
public final class C11899q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f42779a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MusicContentFragment f42780b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11899q(MusicContentFragment musicContentFragment, Continuation<? super C11899q> continuation) {
        super(2, continuation);
        this.f42780b = musicContentFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11899q(this.f42780b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11899q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f42779a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4125s c4125s = this.f42780b.f42642j;
            this.f42779a = 1;
            if (c4125s.m6278O(this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}

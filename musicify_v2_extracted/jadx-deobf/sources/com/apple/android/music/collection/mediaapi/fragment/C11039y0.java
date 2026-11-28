package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2128m;
import p292Nj.InterfaceC4052G;
import p477X.C7541d;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$PageIndicator$1$1$modifier$2$1$1", m24904f = "PlaylistEditCoverFragment.kt", m24905l = {621}, m24906m = "invokeSuspend")
public final class C11039y0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f40508a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7541d f40509b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f40510c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11039y0(C7541d c7541d, int i10, Continuation continuation) {
        super(2, continuation);
        this.f40509b = c7541d;
        this.f40510c = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11039y0(this.f40509b, this.f40510c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11039y0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f40508a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f40508a = 1;
            if (this.f40509b.m9979f(this.f40510c, C2128m.m3508e(0.0f, 0.0f, null, 7), this) == enumC18475a) {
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

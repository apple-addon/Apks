package com.apple.android.music.utils;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2141q0;
import p292Nj.C4054H;
import p292Nj.C4075S;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.utils.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.CpuLoggerKt$postDelayedAsync$1", m24904f = "CpuLogger.kt", m24905l = {C13449BR.duration}, m24906m = "invokeSuspend")
public final class C15499I extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52513a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f52514b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2141q0 f52515c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15499I(C2141q0 c2141q0, Continuation continuation) {
        super(2, continuation);
        this.f52515c = c2141q0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C15499I c15499i = new C15499I(this.f52515c, continuation);
        c15499i.f52514b = obj;
        return c15499i;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15499I) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC4052G interfaceC4052G;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52513a;
        C2141q0 c2141q0 = this.f52515c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f52514b;
            this.f52514b = interfaceC4052G2;
            this.f52513a = 1;
            if (C4075S.m6178b(8000L, this) == enumC18475a) {
                return enumC18475a;
            }
            interfaceC4052G = interfaceC4052G2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4052G = (InterfaceC4052G) this.f52514b;
            C8541r.m11034b(obj);
        }
        if (C4054H.m6148g(interfaceC4052G)) {
            c2141q0.invoke();
        }
        return Unit.f64582a;
    }
}

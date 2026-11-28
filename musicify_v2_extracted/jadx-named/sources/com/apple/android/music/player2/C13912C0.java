package com.apple.android.music.player2;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2075R0;
import p170I.C2098c;
import p170I.C2128m;
import p170I.C2134o;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.player2.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player2.VideoSeek10SecondsButtonKt$VideoSeek10SecondsButton$animateRotation$1$1$1", m24904f = "VideoSeek10SecondsButton.kt", m24905l = {42}, m24906m = "invokeSuspend")
public final class C13912C0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f48476a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2098c<Float, C2134o> f48477b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f48478c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13912C0(C2098c c2098c, Continuation continuation, boolean z10) {
        super(2, continuation);
        this.f48477b = c2098c;
        this.f48478c = z10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13912C0(this.f48477b, continuation, this.f48478c);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13912C0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f48476a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C2098c<Float, C2134o> c2098c = this.f48477b;
            Float f10 = new Float(((Number) c2098c.f6784e.getValue()).floatValue() + (this.f48478c ? C13449BR.repeatActionAllowed : -360));
            C2075R0 c2075r0M3509f = C2128m.m3509f(500, 0, null, 6);
            this.f48476a = 1;
            if (C2098c.m3480c(c2098c, f10, c2075r0M3509f, null, this, 12) == enumC18475a) {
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

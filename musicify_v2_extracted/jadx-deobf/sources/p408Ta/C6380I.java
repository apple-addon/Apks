package p408Ta;

import ai.C8541r;
import android.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2098c;
import p170I.C2134o;
import p170I.InterfaceC2125l;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ta.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$animateTo$2", m24904f = "MetalShaderAnimationState.kt", m24905l = {127}, m24906m = "invokeSuspend")
public final class C6380I extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21468a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Float f21469b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC2125l<Float> f21470c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC6399b f21471d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6380I(Float f10, InterfaceC2125l<Float> interfaceC2125l, AbstractC6399b abstractC6399b, Continuation<? super C6380I> continuation) {
        super(2, continuation);
        this.f21469b = f10;
        this.f21470c = interfaceC2125l;
        this.f21471d = abstractC6399b;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6380I(this.f21469b, this.f21470c, this.f21471d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6380I) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC2125l<Float> interfaceC2125l;
        C2098c<Float, C2134o> c2098c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21468a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            Float f10 = this.f21469b;
            if (f10 == null || (interfaceC2125l = this.f21470c) == null || (c2098c = ((AbstractC6399b.c) this.f21471d).f21530c) == null) {
                C4060K.m6151c(Log.e("b", "animateTo() FAILED, null values"));
            } else {
                this.f21468a = 1;
                if (C2098c.m3480c(c2098c, f10, interfaceC2125l, null, this, 12) == enumC18475a) {
                    return enumC18475a;
                }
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

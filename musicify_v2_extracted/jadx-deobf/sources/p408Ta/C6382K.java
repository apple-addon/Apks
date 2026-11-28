package p408Ta;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2098c;
import p170I.C2134o;
import p170I.InterfaceC2125l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ta.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$launchAnimateTo$1", m24904f = "MetalShaderAnimationState.kt", m24905l = {C13449BR.isActionModeActive}, m24906m = "invokeSuspend")
public final class C6382K extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21476a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2098c<Float, C2134o> f21477b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f21478c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC2125l<Float> f21479d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6382K(C2098c<Float, C2134o> c2098c, float f10, InterfaceC2125l<Float> interfaceC2125l, Continuation<? super C6382K> continuation) {
        super(2, continuation);
        this.f21477b = c2098c;
        this.f21478c = f10;
        this.f21479d = interfaceC2125l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6382K(this.f21477b, this.f21478c, this.f21479d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6382K) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21476a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            Float f10 = new Float(this.f21478c);
            this.f21476a = 1;
            if (C2098c.m3480c(this.f21477b, f10, this.f21479d, null, this, 12) == enumC18475a) {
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

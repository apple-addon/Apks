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
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ta.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$launchSnapTo$1", m24904f = "MetalShaderAnimationState.kt", m24905l = {C13449BR.isDigitalMaster}, m24906m = "invokeSuspend")
public final class C6383L extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21480a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2098c<Float, C2134o> f21481b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f21482c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6383L(C2098c<Float, C2134o> c2098c, float f10, Continuation<? super C6383L> continuation) {
        super(2, continuation);
        this.f21481b = c2098c;
        this.f21482c = f10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6383L(this.f21481b, this.f21482c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6383L) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21480a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            Float f10 = new Float(this.f21482c);
            this.f21480a = 1;
            if (this.f21481b.m3482e(f10, this) == enumC18475a) {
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

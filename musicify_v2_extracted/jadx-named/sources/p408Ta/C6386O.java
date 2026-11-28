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
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ta.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$snapTo$3", m24904f = "MetalShaderAnimationState.kt", m24905l = {C13449BR.iconDrawable}, m24906m = "invokeSuspend")
public final class C6386O extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21489a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Float f21490b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC6399b f21491c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21222a<Unit> f21492d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6386O(Float f10, AbstractC6399b abstractC6399b, InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super C6386O> continuation) {
        super(2, continuation);
        this.f21490b = f10;
        this.f21491c = abstractC6399b;
        this.f21492d = interfaceC21222a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6386O(this.f21490b, this.f21491c, this.f21492d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6386O) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21489a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            Float f10 = this.f21490b;
            C2098c<Float, C2134o> c2098c = ((AbstractC6399b.d) this.f21491c).f21534c;
            this.f21489a = 1;
            if (c2098c.m3482e(f10, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        this.f21492d.invoke();
        return Unit.f64582a;
    }
}

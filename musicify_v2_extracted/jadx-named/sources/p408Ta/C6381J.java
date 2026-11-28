package p408Ta;

import ai.C8541r;
import android.util.Log;
import com.apple.android.music.playback.C13449BR;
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

/* JADX INFO: renamed from: Ta.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$animateTo$3", m24904f = "MetalShaderAnimationState.kt", m24905l = {C13449BR.explanation}, m24906m = "invokeSuspend")
public final class C6381J extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21472a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Float f21473b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC2125l<Float> f21474c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC6399b f21475d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6381J(Float f10, InterfaceC2125l<Float> interfaceC2125l, AbstractC6399b abstractC6399b, Continuation<? super C6381J> continuation) {
        super(2, continuation);
        this.f21473b = f10;
        this.f21474c = interfaceC2125l;
        this.f21475d = abstractC6399b;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6381J(this.f21473b, this.f21474c, this.f21475d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6381J) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC2125l<Float> interfaceC2125l;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21472a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            Float f10 = this.f21473b;
            if (f10 == null || (interfaceC2125l = this.f21474c) == null) {
                C4060K.m6151c(Log.e("b", "animateTo() FAILED, null values"));
            } else {
                C2098c<Float, C2134o> c2098c = ((AbstractC6399b.d) this.f21475d).f21534c;
                this.f21472a = 1;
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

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
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ta.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$snapTo$animationY$1", m24904f = "MetalShaderAnimationState.kt", m24905l = {C13449BR.hideDescription}, m24906m = "invokeSuspend")
public final class C6388Q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21496a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Float f21497b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC6399b f21498c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21222a<Unit> f21499d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6388Q(Float f10, AbstractC6399b abstractC6399b, InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super C6388Q> continuation) {
        super(2, continuation);
        this.f21497b = f10;
        this.f21498c = abstractC6399b;
        this.f21499d = interfaceC21222a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6388Q(this.f21497b, this.f21498c, this.f21499d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6388Q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C2098c<Float, C2134o> c2098c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21496a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            Float f10 = this.f21497b;
            if (f10 == null || (c2098c = ((AbstractC6399b.c) this.f21498c).f21530c) == null) {
                C4060K.m6151c(Log.e("b", "snapTo() FAILED, null values"));
            } else {
                this.f21496a = 1;
                if (c2098c.m3482e(f10, this) == enumC18475a) {
                    return enumC18475a;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        this.f21499d.invoke();
        return Unit.f64582a;
    }
}

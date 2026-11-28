package p408Ta;

import ai.C8541r;
import android.util.Log;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ta.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$snapTo$animationX$1", m24904f = "MetalShaderAnimationState.kt", m24905l = {C13449BR.hasProfile}, m24906m = "invokeSuspend")
public final class C6387P extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Float f21493a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC6399b f21494b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a<Unit> f21495c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6387P(Float f10, AbstractC6399b abstractC6399b, InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super C6387P> continuation) {
        super(2, continuation);
        this.f21493a = f10;
        this.f21494b = abstractC6399b;
        this.f21495c = interfaceC21222a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6387P(this.f21493a, this.f21494b, this.f21495c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6387P) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        ((AbstractC6399b.c) this.f21494b).getClass();
        C4060K.m6151c(Log.e("b", "snapTo() FAILED, null values"));
        this.f21495c.invoke();
        return Unit.f64582a;
    }
}

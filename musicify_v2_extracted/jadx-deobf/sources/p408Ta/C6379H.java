package p408Ta;

import ai.C8541r;
import android.util.Log;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.InterfaceC2125l;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ta.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$animateTo$1", m24904f = "MetalShaderAnimationState.kt", m24905l = {C13449BR.duration}, m24906m = "invokeSuspend")
public final class C6379H extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Float f21465a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC2125l<Float> f21466b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC6399b f21467c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6379H(Float f10, InterfaceC2125l<Float> interfaceC2125l, AbstractC6399b abstractC6399b, Continuation<? super C6379H> continuation) {
        super(2, continuation);
        this.f21465a = f10;
        this.f21466b = interfaceC2125l;
        this.f21467c = abstractC6399b;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6379H(this.f21465a, this.f21466b, this.f21467c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6379H) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        if (this.f21465a != null && this.f21466b != null) {
            ((AbstractC6399b.c) this.f21467c).getClass();
        }
        C4060K.m6151c(Log.e("b", "animateTo() FAILED, null values"));
        return Unit.f64582a;
    }
}

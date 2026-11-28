package androidx.lifecycle;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.lifecycle.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.lifecycle.EmittedSource$disposeNow$2", m24904f = "CoroutineLiveData.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C9176k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9174j f32040a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9176k(C9174j c9174j, Continuation<? super C9176k> continuation) {
        super(2, continuation);
        this.f32040a = c9174j;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9176k(this.f32040a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9176k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C9174j c9174j = this.f32040a;
        if (!c9174j.f32034c) {
            c9174j.f32033b.removeSource(c9174j.f32032a);
            c9174j.f32034c = true;
        }
        return Unit.f64582a;
    }
}

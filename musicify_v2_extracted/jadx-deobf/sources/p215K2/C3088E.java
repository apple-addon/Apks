package p215K2;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4101g;
import p292Nj.C4125s;
import p292Nj.InterfaceC4052G;
import p334Pj.C4686l;
import p334Pj.C4690p;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$updateData$2", m24904f = "DataStoreImpl.kt", m24905l = {C13449BR.hideDivider}, m24906m = "invokeSuspend")
public final class C3088E extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f10020a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f10021b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3133m<Object> f10022c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21237p<Object, Continuation<Object>, Object> f10023d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3088E(C3133m<Object> c3133m, InterfaceC21237p<Object, ? super Continuation<Object>, ? extends Object> interfaceC21237p, Continuation<? super C3088E> continuation) {
        super(2, continuation);
        this.f10022c = c3133m;
        this.f10023d = interfaceC21237p;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3088E c3088e = new C3088E(this.f10022c, this.f10023d, continuation);
        c3088e.f10021b = obj;
        return c3088e;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
        return ((C3088E) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f10020a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f10021b;
        C4125s c4125s = new C4125s();
        C3133m<Object> c3133m = this.f10022c;
        AbstractC3108Z.a aVar = new AbstractC3108Z.a(this.f10023d, c4125s, c3133m.f10166h.m4900a(), interfaceC4052G.getCoroutineContext());
        C3122g0<AbstractC3108Z.a<Object>> c3122g0 = c3133m.f10170l;
        Object objMo6950e = c3122g0.f10109c.mo6950e(aVar);
        if (objMo6950e instanceof C4686l.a) {
            Throwable thM6972a = C4686l.m6972a(objMo6950e);
            if (thM6972a == null) {
                throw new C4690p("Channel was closed normally");
            }
            throw thM6972a;
        }
        if (objMo6950e instanceof C4686l.b) {
            throw new IllegalStateException("Check failed.");
        }
        if (((AtomicInteger) c3122g0.f10110d.f3100a).getAndIncrement() == 0) {
            C4101g.m6221c(c3122g0.f10107a, null, null, new C3120f0(c3122g0, null), 3);
        }
        this.f10020a = 1;
        Object objM6278O = c4125s.m6278O(this);
        return objM6278O == enumC18475a ? enumC18475a : objM6278O;
    }
}

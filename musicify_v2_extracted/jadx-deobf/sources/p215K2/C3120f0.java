package p215K2;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p334Pj.C4677c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.SimpleActor$offer$2", m24904f = "SimpleActor.kt", m24905l = {121, 121}, m24906m = "invokeSuspend")
public final class C3120f0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C3091H f10100a;

    /* JADX INFO: renamed from: b */
    public int f10101b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3122g0<Object> f10102c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3120f0(C3122g0<Object> c3122g0, Continuation<? super C3120f0> continuation) {
        super(2, continuation);
        this.f10102c = c3122g0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3120f0(this.f10102c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C3120f0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0047 A[PHI: r1 r7
      0x0047: PHI (r1v1 K2.H) = (r1v2 K2.H), (r1v3 K2.H) binds: [B:13:0x0044, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r7v6 java.lang.Object) = (r7v11 java.lang.Object), (r7v0 java.lang.Object) binds: [B:13:0x0044, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
    
        if (r1.invoke(r7, r6) == r0) goto L17;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0050 -> B:18:0x0053). Please report as a decompilation issue!!! */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C3091H c3091h;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f10101b;
        C3122g0<Object> c3122g0 = this.f10102c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            if (((AtomicInteger) c3122g0.f10110d.f3100a).get() <= 0) {
                throw new IllegalStateException("Check failed.");
            }
            C4130u0.m6265i(c3122g0.f10107a.getCoroutineContext());
            c3091h = c3122g0.f10108b;
            C4677c c4677c = c3122g0.f10109c;
            this.f10100a = c3091h;
            this.f10101b = 1;
            obj = c4677c.mo6939F(this);
            if (obj != enumC18475a) {
                this.f10100a = null;
                this.f10101b = 2;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            c3091h = this.f10100a;
            C8541r.m11034b(obj);
            this.f10100a = null;
            this.f10101b = 2;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        if (((AtomicInteger) c3122g0.f10110d.f3100a).decrementAndGet() == 0) {
            return Unit.f64582a;
        }
        C4130u0.m6265i(c3122g0.f10107a.getCoroutineContext());
        c3091h = c3122g0.f10108b;
        C4677c c4677c2 = c3122g0.f10109c;
        this.f10100a = c3091h;
        this.f10101b = 1;
        obj = c4677c2.mo6939F(this);
        if (obj != enumC18475a) {
            this.f10100a = null;
            this.f10101b = 2;
        }
        return enumC18475a;
    }
}

package Z2;

import Nj.C1699g;
import Nj.C1709l;
import Nj.InterfaceC1705j;
import android.content.Context;
import com.apple.android.music.playback.BR;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.AppWidgetUtilsKt$runGlance$1", f = "AppWidgetUtils.kt", l = {BR.isLive}, m = "invokeSuspend", v = 1)
public final class r extends p150gi.i implements p308oi.p<Pj.t<? super p308oi.p<? super InterfaceC6988n, ? super Integer, ? extends Unit>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f27877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC2753f0 f27878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f27879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ X2.r f27880e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.AppWidgetUtilsKt$runGlance$1$1", f = "AppWidgetUtils.kt", l = {BR.isLive}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f27881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AbstractC2753f0 f27882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f27883c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ X2.r f27884d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC2753f0 abstractC2753f0, Context context, X2.r rVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f27882b = abstractC2753f0;
            this.f27883c = context;
            this.f27884d = rVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f27882b, this.f27883c, this.f27884d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f27881a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f27881a = 1;
                if (this.f27882b.e(this.f27883c, this.f27884d, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AtomicReference<InterfaceC1705j<?>> f27885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Pj.t<p308oi.p<? super InterfaceC6988n, ? super Integer, Unit>> f27886b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AtomicReference<InterfaceC1705j<?>> atomicReference, Pj.t<? super p308oi.p<? super InterfaceC6988n, ? super Integer, Unit>> tVar) {
            this.f27885a = atomicReference;
            this.f27886b = tVar;
        }

        @Override // p108ei.e
        public final <R> R fold(R r10, p308oi.p<? super R, ? super ei.e.a, ? extends R> pVar) {
            return pVar.invoke(r10, this);
        }

        @Override // p108ei.e
        public final <E extends ei.e.a> E get(ei.e.b<E> bVar) {
            return (E) ei.e.a.C0675a.a(this, bVar);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Z2.G
        public final p129fi.a k(H0.h hVar, p150gi.c cVar) {
            C2779t c2779t;
            if (cVar instanceof C2779t) {
                c2779t = (C2779t) cVar;
                int i10 = c2779t.f27905e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c2779t.f27905e = i10 - Integer.MIN_VALUE;
                } else {
                    c2779t = new C2779t(this, cVar);
                }
            } else {
                c2779t = new C2779t(this, cVar);
            }
            Object obj = c2779t.f27903c;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = c2779t.f27905e;
            if (i11 == 0) {
                p020ai.r.b(obj);
                c2779t.f27901a = hVar;
                AtomicReference<InterfaceC1705j<?>> atomicReference = this.f27885a;
                Pj.t<p308oi.p<? super InterfaceC6988n, ? super Integer, Unit>> tVar = this.f27886b;
                c2779t.f27902b = tVar;
                c2779t.f27905e = 1;
                C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(c2779t));
                c1709l.s();
                c1709l.u(new C2777s(tVar));
                InterfaceC1705j<?> andSet = atomicReference.getAndSet(c1709l);
                if (andSet != null) {
                    andSet.q(null);
                }
                tVar.e(hVar);
                if (c1709l.r() == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            throw new p020ai.h();
        }

        @Override // p108ei.e
        public final p108ei.e minusKey(ei.e.b<?> bVar) {
            return ei.e.a.C0675a.b(this, bVar);
        }

        @Override // p108ei.e
        public final p108ei.e plus(p108ei.e eVar) {
            return ei.e.a.C0675a.c(this, eVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(AbstractC2753f0 abstractC2753f0, Context context, X2.r rVar, Continuation<? super r> continuation) {
        super(2, continuation);
        this.f27878c = abstractC2753f0;
        this.f27879d = context;
        this.f27880e = rVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        r rVar = new r(this.f27878c, this.f27879d, this.f27880e, continuation);
        rVar.f27877b = obj;
        return rVar;
    }

    @Override // p308oi.p
    public final Object invoke(Pj.t<? super p308oi.p<? super InterfaceC6988n, ? super Integer, ? extends Unit>> tVar, Continuation<? super Unit> continuation) {
        return ((r) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f27876a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            b bVar = new b(new AtomicReference(null), (Pj.t) this.f27877b);
            a aVar2 = new a(this.f27878c, this.f27879d, this.f27880e, null);
            this.f27876a = 1;
            if (C1699g.f(bVar, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}

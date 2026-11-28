package p312p1;

import Nj.C1709l;
import android.view.Choreographer;
import com.apple.android.music.library3.W;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.n;
import p020ai.r;
import p108ei.d;
import p108ei.e;
import p308oi.l;
import p308oi.p;
import p506z0.InterfaceC6983k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U implements InterfaceC6983k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Choreographer f67852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f67853b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements l<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ T f67854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f67855b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(T t9, c cVar) {
            super(1);
            this.f67854a = t9;
            this.f67855b = cVar;
        }

        @Override // p308oi.l
        public final Unit invoke(Throwable th2) {
            T t9 = this.f67854a;
            c cVar = this.f67855b;
            synchronized (t9.f67841d) {
                t9.f67843f.remove(cVar);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements l<Throwable, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f67857b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c cVar) {
            super(1);
            this.f67857b = cVar;
        }

        @Override // p308oi.l
        public final Unit invoke(Throwable th2) {
            U.this.f67852a.removeFrameCallback(this.f67857b);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1709l f67858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l<Long, R> f67859b;

        public c(C1709l c1709l, U u9, l lVar) {
            this.f67858a = c1709l;
            this.f67859b = lVar;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j10) {
            Object objA;
            try {
                objA = this.f67859b.invoke(Long.valueOf(j10));
            } catch (Throwable th2) {
                objA = r.a(th2);
            }
            this.f67858a.resumeWith(objA);
        }
    }

    public U(Choreographer choreographer, T t9) {
        this.f67852a = choreographer;
        this.f67853b = t9;
    }

    @Override // p108ei.e
    public final <R> R fold(R r10, p<? super R, ? super e.a, ? extends R> pVar) {
        return pVar.invoke(r10, this);
    }

    @Override // p108ei.e
    public final <E extends e.a> E get(e.b<E> bVar) {
        return (E) e.a.C0675a.a(this, bVar);
    }

    @Override // p108ei.e
    public final e minusKey(e.b<?> bVar) {
        return e.a.C0675a.b(this, bVar);
    }

    @Override // p506z0.InterfaceC6983k0
    public final <R> Object o(l<? super Long, ? extends R> lVar, Continuation<? super R> continuation) throws Throwable {
        T t9 = this.f67853b;
        if (t9 == null) {
            e.a aVar = continuation.getContext().get(d.a.f57340a);
            t9 = aVar instanceof T ? (T) aVar : null;
        }
        C1709l c1709l = new C1709l(1, W.c(continuation));
        c1709l.s();
        c cVar = new c(c1709l, this, lVar);
        if (t9 == null || !kotlin.jvm.internal.l.c(t9.f67839b, this.f67852a)) {
            this.f67852a.postFrameCallback(cVar);
            c1709l.u(new b(cVar));
        } else {
            synchronized (t9.f67841d) {
                try {
                    t9.f67843f.add(cVar);
                    if (!t9.f67846j) {
                        t9.f67846j = true;
                        t9.f67839b.postFrameCallback(t9.f67847k);
                    }
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            c1709l.u(new a(t9, cVar));
        }
        Object objR = c1709l.r();
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    @Override // p108ei.e
    public final e plus(e eVar) {
        return e.a.C0675a.c(this, eVar);
    }
}

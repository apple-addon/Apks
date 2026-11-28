package androidx.lifecycle;

import Nj.C1699g;
import Nj.InterfaceC1688a0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.lifecycle.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2912j implements InterfaceC1688a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H<?> f31567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CoroutineLiveData f31568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31569c;

    /* JADX INFO: renamed from: androidx.lifecycle.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.lifecycle.EmittedSource$dispose$1", f = "CoroutineLiveData.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2912j.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            C2912j c2912j = C2912j.this;
            if (!c2912j.f31569c) {
                c2912j.f31568b.removeSource(c2912j.f31567a);
                c2912j.f31569c = true;
            }
            return Unit.f62964a;
        }
    }

    public C2912j(H source, CoroutineLiveData coroutineLiveData) {
        kotlin.jvm.internal.l.g(source, "source");
        this.f31567a = source;
        this.f31568b = coroutineLiveData;
    }

    @Override // Nj.InterfaceC1688a0
    public final void dispose() {
        Xj.c cVar = Nj.Y.f13596a;
        C1699g.c(Nj.H.a(Uj.q.f22955a.z0()), null, null, new a(null), 3);
    }
}

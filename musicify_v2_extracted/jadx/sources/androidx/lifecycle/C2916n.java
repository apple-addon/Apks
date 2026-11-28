package androidx.lifecycle;

import Nj.C0;
import Nj.C1699g;
import Qj.InterfaceC1832g;
import Qj.x0;
import com.apple.android.music.library3.Q0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.lifecycle.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2916n {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.lifecycle.n$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", f = "FlowLiveData.kt", l = {105, 106, 108}, m = "invokeSuspend", v = 1)
    public static final class a<T> extends p150gi.i implements p308oi.p<Pj.t<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f31579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ H<T> f31580c;

        /* JADX INFO: renamed from: androidx.lifecycle.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1", f = "FlowLiveData.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class C0366a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ H<T> f31581a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C2915m f31582b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0366a(H h3, C2915m c2915m, Continuation continuation) {
                super(2, continuation);
                this.f31581a = h3;
                this.f31582b = c2915m;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0366a(this.f31581a, this.f31582b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((C0366a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                this.f31581a.observeForever(this.f31582b);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.n$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2", f = "FlowLiveData.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ H<T> f31583a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ K<T> f31584b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(H<T> h3, K<T> k10, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f31583a = h3;
                this.f31584b = k10;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f31583a, this.f31584b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                this.f31583a.removeObserver((K<? super T>) this.f31584b);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(H<T> h3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f31580c = h3;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f31580c, continuation);
            aVar.f31579b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((a) create((Pj.t) obj, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [androidx.lifecycle.K] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v9 */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            K k10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            ?? r10 = this.f31578a;
            H<T> h3 = this.f31580c;
            try {
                if (r10 == 0) {
                    p020ai.r.b(obj);
                    C2915m c2915m = new C2915m((Pj.t) this.f31579b, 0);
                    Xj.c cVar = Nj.Y.f13596a;
                    Oj.e eVarZ0 = Uj.q.f22955a.z0();
                    C0366a c0366a = new C0366a(h3, c2915m, null);
                    this.f31579b = c2915m;
                    this.f31578a = 1;
                    k10 = c2915m;
                    if (C1699g.f(eVarZ0, c0366a, this) == aVar) {
                    }
                    return aVar;
                }
                if (r10 == 1) {
                    K k11 = (K) this.f31579b;
                    p020ai.r.b(obj);
                    k10 = k11;
                } else {
                    if (r10 != 2) {
                        if (r10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th2 = (Throwable) this.f31579b;
                        p020ai.r.b(obj);
                        throw th2;
                    }
                    K k12 = (K) this.f31579b;
                    p020ai.r.b(obj);
                    r10 = k12;
                }
                throw new p020ai.h();
                this.f31579b = k10;
                this.f31578a = 2;
                r10 = k10;
                if (Nj.S.a(this) == aVar) {
                    return aVar;
                }
                throw new p020ai.h();
            } catch (Throwable th3) {
                Xj.c cVar2 = Nj.Y.f13596a;
                p108ei.e eVarPlus = Uj.q.f22955a.z0().plus(C0.f13560a);
                b bVar = new b(h3, r10, null);
                this.f31579b = th3;
                this.f31578a = 3;
                if (C1699g.f(eVarPlus, bVar, this) != aVar) {
                    throw th3;
                }
            }
        }
    }

    public static final <T> InterfaceC1832g<T> a(H<T> h3) {
        kotlin.jvm.internal.l.g(h3, "<this>");
        return Q0.g(Q0.h(new a(h3, null)), -1);
    }

    public static CoroutineLiveData b(InterfaceC1832g interfaceC1832g, p108ei.e context, int i10) {
        if ((i10 & 1) != 0) {
            context = p108ei.f.f57341a;
        }
        kotlin.jvm.internal.l.g(interfaceC1832g, "<this>");
        kotlin.jvm.internal.l.g(context, "context");
        CoroutineLiveData coroutineLiveData = new CoroutineLiveData(context, 5000L, new C2917o(interfaceC1832g, null));
        if (interfaceC1832g instanceof x0) {
            if (p349r.c.h1().f74652b.h1()) {
                coroutineLiveData.setValue(((x0) interfaceC1832g).getValue());
                return coroutineLiveData;
            }
            coroutineLiveData.postValue(((x0) interfaceC1832g).getValue());
        }
        return coroutineLiveData;
    }
}

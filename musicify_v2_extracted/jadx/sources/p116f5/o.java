package p116f5;

import Nj.C1699g;
import Nj.C1708k0;
import Nj.C1722s;
import Nj.G;
import Nj.I;
import Nj.r;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.q;
import p108ei.d;
import p108ei.f;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1", f = "RunBlockingUninterruptible.android.kt", l = {}, m = "invokeSuspend")
    public static final class a<T> extends i implements p<G, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f57989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ i f57990b;

        /* JADX INFO: renamed from: f5.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$1", f = "RunBlockingUninterruptible.android.kt", l = {52}, m = "invokeSuspend")
        public static final class C0682a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f57991a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f57992b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ C1722s f57993c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ i f57994d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0682a(C1722s c1722s, p pVar, Continuation continuation) {
                super(2, continuation);
                this.f57993c = c1722s;
                this.f57994d = (i) pVar;
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [gi.i, oi.p] */
            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0682a c0682a = new C0682a(this.f57993c, this.f57994d, continuation);
                c0682a.f57992b = obj;
                return c0682a;
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C0682a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0, types: [gi.i, oi.p] */
            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                r rVar;
                r rVar2;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f57991a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    G g10 = (G) this.f57992b;
                    C1722s c1722s = this.f57993c;
                    ?? r10 = this.f57994d;
                    try {
                        this.f57992b = c1722s;
                        this.f57991a = 1;
                        obj = r10.invoke(g10, this);
                        if (obj == aVar) {
                            return aVar;
                        }
                        rVar2 = c1722s;
                    } catch (Throwable th2) {
                        th = th2;
                        rVar = c1722s;
                        obj = p020ai.r.a(th);
                        rVar2 = rVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    rVar = (r) this.f57992b;
                    try {
                        p020ai.r.b(obj);
                        rVar2 = rVar;
                    } catch (Throwable th3) {
                        th = th3;
                        obj = p020ai.r.a(th);
                        rVar2 = rVar;
                    }
                }
                Throwable thA = q.a(obj);
                if (thA == null) {
                    rVar2.u(obj);
                } else {
                    rVar2.t(thA);
                }
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$2", f = "RunBlockingUninterruptible.android.kt", l = {58}, m = "invokeSuspend")
        public static final class b extends i implements p<G, Continuation<? super T>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f57995a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1722s f57996b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C1722s c1722s, Continuation continuation) {
                super(2, continuation);
                this.f57996b = c1722s;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f57996b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Object obj) {
                return ((b) create(g10, (Continuation) obj)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f57995a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                    return obj;
                }
                p020ai.r.b(obj);
                this.f57995a = 1;
                Object objO = this.f57996b.O(this);
                return objO == aVar ? aVar : objO;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(p<? super G, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f57990b = (i) pVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f57990b, continuation);
            aVar.f57989a = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Object obj) {
            return ((a) create(g10, (Continuation) obj)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r5v1, types: [gi.i, oi.p] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            ei.e.a aVar2 = ((G) this.f57989a).getCoroutineContext().get(d.a.f57340a);
            l.d(aVar2);
            d dVar = (d) aVar2;
            C1722s c1722s = new C1722s();
            C1699g.b(C1708k0.f13636a, dVar, I.UNDISPATCHED, new C0682a(c1722s, this.f57990b, null));
            while (!c1722s.z()) {
                try {
                    return C1699g.d(dVar, new b(c1722s, null));
                } catch (InterruptedException unused) {
                }
            }
            return c1722s.Y();
        }
    }

    public static final <T> T a(p<? super G, ? super Continuation<? super T>, ? extends Object> pVar) {
        Thread.interrupted();
        return (T) C1699g.d(f.f57341a, new a(pVar, null));
    }
}

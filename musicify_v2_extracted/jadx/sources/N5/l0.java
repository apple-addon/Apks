package N5;

import Nj.C1699g;
import Nj.C1725t0;
import U5.InterfaceC2428b;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.impl.WorkerWrapper$launch$1", f = "WorkerWrapper.kt", l = {98}, m = "invokeSuspend")
public final class l0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f13079b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.work.impl.WorkerWrapper$launch$1$resolution$1", f = "WorkerWrapper.kt", l = {98}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super j0.b>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ j0 f13081b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(j0 j0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f13081b = j0Var;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f13081b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super j0.b> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f13080a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                return obj;
            }
            p020ai.r.b(obj);
            this.f13080a = 1;
            Object objA = j0.a(this.f13081b, this);
            return objA == aVar ? aVar : objA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(j0 j0Var, Continuation<? super l0> continuation) {
        super(2, continuation);
        this.f13079b = j0Var;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new l0(this.f13079b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Boolean> continuation) {
        return ((l0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        final j0.b aVar;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f13078a;
        final j0 j0Var = this.f13079b;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                C1725t0 c1725t0 = j0Var.f13062m;
                a aVar3 = new a(j0Var, null);
                this.f13078a = 1;
                obj = C1699g.f(c1725t0, aVar3, this);
                if (obj == aVar2) {
                    return aVar2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            aVar = (j0.b) obj;
        } catch (d0 e10) {
            aVar = new j0.b.c(e10.f13026a);
        } catch (CancellationException unused) {
            aVar = new j0.b.a(0);
        } catch (Throwable unused2) {
            int i11 = p0.f13110a;
            M5.r.a().getClass();
            aVar = new j0.b.a(0);
        }
        Object objRunInTransaction = j0Var.f13059i.runInTransaction((Callable<Object>) new Callable() { // from class: N5.k0
            /* JADX WARN: Code duplicated, block: B:14:0x003e  */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                j0.b bVar = aVar;
                boolean z10 = bVar instanceof j0.b.C0126b;
                j0 j0Var2 = j0Var;
                U5.z zVar = j0Var2.f13051a;
                String str = j0Var2.f13053c;
                U5.A a10 = j0Var2.f13060j;
                boolean z11 = true;
                boolean z12 = false;
                if (z10) {
                    androidx.work.c.a c0408a = ((j0.b.C0126b) bVar).f13072a;
                    M5.C.b bVarH = a10.h(str);
                    j0Var2.f13059i.f().a(str);
                    if (bVarH == null) {
                        z11 = false;
                    } else if (bVarH == M5.C.b.RUNNING) {
                        if (c0408a instanceof androidx.work.c.a.C0409c) {
                            int i12 = p0.f13110a;
                            M5.r.a().getClass();
                            if (zVar.c()) {
                                j0Var2.c();
                            } else {
                                a10.o(M5.C.b.SUCCEEDED, str);
                                kotlin.jvm.internal.l.e(c0408a, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success");
                                androidx.work.b bVar2 = ((androidx.work.c.a.C0409c) c0408a).f34066a;
                                kotlin.jvm.internal.l.f(bVar2, "getOutputData(...)");
                                a10.u(str, bVar2);
                                j0Var2.f13057g.getClass();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                InterfaceC2428b interfaceC2428b = j0Var2.f13061k;
                                for (String str2 : interfaceC2428b.a(str)) {
                                    if (a10.h(str2) == M5.C.b.BLOCKED && interfaceC2428b.b(str2)) {
                                        int i13 = p0.f13110a;
                                        M5.r.a().getClass();
                                        a10.o(M5.C.b.ENQUEUED, str2);
                                        a10.t(jCurrentTimeMillis, str2);
                                    }
                                }
                            }
                        } else if (c0408a instanceof androidx.work.c.a.b) {
                            int i14 = p0.f13110a;
                            M5.r.a().getClass();
                            j0Var2.b(-256);
                        } else {
                            int i15 = p0.f13110a;
                            M5.r.a().getClass();
                            if (zVar.c()) {
                                j0Var2.c();
                            } else {
                                if (c0408a == null) {
                                    c0408a = new androidx.work.c.a.C0408a();
                                }
                                j0Var2.d(c0408a);
                            }
                        }
                        z11 = false;
                    } else if (bVarH.a()) {
                        z11 = false;
                    } else {
                        j0Var2.b(-512);
                    }
                    z12 = z11;
                } else if (bVar instanceof j0.b.a) {
                    j0Var2.d(((j0.b.a) bVar).f13071a);
                } else {
                    if (!(bVar instanceof j0.b.c)) {
                        throw new p020ai.n();
                    }
                    int i16 = ((j0.b.c) bVar).f13073a;
                    if (kotlin.jvm.internal.l.c(zVar.f22191y, Boolean.TRUE)) {
                        int i17 = p0.f13110a;
                        M5.r.a().getClass();
                        j0Var2.b(i16);
                    } else {
                        M5.C.b bVarH2 = a10.h(str);
                        if (bVarH2 == null || bVarH2.a()) {
                            int i18 = p0.f13110a;
                            M5.r rVarA = M5.r.a();
                            Objects.toString(bVarH2);
                            rVarA.getClass();
                            z11 = false;
                        } else {
                            int i19 = p0.f13110a;
                            M5.r rVarA2 = M5.r.a();
                            bVarH2.toString();
                            rVarA2.getClass();
                            a10.o(M5.C.b.ENQUEUED, str);
                            a10.setStopReason(str, i16);
                            a10.c(-1L, str);
                        }
                    }
                    z12 = z11;
                }
                return Boolean.valueOf(z12);
            }
        });
        kotlin.jvm.internal.l.f(objRunInTransaction, "runInTransaction(...)");
        return objRunInTransaction;
    }
}

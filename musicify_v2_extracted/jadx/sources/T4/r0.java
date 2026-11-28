package T4;

import Nj.InterfaceC1721r0;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f21060a = new b(this, true);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends CancellationException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r0 f21061a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(r0 runner) {
            super("Cancelled isolated runner");
            kotlin.jvm.internal.l.g(runner, "runner");
            this.f21061a = runner;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r0 f21062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f21063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Zj.c f21064c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public InterfaceC1721r0 f21065d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f21066e;

        public b(r0 singleRunner, boolean z10) {
            kotlin.jvm.internal.l.g(singleRunner, "singleRunner");
            this.f21062a = singleRunner;
            this.f21063b = z10;
            this.f21064c = Zj.d.a();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object a(InterfaceC1721r0 interfaceC1721r0, p150gi.c cVar) {
            s0 s0Var;
            Zj.c cVar2;
            if (cVar instanceof s0) {
                s0Var = (s0) cVar;
                int i10 = s0Var.f21077f;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    s0Var.f21077f = i10 - Integer.MIN_VALUE;
                } else {
                    s0Var = new s0(this, cVar);
                }
            } else {
                s0Var = new s0(this, cVar);
            }
            Object obj = s0Var.f21075d;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = s0Var.f21077f;
            if (i11 == 0) {
                p020ai.r.b(obj);
                s0Var.f21072a = this;
                s0Var.f21073b = interfaceC1721r0;
                cVar2 = this.f21064c;
                s0Var.f21074c = cVar2;
                s0Var.f21077f = 1;
                if (cVar2.a(s0Var) == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Zj.c cVar3 = s0Var.f21074c;
                interfaceC1721r0 = s0Var.f21073b;
                b bVar = s0Var.f21072a;
                p020ai.r.b(obj);
                cVar2 = cVar3;
                this = bVar;
            }
            try {
                if (interfaceC1721r0 == this.f21065d) {
                    this.f21065d = null;
                }
                Unit unit = Unit.f62964a;
                return Unit.f62964a;
            } finally {
                cVar2.b(null);
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object b(int i10, InterfaceC1721r0 interfaceC1721r0, p150gi.c cVar) {
            t0 t0Var;
            Zj.a aVar;
            b bVar;
            int i11;
            Zj.a aVar2;
            int i12;
            if (cVar instanceof t0) {
                t0Var = (t0) cVar;
                int i13 = t0Var.f21090g;
                if ((i13 & Integer.MIN_VALUE) != 0) {
                    t0Var.f21090g = i13 - Integer.MIN_VALUE;
                } else {
                    t0Var = new t0(this, cVar);
                }
            } else {
                t0Var = new t0(this, cVar);
            }
            Object obj = t0Var.f21088e;
            p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
            int i14 = t0Var.f21090g;
            boolean z10 = true;
            try {
                if (i14 == 0) {
                    p020ai.r.b(obj);
                    t0Var.f21084a = this;
                    t0Var.f21085b = interfaceC1721r0;
                    aVar = this.f21064c;
                    t0Var.f21086c = aVar;
                    t0Var.f21087d = i10;
                    t0Var.f21090g = 1;
                    if (aVar.a(t0Var) != aVar3) {
                    }
                    return aVar3;
                }
                if (i14 != 1) {
                    if (i14 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i11 = t0Var.f21087d;
                    aVar2 = t0Var.f21086c;
                    interfaceC1721r0 = t0Var.f21085b;
                    bVar = t0Var.f21084a;
                    try {
                        p020ai.r.b(obj);
                        aVar = aVar2;
                        i10 = i11;
                        this = bVar;
                        this.f21065d = interfaceC1721r0;
                        this.f21066e = i10;
                        aVar2 = aVar;
                        Boolean boolValueOf = Boolean.valueOf(z10);
                        aVar2.b(null);
                        return boolValueOf;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2.b(null);
                        throw th;
                    }
                }
                i10 = t0Var.f21087d;
                Zj.a aVar4 = t0Var.f21086c;
                interfaceC1721r0 = t0Var.f21085b;
                b bVar2 = t0Var.f21084a;
                p020ai.r.b(obj);
                aVar = aVar4;
                this = bVar2;
                InterfaceC1721r0 interfaceC1721r1 = this.f21065d;
                if (interfaceC1721r1 == null || !interfaceC1721r1.isActive() || (i12 = this.f21066e) < i10 || (i12 == i10 && this.f21063b)) {
                    if (interfaceC1721r1 != null) {
                        interfaceC1721r1.a(new a(this.f21062a));
                    }
                    if (interfaceC1721r1 != null) {
                        t0Var.f21084a = this;
                        t0Var.f21085b = interfaceC1721r0;
                        t0Var.f21086c = aVar;
                        t0Var.f21087d = i10;
                        t0Var.f21090g = 2;
                        if (interfaceC1721r1.L(t0Var) != aVar3) {
                            bVar = this;
                            i11 = i10;
                            aVar2 = aVar;
                            aVar = aVar2;
                            i10 = i11;
                            this = bVar;
                        }
                        return aVar3;
                    }
                    this.f21065d = interfaceC1721r0;
                    this.f21066e = i10;
                } else {
                    z10 = false;
                }
                aVar2 = aVar;
                Boolean boolValueOf2 = Boolean.valueOf(z10);
                aVar2.b(null);
                return boolValueOf2;
            } catch (Throwable th3) {
                th = th3;
                aVar2 = aVar;
                aVar2.b(null);
                throw th;
            }
        }
    }

    public r0(int i10) {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T4.r0] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public final Object a(int i10, p308oi.l lVar, p150gi.c cVar) {
        u0 u0Var;
        if (cVar instanceof u0) {
            u0Var = (u0) cVar;
            int i11 = u0Var.f21106d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                u0Var.f21106d = i11 - Integer.MIN_VALUE;
            } else {
                u0Var = new u0(this, cVar);
            }
        } else {
            u0Var = new u0(this, cVar);
        }
        Object obj = u0Var.f21104b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = u0Var.f21106d;
        try {
            if (i12 == 0) {
                p020ai.r.b(obj);
                v0 v0Var = new v0(this, i10, lVar, null);
                u0Var.f21103a = this;
                u0Var.f21106d = 1;
                Object objE = Nj.H.e(v0Var, u0Var);
                this = objE;
                if (objE == aVar) {
                    return aVar;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0 r0Var = u0Var.f21103a;
                p020ai.r.b(obj);
                this = r0Var;
            }
        } catch (a e10) {
            if (e10.f21061a != this) {
                throw e10;
            }
        }
        return Unit.f62964a;
    }
}

package p506z0;

import C0.b;
import J4.C1443o3;
import M0.n;
import Nj.C1727u0;
import Nj.G;
import Nj.H;
import Nj.InterfaceC1721r0;
import Qj.y0;
import Sb.C2243n;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.v;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2", f = "Recomposer.kt", l = {1173}, m = "invokeSuspend", v = 1)
public final class W0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1443o3 f85956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f85957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f85958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ U0 f85959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Y0 f85960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6983k0 f85961f;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2$2", f = "Recomposer.kt", l = {1173}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f85962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f85963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Y0 f85964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6983k0 f85965d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Y0 y10, InterfaceC6983k0 interfaceC6983k0, Continuation continuation) {
            super(2, continuation);
            this.f85964c = y10;
            this.f85965d = interfaceC6983k0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f85964c, this.f85965d, continuation);
            aVar.f85963b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f85962a;
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.f85963b;
                this.f85962a = 1;
                if (this.f85964c.invoke(g10, this.f85965d, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W0(U0 u9, Y0 y10, InterfaceC6983k0 interfaceC6983k0, Continuation continuation) {
        super(2, continuation);
        this.f85959d = u9;
        this.f85960e = y10;
        this.f85961f = interfaceC6983k0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        W0 w10 = new W0(this.f85959d, this.f85960e, this.f85961f, continuation);
        w10.f85958c = obj;
        return w10;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((W0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x00f9 A[EDGE_INSN: B:107:0x00f9->B:58:0x00f9 BREAK  A[LOOP:0: B:54:0x00e5->B:109:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0131 A[EDGE_INSN: B:110:0x0131->B:80:0x0131 BREAK  A[LOOP:1: B:75:0x011c->B:112:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6 A[Catch: all -> 0x00d9, TryCatch #4 {all -> 0x00d9, blocks: (B:46:0x00d2, B:48:0x00d6, B:51:0x00db), top: B:102:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:69:0x010d A[Catch: all -> 0x0110, TryCatch #0 {all -> 0x0110, blocks: (B:67:0x0109, B:69:0x010d, B:72:0x0112), top: B:95:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x012a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        y0 y0Var;
        b bVar;
        F0.b bVarAdd;
        InterfaceC1721r0 interfaceC1721r0;
        Throwable th2;
        C1443o3 c1443o3;
        List<L> listG;
        U0 u9;
        U0.c cVar;
        y0 y0Var2;
        b bVar2;
        F0.b bVarO0;
        U0 u10;
        U0.c cVar2;
        y0 y0Var3;
        b bVar3;
        F0.b bVarO1;
        int i10 = 1;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = this.f85957b;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1443o3 = this.f85956a;
            interfaceC1721r0 = (InterfaceC1721r0) this.f85958c;
            try {
                r.b(obj);
                c1443o3.dispose();
                u10 = this.f85959d;
                synchronized (u10.f85932d) {
                    try {
                        if (u10.f85933e == interfaceC1721r0) {
                            u10.f85933e = null;
                        }
                        u10.B();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                y0 y0Var4 = U0.f85927A;
                cVar2 = this.f85959d.f85952z;
                do {
                    y0Var3 = U0.f85927A;
                    bVar3 = (b) y0Var3.getValue();
                    bVarO1 = bVar3.o0(cVar2);
                    if (bVar3 != bVarO1) {
                        break;
                    }
                } while (!y0Var3.compareAndSet(bVar3, bVarO1));
                return Unit.f62964a;
            } catch (Throwable th4) {
                th2 = th4;
                c1443o3.dispose();
                u9 = this.f85959d;
                synchronized (u9.f85932d) {
                    try {
                        if (u9.f85933e == interfaceC1721r0) {
                            u9.f85933e = null;
                        }
                        u9.B();
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                y0 y0Var5 = U0.f85927A;
                cVar = this.f85959d.f85952z;
                do {
                    y0Var2 = U0.f85927A;
                    bVar2 = (b) y0Var2.getValue();
                    bVarO0 = bVar2.o0(cVar);
                    if (bVar2 != bVarO0) {
                        break;
                    }
                } while (!y0Var2.compareAndSet(bVar2, bVarO0));
                throw th2;
            }
        }
        r.b(obj);
        InterfaceC1721r0 interfaceC1721r0K = C1727u0.k(((G) this.f85958c).getCoroutineContext());
        U0 u11 = this.f85959d;
        synchronized (u11.f85932d) {
            Throwable th6 = u11.f85934f;
            if (th6 != null) {
                throw th6;
            }
            if (((U0.d) u11.f85949v.getValue()).compareTo(U0.d.ShuttingDown) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (u11.f85933e != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            u11.f85933e = interfaceC1721r0K;
            u11.B();
        }
        C2243n c2243n = new C2243n(this.f85959d, 4);
        n.e(n.f11906a);
        synchronized (n.f11908c) {
            n.f11913h = v.v0(c2243n, (Collection) n.f11913h);
            Unit unit = Unit.f62964a;
        }
        C1443o3 c1443o4 = new C1443o3(c2243n, i10);
        y0 y0Var6 = U0.f85927A;
        U0.c cVar3 = this.f85959d.f85952z;
        do {
            y0Var = U0.f85927A;
            bVar = (b) y0Var.getValue();
            bVarAdd = bVar.add((Object) cVar3);
            if (bVar == bVarAdd) {
                break;
            }
        } while (!y0Var.compareAndSet(bVar, bVarAdd));
        try {
            U0 u12 = this.f85959d;
            synchronized (u12.f85932d) {
                listG = u12.G();
            }
            int size = listG.size();
            for (int i12 = 0; i12 < size; i12++) {
                listG.get(i12).A();
            }
            a aVar2 = new a(this.f85960e, this.f85961f, null);
            this.f85958c = interfaceC1721r0K;
            this.f85956a = c1443o4;
            this.f85957b = 1;
            if (H.e(aVar2, this) == aVar) {
                return aVar;
            }
            interfaceC1721r0 = interfaceC1721r0K;
            c1443o3 = c1443o4;
            c1443o3.dispose();
            u10 = this.f85959d;
            synchronized (u10.f85932d) {
                if (u10.f85933e == interfaceC1721r0) {
                    u10.f85933e = null;
                }
                u10.B();
                y0 y0Var7 = U0.f85927A;
                cVar2 = this.f85959d.f85952z;
                do {
                    y0Var3 = U0.f85927A;
                    bVar3 = (b) y0Var3.getValue();
                    bVarO1 = bVar3.o0(cVar2);
                    if (bVar3 != bVarO1) {
                        break;
                        break;
                    }
                } while (!y0Var3.compareAndSet(bVar3, bVarO1));
                return Unit.f62964a;
            }
        } catch (Throwable th7) {
            interfaceC1721r0 = interfaceC1721r0K;
            th2 = th7;
            c1443o3 = c1443o4;
            c1443o3.dispose();
            u9 = this.f85959d;
            synchronized (u9.f85932d) {
                if (u9.f85933e == interfaceC1721r0) {
                    u9.f85933e = null;
                }
                u9.B();
                y0 y0Var8 = U0.f85927A;
                cVar = this.f85959d.f85952z;
                do {
                    y0Var2 = U0.f85927A;
                    bVar2 = (b) y0Var2.getValue();
                    bVarO0 = bVar2.o0(cVar);
                    if (bVar2 != bVarO0) {
                        break;
                        break;
                    }
                } while (!y0Var2.compareAndSet(bVar2, bVarO0));
                throw th2;
            }
        }
    }
}

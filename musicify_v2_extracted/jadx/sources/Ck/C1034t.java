package Ck;

import Nj.C1699g;
import kotlin.Unit;
import p252m1.C5460n0;
import p312p1.G0;
import p506z0.C6967e1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ck.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1034t implements InterfaceC1032q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K<?> f2402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1037w f2404c;

    /* JADX INFO: renamed from: Ck.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<O0.i, InterfaceC6988n, Integer, O0.i> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f2406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.k f2407c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1018c f2408d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<U0.c, Unit> f2409e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f2410f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z10, Q.k kVar, InterfaceC1018c interfaceC1018c, p308oi.l<? super U0.c, Unit> lVar, p308oi.a<Unit> aVar) {
            this.f2406b = z10;
            this.f2407c = kVar;
            this.f2408d = interfaceC1018c;
            this.f2409e = lVar;
            this.f2410f = aVar;
        }

        /* JADX WARN: Code duplicated, block: B:21:0x00c8  */
        @Override // p308oi.q
        public final O0.i invoke(O0.i iVar, InterfaceC6988n interfaceC6988n, Integer num) {
            boolean z10;
            int i10 = 0;
            int i11 = 1;
            O0.i composed = iVar;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            num.intValue();
            kotlin.jvm.internal.l.g(composed, "$this$composed");
            interfaceC6988n2.P(231415144);
            interfaceC6988n2.P(-1020089635);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(new U0.c(0L));
                interfaceC6988n2.t(objA);
            }
            final InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            Object objC = A.b.c(interfaceC6988n2, -1020087490);
            if (objC == c0912a) {
                objC = C4.f.h(new O1.l(0L));
                interfaceC6988n2.t(objC);
            }
            final InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objC;
            interfaceC6988n2.J();
            Object objA2 = interfaceC6988n2.A();
            if (objA2 == c0912a) {
                p506z0.S s10 = p506z0.V.f85954a;
                C6967e1 c6967e1 = new C6967e1(interfaceC6988n2.p());
                interfaceC6988n2.t(c6967e1);
                objA2 = c6967e1;
            }
            final Nj.G g10 = (Nj.G) objA2;
            interfaceC6988n2.P(-1020083376);
            Object objA3 = interfaceC6988n2.A();
            if (objA3 == c0912a) {
                objA3 = new Aa.h(interfaceC7000t0, 2, interfaceC7000t1);
                interfaceC6988n2.t(objA3);
            }
            interfaceC6988n2.J();
            O0.i iVarA = C5460n0.a(composed, (p308oi.l) objA3);
            C1034t c1034t = C1034t.this;
            K<?> k10 = c1034t.f2402a;
            if (this.f2406b) {
                Object key = c1034t.f2403b;
                k10.getClass();
                kotlin.jvm.internal.l.g(key, "key");
                if (((Boolean) C4.f.f(new E(key, i10, k10)).getValue()).booleanValue() || !((Boolean) c1034t.f2402a.l.getValue()).booleanValue()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            interfaceC6988n2.P(-1020069073);
            boolean zC = interfaceC6988n2.C(g10) | interfaceC6988n2.O(c1034t) | interfaceC6988n2.O(this.f2409e);
            Object objA4 = interfaceC6988n2.A();
            if (zC || objA4 == c0912a) {
                final p308oi.l<U0.c, Unit> lVar = this.f2409e;
                final C1034t c1034t2 = C1034t.this;
                p308oi.l lVar2 = new p308oi.l() { // from class: Ck.r
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        C1699g.c(g10, null, null, new C1033s(c1034t2, interfaceC7000t0, interfaceC7000t1, null), 3);
                        lVar.invoke((U0.c) obj);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(lVar2);
                objA4 = lVar2;
            }
            p308oi.l onDragStarted = (p308oi.l) objA4;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-1020052320);
            boolean zO = interfaceC6988n2.O(c1034t);
            p308oi.a<Unit> aVar = this.f2410f;
            boolean zO2 = zO | interfaceC6988n2.O(aVar);
            Object objA5 = interfaceC6988n2.A();
            if (zO2 || objA5 == c0912a) {
                objA5 = new Ba.F(c1034t, i11, aVar);
                interfaceC6988n2.t(objA5);
            }
            p308oi.a onDragStopped = (p308oi.a) objA5;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-1020048131);
            boolean zO3 = interfaceC6988n2.O(c1034t);
            Object objA6 = interfaceC6988n2.A();
            if (zO3 || objA6 == c0912a) {
                objA6 = new Aa.k(c1034t, i11);
                interfaceC6988n2.t(objA6);
            }
            p308oi.p onDrag = (p308oi.p) objA6;
            interfaceC6988n2.J();
            kotlin.jvm.internal.l.g(iVarA, "<this>");
            InterfaceC1018c interfaceC1018c = this.f2408d;
            kotlin.jvm.internal.l.g(onDragStarted, "onDragStarted");
            kotlin.jvm.internal.l.g(onDragStopped, "onDragStopped");
            kotlin.jvm.internal.l.g(onDrag, "onDrag");
            O0.i iVarA2 = O0.h.a(iVarA, G0.f67799a, new C1026k(k10, this.f2407c, onDragStopped, z10, interfaceC1018c, onDragStarted, onDrag));
            interfaceC6988n2.J();
            return iVarA2;
        }
    }

    public C1034t(K reorderableLazyCollectionState, Object key, C1037w c1037w) {
        kotlin.jvm.internal.l.g(reorderableLazyCollectionState, "reorderableLazyCollectionState");
        kotlin.jvm.internal.l.g(key, "key");
        this.f2402a = reorderableLazyCollectionState;
        this.f2403b = key;
        this.f2404c = c1037w;
    }

    @Override // Ck.InterfaceC1032q
    public final O0.i a(O0.i iVar, boolean z10, Q.k kVar, p308oi.l<? super U0.c, Unit> onDragStarted, p308oi.a<Unit> onDragStopped, InterfaceC1018c interfaceC1018c) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        kotlin.jvm.internal.l.g(onDragStarted, "onDragStarted");
        kotlin.jvm.internal.l.g(onDragStopped, "onDragStopped");
        return O0.h.a(iVar, G0.f67799a, new a(z10, kVar, interfaceC1018c, onDragStarted, onDragStopped));
    }

    @Override // Ck.InterfaceC1032q
    public final O0.i b(O0.i iVar, p308oi.l onDragStarted, p308oi.a onDragStopped) {
        kotlin.jvm.internal.l.g(iVar, "<this>");
        kotlin.jvm.internal.l.g(onDragStarted, "onDragStarted");
        kotlin.jvm.internal.l.g(onDragStopped, "onDragStopped");
        return a(iVar, true, null, onDragStarted, onDragStopped, InterfaceC1018c.a.f2302a);
    }
}

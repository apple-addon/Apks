package p291o1;

import F.K;
import O0.i;
import O1.m;
import S0.j;
import S0.k;
import T0.E;
import T0.H;
import T0.InterfaceC2341i;
import T0.InterfaceC2342j;
import T0.InterfaceC2348p;
import T0.v;
import T0.z;
import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.Collection;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p020ai.InterfaceC2826f;
import p082de.AbstractC4927f;
import p173i1.C;
import p173i1.C5058o;
import p173i1.EnumC5059p;
import p173i1.F;
import p173i1.G;
import p173i1.x;
import p252m1.A;
import p252m1.D0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5458m0;
import p252m1.InterfaceC5464p0;
import p252m1.InterfaceC5466q0;
import p252m1.InterfaceC5472u;
import p252m1.InterfaceC5475v0;
import p252m1.M;
import p252m1.Z;
import p271n1.c;
import p271n1.d;
import p271n1.e;
import p271n1.f;
import p271n1.g;
import p271n1.h;
import p447w1.C6546a;
import p447w1.C6562q;
import p447w1.L;
import p447w1.u;

/* JADX INFO: renamed from: o1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5555c extends i.c implements B, r, G0, D0, f, B0, A, InterfaceC5584t, InterfaceC2342j, z, E, r0, S0.b {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public i.b f66691L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f66692M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p271n1.a f66693Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public HashSet<c<?>> f66694T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public A f66695U;

    /* JADX INFO: renamed from: o1.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<Unit> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final Unit invoke() {
            C5555c.this.t2();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: o1.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements q0.a {
        public b() {
        }

        @Override // o1.q0.a
        public final void i() {
            C5555c c5555c = C5555c.this;
            if (c5555c.f66695U == null) {
                c5555c.j(C5571k.e(c5555c, 4194304));
            }
        }
    }

    /* JADX INFO: renamed from: o1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0783c extends n implements p308oi.a<Unit> {
        public C0783c() {
            super(0);
        }

        @Override // p308oi.a
        public final Unit invoke() {
            i.b bVar = C5555c.this.f66691L;
            l.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
            ((d) bVar).s1();
            return Unit.f62964a;
        }
    }

    @Override // p291o1.G0
    public final void I0(L l) {
        i.b bVar = this.f66691L;
        l.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        C6562q c6562qU = ((u) bVar).u();
        l.e(l, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        C6562q c6562q = (C6562q) l;
        if (c6562qU.f80180c) {
            c6562q.f80180c = true;
        }
        if (c6562qU.f80181d) {
            c6562q.f80181d = true;
        }
        K<p447w1.K<?>, Object> k10 = c6562qU.f80178a;
        Object[] objArr = k10.f3548b;
        Object[] objArr2 = k10.f3549c;
        long[] jArr = k10.f3547a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8;
                int i12 = 8 - ((~(i10 - length)) >>> 31);
                int i13 = 0;
                while (i13 < i12) {
                    if ((255 & j10) < 128) {
                        int i14 = (i10 << 3) + i13;
                        Object obj = objArr[i14];
                        Object obj2 = objArr2[i14];
                        p447w1.K<?> k11 = (p447w1.K) obj;
                        K<p447w1.K<?>, Object> k12 = c6562q.f80178a;
                        if (!k12.a(k11)) {
                            k12.m(k11, obj2);
                        } else if (obj2 instanceof C6546a) {
                            Object objD = k12.d(k11);
                            l.e(objD, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                            C6546a c6546a = (C6546a) objD;
                            String str = c6546a.f80127a;
                            if (str == null) {
                                str = ((C6546a) obj2).f80127a;
                            }
                            InterfaceC2826f interfaceC2826f = c6546a.f80128b;
                            if (interfaceC2826f == null) {
                                interfaceC2826f = ((C6546a) obj2).f80128b;
                            }
                            k12.m(k11, new C6546a(str, interfaceC2826f));
                        }
                    }
                    j10 >>= i11;
                    i13++;
                    i11 = i11;
                }
                if (i12 != i11) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // p271n1.f
    public final Object K1(h hVar) {
        C5554b0 c5554b0;
        this.f66694T.add(hVar);
        if (!this.f14367a.f14366H) {
            p234l1.a.b("visitAncestors called on an unattached node");
        }
        i.c cVar = this.f14367a.f14371e;
        E eG = C5571k.g(this);
        while (eG != null) {
            if ((eG.f66494i0.f66680f.f14370d & 32) != 0) {
                while (cVar != null) {
                    if ((cVar.f14369c & 32) != 0) {
                        ?? B10 = cVar;
                        ?? cVar2 = 0;
                        while (B10 != 0) {
                            if (B10 instanceof f) {
                                f fVar = (f) B10;
                                if (fVar.e0().H0(hVar)) {
                                    return fVar.e0().O0(hVar);
                                }
                            } else if ((B10.f14369c & 32) != 0 && (B10 instanceof AbstractC5575m)) {
                                i.c cVar3 = ((AbstractC5575m) B10).f66782M;
                                int i10 = 0;
                                B10 = B10;
                                cVar2 = cVar2;
                                while (cVar3 != null) {
                                    if ((cVar3.f14369c & 32) != 0) {
                                        i10++;
                                        cVar2 = cVar2;
                                        if (i10 == 1) {
                                            B10 = cVar3;
                                        } else {
                                            if (cVar2 == 0) {
                                                cVar2 = new B0.c(0, new i.c[16]);
                                            }
                                            if (B10 != 0) {
                                                cVar2.e(B10);
                                                B10 = 0;
                                            }
                                            cVar2.e(cVar3);
                                        }
                                    }
                                    cVar3 = cVar3.f14372f;
                                    B10 = B10;
                                    cVar2 = cVar2;
                                }
                                if (i10 == 1) {
                                }
                            }
                            B10 = C5571k.b(cVar2);
                        }
                    }
                    cVar = cVar.f14371e;
                }
            }
            eG = eG.H();
            cVar = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
        }
        return hVar.f65660a.invoke();
    }

    @Override // p291o1.D0
    public final boolean R1() {
        i.b bVar = this.f66691L;
        l.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((C) bVar).p1().getClass();
        return true;
    }

    @Override // p291o1.D0
    public final void X() {
        i.b bVar = this.f66691L;
        l.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((C) bVar).p1().getClass();
    }

    @Override // p291o1.r0
    public final boolean Z0() {
        return this.f14366H;
    }

    @Override // S0.b
    public final long c() {
        return m.c(C5571k.e(this, 128).f65021c);
    }

    @Override // T0.InterfaceC2342j
    public final void d(H h3) {
        i.b bVar = this.f66691L;
        if (!(bVar instanceof InterfaceC2341i)) {
            p234l1.a.b("onFocusEvent called on wrong node");
        }
        ((InterfaceC2341i) bVar).d(h3);
    }

    @Override // p271n1.f
    public final AbstractC4927f e0() {
        p271n1.a aVar = this.f66693Q;
        return aVar != null ? aVar : p271n1.b.f65659b;
    }

    @Override // p291o1.A
    public final void f(long j10) {
        i.b bVar = this.f66691L;
        if (bVar instanceof InterfaceC5466q0) {
            ((InterfaceC5466q0) bVar).f(j10);
        }
    }

    @Override // S0.b
    public final O1.c getDensity() {
        return C5571k.g(this).f66481b0;
    }

    @Override // S0.b
    public final O1.n getLayoutDirection() {
        return C5571k.g(this).f66483c0;
    }

    @Override // p291o1.B
    public final int h(L l, InterfaceC5472u interfaceC5472u, int i10) {
        i.b bVar = this.f66691L;
        l.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((M) bVar).h(l, interfaceC5472u, i10);
    }

    @Override // p291o1.r
    public final void i(H h3) {
        i.b bVar = this.f66691L;
        l.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        k kVar = (k) bVar;
        if (this.f66692M && (bVar instanceof j)) {
            i.b bVar2 = this.f66691L;
            if (bVar2 instanceof j) {
                A0 snapshotObserver = C5571k.h(this).getSnapshotObserver();
                snapshotObserver.f66444a.c(this, C5559e.f66749a, new C5557d(bVar2, this));
            }
            this.f66692M = false;
        }
        kVar.i(h3);
    }

    @Override // p291o1.A
    public final void j(A a10) {
        this.f66695U = a10;
        i.b bVar = this.f66691L;
        if (bVar instanceof InterfaceC5464p0) {
            ((InterfaceC5464p0) bVar).j(a10);
        }
    }

    @Override // O0.i.c
    public final void j2() {
        r2(true);
    }

    @Override // p291o1.B
    public final int k(L l, InterfaceC5472u interfaceC5472u, int i10) {
        i.b bVar = this.f66691L;
        l.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((M) bVar).k(l, interfaceC5472u, i10);
    }

    @Override // O0.i.c
    public final void k2() {
        s2();
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(AbstractC5558d0 abstractC5558d0) {
        i.b bVar = this.f66691L;
        l.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        ((InterfaceC5458m0) bVar).m(abstractC5558d0);
    }

    @Override // p291o1.D0
    public final void m1() {
        i.b bVar = this.f66691L;
        l.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        F.b bVarP1 = ((C) bVar).p1();
        if (bVarP1.f59428b == F.a.Dispatching) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            F f10 = F.this;
            G g10 = new G(f10);
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setSource(0);
            g10.invoke(motionEventObtain);
            motionEventObtain.recycle();
            bVarP1.f59428b = F.a.Unknown;
            f10.f59426c = false;
            bVarP1.f59429c = null;
        }
    }

    @Override // p291o1.B
    public final int n(L l, InterfaceC5472u interfaceC5472u, int i10) {
        i.b bVar = this.f66691L;
        l.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((M) bVar).n(l, interfaceC5472u, i10);
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        i.b bVar = this.f66691L;
        l.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((M) bVar).o(interfaceC5440d0, z10, j10);
    }

    @Override // p291o1.r
    public final void o1() {
        this.f66692M = true;
        C5583s.a(this);
    }

    @Override // p291o1.InterfaceC5569j, p291o1.D0
    public final void p() {
        if (this.f66691L instanceof C) {
            m1();
        }
    }

    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object, java.util.List] */
    @Override // p291o1.D0
    public final void p0(C5058o c5058o, EnumC5059p enumC5059p, long j10) {
        boolean z10;
        boolean z11;
        boolean z12;
        i.b bVar = this.f66691L;
        l.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        F.b bVarP1 = ((C) bVar).p1();
        bVarP1.getClass();
        ?? r12 = c5058o.f59518a;
        Collection collection = (Collection) r12;
        int size = collection.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                z10 = true;
                break;
            }
            x xVar = (x) r12.get(i10);
            if (Oc.c.e(xVar) || Oc.c.g(xVar)) {
                z10 = false;
                break;
            }
            i10++;
        }
        if (!z10) {
            z11 = false;
            break;
        }
        int size2 = collection.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size2) {
                z11 = true;
                break;
            } else {
                if (((x) r12.get(i11)).b()) {
                    z11 = false;
                    break;
                }
                i11++;
            }
        }
        F f10 = F.this;
        if (f10.f59426c) {
            z12 = true;
            break;
        }
        int size3 = collection.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size3) {
                if (!z11) {
                    z12 = false;
                    break;
                }
                break;
            } else {
                x xVar2 = (x) r12.get(i12);
                if (!Oc.c.e(xVar2) && !Oc.c.g(xVar2)) {
                    i12++;
                }
            }
            z12 = true;
            break;
        }
        if (bVarP1.f59428b != F.a.NotDispatching) {
            if (enumC5059p == EnumC5059p.Initial && z12) {
                bVarP1.f59429c = c5058o;
                bVarP1.C(c5058o, !z10 || f10.f59426c);
            }
            if (enumC5059p == EnumC5059p.Main && z10 && c5058o.equals(bVarP1.f59429c) && f10.f59426c) {
                int size4 = collection.size();
                for (int i13 = 0; i13 < size4; i13++) {
                    ((x) r12.get(i13)).a();
                }
            }
            if (enumC5059p == EnumC5059p.Final && !z12 && !c5058o.equals(bVarP1.f59429c)) {
                bVarP1.C(c5058o, true);
            }
        }
        if (enumC5059p == EnumC5059p.Final) {
            int size5 = collection.size();
            int i14 = 0;
            while (true) {
                if (i14 >= size5) {
                    bVarP1.f59428b = F.a.Unknown;
                    f10.f59426c = false;
                    bVarP1.f59429c = null;
                    break;
                } else if (!Oc.c.g((x) r12.get(i14))) {
                    break;
                } else {
                    i14++;
                }
            }
            if (c5058o.equals(bVarP1.f59429c) && z10) {
                int size6 = collection.size();
                for (int i15 = 0; i15 < size6; i15++) {
                    if (((x) r12.get(i15)).b()) {
                        if (f10.f59426c) {
                            break;
                        }
                        bVarP1.F(c5058o);
                        return;
                    }
                }
                int size7 = collection.size();
                for (int i16 = 0; i16 < size7; i16++) {
                    ((x) r12.get(i16)).a();
                }
            }
        }
    }

    @Override // p291o1.B0
    public final Object q(O1.c cVar, Object obj) {
        i.b bVar = this.f66691L;
        l.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return ((InterfaceC5475v0) bVar).q(cVar, obj);
    }

    public final void r2(boolean z10) {
        if (!this.f14366H) {
            p234l1.a.b("initializeModifier called on unattached node");
        }
        i.b bVar = this.f66691L;
        if ((this.f14369c & 32) != 0) {
            if (bVar instanceof d) {
                ((androidx.compose.ui.platform.a) C5571k.h(this)).I(new a());
            }
            if (bVar instanceof g) {
                g<?> gVar = (g) bVar;
                p271n1.a aVar = this.f66693Q;
                if (aVar == null || !aVar.H0(gVar.getKey())) {
                    p271n1.a aVar2 = new p271n1.a(22);
                    aVar2.f65658b = gVar;
                    this.f66693Q = aVar2;
                    if (C5559e.a(this)) {
                        e modifierLocalManager = C5571k.h(this).getModifierLocalManager();
                        h<?> key = gVar.getKey();
                        modifierLocalManager.f65662b.e(this);
                        modifierLocalManager.f65663c.e(key);
                        modifierLocalManager.a();
                    }
                } else {
                    aVar.f65658b = gVar;
                    e modifierLocalManager2 = C5571k.h(this).getModifierLocalManager();
                    h<?> key2 = gVar.getKey();
                    modifierLocalManager2.f65662b.e(this);
                    modifierLocalManager2.f65663c.e(key2);
                    modifierLocalManager2.a();
                }
            }
        }
        if ((this.f14369c & 4) != 0) {
            if (bVar instanceof j) {
                this.f66692M = true;
            }
            if (!z10) {
                C5571k.e(this, 2).C1();
            }
        }
        if ((this.f14369c & 2) != 0) {
            if (C5559e.a(this)) {
                AbstractC5558d0 abstractC5558d0 = this.f14374h;
                l.d(abstractC5558d0);
                ((C) abstractC5558d0).k2(this);
                p0 p0Var = abstractC5558d0.f66733q0;
                if (p0Var != null) {
                    p0Var.invalidate();
                }
            }
            if (!z10) {
                C5571k.e(this, 2).C1();
                C5571k.g(this).P();
            }
        }
        if (bVar instanceof D0) {
            ((D0) bVar).c0(C5571k.g(this));
        }
        if ((this.f14369c & 128) != 0 && (bVar instanceof InterfaceC5466q0) && C5559e.a(this)) {
            C5571k.g(this).P();
        }
        if ((this.f14369c & 4194304) != 0 && (bVar instanceof InterfaceC5464p0)) {
            this.f66695U = null;
            if (C5559e.a(this)) {
                q0 q0VarH = C5571k.h(this);
                androidx.compose.ui.platform.a aVar3 = (androidx.compose.ui.platform.a) q0VarH;
                aVar3.f30082y0.f66613f.e(new b());
                aVar3.L(null);
            }
        }
        if ((this.f14369c & 256) != 0 && (bVar instanceof InterfaceC5458m0) && C5559e.a(this)) {
            C5571k.g(this).P();
        }
        if (bVar instanceof T0.C) {
            ((T0.C) bVar).W().f20681a.e(this);
        }
        if ((this.f14369c & 16) != 0 && (bVar instanceof C)) {
            ((C) bVar).p1().f6668a = this.f14374h;
        }
        if ((this.f14369c & 8) != 0) {
            ((androidx.compose.ui.platform.a) C5571k.h(this)).F();
        }
    }

    @Override // p291o1.B
    public final int s(L l, InterfaceC5472u interfaceC5472u, int i10) {
        i.b bVar = this.f66691L;
        l.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((M) bVar).s(l, interfaceC5472u, i10);
    }

    public final void s2() {
        if (!this.f14366H) {
            p234l1.a.b("unInitializeModifier called on unattached node");
        }
        i.b bVar = this.f66691L;
        if ((this.f14369c & 32) != 0) {
            if (bVar instanceof g) {
                e modifierLocalManager = C5571k.h(this).getModifierLocalManager();
                h key = ((g) bVar).getKey();
                modifierLocalManager.f65664d.e(C5571k.g(this));
                modifierLocalManager.f65665e.e(key);
                modifierLocalManager.a();
            }
            if (bVar instanceof d) {
                C5559e.b bVar2 = C5559e.f66749a;
                ((d) bVar).s1();
            }
        }
        if ((this.f14369c & 8) != 0) {
            ((androidx.compose.ui.platform.a) C5571k.h(this)).F();
        }
        if (bVar instanceof T0.C) {
            ((T0.C) bVar).W().f20681a.s(this);
        }
    }

    public final void t2() {
        if (this.f14366H) {
            this.f66694T.clear();
            A0 snapshotObserver = C5571k.h(this).getSnapshotObserver();
            snapshotObserver.f66444a.c(this, C5559e.f66750b, new C0783c());
        }
    }

    public final String toString() {
        return this.f66691L.toString();
    }

    @Override // T0.z
    public final void x1(v vVar) {
        i.b bVar = this.f66691L;
        if (!(bVar instanceof InterfaceC2348p)) {
            p234l1.a.b("applyFocusProperties called on wrong node");
        }
        ((InterfaceC2348p) bVar).a2();
    }
}

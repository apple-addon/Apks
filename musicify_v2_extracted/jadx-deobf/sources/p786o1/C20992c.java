package p786o1;

import ai.InterfaceC8529f;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import de.AbstractC18125f;
import java.util.Collection;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p108F.C1184K;
import p294O0.InterfaceC4280i;
import p295O1.C4299m;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p306Oc.C4446c;
import p378S0.InterfaceC5652b;
import p378S0.InterfaceC5660j;
import p378S0.InterfaceC5661k;
import p398T0.EnumC6226H;
import p398T0.InterfaceC6221C;
import p398T0.InterfaceC6223E;
import p398T0.InterfaceC6245i;
import p398T0.InterfaceC6246j;
import p398T0.InterfaceC6252p;
import p398T0.InterfaceC6258v;
import p398T0.InterfaceC6262z;
import p683i1.C19044F;
import p683i1.C19045G;
import p683i1.C19072o;
import p683i1.C19081x;
import p683i1.EnumC19073p;
import p683i1.InterfaceC19041C;
import p741l1.C20115a;
import p757m1.InterfaceC20458A;
import p757m1.InterfaceC20465D0;
import p757m1.InterfaceC20482M;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20532m0;
import p757m1.InterfaceC20538p0;
import p757m1.InterfaceC20540q0;
import p757m1.InterfaceC20547u;
import p757m1.InterfaceC20550v0;
import p770n1.AbstractC20721c;
import p770n1.C20719a;
import p770n1.C20720b;
import p770n1.C20723e;
import p770n1.C20726h;
import p770n1.InterfaceC20722d;
import p770n1.InterfaceC20724f;
import p770n1.InterfaceC20725g;
import p803oi.InterfaceC21222a;
import p921w1.C24252K;
import p921w1.C24260a;
import p921w1.C24276q;
import p921w1.InterfaceC24253L;
import p921w1.InterfaceC24280u;

/* JADX INFO: renamed from: o1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20992c extends InterfaceC4280i.c implements InterfaceC20950B, InterfaceC21022r, InterfaceC20961G0, InterfaceC20955D0, InterfaceC20724f, InterfaceC20951B0, InterfaceC20948A, InterfaceC21026t, InterfaceC6246j, InterfaceC6262z, InterfaceC6223E, InterfaceC21023r0, InterfaceC5652b {

    /* JADX INFO: renamed from: L */
    public InterfaceC4280i.b f68365L;

    /* JADX INFO: renamed from: M */
    public boolean f68366M;

    /* JADX INFO: renamed from: Q */
    public C20719a f68367Q;

    /* JADX INFO: renamed from: T */
    public HashSet<AbstractC20721c<?>> f68368T;

    /* JADX INFO: renamed from: U */
    public InterfaceC20458A f68369U;

    /* JADX INFO: renamed from: o1.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<Unit> {
        public a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C20992c.this.m27715t2();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: o1.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21021q0.a {
        public b() {
        }

        @Override // p786o1.InterfaceC21021q0.a
        /* JADX INFO: renamed from: i */
        public final void mo27587i() {
            C20992c c20992c = C20992c.this;
            if (c20992c.f68369U == null) {
                c20992c.mo8509j(C21008k.m27768e(c20992c, 4194304));
            }
        }
    }

    /* JADX INFO: renamed from: o1.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<Unit> {
        public c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            InterfaceC4280i.b bVar = C20992c.this.f68365L;
            C19981l.m26523e(bVar, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
            ((InterfaceC20722d) bVar).m27280s1();
            return Unit.f64582a;
        }
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: I0 */
    public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
        InterfaceC4280i.b bVar = this.f68365L;
        C19981l.m26523e(bVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        C24276q c24276qMo30481u = ((InterfaceC24280u) bVar).mo30481u();
        C19981l.m26523e(interfaceC24253L, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        C24276q c24276q = (C24276q) interfaceC24253L;
        if (c24276qMo30481u.f82007c) {
            c24276q.f82007c = true;
        }
        if (c24276qMo30481u.f82008d) {
            c24276q.f82008d = true;
        }
        C1184K<C24252K<?>, Object> c1184k = c24276qMo30481u.f82005a;
        Object[] objArr = c1184k.f3558b;
        Object[] objArr2 = c1184k.f3559c;
        long[] jArr = c1184k.f3557a;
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
                        C24252K<?> c24252k = (C24252K) obj;
                        C1184K<C24252K<?>, Object> c1184k2 = c24276q.f82005a;
                        if (!c1184k2.m2069a(c24252k)) {
                            c1184k2.m2046m(c24252k, obj2);
                        } else if (obj2 instanceof C24260a) {
                            Object objM2072d = c1184k2.m2072d(c24252k);
                            C19981l.m26523e(objM2072d, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                            C24260a c24260a = (C24260a) objM2072d;
                            String str = c24260a.f81952a;
                            if (str == null) {
                                str = ((C24260a) obj2).f81952a;
                            }
                            InterfaceC8529f interfaceC8529f = c24260a.f81953b;
                            if (interfaceC8529f == null) {
                                interfaceC8529f = ((C24260a) obj2).f81953b;
                            }
                            c1184k2.m2046m(c24252k, new C24260a(str, interfaceC8529f));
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
    @Override // p770n1.InterfaceC20724f
    /* JADX INFO: renamed from: K1 */
    public final Object mo27283K1(C20726h c20726h) {
        C20991b0 c20991b0;
        this.f68368T.add(c20726h);
        if (!this.f14549a.f14548H) {
            C20115a.m26657b("visitAncestors called on an unattached node");
        }
        InterfaceC4280i.c cVar = this.f14549a.f14553e;
        C20956E c20956eM27770g = C21008k.m27770g(this);
        while (c20956eM27770g != null) {
            if ((c20956eM27770g.f68163i0.f68354f.f14552d & 32) != 0) {
                while (cVar != null) {
                    if ((cVar.f14551c & 32) != 0) {
                        ?? M27765b = cVar;
                        ?? c0212c = 0;
                        while (M27765b != 0) {
                            if (M27765b instanceof InterfaceC20724f) {
                                InterfaceC20724f interfaceC20724f = (InterfaceC20724f) M27765b;
                                if (interfaceC20724f.mo27284e0().mo24103H0(c20726h)) {
                                    return interfaceC20724f.mo27284e0().mo24109O0(c20726h);
                                }
                            } else if ((M27765b.f14551c & 32) != 0 && (M27765b instanceof AbstractC21012m)) {
                                InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                                int i10 = 0;
                                M27765b = M27765b;
                                c0212c = c0212c;
                                while (cVar2 != null) {
                                    if ((cVar2.f14551c & 32) != 0) {
                                        i10++;
                                        c0212c = c0212c;
                                        if (i10 == 1) {
                                            M27765b = cVar2;
                                        } else {
                                            if (c0212c == 0) {
                                                c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                            }
                                            if (M27765b != 0) {
                                                c0212c.m403e(M27765b);
                                                M27765b = 0;
                                            }
                                            c0212c.m403e(cVar2);
                                        }
                                    }
                                    cVar2 = cVar2.f14554f;
                                    M27765b = M27765b;
                                    c0212c = c0212c;
                                }
                                if (i10 == 1) {
                                }
                            }
                            M27765b = C21008k.m27765b(c0212c);
                        }
                    }
                    cVar = cVar.f14553e;
                }
            }
            c20956eM27770g = c20956eM27770g.m27563H();
            cVar = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
        }
        return c20726h.f67316a.invoke();
    }

    @Override // p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: R1 */
    public final boolean mo27549R1() {
        InterfaceC4280i.b bVar = this.f68365L;
        C19981l.m26523e(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((InterfaceC19041C) bVar).mo25257p1().getClass();
        return true;
    }

    @Override // p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: X */
    public final void mo27550X() {
        InterfaceC4280i.b bVar = this.f68365L;
        C19981l.m26523e(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((InterfaceC19041C) bVar).mo25257p1().getClass();
    }

    @Override // p786o1.InterfaceC21023r0
    /* JADX INFO: renamed from: Z0 */
    public final boolean mo7156Z0() {
        return this.f14548H;
    }

    @Override // p378S0.InterfaceC5652b
    /* JADX INFO: renamed from: c */
    public final long mo8250c() {
        return C4299m.m6495c(C21008k.m27768e(this, 128).f66672c);
    }

    @Override // p398T0.InterfaceC6246j
    /* JADX INFO: renamed from: d */
    public final void mo8547d(EnumC6226H enumC6226H) {
        InterfaceC4280i.b bVar = this.f68365L;
        if (!(bVar instanceof InterfaceC6245i)) {
            C20115a.m26657b("onFocusEvent called on wrong node");
        }
        ((InterfaceC6245i) bVar).m8549d(enumC6226H);
    }

    @Override // p770n1.InterfaceC20724f
    /* JADX INFO: renamed from: e0 */
    public final AbstractC18125f mo27284e0() {
        C20719a c20719a = this.f68367Q;
        return c20719a != null ? c20719a : C20720b.f67315b;
    }

    @Override // p786o1.InterfaceC20948A
    /* JADX INFO: renamed from: f */
    public final void mo6423f(long j10) {
        InterfaceC4280i.b bVar = this.f68365L;
        if (bVar instanceof InterfaceC20540q0) {
            ((InterfaceC20540q0) bVar).m27076f(j10);
        }
    }

    @Override // p378S0.InterfaceC5652b
    public final InterfaceC4289c getDensity() {
        return C21008k.m27770g(this).f68150b0;
    }

    @Override // p378S0.InterfaceC5652b
    public final EnumC4300n getLayoutDirection() {
        return C21008k.m27770g(this).f68152c0;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: h */
    public final int mo3007h(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        InterfaceC4280i.b bVar = this.f68365L;
        C19981l.m26523e(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC20482M) bVar).m27025h(abstractC20970L, interfaceC20547u, i10);
    }

    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: i */
    public final void mo4790i(C20962H c20962h) {
        InterfaceC4280i.b bVar = this.f68365L;
        C19981l.m26523e(bVar, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        InterfaceC5661k interfaceC5661k = (InterfaceC5661k) bVar;
        if (this.f68366M && (bVar instanceof InterfaceC5660j)) {
            InterfaceC4280i.b bVar2 = this.f68365L;
            if (bVar2 instanceof InterfaceC5660j) {
                C20949A0 snapshotObserver = C21008k.m27771h(this).getSnapshotObserver();
                snapshotObserver.f68113a.m5563c(this, C20996e.f68423a, new C20994d(bVar2, this));
            }
            this.f68366M = false;
        }
        interfaceC5661k.mo4785i(c20962h);
    }

    @Override // p786o1.InterfaceC20948A
    /* JADX INFO: renamed from: j */
    public final void mo8509j(InterfaceC20458A interfaceC20458A) {
        this.f68369U = interfaceC20458A;
        InterfaceC4280i.b bVar = this.f68365L;
        if (bVar instanceof InterfaceC20538p0) {
            ((InterfaceC20538p0) bVar).m27075j(interfaceC20458A);
        }
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        m27713r2(true);
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: k */
    public final int mo3008k(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        InterfaceC4280i.b bVar = this.f68365L;
        C19981l.m26523e(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC20482M) bVar).m27026k(abstractC20970L, interfaceC20547u, i10);
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        m27714s2();
    }

    @Override // p786o1.InterfaceC21026t
    /* JADX INFO: renamed from: m */
    public final void mo4792m(AbstractC20995d0 abstractC20995d0) {
        InterfaceC4280i.b bVar = this.f68365L;
        C19981l.m26523e(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        ((InterfaceC20532m0) bVar).mo26955m(abstractC20995d0);
    }

    @Override // p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: m1 */
    public final void mo4807m1() {
        InterfaceC4280i.b bVar = this.f68365L;
        C19981l.m26523e(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        C19044F.b bVarMo25257p1 = ((InterfaceC19041C) bVar).mo25257p1();
        if (bVarMo25257p1.f60990b == C19044F.a.Dispatching) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            C19044F c19044f = C19044F.this;
            C19045G c19045g = new C19045G(c19044f);
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setSource(0);
            c19045g.invoke(motionEventObtain);
            motionEventObtain.recycle();
            bVarMo25257p1.f60990b = C19044F.a.Unknown;
            c19044f.f60988c = false;
            bVarMo25257p1.f60991c = null;
        }
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: n */
    public final int mo3009n(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        InterfaceC4280i.b bVar = this.f68365L;
        C19981l.m26523e(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC20482M) bVar).m27027n(abstractC20970L, interfaceC20547u, i10);
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        InterfaceC4280i.b bVar = this.f68365L;
        C19981l.m26523e(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC20482M) bVar).mo10391o(interfaceC20514d0, interfaceC20506Z, j10);
    }

    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: o1 */
    public final void mo8252o1() {
        this.f68366M = true;
        C21024s.m27795a(this);
    }

    @Override // p786o1.InterfaceC21006j, p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: p */
    public final void mo6368p() {
        if (this.f68365L instanceof InterfaceC19041C) {
            mo4807m1();
        }
    }

    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object, java.util.List] */
    @Override // p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: p0 */
    public final void mo4808p0(C19072o c19072o, EnumC19073p enumC19073p, long j10) {
        boolean z10;
        boolean z11;
        boolean z12;
        InterfaceC4280i.b bVar = this.f68365L;
        C19981l.m26523e(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        C19044F.b bVarMo25257p1 = ((InterfaceC19041C) bVar).mo25257p1();
        bVarMo25257p1.getClass();
        ?? r12 = c19072o.f61080a;
        Collection collection = (Collection) r12;
        int size = collection.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                z10 = true;
                break;
            }
            C19081x c19081x = (C19081x) r12.get(i10);
            if (C4446c.m6767e(c19081x) || C4446c.m6769g(c19081x)) {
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
                if (((C19081x) r12.get(i11)).m25298b()) {
                    z11 = false;
                    break;
                }
                i11++;
            }
        }
        C19044F c19044f = C19044F.this;
        if (c19044f.f60988c) {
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
                C19081x c19081x2 = (C19081x) r12.get(i12);
                if (!C4446c.m6767e(c19081x2) && !C4446c.m6769g(c19081x2)) {
                    i12++;
                }
            }
            z12 = true;
            break;
        }
        if (bVarMo25257p1.f60990b != C19044F.a.NotDispatching) {
            if (enumC19073p == EnumC19073p.Initial && z12) {
                bVarMo25257p1.f60991c = c19072o;
                bVarMo25257p1.m25259C(c19072o, !z10 || c19044f.f60988c);
            }
            if (enumC19073p == EnumC19073p.Main && z10 && c19072o.equals(bVarMo25257p1.f60991c) && c19044f.f60988c) {
                int size4 = collection.size();
                for (int i13 = 0; i13 < size4; i13++) {
                    ((C19081x) r12.get(i13)).m25297a();
                }
            }
            if (enumC19073p == EnumC19073p.Final && !z12 && !c19072o.equals(bVarMo25257p1.f60991c)) {
                bVarMo25257p1.m25259C(c19072o, true);
            }
        }
        if (enumC19073p == EnumC19073p.Final) {
            int size5 = collection.size();
            int i14 = 0;
            while (true) {
                if (i14 >= size5) {
                    bVarMo25257p1.f60990b = C19044F.a.Unknown;
                    c19044f.f60988c = false;
                    bVarMo25257p1.f60991c = null;
                    break;
                } else if (!C4446c.m6769g((C19081x) r12.get(i14))) {
                    break;
                } else {
                    i14++;
                }
            }
            if (c19072o.equals(bVarMo25257p1.f60991c) && z10) {
                int size6 = collection.size();
                for (int i15 = 0; i15 < size6; i15++) {
                    if (((C19081x) r12.get(i15)).m25298b()) {
                        if (c19044f.f60988c) {
                            break;
                        }
                        bVarMo25257p1.m25260F(c19072o);
                        return;
                    }
                }
                int size7 = collection.size();
                for (int i16 = 0; i16 < size7; i16++) {
                    ((C19081x) r12.get(i16)).m25297a();
                }
            }
        }
    }

    @Override // p786o1.InterfaceC20951B0
    /* JADX INFO: renamed from: q */
    public final Object mo8179q(InterfaceC4289c interfaceC4289c, Object obj) {
        InterfaceC4280i.b bVar = this.f68365L;
        C19981l.m26523e(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return ((InterfaceC20550v0) bVar).mo3057q(interfaceC4289c, obj);
    }

    /* JADX INFO: renamed from: r2 */
    public final void m27713r2(boolean z10) {
        if (!this.f14548H) {
            C20115a.m26657b("initializeModifier called on unattached node");
        }
        InterfaceC4280i.b bVar = this.f68365L;
        if ((this.f14551c & 32) != 0) {
            if (bVar instanceof InterfaceC20722d) {
                ((ViewTreeObserverOnGlobalLayoutListenerC8824a) C21008k.m27771h(this)).m11464I(new a());
            }
            if (bVar instanceof InterfaceC20725g) {
                InterfaceC20725g<?> interfaceC20725g = (InterfaceC20725g) bVar;
                C20719a c20719a = this.f68367Q;
                if (c20719a == null || !c20719a.mo24103H0(interfaceC20725g.getKey())) {
                    C20719a c20719a2 = new C20719a(22);
                    c20719a2.f67314b = interfaceC20725g;
                    this.f68367Q = c20719a2;
                    if (C20996e.m27754a(this)) {
                        C20723e modifierLocalManager = C21008k.m27771h(this).getModifierLocalManager();
                        C20726h<?> key = interfaceC20725g.getKey();
                        modifierLocalManager.f67318b.m403e(this);
                        modifierLocalManager.f67319c.m403e(key);
                        modifierLocalManager.m27282a();
                    }
                } else {
                    c20719a.f67314b = interfaceC20725g;
                    C20723e modifierLocalManager2 = C21008k.m27771h(this).getModifierLocalManager();
                    C20726h<?> key2 = interfaceC20725g.getKey();
                    modifierLocalManager2.f67318b.m403e(this);
                    modifierLocalManager2.f67319c.m403e(key2);
                    modifierLocalManager2.m27282a();
                }
            }
        }
        if ((this.f14551c & 4) != 0) {
            if (bVar instanceof InterfaceC5660j) {
                this.f68366M = true;
            }
            if (!z10) {
                C21008k.m27768e(this, 2).m27717C1();
            }
        }
        if ((this.f14551c & 2) != 0) {
            if (C20996e.m27754a(this)) {
                AbstractC20995d0 abstractC20995d0 = this.f14556h;
                C19981l.m26522d(abstractC20995d0);
                ((C20952C) abstractC20995d0).m27546k2(this);
                InterfaceC21019p0 interfaceC21019p0 = abstractC20995d0.f68407q0;
                if (interfaceC21019p0 != null) {
                    interfaceC21019p0.invalidate();
                }
            }
            if (!z10) {
                C21008k.m27768e(this, 2).m27717C1();
                C21008k.m27770g(this).m27571P();
            }
        }
        if (bVar instanceof InterfaceC20465D0) {
            ((InterfaceC20465D0) bVar).mo8754c0(C21008k.m27770g(this));
        }
        if ((this.f14551c & 128) != 0 && (bVar instanceof InterfaceC20540q0) && C20996e.m27754a(this)) {
            C21008k.m27770g(this).m27571P();
        }
        if ((this.f14551c & 4194304) != 0 && (bVar instanceof InterfaceC20538p0)) {
            this.f68369U = null;
            if (C20996e.m27754a(this)) {
                InterfaceC21021q0 interfaceC21021q0M27771h = C21008k.m27771h(this);
                ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = (ViewTreeObserverOnGlobalLayoutListenerC8824a) interfaceC21021q0M27771h;
                viewTreeObserverOnGlobalLayoutListenerC8824a.f30521y0.f68286f.m403e(new b());
                viewTreeObserverOnGlobalLayoutListenerC8824a.m11467L(null);
            }
        }
        if ((this.f14551c & 256) != 0 && (bVar instanceof InterfaceC20532m0) && C20996e.m27754a(this)) {
            C21008k.m27770g(this).m27571P();
        }
        if (bVar instanceof InterfaceC6221C) {
            ((InterfaceC6221C) bVar).m8503W().f20943a.m403e(this);
        }
        if ((this.f14551c & 16) != 0 && (bVar instanceof InterfaceC19041C)) {
            ((InterfaceC19041C) bVar).mo25257p1().f6733a = this.f14556h;
        }
        if ((this.f14551c & 8) != 0) {
            ((ViewTreeObserverOnGlobalLayoutListenerC8824a) C21008k.m27771h(this)).m11461F();
        }
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: s */
    public final int mo3010s(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        InterfaceC4280i.b bVar = this.f68365L;
        C19981l.m26523e(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC20482M) bVar).m27028s(abstractC20970L, interfaceC20547u, i10);
    }

    /* JADX INFO: renamed from: s2 */
    public final void m27714s2() {
        if (!this.f14548H) {
            C20115a.m26657b("unInitializeModifier called on unattached node");
        }
        InterfaceC4280i.b bVar = this.f68365L;
        if ((this.f14551c & 32) != 0) {
            if (bVar instanceof InterfaceC20725g) {
                C20723e modifierLocalManager = C21008k.m27771h(this).getModifierLocalManager();
                C20726h key = ((InterfaceC20725g) bVar).getKey();
                modifierLocalManager.f67320d.m403e(C21008k.m27770g(this));
                modifierLocalManager.f67321e.m403e(key);
                modifierLocalManager.m27282a();
            }
            if (bVar instanceof InterfaceC20722d) {
                C20996e.b bVar2 = C20996e.f68423a;
                ((InterfaceC20722d) bVar).m27280s1();
            }
        }
        if ((this.f14551c & 8) != 0) {
            ((ViewTreeObserverOnGlobalLayoutListenerC8824a) C21008k.m27771h(this)).m11461F();
        }
        if (bVar instanceof InterfaceC6221C) {
            ((InterfaceC6221C) bVar).m8503W().f20943a.m411s(this);
        }
    }

    /* JADX INFO: renamed from: t2 */
    public final void m27715t2() {
        if (this.f14548H) {
            this.f68368T.clear();
            C20949A0 snapshotObserver = C21008k.m27771h(this).getSnapshotObserver();
            snapshotObserver.f68113a.m5563c(this, C20996e.f68424b, new c());
        }
    }

    public final String toString() {
        return this.f68365L.toString();
    }

    @Override // p398T0.InterfaceC6262z
    /* JADX INFO: renamed from: x1 */
    public final void mo7177x1(InterfaceC6258v interfaceC6258v) {
        InterfaceC4280i.b bVar = this.f68365L;
        if (!(bVar instanceof InterfaceC6252p)) {
            C20115a.m26657b("applyFocusProperties called on wrong node");
        }
        ((InterfaceC6252p) bVar).m8557a2();
    }
}

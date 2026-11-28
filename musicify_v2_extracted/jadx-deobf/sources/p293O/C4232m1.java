package p293O;

import ai.C8541r;
import android.view.ViewTreeObserver;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.internal.C19963E;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p056Cc.C0620a;
import p116F7.C1329l;
import p212K.EnumC2970O0;
import p212K.InterfaceC2987X0;
import p294O0.InterfaceC4280i;
import p295O1.C4305s;
import p419U0.C6543c;
import p663h1.C18862b;
import p663h1.C18867g;
import p741l1.C20115a;
import p786o1.AbstractC21012m;
import p786o1.C20956E;
import p786o1.C20991b0;
import p786o1.C21008k;
import p786o1.InterfaceC20971L0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.m1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4232m1 {

    /* JADX INFO: renamed from: a */
    public InterfaceC4208e1 f14268a;

    /* JADX INFO: renamed from: b */
    public InterfaceC2987X0 f14269b;

    /* JADX INFO: renamed from: c */
    public InterfaceC4210f0 f14270c;

    /* JADX INFO: renamed from: d */
    public EnumC4150D0 f14271d;

    /* JADX INFO: renamed from: e */
    public boolean f14272e;

    /* JADX INFO: renamed from: f */
    public C18862b f14273f;

    /* JADX INFO: renamed from: g */
    public final C4196a1 f14274g;

    /* JADX INFO: renamed from: h */
    public final C1329l f14275h;

    /* JADX INFO: renamed from: i */
    public boolean f14276i;

    /* JADX INFO: renamed from: j */
    public int f14277j = 1;

    /* JADX INFO: renamed from: k */
    public InterfaceC4172O0 f14278k = C4177R0.f14023b;

    /* JADX INFO: renamed from: l */
    public final C4223j1 f14279l = new C4223j1(this);

    /* JADX INFO: renamed from: m */
    public final C4214g1 f14280m = new C4214g1(this, 0);

    public C4232m1(InterfaceC4208e1 interfaceC4208e1, InterfaceC2987X0 interfaceC2987X0, InterfaceC4210f0 interfaceC4210f0, EnumC4150D0 enumC4150D0, boolean z10, C18862b c18862b, C4196a1 c4196a1, C1329l c1329l) {
        this.f14268a = interfaceC4208e1;
        this.f14269b = interfaceC2987X0;
        this.f14270c = interfaceC4210f0;
        this.f14271d = enumC4150D0;
        this.f14272e = z10;
        this.f14273f = c18862b;
        this.f14274g = c4196a1;
        this.f14275h = c1329l;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m6386a(long j10, AbstractC18775c abstractC18775c) throws Throwable {
        C4217h1 c4217h1;
        C4232m1 c4232m1;
        Throwable th2;
        C19963E c19963e;
        if (abstractC18775c instanceof C4217h1) {
            c4217h1 = (C4217h1) abstractC18775c;
            int i10 = c4217h1.f14191d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4217h1.f14191d = i10 - Integer.MIN_VALUE;
            } else {
                c4217h1 = new C4217h1(this, abstractC18775c);
            }
        } else {
            c4217h1 = new C4217h1(this, abstractC18775c);
        }
        Object obj = c4217h1.f14189b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4217h1.f14191d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19963e = c4217h1.f14188a;
            try {
                C8541r.m11034b(obj);
                c4232m1 = this;
                c4232m1.f14276i = false;
                return new C4305s(c19963e.f64586a);
            } catch (Throwable th3) {
                th2 = th3;
                c4232m1 = this;
                c4232m1.f14276i = false;
                throw th2;
            }
        }
        C8541r.m11034b(obj);
        C19963E c19963e2 = new C19963E();
        c19963e2.f64586a = j10;
        this.f14276i = true;
        try {
            EnumC2970O0 enumC2970O0 = EnumC2970O0.Default;
            c4232m1 = this;
            try {
                C4220i1 c4220i1 = new C4220i1(c4232m1, c19963e2, j10, null);
                c4217h1.f14188a = c19963e2;
                c4217h1.f14191d = 1;
                if (c4232m1.m6391f(enumC2970O0, c4220i1, c4217h1) == enumC18475a) {
                    return enumC18475a;
                }
                c19963e = c19963e2;
                c4232m1.f14276i = false;
                return new C4305s(c19963e.f64586a);
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                c4232m1.f14276i = false;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            c4232m1 = this;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m6387b(long j10, boolean z10, AbstractC18781i abstractC18781i) {
        if (z10) {
            InterfaceC4210f0 interfaceC4210f0 = this.f14270c;
            C0620a c0620a = C4177R0.f14022a;
            if (interfaceC4210f0 instanceof C4147C) {
                return Unit.f64582a;
            }
        }
        long jM6525a = C4305s.m6525a(0.0f, 0.0f, this.f14271d == EnumC4150D0.Horizontal ? 1 : 2, j10);
        C4226k1 c4226k1 = new C4226k1(this, null);
        InterfaceC2987X0 interfaceC2987X0 = this.f14269b;
        if (interfaceC2987X0 != null && (this.f14268a.mo4866d() || this.f14268a.mo4865c())) {
            Object objMo4813j = interfaceC2987X0.mo4813j(jM6525a, c4226k1, abstractC18781i);
            return objMo4813j == EnumC18475a.COROUTINE_SUSPENDED ? objMo4813j : Unit.f64582a;
        }
        C4226k1 c4226k2 = new C4226k1(c4226k1.f14253d, abstractC18781i);
        c4226k2.f14252c = jM6525a;
        Object objInvokeSuspend = c4226k2.invokeSuspend(Unit.f64582a);
        return objInvokeSuspend == EnumC18475a.COROUTINE_SUSPENDED ? objInvokeSuspend : Unit.f64582a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r13v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v10, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX INFO: renamed from: c */
    public final long m6388c(InterfaceC4172O0 interfaceC4172O0, long j10, int i10) {
        int i11;
        C18867g c18867g;
        C18867g c18867g2;
        long j11;
        long jMo6356w0;
        InterfaceC20971L0 interfaceC20971L0;
        C20991b0 c20991b0;
        ?? c0212c;
        ?? M27765b;
        int i12;
        InterfaceC20971L0 interfaceC20971L1;
        C20991b0 c20991b1;
        ?? M27765b2;
        C18867g c18867g3 = this.f14273f.f60567a;
        int i13 = 262144;
        int i14 = 1;
        if (c18867g3 == null || !c18867g3.f14548H) {
            i11 = 262144;
            c18867g = null;
        } else {
            if (!c18867g3.f14549a.f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar = c18867g3.f14549a.f14553e;
            C20956E c20956eM27770g = C21008k.m27770g(c18867g3);
            loop0: while (true) {
                if (c20956eM27770g == null) {
                    i11 = i13;
                    interfaceC20971L1 = null;
                    break;
                }
                if ((c20956eM27770g.f68163i0.f68354f.f14552d & i13) != 0) {
                    while (cVar != null) {
                        if ((cVar.f14551c & i13) != 0) {
                            ?? r13 = cVar;
                            ?? c0212c2 = 0;
                            while (r13 != 0) {
                                if (r13 instanceof InterfaceC20971L0) {
                                    interfaceC20971L1 = (InterfaceC20971L0) r13;
                                    i11 = i13;
                                    if (C19981l.m26521c(c18867g3.mo4831x(), interfaceC20971L1.mo4831x()) && C18867g.class == interfaceC20971L1.getClass()) {
                                        break loop0;
                                    }
                                } else {
                                    i11 = i13;
                                    if ((r13.f14551c & i11) != 0 && (r13 instanceof AbstractC21012m)) {
                                        InterfaceC4280i.c cVar2 = ((AbstractC21012m) r13).f68456M;
                                        int i15 = 0;
                                        M27765b2 = r13;
                                        c0212c2 = c0212c2;
                                        while (cVar2 != null) {
                                            if ((cVar2.f14551c & i11) != 0) {
                                                i15++;
                                                c0212c2 = c0212c2;
                                                if (i15 == 1) {
                                                    M27765b2 = cVar2;
                                                } else {
                                                    if (c0212c2 == 0) {
                                                        c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                    }
                                                    if (M27765b2 != 0) {
                                                        c0212c2.m403e(M27765b2);
                                                        M27765b2 = 0;
                                                    }
                                                    c0212c2.m403e(cVar2);
                                                }
                                            }
                                            cVar2 = cVar2.f14554f;
                                            M27765b2 = M27765b2;
                                            c0212c2 = c0212c2;
                                        }
                                        if (i15 == 1) {
                                        }
                                    }
                                    i13 = i11;
                                    r13 = M27765b2;
                                    c0212c2 = c0212c2;
                                }
                                M27765b2 = C21008k.m27765b(c0212c2);
                                i13 = i11;
                                r13 = M27765b2;
                                c0212c2 = c0212c2;
                            }
                        }
                        cVar = cVar.f14553e;
                        i13 = i13;
                    }
                }
                int i16 = i13;
                c20956eM27770g = c20956eM27770g.m27563H();
                cVar = (c20956eM27770g == null || (c20991b1 = c20956eM27770g.f68163i0) == null) ? null : c20991b1.f68353e;
                i13 = i16;
            }
            c18867g = (C18867g) interfaceC20971L1;
        }
        long jMo9995V = c18867g != null ? c18867g.mo9995V(i10, j10) : 0L;
        long jM8815e = C6543c.m8815e(j10, jMo9995V);
        long jM6390e = m6390e(m6393h(interfaceC4172O0.mo6310c(m6392g(m6390e(this.f14271d == EnumC4150D0.Horizontal ? C6543c.m8811a(jM8815e, 0.0f, 1) : C6543c.m8811a(jM8815e, 0.0f, 2))))));
        C4196a1 c4196a1 = this.f14274g;
        if (c4196a1.f14548H) {
            ViewTreeObserver viewTreeObserver = ((ViewTreeObserverOnGlobalLayoutListenerC8824a) C21008k.m27771h(c4196a1)).getViewTreeObserver();
            try {
                if (ViewTreeObserverOnGlobalLayoutListenerC8824a.f30438p1 == null) {
                    Method declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", new Class[0]);
                    declaredMethod.setAccessible(true);
                    ViewTreeObserverOnGlobalLayoutListenerC8824a.f30438p1 = declaredMethod;
                }
                Method method = ViewTreeObserverOnGlobalLayoutListenerC8824a.f30438p1;
                if (method != null) {
                    method.invoke(viewTreeObserver, new Object[0]);
                }
            } catch (Exception unused) {
            }
        }
        long jM8815e2 = C6543c.m8815e(jM8815e, jM6390e);
        C18867g c18867g4 = this.f14273f.f60567a;
        if (c18867g4 == null || !c18867g4.f14548H) {
            c18867g2 = null;
        } else {
            if (!c18867g4.f14549a.f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar3 = c18867g4.f14549a.f14553e;
            C20956E c20956eM27770g2 = C21008k.m27770g(c18867g4);
            loop3: while (true) {
                if (c20956eM27770g2 == null) {
                    interfaceC20971L0 = null;
                    break;
                }
                if ((c20956eM27770g2.f68163i0.f68354f.f14552d & i11) != 0) {
                    while (cVar3 != null) {
                        if ((cVar3.f14551c & i11) != 0) {
                            ?? r10 = cVar3;
                            ?? r11 = 0;
                            while (r10 != 0) {
                                if (r10 instanceof InterfaceC20971L0) {
                                    InterfaceC20971L0 interfaceC20971L2 = (InterfaceC20971L0) r10;
                                    if (C19981l.m26521c(c18867g4.mo4831x(), interfaceC20971L2.mo4831x()) && C18867g.class == interfaceC20971L2.getClass()) {
                                        interfaceC20971L0 = interfaceC20971L2;
                                        break loop3;
                                    }
                                } else {
                                    if ((r10.f14551c & i11) != 0 && (r10 instanceof AbstractC21012m)) {
                                        InterfaceC4280i.c cVar4 = ((AbstractC21012m) r10).f68456M;
                                        int i17 = 0;
                                        M27765b = r10;
                                        c0212c = r11;
                                        while (cVar4 != null) {
                                            M27765b = M27765b;
                                            if ((cVar4.f14551c & i11) != 0) {
                                                i17++;
                                                if (i17 == i14) {
                                                    M27765b = cVar4;
                                                } else {
                                                    c0212c = c0212c == 0 ? new C0212c(0, new InterfaceC4280i.c[16]) : c0212c;
                                                    if (M27765b != 0) {
                                                        c0212c.m403e(M27765b);
                                                        M27765b = 0;
                                                    }
                                                    c0212c.m403e(cVar4);
                                                }
                                            }
                                            cVar4 = cVar4.f14554f;
                                            i14 = 1;
                                            M27765b = M27765b;
                                            c0212c = c0212c;
                                        }
                                        i12 = i14;
                                        c0212c = c0212c;
                                        if (i17 == i12) {
                                        }
                                        i14 = i12;
                                        r10 = M27765b;
                                        r11 = c0212c;
                                    }
                                    M27765b = C21008k.m27765b(c0212c);
                                    i14 = i12;
                                    r10 = M27765b;
                                    r11 = c0212c;
                                }
                                i12 = i14;
                                c0212c = r11;
                                M27765b = C21008k.m27765b(c0212c);
                                i14 = i12;
                                r10 = M27765b;
                                r11 = c0212c;
                            }
                        }
                        cVar3 = cVar3.f14553e;
                        i14 = i14;
                    }
                }
                int i18 = i14;
                c20956eM27770g2 = c20956eM27770g2.m27563H();
                cVar3 = (c20956eM27770g2 == null || (c20991b0 = c20956eM27770g2.f68163i0) == null) ? null : c20991b0.f68353e;
                i14 = i18;
            }
            c18867g2 = (C18867g) interfaceC20971L0;
        }
        if (c18867g2 != null) {
            jMo6356w0 = c18867g2.mo6356w0(i10, jM6390e, jM8815e2);
            j11 = jM6390e;
        } else {
            j11 = jM6390e;
            jMo6356w0 = 0;
        }
        return C6543c.m8816f(C6543c.m8816f(jMo9995V, j11), jMo6356w0);
    }

    /* JADX INFO: renamed from: d */
    public final float m6389d(float f10) {
        return this.f14272e ? f10 * (-1) : f10;
    }

    /* JADX INFO: renamed from: e */
    public final long m6390e(long j10) {
        return this.f14272e ? C6543c.m8817g(j10, -1.0f) : j10;
    }

    /* JADX INFO: renamed from: f */
    public final Object m6391f(EnumC2970O0 enumC2970O0, InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) {
        Object objMo4863a = this.f14268a.mo4863a(enumC2970O0, new C4229l1(this, interfaceC21237p, null), abstractC18775c);
        return objMo4863a == EnumC18475a.COROUTINE_SUSPENDED ? objMo4863a : Unit.f64582a;
    }

    /* JADX INFO: renamed from: g */
    public final float m6392g(long j10) {
        return Float.intBitsToFloat((int) (this.f14271d == EnumC4150D0.Horizontal ? j10 >> 32 : j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: h */
    public final long m6393h(float f10) {
        if (f10 == 0.0f) {
            return 0L;
        }
        if (this.f14271d == EnumC4150D0.Horizontal) {
            return (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(f10)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    /* JADX INFO: renamed from: i */
    public final float m6394i(long j10) {
        int i10 = (int) (4294967295L & j10);
        int i11 = (int) (j10 >> 32);
        if (((float) Math.atan2(Math.abs(Float.intBitsToFloat(i10)), Math.abs(Float.intBitsToFloat(i11)))) >= 0.7853981633974483d) {
            if (this.f14271d == EnumC4150D0.Vertical) {
                return Float.intBitsToFloat(i10);
            }
            return 0.0f;
        }
        if (this.f14271d == EnumC4150D0.Horizontal) {
            return Float.intBitsToFloat(i11);
        }
        return 0.0f;
    }
}

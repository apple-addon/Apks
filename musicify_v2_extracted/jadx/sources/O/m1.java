package O;

import android.view.ViewTreeObserver;
import java.lang.reflect.Method;
import kotlin.Unit;
import p291o1.AbstractC5575m;
import p291o1.C5554b0;
import p291o1.C5571k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e1 f14090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public K.X0 f14091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC1749f0 f14092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public D0 f14093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p154h1.b f14095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1738a1 f14096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final F7.l f14097h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14098i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14099j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public O0 f14100k = R0.f13847b;
    public final j1 l = new j1(this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g1 f14101m = new g1(this, 0);

    public m1(e1 e1Var, K.X0 x10, InterfaceC1749f0 interfaceC1749f0, D0 d10, boolean z10, p154h1.b bVar, C1738a1 c1738a1, F7.l lVar) {
        this.f14090a = e1Var;
        this.f14091b = x10;
        this.f14092c = interfaceC1749f0;
        this.f14093d = d10;
        this.f14094e = z10;
        this.f14095f = bVar;
        this.f14096g = c1738a1;
        this.f14097h = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j10, p150gi.c cVar) throws Throwable {
        h1 h1Var;
        m1 m1Var;
        Throwable th2;
        kotlin.jvm.internal.E e10;
        if (cVar instanceof h1) {
            h1Var = (h1) cVar;
            int i10 = h1Var.f14015d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                h1Var.f14015d = i10 - Integer.MIN_VALUE;
            } else {
                h1Var = new h1(this, cVar);
            }
        } else {
            h1Var = new h1(this, cVar);
        }
        Object obj = h1Var.f14013b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = h1Var.f14015d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e10 = h1Var.f14012a;
            try {
                p020ai.r.b(obj);
                m1Var = this;
                m1Var.f14098i = false;
                return new O1.s(e10.f62968a);
            } catch (Throwable th3) {
                th2 = th3;
                m1Var = this;
                m1Var.f14098i = false;
                throw th2;
            }
        }
        p020ai.r.b(obj);
        kotlin.jvm.internal.E e11 = new kotlin.jvm.internal.E();
        e11.f62968a = j10;
        this.f14098i = true;
        try {
            K.O0 o10 = K.O0.Default;
            m1Var = this;
            try {
                i1 i1Var = new i1(m1Var, e11, j10, null);
                h1Var.f14012a = e11;
                h1Var.f14015d = 1;
                if (m1Var.f(o10, i1Var, h1Var) == aVar) {
                    return aVar;
                }
                e10 = e11;
                m1Var.f14098i = false;
                return new O1.s(e10.f62968a);
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                m1Var.f14098i = false;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            m1Var = this;
        }
    }

    public final Object b(long j10, boolean z10, p150gi.i iVar) {
        if (z10) {
            InterfaceC1749f0 interfaceC1749f0 = this.f14092c;
            Cc.a aVar = R0.f13846a;
            if (interfaceC1749f0 instanceof C) {
                return Unit.f62964a;
            }
        }
        long jA = O1.s.a(0.0f, 0.0f, this.f14093d == D0.Horizontal ? 1 : 2, j10);
        k1 k1Var = new k1(this, null);
        K.X0 x10 = this.f14091b;
        if (x10 != null && (this.f14090a.d() || this.f14090a.c())) {
            Object objJ = x10.j(jA, k1Var, iVar);
            return objJ == p129fi.a.COROUTINE_SUSPENDED ? objJ : Unit.f62964a;
        }
        k1 k1Var2 = new k1(k1Var.f14075d, iVar);
        k1Var2.f14074c = jA;
        Object objInvokeSuspend = k1Var2.invokeSuspend(Unit.f62964a);
        return objInvokeSuspend == p129fi.a.COROUTINE_SUSPENDED ? objInvokeSuspend : Unit.f62964a;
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
    public final long c(O0 o10, long j10, int i10) {
        int i11;
        p154h1.g gVar;
        p154h1.g gVar2;
        long j11;
        long jW0;
        p291o1.L0 l10;
        C5554b0 c5554b0;
        ?? cVar;
        ?? B10;
        int i12;
        p291o1.L0 l11;
        C5554b0 c5554b1;
        ?? B11;
        p154h1.g gVar3 = this.f14095f.f59007a;
        int i13 = 262144;
        int i14 = 1;
        if (gVar3 == null || !gVar3.f14366H) {
            i11 = 262144;
            gVar = null;
        } else {
            if (!gVar3.f14367a.f14366H) {
                p234l1.a.b("visitAncestors called on an unattached node");
            }
            O0.i.c cVar2 = gVar3.f14367a.f14371e;
            p291o1.E eG = C5571k.g(gVar3);
            loop0: while (true) {
                if (eG == null) {
                    i11 = i13;
                    l11 = null;
                    break;
                }
                if ((eG.f66494i0.f66680f.f14370d & i13) != 0) {
                    while (cVar2 != null) {
                        if ((cVar2.f14369c & i13) != 0) {
                            ?? r13 = cVar2;
                            ?? cVar3 = 0;
                            while (r13 != 0) {
                                if (r13 instanceof p291o1.L0) {
                                    l11 = (p291o1.L0) r13;
                                    i11 = i13;
                                    if (kotlin.jvm.internal.l.c(gVar3.x(), l11.x()) && p154h1.g.class == l11.getClass()) {
                                        break loop0;
                                    }
                                } else {
                                    i11 = i13;
                                    if ((r13.f14369c & i11) != 0 && (r13 instanceof AbstractC5575m)) {
                                        O0.i.c cVar4 = ((AbstractC5575m) r13).f66782M;
                                        int i15 = 0;
                                        B11 = r13;
                                        cVar3 = cVar3;
                                        while (cVar4 != null) {
                                            if ((cVar4.f14369c & i11) != 0) {
                                                i15++;
                                                cVar3 = cVar3;
                                                if (i15 == 1) {
                                                    B11 = cVar4;
                                                } else {
                                                    if (cVar3 == 0) {
                                                        cVar3 = new B0.c(0, new O0.i.c[16]);
                                                    }
                                                    if (B11 != 0) {
                                                        cVar3.e(B11);
                                                        B11 = 0;
                                                    }
                                                    cVar3.e(cVar4);
                                                }
                                            }
                                            cVar4 = cVar4.f14372f;
                                            B11 = B11;
                                            cVar3 = cVar3;
                                        }
                                        if (i15 == 1) {
                                        }
                                    }
                                    i13 = i11;
                                    r13 = B11;
                                    cVar3 = cVar3;
                                }
                                B11 = C5571k.b(cVar3);
                                i13 = i11;
                                r13 = B11;
                                cVar3 = cVar3;
                            }
                        }
                        cVar2 = cVar2.f14371e;
                        i13 = i13;
                    }
                }
                int i16 = i13;
                eG = eG.H();
                cVar2 = (eG == null || (c5554b1 = eG.f66494i0) == null) ? null : c5554b1.f66679e;
                i13 = i16;
            }
            gVar = (p154h1.g) l11;
        }
        long jV = gVar != null ? gVar.V(i10, j10) : 0L;
        long jE = U0.c.e(j10, jV);
        long jE2 = e(h(o10.c(g(e(this.f14093d == D0.Horizontal ? U0.c.a(jE, 0.0f, 1) : U0.c.a(jE, 0.0f, 2))))));
        C1738a1 c1738a1 = this.f14096g;
        if (c1738a1.f14366H) {
            ViewTreeObserver viewTreeObserver = ((androidx.compose.ui.platform.a) C5571k.h(c1738a1)).getViewTreeObserver();
            try {
                if (androidx.compose.ui.platform.a.f30000p1 == null) {
                    Method declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", new Class[0]);
                    declaredMethod.setAccessible(true);
                    androidx.compose.ui.platform.a.f30000p1 = declaredMethod;
                }
                Method method = androidx.compose.ui.platform.a.f30000p1;
                if (method != null) {
                    method.invoke(viewTreeObserver, new Object[0]);
                }
            } catch (Exception unused) {
            }
        }
        long jE3 = U0.c.e(jE, jE2);
        p154h1.g gVar4 = this.f14095f.f59007a;
        if (gVar4 == null || !gVar4.f14366H) {
            gVar2 = null;
        } else {
            if (!gVar4.f14367a.f14366H) {
                p234l1.a.b("visitAncestors called on an unattached node");
            }
            O0.i.c cVar5 = gVar4.f14367a.f14371e;
            p291o1.E eG2 = C5571k.g(gVar4);
            loop3: while (true) {
                if (eG2 == null) {
                    l10 = null;
                    break;
                }
                if ((eG2.f66494i0.f66680f.f14370d & i11) != 0) {
                    while (cVar5 != null) {
                        if ((cVar5.f14369c & i11) != 0) {
                            ?? r10 = cVar5;
                            ?? r11 = 0;
                            while (r10 != 0) {
                                if (r10 instanceof p291o1.L0) {
                                    p291o1.L0 l12 = (p291o1.L0) r10;
                                    if (kotlin.jvm.internal.l.c(gVar4.x(), l12.x()) && p154h1.g.class == l12.getClass()) {
                                        l10 = l12;
                                        break loop3;
                                    }
                                } else {
                                    if ((r10.f14369c & i11) != 0 && (r10 instanceof AbstractC5575m)) {
                                        O0.i.c cVar6 = ((AbstractC5575m) r10).f66782M;
                                        int i17 = 0;
                                        B10 = r10;
                                        cVar = r11;
                                        while (cVar6 != null) {
                                            B10 = B10;
                                            if ((cVar6.f14369c & i11) != 0) {
                                                i17++;
                                                if (i17 == i14) {
                                                    B10 = cVar6;
                                                } else {
                                                    cVar = cVar == 0 ? new B0.c(0, new O0.i.c[16]) : cVar;
                                                    if (B10 != 0) {
                                                        cVar.e(B10);
                                                        B10 = 0;
                                                    }
                                                    cVar.e(cVar6);
                                                }
                                            }
                                            cVar6 = cVar6.f14372f;
                                            i14 = 1;
                                            B10 = B10;
                                            cVar = cVar;
                                        }
                                        i12 = i14;
                                        cVar = cVar;
                                        if (i17 == i12) {
                                        }
                                        i14 = i12;
                                        r10 = B10;
                                        r11 = cVar;
                                    }
                                    B10 = C5571k.b(cVar);
                                    i14 = i12;
                                    r10 = B10;
                                    r11 = cVar;
                                }
                                i12 = i14;
                                cVar = r11;
                                B10 = C5571k.b(cVar);
                                i14 = i12;
                                r10 = B10;
                                r11 = cVar;
                            }
                        }
                        cVar5 = cVar5.f14371e;
                        i14 = i14;
                    }
                }
                int i18 = i14;
                eG2 = eG2.H();
                cVar5 = (eG2 == null || (c5554b0 = eG2.f66494i0) == null) ? null : c5554b0.f66679e;
                i14 = i18;
            }
            gVar2 = (p154h1.g) l10;
        }
        if (gVar2 != null) {
            jW0 = gVar2.w0(i10, jE2, jE3);
            j11 = jE2;
        } else {
            j11 = jE2;
            jW0 = 0;
        }
        return U0.c.f(U0.c.f(jV, j11), jW0);
    }

    public final float d(float f10) {
        return this.f14094e ? f10 * (-1) : f10;
    }

    public final long e(long j10) {
        return this.f14094e ? U0.c.g(j10, -1.0f) : j10;
    }

    public final Object f(K.O0 o10, p308oi.p pVar, p150gi.c cVar) {
        Object objA = this.f14090a.a(o10, new l1(this, pVar, null), cVar);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }

    public final float g(long j10) {
        return Float.intBitsToFloat((int) (this.f14093d == D0.Horizontal ? j10 >> 32 : j10 & 4294967295L));
    }

    public final long h(float f10) {
        if (f10 == 0.0f) {
            return 0L;
        }
        if (this.f14093d == D0.Horizontal) {
            return (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(f10)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    public final float i(long j10) {
        int i10 = (int) (4294967295L & j10);
        int i11 = (int) (j10 >> 32);
        if (((float) Math.atan2(Math.abs(Float.intBitsToFloat(i10)), Math.abs(Float.intBitsToFloat(i11)))) >= 0.7853981633974483d) {
            if (this.f14093d == D0.Vertical) {
                return Float.intBitsToFloat(i10);
            }
            return 0.0f;
        }
        if (this.f14093d == D0.Horizontal) {
            return Float.intBitsToFloat(i11);
        }
        return 0.0f;
    }
}

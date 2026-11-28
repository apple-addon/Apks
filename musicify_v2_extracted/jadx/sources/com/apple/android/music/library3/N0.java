package com.apple.android.music.library3;

import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p233l0.l1;
import p426uj.AbstractC6333z;
import p507z1.C7030s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N0 implements Mc.a, Re.Q {
    public static /* synthetic */ void d(int i10) {
        String str = i10 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 4 ? 3 : 2];
        switch (i10) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i10 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i10 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i10 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    public static final long e(long j10, U0.d dVar) {
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i10);
        float fIntBitsToFloat2 = dVar.f21745a;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            float fIntBitsToFloat3 = Float.intBitsToFloat(i10);
            fIntBitsToFloat2 = dVar.f21747c;
            if (fIntBitsToFloat3 <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i10);
            }
        }
        int i11 = (int) (j10 & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i11);
        float fIntBitsToFloat5 = dVar.f21746b;
        if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
            float fIntBitsToFloat6 = Float.intBitsToFloat(i11);
            fIntBitsToFloat5 = dVar.f21748d;
            if (fIntBitsToFloat6 <= fIntBitsToFloat5) {
                fIntBitsToFloat5 = Float.intBitsToFloat(i11);
            }
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L);
    }

    public static final long f(l1 l1Var, long j10) {
        U0.c cVar;
        p252m1.A aE = l1Var.e();
        if (aE != null) {
            p252m1.A aB = l1Var.b();
            if (aB != null) {
                cVar = new U0.c((aE.b() && aB.b()) ? aE.q(aB, j10) : j10);
            } else {
                cVar = null;
            }
            if (cVar != null) {
                return cVar.f21743a;
            }
        }
        return j10;
    }

    public static final int g(X.B b10) {
        return (int) (b10.a() == O.D0.Vertical ? b10.c() & 4294967295L : b10.c() >> 32);
    }

    public static final long h(p507z1.Q q2, int i10, boolean z10, boolean z11) {
        C7030s c7030s = q2.f86314b;
        int iD = c7030s.d(i10);
        if (iD >= c7030s.f86402f) {
            return 9205357640488583168L;
        }
        float fE = q2.e(i10, q2.a(((!z10 || z11) && (z10 || !z11)) ? Math.max(i10 + (-1), 0) : i10) == q2.i(i10));
        long j10 = q2.f86315c;
        return (((long) Float.floatToRawIntBits(p425ui.j.g(c7030s.b(iD), 0.0f, (int) (j10 & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(p425ui.j.g(fE, 0.0f, (int) (j10 >> 32)))) << 32);
    }

    public static p426uj.k0 i(List list, p426uj.g0 g0Var, InterfaceC1078k interfaceC1078k, ArrayList arrayList) {
        if (g0Var == null) {
            d(1);
            throw null;
        }
        if (interfaceC1078k == null) {
            d(2);
            throw null;
        }
        if (arrayList == null) {
            d(3);
            throw null;
        }
        p426uj.k0 k0VarJ = j(list, g0Var, interfaceC1078k, arrayList, null);
        if (k0VarJ != null) {
            return k0VarJ;
        }
        throw new AssertionError("Substitution failed");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00bd  */
    public static p426uj.k0 j(List list, p426uj.g0 g0Var, InterfaceC1078k interfaceC1078k, ArrayList arrayList, boolean[] zArr) {
        p426uj.k0 k0Var;
        if (g0Var == null) {
            d(6);
            throw null;
        }
        if (interfaceC1078k == null) {
            d(7);
            throw null;
        }
        if (arrayList == null) {
            d(8);
            throw null;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Ei.g0 g0Var2 = (Ei.g0) it.next();
            Hi.c0 c0VarP0 = Hi.c0.P0(interfaceC1078k, g0Var2.getAnnotations(), g0Var2.x(), g0Var2.B(), g0Var2.getName(), i10, g0Var2.M());
            map.put(g0Var2.i(), new p426uj.f0(c0VarP0.m()));
            map2.put(g0Var2, c0VarP0);
            arrayList.add(c0VarP0);
            i10++;
        }
        uj.a0.a aVar = p426uj.a0.f77035b;
        p426uj.Z z10 = new p426uj.Z(map);
        p426uj.k0 k0VarF = p426uj.k0.f(g0Var, z10);
        p426uj.k0 k0VarF2 = p426uj.k0.f(new p426uj.h0(g0Var), z10);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Ei.g0 g0Var3 = (Ei.g0) it2.next();
            Hi.c0 c0Var = (Hi.c0) map2.get(g0Var3);
            for (AbstractC6333z abstractC6333z : g0Var3.getUpperBounds()) {
                InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
                if (interfaceC1075hD instanceof Ei.g0) {
                    Ei.g0 typeParameter = (Ei.g0) interfaceC1075hD;
                    kotlin.jvm.internal.l.g(typeParameter, "typeParameter");
                    if (D1.c.q(typeParameter, null, 6)) {
                        k0Var = k0VarF;
                    } else {
                        k0Var = k0VarF2;
                    }
                } else {
                    k0Var = k0VarF2;
                }
                AbstractC6333z abstractC6333zJ = k0Var.j(abstractC6333z, p426uj.p0.OUT_VARIANCE);
                if (abstractC6333zJ == null) {
                    return null;
                }
                if (abstractC6333zJ != abstractC6333z && zArr != null) {
                    zArr[0] = true;
                }
                if (c0Var.f6482x) {
                    throw new IllegalStateException("Type parameter descriptor is already initialized: " + c0Var.R0());
                }
                if (!p133g1.c.l(abstractC6333zJ)) {
                    c0Var.l.add(abstractC6333zJ);
                }
            }
            if (c0Var.f6482x) {
                throw new IllegalStateException("Type parameter descriptor is already initialized: " + c0Var.R0());
            }
            c0Var.f6482x = true;
        }
        return k0VarF;
    }

    @Override // Re.Q
    public Object a() {
        return Long.valueOf(((L4) I4.f53457b.get()).C());
    }

    @Override // Mc.a
    public File b(Ic.f fVar) {
        return null;
    }

    @Override // Mc.a
    public void c(Ic.f fVar, Kc.g gVar) {
    }
}

package T0;

import p291o1.AbstractC5575m;
import p291o1.C5554b0;
import p291o1.C5571k;
import p291o1.C5574l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20696a;

        static {
            int[] iArr = new int[H.values().length];
            try {
                iArr[H.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[H.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[H.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[H.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20696a = iArr;
        }
    }

    public static final boolean a(J j10, boolean z10) {
        int i10 = a.f20696a[j10.H().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return z10;
            }
            if (i10 == 3) {
                J jC = L.c(j10);
                if (!(jC != null ? a(jC, z10) : true)) {
                    return false;
                }
                j10.s2(H.ActiveParent, H.Inactive);
                return true;
            }
            if (i10 != 4) {
                throw new p020ai.n();
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.jvm.internal.n, oi.l] */
    public static final EnumC2335c b(J j10, int i10) {
        int i11 = a.f20696a[j10.H().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                return EnumC2335c.Cancelled;
            }
            if (i11 == 3) {
                J jC = L.c(j10);
                if (jC == null) {
                    throw new IllegalArgumentException("ActiveParent with no focused child");
                }
                EnumC2335c enumC2335cB = b(jC, i10);
                EnumC2335c enumC2335c = EnumC2335c.None;
                if (enumC2335cB == enumC2335c) {
                    enumC2335cB = null;
                }
                if (enumC2335cB != null) {
                    return enumC2335cB;
                }
                if (j10.f20687Q) {
                    return enumC2335c;
                }
                j10.f20687Q = true;
                try {
                    y yVarT2 = j10.t2();
                    C2334b c2334b = new C2334b(i10);
                    r focusOwner = C5571k.h(j10).getFocusOwner();
                    J jF = focusOwner.f();
                    yVarT2.f20756k.invoke(c2334b);
                    J jF2 = focusOwner.f();
                    if (c2334b.f20713b) {
                        A a10 = A.f20678b;
                        return EnumC2335c.Cancelled;
                    }
                    if (jF == jF2 || jF2 == null) {
                        return enumC2335c;
                    }
                    return A.f20680d == A.f20679c ? EnumC2335c.Cancelled : EnumC2335c.Redirected;
                } finally {
                    j10.f20687Q = false;
                }
            }
            if (i11 != 4) {
                throw new p020ai.n();
            }
        }
        return EnumC2335c.None;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.internal.n, oi.l] */
    public static final EnumC2335c c(J j10, int i10) {
        if (!j10.f20688T) {
            j10.f20688T = true;
            try {
                y yVarT2 = j10.t2();
                C2334b c2334b = new C2334b(i10);
                r focusOwner = C5571k.h(j10).getFocusOwner();
                J jF = focusOwner.f();
                yVarT2.f20755j.invoke(c2334b);
                J jF2 = focusOwner.f();
                if (c2334b.f20713b) {
                    A a10 = A.f20678b;
                    return EnumC2335c.Cancelled;
                }
                if (jF != jF2 && jF2 != null) {
                    return A.f20680d == A.f20679c ? EnumC2335c.Cancelled : EnumC2335c.Redirected;
                }
            } finally {
                j10.f20688T = false;
            }
        }
        return EnumC2335c.None;
    }

    public static final EnumC2335c d(J j10, int i10) {
        O0.i.c cVarB;
        C5554b0 c5554b0;
        int i11 = a.f20696a[j10.H().ordinal()];
        if (i11 == 1 || i11 == 2) {
            return EnumC2335c.None;
        }
        if (i11 == 3) {
            J jC = L.c(j10);
            if (jC != null) {
                return b(jC, i10);
            }
            throw new IllegalArgumentException("ActiveParent with no focused child");
        }
        if (i11 != 4) {
            throw new p020ai.n();
        }
        if (!j10.f14367a.f14366H) {
            p234l1.a.b("visitAncestors called on an unattached node");
        }
        O0.i.c cVar = j10.f14367a.f14371e;
        p291o1.E eG = C5571k.g(j10);
        loop0: while (true) {
            if (eG == null) {
                cVarB = null;
                break;
            }
            if ((eG.f66494i0.f66680f.f14370d & 1024) != 0) {
                while (cVar != null) {
                    if ((cVar.f14369c & 1024) != 0) {
                        cVarB = cVar;
                        B0.c cVar2 = null;
                        while (cVarB != null) {
                            if (cVarB instanceof J) {
                                break loop0;
                            }
                            if ((cVarB.f14369c & 1024) != 0 && (cVarB instanceof AbstractC5575m)) {
                                int i12 = 0;
                                for (O0.i.c cVar3 = ((AbstractC5575m) cVarB).f66782M; cVar3 != null; cVar3 = cVar3.f14372f) {
                                    if ((cVar3.f14369c & 1024) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            cVarB = cVar3;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new B0.c(0, new O0.i.c[16]);
                                            }
                                            if (cVarB != null) {
                                                cVar2.e(cVarB);
                                                cVarB = null;
                                            }
                                            cVar2.e(cVar3);
                                        }
                                    }
                                }
                                if (i12 == 1) {
                                }
                            }
                            cVarB = C5571k.b(cVar2);
                        }
                    }
                    cVar = cVar.f14371e;
                }
            }
            eG = eG.H();
            cVar = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
        }
        J j11 = (J) cVarB;
        if (j11 == null) {
            return EnumC2335c.None;
        }
        int i13 = a.f20696a[j11.H().ordinal()];
        if (i13 == 1) {
            return c(j11, i10);
        }
        if (i13 == 2) {
            return EnumC2335c.Cancelled;
        }
        if (i13 == 3) {
            return d(j11, i10);
        }
        if (i13 != 4) {
            throw new p020ai.n();
        }
        EnumC2335c enumC2335cD = d(j11, i10);
        EnumC2335c enumC2335c = enumC2335cD != EnumC2335c.None ? enumC2335cD : null;
        return enumC2335c == null ? c(j11, i10) : enumC2335c;
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0219  */
    /* JADX WARN: Code duplicated, block: B:152:0x0220 A[ADDED_TO_REGION, LOOP:9: B:152:0x0220->B:159:0x0234, LOOP_START, PHI: r12
      0x0220: PHI (r12v3 int) = (r12v2 int), (r12v4 int) binds: [B:151:0x021e, B:159:0x0234] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:153:0x0222  */
    /* JADX WARN: Code duplicated, block: B:156:0x022d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x022f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0232  */
    /* JADX WARN: Code duplicated, block: B:160:0x023c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0243  */
    /* JADX WARN: Code duplicated, block: B:166:0x024f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:209:0x024e A[SYNTHETIC] */
    public static final boolean e(J j10) {
        B0.c cVar;
        int i10;
        J j11;
        H h3;
        C5554b0 c5554b0;
        r rVar;
        char c10;
        C5554b0 c5554b1;
        r focusOwner = C5571k.h(j10).getFocusOwner();
        J jF = focusOwner.f();
        H H9 = j10.H();
        if (jF == j10) {
            j10.s2(H9, H9);
            return true;
        }
        if ((jF != null && !jF.f20685L) || j10.f20685L || C5571k.h(j10).getFocusOwner().n()) {
            char c11 = 16;
            if (jF != null) {
                cVar = new B0.c(0, new J[16]);
                if (!jF.f14367a.f14366H) {
                    p234l1.a.b("visitAncestors called on an unattached node");
                }
                O0.i.c cVar2 = jF.f14367a.f14371e;
                p291o1.E eG = C5571k.g(jF);
                while (eG != null) {
                    if ((eG.f66494i0.f66680f.f14370d & 1024) != 0) {
                        while (cVar2 != null) {
                            if ((cVar2.f14369c & 1024) != 0) {
                                O0.i.c cVarB = cVar2;
                                B0.c cVar3 = null;
                                while (cVarB != null) {
                                    if (cVarB instanceof J) {
                                        cVar.e((J) cVarB);
                                    } else if ((cVarB.f14369c & 1024) != 0 && (cVarB instanceof AbstractC5575m)) {
                                        int i11 = 0;
                                        for (O0.i.c cVar4 = ((AbstractC5575m) cVarB).f66782M; cVar4 != null; cVar4 = cVar4.f14372f) {
                                            if ((cVar4.f14369c & 1024) != 0) {
                                                i11++;
                                                if (i11 == 1) {
                                                    cVarB = cVar4;
                                                } else {
                                                    if (cVar3 == null) {
                                                        cVar3 = new B0.c(0, new O0.i.c[16]);
                                                    }
                                                    if (cVarB != null) {
                                                        cVar3.e(cVarB);
                                                        cVarB = null;
                                                    }
                                                    cVar3.e(cVar4);
                                                }
                                            }
                                        }
                                        if (i11 == 1) {
                                        }
                                    }
                                    cVarB = C5571k.b(cVar3);
                                }
                            }
                            cVar2 = cVar2.f14371e;
                        }
                    }
                    eG = eG.H();
                    cVar2 = (eG == null || (c5554b1 = eG.f66494i0) == null) ? null : c5554b1.f66679e;
                }
            } else {
                cVar = null;
            }
            Object[] objArr = new J[16];
            if (!j10.f14367a.f14366H) {
                p234l1.a.b("visitAncestors called on an unattached node");
            }
            O0.i.c cVar5 = j10.f14367a.f14371e;
            p291o1.E eG2 = C5571k.g(j10);
            boolean z10 = true;
            int i12 = 0;
            while (eG2 != null) {
                if ((eG2.f66494i0.f66680f.f14370d & 1024) != 0) {
                    while (cVar5 != null) {
                        if ((cVar5.f14369c & 1024) != 0) {
                            O0.i.c cVarB2 = cVar5;
                            B0.c cVar6 = null;
                            while (cVarB2 != null) {
                                if (cVarB2 instanceof J) {
                                    J j12 = (J) cVarB2;
                                    Boolean boolValueOf = cVar != null ? Boolean.valueOf(cVar.s(j12)) : null;
                                    if (boolValueOf == null || !boolValueOf.booleanValue()) {
                                        int i13 = i12 + 1;
                                        if (objArr.length < i13) {
                                            int length = objArr.length;
                                            Object[] objArr2 = new Object[Math.max(i13, length * 2)];
                                            System.arraycopy(objArr, 0, objArr2, 0, length);
                                            objArr = objArr2;
                                        }
                                        objArr[i12] = j12;
                                        i12 = i13;
                                    }
                                    if (j12 == jF) {
                                        z10 = false;
                                    }
                                } else if ((cVarB2.f14369c & 1024) != 0 && (cVarB2 instanceof AbstractC5575m)) {
                                    O0.i.c cVar7 = ((AbstractC5575m) cVarB2).f66782M;
                                    int i14 = 0;
                                    while (cVar7 != null) {
                                        if ((cVar7.f14369c & 1024) != 0) {
                                            i14++;
                                            if (i14 == 1) {
                                                cVarB2 = cVar7;
                                            } else {
                                                if (cVar6 == null) {
                                                    cVar6 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (cVarB2 != null) {
                                                    cVar6.e(cVarB2);
                                                    cVarB2 = null;
                                                }
                                                cVar6.e(cVar7);
                                            }
                                            cVar7 = cVar7.f14372f;
                                            focusOwner = focusOwner;
                                        }
                                        cVar7 = cVar7.f14372f;
                                        focusOwner = focusOwner;
                                    }
                                    rVar = focusOwner;
                                    c10 = 16;
                                    if (i14 == 1) {
                                        c11 = 16;
                                        focusOwner = rVar;
                                    } else {
                                        cVarB2 = C5571k.b(cVar6);
                                        c11 = c10;
                                        focusOwner = rVar;
                                    }
                                }
                                rVar = focusOwner;
                                c10 = 16;
                                cVarB2 = C5571k.b(cVar6);
                                c11 = c10;
                                focusOwner = rVar;
                            }
                        }
                        cVar5 = cVar5.f14371e;
                        c11 = c11;
                        focusOwner = focusOwner;
                    }
                }
                r rVar2 = focusOwner;
                char c12 = c11;
                eG2 = eG2.H();
                cVar5 = (eG2 == null || (c5554b0 = eG2.f66494i0) == null) ? null : c5554b0.f66679e;
                c11 = c12;
                focusOwner = rVar2;
            }
            r rVar3 = focusOwner;
            if (!z10 || jF == null || a(jF, false)) {
                C5574l0.a(j10, new K2.O(j10, 1));
                int i15 = a.f20696a[j10.H().ordinal()];
                if (i15 != 1 && i15 != 2) {
                    if (i15 != 3 && i15 != 4) {
                        throw new p020ai.n();
                    }
                    C5571k.h(j10).getFocusOwner().s(j10);
                }
                if (z10 && jF != null) {
                    jF.s2(H.Active, H.Inactive);
                }
                if (cVar != null) {
                    int i16 = cVar.f757c - 1;
                    Object[] objArr3 = cVar.f755a;
                    if (i16 < objArr3.length) {
                        while (i16 >= 0) {
                            J j13 = (J) objArr3[i16];
                            if (rVar3.f() == j10) {
                                j13.s2(H.ActiveParent, H.Inactive);
                                i16--;
                            }
                        }
                        i10 = i12 - 1;
                        if (i10 < objArr.length) {
                            while (i10 >= 0) {
                                j11 = (J) objArr[i10];
                                if (rVar3.f() == j10) {
                                    if (j11 == jF) {
                                        h3 = H.Active;
                                    } else {
                                        h3 = H.Inactive;
                                    }
                                    j11.s2(h3, H.ActiveParent);
                                    i10--;
                                }
                            }
                            if (rVar3.f() == j10) {
                                j10.s2(H9, H.Active);
                                if (rVar3.f() != j10) {
                                    return true;
                                }
                            }
                        } else if (rVar3.f() == j10) {
                            j10.s2(H9, H.Active);
                            if (rVar3.f() != j10) {
                                return true;
                            }
                        }
                    } else {
                        i10 = i12 - 1;
                        if (i10 < objArr.length) {
                            while (i10 >= 0) {
                                j11 = (J) objArr[i10];
                                if (rVar3.f() == j10) {
                                    if (j11 == jF) {
                                        h3 = H.Active;
                                    } else {
                                        h3 = H.Inactive;
                                    }
                                    j11.s2(h3, H.ActiveParent);
                                    i10--;
                                }
                            }
                            if (rVar3.f() == j10) {
                                j10.s2(H9, H.Active);
                                if (rVar3.f() != j10) {
                                    return true;
                                }
                            }
                        } else if (rVar3.f() == j10) {
                            j10.s2(H9, H.Active);
                            if (rVar3.f() != j10) {
                                return true;
                            }
                        }
                    }
                } else {
                    i10 = i12 - 1;
                    if (i10 < objArr.length) {
                        while (i10 >= 0) {
                            j11 = (J) objArr[i10];
                            if (rVar3.f() == j10) {
                                if (j11 == jF) {
                                    h3 = H.Active;
                                } else {
                                    h3 = H.Inactive;
                                }
                                j11.s2(h3, H.ActiveParent);
                                i10--;
                            }
                        }
                        if (rVar3.f() == j10) {
                            j10.s2(H9, H.Active);
                            if (rVar3.f() != j10) {
                                return true;
                            }
                        }
                    } else if (rVar3.f() == j10) {
                        j10.s2(H9, H.Active);
                        if (rVar3.f() != j10) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}

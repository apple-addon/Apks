package T0;

import p242la.C5335f0;
import p291o1.AbstractC5575m;
import p291o1.C5554b0;
import p291o1.C5571k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20700a;

        static {
            int[] iArr = new int[H.values().length];
            try {
                iArr[H.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[H.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[H.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[H.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20700a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x008d A[RETURN] */
    public static final boolean a(J j10, C2350s.b bVar) {
        H H9 = j10.H();
        int[] iArr = a.f20700a;
        int i10 = iArr[H9.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                return d(j10, bVar);
            }
            if (i10 != 4) {
                throw new p020ai.n();
            }
            if (!d(j10, bVar)) {
                if (!(j10.t2().f20746a ? ((Boolean) bVar.invoke(j10)).booleanValue() : false)) {
                    return false;
                }
            }
            return true;
        }
        J jC = L.c(j10);
        if (jC == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i11 = iArr[jC.H().ordinal()];
        if (i11 != 1) {
            if (i11 == 2 || i11 == 3) {
                return c(j10, jC, 2, bVar);
            }
            if (i11 != 4) {
                throw new p020ai.n();
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (a(jC, bVar) || c(j10, jC, 2, bVar) || (jC.t2().f20746a && ((Boolean) bVar.invoke(jC)).booleanValue())) {
            return true;
        }
        return false;
    }

    public static final boolean b(J j10, C2350s.b bVar) {
        int i10 = a.f20700a[j10.H().ordinal()];
        if (i10 == 1) {
            J jC = L.c(j10);
            if (jC != null) {
                return b(jC, bVar) || c(j10, jC, 1, bVar);
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (i10 == 2 || i10 == 3) {
            return e(j10, bVar);
        }
        if (i10 == 4) {
            return j10.t2().f20746a ? ((Boolean) bVar.invoke(j10)).booleanValue() : e(j10, bVar);
        }
        throw new p020ai.n();
    }

    public static final boolean c(J j10, J j11, int i10, C2350s.b bVar) {
        if (f(j10, j11, i10, bVar)) {
            return true;
        }
        Boolean bool = (Boolean) C2333a.a(j10, i10, new O(C5571k.h(j10).getFocusOwner().f(), j10, j11, i10, bVar));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean d(J j10, C2350s.b bVar) {
        Object[] objArr = new J[16];
        if (!j10.f14367a.f14366H) {
            p234l1.a.b("visitChildren called on an unattached node");
        }
        B0.c cVar = new B0.c(0, new O0.i.c[16]);
        O0.i.c cVar2 = j10.f14367a;
        O0.i.c cVar3 = cVar2.f14372f;
        if (cVar3 == null) {
            C5571k.a(cVar, cVar2);
        } else {
            cVar.e(cVar3);
        }
        int i10 = 0;
        while (true) {
            int i11 = cVar.f757c;
            if (i11 == 0) {
                break;
            }
            O0.i.c cVarB = (O0.i.c) cVar.t(i11 - 1);
            if ((cVarB.f14370d & 1024) == 0) {
                C5571k.a(cVar, cVarB);
            } else {
                while (cVarB != null) {
                    if ((cVarB.f14369c & 1024) != 0) {
                        B0.c cVar4 = null;
                        while (cVarB != null) {
                            if (cVarB instanceof J) {
                                J j11 = (J) cVarB;
                                int i12 = i10 + 1;
                                if (objArr.length < i12) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i12, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i10] = j11;
                                i10 = i12;
                            } else if ((cVarB.f14369c & 1024) != 0 && (cVarB instanceof AbstractC5575m)) {
                                int i13 = 0;
                                for (O0.i.c cVar5 = ((AbstractC5575m) cVarB).f66782M; cVar5 != null; cVar5 = cVar5.f14372f) {
                                    if ((cVar5.f14369c & 1024) != 0) {
                                        i13++;
                                        if (i13 == 1) {
                                            cVarB = cVar5;
                                        } else {
                                            if (cVar4 == null) {
                                                cVar4 = new B0.c(0, new O0.i.c[16]);
                                            }
                                            if (cVarB != null) {
                                                cVar4.e(cVarB);
                                                cVarB = null;
                                            }
                                            cVar4.e(cVar5);
                                        }
                                    }
                                }
                                if (i13 == 1) {
                                }
                            }
                            cVarB = C5571k.b(cVar4);
                        }
                        break;
                    }
                    cVarB = cVarB.f14372f;
                }
            }
        }
        C5335f0.I(objArr, M.f20699a, 0, i10);
        int i14 = i10 - 1;
        if (i14 < objArr.length) {
            while (i14 >= 0) {
                J j12 = (J) objArr[i14];
                if (L.d(j12) && a(j12, bVar)) {
                    return true;
                }
                i14--;
            }
        }
        return false;
    }

    public static final boolean e(J j10, C2350s.b bVar) {
        Object[] objArr = new J[16];
        if (!j10.f14367a.f14366H) {
            p234l1.a.b("visitChildren called on an unattached node");
        }
        B0.c cVar = new B0.c(0, new O0.i.c[16]);
        O0.i.c cVar2 = j10.f14367a;
        O0.i.c cVar3 = cVar2.f14372f;
        if (cVar3 == null) {
            C5571k.a(cVar, cVar2);
        } else {
            cVar.e(cVar3);
        }
        int i10 = 0;
        while (true) {
            int i11 = cVar.f757c;
            if (i11 == 0) {
                break;
            }
            O0.i.c cVarB = (O0.i.c) cVar.t(i11 - 1);
            if ((cVarB.f14370d & 1024) == 0) {
                C5571k.a(cVar, cVarB);
            } else {
                while (cVarB != null) {
                    if ((cVarB.f14369c & 1024) != 0) {
                        B0.c cVar4 = null;
                        while (cVarB != null) {
                            if (cVarB instanceof J) {
                                J j11 = (J) cVarB;
                                int i12 = i10 + 1;
                                if (objArr.length < i12) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i12, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i10] = j11;
                                i10 = i12;
                            } else if ((cVarB.f14369c & 1024) != 0 && (cVarB instanceof AbstractC5575m)) {
                                int i13 = 0;
                                for (O0.i.c cVar5 = ((AbstractC5575m) cVarB).f66782M; cVar5 != null; cVar5 = cVar5.f14372f) {
                                    if ((cVar5.f14369c & 1024) != 0) {
                                        i13++;
                                        if (i13 == 1) {
                                            cVarB = cVar5;
                                        } else {
                                            if (cVar4 == null) {
                                                cVar4 = new B0.c(0, new O0.i.c[16]);
                                            }
                                            if (cVarB != null) {
                                                cVar4.e(cVarB);
                                                cVarB = null;
                                            }
                                            cVar4.e(cVar5);
                                        }
                                    }
                                }
                                if (i13 == 1) {
                                }
                            }
                            cVarB = C5571k.b(cVar4);
                        }
                        break;
                    }
                    cVarB = cVarB.f14372f;
                }
            }
        }
        C5335f0.I(objArr, M.f20699a, 0, i10);
        for (int i14 = 0; i14 < i10; i14++) {
            J j12 = (J) objArr[i14];
            if (L.d(j12) && b(j12, bVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014a  */
    /* JADX WARN: Code duplicated, block: B:129:0x019a  */
    /* JADX WARN: Code duplicated, block: B:158:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x011f  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0138 A[ADDED_TO_REGION, LOOP:6: B:92:0x0138->B:120:0x0185, LOOP_START, PHI: r13
      0x0138: PHI (r13v14 O0.i$c) = (r13v9 O0.i$c), (r13v15 O0.i$c) binds: [B:91:0x0136, B:120:0x0185] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x013a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0140  */
    /* JADX WARN: Code duplicated, block: B:97:0x0144  */
    public static final boolean f(J j10, J j11, int i10, C2350s.b bVar) {
        O0.i.c cVar;
        O0.i.c cVar2;
        p291o1.E eG;
        C5554b0 c5554b0;
        O0.i.c cVarB;
        B0.c cVar3;
        if (j10.H() != H.ActiveParent) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        Object[] objArr = new J[16];
        if (!j10.f14367a.f14366H) {
            p234l1.a.b("visitChildren called on an unattached node");
        }
        B0.c cVar4 = new B0.c(0, new O0.i.c[16]);
        O0.i.c cVar5 = j10.f14367a;
        O0.i.c cVar6 = cVar5.f14372f;
        if (cVar6 == null) {
            C5571k.a(cVar4, cVar5);
        } else {
            cVar4.e(cVar6);
        }
        int i11 = 0;
        while (true) {
            int i12 = cVar4.f757c;
            cVar = null;
            if (i12 == 0) {
                break;
            }
            O0.i.c cVarB2 = (O0.i.c) cVar4.t(i12 - 1);
            if ((cVarB2.f14370d & 1024) == 0) {
                C5571k.a(cVar4, cVarB2);
            } else {
                while (cVarB2 != null) {
                    if ((cVarB2.f14369c & 1024) != 0) {
                        B0.c cVar7 = null;
                        while (cVarB2 != null) {
                            if (cVarB2 instanceof J) {
                                J j12 = (J) cVarB2;
                                int i13 = i11 + 1;
                                if (objArr.length < i13) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i13, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i11] = j12;
                                i11 = i13;
                            } else if ((cVarB2.f14369c & 1024) != 0 && (cVarB2 instanceof AbstractC5575m)) {
                                int i14 = 0;
                                for (O0.i.c cVar8 = ((AbstractC5575m) cVarB2).f66782M; cVar8 != null; cVar8 = cVar8.f14372f) {
                                    if ((cVar8.f14369c & 1024) != 0) {
                                        i14++;
                                        if (i14 == 1) {
                                            cVarB2 = cVar8;
                                        } else {
                                            if (cVar7 == null) {
                                                cVar7 = new B0.c(0, new O0.i.c[16]);
                                            }
                                            if (cVarB2 != null) {
                                                cVar7.e(cVarB2);
                                                cVarB2 = null;
                                            }
                                            cVar7.e(cVar8);
                                        }
                                    }
                                }
                                if (i14 == 1) {
                                }
                            }
                            cVarB2 = C5571k.b(cVar7);
                        }
                        break;
                    }
                    cVarB2 = cVarB2.f14372f;
                }
            }
        }
        C5335f0.I(objArr, M.f20699a, 0, i11);
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            p425ui.f fVarN = p425ui.j.n(0, i11);
            int i15 = fVarN.f76976a;
            int i16 = fVarN.f76977b;
            if (i15 <= i16) {
                boolean z10 = false;
                while (true) {
                    if (z10) {
                        J j13 = (J) objArr[i16];
                        if (L.d(j13) && a(j13, bVar)) {
                            return true;
                        }
                    }
                    if (kotlin.jvm.internal.l.c(objArr[i16], j11)) {
                        z10 = true;
                    }
                    if (i16 == i15) {
                        break;
                    }
                    i16--;
                }
            }
            if (i10 != 1) {
                if (!j10.f14367a.f14366H) {
                    p234l1.a.b("visitAncestors called on an unattached node");
                }
                cVar2 = j10.f14367a.f14371e;
                eG = C5571k.g(j10);
                loop5: while (eG != null) {
                    if ((eG.f66494i0.f66680f.f14370d & 1024) != 0) {
                        while (cVar2 != null) {
                            if ((cVar2.f14369c & 1024) != 0) {
                                cVarB = cVar2;
                                cVar3 = null;
                                while (cVarB != null) {
                                    if (cVarB instanceof J) {
                                        cVar = cVarB;
                                        break loop5;
                                    }
                                    if ((cVarB.f14369c & 1024) == 0) {
                                    }
                                    cVarB = C5571k.b(cVar3);
                                }
                            }
                            cVar2 = cVar2.f14371e;
                        }
                    }
                    eG = eG.H();
                    if (eG != null) {
                    }
                }
                if (cVar != null) {
                    return ((Boolean) bVar.invoke(j10)).booleanValue();
                }
            }
            return false;
        }
        p425ui.f fVarN2 = p425ui.j.n(0, i11);
        int i17 = fVarN2.f76976a;
        int i18 = fVarN2.f76977b;
        if (i17 <= i18) {
            boolean z11 = false;
            while (true) {
                if (z11) {
                    J j14 = (J) objArr[i17];
                    if (L.d(j14) && b(j14, bVar)) {
                        return true;
                    }
                }
                if (kotlin.jvm.internal.l.c(objArr[i17], j11)) {
                    z11 = true;
                }
                if (i17 == i18) {
                    break;
                }
                i17++;
            }
        }
        if (i10 != 1 && j10.t2().f20746a) {
            if (!j10.f14367a.f14366H) {
                p234l1.a.b("visitAncestors called on an unattached node");
            }
            cVar2 = j10.f14367a.f14371e;
            eG = C5571k.g(j10);
            loop5: while (eG != null) {
                if ((eG.f66494i0.f66680f.f14370d & 1024) != 0) {
                    while (cVar2 != null) {
                        if ((cVar2.f14369c & 1024) != 0) {
                            cVarB = cVar2;
                            cVar3 = null;
                            while (cVarB != null) {
                                if (cVarB instanceof J) {
                                    cVar = cVarB;
                                    break loop5;
                                }
                                if ((cVarB.f14369c & 1024) == 0 && (cVarB instanceof AbstractC5575m)) {
                                    int i19 = 0;
                                    for (O0.i.c cVar9 = ((AbstractC5575m) cVarB).f66782M; cVar9 != null; cVar9 = cVar9.f14372f) {
                                        if ((cVar9.f14369c & 1024) != 0) {
                                            i19++;
                                            if (i19 == 1) {
                                                cVarB = cVar9;
                                            } else {
                                                if (cVar3 == null) {
                                                    cVar3 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (cVarB != null) {
                                                    cVar3.e(cVarB);
                                                    cVarB = null;
                                                }
                                                cVar3.e(cVar9);
                                            }
                                        }
                                    }
                                    if (i19 == 1) {
                                    }
                                }
                                cVarB = C5571k.b(cVar3);
                            }
                        }
                        cVar2 = cVar2.f14371e;
                    }
                }
                eG = eG.H();
                cVar2 = (eG != null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
            }
            if (cVar != null) {
                return ((Boolean) bVar.invoke(j10)).booleanValue();
            }
        }
        return false;
    }
}

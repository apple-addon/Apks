package p398T0;

import ai.C8537n;
import p022B0.C0212c;
import p215K2.C3098O;
import p294O0.InterfaceC4280i;
import p741l1.C20115a;
import p786o1.AbstractC21012m;
import p786o1.C20956E;
import p786o1.C20991b0;
import p786o1.C21008k;
import p786o1.C21011l0;

/* JADX INFO: renamed from: T0.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6229K {

    /* JADX INFO: renamed from: T0.K$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20958a;

        static {
            int[] iArr = new int[EnumC6226H.values().length];
            try {
                iArr[EnumC6226H.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6226H.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6226H.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6226H.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20958a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m8517a(C6228J c6228j, boolean z10) {
        int i10 = a.f20958a[c6228j.mo8507H().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return z10;
            }
            if (i10 == 3) {
                C6228J c6228jM8524c = C6230L.m8524c(c6228j);
                if (!(c6228jM8524c != null ? m8517a(c6228jM8524c, z10) : true)) {
                    return false;
                }
                c6228j.m8511s2(EnumC6226H.ActiveParent, EnumC6226H.Inactive);
                return true;
            }
            if (i10 != 4) {
                throw new C8537n();
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.jvm.internal.n, oi.l] */
    /* JADX INFO: renamed from: b */
    public static final EnumC6239c m8518b(C6228J c6228j, int i10) {
        int i11 = a.f20958a[c6228j.mo8507H().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                return EnumC6239c.Cancelled;
            }
            if (i11 == 3) {
                C6228J c6228jM8524c = C6230L.m8524c(c6228j);
                if (c6228jM8524c == null) {
                    throw new IllegalArgumentException("ActiveParent with no focused child");
                }
                EnumC6239c enumC6239cM8518b = m8518b(c6228jM8524c, i10);
                EnumC6239c enumC6239c = EnumC6239c.None;
                if (enumC6239cM8518b == enumC6239c) {
                    enumC6239cM8518b = null;
                }
                if (enumC6239cM8518b != null) {
                    return enumC6239cM8518b;
                }
                if (c6228j.f20949Q) {
                    return enumC6239c;
                }
                c6228j.f20949Q = true;
                try {
                    C6261y c6261yM8512t2 = c6228j.m8512t2();
                    C6238b c6238b = new C6238b(i10);
                    InterfaceC6254r focusOwner = C21008k.m27771h(c6228j).getFocusOwner();
                    C6228J c6228jMo8562f = focusOwner.mo8562f();
                    c6261yM8512t2.f21018k.invoke(c6238b);
                    C6228J c6228jMo8562f2 = focusOwner.mo8562f();
                    if (c6238b.f20975b) {
                        C6219A c6219a = C6219A.f20940b;
                        return EnumC6239c.Cancelled;
                    }
                    if (c6228jMo8562f == c6228jMo8562f2 || c6228jMo8562f2 == null) {
                        return enumC6239c;
                    }
                    return C6219A.f20942d == C6219A.f20941c ? EnumC6239c.Cancelled : EnumC6239c.Redirected;
                } finally {
                    c6228j.f20949Q = false;
                }
            }
            if (i11 != 4) {
                throw new C8537n();
            }
        }
        return EnumC6239c.None;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.internal.n, oi.l] */
    /* JADX INFO: renamed from: c */
    public static final EnumC6239c m8519c(C6228J c6228j, int i10) {
        if (!c6228j.f20950T) {
            c6228j.f20950T = true;
            try {
                C6261y c6261yM8512t2 = c6228j.m8512t2();
                C6238b c6238b = new C6238b(i10);
                InterfaceC6254r focusOwner = C21008k.m27771h(c6228j).getFocusOwner();
                C6228J c6228jMo8562f = focusOwner.mo8562f();
                c6261yM8512t2.f21017j.invoke(c6238b);
                C6228J c6228jMo8562f2 = focusOwner.mo8562f();
                if (c6238b.f20975b) {
                    C6219A c6219a = C6219A.f20940b;
                    return EnumC6239c.Cancelled;
                }
                if (c6228jMo8562f != c6228jMo8562f2 && c6228jMo8562f2 != null) {
                    return C6219A.f20942d == C6219A.f20941c ? EnumC6239c.Cancelled : EnumC6239c.Redirected;
                }
            } finally {
                c6228j.f20950T = false;
            }
        }
        return EnumC6239c.None;
    }

    /* JADX INFO: renamed from: d */
    public static final EnumC6239c m8520d(C6228J c6228j, int i10) {
        InterfaceC4280i.c cVarM27765b;
        C20991b0 c20991b0;
        int i11 = a.f20958a[c6228j.mo8507H().ordinal()];
        if (i11 == 1 || i11 == 2) {
            return EnumC6239c.None;
        }
        if (i11 == 3) {
            C6228J c6228jM8524c = C6230L.m8524c(c6228j);
            if (c6228jM8524c != null) {
                return m8518b(c6228jM8524c, i10);
            }
            throw new IllegalArgumentException("ActiveParent with no focused child");
        }
        if (i11 != 4) {
            throw new C8537n();
        }
        if (!c6228j.f14549a.f14548H) {
            C20115a.m26657b("visitAncestors called on an unattached node");
        }
        InterfaceC4280i.c cVar = c6228j.f14549a.f14553e;
        C20956E c20956eM27770g = C21008k.m27770g(c6228j);
        loop0: while (true) {
            if (c20956eM27770g == null) {
                cVarM27765b = null;
                break;
            }
            if ((c20956eM27770g.f68163i0.f68354f.f14552d & 1024) != 0) {
                while (cVar != null) {
                    if ((cVar.f14551c & 1024) != 0) {
                        cVarM27765b = cVar;
                        C0212c c0212c = null;
                        while (cVarM27765b != null) {
                            if (cVarM27765b instanceof C6228J) {
                                break loop0;
                            }
                            if ((cVarM27765b.f14551c & 1024) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                int i12 = 0;
                                for (InterfaceC4280i.c cVar2 = ((AbstractC21012m) cVarM27765b).f68456M; cVar2 != null; cVar2 = cVar2.f14554f) {
                                    if ((cVar2.f14551c & 1024) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            cVarM27765b = cVar2;
                                        } else {
                                            if (c0212c == null) {
                                                c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                            }
                                            if (cVarM27765b != null) {
                                                c0212c.m403e(cVarM27765b);
                                                cVarM27765b = null;
                                            }
                                            c0212c.m403e(cVar2);
                                        }
                                    }
                                }
                                if (i12 == 1) {
                                }
                            }
                            cVarM27765b = C21008k.m27765b(c0212c);
                        }
                    }
                    cVar = cVar.f14553e;
                }
            }
            c20956eM27770g = c20956eM27770g.m27563H();
            cVar = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
        }
        C6228J c6228j2 = (C6228J) cVarM27765b;
        if (c6228j2 == null) {
            return EnumC6239c.None;
        }
        int i13 = a.f20958a[c6228j2.mo8507H().ordinal()];
        if (i13 == 1) {
            return m8519c(c6228j2, i10);
        }
        if (i13 == 2) {
            return EnumC6239c.Cancelled;
        }
        if (i13 == 3) {
            return m8520d(c6228j2, i10);
        }
        if (i13 != 4) {
            throw new C8537n();
        }
        EnumC6239c enumC6239cM8520d = m8520d(c6228j2, i10);
        EnumC6239c enumC6239c = enumC6239cM8520d != EnumC6239c.None ? enumC6239cM8520d : null;
        return enumC6239c == null ? m8519c(c6228j2, i10) : enumC6239c;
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
    /* JADX INFO: renamed from: e */
    public static final boolean m8521e(C6228J c6228j) {
        C0212c c0212c;
        int i10;
        C6228J c6228j2;
        EnumC6226H enumC6226H;
        C20991b0 c20991b0;
        InterfaceC6254r interfaceC6254r;
        char c10;
        C20991b0 c20991b1;
        InterfaceC6254r focusOwner = C21008k.m27771h(c6228j).getFocusOwner();
        C6228J c6228jMo8562f = focusOwner.mo8562f();
        EnumC6226H enumC6226HMo8507H = c6228j.mo8507H();
        if (c6228jMo8562f == c6228j) {
            c6228j.m8511s2(enumC6226HMo8507H, enumC6226HMo8507H);
            return true;
        }
        if ((c6228jMo8562f != null && !c6228jMo8562f.f20947L) || c6228j.f20947L || C21008k.m27771h(c6228j).getFocusOwner().mo8570n()) {
            char c11 = 16;
            if (c6228jMo8562f != null) {
                c0212c = new C0212c(0, new C6228J[16]);
                if (!c6228jMo8562f.f14549a.f14548H) {
                    C20115a.m26657b("visitAncestors called on an unattached node");
                }
                InterfaceC4280i.c cVar = c6228jMo8562f.f14549a.f14553e;
                C20956E c20956eM27770g = C21008k.m27770g(c6228jMo8562f);
                while (c20956eM27770g != null) {
                    if ((c20956eM27770g.f68163i0.f68354f.f14552d & 1024) != 0) {
                        while (cVar != null) {
                            if ((cVar.f14551c & 1024) != 0) {
                                InterfaceC4280i.c cVarM27765b = cVar;
                                C0212c c0212c2 = null;
                                while (cVarM27765b != null) {
                                    if (cVarM27765b instanceof C6228J) {
                                        c0212c.m403e((C6228J) cVarM27765b);
                                    } else if ((cVarM27765b.f14551c & 1024) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                        int i11 = 0;
                                        for (InterfaceC4280i.c cVar2 = ((AbstractC21012m) cVarM27765b).f68456M; cVar2 != null; cVar2 = cVar2.f14554f) {
                                            if ((cVar2.f14551c & 1024) != 0) {
                                                i11++;
                                                if (i11 == 1) {
                                                    cVarM27765b = cVar2;
                                                } else {
                                                    if (c0212c2 == null) {
                                                        c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                    }
                                                    if (cVarM27765b != null) {
                                                        c0212c2.m403e(cVarM27765b);
                                                        cVarM27765b = null;
                                                    }
                                                    c0212c2.m403e(cVar2);
                                                }
                                            }
                                        }
                                        if (i11 == 1) {
                                        }
                                    }
                                    cVarM27765b = C21008k.m27765b(c0212c2);
                                }
                            }
                            cVar = cVar.f14553e;
                        }
                    }
                    c20956eM27770g = c20956eM27770g.m27563H();
                    cVar = (c20956eM27770g == null || (c20991b1 = c20956eM27770g.f68163i0) == null) ? null : c20991b1.f68353e;
                }
            } else {
                c0212c = null;
            }
            Object[] objArr = new C6228J[16];
            if (!c6228j.f14549a.f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            InterfaceC4280i.c cVar3 = c6228j.f14549a.f14553e;
            C20956E c20956eM27770g2 = C21008k.m27770g(c6228j);
            boolean z10 = true;
            int i12 = 0;
            while (c20956eM27770g2 != null) {
                if ((c20956eM27770g2.f68163i0.f68354f.f14552d & 1024) != 0) {
                    while (cVar3 != null) {
                        if ((cVar3.f14551c & 1024) != 0) {
                            InterfaceC4280i.c cVarM27765b2 = cVar3;
                            C0212c c0212c3 = null;
                            while (cVarM27765b2 != null) {
                                if (cVarM27765b2 instanceof C6228J) {
                                    C6228J c6228j3 = (C6228J) cVarM27765b2;
                                    Boolean boolValueOf = c0212c != null ? Boolean.valueOf(c0212c.m411s(c6228j3)) : null;
                                    if (boolValueOf == null || !boolValueOf.booleanValue()) {
                                        int i13 = i12 + 1;
                                        if (objArr.length < i13) {
                                            int length = objArr.length;
                                            Object[] objArr2 = new Object[Math.max(i13, length * 2)];
                                            System.arraycopy(objArr, 0, objArr2, 0, length);
                                            objArr = objArr2;
                                        }
                                        objArr[i12] = c6228j3;
                                        i12 = i13;
                                    }
                                    if (c6228j3 == c6228jMo8562f) {
                                        z10 = false;
                                    }
                                } else if ((cVarM27765b2.f14551c & 1024) != 0 && (cVarM27765b2 instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar4 = ((AbstractC21012m) cVarM27765b2).f68456M;
                                    int i14 = 0;
                                    while (cVar4 != null) {
                                        if ((cVar4.f14551c & 1024) != 0) {
                                            i14++;
                                            if (i14 == 1) {
                                                cVarM27765b2 = cVar4;
                                            } else {
                                                if (c0212c3 == null) {
                                                    c0212c3 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (cVarM27765b2 != null) {
                                                    c0212c3.m403e(cVarM27765b2);
                                                    cVarM27765b2 = null;
                                                }
                                                c0212c3.m403e(cVar4);
                                            }
                                            cVar4 = cVar4.f14554f;
                                            focusOwner = focusOwner;
                                        }
                                        cVar4 = cVar4.f14554f;
                                        focusOwner = focusOwner;
                                    }
                                    interfaceC6254r = focusOwner;
                                    c10 = 16;
                                    if (i14 == 1) {
                                        c11 = 16;
                                        focusOwner = interfaceC6254r;
                                    } else {
                                        cVarM27765b2 = C21008k.m27765b(c0212c3);
                                        c11 = c10;
                                        focusOwner = interfaceC6254r;
                                    }
                                }
                                interfaceC6254r = focusOwner;
                                c10 = 16;
                                cVarM27765b2 = C21008k.m27765b(c0212c3);
                                c11 = c10;
                                focusOwner = interfaceC6254r;
                            }
                        }
                        cVar3 = cVar3.f14553e;
                        c11 = c11;
                        focusOwner = focusOwner;
                    }
                }
                InterfaceC6254r interfaceC6254r2 = focusOwner;
                char c12 = c11;
                c20956eM27770g2 = c20956eM27770g2.m27563H();
                cVar3 = (c20956eM27770g2 == null || (c20991b0 = c20956eM27770g2.f68163i0) == null) ? null : c20991b0.f68353e;
                c11 = c12;
                focusOwner = interfaceC6254r2;
            }
            InterfaceC6254r interfaceC6254r3 = focusOwner;
            if (!z10 || c6228jMo8562f == null || m8517a(c6228jMo8562f, false)) {
                C21011l0.m27773a(c6228j, new C3098O(c6228j, 1));
                int i15 = a.f20958a[c6228j.mo8507H().ordinal()];
                if (i15 != 1 && i15 != 2) {
                    if (i15 != 3 && i15 != 4) {
                        throw new C8537n();
                    }
                    C21008k.m27771h(c6228j).getFocusOwner().mo8575s(c6228j);
                }
                if (z10 && c6228jMo8562f != null) {
                    c6228jMo8562f.m8511s2(EnumC6226H.Active, EnumC6226H.Inactive);
                }
                if (c0212c != null) {
                    int i16 = c0212c.f734c - 1;
                    Object[] objArr3 = c0212c.f732a;
                    if (i16 < objArr3.length) {
                        while (i16 >= 0) {
                            C6228J c6228j4 = (C6228J) objArr3[i16];
                            if (interfaceC6254r3.mo8562f() == c6228j) {
                                c6228j4.m8511s2(EnumC6226H.ActiveParent, EnumC6226H.Inactive);
                                i16--;
                            }
                        }
                        i10 = i12 - 1;
                        if (i10 < objArr.length) {
                            while (i10 >= 0) {
                                c6228j2 = (C6228J) objArr[i10];
                                if (interfaceC6254r3.mo8562f() == c6228j) {
                                    if (c6228j2 == c6228jMo8562f) {
                                        enumC6226H = EnumC6226H.Active;
                                    } else {
                                        enumC6226H = EnumC6226H.Inactive;
                                    }
                                    c6228j2.m8511s2(enumC6226H, EnumC6226H.ActiveParent);
                                    i10--;
                                }
                            }
                            if (interfaceC6254r3.mo8562f() == c6228j) {
                                c6228j.m8511s2(enumC6226HMo8507H, EnumC6226H.Active);
                                if (interfaceC6254r3.mo8562f() != c6228j) {
                                    return true;
                                }
                            }
                        } else if (interfaceC6254r3.mo8562f() == c6228j) {
                            c6228j.m8511s2(enumC6226HMo8507H, EnumC6226H.Active);
                            if (interfaceC6254r3.mo8562f() != c6228j) {
                                return true;
                            }
                        }
                    } else {
                        i10 = i12 - 1;
                        if (i10 < objArr.length) {
                            while (i10 >= 0) {
                                c6228j2 = (C6228J) objArr[i10];
                                if (interfaceC6254r3.mo8562f() == c6228j) {
                                    if (c6228j2 == c6228jMo8562f) {
                                        enumC6226H = EnumC6226H.Active;
                                    } else {
                                        enumC6226H = EnumC6226H.Inactive;
                                    }
                                    c6228j2.m8511s2(enumC6226H, EnumC6226H.ActiveParent);
                                    i10--;
                                }
                            }
                            if (interfaceC6254r3.mo8562f() == c6228j) {
                                c6228j.m8511s2(enumC6226HMo8507H, EnumC6226H.Active);
                                if (interfaceC6254r3.mo8562f() != c6228j) {
                                    return true;
                                }
                            }
                        } else if (interfaceC6254r3.mo8562f() == c6228j) {
                            c6228j.m8511s2(enumC6226HMo8507H, EnumC6226H.Active);
                            if (interfaceC6254r3.mo8562f() != c6228j) {
                                return true;
                            }
                        }
                    }
                } else {
                    i10 = i12 - 1;
                    if (i10 < objArr.length) {
                        while (i10 >= 0) {
                            c6228j2 = (C6228J) objArr[i10];
                            if (interfaceC6254r3.mo8562f() == c6228j) {
                                if (c6228j2 == c6228jMo8562f) {
                                    enumC6226H = EnumC6226H.Active;
                                } else {
                                    enumC6226H = EnumC6226H.Inactive;
                                }
                                c6228j2.m8511s2(enumC6226H, EnumC6226H.ActiveParent);
                                i10--;
                            }
                        }
                        if (interfaceC6254r3.mo8562f() == c6228j) {
                            c6228j.m8511s2(enumC6226HMo8507H, EnumC6226H.Active);
                            if (interfaceC6254r3.mo8562f() != c6228j) {
                                return true;
                            }
                        }
                    } else if (interfaceC6254r3.mo8562f() == c6228j) {
                        c6228j.m8511s2(enumC6226HMo8507H, EnumC6226H.Active);
                        if (interfaceC6254r3.mo8562f() != c6228j) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}

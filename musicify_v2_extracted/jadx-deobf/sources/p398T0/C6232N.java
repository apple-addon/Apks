package p398T0;

import ai.C8537n;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p022B0.C0212c;
import p294O0.InterfaceC4280i;
import p741l1.C20115a;
import p786o1.AbstractC21012m;
import p786o1.C20956E;
import p786o1.C20991b0;
import p786o1.C21008k;
import p902ui.C23535f;
import p902ui.C23539j;

/* JADX INFO: renamed from: T0.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6232N {

    /* JADX INFO: renamed from: T0.N$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20962a;

        static {
            int[] iArr = new int[EnumC6226H.values().length];
            try {
                iArr[EnumC6226H.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6226H.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6226H.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6226H.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20962a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x008d A[RETURN] */
    /* JADX INFO: renamed from: a */
    public static final boolean m8526a(C6228J c6228j, C6255s.b bVar) {
        EnumC6226H enumC6226HMo8507H = c6228j.mo8507H();
        int[] iArr = a.f20962a;
        int i10 = iArr[enumC6226HMo8507H.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                return m8529d(c6228j, bVar);
            }
            if (i10 != 4) {
                throw new C8537n();
            }
            if (!m8529d(c6228j, bVar)) {
                if (!(c6228j.m8512t2().f21008a ? ((Boolean) bVar.invoke(c6228j)).booleanValue() : false)) {
                    return false;
                }
            }
            return true;
        }
        C6228J c6228jM8524c = C6230L.m8524c(c6228j);
        if (c6228jM8524c == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i11 = iArr[c6228jM8524c.mo8507H().ordinal()];
        if (i11 != 1) {
            if (i11 == 2 || i11 == 3) {
                return m8528c(c6228j, c6228jM8524c, 2, bVar);
            }
            if (i11 != 4) {
                throw new C8537n();
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (m8526a(c6228jM8524c, bVar) || m8528c(c6228j, c6228jM8524c, 2, bVar) || (c6228jM8524c.m8512t2().f21008a && ((Boolean) bVar.invoke(c6228jM8524c)).booleanValue())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m8527b(C6228J c6228j, C6255s.b bVar) {
        int i10 = a.f20962a[c6228j.mo8507H().ordinal()];
        if (i10 == 1) {
            C6228J c6228jM8524c = C6230L.m8524c(c6228j);
            if (c6228jM8524c != null) {
                return m8527b(c6228jM8524c, bVar) || m8528c(c6228j, c6228jM8524c, 1, bVar);
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (i10 == 2 || i10 == 3) {
            return m8530e(c6228j, bVar);
        }
        if (i10 == 4) {
            return c6228j.m8512t2().f21008a ? ((Boolean) bVar.invoke(c6228j)).booleanValue() : m8530e(c6228j, bVar);
        }
        throw new C8537n();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m8528c(C6228J c6228j, C6228J c6228j2, int i10, C6255s.b bVar) {
        if (m8531f(c6228j, c6228j2, i10, bVar)) {
            return true;
        }
        Boolean bool = (Boolean) C6237a.m8543a(c6228j, i10, new C6233O(C21008k.m27771h(c6228j).getFocusOwner().mo8562f(), c6228j, c6228j2, i10, bVar));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m8529d(C6228J c6228j, C6255s.b bVar) {
        Object[] objArr = new C6228J[16];
        if (!c6228j.f14549a.f14548H) {
            C20115a.m26657b("visitChildren called on an unattached node");
        }
        C0212c c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
        InterfaceC4280i.c cVar = c6228j.f14549a;
        InterfaceC4280i.c cVar2 = cVar.f14554f;
        if (cVar2 == null) {
            C21008k.m27764a(c0212c, cVar);
        } else {
            c0212c.m403e(cVar2);
        }
        int i10 = 0;
        while (true) {
            int i11 = c0212c.f734c;
            if (i11 == 0) {
                break;
            }
            InterfaceC4280i.c cVarM27765b = (InterfaceC4280i.c) c0212c.m412t(i11 - 1);
            if ((cVarM27765b.f14552d & 1024) == 0) {
                C21008k.m27764a(c0212c, cVarM27765b);
            } else {
                while (cVarM27765b != null) {
                    if ((cVarM27765b.f14551c & 1024) != 0) {
                        C0212c c0212c2 = null;
                        while (cVarM27765b != null) {
                            if (cVarM27765b instanceof C6228J) {
                                C6228J c6228j2 = (C6228J) cVarM27765b;
                                int i12 = i10 + 1;
                                if (objArr.length < i12) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i12, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i10] = c6228j2;
                                i10 = i12;
                            } else if ((cVarM27765b.f14551c & 1024) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                int i13 = 0;
                                for (InterfaceC4280i.c cVar3 = ((AbstractC21012m) cVarM27765b).f68456M; cVar3 != null; cVar3 = cVar3.f14554f) {
                                    if ((cVar3.f14551c & 1024) != 0) {
                                        i13++;
                                        if (i13 == 1) {
                                            cVarM27765b = cVar3;
                                        } else {
                                            if (c0212c2 == null) {
                                                c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                            }
                                            if (cVarM27765b != null) {
                                                c0212c2.m403e(cVarM27765b);
                                                cVarM27765b = null;
                                            }
                                            c0212c2.m403e(cVar3);
                                        }
                                    }
                                }
                                if (i13 == 1) {
                                }
                            }
                            cVarM27765b = C21008k.m27765b(c0212c2);
                        }
                        break;
                    }
                    cVarM27765b = cVarM27765b.f14554f;
                }
            }
        }
        C20236f0.m26718I(objArr, C6231M.f20961a, 0, i10);
        int i14 = i10 - 1;
        if (i14 < objArr.length) {
            while (i14 >= 0) {
                C6228J c6228j3 = (C6228J) objArr[i14];
                if (C6230L.m8525d(c6228j3) && m8526a(c6228j3, bVar)) {
                    return true;
                }
                i14--;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m8530e(C6228J c6228j, C6255s.b bVar) {
        Object[] objArr = new C6228J[16];
        if (!c6228j.f14549a.f14548H) {
            C20115a.m26657b("visitChildren called on an unattached node");
        }
        C0212c c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
        InterfaceC4280i.c cVar = c6228j.f14549a;
        InterfaceC4280i.c cVar2 = cVar.f14554f;
        if (cVar2 == null) {
            C21008k.m27764a(c0212c, cVar);
        } else {
            c0212c.m403e(cVar2);
        }
        int i10 = 0;
        while (true) {
            int i11 = c0212c.f734c;
            if (i11 == 0) {
                break;
            }
            InterfaceC4280i.c cVarM27765b = (InterfaceC4280i.c) c0212c.m412t(i11 - 1);
            if ((cVarM27765b.f14552d & 1024) == 0) {
                C21008k.m27764a(c0212c, cVarM27765b);
            } else {
                while (cVarM27765b != null) {
                    if ((cVarM27765b.f14551c & 1024) != 0) {
                        C0212c c0212c2 = null;
                        while (cVarM27765b != null) {
                            if (cVarM27765b instanceof C6228J) {
                                C6228J c6228j2 = (C6228J) cVarM27765b;
                                int i12 = i10 + 1;
                                if (objArr.length < i12) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i12, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i10] = c6228j2;
                                i10 = i12;
                            } else if ((cVarM27765b.f14551c & 1024) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                int i13 = 0;
                                for (InterfaceC4280i.c cVar3 = ((AbstractC21012m) cVarM27765b).f68456M; cVar3 != null; cVar3 = cVar3.f14554f) {
                                    if ((cVar3.f14551c & 1024) != 0) {
                                        i13++;
                                        if (i13 == 1) {
                                            cVarM27765b = cVar3;
                                        } else {
                                            if (c0212c2 == null) {
                                                c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                            }
                                            if (cVarM27765b != null) {
                                                c0212c2.m403e(cVarM27765b);
                                                cVarM27765b = null;
                                            }
                                            c0212c2.m403e(cVar3);
                                        }
                                    }
                                }
                                if (i13 == 1) {
                                }
                            }
                            cVarM27765b = C21008k.m27765b(c0212c2);
                        }
                        break;
                    }
                    cVarM27765b = cVarM27765b.f14554f;
                }
            }
        }
        C20236f0.m26718I(objArr, C6231M.f20961a, 0, i10);
        for (int i14 = 0; i14 < i10; i14++) {
            C6228J c6228j3 = (C6228J) objArr[i14];
            if (C6230L.m8525d(c6228j3) && m8527b(c6228j3, bVar)) {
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
    /* JADX INFO: renamed from: f */
    public static final boolean m8531f(C6228J c6228j, C6228J c6228j2, int i10, C6255s.b bVar) {
        InterfaceC4280i.c cVar;
        InterfaceC4280i.c cVar2;
        C20956E c20956eM27770g;
        C20991b0 c20991b0;
        InterfaceC4280i.c cVarM27765b;
        C0212c c0212c;
        if (c6228j.mo8507H() != EnumC6226H.ActiveParent) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        Object[] objArr = new C6228J[16];
        if (!c6228j.f14549a.f14548H) {
            C20115a.m26657b("visitChildren called on an unattached node");
        }
        C0212c c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
        InterfaceC4280i.c cVar3 = c6228j.f14549a;
        InterfaceC4280i.c cVar4 = cVar3.f14554f;
        if (cVar4 == null) {
            C21008k.m27764a(c0212c2, cVar3);
        } else {
            c0212c2.m403e(cVar4);
        }
        int i11 = 0;
        while (true) {
            int i12 = c0212c2.f734c;
            cVar = null;
            if (i12 == 0) {
                break;
            }
            InterfaceC4280i.c cVarM27765b2 = (InterfaceC4280i.c) c0212c2.m412t(i12 - 1);
            if ((cVarM27765b2.f14552d & 1024) == 0) {
                C21008k.m27764a(c0212c2, cVarM27765b2);
            } else {
                while (cVarM27765b2 != null) {
                    if ((cVarM27765b2.f14551c & 1024) != 0) {
                        C0212c c0212c3 = null;
                        while (cVarM27765b2 != null) {
                            if (cVarM27765b2 instanceof C6228J) {
                                C6228J c6228j3 = (C6228J) cVarM27765b2;
                                int i13 = i11 + 1;
                                if (objArr.length < i13) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i13, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i11] = c6228j3;
                                i11 = i13;
                            } else if ((cVarM27765b2.f14551c & 1024) != 0 && (cVarM27765b2 instanceof AbstractC21012m)) {
                                int i14 = 0;
                                for (InterfaceC4280i.c cVar5 = ((AbstractC21012m) cVarM27765b2).f68456M; cVar5 != null; cVar5 = cVar5.f14554f) {
                                    if ((cVar5.f14551c & 1024) != 0) {
                                        i14++;
                                        if (i14 == 1) {
                                            cVarM27765b2 = cVar5;
                                        } else {
                                            if (c0212c3 == null) {
                                                c0212c3 = new C0212c(0, new InterfaceC4280i.c[16]);
                                            }
                                            if (cVarM27765b2 != null) {
                                                c0212c3.m403e(cVarM27765b2);
                                                cVarM27765b2 = null;
                                            }
                                            c0212c3.m403e(cVar5);
                                        }
                                    }
                                }
                                if (i14 == 1) {
                                }
                            }
                            cVarM27765b2 = C21008k.m27765b(c0212c3);
                        }
                        break;
                    }
                    cVarM27765b2 = cVarM27765b2.f14554f;
                }
            }
        }
        C20236f0.m26718I(objArr, C6231M.f20961a, 0, i11);
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            C23535f c23535fM29866n = C23539j.m29866n(0, i11);
            int i15 = c23535fM29866n.f78732a;
            int i16 = c23535fM29866n.f78733b;
            if (i15 <= i16) {
                boolean z10 = false;
                while (true) {
                    if (z10) {
                        C6228J c6228j4 = (C6228J) objArr[i16];
                        if (C6230L.m8525d(c6228j4) && m8526a(c6228j4, bVar)) {
                            return true;
                        }
                    }
                    if (C19981l.m26521c(objArr[i16], c6228j2)) {
                        z10 = true;
                    }
                    if (i16 == i15) {
                        break;
                    }
                    i16--;
                }
            }
            if (i10 != 1) {
                if (!c6228j.f14549a.f14548H) {
                    C20115a.m26657b("visitAncestors called on an unattached node");
                }
                cVar2 = c6228j.f14549a.f14553e;
                c20956eM27770g = C21008k.m27770g(c6228j);
                loop5: while (c20956eM27770g != null) {
                    if ((c20956eM27770g.f68163i0.f68354f.f14552d & 1024) != 0) {
                        while (cVar2 != null) {
                            if ((cVar2.f14551c & 1024) != 0) {
                                cVarM27765b = cVar2;
                                c0212c = null;
                                while (cVarM27765b != null) {
                                    if (cVarM27765b instanceof C6228J) {
                                        cVar = cVarM27765b;
                                        break loop5;
                                    }
                                    if ((cVarM27765b.f14551c & 1024) == 0) {
                                    }
                                    cVarM27765b = C21008k.m27765b(c0212c);
                                }
                            }
                            cVar2 = cVar2.f14553e;
                        }
                    }
                    c20956eM27770g = c20956eM27770g.m27563H();
                    if (c20956eM27770g != null) {
                    }
                }
                if (cVar != null) {
                    return ((Boolean) bVar.invoke(c6228j)).booleanValue();
                }
            }
            return false;
        }
        C23535f c23535fM29866n2 = C23539j.m29866n(0, i11);
        int i17 = c23535fM29866n2.f78732a;
        int i18 = c23535fM29866n2.f78733b;
        if (i17 <= i18) {
            boolean z11 = false;
            while (true) {
                if (z11) {
                    C6228J c6228j5 = (C6228J) objArr[i17];
                    if (C6230L.m8525d(c6228j5) && m8527b(c6228j5, bVar)) {
                        return true;
                    }
                }
                if (C19981l.m26521c(objArr[i17], c6228j2)) {
                    z11 = true;
                }
                if (i17 == i18) {
                    break;
                }
                i17++;
            }
        }
        if (i10 != 1 && c6228j.m8512t2().f21008a) {
            if (!c6228j.f14549a.f14548H) {
                C20115a.m26657b("visitAncestors called on an unattached node");
            }
            cVar2 = c6228j.f14549a.f14553e;
            c20956eM27770g = C21008k.m27770g(c6228j);
            loop5: while (c20956eM27770g != null) {
                if ((c20956eM27770g.f68163i0.f68354f.f14552d & 1024) != 0) {
                    while (cVar2 != null) {
                        if ((cVar2.f14551c & 1024) != 0) {
                            cVarM27765b = cVar2;
                            c0212c = null;
                            while (cVarM27765b != null) {
                                if (cVarM27765b instanceof C6228J) {
                                    cVar = cVarM27765b;
                                    break loop5;
                                }
                                if ((cVarM27765b.f14551c & 1024) == 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                    int i19 = 0;
                                    for (InterfaceC4280i.c cVar6 = ((AbstractC21012m) cVarM27765b).f68456M; cVar6 != null; cVar6 = cVar6.f14554f) {
                                        if ((cVar6.f14551c & 1024) != 0) {
                                            i19++;
                                            if (i19 == 1) {
                                                cVarM27765b = cVar6;
                                            } else {
                                                if (c0212c == null) {
                                                    c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (cVarM27765b != null) {
                                                    c0212c.m403e(cVarM27765b);
                                                    cVarM27765b = null;
                                                }
                                                c0212c.m403e(cVar6);
                                            }
                                        }
                                    }
                                    if (i19 == 1) {
                                    }
                                }
                                cVarM27765b = C21008k.m27765b(c0212c);
                            }
                        }
                        cVar2 = cVar2.f14553e;
                    }
                }
                c20956eM27770g = c20956eM27770g.m27563H();
                cVar2 = (c20956eM27770g != null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
            }
            if (cVar != null) {
                return ((Boolean) bVar.invoke(c6228j)).booleanValue();
            }
        }
        return false;
    }
}

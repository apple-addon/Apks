package p398T0;

import ai.C8537n;
import p022B0.C0212c;
import p149Gj.C1710a;
import p294O0.InterfaceC4280i;
import p295O1.EnumC4300n;
import p419U0.C6544d;
import p741l1.C20115a;
import p757m1.InterfaceC20458A;
import p786o1.AbstractC20995d0;
import p786o1.AbstractC21012m;
import p786o1.C20956E;
import p786o1.C21008k;

/* JADX INFO: renamed from: T0.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6230L {

    /* JADX INFO: renamed from: T0.L$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20959a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f20960b;

        static {
            int[] iArr = new int[EnumC4300n.values().length];
            try {
                iArr[EnumC4300n.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4300n.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f20959a = iArr;
            int[] iArr2 = new int[EnumC6226H.values().length];
            try {
                iArr2[EnumC6226H.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC6226H.ActiveParent.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC6226H.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC6226H.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f20960b = iArr2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C6228J m8522a(C6228J c6228j) {
        C6228J c6228jMo8562f = C21008k.m27771h(c6228j).getFocusOwner().mo8562f();
        if (c6228jMo8562f == null || !c6228jMo8562f.f14548H) {
            return null;
        }
        return c6228jMo8562f;
    }

    /* JADX INFO: renamed from: b */
    public static final C6544d m8523b(C6228J c6228j) {
        AbstractC20995d0 abstractC20995d0;
        boolean z10 = c6228j.f14548H;
        C6544d c6544d = C6544d.f22020e;
        if (z10 && (abstractC20995d0 = c6228j.f14556h) != null) {
            InterfaceC20458A interfaceC20458AM2899m = C1710a.m2899m(abstractC20995d0);
            if (!interfaceC20458AM2899m.mo26998b()) {
                interfaceC20458AM2899m = null;
            }
            if (interfaceC20458AM2899m != null) {
                return c6228j.m8513u2(interfaceC20458AM2899m);
            }
        }
        return c6544d;
    }

    /* JADX INFO: renamed from: c */
    public static final C6228J m8524c(C6228J c6228j) {
        boolean z10 = c6228j.f14549a.f14548H;
        if (z10) {
            if (!z10) {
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
            while (true) {
                int i10 = c0212c.f734c;
                if (i10 == 0) {
                    break;
                }
                InterfaceC4280i.c cVarM27765b = (InterfaceC4280i.c) c0212c.m412t(i10 - 1);
                if ((cVarM27765b.f14552d & 1024) == 0) {
                    C21008k.m27764a(c0212c, cVarM27765b);
                } else {
                    while (cVarM27765b != null) {
                        if ((cVarM27765b.f14551c & 1024) != 0) {
                            C0212c c0212c2 = null;
                            while (cVarM27765b != null) {
                                if (cVarM27765b instanceof C6228J) {
                                    C6228J c6228j2 = (C6228J) cVarM27765b;
                                    if (c6228j2.f14549a.f14548H) {
                                        int i11 = a.f20960b[c6228j2.mo8507H().ordinal()];
                                        if (i11 == 1 || i11 == 2 || i11 == 3) {
                                            return c6228j2;
                                        }
                                        if (i11 != 4) {
                                            throw new C8537n();
                                        }
                                    }
                                } else if ((cVarM27765b.f14551c & 1024) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                    int i12 = 0;
                                    for (InterfaceC4280i.c cVar3 = ((AbstractC21012m) cVarM27765b).f68456M; cVar3 != null; cVar3 = cVar3.f14554f) {
                                        if ((cVar3.f14551c & 1024) != 0) {
                                            i12++;
                                            if (i12 == 1) {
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
                                    if (i12 == 1) {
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
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m8525d(C6228J c6228j) {
        C20956E c20956e;
        AbstractC20995d0 abstractC20995d0;
        C20956E c20956e2;
        AbstractC20995d0 abstractC20995d1 = c6228j.f14556h;
        return (abstractC20995d1 == null || (c20956e = abstractC20995d1.f68382M) == null || !c20956e.mo27015h() || (abstractC20995d0 = c6228j.f14556h) == null || (c20956e2 = abstractC20995d0.f68382M) == null || !c20956e2.mo27013b()) ? false : true;
    }
}

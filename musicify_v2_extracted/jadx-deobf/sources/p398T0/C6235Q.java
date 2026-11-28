package p398T0;

import ai.C8537n;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p294O0.InterfaceC4280i;
import p419U0.C6544d;
import p741l1.C20115a;
import p786o1.AbstractC21012m;
import p786o1.C21008k;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: T0.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6235Q {

    /* JADX INFO: renamed from: T0.Q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20968a;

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
            f20968a = iArr;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if (r0 >= r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r4 <= r13) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r15 >= r12) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (r14 <= r11) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        if (r22 != 3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (r22 != 4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
    
        if (r22 != 3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        r1 = r0 - r20.f22023c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        if (r22 != 4) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0059, code lost:
    
        r1 = r20.f22021a - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
    
        if (r22 != 5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
    
        r1 = r15 - r20.f22024d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r22 != 6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        r1 = r20.f22022b - r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        if (r1 >= 0.0f) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006f, code lost:
    
        r1 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if (r22 != 3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0073, code lost:
    
        r0 = r0 - r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
    
        if (r22 != 4) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0077, code lost:
    
        r0 = r2 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007a, code lost:
    
        if (r22 != 5) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007c, code lost:
    
        r0 = r15 - r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007f, code lost:
    
        if (r22 != 6) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0081, code lost:
    
        r0 = r12 - r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0087, code lost:
    
        if (r0 >= 1.0f) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
    
        r0 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008c, code lost:
    
        if (r1 >= r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0095, code lost:
    
        throw new java.lang.IllegalStateException("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x009b, code lost:
    
        throw new java.lang.IllegalStateException("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x009c, code lost:
    
        return true;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m8532a(C6544d c6544d, C6544d c6544d2, C6544d c6544d3, int i10) {
        if (m8533b(i10, c6544d3, c6544d) || !m8533b(i10, c6544d2, c6544d)) {
            return false;
        }
        float f10 = c6544d3.f22022b;
        float f11 = c6544d3.f22024d;
        float f12 = c6544d3.f22021a;
        float f13 = c6544d3.f22023c;
        float f14 = c6544d.f22024d;
        float f15 = c6544d.f22022b;
        float f16 = c6544d.f22023c;
        float f17 = c6544d.f22021a;
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 5) {
                    if (i10 != 6) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m8533b(int i10, C6544d c6544d, C6544d c6544d2) {
        if (i10 == 3 || i10 == 4) {
            return c6544d.f22024d > c6544d2.f22022b && c6544d.f22022b < c6544d2.f22024d;
        }
        if (i10 == 5 || i10 == 6) {
            return c6544d.f22023c > c6544d2.f22021a && c6544d.f22021a < c6544d2.f22023c;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* JADX INFO: renamed from: c */
    public static final void m8534c(C6228J c6228j, C0212c c0212c) {
        if (!c6228j.f14549a.f14548H) {
            C20115a.m26657b("visitChildren called on an unattached node");
        }
        C0212c c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
        InterfaceC4280i.c cVar = c6228j.f14549a;
        InterfaceC4280i.c cVar2 = cVar.f14554f;
        if (cVar2 == null) {
            C21008k.m27764a(c0212c2, cVar);
        } else {
            c0212c2.m403e(cVar2);
        }
        while (true) {
            int i10 = c0212c2.f734c;
            if (i10 == 0) {
                return;
            }
            InterfaceC4280i.c cVarM27765b = (InterfaceC4280i.c) c0212c2.m412t(i10 - 1);
            if ((cVarM27765b.f14552d & 1024) == 0) {
                C21008k.m27764a(c0212c2, cVarM27765b);
            } else {
                while (cVarM27765b != null) {
                    if ((cVarM27765b.f14551c & 1024) != 0) {
                        C0212c c0212c3 = null;
                        while (cVarM27765b != null) {
                            if (cVarM27765b instanceof C6228J) {
                                C6228J c6228j2 = (C6228J) cVarM27765b;
                                if (c6228j2.f14548H && !C21008k.m27770g(c6228j2).f68177t0) {
                                    if (c6228j2.m8512t2().f21008a) {
                                        c0212c.m403e(c6228j2);
                                    } else {
                                        m8534c(c6228j2, c0212c);
                                    }
                                }
                            } else if ((cVarM27765b.f14551c & 1024) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                int i11 = 0;
                                for (InterfaceC4280i.c cVar3 = ((AbstractC21012m) cVarM27765b).f68456M; cVar3 != null; cVar3 = cVar3.f14554f) {
                                    if ((cVar3.f14551c & 1024) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarM27765b = cVar3;
                                        } else {
                                            if (c0212c3 == null) {
                                                c0212c3 = new C0212c(0, new InterfaceC4280i.c[16]);
                                            }
                                            if (cVarM27765b != null) {
                                                c0212c3.m403e(cVarM27765b);
                                                cVarM27765b = null;
                                            }
                                            c0212c3.m403e(cVar3);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarM27765b = C21008k.m27765b(c0212c3);
                        }
                        break;
                    }
                    cVarM27765b = cVarM27765b.f14554f;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static final C6228J m8535d(C0212c<C6228J> c0212c, C6544d c6544d, int i10) {
        C6544d c6544dM8828j;
        if (i10 == 3) {
            c6544dM8828j = c6544d.m8828j((c6544d.f22023c - c6544d.f22021a) + 1, 0.0f);
        } else if (i10 == 4) {
            c6544dM8828j = c6544d.m8828j(-((c6544d.f22023c - c6544d.f22021a) + 1), 0.0f);
        } else if (i10 == 5) {
            c6544dM8828j = c6544d.m8828j(0.0f, (c6544d.f22024d - c6544d.f22022b) + 1);
        } else {
            if (i10 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            c6544dM8828j = c6544d.m8828j(0.0f, -((c6544d.f22024d - c6544d.f22022b) + 1));
        }
        C6228J[] c6228jArr = c0212c.f732a;
        int i11 = c0212c.f734c;
        C6228J c6228j = null;
        for (int i12 = 0; i12 < i11; i12++) {
            C6228J c6228j2 = c6228jArr[i12];
            if (C6230L.m8525d(c6228j2)) {
                C6544d c6544dM8523b = C6230L.m8523b(c6228j2);
                if (m8538g(c6544dM8523b, c6544dM8828j, c6544d, i10)) {
                    c6228j = c6228j2;
                    c6544dM8828j = c6544dM8523b;
                }
            }
        }
        return c6228j;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m8536e(C6228J c6228j, int i10, InterfaceC21233l<? super C6228J, Boolean> interfaceC21233l) {
        C6544d c6544d;
        C0212c c0212c = new C0212c(0, new C6228J[16]);
        m8534c(c6228j, c0212c);
        int i11 = c0212c.f734c;
        if (i11 <= 1) {
            C6228J c6228j2 = (C6228J) (i11 == 0 ? null : c0212c.f732a[0]);
            if (c6228j2 != null) {
                return interfaceC21233l.invoke(c6228j2).booleanValue();
            }
        } else {
            if (i10 == 7) {
                i10 = 4;
            }
            if (i10 == 4 || i10 == 6) {
                C6544d c6544dM8523b = C6230L.m8523b(c6228j);
                float f10 = c6544dM8523b.f22021a;
                float f11 = c6544dM8523b.f22022b;
                c6544d = new C6544d(f10, f11, f10, f11);
            } else {
                if (i10 != 3 && i10 != 5) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                C6544d c6544dM8523b2 = C6230L.m8523b(c6228j);
                float f12 = c6544dM8523b2.f22023c;
                float f13 = c6544dM8523b2.f22024d;
                c6544d = new C6544d(f12, f13, f12, f13);
            }
            C6228J c6228jM8535d = m8535d(c0212c, c6544d, i10);
            if (c6228jM8535d != null) {
                return interfaceC21233l.invoke(c6228jM8535d).booleanValue();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m8537f(int i10, C6255s.b bVar, C6228J c6228j, C6544d c6544d) {
        if (m8541j(i10, bVar, c6228j, c6544d)) {
            return true;
        }
        Boolean bool = (Boolean) C6237a.m8543a(c6228j, i10, new C6236S(C21008k.m27771h(c6228j).getFocusOwner().mo8562f(), c6228j, c6544d, i10, bVar));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m8538g(C6544d c6544d, C6544d c6544d2, C6544d c6544d3, int i10) {
        if (!m8539h(i10, c6544d, c6544d3)) {
            return false;
        }
        if (m8539h(i10, c6544d2, c6544d3) && !m8532a(c6544d3, c6544d, c6544d2, i10)) {
            return !m8532a(c6544d3, c6544d2, c6544d, i10) && m8540i(i10, c6544d3, c6544d) < m8540i(i10, c6544d3, c6544d2);
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m8539h(int i10, C6544d c6544d, C6544d c6544d2) {
        if (i10 == 3) {
            float f10 = c6544d2.f22023c;
            float f11 = c6544d.f22023c;
            float f12 = c6544d2.f22021a;
            return (f10 > f11 || f12 >= f11) && f12 > c6544d.f22021a;
        }
        if (i10 == 4) {
            float f13 = c6544d2.f22021a;
            float f14 = c6544d.f22021a;
            float f15 = c6544d2.f22023c;
            return (f13 < f14 || f15 <= f14) && f15 < c6544d.f22023c;
        }
        if (i10 == 5) {
            float f16 = c6544d2.f22024d;
            float f17 = c6544d.f22024d;
            float f18 = c6544d2.f22022b;
            return (f16 > f17 || f18 >= f17) && f18 > c6544d.f22022b;
        }
        if (i10 != 6) {
            throw new IllegalStateException("This function should only be used for 2-D focus search");
        }
        float f19 = c6544d2.f22022b;
        float f20 = c6544d.f22022b;
        float f21 = c6544d2.f22024d;
        return (f19 < f20 || f21 <= f20) && f21 < c6544d.f22024d;
    }

    /* JADX INFO: renamed from: i */
    public static final long m8540i(int i10, C6544d c6544d, C6544d c6544d2) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        if (i10 == 3) {
            f10 = c6544d.f22021a;
            f11 = c6544d2.f22023c;
        } else if (i10 == 4) {
            f10 = c6544d2.f22021a;
            f11 = c6544d.f22023c;
        } else if (i10 == 5) {
            f10 = c6544d.f22022b;
            f11 = c6544d2.f22024d;
        } else {
            if (i10 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f10 = c6544d2.f22022b;
            f11 = c6544d.f22024d;
        }
        float f16 = f10 - f11;
        if (f16 < 0.0f) {
            f16 = 0.0f;
        }
        long j10 = (long) f16;
        if (i10 == 3 || i10 == 4) {
            float f17 = c6544d.f22024d;
            float f18 = c6544d.f22022b;
            f12 = 2;
            f13 = ((f17 - f18) / f12) + f18;
            f14 = c6544d2.f22024d;
            f15 = c6544d2.f22022b;
        } else {
            if (i10 != 5 && i10 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float f19 = c6544d.f22023c;
            float f20 = c6544d.f22021a;
            f12 = 2;
            f13 = ((f19 - f20) / f12) + f20;
            f14 = c6544d2.f22023c;
            f15 = c6544d2.f22021a;
        }
        long j11 = (long) (f13 - (((f14 - f15) / f12) + f15));
        return (j11 * j11) + (((long) 13) * j10 * j10);
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m8541j(int i10, C6255s.b bVar, C6228J c6228j, C6544d c6544d) {
        C6228J c6228jM8535d;
        C0212c c0212c = new C0212c(0, new C6228J[16]);
        if (!c6228j.f14549a.f14548H) {
            C20115a.m26657b("visitChildren called on an unattached node");
        }
        C0212c c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
        InterfaceC4280i.c cVar = c6228j.f14549a;
        InterfaceC4280i.c cVar2 = cVar.f14554f;
        if (cVar2 == null) {
            C21008k.m27764a(c0212c2, cVar);
        } else {
            c0212c2.m403e(cVar2);
        }
        while (true) {
            int i11 = c0212c2.f734c;
            if (i11 == 0) {
                break;
            }
            InterfaceC4280i.c cVarM27765b = (InterfaceC4280i.c) c0212c2.m412t(i11 - 1);
            if ((cVarM27765b.f14552d & 1024) == 0) {
                C21008k.m27764a(c0212c2, cVarM27765b);
            } else {
                while (cVarM27765b != null) {
                    if ((cVarM27765b.f14551c & 1024) != 0) {
                        C0212c c0212c3 = null;
                        while (cVarM27765b != null) {
                            if (cVarM27765b instanceof C6228J) {
                                C6228J c6228j2 = (C6228J) cVarM27765b;
                                if (c6228j2.f14548H) {
                                    c0212c.m403e(c6228j2);
                                }
                            } else if ((cVarM27765b.f14551c & 1024) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                int i12 = 0;
                                for (InterfaceC4280i.c cVar3 = ((AbstractC21012m) cVarM27765b).f68456M; cVar3 != null; cVar3 = cVar3.f14554f) {
                                    if ((cVar3.f14551c & 1024) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            cVarM27765b = cVar3;
                                        } else {
                                            if (c0212c3 == null) {
                                                c0212c3 = new C0212c(0, new InterfaceC4280i.c[16]);
                                            }
                                            if (cVarM27765b != null) {
                                                c0212c3.m403e(cVarM27765b);
                                                cVarM27765b = null;
                                            }
                                            c0212c3.m403e(cVar3);
                                        }
                                    }
                                }
                                if (i12 == 1) {
                                }
                            }
                            cVarM27765b = C21008k.m27765b(c0212c3);
                        }
                        break;
                    }
                    cVarM27765b = cVarM27765b.f14554f;
                }
            }
        }
        while (c0212c.f734c != 0 && (c6228jM8535d = m8535d(c0212c, c6544d, i10)) != null) {
            if (c6228jM8535d.m8512t2().f21008a) {
                return ((Boolean) bVar.invoke(c6228jM8535d)).booleanValue();
            }
            if (m8537f(i10, bVar, c6228jM8535d, c6544d)) {
                return true;
            }
            c0212c.m411s(c6228jM8535d);
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static final Boolean m8542k(int i10, C6255s.b bVar, C6228J c6228j, C6544d c6544d) {
        EnumC6226H enumC6226HMo8507H = c6228j.mo8507H();
        int[] iArr = a.f20968a;
        int i11 = iArr[enumC6226HMo8507H.ordinal()];
        if (i11 != 1) {
            if (i11 == 2 || i11 == 3) {
                return Boolean.valueOf(m8536e(c6228j, i10, bVar));
            }
            if (i11 != 4) {
                throw new C8537n();
            }
            if (c6228j.m8512t2().f21008a) {
                return (Boolean) bVar.invoke(c6228j);
            }
            return c6544d == null ? Boolean.valueOf(m8536e(c6228j, i10, bVar)) : Boolean.valueOf(m8541j(i10, bVar, c6228j, c6544d));
        }
        C6228J c6228jM8524c = C6230L.m8524c(c6228j);
        if (c6228jM8524c == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i12 = iArr[c6228jM8524c.mo8507H().ordinal()];
        if (i12 != 1) {
            if (i12 == 2 || i12 == 3) {
                if (c6544d == null) {
                    c6544d = C6230L.m8523b(c6228jM8524c);
                }
                return Boolean.valueOf(m8537f(i10, bVar, c6228j, c6544d));
            }
            if (i12 != 4) {
                throw new C8537n();
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        Boolean boolM8542k = m8542k(i10, bVar, c6228jM8524c, c6544d);
        if (!C19981l.m26521c(boolM8542k, Boolean.FALSE)) {
            return boolM8542k;
        }
        if (c6544d == null) {
            if (c6228jM8524c.mo8507H() != EnumC6226H.ActiveParent) {
                throw new IllegalStateException("Searching for active node in inactive hierarchy");
            }
            C6228J c6228jM8522a = C6230L.m8522a(c6228jM8524c);
            if (c6228jM8522a == null) {
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            c6544d = C6230L.m8523b(c6228jM8522a);
        }
        return Boolean.valueOf(m8537f(i10, bVar, c6228j, c6544d));
    }
}

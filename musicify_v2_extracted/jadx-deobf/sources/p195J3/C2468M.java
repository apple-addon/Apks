package p195J3;

import java.util.HashMap;
import java.util.Random;
import p047C3.C0519d0;
import p360R3.InterfaceC4999v;
import p987z3.AbstractC25712M;

/* JADX INFO: renamed from: J3.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2468M {

    /* JADX INFO: renamed from: h */
    public static final C2466L f7981h = new C2466L();

    /* JADX INFO: renamed from: i */
    public static final Random f7982i = new Random();

    /* JADX INFO: renamed from: d */
    public C2473O0 f7986d;

    /* JADX INFO: renamed from: f */
    public String f7988f;

    /* JADX INFO: renamed from: a */
    public final AbstractC25712M.d f7983a = new AbstractC25712M.d();

    /* JADX INFO: renamed from: b */
    public final AbstractC25712M.b f7984b = new AbstractC25712M.b();

    /* JADX INFO: renamed from: c */
    public final HashMap<String, a> f7985c = new HashMap<>();

    /* JADX INFO: renamed from: e */
    public AbstractC25712M f7987e = AbstractC25712M.f88414a;

    /* JADX INFO: renamed from: g */
    public long f7989g = -1;

    /* JADX INFO: renamed from: J3.M$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a */
        public final String f7990a;

        /* JADX INFO: renamed from: b */
        public int f7991b;

        /* JADX INFO: renamed from: c */
        public long f7992c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC4999v.b f7993d;

        /* JADX INFO: renamed from: e */
        public boolean f7994e;

        /* JADX INFO: renamed from: f */
        public boolean f7995f;

        public a(String str, int i10, InterfaceC4999v.b bVar) {
            this.f7990a = str;
            this.f7991b = i10;
            this.f7992c = bVar == null ? -1L : bVar.f17041d;
            if (bVar == null || !bVar.m7293b()) {
                return;
            }
            this.f7993d = bVar;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m3926a(InterfaceC2489b.a aVar) {
            InterfaceC4999v.b bVar = aVar.f8043d;
            if (bVar == null) {
                return this.f7991b != aVar.f8042c;
            }
            long j10 = this.f7992c;
            if (j10 == -1) {
                return false;
            }
            if (bVar.f17041d > j10) {
                return true;
            }
            InterfaceC4999v.b bVar2 = this.f7993d;
            if (bVar2 == null) {
                return false;
            }
            AbstractC25712M abstractC25712M = aVar.f8041b;
            int iMo3564b = abstractC25712M.mo3564b(bVar.f17038a);
            int iMo3564b2 = abstractC25712M.mo3564b(bVar2.f17038a);
            if (bVar.f17041d < bVar2.f17041d || iMo3564b < iMo3564b2) {
                return false;
            }
            if (iMo3564b > iMo3564b2) {
                return true;
            }
            boolean zM7293b = bVar.m7293b();
            int i10 = bVar2.f17039b;
            if (!zM7293b) {
                int i11 = bVar.f17042e;
                return i11 == -1 || i11 > i10;
            }
            int i12 = bVar.f17039b;
            if (i12 > i10) {
                return true;
            }
            if (i12 == i10) {
                return bVar.f17040c > bVar2.f17040c;
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m3927b(AbstractC25712M abstractC25712M, AbstractC25712M abstractC25712M2) {
            InterfaceC4999v.b bVar;
            int i10 = this.f7991b;
            if (i10 < abstractC25712M.mo3618o()) {
                C2468M c2468m = C2468M.this;
                abstractC25712M.m32090n(i10, c2468m.f7983a);
                AbstractC25712M.d dVar = c2468m.f7983a;
                int i11 = dVar.f88467o;
                while (true) {
                    if (i11 > dVar.f88468p) {
                        i10 = -1;
                        break;
                    }
                    int iMo3564b = abstractC25712M2.mo3564b(abstractC25712M.mo3570l(i11));
                    if (iMo3564b != -1) {
                        i10 = abstractC25712M2.mo3567f(iMo3564b, c2468m.f7984b, false).f88426c;
                        break;
                    }
                    i11++;
                }
            } else if (i10 >= abstractC25712M2.mo3618o()) {
                i10 = -1;
                break;
            }
            this.f7991b = i10;
            return i10 != -1 && ((bVar = this.f7993d) == null || abstractC25712M2.mo3564b(bVar.f17038a) != -1);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3921a(a aVar) {
        long j10 = aVar.f7992c;
        if (j10 != -1 && aVar.f7994e) {
            this.f7989g = j10;
        }
        this.f7988f = null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final a m3922b(int i10, InterfaceC4999v.b bVar) {
        long j10;
        long j11;
        HashMap<String, a> map = this.f7985c;
        a aVar = null;
        long j12 = Long.MAX_VALUE;
        for (a aVar2 : map.values()) {
            if (aVar2.f7992c == -1 && i10 == aVar2.f7991b && bVar != null) {
                C2468M c2468m = C2468M.this;
                a aVar3 = c2468m.f7985c.get(c2468m.f7988f);
                if (aVar3 != null) {
                    j11 = aVar3.f7992c;
                    if (j11 == -1) {
                        j11 = 1 + c2468m.f7989g;
                    }
                } else {
                    j11 = 1 + c2468m.f7989g;
                }
                long j13 = bVar.f17041d;
                if (j13 >= j11) {
                    aVar2.f7992c = j13;
                }
            }
            InterfaceC4999v.b bVar2 = aVar2.f7993d;
            if (bVar != null) {
                long j14 = bVar.f17041d;
                if (j14 != -1) {
                    if (bVar2 == null) {
                        if (!bVar.m7293b() && j14 == aVar2.f7992c) {
                            j10 = aVar2.f7992c;
                            if (j10 != -1 || j10 < j12) {
                                aVar = aVar2;
                                j12 = j10;
                            } else if (j10 == j12) {
                                int i11 = C0519d0.f1713a;
                                if (aVar.f7993d != null && bVar2 != null) {
                                    aVar = aVar2;
                                }
                            }
                        }
                    } else if (j14 == bVar2.f17041d && bVar.f17039b == bVar2.f17039b && bVar.f17040c == bVar2.f17040c) {
                        j10 = aVar2.f7992c;
                        if (j10 != -1) {
                        }
                        aVar = aVar2;
                        j12 = j10;
                    }
                }
            }
            if (i10 == aVar2.f7991b) {
                j10 = aVar2.f7992c;
                if (j10 != -1) {
                }
                aVar = aVar2;
                j12 = j10;
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = (String) f7981h.get();
        a aVar4 = new a(str, i10, bVar);
        map.put(str, aVar4);
        return aVar4;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized String m3923c(AbstractC25712M abstractC25712M, InterfaceC4999v.b bVar) {
        return m3922b(abstractC25712M.mo3568g(bVar.f17038a, this.f7984b).f88426c, bVar).f7990a;
    }

    /* JADX INFO: renamed from: d */
    public final void m3924d(InterfaceC2489b.a aVar) {
        InterfaceC4999v.b bVar;
        boolean zM32091p = aVar.f8041b.m32091p();
        HashMap<String, a> map = this.f7985c;
        if (zM32091p) {
            String str = this.f7988f;
            if (str != null) {
                a aVar2 = map.get(str);
                aVar2.getClass();
                m3921a(aVar2);
                return;
            }
            return;
        }
        a aVar3 = map.get(this.f7988f);
        int i10 = aVar.f8042c;
        InterfaceC4999v.b bVar2 = aVar.f8043d;
        this.f7988f = m3922b(i10, bVar2).f7990a;
        m3925e(aVar);
        if (bVar2 == null || !bVar2.m7293b()) {
            return;
        }
        long j10 = bVar2.f17041d;
        if (aVar3 != null && aVar3.f7992c == j10 && (bVar = aVar3.f7993d) != null && bVar.f17039b == bVar2.f17039b && bVar.f17040c == bVar2.f17040c) {
            return;
        }
        m3922b(i10, new InterfaceC4999v.b(bVar2.f17038a, j10));
        this.f7986d.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x0014, B:11:0x001c, B:13:0x0028, B:16:0x002f, B:22:0x003a, B:24:0x0046, B:26:0x004c, B:32:0x0057, B:34:0x0063, B:35:0x0067, B:37:0x006c, B:39:0x0072, B:41:0x0089, B:42:0x00b7, B:44:0x00bb, B:45:0x00c2, B:47:0x00cc, B:49:0x00d0, B:51:0x00dd, B:54:0x00e4), top: B:59:0x0001 }] */
    /* JADX INFO: renamed from: e */
    public final synchronized void m3925e(InterfaceC2489b.a aVar) {
        long j10;
        this.f7986d.getClass();
        if (aVar.f8041b.m32091p()) {
            return;
        }
        InterfaceC4999v.b bVar = aVar.f8043d;
        if (bVar != null) {
            long j11 = bVar.f17041d;
            if (j11 != -1) {
                a aVar2 = this.f7985c.get(this.f7988f);
                if (aVar2 != null) {
                    j10 = aVar2.f7992c;
                    if (j10 == -1) {
                        j10 = this.f7989g + 1;
                    }
                } else {
                    j10 = this.f7989g + 1;
                }
                if (j11 < j10) {
                    return;
                }
            }
            a aVar3 = this.f7985c.get(this.f7988f);
            if (aVar3 != null && aVar3.f7992c == -1 && aVar3.f7991b != aVar.f8042c) {
                return;
            }
        }
        a aVarM3922b = m3922b(aVar.f8042c, aVar.f8043d);
        if (this.f7988f == null) {
            this.f7988f = aVarM3922b.f7990a;
        }
        InterfaceC4999v.b bVar2 = aVar.f8043d;
        if (bVar2 != null && bVar2.m7293b()) {
            InterfaceC4999v.b bVar3 = aVar.f8043d;
            a aVarM3922b2 = m3922b(aVar.f8042c, new InterfaceC4999v.b(bVar3.f17038a, bVar3.f17041d, bVar3.f17039b));
            if (!aVarM3922b2.f7994e) {
                aVarM3922b2.f7994e = true;
                aVar.f8041b.mo3568g(aVar.f8043d.f17038a, this.f7984b);
                Math.max(0L, C0519d0.m991e0(this.f7984b.m32095d(aVar.f8043d.f17039b)) + C0519d0.m991e0(this.f7984b.f88428e));
                this.f7986d.getClass();
            }
        }
        if (!aVarM3922b.f7994e) {
            aVarM3922b.f7994e = true;
            this.f7986d.getClass();
        }
        if (aVarM3922b.f7990a.equals(this.f7988f) && !aVarM3922b.f7995f) {
            aVarM3922b.f7995f = true;
            C2473O0 c2473o0 = this.f7986d;
            String str = aVarM3922b.f7990a;
            c2473o0.getClass();
            InterfaceC4999v.b bVar4 = aVar.f8043d;
            if (bVar4 == null || !bVar4.m7293b()) {
                c2473o0.m3941g();
                c2473o0.f8013j = str;
                c2473o0.f8014k = C2453E0.m3862a().setPlayerName("AndroidXMedia3").setPlayerVersion("1.10.1");
                c2473o0.m3942h(aVar.f8041b, aVar.f8043d);
            }
        }
    }
}

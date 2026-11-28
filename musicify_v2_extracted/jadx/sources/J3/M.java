package J3;

import R3.InterfaceC1871v;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final L f7892h = new L();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Random f7893i = new Random();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public O0 f7897d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f7899f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z3.M.d f7894a = new z3.M.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z3.M.b f7895b = new z3.M.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, a> f7896c = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p509z3.M f7898e = p509z3.M.f86495a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f7900g = -1;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f7901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f7903c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final InterfaceC1871v.b f7904d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f7905e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f7906f;

        public a(String str, int i10, InterfaceC1871v.b bVar) {
            this.f7901a = str;
            this.f7902b = i10;
            this.f7903c = bVar == null ? -1L : bVar.f16828d;
            if (bVar == null || !bVar.b()) {
                return;
            }
            this.f7904d = bVar;
        }

        public final boolean a(InterfaceC1328b.a aVar) {
            InterfaceC1871v.b bVar = aVar.f7952d;
            if (bVar == null) {
                return this.f7902b != aVar.f7951c;
            }
            long j10 = this.f7903c;
            if (j10 == -1) {
                return false;
            }
            if (bVar.f16828d > j10) {
                return true;
            }
            InterfaceC1871v.b bVar2 = this.f7904d;
            if (bVar2 == null) {
                return false;
            }
            p509z3.M m10 = aVar.f7950b;
            int iB = m10.b(bVar.f16825a);
            int iB2 = m10.b(bVar2.f16825a);
            if (bVar.f16828d < bVar2.f16828d || iB < iB2) {
                return false;
            }
            if (iB > iB2) {
                return true;
            }
            boolean zB = bVar.b();
            int i10 = bVar2.f16826b;
            if (!zB) {
                int i11 = bVar.f16829e;
                return i11 == -1 || i11 > i10;
            }
            int i12 = bVar.f16826b;
            if (i12 > i10) {
                return true;
            }
            if (i12 == i10) {
                return bVar.f16827c > bVar2.f16827c;
            }
            return false;
        }

        public final boolean b(p509z3.M m10, p509z3.M m11) {
            InterfaceC1871v.b bVar;
            int i10 = this.f7902b;
            if (i10 < m10.o()) {
                M m12 = M.this;
                m10.n(i10, m12.f7894a);
                z3.M.d dVar = m12.f7894a;
                int i11 = dVar.f86545o;
                while (true) {
                    if (i11 > dVar.f86546p) {
                        i10 = -1;
                        break;
                    }
                    int iB = m11.b(m10.l(i11));
                    if (iB != -1) {
                        i10 = m11.f(iB, m12.f7895b, false).f86506c;
                        break;
                    }
                    i11++;
                }
            } else if (i10 >= m11.o()) {
                i10 = -1;
                break;
            }
            this.f7902b = i10;
            return i10 != -1 && ((bVar = this.f7904d) == null || m11.b(bVar.f16825a) != -1);
        }
    }

    public final void a(a aVar) {
        long j10 = aVar.f7903c;
        if (j10 != -1 && aVar.f7905e) {
            this.f7900g = j10;
        }
        this.f7899f = null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final a b(int i10, InterfaceC1871v.b bVar) {
        long j10;
        long j11;
        HashMap<String, a> map = this.f7896c;
        a aVar = null;
        long j12 = Long.MAX_VALUE;
        for (a aVar2 : map.values()) {
            if (aVar2.f7903c == -1 && i10 == aVar2.f7902b && bVar != null) {
                M m10 = M.this;
                a aVar3 = m10.f7896c.get(m10.f7899f);
                if (aVar3 != null) {
                    j11 = aVar3.f7903c;
                    if (j11 == -1) {
                        j11 = 1 + m10.f7900g;
                    }
                } else {
                    j11 = 1 + m10.f7900g;
                }
                long j13 = bVar.f16828d;
                if (j13 >= j11) {
                    aVar2.f7903c = j13;
                }
            }
            InterfaceC1871v.b bVar2 = aVar2.f7904d;
            if (bVar != null) {
                long j14 = bVar.f16828d;
                if (j14 != -1) {
                    if (bVar2 == null) {
                        if (!bVar.b() && j14 == aVar2.f7903c) {
                            j10 = aVar2.f7903c;
                            if (j10 != -1 || j10 < j12) {
                                aVar = aVar2;
                                j12 = j10;
                            } else if (j10 == j12) {
                                int i11 = C3.d0.f1720a;
                                if (aVar.f7904d != null && bVar2 != null) {
                                    aVar = aVar2;
                                }
                            }
                        }
                    } else if (j14 == bVar2.f16828d && bVar.f16826b == bVar2.f16826b && bVar.f16827c == bVar2.f16827c) {
                        j10 = aVar2.f7903c;
                        if (j10 != -1) {
                        }
                        aVar = aVar2;
                        j12 = j10;
                    }
                }
            }
            if (i10 == aVar2.f7902b) {
                j10 = aVar2.f7903c;
                if (j10 != -1) {
                }
                aVar = aVar2;
                j12 = j10;
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = (String) f7892h.get();
        a aVar4 = new a(str, i10, bVar);
        map.put(str, aVar4);
        return aVar4;
    }

    public final synchronized String c(p509z3.M m10, InterfaceC1871v.b bVar) {
        return b(m10.g(bVar.f16825a, this.f7895b).f86506c, bVar).f7901a;
    }

    public final void d(InterfaceC1328b.a aVar) {
        InterfaceC1871v.b bVar;
        boolean zP = aVar.f7950b.p();
        HashMap<String, a> map = this.f7896c;
        if (zP) {
            String str = this.f7899f;
            if (str != null) {
                a aVar2 = map.get(str);
                aVar2.getClass();
                a(aVar2);
                return;
            }
            return;
        }
        a aVar3 = map.get(this.f7899f);
        int i10 = aVar.f7951c;
        InterfaceC1871v.b bVar2 = aVar.f7952d;
        this.f7899f = b(i10, bVar2).f7901a;
        e(aVar);
        if (bVar2 == null || !bVar2.b()) {
            return;
        }
        long j10 = bVar2.f16828d;
        if (aVar3 != null && aVar3.f7903c == j10 && (bVar = aVar3.f7904d) != null && bVar.f16826b == bVar2.f16826b && bVar.f16827c == bVar2.f16827c) {
            return;
        }
        b(i10, new InterfaceC1871v.b(bVar2.f16825a, j10));
        this.f7897d.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x0014, B:11:0x001c, B:13:0x0028, B:16:0x002f, B:22:0x003a, B:24:0x0046, B:26:0x004c, B:32:0x0057, B:34:0x0063, B:35:0x0067, B:37:0x006c, B:39:0x0072, B:41:0x0089, B:42:0x00b7, B:44:0x00bb, B:45:0x00c2, B:47:0x00cc, B:49:0x00d0, B:51:0x00dd, B:54:0x00e4), top: B:59:0x0001 }] */
    public final synchronized void e(InterfaceC1328b.a aVar) {
        long j10;
        this.f7897d.getClass();
        if (aVar.f7950b.p()) {
            return;
        }
        InterfaceC1871v.b bVar = aVar.f7952d;
        if (bVar != null) {
            long j11 = bVar.f16828d;
            if (j11 != -1) {
                a aVar2 = this.f7896c.get(this.f7899f);
                if (aVar2 != null) {
                    j10 = aVar2.f7903c;
                    if (j10 == -1) {
                        j10 = this.f7900g + 1;
                    }
                } else {
                    j10 = this.f7900g + 1;
                }
                if (j11 < j10) {
                    return;
                }
            }
            a aVar3 = this.f7896c.get(this.f7899f);
            if (aVar3 != null && aVar3.f7903c == -1 && aVar3.f7902b != aVar.f7951c) {
                return;
            }
        }
        a aVarB = b(aVar.f7951c, aVar.f7952d);
        if (this.f7899f == null) {
            this.f7899f = aVarB.f7901a;
        }
        InterfaceC1871v.b bVar2 = aVar.f7952d;
        if (bVar2 != null && bVar2.b()) {
            InterfaceC1871v.b bVar3 = aVar.f7952d;
            a aVarB2 = b(aVar.f7951c, new InterfaceC1871v.b(bVar3.f16825a, bVar3.f16828d, bVar3.f16826b));
            if (!aVarB2.f7905e) {
                aVarB2.f7905e = true;
                aVar.f7950b.g(aVar.f7952d.f16825a, this.f7895b);
                Math.max(0L, C3.d0.e0(this.f7895b.d(aVar.f7952d.f16826b)) + C3.d0.e0(this.f7895b.f86508e));
                this.f7897d.getClass();
            }
        }
        if (!aVarB.f7905e) {
            aVarB.f7905e = true;
            this.f7897d.getClass();
        }
        if (aVarB.f7901a.equals(this.f7899f) && !aVarB.f7906f) {
            aVarB.f7906f = true;
            O0 o10 = this.f7897d;
            String str = aVarB.f7901a;
            o10.getClass();
            InterfaceC1871v.b bVar4 = aVar.f7952d;
            if (bVar4 == null || !bVar4.b()) {
                o10.g();
                o10.f7924j = str;
                o10.f7925k = E0.a().setPlayerName("AndroidXMedia3").setPlayerVersion("1.10.1");
                o10.h(aVar.f7950b, aVar.f7952d);
            }
        }
    }
}

package p984z0;

import bi.C10085x;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p016Ag.C0134b;
import p087E.C0911a;
import p108F.C1174A;
import p108F.C1175B;
import p108F.C1176C;
import p108F.C1181H;
import p108F.C1219n;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.o1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25609o1 {

    /* JADX INFO: renamed from: a */
    public final C25600l1 f87998a;

    /* JADX INFO: renamed from: b */
    public int[] f87999b;

    /* JADX INFO: renamed from: c */
    public Object[] f88000c;

    /* JADX INFO: renamed from: d */
    public ArrayList<C25565a> f88001d;

    /* JADX INFO: renamed from: e */
    public HashMap<C25565a, C25566a0> f88002e;

    /* JADX INFO: renamed from: f */
    public C1175B<C1176C> f88003f;

    /* JADX INFO: renamed from: g */
    public int f88004g;

    /* JADX INFO: renamed from: h */
    public int f88005h;

    /* JADX INFO: renamed from: i */
    public int f88006i;

    /* JADX INFO: renamed from: j */
    public int f88007j;

    /* JADX INFO: renamed from: k */
    public int f88008k;

    /* JADX INFO: renamed from: l */
    public int f88009l;

    /* JADX INFO: renamed from: m */
    public int f88010m;

    /* JADX INFO: renamed from: n */
    public int f88011n;

    /* JADX INFO: renamed from: o */
    public int f88012o;

    /* JADX INFO: renamed from: p */
    public final C0134b f88013p;

    /* JADX INFO: renamed from: q */
    public final C0134b f88014q;

    /* JADX INFO: renamed from: r */
    public final C0134b f88015r;

    /* JADX INFO: renamed from: s */
    public C1175B<C1181H<Object>> f88016s;

    /* JADX INFO: renamed from: t */
    public int f88017t;

    /* JADX INFO: renamed from: u */
    public int f88018u;

    /* JADX INFO: renamed from: v */
    public int f88019v;

    /* JADX INFO: renamed from: w */
    public boolean f88020w;

    /* JADX INFO: renamed from: x */
    public C1174A f88021x;

    /* JADX INFO: renamed from: z0.o1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX INFO: renamed from: a */
        public static List m31895a(C25609o1 c25609o1, int i10, C25609o1 c25609o2, boolean z10, boolean z11, boolean z12) {
            List list;
            List list2;
            boolean zM31857K;
            List list3;
            int i11;
            C25565a c25565aM31866T;
            List list4;
            int iM31890u = c25609o1.m31890u(i10);
            int i12 = i10 + iM31890u;
            int iM31876f = c25609o1.m31876f(i10);
            int iM31876f2 = c25609o1.m31876f(i12);
            int i13 = iM31876f2 - iM31876f;
            boolean z13 = i10 >= 0 && (c25609o1.f87999b[(c25609o1.m31887r(i10) * 5) + 1] & 201326592) != 0;
            c25609o2.m31892w(iM31890u);
            c25609o2.m31893x(i13, c25609o2.f88017t);
            if (c25609o1.f88004g < i12) {
                c25609o1.m31848B(i12);
            }
            if (c25609o1.f88008k < iM31876f2) {
                c25609o1.m31849C(iM31876f2, i12);
            }
            int[] iArr = c25609o2.f87999b;
            int i14 = c25609o2.f88017t;
            int i15 = i14 * 5;
            C20236f0.m26724f(i15, i10 * 5, i12 * 5, c25609o1.f87999b, iArr);
            Object[] objArr = c25609o2.f88000c;
            int i16 = c25609o2.f88006i;
            System.arraycopy(c25609o1.f88000c, iM31876f, objArr, i16, i13);
            int i17 = c25609o2.f88019v;
            iArr[i15 + 2] = i17;
            int i18 = i14 - i10;
            int i19 = i14 + iM31890u;
            int iM31877g = i16 - c25609o2.m31877g(i14, iArr);
            int i20 = c25609o2.f88010m;
            int i21 = c25609o2.f88009l;
            int length = objArr.length;
            boolean z14 = z13;
            int i22 = i20;
            int i23 = i14;
            while (i23 < i19) {
                if (i23 != i14) {
                    int i24 = (i23 * 5) + 2;
                    iArr[i24] = iArr[i24] + i18;
                }
                int[] iArr2 = iArr;
                iArr2[(i23 * 5) + 4] = C25609o1.m31845i(c25609o2.m31877g(i23, iArr) + iM31877g, i22 < i23 ? 0 : c25609o2.f88008k, i21, length);
                if (i23 == i22) {
                    i22++;
                }
                i23++;
                i14 = i14;
                iArr = iArr2;
            }
            int[] iArr3 = iArr;
            c25609o2.f88010m = i22;
            int iM31838b = C25606n1.m31838b(c25609o1.f88001d, i10, c25609o1.m31885p());
            int iM31838b2 = C25606n1.m31838b(c25609o1.f88001d, i12, c25609o1.m31885p());
            if (iM31838b < iM31838b2) {
                ArrayList<C25565a> arrayList = c25609o1.f88001d;
                ArrayList arrayList2 = new ArrayList(iM31838b2 - iM31838b);
                for (int i25 = iM31838b; i25 < iM31838b2; i25++) {
                    C25565a c25565a = arrayList.get(i25);
                    c25565a.f87904a += i18;
                    arrayList2.add(c25565a);
                }
                c25609o2.f88001d.addAll(C25606n1.m31838b(c25609o2.f88001d, c25609o2.f88017t, c25609o2.m31885p()), arrayList2);
                arrayList.subList(iM31838b, iM31838b2).clear();
                list = arrayList2;
            } else {
                list = C10085x.f36819a;
            }
            List list5 = list;
            if (!list5.isEmpty()) {
                HashMap<C25565a, C25566a0> map = c25609o1.f88002e;
                HashMap<C25565a, C25566a0> map2 = c25609o2.f88002e;
                if (map != null && map2 != null) {
                    int size = list5.size();
                    for (int i26 = 0; i26 < size; i26++) {
                        C25565a c25565a2 = (C25565a) list.get(i26);
                        C25566a0 c25566a0 = map.get(c25565a2);
                        if (c25566a0 != null) {
                            map.remove(c25565a2);
                            map2.put(c25565a2, c25566a0);
                        }
                    }
                }
            }
            int i27 = c25609o2.f88019v;
            C25566a0 c25566a0M31863Q = c25609o2.m31863Q(i17);
            if (c25566a0M31863Q != null) {
                int i28 = i27 + 1;
                int i29 = c25609o2.f88017t;
                int i30 = -1;
                while (i28 < i29) {
                    i30 = i28;
                    i28 = c25609o2.f87999b[(i28 * 5) + 3] + i28;
                }
                ArrayList<Object> arrayList3 = c25566a0M31863Q.f87905a;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>();
                    c25566a0M31863Q.f87905a = arrayList3;
                }
                if (i30 >= 0 && (c25565aM31866T = c25609o2.m31866T(i30)) != null) {
                    int size2 = arrayList3.size();
                    int i31 = 0;
                    List list6 = list;
                    while (true) {
                        if (i31 >= size2) {
                            list3 = list6;
                            i11 = -1;
                            break;
                        }
                        Object obj = arrayList3.get(i31);
                        if (C19981l.m26521c(obj, c25565aM31866T)) {
                            list4 = list6;
                        } else {
                            list4 = list6;
                            if (!(obj instanceof C25566a0) || !((C25566a0) obj).m31762a(c25565aM31866T)) {
                                i31++;
                                list6 = list4;
                            }
                        }
                        i11 = i31;
                        list3 = list4;
                        break;
                    }
                }
                list3 = list;
                i11 = 0;
                arrayList3.add(i11, c25609o2.m31872b(i29));
                list2 = list3;
            } else {
                list2 = list;
            }
            int iM31853G = c25609o1.m31853G(i10, c25609o1.f87999b);
            if (!z12) {
                zM31857K = false;
            } else if (z10) {
                boolean z15 = iM31853G >= 0;
                if (z15) {
                    c25609o1.m31864R();
                    c25609o1.m31871a(iM31853G - c25609o1.f88017t);
                    c25609o1.m31864R();
                }
                c25609o1.m31871a(i10 - c25609o1.f88017t);
                boolean zM31856J = c25609o1.m31856J();
                if (z15) {
                    c25609o1.m31861O();
                    c25609o1.m31879j();
                    c25609o1.m31861O();
                    c25609o1.m31879j();
                }
                zM31857K = zM31856J;
            } else {
                zM31857K = c25609o1.m31857K(i10, iM31890u);
                c25609o1.m31858L(iM31876f, i13, i10 - 1);
            }
            if (zM31857K) {
                C25628v.m31960a("Unexpectedly removed anchors");
            }
            int i32 = c25609o2.f88012o;
            int i33 = iArr3[i15 + 1];
            c25609o2.f88012o = i32 + ((1073741824 & i33) == 0 ? i33 & 67108863 : 1);
            if (z11) {
                c25609o2.f88017t = i19;
                c25609o2.f88006i = i16 + i13;
            }
            if (z14) {
                c25609o2.m31869W(i17);
            }
            return list2;
        }
    }

    public C25609o1(C25600l1 c25600l1) {
        this.f87998a = c25600l1;
        int[] iArr = c25600l1.f87977a;
        this.f87999b = iArr;
        Object[] objArr = c25600l1.f87979c;
        this.f88000c = objArr;
        this.f88001d = c25600l1.f87985j;
        this.f88002e = c25600l1.f87986k;
        this.f88003f = c25600l1.f87987l;
        int i10 = c25600l1.f87978b;
        this.f88004g = i10;
        this.f88005h = (iArr.length / 5) - i10;
        int i11 = c25600l1.f87980d;
        this.f88008k = i11;
        this.f88009l = objArr.length - i11;
        this.f88010m = i10;
        this.f88013p = new C0134b();
        this.f88014q = new C0134b();
        this.f88015r = new C0134b();
        this.f88018u = i10;
        this.f88019v = -1;
    }

    /* JADX INFO: renamed from: i */
    public static int m31845i(int i10, int i11, int i12, int i13) {
        return i10 > i11 ? -(((i13 - i12) - i10) + 1) : i10;
    }

    /* JADX INFO: renamed from: z */
    public static void m31846z(C25609o1 c25609o1) {
        int i10 = c25609o1.f88019v;
        int iM31887r = c25609o1.m31887r(i10);
        int[] iArr = c25609o1.f87999b;
        int i11 = (iM31887r * 5) + 1;
        int i12 = iArr[i11];
        if ((i12 & 134217728) != 0) {
            return;
        }
        int i13 = (i12 & (-134217729)) | 134217728;
        iArr[i11] = i13;
        if ((67108864 & i13) != 0) {
            return;
        }
        c25609o1.m31869W(c25609o1.m31853G(i10, iArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A */
    public final void m31847A(C25600l1 c25600l1, int i10) {
        if (this.f88011n <= 0) {
            C25628v.m31960a("Check failed");
        }
        boolean z10 = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i10 == 0 && this.f88017t == 0 && this.f87998a.f87978b == 0) {
            int[] iArr = c25600l1.f87977a;
            int i11 = iArr[(i10 * 5) + 3];
            int i12 = c25600l1.f87978b;
            if (i11 == i12) {
                int[] iArr2 = this.f87999b;
                Object[] objArr3 = this.f88000c;
                ArrayList<C25565a> arrayList = this.f88001d;
                HashMap<C25565a, C25566a0> map = this.f88002e;
                C1175B<C1176C> c1175b = this.f88003f;
                Object[] objArr4 = c25600l1.f87979c;
                int i13 = c25600l1.f87980d;
                HashMap<C25565a, C25566a0> map2 = c25600l1.f87986k;
                C1175B<C1176C> c1175b2 = c25600l1.f87987l;
                this.f87999b = iArr;
                this.f88000c = objArr4;
                this.f88001d = c25600l1.f87985j;
                this.f88004g = i12;
                this.f88005h = (iArr.length / 5) - i12;
                this.f88008k = i13;
                this.f88009l = objArr4.length - i13;
                this.f88010m = i12;
                this.f88002e = map2;
                this.f88003f = c1175b2;
                c25600l1.f87977a = iArr2;
                c25600l1.f87978b = objArr2 == true ? 1 : 0;
                c25600l1.f87979c = objArr3;
                c25600l1.f87980d = objArr == true ? 1 : 0;
                c25600l1.f87985j = arrayList;
                c25600l1.f87986k = map;
                c25600l1.f87987l = c1175b;
                return;
            }
        }
        C25609o1 c25609o1M31790g = c25600l1.m31790g();
        try {
            a.m31895a(c25609o1M31790g, i10, this, true, true, false);
            boolean z11 = true;
        } finally {
            c25609o1M31790g.m31875e(z10);
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m31848B(int i10) {
        C25565a c25565a;
        int i11;
        C25565a c25565a2;
        int i12;
        int i13;
        int i14 = this.f88005h;
        int i15 = this.f88004g;
        if (i15 != i10) {
            if (!this.f88001d.isEmpty()) {
                int iM31884o = m31884o() - this.f88005h;
                if (i15 < i10) {
                    for (int iM31838b = C25606n1.m31838b(this.f88001d, i15, iM31884o); iM31838b < this.f88001d.size() && (i12 = (c25565a2 = this.f88001d.get(iM31838b)).f87904a) < 0 && (i13 = i12 + iM31884o) < i10; iM31838b++) {
                        c25565a2.f87904a = i13;
                    }
                } else {
                    for (int iM31838b2 = C25606n1.m31838b(this.f88001d, i10, iM31884o); iM31838b2 < this.f88001d.size() && (i11 = (c25565a = this.f88001d.get(iM31838b2)).f87904a) >= 0; iM31838b2++) {
                        c25565a.f87904a = -(iM31884o - i11);
                    }
                }
            }
            if (i14 > 0) {
                int[] iArr = this.f87999b;
                int i16 = i10 * 5;
                int i17 = i14 * 5;
                int i18 = i15 * 5;
                if (i10 < i15) {
                    C20236f0.m26724f(i17 + i16, i16, i18, iArr, iArr);
                } else {
                    C20236f0.m26724f(i18, i18 + i17, i16 + i17, iArr, iArr);
                }
            }
            if (i10 < i15) {
                i15 = i10 + i14;
            }
            int iM31884o2 = m31884o();
            if (i15 >= iM31884o2) {
                C25628v.m31960a("Check failed");
            }
            while (i15 < iM31884o2) {
                int i19 = (i15 * 5) + 2;
                int i20 = this.f87999b[i19];
                int iM31885p = i20 > -2 ? i20 : (m31885p() + i20) - (-2);
                if (iM31885p >= i10) {
                    iM31885p = -((m31885p() - iM31885p) - (-2));
                }
                if (iM31885p != i20) {
                    this.f87999b[i19] = iM31885p;
                }
                i15++;
                if (i15 == i10) {
                    i15 += i14;
                }
            }
        }
        this.f88004g = i10;
    }

    /* JADX INFO: renamed from: C */
    public final void m31849C(int i10, int i11) {
        int i12 = this.f88009l;
        int i13 = this.f88008k;
        int i14 = this.f88010m;
        if (i13 != i10) {
            Object[] objArr = this.f88000c;
            if (i10 < i13) {
                System.arraycopy(objArr, i10, objArr, i10 + i12, i13 - i10);
            } else {
                int i15 = i13 + i12;
                System.arraycopy(objArr, i15, objArr, i13, (i10 + i12) - i15);
            }
        }
        int iMin = Math.min(i11 + 1, m31885p());
        if (i14 != iMin) {
            int length = this.f88000c.length - i12;
            if (iMin < i14) {
                int iM31887r = m31887r(iMin);
                int iM31887r2 = m31887r(i14);
                int i16 = this.f88004g;
                while (iM31887r < iM31887r2) {
                    int i17 = (iM31887r * 5) + 4;
                    int i18 = this.f87999b[i17];
                    if (!(i18 >= 0)) {
                        C25628v.m31960a("Unexpected anchor value, expected a positive anchor");
                    }
                    this.f87999b[i17] = -((length - i18) + 1);
                    iM31887r++;
                    if (iM31887r == i16) {
                        iM31887r += this.f88005h;
                    }
                }
            } else {
                int iM31887r3 = m31887r(i14);
                int iM31887r4 = m31887r(iMin);
                while (iM31887r3 < iM31887r4) {
                    int i19 = (iM31887r3 * 5) + 4;
                    int i20 = this.f87999b[i19];
                    if (!(i20 < 0)) {
                        C25628v.m31960a("Unexpected anchor value, expected a negative anchor");
                    }
                    this.f87999b[i19] = i20 + length + 1;
                    iM31887r3++;
                    if (iM31887r3 == this.f88004g) {
                        iM31887r3 += this.f88005h;
                    }
                }
            }
            this.f88010m = iMin;
        }
        this.f88008k = i10;
    }

    /* JADX INFO: renamed from: D */
    public final List m31850D(C25565a c25565a, C25609o1 c25609o1) {
        if (!(c25609o1.f88011n > 0)) {
            C25628v.m31960a("Check failed");
        }
        if (this.f88011n != 0) {
            C25628v.m31960a("Check failed");
        }
        if (!c25565a.m31761a()) {
            C25628v.m31960a("Check failed");
        }
        int iM31873c = m31873c(c25565a) + 1;
        int i10 = this.f88017t;
        if (i10 > iM31873c || iM31873c >= this.f88018u) {
            C25628v.m31960a("Check failed");
        }
        int iM31853G = m31853G(iM31873c, this.f87999b);
        int iM31890u = m31890u(iM31873c);
        int iM31852F = m31894y(iM31873c) ? 1 : m31852F(iM31873c);
        List listM31895a = a.m31895a(this, iM31873c, c25609o1, false, false, true);
        m31869W(iM31853G);
        boolean z10 = iM31852F > 0;
        while (iM31853G >= i10) {
            int iM31887r = m31887r(iM31853G);
            int[] iArr = this.f87999b;
            int i11 = iM31887r * 5;
            int i12 = i11 + 3;
            iArr[i12] = iArr[i12] - iM31890u;
            if (z10) {
                int i13 = iArr[i11 + 1];
                if ((1073741824 & i13) != 0) {
                    z10 = false;
                } else {
                    C25606n1.m31840d(iM31887r, (i13 & 67108863) - iM31852F, iArr);
                }
            }
            iM31853G = m31853G(iM31853G, this.f87999b);
        }
        if (z10) {
            if (this.f88012o < iM31852F) {
                C25628v.m31960a("Check failed");
            }
            this.f88012o -= iM31852F;
        }
        return listM31895a;
    }

    /* JADX INFO: renamed from: E */
    public final Object m31851E(int i10) {
        int iM31887r = m31887r(i10);
        int[] iArr = this.f87999b;
        if ((iArr[(iM31887r * 5) + 1] & C16311C.BUFFER_FLAG_ENCRYPTED) != 0) {
            return this.f88000c[m31878h(m31877g(iM31887r, iArr))];
        }
        return null;
    }

    /* JADX INFO: renamed from: F */
    public final int m31852F(int i10) {
        return this.f87999b[(m31887r(i10) * 5) + 1] & 67108863;
    }

    /* JADX INFO: renamed from: G */
    public final int m31853G(int i10, int[] iArr) {
        int i11 = iArr[(m31887r(i10) * 5) + 2];
        return i11 > -2 ? i11 : (m31885p() + i11) - (-2);
    }

    /* JADX INFO: renamed from: H */
    public final Object m31854H(Object obj) {
        if (this.f88011n > 0) {
            m31893x(1, this.f88019v);
        }
        Object[] objArr = this.f88000c;
        int i10 = this.f88006i;
        this.f88006i = i10 + 1;
        Object obj2 = objArr[m31878h(i10)];
        if (this.f88006i > this.f88007j) {
            C25628v.m31960a("Writing to an invalid slot");
        }
        this.f88000c[m31878h(this.f88006i - 1)] = obj;
        return obj2;
    }

    /* JADX INFO: renamed from: I */
    public final void m31855I() {
        int i10;
        C1174A c1174a = this.f88021x;
        if (c1174a != null) {
            while (c1174a.f3647b != 0) {
                int iM31697b = C25537L0.m31697b(c1174a);
                int iM31887r = m31887r(iM31697b);
                int iM31890u = iM31697b + 1;
                int iM31890u2 = m31890u(iM31697b) + iM31697b;
                while (true) {
                    if (iM31890u >= iM31890u2) {
                        i10 = 0;
                        break;
                    } else {
                        if ((this.f87999b[(m31887r(iM31890u) * 5) + 1] & 201326592) != 0) {
                            i10 = 1;
                            break;
                        }
                        iM31890u += m31890u(iM31890u);
                    }
                }
                int[] iArr = this.f87999b;
                int i11 = (iM31887r * 5) + 1;
                int i12 = iArr[i11];
                if (((67108864 & i12) == 0 ? 0 : 1) != i10) {
                    iArr[i11] = (i10 << 26) | ((-67108865) & i12);
                    int iM31853G = m31853G(iM31697b, iArr);
                    if (iM31853G >= 0) {
                        C25537L0.m31696a(c1174a, iM31853G);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final boolean m31856J() {
        C25565a c25565aM31866T;
        if (!(this.f88011n == 0)) {
            C25628v.m31960a("Cannot remove group while inserting");
        }
        int i10 = this.f88017t;
        int i11 = this.f88006i;
        int iM31877g = m31877g(m31887r(i10), this.f87999b);
        int iM31860N = m31860N();
        C25566a0 c25566a0M31863Q = m31863Q(this.f88019v);
        if (c25566a0M31863Q != null && (c25565aM31866T = m31866T(i10)) != null) {
            c25566a0M31863Q.m31764c(c25565aM31866T);
        }
        C1174A c1174a = this.f88021x;
        if (c1174a != null) {
            while (true) {
                int i12 = c1174a.f3647b;
                if (i12 == 0) {
                    break;
                }
                if (i12 == 0) {
                    C0911a.m1581n("IntList is empty.");
                    throw null;
                }
                if (c1174a.f3646a[0] < i10) {
                    break;
                }
                C25537L0.m31697b(c1174a);
            }
        }
        boolean zM31857K = m31857K(i10, this.f88017t - i10);
        m31858L(iM31877g, this.f88006i - iM31877g, i10 - 1);
        this.f88017t = i10;
        this.f88006i = i11;
        this.f88012o -= iM31860N;
        return zM31857K;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m31857K(int i10, int i11) {
        boolean z10 = false;
        if (i11 > 0) {
            ArrayList<C25565a> arrayList = this.f88001d;
            m31848B(i10);
            if (!arrayList.isEmpty()) {
                HashMap<C25565a, C25566a0> map = this.f88002e;
                int i12 = i10 + i11;
                int iM31838b = C25606n1.m31838b(this.f88001d, i12, m31884o() - this.f88005h);
                if (iM31838b >= this.f88001d.size()) {
                    iM31838b--;
                }
                int i13 = iM31838b + 1;
                int i14 = 0;
                while (iM31838b >= 0) {
                    C25565a c25565a = this.f88001d.get(iM31838b);
                    int iM31873c = m31873c(c25565a);
                    if (iM31873c < i10) {
                        break;
                    }
                    if (iM31873c < i12) {
                        c25565a.f87904a = Integer.MIN_VALUE;
                        if (map != null) {
                            map.remove(c25565a);
                        }
                        if (i14 == 0) {
                            i14 = iM31838b + 1;
                        }
                        i13 = iM31838b;
                    }
                    iM31838b--;
                }
                z10 = i13 < i14;
                if (z10) {
                    this.f88001d.subList(i13, i14).clear();
                }
            }
            this.f88004g = i10;
            this.f88005h += i11;
            int i15 = this.f88010m;
            if (i15 > i10) {
                this.f88010m = Math.max(i10, i15 - i11);
            }
            int i16 = this.f88018u;
            if (i16 >= this.f88004g) {
                this.f88018u = i16 - i11;
            }
            int i17 = this.f88019v;
            if (i17 >= 0 && (this.f87999b[(m31887r(i17) * 5) + 1] & 67108864) != 0) {
                m31869W(i17);
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: L */
    public final void m31858L(int i10, int i11, int i12) {
        if (i11 > 0) {
            int i13 = this.f88009l;
            int i14 = i10 + i11;
            m31849C(i14, i12);
            this.f88008k = i10;
            this.f88009l = i13 + i11;
            Arrays.fill(this.f88000c, i10, i14, (Object) null);
            int i15 = this.f88007j;
            if (i15 >= i10) {
                this.f88007j = i15 - i11;
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public final Object m31859M(int i10, int i11, Object obj) {
        int iM31862P = m31862P(m31887r(i10), this.f87999b);
        int iM31877g = m31877g(m31887r(i10 + 1), this.f87999b);
        int i12 = iM31862P + i11;
        if (i12 < iM31862P || i12 >= iM31877g) {
            C25628v.m31960a("Write to an invalid slot index " + i11 + " for group " + i10);
        }
        int iM31878h = m31878h(i12);
        Object[] objArr = this.f88000c;
        Object obj2 = objArr[iM31878h];
        objArr[iM31878h] = obj;
        return obj2;
    }

    /* JADX INFO: renamed from: N */
    public final int m31860N() {
        int iM31887r = m31887r(this.f88017t);
        int iM31837a = C25606n1.m31837a(iM31887r, this.f87999b) + this.f88017t;
        this.f88017t = iM31837a;
        this.f88006i = m31877g(m31887r(iM31837a), this.f87999b);
        int i10 = this.f87999b[(iM31887r * 5) + 1];
        if ((1073741824 & i10) != 0) {
            return 1;
        }
        return i10 & 67108863;
    }

    /* JADX INFO: renamed from: O */
    public final void m31861O() {
        int i10 = this.f88018u;
        this.f88017t = i10;
        this.f88006i = m31877g(m31887r(i10), this.f87999b);
    }

    /* JADX INFO: renamed from: P */
    public final int m31862P(int i10, int[] iArr) {
        if (i10 >= m31884o()) {
            return this.f88000c.length - this.f88009l;
        }
        int iM31839c = C25606n1.m31839c(i10, iArr);
        return iM31839c < 0 ? (this.f88000c.length - this.f88009l) + iM31839c + 1 : iM31839c;
    }

    /* JADX INFO: renamed from: Q */
    public final C25566a0 m31863Q(int i10) {
        C25565a c25565aM31866T;
        HashMap<C25565a, C25566a0> map = this.f88002e;
        if (map == null || (c25565aM31866T = m31866T(i10)) == null) {
            return null;
        }
        return map.get(c25565aM31866T);
    }

    /* JADX INFO: renamed from: R */
    public final void m31864R() {
        if (this.f88011n != 0) {
            C25628v.m31960a("Key must be supplied when inserting");
        }
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        m31865S(0, c26305a, c26305a, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S */
    public final void m31865S(int i10, Object obj, Object obj2, boolean z10) {
        int i11;
        C25566a0 c25566a0M31863Q;
        int i12 = this.f88019v;
        Object[] objArr = this.f88011n > 0;
        this.f88015r.m312c(this.f88012o);
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objArr == true) {
            int i13 = this.f88017t;
            int iM31877g = m31877g(m31887r(i13), this.f87999b);
            m31892w(1);
            this.f88006i = iM31877g;
            this.f88007j = iM31877g;
            int iM31887r = m31887r(i13);
            int i14 = obj != c26305a ? 1 : 0;
            int i15 = (z10 || obj2 == c26305a) ? 0 : 1;
            int iM31845i = m31845i(iM31877g, this.f88008k, this.f88009l, this.f88000c.length);
            if (iM31845i >= 0 && this.f88010m < i13) {
                iM31845i = -(((this.f88000c.length - this.f88009l) - iM31845i) + 1);
            }
            int[] iArr = this.f87999b;
            int i16 = this.f88019v;
            int i17 = iM31887r * 5;
            iArr[i17] = i10;
            iArr[i17 + 1] = ((z10 ? 1 : 0) << 30) | (i14 << 29) | (i15 << 28);
            iArr[i17 + 2] = i16;
            iArr[i17 + 3] = 0;
            iArr[i17 + 4] = iM31845i;
            int i18 = (z10 ? 1 : 0) + i14 + i15;
            if (i18 > 0) {
                m31893x(i18, i13);
                Object[] objArr2 = this.f88000c;
                int i19 = this.f88006i;
                if (z10) {
                    objArr2[i19] = obj2;
                    i19++;
                }
                if (i14 != 0) {
                    objArr2[i19] = obj;
                    i19++;
                }
                if (i15 != 0) {
                    objArr2[i19] = obj2;
                    i19++;
                }
                this.f88006i = i19;
            }
            this.f88012o = 0;
            i11 = i13 + 1;
            this.f88019v = i13;
            this.f88017t = i11;
            if (i12 >= 0 && (c25566a0M31863Q = m31863Q(i12)) != null) {
                C25566a0 c25566a0M31763b = c25566a0M31863Q.m31763b();
                C25565a c25565aM31872b = m31872b(i13);
                ArrayList<Object> arrayList = c25566a0M31763b.f87905a;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                c25566a0M31763b.f87905a = arrayList;
                arrayList.add(c25565aM31872b);
            }
        } else {
            this.f88013p.m312c(i12);
            this.f88014q.m312c((m31884o() - this.f88005h) - this.f88018u);
            int i20 = this.f88017t;
            int iM31887r2 = m31887r(i20);
            if (!C19981l.m26521c(obj2, c26305a)) {
                if (z10) {
                    m31870X(this.f88017t, obj2);
                } else {
                    m31868V(obj2);
                }
            }
            this.f88006i = m31862P(iM31887r2, this.f87999b);
            this.f88007j = m31877g(m31887r(this.f88017t + 1), this.f87999b);
            int[] iArr2 = this.f87999b;
            int i21 = iM31887r2 * 5;
            this.f88012o = iArr2[i21 + 1] & 67108863;
            this.f88019v = i20;
            this.f88017t = i20 + 1;
            i11 = i20 + iArr2[i21 + 3];
        }
        this.f88018u = i11;
    }

    /* JADX INFO: renamed from: T */
    public final C25565a m31866T(int i10) {
        ArrayList<C25565a> arrayList;
        int iM31841e;
        if (i10 < 0 || i10 >= m31885p() || (iM31841e = C25606n1.m31841e((arrayList = this.f88001d), i10, m31885p())) < 0) {
            return null;
        }
        return arrayList.get(iM31841e);
    }

    /* JADX INFO: renamed from: U */
    public final void m31867U(Object obj) {
        if (this.f88011n <= 0 || this.f88006i == this.f88008k) {
            m31854H(obj);
            return;
        }
        C1175B<C1181H<Object>> c1175b = this.f88016s;
        if (c1175b == null) {
            c1175b = new C1175B<>();
        }
        this.f88016s = c1175b;
        int i10 = this.f88019v;
        C1181H<Object> c1181hM2118b = c1175b.m2118b(i10);
        if (c1181hM2118b == null) {
            c1181hM2118b = new C1181H<>((Object) null);
            c1175b.m2002i(i10, c1181hM2118b);
        }
        c1181hM2118b.m2024g(obj);
    }

    /* JADX INFO: renamed from: V */
    public final void m31868V(Object obj) {
        int iM31887r = m31887r(this.f88017t);
        int i10 = (iM31887r * 5) + 1;
        if ((this.f87999b[i10] & 268435456) == 0) {
            C25628v.m31960a("Updating the data of a group that was not created with a data slot");
        }
        Object[] objArr = this.f88000c;
        int[] iArr = this.f87999b;
        objArr[m31878h(Integer.bitCount(iArr[i10] >> 29) + m31877g(iM31887r, iArr))] = obj;
    }

    /* JADX INFO: renamed from: W */
    public final void m31869W(int i10) {
        if (i10 >= 0) {
            C1174A c1174a = this.f88021x;
            if (c1174a == null) {
                c1174a = new C1174A();
                this.f88021x = c1174a;
            }
            C25537L0.m31696a(c1174a, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: X */
    public final void m31870X(int i10, Object obj) {
        boolean z10;
        int iM31887r = m31887r(i10);
        int[] iArr = this.f87999b;
        if (iM31887r < iArr.length) {
            z10 = (iArr[(iM31887r * 5) + 1] & C16311C.BUFFER_FLAG_ENCRYPTED) != 0;
        }
        if (!z10) {
            C25628v.m31960a("Updating the node of a group at " + i10 + " that was not created with as a node group");
        }
        this.f88000c[m31878h(m31877g(iM31887r, this.f87999b))] = obj;
    }

    /* JADX INFO: renamed from: a */
    public final void m31871a(int i10) {
        boolean z10 = false;
        if (!(i10 >= 0)) {
            C25628v.m31960a("Cannot seek backwards");
        }
        if (!(this.f88011n <= 0)) {
            C25535K0.m31695b("Cannot call seek() while inserting");
        }
        if (i10 == 0) {
            return;
        }
        int i11 = this.f88017t + i10;
        if (i11 >= this.f88019v && i11 <= this.f88018u) {
            z10 = true;
        }
        if (!z10) {
            C25628v.m31960a("Cannot seek outside the current group (" + this.f88019v + '-' + this.f88018u + ')');
        }
        this.f88017t = i11;
        int iM31877g = m31877g(m31887r(i11), this.f87999b);
        this.f88006i = iM31877g;
        this.f88007j = iM31877g;
    }

    /* JADX INFO: renamed from: b */
    public final C25565a m31872b(int i10) {
        ArrayList<C25565a> arrayList = this.f88001d;
        int iM31841e = C25606n1.m31841e(arrayList, i10, m31885p());
        if (iM31841e >= 0) {
            return arrayList.get(iM31841e);
        }
        if (i10 > this.f88004g) {
            i10 = -(m31885p() - i10);
        }
        C25565a c25565a = new C25565a(i10);
        arrayList.add(-(iM31841e + 1), c25565a);
        return c25565a;
    }

    /* JADX INFO: renamed from: c */
    public final int m31873c(C25565a c25565a) {
        int i10 = c25565a.f87904a;
        return i10 < 0 ? m31885p() + i10 : i10;
    }

    /* JADX INFO: renamed from: d */
    public final void m31874d() {
        int i10 = this.f88011n;
        this.f88011n = i10 + 1;
        if (i10 == 0) {
            this.f88014q.m312c((m31884o() - this.f88005h) - this.f88018u);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m31875e(boolean z10) {
        this.f88020w = true;
        if (z10 && this.f88013p.f461a == 0) {
            m31848B(m31885p());
            m31849C(this.f88000c.length - this.f88009l, this.f88004g);
            int i10 = this.f88008k;
            Arrays.fill(this.f88000c, i10, this.f88009l + i10, (Object) null);
            m31855I();
        }
        int[] iArr = this.f87999b;
        int i11 = this.f88004g;
        Object[] objArr = this.f88000c;
        int i12 = this.f88008k;
        ArrayList<C25565a> arrayList = this.f88001d;
        HashMap<C25565a, C25566a0> map = this.f88002e;
        C1175B<C1176C> c1175b = this.f88003f;
        C25600l1 c25600l1 = this.f87998a;
        c25600l1.getClass();
        if (!c25600l1.f87983g) {
            C25535K0.m31694a("Unexpected writer close()");
        }
        c25600l1.f87983g = false;
        c25600l1.f87977a = iArr;
        c25600l1.f87978b = i11;
        c25600l1.f87979c = objArr;
        c25600l1.f87980d = i12;
        c25600l1.f87985j = arrayList;
        c25600l1.f87986k = map;
        c25600l1.f87987l = c1175b;
    }

    /* JADX INFO: renamed from: f */
    public final int m31876f(int i10) {
        return m31877g(m31887r(i10), this.f87999b);
    }

    /* JADX INFO: renamed from: g */
    public final int m31877g(int i10, int[] iArr) {
        if (i10 >= m31884o()) {
            return this.f88000c.length - this.f88009l;
        }
        int i11 = iArr[(i10 * 5) + 4];
        return i11 < 0 ? (this.f88000c.length - this.f88009l) + i11 + 1 : i11;
    }

    /* JADX INFO: renamed from: h */
    public final int m31878h(int i10) {
        return (this.f88009l * (i10 < this.f88008k ? 0 : 1)) + i10;
    }

    /* JADX INFO: renamed from: j */
    public final void m31879j() {
        C1181H<Object> c1181hM2118b;
        boolean z10 = this.f88011n > 0;
        int i10 = this.f88017t;
        int i11 = this.f88018u;
        int i12 = this.f88019v;
        int iM31887r = m31887r(i12);
        int i13 = this.f88012o;
        int i14 = i10 - i12;
        int i15 = iM31887r * 5;
        int i16 = i15 + 1;
        boolean z11 = (this.f87999b[i16] & C16311C.BUFFER_FLAG_ENCRYPTED) != 0;
        C0134b c0134b = this.f88015r;
        if (z10) {
            C1175B<C1181H<Object>> c1175b = this.f88016s;
            if (c1175b != null && (c1181hM2118b = c1175b.m2118b(i12)) != null) {
                Object[] objArr = c1181hM2118b.f3536a;
                int i17 = c1181hM2118b.f3537b;
                for (int i18 = 0; i18 < i17; i18++) {
                    m31854H(objArr[i18]);
                }
                c1175b.m2000g(i12);
            }
            int[] iArr = this.f87999b;
            iArr[i15 + 3] = i14;
            C25606n1.m31840d(iM31887r, i13, iArr);
            int iM311b = c0134b.m311b();
            if (z11) {
                i13 = 1;
            }
            this.f88012o = iM311b + i13;
            int iM31853G = m31853G(i12, this.f87999b);
            this.f88019v = iM31853G;
            int iM31885p = iM31853G < 0 ? m31885p() : m31887r(iM31853G + 1);
            int iM31877g = iM31885p >= 0 ? m31877g(iM31885p, this.f87999b) : 0;
            this.f88006i = iM31877g;
            this.f88007j = iM31877g;
            return;
        }
        if (i10 != i11) {
            C25628v.m31960a("Expected to be at the end of a group");
        }
        int[] iArr2 = this.f87999b;
        int i19 = i15 + 3;
        int i20 = iArr2[i19];
        int i21 = iArr2[i16] & 67108863;
        iArr2[i19] = i14;
        C25606n1.m31840d(iM31887r, i13, iArr2);
        int iM311b2 = this.f88013p.m311b();
        this.f88018u = (m31884o() - this.f88005h) - this.f88014q.m311b();
        this.f88019v = iM311b2;
        int iM31853G2 = m31853G(i12, this.f87999b);
        int iM311b3 = c0134b.m311b();
        this.f88012o = iM311b3;
        if (iM31853G2 == iM311b2) {
            this.f88012o = iM311b3 + (z11 ? 0 : i13 - i21);
            return;
        }
        int i22 = i14 - i20;
        int i23 = z11 ? 0 : i13 - i21;
        if (i22 != 0 || i23 != 0) {
            while (iM31853G2 != 0 && iM31853G2 != iM311b2 && (i23 != 0 || i22 != 0)) {
                int iM31887r2 = m31887r(iM31853G2);
                if (i22 != 0) {
                    int[] iArr3 = this.f87999b;
                    int i24 = (iM31887r2 * 5) + 3;
                    iArr3[i24] = iArr3[i24] + i22;
                }
                if (i23 != 0) {
                    int[] iArr4 = this.f87999b;
                    C25606n1.m31840d(iM31887r2, (iArr4[(iM31887r2 * 5) + 1] & 67108863) + i23, iArr4);
                }
                int[] iArr5 = this.f87999b;
                if ((iArr5[(iM31887r2 * 5) + 1] & C16311C.BUFFER_FLAG_ENCRYPTED) != 0) {
                    i23 = 0;
                }
                iM31853G2 = m31853G(iM31853G2, iArr5);
            }
        }
        this.f88012o += i23;
    }

    /* JADX INFO: renamed from: k */
    public final void m31880k() {
        if (this.f88011n <= 0) {
            C25535K0.m31695b("Unbalanced begin/end insert");
        }
        int i10 = this.f88011n - 1;
        this.f88011n = i10;
        if (i10 == 0) {
            if (this.f88015r.f461a != this.f88013p.f461a) {
                C25628v.m31960a("startGroup/endGroup mismatch while inserting");
            }
            this.f88018u = (m31884o() - this.f88005h) - this.f88014q.m311b();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m31881l(int i10) {
        boolean z10 = false;
        if (!(this.f88011n <= 0)) {
            C25628v.m31960a("Cannot call ensureStarted() while inserting");
        }
        int i11 = this.f88019v;
        if (i11 != i10) {
            if (i10 >= i11 && i10 < this.f88018u) {
                z10 = true;
            }
            if (!z10) {
                C25628v.m31960a("Started group at " + i10 + " must be a subgroup of the group at " + i11);
            }
            int i12 = this.f88017t;
            int i13 = this.f88006i;
            int i14 = this.f88007j;
            this.f88017t = i10;
            m31864R();
            this.f88017t = i12;
            this.f88006i = i13;
            this.f88007j = i14;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m31882m(int i10, int i11, int i12) {
        if (i10 >= this.f88004g) {
            i10 = -((m31885p() - i10) + 2);
        }
        while (i12 < i11) {
            this.f87999b[(m31887r(i12) * 5) + 2] = i10;
            int i13 = this.f87999b[(m31887r(i12) * 5) + 3] + i12;
            m31882m(i12, i13, i12 + 1);
            i12 = i13;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m31883n(int i10, InterfaceC21237p<? super Integer, Object, Unit> interfaceC21237p) {
        int i11;
        int i12;
        int i13;
        int i14;
        int iM31853G = m31853G(i10, this.f87999b);
        int iM31885p = m31885p();
        int iM31890u = m31890u(i10) + i10;
        int i15 = i10;
        C1176C c1176c = null;
        C1174A c1174a = null;
        while (i15 < iM31890u) {
            int iM31876f = m31876f(i15);
            int i16 = i15 + 1;
            int iM31876f2 = m31876f(i16);
            while (iM31876f < iM31876f2) {
                Object obj = this.f88000c[m31878h(iM31876f)];
                if (!(obj instanceof C25576d1) || (i14 = ((C25576d1) obj).f87917b) < 0) {
                    i13 = iM31853G;
                    interfaceC21237p.invoke(Integer.valueOf(iM31876f), obj);
                } else {
                    int iM31890u2 = m31890u(i15) + i15;
                    int i17 = i16;
                    int i18 = 0;
                    while (i17 < iM31890u2 && i18 < i14) {
                        int iM31887r = m31887r(i17);
                        int i19 = iM31853G;
                        int[] iArr = this.f87999b;
                        int i20 = iM31887r * 5;
                        i17 = iArr[i20 + 3] + i17;
                        if (i17 < iM31890u2 && (iArr[i20 + 1] & 536870912) == 0) {
                            i18++;
                        }
                        iM31853G = i19;
                    }
                    i13 = iM31853G;
                    if (c1176c == null) {
                        int[] iArr2 = C1219n.f3659a;
                        c1176c = new C1176C((Object) null);
                    }
                    if (c1174a == null) {
                        c1174a = new C1174A();
                    }
                    c1176c.m2003b(i17);
                    c1174a.m1991e(i17);
                    c1174a.m1991e(iM31876f);
                }
                iM31876f++;
                iM31853G = i13;
            }
            int i21 = iM31853G;
            iM31853G = i16 < iM31885p ? m31853G(i16, this.f87999b) : -1;
            if (iM31853G != i15) {
                int iM31853G2 = i21;
                while (true) {
                    if (c1174a == null || c1176c == null || !c1176c.m2006e(i15)) {
                        i11 = iM31885p;
                    } else {
                        int i22 = c1174a.f3647b;
                        int i23 = i22 / 2;
                        int i24 = 0;
                        int i25 = 0;
                        while (i24 < i23) {
                            int i26 = i24 * 2;
                            int i27 = iM31885p;
                            int iM2115b = c1174a.m2115b(i26);
                            if (iM2115b == i15) {
                                int iM2115b2 = c1174a.m2115b(i26 + 1);
                                interfaceC21237p.invoke(Integer.valueOf(iM2115b2), this.f88000c[m31878h(iM2115b2)]);
                            } else if (i26 != i25) {
                                int i28 = i25 + 1;
                                c1174a.m1995i(i25, iM2115b);
                                i25 += 2;
                                c1174a.m1995i(i28, c1174a.m2115b(i26 + 1));
                            } else {
                                i25 += 2;
                            }
                            i24++;
                            interfaceC21237p = interfaceC21237p;
                            iM31885p = i27;
                        }
                        i11 = iM31885p;
                        if (i25 != i22) {
                            if (i25 < 0 || i25 > (i12 = c1174a.f3647b) || i22 < 0 || i22 > i12) {
                                C0911a.m1580m("Index must be between 0 and size");
                                throw null;
                            }
                            if (i22 < i25) {
                                C0911a.m1579l("The end index must be < start index");
                                throw null;
                            }
                            if (i22 != i25) {
                                if (i22 < i12) {
                                    int[] iArr3 = c1174a.f3646a;
                                    C20236f0.m26724f(i25, i22, i12, iArr3, iArr3);
                                }
                                c1174a.f3647b -= i22 - i25;
                            }
                        }
                    }
                    if (i15 == i10 || iM31853G2 == iM31853G) {
                        break;
                    }
                    i15 = iM31853G2;
                    iM31885p = i11;
                    iM31853G2 = m31853G(iM31853G2, this.f87999b);
                    interfaceC21237p = interfaceC21237p;
                }
            } else {
                i11 = iM31885p;
            }
            i15 = i16;
            iM31885p = i11;
        }
    }

    /* JADX INFO: renamed from: o */
    public final int m31884o() {
        return this.f87999b.length / 5;
    }

    /* JADX INFO: renamed from: p */
    public final int m31885p() {
        return m31884o() - this.f88005h;
    }

    /* JADX INFO: renamed from: q */
    public final Object m31886q(int i10) {
        int iM31887r = m31887r(i10);
        int[] iArr = this.f87999b;
        int i11 = (iM31887r * 5) + 1;
        if ((iArr[i11] & 268435456) == 0) {
            return InterfaceC25604n.a.f87992a;
        }
        return this.f88000c[Integer.bitCount(iArr[i11] >> 29) + m31877g(iM31887r, iArr)];
    }

    /* JADX INFO: renamed from: r */
    public final int m31887r(int i10) {
        return (this.f88005h * (i10 < this.f88004g ? 0 : 1)) + i10;
    }

    /* JADX INFO: renamed from: s */
    public final int m31888s(int i10) {
        return this.f87999b[m31887r(i10) * 5];
    }

    /* JADX INFO: renamed from: t */
    public final Object m31889t(int i10) {
        int iM31887r = m31887r(i10);
        int[] iArr = this.f87999b;
        int i11 = iM31887r * 5;
        int i12 = iArr[i11 + 1];
        if ((536870912 & i12) == 0) {
            return null;
        }
        return this.f88000c[Integer.bitCount(i12 >> 30) + iArr[i11 + 4]];
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f88017t + " end=" + this.f88018u + " size = " + m31885p() + " gap=" + this.f88004g + '-' + (this.f88004g + this.f88005h) + ')';
    }

    /* JADX INFO: renamed from: u */
    public final int m31890u(int i10) {
        return C25606n1.m31837a(m31887r(i10), this.f87999b);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m31891v(int i10, int i11) {
        int iM31884o;
        int iM31890u;
        if (i11 == this.f88019v) {
            iM31884o = this.f88018u;
        } else {
            C0134b c0134b = this.f88013p;
            if (i11 > c0134b.m310a(0)) {
                iM31890u = m31890u(i11);
            } else {
                int[] iArr = (int[]) c0134b.f462b;
                int iMin = Math.min(iArr.length, c0134b.f461a);
                int i12 = 0;
                while (true) {
                    if (i12 >= iMin) {
                        i12 = -1;
                        break;
                    }
                    if (iArr[i12] == i11) {
                        break;
                    }
                    i12++;
                }
                if (i12 < 0) {
                    iM31890u = m31890u(i11);
                } else {
                    iM31884o = (m31884o() - this.f88005h) - ((int[]) this.f88014q.f462b)[i12];
                }
            }
            iM31884o = iM31890u + i11;
        }
        return i10 > i11 && i10 < iM31884o;
    }

    /* JADX INFO: renamed from: w */
    public final void m31892w(int i10) {
        if (i10 > 0) {
            int i11 = this.f88017t;
            m31848B(i11);
            int i12 = this.f88004g;
            int i13 = this.f88005h;
            int[] iArr = this.f87999b;
            int length = iArr.length / 5;
            int i14 = length - i13;
            if (i13 < i10) {
                int iMax = Math.max(Math.max(length * 2, i14 + i10), 32);
                int[] iArr2 = new int[iMax * 5];
                int i15 = iMax - i14;
                C20236f0.m26724f(0, 0, i12 * 5, iArr, iArr2);
                C20236f0.m26724f((i12 + i15) * 5, (i13 + i12) * 5, length * 5, iArr, iArr2);
                this.f87999b = iArr2;
                i13 = i15;
            }
            int i16 = this.f88018u;
            if (i16 >= i12) {
                this.f88018u = i16 + i10;
            }
            int i17 = i12 + i10;
            this.f88004g = i17;
            this.f88005h = i13 - i10;
            int iM31845i = m31845i(i14 > 0 ? m31876f(i11 + i10) : 0, this.f88010m >= i12 ? this.f88008k : 0, this.f88009l, this.f88000c.length);
            for (int i18 = i12; i18 < i17; i18++) {
                this.f87999b[(i18 * 5) + 4] = iM31845i;
            }
            int i19 = this.f88010m;
            if (i19 >= i12) {
                this.f88010m = i19 + i10;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m31893x(int i10, int i11) {
        if (i10 > 0) {
            m31849C(this.f88006i, i11);
            int i12 = this.f88008k;
            int i13 = this.f88009l;
            if (i13 < i10) {
                Object[] objArr = this.f88000c;
                int length = objArr.length;
                int i14 = length - i13;
                int iMax = Math.max(Math.max(length * 2, i14 + i10), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i15 = 0; i15 < iMax; i15++) {
                    objArr2[i15] = null;
                }
                int i16 = iMax - i14;
                int i17 = i13 + i12;
                System.arraycopy(objArr, 0, objArr2, 0, i12);
                System.arraycopy(objArr, i17, objArr2, i12 + i16, length - i17);
                this.f88000c = objArr2;
                i13 = i16;
            }
            int i18 = this.f88007j;
            if (i18 >= i12) {
                this.f88007j = i18 + i10;
            }
            this.f88008k = i12 + i10;
            this.f88009l = i13 - i10;
        }
    }

    /* JADX INFO: renamed from: y */
    public final boolean m31894y(int i10) {
        return (this.f87999b[(m31887r(i10) * 5) + 1] & C16311C.BUFFER_FLAG_ENCRYPTED) != 0;
    }
}

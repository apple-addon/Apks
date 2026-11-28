package p134G4;

import android.util.SparseArray;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0534l;
import p069D3.C0779g;
import p069D3.C0781i;
import p069D3.C0782j;
import p195J3.C2531w;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25733l;
import p987z3.C25739r;

/* JADX INFO: renamed from: G4.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1533o implements InterfaceC1530l {

    /* JADX INFO: renamed from: a */
    public final C1510F f4881a;

    /* JADX INFO: renamed from: b */
    public final boolean f4882b;

    /* JADX INFO: renamed from: c */
    public final boolean f4883c;

    /* JADX INFO: renamed from: g */
    public long f4887g;

    /* JADX INFO: renamed from: i */
    public String f4889i;

    /* JADX INFO: renamed from: j */
    public InterfaceC8183M f4890j;

    /* JADX INFO: renamed from: k */
    public a f4891k;

    /* JADX INFO: renamed from: l */
    public boolean f4892l;

    /* JADX INFO: renamed from: n */
    public boolean f4894n;

    /* JADX INFO: renamed from: h */
    public final boolean[] f4888h = new boolean[3];

    /* JADX INFO: renamed from: d */
    public final C1540v f4884d = new C1540v(7);

    /* JADX INFO: renamed from: e */
    public final C1540v f4885e = new C1540v(8);

    /* JADX INFO: renamed from: f */
    public final C1540v f4886f = new C1540v(6);

    /* JADX INFO: renamed from: m */
    public long f4893m = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: o */
    public final C0497K f4895o = new C0497K();

    /* JADX INFO: renamed from: G4.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC8183M f4896a;

        /* JADX INFO: renamed from: b */
        public final boolean f4897b;

        /* JADX INFO: renamed from: c */
        public final boolean f4898c;

        /* JADX INFO: renamed from: f */
        public final C0781i f4901f;

        /* JADX INFO: renamed from: g */
        public byte[] f4902g;

        /* JADX INFO: renamed from: h */
        public int f4903h;

        /* JADX INFO: renamed from: i */
        public int f4904i;

        /* JADX INFO: renamed from: j */
        public long f4905j;

        /* JADX INFO: renamed from: l */
        public long f4907l;

        /* JADX INFO: renamed from: p */
        public long f4911p;

        /* JADX INFO: renamed from: q */
        public long f4912q;

        /* JADX INFO: renamed from: r */
        public boolean f4913r;

        /* JADX INFO: renamed from: s */
        public boolean f4914s;

        /* JADX INFO: renamed from: d */
        public final SparseArray<C0779g.m> f4899d = new SparseArray<>();

        /* JADX INFO: renamed from: e */
        public final SparseArray<C0779g.l> f4900e = new SparseArray<>();

        /* JADX INFO: renamed from: m */
        public C25964a f4908m = new C25964a();

        /* JADX INFO: renamed from: n */
        public C25964a f4909n = new C25964a();

        /* JADX INFO: renamed from: k */
        public boolean f4906k = false;

        /* JADX INFO: renamed from: o */
        public boolean f4910o = false;

        /* JADX INFO: renamed from: G4.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C25964a {

            /* JADX INFO: renamed from: a */
            public boolean f4915a;

            /* JADX INFO: renamed from: b */
            public boolean f4916b;

            /* JADX INFO: renamed from: c */
            public C0779g.m f4917c;

            /* JADX INFO: renamed from: d */
            public int f4918d;

            /* JADX INFO: renamed from: e */
            public int f4919e;

            /* JADX INFO: renamed from: f */
            public int f4920f;

            /* JADX INFO: renamed from: g */
            public int f4921g;

            /* JADX INFO: renamed from: h */
            public boolean f4922h;

            /* JADX INFO: renamed from: i */
            public boolean f4923i;

            /* JADX INFO: renamed from: j */
            public boolean f4924j;

            /* JADX INFO: renamed from: k */
            public boolean f4925k;

            /* JADX INFO: renamed from: l */
            public int f4926l;

            /* JADX INFO: renamed from: m */
            public int f4927m;

            /* JADX INFO: renamed from: n */
            public int f4928n;

            /* JADX INFO: renamed from: o */
            public int f4929o;

            /* JADX INFO: renamed from: p */
            public int f4930p;
        }

        public a(InterfaceC8183M interfaceC8183M, boolean z10, boolean z11) {
            this.f4896a = interfaceC8183M;
            this.f4897b = z10;
            this.f4898c = z11;
            byte[] bArr = new byte[128];
            this.f4902g = bArr;
            this.f4901f = new C0781i(bArr, 0, 0);
            C25964a c25964a = this.f4909n;
            c25964a.f4916b = false;
            c25964a.f4915a = false;
        }
    }

    public C1533o(C1510F c1510f, boolean z10, boolean z11) {
        this.f4881a = c1510f;
        this.f4882b = z10;
        this.f4883c = z11;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ff  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public final void m2638a(long j10, int i10, int i11, long j11) {
        long j12;
        int i12;
        long j13;
        long j14;
        boolean z10;
        int i13;
        int i14;
        int i15;
        boolean z11;
        boolean z12 = this.f4892l;
        boolean z13 = true;
        C0782j c0782j = this.f4881a.f4683c;
        if (!z12 || this.f4891k.f4898c) {
            C1540v c1540v = this.f4884d;
            c1540v.m2649b(i11);
            C1540v c1540v2 = this.f4885e;
            c1540v2.m2649b(i11);
            if (this.f4892l) {
                if (c1540v.f5026c) {
                    C0779g.m mVarM1420k = C0779g.m1420k(c1540v.f5027d, 3, c1540v.f5028e);
                    c0782j.m1436c(mVarM1420k.f2623s);
                    this.f4891k.f4899d.append(mVarM1420k.f2608d, mVarM1420k);
                    c1540v.m2650c();
                } else if (c1540v2.f5026c) {
                    C0781i c0781i = new C0781i(c1540v2.f5027d, 4, c1540v2.f5028e);
                    int iM1429f = c0781i.m1429f();
                    int iM1429f2 = c0781i.m1429f();
                    c0781i.m1432i();
                    this.f4891k.f4900e.append(iM1429f, new C0779g.l(iM1429f, iM1429f2, c0781i.m1427d()));
                    c1540v2.m2650c();
                }
            } else if (c1540v.f5026c && c1540v2.f5026c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(c1540v.f5027d, c1540v.f5028e));
                arrayList.add(Arrays.copyOf(c1540v2.f5027d, c1540v2.f5028e));
                C0779g.m mVarM1420k2 = C0779g.m1420k(c1540v.f5027d, 3, c1540v.f5028e);
                C0781i c0781i2 = new C0781i(c1540v2.f5027d, 4, c1540v2.f5028e);
                int iM1429f3 = c0781i2.m1429f();
                int iM1429f4 = c0781i2.m1429f();
                c0781i2.m1432i();
                C0779g.l lVar = new C0779g.l(iM1429f3, iM1429f4, c0781i2.m1427d());
                byte[] bArr = C0534l.f1769a;
                String str = String.format("avc1.%02X%02X%02X", Integer.valueOf(mVarM1420k2.f2605a), Integer.valueOf(mVarM1420k2.f2606b), Integer.valueOf(mVarM1420k2.f2607c));
                InterfaceC8183M interfaceC8183M = this.f4890j;
                C25739r.a aVar = new C25739r.a();
                aVar.f88880a = this.f4889i;
                aVar.f88892m = C25700A.m32069n("video/mp2t");
                aVar.f88893n = C25700A.m32069n(MimeTypes.VIDEO_H264);
                aVar.f88889j = str;
                aVar.f88900u = mVarM1420k2.f2609e;
                aVar.f88901v = mVarM1420k2.f2610f;
                aVar.f88862D = new C25733l(mVarM1420k2.f2620p, mVarM1420k2.f2621q, mVarM1420k2.f2622r, mVarM1420k2.f2612h + 8, mVarM1420k2.f2613i + 8, null);
                aVar.f88859A = mVarM1420k2.f2611g;
                aVar.f88896q = arrayList;
                int i16 = mVarM1420k2.f2623s;
                aVar.f88895p = i16;
                C2531w.m4039a(aVar, interfaceC8183M);
                this.f4892l = true;
                c0782j.m1436c(i16);
                this.f4891k.f4899d.append(mVarM1420k2.f2608d, mVarM1420k2);
                this.f4891k.f4900e.append(iM1429f3, lVar);
                c1540v.m2650c();
                c1540v2.m2650c();
            }
        }
        C1540v c1540v3 = this.f4886f;
        if (c1540v3.m2649b(i11)) {
            int iM1422m = C0779g.m1422m(c1540v3.f5027d, c1540v3.f5028e);
            byte[] bArr2 = c1540v3.f5027d;
            C0497K c0497k = this.f4895o;
            c0497k.m881L(bArr2, iM1422m);
            c0497k.m883N(4);
            c0782j.m1434a(j11, c0497k);
        }
        a aVar2 = this.f4891k;
        boolean z14 = this.f4892l;
        if (aVar2.f4904i == 9) {
            if (z14 && aVar2.f4910o) {
                j12 = aVar2.f4905j;
                i12 = i10 + ((int) (j10 - j12));
                j13 = aVar2.f4912q;
                if (j13 != C16311C.TIME_UNSET) {
                    j14 = aVar2.f4911p;
                    if (j12 != j14) {
                        aVar2.f4896a.mo5384e(j13, aVar2.f4913r ? 1 : 0, (int) (j12 - j14), i12, null);
                    }
                }
            }
            aVar2.f4911p = aVar2.f4905j;
            aVar2.f4912q = aVar2.f4907l;
            aVar2.f4913r = false;
            aVar2.f4910o = true;
        } else if (aVar2.f4898c) {
            a.C25964a c25964a = aVar2.f4909n;
            a.C25964a c25964a2 = aVar2.f4908m;
            if (c25964a.f4915a) {
                if (c25964a2.f4915a) {
                    C0779g.m mVar = c25964a.f4917c;
                    mVar.getClass();
                    C0779g.m mVar2 = c25964a2.f4917c;
                    mVar2.getClass();
                    if (c25964a.f4920f == c25964a2.f4920f && c25964a.f4921g == c25964a2.f4921g && c25964a.f4922h == c25964a2.f4922h && ((!c25964a.f4923i || !c25964a2.f4923i || c25964a.f4924j == c25964a2.f4924j) && ((i14 = c25964a.f4918d) == (i15 = c25964a2.f4918d) || (i14 != 0 && i15 != 0)))) {
                        int i17 = mVar2.f2617m;
                        int i18 = mVar.f2617m;
                        if ((i18 == 0 && i17 == 0 && (c25964a.f4927m != c25964a2.f4927m || c25964a.f4928n != c25964a2.f4928n)) || ((i18 == 1 && i17 == 1 && (c25964a.f4929o != c25964a2.f4929o || c25964a.f4930p != c25964a2.f4930p)) || (z11 = c25964a.f4925k) != c25964a2.f4925k || (z11 && c25964a.f4926l != c25964a2.f4926l))) {
                            if (z14) {
                                j12 = aVar2.f4905j;
                                i12 = i10 + ((int) (j10 - j12));
                                j13 = aVar2.f4912q;
                                if (j13 != C16311C.TIME_UNSET) {
                                    j14 = aVar2.f4911p;
                                    if (j12 != j14) {
                                        aVar2.f4896a.mo5384e(j13, aVar2.f4913r ? 1 : 0, (int) (j12 - j14), i12, null);
                                    }
                                }
                            }
                            aVar2.f4911p = aVar2.f4905j;
                            aVar2.f4912q = aVar2.f4907l;
                            aVar2.f4913r = false;
                            aVar2.f4910o = true;
                        }
                    } else {
                        if (z14) {
                            j12 = aVar2.f4905j;
                            i12 = i10 + ((int) (j10 - j12));
                            j13 = aVar2.f4912q;
                            if (j13 != C16311C.TIME_UNSET) {
                                j14 = aVar2.f4911p;
                                if (j12 != j14) {
                                    aVar2.f4896a.mo5384e(j13, aVar2.f4913r ? 1 : 0, (int) (j12 - j14), i12, null);
                                }
                            }
                        }
                        aVar2.f4911p = aVar2.f4905j;
                        aVar2.f4912q = aVar2.f4907l;
                        aVar2.f4913r = false;
                        aVar2.f4910o = true;
                    }
                } else {
                    if (z14) {
                        j12 = aVar2.f4905j;
                        i12 = i10 + ((int) (j10 - j12));
                        j13 = aVar2.f4912q;
                        if (j13 != C16311C.TIME_UNSET) {
                            j14 = aVar2.f4911p;
                            if (j12 != j14) {
                                aVar2.f4896a.mo5384e(j13, aVar2.f4913r ? 1 : 0, (int) (j12 - j14), i12, null);
                            }
                        }
                    }
                    aVar2.f4911p = aVar2.f4905j;
                    aVar2.f4912q = aVar2.f4907l;
                    aVar2.f4913r = false;
                    aVar2.f4910o = true;
                }
            }
        }
        if (aVar2.f4897b) {
            a.C25964a c25964a3 = aVar2.f4909n;
            z10 = c25964a3.f4916b && ((i13 = c25964a3.f4919e) == 7 || i13 == 2);
        } else {
            z10 = aVar2.f4914s;
        }
        boolean z15 = aVar2.f4913r;
        int i19 = aVar2.f4904i;
        if (i19 != 5 && (!z10 || i19 != 1)) {
            z13 = false;
        }
        boolean z16 = z15 | z13;
        aVar2.f4913r = z16;
        aVar2.f4904i = 24;
        if (z16) {
            this.f4894n = false;
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: b */
    public final void mo2621b(C0497K c0497k) {
        int i10;
        this.f4890j.getClass();
        int i11 = C0519d0.f1713a;
        int i12 = c0497k.f1632b;
        int i13 = c0497k.f1633c;
        byte[] bArr = c0497k.f1631a;
        this.f4887g += (long) c0497k.m885a();
        this.f4890j.mo7219b(c0497k.m885a(), c0497k);
        while (true) {
            int iM1411b = C0779g.m1411b(bArr, i12, i13, this.f4888h);
            if (iM1411b == i13) {
                m2639e(bArr, i12, i13);
                return;
            }
            int i14 = bArr[iM1411b + 3] & 31;
            if (iM1411b <= 0 || bArr[iM1411b - 1] != 0) {
                i10 = 3;
            } else {
                iM1411b--;
                i10 = 4;
            }
            int i15 = iM1411b;
            int i16 = i15 - i12;
            if (i16 > 0) {
                m2639e(bArr, i12, i15);
            }
            int i17 = i13 - i15;
            long j10 = this.f4887g - ((long) i17);
            m2638a(j10, i17, i16 < 0 ? -i16 : 0, this.f4893m);
            m2640f(j10, i14, this.f4893m);
            i12 = i15 + i10;
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: c */
    public final void mo2622c(boolean z10) {
        this.f4890j.getClass();
        int i10 = C0519d0.f1713a;
        if (z10) {
            this.f4881a.f4683c.m1435b(0);
            m2638a(this.f4887g, 0, 0, this.f4893m);
            m2640f(this.f4887g, 9, this.f4893m);
            m2638a(this.f4887g, 0, 0, this.f4893m);
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: d */
    public final void mo2623d(InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        cVar.m2611a();
        cVar.m2612b();
        this.f4889i = cVar.f4733e;
        cVar.m2612b();
        InterfaceC8183M interfaceC8183MTrack = interfaceC8202p.track(cVar.f4732d, 2);
        this.f4890j = interfaceC8183MTrack;
        this.f4891k = new a(interfaceC8183MTrack, this.f4882b, this.f4883c);
        this.f4881a.m2605a(interfaceC8202p, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0100  */
    /* JADX WARN: Code duplicated, block: B:59:0x0102  */
    /* JADX WARN: Code duplicated, block: B:61:0x0105  */
    /* JADX WARN: Code duplicated, block: B:64:0x010c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0111  */
    /* JADX WARN: Code duplicated, block: B:68:0x0118  */
    /* JADX WARN: Code duplicated, block: B:71:0x0121  */
    /* JADX WARN: Code duplicated, block: B:78:0x0136  */
    /* JADX WARN: Code duplicated, block: B:79:0x0139  */
    /* JADX WARN: Code duplicated, block: B:94:0x0163  */
    /* JADX INFO: renamed from: e */
    public final void m2639e(byte[] bArr, int i10, int i11) {
        boolean zM1427d;
        boolean zM1427d2;
        boolean z10;
        boolean z11;
        int iM1429f;
        boolean z12;
        int i12;
        int iM1430g;
        int iM1430g2;
        int iM1428e;
        int i13;
        if (!this.f4892l || this.f4891k.f4898c) {
            this.f4884d.m2648a(bArr, i10, i11);
            this.f4885e.m2648a(bArr, i10, i11);
        }
        this.f4886f.m2648a(bArr, i10, i11);
        a aVar = this.f4891k;
        if (aVar.f4906k) {
            int i14 = i11 - i10;
            byte[] bArr2 = aVar.f4902g;
            int length = bArr2.length;
            int i15 = aVar.f4903h + i14;
            if (length < i15) {
                aVar.f4902g = Arrays.copyOf(bArr2, i15 * 2);
            }
            System.arraycopy(bArr, i10, aVar.f4902g, aVar.f4903h, i14);
            int i16 = aVar.f4903h + i14;
            aVar.f4903h = i16;
            byte[] bArr3 = aVar.f4902g;
            C0781i c0781i = aVar.f4901f;
            c0781i.f2642a = bArr3;
            int i17 = 0;
            c0781i.f2644c = 0;
            c0781i.f2645d = 0;
            c0781i.f2643b = i16;
            c0781i.f2646e = 0;
            c0781i.m1424a();
            if (c0781i.m1425b(8)) {
                c0781i.m1432i();
                int iM1428e2 = c0781i.m1428e(2);
                c0781i.m1433j(5);
                if (c0781i.m1426c()) {
                    c0781i.m1429f();
                    if (c0781i.m1426c()) {
                        int iM1429f2 = c0781i.m1429f();
                        if (!aVar.f4898c) {
                            aVar.f4906k = false;
                            a.C25964a c25964a = aVar.f4909n;
                            c25964a.f4919e = iM1429f2;
                            c25964a.f4916b = true;
                            return;
                        }
                        if (c0781i.m1426c()) {
                            int iM1429f3 = c0781i.m1429f();
                            SparseArray<C0779g.l> sparseArray = aVar.f4900e;
                            if (sparseArray.indexOfKey(iM1429f3) < 0) {
                                aVar.f4906k = false;
                                return;
                            }
                            C0779g.l lVar = sparseArray.get(iM1429f3);
                            C0779g.m mVar = aVar.f4899d.get(lVar.f2603a);
                            if (mVar.f2614j) {
                                if (!c0781i.m1425b(2)) {
                                    return;
                                } else {
                                    c0781i.m1433j(2);
                                }
                            }
                            int i18 = mVar.f2616l;
                            if (c0781i.m1425b(i18)) {
                                int iM1428e3 = c0781i.m1428e(i18);
                                if (!mVar.f2615k) {
                                    if (c0781i.m1425b(1)) {
                                        zM1427d = c0781i.m1427d();
                                        if (!zM1427d) {
                                            zM1427d2 = false;
                                        } else {
                                            if (!c0781i.m1425b(1)) {
                                                return;
                                            }
                                            zM1427d2 = c0781i.m1427d();
                                            z10 = true;
                                        }
                                        if (aVar.f4904i == 5) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        if (z11) {
                                            iM1429f = 0;
                                        } else if (!c0781i.m1426c()) {
                                            return;
                                        } else {
                                            iM1429f = c0781i.m1429f();
                                        }
                                        z12 = lVar.f2604b;
                                        i12 = mVar.f2617m;
                                        if (i12 == 0) {
                                            i13 = mVar.f2618n;
                                            if (!c0781i.m1425b(i13)) {
                                                return;
                                            }
                                            iM1428e = c0781i.m1428e(i13);
                                            if (z12 || zM1427d) {
                                                iM1430g = 0;
                                                iM1430g2 = 0;
                                            } else {
                                                if (!c0781i.m1426c()) {
                                                    return;
                                                }
                                                iM1430g = c0781i.m1430g();
                                                iM1430g2 = 0;
                                            }
                                        } else {
                                            if (i12 == 1 || mVar.f2619o) {
                                                iM1430g = 0;
                                                iM1430g2 = 0;
                                            } else {
                                                if (!c0781i.m1426c()) {
                                                    return;
                                                }
                                                int iM1430g3 = c0781i.m1430g();
                                                if (!z12 || zM1427d) {
                                                    iM1430g = 0;
                                                    iM1430g2 = 0;
                                                    i17 = iM1430g3;
                                                } else {
                                                    if (!c0781i.m1426c()) {
                                                        return;
                                                    }
                                                    iM1430g2 = c0781i.m1430g();
                                                    iM1430g = 0;
                                                    i17 = iM1430g3;
                                                    iM1428e = 0;
                                                }
                                            }
                                            iM1428e = iM1430g2;
                                        }
                                        a.C25964a c25964a2 = aVar.f4909n;
                                        c25964a2.f4917c = mVar;
                                        c25964a2.f4918d = iM1428e2;
                                        c25964a2.f4919e = iM1429f2;
                                        c25964a2.f4920f = iM1428e3;
                                        c25964a2.f4921g = iM1429f3;
                                        c25964a2.f4922h = zM1427d;
                                        c25964a2.f4923i = z10;
                                        c25964a2.f4924j = zM1427d2;
                                        c25964a2.f4925k = z11;
                                        c25964a2.f4926l = iM1429f;
                                        c25964a2.f4927m = iM1428e;
                                        c25964a2.f4928n = iM1430g;
                                        c25964a2.f4929o = i17;
                                        c25964a2.f4930p = iM1430g2;
                                        c25964a2.f4915a = true;
                                        c25964a2.f4916b = true;
                                        aVar.f4906k = false;
                                    }
                                    return;
                                }
                                zM1427d = false;
                                zM1427d2 = false;
                                z10 = zM1427d2;
                                if (aVar.f4904i == 5) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z11) {
                                    iM1429f = 0;
                                } else if (!c0781i.m1426c()) {
                                    return;
                                } else {
                                    iM1429f = c0781i.m1429f();
                                }
                                z12 = lVar.f2604b;
                                i12 = mVar.f2617m;
                                if (i12 == 0) {
                                    i13 = mVar.f2618n;
                                    if (!c0781i.m1425b(i13)) {
                                        return;
                                    }
                                    iM1428e = c0781i.m1428e(i13);
                                    if (z12) {
                                        iM1430g = 0;
                                        iM1430g2 = 0;
                                    } else {
                                        iM1430g = 0;
                                        iM1430g2 = 0;
                                    }
                                } else if (i12 == 1) {
                                    iM1430g = 0;
                                    iM1430g2 = 0;
                                    iM1428e = iM1430g2;
                                } else {
                                    iM1430g = 0;
                                    iM1430g2 = 0;
                                    iM1428e = iM1430g2;
                                }
                                a.C25964a c25964a3 = aVar.f4909n;
                                c25964a3.f4917c = mVar;
                                c25964a3.f4918d = iM1428e2;
                                c25964a3.f4919e = iM1429f2;
                                c25964a3.f4920f = iM1428e3;
                                c25964a3.f4921g = iM1429f3;
                                c25964a3.f4922h = zM1427d;
                                c25964a3.f4923i = z10;
                                c25964a3.f4924j = zM1427d2;
                                c25964a3.f4925k = z11;
                                c25964a3.f4926l = iM1429f;
                                c25964a3.f4927m = iM1428e;
                                c25964a3.f4928n = iM1430g;
                                c25964a3.f4929o = i17;
                                c25964a3.f4930p = iM1430g2;
                                c25964a3.f4915a = true;
                                c25964a3.f4916b = true;
                                aVar.f4906k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m2640f(long j10, int i10, long j11) {
        if (!this.f4892l || this.f4891k.f4898c) {
            this.f4884d.m2651d(i10);
            this.f4885e.m2651d(i10);
        }
        this.f4886f.m2651d(i10);
        a aVar = this.f4891k;
        boolean z10 = this.f4894n;
        aVar.f4904i = i10;
        aVar.f4907l = j11;
        aVar.f4905j = j10;
        aVar.f4914s = z10;
        if (!aVar.f4897b || i10 != 1) {
            if (!aVar.f4898c) {
                return;
            }
            if (i10 != 5 && i10 != 1 && i10 != 2) {
                return;
            }
        }
        a.C25964a c25964a = aVar.f4908m;
        aVar.f4908m = aVar.f4909n;
        aVar.f4909n = c25964a;
        c25964a.f4916b = false;
        c25964a.f4915a = false;
        aVar.f4903h = 0;
        aVar.f4906k = true;
    }

    @Override // p134G4.InterfaceC1530l
    public final void packetStarted(long j10, int i10) {
        this.f4893m = j10;
        this.f4894n |= (i10 & 2) != 0;
    }

    @Override // p134G4.InterfaceC1530l
    public final void seek() {
        this.f4887g = 0L;
        this.f4894n = false;
        this.f4893m = C16311C.TIME_UNSET;
        C0779g.m1410a(this.f4888h);
        this.f4884d.m2650c();
        this.f4885e.m2650c();
        this.f4886f.m2650c();
        this.f4881a.f4683c.m1435b(0);
        a aVar = this.f4891k;
        if (aVar != null) {
            aVar.f4906k = false;
            aVar.f4910o = false;
            a.C25964a c25964a = aVar.f4909n;
            c25964a.f4916b = false;
            c25964a.f4915a = false;
        }
    }
}

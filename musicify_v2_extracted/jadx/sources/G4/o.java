package G4;

import C3.C0994l;
import C3.d0;
import J3.C1365w;
import Z3.InterfaceC2808p;
import android.util.SparseArray;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import p509z3.C7049l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements InterfaceC1144l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f4852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4854c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f4858g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f4860i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Z3.M f4861j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f4862k;
    public boolean l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4864n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f4859h = new boolean[3];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f4855d = new v(7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v f4856e = new v(8);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v f4857f = new v(6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f4863m = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C3.K f4865o = new C3.K();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z3.M f4866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f4867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f4868c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final D3.i f4871f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public byte[] f4872g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f4873h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f4874i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f4875j;
        public long l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public long f4880p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public long f4881q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f4882r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f4883s;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray<D3.g.m> f4869d = new SparseArray<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final SparseArray<D3.g.l> f4870e = new SparseArray<>();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public C0054a f4877m = new C0054a();

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public C0054a f4878n = new C0054a();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f4876k = false;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f4879o = false;

        /* JADX INFO: renamed from: G4.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0054a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f4884a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f4885b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public D3.g.m f4886c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f4887d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f4888e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f4889f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public int f4890g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public boolean f4891h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public boolean f4892i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public boolean f4893j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public boolean f4894k;
            public int l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public int f4895m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public int f4896n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            public int f4897o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            public int f4898p;
        }

        public a(Z3.M m10, boolean z10, boolean z11) {
            this.f4866a = m10;
            this.f4867b = z10;
            this.f4868c = z11;
            byte[] bArr = new byte[128];
            this.f4872g = bArr;
            this.f4871f = new D3.i(bArr, 0, 0);
            C0054a c0054a = this.f4878n;
            c0054a.f4885b = false;
            c0054a.f4884a = false;
        }
    }

    public o(F f10, boolean z10, boolean z11) {
        this.f4852a = f10;
        this.f4853b = z10;
        this.f4854c = z11;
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
    public final void a(long j10, int i10, int i11, long j11) {
        long j12;
        int i12;
        long j13;
        long j14;
        boolean z10;
        int i13;
        int i14;
        int i15;
        boolean z11;
        boolean z12 = this.l;
        boolean z13 = true;
        D3.j jVar = this.f4852a.f4662c;
        if (!z12 || this.f4862k.f4868c) {
            v vVar = this.f4855d;
            vVar.b(i11);
            v vVar2 = this.f4856e;
            vVar2.b(i11);
            if (this.l) {
                if (vVar.f4989c) {
                    D3.g.m mVarK = D3.g.k(vVar.f4990d, 3, vVar.f4991e);
                    jVar.c(mVarK.f2622s);
                    this.f4862k.f4869d.append(mVarK.f2608d, mVarK);
                    vVar.c();
                } else if (vVar2.f4989c) {
                    D3.i iVar = new D3.i(vVar2.f4990d, 4, vVar2.f4991e);
                    int iF = iVar.f();
                    int iF2 = iVar.f();
                    iVar.i();
                    this.f4862k.f4870e.append(iF, new D3.g.l(iF, iF2, iVar.d()));
                    vVar2.c();
                }
            } else if (vVar.f4989c && vVar2.f4989c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(vVar.f4990d, vVar.f4991e));
                arrayList.add(Arrays.copyOf(vVar2.f4990d, vVar2.f4991e));
                D3.g.m mVarK2 = D3.g.k(vVar.f4990d, 3, vVar.f4991e);
                D3.i iVar2 = new D3.i(vVar2.f4990d, 4, vVar2.f4991e);
                int iF3 = iVar2.f();
                int iF4 = iVar2.f();
                iVar2.i();
                D3.g.l lVar = new D3.g.l(iF3, iF4, iVar2.d());
                byte[] bArr = C0994l.f1775a;
                String str = String.format("avc1.%02X%02X%02X", Integer.valueOf(mVarK2.f2605a), Integer.valueOf(mVarK2.f2606b), Integer.valueOf(mVarK2.f2607c));
                Z3.M m10 = this.f4861j;
                z3.r.a aVar = new z3.r.a();
                aVar.f86947a = this.f4860i;
                aVar.f86958m = p509z3.A.n("video/mp2t");
                aVar.f86959n = p509z3.A.n(MimeTypes.VIDEO_H264);
                aVar.f86956j = str;
                aVar.f86966u = mVarK2.f2609e;
                aVar.f86967v = mVarK2.f2610f;
                aVar.f86929D = new C7049l(mVarK2.f2619p, mVarK2.f2620q, mVarK2.f2621r, mVarK2.f2612h + 8, mVarK2.f2613i + 8, null);
                aVar.f86926A = mVarK2.f2611g;
                aVar.f86962q = arrayList;
                int i16 = mVarK2.f2622s;
                aVar.f86961p = i16;
                C1365w.a(aVar, m10);
                this.l = true;
                jVar.c(i16);
                this.f4862k.f4869d.append(mVarK2.f2608d, mVarK2);
                this.f4862k.f4870e.append(iF3, lVar);
                vVar.c();
                vVar2.c();
            }
        }
        v vVar3 = this.f4857f;
        if (vVar3.b(i11)) {
            int iM = D3.g.m(vVar3.f4990d, vVar3.f4991e);
            byte[] bArr2 = vVar3.f4990d;
            C3.K k10 = this.f4865o;
            k10.L(bArr2, iM);
            k10.N(4);
            jVar.a(j11, k10);
        }
        a aVar2 = this.f4862k;
        boolean z14 = this.l;
        if (aVar2.f4874i == 9) {
            if (z14 && aVar2.f4879o) {
                j12 = aVar2.f4875j;
                i12 = i10 + ((int) (j10 - j12));
                j13 = aVar2.f4881q;
                if (j13 != com.google.android.exoplayer2.C.TIME_UNSET) {
                    j14 = aVar2.f4880p;
                    if (j12 != j14) {
                        aVar2.f4866a.e(j13, aVar2.f4882r ? 1 : 0, (int) (j12 - j14), i12, null);
                    }
                }
            }
            aVar2.f4880p = aVar2.f4875j;
            aVar2.f4881q = aVar2.l;
            aVar2.f4882r = false;
            aVar2.f4879o = true;
        } else if (aVar2.f4868c) {
            a.C0054a c0054a = aVar2.f4878n;
            a.C0054a c0054a2 = aVar2.f4877m;
            if (c0054a.f4884a) {
                if (c0054a2.f4884a) {
                    D3.g.m mVar = c0054a.f4886c;
                    mVar.getClass();
                    D3.g.m mVar2 = c0054a2.f4886c;
                    mVar2.getClass();
                    if (c0054a.f4889f == c0054a2.f4889f && c0054a.f4890g == c0054a2.f4890g && c0054a.f4891h == c0054a2.f4891h && ((!c0054a.f4892i || !c0054a2.f4892i || c0054a.f4893j == c0054a2.f4893j) && ((i14 = c0054a.f4887d) == (i15 = c0054a2.f4887d) || (i14 != 0 && i15 != 0)))) {
                        int i17 = mVar2.f2616m;
                        int i18 = mVar.f2616m;
                        if ((i18 == 0 && i17 == 0 && (c0054a.f4895m != c0054a2.f4895m || c0054a.f4896n != c0054a2.f4896n)) || ((i18 == 1 && i17 == 1 && (c0054a.f4897o != c0054a2.f4897o || c0054a.f4898p != c0054a2.f4898p)) || (z11 = c0054a.f4894k) != c0054a2.f4894k || (z11 && c0054a.l != c0054a2.l))) {
                            if (z14) {
                                j12 = aVar2.f4875j;
                                i12 = i10 + ((int) (j10 - j12));
                                j13 = aVar2.f4881q;
                                if (j13 != com.google.android.exoplayer2.C.TIME_UNSET) {
                                    j14 = aVar2.f4880p;
                                    if (j12 != j14) {
                                        aVar2.f4866a.e(j13, aVar2.f4882r ? 1 : 0, (int) (j12 - j14), i12, null);
                                    }
                                }
                            }
                            aVar2.f4880p = aVar2.f4875j;
                            aVar2.f4881q = aVar2.l;
                            aVar2.f4882r = false;
                            aVar2.f4879o = true;
                        }
                    } else {
                        if (z14) {
                            j12 = aVar2.f4875j;
                            i12 = i10 + ((int) (j10 - j12));
                            j13 = aVar2.f4881q;
                            if (j13 != com.google.android.exoplayer2.C.TIME_UNSET) {
                                j14 = aVar2.f4880p;
                                if (j12 != j14) {
                                    aVar2.f4866a.e(j13, aVar2.f4882r ? 1 : 0, (int) (j12 - j14), i12, null);
                                }
                            }
                        }
                        aVar2.f4880p = aVar2.f4875j;
                        aVar2.f4881q = aVar2.l;
                        aVar2.f4882r = false;
                        aVar2.f4879o = true;
                    }
                } else {
                    if (z14) {
                        j12 = aVar2.f4875j;
                        i12 = i10 + ((int) (j10 - j12));
                        j13 = aVar2.f4881q;
                        if (j13 != com.google.android.exoplayer2.C.TIME_UNSET) {
                            j14 = aVar2.f4880p;
                            if (j12 != j14) {
                                aVar2.f4866a.e(j13, aVar2.f4882r ? 1 : 0, (int) (j12 - j14), i12, null);
                            }
                        }
                    }
                    aVar2.f4880p = aVar2.f4875j;
                    aVar2.f4881q = aVar2.l;
                    aVar2.f4882r = false;
                    aVar2.f4879o = true;
                }
            }
        }
        if (aVar2.f4867b) {
            a.C0054a c0054a3 = aVar2.f4878n;
            z10 = c0054a3.f4885b && ((i13 = c0054a3.f4888e) == 7 || i13 == 2);
        } else {
            z10 = aVar2.f4883s;
        }
        boolean z15 = aVar2.f4882r;
        int i19 = aVar2.f4874i;
        if (i19 != 5 && (!z10 || i19 != 1)) {
            z13 = false;
        }
        boolean z16 = z15 | z13;
        aVar2.f4882r = z16;
        aVar2.f4874i = 24;
        if (z16) {
            this.f4864n = false;
        }
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K k10) {
        int i10;
        this.f4861j.getClass();
        int i11 = d0.f1720a;
        int i12 = k10.f1639b;
        int i13 = k10.f1640c;
        byte[] bArr = k10.f1638a;
        this.f4858g += (long) k10.a();
        this.f4861j.b(k10.a(), k10);
        while (true) {
            int iB = D3.g.b(bArr, i12, i13, this.f4859h);
            if (iB == i13) {
                e(bArr, i12, i13);
                return;
            }
            int i14 = bArr[iB + 3] & 31;
            if (iB <= 0 || bArr[iB - 1] != 0) {
                i10 = 3;
            } else {
                iB--;
                i10 = 4;
            }
            int i15 = iB;
            int i16 = i15 - i12;
            if (i16 > 0) {
                e(bArr, i12, i15);
            }
            int i17 = i13 - i15;
            long j10 = this.f4858g - ((long) i17);
            a(j10, i17, i16 < 0 ? -i16 : 0, this.f4863m);
            f(j10, i14, this.f4863m);
            i12 = i15 + i10;
        }
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean z10) {
        this.f4861j.getClass();
        int i10 = d0.f1720a;
        if (z10) {
            this.f4852a.f4662c.b(0);
            a(this.f4858g, 0, 0, this.f4863m);
            f(this.f4858g, 9, this.f4863m);
            a(this.f4858g, 0, 0, this.f4863m);
        }
    }

    @Override // G4.InterfaceC1144l
    public final void d(InterfaceC2808p interfaceC2808p, K.c cVar) {
        cVar.a();
        cVar.b();
        this.f4860i = cVar.f4711e;
        cVar.b();
        Z3.M mTrack = interfaceC2808p.track(cVar.f4710d, 2);
        this.f4861j = mTrack;
        this.f4862k = new a(mTrack, this.f4853b, this.f4854c);
        this.f4852a.a(interfaceC2808p, cVar);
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
    public final void e(byte[] bArr, int i10, int i11) {
        boolean zD;
        boolean zD2;
        boolean z10;
        boolean z11;
        int iF;
        boolean z12;
        int i12;
        int iG;
        int iG2;
        int iE;
        int i13;
        if (!this.l || this.f4862k.f4868c) {
            this.f4855d.a(bArr, i10, i11);
            this.f4856e.a(bArr, i10, i11);
        }
        this.f4857f.a(bArr, i10, i11);
        a aVar = this.f4862k;
        if (aVar.f4876k) {
            int i14 = i11 - i10;
            byte[] bArr2 = aVar.f4872g;
            int length = bArr2.length;
            int i15 = aVar.f4873h + i14;
            if (length < i15) {
                aVar.f4872g = Arrays.copyOf(bArr2, i15 * 2);
            }
            System.arraycopy(bArr, i10, aVar.f4872g, aVar.f4873h, i14);
            int i16 = aVar.f4873h + i14;
            aVar.f4873h = i16;
            byte[] bArr3 = aVar.f4872g;
            D3.i iVar = aVar.f4871f;
            iVar.f2640a = bArr3;
            int i17 = 0;
            iVar.f2642c = 0;
            iVar.f2643d = 0;
            iVar.f2641b = i16;
            iVar.f2644e = 0;
            iVar.a();
            if (iVar.b(8)) {
                iVar.i();
                int iE2 = iVar.e(2);
                iVar.j(5);
                if (iVar.c()) {
                    iVar.f();
                    if (iVar.c()) {
                        int iF2 = iVar.f();
                        if (!aVar.f4868c) {
                            aVar.f4876k = false;
                            a.C0054a c0054a = aVar.f4878n;
                            c0054a.f4888e = iF2;
                            c0054a.f4885b = true;
                            return;
                        }
                        if (iVar.c()) {
                            int iF3 = iVar.f();
                            SparseArray<D3.g.l> sparseArray = aVar.f4870e;
                            if (sparseArray.indexOfKey(iF3) < 0) {
                                aVar.f4876k = false;
                                return;
                            }
                            D3.g.l lVar = sparseArray.get(iF3);
                            D3.g.m mVar = aVar.f4869d.get(lVar.f2603a);
                            if (mVar.f2614j) {
                                if (!iVar.b(2)) {
                                    return;
                                } else {
                                    iVar.j(2);
                                }
                            }
                            int i18 = mVar.l;
                            if (iVar.b(i18)) {
                                int iE3 = iVar.e(i18);
                                if (!mVar.f2615k) {
                                    if (iVar.b(1)) {
                                        zD = iVar.d();
                                        if (!zD) {
                                            zD2 = false;
                                        } else {
                                            if (!iVar.b(1)) {
                                                return;
                                            }
                                            zD2 = iVar.d();
                                            z10 = true;
                                        }
                                        if (aVar.f4874i == 5) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        if (z11) {
                                            iF = 0;
                                        } else if (!iVar.c()) {
                                            return;
                                        } else {
                                            iF = iVar.f();
                                        }
                                        z12 = lVar.f2604b;
                                        i12 = mVar.f2616m;
                                        if (i12 == 0) {
                                            i13 = mVar.f2617n;
                                            if (!iVar.b(i13)) {
                                                return;
                                            }
                                            iE = iVar.e(i13);
                                            if (z12 || zD) {
                                                iG = 0;
                                                iG2 = 0;
                                            } else {
                                                if (!iVar.c()) {
                                                    return;
                                                }
                                                iG = iVar.g();
                                                iG2 = 0;
                                            }
                                        } else {
                                            if (i12 == 1 || mVar.f2618o) {
                                                iG = 0;
                                                iG2 = 0;
                                            } else {
                                                if (!iVar.c()) {
                                                    return;
                                                }
                                                int iG3 = iVar.g();
                                                if (!z12 || zD) {
                                                    iG = 0;
                                                    iG2 = 0;
                                                    i17 = iG3;
                                                } else {
                                                    if (!iVar.c()) {
                                                        return;
                                                    }
                                                    iG2 = iVar.g();
                                                    iG = 0;
                                                    i17 = iG3;
                                                    iE = 0;
                                                }
                                            }
                                            iE = iG2;
                                        }
                                        a.C0054a c0054a2 = aVar.f4878n;
                                        c0054a2.f4886c = mVar;
                                        c0054a2.f4887d = iE2;
                                        c0054a2.f4888e = iF2;
                                        c0054a2.f4889f = iE3;
                                        c0054a2.f4890g = iF3;
                                        c0054a2.f4891h = zD;
                                        c0054a2.f4892i = z10;
                                        c0054a2.f4893j = zD2;
                                        c0054a2.f4894k = z11;
                                        c0054a2.l = iF;
                                        c0054a2.f4895m = iE;
                                        c0054a2.f4896n = iG;
                                        c0054a2.f4897o = i17;
                                        c0054a2.f4898p = iG2;
                                        c0054a2.f4884a = true;
                                        c0054a2.f4885b = true;
                                        aVar.f4876k = false;
                                    }
                                    return;
                                }
                                zD = false;
                                zD2 = false;
                                z10 = zD2;
                                if (aVar.f4874i == 5) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z11) {
                                    iF = 0;
                                } else if (!iVar.c()) {
                                    return;
                                } else {
                                    iF = iVar.f();
                                }
                                z12 = lVar.f2604b;
                                i12 = mVar.f2616m;
                                if (i12 == 0) {
                                    i13 = mVar.f2617n;
                                    if (!iVar.b(i13)) {
                                        return;
                                    }
                                    iE = iVar.e(i13);
                                    if (z12) {
                                        iG = 0;
                                        iG2 = 0;
                                    } else {
                                        iG = 0;
                                        iG2 = 0;
                                    }
                                } else if (i12 == 1) {
                                    iG = 0;
                                    iG2 = 0;
                                    iE = iG2;
                                } else {
                                    iG = 0;
                                    iG2 = 0;
                                    iE = iG2;
                                }
                                a.C0054a c0054a3 = aVar.f4878n;
                                c0054a3.f4886c = mVar;
                                c0054a3.f4887d = iE2;
                                c0054a3.f4888e = iF2;
                                c0054a3.f4889f = iE3;
                                c0054a3.f4890g = iF3;
                                c0054a3.f4891h = zD;
                                c0054a3.f4892i = z10;
                                c0054a3.f4893j = zD2;
                                c0054a3.f4894k = z11;
                                c0054a3.l = iF;
                                c0054a3.f4895m = iE;
                                c0054a3.f4896n = iG;
                                c0054a3.f4897o = i17;
                                c0054a3.f4898p = iG2;
                                c0054a3.f4884a = true;
                                c0054a3.f4885b = true;
                                aVar.f4876k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void f(long j10, int i10, long j11) {
        if (!this.l || this.f4862k.f4868c) {
            this.f4855d.d(i10);
            this.f4856e.d(i10);
        }
        this.f4857f.d(i10);
        a aVar = this.f4862k;
        boolean z10 = this.f4864n;
        aVar.f4874i = i10;
        aVar.l = j11;
        aVar.f4875j = j10;
        aVar.f4883s = z10;
        if (!aVar.f4867b || i10 != 1) {
            if (!aVar.f4868c) {
                return;
            }
            if (i10 != 5 && i10 != 1 && i10 != 2) {
                return;
            }
        }
        a.C0054a c0054a = aVar.f4877m;
        aVar.f4877m = aVar.f4878n;
        aVar.f4878n = c0054a;
        c0054a.f4885b = false;
        c0054a.f4884a = false;
        aVar.f4873h = 0;
        aVar.f4876k = true;
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long j10, int i10) {
        this.f4863m = j10;
        this.f4864n |= (i10 & 2) != 0;
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
        this.f4858g = 0L;
        this.f4864n = false;
        this.f4863m = com.google.android.exoplayer2.C.TIME_UNSET;
        D3.g.a(this.f4859h);
        this.f4855d.c();
        this.f4856e.c();
        this.f4857f.c();
        this.f4852a.f4662c.b(0);
        a aVar = this.f4862k;
        if (aVar != null) {
            aVar.f4876k = false;
            aVar.f4879o = false;
            a.C0054a c0054a = aVar.f4878n;
            c0054a.f4885b = false;
            c0054a.f4884a = false;
        }
    }
}

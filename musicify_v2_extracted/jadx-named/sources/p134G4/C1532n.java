package p134G4;

import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;
import p047C3.C0495I;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0550x;
import p069D3.C0779g;
import p112F3.C1255m;
import p195J3.C2531w;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: G4.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1532n implements InterfaceC1530l {

    /* JADX INFO: renamed from: l */
    public static final float[] f4855l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a */
    public final C1518N f4856a;

    /* JADX INFO: renamed from: b */
    public final C0497K f4857b;

    /* JADX INFO: renamed from: c */
    public final boolean[] f4858c = new boolean[4];

    /* JADX INFO: renamed from: d */
    public final a f4859d;

    /* JADX INFO: renamed from: e */
    public final C1540v f4860e;

    /* JADX INFO: renamed from: f */
    public b f4861f;

    /* JADX INFO: renamed from: g */
    public long f4862g;

    /* JADX INFO: renamed from: h */
    public String f4863h;

    /* JADX INFO: renamed from: i */
    public InterfaceC8183M f4864i;

    /* JADX INFO: renamed from: j */
    public boolean f4865j;

    /* JADX INFO: renamed from: k */
    public long f4866k;

    /* JADX INFO: renamed from: G4.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: f */
        public static final byte[] f4867f = {0, 0, 1};

        /* JADX INFO: renamed from: a */
        public boolean f4868a;

        /* JADX INFO: renamed from: b */
        public int f4869b;

        /* JADX INFO: renamed from: c */
        public int f4870c;

        /* JADX INFO: renamed from: d */
        public int f4871d;

        /* JADX INFO: renamed from: e */
        public byte[] f4872e;

        /* JADX INFO: renamed from: a */
        public final void m2635a(byte[] bArr, int i10, int i11) {
            if (this.f4868a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f4872e;
                int length = bArr2.length;
                int i13 = this.f4870c + i12;
                if (length < i13) {
                    this.f4872e = Arrays.copyOf(bArr2, i13 * 2);
                }
                System.arraycopy(bArr, i10, this.f4872e, this.f4870c, i12);
                this.f4870c += i12;
            }
        }
    }

    /* JADX INFO: renamed from: G4.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC8183M f4873a;

        /* JADX INFO: renamed from: b */
        public boolean f4874b;

        /* JADX INFO: renamed from: c */
        public boolean f4875c;

        /* JADX INFO: renamed from: d */
        public boolean f4876d;

        /* JADX INFO: renamed from: e */
        public int f4877e;

        /* JADX INFO: renamed from: f */
        public int f4878f;

        /* JADX INFO: renamed from: g */
        public long f4879g;

        /* JADX INFO: renamed from: h */
        public long f4880h;

        public b(InterfaceC8183M interfaceC8183M) {
            this.f4873a = interfaceC8183M;
        }

        /* JADX INFO: renamed from: a */
        public final void m2636a(byte[] bArr, int i10, int i11) {
            if (this.f4875c) {
                int i12 = this.f4878f;
                int i13 = (i10 + 1) - i12;
                if (i13 >= i11) {
                    this.f4878f = (i11 - i10) + i12;
                } else {
                    this.f4876d = ((bArr[i13] & 192) >> 6) == 0;
                    this.f4875c = false;
                }
            }
        }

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
        /* JADX INFO: renamed from: b */
        public final void m2637b(int i10, long j10, boolean z10) {
            C1255m.m2211y(this.f4880h != C16311C.TIME_UNSET);
            if (this.f4877e == 182 && z10 && this.f4874b) {
                this.f4873a.mo5384e(this.f4880h, this.f4876d ? 1 : 0, (int) (j10 - this.f4879g), i10, null);
            }
            if (this.f4877e != 179) {
                this.f4879g = j10;
            }
        }
    }

    public C1532n(C1518N c1518n) {
        this.f4856a = c1518n;
        a aVar = new a();
        aVar.f4872e = new byte[128];
        this.f4859d = aVar;
        this.f4866k = C16311C.TIME_UNSET;
        this.f4860e = new C1540v(C13449BR.highlighted);
        this.f4857b = new C0497K();
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0260  */
    /* JADX WARN: Code duplicated, block: B:108:0x0265  */
    /* JADX WARN: Code duplicated, block: B:109:0x0267  */
    /* JADX WARN: Code duplicated, block: B:87:0x0203 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0205  */
    /* JADX WARN: Code duplicated, block: B:89:0x020a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0211  */
    /* JADX WARN: Code duplicated, block: B:95:0x022d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0238  */
    /* JADX WARN: Code duplicated, block: B:98:0x023c  */
    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: b */
    public final void mo2621b(C0497K c0497k) {
        char c10;
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        float f10;
        boolean z13 = true;
        this.f4861f.getClass();
        this.f4864i.getClass();
        int i11 = c0497k.f1632b;
        int i12 = c0497k.f1633c;
        byte[] bArr = c0497k.f1631a;
        this.f4862g += (long) c0497k.m885a();
        this.f4864i.mo7219b(c0497k.m885a(), c0497k);
        while (true) {
            int iM1411b = C0779g.m1411b(bArr, i11, i12, this.f4858c);
            a aVar = this.f4859d;
            C1540v c1540v = this.f4860e;
            if (iM1411b == i12) {
                if (!this.f4865j) {
                    aVar.m2635a(bArr, i11, i12);
                }
                this.f4861f.m2636a(bArr, i11, i12);
                if (c1540v != null) {
                    c1540v.m2648a(bArr, i11, i12);
                    return;
                }
                return;
            }
            int i13 = iM1411b + 3;
            byte b10 = c0497k.f1631a[i13];
            int i14 = b10 & 255;
            int i15 = iM1411b - i11;
            if (!this.f4865j) {
                if (i15 > 0) {
                    aVar.m2635a(bArr, i11, iM1411b);
                }
                int i16 = i15 < 0 ? -i15 : 0;
                int i17 = aVar.f4869b;
                if (i17 == 0) {
                    i12 = i12;
                    if (i14 == 176) {
                        aVar.f4869b = 1;
                        aVar.f4868a = true;
                    }
                } else if (i17 == z13) {
                    i12 = i12;
                    if (i14 != 181) {
                        C0550x.m1062g("Unexpected start code value");
                        aVar.f4868a = false;
                        aVar.f4870c = 0;
                        aVar.f4869b = 0;
                    } else {
                        aVar.f4869b = 2;
                    }
                } else if (i17 == 2) {
                    i12 = i12;
                    if (i14 > 31) {
                        C0550x.m1062g("Unexpected start code value");
                        aVar.f4868a = false;
                        aVar.f4870c = 0;
                        aVar.f4869b = 0;
                    } else {
                        aVar.f4869b = 3;
                    }
                } else if (i17 == 3) {
                    i12 = i12;
                    if ((b10 & 240) != 32) {
                        C0550x.m1062g("Unexpected start code value");
                        aVar.f4868a = false;
                        aVar.f4870c = 0;
                        aVar.f4869b = 0;
                    } else {
                        aVar.f4871d = aVar.f4870c;
                        aVar.f4869b = 4;
                    }
                } else {
                    if (i17 != 4) {
                        throw new IllegalStateException();
                    }
                    if (i14 == 179 || i14 == 181) {
                        aVar.f4870c -= i16;
                        aVar.f4868a = false;
                        InterfaceC8183M interfaceC8183M = this.f4864i;
                        int i18 = aVar.f4871d;
                        String str = this.f4863h;
                        str.getClass();
                        byte[] bArrCopyOf = Arrays.copyOf(aVar.f4872e, aVar.f4870c);
                        C0495I c0495i = new C0495I(bArrCopyOf, bArrCopyOf.length);
                        c0495i.m864p(i18);
                        c0495i.m864p(4);
                        c0495i.m862n();
                        c0495i.m863o(8);
                        if (c0495i.m854f()) {
                            c0495i.m863o(4);
                            c0495i.m863o(3);
                        }
                        int iM855g = c0495i.m855g(4);
                        if (iM855g == 15) {
                            int iM855g2 = c0495i.m855g(8);
                            int iM855g3 = c0495i.m855g(8);
                            if (iM855g3 == 0) {
                                C0550x.m1062g("Invalid aspect ratio");
                                f10 = 1.0f;
                            } else {
                                f10 = iM855g2 / iM855g3;
                            }
                        } else if (iM855g < 7) {
                            f10 = f4855l[iM855g];
                        } else {
                            C0550x.m1062g("Invalid aspect ratio");
                            f10 = 1.0f;
                        }
                        if (c0495i.m854f()) {
                            c0495i.m863o(2);
                            c0495i.m863o(1);
                            if (c0495i.m854f()) {
                                c0495i.m863o(15);
                                c0495i.m862n();
                                c0495i.m863o(15);
                                c0495i.m862n();
                                c0495i.m863o(15);
                                c0495i.m862n();
                                c0495i.m863o(3);
                                c0495i.m863o(11);
                                c0495i.m862n();
                                c0495i.m863o(15);
                                c0495i.m862n();
                            }
                        }
                        if (c0495i.m855g(2) != 0) {
                            C0550x.m1062g("Unhandled video object layer shape");
                        }
                        c0495i.m862n();
                        int iM855g4 = c0495i.m855g(16);
                        c0495i.m862n();
                        if (c0495i.m854f()) {
                            if (iM855g4 == 0) {
                                C0550x.m1062g("Invalid vop_increment_time_resolution");
                            } else {
                                int i19 = 0;
                                for (int i20 = iM855g4 - 1; i20 > 0; i20 >>= 1) {
                                    i19++;
                                }
                                c0495i.m863o(i19);
                            }
                        }
                        c0495i.m862n();
                        int iM855g5 = c0495i.m855g(13);
                        c0495i.m862n();
                        int iM855g6 = c0495i.m855g(13);
                        c0495i.m862n();
                        c0495i.m862n();
                        C25739r.a aVar2 = new C25739r.a();
                        aVar2.f88880a = str;
                        aVar2.f88892m = C25700A.m32069n("video/mp2t");
                        aVar2.f88893n = C25700A.m32069n(MimeTypes.VIDEO_MP4V);
                        aVar2.f88900u = iM855g5;
                        aVar2.f88901v = iM855g6;
                        aVar2.f88859A = f10;
                        aVar2.f88896q = Collections.singletonList(bArrCopyOf);
                        C2531w.m4039a(aVar2, interfaceC8183M);
                        this.f4865j = true;
                    } else {
                        i12 = i12;
                    }
                }
                c10 = 3;
                aVar.m2635a(a.f4867f, 0, 3);
                this.f4861f.m2636a(bArr, i11, iM1411b);
                if (c1540v == null) {
                    z10 = true;
                } else {
                    if (i15 > 0) {
                        c1540v.m2648a(bArr, i11, iM1411b);
                        i10 = 0;
                    } else {
                        i10 = -i15;
                    }
                    if (c1540v.m2649b(i10)) {
                        int iM1422m = C0779g.m1422m(c1540v.f5027d, c1540v.f5028e);
                        int i21 = C0519d0.f1713a;
                        byte[] bArr2 = c1540v.f5027d;
                        C0497K c0497k2 = this.f4857b;
                        c0497k2.m881L(bArr2, iM1422m);
                        this.f4856a.m2619a(this.f4866k, c0497k2);
                    }
                    if (i14 == 178) {
                        z10 = true;
                        if (c0497k.f1631a[iM1411b + 2] == 1) {
                            c1540v.m2651d(i14);
                        }
                    } else {
                        z10 = true;
                    }
                }
                int i22 = i12 - iM1411b;
                this.f4861f.m2637b(i22, this.f4862g - ((long) i22), this.f4865j);
                b bVar = this.f4861f;
                long j10 = this.f4866k;
                bVar.f4877e = i14;
                bVar.f4876d = false;
                if (i14 != 182 || i14 == 179) {
                    z11 = z10;
                } else {
                    z11 = false;
                }
                bVar.f4874b = z11;
                if (i14 == 182) {
                    z12 = z10;
                } else {
                    z12 = false;
                }
                bVar.f4875c = z12;
                bVar.f4878f = 0;
                bVar.f4880h = j10;
                z13 = z10;
                i11 = i13;
                i12 = i12;
            }
            c10 = 3;
            this.f4861f.m2636a(bArr, i11, iM1411b);
            if (c1540v == null) {
                z10 = true;
            } else {
                if (i15 > 0) {
                    c1540v.m2648a(bArr, i11, iM1411b);
                    i10 = 0;
                } else {
                    i10 = -i15;
                }
                if (c1540v.m2649b(i10)) {
                    int iM1422m2 = C0779g.m1422m(c1540v.f5027d, c1540v.f5028e);
                    int i23 = C0519d0.f1713a;
                    byte[] bArr3 = c1540v.f5027d;
                    C0497K c0497k3 = this.f4857b;
                    c0497k3.m881L(bArr3, iM1422m2);
                    this.f4856a.m2619a(this.f4866k, c0497k3);
                }
                if (i14 == 178) {
                    z10 = true;
                    if (c0497k.f1631a[iM1411b + 2] == 1) {
                        c1540v.m2651d(i14);
                    }
                } else {
                    z10 = true;
                }
            }
            int i24 = i12 - iM1411b;
            this.f4861f.m2637b(i24, this.f4862g - ((long) i24), this.f4865j);
            b bVar2 = this.f4861f;
            long j11 = this.f4866k;
            bVar2.f4877e = i14;
            bVar2.f4876d = false;
            if (i14 != 182) {
                z11 = z10;
            } else {
                z11 = z10;
            }
            bVar2.f4874b = z11;
            if (i14 == 182) {
                z12 = z10;
            } else {
                z12 = false;
            }
            bVar2.f4875c = z12;
            bVar2.f4878f = 0;
            bVar2.f4880h = j11;
            z13 = z10;
            i11 = i13;
            i12 = i12;
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: c */
    public final void mo2622c(boolean z10) {
        this.f4861f.getClass();
        if (z10) {
            this.f4861f.m2637b(0, this.f4862g, this.f4865j);
            b bVar = this.f4861f;
            bVar.f4874b = false;
            bVar.f4875c = false;
            bVar.f4876d = false;
            bVar.f4877e = -1;
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: d */
    public final void mo2623d(InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        cVar.m2611a();
        cVar.m2612b();
        this.f4863h = cVar.f4733e;
        cVar.m2612b();
        InterfaceC8183M interfaceC8183MTrack = interfaceC8202p.track(cVar.f4732d, 2);
        this.f4864i = interfaceC8183MTrack;
        this.f4861f = new b(interfaceC8183MTrack);
        this.f4856a.m2620b(interfaceC8202p, cVar);
    }

    @Override // p134G4.InterfaceC1530l
    public final void packetStarted(long j10, int i10) {
        this.f4866k = j10;
    }

    @Override // p134G4.InterfaceC1530l
    public final void seek() {
        C0779g.m1410a(this.f4858c);
        a aVar = this.f4859d;
        aVar.f4868a = false;
        aVar.f4870c = 0;
        aVar.f4869b = 0;
        b bVar = this.f4861f;
        if (bVar != null) {
            bVar.f4874b = false;
            bVar.f4875c = false;
            bVar.f4876d = false;
            bVar.f4877e = -1;
        }
        C1540v c1540v = this.f4860e;
        if (c1540v != null) {
            c1540v.m2650c();
        }
        this.f4862g = 0L;
        this.f4866k = C16311C.TIME_UNSET;
    }
}

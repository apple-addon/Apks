package G4;

import C3.C1005x;
import C3.d0;
import J3.C1365w;
import Z3.InterfaceC2808p;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: G4.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1146n implements InterfaceC1144l {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f4827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f4828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean[] f4829c = new boolean[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f4830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v f4831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f4832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f4833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f4834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Z3.M f4835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4836j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4837k;

    /* JADX INFO: renamed from: G4.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final byte[] f4838f = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4842d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f4843e;

        public final void a(byte[] bArr, int i10, int i11) {
            if (this.f4839a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f4843e;
                int length = bArr2.length;
                int i13 = this.f4841c + i12;
                if (length < i13) {
                    this.f4843e = Arrays.copyOf(bArr2, i13 * 2);
                }
                System.arraycopy(bArr, i10, this.f4843e, this.f4841c, i12);
                this.f4841c += i12;
            }
        }
    }

    /* JADX INFO: renamed from: G4.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z3.M f4844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f4845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f4847d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4848e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f4849f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f4850g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f4851h;

        public b(Z3.M m10) {
            this.f4844a = m10;
        }

        public final void a(byte[] bArr, int i10, int i11) {
            if (this.f4846c) {
                int i12 = this.f4849f;
                int i13 = (i10 + 1) - i12;
                if (i13 >= i11) {
                    this.f4849f = (i11 - i10) + i12;
                } else {
                    this.f4847d = ((bArr[i13] & 192) >> 6) == 0;
                    this.f4846c = false;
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
        public final void b(int i10, long j10, boolean z10) {
            F3.m.y(this.f4851h != com.google.android.exoplayer2.C.TIME_UNSET);
            if (this.f4848e == 182 && z10 && this.f4845b) {
                this.f4844a.e(this.f4851h, this.f4847d ? 1 : 0, (int) (j10 - this.f4850g), i10, null);
            }
            if (this.f4848e != 179) {
                this.f4850g = j10;
            }
        }
    }

    public C1146n(N n10) {
        this.f4827a = n10;
        a aVar = new a();
        aVar.f4843e = new byte[128];
        this.f4830d = aVar;
        this.f4837k = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f4831e = new v(BR.highlighted);
        this.f4828b = new C3.K();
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
    @Override // G4.InterfaceC1144l
    public final void b(C3.K k10) {
        char c10;
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        float f10;
        boolean z13 = true;
        this.f4832f.getClass();
        this.f4835i.getClass();
        int i11 = k10.f1639b;
        int i12 = k10.f1640c;
        byte[] bArr = k10.f1638a;
        this.f4833g += (long) k10.a();
        this.f4835i.b(k10.a(), k10);
        while (true) {
            int iB = D3.g.b(bArr, i11, i12, this.f4829c);
            a aVar = this.f4830d;
            v vVar = this.f4831e;
            if (iB == i12) {
                if (!this.f4836j) {
                    aVar.a(bArr, i11, i12);
                }
                this.f4832f.a(bArr, i11, i12);
                if (vVar != null) {
                    vVar.a(bArr, i11, i12);
                    return;
                }
                return;
            }
            int i13 = iB + 3;
            byte b10 = k10.f1638a[i13];
            int i14 = b10 & 255;
            int i15 = iB - i11;
            if (!this.f4836j) {
                if (i15 > 0) {
                    aVar.a(bArr, i11, iB);
                }
                int i16 = i15 < 0 ? -i15 : 0;
                int i17 = aVar.f4840b;
                if (i17 == 0) {
                    i12 = i12;
                    if (i14 == 176) {
                        aVar.f4840b = 1;
                        aVar.f4839a = true;
                    }
                } else if (i17 == z13) {
                    i12 = i12;
                    if (i14 != 181) {
                        C1005x.g("Unexpected start code value");
                        aVar.f4839a = false;
                        aVar.f4841c = 0;
                        aVar.f4840b = 0;
                    } else {
                        aVar.f4840b = 2;
                    }
                } else if (i17 == 2) {
                    i12 = i12;
                    if (i14 > 31) {
                        C1005x.g("Unexpected start code value");
                        aVar.f4839a = false;
                        aVar.f4841c = 0;
                        aVar.f4840b = 0;
                    } else {
                        aVar.f4840b = 3;
                    }
                } else if (i17 == 3) {
                    i12 = i12;
                    if ((b10 & 240) != 32) {
                        C1005x.g("Unexpected start code value");
                        aVar.f4839a = false;
                        aVar.f4841c = 0;
                        aVar.f4840b = 0;
                    } else {
                        aVar.f4842d = aVar.f4841c;
                        aVar.f4840b = 4;
                    }
                } else {
                    if (i17 != 4) {
                        throw new IllegalStateException();
                    }
                    if (i14 == 179 || i14 == 181) {
                        aVar.f4841c -= i16;
                        aVar.f4839a = false;
                        Z3.M m10 = this.f4835i;
                        int i18 = aVar.f4842d;
                        String str = this.f4834h;
                        str.getClass();
                        byte[] bArrCopyOf = Arrays.copyOf(aVar.f4843e, aVar.f4841c);
                        C3.I i19 = new C3.I(bArrCopyOf, bArrCopyOf.length);
                        i19.p(i18);
                        i19.p(4);
                        i19.n();
                        i19.o(8);
                        if (i19.f()) {
                            i19.o(4);
                            i19.o(3);
                        }
                        int iG = i19.g(4);
                        if (iG == 15) {
                            int iG2 = i19.g(8);
                            int iG3 = i19.g(8);
                            if (iG3 == 0) {
                                C1005x.g("Invalid aspect ratio");
                                f10 = 1.0f;
                            } else {
                                f10 = iG2 / iG3;
                            }
                        } else if (iG < 7) {
                            f10 = l[iG];
                        } else {
                            C1005x.g("Invalid aspect ratio");
                            f10 = 1.0f;
                        }
                        if (i19.f()) {
                            i19.o(2);
                            i19.o(1);
                            if (i19.f()) {
                                i19.o(15);
                                i19.n();
                                i19.o(15);
                                i19.n();
                                i19.o(15);
                                i19.n();
                                i19.o(3);
                                i19.o(11);
                                i19.n();
                                i19.o(15);
                                i19.n();
                            }
                        }
                        if (i19.g(2) != 0) {
                            C1005x.g("Unhandled video object layer shape");
                        }
                        i19.n();
                        int iG4 = i19.g(16);
                        i19.n();
                        if (i19.f()) {
                            if (iG4 == 0) {
                                C1005x.g("Invalid vop_increment_time_resolution");
                            } else {
                                int i20 = 0;
                                for (int i21 = iG4 - 1; i21 > 0; i21 >>= 1) {
                                    i20++;
                                }
                                i19.o(i20);
                            }
                        }
                        i19.n();
                        int iG5 = i19.g(13);
                        i19.n();
                        int iG6 = i19.g(13);
                        i19.n();
                        i19.n();
                        z3.r.a aVar2 = new z3.r.a();
                        aVar2.f86947a = str;
                        aVar2.f86958m = p509z3.A.n("video/mp2t");
                        aVar2.f86959n = p509z3.A.n(MimeTypes.VIDEO_MP4V);
                        aVar2.f86966u = iG5;
                        aVar2.f86967v = iG6;
                        aVar2.f86926A = f10;
                        aVar2.f86962q = Collections.singletonList(bArrCopyOf);
                        C1365w.a(aVar2, m10);
                        this.f4836j = true;
                    } else {
                        i12 = i12;
                    }
                }
                c10 = 3;
                aVar.a(a.f4838f, 0, 3);
                this.f4832f.a(bArr, i11, iB);
                if (vVar == null) {
                    z10 = true;
                } else {
                    if (i15 > 0) {
                        vVar.a(bArr, i11, iB);
                        i10 = 0;
                    } else {
                        i10 = -i15;
                    }
                    if (vVar.b(i10)) {
                        int iM = D3.g.m(vVar.f4990d, vVar.f4991e);
                        int i22 = d0.f1720a;
                        byte[] bArr2 = vVar.f4990d;
                        C3.K k11 = this.f4828b;
                        k11.L(bArr2, iM);
                        this.f4827a.a(this.f4837k, k11);
                    }
                    if (i14 == 178) {
                        z10 = true;
                        if (k10.f1638a[iB + 2] == 1) {
                            vVar.d(i14);
                        }
                    } else {
                        z10 = true;
                    }
                }
                int i23 = i12 - iB;
                this.f4832f.b(i23, this.f4833g - ((long) i23), this.f4836j);
                b bVar = this.f4832f;
                long j10 = this.f4837k;
                bVar.f4848e = i14;
                bVar.f4847d = false;
                if (i14 != 182 || i14 == 179) {
                    z11 = z10;
                } else {
                    z11 = false;
                }
                bVar.f4845b = z11;
                if (i14 == 182) {
                    z12 = z10;
                } else {
                    z12 = false;
                }
                bVar.f4846c = z12;
                bVar.f4849f = 0;
                bVar.f4851h = j10;
                z13 = z10;
                i11 = i13;
                i12 = i12;
            }
            c10 = 3;
            this.f4832f.a(bArr, i11, iB);
            if (vVar == null) {
                z10 = true;
            } else {
                if (i15 > 0) {
                    vVar.a(bArr, i11, iB);
                    i10 = 0;
                } else {
                    i10 = -i15;
                }
                if (vVar.b(i10)) {
                    int iM2 = D3.g.m(vVar.f4990d, vVar.f4991e);
                    int i24 = d0.f1720a;
                    byte[] bArr3 = vVar.f4990d;
                    C3.K k12 = this.f4828b;
                    k12.L(bArr3, iM2);
                    this.f4827a.a(this.f4837k, k12);
                }
                if (i14 == 178) {
                    z10 = true;
                    if (k10.f1638a[iB + 2] == 1) {
                        vVar.d(i14);
                    }
                } else {
                    z10 = true;
                }
            }
            int i25 = i12 - iB;
            this.f4832f.b(i25, this.f4833g - ((long) i25), this.f4836j);
            b bVar2 = this.f4832f;
            long j11 = this.f4837k;
            bVar2.f4848e = i14;
            bVar2.f4847d = false;
            if (i14 != 182) {
                z11 = z10;
            } else {
                z11 = z10;
            }
            bVar2.f4845b = z11;
            if (i14 == 182) {
                z12 = z10;
            } else {
                z12 = false;
            }
            bVar2.f4846c = z12;
            bVar2.f4849f = 0;
            bVar2.f4851h = j11;
            z13 = z10;
            i11 = i13;
            i12 = i12;
        }
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean z10) {
        this.f4832f.getClass();
        if (z10) {
            this.f4832f.b(0, this.f4833g, this.f4836j);
            b bVar = this.f4832f;
            bVar.f4845b = false;
            bVar.f4846c = false;
            bVar.f4847d = false;
            bVar.f4848e = -1;
        }
    }

    @Override // G4.InterfaceC1144l
    public final void d(InterfaceC2808p interfaceC2808p, K.c cVar) {
        cVar.a();
        cVar.b();
        this.f4834h = cVar.f4711e;
        cVar.b();
        Z3.M mTrack = interfaceC2808p.track(cVar.f4710d, 2);
        this.f4835i = mTrack;
        this.f4832f = new b(mTrack);
        this.f4827a.b(interfaceC2808p, cVar);
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long j10, int i10) {
        this.f4837k = j10;
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
        D3.g.a(this.f4829c);
        a aVar = this.f4830d;
        aVar.f4839a = false;
        aVar.f4841c = 0;
        aVar.f4840b = 0;
        b bVar = this.f4832f;
        if (bVar != null) {
            bVar.f4845b = false;
            bVar.f4846c = false;
            bVar.f4847d = false;
            bVar.f4848e = -1;
        }
        v vVar = this.f4831e;
        if (vVar != null) {
            vVar.c();
        }
        this.f4833g = 0L;
        this.f4837k = com.google.android.exoplayer2.C.TIME_UNSET;
    }
}

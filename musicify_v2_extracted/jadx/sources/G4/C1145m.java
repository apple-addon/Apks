package G4;

import C3.d0;
import Z3.InterfaceC2808p;
import android.util.Pair;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: G4.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1145m implements InterfaceC1144l {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final double[] f4805r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Z3.M f4807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N f4808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C3.K f4810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v f4811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean[] f4812g = new boolean[4];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f4813h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4814i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4815j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4816k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f4817m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f4818n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f4819o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4820p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4821q;

    /* JADX INFO: renamed from: G4.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final byte[] f4822e = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4825c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f4826d;

        public final void a(byte[] bArr, int i10, int i11) {
            if (this.f4823a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f4826d;
                int length = bArr2.length;
                int i13 = this.f4824b + i12;
                if (length < i13) {
                    this.f4826d = Arrays.copyOf(bArr2, i13 * 2);
                }
                System.arraycopy(bArr, i10, this.f4826d, this.f4824b, i12);
                this.f4824b += i12;
            }
        }
    }

    public C1145m(N n10, String str) {
        this.f4808c = n10;
        this.f4809d = str;
        a aVar = new a();
        aVar.f4826d = new byte[128];
        this.f4813h = aVar;
        if (n10 != null) {
            this.f4811f = new v(BR.highlighted);
            this.f4810e = new C3.K();
        } else {
            this.f4811f = null;
            this.f4810e = null;
        }
        this.f4817m = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f4819o = com.google.android.exoplayer2.C.TIME_UNSET;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x019f  */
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
    @Override // G4.InterfaceC1144l
    public final void b(C3.K k10) {
        a aVar;
        v vVar;
        char c10;
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        float f10;
        long j10;
        float f11;
        int i11;
        char c11 = 3;
        this.f4807b.getClass();
        int i12 = k10.f1639b;
        int i13 = k10.f1640c;
        byte[] bArr = k10.f1638a;
        this.f4814i += (long) k10.a();
        this.f4807b.b(k10.a(), k10);
        while (true) {
            int iB = D3.g.b(bArr, i12, i13, this.f4812g);
            aVar = this.f4813h;
            vVar = this.f4811f;
            if (iB == i13) {
                break;
            }
            int i14 = iB + 3;
            int i15 = k10.f1638a[i14] & 255;
            int i16 = iB - i12;
            if (this.f4816k) {
                c10 = c11;
            } else {
                if (i16 > 0) {
                    aVar.a(bArr, i12, iB);
                }
                int i17 = i16 < 0 ? -i16 : 0;
                if (aVar.f4823a) {
                    int i18 = aVar.f4824b - i17;
                    aVar.f4824b = i18;
                    if (aVar.f4825c == 0 && i15 == 181) {
                        aVar.f4825c = i18;
                    } else {
                        aVar.f4823a = false;
                        String str = this.f4806a;
                        str.getClass();
                        byte[] bArrCopyOf = Arrays.copyOf(aVar.f4826d, aVar.f4824b);
                        int i19 = bArrCopyOf[4] & 255;
                        byte b10 = bArrCopyOf[5];
                        int i20 = (i19 << 4) | ((b10 & 255) >> 4);
                        int i21 = ((b10 & 15) << 8) | (bArrCopyOf[6] & 255);
                        int i22 = (bArrCopyOf[7] & 240) >> 4;
                        if (i22 != 2) {
                            if (i22 == 3) {
                                f11 = i21 * 16;
                                i11 = i20 * 9;
                            } else if (i22 != 4) {
                                f10 = 1.0f;
                            } else {
                                f11 = i21 * 121;
                                i11 = i20 * 100;
                            }
                            f10 = f11 / i11;
                        } else {
                            f10 = (i21 * 4) / (i20 * 3);
                        }
                        z3.r.a aVar2 = new z3.r.a();
                        aVar2.f86947a = str;
                        aVar2.f86958m = p509z3.A.n(this.f4809d);
                        aVar2.f86959n = p509z3.A.n(MimeTypes.VIDEO_MPEG2);
                        aVar2.f86966u = i20;
                        aVar2.f86967v = i21;
                        aVar2.f86926A = f10;
                        aVar2.f86962q = Collections.singletonList(bArrCopyOf);
                        p509z3.r rVar = new p509z3.r(aVar2);
                        int i23 = (bArrCopyOf[7] & 15) - 1;
                        if (i23 < 0 || i23 >= 8) {
                            j10 = 0;
                        } else {
                            double d10 = f4805r[i23];
                            byte b11 = bArrCopyOf[aVar.f4825c + 9];
                            int i24 = (b11 & 96) >> 5;
                            int i25 = b11 & 31;
                            if (i24 != i25) {
                                d10 = ((((double) i24) + 1.0d) / ((double) (i25 + 1))) * d10;
                            }
                            j10 = (long) (1000000.0d / d10);
                        }
                        Pair pairCreate = Pair.create(rVar, Long.valueOf(j10));
                        this.f4807b.f((p509z3.r) pairCreate.first);
                        this.l = ((Long) pairCreate.second).longValue();
                        this.f4816k = true;
                        c10 = 3;
                    }
                } else if (i15 == 179) {
                    aVar.f4823a = true;
                }
                c10 = 3;
                aVar.a(a.f4822e, 0, 3);
            }
            if (vVar == null) {
                z10 = true;
            } else {
                if (i16 > 0) {
                    vVar.a(bArr, i12, iB);
                    i10 = 0;
                } else {
                    i10 = -i16;
                }
                if (vVar.b(i10)) {
                    int iM = D3.g.m(vVar.f4990d, vVar.f4991e);
                    int i26 = d0.f1720a;
                    byte[] bArr2 = vVar.f4990d;
                    C3.K k11 = this.f4810e;
                    k11.L(bArr2, iM);
                    this.f4808c.a(this.f4819o, k11);
                }
                if (i15 == 178) {
                    z10 = true;
                    if (k10.f1638a[iB + 2] == 1) {
                        vVar.d(i15);
                    }
                } else {
                    z10 = true;
                }
            }
            if (i15 == 0 || i15 == 179) {
                int i27 = i13 - iB;
                if (this.f4821q && this.f4816k) {
                    long j11 = this.f4819o;
                    if (j11 != com.google.android.exoplayer2.C.TIME_UNSET) {
                        this.f4807b.e(j11, this.f4820p ? 1 : 0, ((int) (this.f4814i - this.f4818n)) - i27, i27, null);
                    }
                }
                if (!this.f4815j || this.f4821q) {
                    this.f4818n = this.f4814i - ((long) i27);
                    long j12 = this.f4817m;
                    if (j12 == com.google.android.exoplayer2.C.TIME_UNSET) {
                        long j13 = this.f4819o;
                        j12 = j13 != com.google.android.exoplayer2.C.TIME_UNSET ? j13 + this.l : -9223372036854775807L;
                    }
                    this.f4819o = j12;
                    z11 = false;
                    this.f4820p = false;
                    this.f4817m = com.google.android.exoplayer2.C.TIME_UNSET;
                    z12 = true;
                    this.f4815j = true;
                } else {
                    z12 = true;
                    z11 = false;
                }
                if (i15 == 0) {
                    z11 = z12;
                }
                this.f4821q = z11;
            } else if (i15 == 184) {
                this.f4820p = z10;
            }
            c11 = c10;
            i12 = i14;
        }
        if (!this.f4816k) {
            aVar.a(bArr, i12, i13);
        }
        if (vVar != null) {
            vVar.a(bArr, i12, i13);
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
    @Override // G4.InterfaceC1144l
    public final void c(boolean z10) {
        this.f4807b.getClass();
        if (z10) {
            boolean z11 = this.f4820p;
            this.f4807b.e(this.f4819o, z11 ? 1 : 0, (int) (this.f4814i - this.f4818n), 0, null);
        }
    }

    @Override // G4.InterfaceC1144l
    public final void d(InterfaceC2808p interfaceC2808p, K.c cVar) {
        cVar.a();
        cVar.b();
        this.f4806a = cVar.f4711e;
        cVar.b();
        this.f4807b = interfaceC2808p.track(cVar.f4710d, 2);
        N n10 = this.f4808c;
        if (n10 != null) {
            n10.b(interfaceC2808p, cVar);
        }
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long j10, int i10) {
        this.f4817m = j10;
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
        D3.g.a(this.f4812g);
        a aVar = this.f4813h;
        aVar.f4823a = false;
        aVar.f4824b = 0;
        aVar.f4825c = 0;
        v vVar = this.f4811f;
        if (vVar != null) {
            vVar.c();
        }
        this.f4814i = 0L;
        this.f4815j = false;
        this.f4817m = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f4819o = com.google.android.exoplayer2.C.TIME_UNSET;
    }
}

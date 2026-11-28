package p134G4;

import android.util.Pair;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;
import p047C3.C0497K;
import p047C3.C0519d0;
import p069D3.C0779g;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: G4.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1531m implements InterfaceC1530l {

    /* JADX INFO: renamed from: r */
    public static final double[] f4832r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a */
    public String f4833a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8183M f4834b;

    /* JADX INFO: renamed from: c */
    public final C1518N f4835c;

    /* JADX INFO: renamed from: d */
    public final String f4836d;

    /* JADX INFO: renamed from: e */
    public final C0497K f4837e;

    /* JADX INFO: renamed from: f */
    public final C1540v f4838f;

    /* JADX INFO: renamed from: g */
    public final boolean[] f4839g = new boolean[4];

    /* JADX INFO: renamed from: h */
    public final a f4840h;

    /* JADX INFO: renamed from: i */
    public long f4841i;

    /* JADX INFO: renamed from: j */
    public boolean f4842j;

    /* JADX INFO: renamed from: k */
    public boolean f4843k;

    /* JADX INFO: renamed from: l */
    public long f4844l;

    /* JADX INFO: renamed from: m */
    public long f4845m;

    /* JADX INFO: renamed from: n */
    public long f4846n;

    /* JADX INFO: renamed from: o */
    public long f4847o;

    /* JADX INFO: renamed from: p */
    public boolean f4848p;

    /* JADX INFO: renamed from: q */
    public boolean f4849q;

    /* JADX INFO: renamed from: G4.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: e */
        public static final byte[] f4850e = {0, 0, 1};

        /* JADX INFO: renamed from: a */
        public boolean f4851a;

        /* JADX INFO: renamed from: b */
        public int f4852b;

        /* JADX INFO: renamed from: c */
        public int f4853c;

        /* JADX INFO: renamed from: d */
        public byte[] f4854d;

        /* JADX INFO: renamed from: a */
        public final void m2634a(byte[] bArr, int i10, int i11) {
            if (this.f4851a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f4854d;
                int length = bArr2.length;
                int i13 = this.f4852b + i12;
                if (length < i13) {
                    this.f4854d = Arrays.copyOf(bArr2, i13 * 2);
                }
                System.arraycopy(bArr, i10, this.f4854d, this.f4852b, i12);
                this.f4852b += i12;
            }
        }
    }

    public C1531m(C1518N c1518n, String str) {
        this.f4835c = c1518n;
        this.f4836d = str;
        a aVar = new a();
        aVar.f4854d = new byte[128];
        this.f4840h = aVar;
        if (c1518n != null) {
            this.f4838f = new C1540v(C13449BR.highlighted);
            this.f4837e = new C0497K();
        } else {
            this.f4838f = null;
            this.f4837e = null;
        }
        this.f4845m = C16311C.TIME_UNSET;
        this.f4847o = C16311C.TIME_UNSET;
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
    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: b */
    public final void mo2621b(C0497K c0497k) {
        a aVar;
        C1540v c1540v;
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
        this.f4834b.getClass();
        int i12 = c0497k.f1632b;
        int i13 = c0497k.f1633c;
        byte[] bArr = c0497k.f1631a;
        this.f4841i += (long) c0497k.m885a();
        this.f4834b.mo7219b(c0497k.m885a(), c0497k);
        while (true) {
            int iM1411b = C0779g.m1411b(bArr, i12, i13, this.f4839g);
            aVar = this.f4840h;
            c1540v = this.f4838f;
            if (iM1411b == i13) {
                break;
            }
            int i14 = iM1411b + 3;
            int i15 = c0497k.f1631a[i14] & 255;
            int i16 = iM1411b - i12;
            if (this.f4843k) {
                c10 = c11;
            } else {
                if (i16 > 0) {
                    aVar.m2634a(bArr, i12, iM1411b);
                }
                int i17 = i16 < 0 ? -i16 : 0;
                if (aVar.f4851a) {
                    int i18 = aVar.f4852b - i17;
                    aVar.f4852b = i18;
                    if (aVar.f4853c == 0 && i15 == 181) {
                        aVar.f4853c = i18;
                    } else {
                        aVar.f4851a = false;
                        String str = this.f4833a;
                        str.getClass();
                        byte[] bArrCopyOf = Arrays.copyOf(aVar.f4854d, aVar.f4852b);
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
                        C25739r.a aVar2 = new C25739r.a();
                        aVar2.f88880a = str;
                        aVar2.f88892m = C25700A.m32069n(this.f4836d);
                        aVar2.f88893n = C25700A.m32069n(MimeTypes.VIDEO_MPEG2);
                        aVar2.f88900u = i20;
                        aVar2.f88901v = i21;
                        aVar2.f88859A = f10;
                        aVar2.f88896q = Collections.singletonList(bArrCopyOf);
                        C25739r c25739r = new C25739r(aVar2);
                        int i23 = (bArrCopyOf[7] & 15) - 1;
                        if (i23 < 0 || i23 >= 8) {
                            j10 = 0;
                        } else {
                            double d10 = f4832r[i23];
                            byte b11 = bArrCopyOf[aVar.f4853c + 9];
                            int i24 = (b11 & 96) >> 5;
                            int i25 = b11 & 31;
                            if (i24 != i25) {
                                d10 = ((((double) i24) + 1.0d) / ((double) (i25 + 1))) * d10;
                            }
                            j10 = (long) (1000000.0d / d10);
                        }
                        Pair pairCreate = Pair.create(c25739r, Long.valueOf(j10));
                        this.f4834b.mo5385f((C25739r) pairCreate.first);
                        this.f4844l = ((Long) pairCreate.second).longValue();
                        this.f4843k = true;
                        c10 = 3;
                    }
                } else if (i15 == 179) {
                    aVar.f4851a = true;
                }
                c10 = 3;
                aVar.m2634a(a.f4850e, 0, 3);
            }
            if (c1540v == null) {
                z10 = true;
            } else {
                if (i16 > 0) {
                    c1540v.m2648a(bArr, i12, iM1411b);
                    i10 = 0;
                } else {
                    i10 = -i16;
                }
                if (c1540v.m2649b(i10)) {
                    int iM1422m = C0779g.m1422m(c1540v.f5027d, c1540v.f5028e);
                    int i26 = C0519d0.f1713a;
                    byte[] bArr2 = c1540v.f5027d;
                    C0497K c0497k2 = this.f4837e;
                    c0497k2.m881L(bArr2, iM1422m);
                    this.f4835c.m2619a(this.f4847o, c0497k2);
                }
                if (i15 == 178) {
                    z10 = true;
                    if (c0497k.f1631a[iM1411b + 2] == 1) {
                        c1540v.m2651d(i15);
                    }
                } else {
                    z10 = true;
                }
            }
            if (i15 == 0 || i15 == 179) {
                int i27 = i13 - iM1411b;
                if (this.f4849q && this.f4843k) {
                    long j11 = this.f4847o;
                    if (j11 != C16311C.TIME_UNSET) {
                        this.f4834b.mo5384e(j11, this.f4848p ? 1 : 0, ((int) (this.f4841i - this.f4846n)) - i27, i27, null);
                    }
                }
                if (!this.f4842j || this.f4849q) {
                    this.f4846n = this.f4841i - ((long) i27);
                    long j12 = this.f4845m;
                    if (j12 == C16311C.TIME_UNSET) {
                        long j13 = this.f4847o;
                        j12 = j13 != C16311C.TIME_UNSET ? j13 + this.f4844l : -9223372036854775807L;
                    }
                    this.f4847o = j12;
                    z11 = false;
                    this.f4848p = false;
                    this.f4845m = C16311C.TIME_UNSET;
                    z12 = true;
                    this.f4842j = true;
                } else {
                    z12 = true;
                    z11 = false;
                }
                if (i15 == 0) {
                    z11 = z12;
                }
                this.f4849q = z11;
            } else if (i15 == 184) {
                this.f4848p = z10;
            }
            c11 = c10;
            i12 = i14;
        }
        if (!this.f4843k) {
            aVar.m2634a(bArr, i12, i13);
        }
        if (c1540v != null) {
            c1540v.m2648a(bArr, i12, i13);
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
    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: c */
    public final void mo2622c(boolean z10) {
        this.f4834b.getClass();
        if (z10) {
            boolean z11 = this.f4848p;
            this.f4834b.mo5384e(this.f4847o, z11 ? 1 : 0, (int) (this.f4841i - this.f4846n), 0, null);
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: d */
    public final void mo2623d(InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        cVar.m2611a();
        cVar.m2612b();
        this.f4833a = cVar.f4733e;
        cVar.m2612b();
        this.f4834b = interfaceC8202p.track(cVar.f4732d, 2);
        C1518N c1518n = this.f4835c;
        if (c1518n != null) {
            c1518n.m2620b(interfaceC8202p, cVar);
        }
    }

    @Override // p134G4.InterfaceC1530l
    public final void packetStarted(long j10, int i10) {
        this.f4845m = j10;
    }

    @Override // p134G4.InterfaceC1530l
    public final void seek() {
        C0779g.m1410a(this.f4839g);
        a aVar = this.f4840h;
        aVar.f4851a = false;
        aVar.f4852b = 0;
        aVar.f4853c = 0;
        C1540v c1540v = this.f4838f;
        if (c1540v != null) {
            c1540v.m2650c();
        }
        this.f4841i = 0L;
        this.f4842j = false;
        this.f4845m = C16311C.TIME_UNSET;
        this.f4847o = C16311C.TIME_UNSET;
    }
}

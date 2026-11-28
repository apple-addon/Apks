package G4;

import C3.C1005x;
import C3.d0;
import J3.C1365w;
import Z3.C2793a;
import Z3.C2804l;
import Z3.InterfaceC2808p;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: G4.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1140h implements InterfaceC1144l {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final byte[] f4759x = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4760a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f4766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Z3.M f4767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Z3.M f4768i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4771m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4772n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4775q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4776r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4778t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Z3.M f4780v;
    public long w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.I f4761b = new C3.I(new byte[7], 7);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.K f4762c = new C3.K(Arrays.copyOf(f4759x, 10));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4773o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4774p = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f4777s = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f4779u = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4769j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4770k = 0;
    public int l = 256;

    public C1140h(String str, String str2, int i10, boolean z10) {
        this.f4760a = z10;
        this.f4763d = str;
        this.f4764e = i10;
        this.f4765f = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v11 */
    /* JADX WARN: Type inference failed for: r22v12 */
    /* JADX WARN: Type inference failed for: r22v13 */
    /* JADX WARN: Type inference failed for: r22v14 */
    /* JADX WARN: Type inference failed for: r22v15 */
    /* JADX WARN: Type inference failed for: r22v16 */
    /* JADX WARN: Type inference failed for: r22v17 */
    /* JADX WARN: Type inference failed for: r22v18 */
    /* JADX WARN: Type inference failed for: r22v19 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r22v8 */
    /* JADX WARN: Type inference failed for: r22v9 */
    /* JADX WARN: Type inference failed for: r24v0, types: [C3.K] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v3, types: [int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [C3.I] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // G4.InterfaceC1144l
    public final void b(C3.K k10) throws p509z3.B {
        ?? r10;
        int i10;
        ?? r11;
        ?? r12;
        char c10;
        int i11;
        boolean z10;
        ?? r22;
        ?? r13;
        int i12;
        ?? r23;
        ?? r24;
        ?? r14 = 0;
        int i13 = -1;
        int i14 = 2;
        ?? r15 = 1;
        this.f4767h.getClass();
        int i15 = d0.f1720a;
        while (k10.a() > 0) {
            int i16 = this.f4769j;
            ?? r16 = this.f4761b;
            int i17 = 4;
            int i18 = 3;
            C3.K k11 = this.f4762c;
            if (i16 == 0) {
                int i19 = 7;
                byte[] bArr = k10.f1638a;
                int i20 = k10.f1639b;
                int i21 = k10.f1640c;
                ?? r17 = r14;
                ?? r18 = r15;
                while (true) {
                    if (i20 < i21) {
                        int i22 = i20 + 1;
                        byte b10 = bArr[i20];
                        int i23 = i18;
                        int i24 = b10 & 255;
                        if (this.l == 512 && ((65280 | (((byte) i24) & 255)) & 65526) == 65520) {
                            if (this.f4772n) {
                                i10 = i13;
                                r22 = r18;
                            } else {
                                int i25 = i20 - 1;
                                k10.N(i20);
                                byte[] bArr2 = r16.f1630a;
                                if (k10.a() < r18) {
                                    r24 = r18;
                                } else {
                                    k10.k(bArr2, r17, r18);
                                    r16.m(i17);
                                    int iG = r16.g(r18);
                                    int i26 = this.f4773o;
                                    if (i26 == -1 || iG == i26) {
                                        if (this.f4774p != -1) {
                                            byte[] bArr3 = r16.f1630a;
                                            if (k10.a() < r18) {
                                                r22 = r18;
                                            } else {
                                                k10.k(bArr3, r17, r18);
                                                r16.m(2);
                                                i12 = 4;
                                                ?? r25 = r18;
                                                r24 = r25;
                                                if (r16.g(4) == this.f4774p) {
                                                    k10.N(i22);
                                                    r22 = r25;
                                                }
                                            }
                                            i10 = -1;
                                        } else {
                                            r22 = r18;
                                            i12 = 4;
                                        }
                                        byte[] bArr4 = r16.f1630a;
                                        if (k10.a() >= i12) {
                                            k10.k(bArr4, r17, i12);
                                            r16.m(14);
                                            int iG2 = r16.g(13);
                                            r24 = r22;
                                            if (iG2 >= i19) {
                                                byte[] bArr5 = k10.f1638a;
                                                int i27 = k10.f1640c;
                                                int i28 = i25 + iG2;
                                                if (i28 < i27) {
                                                    byte b11 = bArr5[i28];
                                                    i10 = -1;
                                                    if (b11 == -1) {
                                                        int i29 = i28 + 1;
                                                        if (i29 != i27) {
                                                            byte b12 = bArr5[i29];
                                                            r23 = r22;
                                                            if (((65280 | (b12 & 255)) & 65526) == 65520) {
                                                                r23 = r22;
                                                                if (((b12 & 8) >> 3) == iG) {
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        r23 = r22;
                                                        if (b11 == 73) {
                                                            int i30 = i28 + 1;
                                                            if (i30 != i27) {
                                                                r23 = r22;
                                                                if (bArr5[i30] == 68) {
                                                                    int i31 = i28 + 2;
                                                                    if (i31 != i27) {
                                                                        r23 = r22;
                                                                        if (bArr5[i31] == 51) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        i10 = -1;
                                    } else {
                                        r23 = r18;
                                        i10 = -1;
                                    }
                                    r12 = r23;
                                }
                                i10 = -1;
                                r23 = r24;
                                r12 = r23;
                            }
                            this.f4775q = (b10 & 8) >> 3;
                            this.f4771m = (b10 & 1) == 0 ? r22 : 0;
                            if (this.f4772n) {
                                r13 = r22;
                                this.f4769j = i23;
                                this.f4770k = 0;
                            } else {
                                ?? r19 = r22;
                                this.f4769j = r19 == true ? 1 : 0;
                                this.f4770k = 0;
                                r13 = r19;
                            }
                            k10.N(i22);
                            i14 = 2;
                            r10 = 0;
                            r11 = r13;
                        } else {
                            i10 = i13;
                            r12 = r18;
                        }
                        int i32 = this.l;
                        int i33 = i32 | i24;
                        if (i33 == 329) {
                            i14 = 2;
                            c10 = 256;
                            i11 = 3;
                            z10 = false;
                            this.l = 768;
                        } else if (i33 == 511) {
                            i14 = 2;
                            c10 = 256;
                            i11 = 3;
                            z10 = false;
                            this.l = 512;
                        } else if (i33 == 836) {
                            i14 = 2;
                            c10 = 256;
                            i11 = 3;
                            z10 = false;
                            this.l = 1024;
                        } else if (i33 != 1075) {
                            c10 = 256;
                            if (i32 != 256) {
                                this.l = 256;
                                i14 = 2;
                                i11 = 3;
                                z10 = false;
                            } else {
                                i14 = 2;
                                i11 = 3;
                                z10 = false;
                            }
                            i18 = i11;
                            i19 = 7;
                            r18 = r12 == true ? 1 : 0;
                            i13 = i10;
                            r17 = z10;
                            i17 = 4;
                        } else {
                            i14 = 2;
                            this.f4769j = 2;
                            this.f4770k = 3;
                            r10 = 0;
                            this.f4778t = 0;
                            k11.N(0);
                            k10.N(i22);
                            r11 = r12;
                        }
                        i20 = i22;
                        i18 = i11;
                        i19 = 7;
                        r18 = r12 == true ? 1 : 0;
                        i13 = i10;
                        r17 = z10;
                        i17 = 4;
                    } else {
                        r10 = r17;
                        i10 = i13;
                        r11 = r18;
                        k10.N(i20);
                    }
                    r15 = r11;
                    i13 = i10;
                    r14 = r10;
                }
            } else if (i16 != r15) {
                if (i16 == i14) {
                    byte[] bArr6 = k11.f1638a;
                    int iMin = Math.min(k10.a(), 10 - this.f4770k);
                    k10.k(bArr6, this.f4770k, iMin);
                    int i34 = this.f4770k + iMin;
                    this.f4770k = i34;
                    if (i34 == 10) {
                        this.f4768i.b(10, k11);
                        k11.N(6);
                        Z3.M m10 = this.f4768i;
                        int iZ = k11.z() + 10;
                        this.f4769j = 4;
                        this.f4770k = 10;
                        this.f4780v = m10;
                        this.w = 0L;
                        this.f4778t = iZ;
                    }
                } else if (i16 == 3) {
                    int i35 = this.f4771m ? 7 : 5;
                    byte[] bArr7 = r16.f1630a;
                    int iMin2 = Math.min(k10.a(), i35 - this.f4770k);
                    k10.k(bArr7, this.f4770k, iMin2);
                    int i36 = this.f4770k + iMin2;
                    this.f4770k = i36;
                    if (i36 == i35) {
                        r16.m(r14 == true ? 1 : 0);
                        if (this.f4776r) {
                            r16.o(10);
                        } else {
                            int iG3 = r16.g(i14) + (r15 == true ? 1 : 0);
                            if (iG3 != i14) {
                                C1005x.g("Detected audio object type: " + iG3 + ", but assuming AAC LC.");
                                iG3 = i14;
                            }
                            r16.o(5);
                            int iG4 = r16.g(3);
                            int i37 = this.f4774p;
                            byte b13 = (byte) (((iG3 << 3) & BR.isProfileEditMode) | ((i37 >> 1) & 7));
                            byte b14 = (byte) (((iG4 << 3) & 120) | ((i37 << 7) & 128));
                            byte[] bArr8 = new byte[i14];
                            bArr8[r14 == true ? 1 : 0] = b13;
                            bArr8[r15 == true ? 1 : 0] = b14;
                            C2793a.C0310a c0310aB = C2793a.b(new C3.I(bArr8, i14), r14);
                            z3.r.a aVar = new z3.r.a();
                            aVar.f86947a = this.f4766g;
                            aVar.f86958m = p509z3.A.n(this.f4765f);
                            aVar.f86959n = p509z3.A.n(MimeTypes.AUDIO_AAC);
                            aVar.f86956j = c0310aB.f28023c;
                            aVar.f86931F = c0310aB.f28022b;
                            aVar.f86932G = c0310aB.f28021a;
                            aVar.f86962q = Collections.singletonList(bArr8);
                            aVar.f86950d = this.f4763d;
                            aVar.f86952f = this.f4764e;
                            p509z3.r rVar = new p509z3.r(aVar);
                            this.f4777s = 1024000000 / ((long) rVar.f86886H);
                            this.f4767h.f(rVar);
                            this.f4776r = r15;
                        }
                        r16.o(4);
                        int iG5 = r16.g(13);
                        int i38 = iG5 - 7;
                        if (this.f4771m) {
                            i38 = iG5 - 9;
                        }
                        Z3.M m11 = this.f4767h;
                        long j10 = this.f4777s;
                        this.f4769j = 4;
                        this.f4770k = r14 == true ? 1 : 0;
                        this.f4780v = m11;
                        this.w = j10;
                        this.f4778t = i38;
                    }
                } else {
                    if (i16 != 4) {
                        throw new IllegalStateException();
                    }
                    int iMin3 = Math.min(k10.a(), this.f4778t - this.f4770k);
                    this.f4780v.b(iMin3, k10);
                    int i39 = this.f4770k + iMin3;
                    this.f4770k = i39;
                    if (i39 == this.f4778t) {
                        F3.m.y(this.f4779u != com.google.android.exoplayer2.C.TIME_UNSET ? r15 == true ? 1 : 0 : r14 == true ? 1 : 0);
                        this.f4780v.e(this.f4779u, 1, this.f4778t, 0, null);
                        this.f4779u += this.w;
                        this.f4769j = r14 == true ? 1 : 0;
                        this.f4770k = r14 == true ? 1 : 0;
                        this.l = 256;
                    }
                }
            } else if (k10.a() != 0) {
                r16.f1630a[r14 == true ? 1 : 0] = k10.f1638a[k10.f1639b];
                r16.m(i14);
                int iG6 = r16.g(4);
                int i40 = this.f4774p;
                if (i40 == i13 || iG6 == i40) {
                    if (!this.f4772n) {
                        this.f4772n = r15;
                        this.f4773o = this.f4775q;
                        this.f4774p = iG6;
                    }
                    this.f4769j = 3;
                    this.f4770k = r14 == true ? 1 : 0;
                } else {
                    this.f4772n = r14;
                    this.f4769j = r14 == true ? 1 : 0;
                    this.f4770k = r14 == true ? 1 : 0;
                    this.l = 256;
                }
            }
        }
    }

    @Override // G4.InterfaceC1144l
    public final void d(InterfaceC2808p interfaceC2808p, K.c cVar) {
        cVar.a();
        cVar.b();
        this.f4766g = cVar.f4711e;
        cVar.b();
        Z3.M mTrack = interfaceC2808p.track(cVar.f4710d, 1);
        this.f4767h = mTrack;
        this.f4780v = mTrack;
        if (!this.f4760a) {
            this.f4768i = new C2804l();
            return;
        }
        cVar.a();
        cVar.b();
        Z3.M mTrack2 = interfaceC2808p.track(cVar.f4710d, 5);
        this.f4768i = mTrack2;
        z3.r.a aVar = new z3.r.a();
        cVar.b();
        aVar.f86947a = cVar.f4711e;
        aVar.f86958m = p509z3.A.n(this.f4765f);
        aVar.f86959n = p509z3.A.n(MimeTypes.APPLICATION_ID3);
        C1365w.a(aVar, mTrack2);
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long j10, int i10) {
        this.f4779u = j10;
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
        this.f4779u = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f4772n = false;
        this.f4769j = 0;
        this.f4770k = 0;
        this.l = 256;
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean z10) {
    }
}

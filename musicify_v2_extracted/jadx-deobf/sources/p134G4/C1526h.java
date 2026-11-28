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
import p112F3.C1255m;
import p195J3.C2531w;
import p521Z3.C8187a;
import p521Z3.C8198l;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25739r;

/* JADX INFO: renamed from: G4.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1526h implements InterfaceC1530l {

    /* JADX INFO: renamed from: x */
    public static final byte[] f4783x = {73, 68, 51};

    /* JADX INFO: renamed from: a */
    public final boolean f4784a;

    /* JADX INFO: renamed from: d */
    public final String f4787d;

    /* JADX INFO: renamed from: e */
    public final int f4788e;

    /* JADX INFO: renamed from: f */
    public final String f4789f;

    /* JADX INFO: renamed from: g */
    public String f4790g;

    /* JADX INFO: renamed from: h */
    public InterfaceC8183M f4791h;

    /* JADX INFO: renamed from: i */
    public InterfaceC8183M f4792i;

    /* JADX INFO: renamed from: m */
    public boolean f4796m;

    /* JADX INFO: renamed from: n */
    public boolean f4797n;

    /* JADX INFO: renamed from: q */
    public int f4800q;

    /* JADX INFO: renamed from: r */
    public boolean f4801r;

    /* JADX INFO: renamed from: t */
    public int f4803t;

    /* JADX INFO: renamed from: v */
    public InterfaceC8183M f4805v;

    /* JADX INFO: renamed from: w */
    public long f4806w;

    /* JADX INFO: renamed from: b */
    public final C0495I f4785b = new C0495I(new byte[7], 7);

    /* JADX INFO: renamed from: c */
    public final C0497K f4786c = new C0497K(Arrays.copyOf(f4783x, 10));

    /* JADX INFO: renamed from: o */
    public int f4798o = -1;

    /* JADX INFO: renamed from: p */
    public int f4799p = -1;

    /* JADX INFO: renamed from: s */
    public long f4802s = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: u */
    public long f4804u = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: j */
    public int f4793j = 0;

    /* JADX INFO: renamed from: k */
    public int f4794k = 0;

    /* JADX INFO: renamed from: l */
    public int f4795l = 256;

    public C1526h(String str, String str2, int i10, boolean z10) {
        this.f4784a = z10;
        this.f4787d = str;
        this.f4788e = i10;
        this.f4789f = str2;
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
    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: b */
    public final void mo2621b(C0497K c0497k) throws C25701B {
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
        this.f4791h.getClass();
        int i15 = C0519d0.f1713a;
        while (c0497k.m885a() > 0) {
            int i16 = this.f4793j;
            ?? r16 = this.f4785b;
            int i17 = 4;
            int i18 = 3;
            C0497K c0497k2 = this.f4786c;
            if (i16 == 0) {
                int i19 = 7;
                byte[] bArr = c0497k.f1631a;
                int i20 = c0497k.f1632b;
                int i21 = c0497k.f1633c;
                ?? r17 = r14;
                ?? r18 = r15;
                while (true) {
                    if (i20 < i21) {
                        int i22 = i20 + 1;
                        byte b10 = bArr[i20];
                        int i23 = i18;
                        int i24 = b10 & 255;
                        if (this.f4795l == 512 && ((65280 | (((byte) i24) & 255)) & 65526) == 65520) {
                            if (this.f4797n) {
                                i10 = i13;
                                r22 = r18;
                            } else {
                                int i25 = i20 - 1;
                                c0497k.m883N(i20);
                                byte[] bArr2 = r16.f1623a;
                                if (c0497k.m885a() < r18) {
                                    r24 = r18;
                                } else {
                                    c0497k.m892k(bArr2, r17, r18);
                                    r16.m861m(i17);
                                    int iM855g = r16.m855g(r18);
                                    int i26 = this.f4798o;
                                    if (i26 == -1 || iM855g == i26) {
                                        if (this.f4799p != -1) {
                                            byte[] bArr3 = r16.f1623a;
                                            if (c0497k.m885a() < r18) {
                                                r22 = r18;
                                            } else {
                                                c0497k.m892k(bArr3, r17, r18);
                                                r16.m861m(2);
                                                i12 = 4;
                                                ?? r25 = r18;
                                                r24 = r25;
                                                if (r16.m855g(4) == this.f4799p) {
                                                    c0497k.m883N(i22);
                                                    r22 = r25;
                                                }
                                            }
                                            i10 = -1;
                                        } else {
                                            r22 = r18;
                                            i12 = 4;
                                        }
                                        byte[] bArr4 = r16.f1623a;
                                        if (c0497k.m885a() >= i12) {
                                            c0497k.m892k(bArr4, r17, i12);
                                            r16.m861m(14);
                                            int iM855g2 = r16.m855g(13);
                                            r24 = r22;
                                            if (iM855g2 >= i19) {
                                                byte[] bArr5 = c0497k.f1631a;
                                                int i27 = c0497k.f1633c;
                                                int i28 = i25 + iM855g2;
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
                                                                if (((b12 & 8) >> 3) == iM855g) {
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
                            this.f4800q = (b10 & 8) >> 3;
                            this.f4796m = (b10 & 1) == 0 ? r22 : 0;
                            if (this.f4797n) {
                                r13 = r22;
                                this.f4793j = i23;
                                this.f4794k = 0;
                            } else {
                                ?? r19 = r22;
                                this.f4793j = r19 == true ? 1 : 0;
                                this.f4794k = 0;
                                r13 = r19;
                            }
                            c0497k.m883N(i22);
                            i14 = 2;
                            r10 = 0;
                            r11 = r13;
                        } else {
                            i10 = i13;
                            r12 = r18;
                        }
                        int i32 = this.f4795l;
                        int i33 = i32 | i24;
                        if (i33 == 329) {
                            i14 = 2;
                            c10 = 256;
                            i11 = 3;
                            z10 = false;
                            this.f4795l = 768;
                        } else if (i33 == 511) {
                            i14 = 2;
                            c10 = 256;
                            i11 = 3;
                            z10 = false;
                            this.f4795l = 512;
                        } else if (i33 == 836) {
                            i14 = 2;
                            c10 = 256;
                            i11 = 3;
                            z10 = false;
                            this.f4795l = 1024;
                        } else if (i33 != 1075) {
                            c10 = 256;
                            if (i32 != 256) {
                                this.f4795l = 256;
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
                            this.f4793j = 2;
                            this.f4794k = 3;
                            r10 = 0;
                            this.f4803t = 0;
                            c0497k2.m883N(0);
                            c0497k.m883N(i22);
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
                        c0497k.m883N(i20);
                    }
                    r15 = r11;
                    i13 = i10;
                    r14 = r10;
                }
            } else if (i16 != r15) {
                if (i16 == i14) {
                    byte[] bArr6 = c0497k2.f1631a;
                    int iMin = Math.min(c0497k.m885a(), 10 - this.f4794k);
                    c0497k.m892k(bArr6, this.f4794k, iMin);
                    int i34 = this.f4794k + iMin;
                    this.f4794k = i34;
                    if (i34 == 10) {
                        this.f4792i.mo7219b(10, c0497k2);
                        c0497k2.m883N(6);
                        InterfaceC8183M interfaceC8183M = this.f4792i;
                        int iM907z = c0497k2.m907z() + 10;
                        this.f4793j = 4;
                        this.f4794k = 10;
                        this.f4805v = interfaceC8183M;
                        this.f4806w = 0L;
                        this.f4803t = iM907z;
                    }
                } else if (i16 == 3) {
                    int i35 = this.f4796m ? 7 : 5;
                    byte[] bArr7 = r16.f1623a;
                    int iMin2 = Math.min(c0497k.m885a(), i35 - this.f4794k);
                    c0497k.m892k(bArr7, this.f4794k, iMin2);
                    int i36 = this.f4794k + iMin2;
                    this.f4794k = i36;
                    if (i36 == i35) {
                        r16.m861m(r14 == true ? 1 : 0);
                        if (this.f4801r) {
                            r16.m863o(10);
                        } else {
                            int iM855g3 = r16.m855g(i14) + (r15 == true ? 1 : 0);
                            if (iM855g3 != i14) {
                                C0550x.m1062g("Detected audio object type: " + iM855g3 + ", but assuming AAC LC.");
                                iM855g3 = i14;
                            }
                            r16.m863o(5);
                            int iM855g4 = r16.m855g(3);
                            int i37 = this.f4799p;
                            byte b13 = (byte) (((iM855g3 << 3) & C13449BR.isProfileEditMode) | ((i37 >> 1) & 7));
                            byte b14 = (byte) (((iM855g4 << 3) & 120) | ((i37 << 7) & 128));
                            byte[] bArr8 = new byte[i14];
                            bArr8[r14 == true ? 1 : 0] = b13;
                            bArr8[r15 == true ? 1 : 0] = b14;
                            C8187a.a aVarM10709b = C8187a.m10709b(new C0495I(bArr8, i14), r14);
                            C25739r.a aVar = new C25739r.a();
                            aVar.f88880a = this.f4790g;
                            aVar.f88892m = C25700A.m32069n(this.f4789f);
                            aVar.f88893n = C25700A.m32069n(MimeTypes.AUDIO_AAC);
                            aVar.f88889j = aVarM10709b.f28419c;
                            aVar.f88864F = aVarM10709b.f28418b;
                            aVar.f88865G = aVarM10709b.f28417a;
                            aVar.f88896q = Collections.singletonList(bArr8);
                            aVar.f88883d = this.f4787d;
                            aVar.f88885f = this.f4788e;
                            C25739r c25739r = new C25739r(aVar);
                            this.f4802s = 1024000000 / ((long) c25739r.f88817H);
                            this.f4791h.mo5385f(c25739r);
                            this.f4801r = r15;
                        }
                        r16.m863o(4);
                        int iM855g5 = r16.m855g(13);
                        int i38 = iM855g5 - 7;
                        if (this.f4796m) {
                            i38 = iM855g5 - 9;
                        }
                        InterfaceC8183M interfaceC8183M2 = this.f4791h;
                        long j10 = this.f4802s;
                        this.f4793j = 4;
                        this.f4794k = r14 == true ? 1 : 0;
                        this.f4805v = interfaceC8183M2;
                        this.f4806w = j10;
                        this.f4803t = i38;
                    }
                } else {
                    if (i16 != 4) {
                        throw new IllegalStateException();
                    }
                    int iMin3 = Math.min(c0497k.m885a(), this.f4803t - this.f4794k);
                    this.f4805v.mo7219b(iMin3, c0497k);
                    int i39 = this.f4794k + iMin3;
                    this.f4794k = i39;
                    if (i39 == this.f4803t) {
                        C1255m.m2211y(this.f4804u != C16311C.TIME_UNSET ? r15 == true ? 1 : 0 : r14 == true ? 1 : 0);
                        this.f4805v.mo5384e(this.f4804u, 1, this.f4803t, 0, null);
                        this.f4804u += this.f4806w;
                        this.f4793j = r14 == true ? 1 : 0;
                        this.f4794k = r14 == true ? 1 : 0;
                        this.f4795l = 256;
                    }
                }
            } else if (c0497k.m885a() != 0) {
                r16.f1623a[r14 == true ? 1 : 0] = c0497k.f1631a[c0497k.f1632b];
                r16.m861m(i14);
                int iM855g6 = r16.m855g(4);
                int i40 = this.f4799p;
                if (i40 == i13 || iM855g6 == i40) {
                    if (!this.f4797n) {
                        this.f4797n = r15;
                        this.f4798o = this.f4800q;
                        this.f4799p = iM855g6;
                    }
                    this.f4793j = 3;
                    this.f4794k = r14 == true ? 1 : 0;
                } else {
                    this.f4797n = r14;
                    this.f4793j = r14 == true ? 1 : 0;
                    this.f4794k = r14 == true ? 1 : 0;
                    this.f4795l = 256;
                }
            }
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: d */
    public final void mo2623d(InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        cVar.m2611a();
        cVar.m2612b();
        this.f4790g = cVar.f4733e;
        cVar.m2612b();
        InterfaceC8183M interfaceC8183MTrack = interfaceC8202p.track(cVar.f4732d, 1);
        this.f4791h = interfaceC8183MTrack;
        this.f4805v = interfaceC8183MTrack;
        if (!this.f4784a) {
            this.f4792i = new C8198l();
            return;
        }
        cVar.m2611a();
        cVar.m2612b();
        InterfaceC8183M interfaceC8183MTrack2 = interfaceC8202p.track(cVar.f4732d, 5);
        this.f4792i = interfaceC8183MTrack2;
        C25739r.a aVar = new C25739r.a();
        cVar.m2612b();
        aVar.f88880a = cVar.f4733e;
        aVar.f88892m = C25700A.m32069n(this.f4789f);
        aVar.f88893n = C25700A.m32069n(MimeTypes.APPLICATION_ID3);
        C2531w.m4039a(aVar, interfaceC8183MTrack2);
    }

    @Override // p134G4.InterfaceC1530l
    public final void packetStarted(long j10, int i10) {
        this.f4804u = j10;
    }

    @Override // p134G4.InterfaceC1530l
    public final void seek() {
        this.f4804u = C16311C.TIME_UNSET;
        this.f4797n = false;
        this.f4793j = 0;
        this.f4794k = 0;
        this.f4795l = 256;
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: c */
    public final void mo2622c(boolean z10) {
    }
}

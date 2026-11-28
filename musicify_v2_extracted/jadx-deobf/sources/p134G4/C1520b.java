package p134G4;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Objects;
import p047C3.C0495I;
import p047C3.C0497K;
import p112F3.C1255m;
import p521Z3.C8188b;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: G4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1520b implements InterfaceC1530l {

    /* JADX INFO: renamed from: a */
    public final C0495I f4742a;

    /* JADX INFO: renamed from: b */
    public final C0497K f4743b;

    /* JADX INFO: renamed from: c */
    public final String f4744c;

    /* JADX INFO: renamed from: d */
    public final int f4745d;

    /* JADX INFO: renamed from: e */
    public final String f4746e;

    /* JADX INFO: renamed from: f */
    public String f4747f;

    /* JADX INFO: renamed from: g */
    public InterfaceC8183M f4748g;

    /* JADX INFO: renamed from: h */
    public int f4749h;

    /* JADX INFO: renamed from: i */
    public int f4750i;

    /* JADX INFO: renamed from: j */
    public boolean f4751j;

    /* JADX INFO: renamed from: k */
    public long f4752k;

    /* JADX INFO: renamed from: l */
    public C25739r f4753l;

    /* JADX INFO: renamed from: m */
    public int f4754m;

    /* JADX INFO: renamed from: n */
    public long f4755n;

    public C1520b(String str) {
        this(null, 0, str);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0212  */
    /* JADX WARN: Code duplicated, block: B:149:0x0254  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: b */
    public final void mo2621b(C0497K c0497k) {
        int i10;
        int iM10710a;
        int i11;
        int i12;
        int i13;
        String str;
        int i14;
        byte b10;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        this.f4748g.getClass();
        while (c0497k.m885a() > 0) {
            int i26 = this.f4749h;
            C0497K c0497k2 = this.f4743b;
            if (i26 == 0) {
                while (c0497k.m885a() > 0) {
                    if (this.f4751j) {
                        int iM870A = c0497k.m870A();
                        if (iM870A == 119) {
                            this.f4751j = false;
                            this.f4749h = 1;
                            byte[] bArr = c0497k2.f1631a;
                            bArr[0] = 11;
                            bArr[1] = 119;
                            this.f4750i = 2;
                            break;
                        }
                        this.f4751j = iM870A == 11;
                    } else {
                        this.f4751j = c0497k.m870A() == 11;
                    }
                }
            } else if (i26 == 1) {
                byte[] bArr2 = c0497k2.f1631a;
                int iMin = Math.min(c0497k.m885a(), 128 - this.f4750i);
                c0497k.m892k(bArr2, this.f4750i, iMin);
                int i27 = this.f4750i + iMin;
                this.f4750i = i27;
                if (i27 == 128) {
                    C0495I c0495i = this.f4742a;
                    c0495i.m861m(0);
                    int iM853e = c0495i.m853e();
                    c0495i.m863o(40);
                    Object[] objArr = c0495i.m855g(5) > 10;
                    c0495i.m861m(iM853e);
                    int[] iArr = C8188b.f28423d;
                    int[] iArr2 = C8188b.f28421b;
                    if (objArr == true) {
                        c0495i.m863o(16);
                        int iM855g = c0495i.m855g(2);
                        if (iM855g == 0) {
                            b10 = 0;
                        } else if (iM855g != 1) {
                            b10 = iM855g != 2 ? (byte) -1 : (byte) 2;
                        } else {
                            b10 = 1;
                        }
                        c0495i.m863o(3);
                        iM10710a = (c0495i.m855g(11) + 1) * 2;
                        int iM855g2 = c0495i.m855g(2);
                        if (iM855g2 == 3) {
                            i14 = C8188b.f28422c[c0495i.m855g(2)];
                            i15 = 3;
                            i16 = 6;
                        } else {
                            int iM855g3 = c0495i.m855g(2);
                            int i28 = C8188b.f28420a[iM855g3];
                            i14 = iArr2[iM855g2];
                            i15 = iM855g3;
                            i16 = i28;
                        }
                        i13 = i16 * 256;
                        int i29 = (iM10710a * i14) / (i16 * 32);
                        int iM855g4 = c0495i.m855g(3);
                        boolean zM854f = c0495i.m854f();
                        i12 = iArr[iM855g4] + (zM854f ? 1 : 0);
                        c0495i.m863o(10);
                        if (c0495i.m854f()) {
                            c0495i.m863o(8);
                        }
                        if (iM855g4 == 0) {
                            c0495i.m863o(5);
                            if (c0495i.m854f()) {
                                c0495i.m863o(8);
                            }
                        }
                        if (b10 == 1 && c0495i.m854f()) {
                            c0495i.m863o(16);
                        }
                        if (c0495i.m854f()) {
                            if (iM855g4 > 2) {
                                c0495i.m863o(2);
                            }
                            if ((iM855g4 & 1) == 0 || iM855g4 <= 2) {
                                i21 = 6;
                            } else {
                                i21 = 6;
                                c0495i.m863o(6);
                            }
                            if ((iM855g4 & 4) != 0) {
                                c0495i.m863o(i21);
                            }
                            if (zM854f && c0495i.m854f()) {
                                c0495i.m863o(5);
                            }
                            if (b10 != 0) {
                                i17 = i15;
                            } else {
                                if (c0495i.m854f()) {
                                    i22 = 6;
                                    c0495i.m863o(6);
                                } else {
                                    i22 = 6;
                                }
                                if (iM855g4 == 0 && c0495i.m854f()) {
                                    c0495i.m863o(i22);
                                }
                                if (c0495i.m854f()) {
                                    c0495i.m863o(i22);
                                }
                                int iM855g5 = c0495i.m855g(2);
                                if (iM855g5 == 1) {
                                    c0495i.m863o(5);
                                    i24 = 2;
                                } else {
                                    if (iM855g5 == 2) {
                                        c0495i.m863o(12);
                                    } else if (iM855g5 == 3) {
                                        int iM855g6 = c0495i.m855g(5);
                                        if (c0495i.m854f()) {
                                            c0495i.m863o(5);
                                            if (c0495i.m854f()) {
                                                i25 = 4;
                                                c0495i.m863o(4);
                                            } else {
                                                i25 = 4;
                                            }
                                            if (c0495i.m854f()) {
                                                c0495i.m863o(i25);
                                            }
                                            if (c0495i.m854f()) {
                                                c0495i.m863o(i25);
                                            }
                                            if (c0495i.m854f()) {
                                                c0495i.m863o(i25);
                                            }
                                            if (c0495i.m854f()) {
                                                c0495i.m863o(i25);
                                            }
                                            if (c0495i.m854f()) {
                                                c0495i.m863o(i25);
                                            }
                                            if (c0495i.m854f()) {
                                                c0495i.m863o(i25);
                                            }
                                            if (c0495i.m854f()) {
                                                if (c0495i.m854f()) {
                                                    c0495i.m863o(i25);
                                                }
                                                if (c0495i.m854f()) {
                                                    c0495i.m863o(i25);
                                                }
                                            }
                                        }
                                        if (c0495i.m854f()) {
                                            c0495i.m863o(5);
                                            if (c0495i.m854f()) {
                                                c0495i.m863o(7);
                                                if (c0495i.m854f()) {
                                                    i23 = 8;
                                                    c0495i.m863o(8);
                                                } else {
                                                    i23 = 8;
                                                }
                                            } else {
                                                i23 = 8;
                                            }
                                        } else {
                                            i23 = 8;
                                        }
                                        i24 = 2;
                                        c0495i.m863o((iM855g6 + 2) * i23);
                                        c0495i.m851c();
                                    }
                                    i24 = 2;
                                }
                                if (iM855g4 < i24) {
                                    if (c0495i.m854f()) {
                                        c0495i.m863o(14);
                                    }
                                    if (iM855g4 == 0 && c0495i.m854f()) {
                                        c0495i.m863o(14);
                                    }
                                }
                                if (c0495i.m854f()) {
                                    i17 = i15;
                                    if (i17 == 0) {
                                        c0495i.m863o(5);
                                    } else {
                                        for (int i30 = 0; i30 < i16; i30++) {
                                            if (c0495i.m854f()) {
                                                c0495i.m863o(5);
                                            }
                                        }
                                    }
                                } else {
                                    i17 = i15;
                                }
                            }
                        } else {
                            i17 = i15;
                        }
                        if (c0495i.m854f()) {
                            c0495i.m863o(5);
                            if (iM855g4 == 2) {
                                c0495i.m863o(4);
                            }
                            if (iM855g4 >= 6) {
                                c0495i.m863o(2);
                            }
                            if (c0495i.m854f()) {
                                i20 = 8;
                                c0495i.m863o(8);
                            } else {
                                i20 = 8;
                            }
                            if (iM855g4 == 0 && c0495i.m854f()) {
                                c0495i.m863o(i20);
                            }
                            i18 = 3;
                            if (iM855g2 < 3) {
                                c0495i.m862n();
                            }
                        } else {
                            i18 = 3;
                        }
                        if (b10 == 0 && i17 != i18) {
                            c0495i.m862n();
                        }
                        if (b10 == 2 && (i17 == i18 || c0495i.m854f())) {
                            i19 = 6;
                            c0495i.m863o(6);
                        } else {
                            i19 = 6;
                        }
                        str = (c0495i.m854f() && c0495i.m855g(i19) == 1 && c0495i.m855g(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
                        i10 = i29;
                    } else {
                        c0495i.m863o(32);
                        int iM855g7 = c0495i.m855g(2);
                        String str2 = iM855g7 == 3 ? null : MimeTypes.AUDIO_AC3;
                        int iM855g8 = c0495i.m855g(6);
                        i10 = C8188b.f28424e[iM855g8 / 2] * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                        iM10710a = C8188b.m10710a(iM855g7, iM855g8);
                        c0495i.m863o(8);
                        int iM855g9 = c0495i.m855g(3);
                        if ((iM855g9 & 1) == 0 || iM855g9 == 1) {
                            i11 = 2;
                        } else {
                            i11 = 2;
                            c0495i.m863o(2);
                        }
                        if ((iM855g9 & 4) != 0) {
                            c0495i.m863o(i11);
                        }
                        if (iM855g9 == i11) {
                            c0495i.m863o(i11);
                        }
                        int i31 = iM855g7 < 3 ? iArr2[iM855g7] : -1;
                        i12 = iArr[iM855g9] + (c0495i.m854f() ? 1 : 0);
                        String str3 = str2;
                        i13 = 1536;
                        str = str3;
                        i14 = i31;
                    }
                    C25739r c25739r = this.f4753l;
                    if (c25739r == null || i12 != c25739r.f88816G || i14 != c25739r.f88817H || !Objects.equals(str, c25739r.f88847o)) {
                        C25739r.a aVar = new C25739r.a();
                        aVar.f88880a = this.f4747f;
                        aVar.f88892m = C25700A.m32069n(this.f4746e);
                        aVar.f88893n = C25700A.m32069n(str);
                        aVar.f88864F = i12;
                        aVar.f88865G = i14;
                        aVar.f88883d = this.f4744c;
                        aVar.f88885f = this.f4745d;
                        aVar.f88888i = i10;
                        if (MimeTypes.AUDIO_AC3.equals(str)) {
                            aVar.f88887h = i10;
                        }
                        C25739r c25739r2 = new C25739r(aVar);
                        this.f4753l = c25739r2;
                        this.f4748g.mo5385f(c25739r2);
                    }
                    this.f4754m = iM10710a;
                    this.f4752k = (((long) i13) * 1000000) / ((long) this.f4753l.f88817H);
                    c0497k2.m883N(0);
                    this.f4748g.mo7219b(128, c0497k2);
                    this.f4749h = 2;
                }
            } else if (i26 == 2) {
                int iMin2 = Math.min(c0497k.m885a(), this.f4754m - this.f4750i);
                this.f4748g.mo7219b(iMin2, c0497k);
                int i32 = this.f4750i + iMin2;
                this.f4750i = i32;
                if (i32 == this.f4754m) {
                    C1255m.m2211y(this.f4755n != C16311C.TIME_UNSET);
                    this.f4748g.mo5384e(this.f4755n, 1, this.f4754m, 0, null);
                    this.f4755n += this.f4752k;
                    this.f4749h = 0;
                }
            }
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: d */
    public final void mo2623d(InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        cVar.m2611a();
        cVar.m2612b();
        this.f4747f = cVar.f4733e;
        cVar.m2612b();
        this.f4748g = interfaceC8202p.track(cVar.f4732d, 1);
    }

    @Override // p134G4.InterfaceC1530l
    public final void packetStarted(long j10, int i10) {
        this.f4755n = j10;
    }

    @Override // p134G4.InterfaceC1530l
    public final void seek() {
        this.f4749h = 0;
        this.f4750i = 0;
        this.f4751j = false;
        this.f4755n = C16311C.TIME_UNSET;
    }

    public C1520b(String str, int i10, String str2) {
        C0495I c0495i = new C0495I(new byte[128], 128);
        this.f4742a = c0495i;
        this.f4743b = new C0497K(c0495i.f1623a);
        this.f4749h = 0;
        this.f4755n = C16311C.TIME_UNSET;
        this.f4744c = str;
        this.f4745d = i10;
        this.f4746e = str2;
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: c */
    public final void mo2622c(boolean z10) {
    }
}

package p633f4;

import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p047C3.C0495I;
import p047C3.C0497K;
import p118F9.C1357c;
import p195J3.C2531w;
import p521Z3.C8173C;
import p521Z3.C8175E;
import p521Z3.C8187a;
import p521Z3.C8190d;
import p521Z3.C8196j;
import p521Z3.C8198l;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: f4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18388b implements InterfaceC8200n {

    /* JADX INFO: renamed from: a */
    public final C0497K f59418a = new C0497K(4);

    /* JADX INFO: renamed from: b */
    public final C0497K f59419b = new C0497K(9);

    /* JADX INFO: renamed from: c */
    public final C0497K f59420c = new C0497K(11);

    /* JADX INFO: renamed from: d */
    public final C0497K f59421d = new C0497K();

    /* JADX INFO: renamed from: e */
    public final C18389c f59422e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8202p f59423f;

    /* JADX INFO: renamed from: g */
    public int f59424g;

    /* JADX INFO: renamed from: h */
    public boolean f59425h;

    /* JADX INFO: renamed from: i */
    public long f59426i;

    /* JADX INFO: renamed from: j */
    public int f59427j;

    /* JADX INFO: renamed from: k */
    public int f59428k;

    /* JADX INFO: renamed from: l */
    public int f59429l;

    /* JADX INFO: renamed from: m */
    public long f59430m;

    /* JADX INFO: renamed from: n */
    public boolean f59431n;

    /* JADX INFO: renamed from: o */
    public C18387a f59432o;

    /* JADX INFO: renamed from: p */
    public C18391e f59433p;

    public C18388b() {
        C18389c c18389c = new C18389c(new C8198l());
        c18389c.f59434b = C16311C.TIME_UNSET;
        c18389c.f59435c = new long[0];
        c18389c.f59436d = new long[0];
        this.f59422e = c18389c;
        this.f59424g = 1;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        this.f59423f = interfaceC8202p;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        C0497K c0497k = this.f59418a;
        C8196j c8196j = (C8196j) interfaceC8201o;
        c8196j.peekFully(c0497k.f1631a, 0, 3, false);
        c0497k.m883N(0);
        if (c0497k.m873D() == 4607062) {
            c8196j.peekFully(c0497k.f1631a, 0, 2, false);
            c0497k.m883N(0);
            if ((c0497k.m877H() & C13449BR.isSeeAllInvisible) == 0) {
                c8196j.peekFully(c0497k.f1631a, 0, 4, false);
                c0497k.m883N(0);
                int iM894m = c0497k.m894m();
                c8196j.f28491f = 0;
                c8196j.m10725c(iM894m, false);
                c8196j.peekFully(c0497k.f1631a, 0, 4, false);
                c0497k.m883N(0);
                if (c0497k.m894m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x029f  */
    /* JADX WARN: Code duplicated, block: B:102:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:145:0x039f  */
    /* JADX WARN: Code duplicated, block: B:146:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:184:0x03ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0170  */
    /* JADX WARN: Code duplicated, block: B:95:0x028a  */
    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        long j10;
        long j11;
        int i10;
        long j12;
        boolean z10;
        boolean z11;
        long j13;
        this.f59423f.getClass();
        while (true) {
            int i11 = this.f59424g;
            if (i11 == 1) {
                C0497K c0497k = this.f59419b;
                if (!((C8196j) interfaceC8201o).readFully(c0497k.f1631a, 0, 9, true)) {
                    return -1;
                }
                c0497k.m883N(0);
                c0497k.m884O(4);
                int iM870A = c0497k.m870A();
                boolean z12 = (iM870A & 4) != 0;
                boolean z13 = (iM870A & 1) != 0;
                if (z12 && this.f59432o == null) {
                    this.f59432o = new C18387a(this.f59423f.track(8, 1));
                }
                if (z13 && this.f59433p == null) {
                    this.f59433p = new C18391e(this.f59423f.track(9, 2));
                }
                this.f59423f.endTracks();
                this.f59427j = c0497k.m894m() - 5;
                this.f59424g = 2;
            } else if (i11 == 2) {
                ((C8196j) interfaceC8201o).m10730h(this.f59427j, false);
                this.f59427j = 0;
                this.f59424g = 3;
            } else if (i11 == 3) {
                C0497K c0497k2 = this.f59420c;
                if (!((C8196j) interfaceC8201o).readFully(c0497k2.f1631a, 0, 11, true)) {
                    return -1;
                }
                c0497k2.m883N(0);
                this.f59428k = c0497k2.m870A();
                this.f59429l = c0497k2.m873D();
                this.f59430m = c0497k2.m873D();
                this.f59430m = (((long) (c0497k2.m870A() << 24)) | this.f59430m) * 1000;
                c0497k2.m884O(3);
                this.f59424g = 4;
            } else {
                if (i11 != 4) {
                    throw new IllegalStateException();
                }
                boolean z14 = this.f59425h;
                C18389c c18389c = this.f59422e;
                if (z14) {
                    j10 = this.f59426i + this.f59430m;
                } else {
                    if (c18389c.f59434b == C16311C.TIME_UNSET) {
                        j11 = 0;
                    } else {
                        j10 = this.f59430m;
                    }
                    i10 = this.f59428k;
                    if (i10 == 8 || this.f59432o == null) {
                        if (i10 == 9 || this.f59433p == null) {
                            j12 = -9223372036854775807L;
                            if (i10 == 18 || this.f59431n) {
                                ((C8196j) interfaceC8201o).m10730h(this.f59429l, false);
                                z10 = false;
                                z11 = false;
                            } else {
                                C0497K c0497kM24552f = m24552f((C8196j) interfaceC8201o);
                                c18389c.getClass();
                                c18389c.getClass();
                                if (c0497kM24552f.m870A() == 2 && "onMetaData".equals(C18389c.m24555c(c0497kM24552f)) && c0497kM24552f.m885a() != 0 && c0497kM24552f.m870A() == 8) {
                                    HashMap<String, Object> mapM24554b = C18389c.m24554b(c0497kM24552f);
                                    Object obj = mapM24554b.get("duration");
                                    double d10 = 1000000.0d;
                                    if (obj instanceof Double) {
                                        double dDoubleValue = ((Double) obj).doubleValue();
                                        if (dDoubleValue > 0.0d) {
                                            c18389c.f59434b = (long) (dDoubleValue * 1000000.0d);
                                        }
                                    }
                                    Object obj2 = mapM24554b.get("keyframes");
                                    if (obj2 instanceof Map) {
                                        Map map = (Map) obj2;
                                        Object obj3 = map.get("filepositions");
                                        Object obj4 = map.get("times");
                                        if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                            List list = (List) obj3;
                                            List list2 = (List) obj4;
                                            int size = list2.size();
                                            c18389c.f59435c = new long[size];
                                            c18389c.f59436d = new long[size];
                                            int i12 = 0;
                                            while (i12 < size) {
                                                Object obj5 = list.get(i12);
                                                Object obj6 = list2.get(i12);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    c18389c.f59435c = new long[0];
                                                    c18389c.f59436d = new long[0];
                                                    break;
                                                }
                                                double d11 = d10;
                                                c18389c.f59435c[i12] = (long) (((Double) obj6).doubleValue() * d11);
                                                c18389c.f59436d[i12] = ((Double) obj5).longValue();
                                                i12++;
                                                d10 = d11;
                                            }
                                        }
                                    }
                                }
                                long j14 = c18389c.f59434b;
                                if (j14 != C16311C.TIME_UNSET) {
                                    this.f59423f.mo5365b(new C8173C(j14, c18389c.f59436d, c18389c.f59435c));
                                    this.f59431n = true;
                                }
                            }
                        } else {
                            if (!this.f59431n) {
                                this.f59423f.mo5365b(new InterfaceC8176F.b(C16311C.TIME_UNSET));
                                this.f59431n = true;
                            }
                            C18391e c18391e = this.f59433p;
                            C0497K c0497kM24552f2 = m24552f((C8196j) interfaceC8201o);
                            c18391e.getClass();
                            int iM870A2 = c0497kM24552f2.m870A();
                            int i13 = (iM870A2 >> 4) & 15;
                            int i14 = iM870A2 & 15;
                            if (i14 != 7) {
                                throw new AbstractC18390d.a(C1357c.m2282a(i14, "Video format not supported: "));
                            }
                            c18391e.f59443g = i13;
                            if (i13 != 5) {
                                int iM870A3 = c0497kM24552f2.m870A();
                                c0497kM24552f2.m887f(3);
                                byte[] bArr = c0497kM24552f2.f1631a;
                                int i15 = c0497kM24552f2.f1632b;
                                int i16 = i15 + 1;
                                c0497kM24552f2.f1632b = i16;
                                int i17 = ((bArr[i15] & 255) << 24) >> 8;
                                j12 = -9223372036854775807L;
                                int i18 = i15 + 2;
                                c0497kM24552f2.f1632b = i18;
                                int i19 = ((bArr[i16] & 255) << 8) | i17;
                                c0497kM24552f2.f1632b = i15 + 3;
                                long j15 = (((long) ((bArr[i18] & 255) | i19)) * 1000) + j11;
                                boolean z15 = true;
                                InterfaceC8183M interfaceC8183M = c18391e.f59437a;
                                if (iM870A3 != 0 || c18391e.f59441e) {
                                    if (iM870A3 == 1 && c18391e.f59441e) {
                                        int i20 = c18391e.f59443g == 1 ? 1 : 0;
                                        if (c18391e.f59442f || i20 != 0) {
                                            C0497K c0497k3 = c18391e.f59439c;
                                            byte[] bArr2 = c0497k3.f1631a;
                                            bArr2[0] = 0;
                                            bArr2[1] = 0;
                                            bArr2[2] = 0;
                                            int i21 = 4 - c18391e.f59440d;
                                            int i22 = 0;
                                            while (c0497kM24552f2.m885a() > 0) {
                                                c0497kM24552f2.m892k(c0497k3.f1631a, i21, c18391e.f59440d);
                                                c0497k3.m883N(0);
                                                int iM874E = c0497k3.m874E();
                                                C0497K c0497k4 = c18391e.f59438b;
                                                c0497k4.m883N(0);
                                                interfaceC8183M.mo7219b(4, c0497k4);
                                                interfaceC8183M.mo7219b(iM874E, c0497kM24552f2);
                                                i22 = i22 + 4 + iM874E;
                                            }
                                            c18391e.f59437a.mo5384e(j15, i20, i22, 0, null);
                                            c18391e.f59442f = true;
                                        }
                                    }
                                    if (z15) {
                                        z11 = true;
                                    }
                                    z10 = true;
                                } else {
                                    byte[] bArr3 = new byte[c0497kM24552f2.m885a()];
                                    C0497K c0497k5 = new C0497K(bArr3);
                                    c0497kM24552f2.m892k(bArr3, 0, c0497kM24552f2.m885a());
                                    C8190d c8190dM10716a = C8190d.m10716a(c0497k5);
                                    c18391e.f59440d = c8190dM10716a.f28438b;
                                    C25739r.a aVar = new C25739r.a();
                                    aVar.f88892m = C25700A.m32069n("video/x-flv");
                                    aVar.f88893n = C25700A.m32069n(MimeTypes.VIDEO_H264);
                                    aVar.f88889j = c8190dM10716a.f28448l;
                                    aVar.f88900u = c8190dM10716a.f28439c;
                                    aVar.f88901v = c8190dM10716a.f28440d;
                                    aVar.f88859A = c8190dM10716a.f28447k;
                                    aVar.f88896q = c8190dM10716a.f28437a;
                                    C2531w.m4039a(aVar, interfaceC8183M);
                                    c18391e.f59441e = true;
                                }
                                z15 = false;
                                if (z15) {
                                    z11 = true;
                                }
                                z10 = true;
                            } else {
                                j12 = -9223372036854775807L;
                            }
                        }
                        z11 = false;
                        z10 = true;
                    } else {
                        if (!this.f59431n) {
                            this.f59423f.mo5365b(new InterfaceC8176F.b(C16311C.TIME_UNSET));
                            this.f59431n = true;
                        }
                        C18387a c18387a = this.f59432o;
                        C0497K c0497kM24552f3 = m24552f((C8196j) interfaceC8201o);
                        if (c18387a.f59415b) {
                            c0497kM24552f3.m884O(1);
                        } else {
                            int iM870A4 = c0497kM24552f3.m870A();
                            int i23 = (iM870A4 >> 4) & 15;
                            c18387a.f59417d = i23;
                            InterfaceC8183M interfaceC8183M2 = c18387a.f59437a;
                            if (i23 == 2) {
                                int i24 = C18387a.f59414e[(iM870A4 >> 2) & 3];
                                C25739r.a aVar2 = new C25739r.a();
                                aVar2.f88892m = C25700A.m32069n("video/x-flv");
                                aVar2.f88893n = C25700A.m32069n(MimeTypes.AUDIO_MPEG);
                                aVar2.f88864F = 1;
                                aVar2.f88865G = i24;
                                C2531w.m4039a(aVar2, interfaceC8183M2);
                                c18387a.f59416c = true;
                            } else if (i23 == 7 || i23 == 8) {
                                String str = i23 == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW;
                                C25739r.a aVar3 = new C25739r.a();
                                aVar3.f88892m = C25700A.m32069n("video/x-flv");
                                aVar3.f88893n = C25700A.m32069n(str);
                                aVar3.f88864F = 1;
                                aVar3.f88865G = 8000;
                                C2531w.m4039a(aVar3, interfaceC8183M2);
                                c18387a.f59416c = true;
                            } else if (i23 != 10) {
                                throw new AbstractC18390d.a("Audio format not supported: " + c18387a.f59417d);
                            }
                            c18387a.f59415b = true;
                        }
                        int i25 = c18387a.f59417d;
                        InterfaceC8183M interfaceC8183M3 = c18387a.f59437a;
                        z11 = true;
                        if (i25 == 2) {
                            int iM885a = c0497kM24552f3.m885a();
                            interfaceC8183M3.mo7219b(iM885a, c0497kM24552f3);
                            c18387a.f59437a.mo5384e(j11, 1, iM885a, 0, null);
                        } else {
                            int iM870A5 = c0497kM24552f3.m870A();
                            if (iM870A5 == 0 && !c18387a.f59416c) {
                                int iM885a2 = c0497kM24552f3.m885a();
                                byte[] bArr4 = new byte[iM885a2];
                                c0497kM24552f3.m892k(bArr4, 0, iM885a2);
                                C8187a.a aVarM10709b = C8187a.m10709b(new C0495I(bArr4, iM885a2), false);
                                C25739r.a aVar4 = new C25739r.a();
                                aVar4.f88892m = C25700A.m32069n("video/x-flv");
                                aVar4.f88893n = C25700A.m32069n(MimeTypes.AUDIO_AAC);
                                aVar4.f88889j = aVarM10709b.f28419c;
                                aVar4.f88864F = aVarM10709b.f28418b;
                                aVar4.f88865G = aVarM10709b.f28417a;
                                aVar4.f88896q = Collections.singletonList(bArr4);
                                C2531w.m4039a(aVar4, interfaceC8183M3);
                                c18387a.f59416c = true;
                            } else if (c18387a.f59417d != 10 || iM870A5 == 1) {
                                int iM885a3 = c0497kM24552f3.m885a();
                                interfaceC8183M3.mo7219b(iM885a3, c0497kM24552f3);
                                c18387a.f59437a.mo5384e(j11, 1, iM885a3, 0, null);
                            }
                            z11 = false;
                        }
                        z10 = true;
                        j12 = -9223372036854775807L;
                    }
                    if (!this.f59425h && z11) {
                        this.f59425h = true;
                        if (c18389c.f59434b == j12) {
                            j13 = -this.f59430m;
                        } else {
                            j13 = 0;
                        }
                        this.f59426i = j13;
                    }
                    this.f59427j = 4;
                    this.f59424g = 2;
                    if (z10) {
                        return 0;
                    }
                }
                j11 = j10;
                i10 = this.f59428k;
                if (i10 == 8) {
                    if (i10 == 9) {
                        j12 = -9223372036854775807L;
                        if (i10 == 18) {
                        }
                        ((C8196j) interfaceC8201o).m10730h(this.f59429l, false);
                        z10 = false;
                        z11 = false;
                    } else {
                        j12 = -9223372036854775807L;
                        if (i10 == 18) {
                        }
                        ((C8196j) interfaceC8201o).m10730h(this.f59429l, false);
                        z10 = false;
                        z11 = false;
                    }
                } else if (i10 == 9) {
                    j12 = -9223372036854775807L;
                    if (i10 == 18) {
                    }
                    ((C8196j) interfaceC8201o).m10730h(this.f59429l, false);
                    z10 = false;
                    z11 = false;
                } else {
                    j12 = -9223372036854775807L;
                    if (i10 == 18) {
                    }
                    ((C8196j) interfaceC8201o).m10730h(this.f59429l, false);
                    z10 = false;
                    z11 = false;
                }
                if (!this.f59425h) {
                    this.f59425h = true;
                    if (c18389c.f59434b == j12) {
                        j13 = -this.f59430m;
                    } else {
                        j13 = 0;
                    }
                    this.f59426i = j13;
                }
                this.f59427j = 4;
                this.f59424g = 2;
                if (z10) {
                    return 0;
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final C0497K m24552f(C8196j c8196j) throws IOException {
        int i10 = this.f59429l;
        C0497K c0497k = this.f59421d;
        byte[] bArr = c0497k.f1631a;
        if (i10 > bArr.length) {
            c0497k.m881L(new byte[Math.max(bArr.length * 2, i10)], 0);
        } else {
            c0497k.m883N(0);
        }
        c0497k.m882M(this.f59429l);
        c8196j.readFully(c0497k.f1631a, 0, this.f59429l, false);
        return c0497k;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        if (j10 == 0) {
            this.f59424g = 1;
            this.f59425h = false;
        } else {
            this.f59424g = 3;
        }
        this.f59427j = 0;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}

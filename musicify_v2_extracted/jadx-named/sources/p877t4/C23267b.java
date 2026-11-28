package p877t4;

import android.util.Pair;
import com.apple.android.music.playback.player.AudioVariantThreshold;
import com.apple.android.music.playback.player.metadata.MetadataItem;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.util.MimeTypes;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import p000A.C0004e;
import p003A3.C0051f;
import p047C3.C0495I;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0532k;
import p047C3.C0534l;
import p047C3.C0550x;
import p069D3.AbstractC0776d;
import p069D3.C0773a;
import p069D3.C0774b;
import p069D3.C0775c;
import p069D3.C0777e;
import p069D3.C0778f;
import p069D3.C0779g;
import p112F3.C1255m;
import p174I3.C2212d;
import p195J3.C2454F;
import p195J3.C2495e;
import p292Nj.C4060K;
import p413Tf.C6464f;
import p413Tf.InterfaceC6463e;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p512Yf.C7992b;
import p521Z3.C8171A;
import p521Z3.C8187a;
import p521Z3.C8188b;
import p521Z3.C8189c;
import p521Z3.C8190d;
import p521Z3.C8203q;
import p521Z3.C8212z;
import p773n4.C20740e;
import p773n4.C20744i;
import p773n4.C20745j;
import p773n4.C20748m;
import p789o4.C21049c;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25732k;
import p987z3.C25733l;
import p987z3.C25737p;
import p987z3.C25739r;
import p987z3.C25747z;

/* JADX INFO: renamed from: t4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23267b {

    /* JADX INFO: renamed from: a */
    public static final byte[] f77611a;

    /* JADX INFO: renamed from: t4.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f77612a;

        /* JADX INFO: renamed from: b */
        public final long f77613b;

        public a(long j10, long j11) {
            this.f77612a = j10;
            this.f77613b = j11;
        }
    }

    /* JADX INFO: renamed from: t4.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f77614a;

        /* JADX INFO: renamed from: b */
        public int f77615b;

        /* JADX INFO: renamed from: c */
        public int f77616c;

        /* JADX INFO: renamed from: d */
        public long f77617d;

        /* JADX INFO: renamed from: e */
        public final boolean f77618e;

        /* JADX INFO: renamed from: f */
        public final C0497K f77619f;

        /* JADX INFO: renamed from: g */
        public final C0497K f77620g;

        /* JADX INFO: renamed from: h */
        public int f77621h;

        /* JADX INFO: renamed from: i */
        public int f77622i;

        public b(C0497K c0497k, C0497K c0497k2, boolean z10) throws C25701B {
            this.f77620g = c0497k;
            this.f77619f = c0497k2;
            this.f77618e = z10;
            c0497k2.m883N(12);
            this.f77614a = c0497k2.m874E();
            c0497k.m883N(12);
            this.f77622i = c0497k.m874E();
            C8203q.m10741a("first_chunk must be 1", c0497k.m894m() == 1);
            this.f77615b = -1;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m29568a() {
            int i10 = this.f77615b + 1;
            this.f77615b = i10;
            if (i10 == this.f77614a) {
                return false;
            }
            boolean z10 = this.f77618e;
            C0497K c0497k = this.f77619f;
            this.f77617d = z10 ? c0497k.m876G() : c0497k.m872C();
            if (this.f77615b == this.f77621h) {
                C0497K c0497k2 = this.f77620g;
                this.f77616c = c0497k2.m874E();
                c0497k2.m884O(4);
                int i11 = this.f77622i - 1;
                this.f77622i = i11;
                this.f77621h = i11 > 0 ? c0497k2.m874E() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: t4.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f77623a;

        /* JADX INFO: renamed from: b */
        public final byte[] f77624b;

        /* JADX INFO: renamed from: c */
        public final long f77625c;

        /* JADX INFO: renamed from: d */
        public final long f77626d;

        public c(String str, byte[] bArr, long j10, long j11) {
            this.f77623a = str;
            this.f77624b = bArr;
            this.f77625c = j10;
            this.f77626d = j11;
        }
    }

    /* JADX INFO: renamed from: t4.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final f f77627a;

        public d(f fVar) {
            this.f77627a = fVar;
        }
    }

    /* JADX INFO: renamed from: t4.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        /* JADX INFO: renamed from: a */
        int mo29569a();

        int getSampleCount();

        int readNextSampleSize();
    }

    /* JADX INFO: renamed from: t4.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final boolean f77628a;

        /* JADX INFO: renamed from: b */
        public final boolean f77629b;

        /* JADX INFO: renamed from: c */
        public final boolean f77630c;

        public f(boolean z10, boolean z11, boolean z12) {
            this.f77628a = z10;
            this.f77629b = z11;
            this.f77630c = z12;
        }
    }

    /* JADX INFO: renamed from: t4.b$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public final C23278m[] f77631a;

        /* JADX INFO: renamed from: b */
        public C25739r f77632b;

        /* JADX INFO: renamed from: c */
        public int f77633c;

        /* JADX INFO: renamed from: d */
        public int f77634d = 0;

        public g(int i10) {
            this.f77631a = new C23278m[i10];
        }
    }

    /* JADX INFO: renamed from: t4.b$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements e {

        /* JADX INFO: renamed from: a */
        public final int f77635a;

        /* JADX INFO: renamed from: b */
        public final int f77636b;

        /* JADX INFO: renamed from: c */
        public final C0497K f77637c;

        public h(AbstractC0776d.b bVar, C25739r c25739r) {
            C0497K c0497k = bVar.f2550b;
            this.f77637c = c0497k;
            c0497k.m883N(12);
            int iM874E = c0497k.m874E();
            if (MimeTypes.AUDIO_RAW.equals(c25739r.f88847o)) {
                int iM1005s = C0519d0.m1005s(c25739r.f88818I) * c25739r.f88816G;
                if (iM874E % iM1005s != 0) {
                    C0550x.m1062g("Audio sample size mismatch. stsd sample size: " + iM1005s + ", stsz sample size: " + iM874E);
                    iM874E = iM1005s;
                }
            }
            this.f77635a = iM874E == 0 ? -1 : iM874E;
            this.f77636b = c0497k.m874E();
        }

        @Override // p877t4.C23267b.e
        /* JADX INFO: renamed from: a */
        public final int mo29569a() {
            return this.f77635a;
        }

        @Override // p877t4.C23267b.e
        public final int getSampleCount() {
            return this.f77636b;
        }

        @Override // p877t4.C23267b.e
        public final int readNextSampleSize() {
            int i10 = this.f77635a;
            return i10 == -1 ? this.f77637c.m874E() : i10;
        }
    }

    /* JADX INFO: renamed from: t4.b$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements e {

        /* JADX INFO: renamed from: a */
        public final C0497K f77638a;

        /* JADX INFO: renamed from: b */
        public final int f77639b;

        /* JADX INFO: renamed from: c */
        public final int f77640c;

        /* JADX INFO: renamed from: d */
        public int f77641d;

        /* JADX INFO: renamed from: e */
        public int f77642e;

        public i(AbstractC0776d.b bVar) {
            C0497K c0497k = bVar.f2550b;
            this.f77638a = c0497k;
            c0497k.m883N(12);
            this.f77640c = c0497k.m874E() & 255;
            this.f77639b = c0497k.m874E();
        }

        @Override // p877t4.C23267b.e
        /* JADX INFO: renamed from: a */
        public final int mo29569a() {
            return -1;
        }

        @Override // p877t4.C23267b.e
        public final int getSampleCount() {
            return this.f77639b;
        }

        @Override // p877t4.C23267b.e
        public final int readNextSampleSize() {
            C0497K c0497k = this.f77638a;
            int i10 = this.f77640c;
            if (i10 == 8) {
                return c0497k.m870A();
            }
            if (i10 == 16) {
                return c0497k.m877H();
            }
            int i11 = this.f77641d;
            this.f77641d = i11 + 1;
            if (i11 % 2 != 0) {
                return this.f77642e & 15;
            }
            int iM870A = c0497k.m870A();
            this.f77642e = iM870A;
            return (iM870A & 240) >> 4;
        }
    }

    /* JADX INFO: renamed from: t4.b$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j {

        /* JADX INFO: renamed from: a */
        public final d f77643a;

        public j(d dVar) {
            this.f77643a = dVar;
        }
    }

    static {
        int i10 = C0519d0.f1713a;
        f77611a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: a */
    public static void m29557a(C0497K c0497k) {
        int i10 = c0497k.f1632b;
        c0497k.m884O(4);
        if (c0497k.m894m() != 1751411826) {
            i10 += 4;
        }
        c0497k.m883N(i10);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:160:0x0258  */
    /* JADX WARN: Code duplicated, block: B:162:0x0261  */
    /* JADX WARN: Code duplicated, block: B:164:0x0266  */
    /* JADX WARN: Code duplicated, block: B:167:0x0278  */
    /* JADX WARN: Code duplicated, block: B:169:0x028f  */
    /* JADX WARN: Code duplicated, block: B:171:0x029f  */
    /* JADX WARN: Code duplicated, block: B:174:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:175:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:178:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:180:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:182:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:184:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:185:0x0300  */
    /* JADX WARN: Code duplicated, block: B:188:0x0315  */
    /* JADX WARN: Code duplicated, block: B:193:0x0321  */
    /* JADX WARN: Code duplicated, block: B:221:0x0469  */
    /* JADX WARN: Code duplicated, block: B:292:0x061a  */
    /* JADX WARN: Code duplicated, block: B:304:0x0641  */
    /* JADX WARN: Code duplicated, block: B:310:0x064e  */
    /* JADX WARN: Code duplicated, block: B:37:0x009a  */
    /* JADX WARN: Code duplicated, block: B:390:0x075b  */
    /* JADX WARN: Code duplicated, block: B:574:0x0bc2  */
    /* JADX WARN: Code duplicated, block: B:576:0x0bc9  */
    /* JADX WARN: Code duplicated, block: B:578:0x0bcf  */
    /* JADX WARN: Code duplicated, block: B:580:0x0bd2  */
    /* JADX WARN: Code duplicated, block: B:584:0x0bdd  */
    /* JADX WARN: Code duplicated, block: B:586:0x0be6  */
    /* JADX WARN: Code duplicated, block: B:587:0x0be8  */
    /* JADX WARN: Code duplicated, block: B:591:0x0bf4 A[LOOP:19: B:582:0x0bd7->B:591:0x0bf4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:594:0x0bfe  */
    /* JADX WARN: Code duplicated, block: B:596:0x0c08  */
    /* JADX WARN: Code duplicated, block: B:598:0x0c10  */
    /* JADX WARN: Code duplicated, block: B:601:0x0c20  */
    /* JADX WARN: Code duplicated, block: B:603:0x0c28 A[LOOP:17: B:599:0x0c1a->B:603:0x0c28, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:608:0x0c3e  */
    /* JADX WARN: Code duplicated, block: B:610:0x0c46 A[LOOP:18: B:606:0x0c38->B:610:0x0c46, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:614:0x0c77  */
    /* JADX WARN: Code duplicated, block: B:616:0x0c81  */
    /* JADX WARN: Code duplicated, block: B:617:0x0c95  */
    /* JADX WARN: Code duplicated, block: B:620:0x0ca2  */
    /* JADX WARN: Code duplicated, block: B:621:0x0ca8  */
    /* JADX WARN: Code duplicated, block: B:680:0x0c30 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:681:0x0c32 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:0x0c4e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:683:0x0c50 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:684:0x0bfa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:685:0x0bf2 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static void m29558b(C0497K c0497k, int i10, int i11, int i12, int i13, String str, boolean z10, C25737p c25737p, g gVar, int i14) throws C25701B {
        int i15;
        int i16;
        int iM877H;
        int iM894m;
        int iRound;
        int i17;
        int i18;
        C25737p c25737pM32146a;
        String str2;
        int iM956A;
        String strM3980a;
        List<byte[]> listM9120F;
        c cVar;
        int iM894m2;
        boolean z11;
        int iM894m3;
        String str3;
        List<byte[]> listM9119E;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z12;
        int i25;
        int iM894m4;
        boolean z13;
        c cVar2;
        String str4;
        c cVarM29559c;
        byte[] bArr;
        int i26;
        C0497K c0497k2;
        int i27;
        int i28;
        int i29;
        c cVar3;
        char c10;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        boolean zM854f;
        int iM855g;
        int iM855g2;
        int i38;
        boolean z14;
        int i39;
        int i40;
        boolean zM854f2;
        int i41;
        int iM855g3;
        int i42;
        boolean z15;
        String str5;
        int iM870A;
        byte[] bArr2;
        int iM870A2;
        String str6;
        byte[] bArr3;
        C6809l0 c6809l0M9120F;
        C0497K c0497k3 = c0497k;
        int i43 = i10;
        int i44 = i12;
        c0497k3.m883N(i11 + 16);
        if (z10) {
            int iM877H2 = c0497k3.m877H();
            c0497k3.m884O(6);
            i15 = iM877H2;
        } else {
            c0497k3.m884O(8);
            i15 = 0;
        }
        int i45 = 268435456;
        int i46 = 32;
        if (i15 == 0 || i15 == 1) {
            i16 = 2;
            iM877H = c0497k3.m877H();
            c0497k3.m884O(6);
            int iM871B = c0497k3.m871B();
            c0497k3.m883N(c0497k3.f1632b - 4);
            iM894m = c0497k3.m894m();
            if (i15 == 1) {
                c0497k3.m884O(16);
            }
            iRound = iM871B;
            i17 = -1;
        } else {
            if (i15 != 2) {
                return;
            }
            c0497k3.m884O(16);
            i16 = 2;
            iRound = (int) Math.round(Double.longBitsToDouble(c0497k3.m902u()));
            iM877H = c0497k3.m874E();
            c0497k3.m884O(4);
            int iM874E = c0497k3.m874E();
            int iM874E2 = c0497k3.m874E();
            boolean z16 = (iM874E2 & 1) != 0;
            boolean z17 = (iM874E2 & 2) != 0;
            if (z16) {
                if (z17 || iM874E != 32) {
                    i17 = -1;
                } else {
                    i17 = 4;
                }
            } else if (iM874E == 8) {
                i17 = 3;
            } else if (iM874E == 16) {
                i17 = z17 ? 268435456 : 2;
            } else if (iM874E == 24) {
                i17 = z17 ? 1342177280 : 21;
            } else if (iM874E == 32) {
                i17 = z17 ? 1610612736 : 22;
            } else {
                i17 = -1;
            }
            c0497k3.m884O(8);
            iM894m = 0;
        }
        int i47 = 8;
        if (i43 == 1767992678) {
            i18 = 1;
            iRound = -1;
            iM877H = -1;
        } else {
            if (i43 == 1935764850) {
                iRound = 8000;
            } else if (i43 == 1935767394) {
                iRound = 16000;
            } else {
                i18 = 1;
            }
            iM877H = 1;
            i18 = 1;
        }
        int i48 = c0497k3.f1632b;
        if (i43 == 1701733217) {
            Pair<Integer, C23278m> pairM29564h = m29564h(c0497k3, i11, i44);
            if (pairM29564h != null) {
                int iIntValue = ((Integer) pairM29564h.first).intValue();
                c25737pM32146a = c25737p == null ? null : c25737p.m32146a(((C23278m) pairM29564h.second).f77775b);
                if (c25737pM32146a != null) {
                    int i49 = 0;
                    while (i49 < c25737pM32146a.f88754d) {
                        C25737p.b bVar = c25737pM32146a.f88751a[i49];
                        int i50 = iIntValue;
                        boolean zEquals = C25732k.f88697e.equals(bVar.f88756b);
                        C23278m c23278m = (C23278m) pairM29564h.second;
                        boolean z18 = c23278m.f77774a;
                        byte[] bArr4 = bVar.f88759e;
                        int i51 = bArr4 != null ? i18 : 0;
                        boolean zEquals2 = Arrays.equals(c23278m.f77776c.f28392b, new byte[16]);
                        if (zEquals && z18 && i51 != 0 && zEquals2) {
                            System.arraycopy(C23274i.m29588b(bArr4), 0, ((C23278m) pairM29564h.second).f77776c.f28392b, 0, 16);
                        }
                        i49++;
                        iIntValue = i50;
                    }
                }
                gVar.f77631a[i14] = (C23278m) pairM29564h.second;
                i43 = iIntValue;
            } else {
                c25737pM32146a = c25737p;
            }
            c0497k3.m883N(i48);
        } else {
            c25737pM32146a = c25737p;
        }
        String str7 = "audio/mhm1";
        if (i43 == 1633889587) {
            str2 = MimeTypes.AUDIO_AC3;
        } else if (i43 == 1700998451) {
            str2 = MimeTypes.AUDIO_E_AC3;
        } else if (i43 == 1633889588) {
            str2 = MimeTypes.AUDIO_AC4;
        } else if (i43 == 1685353315) {
            str2 = MimeTypes.AUDIO_DTS;
        } else if (i43 == 1685353320 || i43 == 1685353324) {
            str2 = MimeTypes.AUDIO_DTS_HD;
        } else if (i43 == 1685353317) {
            str2 = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (i43 == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (i43 == 1935764850) {
            str2 = MimeTypes.AUDIO_AMR_NB;
        } else {
            if (i43 != 1935767394) {
                if (i43 == 1936684916) {
                    i45 = i16;
                    str2 = MimeTypes.AUDIO_RAW;
                } else if (i43 == 1953984371) {
                    str2 = MimeTypes.AUDIO_RAW;
                } else if (i43 == 1819304813) {
                    if (i17 == -1) {
                        i45 = i16;
                    } else {
                        i45 = i17;
                    }
                    str2 = MimeTypes.AUDIO_RAW;
                } else if (i43 == 778924082 || i43 == 778924083) {
                    str2 = MimeTypes.AUDIO_MPEG;
                } else if (i43 == 1835557169) {
                    str2 = "audio/mha1";
                } else if (i43 == 1835560241) {
                    str2 = "audio/mhm1";
                } else if (i43 == 1634492771) {
                    str2 = MimeTypes.AUDIO_ALAC;
                } else if (i43 == 1634492791) {
                    str2 = MimeTypes.AUDIO_ALAW;
                } else if (i43 == 1970037111) {
                    str2 = MimeTypes.AUDIO_MLAW;
                } else if (i43 == 1332770163) {
                    str2 = MimeTypes.AUDIO_OPUS;
                } else if (i43 == 1716281667) {
                    str2 = MimeTypes.AUDIO_FLAC;
                } else if (i43 == 1835823201) {
                    str2 = MimeTypes.AUDIO_TRUEHD;
                } else if (i43 == 1767992678) {
                    str2 = "audio/iamf";
                } else {
                    i45 = i17;
                    str2 = null;
                }
                iM956A = i45;
                strM3980a = null;
                listM9120F = null;
                cVar = null;
                a aVar = null;
                while (i48 - i11 < i44) {
                    c0497k3.m883N(i48);
                    iM894m2 = c0497k3.m894m();
                    if (iM894m2 > 0) {
                        z11 = i18;
                    } else {
                        z11 = 0;
                    }
                    iM956A = iM956A;
                    C8203q.m10741a("childAtomSize must be positive", z11);
                    iM894m3 = c0497k3.m894m();
                    strM3980a = strM3980a;
                    if (iM894m3 == 1835557187) {
                        c0497k3.m883N(i48 + 8);
                        int i52 = i18;
                        c0497k3.m884O(i52);
                        iM870A2 = c0497k3.m870A();
                        c0497k3.m884O(i52);
                        if (Objects.equals(str2, str7)) {
                            str6 = String.format("mhm1.%02X", Integer.valueOf(iM870A2));
                        } else {
                            str6 = String.format("mha1.%02X", Integer.valueOf(iM870A2));
                        }
                        strM3980a = str6;
                        int iM877H3 = c0497k3.m877H();
                        bArr3 = new byte[iM877H3];
                        str3 = str2;
                        c0497k3.m892k(bArr3, 0, iM877H3);
                        if (listM9120F == null) {
                            c6809l0M9120F = AbstractC6765E.m9119E(bArr3);
                        } else {
                            c6809l0M9120F = AbstractC6765E.m9120F(bArr3, listM9120F.get(0));
                        }
                        str7 = str7;
                        listM9119E = c6809l0M9120F;
                        iM894m2 = iM894m2;
                    } else {
                        str3 = str2;
                        if (iM894m3 == 1835557200) {
                            c0497k3.m883N(i48 + 8);
                            iM870A = c0497k3.m870A();
                            if (iM870A > 0) {
                                bArr2 = new byte[iM870A];
                                c0497k3.m892k(bArr2, 0, iM870A);
                                if (listM9120F == null) {
                                    listM9120F = AbstractC6765E.m9119E(bArr2);
                                } else {
                                    listM9120F = AbstractC6765E.m9120F(listM9120F.get(0), bArr2);
                                }
                            }
                            listM9119E = listM9120F;
                        } else {
                            if (iM894m3 != 1702061171 || (z10 && iM894m3 == 2002876005)) {
                                str7 = str7;
                                listM9119E = listM9120F;
                                i19 = iM894m2;
                                i20 = i48;
                                i21 = i43;
                                i22 = iRound;
                                i23 = iM877H;
                                if (iM894m3 == 1702061171) {
                                    iM894m2 = i19;
                                    i25 = i20;
                                    i48 = i25;
                                } else {
                                    i24 = c0497k3.f1632b;
                                    i48 = i20;
                                    if (i24 >= i48) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    C8203q.m10741a(null, z12);
                                    while (true) {
                                        iM894m2 = i19;
                                        if (i24 - i48 < iM894m2) {
                                            c0497k3.m883N(i24);
                                            iM894m4 = c0497k3.m894m();
                                            if (iM894m4 > 0) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            C8203q.m10741a("childAtomSize must be positive", z13);
                                            if (c0497k3.m894m() == 1702061171) {
                                                i25 = i24;
                                            } else {
                                                i24 += iM894m4;
                                                i19 = iM894m2;
                                            }
                                        } else {
                                            i25 = -1;
                                        }
                                    }
                                }
                                if (i25 != -1) {
                                    cVarM29559c = m29559c(i25, c0497k3);
                                    str4 = cVarM29559c.f77623a;
                                    bArr = cVarM29559c.f77624b;
                                    if (bArr == null) {
                                        iM877H = i23;
                                        iRound = i22;
                                    } else if (MimeTypes.AUDIO_VORBIS.equals(str4)) {
                                        c0497k2 = new C0497K(bArr);
                                        c0497k2.m884O(1);
                                        i27 = 0;
                                        while (true) {
                                            if (c0497k2.m885a() > 0) {
                                                i28 = 255;
                                                if (c0497k2.m891j() == 255) {
                                                    i27 += 255;
                                                    c0497k2.m884O(1);
                                                }
                                            } else {
                                                i28 = 255;
                                            }
                                        }
                                        int iM870A3 = c0497k2.m870A() + i27;
                                        i29 = 0;
                                        while (true) {
                                            if (c0497k2.m885a() > 0) {
                                                cVar3 = cVarM29559c;
                                                if (c0497k2.m891j() == i28) {
                                                    i29 += i28;
                                                    c0497k2.m884O(1);
                                                    cVarM29559c = cVar3;
                                                }
                                            } else {
                                                cVar3 = cVarM29559c;
                                            }
                                        }
                                        int iM870A4 = c0497k2.m870A() + i29;
                                        byte[] bArr5 = new byte[iM870A3];
                                        int i53 = c0497k2.f1632b;
                                        System.arraycopy(bArr, i53, bArr5, 0, iM870A3);
                                        int i54 = i53 + iM870A3 + iM870A4;
                                        int length = bArr.length - i54;
                                        byte[] bArr6 = new byte[length];
                                        System.arraycopy(bArr, i54, bArr6, 0, length);
                                        listM9119E = AbstractC6765E.m9120F(bArr5, bArr6);
                                        iM877H = i23;
                                        iRound = i22;
                                        cVar2 = cVar3;
                                    } else {
                                        if (MimeTypes.AUDIO_AAC.equals(str4)) {
                                            C8187a.a aVarM10709b = C8187a.m10709b(new C0495I(bArr, bArr.length), false);
                                            iRound = aVarM10709b.f28417a;
                                            i26 = aVarM10709b.f28418b;
                                            strM3980a = aVarM10709b.f28419c;
                                        } else {
                                            i26 = i23;
                                            iRound = i22;
                                        }
                                        listM9119E = AbstractC6765E.m9119E(bArr);
                                        iM877H = i26;
                                    }
                                    cVar2 = cVarM29559c;
                                } else {
                                    iM877H = i23;
                                    iRound = i22;
                                    cVar2 = cVar;
                                    str4 = str3;
                                }
                                str3 = str4;
                                cVar = cVar2;
                                iM956A = iM956A;
                                strM3980a = strM3980a;
                            } else if (iM894m3 == 1651798644) {
                                c0497k3.m883N(i48 + 8);
                                c0497k3.m884O(4);
                                listM9119E = listM9120F;
                                aVar = new a(c0497k3.m872C(), c0497k3.m872C());
                            } else {
                                listM9119E = listM9120F;
                                int[] iArr = C8188b.f28423d;
                                int[] iArr2 = C8188b.f28421b;
                                if (iM894m3 == 1684103987) {
                                    c0497k3.m883N(i48 + 8);
                                    String string = Integer.toString(i13);
                                    C0495I c0495i = new C0495I();
                                    c0495i.m859k(c0497k3);
                                    int i55 = iArr2[c0495i.m855g(i16)];
                                    c0495i.m863o(i47);
                                    int i56 = iArr[c0495i.m855g(3)];
                                    if (c0495i.m855g(1) != 0) {
                                        i56++;
                                    }
                                    int i57 = C8188b.f28424e[c0495i.m855g(5)] * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                                    c0495i.m851c();
                                    c0497k3.m883N(c0495i.m852d());
                                    C25739r.a aVar2 = new C25739r.a();
                                    aVar2.f88880a = string;
                                    aVar2.f88893n = C25700A.m32069n(MimeTypes.AUDIO_AC3);
                                    aVar2.f88864F = i56;
                                    aVar2.f88865G = i55;
                                    aVar2.f88897r = c25737pM32146a;
                                    aVar2.f88883d = str;
                                    aVar2.f88887h = i57;
                                    aVar2.f88888i = i57;
                                    gVar.f77632b = new C25739r(aVar2);
                                    str7 = str7;
                                    iM894m2 = iM894m2;
                                    i48 = i48;
                                    c10 = 24;
                                    i47 = 8;
                                    i21 = i43;
                                    i31 = iRound;
                                    i30 = iM877H;
                                } else {
                                    if (iM894m3 == 1684366131) {
                                        c0497k3.m883N(i48 + 8);
                                        String string2 = Integer.toString(i13);
                                        C0495I c0495i2 = new C0495I();
                                        c0495i2.m859k(c0497k3);
                                        int iM855g4 = c0495i2.m855g(13) * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                                        c0495i2.m863o(3);
                                        int i58 = iArr2[c0495i2.m855g(2)];
                                        c0495i2.m863o(10);
                                        int i59 = iArr[c0495i2.m855g(3)];
                                        if (c0495i2.m855g(1) != 0) {
                                            i59++;
                                        }
                                        int i60 = i59;
                                        c0495i2.m863o(3);
                                        int iM855g5 = c0495i2.m855g(4);
                                        c0495i2.m863o(1);
                                        if (iM855g5 > 0) {
                                            c0495i2.m863o(6);
                                            if (c0495i2.m855g(1) != 0) {
                                                i60 += 2;
                                            }
                                            c0495i2.m863o(1);
                                        }
                                        int i61 = i60;
                                        iM894m2 = iM894m2;
                                        if (c0495i2.m850b() > 7) {
                                            c0495i2.m863o(7);
                                            if (c0495i2.m855g(1) != 0) {
                                                str5 = MimeTypes.AUDIO_E_AC3_JOC;
                                            } else {
                                                str5 = MimeTypes.AUDIO_E_AC3;
                                            }
                                        } else {
                                            str5 = MimeTypes.AUDIO_E_AC3;
                                        }
                                        c0495i2.m851c();
                                        c0497k3.m883N(c0495i2.m852d());
                                        C25739r.a aVar3 = new C25739r.a();
                                        aVar3.f88880a = string2;
                                        aVar3.f88893n = C25700A.m32069n(str5);
                                        aVar3.f88864F = i61;
                                        aVar3.f88865G = i58;
                                        aVar3.f88897r = c25737pM32146a;
                                        aVar3.f88883d = str;
                                        aVar3.f88888i = iM855g4;
                                        gVar.f77632b = new C25739r(aVar3);
                                        i21 = i43;
                                        i31 = iRound;
                                        i30 = iM877H;
                                        c10 = 24;
                                    } else {
                                        str7 = str7;
                                        iM894m2 = iM894m2;
                                        if (iM894m3 == 1684103988) {
                                            c0497k3.m883N(i48 + 8);
                                            String string3 = Integer.toString(i13);
                                            C0495I c0495i3 = new C0495I();
                                            c0495i3.m859k(c0497k3);
                                            int iM850b = c0495i3.m850b();
                                            int iM855g6 = c0495i3.m855g(3);
                                            if (iM855g6 > 1) {
                                                throw C25701B.m32073c("Unsupported AC-4 DSI version: " + iM855g6);
                                            }
                                            int iM855g7 = c0495i3.m855g(7);
                                            int i62 = c0495i3.m854f() ? AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS : AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS;
                                            c0495i3.m863o(4);
                                            int iM855g8 = c0495i3.m855g(9);
                                            int i63 = 1;
                                            if (iM855g7 > 1) {
                                                if (iM855g6 == 0) {
                                                    throw C25701B.m32073c("Invalid AC-4 DSI version: " + iM855g6);
                                                }
                                                if (c0495i3.m854f()) {
                                                    c0495i3.m863o(16);
                                                    if (c0495i3.m854f()) {
                                                        c0495i3.m863o(128);
                                                    }
                                                }
                                                i63 = 1;
                                            }
                                            if (iM855g6 == i63) {
                                                if (c0495i3.m850b() < 66) {
                                                    throw C25701B.m32073c("Invalid AC-4 DSI bitrate.");
                                                }
                                                c0495i3.m863o(66);
                                                c0495i3.m851c();
                                            }
                                            C8189c.a aVar4 = new C8189c.a();
                                            aVar4.f28427a = true;
                                            aVar4.f28428b = -1;
                                            aVar4.f28429c = -1;
                                            aVar4.f28430d = true;
                                            aVar4.f28431e = 2;
                                            aVar4.f28432f = 1;
                                            aVar4.f28433g = 0;
                                            int i64 = 0;
                                            while (true) {
                                                if (i64 < iM855g8) {
                                                    if (iM855g6 == 0) {
                                                        zM854f = c0495i3.m854f();
                                                        iM855g = c0495i3.m855g(5);
                                                        iM855g2 = c0495i3.m855g(5);
                                                        i38 = 0;
                                                        z14 = false;
                                                        i33 = iRound;
                                                        i39 = 0;
                                                    } else {
                                                        int i65 = iM855g8;
                                                        int iM855g9 = c0495i3.m855g(8);
                                                        i33 = iRound;
                                                        int iM855g10 = c0495i3.m855g(8);
                                                        int iM855g11 = iM855g10 == 255 ? c0495i3.m855g(16) + iM855g10 : iM855g10;
                                                        if (iM855g9 > 2) {
                                                            c0495i3.m863o(iM855g11 * 8);
                                                            i64++;
                                                            iM855g8 = i65;
                                                            iRound = i33;
                                                        } else {
                                                            int iM850b2 = (iM850b - c0495i3.m850b()) / 8;
                                                            iM855g = c0495i3.m855g(5);
                                                            z14 = iM855g == 31;
                                                            iM855g2 = iM855g9;
                                                            i38 = iM850b2;
                                                            i39 = iM855g11;
                                                            zM854f = false;
                                                        }
                                                    }
                                                    aVar4.f28432f = iM855g2;
                                                    i34 = iM877H;
                                                    if (zM854f || z14 || iM855g != 6) {
                                                        aVar4.f28433g = c0495i3.m855g(3);
                                                        if (c0495i3.m854f()) {
                                                            c0495i3.m863o(5);
                                                        }
                                                        c0495i3.m863o(2);
                                                        int i66 = 1;
                                                        if (iM855g6 == 1 && (iM855g2 == 1 || iM855g2 == 2)) {
                                                            c0495i3.m863o(2);
                                                        }
                                                        c0495i3.m863o(5);
                                                        c0495i3.m863o(10);
                                                        if (iM855g6 == 1) {
                                                            if (iM855g2 > 0) {
                                                                aVar4.f28427a = c0495i3.m854f();
                                                            }
                                                            if (aVar4.f28427a) {
                                                                if (iM855g2 != 1) {
                                                                    i41 = 2;
                                                                    if (iM855g2 == 2) {
                                                                        iM855g3 = c0495i3.m855g(5);
                                                                        if (iM855g3 >= 0 && iM855g3 <= 15) {
                                                                            aVar4.f28428b = iM855g3;
                                                                        }
                                                                        if (iM855g3 >= 11 || iM855g3 > 14) {
                                                                            i41 = 2;
                                                                        } else {
                                                                            aVar4.f28430d = c0495i3.m854f();
                                                                            i41 = 2;
                                                                            aVar4.f28431e = c0495i3.m855g(2);
                                                                        }
                                                                    }
                                                                } else {
                                                                    iM855g3 = c0495i3.m855g(5);
                                                                    if (iM855g3 >= 0) {
                                                                        aVar4.f28428b = iM855g3;
                                                                    }
                                                                    if (iM855g3 >= 11) {
                                                                        i41 = 2;
                                                                    } else {
                                                                        i41 = 2;
                                                                    }
                                                                }
                                                                c0495i3.m863o(24);
                                                                i66 = 1;
                                                            } else {
                                                                i41 = 2;
                                                            }
                                                            if (iM855g2 == i66 || iM855g2 == i41) {
                                                                if (c0495i3.m854f() && c0495i3.m854f()) {
                                                                    c0495i3.m863o(i41);
                                                                }
                                                                if (c0495i3.m854f()) {
                                                                    c0495i3.m862n();
                                                                    int i67 = 8;
                                                                    int iM855g12 = c0495i3.m855g(8);
                                                                    int i68 = 0;
                                                                    while (i68 < iM855g12) {
                                                                        c0495i3.m863o(i67);
                                                                        i68++;
                                                                        i67 = 8;
                                                                    }
                                                                }
                                                            }
                                                            i40 = 1;
                                                        } else {
                                                            i40 = 1;
                                                            iM855g2 = iM855g2;
                                                        }
                                                        if (!zM854f && !z14) {
                                                            c0495i3.m862n();
                                                            if (iM855g == 0 || iM855g == i40 || iM855g == 2) {
                                                                if (iM855g2 == 0) {
                                                                    for (int i69 = 0; i69 < 2; i69 += i40) {
                                                                        C8189c.m10713c(c0495i3, aVar4);
                                                                    }
                                                                } else {
                                                                    for (int i70 = 0; i70 < 2; i70 += i40) {
                                                                        C8189c.m10714d(c0495i3, aVar4);
                                                                    }
                                                                }
                                                            } else if (iM855g == 3 || iM855g == 4) {
                                                                if (iM855g2 == 0) {
                                                                    for (int i71 = 0; i71 < 3; i71 += i40) {
                                                                        C8189c.m10713c(c0495i3, aVar4);
                                                                    }
                                                                } else {
                                                                    for (int i72 = 0; i72 < 3; i72 += i40) {
                                                                        C8189c.m10714d(c0495i3, aVar4);
                                                                    }
                                                                }
                                                            } else if (iM855g != 5) {
                                                                int iM855g13 = c0495i3.m855g(7);
                                                                for (int i73 = 0; i73 < iM855g13; i73 += i40) {
                                                                    c0495i3.m863o(8);
                                                                }
                                                            } else if (iM855g2 == 0) {
                                                                C8189c.m10713c(c0495i3, aVar4);
                                                            } else {
                                                                int iM855g14 = c0495i3.m855g(3);
                                                                for (int i74 = 0; i74 < iM855g14 + 2; i74 += i40) {
                                                                    C8189c.m10714d(c0495i3, aVar4);
                                                                }
                                                            }
                                                        } else if (iM855g2 == 0) {
                                                            C8189c.m10713c(c0495i3, aVar4);
                                                        } else {
                                                            C8189c.m10714d(c0495i3, aVar4);
                                                        }
                                                        c0495i3.m862n();
                                                        zM854f2 = c0495i3.m854f();
                                                    } else {
                                                        iM855g2 = iM855g2;
                                                        zM854f2 = true;
                                                    }
                                                    if (zM854f2) {
                                                        int iM855g15 = c0495i3.m855g(7);
                                                        for (int i75 = 0; i75 < iM855g15; i75++) {
                                                            c0495i3.m863o(15);
                                                        }
                                                    }
                                                    if (iM855g2 <= 0) {
                                                        i42 = 1;
                                                    } else {
                                                        if (c0495i3.m854f()) {
                                                            if (c0495i3.m850b() < 66) {
                                                                z15 = false;
                                                            } else {
                                                                c0495i3.m863o(66);
                                                                z15 = true;
                                                            }
                                                            if (!z15) {
                                                                throw C25701B.m32073c("Can't parse bitrate DSI.");
                                                            }
                                                        }
                                                        if (c0495i3.m854f()) {
                                                            c0495i3.m851c();
                                                            c0495i3.m864p(c0495i3.m855g(16));
                                                            int iM855g16 = c0495i3.m855g(5);
                                                            for (int i76 = 0; i76 < iM855g16; i76++) {
                                                                c0495i3.m863o(3);
                                                                c0495i3.m863o(8);
                                                            }
                                                            i42 = 1;
                                                        } else {
                                                            i42 = 1;
                                                        }
                                                    }
                                                    c0495i3.m851c();
                                                    if (iM855g6 == i42) {
                                                        int iM850b3 = ((iM850b - c0495i3.m850b()) / 8) - i38;
                                                        if (i39 < iM850b3) {
                                                            throw C25701B.m32073c("pres_bytes is smaller than presentation bytes read.");
                                                        }
                                                        c0495i3.m864p(i39 - iM850b3);
                                                    }
                                                    if (aVar4.f28427a && aVar4.f28428b == -1) {
                                                        throw C25701B.m32073c("Can't determine channel mode of presentation " + i64);
                                                    }
                                                } else {
                                                    i43 = i43;
                                                    i33 = iRound;
                                                    i34 = iM877H;
                                                }
                                                if (aVar4.f28427a) {
                                                    int i77 = aVar4.f28428b;
                                                    boolean z19 = aVar4.f28430d;
                                                    int i78 = aVar4.f28431e;
                                                    switch (i77) {
                                                        case 0:
                                                            i36 = 11;
                                                            i37 = 1;
                                                            break;
                                                        case 1:
                                                            i36 = 11;
                                                            i37 = 2;
                                                            break;
                                                        case 2:
                                                            i36 = 11;
                                                            i37 = 3;
                                                            break;
                                                        case 3:
                                                            i36 = 11;
                                                            i37 = 5;
                                                            break;
                                                        case 4:
                                                            i36 = 11;
                                                            i37 = 6;
                                                            break;
                                                        case 5:
                                                        case 7:
                                                        case 9:
                                                            i36 = 11;
                                                            i37 = 7;
                                                            break;
                                                        case 6:
                                                        case 8:
                                                        case 10:
                                                            i36 = 11;
                                                            i37 = 8;
                                                            break;
                                                        case 11:
                                                            i36 = 11;
                                                            i37 = 11;
                                                            break;
                                                        case 12:
                                                            i36 = 11;
                                                            i37 = 12;
                                                            break;
                                                        case 13:
                                                            i36 = 11;
                                                            i37 = 13;
                                                            break;
                                                        case 14:
                                                            i36 = 11;
                                                            i37 = 14;
                                                            break;
                                                        case 15:
                                                            i36 = 11;
                                                            i37 = 24;
                                                            break;
                                                        default:
                                                            i36 = 11;
                                                            i37 = -1;
                                                            break;
                                                    }
                                                    if (i77 == i36 || i77 == 12 || i77 == 13 || i77 == 14) {
                                                        if (!z19) {
                                                            i37 -= 2;
                                                        }
                                                        if (i78 == 0) {
                                                            i37 -= 4;
                                                        } else if (i78 == 1) {
                                                            i37 -= 2;
                                                        }
                                                    }
                                                    i35 = i37;
                                                } else {
                                                    int i79 = aVar4.f28429c;
                                                    if (i79 > 0) {
                                                        i35 = i79 + 1;
                                                        if (aVar4.f28433g == 4 && i35 == 17) {
                                                            i35 = 21;
                                                        }
                                                    } else {
                                                        int i80 = aVar4.f28433g;
                                                        if (i80 == 0) {
                                                            i35 = 2;
                                                        } else if (i80 == 1) {
                                                            i35 = 6;
                                                        } else if (i80 == 2) {
                                                            i35 = 8;
                                                        } else if (i80 == 3) {
                                                            i35 = 10;
                                                        } else if (i80 != 4) {
                                                            C0550x.m1062g("AC-4 level " + aVar4.f28433g + " has not been defined.");
                                                            i35 = 2;
                                                        } else {
                                                            i35 = 12;
                                                        }
                                                    }
                                                }
                                                if (i35 <= 0) {
                                                    throw C25701B.m32073c("Cannot determine channel count of presentation.");
                                                }
                                                Object[] objArr = {Integer.valueOf(iM855g7), Integer.valueOf(aVar4.f28432f), Integer.valueOf(aVar4.f28433g)};
                                                int i81 = C0519d0.f1713a;
                                                String str8 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr);
                                                C25739r.a aVar5 = new C25739r.a();
                                                aVar5.f88880a = string3;
                                                aVar5.f88893n = C25700A.m32069n(MimeTypes.AUDIO_AC4);
                                                aVar5.f88864F = i35;
                                                aVar5.f88865G = i62;
                                                aVar5.f88897r = c25737pM32146a;
                                                aVar5.f88883d = str;
                                                aVar5.f88889j = str8;
                                                gVar.f77632b = new C25739r(aVar5);
                                                i31 = i33;
                                                i30 = i34;
                                                i21 = i43;
                                                c10 = 24;
                                            }
                                        } else {
                                            i21 = i43;
                                            int i82 = iRound;
                                            int i83 = iM877H;
                                            i48 = i48;
                                            if (iM894m3 == 1684892784) {
                                                if (iM894m <= 0) {
                                                    throw C25701B.m32071a(null, "Invalid sample rate for Dolby TrueHD MLP stream: " + iM894m);
                                                }
                                                iRound = iM894m;
                                                iM956A = iM956A;
                                                strM3980a = strM3980a;
                                                iM894m2 = iM894m2;
                                                i48 = i48;
                                                i21 = i21;
                                                iM877H = 2;
                                                i47 = 8;
                                            } else if (iM894m3 == 1684305011 || iM894m3 == 1969517683) {
                                                i21 = i21;
                                                c10 = 24;
                                                i47 = 8;
                                                C25739r.a aVar6 = new C25739r.a();
                                                aVar6.f88880a = Integer.toString(i13);
                                                aVar6.f88893n = C25700A.m32069n(str3);
                                                i30 = i83;
                                                aVar6.f88864F = i30;
                                                i31 = i82;
                                                aVar6.f88865G = i31;
                                                aVar6.f88897r = c25737pM32146a;
                                                aVar6.f88883d = str;
                                                gVar.f77632b = new C25739r(aVar6);
                                            } else if (iM894m3 == 1682927731) {
                                                i47 = 8;
                                                int i84 = iM894m2 - 8;
                                                byte[] bArr7 = f77611a;
                                                byte[] bArrCopyOf = Arrays.copyOf(bArr7, bArr7.length + i84);
                                                c0497k3.m883N(i48 + 8);
                                                c0497k3.m892k(bArrCopyOf, bArr7.length, i84);
                                                listM9119E = C4060K.m6152d(bArrCopyOf);
                                                iM956A = iM956A;
                                                iRound = i82;
                                                iM877H = i83;
                                            } else {
                                                i47 = 8;
                                                if (iM894m3 == 1684425825) {
                                                    byte[] bArr8 = new byte[iM894m2 - 8];
                                                    bArr8[0] = 102;
                                                    bArr8[1] = 76;
                                                    bArr8[2] = 97;
                                                    bArr8[3] = 67;
                                                    c0497k3.m883N(i48 + 12);
                                                    c0497k3.m892k(bArr8, 4, iM894m2 - 12);
                                                    listM9119E = AbstractC6765E.m9119E(bArr8);
                                                    iM956A = iM956A;
                                                    strM3980a = strM3980a;
                                                    iM894m2 = iM894m2;
                                                    i48 = i48;
                                                    iRound = i82;
                                                    iM877H = i83;
                                                } else if (iM894m3 == 1634492771) {
                                                    int i85 = iM894m2 - 12;
                                                    byte[] bArr9 = new byte[i85];
                                                    c0497k3.m883N(i48 + 12);
                                                    c0497k3.m892k(bArr9, 0, i85);
                                                    byte[] bArr10 = C0534l.f1769a;
                                                    C0497K c0497k4 = new C0497K(bArr9);
                                                    c0497k4.m883N(5);
                                                    int iM870A5 = c0497k4.m870A();
                                                    c0497k4.m883N(9);
                                                    int iM870A6 = c0497k4.m870A();
                                                    c0497k4.m883N(20);
                                                    int[] iArr3 = {c0497k4.m874E(), iM870A6, iM870A5};
                                                    int i86 = iArr3[0];
                                                    int i87 = iArr3[1];
                                                    int i88 = iArr3[2];
                                                    int i89 = C0519d0.f1713a;
                                                    iM956A = C0519d0.m956A(i88, ByteOrder.LITTLE_ENDIAN);
                                                    iRound = i86;
                                                    iM877H = i87;
                                                    listM9119E = AbstractC6765E.m9119E(bArr9);
                                                } else if (iM894m3 == 1767990114) {
                                                    c0497k3.m883N(i48 + 9);
                                                    int iM875F = c0497k3.m875F();
                                                    byte[] bArr11 = new byte[iM875F];
                                                    c0497k3.m892k(bArr11, 0, iM875F);
                                                    byte[] bArr12 = C0534l.f1769a;
                                                    C0497K c0497k5 = new C0497K(bArr11);
                                                    String str9 = null;
                                                    String strM906y = null;
                                                    while (c0497k5.m885a() > 0 && (str9 == null || strM906y == null)) {
                                                        int iM870A7 = c0497k5.m870A();
                                                        int i90 = iM870A7 >> 3;
                                                        boolean z20 = (iM870A7 & 2) != 0;
                                                        boolean z21 = (iM870A7 & 1) != 0;
                                                        int iM875F2 = c0497k5.m875F();
                                                        if (i90 > 4 && i90 < 24 && z20) {
                                                            do {
                                                            } while ((c0497k5.m870A() & 128) != 0);
                                                            for (i32 = 128; (c0497k5.m870A() & i32) != 0; i32 = 128) {
                                                            }
                                                        }
                                                        if (z21) {
                                                            c0497k5.m884O(c0497k5.m875F());
                                                        }
                                                        int i91 = c0497k5.f1632b + iM875F2;
                                                        if (i90 == 31) {
                                                            c0497k5.m884O(4);
                                                            Object[] objArr2 = {Integer.valueOf(c0497k5.m870A()), Integer.valueOf(c0497k5.m870A())};
                                                            int i92 = C0519d0.f1713a;
                                                            str9 = String.format(Locale.US, "iamf.%03X.%03X", objArr2);
                                                        } else {
                                                            if (i90 == 0) {
                                                                while ((c0497k5.m870A() & 128) != 0) {
                                                                }
                                                                strM906y = c0497k5.m906y(4, StandardCharsets.UTF_8);
                                                                if (strM906y.equals("mp4a")) {
                                                                    while ((c0497k5.m870A() & 128) != 0) {
                                                                    }
                                                                    c0497k5.m884O(2);
                                                                    C0495I c0495i4 = new C0495I();
                                                                    c0495i4.m859k(c0497k5);
                                                                    int iM855g17 = c0495i4.m855g(5);
                                                                    if (iM855g17 == 31) {
                                                                        iM855g17 = c0495i4.m855g(6) + 32;
                                                                    }
                                                                    strM906y = strM906y + ".40." + iM855g17;
                                                                }
                                                            }
                                                            c0497k5.m883N(i91);
                                                        }
                                                        c0497k5.m883N(i91);
                                                    }
                                                    strM3980a = (str9 == null || strM906y == null) ? null : C2495e.m3980a(str9, ".", strM906y);
                                                    listM9119E = AbstractC6765E.m9119E(bArr11);
                                                    iM956A = iM956A;
                                                    iM894m2 = iM894m2;
                                                    i48 = i48;
                                                    iRound = i82;
                                                    iM877H = i83;
                                                    i21 = i21;
                                                } else {
                                                    c10 = 24;
                                                    if (iM894m3 == 1885564227) {
                                                        c0497k3.m883N(i48 + 12);
                                                        ByteOrder byteOrder = (c0497k3.m870A() & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                                        int iM870A8 = c0497k3.m870A();
                                                        i21 = i21;
                                                        int iM956A2 = i21 == 1768973165 ? C0519d0.m956A(iM870A8, byteOrder) : (i21 == 1718641517 && iM870A8 == i46 && byteOrder.equals(ByteOrder.LITTLE_ENDIAN)) ? 4 : iM956A;
                                                        strM3980a = strM3980a;
                                                        if (iM956A2 != -1) {
                                                            str3 = MimeTypes.AUDIO_RAW;
                                                        }
                                                        iM894m2 = iM894m2;
                                                        i48 = i48;
                                                        iRound = i82;
                                                        iM877H = i83;
                                                        iM956A = iM956A2;
                                                    } else {
                                                        i21 = i21;
                                                        i31 = i82;
                                                        i30 = i83;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i47 = 8;
                                }
                                iM877H = i30;
                                iRound = i31;
                                iM956A = iM956A;
                                strM3980a = strM3980a;
                                iM894m2 = iM894m2;
                                i48 = i48;
                            }
                            i48 += iM894m2;
                            i46 = 32;
                            i16 = 2;
                            c0497k3 = c0497k;
                            i44 = i12;
                            i43 = i21;
                            str2 = str3;
                            listM9120F = listM9119E;
                            str7 = str7;
                            i18 = 1;
                        }
                        strM3980a = strM3980a;
                    }
                    i21 = i43;
                    i48 += iM894m2;
                    i46 = 32;
                    i16 = 2;
                    c0497k3 = c0497k;
                    i44 = i12;
                    i43 = i21;
                    str2 = str3;
                    listM9120F = listM9119E;
                    str7 = str7;
                    i18 = 1;
                }
                String str10 = str2;
                String str11 = strM3980a;
                List<byte[]> list = listM9120F;
                int i93 = iRound;
                int i94 = iM877H;
                int i95 = iM956A;
                if (gVar.f77632b == null || str10 == null) {
                }
                C25739r.a aVar7 = new C25739r.a();
                aVar7.f88880a = Integer.toString(i13);
                aVar7.f88893n = C25700A.m32069n(str10);
                aVar7.f88889j = str11;
                aVar7.f88864F = i94;
                aVar7.f88865G = i93;
                aVar7.f88866H = i95;
                aVar7.f88896q = list;
                aVar7.f88897r = c25737pM32146a;
                aVar7.f88883d = str;
                if (cVar != null) {
                    c cVar4 = cVar;
                    aVar7.f88887h = C7992b.m10453m1(cVar4.f77625c);
                    aVar7.f88888i = C7992b.m10453m1(cVar4.f77626d);
                } else {
                    a aVar8 = aVar;
                    if (aVar8 != null) {
                        aVar7.f88887h = C7992b.m10453m1(aVar8.f77612a);
                        aVar7.f88888i = C7992b.m10453m1(aVar8.f77613b);
                    }
                }
                gVar.f77632b = new C25739r(aVar7);
                return;
            }
            str2 = MimeTypes.AUDIO_AMR_WB;
        }
        i45 = i17;
        iM956A = i45;
        strM3980a = null;
        listM9120F = null;
        cVar = null;
        a aVar9 = null;
        while (i48 - i11 < i44) {
            c0497k3.m883N(i48);
            iM894m2 = c0497k3.m894m();
            if (iM894m2 > 0) {
                z11 = i18;
            } else {
                z11 = 0;
            }
            iM956A = iM956A;
            C8203q.m10741a("childAtomSize must be positive", z11);
            iM894m3 = c0497k3.m894m();
            strM3980a = strM3980a;
            if (iM894m3 == 1835557187) {
                c0497k3.m883N(i48 + 8);
                int i510 = i18;
                c0497k3.m884O(i510);
                iM870A2 = c0497k3.m870A();
                c0497k3.m884O(i510);
                if (Objects.equals(str2, str7)) {
                    str6 = String.format("mhm1.%02X", Integer.valueOf(iM870A2));
                } else {
                    str6 = String.format("mha1.%02X", Integer.valueOf(iM870A2));
                }
                strM3980a = str6;
                int iM877H4 = c0497k3.m877H();
                bArr3 = new byte[iM877H4];
                str3 = str2;
                c0497k3.m892k(bArr3, 0, iM877H4);
                if (listM9120F == null) {
                    c6809l0M9120F = AbstractC6765E.m9119E(bArr3);
                } else {
                    c6809l0M9120F = AbstractC6765E.m9120F(bArr3, listM9120F.get(0));
                }
                str7 = str7;
                listM9119E = c6809l0M9120F;
                iM894m2 = iM894m2;
            } else {
                str3 = str2;
                if (iM894m3 == 1835557200) {
                    c0497k3.m883N(i48 + 8);
                    iM870A = c0497k3.m870A();
                    if (iM870A > 0) {
                        bArr2 = new byte[iM870A];
                        c0497k3.m892k(bArr2, 0, iM870A);
                        if (listM9120F == null) {
                            listM9120F = AbstractC6765E.m9119E(bArr2);
                        } else {
                            listM9120F = AbstractC6765E.m9120F(listM9120F.get(0), bArr2);
                        }
                    }
                    listM9119E = listM9120F;
                } else {
                    if (iM894m3 != 1702061171) {
                        str7 = str7;
                        listM9119E = listM9120F;
                        i19 = iM894m2;
                        i20 = i48;
                        i21 = i43;
                        i22 = iRound;
                        i23 = iM877H;
                        if (iM894m3 == 1702061171) {
                            iM894m2 = i19;
                            i25 = i20;
                            i48 = i25;
                        } else {
                            i24 = c0497k3.f1632b;
                            i48 = i20;
                            if (i24 >= i48) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            C8203q.m10741a(null, z12);
                            while (true) {
                                iM894m2 = i19;
                                if (i24 - i48 < iM894m2) {
                                    c0497k3.m883N(i24);
                                    iM894m4 = c0497k3.m894m();
                                    if (iM894m4 > 0) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    C8203q.m10741a("childAtomSize must be positive", z13);
                                    if (c0497k3.m894m() == 1702061171) {
                                        i25 = i24;
                                    } else {
                                        i24 += iM894m4;
                                        i19 = iM894m2;
                                    }
                                } else {
                                    i25 = -1;
                                }
                            }
                        }
                        if (i25 != -1) {
                            cVarM29559c = m29559c(i25, c0497k3);
                            str4 = cVarM29559c.f77623a;
                            bArr = cVarM29559c.f77624b;
                            if (bArr == null) {
                                iM877H = i23;
                                iRound = i22;
                            } else if (MimeTypes.AUDIO_VORBIS.equals(str4)) {
                                c0497k2 = new C0497K(bArr);
                                c0497k2.m884O(1);
                                i27 = 0;
                                while (true) {
                                    if (c0497k2.m885a() > 0) {
                                        i28 = 255;
                                        if (c0497k2.m891j() == 255) {
                                            i27 += 255;
                                            c0497k2.m884O(1);
                                        }
                                    } else {
                                        i28 = 255;
                                    }
                                }
                                int iM870A9 = c0497k2.m870A() + i27;
                                i29 = 0;
                                while (true) {
                                    if (c0497k2.m885a() > 0) {
                                        cVar3 = cVarM29559c;
                                        if (c0497k2.m891j() == i28) {
                                            i29 += i28;
                                            c0497k2.m884O(1);
                                            cVarM29559c = cVar3;
                                        }
                                    } else {
                                        cVar3 = cVarM29559c;
                                    }
                                }
                                int iM870A10 = c0497k2.m870A() + i29;
                                byte[] bArr13 = new byte[iM870A9];
                                int i511 = c0497k2.f1632b;
                                System.arraycopy(bArr, i511, bArr13, 0, iM870A9);
                                int i512 = i511 + iM870A9 + iM870A10;
                                int length2 = bArr.length - i512;
                                byte[] bArr14 = new byte[length2];
                                System.arraycopy(bArr, i512, bArr14, 0, length2);
                                listM9119E = AbstractC6765E.m9120F(bArr13, bArr14);
                                iM877H = i23;
                                iRound = i22;
                                cVar2 = cVar3;
                            } else {
                                if (MimeTypes.AUDIO_AAC.equals(str4)) {
                                    C8187a.a aVarM10709b2 = C8187a.m10709b(new C0495I(bArr, bArr.length), false);
                                    iRound = aVarM10709b2.f28417a;
                                    i26 = aVarM10709b2.f28418b;
                                    strM3980a = aVarM10709b2.f28419c;
                                } else {
                                    i26 = i23;
                                    iRound = i22;
                                }
                                listM9119E = AbstractC6765E.m9119E(bArr);
                                iM877H = i26;
                            }
                            cVar2 = cVarM29559c;
                        } else {
                            iM877H = i23;
                            iRound = i22;
                            cVar2 = cVar;
                            str4 = str3;
                        }
                        str3 = str4;
                        cVar = cVar2;
                        iM956A = iM956A;
                        strM3980a = strM3980a;
                    } else {
                        str7 = str7;
                        listM9119E = listM9120F;
                        i19 = iM894m2;
                        i20 = i48;
                        i21 = i43;
                        i22 = iRound;
                        i23 = iM877H;
                        if (iM894m3 == 1702061171) {
                            iM894m2 = i19;
                            i25 = i20;
                            i48 = i25;
                        } else {
                            i24 = c0497k3.f1632b;
                            i48 = i20;
                            if (i24 >= i48) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            C8203q.m10741a(null, z12);
                            while (true) {
                                iM894m2 = i19;
                                if (i24 - i48 < iM894m2) {
                                    c0497k3.m883N(i24);
                                    iM894m4 = c0497k3.m894m();
                                    if (iM894m4 > 0) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    C8203q.m10741a("childAtomSize must be positive", z13);
                                    if (c0497k3.m894m() == 1702061171) {
                                        i25 = i24;
                                    } else {
                                        i24 += iM894m4;
                                        i19 = iM894m2;
                                    }
                                } else {
                                    i25 = -1;
                                }
                            }
                        }
                        if (i25 != -1) {
                            cVarM29559c = m29559c(i25, c0497k3);
                            str4 = cVarM29559c.f77623a;
                            bArr = cVarM29559c.f77624b;
                            if (bArr == null) {
                                iM877H = i23;
                                iRound = i22;
                            } else if (MimeTypes.AUDIO_VORBIS.equals(str4)) {
                                c0497k2 = new C0497K(bArr);
                                c0497k2.m884O(1);
                                i27 = 0;
                                while (true) {
                                    if (c0497k2.m885a() > 0) {
                                        i28 = 255;
                                        if (c0497k2.m891j() == 255) {
                                            i27 += 255;
                                            c0497k2.m884O(1);
                                        }
                                    } else {
                                        i28 = 255;
                                    }
                                }
                                int iM870A11 = c0497k2.m870A() + i27;
                                i29 = 0;
                                while (true) {
                                    if (c0497k2.m885a() > 0) {
                                        cVar3 = cVarM29559c;
                                        if (c0497k2.m891j() == i28) {
                                            i29 += i28;
                                            c0497k2.m884O(1);
                                            cVarM29559c = cVar3;
                                        }
                                    } else {
                                        cVar3 = cVarM29559c;
                                    }
                                }
                                int iM870A12 = c0497k2.m870A() + i29;
                                byte[] bArr15 = new byte[iM870A11];
                                int i513 = c0497k2.f1632b;
                                System.arraycopy(bArr, i513, bArr15, 0, iM870A11);
                                int i514 = i513 + iM870A11 + iM870A12;
                                int length3 = bArr.length - i514;
                                byte[] bArr16 = new byte[length3];
                                System.arraycopy(bArr, i514, bArr16, 0, length3);
                                listM9119E = AbstractC6765E.m9120F(bArr15, bArr16);
                                iM877H = i23;
                                iRound = i22;
                                cVar2 = cVar3;
                            } else {
                                if (MimeTypes.AUDIO_AAC.equals(str4)) {
                                    C8187a.a aVarM10709b3 = C8187a.m10709b(new C0495I(bArr, bArr.length), false);
                                    iRound = aVarM10709b3.f28417a;
                                    i26 = aVarM10709b3.f28418b;
                                    strM3980a = aVarM10709b3.f28419c;
                                } else {
                                    i26 = i23;
                                    iRound = i22;
                                }
                                listM9119E = AbstractC6765E.m9119E(bArr);
                                iM877H = i26;
                            }
                            cVar2 = cVarM29559c;
                        } else {
                            iM877H = i23;
                            iRound = i22;
                            cVar2 = cVar;
                            str4 = str3;
                        }
                        str3 = str4;
                        cVar = cVar2;
                        iM956A = iM956A;
                        strM3980a = strM3980a;
                    }
                    i48 += iM894m2;
                    i46 = 32;
                    i16 = 2;
                    c0497k3 = c0497k;
                    i44 = i12;
                    i43 = i21;
                    str2 = str3;
                    listM9120F = listM9119E;
                    str7 = str7;
                    i18 = 1;
                }
                strM3980a = strM3980a;
            }
            i21 = i43;
            i48 += iM894m2;
            i46 = 32;
            i16 = 2;
            c0497k3 = c0497k;
            i44 = i12;
            i43 = i21;
            str2 = str3;
            listM9120F = listM9119E;
            str7 = str7;
            i18 = 1;
        }
        String str12 = str2;
        String str13 = strM3980a;
        List<byte[]> list2 = listM9120F;
        int i96 = iRound;
        int i97 = iM877H;
        int i98 = iM956A;
        if (gVar.f77632b == null) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static c m29559c(int i10, C0497K c0497k) {
        c0497k.m883N(i10 + 12);
        c0497k.m884O(1);
        m29560d(c0497k);
        c0497k.m884O(2);
        int iM870A = c0497k.m870A();
        if ((iM870A & 128) != 0) {
            c0497k.m884O(2);
        }
        if ((iM870A & 64) != 0) {
            c0497k.m884O(c0497k.m870A());
        }
        if ((iM870A & 32) != 0) {
            c0497k.m884O(2);
        }
        c0497k.m884O(1);
        m29560d(c0497k);
        String strM32060e = C25700A.m32060e(c0497k.m870A());
        if (MimeTypes.AUDIO_MPEG.equals(strM32060e) || MimeTypes.AUDIO_DTS.equals(strM32060e) || MimeTypes.AUDIO_DTS_HD.equals(strM32060e)) {
            return new c(strM32060e, null, -1L, -1L);
        }
        c0497k.m884O(4);
        long jM872C = c0497k.m872C();
        long jM872C2 = c0497k.m872C();
        c0497k.m884O(1);
        int iM29560d = m29560d(c0497k);
        long j10 = jM872C2;
        byte[] bArr = new byte[iM29560d];
        c0497k.m892k(bArr, 0, iM29560d);
        if (j10 <= 0) {
            j10 = -1;
        }
        return new c(strM32060e, bArr, j10, jM872C > 0 ? jM872C : -1L);
    }

    /* JADX INFO: renamed from: d */
    public static int m29560d(C0497K c0497k) {
        int iM870A = c0497k.m870A();
        int i10 = iM870A & 127;
        while ((iM870A & 128) == 128) {
            iM870A = c0497k.m870A();
            i10 = (i10 << 7) | (iM870A & 127);
        }
        return i10;
    }

    /* JADX INFO: renamed from: e */
    public static int m29561e(int i10) {
        return (i10 >> 24) & 255;
    }

    /* JADX INFO: renamed from: f */
    public static C25747z m29562f(AbstractC0776d.a aVar) {
        C0774b c0774b;
        AbstractC0776d.b bVarM1409c = aVar.m1409c(Atom.TYPE_hdlr);
        AbstractC0776d.b bVarM1409c2 = aVar.m1409c(Atom.TYPE_keys);
        AbstractC0776d.b bVarM1409c3 = aVar.m1409c(Atom.TYPE_ilst);
        if (bVarM1409c == null || bVarM1409c2 == null || bVarM1409c3 == null) {
            return null;
        }
        C0497K c0497k = bVarM1409c.f2550b;
        c0497k.m883N(16);
        if (c0497k.m894m() != 1835299937) {
            return null;
        }
        C0497K c0497k2 = bVarM1409c2.f2550b;
        c0497k2.m883N(12);
        int iM894m = c0497k2.m894m();
        String[] strArr = new String[iM894m];
        for (int i10 = 0; i10 < iM894m; i10++) {
            int iM894m2 = c0497k2.m894m();
            c0497k2.m884O(4);
            strArr[i10] = c0497k2.m906y(iM894m2 - 8, StandardCharsets.UTF_8);
        }
        C0497K c0497k3 = bVarM1409c3.f2550b;
        c0497k3.m883N(8);
        ArrayList arrayList = new ArrayList();
        while (c0497k3.m885a() > 8) {
            int i11 = c0497k3.f1632b;
            int iM894m3 = c0497k3.m894m();
            int iM894m4 = c0497k3.m894m() - 1;
            if (iM894m4 < 0 || iM894m4 >= iM894m) {
                C0051f.m134f(iM894m4, "Skipped metadata with unknown key index: ");
            } else {
                String str = strArr[iM894m4];
                int i12 = i11 + iM894m3;
                while (true) {
                    int i13 = c0497k3.f1632b;
                    if (i13 < i12) {
                        int iM894m5 = c0497k3.m894m();
                        if (c0497k3.m894m() == 1684108385) {
                            int iM894m6 = c0497k3.m894m();
                            int iM894m7 = c0497k3.m894m();
                            int i14 = iM894m5 - 16;
                            byte[] bArr = new byte[i14];
                            c0497k3.m892k(bArr, 0, i14);
                            try {
                                c0774b = new C0774b(str, bArr, iM894m7, iM894m6);
                                break;
                            } catch (Exception unused) {
                                C0532k.m1029g("Failed to parse metadata entry with key: ", str);
                                c0774b = null;
                                break;
                            }
                        }
                        c0497k3.m883N(i13 + iM894m5);
                    }
                    c0774b = null;
                    break;
                }
                if (c0774b != null) {
                    arrayList.add(c0774b);
                }
            }
            c0497k3.m883N(i11 + iM894m3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C25747z(arrayList);
    }

    /* JADX INFO: renamed from: g */
    public static C0778f m29563g(C0497K c0497k) {
        long jM902u;
        long jM902u2;
        c0497k.m883N(8);
        if (m29561e(c0497k.m894m()) == 0) {
            jM902u = c0497k.m872C();
            jM902u2 = c0497k.m872C();
        } else {
            jM902u = c0497k.m902u();
            jM902u2 = c0497k.m902u();
        }
        return new C0778f(jM902u, jM902u2, c0497k.m872C());
    }

    /* JADX INFO: renamed from: h */
    public static Pair<Integer, C23278m> m29564h(C0497K c0497k, int i10, int i11) throws C25701B {
        C23278m c23278m;
        Pair<Integer, C23278m> pairCreate;
        int i12;
        int i13;
        int i14 = c0497k.f1632b;
        while (i14 - i10 < i11) {
            c0497k.m883N(i14);
            int iM894m = c0497k.m894m();
            C8203q.m10741a("childAtomSize must be positive", iM894m > 0);
            if (c0497k.m894m() == 1936289382) {
                int i15 = i14 + 8;
                int i16 = 0;
                int i17 = -1;
                Integer numValueOf = null;
                String strM906y = null;
                while (i15 - i14 < iM894m) {
                    c0497k.m883N(i15);
                    int iM894m2 = c0497k.m894m();
                    int iM894m3 = c0497k.m894m();
                    if (iM894m3 == 1718775137) {
                        numValueOf = Integer.valueOf(c0497k.m894m());
                    } else if (iM894m3 == 1935894637) {
                        c0497k.m884O(4);
                        strM906y = c0497k.m906y(4, StandardCharsets.UTF_8);
                    } else if (iM894m3 == 1935894633) {
                        i17 = i15;
                        i16 = iM894m2;
                    }
                    i15 += iM894m2;
                }
                byte[] bArr = null;
                if (C16311C.CENC_TYPE_cenc.equals(strM906y) || C16311C.CENC_TYPE_cbc1.equals(strM906y) || C16311C.CENC_TYPE_cens.equals(strM906y) || C16311C.CENC_TYPE_cbcs.equals(strM906y)) {
                    C8203q.m10741a("frma atom is mandatory", numValueOf != null);
                    C8203q.m10741a("schi atom is mandatory", i17 != -1);
                    int i18 = i17 + 8;
                    while (true) {
                        if (i18 - i17 >= i16) {
                            c23278m = null;
                            break;
                        }
                        c0497k.m883N(i18);
                        int iM894m4 = c0497k.m894m();
                        if (c0497k.m894m() == 1952804451) {
                            int iM29561e = m29561e(c0497k.m894m());
                            c0497k.m884O(1);
                            if (iM29561e == 0) {
                                c0497k.m884O(1);
                                i13 = 0;
                                i12 = 0;
                            } else {
                                int iM870A = c0497k.m870A();
                                i12 = iM870A & 15;
                                i13 = (iM870A & 240) >> 4;
                            }
                            boolean z10 = c0497k.m870A() == 1;
                            int iM870A2 = c0497k.m870A();
                            byte[] bArr2 = new byte[16];
                            c0497k.m892k(bArr2, 0, 16);
                            if (z10 && iM870A2 == 0) {
                                int iM870A3 = c0497k.m870A();
                                byte[] bArr3 = new byte[iM870A3];
                                c0497k.m892k(bArr3, 0, iM870A3);
                                bArr = bArr3;
                            }
                            c23278m = new C23278m(z10, strM906y, iM870A2, bArr2, i13, i12, bArr);
                            break;
                        }
                        i18 += iM894m4;
                    }
                    C8203q.m10741a("tenc atom is mandatory", c23278m != null);
                    int i19 = C0519d0.f1713a;
                    pairCreate = Pair.create(numValueOf, c23278m);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i14 += iM894m;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:327:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:328:0x06f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:329:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:331:0x0706  */
    /* JADX WARN: Code duplicated, block: B:332:0x0712  */
    /* JADX WARN: Code duplicated, block: B:387:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:390:0x08af  */
    /* JADX WARN: Code duplicated, block: B:391:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:393:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:396:0x08c2 A[LOOP:1: B:394:0x08bc->B:396:0x08c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:399:0x08d5 A[LOOP:2: B:398:0x08d3->B:399:0x08d5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:402:0x08f7  */
    /* JADX WARN: Code duplicated, block: B:404:0x0907 A[LOOP:4: B:403:0x0905->B:404:0x0907, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:408:0x0949  */
    /* JADX WARN: Code duplicated, block: B:410:0x094d  */
    /* JADX WARN: Code duplicated, block: B:412:0x0951  */
    /* JADX WARN: Code duplicated, block: B:414:0x0955  */
    /* JADX WARN: Code duplicated, block: B:416:0x0963  */
    /* JADX WARN: Code duplicated, block: B:418:0x0966  */
    /* JADX WARN: Code duplicated, block: B:419:0x0969  */
    /* JADX WARN: Code duplicated, block: B:422:0x096f  */
    /* JADX WARN: Code duplicated, block: B:423:0x0972  */
    /* JADX WARN: Code duplicated, block: B:426:0x0978  */
    /* JADX WARN: Code duplicated, block: B:427:0x097b  */
    /* JADX WARN: Code duplicated, block: B:430:0x0981  */
    /* JADX WARN: Code duplicated, block: B:431:0x0984  */
    /* JADX WARN: Code duplicated, block: B:434:0x09a0  */
    /* JADX WARN: Code duplicated, block: B:436:0x09a6  */
    /* JADX WARN: Code duplicated, block: B:438:0x09ac A[LOOP:14: B:435:0x09a4->B:438:0x09ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:443:0x09d0  */
    /* JADX WARN: Code duplicated, block: B:445:0x09e9  */
    /* JADX WARN: Code duplicated, block: B:446:0x09ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:447:0x09ef A[ADDED_TO_REGION, LOOP:15: B:447:0x09ef->B:449:0x09f3, LOOP_START, PHI: r11 r24 r26
      0x09ef: PHI (r11v8 int) = (r11v3 int), (r11v9 int) binds: [B:446:0x09ed, B:449:0x09f3] A[DONT_GENERATE, DONT_INLINE]
      0x09ef: PHI (r24v7 int) = (r24v3 int), (r24v8 int) binds: [B:446:0x09ed, B:449:0x09f3] A[DONT_GENERATE, DONT_INLINE]
      0x09ef: PHI (r26v18 int) = (r26v16 int), (r26v20 int) binds: [B:446:0x09ed, B:449:0x09f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:453:0x0a0d  */
    /* JADX WARN: Code duplicated, block: B:455:0x0a10  */
    /* JADX WARN: Code duplicated, block: B:457:0x0a1d  */
    /* JADX WARN: Code duplicated, block: B:458:0x0a1f  */
    /* JADX WARN: Code duplicated, block: B:461:0x0a26  */
    /* JADX WARN: Code duplicated, block: B:462:0x0a30  */
    /* JADX WARN: Code duplicated, block: B:468:0x0a46  */
    /* JADX WARN: Code duplicated, block: B:473:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:478:0x0a84 A[DONT_INVERT, LOOP:16: B:478:0x0a84->B:482:0x0a90, LOOP_START, PHI: r24
      0x0a84: PHI (r24v4 int) = (r24v3 int), (r24v5 int) binds: [B:477:0x0a82, B:482:0x0a90] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:479:0x0a86  */
    /* JADX WARN: Code duplicated, block: B:482:0x0a90 A[LOOP:16: B:478:0x0a84->B:482:0x0a90, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:483:0x0a98 A[EDGE_INSN: B:483:0x0a98->B:484:0x0a9b BREAK  A[LOOP:16: B:478:0x0a84->B:482:0x0a90]] */
    /* JADX WARN: Code duplicated, block: B:492:0x0aab  */
    /* JADX WARN: Code duplicated, block: B:494:0x0ad7  */
    /* JADX WARN: Code duplicated, block: B:495:0x0ada  */
    /* JADX WARN: Code duplicated, block: B:500:0x0af5  */
    /* JADX WARN: Code duplicated, block: B:507:0x0b34 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:508:0x0b36  */
    /* JADX WARN: Code duplicated, block: B:511:0x0b54  */
    /* JADX WARN: Code duplicated, block: B:513:0x0b64  */
    /* JADX WARN: Code duplicated, block: B:519:0x0b85  */
    /* JADX WARN: Code duplicated, block: B:522:0x0b89  */
    /* JADX WARN: Code duplicated, block: B:524:0x0b8f  */
    /* JADX WARN: Code duplicated, block: B:528:0x0bae  */
    /* JADX WARN: Code duplicated, block: B:557:0x0c7e  */
    /* JADX WARN: Code duplicated, block: B:560:0x0c88  */
    /* JADX WARN: Code duplicated, block: B:569:0x0cd7  */
    /* JADX WARN: Code duplicated, block: B:570:0x0cd9  */
    /* JADX WARN: Code duplicated, block: B:574:0x0cf0  */
    /* JADX WARN: Code duplicated, block: B:576:0x0cf6  */
    /* JADX WARN: Code duplicated, block: B:579:0x0d22  */
    /* JADX WARN: Code duplicated, block: B:581:0x0d28  */
    /* JADX WARN: Code duplicated, block: B:582:0x0d2b  */
    /* JADX WARN: Code duplicated, block: B:589:0x0d3f  */
    /* JADX WARN: Code duplicated, block: B:594:0x0d4e  */
    /* JADX WARN: Code duplicated, block: B:599:0x0d5c  */
    /* JADX WARN: Code duplicated, block: B:604:0x0d72  */
    /* JADX WARN: Code duplicated, block: B:605:0x0d74  */
    /* JADX WARN: Code duplicated, block: B:608:0x0d7e  */
    /* JADX WARN: Code duplicated, block: B:612:0x0d97  */
    /* JADX WARN: Code duplicated, block: B:613:0x0d99  */
    /* JADX WARN: Code duplicated, block: B:616:0x0d9f  */
    /* JADX WARN: Code duplicated, block: B:617:0x0da2  */
    /* JADX WARN: Code duplicated, block: B:619:0x0da5  */
    /* JADX WARN: Code duplicated, block: B:620:0x0da8  */
    /* JADX WARN: Code duplicated, block: B:622:0x0dab  */
    /* JADX WARN: Code duplicated, block: B:623:0x0dae  */
    /* JADX WARN: Code duplicated, block: B:625:0x0db2  */
    /* JADX WARN: Code duplicated, block: B:626:0x0db5  */
    /* JADX WARN: Code duplicated, block: B:628:0x0db8  */
    /* JADX WARN: Code duplicated, block: B:629:0x0dbe  */
    /* JADX WARN: Code duplicated, block: B:633:0x0dcf  */
    /* JADX WARN: Code duplicated, block: B:635:0x0ddb  */
    /* JADX WARN: Code duplicated, block: B:638:0x0dea  */
    /* JADX WARN: Code duplicated, block: B:640:0x0e14  */
    /* JADX WARN: Code duplicated, block: B:643:0x0e1b  */
    /* JADX WARN: Code duplicated, block: B:647:0x0e23 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:651:0x0e33  */
    /* JADX WARN: Code duplicated, block: B:656:0x0e5e  */
    /* JADX WARN: Code duplicated, block: B:677:0x0b93 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:681:0x0d35 A[EDGE_INSN: B:681:0x0d35->B:586:0x0d35 BREAK  A[LOOP:8: B:577:0x0d1f->B:585:0x0d32], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:683:0x0d32 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:684:0x0d4a A[ADDED_TO_REGION, EDGE_INSN: B:684:0x0d4a->B:592:0x0d4a BREAK  A[LOOP:9: B:587:0x0d3b->B:591:0x0d45], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:686:0x0d69 A[ADDED_TO_REGION, EDGE_INSN: B:686:0x0d69->B:602:0x0d69 BREAK  A[LOOP:10: B:597:0x0d56->B:601:0x0d62], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:693:0x0a70 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:0x09c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:0x09c1 A[EDGE_INSN: B:698:0x09c1->B:439:0x09c1 BREAK  A[LOOP:14: B:435:0x09a4->B:438:0x09ac], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:701:0x0a8c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:0x0a98 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public static ArrayList m29565i(AbstractC0776d.a aVar, C8212z c8212z, long j10, C25737p c25737p, boolean z10, boolean z11, InterfaceC6463e interfaceC6463e, boolean z12) throws C25701B {
        byte b10;
        long jM977V;
        long jM872C;
        int i10;
        char c10;
        long jM977V2;
        long j11;
        long j12;
        long j13;
        long j14;
        String str;
        int i11;
        int i12;
        long[] jArr;
        long[] jArr2;
        C25739r c25739r;
        C23277l c23277l;
        C0775c c0775c;
        C25747z c25747z;
        C25747z c25747z2;
        AbstractC0776d.a aVarM1408b;
        Pair pairCreate;
        C0497K c0497k;
        C6809l0 c6809l0M9119E;
        long j15;
        e iVar;
        boolean z13;
        int iM874E;
        int iM874E2;
        int iM874E3;
        int iMo29569a;
        C25739r c25739r2;
        C0497K c0497k2;
        boolean z14;
        ArrayList arrayList;
        boolean z15;
        long[] jArr3;
        int[] iArr;
        e eVar;
        long[] jArr4;
        int[] iArrCopyOf;
        C0497K c0497k3;
        int iM874E4;
        int i13;
        long j16;
        long j17;
        long j18;
        int i14;
        int iM894m;
        int i15;
        int iM874E5;
        int i16;
        int i17;
        int i18;
        int i19;
        long[] jArr5;
        int[] iArr2;
        long[] jArr6;
        int i20;
        int[] iArr3;
        byte b11;
        boolean z16;
        String str2;
        int i21;
        long j19;
        long j20;
        int i22;
        boolean zM29568a;
        int i23;
        int nextSampleSize;
        int[] iArr4;
        int iM874E6;
        int iM894m2;
        int i24;
        int i25;
        long j21;
        long jM977V3;
        int[] iArrM10454n1;
        long j22;
        long[] jArr7;
        long[] jArr8;
        int[] iArr5;
        long[] jArr9;
        int[] iArr6;
        int i26;
        long[] jArr10;
        long[] jArr11;
        int length;
        int i27;
        C25739r c25739r3;
        long j23;
        int i28;
        C23280o c23280o;
        C23280o c23280o2;
        long[] jArr12;
        int i29;
        boolean z17;
        int[] iArr7;
        int[] iArr8;
        int i30;
        int i31;
        int i32;
        boolean z18;
        int[] iArr9;
        boolean z19;
        boolean z20;
        long[] jArr13;
        int[] iArr10;
        int i33;
        int[] iArr11;
        ArrayList arrayList2;
        long[] jArr14;
        int i34;
        int i35;
        boolean z21;
        int i36;
        long j24;
        long j25;
        int i37;
        long[] jArr15;
        int i38;
        int i39;
        int i40;
        long jM977V4;
        int i41;
        long j26;
        int[] iArr12;
        int i42;
        long jM977V5;
        int iM984b;
        int i43;
        int i44;
        int i45;
        int i46;
        int i47;
        boolean z22;
        int i48;
        int i49;
        long jM977V6;
        C23280o c23280o3;
        long jM977V7;
        int i50;
        long[] jArr16;
        int[] iArr13;
        long j27;
        int i51;
        int i52;
        int iM993g;
        int i53;
        int i54;
        int i55;
        int i56;
        int i57;
        long j28;
        int i58;
        int iMax;
        int i59 = 10;
        int i60 = 8;
        int i61 = 4;
        int i62 = 16;
        byte b12 = -1;
        ArrayList arrayList3 = new ArrayList();
        int i63 = 0;
        while (true) {
            ArrayList arrayList4 = aVar.f2549d;
            if (i63 >= arrayList4.size()) {
                return arrayList3;
            }
            AbstractC0776d.a aVar2 = (AbstractC0776d.a) arrayList4.get(i63);
            if (aVar2.f2546a != 1953653099) {
                i10 = i59;
                i28 = i61;
                i12 = i62;
                b11 = b12;
                arrayList3 = arrayList3;
                i11 = i63;
            } else {
                AbstractC0776d.b bVarM1409c = aVar.m1409c(Atom.TYPE_mvhd);
                bVarM1409c.getClass();
                int i64 = 1;
                AbstractC0776d.a aVarM1408b2 = aVar2.m1408b(Atom.TYPE_mdia);
                aVarM1408b2.getClass();
                AbstractC0776d.b bVarM1409c2 = aVarM1408b2.m1409c(Atom.TYPE_hdlr);
                bVarM1409c2.getClass();
                C0497K c0497k4 = bVarM1409c2.f2550b;
                c0497k4.m883N(i62);
                int iM894m3 = c0497k4.m894m();
                int i65 = 0;
                if (iM894m3 == 1936684398) {
                    b10 = 1;
                } else if (iM894m3 == 1986618469) {
                    b10 = 2;
                } else if (iM894m3 == 1952807028 || iM894m3 == 1935832172 || iM894m3 == 1937072756 || iM894m3 == 1668047728 || iM894m3 == 1937072752) {
                    b10 = 3;
                } else {
                    b10 = iM894m3 == 1835365473 ? (byte) 5 : b12;
                }
                long j29 = 0;
                if (b10 == b12) {
                    i10 = i59;
                    i12 = i62;
                    i11 = i63;
                    c23277l = null;
                } else {
                    AbstractC0776d.b bVarM1409c3 = aVar2.m1409c(Atom.TYPE_tkhd);
                    bVarM1409c3.getClass();
                    C0497K c0497k5 = bVarM1409c3.f2550b;
                    c0497k5.m883N(i60);
                    int iM29561e = m29561e(c0497k5.m894m());
                    c0497k5.m884O(iM29561e == 0 ? i60 : i62);
                    int iM894m4 = c0497k5.m894m();
                    c0497k5.m884O(i61);
                    int i66 = c0497k5.f1632b;
                    if (iM29561e == 0) {
                        i60 = i61;
                    }
                    int i67 = 0;
                    while (true) {
                        jM977V = C16311C.TIME_UNSET;
                        if (i67 >= i60) {
                            c0497k5.m884O(i60);
                        } else {
                            if (c0497k5.f1631a[i66 + i67] != b12) {
                                jM872C = iM29561e == 0 ? c0497k5.m872C() : c0497k5.m876G();
                                if (jM872C != 0) {
                                    break;
                                }
                                break;
                            }
                            i67++;
                        }
                        jM872C = -9223372036854775807L;
                        break;
                    }
                    c0497k5.m884O(i59);
                    int iM877H = c0497k5.m877H();
                    c0497k5.m884O(i61);
                    int iM894m5 = c0497k5.m894m();
                    int iM894m6 = c0497k5.m894m();
                    c0497k5.m884O(i61);
                    int iM894m7 = c0497k5.m894m();
                    i10 = i59;
                    int iM894m8 = c0497k5.m894m();
                    if (iM894m5 == 0 && iM894m6 == 65536 && ((iM894m7 == -65536 || iM894m7 == 65536) && iM894m8 == 0)) {
                        c10 = 'Z';
                    } else if (iM894m5 == 0 && iM894m6 == -65536 && ((iM894m7 == 65536 || iM894m7 == -65536) && iM894m8 == 0)) {
                        c10 = 270;
                    } else {
                        c10 = ((iM894m5 == -65536 || iM894m5 == 65536) && iM894m6 == 0 && iM894m7 == 0 && iM894m8 == -65536) ? (char) 180 : (char) 0;
                    }
                    c0497k5.m884O(16);
                    short sM905x = c0497k5.m905x();
                    c0497k5.m884O(2);
                    short sM905x2 = c0497k5.m905x();
                    long j30 = j10 == C16311C.TIME_UNSET ? jM872C : j10;
                    long j31 = m29563g(bVarM1409c.f2550b).f2555c;
                    if (j30 == C16311C.TIME_UNSET) {
                        j11 = j31;
                        jM977V2 = -9223372036854775807L;
                    } else {
                        int i68 = C0519d0.f1713a;
                        jM977V2 = C0519d0.m977V(j30, 1000000L, j31, RoundingMode.DOWN);
                        j11 = j31;
                    }
                    AbstractC0776d.a aVarM1408b3 = aVarM1408b2.m1408b(Atom.TYPE_minf);
                    aVarM1408b3.getClass();
                    AbstractC0776d.a aVarM1408b4 = aVarM1408b3.m1408b(Atom.TYPE_stbl);
                    aVarM1408b4.getClass();
                    AbstractC0776d.b bVarM1409c4 = aVarM1408b2.m1409c(Atom.TYPE_mdhd);
                    bVarM1409c4.getClass();
                    C0497K c0497k6 = bVarM1409c4.f2550b;
                    c0497k6.m883N(8);
                    int iM29561e2 = m29561e(c0497k6.m894m());
                    c0497k6.m884O(iM29561e2 == 0 ? 8 : 16);
                    long jM872C2 = c0497k6.m872C();
                    int i69 = c0497k6.f1632b;
                    int i70 = iM29561e2 == 0 ? 4 : 8;
                    char c11 = c10;
                    int i71 = 0;
                    while (true) {
                        if (i71 < i70) {
                            int i72 = i71;
                            j12 = jM977V2;
                            if (c0497k6.f1631a[i69 + i72] != -1) {
                                long jM872C3 = iM29561e2 == 0 ? c0497k6.m872C() : c0497k6.m876G();
                                if (jM872C3 == 0) {
                                    j14 = -9223372036854775807L;
                                    j13 = jM872C2;
                                    break;
                                }
                                int i73 = C0519d0.f1713a;
                                j13 = jM872C2;
                                jM977V = C0519d0.m977V(jM872C3, 1000000L, j13, RoundingMode.DOWN);
                            } else {
                                i71 = i72 + 1;
                                jM977V2 = j12;
                            }
                        } else {
                            j12 = jM977V2;
                            j13 = jM872C2;
                            c0497k6.m884O(i70);
                        }
                        j14 = jM977V;
                        break;
                    }
                    int iM877H2 = c0497k6.m877H();
                    int i74 = 3;
                    char[] cArr = {(char) (((iM877H2 >> 10) & 31) + 96), (char) (((iM877H2 >> 5) & 31) + 96), (char) ((iM877H2 & 31) + 96)};
                    int i75 = 0;
                    while (true) {
                        if (i75 >= i74) {
                            str = new String(cArr);
                            break;
                        }
                        char c12 = cArr[i75];
                        if (c12 < 'a' || c12 > 'z') {
                            str = null;
                            break;
                        }
                        i75++;
                        i74 = 3;
                    }
                    AbstractC0776d.b bVarM1409c5 = aVarM1408b4.m1409c(Atom.TYPE_stsd);
                    if (bVarM1409c5 == null) {
                        C0550x.m1062g("Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
                        i11 = i63;
                        c23277l = null;
                        i12 = 16;
                    } else {
                        C0497K c0497k7 = bVarM1409c5.f2550b;
                        c0497k7.m883N(12);
                        int iM894m9 = c0497k7.m894m();
                        g gVar = new g(iM894m9);
                        int i76 = 0;
                        while (i76 < iM894m9) {
                            int i77 = c0497k7.f1632b;
                            int iM894m10 = c0497k7.m894m();
                            int i78 = iM894m9;
                            long j32 = j14;
                            C8203q.m10741a("childAtomSize must be positive", iM894m10 > 0 ? i64 : i65);
                            int iM894m11 = c0497k7.m894m();
                            if (iM894m11 == 1635148593 || iM894m11 == 1635148595 || iM894m11 == 1701733238 || iM894m11 == 1831958048 || iM894m11 == 1836070006 || iM894m11 == 1752589105 || iM894m11 == 1751479857 || iM894m11 == 1987470129 || iM894m11 == 1987471665 || iM894m11 == 1932670515 || iM894m11 == 1211250227 || iM894m11 == 1748121139 || iM894m11 == 1987063864 || iM894m11 == 1987063865 || iM894m11 == 1635135537 || iM894m11 == 1685479798 || iM894m11 == 1685479729 || iM894m11 == 1685481573 || iM894m11 == 1685481521 || iM894m11 == 1634760241 || iM894m11 == 1684108849) {
                                m29567k(c0497k7, iM894m11, i77, iM894m10, iM894m4, str, c11, c25737p, gVar, i76);
                                c0497k = c0497k7;
                            } else if (iM894m11 == 1836069985 || iM894m11 == 1701733217 || iM894m11 == 1633889587 || iM894m11 == 1700998451 || iM894m11 == 1633889588 || iM894m11 == 1835823201 || iM894m11 == 1685353315 || iM894m11 == 1685353317 || iM894m11 == 1685353320 || iM894m11 == 1685353324 || iM894m11 == 1685353336 || iM894m11 == 1935764850 || iM894m11 == 1935767394 || iM894m11 == 1819304813 || iM894m11 == 1936684916 || iM894m11 == 1953984371 || iM894m11 == 778924082 || iM894m11 == 778924083 || iM894m11 == 1835557169 || iM894m11 == 1835560241 || iM894m11 == 1634492771 || iM894m11 == 1634492791 || iM894m11 == 1970037111 || iM894m11 == 1332770163 || iM894m11 == 1716281667 || iM894m11 == 1767992678 || iM894m11 == 1768973165 || iM894m11 == 1718641517) {
                                m29558b(c0497k7, iM894m11, i77, iM894m10, iM894m4, str, z11, c25737p, gVar, i76);
                                c11 = c11;
                                c0497k = c0497k7;
                            } else if (iM894m11 == 1414810956 || iM894m11 == 1954034535 || iM894m11 == 2004251764 || iM894m11 == 1937010800 || iM894m11 == 1664495672 || iM894m11 == 1836070003) {
                                c0497k7.m883N(i77 + 16);
                                String str3 = MimeTypes.APPLICATION_TTML;
                                if (iM894m11 == 1414810956) {
                                    c0497k7 = c0497k7;
                                    i76 = i76;
                                    b10 = b10;
                                    i63 = i63;
                                    j15 = Long.MAX_VALUE;
                                    c6809l0M9119E = null;
                                } else if (iM894m11 == 1954034535) {
                                    int i79 = iM894m10 - 16;
                                    byte[] bArr = new byte[i79];
                                    c0497k7.m892k(bArr, i65, i79);
                                    c6809l0M9119E = AbstractC6765E.m9119E(bArr);
                                    str3 = MimeTypes.APPLICATION_TX3G;
                                    c0497k7 = c0497k7;
                                    i76 = i76;
                                    b10 = b10;
                                    i63 = i63;
                                    j15 = Long.MAX_VALUE;
                                } else {
                                    if (iM894m11 == 2004251764) {
                                        str3 = MimeTypes.APPLICATION_MP4VTT;
                                    } else {
                                        if (iM894m11 == 1937010800) {
                                            j15 = 0;
                                            c6809l0M9119E = null;
                                        } else if (iM894m11 == 1664495672) {
                                            gVar.f77634d = i64;
                                            str3 = MimeTypes.APPLICATION_MP4CEA608;
                                        } else {
                                            if (iM894m11 != 1836070003) {
                                                throw new IllegalStateException();
                                            }
                                            int i80 = c0497k7.f1632b;
                                            c0497k7.m884O(4);
                                            if (c0497k7.m894m() == 1702061171) {
                                                byte[] bArr2 = m29559c(i80, c0497k7).f77624b;
                                                if (bArr2 == null || bArr2.length != 64) {
                                                    c0497k7 = c0497k7;
                                                    i76 = i76;
                                                    b10 = b10;
                                                    i63 = i63;
                                                } else {
                                                    C1255m.m2211y(bArr2.length == 64);
                                                    ArrayList arrayList5 = new ArrayList(16);
                                                    int i81 = 0;
                                                    while (i81 < bArr2.length - 3) {
                                                        byte[] bArr3 = bArr2;
                                                        int i82 = i81;
                                                        int i83 = i76;
                                                        int iM10451k1 = C7992b.m10451k1(bArr2[i81], bArr3[i81 + 1], bArr3[i81 + 2], bArr3[i82 + 3]);
                                                        int i84 = (iM10451k1 >> 16) & 255;
                                                        int i85 = ((iM10451k1 >> 8) & 255) - 128;
                                                        int i86 = (iM10451k1 & 255) - 128;
                                                        arrayList5.add(String.format("%06x", Integer.valueOf(C0519d0.m996j(C2454F.m3863a(i86, 17790, 10000, i84), 0, 255) | (C0519d0.m996j(C2454F.m3863a(i85, 14075, 10000, i84), 0, 255) << 16) | (C0519d0.m996j((i84 - ((i86 * 3455) / 10000)) - ((i85 * 7169) / 10000), 0, 255) << 8))));
                                                        i81 = i82 + 4;
                                                        bArr2 = bArr3;
                                                        i76 = i83;
                                                        b10 = b10;
                                                        i63 = i63;
                                                    }
                                                    i76 = i76;
                                                    b10 = b10;
                                                    i63 = i63;
                                                    StringBuilder sbM31d = C0004e.m31d("size: ", sM905x, "x", sM905x2, "\npalette: ");
                                                    C6464f c6464f = new C6464f(", ");
                                                    Iterator it = arrayList5.iterator();
                                                    StringBuilder sb2 = new StringBuilder();
                                                    c6464f.m8697a(sb2, it);
                                                    sbM31d.append(sb2.toString());
                                                    sbM31d.append("\n");
                                                    String string = sbM31d.toString();
                                                    int i87 = C0519d0.f1713a;
                                                    C6809l0 c6809l0M9119E2 = AbstractC6765E.m9119E(string.getBytes(StandardCharsets.UTF_8));
                                                    str3 = MimeTypes.APPLICATION_VOBSUB;
                                                    c6809l0M9119E = c6809l0M9119E2;
                                                }
                                            } else {
                                                i76 = i76;
                                                b10 = b10;
                                                i63 = i63;
                                                c6809l0M9119E = null;
                                                str3 = null;
                                            }
                                            j15 = Long.MAX_VALUE;
                                        }
                                        str = str;
                                        i77 = i77;
                                        c11 = c11;
                                        c0497k = c0497k7;
                                    }
                                    j15 = Long.MAX_VALUE;
                                    c6809l0M9119E = null;
                                }
                                if (str3 != null) {
                                    C25739r.a aVar3 = new C25739r.a();
                                    aVar3.f88880a = Integer.toString(iM894m4);
                                    aVar3.f88893n = C25700A.m32069n(str3);
                                    aVar3.f88883d = str;
                                    aVar3.f88898s = j15;
                                    aVar3.f88896q = c6809l0M9119E;
                                    gVar.f77632b = new C25739r(aVar3);
                                }
                                str = str;
                                i77 = i77;
                                c11 = c11;
                                c0497k = c0497k7;
                            } else {
                                if (iM894m11 == 1835365492) {
                                    c0497k7.m883N(i77 + 16);
                                    if (iM894m11 == 1835365492) {
                                        c0497k7.m903v();
                                        String strM903v = c0497k7.m903v();
                                        if (strM903v != null) {
                                            C25739r.a aVar4 = new C25739r.a();
                                            aVar4.f88880a = Integer.toString(iM894m4);
                                            aVar4.f88893n = C25700A.m32069n(strM903v);
                                            gVar.f77632b = new C25739r(aVar4);
                                        }
                                    }
                                } else if (iM894m11 == 1667329389) {
                                    C25739r.a aVar5 = new C25739r.a();
                                    aVar5.f88880a = Integer.toString(iM894m4);
                                    aVar5.f88893n = C25700A.m32069n(MimeTypes.APPLICATION_CAMERA_MOTION);
                                    gVar.f77632b = new C25739r(aVar5);
                                }
                                str = str;
                                c0497k = c0497k7;
                                i76 = i76;
                                b10 = b10;
                                i63 = i63;
                                i77 = i77;
                                c11 = c11;
                            }
                            c0497k.m883N(i77 + iM894m10);
                            i76++;
                            gVar = gVar;
                            c11 = c11;
                            iM894m9 = i78;
                            j14 = j32;
                            b10 = b10;
                            i63 = i63;
                            i64 = 1;
                            i65 = 0;
                            c0497k7 = c0497k;
                            str = str;
                        }
                        long j33 = j14;
                        g gVar2 = gVar;
                        byte b13 = b10;
                        i11 = i63;
                        i12 = 16;
                        if (!z10 && (aVarM1408b = aVar2.m1408b(Atom.TYPE_edts)) != null) {
                            AbstractC0776d.b bVarM1409c6 = aVarM1408b.m1409c(Atom.TYPE_elst);
                            if (bVarM1409c6 == null) {
                                pairCreate = null;
                            } else {
                                C0497K c0497k8 = bVarM1409c6.f2550b;
                                c0497k8.m883N(8);
                                int iM29561e3 = m29561e(c0497k8.m894m());
                                int iM874E7 = c0497k8.m874E();
                                long[] jArr17 = new long[iM874E7];
                                long[] jArr18 = new long[iM874E7];
                                for (int i88 = 0; i88 < iM874E7; i88++) {
                                    jArr17[i88] = iM29561e3 == 1 ? c0497k8.m876G() : c0497k8.m872C();
                                    jArr18[i88] = iM29561e3 == 1 ? c0497k8.m902u() : c0497k8.m894m();
                                    if (c0497k8.m905x() != 1) {
                                        throw new IllegalArgumentException("Unsupported media rate.");
                                    }
                                    c0497k8.m884O(2);
                                }
                                pairCreate = Pair.create(jArr17, jArr18);
                            }
                            if (pairCreate != null) {
                                long[] jArr19 = (long[]) pairCreate.first;
                                jArr2 = (long[]) pairCreate.second;
                                jArr = jArr19;
                            }
                            c25739r = gVar2.f77632b;
                            if (c25739r == null) {
                                c23277l = null;
                            } else {
                                if (iM877H != 0) {
                                    c0775c = new C0775c(iM877H);
                                    C25739r.a aVarM32155a = c25739r.m32155a();
                                    c25747z = gVar2.f77632b.f88844l;
                                    if (c25747z != null) {
                                        c25747z2 = c25747z.m32176a(c0775c);
                                    } else {
                                        c25747z2 = new C25747z(c0775c);
                                    }
                                    aVarM32155a.f88890k = c25747z2;
                                    c25739r = new C25739r(aVarM32155a);
                                }
                                c23277l = new C23277l(iM894m4, b13, j13, j11, j12, j33, c25739r, gVar2.f77634d, gVar2.f77631a, gVar2.f77633c, jArr, jArr2);
                            }
                        }
                        jArr = null;
                        jArr2 = null;
                        c25739r = gVar2.f77632b;
                        if (c25739r == null) {
                            c23277l = null;
                        } else {
                            if (iM877H != 0) {
                                c0775c = new C0775c(iM877H);
                                C25739r.a aVarM32155a2 = c25739r.m32155a();
                                c25747z = gVar2.f77632b.f88844l;
                                if (c25747z != null) {
                                    c25747z2 = c25747z.m32176a(c0775c);
                                } else {
                                    c25747z2 = new C25747z(c0775c);
                                }
                                aVarM32155a2.f88890k = c25747z2;
                                c25739r = new C25739r(aVarM32155a2);
                            }
                            c23277l = new C23277l(iM894m4, b13, j13, j11, j12, j33, c25739r, gVar2.f77634d, gVar2.f77631a, gVar2.f77633c, jArr, jArr2);
                        }
                    }
                }
                C23277l c23277lM29593a = (C23277l) interfaceC6463e.apply(c23277l);
                if (c23277lM29593a == null) {
                    arrayList3 = arrayList3;
                    i28 = 4;
                    b11 = -1;
                } else {
                    AbstractC0776d.a aVarM1408b5 = aVar2.m1408b(Atom.TYPE_mdia);
                    aVarM1408b5.getClass();
                    AbstractC0776d.a aVarM1408b6 = aVarM1408b5.m1408b(Atom.TYPE_minf);
                    aVarM1408b6.getClass();
                    AbstractC0776d.a aVarM1408b7 = aVarM1408b6.m1408b(Atom.TYPE_stbl);
                    aVarM1408b7.getClass();
                    AbstractC0776d.b bVarM1409c7 = aVarM1408b7.m1409c(Atom.TYPE_stsz);
                    C25739r c25739r4 = c23277lM29593a.f77768g;
                    if (bVarM1409c7 != null) {
                        iVar = new h(bVarM1409c7, c25739r4);
                    } else {
                        AbstractC0776d.b bVarM1409c8 = aVarM1408b7.m1409c(Atom.TYPE_stz2);
                        if (bVarM1409c8 == null) {
                            throw C25701B.m32071a(null, "Track has no sample table size information");
                        }
                        iVar = new i(bVarM1409c8);
                    }
                    int sampleCount = iVar.getSampleCount();
                    if (sampleCount == 0) {
                        c23280o2 = new C23280o(c23277lM29593a, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0);
                        i28 = 4;
                        b11 = -1;
                    } else {
                        if (c23277lM29593a.f77763b == 2) {
                            long j34 = c23277lM29593a.f77767f;
                            if (j34 > 0) {
                                C25739r.a aVarM32155a3 = c25739r4.m32155a();
                                aVarM32155a3.f88904y = sampleCount / (j34 / 1000000.0f);
                                c23277lM29593a = c23277lM29593a.m29593a(new C25739r(aVarM32155a3));
                            }
                        }
                        AbstractC0776d.b bVarM1409c9 = aVarM1408b7.m1409c(Atom.TYPE_stco);
                        if (bVarM1409c9 == null) {
                            bVarM1409c9 = aVarM1408b7.m1409c(Atom.TYPE_co64);
                            bVarM1409c9.getClass();
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        AbstractC0776d.b bVarM1409c10 = aVarM1408b7.m1409c(Atom.TYPE_stsc);
                        bVarM1409c10.getClass();
                        AbstractC0776d.b bVarM1409c11 = aVarM1408b7.m1409c(Atom.TYPE_stts);
                        bVarM1409c11.getClass();
                        AbstractC0776d.b bVarM1409c12 = aVarM1408b7.m1409c(Atom.TYPE_stss);
                        C0497K c0497k9 = bVarM1409c12 != null ? bVarM1409c12.f2550b : null;
                        AbstractC0776d.b bVarM1409c13 = aVarM1408b7.m1409c(Atom.TYPE_ctts);
                        C0497K c0497k10 = bVarM1409c13 != null ? bVarM1409c13.f2550b : null;
                        b bVar = new b(bVarM1409c10.f2550b, bVarM1409c9.f2550b, z13);
                        C0497K c0497k11 = bVarM1409c11.f2550b;
                        c0497k11.m883N(12);
                        int iM874E8 = c0497k11.m874E() - 1;
                        int iM874E9 = c0497k11.m874E();
                        int iM874E10 = c0497k11.m874E();
                        if (c0497k10 != null) {
                            c0497k10.m883N(12);
                            iM874E = c0497k10.m874E();
                        } else {
                            iM874E = 0;
                        }
                        if (c0497k9 != null) {
                            c0497k9.m883N(12);
                            iM874E2 = c0497k9.m874E();
                            if (iM874E2 > 0) {
                                iM874E3 = c0497k9.m874E() - 1;
                            } else {
                                c0497k9 = null;
                            }
                            iMo29569a = iVar.mo29569a();
                            c25739r2 = c23277lM29593a.f77768g;
                            c0497k2 = c0497k10;
                            String str4 = c25739r2.f88847o;
                            if (iMo29569a == -1 && ((MimeTypes.AUDIO_RAW.equals(str4) || MimeTypes.AUDIO_MLAW.equals(str4) || MimeTypes.AUDIO_ALAW.equals(str4)) && iM874E8 == 0 && iM874E == 0 && iM874E2 == 0)) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            arrayList = new ArrayList();
                            if (c0497k9 == null) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (z14) {
                                i50 = bVar.f77614a;
                                jArr16 = new long[i50];
                                iArr13 = new int[i50];
                                while (bVar.m29568a()) {
                                    int i89 = bVar.f77615b;
                                    jArr16[i89] = bVar.f77617d;
                                    iArr13[i89] = bVar.f77616c;
                                }
                                j27 = iM874E10;
                                i51 = C16311C.ROLE_FLAG_EASY_TO_READ / iMo29569a;
                                iM993g = 0;
                                for (i52 = 0; i52 < i50; i52++) {
                                    iM993g += C0519d0.m993g(iArr13[i52], i51);
                                }
                                jArr6 = new long[iM993g];
                                iArr3 = new int[iM993g];
                                jArr5 = new long[iM993g];
                                iArr2 = new int[iM993g];
                                i53 = 0;
                                i54 = 0;
                                i55 = 0;
                                i56 = 0;
                                i57 = 0;
                                while (i53 < i50) {
                                    int i90 = iArr13[i53];
                                    j28 = jArr16[i53];
                                    int i91 = i53;
                                    i58 = i90;
                                    int i92 = i50;
                                    iMax = i57;
                                    while (i58 > 0) {
                                        int iMin = Math.min(i51, i58);
                                        jArr6[i56] = j28;
                                        int i93 = i58;
                                        int i94 = iMo29569a * iMin;
                                        iArr3[i56] = i94;
                                        int i95 = i55 + i94;
                                        iMax = Math.max(iMax, i94);
                                        int i96 = i56;
                                        jArr5[i96] = ((long) i54) * j27;
                                        iArr2[i96] = 1;
                                        j28 += (long) iArr3[i96];
                                        i54 += iMin;
                                        i56 = i96 + 1;
                                        i58 = i93 - iMin;
                                        i55 = i95;
                                    }
                                    i56 = i56;
                                    i53 = i91 + 1;
                                    i57 = iMax;
                                    i50 = i92;
                                }
                                long j35 = ((long) i54) * j27;
                                j20 = i55;
                                if (z12) {
                                    jArr6 = new long[0];
                                }
                                if (z12) {
                                    iArr3 = new int[0];
                                }
                                if (z12) {
                                    jArr5 = new long[0];
                                }
                                if (z12) {
                                    iArr2 = new int[0];
                                }
                                i21 = iM993g;
                                i14 = i57;
                                b11 = -1;
                                j19 = j35;
                            } else {
                                if (z12) {
                                    jArr3 = new long[0];
                                } else {
                                    jArr3 = new long[sampleCount];
                                }
                                if (z12) {
                                    iArr = new int[0];
                                } else {
                                    iArr = new int[sampleCount];
                                }
                                eVar = iVar;
                                if (z12) {
                                    jArr4 = new long[0];
                                } else {
                                    jArr4 = new long[sampleCount];
                                }
                                int i97 = iM874E2;
                                if (z12) {
                                    iArrCopyOf = new int[0];
                                } else {
                                    iArrCopyOf = new int[sampleCount];
                                }
                                int i98 = iM874E3;
                                c0497k3 = c0497k9;
                                iM874E4 = i98;
                                i13 = i97;
                                j16 = 0;
                                j17 = 0;
                                j18 = 0;
                                i14 = 0;
                                iM894m = 0;
                                i15 = 0;
                                iM874E5 = 0;
                                i16 = iM874E;
                                i17 = 0;
                                while (true) {
                                    if (i17 < sampleCount) {
                                        int[] iArr14 = iArr;
                                        i18 = iM874E8;
                                        i19 = iM874E9;
                                        jArr5 = jArr4;
                                        iArr2 = iArrCopyOf;
                                        jArr6 = jArr3;
                                        i20 = i15;
                                        iArr3 = iArr14;
                                        break;
                                    }
                                    i22 = i15;
                                    zM29568a = true;
                                    while (i22 == 0) {
                                        zM29568a = bVar.m29568a();
                                        if (zM29568a) {
                                            break;
                                        }
                                        int i99 = iM874E8;
                                        long j36 = bVar.f77617d;
                                        i22 = bVar.f77616c;
                                        j18 = j36;
                                        iM874E8 = i99;
                                        iM874E9 = iM874E9;
                                        sampleCount = sampleCount;
                                    }
                                    i23 = sampleCount;
                                    i18 = iM874E8;
                                    i19 = iM874E9;
                                    if (!zM29568a) {
                                        C0550x.m1062g("Unexpected end of chunk data");
                                        if (z12) {
                                            iArr3 = iArr;
                                            jArr5 = jArr4;
                                            jArr6 = jArr3;
                                        } else {
                                            long[] jArrCopyOf = Arrays.copyOf(jArr3, i17);
                                            int[] iArrCopyOf2 = Arrays.copyOf(iArr, i17);
                                            long[] jArrCopyOf2 = Arrays.copyOf(jArr4, i17);
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i17);
                                            jArr6 = jArrCopyOf;
                                            iArr3 = iArrCopyOf2;
                                            jArr5 = jArrCopyOf2;
                                        }
                                        sampleCount = i17;
                                        i20 = i22;
                                        iArr2 = iArrCopyOf;
                                        break;
                                    }
                                    if (c0497k2 != null) {
                                        while (iM874E5 == 0 && i16 > 0) {
                                            iM874E5 = c0497k2.m874E();
                                            iM894m = c0497k2.m894m();
                                            i16--;
                                        }
                                        iM874E5--;
                                    }
                                    nextSampleSize = eVar.readNextSampleSize();
                                    long j37 = nextSampleSize;
                                    j17 += j37;
                                    if (nextSampleSize > i14) {
                                        i14 = nextSampleSize;
                                    }
                                    if (z12) {
                                        iArr4 = iArr;
                                    } else {
                                        jArr3[i17] = j18;
                                        iArr[i17] = nextSampleSize;
                                        iArr4 = iArr;
                                        jArr4[i17] = j16 + ((long) iM894m);
                                        if (c0497k3 == null) {
                                            i25 = 1;
                                        } else {
                                            i25 = 0;
                                        }
                                        iArrCopyOf[i17] = i25;
                                        if (i17 == iM874E4) {
                                            iArrCopyOf[i17] = 1;
                                            arrayList.add(Integer.valueOf(i17));
                                        }
                                    }
                                    if (c0497k3 == null && i17 == iM874E4) {
                                        i13--;
                                        if (i13 > 0) {
                                            iM874E4 = c0497k3.m874E() - 1;
                                        }
                                    }
                                    j16 += (long) iM874E10;
                                    iM874E6 = i19 - 1;
                                    if (iM874E6 == 0 || i18 <= 0) {
                                        iM894m2 = iM874E10;
                                        i24 = i18;
                                    } else {
                                        iM874E6 = c0497k11.m874E();
                                        iM894m2 = c0497k11.m894m();
                                        i24 = i18 - 1;
                                    }
                                    j18 += j37;
                                    i15 = i22 - 1;
                                    i17++;
                                    iM874E9 = iM874E6;
                                    iM874E8 = i24;
                                    sampleCount = i23;
                                    iM874E10 = iM894m2;
                                    iArr = iArr4;
                                }
                                long j38 = j16 + ((long) iM894m);
                                if (c0497k2 != null) {
                                    b11 = -1;
                                    z16 = true;
                                    break;
                                }
                                while (true) {
                                    if (i16 > 0) {
                                        b11 = -1;
                                        z16 = true;
                                        break;
                                    }
                                    if (c0497k2.m874E() != 0) {
                                        z16 = false;
                                        b11 = -1;
                                        break;
                                    }
                                    c0497k2.m894m();
                                    i16--;
                                }
                                if (i13 == 0 || i19 != 0 || i20 != 0 || i18 != 0 || iM874E5 != 0 || !z16) {
                                    StringBuilder sb3 = new StringBuilder("Inconsistent stbl box for track ");
                                    C2212d.m3579f(sb3, c23277lM29593a.f77762a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                    C2212d.m3579f(sb3, i19, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                    sb3.append(i18);
                                    sb3.append(", remainingSamplesAtTimestampOffset ");
                                    sb3.append(iM874E5);
                                    if (z16) {
                                        str2 = "";
                                    } else {
                                        str2 = ", ctts invalid";
                                    }
                                    sb3.append(str2);
                                    C0550x.m1062g(sb3.toString());
                                }
                                i21 = sampleCount;
                                j19 = j38;
                                j20 = j17;
                            }
                            j21 = c23277lM29593a.f77767f;
                            if (j21 > 0) {
                                jM977V7 = C0519d0.m977V(j20 * 8, 1000000L, j21, RoundingMode.HALF_DOWN);
                                if (jM977V7 > 0 && jM977V7 < 2147483647L) {
                                    C25739r.a aVarM32155a4 = c25739r2.m32155a();
                                    aVarM32155a4.f88887h = (int) jM977V7;
                                    c23277lM29593a = c23277lM29593a.m29593a(aVarM32155a4.m32158a());
                                }
                            }
                            RoundingMode roundingMode = RoundingMode.DOWN;
                            jM977V3 = C0519d0.m977V(j19, 1000000L, c23277lM29593a.f77764c, roundingMode);
                            iArrM10454n1 = C7992b.m10454n1(arrayList);
                            j22 = c23277lM29593a.f77764c;
                            jArr7 = c23277lM29593a.f77770i;
                            if (jArr7 == null) {
                                if (!z12) {
                                    C0519d0.m976U(jArr5, j22);
                                }
                                c23280o3 = new C23280o(c23277lM29593a, jArr6, iArr3, i14, jArr5, iArr2, iArrM10454n1, z15, jM977V3, i21);
                            } else {
                                jArr8 = jArr6;
                                iArr5 = iArr3;
                                jArr9 = jArr5;
                                iArr6 = iArr2;
                                i26 = i14;
                                jArr10 = c23277lM29593a.f77771j;
                                if (z12) {
                                    jArr10.getClass();
                                    if (jArr7.length == 1 || jArr7[0] != 0) {
                                        for (i49 = 0; i49 < jArr7.length; i49++) {
                                            if (jArr10[i49] != -1) {
                                                j29 += jArr7[i49];
                                            }
                                        }
                                        jM977V6 = C0519d0.m977V(j29, 1000000L, c23277lM29593a.f77765d, RoundingMode.DOWN);
                                    } else {
                                        jM977V6 = C0519d0.m977V(j19 - jArr10[0], 1000000L, c23277lM29593a.f77764c, roundingMode);
                                    }
                                    c23280o3 = new C23280o(c23277lM29593a, jArr8, iArr5, i26, jArr9, iArr6, iArrM10454n1, z15, jM977V6, i21);
                                } else {
                                    jArr11 = jArr9;
                                    length = jArr7.length;
                                    i27 = c23277lM29593a.f77763b;
                                    c25739r3 = c23277lM29593a.f77768g;
                                    if (length == 1 || i27 != 1 || jArr11.length < 2) {
                                        j23 = -1;
                                        i28 = 4;
                                    } else {
                                        jArr10.getClass();
                                        long j39 = jArr10[0];
                                        j23 = -1;
                                        long jM977V8 = j39 + C0519d0.m977V(jArr7[0], c23277lM29593a.f77764c, c23277lM29593a.f77765d, roundingMode);
                                        int length2 = jArr11.length - 1;
                                        i28 = 4;
                                        if (jArr11[0] <= j39 && j39 < jArr11[C0519d0.m996j(4, 0, length2)] && jArr11[C0519d0.m996j(jArr11.length + (-4), 0, length2)] < jM977V8 && jM977V8 <= j19 + 2) {
                                            long jMax = Math.max(0L, j19 - jM977V8);
                                            long jM977V9 = C0519d0.m977V(j39 - jArr11[0], c25739r3.f88817H, c23277lM29593a.f77764c, roundingMode);
                                            long jM977V10 = C0519d0.m977V(jMax, c25739r3.f88817H, c23277lM29593a.f77764c, roundingMode);
                                            if (!(jM977V9 == 0 && jM977V10 == 0) && jM977V9 <= 2147483647L && jM977V10 <= 2147483647L) {
                                                c8212z.f28538a = (int) jM977V9;
                                                c8212z.f28539b = (int) jM977V10;
                                                C0519d0.m976U(jArr11, j22);
                                                c23280o = new C23280o(c23277lM29593a, jArr8, iArr5, i26, jArr11, iArr6, iArrM10454n1, z15, C0519d0.m977V(jArr7[0], 1000000L, c23277lM29593a.f77765d, roundingMode), i21);
                                            } else {
                                                jArr11 = jArr11;
                                            }
                                            c23280o2 = c23280o;
                                        }
                                    }
                                    if (jArr7.length == 1 || jArr7[0] != 0) {
                                        jArr12 = jArr8;
                                        i29 = i21;
                                        if (i27 == 1) {
                                            z17 = true;
                                        } else {
                                            z17 = false;
                                        }
                                        iArr7 = new int[jArr7.length];
                                        iArr8 = new int[jArr7.length];
                                        jArr10.getClass();
                                        i30 = 0;
                                        i31 = 0;
                                        i32 = 0;
                                        z18 = false;
                                        while (i32 < jArr7.length) {
                                            j26 = jArr10[i32];
                                            if (j26 != j23) {
                                                iArr12 = iArr8;
                                                i42 = i32;
                                                jM977V5 = C0519d0.m977V(jArr7[i32], c23277lM29593a.f77764c, c23277lM29593a.f77765d, RoundingMode.DOWN) + j26;
                                                boolean z23 = z18;
                                                iArr7[i42] = C0519d0.m992f(jArr11, j26, true);
                                                iM984b = C0519d0.m984b(jArr11, jM977V5, z17);
                                                i43 = iM984b - 1;
                                                i44 = 0;
                                                while (iM984b < jArr11.length) {
                                                    if (jArr11[iM984b] >= jM977V5) {
                                                        i44++;
                                                        if (i44 > c25739r3.f88849q) {
                                                            break;
                                                        }
                                                    } else {
                                                        i43 = iM984b;
                                                    }
                                                    iM984b++;
                                                }
                                                iArr12[i42] = i43 + 1;
                                                i45 = iArr7[i42];
                                                while (true) {
                                                    i46 = iArr7[i42];
                                                    if (i46 > 0 || (iArr6[i46] & 1) != 0) {
                                                        break;
                                                    }
                                                    iArr7[i42] = i46 - 1;
                                                }
                                                if (i46 == 0 && (iArr6[0] & 1) == 0) {
                                                    iArr7[i42] = i45;
                                                    while (true) {
                                                        i48 = iArr7[i42];
                                                        if (i48 < iArr12[i42] || (iArr6[i48] & 1) != 0) {
                                                            break;
                                                        }
                                                        iArr7[i42] = i48 + 1;
                                                    }
                                                }
                                                int i100 = iArr12[i42];
                                                i47 = iArr7[i42];
                                                int i101 = (i100 - i47) + i30;
                                                if (i31 != i47) {
                                                    z22 = true;
                                                } else {
                                                    z22 = false;
                                                }
                                                z18 = z23 | z22;
                                                i31 = i100;
                                                i30 = i101;
                                            } else {
                                                iArr12 = iArr8;
                                                i42 = i32;
                                            }
                                            i32 = i42 + 1;
                                            iArr8 = iArr12;
                                        }
                                        iArr9 = iArr8;
                                        boolean z24 = z18;
                                        if (i30 != i29) {
                                            z19 = true;
                                        } else {
                                            z19 = false;
                                        }
                                        z20 = z24 | z19;
                                        if (z20) {
                                            jArr13 = new long[i30];
                                        } else {
                                            jArr13 = jArr12;
                                        }
                                        if (z20) {
                                            iArr10 = new int[i30];
                                        } else {
                                            iArr10 = iArr5;
                                        }
                                        if (z20) {
                                            i33 = 0;
                                        } else {
                                            i33 = i26;
                                        }
                                        if (z20) {
                                            iArr11 = new int[i30];
                                        } else {
                                            iArr11 = iArr6;
                                        }
                                        if (z20) {
                                            arrayList2 = new ArrayList();
                                        } else {
                                            arrayList2 = arrayList;
                                        }
                                        jArr14 = new long[i30];
                                        i34 = i33;
                                        i35 = 0;
                                        z21 = false;
                                        i36 = 0;
                                        j24 = 0;
                                        while (i35 < jArr7.length) {
                                            j25 = jArr10[i35];
                                            i37 = iArr7[i35];
                                            jArr15 = jArr14;
                                            i38 = iArr9[i35];
                                            long[] jArr20 = jArr7;
                                            if (z20) {
                                                int i102 = i38 - i37;
                                                System.arraycopy(jArr12, i37, jArr13, i36, i102);
                                                System.arraycopy(iArr5, i37, iArr10, i36, i102);
                                                System.arraycopy(iArr6, i37, iArr11, i36, i102);
                                            }
                                            i39 = i34;
                                            while (i37 < i38) {
                                                RoundingMode roundingMode2 = RoundingMode.DOWN;
                                                long[] jArr21 = jArr12;
                                                i40 = i37;
                                                long jM977V11 = C0519d0.m977V(j24, 1000000L, c23277lM29593a.f77765d, roundingMode2);
                                                jM977V4 = C0519d0.m977V(jArr11[i40] - j25, 1000000L, c23277lM29593a.f77764c, roundingMode2);
                                                if (jM977V4 < 0) {
                                                    z21 = true;
                                                }
                                                jArr15[i36] = jM977V11 + jM977V4;
                                                if (z20 && iArr10[i36] > i39) {
                                                    i39 = iArr5[i40];
                                                }
                                                if (z20 || z15) {
                                                    i41 = 1;
                                                } else {
                                                    i41 = 1;
                                                    if ((iArr11[i36] & 1) != 0) {
                                                        arrayList2.add(Integer.valueOf(i36));
                                                    }
                                                }
                                                i36 += i41;
                                                i37 = i40 + 1;
                                                jArr12 = jArr21;
                                            }
                                            j24 += jArr20[i35];
                                            i35++;
                                            i34 = i39;
                                            jArr7 = jArr20;
                                            jArr14 = jArr15;
                                        }
                                        long[] jArr22 = jArr14;
                                        long jM977V12 = C0519d0.m977V(j24, 1000000L, c23277lM29593a.f77765d, RoundingMode.DOWN);
                                        if (z21) {
                                            C25739r.a aVarM32155a5 = c25739r3.m32155a();
                                            aVarM32155a5.f88899t = true;
                                            c23277lM29593a = c23277lM29593a.m29593a(aVarM32155a5.m32158a());
                                        }
                                        c23280o2 = new C23280o(c23277lM29593a, jArr13, iArr10, i34, jArr22, iArr11, C7992b.m10454n1(arrayList2), z15, jM977V12, jArr13.length);
                                    } else {
                                        jArr10.getClass();
                                        long j40 = jArr10[0];
                                        for (int i103 = 0; i103 < jArr11.length; i103++) {
                                            jArr11[i103] = C0519d0.m977V(jArr11[i103] - j40, 1000000L, c23277lM29593a.f77764c, RoundingMode.DOWN);
                                        }
                                        c23280o = new C23280o(c23277lM29593a, jArr8, iArr5, i26, jArr11, iArr6, iArrM10454n1, z15, C0519d0.m977V(j19 - j40, 1000000L, c23277lM29593a.f77764c, RoundingMode.DOWN), i21);
                                        c23280o2 = c23280o;
                                    }
                                }
                            }
                            c23280o2 = c23280o3;
                            i28 = 4;
                        } else {
                            iM874E2 = 0;
                        }
                        iM874E3 = -1;
                        iMo29569a = iVar.mo29569a();
                        c25739r2 = c23277lM29593a.f77768g;
                        c0497k2 = c0497k10;
                        String str5 = c25739r2.f88847o;
                        if (iMo29569a == -1) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        arrayList = new ArrayList();
                        if (c0497k9 == null) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z14) {
                            i50 = bVar.f77614a;
                            jArr16 = new long[i50];
                            iArr13 = new int[i50];
                            while (bVar.m29568a()) {
                                int i810 = bVar.f77615b;
                                jArr16[i810] = bVar.f77617d;
                                iArr13[i810] = bVar.f77616c;
                            }
                            j27 = iM874E10;
                            i51 = C16311C.ROLE_FLAG_EASY_TO_READ / iMo29569a;
                            iM993g = 0;
                            while (i52 < i50) {
                                iM993g += C0519d0.m993g(iArr13[i52], i51);
                            }
                            jArr6 = new long[iM993g];
                            iArr3 = new int[iM993g];
                            jArr5 = new long[iM993g];
                            iArr2 = new int[iM993g];
                            i53 = 0;
                            i54 = 0;
                            i55 = 0;
                            i56 = 0;
                            i57 = 0;
                            while (i53 < i50) {
                                int i910 = iArr13[i53];
                                j28 = jArr16[i53];
                                int i911 = i53;
                                i58 = i910;
                                int i912 = i50;
                                iMax = i57;
                                while (i58 > 0) {
                                    int iMin2 = Math.min(i51, i58);
                                    jArr6[i56] = j28;
                                    int i913 = i58;
                                    int i914 = iMo29569a * iMin2;
                                    iArr3[i56] = i914;
                                    int i915 = i55 + i914;
                                    iMax = Math.max(iMax, i914);
                                    int i916 = i56;
                                    jArr5[i916] = ((long) i54) * j27;
                                    iArr2[i916] = 1;
                                    j28 += (long) iArr3[i916];
                                    i54 += iMin2;
                                    i56 = i916 + 1;
                                    i58 = i913 - iMin2;
                                    i55 = i915;
                                }
                                i56 = i56;
                                i53 = i911 + 1;
                                i57 = iMax;
                                i50 = i912;
                            }
                            long j310 = ((long) i54) * j27;
                            j20 = i55;
                            if (z12) {
                                jArr6 = new long[0];
                            }
                            if (z12) {
                                iArr3 = new int[0];
                            }
                            if (z12) {
                                jArr5 = new long[0];
                            }
                            if (z12) {
                                iArr2 = new int[0];
                            }
                            i21 = iM993g;
                            i14 = i57;
                            b11 = -1;
                            j19 = j310;
                        } else {
                            if (z12) {
                                jArr3 = new long[0];
                            } else {
                                jArr3 = new long[sampleCount];
                            }
                            if (z12) {
                                iArr = new int[0];
                            } else {
                                iArr = new int[sampleCount];
                            }
                            eVar = iVar;
                            if (z12) {
                                jArr4 = new long[0];
                            } else {
                                jArr4 = new long[sampleCount];
                            }
                            int i917 = iM874E2;
                            if (z12) {
                                iArrCopyOf = new int[0];
                            } else {
                                iArrCopyOf = new int[sampleCount];
                            }
                            int i918 = iM874E3;
                            c0497k3 = c0497k9;
                            iM874E4 = i918;
                            i13 = i917;
                            j16 = 0;
                            j17 = 0;
                            j18 = 0;
                            i14 = 0;
                            iM894m = 0;
                            i15 = 0;
                            iM874E5 = 0;
                            i16 = iM874E;
                            i17 = 0;
                            while (true) {
                                if (i17 < sampleCount) {
                                    int[] iArr15 = iArr;
                                    i18 = iM874E8;
                                    i19 = iM874E9;
                                    jArr5 = jArr4;
                                    iArr2 = iArrCopyOf;
                                    jArr6 = jArr3;
                                    i20 = i15;
                                    iArr3 = iArr15;
                                    break;
                                }
                                i22 = i15;
                                zM29568a = true;
                                while (i22 == 0) {
                                    zM29568a = bVar.m29568a();
                                    if (zM29568a) {
                                        break;
                                        break;
                                    }
                                    int i919 = iM874E8;
                                    long j311 = bVar.f77617d;
                                    i22 = bVar.f77616c;
                                    j18 = j311;
                                    iM874E8 = i919;
                                    iM874E9 = iM874E9;
                                    sampleCount = sampleCount;
                                }
                                i23 = sampleCount;
                                i18 = iM874E8;
                                i19 = iM874E9;
                                if (!zM29568a) {
                                    C0550x.m1062g("Unexpected end of chunk data");
                                    if (z12) {
                                        long[] jArrCopyOf3 = Arrays.copyOf(jArr3, i17);
                                        int[] iArrCopyOf3 = Arrays.copyOf(iArr, i17);
                                        long[] jArrCopyOf4 = Arrays.copyOf(jArr4, i17);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i17);
                                        jArr6 = jArrCopyOf3;
                                        iArr3 = iArrCopyOf3;
                                        jArr5 = jArrCopyOf4;
                                    } else {
                                        iArr3 = iArr;
                                        jArr5 = jArr4;
                                        jArr6 = jArr3;
                                    }
                                    sampleCount = i17;
                                    i20 = i22;
                                    iArr2 = iArrCopyOf;
                                    break;
                                }
                                if (c0497k2 != null) {
                                    while (iM874E5 == 0) {
                                        iM874E5 = c0497k2.m874E();
                                        iM894m = c0497k2.m894m();
                                        i16--;
                                    }
                                    iM874E5--;
                                }
                                nextSampleSize = eVar.readNextSampleSize();
                                long j312 = nextSampleSize;
                                j17 += j312;
                                if (nextSampleSize > i14) {
                                    i14 = nextSampleSize;
                                }
                                if (z12) {
                                    jArr3[i17] = j18;
                                    iArr[i17] = nextSampleSize;
                                    iArr4 = iArr;
                                    jArr4[i17] = j16 + ((long) iM894m);
                                    if (c0497k3 == null) {
                                        i25 = 1;
                                    } else {
                                        i25 = 0;
                                    }
                                    iArrCopyOf[i17] = i25;
                                    if (i17 == iM874E4) {
                                        iArrCopyOf[i17] = 1;
                                        arrayList.add(Integer.valueOf(i17));
                                    }
                                } else {
                                    iArr4 = iArr;
                                }
                                if (c0497k3 == null) {
                                }
                                j16 += (long) iM874E10;
                                iM874E6 = i19 - 1;
                                if (iM874E6 == 0) {
                                    iM894m2 = iM874E10;
                                    i24 = i18;
                                } else {
                                    iM894m2 = iM874E10;
                                    i24 = i18;
                                }
                                j18 += j312;
                                i15 = i22 - 1;
                                i17++;
                                iM874E9 = iM874E6;
                                iM874E8 = i24;
                                sampleCount = i23;
                                iM874E10 = iM894m2;
                                iArr = iArr4;
                            }
                            long j313 = j16 + ((long) iM894m);
                            if (c0497k2 != null) {
                                b11 = -1;
                                z16 = true;
                                break;
                            }
                            while (true) {
                                if (i16 > 0) {
                                    b11 = -1;
                                    z16 = true;
                                    break;
                                }
                                if (c0497k2.m874E() != 0) {
                                    z16 = false;
                                    b11 = -1;
                                    break;
                                }
                                c0497k2.m894m();
                                i16--;
                            }
                            if (i13 == 0) {
                                StringBuilder sb4 = new StringBuilder("Inconsistent stbl box for track ");
                                C2212d.m3579f(sb4, c23277lM29593a.f77762a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                C2212d.m3579f(sb4, i19, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                sb4.append(i18);
                                sb4.append(", remainingSamplesAtTimestampOffset ");
                                sb4.append(iM874E5);
                                if (z16) {
                                    str2 = ", ctts invalid";
                                } else {
                                    str2 = "";
                                }
                                sb4.append(str2);
                                C0550x.m1062g(sb4.toString());
                            } else {
                                StringBuilder sb5 = new StringBuilder("Inconsistent stbl box for track ");
                                C2212d.m3579f(sb5, c23277lM29593a.f77762a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                C2212d.m3579f(sb5, i19, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                sb5.append(i18);
                                sb5.append(", remainingSamplesAtTimestampOffset ");
                                sb5.append(iM874E5);
                                if (z16) {
                                    str2 = ", ctts invalid";
                                } else {
                                    str2 = "";
                                }
                                sb5.append(str2);
                                C0550x.m1062g(sb5.toString());
                            }
                            i21 = sampleCount;
                            j19 = j313;
                            j20 = j17;
                        }
                        j21 = c23277lM29593a.f77767f;
                        if (j21 > 0) {
                            jM977V7 = C0519d0.m977V(j20 * 8, 1000000L, j21, RoundingMode.HALF_DOWN);
                            if (jM977V7 > 0) {
                                C25739r.a aVarM32155a6 = c25739r2.m32155a();
                                aVarM32155a6.f88887h = (int) jM977V7;
                                c23277lM29593a = c23277lM29593a.m29593a(aVarM32155a6.m32158a());
                            }
                        }
                        RoundingMode roundingMode3 = RoundingMode.DOWN;
                        jM977V3 = C0519d0.m977V(j19, 1000000L, c23277lM29593a.f77764c, roundingMode3);
                        iArrM10454n1 = C7992b.m10454n1(arrayList);
                        j22 = c23277lM29593a.f77764c;
                        jArr7 = c23277lM29593a.f77770i;
                        if (jArr7 == null) {
                            if (!z12) {
                                C0519d0.m976U(jArr5, j22);
                            }
                            c23280o3 = new C23280o(c23277lM29593a, jArr6, iArr3, i14, jArr5, iArr2, iArrM10454n1, z15, jM977V3, i21);
                        } else {
                            jArr8 = jArr6;
                            iArr5 = iArr3;
                            jArr9 = jArr5;
                            iArr6 = iArr2;
                            i26 = i14;
                            jArr10 = c23277lM29593a.f77771j;
                            if (z12) {
                                jArr10.getClass();
                                if (jArr7.length == 1) {
                                    while (i49 < jArr7.length) {
                                        if (jArr10[i49] != -1) {
                                            j29 += jArr7[i49];
                                        }
                                    }
                                    jM977V6 = C0519d0.m977V(j29, 1000000L, c23277lM29593a.f77765d, RoundingMode.DOWN);
                                } else {
                                    while (i49 < jArr7.length) {
                                        if (jArr10[i49] != -1) {
                                            j29 += jArr7[i49];
                                        }
                                    }
                                    jM977V6 = C0519d0.m977V(j29, 1000000L, c23277lM29593a.f77765d, RoundingMode.DOWN);
                                }
                                c23280o3 = new C23280o(c23277lM29593a, jArr8, iArr5, i26, jArr9, iArr6, iArrM10454n1, z15, jM977V6, i21);
                            } else {
                                jArr11 = jArr9;
                                length = jArr7.length;
                                i27 = c23277lM29593a.f77763b;
                                c25739r3 = c23277lM29593a.f77768g;
                                if (length == 1) {
                                    j23 = -1;
                                    i28 = 4;
                                    if (jArr7.length == 1) {
                                    }
                                    jArr12 = jArr8;
                                    i29 = i21;
                                    if (i27 == 1) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                    iArr7 = new int[jArr7.length];
                                    iArr8 = new int[jArr7.length];
                                    jArr10.getClass();
                                    i30 = 0;
                                    i31 = 0;
                                    i32 = 0;
                                    z18 = false;
                                    while (i32 < jArr7.length) {
                                        j26 = jArr10[i32];
                                        if (j26 != j23) {
                                            iArr12 = iArr8;
                                            i42 = i32;
                                            jM977V5 = C0519d0.m977V(jArr7[i32], c23277lM29593a.f77764c, c23277lM29593a.f77765d, RoundingMode.DOWN) + j26;
                                            boolean z25 = z18;
                                            iArr7[i42] = C0519d0.m992f(jArr11, j26, true);
                                            iM984b = C0519d0.m984b(jArr11, jM977V5, z17);
                                            i43 = iM984b - 1;
                                            i44 = 0;
                                            while (iM984b < jArr11.length) {
                                                if (jArr11[iM984b] >= jM977V5) {
                                                    i44++;
                                                    if (i44 > c25739r3.f88849q) {
                                                        break;
                                                        break;
                                                    }
                                                } else {
                                                    i43 = iM984b;
                                                }
                                                iM984b++;
                                            }
                                            iArr12[i42] = i43 + 1;
                                            i45 = iArr7[i42];
                                            while (true) {
                                                i46 = iArr7[i42];
                                                if (i46 > 0) {
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr7[i42] = i46 - 1;
                                            }
                                            if (i46 == 0) {
                                                iArr7[i42] = i45;
                                                while (true) {
                                                    i48 = iArr7[i42];
                                                    if (i48 < iArr12[i42]) {
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr7[i42] = i48 + 1;
                                                }
                                            }
                                            int i104 = iArr12[i42];
                                            i47 = iArr7[i42];
                                            int i105 = (i104 - i47) + i30;
                                            if (i31 != i47) {
                                                z22 = true;
                                            } else {
                                                z22 = false;
                                            }
                                            z18 = z25 | z22;
                                            i31 = i104;
                                            i30 = i105;
                                        } else {
                                            iArr12 = iArr8;
                                            i42 = i32;
                                        }
                                        i32 = i42 + 1;
                                        iArr8 = iArr12;
                                    }
                                    iArr9 = iArr8;
                                    boolean z26 = z18;
                                    if (i30 != i29) {
                                        z19 = true;
                                    } else {
                                        z19 = false;
                                    }
                                    z20 = z26 | z19;
                                    if (z20) {
                                        jArr13 = new long[i30];
                                    } else {
                                        jArr13 = jArr12;
                                    }
                                    if (z20) {
                                        iArr10 = new int[i30];
                                    } else {
                                        iArr10 = iArr5;
                                    }
                                    if (z20) {
                                        i33 = 0;
                                    } else {
                                        i33 = i26;
                                    }
                                    if (z20) {
                                        iArr11 = new int[i30];
                                    } else {
                                        iArr11 = iArr6;
                                    }
                                    if (z20) {
                                        arrayList2 = new ArrayList();
                                    } else {
                                        arrayList2 = arrayList;
                                    }
                                    jArr14 = new long[i30];
                                    i34 = i33;
                                    i35 = 0;
                                    z21 = false;
                                    i36 = 0;
                                    j24 = 0;
                                    while (i35 < jArr7.length) {
                                        j25 = jArr10[i35];
                                        i37 = iArr7[i35];
                                        jArr15 = jArr14;
                                        i38 = iArr9[i35];
                                        long[] jArr23 = jArr7;
                                        if (z20) {
                                            int i106 = i38 - i37;
                                            System.arraycopy(jArr12, i37, jArr13, i36, i106);
                                            System.arraycopy(iArr5, i37, iArr10, i36, i106);
                                            System.arraycopy(iArr6, i37, iArr11, i36, i106);
                                        }
                                        i39 = i34;
                                        while (i37 < i38) {
                                            RoundingMode roundingMode4 = RoundingMode.DOWN;
                                            long[] jArr24 = jArr12;
                                            i40 = i37;
                                            long jM977V13 = C0519d0.m977V(j24, 1000000L, c23277lM29593a.f77765d, roundingMode4);
                                            jM977V4 = C0519d0.m977V(jArr11[i40] - j25, 1000000L, c23277lM29593a.f77764c, roundingMode4);
                                            if (jM977V4 < 0) {
                                                z21 = true;
                                            }
                                            jArr15[i36] = jM977V13 + jM977V4;
                                            if (z20) {
                                                i39 = iArr5[i40];
                                            }
                                            if (z20) {
                                                i41 = 1;
                                            } else {
                                                i41 = 1;
                                            }
                                            i36 += i41;
                                            i37 = i40 + 1;
                                            jArr12 = jArr24;
                                        }
                                        j24 += jArr23[i35];
                                        i35++;
                                        i34 = i39;
                                        jArr7 = jArr23;
                                        jArr14 = jArr15;
                                    }
                                    long[] jArr25 = jArr14;
                                    long jM977V14 = C0519d0.m977V(j24, 1000000L, c23277lM29593a.f77765d, RoundingMode.DOWN);
                                    if (z21) {
                                        C25739r.a aVarM32155a7 = c25739r3.m32155a();
                                        aVarM32155a7.f88899t = true;
                                        c23277lM29593a = c23277lM29593a.m29593a(aVarM32155a7.m32158a());
                                    }
                                    c23280o2 = new C23280o(c23277lM29593a, jArr13, iArr10, i34, jArr25, iArr11, C7992b.m10454n1(arrayList2), z15, jM977V14, jArr13.length);
                                } else {
                                    j23 = -1;
                                    i28 = 4;
                                    if (jArr7.length == 1) {
                                    }
                                    jArr12 = jArr8;
                                    i29 = i21;
                                    if (i27 == 1) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                    iArr7 = new int[jArr7.length];
                                    iArr8 = new int[jArr7.length];
                                    jArr10.getClass();
                                    i30 = 0;
                                    i31 = 0;
                                    i32 = 0;
                                    z18 = false;
                                    while (i32 < jArr7.length) {
                                        j26 = jArr10[i32];
                                        if (j26 != j23) {
                                            iArr12 = iArr8;
                                            i42 = i32;
                                            jM977V5 = C0519d0.m977V(jArr7[i32], c23277lM29593a.f77764c, c23277lM29593a.f77765d, RoundingMode.DOWN) + j26;
                                            boolean z27 = z18;
                                            iArr7[i42] = C0519d0.m992f(jArr11, j26, true);
                                            iM984b = C0519d0.m984b(jArr11, jM977V5, z17);
                                            i43 = iM984b - 1;
                                            i44 = 0;
                                            while (iM984b < jArr11.length) {
                                                if (jArr11[iM984b] >= jM977V5) {
                                                    i44++;
                                                    if (i44 > c25739r3.f88849q) {
                                                        break;
                                                        break;
                                                    }
                                                } else {
                                                    i43 = iM984b;
                                                }
                                                iM984b++;
                                            }
                                            iArr12[i42] = i43 + 1;
                                            i45 = iArr7[i42];
                                            while (true) {
                                                i46 = iArr7[i42];
                                                if (i46 > 0) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr7[i42] = i46 - 1;
                                            }
                                            if (i46 == 0) {
                                                iArr7[i42] = i45;
                                                while (true) {
                                                    i48 = iArr7[i42];
                                                    if (i48 < iArr12[i42]) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr7[i42] = i48 + 1;
                                                }
                                            }
                                            int i107 = iArr12[i42];
                                            i47 = iArr7[i42];
                                            int i108 = (i107 - i47) + i30;
                                            if (i31 != i47) {
                                                z22 = true;
                                            } else {
                                                z22 = false;
                                            }
                                            z18 = z27 | z22;
                                            i31 = i107;
                                            i30 = i108;
                                        } else {
                                            iArr12 = iArr8;
                                            i42 = i32;
                                        }
                                        i32 = i42 + 1;
                                        iArr8 = iArr12;
                                    }
                                    iArr9 = iArr8;
                                    boolean z28 = z18;
                                    if (i30 != i29) {
                                        z19 = true;
                                    } else {
                                        z19 = false;
                                    }
                                    z20 = z28 | z19;
                                    if (z20) {
                                        jArr13 = new long[i30];
                                    } else {
                                        jArr13 = jArr12;
                                    }
                                    if (z20) {
                                        iArr10 = new int[i30];
                                    } else {
                                        iArr10 = iArr5;
                                    }
                                    if (z20) {
                                        i33 = 0;
                                    } else {
                                        i33 = i26;
                                    }
                                    if (z20) {
                                        iArr11 = new int[i30];
                                    } else {
                                        iArr11 = iArr6;
                                    }
                                    if (z20) {
                                        arrayList2 = new ArrayList();
                                    } else {
                                        arrayList2 = arrayList;
                                    }
                                    jArr14 = new long[i30];
                                    i34 = i33;
                                    i35 = 0;
                                    z21 = false;
                                    i36 = 0;
                                    j24 = 0;
                                    while (i35 < jArr7.length) {
                                        j25 = jArr10[i35];
                                        i37 = iArr7[i35];
                                        jArr15 = jArr14;
                                        i38 = iArr9[i35];
                                        long[] jArr26 = jArr7;
                                        if (z20) {
                                            int i109 = i38 - i37;
                                            System.arraycopy(jArr12, i37, jArr13, i36, i109);
                                            System.arraycopy(iArr5, i37, iArr10, i36, i109);
                                            System.arraycopy(iArr6, i37, iArr11, i36, i109);
                                        }
                                        i39 = i34;
                                        while (i37 < i38) {
                                            RoundingMode roundingMode5 = RoundingMode.DOWN;
                                            long[] jArr27 = jArr12;
                                            i40 = i37;
                                            long jM977V15 = C0519d0.m977V(j24, 1000000L, c23277lM29593a.f77765d, roundingMode5);
                                            jM977V4 = C0519d0.m977V(jArr11[i40] - j25, 1000000L, c23277lM29593a.f77764c, roundingMode5);
                                            if (jM977V4 < 0) {
                                                z21 = true;
                                            }
                                            jArr15[i36] = jM977V15 + jM977V4;
                                            if (z20) {
                                                i39 = iArr5[i40];
                                            }
                                            if (z20) {
                                                i41 = 1;
                                            } else {
                                                i41 = 1;
                                            }
                                            i36 += i41;
                                            i37 = i40 + 1;
                                            jArr12 = jArr27;
                                        }
                                        j24 += jArr26[i35];
                                        i35++;
                                        i34 = i39;
                                        jArr7 = jArr26;
                                        jArr14 = jArr15;
                                    }
                                    long[] jArr28 = jArr14;
                                    long jM977V16 = C0519d0.m977V(j24, 1000000L, c23277lM29593a.f77765d, RoundingMode.DOWN);
                                    if (z21) {
                                        C25739r.a aVarM32155a8 = c25739r3.m32155a();
                                        aVarM32155a8.f88899t = true;
                                        c23277lM29593a = c23277lM29593a.m29593a(aVarM32155a8.m32158a());
                                    }
                                    c23280o2 = new C23280o(c23277lM29593a, jArr13, iArr10, i34, jArr28, iArr11, C7992b.m10454n1(arrayList2), z15, jM977V16, jArr13.length);
                                }
                                c23280o2 = c23280o;
                            }
                        }
                        c23280o2 = c23280o3;
                        i28 = 4;
                    }
                    arrayList3.add(c23280o2);
                }
            }
            i63 = i11 + 1;
            arrayList3 = arrayList3;
            i62 = i12;
            i59 = i10;
            i61 = i28;
            b12 = b11;
            i60 = 8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:204:0x0374 A[EDGE_INSN: B:204:0x0374->B:207:0x0398 BREAK  A[LOOP:4: B:165:0x02f7->B:205:0x0384]] */
    /* JADX INFO: renamed from: j */
    public static C25747z m29566j(AbstractC0776d.b bVar) {
        int i10;
        C25747z c25747z;
        C25747z c25747zM32177b;
        C25747z c25747z2;
        int iM871B;
        char c10;
        C25747z c25747z3;
        Object objM29584e;
        C0497K c0497k = bVar.f2550b;
        int i11 = 8;
        c0497k.m883N(8);
        C25747z c25747z4 = new C25747z(new C25747z.a[0]);
        while (c0497k.m885a() >= i11) {
            int i12 = c0497k.f1632b;
            int iM894m = c0497k.m894m();
            int iM894m2 = c0497k.m894m();
            String str = null;
            int i13 = 4;
            if (iM894m2 == 1835365473) {
                c0497k.m883N(i12);
                int i14 = i12 + iM894m;
                c0497k.m884O(i11);
                m29557a(c0497k);
                while (true) {
                    int i15 = c0497k.f1632b;
                    if (i15 < i14) {
                        int iM894m3 = c0497k.m894m();
                        c10 = '\f';
                        if (c0497k.m894m() == 1768715124) {
                            c0497k.m883N(i15);
                            int i16 = i15 + iM894m3;
                            c0497k.m884O(i11);
                            ArrayList arrayList = new ArrayList();
                            while (true) {
                                int i17 = c0497k.f1632b;
                                if (i17 >= i16) {
                                    break;
                                }
                                int iM894m4 = c0497k.m894m() + i17;
                                int iM894m5 = c0497k.m894m();
                                int i18 = (iM894m5 >> 24) & 255;
                                if (i18 == 169 || i18 == 253) {
                                    int i19 = 16777215 & iM894m5;
                                    if (i19 == 6516084) {
                                        int iM894m6 = c0497k.m894m();
                                        if (c0497k.m894m() == 1684108385) {
                                            c0497k.m884O(8);
                                            String strM904w = c0497k.m904w(iM894m6 - 16);
                                            objM29584e = new C20740e(C16311C.LANGUAGE_UNDETERMINED, strM904w, strM904w);
                                        } else {
                                            C0550x.m1062g("Failed to parse comment attribute: " + AbstractC0776d.m1407a(iM894m5));
                                            objM29584e = null;
                                        }
                                    } else if (i19 == 7233901 || i19 == 7631467) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, MetadataItem.ID_TYPE_ID3_TITLE);
                                    } else if (i19 == 6516589 || i19 == 7828084) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, MetadataItem.ID_TYPE_ID3_COMPOSER_NAME);
                                    } else if (i19 == 6578553) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, "TDRC");
                                    } else if (i19 == 4280916) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, MetadataItem.ID_TYPE_ID3_ARTIST_NAME);
                                    } else if (i19 == 7630703) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, "TSSE");
                                    } else if (i19 == 6384738) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, MetadataItem.ID_TYPE_ID3_ALBUM_TITLE);
                                    } else if (i19 == 7108978) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, "USLT");
                                    } else if (i19 == 6776174) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, "TCON");
                                    } else if (i19 == 6779504) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, "TIT1");
                                    } else if (i19 == 7173742) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, "MVNM");
                                    } else if (i19 == 7173737) {
                                        objM29584e = C23271f.m29583d(iM894m5, "MVIN", c0497k, true, false);
                                    } else {
                                        C0550x.m1057b("Skipped unknown metadata entry: " + AbstractC0776d.m1407a(iM894m5));
                                        c0497k.m883N(iM894m4);
                                        objM29584e = null;
                                    }
                                    c0497k.m883N(iM894m4);
                                } else {
                                    if (iM894m5 == 1735291493) {
                                        try {
                                            String strM27333a = C20744i.m27333a(C23271f.m29582c(c0497k) - 1);
                                            if (strM27333a != null) {
                                                objM29584e = new C20748m("TCON", str, AbstractC6765E.m9119E(strM27333a));
                                            } else {
                                                C0550x.m1062g("Failed to parse standard genre code");
                                                objM29584e = str;
                                            }
                                        } catch (Throwable th2) {
                                            c0497k.m883N(iM894m4);
                                            throw th2;
                                        }
                                    } else if (iM894m5 == 1684632427) {
                                        objM29584e = C23271f.m29581b(iM894m5, c0497k, "TPOS");
                                    } else if (iM894m5 == 1953655662) {
                                        objM29584e = C23271f.m29581b(iM894m5, c0497k, "TRCK");
                                    } else if (iM894m5 == 1953329263) {
                                        objM29584e = C23271f.m29583d(iM894m5, "TBPM", c0497k, true, false);
                                    } else if (iM894m5 == 1668311404) {
                                        objM29584e = C23271f.m29583d(iM894m5, "TCMP", c0497k, true, true);
                                    } else if (iM894m5 == 1668249202) {
                                        objM29584e = C23271f.m29580a(c0497k);
                                    } else if (iM894m5 == 1631670868) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, "TPE2");
                                    } else if (iM894m5 == 1936682605) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, "TSOT");
                                    } else if (iM894m5 == 1936679276) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, "TSOA");
                                    } else if (iM894m5 == 1936679282) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, "TSOP");
                                    } else if (iM894m5 == 1936679265) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, "TSO2");
                                    } else if (iM894m5 == 1936679791) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, "TSOC");
                                    } else if (iM894m5 == 1920233063) {
                                        objM29584e = C23271f.m29583d(iM894m5, "ITUNESADVISORY", c0497k, false, false);
                                    } else if (iM894m5 == 1885823344) {
                                        objM29584e = C23271f.m29583d(iM894m5, "ITUNESGAPLESS", c0497k, false, true);
                                    } else if (iM894m5 == 1936683886) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, "TVSHOWSORT");
                                    } else if (iM894m5 == 1953919848) {
                                        objM29584e = C23271f.m29584e(iM894m5, c0497k, "TVSHOW");
                                    } else if (iM894m5 == 757935405) {
                                        String strM904w2 = str;
                                        String strM904w3 = strM904w2;
                                        int i20 = -1;
                                        int i21 = -1;
                                        while (true) {
                                            int i22 = c0497k.f1632b;
                                            if (i22 >= iM894m4) {
                                                break;
                                            }
                                            int iM894m7 = c0497k.m894m();
                                            int iM894m8 = c0497k.m894m();
                                            c0497k.m884O(i13);
                                            if (iM894m8 == 1835360622) {
                                                strM904w2 = c0497k.m904w(iM894m7 - 12);
                                            } else if (iM894m8 == 1851878757) {
                                                strM904w3 = c0497k.m904w(iM894m7 - 12);
                                            } else {
                                                if (iM894m8 == 1684108385) {
                                                    i20 = i22;
                                                    i21 = iM894m7;
                                                }
                                                c0497k.m884O(iM894m7 - 12);
                                            }
                                            i13 = 4;
                                        }
                                        if (strM904w2 == null || strM904w3 == null || i20 == -1) {
                                            objM29584e = null;
                                        } else {
                                            c0497k.m883N(i20);
                                            c0497k.m884O(16);
                                            objM29584e = new C20745j(strM904w2, strM904w3, c0497k.m904w(i21 - 16));
                                        }
                                        c0497k.m883N(iM894m4);
                                    } else {
                                        C0550x.m1057b("Skipped unknown metadata entry: " + AbstractC0776d.m1407a(iM894m5));
                                        c0497k.m883N(iM894m4);
                                        objM29584e = null;
                                    }
                                    c0497k.m883N(iM894m4);
                                }
                                if (objM29584e != null) {
                                    arrayList.add(objM29584e);
                                }
                                str = null;
                                i13 = 4;
                            }
                            if (!arrayList.isEmpty()) {
                                c25747z3 = new C25747z(arrayList);
                                break;
                            }
                            break;
                        }
                        c0497k.m883N(i15 + iM894m3);
                        i11 = 8;
                        str = null;
                        i13 = 4;
                    } else {
                        c10 = '\f';
                    }
                    c25747z3 = null;
                    break;
                }
                c25747z4 = c25747z4.m32177b(c25747z3);
                i10 = 8;
            } else {
                if (iM894m2 == 1936553057) {
                    c0497k.m883N(i12);
                    int i23 = i12 + iM894m;
                    c0497k.m884O(12);
                    while (true) {
                        int i24 = c0497k.f1632b;
                        if (i24 < i23) {
                            int iM894m9 = c0497k.m894m();
                            if (c0497k.m894m() == 1935766900) {
                                if (iM894m9 >= 16) {
                                    c0497k.m884O(4);
                                    int i25 = 0;
                                    int i26 = -1;
                                    for (int i27 = 0; i27 < 2; i27++) {
                                        int iM870A = c0497k.m870A();
                                        int iM870A2 = c0497k.m870A();
                                        if (iM870A == 0) {
                                            i26 = iM870A2;
                                        } else if (iM870A == 1) {
                                            i25 = iM870A2;
                                        }
                                    }
                                    if (i26 != 12) {
                                        if (i26 != 13) {
                                            if (i26 != 21) {
                                                iM871B = -2147483647;
                                            } else {
                                                i10 = 8;
                                                if (c0497k.m885a() >= 8 && c0497k.f1632b + 8 <= i23) {
                                                    int iM894m10 = c0497k.m894m();
                                                    int iM894m11 = c0497k.m894m();
                                                    if (iM894m10 >= 12 && iM894m11 == 1936877170) {
                                                        iM871B = c0497k.m871B();
                                                    }
                                                }
                                                iM871B = -2147483647;
                                            }
                                            if (iM871B == -2147483647) {
                                                c25747z2 = new C25747z(new C21049c(iM871B, i25));
                                                break;
                                            }
                                            break;
                                        }
                                        iM871B = 120;
                                    } else {
                                        iM871B = 240;
                                    }
                                    i10 = 8;
                                    if (iM871B == -2147483647) {
                                        c25747z2 = new C25747z(new C21049c(iM871B, i25));
                                        break;
                                    }
                                    break;
                                }
                                c25747z2 = null;
                                i10 = 8;
                                break;
                            }
                            c0497k.m883N(i24 + iM894m9);
                        } else {
                            i10 = 8;
                        }
                        c25747z2 = null;
                        break;
                    }
                    c25747zM32177b = c25747z4.m32177b(c25747z2);
                } else {
                    i10 = 8;
                    if (iM894m2 == -1451722374) {
                        short sM905x = c0497k.m905x();
                        c0497k.m884O(2);
                        String strM906y = c0497k.m906y(sM905x, StandardCharsets.UTF_8);
                        int iMax = Math.max(strM906y.lastIndexOf(43), strM906y.lastIndexOf(45));
                        try {
                            c25747z = new C25747z(new C0777e(Float.parseFloat(strM906y.substring(0, iMax)), Float.parseFloat(strM906y.substring(iMax, strM906y.length() - 1))));
                        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                            c25747z = null;
                        }
                        c25747zM32177b = c25747z4.m32177b(c25747z);
                    }
                }
                c25747z4 = c25747zM32177b;
            }
            c0497k.m883N(i12 + iM894m);
            i11 = i10;
        }
        return c25747z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public static void m29567k(C0497K c0497k, int i10, int i11, int i12, int i13, String str, int i14, C25737p c25737p, g gVar, int i15) throws C25701B {
        int i16;
        String str2;
        String str3;
        int i17;
        String str4;
        int i18;
        C25737p c25737p2;
        List<byte[]> listM9119E;
        int i19;
        int i20;
        C0773a c0773aM1405a;
        byte b10;
        int i21;
        int i22;
        int i23;
        C0779g.k kVar;
        String str5;
        ByteBuffer byteBufferOrder;
        int i24;
        int i25;
        int i26;
        int i27;
        int iM855g;
        int i28;
        int iM32142f;
        int iM32143g;
        C25733l c25733l;
        C25733l c25733l2;
        List<byte[]> listM9119E2;
        int i29;
        d dVar;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35 = i12;
        C25737p c25737pM32146a = c25737p;
        int i36 = 11;
        int i37 = 7;
        c0497k.m883N(i11 + 16);
        c0497k.m884O(16);
        int iM877H = c0497k.m877H();
        int i38 = 5;
        int iM877H2 = c0497k.m877H();
        byte b11 = 3;
        c0497k.m884O(50);
        int i39 = c0497k.f1632b;
        int i40 = 8;
        int i41 = 4;
        int iIntValue = i10;
        if (iIntValue == 1701733238) {
            Pair<Integer, C23278m> pairM29564h = m29564h(c0497k, i11, i35);
            if (pairM29564h != null) {
                iIntValue = ((Integer) pairM29564h.first).intValue();
                c25737pM32146a = c25737pM32146a == null ? null : c25737pM32146a.m32146a(((C23278m) pairM29564h.second).f77775b);
                if (c25737pM32146a != null) {
                    i16 = 1;
                    for (int i42 = 0; i42 < c25737pM32146a.f88754d; i42++) {
                        C25737p.b bVar = c25737pM32146a.f88751a[i42];
                        boolean zEquals = C25732k.f88697e.equals(bVar.f88756b);
                        C23278m c23278m = (C23278m) pairM29564h.second;
                        boolean z10 = c23278m.f77774a;
                        boolean zEquals2 = Arrays.equals(c23278m.f77776c.f28392b, new byte[16]);
                        byte[] bArr = bVar.f88759e;
                        boolean z11 = bArr != null;
                        if (zEquals && z10 && z11 && zEquals2) {
                            System.arraycopy(C23274i.m29588b(bArr), 0, ((C23278m) pairM29564h.second).f77776c.f28392b, 0, 16);
                            break;
                        }
                    }
                } else {
                    i16 = 1;
                }
                gVar.f77631a[i15] = (C23278m) pairM29564h.second;
            } else {
                i16 = 1;
            }
            c0497k.m883N(i39);
        } else {
            i16 = 1;
        }
        String str6 = MimeTypes.VIDEO_H263;
        String str7 = iIntValue == 1831958048 ? MimeTypes.VIDEO_MPEG : iIntValue == 1211250227 ? MimeTypes.VIDEO_H263 : null;
        int i43 = i39;
        int iM855g2 = 8;
        int i44 = 8;
        List<byte[]> listM9128g = null;
        ByteBuffer byteBuffer = null;
        C0773a c0773a = null;
        String string = null;
        byte[] bArrCopyOfRange = null;
        int i45 = -1;
        int i46 = -1;
        int i47 = -1;
        int i48 = -1;
        int i49 = -1;
        int iM32142f2 = -1;
        int i50 = -1;
        int iM32143g2 = -1;
        a aVar = null;
        c cVar = null;
        C0779g.k kVar2 = null;
        float fM874E = 1.0f;
        boolean z12 = false;
        while (i43 - i11 < i35) {
            c0497k.m883N(i43);
            int i51 = c0497k.f1632b;
            String str8 = str6;
            int iM894m = c0497k.m894m();
            z12 = z12;
            if (iM894m == 0 && c0497k.f1632b - i11 == i35) {
                break;
            }
            C8203q.m10741a("childAtomSize must be positive", iM894m > 0 ? i16 : 0);
            int iM894m2 = c0497k.m894m();
            int i52 = i43;
            if (iM894m2 == 1635148611) {
                C8203q.m10741a(null, str7 == null ? i16 : 0);
                c0497k.m883N(i51 + 8);
                C8190d c8190dM10716a = C8190d.m10716a(c0497k);
                gVar.f77633c = c8190dM10716a.f28438b;
                if (!z12) {
                    fM874E = c8190dM10716a.f28447k;
                }
                ArrayList arrayList = c8190dM10716a.f28437a;
                String str9 = c8190dM10716a.f28448l;
                int i53 = c8190dM10716a.f28446j;
                int i54 = c8190dM10716a.f28443g;
                int i55 = c8190dM10716a.f28444h;
                int i56 = c8190dM10716a.f28445i;
                int i57 = c8190dM10716a.f28441e;
                int i58 = c8190dM10716a.f28442f;
                iM855g2 = i57;
                c25737p2 = c25737pM32146a;
                i19 = iM877H2;
                i20 = iM877H;
                c0773aM1405a = c0773a;
                i23 = i40;
                i22 = i16;
                str4 = MimeTypes.VIDEO_H264;
                i17 = i55;
                iM32143g2 = i56;
                kVar = kVar2;
                listM9119E = arrayList;
                string = str9;
                i46 = i53;
                iM32142f2 = i54;
                b10 = b11;
                z12 = z12;
                i18 = i58;
            } else {
                byteBuffer = byteBuffer;
                if (iM894m2 == 1752589123) {
                    C8203q.m10741a(null, str7 == null ? i16 : 0);
                    c0497k.m883N(i51 + 8);
                    C8171A c8171aM10692a = C8171A.m10692a(c0497k, false, null);
                    gVar.f77633c = c8171aM10692a.f28338b;
                    if (!z12) {
                        fM874E = c8171aM10692a.f28348l;
                    }
                    int i59 = c8171aM10692a.f28347k;
                    if (i59 != -1) {
                        i45 = i59;
                    }
                    List<byte[]> list = c8171aM10692a.f28337a;
                    int i60 = c8171aM10692a.f28349m;
                    int i61 = c8171aM10692a.f28339c;
                    String str10 = c8171aM10692a.f28350n;
                    int i62 = c8171aM10692a.f28340d;
                    int i63 = c8171aM10692a.f28341e;
                    int i64 = c8171aM10692a.f28344h;
                    int i65 = c8171aM10692a.f28345i;
                    int i66 = c8171aM10692a.f28346j;
                    int i67 = c8171aM10692a.f28342f;
                    int i68 = c8171aM10692a.f28343g;
                    C0779g.k kVar3 = c8171aM10692a.f28351o;
                    c25737p2 = c25737pM32146a;
                    listM9119E = list;
                    i19 = iM877H2;
                    i20 = iM877H;
                    str4 = MimeTypes.VIDEO_H265;
                    c0773aM1405a = c0773a;
                    b10 = b11;
                    i23 = i40;
                    i22 = i16;
                    i17 = i65;
                    iM32143g2 = i66;
                    iM855g2 = i67;
                    i48 = i62;
                    i49 = i63;
                    iM32142f2 = i64;
                    i18 = i68;
                    i47 = i61;
                    i46 = i60;
                    kVar = kVar3;
                    string = str10;
                } else {
                    if (iM894m2 == 1818785347) {
                        C8203q.m10741a("lhvC must follow hvcC atom", MimeTypes.VIDEO_H265.equals(str7));
                        C0779g.k kVar4 = kVar2;
                        C8203q.m10741a("must have at least two layers", (kVar4 == null || kVar4.f2599a.size() < 2) ? 0 : i16);
                        c0497k.m883N(i51 + 8);
                        kVar4.getClass();
                        C8171A c8171aM10692a2 = C8171A.m10692a(c0497k, i16, kVar4);
                        C8203q.m10741a("nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms", gVar.f77633c == c8171aM10692a2.f28338b);
                        int i69 = c8171aM10692a2.f28344h;
                        int i70 = iM32142f2;
                        if (i69 != -1) {
                            C8203q.m10741a("colorSpace must be the same for both views", i70 == i69);
                        }
                        int i71 = c8171aM10692a2.f28345i;
                        int i72 = i50;
                        if (i71 != -1) {
                            C8203q.m10741a("colorRange must be the same for both views", i72 == i71);
                        }
                        int i73 = c8171aM10692a2.f28346j;
                        if (i73 != -1) {
                            int i74 = iM32143g2;
                            i34 = i74;
                            C8203q.m10741a("colorTransfer must be the same for both views", i74 == i73);
                        } else {
                            i34 = iM32143g2;
                        }
                        int i75 = iM855g2;
                        C8203q.m10741a("bitdepthLuma must be the same for both views", i75 == c8171aM10692a2.f28342f);
                        int i76 = i44;
                        C8203q.m10741a("bitdepthChroma must be the same for both views", i76 == c8171aM10692a2.f28343g);
                        if (listM9128g != null) {
                            AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
                            AbstractC6765E.a aVar2 = new AbstractC6765E.a();
                            aVar2.m9113e(listM9128g);
                            aVar2.m9113e(c8171aM10692a2.f28337a);
                            listM9128g = aVar2.m9128g();
                        } else {
                            C8203q.m10741a("initializationData must be already set from hvcC atom", false);
                        }
                        str5 = "video/mv-hevc";
                        c25737p2 = c25737pM32146a;
                        listM9119E = listM9128g;
                        i19 = iM877H2;
                        i17 = i72;
                        i20 = iM877H;
                        c0773aM1405a = c0773a;
                        b10 = b11;
                        i23 = i40;
                        iM32143g2 = i34;
                        iM855g2 = i75;
                        i22 = 1;
                        string = c8171aM10692a2.f28350n;
                        kVar = kVar4;
                        iM32142f2 = i70;
                        i18 = i76;
                    } else {
                        int i77 = iM32142f2;
                        i17 = i50;
                        C0779g.k kVar5 = kVar2;
                        str4 = str7;
                        int i78 = iM32143g2;
                        int i79 = iM855g2;
                        i18 = i44;
                        c25737p2 = c25737pM32146a;
                        listM9119E = listM9128g;
                        if (iM894m2 == 1987470147) {
                            C8203q.m10741a(null, str4 == null);
                            c0497k.m883N(i51 + 8);
                            try {
                                if (c0497k.m894m() != 0) {
                                    throw C25701B.m32071a(null, "Unsupported VVC version");
                                }
                                int iM870A = c0497k.m870A();
                                int i80 = (iM870A >> 1) & 3;
                                boolean z13 = (iM870A & 1) != 0;
                                int i81 = i80 + 1;
                                String str11 = "L";
                                if (z13) {
                                    c0497k.m884O(1);
                                    int iM870A2 = (c0497k.m870A() >> 4) & 7;
                                    int iM870A3 = (c0497k.m870A() >> 5) & 7;
                                    int iM870A4 = c0497k.m870A() & 63;
                                    int iM870A5 = c0497k.m870A();
                                    int i82 = (iM870A5 >> 1) & 127;
                                    str11 = (iM870A5 & 1) != 0 ? "H" : "L";
                                    int iM870A6 = c0497k.m870A();
                                    c0497k.m884O(iM870A4);
                                    if (iM870A2 > 1) {
                                        int iM870A7 = c0497k.m870A();
                                        int i83 = 1;
                                        int i84 = 0;
                                        while (i84 < iM870A2 - 1) {
                                            if (((iM870A7 >> (7 - i84)) & 1) != 0) {
                                                i33 = i83;
                                                c0497k.m884O(i33);
                                            } else {
                                                i33 = i83;
                                            }
                                            i84 += i33;
                                            i83 = i33;
                                        }
                                    }
                                    c0497k.m884O(c0497k.m870A() * 4);
                                    c0497k.m884O(6);
                                    i31 = iM870A6;
                                    i30 = i82;
                                    str11 = str11;
                                    i32 = iM870A3;
                                } else {
                                    i30 = 0;
                                    i31 = 0;
                                    i32 = 0;
                                }
                                int iM870A8 = c0497k.m870A();
                                float f10 = fM874E;
                                int i85 = c0497k.f1632b;
                                i19 = iM877H2;
                                i20 = iM877H;
                                int i86 = 0;
                                int i87 = 0;
                                while (i86 < iM870A8) {
                                    int i88 = i86;
                                    int iM870A9 = c0497k.m870A() & 31;
                                    C0773a c0773a2 = c0773a;
                                    int iM877H3 = (iM870A9 == 13 || iM870A9 == 12) ? 1 : c0497k.m877H();
                                    int i89 = 0;
                                    while (i89 < iM877H3) {
                                        int i90 = iM877H3;
                                        int iM877H4 = c0497k.m877H();
                                        i87 = iM877H4 + 4 + i87;
                                        c0497k.m884O(iM877H4);
                                        i89++;
                                        iM877H3 = i90;
                                    }
                                    i86 = i88 + 1;
                                    c0773a = c0773a2;
                                }
                                c0773aM1405a = c0773a;
                                c0497k.m883N(i85);
                                byte[] bArr2 = new byte[i87];
                                int i91 = 0;
                                int i92 = 0;
                                while (i91 < iM870A8) {
                                    int iM870A10 = c0497k.m870A() & 31;
                                    int i93 = iM870A8;
                                    int iM877H5 = (iM870A10 == 13 || iM870A10 == 12) ? 1 : c0497k.m877H();
                                    int i94 = 0;
                                    while (i94 < iM877H5) {
                                        int i95 = iM877H5;
                                        int iM877H6 = c0497k.m877H();
                                        int i96 = i94;
                                        int i97 = i41;
                                        System.arraycopy(C0779g.f2556a, 0, bArr2, i92, i97);
                                        int i98 = i92 + i97;
                                        c0497k.m892k(bArr2, i98, iM877H6);
                                        i92 = i98 + iM877H6;
                                        i94 = i96 + 1;
                                        iM877H5 = i95;
                                        i91 = i91;
                                        i78 = i78;
                                        i41 = 4;
                                    }
                                    i91++;
                                    iM870A8 = i93;
                                    i41 = 4;
                                }
                                int i99 = i78;
                                Locale locale = Locale.US;
                                String str12 = "vvc1." + i30 + "." + str11 + i31;
                                C6809l0 c6809l0M9119E = AbstractC6765E.m9119E(bArr2);
                                iM855g2 = i32 + 8;
                                gVar.f77633c = i81;
                                z12 = z12;
                                string = str12;
                                str4 = "video/vvc";
                                listM9119E = c6809l0M9119E;
                                kVar = kVar5;
                                b10 = b11;
                                i23 = i40;
                                i18 = iM855g2;
                                fM874E = f10;
                                iM32143g2 = i99;
                                i22 = 1;
                                i46 = 16;
                            } catch (ArrayIndexOutOfBoundsException e10) {
                                throw C25701B.m32071a(e10, "Error parsing VVC configuration");
                            }
                        } else {
                            i19 = iM877H2;
                            fM874E = fM874E;
                            i20 = iM877H;
                            c0773aM1405a = c0773a;
                            if (iM894m2 == 1986361461) {
                                c0497k.m883N(i51 + 8);
                                int i100 = c0497k.f1632b;
                                d dVar2 = null;
                                while (i100 - i51 < iM894m) {
                                    c0497k.m883N(i100);
                                    int iM894m3 = c0497k.m894m();
                                    C8203q.m10741a("childAtomSize must be positive", iM894m3 > 0);
                                    if (c0497k.m894m() == 1702454643) {
                                        c0497k.m883N(i100 + 8);
                                        int i101 = c0497k.f1632b;
                                        while (true) {
                                            if (i101 - i100 >= iM894m3) {
                                                dVar = null;
                                                break;
                                            }
                                            c0497k.m883N(i101);
                                            int iM894m4 = c0497k.m894m();
                                            C8203q.m10741a("childAtomSize must be positive", iM894m4 > 0);
                                            if (c0497k.m894m() == 1937011305) {
                                                c0497k.m884O(4);
                                                int iM870A11 = c0497k.m870A();
                                                dVar = new d(new f((iM870A11 & 1) == 1, (iM870A11 & 2) == 2, (iM870A11 & 8) == i40));
                                                break;
                                            }
                                            i101 += iM894m4;
                                            i40 = 8;
                                        }
                                        dVar2 = dVar;
                                    }
                                    i100 += iM894m3;
                                    i40 = 8;
                                }
                                j jVar = dVar2 == null ? null : new j(dVar2);
                                if (jVar != null) {
                                    f fVar = jVar.f77643a.f77627a;
                                    if (kVar5 == null || kVar5.f2599a.size() < 2) {
                                        i29 = i45;
                                        i45 = i29 == -1 ? fVar.f77630c ? i38 : 4 : i29;
                                    } else {
                                        C8203q.m10741a("both eye views must be marked as available", fVar.f77628a && fVar.f77629b);
                                        C8203q.m10741a("for MV-HEVC, eye_views_reversed must be set to false", !fVar.f77630c);
                                        i29 = i45;
                                    }
                                } else {
                                    i29 = i45;
                                }
                                z12 = z12;
                                kVar = kVar5;
                                b10 = b11;
                                i17 = i17;
                                i18 = i18;
                                fM874E = fM874E;
                                i22 = 1;
                                i23 = 8;
                            } else {
                                i45 = i45;
                                if (iM894m2 == 1685480259 || iM894m2 == 1685485123 || iM894m2 == 1685485379) {
                                    b10 = b11;
                                    i21 = i78;
                                    i22 = 1;
                                    i23 = 8;
                                    kVar = kVar5;
                                    c0773aM1405a = C0773a.m1405a(c0497k);
                                } else {
                                    if (iM894m2 == 1987076931) {
                                        C8203q.m10741a(null, str4 == null);
                                        String str13 = iIntValue == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                                        c0497k.m883N(i51 + 12);
                                        byte bM870A = (byte) c0497k.m870A();
                                        byte bM870A2 = (byte) c0497k.m870A();
                                        int iM870A12 = c0497k.m870A();
                                        int i102 = iM870A12 >> 4;
                                        byte b12 = (byte) ((iM870A12 >> 1) & 7);
                                        if (str13.equals(MimeTypes.VIDEO_VP9)) {
                                            byte[] bArr3 = C0534l.f1769a;
                                            byte[] bArr4 = new byte[12];
                                            bArr4[0] = 1;
                                            bArr4[1] = 1;
                                            bArr4[2] = bM870A;
                                            bArr4[b11] = 2;
                                            bArr4[4] = 1;
                                            bArr4[i38] = bM870A2;
                                            bArr4[6] = b11;
                                            bArr4[i37] = 1;
                                            bArr4[8] = (byte) i102;
                                            bArr4[9] = 4;
                                            bArr4[10] = 1;
                                            bArr4[i36] = b12;
                                            listM9119E2 = AbstractC6765E.m9119E(bArr4);
                                        } else {
                                            listM9119E2 = listM9119E;
                                        }
                                        boolean z14 = (iM870A12 & 1) != 0;
                                        int iM870A13 = c0497k.m870A();
                                        int iM870A14 = c0497k.m870A();
                                        iM32142f2 = C25733l.m32142f(iM870A13);
                                        int i103 = z14 ? 1 : 2;
                                        iM32143g2 = C25733l.m32143g(iM870A14);
                                        str4 = str13;
                                        i45 = i45;
                                        i17 = i103;
                                        listM9119E = listM9119E2;
                                        iM855g2 = i102;
                                        kVar = kVar5;
                                        b10 = b11;
                                        byteBuffer = byteBuffer;
                                        fM874E = fM874E;
                                        i22 = 1;
                                        i23 = 8;
                                        z12 = z12;
                                        i18 = iM855g2;
                                    } else if (iM894m2 == 1635135811) {
                                        int i104 = iM894m - 8;
                                        byte[] bArr5 = new byte[i104];
                                        c0497k.m892k(bArr5, 0, i104);
                                        C6809l0 c6809l0M9119E2 = AbstractC6765E.m9119E(bArr5);
                                        c0497k.m883N(i51 + 8);
                                        byte[] bArr6 = c0497k.f1631a;
                                        C0495I c0495i = new C0495I(bArr6, bArr6.length);
                                        c0495i.m861m(c0497k.f1632b * 8);
                                        c0495i.m864p(1);
                                        int iM855g3 = c0495i.m855g(b11);
                                        c0495i.m863o(6);
                                        boolean zM854f = c0495i.m854f();
                                        boolean zM854f2 = c0495i.m854f();
                                        int i105 = -1;
                                        if (iM855g3 == 2 && zM854f) {
                                            i24 = zM854f2 ? 12 : 10;
                                            i25 = zM854f2 ? 12 : 10;
                                        } else if (iM855g3 <= 2) {
                                            int i106 = zM854f ? 10 : 8;
                                            i25 = zM854f ? 10 : 8;
                                            i24 = i106;
                                        } else {
                                            i24 = -1;
                                            i25 = -1;
                                        }
                                        c0495i.m863o(13);
                                        c0495i.m862n();
                                        int iM855g4 = c0495i.m855g(4);
                                        if (iM855g4 != 1) {
                                            C0550x.m1061f("Unsupported obu_type: " + iM855g4);
                                            c25733l2 = new C25733l(-1, -1, -1, i24, i25, null);
                                        } else if (c0495i.m854f()) {
                                            C0550x.m1061f("Unsupported obu_extension_flag");
                                            c25733l2 = new C25733l(-1, -1, -1, i24, i25, null);
                                        } else {
                                            boolean zM854f3 = c0495i.m854f();
                                            c0495i.m862n();
                                            if (!zM854f3 || c0495i.m855g(8) <= 127) {
                                                int iM855g5 = c0495i.m855g(3);
                                                c0495i.m862n();
                                                if (c0495i.m854f()) {
                                                    C0550x.m1061f("Unsupported reduced_still_picture_header");
                                                    c25733l2 = new C25733l(-1, -1, -1, i24, i25, null);
                                                } else if (c0495i.m854f()) {
                                                    C0550x.m1061f("Unsupported timing_info_present_flag");
                                                    c25733l2 = new C25733l(-1, -1, -1, i24, i25, null);
                                                } else {
                                                    if (c0495i.m854f()) {
                                                        C0550x.m1061f("Unsupported initial_display_delay_present_flag");
                                                        c25733l2 = new C25733l(-1, -1, -1, i24, i25, null);
                                                    } else {
                                                        int i107 = i38;
                                                        int iM855g6 = c0495i.m855g(i107);
                                                        int i108 = 0;
                                                        while (i108 <= iM855g6) {
                                                            c0495i.m863o(12);
                                                            if (c0495i.m855g(i107) > i37) {
                                                                c0495i.m862n();
                                                            }
                                                            i108++;
                                                            i107 = 5;
                                                            i37 = 7;
                                                        }
                                                        int iM855g7 = c0495i.m855g(4);
                                                        int iM855g8 = c0495i.m855g(4);
                                                        c0495i.m863o(iM855g7 + 1);
                                                        c0495i.m863o(iM855g8 + 1);
                                                        if (c0495i.m854f()) {
                                                            i26 = 7;
                                                            c0495i.m863o(7);
                                                        } else {
                                                            i26 = 7;
                                                        }
                                                        c0495i.m863o(i26);
                                                        boolean zM854f4 = c0495i.m854f();
                                                        if (zM854f4) {
                                                            c0495i.m863o(2);
                                                        }
                                                        if (c0495i.m854f()) {
                                                            iM855g = 2;
                                                            i27 = 1;
                                                        } else {
                                                            i27 = 1;
                                                            iM855g = c0495i.m855g(1);
                                                        }
                                                        if (iM855g > 0 && !c0495i.m854f()) {
                                                            c0495i.m863o(i27);
                                                        }
                                                        if (zM854f4) {
                                                            i28 = 3;
                                                            c0495i.m863o(3);
                                                        } else {
                                                            i28 = 3;
                                                        }
                                                        c0495i.m863o(i28);
                                                        boolean zM854f5 = c0495i.m854f();
                                                        if (iM855g5 == 2 && zM854f5) {
                                                            c0495i.m862n();
                                                        }
                                                        boolean z15 = iM855g5 != 1 && c0495i.m854f();
                                                        if (c0495i.m854f()) {
                                                            int iM855g9 = c0495i.m855g(8);
                                                            int iM855g10 = c0495i.m855g(8);
                                                            int iM855g11 = (!z15 && iM855g9 == 1 && iM855g10 == 13 && c0495i.m855g(8) == 0) ? 1 : c0495i.m855g(1);
                                                            iM32142f = C25733l.m32142f(iM855g9);
                                                            i105 = iM855g11 == 1 ? 1 : 2;
                                                            iM32143g = C25733l.m32143g(iM855g10);
                                                        } else {
                                                            iM32142f = -1;
                                                            iM32143g = -1;
                                                        }
                                                        c25733l = new C25733l(iM32142f, i105, iM32143g, i24, i25, null);
                                                    }
                                                    int i109 = c25733l.f88711e;
                                                    int i110 = c25733l.f88712f;
                                                    int i111 = c25733l.f88707a;
                                                    int i112 = c25733l.f88708b;
                                                    iM32143g2 = c25733l.f88709c;
                                                    i45 = i45;
                                                    str4 = MimeTypes.VIDEO_AV1;
                                                    listM9119E = c6809l0M9119E2;
                                                    iM855g2 = i109;
                                                    iM32142f2 = i111;
                                                    i17 = i112;
                                                    kVar = kVar5;
                                                    byteBuffer = byteBuffer;
                                                    fM874E = fM874E;
                                                    i22 = 1;
                                                    b10 = 3;
                                                    i23 = 8;
                                                    i37 = 7;
                                                    i38 = 5;
                                                    z12 = z12;
                                                    i18 = i110;
                                                }
                                            } else {
                                                C0550x.m1061f("Excessive obu_size");
                                                c25733l2 = new C25733l(-1, -1, -1, i24, i25, null);
                                            }
                                        }
                                        c25733l = c25733l2;
                                        int i1010 = c25733l.f88711e;
                                        int i113 = c25733l.f88712f;
                                        int i114 = c25733l.f88707a;
                                        int i115 = c25733l.f88708b;
                                        iM32143g2 = c25733l.f88709c;
                                        i45 = i45;
                                        str4 = MimeTypes.VIDEO_AV1;
                                        listM9119E = c6809l0M9119E2;
                                        iM855g2 = i1010;
                                        iM32142f2 = i114;
                                        i17 = i115;
                                        kVar = kVar5;
                                        byteBuffer = byteBuffer;
                                        fM874E = fM874E;
                                        i22 = 1;
                                        b10 = 3;
                                        i23 = 8;
                                        i37 = 7;
                                        i38 = 5;
                                        z12 = z12;
                                        i18 = i113;
                                    } else {
                                        if (iM894m2 == 1668050025) {
                                            byteBufferOrder = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                            byteBufferOrder.position(21);
                                            byteBufferOrder.putShort(c0497k.m905x());
                                            byteBufferOrder.putShort(c0497k.m905x());
                                            kVar = kVar5;
                                        } else if (iM894m2 == 1835295606) {
                                            byteBufferOrder = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                            short sM905x = c0497k.m905x();
                                            short sM905x2 = c0497k.m905x();
                                            short sM905x3 = c0497k.m905x();
                                            short sM905x4 = c0497k.m905x();
                                            short sM905x5 = c0497k.m905x();
                                            short sM905x6 = c0497k.m905x();
                                            short sM905x7 = c0497k.m905x();
                                            short sM905x8 = c0497k.m905x();
                                            long jM872C = c0497k.m872C();
                                            long jM872C2 = c0497k.m872C();
                                            byteBufferOrder.position(1);
                                            byteBufferOrder.putShort(sM905x5);
                                            byteBufferOrder.putShort(sM905x6);
                                            byteBufferOrder.putShort(sM905x);
                                            byteBufferOrder.putShort(sM905x2);
                                            byteBufferOrder.putShort(sM905x3);
                                            byteBufferOrder.putShort(sM905x4);
                                            byteBufferOrder.putShort(sM905x7);
                                            byteBufferOrder.putShort(sM905x8);
                                            byteBufferOrder.putShort((short) (jM872C / 10000));
                                            byteBufferOrder.putShort((short) (jM872C2 / 10000));
                                            kVar = kVar5;
                                        } else {
                                            if (iM894m2 == 1681012275) {
                                                C8203q.m10741a(null, str4 == null);
                                                kVar = kVar5;
                                                str4 = str8;
                                            } else {
                                                if (iM894m2 == 1702061171) {
                                                    C8203q.m10741a(null, str4 == null);
                                                    c cVarM29559c = m29559c(i51, c0497k);
                                                    byte[] bArr7 = cVarM29559c.f77624b;
                                                    i45 = i45;
                                                    kVar = kVar5;
                                                    cVar = cVarM29559c;
                                                    listM9119E = bArr7 != null ? AbstractC6765E.m9119E(bArr7) : listM9119E;
                                                    str4 = cVarM29559c.f77623a;
                                                    i22 = 1;
                                                    b10 = 3;
                                                    i23 = 8;
                                                } else if (iM894m2 == 1651798644) {
                                                    c0497k.m883N(i51 + 8);
                                                    c0497k.m884O(4);
                                                    kVar = kVar5;
                                                    z12 = z12;
                                                    aVar = new a(c0497k.m872C(), c0497k.m872C());
                                                    i23 = 8;
                                                    fM874E = fM874E;
                                                    i22 = 1;
                                                    b10 = 3;
                                                } else if (iM894m2 == 1885434736) {
                                                    c0497k.m883N(i51 + 8);
                                                    kVar = kVar5;
                                                    fM874E = c0497k.m874E() / c0497k.m874E();
                                                    i23 = 8;
                                                    i22 = 1;
                                                    b10 = 3;
                                                    z12 = true;
                                                } else {
                                                    if (iM894m2 == 1937126244) {
                                                        int i116 = i51 + 8;
                                                        while (true) {
                                                            if (i116 - i51 >= iM894m) {
                                                                bArrCopyOfRange = null;
                                                                break;
                                                            }
                                                            c0497k.m883N(i116);
                                                            int iM894m5 = c0497k.m894m();
                                                            if (c0497k.m894m() == 1886547818) {
                                                                bArrCopyOfRange = Arrays.copyOfRange(c0497k.f1631a, i116, iM894m5 + i116);
                                                                break;
                                                            }
                                                            i116 += iM894m5;
                                                        }
                                                        kVar = kVar5;
                                                    } else if (iM894m2 == 1936995172) {
                                                        int iM870A15 = c0497k.m870A();
                                                        b10 = 3;
                                                        c0497k.m884O(3);
                                                        if (iM870A15 == 0) {
                                                            int iM870A16 = c0497k.m870A();
                                                            if (iM870A16 == 0) {
                                                                i45 = 0;
                                                            } else if (iM870A16 == 1) {
                                                                i45 = 1;
                                                            } else if (iM870A16 == 2) {
                                                                i45 = 2;
                                                            } else if (iM870A16 == 3) {
                                                                i45 = 3;
                                                            }
                                                        }
                                                        i45 = i45;
                                                        kVar = kVar5;
                                                        z12 = z12;
                                                        i22 = 1;
                                                    } else {
                                                        b10 = 3;
                                                        if (iM894m2 == 1634760259) {
                                                            int i117 = iM894m - 12;
                                                            byte[] bArr8 = new byte[i117];
                                                            c0497k.m883N(i51 + 12);
                                                            c0497k.m892k(bArr8, 0, i117);
                                                            byte[] bArr9 = C0534l.f1769a;
                                                            C1255m.m2197k(i117, "Invalid APV CSD length: %s", i117 >= 17);
                                                            byte b13 = bArr8[0];
                                                            C1255m.m2197k(b13, "Invalid APV CSD version: %s", b13 == 1);
                                                            i38 = 5;
                                                            int i118 = bArr8[5] & 255;
                                                            int i119 = bArr8[6] & 255;
                                                            i37 = 7;
                                                            int i120 = bArr8[7] & 255;
                                                            int i121 = C0519d0.f1713a;
                                                            Locale locale2 = Locale.US;
                                                            StringBuilder sbM31d = C0004e.m31d("apv1.apvf", i118, ".apvl", i119, ".apvb");
                                                            sbM31d.append(i120);
                                                            string = sbM31d.toString();
                                                            C6809l0 c6809l0M9119E3 = AbstractC6765E.m9119E(bArr8);
                                                            C0497K c0497k2 = new C0497K(bArr8);
                                                            C0495I c0495i2 = new C0495I(bArr8, i117);
                                                            i23 = 8;
                                                            c0495i2.m861m(c0497k2.f1632b * 8);
                                                            int i122 = 1;
                                                            c0495i2.m864p(1);
                                                            int iM855g12 = c0495i2.m855g(8);
                                                            int i123 = 0;
                                                            i18 = -1;
                                                            iM32142f2 = -1;
                                                            int i124 = -1;
                                                            iM32143g2 = -1;
                                                            iM855g2 = -1;
                                                            while (i123 < iM855g12) {
                                                                c0495i2.m864p(i122);
                                                                int iM855g13 = c0495i2.m855g(8);
                                                                int i125 = i18;
                                                                int i126 = 0;
                                                                while (i126 < iM855g13) {
                                                                    c0495i2.m863o(6);
                                                                    boolean zM854f6 = c0495i2.m854f();
                                                                    c0495i2.m862n();
                                                                    c0495i2.m864p(i36);
                                                                    c0495i2.m863o(4);
                                                                    iM855g2 = c0495i2.m855g(4) + 8;
                                                                    c0495i2.m864p(1);
                                                                    if (zM854f6) {
                                                                        int iM855g14 = c0495i2.m855g(8);
                                                                        int iM855g15 = c0495i2.m855g(8);
                                                                        c0495i2.m864p(1);
                                                                        boolean zM854f7 = c0495i2.m854f();
                                                                        int iM32142f3 = C25733l.m32142f(iM855g14);
                                                                        int i127 = zM854f7 ? 1 : 2;
                                                                        iM32142f2 = iM32142f3;
                                                                        iM32143g2 = C25733l.m32143g(iM855g15);
                                                                        i124 = i127;
                                                                    }
                                                                    i126++;
                                                                    i125 = iM855g2;
                                                                    i36 = 11;
                                                                }
                                                                i123++;
                                                                i122 = 1;
                                                                i18 = i125;
                                                                i36 = 11;
                                                            }
                                                            i22 = i122;
                                                            str5 = "video/apv";
                                                            i45 = i45;
                                                            kVar = kVar5;
                                                            listM9119E = c6809l0M9119E3;
                                                            i17 = i124;
                                                            fM874E = fM874E;
                                                        } else {
                                                            i22 = 1;
                                                            i23 = 8;
                                                            i37 = 7;
                                                            i38 = 5;
                                                            if (iM894m2 == 1668246642) {
                                                                i21 = i78;
                                                                if (i77 == -1 && i21 == -1) {
                                                                    int iM894m6 = c0497k.m894m();
                                                                    if (iM894m6 == 1852009592 || iM894m6 == 1852009571) {
                                                                        int iM877H7 = c0497k.m877H();
                                                                        int iM877H8 = c0497k.m877H();
                                                                        c0497k.m884O(2);
                                                                        boolean z16 = iM894m == 19 && (c0497k.m870A() & 128) != 0;
                                                                        iM32142f2 = C25733l.m32142f(iM877H7);
                                                                        i17 = z16 ? 1 : 2;
                                                                        i45 = i45;
                                                                        kVar = kVar5;
                                                                        i18 = i18;
                                                                        fM874E = fM874E;
                                                                        iM855g2 = i79;
                                                                        iM32143g2 = C25733l.m32143g(iM877H8);
                                                                    } else {
                                                                        C0550x.m1062g("Unsupported color type: " + AbstractC0776d.m1407a(iM894m6));
                                                                    }
                                                                }
                                                            } else {
                                                                i21 = i78;
                                                            }
                                                            kVar = kVar5;
                                                        }
                                                    }
                                                    i23 = 8;
                                                }
                                                i37 = 7;
                                                i38 = 5;
                                            }
                                            i22 = 1;
                                            b10 = 3;
                                            i23 = 8;
                                            i37 = 7;
                                            i38 = 5;
                                        }
                                        i17 = i17;
                                        i18 = i18;
                                        fM874E = fM874E;
                                        i22 = 1;
                                        b10 = 3;
                                        i23 = 8;
                                        i37 = 7;
                                        i38 = 5;
                                        iM32142f2 = i77;
                                        iM855g2 = i79;
                                        iM32143g2 = i78;
                                        byteBuffer = byteBufferOrder;
                                    }
                                    i16 = i22;
                                    b11 = b10;
                                    i40 = i23;
                                    str7 = str4;
                                    c25737pM32146a = c25737p2;
                                    listM9128g = listM9119E;
                                    iM877H = i20;
                                    c0773a = c0773aM1405a;
                                    i36 = 11;
                                    i41 = 4;
                                    kVar2 = kVar;
                                    i50 = i17;
                                    i44 = i18;
                                    iM877H2 = i19;
                                    i35 = i12;
                                    i43 = i52 + iM894m;
                                    str6 = str8;
                                }
                                iM855g2 = i79;
                                iM32143g2 = i21;
                            }
                            iM32142f2 = i77;
                            iM855g2 = i79;
                            byteBuffer = byteBuffer;
                            iM32143g2 = i78;
                            i16 = i22;
                            b11 = b10;
                            i40 = i23;
                            str7 = str4;
                            c25737pM32146a = c25737p2;
                            listM9128g = listM9119E;
                            iM877H = i20;
                            c0773a = c0773aM1405a;
                            i36 = 11;
                            i41 = 4;
                            kVar2 = kVar;
                            i50 = i17;
                            i44 = i18;
                            iM877H2 = i19;
                            i35 = i12;
                            i43 = i52 + iM894m;
                            str6 = str8;
                        }
                        iM32142f2 = i77;
                        byteBuffer = byteBuffer;
                        i16 = i22;
                        b11 = b10;
                        i40 = i23;
                        str7 = str4;
                        c25737pM32146a = c25737p2;
                        listM9128g = listM9119E;
                        iM877H = i20;
                        c0773a = c0773aM1405a;
                        i36 = 11;
                        i41 = 4;
                        kVar2 = kVar;
                        i50 = i17;
                        i44 = i18;
                        iM877H2 = i19;
                        i35 = i12;
                        i43 = i52 + iM894m;
                        str6 = str8;
                    }
                    str4 = str5;
                }
                z12 = z12;
                i16 = i22;
                b11 = b10;
                i40 = i23;
                str7 = str4;
                c25737pM32146a = c25737p2;
                listM9128g = listM9119E;
                iM877H = i20;
                c0773a = c0773aM1405a;
                i36 = 11;
                i41 = 4;
                kVar2 = kVar;
                i50 = i17;
                i44 = i18;
                iM877H2 = i19;
                i35 = i12;
                i43 = i52 + iM894m;
                str6 = str8;
            }
            i16 = i22;
            b11 = b10;
            i40 = i23;
            str7 = str4;
            c25737pM32146a = c25737p2;
            listM9128g = listM9119E;
            iM877H = i20;
            c0773a = c0773aM1405a;
            i36 = 11;
            i41 = 4;
            kVar2 = kVar;
            i50 = i17;
            i44 = i18;
            iM877H2 = i19;
            i35 = i12;
            i43 = i52 + iM894m;
            str6 = str8;
        }
        List<byte[]> list2 = listM9128g;
        int i128 = iM877H2;
        float f11 = fM874E;
        int i129 = iM877H;
        ByteBuffer byteBuffer2 = byteBuffer;
        C0773a c0773a3 = c0773a;
        int i130 = i45;
        int i131 = iM32142f2;
        int i132 = i50;
        int i133 = iM32143g2;
        int i134 = iM855g2;
        int i135 = i44;
        String str14 = str7;
        C25737p c25737p3 = c25737pM32146a;
        if (c0773a3 != null) {
            str3 = MimeTypes.VIDEO_DOLBY_VISION;
            str2 = c0773a3.f2540a;
        } else {
            str2 = string;
            str3 = str14;
        }
        if (str3 == null) {
            return;
        }
        C25739r.a aVar3 = new C25739r.a();
        aVar3.f88880a = Integer.toString(i13);
        aVar3.f88893n = C25700A.m32069n(str3);
        aVar3.f88889j = str2;
        aVar3.f88900u = i129;
        aVar3.f88901v = i128;
        aVar3.f88902w = i48;
        aVar3.f88903x = i49;
        aVar3.f88859A = f11;
        aVar3.f88905z = i14;
        aVar3.f88860B = bArrCopyOfRange;
        aVar3.f88861C = i130;
        aVar3.f88896q = list2;
        aVar3.f88895p = i46;
        aVar3.f88863E = i47;
        aVar3.f88897r = c25737p3;
        aVar3.f88883d = str;
        aVar3.f88862D = new C25733l(i131, i132, i133, i134, i135, byteBuffer2 != null ? byteBuffer2.array() : null);
        a aVar4 = aVar;
        if (aVar4 != null) {
            aVar3.f88887h = C7992b.m10453m1(aVar4.f77612a);
            aVar3.f88888i = C7992b.m10453m1(aVar4.f77613b);
        } else {
            c cVar2 = cVar;
            if (cVar2 != null) {
                aVar3.f88887h = C7992b.m10453m1(cVar2.f77625c);
                aVar3.f88888i = C7992b.m10453m1(cVar2.f77626d);
            }
        }
        gVar.f77632b = new C25739r(aVar3);
    }
}

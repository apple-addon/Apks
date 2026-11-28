package p394t4;

import C3.C0993k;
import C3.C0994l;
import C3.C1005x;
import C3.I;
import C3.K;
import C3.d0;
import F3.m;
import I3.C1283d;
import J3.C1334e;
import J3.F;
import Uf.E;
import Uf.l0;
import Z3.C2793a;
import Z3.C2794b;
import Z3.C2795c;
import Z3.C2796d;
import Z3.q;
import android.util.Pair;
import com.apple.android.music.playback.player.AudioVariantThreshold;
import com.apple.android.music.playback.player.metadata.MetadataItem;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C;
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
import p509z3.A;
import p509z3.B;
import p509z3.C7048k;
import p509z3.C7049l;
import p509z3.C7053p;
import p509z3.r;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f75874a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f75875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f75876b;

        public a(long j10, long j11) {
            this.f75875a = j10;
            this.f75876b = j11;
        }
    }

    /* JADX INFO: renamed from: t4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0827b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f75877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f75878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f75879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f75880d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f75881e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final K f75882f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final K f75883g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f75884h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f75885i;

        public C0827b(K k10, K k11, boolean z10) throws B {
            this.f75883g = k10;
            this.f75882f = k11;
            this.f75881e = z10;
            k11.N(12);
            this.f75877a = k11.E();
            k10.N(12);
            this.f75885i = k10.E();
            q.a("first_chunk must be 1", k10.m() == 1);
            this.f75878b = -1;
        }

        public final boolean a() {
            int i10 = this.f75878b + 1;
            this.f75878b = i10;
            if (i10 == this.f75877a) {
                return false;
            }
            boolean z10 = this.f75881e;
            K k10 = this.f75882f;
            this.f75880d = z10 ? k10.G() : k10.C();
            if (this.f75878b == this.f75884h) {
                K k11 = this.f75883g;
                this.f75879c = k11.E();
                k11.O(4);
                int i11 = this.f75885i - 1;
                this.f75885i = i11;
                this.f75884h = i11 > 0 ? k11.E() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f75886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f75887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f75888c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f75889d;

        public c(String str, byte[] bArr, long j10, long j11) {
            this.f75886a = str;
            this.f75887b = bArr;
            this.f75888c = j10;
            this.f75889d = j11;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f75890a;

        public d(f fVar) {
            this.f75890a = fVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        int a();

        int getSampleCount();

        int readNextSampleSize();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f75891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f75892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f75893c;

        public f(boolean z10, boolean z11, boolean z12) {
            this.f75891a = z10;
            this.f75892b = z11;
            this.f75893c = z12;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m[] f75894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public r f75895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f75896c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f75897d = 0;

        public g(int i10) {
            this.f75894a = new m[i10];
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f75898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f75899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final K f75900c;

        public h(D3.d.b bVar, r rVar) {
            K k10 = bVar.f2551b;
            this.f75900c = k10;
            k10.N(12);
            int iE = k10.E();
            if (MimeTypes.AUDIO_RAW.equals(rVar.f86915o)) {
                int iS = d0.s(rVar.f86887I) * rVar.f86885G;
                if (iE % iS != 0) {
                    C1005x.g("Audio sample size mismatch. stsd sample size: " + iS + ", stsz sample size: " + iE);
                    iE = iS;
                }
            }
            this.f75898a = iE == 0 ? -1 : iE;
            this.f75899b = k10.E();
        }

        @Override // t4.b.e
        public final int a() {
            return this.f75898a;
        }

        @Override // t4.b.e
        public final int getSampleCount() {
            return this.f75899b;
        }

        @Override // t4.b.e
        public final int readNextSampleSize() {
            int i10 = this.f75898a;
            return i10 == -1 ? this.f75900c.E() : i10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f75901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f75902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f75903c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f75904d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f75905e;

        public i(D3.d.b bVar) {
            K k10 = bVar.f2551b;
            this.f75901a = k10;
            k10.N(12);
            this.f75903c = k10.E() & 255;
            this.f75902b = k10.E();
        }

        @Override // t4.b.e
        public final int a() {
            return -1;
        }

        @Override // t4.b.e
        public final int getSampleCount() {
            return this.f75902b;
        }

        @Override // t4.b.e
        public final int readNextSampleSize() {
            K k10 = this.f75901a;
            int i10 = this.f75903c;
            if (i10 == 8) {
                return k10.A();
            }
            if (i10 == 16) {
                return k10.H();
            }
            int i11 = this.f75904d;
            this.f75904d = i11 + 1;
            if (i11 % 2 != 0) {
                return this.f75905e & 15;
            }
            int iA = k10.A();
            this.f75905e = iA;
            return (iA & 240) >> 4;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f75906a;

        public j(d dVar) {
            this.f75906a = dVar;
        }
    }

    static {
        int i10 = d0.f1720a;
        f75874a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(K k10) {
        int i10 = k10.f1639b;
        k10.O(4);
        if (k10.m() != 1751411826) {
            i10 += 4;
        }
        k10.N(i10);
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
    public static void b(K k10, int i10, int i11, int i12, int i13, String str, boolean z10, C7053p c7053p, g gVar, int i14) throws B {
        int i15;
        int i16;
        int iH;
        int iM;
        int iRound;
        int i17;
        int i18;
        C7053p c7053pA;
        String str2;
        int iA;
        String strA;
        List<byte[]> listF;
        c cVar;
        int iM2;
        boolean z11;
        int iM3;
        String str3;
        List<byte[]> listE;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z12;
        int i25;
        int iM4;
        boolean z13;
        c cVar2;
        String str4;
        c cVarC;
        byte[] bArr;
        int i26;
        K k11;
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
        boolean zF;
        int iG;
        int iG2;
        int i38;
        boolean z14;
        int i39;
        int i40;
        boolean zF2;
        int i41;
        int iG3;
        int i42;
        boolean z15;
        String str5;
        int iA2;
        byte[] bArr2;
        int iA3;
        String str6;
        byte[] bArr3;
        l0 l0VarF;
        K k12 = k10;
        int i43 = i10;
        int i44 = i12;
        k12.N(i11 + 16);
        if (z10) {
            int iH2 = k12.H();
            k12.O(6);
            i15 = iH2;
        } else {
            k12.O(8);
            i15 = 0;
        }
        int i45 = 268435456;
        int i46 = 32;
        if (i15 == 0 || i15 == 1) {
            i16 = 2;
            iH = k12.H();
            k12.O(6);
            int iB = k12.B();
            k12.N(k12.f1639b - 4);
            iM = k12.m();
            if (i15 == 1) {
                k12.O(16);
            }
            iRound = iB;
            i17 = -1;
        } else {
            if (i15 != 2) {
                return;
            }
            k12.O(16);
            i16 = 2;
            iRound = (int) Math.round(Double.longBitsToDouble(k12.u()));
            iH = k12.E();
            k12.O(4);
            int iE = k12.E();
            int iE2 = k12.E();
            boolean z16 = (iE2 & 1) != 0;
            boolean z17 = (iE2 & 2) != 0;
            if (z16) {
                if (z17 || iE != 32) {
                    i17 = -1;
                } else {
                    i17 = 4;
                }
            } else if (iE == 8) {
                i17 = 3;
            } else if (iE == 16) {
                i17 = z17 ? 268435456 : 2;
            } else if (iE == 24) {
                i17 = z17 ? 1342177280 : 21;
            } else if (iE == 32) {
                i17 = z17 ? 1610612736 : 22;
            } else {
                i17 = -1;
            }
            k12.O(8);
            iM = 0;
        }
        int i47 = 8;
        if (i43 == 1767992678) {
            i18 = 1;
            iRound = -1;
            iH = -1;
        } else {
            if (i43 == 1935764850) {
                iRound = 8000;
            } else if (i43 == 1935767394) {
                iRound = 16000;
            } else {
                i18 = 1;
            }
            iH = 1;
            i18 = 1;
        }
        int i48 = k12.f1639b;
        if (i43 == 1701733217) {
            Pair<Integer, m> pairH = h(k12, i11, i44);
            if (pairH != null) {
                int iIntValue = ((Integer) pairH.first).intValue();
                c7053pA = c7053p == null ? null : c7053p.a(((m) pairH.second).f76032b);
                if (c7053pA != null) {
                    int i49 = 0;
                    while (i49 < c7053pA.f86823d) {
                        C7053p.b bVar = c7053pA.f86820a[i49];
                        int i50 = iIntValue;
                        boolean zEquals = C7048k.f86768e.equals(bVar.f86825b);
                        m mVar = (m) pairH.second;
                        boolean z18 = mVar.f76031a;
                        byte[] bArr4 = bVar.f86828e;
                        int i51 = bArr4 != null ? i18 : 0;
                        boolean zEquals2 = Arrays.equals(mVar.f76033c.f27996b, new byte[16]);
                        if (zEquals && z18 && i51 != 0 && zEquals2) {
                            System.arraycopy(p394t4.i.b(bArr4), 0, ((m) pairH.second).f76033c.f27996b, 0, 16);
                        }
                        i49++;
                        iIntValue = i50;
                    }
                }
                gVar.f75894a[i14] = (m) pairH.second;
                i43 = iIntValue;
            } else {
                c7053pA = c7053p;
            }
            k12.N(i48);
        } else {
            c7053pA = c7053p;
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
                iA = i45;
                strA = null;
                listF = null;
                cVar = null;
                a aVar = null;
                while (i48 - i11 < i44) {
                    k12.N(i48);
                    iM2 = k12.m();
                    if (iM2 > 0) {
                        z11 = i18;
                    } else {
                        z11 = 0;
                    }
                    iA = iA;
                    q.a("childAtomSize must be positive", z11);
                    iM3 = k12.m();
                    strA = strA;
                    if (iM3 == 1835557187) {
                        k12.N(i48 + 8);
                        int i52 = i18;
                        k12.O(i52);
                        iA3 = k12.A();
                        k12.O(i52);
                        if (Objects.equals(str2, str7)) {
                            str6 = String.format("mhm1.%02X", Integer.valueOf(iA3));
                        } else {
                            str6 = String.format("mha1.%02X", Integer.valueOf(iA3));
                        }
                        strA = str6;
                        int iH3 = k12.H();
                        bArr3 = new byte[iH3];
                        str3 = str2;
                        k12.k(bArr3, 0, iH3);
                        if (listF == null) {
                            l0VarF = E.E(bArr3);
                        } else {
                            l0VarF = E.F(bArr3, listF.get(0));
                        }
                        str7 = str7;
                        listE = l0VarF;
                        iM2 = iM2;
                    } else {
                        str3 = str2;
                        if (iM3 == 1835557200) {
                            k12.N(i48 + 8);
                            iA2 = k12.A();
                            if (iA2 > 0) {
                                bArr2 = new byte[iA2];
                                k12.k(bArr2, 0, iA2);
                                if (listF == null) {
                                    listF = E.E(bArr2);
                                } else {
                                    listF = E.F(listF.get(0), bArr2);
                                }
                            }
                            listE = listF;
                        } else {
                            if (iM3 != 1702061171 || (z10 && iM3 == 2002876005)) {
                                str7 = str7;
                                listE = listF;
                                i19 = iM2;
                                i20 = i48;
                                i21 = i43;
                                i22 = iRound;
                                i23 = iH;
                                if (iM3 == 1702061171) {
                                    iM2 = i19;
                                    i25 = i20;
                                    i48 = i25;
                                } else {
                                    i24 = k12.f1639b;
                                    i48 = i20;
                                    if (i24 >= i48) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    q.a(null, z12);
                                    while (true) {
                                        iM2 = i19;
                                        if (i24 - i48 < iM2) {
                                            k12.N(i24);
                                            iM4 = k12.m();
                                            if (iM4 > 0) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            q.a("childAtomSize must be positive", z13);
                                            if (k12.m() == 1702061171) {
                                                i25 = i24;
                                            } else {
                                                i24 += iM4;
                                                i19 = iM2;
                                            }
                                        } else {
                                            i25 = -1;
                                        }
                                    }
                                }
                                if (i25 != -1) {
                                    cVarC = c(i25, k12);
                                    str4 = cVarC.f75886a;
                                    bArr = cVarC.f75887b;
                                    if (bArr == null) {
                                        iH = i23;
                                        iRound = i22;
                                    } else if (MimeTypes.AUDIO_VORBIS.equals(str4)) {
                                        k11 = new K(bArr);
                                        k11.O(1);
                                        i27 = 0;
                                        while (true) {
                                            if (k11.a() > 0) {
                                                i28 = 255;
                                                if (k11.j() == 255) {
                                                    i27 += 255;
                                                    k11.O(1);
                                                }
                                            } else {
                                                i28 = 255;
                                            }
                                        }
                                        int iA4 = k11.A() + i27;
                                        i29 = 0;
                                        while (true) {
                                            if (k11.a() > 0) {
                                                cVar3 = cVarC;
                                                if (k11.j() == i28) {
                                                    i29 += i28;
                                                    k11.O(1);
                                                    cVarC = cVar3;
                                                }
                                            } else {
                                                cVar3 = cVarC;
                                            }
                                        }
                                        int iA5 = k11.A() + i29;
                                        byte[] bArr5 = new byte[iA4];
                                        int i53 = k11.f1639b;
                                        System.arraycopy(bArr, i53, bArr5, 0, iA4);
                                        int i54 = i53 + iA4 + iA5;
                                        int length = bArr.length - i54;
                                        byte[] bArr6 = new byte[length];
                                        System.arraycopy(bArr, i54, bArr6, 0, length);
                                        listE = E.F(bArr5, bArr6);
                                        iH = i23;
                                        iRound = i22;
                                        cVar2 = cVar3;
                                    } else {
                                        if (MimeTypes.AUDIO_AAC.equals(str4)) {
                                            C2793a.C0310a c0310aB = C2793a.b(new I(bArr, bArr.length), false);
                                            iRound = c0310aB.f28021a;
                                            i26 = c0310aB.f28022b;
                                            strA = c0310aB.f28023c;
                                        } else {
                                            i26 = i23;
                                            iRound = i22;
                                        }
                                        listE = E.E(bArr);
                                        iH = i26;
                                    }
                                    cVar2 = cVarC;
                                } else {
                                    iH = i23;
                                    iRound = i22;
                                    cVar2 = cVar;
                                    str4 = str3;
                                }
                                str3 = str4;
                                cVar = cVar2;
                                iA = iA;
                                strA = strA;
                            } else if (iM3 == 1651798644) {
                                k12.N(i48 + 8);
                                k12.O(4);
                                listE = listF;
                                aVar = new a(k12.C(), k12.C());
                            } else {
                                listE = listF;
                                int[] iArr = C2794b.f28027d;
                                int[] iArr2 = C2794b.f28025b;
                                if (iM3 == 1684103987) {
                                    k12.N(i48 + 8);
                                    String string = Integer.toString(i13);
                                    I i55 = new I();
                                    i55.k(k12);
                                    int i56 = iArr2[i55.g(i16)];
                                    i55.o(i47);
                                    int i57 = iArr[i55.g(3)];
                                    if (i55.g(1) != 0) {
                                        i57++;
                                    }
                                    int i58 = C2794b.f28028e[i55.g(5)] * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                                    i55.c();
                                    k12.N(i55.d());
                                    r.a aVar2 = new r.a();
                                    aVar2.f86947a = string;
                                    aVar2.f86959n = A.n(MimeTypes.AUDIO_AC3);
                                    aVar2.f86931F = i57;
                                    aVar2.f86932G = i56;
                                    aVar2.f86963r = c7053pA;
                                    aVar2.f86950d = str;
                                    aVar2.f86954h = i58;
                                    aVar2.f86955i = i58;
                                    gVar.f75895b = new r(aVar2);
                                    str7 = str7;
                                    iM2 = iM2;
                                    i48 = i48;
                                    c10 = 24;
                                    i47 = 8;
                                    i21 = i43;
                                    i31 = iRound;
                                    i30 = iH;
                                } else {
                                    if (iM3 == 1684366131) {
                                        k12.N(i48 + 8);
                                        String string2 = Integer.toString(i13);
                                        I i59 = new I();
                                        i59.k(k12);
                                        int iG4 = i59.g(13) * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                                        i59.o(3);
                                        int i60 = iArr2[i59.g(2)];
                                        i59.o(10);
                                        int i61 = iArr[i59.g(3)];
                                        if (i59.g(1) != 0) {
                                            i61++;
                                        }
                                        int i62 = i61;
                                        i59.o(3);
                                        int iG5 = i59.g(4);
                                        i59.o(1);
                                        if (iG5 > 0) {
                                            i59.o(6);
                                            if (i59.g(1) != 0) {
                                                i62 += 2;
                                            }
                                            i59.o(1);
                                        }
                                        int i63 = i62;
                                        iM2 = iM2;
                                        if (i59.b() > 7) {
                                            i59.o(7);
                                            if (i59.g(1) != 0) {
                                                str5 = MimeTypes.AUDIO_E_AC3_JOC;
                                            } else {
                                                str5 = MimeTypes.AUDIO_E_AC3;
                                            }
                                        } else {
                                            str5 = MimeTypes.AUDIO_E_AC3;
                                        }
                                        i59.c();
                                        k12.N(i59.d());
                                        r.a aVar3 = new r.a();
                                        aVar3.f86947a = string2;
                                        aVar3.f86959n = A.n(str5);
                                        aVar3.f86931F = i63;
                                        aVar3.f86932G = i60;
                                        aVar3.f86963r = c7053pA;
                                        aVar3.f86950d = str;
                                        aVar3.f86955i = iG4;
                                        gVar.f75895b = new r(aVar3);
                                        i21 = i43;
                                        i31 = iRound;
                                        i30 = iH;
                                        c10 = 24;
                                    } else {
                                        str7 = str7;
                                        iM2 = iM2;
                                        if (iM3 == 1684103988) {
                                            k12.N(i48 + 8);
                                            String string3 = Integer.toString(i13);
                                            I i64 = new I();
                                            i64.k(k12);
                                            int iB2 = i64.b();
                                            int iG6 = i64.g(3);
                                            if (iG6 > 1) {
                                                throw B.c("Unsupported AC-4 DSI version: " + iG6);
                                            }
                                            int iG7 = i64.g(7);
                                            int i65 = i64.f() ? AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS : AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS;
                                            i64.o(4);
                                            int iG8 = i64.g(9);
                                            int i66 = 1;
                                            if (iG7 > 1) {
                                                if (iG6 == 0) {
                                                    throw B.c("Invalid AC-4 DSI version: " + iG6);
                                                }
                                                if (i64.f()) {
                                                    i64.o(16);
                                                    if (i64.f()) {
                                                        i64.o(128);
                                                    }
                                                }
                                                i66 = 1;
                                            }
                                            if (iG6 == i66) {
                                                if (i64.b() < 66) {
                                                    throw B.c("Invalid AC-4 DSI bitrate.");
                                                }
                                                i64.o(66);
                                                i64.c();
                                            }
                                            C2795c.a aVar4 = new C2795c.a();
                                            aVar4.f28031a = true;
                                            aVar4.f28032b = -1;
                                            aVar4.f28033c = -1;
                                            aVar4.f28034d = true;
                                            aVar4.f28035e = 2;
                                            aVar4.f28036f = 1;
                                            aVar4.f28037g = 0;
                                            int i67 = 0;
                                            while (true) {
                                                if (i67 < iG8) {
                                                    if (iG6 == 0) {
                                                        zF = i64.f();
                                                        iG = i64.g(5);
                                                        iG2 = i64.g(5);
                                                        i38 = 0;
                                                        z14 = false;
                                                        i33 = iRound;
                                                        i39 = 0;
                                                    } else {
                                                        int i68 = iG8;
                                                        int iG9 = i64.g(8);
                                                        i33 = iRound;
                                                        int iG10 = i64.g(8);
                                                        int iG11 = iG10 == 255 ? i64.g(16) + iG10 : iG10;
                                                        if (iG9 > 2) {
                                                            i64.o(iG11 * 8);
                                                            i67++;
                                                            iG8 = i68;
                                                            iRound = i33;
                                                        } else {
                                                            int iB3 = (iB2 - i64.b()) / 8;
                                                            iG = i64.g(5);
                                                            z14 = iG == 31;
                                                            iG2 = iG9;
                                                            i38 = iB3;
                                                            i39 = iG11;
                                                            zF = false;
                                                        }
                                                    }
                                                    aVar4.f28036f = iG2;
                                                    i34 = iH;
                                                    if (zF || z14 || iG != 6) {
                                                        aVar4.f28037g = i64.g(3);
                                                        if (i64.f()) {
                                                            i64.o(5);
                                                        }
                                                        i64.o(2);
                                                        int i69 = 1;
                                                        if (iG6 == 1 && (iG2 == 1 || iG2 == 2)) {
                                                            i64.o(2);
                                                        }
                                                        i64.o(5);
                                                        i64.o(10);
                                                        if (iG6 == 1) {
                                                            if (iG2 > 0) {
                                                                aVar4.f28031a = i64.f();
                                                            }
                                                            if (aVar4.f28031a) {
                                                                if (iG2 != 1) {
                                                                    i41 = 2;
                                                                    if (iG2 == 2) {
                                                                        iG3 = i64.g(5);
                                                                        if (iG3 >= 0 && iG3 <= 15) {
                                                                            aVar4.f28032b = iG3;
                                                                        }
                                                                        if (iG3 >= 11 || iG3 > 14) {
                                                                            i41 = 2;
                                                                        } else {
                                                                            aVar4.f28034d = i64.f();
                                                                            i41 = 2;
                                                                            aVar4.f28035e = i64.g(2);
                                                                        }
                                                                    }
                                                                } else {
                                                                    iG3 = i64.g(5);
                                                                    if (iG3 >= 0) {
                                                                        aVar4.f28032b = iG3;
                                                                    }
                                                                    if (iG3 >= 11) {
                                                                        i41 = 2;
                                                                    } else {
                                                                        i41 = 2;
                                                                    }
                                                                }
                                                                i64.o(24);
                                                                i69 = 1;
                                                            } else {
                                                                i41 = 2;
                                                            }
                                                            if (iG2 == i69 || iG2 == i41) {
                                                                if (i64.f() && i64.f()) {
                                                                    i64.o(i41);
                                                                }
                                                                if (i64.f()) {
                                                                    i64.n();
                                                                    int i70 = 8;
                                                                    int iG12 = i64.g(8);
                                                                    int i71 = 0;
                                                                    while (i71 < iG12) {
                                                                        i64.o(i70);
                                                                        i71++;
                                                                        i70 = 8;
                                                                    }
                                                                }
                                                            }
                                                            i40 = 1;
                                                        } else {
                                                            i40 = 1;
                                                            iG2 = iG2;
                                                        }
                                                        if (!zF && !z14) {
                                                            i64.n();
                                                            if (iG == 0 || iG == i40 || iG == 2) {
                                                                if (iG2 == 0) {
                                                                    for (int i72 = 0; i72 < 2; i72 += i40) {
                                                                        C2795c.c(i64, aVar4);
                                                                    }
                                                                } else {
                                                                    for (int i73 = 0; i73 < 2; i73 += i40) {
                                                                        C2795c.d(i64, aVar4);
                                                                    }
                                                                }
                                                            } else if (iG == 3 || iG == 4) {
                                                                if (iG2 == 0) {
                                                                    for (int i74 = 0; i74 < 3; i74 += i40) {
                                                                        C2795c.c(i64, aVar4);
                                                                    }
                                                                } else {
                                                                    for (int i75 = 0; i75 < 3; i75 += i40) {
                                                                        C2795c.d(i64, aVar4);
                                                                    }
                                                                }
                                                            } else if (iG != 5) {
                                                                int iG13 = i64.g(7);
                                                                for (int i76 = 0; i76 < iG13; i76 += i40) {
                                                                    i64.o(8);
                                                                }
                                                            } else if (iG2 == 0) {
                                                                C2795c.c(i64, aVar4);
                                                            } else {
                                                                int iG14 = i64.g(3);
                                                                for (int i77 = 0; i77 < iG14 + 2; i77 += i40) {
                                                                    C2795c.d(i64, aVar4);
                                                                }
                                                            }
                                                        } else if (iG2 == 0) {
                                                            C2795c.c(i64, aVar4);
                                                        } else {
                                                            C2795c.d(i64, aVar4);
                                                        }
                                                        i64.n();
                                                        zF2 = i64.f();
                                                    } else {
                                                        iG2 = iG2;
                                                        zF2 = true;
                                                    }
                                                    if (zF2) {
                                                        int iG15 = i64.g(7);
                                                        for (int i78 = 0; i78 < iG15; i78++) {
                                                            i64.o(15);
                                                        }
                                                    }
                                                    if (iG2 <= 0) {
                                                        i42 = 1;
                                                    } else {
                                                        if (i64.f()) {
                                                            if (i64.b() < 66) {
                                                                z15 = false;
                                                            } else {
                                                                i64.o(66);
                                                                z15 = true;
                                                            }
                                                            if (!z15) {
                                                                throw B.c("Can't parse bitrate DSI.");
                                                            }
                                                        }
                                                        if (i64.f()) {
                                                            i64.c();
                                                            i64.p(i64.g(16));
                                                            int iG16 = i64.g(5);
                                                            for (int i79 = 0; i79 < iG16; i79++) {
                                                                i64.o(3);
                                                                i64.o(8);
                                                            }
                                                            i42 = 1;
                                                        } else {
                                                            i42 = 1;
                                                        }
                                                    }
                                                    i64.c();
                                                    if (iG6 == i42) {
                                                        int iB4 = ((iB2 - i64.b()) / 8) - i38;
                                                        if (i39 < iB4) {
                                                            throw B.c("pres_bytes is smaller than presentation bytes read.");
                                                        }
                                                        i64.p(i39 - iB4);
                                                    }
                                                    if (aVar4.f28031a && aVar4.f28032b == -1) {
                                                        throw B.c("Can't determine channel mode of presentation " + i67);
                                                    }
                                                } else {
                                                    i43 = i43;
                                                    i33 = iRound;
                                                    i34 = iH;
                                                }
                                                if (aVar4.f28031a) {
                                                    int i80 = aVar4.f28032b;
                                                    boolean z19 = aVar4.f28034d;
                                                    int i81 = aVar4.f28035e;
                                                    switch (i80) {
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
                                                    if (i80 == i36 || i80 == 12 || i80 == 13 || i80 == 14) {
                                                        if (!z19) {
                                                            i37 -= 2;
                                                        }
                                                        if (i81 == 0) {
                                                            i37 -= 4;
                                                        } else if (i81 == 1) {
                                                            i37 -= 2;
                                                        }
                                                    }
                                                    i35 = i37;
                                                } else {
                                                    int i82 = aVar4.f28033c;
                                                    if (i82 > 0) {
                                                        i35 = i82 + 1;
                                                        if (aVar4.f28037g == 4 && i35 == 17) {
                                                            i35 = 21;
                                                        }
                                                    } else {
                                                        int i83 = aVar4.f28037g;
                                                        if (i83 == 0) {
                                                            i35 = 2;
                                                        } else if (i83 == 1) {
                                                            i35 = 6;
                                                        } else if (i83 == 2) {
                                                            i35 = 8;
                                                        } else if (i83 == 3) {
                                                            i35 = 10;
                                                        } else if (i83 != 4) {
                                                            C1005x.g("AC-4 level " + aVar4.f28037g + " has not been defined.");
                                                            i35 = 2;
                                                        } else {
                                                            i35 = 12;
                                                        }
                                                    }
                                                }
                                                if (i35 <= 0) {
                                                    throw B.c("Cannot determine channel count of presentation.");
                                                }
                                                Object[] objArr = {Integer.valueOf(iG7), Integer.valueOf(aVar4.f28036f), Integer.valueOf(aVar4.f28037g)};
                                                int i84 = d0.f1720a;
                                                String str8 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr);
                                                r.a aVar5 = new r.a();
                                                aVar5.f86947a = string3;
                                                aVar5.f86959n = A.n(MimeTypes.AUDIO_AC4);
                                                aVar5.f86931F = i35;
                                                aVar5.f86932G = i65;
                                                aVar5.f86963r = c7053pA;
                                                aVar5.f86950d = str;
                                                aVar5.f86956j = str8;
                                                gVar.f75895b = new r(aVar5);
                                                i31 = i33;
                                                i30 = i34;
                                                i21 = i43;
                                                c10 = 24;
                                            }
                                        } else {
                                            i21 = i43;
                                            int i85 = iRound;
                                            int i86 = iH;
                                            i48 = i48;
                                            if (iM3 == 1684892784) {
                                                if (iM <= 0) {
                                                    throw B.a(null, "Invalid sample rate for Dolby TrueHD MLP stream: " + iM);
                                                }
                                                iRound = iM;
                                                iA = iA;
                                                strA = strA;
                                                iM2 = iM2;
                                                i48 = i48;
                                                i21 = i21;
                                                iH = 2;
                                                i47 = 8;
                                            } else if (iM3 == 1684305011 || iM3 == 1969517683) {
                                                i21 = i21;
                                                c10 = 24;
                                                i47 = 8;
                                                r.a aVar6 = new r.a();
                                                aVar6.f86947a = Integer.toString(i13);
                                                aVar6.f86959n = A.n(str3);
                                                i30 = i86;
                                                aVar6.f86931F = i30;
                                                i31 = i85;
                                                aVar6.f86932G = i31;
                                                aVar6.f86963r = c7053pA;
                                                aVar6.f86950d = str;
                                                gVar.f75895b = new r(aVar6);
                                            } else if (iM3 == 1682927731) {
                                                i47 = 8;
                                                int i87 = iM2 - 8;
                                                byte[] bArr7 = f75874a;
                                                byte[] bArrCopyOf = Arrays.copyOf(bArr7, bArr7.length + i87);
                                                k12.N(i48 + 8);
                                                k12.k(bArrCopyOf, bArr7.length, i87);
                                                listE = Nj.K.d(bArrCopyOf);
                                                iA = iA;
                                                iRound = i85;
                                                iH = i86;
                                            } else {
                                                i47 = 8;
                                                if (iM3 == 1684425825) {
                                                    byte[] bArr8 = new byte[iM2 - 8];
                                                    bArr8[0] = 102;
                                                    bArr8[1] = 76;
                                                    bArr8[2] = 97;
                                                    bArr8[3] = 67;
                                                    k12.N(i48 + 12);
                                                    k12.k(bArr8, 4, iM2 - 12);
                                                    listE = E.E(bArr8);
                                                    iA = iA;
                                                    strA = strA;
                                                    iM2 = iM2;
                                                    i48 = i48;
                                                    iRound = i85;
                                                    iH = i86;
                                                } else if (iM3 == 1634492771) {
                                                    int i88 = iM2 - 12;
                                                    byte[] bArr9 = new byte[i88];
                                                    k12.N(i48 + 12);
                                                    k12.k(bArr9, 0, i88);
                                                    byte[] bArr10 = C0994l.f1775a;
                                                    K k13 = new K(bArr9);
                                                    k13.N(5);
                                                    int iA6 = k13.A();
                                                    k13.N(9);
                                                    int iA7 = k13.A();
                                                    k13.N(20);
                                                    int[] iArr3 = {k13.E(), iA7, iA6};
                                                    int i89 = iArr3[0];
                                                    int i90 = iArr3[1];
                                                    int i91 = iArr3[2];
                                                    int i92 = d0.f1720a;
                                                    iA = d0.A(i91, ByteOrder.LITTLE_ENDIAN);
                                                    iRound = i89;
                                                    iH = i90;
                                                    listE = E.E(bArr9);
                                                } else if (iM3 == 1767990114) {
                                                    k12.N(i48 + 9);
                                                    int iF = k12.F();
                                                    byte[] bArr11 = new byte[iF];
                                                    k12.k(bArr11, 0, iF);
                                                    byte[] bArr12 = C0994l.f1775a;
                                                    K k14 = new K(bArr11);
                                                    String str9 = null;
                                                    String strY = null;
                                                    while (k14.a() > 0 && (str9 == null || strY == null)) {
                                                        int iA8 = k14.A();
                                                        int i93 = iA8 >> 3;
                                                        boolean z20 = (iA8 & 2) != 0;
                                                        boolean z21 = (iA8 & 1) != 0;
                                                        int iF2 = k14.F();
                                                        if (i93 > 4 && i93 < 24 && z20) {
                                                            do {
                                                            } while ((k14.A() & 128) != 0);
                                                            for (i32 = 128; (k14.A() & i32) != 0; i32 = 128) {
                                                            }
                                                        }
                                                        if (z21) {
                                                            k14.O(k14.F());
                                                        }
                                                        int i94 = k14.f1639b + iF2;
                                                        if (i93 == 31) {
                                                            k14.O(4);
                                                            Object[] objArr2 = {Integer.valueOf(k14.A()), Integer.valueOf(k14.A())};
                                                            int i95 = d0.f1720a;
                                                            str9 = String.format(Locale.US, "iamf.%03X.%03X", objArr2);
                                                        } else {
                                                            if (i93 == 0) {
                                                                while ((k14.A() & 128) != 0) {
                                                                }
                                                                strY = k14.y(4, StandardCharsets.UTF_8);
                                                                if (strY.equals("mp4a")) {
                                                                    while ((k14.A() & 128) != 0) {
                                                                    }
                                                                    k14.O(2);
                                                                    I i96 = new I();
                                                                    i96.k(k14);
                                                                    int iG17 = i96.g(5);
                                                                    if (iG17 == 31) {
                                                                        iG17 = i96.g(6) + 32;
                                                                    }
                                                                    strY = strY + ".40." + iG17;
                                                                }
                                                            }
                                                            k14.N(i94);
                                                        }
                                                        k14.N(i94);
                                                    }
                                                    strA = (str9 == null || strY == null) ? null : C1334e.a(str9, ".", strY);
                                                    listE = E.E(bArr11);
                                                    iA = iA;
                                                    iM2 = iM2;
                                                    i48 = i48;
                                                    iRound = i85;
                                                    iH = i86;
                                                    i21 = i21;
                                                } else {
                                                    c10 = 24;
                                                    if (iM3 == 1885564227) {
                                                        k12.N(i48 + 12);
                                                        ByteOrder byteOrder = (k12.A() & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                                        int iA9 = k12.A();
                                                        i21 = i21;
                                                        int iA10 = i21 == 1768973165 ? d0.A(iA9, byteOrder) : (i21 == 1718641517 && iA9 == i46 && byteOrder.equals(ByteOrder.LITTLE_ENDIAN)) ? 4 : iA;
                                                        strA = strA;
                                                        if (iA10 != -1) {
                                                            str3 = MimeTypes.AUDIO_RAW;
                                                        }
                                                        iM2 = iM2;
                                                        i48 = i48;
                                                        iRound = i85;
                                                        iH = i86;
                                                        iA = iA10;
                                                    } else {
                                                        i21 = i21;
                                                        i31 = i85;
                                                        i30 = i86;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i47 = 8;
                                }
                                iH = i30;
                                iRound = i31;
                                iA = iA;
                                strA = strA;
                                iM2 = iM2;
                                i48 = i48;
                            }
                            i48 += iM2;
                            i46 = 32;
                            i16 = 2;
                            k12 = k10;
                            i44 = i12;
                            i43 = i21;
                            str2 = str3;
                            listF = listE;
                            str7 = str7;
                            i18 = 1;
                        }
                        strA = strA;
                    }
                    i21 = i43;
                    i48 += iM2;
                    i46 = 32;
                    i16 = 2;
                    k12 = k10;
                    i44 = i12;
                    i43 = i21;
                    str2 = str3;
                    listF = listE;
                    str7 = str7;
                    i18 = 1;
                }
                String str10 = str2;
                String str11 = strA;
                List<byte[]> list = listF;
                int i97 = iRound;
                int i98 = iH;
                int i99 = iA;
                if (gVar.f75895b == null || str10 == null) {
                }
                r.a aVar7 = new r.a();
                aVar7.f86947a = Integer.toString(i13);
                aVar7.f86959n = A.n(str10);
                aVar7.f86956j = str11;
                aVar7.f86931F = i98;
                aVar7.f86932G = i97;
                aVar7.f86933H = i99;
                aVar7.f86962q = list;
                aVar7.f86963r = c7053pA;
                aVar7.f86950d = str;
                if (cVar != null) {
                    c cVar4 = cVar;
                    aVar7.f86954h = Yf.b.m1(cVar4.f75888c);
                    aVar7.f86955i = Yf.b.m1(cVar4.f75889d);
                } else {
                    a aVar8 = aVar;
                    if (aVar8 != null) {
                        aVar7.f86954h = Yf.b.m1(aVar8.f75875a);
                        aVar7.f86955i = Yf.b.m1(aVar8.f75876b);
                    }
                }
                gVar.f75895b = new r(aVar7);
                return;
            }
            str2 = MimeTypes.AUDIO_AMR_WB;
        }
        i45 = i17;
        iA = i45;
        strA = null;
        listF = null;
        cVar = null;
        a aVar9 = null;
        while (i48 - i11 < i44) {
            k12.N(i48);
            iM2 = k12.m();
            if (iM2 > 0) {
                z11 = i18;
            } else {
                z11 = 0;
            }
            iA = iA;
            q.a("childAtomSize must be positive", z11);
            iM3 = k12.m();
            strA = strA;
            if (iM3 == 1835557187) {
                k12.N(i48 + 8);
                int i510 = i18;
                k12.O(i510);
                iA3 = k12.A();
                k12.O(i510);
                if (Objects.equals(str2, str7)) {
                    str6 = String.format("mhm1.%02X", Integer.valueOf(iA3));
                } else {
                    str6 = String.format("mha1.%02X", Integer.valueOf(iA3));
                }
                strA = str6;
                int iH4 = k12.H();
                bArr3 = new byte[iH4];
                str3 = str2;
                k12.k(bArr3, 0, iH4);
                if (listF == null) {
                    l0VarF = E.E(bArr3);
                } else {
                    l0VarF = E.F(bArr3, listF.get(0));
                }
                str7 = str7;
                listE = l0VarF;
                iM2 = iM2;
            } else {
                str3 = str2;
                if (iM3 == 1835557200) {
                    k12.N(i48 + 8);
                    iA2 = k12.A();
                    if (iA2 > 0) {
                        bArr2 = new byte[iA2];
                        k12.k(bArr2, 0, iA2);
                        if (listF == null) {
                            listF = E.E(bArr2);
                        } else {
                            listF = E.F(listF.get(0), bArr2);
                        }
                    }
                    listE = listF;
                } else {
                    if (iM3 != 1702061171) {
                        str7 = str7;
                        listE = listF;
                        i19 = iM2;
                        i20 = i48;
                        i21 = i43;
                        i22 = iRound;
                        i23 = iH;
                        if (iM3 == 1702061171) {
                            iM2 = i19;
                            i25 = i20;
                            i48 = i25;
                        } else {
                            i24 = k12.f1639b;
                            i48 = i20;
                            if (i24 >= i48) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            q.a(null, z12);
                            while (true) {
                                iM2 = i19;
                                if (i24 - i48 < iM2) {
                                    k12.N(i24);
                                    iM4 = k12.m();
                                    if (iM4 > 0) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    q.a("childAtomSize must be positive", z13);
                                    if (k12.m() == 1702061171) {
                                        i25 = i24;
                                    } else {
                                        i24 += iM4;
                                        i19 = iM2;
                                    }
                                } else {
                                    i25 = -1;
                                }
                            }
                        }
                        if (i25 != -1) {
                            cVarC = c(i25, k12);
                            str4 = cVarC.f75886a;
                            bArr = cVarC.f75887b;
                            if (bArr == null) {
                                iH = i23;
                                iRound = i22;
                            } else if (MimeTypes.AUDIO_VORBIS.equals(str4)) {
                                k11 = new K(bArr);
                                k11.O(1);
                                i27 = 0;
                                while (true) {
                                    if (k11.a() > 0) {
                                        i28 = 255;
                                        if (k11.j() == 255) {
                                            i27 += 255;
                                            k11.O(1);
                                        }
                                    } else {
                                        i28 = 255;
                                    }
                                }
                                int iA11 = k11.A() + i27;
                                i29 = 0;
                                while (true) {
                                    if (k11.a() > 0) {
                                        cVar3 = cVarC;
                                        if (k11.j() == i28) {
                                            i29 += i28;
                                            k11.O(1);
                                            cVarC = cVar3;
                                        }
                                    } else {
                                        cVar3 = cVarC;
                                    }
                                }
                                int iA12 = k11.A() + i29;
                                byte[] bArr13 = new byte[iA11];
                                int i511 = k11.f1639b;
                                System.arraycopy(bArr, i511, bArr13, 0, iA11);
                                int i512 = i511 + iA11 + iA12;
                                int length2 = bArr.length - i512;
                                byte[] bArr14 = new byte[length2];
                                System.arraycopy(bArr, i512, bArr14, 0, length2);
                                listE = E.F(bArr13, bArr14);
                                iH = i23;
                                iRound = i22;
                                cVar2 = cVar3;
                            } else {
                                if (MimeTypes.AUDIO_AAC.equals(str4)) {
                                    C2793a.C0310a c0310aB2 = C2793a.b(new I(bArr, bArr.length), false);
                                    iRound = c0310aB2.f28021a;
                                    i26 = c0310aB2.f28022b;
                                    strA = c0310aB2.f28023c;
                                } else {
                                    i26 = i23;
                                    iRound = i22;
                                }
                                listE = E.E(bArr);
                                iH = i26;
                            }
                            cVar2 = cVarC;
                        } else {
                            iH = i23;
                            iRound = i22;
                            cVar2 = cVar;
                            str4 = str3;
                        }
                        str3 = str4;
                        cVar = cVar2;
                        iA = iA;
                        strA = strA;
                    } else {
                        str7 = str7;
                        listE = listF;
                        i19 = iM2;
                        i20 = i48;
                        i21 = i43;
                        i22 = iRound;
                        i23 = iH;
                        if (iM3 == 1702061171) {
                            iM2 = i19;
                            i25 = i20;
                            i48 = i25;
                        } else {
                            i24 = k12.f1639b;
                            i48 = i20;
                            if (i24 >= i48) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            q.a(null, z12);
                            while (true) {
                                iM2 = i19;
                                if (i24 - i48 < iM2) {
                                    k12.N(i24);
                                    iM4 = k12.m();
                                    if (iM4 > 0) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    q.a("childAtomSize must be positive", z13);
                                    if (k12.m() == 1702061171) {
                                        i25 = i24;
                                    } else {
                                        i24 += iM4;
                                        i19 = iM2;
                                    }
                                } else {
                                    i25 = -1;
                                }
                            }
                        }
                        if (i25 != -1) {
                            cVarC = c(i25, k12);
                            str4 = cVarC.f75886a;
                            bArr = cVarC.f75887b;
                            if (bArr == null) {
                                iH = i23;
                                iRound = i22;
                            } else if (MimeTypes.AUDIO_VORBIS.equals(str4)) {
                                k11 = new K(bArr);
                                k11.O(1);
                                i27 = 0;
                                while (true) {
                                    if (k11.a() > 0) {
                                        i28 = 255;
                                        if (k11.j() == 255) {
                                            i27 += 255;
                                            k11.O(1);
                                        }
                                    } else {
                                        i28 = 255;
                                    }
                                }
                                int iA13 = k11.A() + i27;
                                i29 = 0;
                                while (true) {
                                    if (k11.a() > 0) {
                                        cVar3 = cVarC;
                                        if (k11.j() == i28) {
                                            i29 += i28;
                                            k11.O(1);
                                            cVarC = cVar3;
                                        }
                                    } else {
                                        cVar3 = cVarC;
                                    }
                                }
                                int iA14 = k11.A() + i29;
                                byte[] bArr15 = new byte[iA13];
                                int i513 = k11.f1639b;
                                System.arraycopy(bArr, i513, bArr15, 0, iA13);
                                int i514 = i513 + iA13 + iA14;
                                int length3 = bArr.length - i514;
                                byte[] bArr16 = new byte[length3];
                                System.arraycopy(bArr, i514, bArr16, 0, length3);
                                listE = E.F(bArr15, bArr16);
                                iH = i23;
                                iRound = i22;
                                cVar2 = cVar3;
                            } else {
                                if (MimeTypes.AUDIO_AAC.equals(str4)) {
                                    C2793a.C0310a c0310aB3 = C2793a.b(new I(bArr, bArr.length), false);
                                    iRound = c0310aB3.f28021a;
                                    i26 = c0310aB3.f28022b;
                                    strA = c0310aB3.f28023c;
                                } else {
                                    i26 = i23;
                                    iRound = i22;
                                }
                                listE = E.E(bArr);
                                iH = i26;
                            }
                            cVar2 = cVarC;
                        } else {
                            iH = i23;
                            iRound = i22;
                            cVar2 = cVar;
                            str4 = str3;
                        }
                        str3 = str4;
                        cVar = cVar2;
                        iA = iA;
                        strA = strA;
                    }
                    i48 += iM2;
                    i46 = 32;
                    i16 = 2;
                    k12 = k10;
                    i44 = i12;
                    i43 = i21;
                    str2 = str3;
                    listF = listE;
                    str7 = str7;
                    i18 = 1;
                }
                strA = strA;
            }
            i21 = i43;
            i48 += iM2;
            i46 = 32;
            i16 = 2;
            k12 = k10;
            i44 = i12;
            i43 = i21;
            str2 = str3;
            listF = listE;
            str7 = str7;
            i18 = 1;
        }
        String str12 = str2;
        String str13 = strA;
        List<byte[]> list2 = listF;
        int i910 = iRound;
        int i911 = iH;
        int i912 = iA;
        if (gVar.f75895b == null) {
        }
    }

    public static c c(int i10, K k10) {
        k10.N(i10 + 12);
        k10.O(1);
        d(k10);
        k10.O(2);
        int iA = k10.A();
        if ((iA & 128) != 0) {
            k10.O(2);
        }
        if ((iA & 64) != 0) {
            k10.O(k10.A());
        }
        if ((iA & 32) != 0) {
            k10.O(2);
        }
        k10.O(1);
        d(k10);
        String strE = A.e(k10.A());
        if (MimeTypes.AUDIO_MPEG.equals(strE) || MimeTypes.AUDIO_DTS.equals(strE) || MimeTypes.AUDIO_DTS_HD.equals(strE)) {
            return new c(strE, null, -1L, -1L);
        }
        k10.O(4);
        long jC = k10.C();
        long jC2 = k10.C();
        k10.O(1);
        int iD = d(k10);
        long j10 = jC2;
        byte[] bArr = new byte[iD];
        k10.k(bArr, 0, iD);
        if (j10 <= 0) {
            j10 = -1;
        }
        return new c(strE, bArr, j10, jC > 0 ? jC : -1L);
    }

    public static int d(K k10) {
        int iA = k10.A();
        int i10 = iA & 127;
        while ((iA & 128) == 128) {
            iA = k10.A();
            i10 = (i10 << 7) | (iA & 127);
        }
        return i10;
    }

    public static int e(int i10) {
        return (i10 >> 24) & 255;
    }

    public static z f(D3.d.a aVar) {
        D3.b bVar;
        D3.d.b bVarC = aVar.c(Atom.TYPE_hdlr);
        D3.d.b bVarC2 = aVar.c(Atom.TYPE_keys);
        D3.d.b bVarC3 = aVar.c(Atom.TYPE_ilst);
        if (bVarC == null || bVarC2 == null || bVarC3 == null) {
            return null;
        }
        K k10 = bVarC.f2551b;
        k10.N(16);
        if (k10.m() != 1835299937) {
            return null;
        }
        K k11 = bVarC2.f2551b;
        k11.N(12);
        int iM = k11.m();
        String[] strArr = new String[iM];
        for (int i10 = 0; i10 < iM; i10++) {
            int iM2 = k11.m();
            k11.O(4);
            strArr[i10] = k11.y(iM2 - 8, StandardCharsets.UTF_8);
        }
        K k12 = bVarC3.f2551b;
        k12.N(8);
        ArrayList arrayList = new ArrayList();
        while (k12.a() > 8) {
            int i11 = k12.f1639b;
            int iM3 = k12.m();
            int iM4 = k12.m() - 1;
            if (iM4 < 0 || iM4 >= iM) {
                A3.f.f(iM4, "Skipped metadata with unknown key index: ");
            } else {
                String str = strArr[iM4];
                int i12 = i11 + iM3;
                while (true) {
                    int i13 = k12.f1639b;
                    if (i13 < i12) {
                        int iM5 = k12.m();
                        if (k12.m() == 1684108385) {
                            int iM6 = k12.m();
                            int iM7 = k12.m();
                            int i14 = iM5 - 16;
                            byte[] bArr = new byte[i14];
                            k12.k(bArr, 0, i14);
                            try {
                                bVar = new D3.b(str, bArr, iM7, iM6);
                                break;
                            } catch (Exception unused) {
                                C0993k.g("Failed to parse metadata entry with key: ", str);
                                bVar = null;
                                break;
                            }
                        }
                        k12.N(i13 + iM5);
                    }
                    bVar = null;
                    break;
                }
                if (bVar != null) {
                    arrayList.add(bVar);
                }
            }
            k12.N(i11 + iM3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new z(arrayList);
    }

    public static D3.f g(K k10) {
        long jU;
        long jU2;
        k10.N(8);
        if (e(k10.m()) == 0) {
            jU = k10.C();
            jU2 = k10.C();
        } else {
            jU = k10.u();
            jU2 = k10.u();
        }
        return new D3.f(jU, jU2, k10.C());
    }

    public static Pair<Integer, m> h(K k10, int i10, int i11) throws B {
        m mVar;
        Pair<Integer, m> pairCreate;
        int i12;
        int i13;
        int i14 = k10.f1639b;
        while (i14 - i10 < i11) {
            k10.N(i14);
            int iM = k10.m();
            q.a("childAtomSize must be positive", iM > 0);
            if (k10.m() == 1936289382) {
                int i15 = i14 + 8;
                int i16 = 0;
                int i17 = -1;
                Integer numValueOf = null;
                String strY = null;
                while (i15 - i14 < iM) {
                    k10.N(i15);
                    int iM2 = k10.m();
                    int iM3 = k10.m();
                    if (iM3 == 1718775137) {
                        numValueOf = Integer.valueOf(k10.m());
                    } else if (iM3 == 1935894637) {
                        k10.O(4);
                        strY = k10.y(4, StandardCharsets.UTF_8);
                    } else if (iM3 == 1935894633) {
                        i17 = i15;
                        i16 = iM2;
                    }
                    i15 += iM2;
                }
                byte[] bArr = null;
                if (C.CENC_TYPE_cenc.equals(strY) || C.CENC_TYPE_cbc1.equals(strY) || C.CENC_TYPE_cens.equals(strY) || C.CENC_TYPE_cbcs.equals(strY)) {
                    q.a("frma atom is mandatory", numValueOf != null);
                    q.a("schi atom is mandatory", i17 != -1);
                    int i18 = i17 + 8;
                    while (true) {
                        if (i18 - i17 >= i16) {
                            mVar = null;
                            break;
                        }
                        k10.N(i18);
                        int iM4 = k10.m();
                        if (k10.m() == 1952804451) {
                            int iE = e(k10.m());
                            k10.O(1);
                            if (iE == 0) {
                                k10.O(1);
                                i13 = 0;
                                i12 = 0;
                            } else {
                                int iA = k10.A();
                                i12 = iA & 15;
                                i13 = (iA & 240) >> 4;
                            }
                            boolean z10 = k10.A() == 1;
                            int iA2 = k10.A();
                            byte[] bArr2 = new byte[16];
                            k10.k(bArr2, 0, 16);
                            if (z10 && iA2 == 0) {
                                int iA3 = k10.A();
                                byte[] bArr3 = new byte[iA3];
                                k10.k(bArr3, 0, iA3);
                                bArr = bArr3;
                            }
                            mVar = new m(z10, strY, iA2, bArr2, i13, i12, bArr);
                            break;
                        }
                        i18 += iM4;
                    }
                    q.a("tenc atom is mandatory", mVar != null);
                    int i19 = d0.f1720a;
                    pairCreate = Pair.create(numValueOf, mVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i14 += iM;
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
    public static ArrayList i(D3.d.a aVar, Z3.z zVar, long j10, C7053p c7053p, boolean z10, boolean z11, Tf.e eVar, boolean z12) throws B {
        byte b10;
        long jV;
        long jC;
        int i10;
        char c10;
        long jV2;
        long j11;
        long j12;
        long j13;
        long j14;
        String str;
        int i11;
        int i12;
        long[] jArr;
        long[] jArr2;
        r rVar;
        l lVar;
        D3.c cVar;
        z zVar2;
        z zVar3;
        D3.d.a aVarB;
        Pair pairCreate;
        K k10;
        l0 l0VarE;
        long j15;
        e iVar;
        boolean z13;
        int iE;
        int iE2;
        int iE3;
        int iA;
        r rVar2;
        K k11;
        boolean z14;
        ArrayList arrayList;
        boolean z15;
        long[] jArr3;
        int[] iArr;
        e eVar2;
        long[] jArr4;
        int[] iArrCopyOf;
        K k12;
        int iE4;
        int i13;
        long j16;
        long j17;
        long j18;
        int i14;
        int iM;
        int i15;
        int iE5;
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
        boolean zA;
        int i23;
        int nextSampleSize;
        int[] iArr4;
        int iE6;
        int iM2;
        int i24;
        int i25;
        long j21;
        long jV3;
        int[] iArrN1;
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
        r rVar3;
        long j23;
        int i28;
        o oVar;
        o oVar2;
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
        long jV4;
        int i41;
        long j26;
        int[] iArr12;
        int i42;
        long jV5;
        int iB;
        int i43;
        int i44;
        int i45;
        int i46;
        int i47;
        boolean z22;
        int i48;
        int i49;
        long jV6;
        o oVar3;
        long jV7;
        int i50;
        long[] jArr16;
        int[] iArr13;
        long j27;
        int i51;
        int i52;
        int iG;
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
            ArrayList arrayList4 = aVar.f2550d;
            if (i63 >= arrayList4.size()) {
                return arrayList3;
            }
            D3.d.a aVar2 = (D3.d.a) arrayList4.get(i63);
            if (aVar2.f2547a != 1953653099) {
                i10 = i59;
                i28 = i61;
                i12 = i62;
                b11 = b12;
                arrayList3 = arrayList3;
                i11 = i63;
            } else {
                D3.d.b bVarC = aVar.c(Atom.TYPE_mvhd);
                bVarC.getClass();
                int i64 = 1;
                D3.d.a aVarB2 = aVar2.b(Atom.TYPE_mdia);
                aVarB2.getClass();
                D3.d.b bVarC2 = aVarB2.c(Atom.TYPE_hdlr);
                bVarC2.getClass();
                K k13 = bVarC2.f2551b;
                k13.N(i62);
                int iM3 = k13.m();
                int i65 = 0;
                if (iM3 == 1936684398) {
                    b10 = 1;
                } else if (iM3 == 1986618469) {
                    b10 = 2;
                } else if (iM3 == 1952807028 || iM3 == 1935832172 || iM3 == 1937072756 || iM3 == 1668047728 || iM3 == 1937072752) {
                    b10 = 3;
                } else {
                    b10 = iM3 == 1835365473 ? (byte) 5 : b12;
                }
                long j29 = 0;
                if (b10 == b12) {
                    i10 = i59;
                    i12 = i62;
                    i11 = i63;
                    lVar = null;
                } else {
                    D3.d.b bVarC3 = aVar2.c(Atom.TYPE_tkhd);
                    bVarC3.getClass();
                    K k14 = bVarC3.f2551b;
                    k14.N(i60);
                    int iE7 = e(k14.m());
                    k14.O(iE7 == 0 ? i60 : i62);
                    int iM4 = k14.m();
                    k14.O(i61);
                    int i66 = k14.f1639b;
                    if (iE7 == 0) {
                        i60 = i61;
                    }
                    int i67 = 0;
                    while (true) {
                        jV = C.TIME_UNSET;
                        if (i67 >= i60) {
                            k14.O(i60);
                        } else {
                            if (k14.f1638a[i66 + i67] != b12) {
                                jC = iE7 == 0 ? k14.C() : k14.G();
                                if (jC != 0) {
                                    break;
                                }
                                break;
                            }
                            i67++;
                        }
                        jC = -9223372036854775807L;
                        break;
                    }
                    k14.O(i59);
                    int iH = k14.H();
                    k14.O(i61);
                    int iM5 = k14.m();
                    int iM6 = k14.m();
                    k14.O(i61);
                    int iM7 = k14.m();
                    i10 = i59;
                    int iM8 = k14.m();
                    if (iM5 == 0 && iM6 == 65536 && ((iM7 == -65536 || iM7 == 65536) && iM8 == 0)) {
                        c10 = 'Z';
                    } else if (iM5 == 0 && iM6 == -65536 && ((iM7 == 65536 || iM7 == -65536) && iM8 == 0)) {
                        c10 = 270;
                    } else {
                        c10 = ((iM5 == -65536 || iM5 == 65536) && iM6 == 0 && iM7 == 0 && iM8 == -65536) ? (char) 180 : (char) 0;
                    }
                    k14.O(16);
                    short sX = k14.x();
                    k14.O(2);
                    short sX2 = k14.x();
                    long j30 = j10 == C.TIME_UNSET ? jC : j10;
                    long j31 = g(bVarC.f2551b).f2556c;
                    if (j30 == C.TIME_UNSET) {
                        j11 = j31;
                        jV2 = -9223372036854775807L;
                    } else {
                        int i68 = d0.f1720a;
                        jV2 = d0.V(j30, 1000000L, j31, RoundingMode.DOWN);
                        j11 = j31;
                    }
                    D3.d.a aVarB3 = aVarB2.b(Atom.TYPE_minf);
                    aVarB3.getClass();
                    D3.d.a aVarB4 = aVarB3.b(Atom.TYPE_stbl);
                    aVarB4.getClass();
                    D3.d.b bVarC4 = aVarB2.c(Atom.TYPE_mdhd);
                    bVarC4.getClass();
                    K k15 = bVarC4.f2551b;
                    k15.N(8);
                    int iE8 = e(k15.m());
                    k15.O(iE8 == 0 ? 8 : 16);
                    long jC2 = k15.C();
                    int i69 = k15.f1639b;
                    int i70 = iE8 == 0 ? 4 : 8;
                    char c11 = c10;
                    int i71 = 0;
                    while (true) {
                        if (i71 < i70) {
                            int i72 = i71;
                            j12 = jV2;
                            if (k15.f1638a[i69 + i72] != -1) {
                                long jC3 = iE8 == 0 ? k15.C() : k15.G();
                                if (jC3 == 0) {
                                    j14 = -9223372036854775807L;
                                    j13 = jC2;
                                    break;
                                }
                                int i73 = d0.f1720a;
                                j13 = jC2;
                                jV = d0.V(jC3, 1000000L, j13, RoundingMode.DOWN);
                            } else {
                                i71 = i72 + 1;
                                jV2 = j12;
                            }
                        } else {
                            j12 = jV2;
                            j13 = jC2;
                            k15.O(i70);
                        }
                        j14 = jV;
                        break;
                    }
                    int iH2 = k15.H();
                    int i74 = 3;
                    char[] cArr = {(char) (((iH2 >> 10) & 31) + 96), (char) (((iH2 >> 5) & 31) + 96), (char) ((iH2 & 31) + 96)};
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
                    D3.d.b bVarC5 = aVarB4.c(Atom.TYPE_stsd);
                    if (bVarC5 == null) {
                        C1005x.g("Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
                        i11 = i63;
                        lVar = null;
                        i12 = 16;
                    } else {
                        K k16 = bVarC5.f2551b;
                        k16.N(12);
                        int iM9 = k16.m();
                        g gVar = new g(iM9);
                        int i76 = 0;
                        while (i76 < iM9) {
                            int i77 = k16.f1639b;
                            int iM10 = k16.m();
                            int i78 = iM9;
                            long j32 = j14;
                            q.a("childAtomSize must be positive", iM10 > 0 ? i64 : i65);
                            int iM11 = k16.m();
                            if (iM11 == 1635148593 || iM11 == 1635148595 || iM11 == 1701733238 || iM11 == 1831958048 || iM11 == 1836070006 || iM11 == 1752589105 || iM11 == 1751479857 || iM11 == 1987470129 || iM11 == 1987471665 || iM11 == 1932670515 || iM11 == 1211250227 || iM11 == 1748121139 || iM11 == 1987063864 || iM11 == 1987063865 || iM11 == 1635135537 || iM11 == 1685479798 || iM11 == 1685479729 || iM11 == 1685481573 || iM11 == 1685481521 || iM11 == 1634760241 || iM11 == 1684108849) {
                                k(k16, iM11, i77, iM10, iM4, str, c11, c7053p, gVar, i76);
                                k10 = k16;
                            } else if (iM11 == 1836069985 || iM11 == 1701733217 || iM11 == 1633889587 || iM11 == 1700998451 || iM11 == 1633889588 || iM11 == 1835823201 || iM11 == 1685353315 || iM11 == 1685353317 || iM11 == 1685353320 || iM11 == 1685353324 || iM11 == 1685353336 || iM11 == 1935764850 || iM11 == 1935767394 || iM11 == 1819304813 || iM11 == 1936684916 || iM11 == 1953984371 || iM11 == 778924082 || iM11 == 778924083 || iM11 == 1835557169 || iM11 == 1835560241 || iM11 == 1634492771 || iM11 == 1634492791 || iM11 == 1970037111 || iM11 == 1332770163 || iM11 == 1716281667 || iM11 == 1767992678 || iM11 == 1768973165 || iM11 == 1718641517) {
                                b(k16, iM11, i77, iM10, iM4, str, z11, c7053p, gVar, i76);
                                c11 = c11;
                                k10 = k16;
                            } else if (iM11 == 1414810956 || iM11 == 1954034535 || iM11 == 2004251764 || iM11 == 1937010800 || iM11 == 1664495672 || iM11 == 1836070003) {
                                k16.N(i77 + 16);
                                String str3 = MimeTypes.APPLICATION_TTML;
                                if (iM11 == 1414810956) {
                                    k16 = k16;
                                    i76 = i76;
                                    b10 = b10;
                                    i63 = i63;
                                    j15 = Long.MAX_VALUE;
                                    l0VarE = null;
                                } else if (iM11 == 1954034535) {
                                    int i79 = iM10 - 16;
                                    byte[] bArr = new byte[i79];
                                    k16.k(bArr, i65, i79);
                                    l0VarE = E.E(bArr);
                                    str3 = MimeTypes.APPLICATION_TX3G;
                                    k16 = k16;
                                    i76 = i76;
                                    b10 = b10;
                                    i63 = i63;
                                    j15 = Long.MAX_VALUE;
                                } else {
                                    if (iM11 == 2004251764) {
                                        str3 = MimeTypes.APPLICATION_MP4VTT;
                                    } else {
                                        if (iM11 == 1937010800) {
                                            j15 = 0;
                                            l0VarE = null;
                                        } else if (iM11 == 1664495672) {
                                            gVar.f75897d = i64;
                                            str3 = MimeTypes.APPLICATION_MP4CEA608;
                                        } else {
                                            if (iM11 != 1836070003) {
                                                throw new IllegalStateException();
                                            }
                                            int i80 = k16.f1639b;
                                            k16.O(4);
                                            if (k16.m() == 1702061171) {
                                                byte[] bArr2 = c(i80, k16).f75887b;
                                                if (bArr2 == null || bArr2.length != 64) {
                                                    k16 = k16;
                                                    i76 = i76;
                                                    b10 = b10;
                                                    i63 = i63;
                                                } else {
                                                    m.y(bArr2.length == 64);
                                                    ArrayList arrayList5 = new ArrayList(16);
                                                    int i81 = 0;
                                                    while (i81 < bArr2.length - 3) {
                                                        byte[] bArr3 = bArr2;
                                                        int i82 = i81;
                                                        int i83 = i76;
                                                        int iK1 = Yf.b.k1(bArr2[i81], bArr3[i81 + 1], bArr3[i81 + 2], bArr3[i82 + 3]);
                                                        int i84 = (iK1 >> 16) & 255;
                                                        int i85 = ((iK1 >> 8) & 255) - 128;
                                                        int i86 = (iK1 & 255) - 128;
                                                        arrayList5.add(String.format("%06x", Integer.valueOf(d0.j(F.a(i86, 17790, 10000, i84), 0, 255) | (d0.j(F.a(i85, 14075, 10000, i84), 0, 255) << 16) | (d0.j((i84 - ((i86 * 3455) / 10000)) - ((i85 * 7169) / 10000), 0, 255) << 8))));
                                                        i81 = i82 + 4;
                                                        bArr2 = bArr3;
                                                        i76 = i83;
                                                        b10 = b10;
                                                        i63 = i63;
                                                    }
                                                    i76 = i76;
                                                    b10 = b10;
                                                    i63 = i63;
                                                    StringBuilder sbD = A.e.d("size: ", sX, "x", sX2, "\npalette: ");
                                                    Tf.f fVar = new Tf.f(", ");
                                                    Iterator it = arrayList5.iterator();
                                                    StringBuilder sb2 = new StringBuilder();
                                                    fVar.a(sb2, it);
                                                    sbD.append(sb2.toString());
                                                    sbD.append("\n");
                                                    String string = sbD.toString();
                                                    int i87 = d0.f1720a;
                                                    l0 l0VarE2 = E.E(string.getBytes(StandardCharsets.UTF_8));
                                                    str3 = MimeTypes.APPLICATION_VOBSUB;
                                                    l0VarE = l0VarE2;
                                                }
                                            } else {
                                                i76 = i76;
                                                b10 = b10;
                                                i63 = i63;
                                                l0VarE = null;
                                                str3 = null;
                                            }
                                            j15 = Long.MAX_VALUE;
                                        }
                                        str = str;
                                        i77 = i77;
                                        c11 = c11;
                                        k10 = k16;
                                    }
                                    j15 = Long.MAX_VALUE;
                                    l0VarE = null;
                                }
                                if (str3 != null) {
                                    r.a aVar3 = new r.a();
                                    aVar3.f86947a = Integer.toString(iM4);
                                    aVar3.f86959n = A.n(str3);
                                    aVar3.f86950d = str;
                                    aVar3.f86964s = j15;
                                    aVar3.f86962q = l0VarE;
                                    gVar.f75895b = new r(aVar3);
                                }
                                str = str;
                                i77 = i77;
                                c11 = c11;
                                k10 = k16;
                            } else {
                                if (iM11 == 1835365492) {
                                    k16.N(i77 + 16);
                                    if (iM11 == 1835365492) {
                                        k16.v();
                                        String strV = k16.v();
                                        if (strV != null) {
                                            r.a aVar4 = new r.a();
                                            aVar4.f86947a = Integer.toString(iM4);
                                            aVar4.f86959n = A.n(strV);
                                            gVar.f75895b = new r(aVar4);
                                        }
                                    }
                                } else if (iM11 == 1667329389) {
                                    r.a aVar5 = new r.a();
                                    aVar5.f86947a = Integer.toString(iM4);
                                    aVar5.f86959n = A.n(MimeTypes.APPLICATION_CAMERA_MOTION);
                                    gVar.f75895b = new r(aVar5);
                                }
                                str = str;
                                k10 = k16;
                                i76 = i76;
                                b10 = b10;
                                i63 = i63;
                                i77 = i77;
                                c11 = c11;
                            }
                            k10.N(i77 + iM10);
                            i76++;
                            gVar = gVar;
                            c11 = c11;
                            iM9 = i78;
                            j14 = j32;
                            b10 = b10;
                            i63 = i63;
                            i64 = 1;
                            i65 = 0;
                            k16 = k10;
                            str = str;
                        }
                        long j33 = j14;
                        g gVar2 = gVar;
                        byte b13 = b10;
                        i11 = i63;
                        i12 = 16;
                        if (!z10 && (aVarB = aVar2.b(Atom.TYPE_edts)) != null) {
                            D3.d.b bVarC6 = aVarB.c(Atom.TYPE_elst);
                            if (bVarC6 == null) {
                                pairCreate = null;
                            } else {
                                K k17 = bVarC6.f2551b;
                                k17.N(8);
                                int iE9 = e(k17.m());
                                int iE10 = k17.E();
                                long[] jArr17 = new long[iE10];
                                long[] jArr18 = new long[iE10];
                                for (int i88 = 0; i88 < iE10; i88++) {
                                    jArr17[i88] = iE9 == 1 ? k17.G() : k17.C();
                                    jArr18[i88] = iE9 == 1 ? k17.u() : k17.m();
                                    if (k17.x() != 1) {
                                        throw new IllegalArgumentException("Unsupported media rate.");
                                    }
                                    k17.O(2);
                                }
                                pairCreate = Pair.create(jArr17, jArr18);
                            }
                            if (pairCreate != null) {
                                long[] jArr19 = (long[]) pairCreate.first;
                                jArr2 = (long[]) pairCreate.second;
                                jArr = jArr19;
                            }
                            rVar = gVar2.f75895b;
                            if (rVar == null) {
                                lVar = null;
                            } else {
                                if (iH != 0) {
                                    cVar = new D3.c(iH);
                                    r.a aVarA = rVar.a();
                                    zVar2 = gVar2.f75895b.l;
                                    if (zVar2 != null) {
                                        zVar3 = zVar2.a(cVar);
                                    } else {
                                        zVar3 = new z(cVar);
                                    }
                                    aVarA.f86957k = zVar3;
                                    rVar = new r(aVarA);
                                }
                                lVar = new l(iM4, b13, j13, j11, j12, j33, rVar, gVar2.f75897d, gVar2.f75894a, gVar2.f75896c, jArr, jArr2);
                            }
                        }
                        jArr = null;
                        jArr2 = null;
                        rVar = gVar2.f75895b;
                        if (rVar == null) {
                            lVar = null;
                        } else {
                            if (iH != 0) {
                                cVar = new D3.c(iH);
                                r.a aVarA2 = rVar.a();
                                zVar2 = gVar2.f75895b.l;
                                if (zVar2 != null) {
                                    zVar3 = zVar2.a(cVar);
                                } else {
                                    zVar3 = new z(cVar);
                                }
                                aVarA2.f86957k = zVar3;
                                rVar = new r(aVarA2);
                            }
                            lVar = new l(iM4, b13, j13, j11, j12, j33, rVar, gVar2.f75897d, gVar2.f75894a, gVar2.f75896c, jArr, jArr2);
                        }
                    }
                }
                l lVarA = (l) eVar.apply(lVar);
                if (lVarA == null) {
                    arrayList3 = arrayList3;
                    i28 = 4;
                    b11 = -1;
                } else {
                    D3.d.a aVarB5 = aVar2.b(Atom.TYPE_mdia);
                    aVarB5.getClass();
                    D3.d.a aVarB6 = aVarB5.b(Atom.TYPE_minf);
                    aVarB6.getClass();
                    D3.d.a aVarB7 = aVarB6.b(Atom.TYPE_stbl);
                    aVarB7.getClass();
                    D3.d.b bVarC7 = aVarB7.c(Atom.TYPE_stsz);
                    r rVar4 = lVarA.f76026g;
                    if (bVarC7 != null) {
                        iVar = new h(bVarC7, rVar4);
                    } else {
                        D3.d.b bVarC8 = aVarB7.c(Atom.TYPE_stz2);
                        if (bVarC8 == null) {
                            throw B.a(null, "Track has no sample table size information");
                        }
                        iVar = new i(bVarC8);
                    }
                    int sampleCount = iVar.getSampleCount();
                    if (sampleCount == 0) {
                        oVar2 = new o(lVarA, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0);
                        i28 = 4;
                        b11 = -1;
                    } else {
                        if (lVarA.f76021b == 2) {
                            long j34 = lVarA.f76025f;
                            if (j34 > 0) {
                                r.a aVarA3 = rVar4.a();
                                aVarA3.f86969y = sampleCount / (j34 / 1000000.0f);
                                lVarA = lVarA.a(new r(aVarA3));
                            }
                        }
                        D3.d.b bVarC9 = aVarB7.c(Atom.TYPE_stco);
                        if (bVarC9 == null) {
                            bVarC9 = aVarB7.c(Atom.TYPE_co64);
                            bVarC9.getClass();
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        D3.d.b bVarC10 = aVarB7.c(Atom.TYPE_stsc);
                        bVarC10.getClass();
                        D3.d.b bVarC11 = aVarB7.c(Atom.TYPE_stts);
                        bVarC11.getClass();
                        D3.d.b bVarC12 = aVarB7.c(Atom.TYPE_stss);
                        K k18 = bVarC12 != null ? bVarC12.f2551b : null;
                        D3.d.b bVarC13 = aVarB7.c(Atom.TYPE_ctts);
                        K k19 = bVarC13 != null ? bVarC13.f2551b : null;
                        C0827b c0827b = new C0827b(bVarC10.f2551b, bVarC9.f2551b, z13);
                        K k20 = bVarC11.f2551b;
                        k20.N(12);
                        int iE11 = k20.E() - 1;
                        int iE12 = k20.E();
                        int iE13 = k20.E();
                        if (k19 != null) {
                            k19.N(12);
                            iE = k19.E();
                        } else {
                            iE = 0;
                        }
                        if (k18 != null) {
                            k18.N(12);
                            iE2 = k18.E();
                            if (iE2 > 0) {
                                iE3 = k18.E() - 1;
                            } else {
                                k18 = null;
                            }
                            iA = iVar.a();
                            rVar2 = lVarA.f76026g;
                            k11 = k19;
                            String str4 = rVar2.f86915o;
                            if (iA == -1 && ((MimeTypes.AUDIO_RAW.equals(str4) || MimeTypes.AUDIO_MLAW.equals(str4) || MimeTypes.AUDIO_ALAW.equals(str4)) && iE11 == 0 && iE == 0 && iE2 == 0)) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            arrayList = new ArrayList();
                            if (k18 == null) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (z14) {
                                i50 = c0827b.f75877a;
                                jArr16 = new long[i50];
                                iArr13 = new int[i50];
                                while (c0827b.a()) {
                                    int i89 = c0827b.f75878b;
                                    jArr16[i89] = c0827b.f75880d;
                                    iArr13[i89] = c0827b.f75879c;
                                }
                                j27 = iE13;
                                i51 = C.ROLE_FLAG_EASY_TO_READ / iA;
                                iG = 0;
                                for (i52 = 0; i52 < i50; i52++) {
                                    iG += d0.g(iArr13[i52], i51);
                                }
                                jArr6 = new long[iG];
                                iArr3 = new int[iG];
                                jArr5 = new long[iG];
                                iArr2 = new int[iG];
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
                                        int i94 = iA * iMin;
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
                                i21 = iG;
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
                                eVar2 = iVar;
                                if (z12) {
                                    jArr4 = new long[0];
                                } else {
                                    jArr4 = new long[sampleCount];
                                }
                                int i97 = iE2;
                                if (z12) {
                                    iArrCopyOf = new int[0];
                                } else {
                                    iArrCopyOf = new int[sampleCount];
                                }
                                int i98 = iE3;
                                k12 = k18;
                                iE4 = i98;
                                i13 = i97;
                                j16 = 0;
                                j17 = 0;
                                j18 = 0;
                                i14 = 0;
                                iM = 0;
                                i15 = 0;
                                iE5 = 0;
                                i16 = iE;
                                i17 = 0;
                                while (true) {
                                    if (i17 < sampleCount) {
                                        int[] iArr14 = iArr;
                                        i18 = iE11;
                                        i19 = iE12;
                                        jArr5 = jArr4;
                                        iArr2 = iArrCopyOf;
                                        jArr6 = jArr3;
                                        i20 = i15;
                                        iArr3 = iArr14;
                                        break;
                                    }
                                    i22 = i15;
                                    zA = true;
                                    while (i22 == 0) {
                                        zA = c0827b.a();
                                        if (zA) {
                                            break;
                                        }
                                        int i99 = iE11;
                                        long j36 = c0827b.f75880d;
                                        i22 = c0827b.f75879c;
                                        j18 = j36;
                                        iE11 = i99;
                                        iE12 = iE12;
                                        sampleCount = sampleCount;
                                    }
                                    i23 = sampleCount;
                                    i18 = iE11;
                                    i19 = iE12;
                                    if (!zA) {
                                        C1005x.g("Unexpected end of chunk data");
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
                                    if (k11 != null) {
                                        while (iE5 == 0 && i16 > 0) {
                                            iE5 = k11.E();
                                            iM = k11.m();
                                            i16--;
                                        }
                                        iE5--;
                                    }
                                    nextSampleSize = eVar2.readNextSampleSize();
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
                                        jArr4[i17] = j16 + ((long) iM);
                                        if (k12 == null) {
                                            i25 = 1;
                                        } else {
                                            i25 = 0;
                                        }
                                        iArrCopyOf[i17] = i25;
                                        if (i17 == iE4) {
                                            iArrCopyOf[i17] = 1;
                                            arrayList.add(Integer.valueOf(i17));
                                        }
                                    }
                                    if (k12 == null && i17 == iE4) {
                                        i13--;
                                        if (i13 > 0) {
                                            iE4 = k12.E() - 1;
                                        }
                                    }
                                    j16 += (long) iE13;
                                    iE6 = i19 - 1;
                                    if (iE6 == 0 || i18 <= 0) {
                                        iM2 = iE13;
                                        i24 = i18;
                                    } else {
                                        iE6 = k20.E();
                                        iM2 = k20.m();
                                        i24 = i18 - 1;
                                    }
                                    j18 += j37;
                                    i15 = i22 - 1;
                                    i17++;
                                    iE12 = iE6;
                                    iE11 = i24;
                                    sampleCount = i23;
                                    iE13 = iM2;
                                    iArr = iArr4;
                                }
                                long j38 = j16 + ((long) iM);
                                if (k11 != null) {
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
                                    if (k11.E() != 0) {
                                        z16 = false;
                                        b11 = -1;
                                        break;
                                    }
                                    k11.m();
                                    i16--;
                                }
                                if (i13 == 0 || i19 != 0 || i20 != 0 || i18 != 0 || iE5 != 0 || !z16) {
                                    StringBuilder sb3 = new StringBuilder("Inconsistent stbl box for track ");
                                    C1283d.f(sb3, lVarA.f76020a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                    C1283d.f(sb3, i19, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                    sb3.append(i18);
                                    sb3.append(", remainingSamplesAtTimestampOffset ");
                                    sb3.append(iE5);
                                    if (z16) {
                                        str2 = "";
                                    } else {
                                        str2 = ", ctts invalid";
                                    }
                                    sb3.append(str2);
                                    C1005x.g(sb3.toString());
                                }
                                i21 = sampleCount;
                                j19 = j38;
                                j20 = j17;
                            }
                            j21 = lVarA.f76025f;
                            if (j21 > 0) {
                                jV7 = d0.V(j20 * 8, 1000000L, j21, RoundingMode.HALF_DOWN);
                                if (jV7 > 0 && jV7 < 2147483647L) {
                                    r.a aVarA4 = rVar2.a();
                                    aVarA4.f86954h = (int) jV7;
                                    lVarA = lVarA.a(aVarA4.a());
                                }
                            }
                            RoundingMode roundingMode = RoundingMode.DOWN;
                            jV3 = d0.V(j19, 1000000L, lVarA.f76022c, roundingMode);
                            iArrN1 = Yf.b.n1(arrayList);
                            j22 = lVarA.f76022c;
                            jArr7 = lVarA.f76028i;
                            if (jArr7 == null) {
                                if (!z12) {
                                    d0.U(jArr5, j22);
                                }
                                oVar3 = new o(lVarA, jArr6, iArr3, i14, jArr5, iArr2, iArrN1, z15, jV3, i21);
                            } else {
                                jArr8 = jArr6;
                                iArr5 = iArr3;
                                jArr9 = jArr5;
                                iArr6 = iArr2;
                                i26 = i14;
                                jArr10 = lVarA.f76029j;
                                if (z12) {
                                    jArr10.getClass();
                                    if (jArr7.length == 1 || jArr7[0] != 0) {
                                        for (i49 = 0; i49 < jArr7.length; i49++) {
                                            if (jArr10[i49] != -1) {
                                                j29 += jArr7[i49];
                                            }
                                        }
                                        jV6 = d0.V(j29, 1000000L, lVarA.f76023d, RoundingMode.DOWN);
                                    } else {
                                        jV6 = d0.V(j19 - jArr10[0], 1000000L, lVarA.f76022c, roundingMode);
                                    }
                                    oVar3 = new o(lVarA, jArr8, iArr5, i26, jArr9, iArr6, iArrN1, z15, jV6, i21);
                                } else {
                                    jArr11 = jArr9;
                                    length = jArr7.length;
                                    i27 = lVarA.f76021b;
                                    rVar3 = lVarA.f76026g;
                                    if (length == 1 || i27 != 1 || jArr11.length < 2) {
                                        j23 = -1;
                                        i28 = 4;
                                    } else {
                                        jArr10.getClass();
                                        long j39 = jArr10[0];
                                        j23 = -1;
                                        long jV8 = j39 + d0.V(jArr7[0], lVarA.f76022c, lVarA.f76023d, roundingMode);
                                        int length2 = jArr11.length - 1;
                                        i28 = 4;
                                        if (jArr11[0] <= j39 && j39 < jArr11[d0.j(4, 0, length2)] && jArr11[d0.j(jArr11.length + (-4), 0, length2)] < jV8 && jV8 <= j19 + 2) {
                                            long jMax = Math.max(0L, j19 - jV8);
                                            long jV9 = d0.V(j39 - jArr11[0], rVar3.f86886H, lVarA.f76022c, roundingMode);
                                            long jV10 = d0.V(jMax, rVar3.f86886H, lVarA.f76022c, roundingMode);
                                            if (!(jV9 == 0 && jV10 == 0) && jV9 <= 2147483647L && jV10 <= 2147483647L) {
                                                zVar.f28140a = (int) jV9;
                                                zVar.f28141b = (int) jV10;
                                                d0.U(jArr11, j22);
                                                oVar = new o(lVarA, jArr8, iArr5, i26, jArr11, iArr6, iArrN1, z15, d0.V(jArr7[0], 1000000L, lVarA.f76023d, roundingMode), i21);
                                            } else {
                                                jArr11 = jArr11;
                                            }
                                            oVar2 = oVar;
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
                                                jV5 = d0.V(jArr7[i32], lVarA.f76022c, lVarA.f76023d, RoundingMode.DOWN) + j26;
                                                boolean z23 = z18;
                                                iArr7[i42] = d0.f(jArr11, j26, true);
                                                iB = d0.b(jArr11, jV5, z17);
                                                i43 = iB - 1;
                                                i44 = 0;
                                                while (iB < jArr11.length) {
                                                    if (jArr11[iB] >= jV5) {
                                                        i44++;
                                                        if (i44 > rVar3.f86917q) {
                                                            break;
                                                        }
                                                    } else {
                                                        i43 = iB;
                                                    }
                                                    iB++;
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
                                                long jV11 = d0.V(j24, 1000000L, lVarA.f76023d, roundingMode2);
                                                jV4 = d0.V(jArr11[i40] - j25, 1000000L, lVarA.f76022c, roundingMode2);
                                                if (jV4 < 0) {
                                                    z21 = true;
                                                }
                                                jArr15[i36] = jV11 + jV4;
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
                                        long jV12 = d0.V(j24, 1000000L, lVarA.f76023d, RoundingMode.DOWN);
                                        if (z21) {
                                            r.a aVarA5 = rVar3.a();
                                            aVarA5.f86965t = true;
                                            lVarA = lVarA.a(aVarA5.a());
                                        }
                                        oVar2 = new o(lVarA, jArr13, iArr10, i34, jArr22, iArr11, Yf.b.n1(arrayList2), z15, jV12, jArr13.length);
                                    } else {
                                        jArr10.getClass();
                                        long j40 = jArr10[0];
                                        for (int i103 = 0; i103 < jArr11.length; i103++) {
                                            jArr11[i103] = d0.V(jArr11[i103] - j40, 1000000L, lVarA.f76022c, RoundingMode.DOWN);
                                        }
                                        oVar = new o(lVarA, jArr8, iArr5, i26, jArr11, iArr6, iArrN1, z15, d0.V(j19 - j40, 1000000L, lVarA.f76022c, RoundingMode.DOWN), i21);
                                        oVar2 = oVar;
                                    }
                                }
                            }
                            oVar2 = oVar3;
                            i28 = 4;
                        } else {
                            iE2 = 0;
                        }
                        iE3 = -1;
                        iA = iVar.a();
                        rVar2 = lVarA.f76026g;
                        k11 = k19;
                        String str5 = rVar2.f86915o;
                        if (iA == -1) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        arrayList = new ArrayList();
                        if (k18 == null) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z14) {
                            i50 = c0827b.f75877a;
                            jArr16 = new long[i50];
                            iArr13 = new int[i50];
                            while (c0827b.a()) {
                                int i810 = c0827b.f75878b;
                                jArr16[i810] = c0827b.f75880d;
                                iArr13[i810] = c0827b.f75879c;
                            }
                            j27 = iE13;
                            i51 = C.ROLE_FLAG_EASY_TO_READ / iA;
                            iG = 0;
                            while (i52 < i50) {
                                iG += d0.g(iArr13[i52], i51);
                            }
                            jArr6 = new long[iG];
                            iArr3 = new int[iG];
                            jArr5 = new long[iG];
                            iArr2 = new int[iG];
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
                                    int i914 = iA * iMin2;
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
                            i21 = iG;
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
                            eVar2 = iVar;
                            if (z12) {
                                jArr4 = new long[0];
                            } else {
                                jArr4 = new long[sampleCount];
                            }
                            int i917 = iE2;
                            if (z12) {
                                iArrCopyOf = new int[0];
                            } else {
                                iArrCopyOf = new int[sampleCount];
                            }
                            int i918 = iE3;
                            k12 = k18;
                            iE4 = i918;
                            i13 = i917;
                            j16 = 0;
                            j17 = 0;
                            j18 = 0;
                            i14 = 0;
                            iM = 0;
                            i15 = 0;
                            iE5 = 0;
                            i16 = iE;
                            i17 = 0;
                            while (true) {
                                if (i17 < sampleCount) {
                                    int[] iArr15 = iArr;
                                    i18 = iE11;
                                    i19 = iE12;
                                    jArr5 = jArr4;
                                    iArr2 = iArrCopyOf;
                                    jArr6 = jArr3;
                                    i20 = i15;
                                    iArr3 = iArr15;
                                    break;
                                }
                                i22 = i15;
                                zA = true;
                                while (i22 == 0) {
                                    zA = c0827b.a();
                                    if (zA) {
                                        break;
                                        break;
                                    }
                                    int i919 = iE11;
                                    long j311 = c0827b.f75880d;
                                    i22 = c0827b.f75879c;
                                    j18 = j311;
                                    iE11 = i919;
                                    iE12 = iE12;
                                    sampleCount = sampleCount;
                                }
                                i23 = sampleCount;
                                i18 = iE11;
                                i19 = iE12;
                                if (!zA) {
                                    C1005x.g("Unexpected end of chunk data");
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
                                if (k11 != null) {
                                    while (iE5 == 0) {
                                        iE5 = k11.E();
                                        iM = k11.m();
                                        i16--;
                                    }
                                    iE5--;
                                }
                                nextSampleSize = eVar2.readNextSampleSize();
                                long j312 = nextSampleSize;
                                j17 += j312;
                                if (nextSampleSize > i14) {
                                    i14 = nextSampleSize;
                                }
                                if (z12) {
                                    jArr3[i17] = j18;
                                    iArr[i17] = nextSampleSize;
                                    iArr4 = iArr;
                                    jArr4[i17] = j16 + ((long) iM);
                                    if (k12 == null) {
                                        i25 = 1;
                                    } else {
                                        i25 = 0;
                                    }
                                    iArrCopyOf[i17] = i25;
                                    if (i17 == iE4) {
                                        iArrCopyOf[i17] = 1;
                                        arrayList.add(Integer.valueOf(i17));
                                    }
                                } else {
                                    iArr4 = iArr;
                                }
                                if (k12 == null) {
                                }
                                j16 += (long) iE13;
                                iE6 = i19 - 1;
                                if (iE6 == 0) {
                                    iM2 = iE13;
                                    i24 = i18;
                                } else {
                                    iM2 = iE13;
                                    i24 = i18;
                                }
                                j18 += j312;
                                i15 = i22 - 1;
                                i17++;
                                iE12 = iE6;
                                iE11 = i24;
                                sampleCount = i23;
                                iE13 = iM2;
                                iArr = iArr4;
                            }
                            long j313 = j16 + ((long) iM);
                            if (k11 != null) {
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
                                if (k11.E() != 0) {
                                    z16 = false;
                                    b11 = -1;
                                    break;
                                }
                                k11.m();
                                i16--;
                            }
                            if (i13 == 0) {
                                StringBuilder sb4 = new StringBuilder("Inconsistent stbl box for track ");
                                C1283d.f(sb4, lVarA.f76020a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                C1283d.f(sb4, i19, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                sb4.append(i18);
                                sb4.append(", remainingSamplesAtTimestampOffset ");
                                sb4.append(iE5);
                                if (z16) {
                                    str2 = ", ctts invalid";
                                } else {
                                    str2 = "";
                                }
                                sb4.append(str2);
                                C1005x.g(sb4.toString());
                            } else {
                                StringBuilder sb5 = new StringBuilder("Inconsistent stbl box for track ");
                                C1283d.f(sb5, lVarA.f76020a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                C1283d.f(sb5, i19, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                sb5.append(i18);
                                sb5.append(", remainingSamplesAtTimestampOffset ");
                                sb5.append(iE5);
                                if (z16) {
                                    str2 = ", ctts invalid";
                                } else {
                                    str2 = "";
                                }
                                sb5.append(str2);
                                C1005x.g(sb5.toString());
                            }
                            i21 = sampleCount;
                            j19 = j313;
                            j20 = j17;
                        }
                        j21 = lVarA.f76025f;
                        if (j21 > 0) {
                            jV7 = d0.V(j20 * 8, 1000000L, j21, RoundingMode.HALF_DOWN);
                            if (jV7 > 0) {
                                r.a aVarA6 = rVar2.a();
                                aVarA6.f86954h = (int) jV7;
                                lVarA = lVarA.a(aVarA6.a());
                            }
                        }
                        RoundingMode roundingMode3 = RoundingMode.DOWN;
                        jV3 = d0.V(j19, 1000000L, lVarA.f76022c, roundingMode3);
                        iArrN1 = Yf.b.n1(arrayList);
                        j22 = lVarA.f76022c;
                        jArr7 = lVarA.f76028i;
                        if (jArr7 == null) {
                            if (!z12) {
                                d0.U(jArr5, j22);
                            }
                            oVar3 = new o(lVarA, jArr6, iArr3, i14, jArr5, iArr2, iArrN1, z15, jV3, i21);
                        } else {
                            jArr8 = jArr6;
                            iArr5 = iArr3;
                            jArr9 = jArr5;
                            iArr6 = iArr2;
                            i26 = i14;
                            jArr10 = lVarA.f76029j;
                            if (z12) {
                                jArr10.getClass();
                                if (jArr7.length == 1) {
                                    while (i49 < jArr7.length) {
                                        if (jArr10[i49] != -1) {
                                            j29 += jArr7[i49];
                                        }
                                    }
                                    jV6 = d0.V(j29, 1000000L, lVarA.f76023d, RoundingMode.DOWN);
                                } else {
                                    while (i49 < jArr7.length) {
                                        if (jArr10[i49] != -1) {
                                            j29 += jArr7[i49];
                                        }
                                    }
                                    jV6 = d0.V(j29, 1000000L, lVarA.f76023d, RoundingMode.DOWN);
                                }
                                oVar3 = new o(lVarA, jArr8, iArr5, i26, jArr9, iArr6, iArrN1, z15, jV6, i21);
                            } else {
                                jArr11 = jArr9;
                                length = jArr7.length;
                                i27 = lVarA.f76021b;
                                rVar3 = lVarA.f76026g;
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
                                            jV5 = d0.V(jArr7[i32], lVarA.f76022c, lVarA.f76023d, RoundingMode.DOWN) + j26;
                                            boolean z25 = z18;
                                            iArr7[i42] = d0.f(jArr11, j26, true);
                                            iB = d0.b(jArr11, jV5, z17);
                                            i43 = iB - 1;
                                            i44 = 0;
                                            while (iB < jArr11.length) {
                                                if (jArr11[iB] >= jV5) {
                                                    i44++;
                                                    if (i44 > rVar3.f86917q) {
                                                        break;
                                                        break;
                                                    }
                                                } else {
                                                    i43 = iB;
                                                }
                                                iB++;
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
                                            long jV13 = d0.V(j24, 1000000L, lVarA.f76023d, roundingMode4);
                                            jV4 = d0.V(jArr11[i40] - j25, 1000000L, lVarA.f76022c, roundingMode4);
                                            if (jV4 < 0) {
                                                z21 = true;
                                            }
                                            jArr15[i36] = jV13 + jV4;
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
                                    long jV14 = d0.V(j24, 1000000L, lVarA.f76023d, RoundingMode.DOWN);
                                    if (z21) {
                                        r.a aVarA7 = rVar3.a();
                                        aVarA7.f86965t = true;
                                        lVarA = lVarA.a(aVarA7.a());
                                    }
                                    oVar2 = new o(lVarA, jArr13, iArr10, i34, jArr25, iArr11, Yf.b.n1(arrayList2), z15, jV14, jArr13.length);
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
                                            jV5 = d0.V(jArr7[i32], lVarA.f76022c, lVarA.f76023d, RoundingMode.DOWN) + j26;
                                            boolean z27 = z18;
                                            iArr7[i42] = d0.f(jArr11, j26, true);
                                            iB = d0.b(jArr11, jV5, z17);
                                            i43 = iB - 1;
                                            i44 = 0;
                                            while (iB < jArr11.length) {
                                                if (jArr11[iB] >= jV5) {
                                                    i44++;
                                                    if (i44 > rVar3.f86917q) {
                                                        break;
                                                        break;
                                                    }
                                                } else {
                                                    i43 = iB;
                                                }
                                                iB++;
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
                                            long jV15 = d0.V(j24, 1000000L, lVarA.f76023d, roundingMode5);
                                            jV4 = d0.V(jArr11[i40] - j25, 1000000L, lVarA.f76022c, roundingMode5);
                                            if (jV4 < 0) {
                                                z21 = true;
                                            }
                                            jArr15[i36] = jV15 + jV4;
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
                                    long jV16 = d0.V(j24, 1000000L, lVarA.f76023d, RoundingMode.DOWN);
                                    if (z21) {
                                        r.a aVarA8 = rVar3.a();
                                        aVarA8.f86965t = true;
                                        lVarA = lVarA.a(aVarA8.a());
                                    }
                                    oVar2 = new o(lVarA, jArr13, iArr10, i34, jArr28, iArr11, Yf.b.n1(arrayList2), z15, jV16, jArr13.length);
                                }
                                oVar2 = oVar;
                            }
                        }
                        oVar2 = oVar3;
                        i28 = 4;
                    }
                    arrayList3.add(oVar2);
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
    public static z j(D3.d.b bVar) {
        int i10;
        z zVar;
        z zVarB;
        z zVar2;
        int iB;
        char c10;
        z zVar3;
        Object objE;
        K k10 = bVar.f2551b;
        int i11 = 8;
        k10.N(8);
        z zVar4 = new z(new z.a[0]);
        while (k10.a() >= i11) {
            int i12 = k10.f1639b;
            int iM = k10.m();
            int iM2 = k10.m();
            String str = null;
            int i13 = 4;
            if (iM2 == 1835365473) {
                k10.N(i12);
                int i14 = i12 + iM;
                k10.O(i11);
                a(k10);
                while (true) {
                    int i15 = k10.f1639b;
                    if (i15 < i14) {
                        int iM3 = k10.m();
                        c10 = '\f';
                        if (k10.m() == 1768715124) {
                            k10.N(i15);
                            int i16 = i15 + iM3;
                            k10.O(i11);
                            ArrayList arrayList = new ArrayList();
                            while (true) {
                                int i17 = k10.f1639b;
                                if (i17 >= i16) {
                                    break;
                                }
                                int iM4 = k10.m() + i17;
                                int iM5 = k10.m();
                                int i18 = (iM5 >> 24) & 255;
                                if (i18 == 169 || i18 == 253) {
                                    int i19 = 16777215 & iM5;
                                    if (i19 == 6516084) {
                                        int iM6 = k10.m();
                                        if (k10.m() == 1684108385) {
                                            k10.O(8);
                                            String strW = k10.w(iM6 - 16);
                                            objE = new p274n4.e(C.LANGUAGE_UNDETERMINED, strW, strW);
                                        } else {
                                            C1005x.g("Failed to parse comment attribute: " + D3.d.a(iM5));
                                            objE = null;
                                        }
                                    } else if (i19 == 7233901 || i19 == 7631467) {
                                        objE = p394t4.f.e(iM5, k10, MetadataItem.ID_TYPE_ID3_TITLE);
                                    } else if (i19 == 6516589 || i19 == 7828084) {
                                        objE = p394t4.f.e(iM5, k10, MetadataItem.ID_TYPE_ID3_COMPOSER_NAME);
                                    } else if (i19 == 6578553) {
                                        objE = p394t4.f.e(iM5, k10, "TDRC");
                                    } else if (i19 == 4280916) {
                                        objE = p394t4.f.e(iM5, k10, MetadataItem.ID_TYPE_ID3_ARTIST_NAME);
                                    } else if (i19 == 7630703) {
                                        objE = p394t4.f.e(iM5, k10, "TSSE");
                                    } else if (i19 == 6384738) {
                                        objE = p394t4.f.e(iM5, k10, MetadataItem.ID_TYPE_ID3_ALBUM_TITLE);
                                    } else if (i19 == 7108978) {
                                        objE = p394t4.f.e(iM5, k10, "USLT");
                                    } else if (i19 == 6776174) {
                                        objE = p394t4.f.e(iM5, k10, "TCON");
                                    } else if (i19 == 6779504) {
                                        objE = p394t4.f.e(iM5, k10, "TIT1");
                                    } else if (i19 == 7173742) {
                                        objE = p394t4.f.e(iM5, k10, "MVNM");
                                    } else if (i19 == 7173737) {
                                        objE = p394t4.f.d(iM5, "MVIN", k10, true, false);
                                    } else {
                                        C1005x.b("Skipped unknown metadata entry: " + D3.d.a(iM5));
                                        k10.N(iM4);
                                        objE = null;
                                    }
                                    k10.N(iM4);
                                } else {
                                    if (iM5 == 1735291493) {
                                        try {
                                            String strA = p274n4.i.a(p394t4.f.c(k10) - 1);
                                            if (strA != null) {
                                                objE = new p274n4.m("TCON", str, E.E(strA));
                                            } else {
                                                C1005x.g("Failed to parse standard genre code");
                                                objE = str;
                                            }
                                        } catch (Throwable th2) {
                                            k10.N(iM4);
                                            throw th2;
                                        }
                                    } else if (iM5 == 1684632427) {
                                        objE = p394t4.f.b(iM5, k10, "TPOS");
                                    } else if (iM5 == 1953655662) {
                                        objE = p394t4.f.b(iM5, k10, "TRCK");
                                    } else if (iM5 == 1953329263) {
                                        objE = p394t4.f.d(iM5, "TBPM", k10, true, false);
                                    } else if (iM5 == 1668311404) {
                                        objE = p394t4.f.d(iM5, "TCMP", k10, true, true);
                                    } else if (iM5 == 1668249202) {
                                        objE = p394t4.f.a(k10);
                                    } else if (iM5 == 1631670868) {
                                        objE = p394t4.f.e(iM5, k10, "TPE2");
                                    } else if (iM5 == 1936682605) {
                                        objE = p394t4.f.e(iM5, k10, "TSOT");
                                    } else if (iM5 == 1936679276) {
                                        objE = p394t4.f.e(iM5, k10, "TSOA");
                                    } else if (iM5 == 1936679282) {
                                        objE = p394t4.f.e(iM5, k10, "TSOP");
                                    } else if (iM5 == 1936679265) {
                                        objE = p394t4.f.e(iM5, k10, "TSO2");
                                    } else if (iM5 == 1936679791) {
                                        objE = p394t4.f.e(iM5, k10, "TSOC");
                                    } else if (iM5 == 1920233063) {
                                        objE = p394t4.f.d(iM5, "ITUNESADVISORY", k10, false, false);
                                    } else if (iM5 == 1885823344) {
                                        objE = p394t4.f.d(iM5, "ITUNESGAPLESS", k10, false, true);
                                    } else if (iM5 == 1936683886) {
                                        objE = p394t4.f.e(iM5, k10, "TVSHOWSORT");
                                    } else if (iM5 == 1953919848) {
                                        objE = p394t4.f.e(iM5, k10, "TVSHOW");
                                    } else if (iM5 == 757935405) {
                                        String strW2 = str;
                                        String strW3 = strW2;
                                        int i20 = -1;
                                        int i21 = -1;
                                        while (true) {
                                            int i22 = k10.f1639b;
                                            if (i22 >= iM4) {
                                                break;
                                            }
                                            int iM7 = k10.m();
                                            int iM8 = k10.m();
                                            k10.O(i13);
                                            if (iM8 == 1835360622) {
                                                strW2 = k10.w(iM7 - 12);
                                            } else if (iM8 == 1851878757) {
                                                strW3 = k10.w(iM7 - 12);
                                            } else {
                                                if (iM8 == 1684108385) {
                                                    i20 = i22;
                                                    i21 = iM7;
                                                }
                                                k10.O(iM7 - 12);
                                            }
                                            i13 = 4;
                                        }
                                        if (strW2 == null || strW3 == null || i20 == -1) {
                                            objE = null;
                                        } else {
                                            k10.N(i20);
                                            k10.O(16);
                                            objE = new p274n4.j(strW2, strW3, k10.w(i21 - 16));
                                        }
                                        k10.N(iM4);
                                    } else {
                                        C1005x.b("Skipped unknown metadata entry: " + D3.d.a(iM5));
                                        k10.N(iM4);
                                        objE = null;
                                    }
                                    k10.N(iM4);
                                }
                                if (objE != null) {
                                    arrayList.add(objE);
                                }
                                str = null;
                                i13 = 4;
                            }
                            if (!arrayList.isEmpty()) {
                                zVar3 = new z(arrayList);
                                break;
                            }
                            break;
                        }
                        k10.N(i15 + iM3);
                        i11 = 8;
                        str = null;
                        i13 = 4;
                    } else {
                        c10 = '\f';
                    }
                    zVar3 = null;
                    break;
                }
                zVar4 = zVar4.b(zVar3);
                i10 = 8;
            } else {
                if (iM2 == 1936553057) {
                    k10.N(i12);
                    int i23 = i12 + iM;
                    k10.O(12);
                    while (true) {
                        int i24 = k10.f1639b;
                        if (i24 < i23) {
                            int iM9 = k10.m();
                            if (k10.m() == 1935766900) {
                                if (iM9 >= 16) {
                                    k10.O(4);
                                    int i25 = 0;
                                    int i26 = -1;
                                    for (int i27 = 0; i27 < 2; i27++) {
                                        int iA = k10.A();
                                        int iA2 = k10.A();
                                        if (iA == 0) {
                                            i26 = iA2;
                                        } else if (iA == 1) {
                                            i25 = iA2;
                                        }
                                    }
                                    if (i26 != 12) {
                                        if (i26 != 13) {
                                            if (i26 != 21) {
                                                iB = -2147483647;
                                            } else {
                                                i10 = 8;
                                                if (k10.a() >= 8 && k10.f1639b + 8 <= i23) {
                                                    int iM10 = k10.m();
                                                    int iM11 = k10.m();
                                                    if (iM10 >= 12 && iM11 == 1936877170) {
                                                        iB = k10.B();
                                                    }
                                                }
                                                iB = -2147483647;
                                            }
                                            if (iB == -2147483647) {
                                                zVar2 = new z(new p294o4.c(iB, i25));
                                                break;
                                            }
                                            break;
                                        }
                                        iB = 120;
                                    } else {
                                        iB = 240;
                                    }
                                    i10 = 8;
                                    if (iB == -2147483647) {
                                        zVar2 = new z(new p294o4.c(iB, i25));
                                        break;
                                    }
                                    break;
                                }
                                zVar2 = null;
                                i10 = 8;
                                break;
                            }
                            k10.N(i24 + iM9);
                        } else {
                            i10 = 8;
                        }
                        zVar2 = null;
                        break;
                    }
                    zVarB = zVar4.b(zVar2);
                } else {
                    i10 = 8;
                    if (iM2 == -1451722374) {
                        short sX = k10.x();
                        k10.O(2);
                        String strY = k10.y(sX, StandardCharsets.UTF_8);
                        int iMax = Math.max(strY.lastIndexOf(43), strY.lastIndexOf(45));
                        try {
                            zVar = new z(new D3.e(Float.parseFloat(strY.substring(0, iMax)), Float.parseFloat(strY.substring(iMax, strY.length() - 1))));
                        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                            zVar = null;
                        }
                        zVarB = zVar4.b(zVar);
                    }
                }
                zVar4 = zVarB;
            }
            k10.N(i12 + iM);
            i11 = i10;
        }
        return zVar4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void k(K k10, int i10, int i11, int i12, int i13, String str, int i14, C7053p c7053p, g gVar, int i15) throws B {
        int i16;
        String str2;
        String str3;
        int i17;
        String str4;
        int i18;
        C7053p c7053p2;
        List<byte[]> listE;
        int i19;
        int i20;
        D3.a aVarA;
        byte b10;
        int i21;
        int i22;
        int i23;
        D3.g.k kVar;
        String str5;
        ByteBuffer byteBufferOrder;
        int i24;
        int i25;
        int i26;
        int i27;
        int iG;
        int i28;
        int iF;
        int iG2;
        C7049l c7049l;
        C7049l c7049l2;
        List<byte[]> listE2;
        int i29;
        d dVar;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35 = i12;
        C7053p c7053pA = c7053p;
        int i36 = 11;
        int i37 = 7;
        k10.N(i11 + 16);
        k10.O(16);
        int iH = k10.H();
        int i38 = 5;
        int iH2 = k10.H();
        byte b11 = 3;
        k10.O(50);
        int i39 = k10.f1639b;
        int i40 = 8;
        int i41 = 4;
        int iIntValue = i10;
        if (iIntValue == 1701733238) {
            Pair<Integer, m> pairH = h(k10, i11, i35);
            if (pairH != null) {
                iIntValue = ((Integer) pairH.first).intValue();
                c7053pA = c7053pA == null ? null : c7053pA.a(((m) pairH.second).f76032b);
                if (c7053pA != null) {
                    i16 = 1;
                    for (int i42 = 0; i42 < c7053pA.f86823d; i42++) {
                        C7053p.b bVar = c7053pA.f86820a[i42];
                        boolean zEquals = C7048k.f86768e.equals(bVar.f86825b);
                        m mVar = (m) pairH.second;
                        boolean z10 = mVar.f76031a;
                        boolean zEquals2 = Arrays.equals(mVar.f76033c.f27996b, new byte[16]);
                        byte[] bArr = bVar.f86828e;
                        boolean z11 = bArr != null;
                        if (zEquals && z10 && z11 && zEquals2) {
                            System.arraycopy(p394t4.i.b(bArr), 0, ((m) pairH.second).f76033c.f27996b, 0, 16);
                            break;
                        }
                    }
                } else {
                    i16 = 1;
                }
                gVar.f75894a[i15] = (m) pairH.second;
            } else {
                i16 = 1;
            }
            k10.N(i39);
        } else {
            i16 = 1;
        }
        String str6 = MimeTypes.VIDEO_H263;
        String str7 = iIntValue == 1831958048 ? MimeTypes.VIDEO_MPEG : iIntValue == 1211250227 ? MimeTypes.VIDEO_H263 : null;
        int i43 = i39;
        int iG3 = 8;
        int i44 = 8;
        List<byte[]> listG = null;
        ByteBuffer byteBuffer = null;
        D3.a aVar = null;
        String string = null;
        byte[] bArrCopyOfRange = null;
        int i45 = -1;
        int i46 = -1;
        int i47 = -1;
        int i48 = -1;
        int i49 = -1;
        int iF2 = -1;
        int i50 = -1;
        int iG4 = -1;
        a aVar2 = null;
        c cVar = null;
        D3.g.k kVar2 = null;
        float fE = 1.0f;
        boolean z12 = false;
        while (i43 - i11 < i35) {
            k10.N(i43);
            int i51 = k10.f1639b;
            String str8 = str6;
            int iM = k10.m();
            z12 = z12;
            if (iM == 0 && k10.f1639b - i11 == i35) {
                break;
            }
            q.a("childAtomSize must be positive", iM > 0 ? i16 : 0);
            int iM2 = k10.m();
            int i52 = i43;
            if (iM2 == 1635148611) {
                q.a(null, str7 == null ? i16 : 0);
                k10.N(i51 + 8);
                C2796d c2796dA = C2796d.a(k10);
                gVar.f75896c = c2796dA.f28042b;
                if (!z12) {
                    fE = c2796dA.f28051k;
                }
                ArrayList arrayList = c2796dA.f28041a;
                String str9 = c2796dA.l;
                int i53 = c2796dA.f28050j;
                int i54 = c2796dA.f28047g;
                int i55 = c2796dA.f28048h;
                int i56 = c2796dA.f28049i;
                int i57 = c2796dA.f28045e;
                int i58 = c2796dA.f28046f;
                iG3 = i57;
                c7053p2 = c7053pA;
                i19 = iH2;
                i20 = iH;
                aVarA = aVar;
                i23 = i40;
                i22 = i16;
                str4 = MimeTypes.VIDEO_H264;
                i17 = i55;
                iG4 = i56;
                kVar = kVar2;
                listE = arrayList;
                string = str9;
                i46 = i53;
                iF2 = i54;
                b10 = b11;
                z12 = z12;
                i18 = i58;
            } else {
                byteBuffer = byteBuffer;
                if (iM2 == 1752589123) {
                    q.a(null, str7 == null ? i16 : 0);
                    k10.N(i51 + 8);
                    Z3.A a10 = Z3.A.a(k10, false, null);
                    gVar.f75896c = a10.f27943b;
                    if (!z12) {
                        fE = a10.l;
                    }
                    int i59 = a10.f27952k;
                    if (i59 != -1) {
                        i45 = i59;
                    }
                    List<byte[]> list = a10.f27942a;
                    int i60 = a10.f27953m;
                    int i61 = a10.f27944c;
                    String str10 = a10.f27954n;
                    int i62 = a10.f27945d;
                    int i63 = a10.f27946e;
                    int i64 = a10.f27949h;
                    int i65 = a10.f27950i;
                    int i66 = a10.f27951j;
                    int i67 = a10.f27947f;
                    int i68 = a10.f27948g;
                    D3.g.k kVar3 = a10.f27955o;
                    c7053p2 = c7053pA;
                    listE = list;
                    i19 = iH2;
                    i20 = iH;
                    str4 = MimeTypes.VIDEO_H265;
                    aVarA = aVar;
                    b10 = b11;
                    i23 = i40;
                    i22 = i16;
                    i17 = i65;
                    iG4 = i66;
                    iG3 = i67;
                    i48 = i62;
                    i49 = i63;
                    iF2 = i64;
                    i18 = i68;
                    i47 = i61;
                    i46 = i60;
                    kVar = kVar3;
                    string = str10;
                } else {
                    if (iM2 == 1818785347) {
                        q.a("lhvC must follow hvcC atom", MimeTypes.VIDEO_H265.equals(str7));
                        D3.g.k kVar4 = kVar2;
                        q.a("must have at least two layers", (kVar4 == null || kVar4.f2599a.size() < 2) ? 0 : i16);
                        k10.N(i51 + 8);
                        kVar4.getClass();
                        Z3.A a11 = Z3.A.a(k10, i16, kVar4);
                        q.a("nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms", gVar.f75896c == a11.f27943b);
                        int i69 = a11.f27949h;
                        int i70 = iF2;
                        if (i69 != -1) {
                            q.a("colorSpace must be the same for both views", i70 == i69);
                        }
                        int i71 = a11.f27950i;
                        int i72 = i50;
                        if (i71 != -1) {
                            q.a("colorRange must be the same for both views", i72 == i71);
                        }
                        int i73 = a11.f27951j;
                        if (i73 != -1) {
                            int i74 = iG4;
                            i34 = i74;
                            q.a("colorTransfer must be the same for both views", i74 == i73);
                        } else {
                            i34 = iG4;
                        }
                        int i75 = iG3;
                        q.a("bitdepthLuma must be the same for both views", i75 == a11.f27947f);
                        int i76 = i44;
                        q.a("bitdepthChroma must be the same for both views", i76 == a11.f27948g);
                        if (listG != null) {
                            E.b bVar2 = E.f22670b;
                            E.a aVar3 = new E.a();
                            aVar3.e(listG);
                            aVar3.e(a11.f27942a);
                            listG = aVar3.g();
                        } else {
                            q.a("initializationData must be already set from hvcC atom", false);
                        }
                        str5 = "video/mv-hevc";
                        c7053p2 = c7053pA;
                        listE = listG;
                        i19 = iH2;
                        i17 = i72;
                        i20 = iH;
                        aVarA = aVar;
                        b10 = b11;
                        i23 = i40;
                        iG4 = i34;
                        iG3 = i75;
                        i22 = 1;
                        string = a11.f27954n;
                        kVar = kVar4;
                        iF2 = i70;
                        i18 = i76;
                    } else {
                        int i77 = iF2;
                        i17 = i50;
                        D3.g.k kVar5 = kVar2;
                        str4 = str7;
                        int i78 = iG4;
                        int i79 = iG3;
                        i18 = i44;
                        c7053p2 = c7053pA;
                        listE = listG;
                        if (iM2 == 1987470147) {
                            q.a(null, str4 == null);
                            k10.N(i51 + 8);
                            try {
                                if (k10.m() != 0) {
                                    throw B.a(null, "Unsupported VVC version");
                                }
                                int iA = k10.A();
                                int i80 = (iA >> 1) & 3;
                                boolean z13 = (iA & 1) != 0;
                                int i81 = i80 + 1;
                                String str11 = "L";
                                if (z13) {
                                    k10.O(1);
                                    int iA2 = (k10.A() >> 4) & 7;
                                    int iA3 = (k10.A() >> 5) & 7;
                                    int iA4 = k10.A() & 63;
                                    int iA5 = k10.A();
                                    int i82 = (iA5 >> 1) & 127;
                                    str11 = (iA5 & 1) != 0 ? "H" : "L";
                                    int iA6 = k10.A();
                                    k10.O(iA4);
                                    if (iA2 > 1) {
                                        int iA7 = k10.A();
                                        int i83 = 1;
                                        int i84 = 0;
                                        while (i84 < iA2 - 1) {
                                            if (((iA7 >> (7 - i84)) & 1) != 0) {
                                                i33 = i83;
                                                k10.O(i33);
                                            } else {
                                                i33 = i83;
                                            }
                                            i84 += i33;
                                            i83 = i33;
                                        }
                                    }
                                    k10.O(k10.A() * 4);
                                    k10.O(6);
                                    i31 = iA6;
                                    i30 = i82;
                                    str11 = str11;
                                    i32 = iA3;
                                } else {
                                    i30 = 0;
                                    i31 = 0;
                                    i32 = 0;
                                }
                                int iA8 = k10.A();
                                float f10 = fE;
                                int i85 = k10.f1639b;
                                i19 = iH2;
                                i20 = iH;
                                int i86 = 0;
                                int i87 = 0;
                                while (i86 < iA8) {
                                    int i88 = i86;
                                    int iA9 = k10.A() & 31;
                                    D3.a aVar4 = aVar;
                                    int iH3 = (iA9 == 13 || iA9 == 12) ? 1 : k10.H();
                                    int i89 = 0;
                                    while (i89 < iH3) {
                                        int i90 = iH3;
                                        int iH4 = k10.H();
                                        i87 = iH4 + 4 + i87;
                                        k10.O(iH4);
                                        i89++;
                                        iH3 = i90;
                                    }
                                    i86 = i88 + 1;
                                    aVar = aVar4;
                                }
                                aVarA = aVar;
                                k10.N(i85);
                                byte[] bArr2 = new byte[i87];
                                int i91 = 0;
                                int i92 = 0;
                                while (i91 < iA8) {
                                    int iA10 = k10.A() & 31;
                                    int i93 = iA8;
                                    int iH5 = (iA10 == 13 || iA10 == 12) ? 1 : k10.H();
                                    int i94 = 0;
                                    while (i94 < iH5) {
                                        int i95 = iH5;
                                        int iH6 = k10.H();
                                        int i96 = i94;
                                        int i97 = i41;
                                        System.arraycopy(D3.g.f2557a, 0, bArr2, i92, i97);
                                        int i98 = i92 + i97;
                                        k10.k(bArr2, i98, iH6);
                                        i92 = i98 + iH6;
                                        i94 = i96 + 1;
                                        iH5 = i95;
                                        i91 = i91;
                                        i78 = i78;
                                        i41 = 4;
                                    }
                                    i91++;
                                    iA8 = i93;
                                    i41 = 4;
                                }
                                int i99 = i78;
                                Locale locale = Locale.US;
                                String str12 = "vvc1." + i30 + "." + str11 + i31;
                                l0 l0VarE = E.E(bArr2);
                                iG3 = i32 + 8;
                                gVar.f75896c = i81;
                                z12 = z12;
                                string = str12;
                                str4 = "video/vvc";
                                listE = l0VarE;
                                kVar = kVar5;
                                b10 = b11;
                                i23 = i40;
                                i18 = iG3;
                                fE = f10;
                                iG4 = i99;
                                i22 = 1;
                                i46 = 16;
                            } catch (ArrayIndexOutOfBoundsException e10) {
                                throw B.a(e10, "Error parsing VVC configuration");
                            }
                        } else {
                            i19 = iH2;
                            fE = fE;
                            i20 = iH;
                            aVarA = aVar;
                            if (iM2 == 1986361461) {
                                k10.N(i51 + 8);
                                int i100 = k10.f1639b;
                                d dVar2 = null;
                                while (i100 - i51 < iM) {
                                    k10.N(i100);
                                    int iM3 = k10.m();
                                    q.a("childAtomSize must be positive", iM3 > 0);
                                    if (k10.m() == 1702454643) {
                                        k10.N(i100 + 8);
                                        int i101 = k10.f1639b;
                                        while (true) {
                                            if (i101 - i100 >= iM3) {
                                                dVar = null;
                                                break;
                                            }
                                            k10.N(i101);
                                            int iM4 = k10.m();
                                            q.a("childAtomSize must be positive", iM4 > 0);
                                            if (k10.m() == 1937011305) {
                                                k10.O(4);
                                                int iA11 = k10.A();
                                                dVar = new d(new f((iA11 & 1) == 1, (iA11 & 2) == 2, (iA11 & 8) == i40));
                                                break;
                                            }
                                            i101 += iM4;
                                            i40 = 8;
                                        }
                                        dVar2 = dVar;
                                    }
                                    i100 += iM3;
                                    i40 = 8;
                                }
                                j jVar = dVar2 == null ? null : new j(dVar2);
                                if (jVar != null) {
                                    f fVar = jVar.f75906a.f75890a;
                                    if (kVar5 == null || kVar5.f2599a.size() < 2) {
                                        i29 = i45;
                                        i45 = i29 == -1 ? fVar.f75893c ? i38 : 4 : i29;
                                    } else {
                                        q.a("both eye views must be marked as available", fVar.f75891a && fVar.f75892b);
                                        q.a("for MV-HEVC, eye_views_reversed must be set to false", !fVar.f75893c);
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
                                fE = fE;
                                i22 = 1;
                                i23 = 8;
                            } else {
                                i45 = i45;
                                if (iM2 == 1685480259 || iM2 == 1685485123 || iM2 == 1685485379) {
                                    b10 = b11;
                                    i21 = i78;
                                    i22 = 1;
                                    i23 = 8;
                                    kVar = kVar5;
                                    aVarA = D3.a.a(k10);
                                } else {
                                    if (iM2 == 1987076931) {
                                        q.a(null, str4 == null);
                                        String str13 = iIntValue == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                                        k10.N(i51 + 12);
                                        byte bA = (byte) k10.A();
                                        byte bA2 = (byte) k10.A();
                                        int iA12 = k10.A();
                                        int i102 = iA12 >> 4;
                                        byte b12 = (byte) ((iA12 >> 1) & 7);
                                        if (str13.equals(MimeTypes.VIDEO_VP9)) {
                                            byte[] bArr3 = C0994l.f1775a;
                                            byte[] bArr4 = new byte[12];
                                            bArr4[0] = 1;
                                            bArr4[1] = 1;
                                            bArr4[2] = bA;
                                            bArr4[b11] = 2;
                                            bArr4[4] = 1;
                                            bArr4[i38] = bA2;
                                            bArr4[6] = b11;
                                            bArr4[i37] = 1;
                                            bArr4[8] = (byte) i102;
                                            bArr4[9] = 4;
                                            bArr4[10] = 1;
                                            bArr4[i36] = b12;
                                            listE2 = E.E(bArr4);
                                        } else {
                                            listE2 = listE;
                                        }
                                        boolean z14 = (iA12 & 1) != 0;
                                        int iA13 = k10.A();
                                        int iA14 = k10.A();
                                        iF2 = C7049l.f(iA13);
                                        int i103 = z14 ? 1 : 2;
                                        iG4 = C7049l.g(iA14);
                                        str4 = str13;
                                        i45 = i45;
                                        i17 = i103;
                                        listE = listE2;
                                        iG3 = i102;
                                        kVar = kVar5;
                                        b10 = b11;
                                        byteBuffer = byteBuffer;
                                        fE = fE;
                                        i22 = 1;
                                        i23 = 8;
                                        z12 = z12;
                                        i18 = iG3;
                                    } else if (iM2 == 1635135811) {
                                        int i104 = iM - 8;
                                        byte[] bArr5 = new byte[i104];
                                        k10.k(bArr5, 0, i104);
                                        l0 l0VarE2 = E.E(bArr5);
                                        k10.N(i51 + 8);
                                        byte[] bArr6 = k10.f1638a;
                                        I i105 = new I(bArr6, bArr6.length);
                                        i105.m(k10.f1639b * 8);
                                        i105.p(1);
                                        int iG5 = i105.g(b11);
                                        i105.o(6);
                                        boolean zF = i105.f();
                                        boolean zF2 = i105.f();
                                        int i106 = -1;
                                        if (iG5 == 2 && zF) {
                                            i24 = zF2 ? 12 : 10;
                                            i25 = zF2 ? 12 : 10;
                                        } else if (iG5 <= 2) {
                                            int i107 = zF ? 10 : 8;
                                            i25 = zF ? 10 : 8;
                                            i24 = i107;
                                        } else {
                                            i24 = -1;
                                            i25 = -1;
                                        }
                                        i105.o(13);
                                        i105.n();
                                        int iG6 = i105.g(4);
                                        if (iG6 != 1) {
                                            C1005x.f("Unsupported obu_type: " + iG6);
                                            c7049l2 = new C7049l(-1, -1, -1, i24, i25, null);
                                        } else if (i105.f()) {
                                            C1005x.f("Unsupported obu_extension_flag");
                                            c7049l2 = new C7049l(-1, -1, -1, i24, i25, null);
                                        } else {
                                            boolean zF3 = i105.f();
                                            i105.n();
                                            if (!zF3 || i105.g(8) <= 127) {
                                                int iG7 = i105.g(3);
                                                i105.n();
                                                if (i105.f()) {
                                                    C1005x.f("Unsupported reduced_still_picture_header");
                                                    c7049l2 = new C7049l(-1, -1, -1, i24, i25, null);
                                                } else if (i105.f()) {
                                                    C1005x.f("Unsupported timing_info_present_flag");
                                                    c7049l2 = new C7049l(-1, -1, -1, i24, i25, null);
                                                } else {
                                                    if (i105.f()) {
                                                        C1005x.f("Unsupported initial_display_delay_present_flag");
                                                        c7049l2 = new C7049l(-1, -1, -1, i24, i25, null);
                                                    } else {
                                                        int i108 = i38;
                                                        int iG8 = i105.g(i108);
                                                        int i109 = 0;
                                                        while (i109 <= iG8) {
                                                            i105.o(12);
                                                            if (i105.g(i108) > i37) {
                                                                i105.n();
                                                            }
                                                            i109++;
                                                            i108 = 5;
                                                            i37 = 7;
                                                        }
                                                        int iG9 = i105.g(4);
                                                        int iG10 = i105.g(4);
                                                        i105.o(iG9 + 1);
                                                        i105.o(iG10 + 1);
                                                        if (i105.f()) {
                                                            i26 = 7;
                                                            i105.o(7);
                                                        } else {
                                                            i26 = 7;
                                                        }
                                                        i105.o(i26);
                                                        boolean zF4 = i105.f();
                                                        if (zF4) {
                                                            i105.o(2);
                                                        }
                                                        if (i105.f()) {
                                                            iG = 2;
                                                            i27 = 1;
                                                        } else {
                                                            i27 = 1;
                                                            iG = i105.g(1);
                                                        }
                                                        if (iG > 0 && !i105.f()) {
                                                            i105.o(i27);
                                                        }
                                                        if (zF4) {
                                                            i28 = 3;
                                                            i105.o(3);
                                                        } else {
                                                            i28 = 3;
                                                        }
                                                        i105.o(i28);
                                                        boolean zF5 = i105.f();
                                                        if (iG7 == 2 && zF5) {
                                                            i105.n();
                                                        }
                                                        boolean z15 = iG7 != 1 && i105.f();
                                                        if (i105.f()) {
                                                            int iG11 = i105.g(8);
                                                            int iG12 = i105.g(8);
                                                            int iG13 = (!z15 && iG11 == 1 && iG12 == 13 && i105.g(8) == 0) ? 1 : i105.g(1);
                                                            iF = C7049l.f(iG11);
                                                            i106 = iG13 == 1 ? 1 : 2;
                                                            iG2 = C7049l.g(iG12);
                                                        } else {
                                                            iF = -1;
                                                            iG2 = -1;
                                                        }
                                                        c7049l = new C7049l(iF, i106, iG2, i24, i25, null);
                                                    }
                                                    int i110 = c7049l.f86781e;
                                                    int i111 = c7049l.f86782f;
                                                    int i112 = c7049l.f86777a;
                                                    int i113 = c7049l.f86778b;
                                                    iG4 = c7049l.f86779c;
                                                    i45 = i45;
                                                    str4 = MimeTypes.VIDEO_AV1;
                                                    listE = l0VarE2;
                                                    iG3 = i110;
                                                    iF2 = i112;
                                                    i17 = i113;
                                                    kVar = kVar5;
                                                    byteBuffer = byteBuffer;
                                                    fE = fE;
                                                    i22 = 1;
                                                    b10 = 3;
                                                    i23 = 8;
                                                    i37 = 7;
                                                    i38 = 5;
                                                    z12 = z12;
                                                    i18 = i111;
                                                }
                                            } else {
                                                C1005x.f("Excessive obu_size");
                                                c7049l2 = new C7049l(-1, -1, -1, i24, i25, null);
                                            }
                                        }
                                        c7049l = c7049l2;
                                        int i114 = c7049l.f86781e;
                                        int i115 = c7049l.f86782f;
                                        int i116 = c7049l.f86777a;
                                        int i117 = c7049l.f86778b;
                                        iG4 = c7049l.f86779c;
                                        i45 = i45;
                                        str4 = MimeTypes.VIDEO_AV1;
                                        listE = l0VarE2;
                                        iG3 = i114;
                                        iF2 = i116;
                                        i17 = i117;
                                        kVar = kVar5;
                                        byteBuffer = byteBuffer;
                                        fE = fE;
                                        i22 = 1;
                                        b10 = 3;
                                        i23 = 8;
                                        i37 = 7;
                                        i38 = 5;
                                        z12 = z12;
                                        i18 = i115;
                                    } else {
                                        if (iM2 == 1668050025) {
                                            byteBufferOrder = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                            byteBufferOrder.position(21);
                                            byteBufferOrder.putShort(k10.x());
                                            byteBufferOrder.putShort(k10.x());
                                            kVar = kVar5;
                                        } else if (iM2 == 1835295606) {
                                            byteBufferOrder = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                            short sX = k10.x();
                                            short sX2 = k10.x();
                                            short sX3 = k10.x();
                                            short sX4 = k10.x();
                                            short sX5 = k10.x();
                                            short sX6 = k10.x();
                                            short sX7 = k10.x();
                                            short sX8 = k10.x();
                                            long jC = k10.C();
                                            long jC2 = k10.C();
                                            byteBufferOrder.position(1);
                                            byteBufferOrder.putShort(sX5);
                                            byteBufferOrder.putShort(sX6);
                                            byteBufferOrder.putShort(sX);
                                            byteBufferOrder.putShort(sX2);
                                            byteBufferOrder.putShort(sX3);
                                            byteBufferOrder.putShort(sX4);
                                            byteBufferOrder.putShort(sX7);
                                            byteBufferOrder.putShort(sX8);
                                            byteBufferOrder.putShort((short) (jC / 10000));
                                            byteBufferOrder.putShort((short) (jC2 / 10000));
                                            kVar = kVar5;
                                        } else {
                                            if (iM2 == 1681012275) {
                                                q.a(null, str4 == null);
                                                kVar = kVar5;
                                                str4 = str8;
                                            } else {
                                                if (iM2 == 1702061171) {
                                                    q.a(null, str4 == null);
                                                    c cVarC = c(i51, k10);
                                                    byte[] bArr7 = cVarC.f75887b;
                                                    i45 = i45;
                                                    kVar = kVar5;
                                                    cVar = cVarC;
                                                    listE = bArr7 != null ? E.E(bArr7) : listE;
                                                    str4 = cVarC.f75886a;
                                                    i22 = 1;
                                                    b10 = 3;
                                                    i23 = 8;
                                                } else if (iM2 == 1651798644) {
                                                    k10.N(i51 + 8);
                                                    k10.O(4);
                                                    kVar = kVar5;
                                                    z12 = z12;
                                                    aVar2 = new a(k10.C(), k10.C());
                                                    i23 = 8;
                                                    fE = fE;
                                                    i22 = 1;
                                                    b10 = 3;
                                                } else if (iM2 == 1885434736) {
                                                    k10.N(i51 + 8);
                                                    kVar = kVar5;
                                                    fE = k10.E() / k10.E();
                                                    i23 = 8;
                                                    i22 = 1;
                                                    b10 = 3;
                                                    z12 = true;
                                                } else {
                                                    if (iM2 == 1937126244) {
                                                        int i118 = i51 + 8;
                                                        while (true) {
                                                            if (i118 - i51 >= iM) {
                                                                bArrCopyOfRange = null;
                                                                break;
                                                            }
                                                            k10.N(i118);
                                                            int iM5 = k10.m();
                                                            if (k10.m() == 1886547818) {
                                                                bArrCopyOfRange = Arrays.copyOfRange(k10.f1638a, i118, iM5 + i118);
                                                                break;
                                                            }
                                                            i118 += iM5;
                                                        }
                                                        kVar = kVar5;
                                                    } else if (iM2 == 1936995172) {
                                                        int iA15 = k10.A();
                                                        b10 = 3;
                                                        k10.O(3);
                                                        if (iA15 == 0) {
                                                            int iA16 = k10.A();
                                                            if (iA16 == 0) {
                                                                i45 = 0;
                                                            } else if (iA16 == 1) {
                                                                i45 = 1;
                                                            } else if (iA16 == 2) {
                                                                i45 = 2;
                                                            } else if (iA16 == 3) {
                                                                i45 = 3;
                                                            }
                                                        }
                                                        i45 = i45;
                                                        kVar = kVar5;
                                                        z12 = z12;
                                                        i22 = 1;
                                                    } else {
                                                        b10 = 3;
                                                        if (iM2 == 1634760259) {
                                                            int i119 = iM - 12;
                                                            byte[] bArr8 = new byte[i119];
                                                            k10.N(i51 + 12);
                                                            k10.k(bArr8, 0, i119);
                                                            byte[] bArr9 = C0994l.f1775a;
                                                            m.k(i119, "Invalid APV CSD length: %s", i119 >= 17);
                                                            byte b13 = bArr8[0];
                                                            m.k(b13, "Invalid APV CSD version: %s", b13 == 1);
                                                            i38 = 5;
                                                            int i120 = bArr8[5] & 255;
                                                            int i121 = bArr8[6] & 255;
                                                            i37 = 7;
                                                            int i122 = bArr8[7] & 255;
                                                            int i123 = d0.f1720a;
                                                            Locale locale2 = Locale.US;
                                                            StringBuilder sbD = A.e.d("apv1.apvf", i120, ".apvl", i121, ".apvb");
                                                            sbD.append(i122);
                                                            string = sbD.toString();
                                                            l0 l0VarE3 = E.E(bArr8);
                                                            K k11 = new K(bArr8);
                                                            I i124 = new I(bArr8, i119);
                                                            i23 = 8;
                                                            i124.m(k11.f1639b * 8);
                                                            int i125 = 1;
                                                            i124.p(1);
                                                            int iG14 = i124.g(8);
                                                            int i126 = 0;
                                                            i18 = -1;
                                                            iF2 = -1;
                                                            int i127 = -1;
                                                            iG4 = -1;
                                                            iG3 = -1;
                                                            while (i126 < iG14) {
                                                                i124.p(i125);
                                                                int iG15 = i124.g(8);
                                                                int i128 = i18;
                                                                int i129 = 0;
                                                                while (i129 < iG15) {
                                                                    i124.o(6);
                                                                    boolean zF6 = i124.f();
                                                                    i124.n();
                                                                    i124.p(i36);
                                                                    i124.o(4);
                                                                    iG3 = i124.g(4) + 8;
                                                                    i124.p(1);
                                                                    if (zF6) {
                                                                        int iG16 = i124.g(8);
                                                                        int iG17 = i124.g(8);
                                                                        i124.p(1);
                                                                        boolean zF7 = i124.f();
                                                                        int iF3 = C7049l.f(iG16);
                                                                        int i130 = zF7 ? 1 : 2;
                                                                        iF2 = iF3;
                                                                        iG4 = C7049l.g(iG17);
                                                                        i127 = i130;
                                                                    }
                                                                    i129++;
                                                                    i128 = iG3;
                                                                    i36 = 11;
                                                                }
                                                                i126++;
                                                                i125 = 1;
                                                                i18 = i128;
                                                                i36 = 11;
                                                            }
                                                            i22 = i125;
                                                            str5 = "video/apv";
                                                            i45 = i45;
                                                            kVar = kVar5;
                                                            listE = l0VarE3;
                                                            i17 = i127;
                                                            fE = fE;
                                                        } else {
                                                            i22 = 1;
                                                            i23 = 8;
                                                            i37 = 7;
                                                            i38 = 5;
                                                            if (iM2 == 1668246642) {
                                                                i21 = i78;
                                                                if (i77 == -1 && i21 == -1) {
                                                                    int iM6 = k10.m();
                                                                    if (iM6 == 1852009592 || iM6 == 1852009571) {
                                                                        int iH7 = k10.H();
                                                                        int iH8 = k10.H();
                                                                        k10.O(2);
                                                                        boolean z16 = iM == 19 && (k10.A() & 128) != 0;
                                                                        iF2 = C7049l.f(iH7);
                                                                        i17 = z16 ? 1 : 2;
                                                                        i45 = i45;
                                                                        kVar = kVar5;
                                                                        i18 = i18;
                                                                        fE = fE;
                                                                        iG3 = i79;
                                                                        iG4 = C7049l.g(iH8);
                                                                    } else {
                                                                        C1005x.g("Unsupported color type: " + D3.d.a(iM6));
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
                                        fE = fE;
                                        i22 = 1;
                                        b10 = 3;
                                        i23 = 8;
                                        i37 = 7;
                                        i38 = 5;
                                        iF2 = i77;
                                        iG3 = i79;
                                        iG4 = i78;
                                        byteBuffer = byteBufferOrder;
                                    }
                                    i16 = i22;
                                    b11 = b10;
                                    i40 = i23;
                                    str7 = str4;
                                    c7053pA = c7053p2;
                                    listG = listE;
                                    iH = i20;
                                    aVar = aVarA;
                                    i36 = 11;
                                    i41 = 4;
                                    kVar2 = kVar;
                                    i50 = i17;
                                    i44 = i18;
                                    iH2 = i19;
                                    i35 = i12;
                                    i43 = i52 + iM;
                                    str6 = str8;
                                }
                                iG3 = i79;
                                iG4 = i21;
                            }
                            iF2 = i77;
                            iG3 = i79;
                            byteBuffer = byteBuffer;
                            iG4 = i78;
                            i16 = i22;
                            b11 = b10;
                            i40 = i23;
                            str7 = str4;
                            c7053pA = c7053p2;
                            listG = listE;
                            iH = i20;
                            aVar = aVarA;
                            i36 = 11;
                            i41 = 4;
                            kVar2 = kVar;
                            i50 = i17;
                            i44 = i18;
                            iH2 = i19;
                            i35 = i12;
                            i43 = i52 + iM;
                            str6 = str8;
                        }
                        iF2 = i77;
                        byteBuffer = byteBuffer;
                        i16 = i22;
                        b11 = b10;
                        i40 = i23;
                        str7 = str4;
                        c7053pA = c7053p2;
                        listG = listE;
                        iH = i20;
                        aVar = aVarA;
                        i36 = 11;
                        i41 = 4;
                        kVar2 = kVar;
                        i50 = i17;
                        i44 = i18;
                        iH2 = i19;
                        i35 = i12;
                        i43 = i52 + iM;
                        str6 = str8;
                    }
                    str4 = str5;
                }
                z12 = z12;
                i16 = i22;
                b11 = b10;
                i40 = i23;
                str7 = str4;
                c7053pA = c7053p2;
                listG = listE;
                iH = i20;
                aVar = aVarA;
                i36 = 11;
                i41 = 4;
                kVar2 = kVar;
                i50 = i17;
                i44 = i18;
                iH2 = i19;
                i35 = i12;
                i43 = i52 + iM;
                str6 = str8;
            }
            i16 = i22;
            b11 = b10;
            i40 = i23;
            str7 = str4;
            c7053pA = c7053p2;
            listG = listE;
            iH = i20;
            aVar = aVarA;
            i36 = 11;
            i41 = 4;
            kVar2 = kVar;
            i50 = i17;
            i44 = i18;
            iH2 = i19;
            i35 = i12;
            i43 = i52 + iM;
            str6 = str8;
        }
        List<byte[]> list2 = listG;
        int i131 = iH2;
        float f11 = fE;
        int i132 = iH;
        ByteBuffer byteBuffer2 = byteBuffer;
        D3.a aVar5 = aVar;
        int i133 = i45;
        int i134 = iF2;
        int i135 = i50;
        int i136 = iG4;
        int i137 = iG3;
        int i138 = i44;
        String str14 = str7;
        C7053p c7053p3 = c7053pA;
        if (aVar5 != null) {
            str3 = MimeTypes.VIDEO_DOLBY_VISION;
            str2 = aVar5.f2541a;
        } else {
            str2 = string;
            str3 = str14;
        }
        if (str3 == null) {
            return;
        }
        r.a aVar6 = new r.a();
        aVar6.f86947a = Integer.toString(i13);
        aVar6.f86959n = A.n(str3);
        aVar6.f86956j = str2;
        aVar6.f86966u = i132;
        aVar6.f86967v = i131;
        aVar6.w = i48;
        aVar6.f86968x = i49;
        aVar6.f86926A = f11;
        aVar6.f86970z = i14;
        aVar6.f86927B = bArrCopyOfRange;
        aVar6.f86928C = i133;
        aVar6.f86962q = list2;
        aVar6.f86961p = i46;
        aVar6.f86930E = i47;
        aVar6.f86963r = c7053p3;
        aVar6.f86950d = str;
        aVar6.f86929D = new C7049l(i134, i135, i136, i137, i138, byteBuffer2 != null ? byteBuffer2.array() : null);
        a aVar7 = aVar2;
        if (aVar7 != null) {
            aVar6.f86954h = Yf.b.m1(aVar7.f75875a);
            aVar6.f86955i = Yf.b.m1(aVar7.f75876b);
        } else {
            c cVar2 = cVar;
            if (cVar2 != null) {
                aVar6.f86954h = Yf.b.m1(cVar2.f75888c);
                aVar6.f86955i = Yf.b.m1(cVar2.f75889d);
            }
        }
        gVar.f75895b = new r(aVar6);
    }
}

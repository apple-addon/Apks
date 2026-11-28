package Bh;

import F.C1093a;
import Gj.A;
import Gj.w;
import H0.h;
import J3.B;
import J3.J;
import K.C1570y0;
import O0.i;
import Re.Q;
import U.InterfaceC2412l;
import Uj.z;
import android.os.Bundle;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.l;
import p024b0.C2999e0;
import p024b0.C3002f0;
import p024b0.Z;
import p251m0.q;
import p311p0.p0;
import p447w1.v;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import wk.C6716f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1446a;

    public /* synthetic */ b(int i10) {
        this.f1446a = i10;
    }

    public static final void b(q qVar, boolean z10, h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-579239002);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(qVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.c(z10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar) ? 256 : 128;
        }
        if (c6994qI.s(i11 & 1, (i11 & BR.forceLyricsButtonEnabled) != 146)) {
            Z.a(qVar, z10, hVar, c6994qI, i11 & 1022);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2999e0(qVar, z10, hVar, i10);
        }
    }

    public static final void c(p0 p0Var, h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(2080741862);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(p0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            Z.b(p0Var, hVar, c6994qI, i11 & 126);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3002f0(p0Var, hVar, i10, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ac A[LOOP:1: B:54:0x00a0->B:57:0x00ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x00b2 A[EDGE_INSN: B:79:0x00b2->B:58:0x00b2 BREAK  A[LOOP:1: B:54:0x00a0->B:57:0x00ac], SYNTHETIC] */
    public static final InetAddress d(int i10, int i11, String str) {
        int i12;
        int i13;
        int iR;
        byte[] bArr = new byte[16];
        int i14 = i10;
        int i15 = 0;
        int i16 = -1;
        int i17 = -1;
        while (i14 < i11) {
            if (i15 == 16) {
                return null;
            }
            int i18 = i14 + 2;
            if (i18 <= i11 && w.D(str, "::", i14, false)) {
                if (i16 != -1) {
                    return null;
                }
                i15 += 2;
                i16 = i15;
                if (i18 == i11) {
                    break;
                }
                i17 = i18;
                i12 = 0;
                i14 = i17;
                while (i14 < i11) {
                    iR = kk.b.r(str.charAt(i14));
                    if (iR != -1) {
                        break;
                        break;
                    }
                    i12 = (i12 << 4) + iR;
                    i14++;
                }
                i13 = i14 - i17;
                return i13 == 0 ? null : null;
            }
            if (i15 != 0) {
                if (!w.D(str, ":", i14, false)) {
                    if (!w.D(str, ".", i14, false)) {
                        return null;
                    }
                    int i19 = i15 - 2;
                    int i20 = i19;
                    while (i17 < i11) {
                        if (i20 == 16) {
                            return null;
                        }
                        if (i20 != i19) {
                            if (str.charAt(i17) != '.') {
                                return null;
                            }
                            i17++;
                        }
                        int i21 = 0;
                        int i22 = i17;
                        while (i22 < i11) {
                            char cCharAt = str.charAt(i22);
                            if (l.h(cCharAt, 48) < 0 || l.h(cCharAt, 57) > 0) {
                                break;
                            }
                            if ((i21 == 0 && i17 != i22) || (i21 = ((i21 * 10) + cCharAt) - 48) > 255) {
                                return null;
                            }
                            i22++;
                        }
                        if (i22 - i17 == 0) {
                            return null;
                        }
                        bArr[i20] = (byte) i21;
                        i20++;
                        i17 = i22;
                    }
                    if (i20 != i15 + 2) {
                        return null;
                    }
                    i15 += 2;
                    break;
                }
                i14++;
            }
            i17 = i14;
            i12 = 0;
            i14 = i17;
            while (i14 < i11) {
                iR = kk.b.r(str.charAt(i14));
                if (iR != -1) {
                    break;
                }
                i12 = (i12 << 4) + iR;
                i14++;
            }
            i13 = i14 - i17;
            if (i13 == 0 && i13 <= 4) {
                int i23 = i15 + 1;
                bArr[i15] = (byte) (255 & (i12 >>> 8));
                i15 += 2;
                bArr[i23] = (byte) (i12 & 255);
            }
        }
        if (i15 != 16) {
            if (i16 == -1) {
                return null;
            }
            int i24 = i15 - i16;
            System.arraycopy(bArr, i16, bArr, 16 - i24, i24);
            Arrays.fill(bArr, i16, (16 - i15) + i16, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    public static final boolean e(Bundle bundle) {
        return bundle != null && bundle.getBoolean("albumsShowReleaseYear");
    }

    public static final void f(C1093a map, p308oi.l lVar) {
        l.g(map, "map");
        C1093a c1093a = new C1093a(999);
        int i10 = map.f3590c;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            c1093a.put(map.h(i11), map.l(i11));
            i11++;
            i12++;
            if (i12 == 999) {
                lVar.invoke(c1093a);
                c1093a.clear();
                i12 = 0;
            }
        }
        if (i12 > 0) {
            lVar.invoke(c1093a);
        }
    }

    public static final i g(i iVar) {
        return v.b(iVar, false, new C1570y0(2));
    }

    public static final long h(String str, long j10, long j11, long j12) {
        String property;
        int i10 = z.f22965a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j10;
        }
        Long lR = Gj.v.r(property);
        if (lR == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lR.longValue();
        if (j11 <= jLongValue && jLongValue <= j12) {
            return jLongValue;
        }
        StringBuilder sb2 = new StringBuilder("System property '");
        sb2.append(str);
        sb2.append("' should be in range ");
        sb2.append(j11);
        B.c(sb2, "..", j12, ", but is '");
        sb2.append(jLongValue);
        sb2.append('\'');
        throw new IllegalStateException(sb2.toString().toString());
    }

    public static int i(int i10, int i11, String str) {
        return (int) h(str, i10, 1, (i11 & 8) != 0 ? Log.LOG_LEVEL_OFF : 2097150);
    }

    public static void j(Throwable th2) {
        if (th2 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th2);
        }
        if (th2 instanceof ThreadDeath) {
            throw ((ThreadDeath) th2);
        }
        if (th2 instanceof LinkageError) {
            throw ((LinkageError) th2);
        }
    }

    public static final String k(String str) {
        l.g(str, "<this>");
        int i10 = 0;
        int i11 = -1;
        if (!A.F(str, ":", false)) {
            try {
                String ascii = IDN.toASCII(str);
                l.f(ascii, "toASCII(host)");
                Locale US = Locale.US;
                l.f(US, "US");
                String lowerCase = ascii.toLowerCase(US);
                l.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i12 = 0; i12 < length; i12++) {
                    char cCharAt = lowerCase.charAt(i12);
                    if (l.h(cCharAt, 31) <= 0 || l.h(cCharAt, 127) >= 0 || A.N(" #%/:?@[\\]", cCharAt, 0, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressD = (w.E(str, "[", false) && w.x(str, "]", false)) ? d(1, str.length() - 1, str) : d(0, str.length(), str);
        if (inetAddressD == null) {
            return null;
        }
        byte[] address = inetAddressD.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressD.getHostAddress();
            }
            throw new AssertionError(J.c('\'', "Invalid IPv6 address: '", str));
        }
        int i13 = 0;
        int i14 = 0;
        while (i13 < address.length) {
            int i15 = i13;
            while (i15 < 16 && address[i15] == 0 && address[i15 + 1] == 0) {
                i15 += 2;
            }
            int i16 = i15 - i13;
            if (i16 > i14 && i16 >= 4) {
                i11 = i13;
                i14 = i16;
            }
            i13 = i15 + 2;
        }
        C6716f c6716f = new C6716f();
        while (i10 < address.length) {
            if (i10 == i11) {
                c6716f.o0(58);
                i10 += i14;
                if (i10 == 16) {
                    c6716f.o0(58);
                }
            } else {
                if (i10 > 0) {
                    c6716f.o0(58);
                }
                byte b10 = address[i10];
                byte[] bArr = kk.b.f62957a;
                c6716f.A0(((b10 & 255) << 8) | (address[i10 + 1] & 255));
                i10 += 2;
            }
        }
        return c6716f.z();
    }

    public static final int l(U.w wVar) {
        List<InterfaceC2412l> listH = wVar.h();
        if (listH.isEmpty()) {
            return 0;
        }
        int size = listH.size();
        int size2 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            size2 += listH.get(i10).getSize();
        }
        return wVar.l() + (size2 / listH.size());
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f1446a) {
            case 3:
                return ((L4) I4.f53457b.get()).u();
            default:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).Q());
        }
    }
}

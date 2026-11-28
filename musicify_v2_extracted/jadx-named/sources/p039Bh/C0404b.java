package p039Bh;

import android.os.Bundle;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.C19981l;
import p108F.C1199a;
import p149Gj.C1708A;
import p149Gj.C1731v;
import p149Gj.C1732w;
import p151H0.C1852h;
import p195J3.C2446B;
import p195J3.C2462J;
import p212K.C3065y0;
import p294O0.InterfaceC4280i;
import p371Re.InterfaceC5193Q;
import p418U.InterfaceC6526l;
import p418U.InterfaceC6537w;
import p436Uj.C6899z;
import p558b0.C9655Z;
import p558b0.C9675e0;
import p558b0.C9678f0;
import p739kk.C19958b;
import p756m0.C20448q;
import p803oi.InterfaceC21233l;
import p807p0.C21353p0;
import p921w1.C24281v;
import p939wk.C24742f;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Bh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0404b implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1434a;

    public /* synthetic */ C0404b(int i10) {
        this.f1434a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final void m721b(C20448q c20448q, boolean z10, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-579239002);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(c20448q) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 256 : 128;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            C9655Z.m14009a(c20448q, z10, c1852h, c25613qMo31819i, i11 & 1022);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9675e0(c20448q, z10, c1852h, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m722c(C21353p0 c21353p0, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2080741862);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(c21353p0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 32 : 16;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            C9655Z.m14010b(c21353p0, c1852h, c25613qMo31819i, i11 & 126);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9678f0(c21353p0, c1852h, i10, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ac A[LOOP:1: B:54:0x00a0->B:57:0x00ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x00b2 A[EDGE_INSN: B:79:0x00b2->B:58:0x00b2 BREAK  A[LOOP:1: B:54:0x00a0->B:57:0x00ac], SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final InetAddress m723d(int i10, int i11, String str) {
        int i12;
        int i13;
        int iM26476r;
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
            if (i18 <= i11 && C1732w.m2972D(str, "::", i14, false)) {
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
                    iM26476r = C19958b.m26476r(str.charAt(i14));
                    if (iM26476r != -1) {
                        break;
                        break;
                    }
                    i12 = (i12 << 4) + iM26476r;
                    i14++;
                }
                i13 = i14 - i17;
                return i13 == 0 ? null : null;
            }
            if (i15 != 0) {
                if (!C1732w.m2972D(str, ":", i14, false)) {
                    if (!C1732w.m2972D(str, ".", i14, false)) {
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
                            if (C19981l.m26526h(cCharAt, 48) < 0 || C19981l.m26526h(cCharAt, 57) > 0) {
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
                iM26476r = C19958b.m26476r(str.charAt(i14));
                if (iM26476r != -1) {
                    break;
                }
                i12 = (i12 << 4) + iM26476r;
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

    /* JADX INFO: renamed from: e */
    public static final boolean m724e(Bundle bundle) {
        return bundle != null && bundle.getBoolean("albumsShowReleaseYear");
    }

    /* JADX INFO: renamed from: f */
    public static final void m725f(C1199a map, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(map, "map");
        C1199a c1199a = new C1199a(999);
        int i10 = map.f3600c;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            c1199a.put(map.m2095h(i11), map.m2099l(i11));
            i11++;
            i12++;
            if (i12 == 999) {
                interfaceC21233l.invoke(c1199a);
                c1199a.clear();
                i12 = 0;
            }
        }
        if (i12 > 0) {
            interfaceC21233l.invoke(c1199a);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC4280i m726g(InterfaceC4280i interfaceC4280i) {
        return C24281v.m30493b(interfaceC4280i, false, new C3065y0(2));
    }

    /* JADX INFO: renamed from: h */
    public static final long m727h(String str, long j10, long j11, long j12) {
        String property;
        int i10 = C6899z.f23257a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j10;
        }
        Long lM2968r = C1731v.m2968r(property);
        if (lM2968r == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lM2968r.longValue();
        if (j11 <= jLongValue && jLongValue <= j12) {
            return jLongValue;
        }
        StringBuilder sb2 = new StringBuilder("System property '");
        sb2.append(str);
        sb2.append("' should be in range ");
        sb2.append(j11);
        C2446B.m3849c(sb2, "..", j12, ", but is '");
        sb2.append(jLongValue);
        sb2.append('\'');
        throw new IllegalStateException(sb2.toString().toString());
    }

    /* JADX INFO: renamed from: i */
    public static int m728i(int i10, int i11, String str) {
        return (int) m727h(str, i10, 1, (i11 & 8) != 0 ? Log.LOG_LEVEL_OFF : 2097150);
    }

    /* JADX INFO: renamed from: j */
    public static void m729j(Throwable th2) {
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

    /* JADX INFO: renamed from: k */
    public static final String m730k(String str) {
        C19981l.m26525g(str, "<this>");
        int i10 = 0;
        int i11 = -1;
        if (!C1708A.m2849F(str, ":", false)) {
            try {
                String ascii = IDN.toASCII(str);
                C19981l.m26524f(ascii, "toASCII(host)");
                Locale US = Locale.US;
                C19981l.m26524f(US, "US");
                String lowerCase = ascii.toLowerCase(US);
                C19981l.m26524f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i12 = 0; i12 < length; i12++) {
                    char cCharAt = lowerCase.charAt(i12);
                    if (C19981l.m26526h(cCharAt, 31) <= 0 || C19981l.m26526h(cCharAt, 127) >= 0 || C1708A.m2857N(" #%/:?@[\\]", cCharAt, 0, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressM723d = (C1732w.m2973E(str, "[", false) && C1732w.m2979x(str, "]", false)) ? m723d(1, str.length() - 1, str) : m723d(0, str.length(), str);
        if (inetAddressM723d == null) {
            return null;
        }
        byte[] address = inetAddressM723d.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressM723d.getHostAddress();
            }
            throw new AssertionError(C2462J.m3878c('\'', "Invalid IPv6 address: '", str));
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
        C24742f c24742f = new C24742f();
        while (i10 < address.length) {
            if (i10 == i11) {
                c24742f.m30804o0(58);
                i10 += i14;
                if (i10 == 16) {
                    c24742f.m30804o0(58);
                }
            } else {
                if (i10 > 0) {
                    c24742f.m30804o0(58);
                }
                byte b10 = address[i10];
                byte[] bArr = C19958b.f64575a;
                c24742f.m30782A0(((b10 & 255) << 8) | (address[i10 + 1] & 255));
                i10 += 2;
            }
        }
        return c24742f.m30812z();
    }

    /* JADX INFO: renamed from: l */
    public static final int m731l(InterfaceC6537w interfaceC6537w) {
        List<InterfaceC6526l> listMo8799h = interfaceC6537w.mo8799h();
        if (listMo8799h.isEmpty()) {
            return 0;
        }
        int size = listMo8799h.size();
        int size2 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            size2 += listMo8799h.get(i10).getSize();
        }
        return interfaceC6537w.mo8802l() + (size2 / listMo8799h.size());
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f1434a) {
            case 3:
                return ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20952u();
            default:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20903Q());
        }
    }
}

package okhttp3.internal.publicsuffix;

import bi.C10083v;
import bi.C10085x;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p128Fj.C1471t;
import p149Gj.C1708A;
import p739kk.C19958b;
import p939wk.C24728C;
import p939wk.C24752p;
import p939wk.C24758v;
import sk.C23242h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "okhttp"}, m26488k = 1, m26489mv = {1, 8, 0}, m26491xi = 48)
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: e */
    public static final byte[] f69128e = {42};

    /* JADX INFO: renamed from: f */
    public static final List<String> f69129f = C0354c.m568l("*");

    /* JADX INFO: renamed from: g */
    public static final PublicSuffixDatabase f69130g = new PublicSuffixDatabase();

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f69131a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public final CountDownLatch f69132b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c */
    public byte[] f69133c;

    /* JADX INFO: renamed from: d */
    public byte[] f69134d;

    /* JADX INFO: renamed from: okhttp3.internal.publicsuffix.PublicSuffixDatabase$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C21263a {
        /* JADX WARN: Code duplicated, block: B:30:0x0063  */
        /* JADX INFO: renamed from: a */
        public static final String m28044a(byte[] bArr, byte[][] bArr2, int i10) {
            int i11;
            boolean z10;
            int i12;
            int i13;
            int i14 = -1;
            byte[] bArr3 = PublicSuffixDatabase.f69128e;
            int length = bArr.length;
            int i15 = 0;
            while (i15 < length) {
                int i16 = (i15 + length) / 2;
                while (i16 > i14 && bArr[i16] != 10) {
                    i16 += i14;
                }
                int i17 = i16 + 1;
                int i18 = 1;
                while (true) {
                    i11 = i17 + i18;
                    if (bArr[i11] == 10) {
                        break;
                    }
                    i18++;
                }
                int i19 = i11 - i17;
                int i20 = i10;
                boolean z11 = false;
                int i21 = 0;
                int i22 = 0;
                while (true) {
                    if (z11) {
                        i12 = 46;
                        z10 = false;
                    } else {
                        byte b10 = bArr2[i20][i21];
                        byte[] bArr4 = C19958b.f64575a;
                        int i23 = b10 & 255;
                        z10 = z11;
                        i12 = i23;
                    }
                    byte b11 = bArr[i17 + i22];
                    byte[] bArr5 = C19958b.f64575a;
                    i13 = i12 - (b11 & 255);
                    if (i13 != 0) {
                        break;
                    }
                    i22++;
                    i21++;
                    if (i22 == i19) {
                        break;
                    }
                    if (bArr2[i20].length != i21) {
                        z11 = z10;
                    } else {
                        if (i20 == bArr2.length - 1) {
                            break;
                        }
                        i20++;
                        z11 = true;
                        i21 = -1;
                    }
                }
                if (i13 >= 0) {
                    if (i13 <= 0) {
                        int i24 = i19 - i22;
                        int length2 = bArr2[i20].length - i21;
                        int length3 = bArr2.length;
                        for (int i25 = i20 + 1; i25 < length3; i25++) {
                            length2 += bArr2[i25].length;
                        }
                        if (length2 < i24) {
                            length = i16;
                        } else if (length2 <= i24) {
                            Charset UTF_8 = StandardCharsets.UTF_8;
                            C19981l.m26524f(UTF_8, "UTF_8");
                            return new String(bArr, i17, i19, UTF_8);
                        }
                    }
                    i15 = i11 + 1;
                } else {
                    length = i16;
                }
                i14 = -1;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static List m28041c(String str) {
        List listM2871b0 = C1708A.m2871b0(str, new char[]{'.'});
        return C19981l.m26521c(C10083v.m14456l0(listM2871b0), "") ? C10083v.m14441W(listM2871b0) : listM2871b0;
    }

    /* JADX INFO: renamed from: a */
    public final String m28042a(String str) {
        String strM28044a;
        String strM28044a2;
        String strM28044a3;
        List<String> listM2871b0;
        int size;
        int size2;
        String unicodeDomain = IDN.toUnicode(str);
        C19981l.m26524f(unicodeDomain, "unicodeDomain");
        List listM28041c = m28041c(unicodeDomain);
        if (this.f69131a.get() || !this.f69131a.compareAndSet(false, true)) {
            try {
                this.f69132b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z10 = false;
            while (true) {
                try {
                    try {
                        m28043b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z10 = true;
                    } catch (IOException e10) {
                        C23242h c23242h = C23242h.f77556a;
                        C23242h.f77556a.getClass();
                        C23242h.m29543g(5, "Failed to read public suffix list", e10);
                        if (z10) {
                        }
                    }
                } catch (Throwable th2) {
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.f69133c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size3 = listM28041c.size();
        byte[][] bArr = new byte[size3][];
        for (int i10 = 0; i10 < size3; i10++) {
            String str2 = (String) listM28041c.get(i10);
            Charset UTF_8 = StandardCharsets.UTF_8;
            C19981l.m26524f(UTF_8, "UTF_8");
            byte[] bytes = str2.getBytes(UTF_8);
            C19981l.m26524f(bytes, "this as java.lang.String).getBytes(charset)");
            bArr[i10] = bytes;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= size3) {
                strM28044a = null;
                break;
            }
            byte[] bArr2 = this.f69133c;
            if (bArr2 == null) {
                C19981l.m26531m("publicSuffixListBytes");
                throw null;
            }
            strM28044a = C21263a.m28044a(bArr2, bArr, i11);
            if (strM28044a != null) {
                break;
            }
            i11++;
        }
        if (size3 <= 1) {
            strM28044a2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                strM28044a2 = null;
                break;
            }
            bArr3[i12] = f69128e;
            byte[] bArr4 = this.f69133c;
            if (bArr4 == null) {
                C19981l.m26531m("publicSuffixListBytes");
                throw null;
            }
            strM28044a2 = C21263a.m28044a(bArr4, bArr3, i12);
            if (strM28044a2 != null) {
                break;
            }
            i12++;
        }
        if (strM28044a2 == null) {
            strM28044a3 = null;
            break;
        }
        int i13 = size3 - 1;
        int i14 = 0;
        while (true) {
            if (i14 >= i13) {
                strM28044a3 = null;
                break;
            }
            byte[] bArr5 = this.f69134d;
            if (bArr5 == null) {
                C19981l.m26531m("publicSuffixExceptionListBytes");
                throw null;
            }
            strM28044a3 = C21263a.m28044a(bArr5, bArr, i14);
            if (strM28044a3 != null) {
                break;
            }
            i14++;
        }
        if (strM28044a3 != null) {
            listM2871b0 = C1708A.m2871b0("!".concat(strM28044a3), new char[]{'.'});
        } else if (strM28044a == null && strM28044a2 == null) {
            listM2871b0 = f69129f;
        } else {
            List<String> listM2871b1 = C10085x.f36819a;
            List<String> listM2871b2 = strM28044a != null ? C1708A.m2871b0(strM28044a, new char[]{'.'}) : listM2871b1;
            if (strM28044a2 != null) {
                listM2871b1 = C1708A.m2871b0(strM28044a2, new char[]{'.'});
            }
            listM2871b0 = listM2871b2.size() > listM2871b1.size() ? listM2871b2 : listM2871b1;
        }
        if (listM28041c.size() == listM2871b0.size() && listM2871b0.get(0).charAt(0) != '!') {
            return null;
        }
        if (listM2871b0.get(0).charAt(0) == '!') {
            size = listM28041c.size();
            size2 = listM2871b0.size();
        } else {
            size = listM28041c.size();
            size2 = listM2871b0.size() + 1;
        }
        return C1471t.m2514F(C1471t.m2509A(C10083v.m14430Q(m28041c(str)), size - size2), ".", null, 62);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, byte[]] */
    /* JADX WARN: Type inference failed for: r3v7, types: [T, byte[]] */
    /* JADX INFO: renamed from: b */
    public final void m28043b() throws IOException {
        try {
            C19964F c19964f = new C19964F();
            C19964F c19964f2 = new C19964F();
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream != null) {
                C24728C c24728cM30835b = C24758v.m30835b(new C24752p(C24758v.m30839f(resourceAsStream)));
                try {
                    long jM30737i = c24728cM30835b.m30737i();
                    c24728cM30835b.m30744p(jM30737i);
                    c19964f.f64587a = c24728cM30835b.f84221b.m30802n(jM30737i);
                    long jM30737i2 = c24728cM30835b.m30737i();
                    c24728cM30835b.m30744p(jM30737i2);
                    c19964f2.f64587a = c24728cM30835b.f84221b.m30802n(jM30737i2);
                    Unit unit = Unit.f64582a;
                    c24728cM30835b.close();
                    synchronized (this) {
                        T t9 = c19964f.f64587a;
                        C19981l.m26522d(t9);
                        this.f69133c = (byte[]) t9;
                        T t10 = c19964f2.f64587a;
                        C19981l.m26522d(t10);
                        this.f69134d = (byte[]) t10;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C0354c.m563g(c24728cM30835b, th2);
                        throw th3;
                    }
                }
            }
            this.f69132b.countDown();
        } catch (Throwable th4) {
            this.f69132b.countDown();
            throw th4;
        }
    }
}

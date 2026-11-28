package okhttp3.internal.publicsuffix;

import Bd.c;
import Fj.t;
import Gj.A;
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
import kk.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p042bi.v;
import p042bi.x;
import sk.h;
import wk.C;
import wk.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f67450e = {42};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List<String> f67451f = c.l("*");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final PublicSuffixDatabase f67452g = new PublicSuffixDatabase();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f67453a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CountDownLatch f67454b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f67455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f67456d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:30:0x0063  */
        public static final String a(byte[] bArr, byte[][] bArr2, int i10) {
            int i11;
            boolean z10;
            int i12;
            int i13;
            int i14 = -1;
            byte[] bArr3 = PublicSuffixDatabase.f67450e;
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
                        byte[] bArr4 = b.f62957a;
                        int i23 = b10 & 255;
                        z10 = z11;
                        i12 = i23;
                    }
                    byte b11 = bArr[i17 + i22];
                    byte[] bArr5 = b.f62957a;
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
                            l.f(UTF_8, "UTF_8");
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

    public static List c(String str) {
        List listB0 = A.b0(str, new char[]{'.'});
        return l.c(v.l0(listB0), "") ? v.W(listB0) : listB0;
    }

    public final String a(String str) {
        String strA;
        String strA2;
        String strA3;
        List<String> listB0;
        int size;
        int size2;
        String unicodeDomain = IDN.toUnicode(str);
        l.f(unicodeDomain, "unicodeDomain");
        List listC = c(unicodeDomain);
        if (this.f67453a.get() || !this.f67453a.compareAndSet(false, true)) {
            try {
                this.f67454b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z10 = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z10 = true;
                    } catch (IOException e10) {
                        h hVar = h.f75819a;
                        h.f75819a.getClass();
                        h.g(5, "Failed to read public suffix list", e10);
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
        if (this.f67455c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size3 = listC.size();
        byte[][] bArr = new byte[size3][];
        for (int i10 = 0; i10 < size3; i10++) {
            String str2 = (String) listC.get(i10);
            Charset UTF_8 = StandardCharsets.UTF_8;
            l.f(UTF_8, "UTF_8");
            byte[] bytes = str2.getBytes(UTF_8);
            l.f(bytes, "this as java.lang.String).getBytes(charset)");
            bArr[i10] = bytes;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= size3) {
                strA = null;
                break;
            }
            byte[] bArr2 = this.f67455c;
            if (bArr2 == null) {
                l.m("publicSuffixListBytes");
                throw null;
            }
            strA = a.a(bArr2, bArr, i11);
            if (strA != null) {
                break;
            }
            i11++;
        }
        if (size3 <= 1) {
            strA2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                strA2 = null;
                break;
            }
            bArr3[i12] = f67450e;
            byte[] bArr4 = this.f67455c;
            if (bArr4 == null) {
                l.m("publicSuffixListBytes");
                throw null;
            }
            strA2 = a.a(bArr4, bArr3, i12);
            if (strA2 != null) {
                break;
            }
            i12++;
        }
        if (strA2 == null) {
            strA3 = null;
            break;
        }
        int i13 = size3 - 1;
        int i14 = 0;
        while (true) {
            if (i14 >= i13) {
                strA3 = null;
                break;
            }
            byte[] bArr5 = this.f67456d;
            if (bArr5 == null) {
                l.m("publicSuffixExceptionListBytes");
                throw null;
            }
            strA3 = a.a(bArr5, bArr, i14);
            if (strA3 != null) {
                break;
            }
            i14++;
        }
        if (strA3 != null) {
            listB0 = A.b0("!".concat(strA3), new char[]{'.'});
        } else if (strA == null && strA2 == null) {
            listB0 = f67451f;
        } else {
            List<String> listB1 = x.f36258a;
            List<String> listB2 = strA != null ? A.b0(strA, new char[]{'.'}) : listB1;
            if (strA2 != null) {
                listB1 = A.b0(strA2, new char[]{'.'});
            }
            listB0 = listB2.size() > listB1.size() ? listB2 : listB1;
        }
        if (listC.size() == listB0.size() && listB0.get(0).charAt(0) != '!') {
            return null;
        }
        if (listB0.get(0).charAt(0) == '!') {
            size = listC.size();
            size2 = listB0.size();
        } else {
            size = listC.size();
            size2 = listB0.size() + 1;
        }
        return t.F(t.A(v.Q(c(str)), size - size2), ".", null, 62);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, byte[]] */
    /* JADX WARN: Type inference failed for: r3v7, types: [T, byte[]] */
    public final void b() throws IOException {
        try {
            F f10 = new F();
            F f11 = new F();
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream != null) {
                C cB = wk.v.b(new p(wk.v.f(resourceAsStream)));
                try {
                    long jI = cB.i();
                    cB.p(jI);
                    f10.f62969a = cB.f82377b.n(jI);
                    long jI2 = cB.i();
                    cB.p(jI2);
                    f11.f62969a = cB.f82377b.n(jI2);
                    Unit unit = Unit.f62964a;
                    cB.close();
                    synchronized (this) {
                        T t9 = f10.f62969a;
                        l.d(t9);
                        this.f67455c = (byte[]) t9;
                        T t10 = f11.f62969a;
                        l.d(t10);
                        this.f67456d = (byte[]) t10;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        c.g(cB, th2);
                        throw th3;
                    }
                }
            }
            this.f67454b.countDown();
        } catch (Throwable th4) {
            this.f67454b.countDown();
            throw th4;
        }
    }
}

package kk;

import D1.c;
import Gj.A;
import Gj.C1150b;
import Gj.n;
import J3.J;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.android.exoplayer2.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import jk.B;
import jk.D;
import jk.E;
import jk.t;
import jk.u;
import jk.y;
import kotlin.jvm.internal.C5258b;
import kotlin.jvm.internal.l;
import p042bi.o;
import p042bi.s;
import p042bi.v;
import wk.C;
import wk.C6716f;
import wk.C6719i;
import wk.I;
import wk.InterfaceC6718h;
import wk.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f62957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f62958b = t.b.c(new String[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final E f62959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f62960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TimeZone f62961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f62962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f62963g;

    static {
        byte[] bArr = new byte[0];
        f62957a = bArr;
        C6716f c6716f = new C6716f();
        c6716f.c0(0, bArr);
        long j10 = 0;
        f62959c = new E(null, j10, c6716f);
        c(j10, j10, j10);
        new B(0, null, bArr);
        C6719i c6719i = C6719i.f82416d;
        C6719i[] c6719iArr = {C6719i.a.b("efbbbf"), C6719i.a.b("feff"), C6719i.a.b("fffe"), C6719i.a.b("0000ffff"), C6719i.a.b("ffff0000")};
        ArrayList arrayListP0 = p042bi.n.p0(c6719iArr);
        s.O(arrayListP0);
        int size = arrayListP0.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(-1);
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < 5) {
            arrayList.set(o.q(arrayListP0, c6719iArr[i11]), Integer.valueOf(i12));
            i11++;
            i12++;
        }
        if (((C6719i) arrayListP0.get(0)).n() <= 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i13 = 0;
        while (i13 < arrayListP0.size()) {
            C6719i prefix = (C6719i) arrayListP0.get(i13);
            int i14 = i13 + 1;
            int i15 = i14;
            while (i15 < arrayListP0.size()) {
                C6719i c6719i2 = (C6719i) arrayListP0.get(i15);
                c6719i2.getClass();
                l.g(prefix, "prefix");
                if (!c6719i2.w(0, prefix, prefix.n())) {
                    break;
                }
                if (c6719i2.n() == prefix.n()) {
                    throw new IllegalArgumentException(("duplicate option: " + c6719i2).toString());
                }
                if (((Number) arrayList.get(i15)).intValue() > ((Number) arrayList.get(i13)).intValue()) {
                    arrayListP0.remove(i15);
                    arrayList.remove(i15);
                } else {
                    i15++;
                }
            }
            i13 = i14;
        }
        C6716f c6716f2 = new C6716f();
        x.a.a(0L, c6716f2, 0, arrayListP0, 0, arrayListP0.size(), arrayList);
        int i16 = (int) (c6716f2.f82414b / ((long) 4));
        int[] iArr = new int[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            iArr[i17] = c6716f2.t();
        }
        Object[] objArrCopyOf = Arrays.copyOf(c6719iArr, 5);
        l.f(objArrCopyOf, "copyOf(...)");
        f62960d = new x((C6719i[]) objArrCopyOf, iArr);
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        l.d(timeZone);
        f62961e = timeZone;
        f62962f = new n("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f62963g = A.W(A.V(y.class.getName(), "okhttp3."), "Client");
    }

    public static final boolean a(u uVar, u other) {
        l.g(uVar, "<this>");
        l.g(other, "other");
        return l.c(uVar.f61455d, other.f61455d) && uVar.f61456e == other.f61456e && l.c(uVar.f61452a, other.f61452a);
    }

    public static final int b(String str, long j10, TimeUnit timeUnit) {
        if (j10 < 0) {
            throw new IllegalStateException(str.concat(" < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j10);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException(str.concat(" too large.").toString());
        }
        if (millis != 0 || j10 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException(str.concat(" too small.").toString());
    }

    public static final void c(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void d(Closeable closeable) {
        l.g(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final void e(Socket socket) {
        l.g(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e10) {
            throw e10;
        } catch (RuntimeException e11) {
            if (!l.c(e11.getMessage(), "bio == null")) {
                throw e11;
            }
        } catch (Exception unused) {
        }
    }

    public static final int f(int i10, int i11, String str, String str2) {
        l.g(str, "<this>");
        while (i10 < i11) {
            if (A.G(str2, str.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static final int g(String str, char c10, int i10, int i11) {
        l.g(str, "<this>");
        while (i10 < i11) {
            if (str.charAt(i10) == c10) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static final boolean h(I i10) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        l.g(timeUnit, "timeUnit");
        try {
            return u(i10, 100);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String i(String format, Object... objArr) {
        l.g(format, "format");
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final boolean j(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        l.g(strArr, "<this>");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                C5258b c5258bS = c.s(strArr2);
                while (c5258bS.hasNext()) {
                    if (comparator.compare(str, (String) c5258bS.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long k(D d10) {
        String strD = d10.f61298f.d("Content-Length");
        if (strD == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strD);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    @SafeVarargs
    public static final <T> List<T> l(T... elements) {
        l.g(elements, "elements");
        Object[] objArr = (Object[]) elements.clone();
        List<T> listUnmodifiableList = Collections.unmodifiableList(o.t(Arrays.copyOf(objArr, objArr.length)));
        l.f(listUnmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final int m(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (l.h(cCharAt, 31) <= 0 || l.h(cCharAt, 127) >= 0) {
                return i10;
            }
        }
        return -1;
    }

    public static final int n(int i10, int i11, String str) {
        l.g(str, "<this>");
        while (i10 < i11) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static final int o(int i10, int i11, String str) {
        l.g(str, "<this>");
        int i12 = i11 - 1;
        if (i10 <= i12) {
            while (true) {
                char cCharAt = str.charAt(i12);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i12 + 1;
                }
                if (i12 != i10) {
                    i12--;
                }
            }
        }
        return i10;
    }

    public static final String[] p(String[] strArr, String[] other, Comparator<? super String> comparator) {
        l.g(other, "other");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : other) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean q(String name) {
        l.g(name, "name");
        return name.equalsIgnoreCase("Authorization") || name.equalsIgnoreCase(AppleHeaderName.Cookie) || name.equalsIgnoreCase("Proxy-Authorization") || name.equalsIgnoreCase("Set-Cookie");
    }

    public static final int r(char c10) {
        if ('0' <= c10 && c10 < ':') {
            return c10 - '0';
        }
        if ('a' <= c10 && c10 < 'g') {
            return c10 - 'W';
        }
        if ('A' > c10 || c10 >= 'G') {
            return -1;
        }
        return c10 - '7';
    }

    public static final Charset s(InterfaceC6718h interfaceC6718h, Charset charset) throws IOException {
        l.g(interfaceC6718h, "<this>");
        l.g(charset, "default");
        int iX0 = interfaceC6718h.x0(f62960d);
        if (iX0 == -1) {
            return charset;
        }
        if (iX0 == 0) {
            Charset UTF_8 = StandardCharsets.UTF_8;
            l.f(UTF_8, "UTF_8");
            return UTF_8;
        }
        if (iX0 == 1) {
            Charset UTF_16BE = StandardCharsets.UTF_16BE;
            l.f(UTF_16BE, "UTF_16BE");
            return UTF_16BE;
        }
        if (iX0 == 2) {
            Charset UTF_16LE = StandardCharsets.UTF_16LE;
            l.f(UTF_16LE, "UTF_16LE");
            return UTF_16LE;
        }
        if (iX0 == 3) {
            C1150b.f5516a.getClass();
            Charset charset2 = C1150b.f5519d;
            if (charset2 != null) {
                return charset2;
            }
            Charset charsetForName = Charset.forName("UTF-32BE");
            l.f(charsetForName, "forName(...)");
            C1150b.f5519d = charsetForName;
            return charsetForName;
        }
        if (iX0 != 4) {
            throw new AssertionError();
        }
        C1150b.f5516a.getClass();
        Charset charset3 = C1150b.f5518c;
        if (charset3 != null) {
            return charset3;
        }
        Charset charsetForName2 = Charset.forName("UTF-32LE");
        l.f(charsetForName2, "forName(...)");
        C1150b.f5518c = charsetForName2;
        return charsetForName2;
    }

    public static final int t(C c10) throws IOException {
        l.g(c10, "<this>");
        return (c10.c() & 255) | ((c10.c() & 255) << 16) | ((c10.c() & 255) << 8);
    }

    public static final boolean u(I i10, int i11) throws IOException {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        l.g(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jC = i10.q().e() ? i10.q().c() - jNanoTime : Long.MAX_VALUE;
        i10.q().d(Math.min(jC, timeUnit.toNanos(i11)) + jNanoTime);
        try {
            C6716f c6716f = new C6716f();
            while (i10.m0(c6716f, 8192L) != -1) {
                c6716f.a();
            }
            if (jC == Long.MAX_VALUE) {
                i10.q().a();
                return true;
            }
            i10.q().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                i10.q().a();
                return false;
            }
            i10.q().d(jNanoTime + jC);
            return false;
        } catch (Throwable th2) {
            if (jC == Long.MAX_VALUE) {
                i10.q().a();
            } else {
                i10.q().d(jNanoTime + jC);
            }
            throw th2;
        }
    }

    public static final t v(List<qk.c> list) {
        t.a aVar = new t.a();
        for (qk.c cVar : list) {
            aVar.c(cVar.f74503a.A(), cVar.f74504b.A());
        }
        return aVar.e();
    }

    public static final String w(u uVar, boolean z10) {
        int i10;
        l.g(uVar, "<this>");
        String strC = uVar.f61455d;
        if (A.F(strC, ":", false)) {
            strC = J.c(']', "[", strC);
        }
        int i11 = uVar.f61456e;
        if (!z10) {
            String scheme = uVar.f61452a;
            l.g(scheme, "scheme");
            if (scheme.equals("http")) {
                i10 = 80;
            } else {
                i10 = scheme.equals("https") ? BR.titleResId : -1;
            }
            if (i11 == i10) {
                return strC;
            }
        }
        return strC + ':' + i11;
    }

    public static final <T> List<T> x(List<? extends T> list) {
        l.g(list, "<this>");
        List<T> listUnmodifiableList = Collections.unmodifiableList(v.O0(list));
        l.f(listUnmodifiableList, "unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    public static final int y(int i10, String str) {
        if (str == null) {
            return i10;
        }
        try {
            long j10 = Long.parseLong(str);
            if (j10 > 2147483647L) {
                return Log.LOG_LEVEL_OFF;
            }
            if (j10 < 0) {
                return 0;
            }
            return (int) j10;
        } catch (NumberFormatException unused) {
            return i10;
        }
    }

    public static final String z(int i10, int i11, String str) {
        l.g(str, "<this>");
        int iN = n(i10, i11, str);
        String strSubstring = str.substring(iN, o(iN, i11, str));
        l.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}

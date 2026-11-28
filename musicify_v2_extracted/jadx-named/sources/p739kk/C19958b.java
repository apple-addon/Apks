package p739kk;

import bi.C10075n;
import bi.C10076o;
import bi.C10080s;
import bi.C10083v;
import com.apple.android.music.playback.C13449BR;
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
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p149Gj.C1708A;
import p149Gj.C1711b;
import p149Gj.C1723n;
import p195J3.C2462J;
import p721jk.C19573B;
import p721jk.C19575D;
import p721jk.C19576E;
import p721jk.C19599t;
import p721jk.C19600u;
import p721jk.C19604y;
import p839qk.C22873c;
import p939wk.C24728C;
import p939wk.C24742f;
import p939wk.C24745i;
import p939wk.C24760x;
import p939wk.InterfaceC24734I;
import p939wk.InterfaceC24744h;

/* JADX INFO: renamed from: kk.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19958b {

    /* JADX INFO: renamed from: a */
    public static final byte[] f64575a;

    /* JADX INFO: renamed from: b */
    public static final C19599t f64576b = C19599t.b.m26037c(new String[0]);

    /* JADX INFO: renamed from: c */
    public static final C19576E f64577c;

    /* JADX INFO: renamed from: d */
    public static final C24760x f64578d;

    /* JADX INFO: renamed from: e */
    public static final TimeZone f64579e;

    /* JADX INFO: renamed from: f */
    public static final C1723n f64580f;

    /* JADX INFO: renamed from: g */
    public static final String f64581g;

    static {
        byte[] bArr = new byte[0];
        f64575a = bArr;
        C24742f c24742f = new C24742f();
        c24742f.m30793c0(0, bArr);
        long j10 = 0;
        f64577c = new C19576E(null, j10, c24742f);
        m26461c(j10, j10, j10);
        new C19573B(0, null, bArr);
        C24745i c24745i = C24745i.f84261d;
        C24745i[] c24745iArr = {C24745i.a.m30819b("efbbbf"), C24745i.a.m30819b("feff"), C24745i.a.m30819b("fffe"), C24745i.a.m30819b("0000ffff"), C24745i.a.m30819b("ffff0000")};
        ArrayList arrayListM14382p0 = C10075n.m14382p0(c24745iArr);
        C10080s.m14411O(arrayListM14382p0);
        int size = arrayListM14382p0.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(-1);
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < 5) {
            arrayList.set(C10076o.m14387q(arrayListM14382p0, c24745iArr[i11]), Integer.valueOf(i12));
            i11++;
            i12++;
        }
        if (((C24745i) arrayListM14382p0.get(0)).mo30760n() <= 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i13 = 0;
        while (i13 < arrayListM14382p0.size()) {
            C24745i prefix = (C24745i) arrayListM14382p0.get(i13);
            int i14 = i13 + 1;
            int i15 = i14;
            while (i15 < arrayListM14382p0.size()) {
                C24745i c24745i2 = (C24745i) arrayListM14382p0.get(i15);
                c24745i2.getClass();
                C19981l.m26525g(prefix, "prefix");
                if (!c24745i2.mo30767w(0, prefix, prefix.mo30760n())) {
                    break;
                }
                if (c24745i2.mo30760n() == prefix.mo30760n()) {
                    throw new IllegalArgumentException(("duplicate option: " + c24745i2).toString());
                }
                if (((Number) arrayList.get(i15)).intValue() > ((Number) arrayList.get(i13)).intValue()) {
                    arrayListM14382p0.remove(i15);
                    arrayList.remove(i15);
                } else {
                    i15++;
                }
            }
            i13 = i14;
        }
        C24742f c24742f2 = new C24742f();
        C24760x.a.m30840a(0L, c24742f2, 0, arrayListM14382p0, 0, arrayListM14382p0.size(), arrayList);
        int i16 = (int) (c24742f2.f84259b / ((long) 4));
        int[] iArr = new int[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            iArr[i17] = c24742f2.m30807t();
        }
        Object[] objArrCopyOf = Arrays.copyOf(c24745iArr, 5);
        C19981l.m26524f(objArrCopyOf, "copyOf(...)");
        f64578d = new C24760x((C24745i[]) objArrCopyOf, iArr);
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        C19981l.m26522d(timeZone);
        f64579e = timeZone;
        f64580f = new C1723n("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f64581g = C1708A.m2866W(C1708A.m2865V(C19604y.class.getName(), "okhttp3."), "Client");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m26459a(C19600u c19600u, C19600u other) {
        C19981l.m26525g(c19600u, "<this>");
        C19981l.m26525g(other, "other");
        return C19981l.m26521c(c19600u.f63050d, other.f63050d) && c19600u.f63051e == other.f63051e && C19981l.m26521c(c19600u.f63047a, other.f63047a);
    }

    /* JADX INFO: renamed from: b */
    public static final int m26460b(String str, long j10, TimeUnit timeUnit) {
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

    /* JADX INFO: renamed from: c */
    public static final void m26461c(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m26462d(Closeable closeable) {
        C19981l.m26525g(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m26463e(Socket socket) {
        C19981l.m26525g(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e10) {
            throw e10;
        } catch (RuntimeException e11) {
            if (!C19981l.m26521c(e11.getMessage(), "bio == null")) {
                throw e11;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public static final int m26464f(int i10, int i11, String str, String str2) {
        C19981l.m26525g(str, "<this>");
        while (i10 < i11) {
            if (C1708A.m2850G(str2, str.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    /* JADX INFO: renamed from: g */
    public static final int m26465g(String str, char c10, int i10, int i11) {
        C19981l.m26525g(str, "<this>");
        while (i10 < i11) {
            if (str.charAt(i10) == c10) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m26466h(InterfaceC24734I interfaceC24734I) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        C19981l.m26525g(timeUnit, "timeUnit");
        try {
            return m26479u(interfaceC24734I, 100);
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final String m26467i(String format, Object... objArr) {
        C19981l.m26525g(format, "format");
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m26468j(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        C19981l.m26525g(strArr, "<this>");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                C19971b c19971bM1378s = C0748c.m1378s(strArr2);
                while (c19971bM1378s.hasNext()) {
                    if (comparator.compare(str, (String) c19971bM1378s.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static final long m26469k(C19575D c19575d) {
        String strM26022d = c19575d.f62887f.m26022d("Content-Length");
        if (strM26022d == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strM26022d);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    @SafeVarargs
    /* JADX INFO: renamed from: l */
    public static final <T> List<T> m26470l(T... elements) {
        C19981l.m26525g(elements, "elements");
        Object[] objArr = (Object[]) elements.clone();
        List<T> listUnmodifiableList = Collections.unmodifiableList(C10076o.m14390t(Arrays.copyOf(objArr, objArr.length)));
        C19981l.m26524f(listUnmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: m */
    public static final int m26471m(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (C19981l.m26526h(cCharAt, 31) <= 0 || C19981l.m26526h(cCharAt, 127) >= 0) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    public static final int m26472n(int i10, int i11, String str) {
        C19981l.m26525g(str, "<this>");
        while (i10 < i11) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    /* JADX INFO: renamed from: o */
    public static final int m26473o(int i10, int i11, String str) {
        C19981l.m26525g(str, "<this>");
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

    /* JADX INFO: renamed from: p */
    public static final String[] m26474p(String[] strArr, String[] other, Comparator<? super String> comparator) {
        C19981l.m26525g(other, "other");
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

    /* JADX INFO: renamed from: q */
    public static final boolean m26475q(String name) {
        C19981l.m26525g(name, "name");
        return name.equalsIgnoreCase("Authorization") || name.equalsIgnoreCase(AppleHeaderName.Cookie) || name.equalsIgnoreCase("Proxy-Authorization") || name.equalsIgnoreCase("Set-Cookie");
    }

    /* JADX INFO: renamed from: r */
    public static final int m26476r(char c10) {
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

    /* JADX INFO: renamed from: s */
    public static final Charset m26477s(InterfaceC24744h interfaceC24744h, Charset charset) throws IOException {
        C19981l.m26525g(interfaceC24744h, "<this>");
        C19981l.m26525g(charset, "default");
        int iMo30748x0 = interfaceC24744h.mo30748x0(f64578d);
        if (iMo30748x0 == -1) {
            return charset;
        }
        if (iMo30748x0 == 0) {
            Charset UTF_8 = StandardCharsets.UTF_8;
            C19981l.m26524f(UTF_8, "UTF_8");
            return UTF_8;
        }
        if (iMo30748x0 == 1) {
            Charset UTF_16BE = StandardCharsets.UTF_16BE;
            C19981l.m26524f(UTF_16BE, "UTF_16BE");
            return UTF_16BE;
        }
        if (iMo30748x0 == 2) {
            Charset UTF_16LE = StandardCharsets.UTF_16LE;
            C19981l.m26524f(UTF_16LE, "UTF_16LE");
            return UTF_16LE;
        }
        if (iMo30748x0 == 3) {
            C1711b.f5562a.getClass();
            Charset charset2 = C1711b.f5565d;
            if (charset2 != null) {
                return charset2;
            }
            Charset charsetForName = Charset.forName("UTF-32BE");
            C19981l.m26524f(charsetForName, "forName(...)");
            C1711b.f5565d = charsetForName;
            return charsetForName;
        }
        if (iMo30748x0 != 4) {
            throw new AssertionError();
        }
        C1711b.f5562a.getClass();
        Charset charset3 = C1711b.f5564c;
        if (charset3 != null) {
            return charset3;
        }
        Charset charsetForName2 = Charset.forName("UTF-32LE");
        C19981l.m26524f(charsetForName2, "forName(...)");
        C1711b.f5564c = charsetForName2;
        return charsetForName2;
    }

    /* JADX INFO: renamed from: t */
    public static final int m26478t(C24728C c24728c) throws IOException {
        C19981l.m26525g(c24728c, "<this>");
        return (c24728c.m30733c() & 255) | ((c24728c.m30733c() & 255) << 16) | ((c24728c.m30733c() & 255) << 8);
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m26479u(InterfaceC24734I interfaceC24734I, int i10) throws IOException {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        C19981l.m26525g(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jMo30773c = interfaceC24734I.mo26910q().mo30775e() ? interfaceC24734I.mo26910q().mo30773c() - jNanoTime : Long.MAX_VALUE;
        interfaceC24734I.mo26910q().mo30774d(Math.min(jMo30773c, timeUnit.toNanos(i10)) + jNanoTime);
        try {
            C24742f c24742f = new C24742f();
            while (interfaceC24734I.mo395m0(c24742f, 8192L) != -1) {
                c24742f.m30790a();
            }
            if (jMo30773c == Long.MAX_VALUE) {
                interfaceC24734I.mo26910q().mo30771a();
                return true;
            }
            interfaceC24734I.mo26910q().mo30774d(jNanoTime + jMo30773c);
            return true;
        } catch (InterruptedIOException unused) {
            if (jMo30773c == Long.MAX_VALUE) {
                interfaceC24734I.mo26910q().mo30771a();
                return false;
            }
            interfaceC24734I.mo26910q().mo30774d(jNanoTime + jMo30773c);
            return false;
        } catch (Throwable th2) {
            if (jMo30773c == Long.MAX_VALUE) {
                interfaceC24734I.mo26910q().mo30771a();
            } else {
                interfaceC24734I.mo26910q().mo30774d(jNanoTime + jMo30773c);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: v */
    public static final C19599t m26480v(List<C22873c> list) {
        C19599t.a aVar = new C19599t.a();
        for (C22873c c22873c : list) {
            aVar.m26030c(c22873c.f76219a.m30816A(), c22873c.f76220b.m30816A());
        }
        return aVar.m26032e();
    }

    /* JADX INFO: renamed from: w */
    public static final String m26481w(C19600u c19600u, boolean z10) {
        int i10;
        C19981l.m26525g(c19600u, "<this>");
        String strM3878c = c19600u.f63050d;
        if (C1708A.m2849F(strM3878c, ":", false)) {
            strM3878c = C2462J.m3878c(']', "[", strM3878c);
        }
        int i11 = c19600u.f63051e;
        if (!z10) {
            String scheme = c19600u.f63047a;
            C19981l.m26525g(scheme, "scheme");
            if (scheme.equals("http")) {
                i10 = 80;
            } else {
                i10 = scheme.equals("https") ? C13449BR.titleResId : -1;
            }
            if (i11 == i10) {
                return strM3878c;
            }
        }
        return strM3878c + ':' + i11;
    }

    /* JADX INFO: renamed from: x */
    public static final <T> List<T> m26482x(List<? extends T> list) {
        C19981l.m26525g(list, "<this>");
        List<T> listUnmodifiableList = Collections.unmodifiableList(C10083v.m14428O0(list));
        C19981l.m26524f(listUnmodifiableList, "unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: y */
    public static final int m26483y(int i10, String str) {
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

    /* JADX INFO: renamed from: z */
    public static final String m26484z(int i10, int i11, String str) {
        C19981l.m26525g(str, "<this>");
        int iM26472n = m26472n(i10, i11, str);
        String strSubstring = str.substring(iM26472n, m26473o(iM26472n, i11, str));
        C19981l.m26524f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}

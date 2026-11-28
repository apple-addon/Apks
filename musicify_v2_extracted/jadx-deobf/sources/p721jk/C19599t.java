package p721jk;

import bi.C10080s;
import bi.C10085x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p315P0.C4569o;
import p739kk.C19958b;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: jk.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19599t implements Iterable<Pair<? extends String, ? extends String>>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final String[] f63044a;

    /* JADX INFO: renamed from: jk.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ArrayList f63045a = new ArrayList(20);

        /* JADX INFO: renamed from: a */
        public final void m26028a(String name, String value) {
            C19981l.m26525g(name, "name");
            C19981l.m26525g(value, "value");
            b.m26035a(name);
            b.m26036b(value, name);
            m26030c(name, value);
        }

        /* JADX INFO: renamed from: b */
        public final void m26029b(String str) {
            int iM2857N = C1708A.m2857N(str, ':', 1, 4);
            if (iM2857N != -1) {
                String strSubstring = str.substring(0, iM2857N);
                C19981l.m26524f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring2 = str.substring(iM2857N + 1);
                C19981l.m26524f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                m26030c(strSubstring, strSubstring2);
                return;
            }
            if (str.charAt(0) != ':') {
                m26030c("", str);
                return;
            }
            String strSubstring3 = str.substring(1);
            C19981l.m26524f(strSubstring3, "this as java.lang.String).substring(startIndex)");
            m26030c("", strSubstring3);
        }

        /* JADX INFO: renamed from: c */
        public final void m26030c(String name, String value) {
            C19981l.m26525g(name, "name");
            C19981l.m26525g(value, "value");
            ArrayList arrayList = this.f63045a;
            arrayList.add(name);
            arrayList.add(C1708A.m2880k0(value).toString());
        }

        /* JADX INFO: renamed from: d */
        public final void m26031d(String name, String value) {
            C19981l.m26525g(name, "name");
            C19981l.m26525g(value, "value");
            if (name.length() <= 0) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = name.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = name.charAt(i10);
                if ('!' > cCharAt || cCharAt >= 127) {
                    throw new IllegalArgumentException(C19958b.m26467i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i10), name).toString());
                }
            }
            m26030c(name, value);
        }

        /* JADX INFO: renamed from: e */
        public final C19599t m26032e() {
            return new C19599t((String[]) this.f63045a.toArray(new String[0]));
        }

        /* JADX INFO: renamed from: f */
        public final String m26033f(String name) {
            C19981l.m26525g(name, "name");
            ArrayList arrayList = this.f63045a;
            int size = arrayList.size() - 2;
            int iM6870k = C4569o.m6870k(size, 0, -2);
            if (iM6870k > size) {
                return null;
            }
            while (!name.equalsIgnoreCase((String) arrayList.get(size))) {
                if (size == iM6870k) {
                    return null;
                }
                size -= 2;
            }
            return (String) arrayList.get(size + 1);
        }

        /* JADX INFO: renamed from: g */
        public final void m26034g(String name) {
            C19981l.m26525g(name, "name");
            int i10 = 0;
            while (true) {
                ArrayList arrayList = this.f63045a;
                if (i10 >= arrayList.size()) {
                    return;
                }
                if (name.equalsIgnoreCase((String) arrayList.get(i10))) {
                    arrayList.remove(i10);
                    arrayList.remove(i10);
                    i10 -= 2;
                }
                i10 += 2;
            }
        }
    }

    /* JADX INFO: renamed from: jk.t$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static void m26035a(String str) {
            if (str.length() <= 0) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if ('!' > cCharAt || cCharAt >= 127) {
                    throw new IllegalArgumentException(C19958b.m26467i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i10), str).toString());
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m26036b(String str, String str2) {
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(C19958b.m26467i("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i10), str2));
                    sb2.append(C19958b.m26475q(str2) ? "" : ": ".concat(str));
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public static C19599t m26037c(String... strArr) {
            if (strArr.length % 2 != 0) {
                throw new IllegalArgumentException("Expected alternating header names and values");
            }
            String[] strArr2 = (String[]) strArr.clone();
            int length = strArr2.length;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                String str = strArr2[i11];
                if (str == null) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                strArr2[i11] = C1708A.m2880k0(str).toString();
            }
            int iM6870k = C4569o.m6870k(0, strArr2.length - 1, 2);
            if (iM6870k >= 0) {
                while (true) {
                    String str2 = strArr2[i10];
                    String str3 = strArr2[i10 + 1];
                    m26035a(str2);
                    m26036b(str3, str2);
                    if (i10 == iM6870k) {
                        break;
                    }
                    i10 += 2;
                }
            }
            return new C19599t(strArr2);
        }
    }

    public C19599t(String[] strArr) {
        this.f63044a = strArr;
    }

    /* JADX INFO: renamed from: d */
    public final String m26022d(String name) {
        C19981l.m26525g(name, "name");
        String[] strArr = this.f63044a;
        int length = strArr.length - 2;
        int iM6870k = C4569o.m6870k(length, 0, -2);
        if (iM6870k > length) {
            return null;
        }
        while (!C1732w.m2980y(name, strArr[length], true)) {
            if (length == iM6870k) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    /* JADX INFO: renamed from: e */
    public final String m26023e(int i10) {
        return this.f63044a[i10 * 2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C19599t) {
            return Arrays.equals(this.f63044a, ((C19599t) obj).f63044a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final a m26024f() {
        a aVar = new a();
        C10080s.m14401E(aVar.f63045a, this.f63044a);
        return aVar;
    }

    /* JADX INFO: renamed from: g */
    public final TreeMap m26025g() {
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        C19981l.m26524f(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        TreeMap treeMap = new TreeMap(CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            String strM26023e = m26023e(i10);
            Locale US = Locale.US;
            C19981l.m26524f(US, "US");
            String lowerCase = strM26023e.toLowerCase(US);
            C19981l.m26524f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(m26026q(i10));
        }
        return treeMap;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f63044a);
    }

    @Override // java.lang.Iterable
    public final Iterator<Pair<? extends String, ? extends String>> iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i10 = 0; i10 < size; i10++) {
            pairArr[i10] = new Pair(m26023e(i10), m26026q(i10));
        }
        return C0748c.m1378s(pairArr);
    }

    /* JADX INFO: renamed from: q */
    public final String m26026q(int i10) {
        return this.f63044a[(i10 * 2) + 1];
    }

    /* JADX INFO: renamed from: s */
    public final List<String> m26027s(String name) {
        C19981l.m26525g(name, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            if (name.equalsIgnoreCase(m26023e(i10))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m26026q(i10));
            }
        }
        if (arrayList == null) {
            return C10085x.f36819a;
        }
        List<String> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        C19981l.m26524f(listUnmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        return listUnmodifiableList;
    }

    public final int size() {
        return this.f63044a.length / 2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            String strM26023e = m26023e(i10);
            String strM26026q = m26026q(i10);
            sb2.append(strM26023e);
            sb2.append(": ");
            if (C19958b.m26475q(strM26023e)) {
                strM26026q = "██";
            }
            sb2.append(strM26026q);
            sb2.append("\n");
        }
        String string = sb2.toString();
        C19981l.m26524f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}

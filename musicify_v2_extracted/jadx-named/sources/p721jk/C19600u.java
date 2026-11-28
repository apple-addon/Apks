package p721jk;

import bi.C10077p;
import com.apple.android.music.playback.C13449BR;
import java.io.EOFException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p039Bh.C0404b;
import p118F9.C1365k;
import p149Gj.C1708A;
import p149Gj.C1709B;
import p149Gj.C1732w;
import p195J3.C2491c;
import p739kk.C19958b;
import p902ui.C23533d;
import p902ui.C23539j;
import p939wk.C24742f;

/* JADX INFO: renamed from: jk.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19600u {

    /* JADX INFO: renamed from: k */
    public static final char[] f63046k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    public final String f63047a;

    /* JADX INFO: renamed from: b */
    public final String f63048b;

    /* JADX INFO: renamed from: c */
    public final String f63049c;

    /* JADX INFO: renamed from: d */
    public final String f63050d;

    /* JADX INFO: renamed from: e */
    public final int f63051e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f63052f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f63053g;

    /* JADX INFO: renamed from: h */
    public final String f63054h;

    /* JADX INFO: renamed from: i */
    public final String f63055i;

    /* JADX INFO: renamed from: j */
    public final boolean f63056j;

    /* JADX INFO: renamed from: jk.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public String f63057a;

        /* JADX INFO: renamed from: d */
        public String f63060d;

        /* JADX INFO: renamed from: f */
        public final ArrayList f63062f;

        /* JADX INFO: renamed from: g */
        public ArrayList f63063g;

        /* JADX INFO: renamed from: h */
        public String f63064h;

        /* JADX INFO: renamed from: b */
        public String f63058b = "";

        /* JADX INFO: renamed from: c */
        public String f63059c = "";

        /* JADX INFO: renamed from: e */
        public int f63061e = -1;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f63062f = arrayList;
            arrayList.add("");
        }

        /* JADX INFO: renamed from: a */
        public final void m26047a(String name, String str) {
            C19981l.m26525g(name, "name");
            if (this.f63063g == null) {
                this.f63063g = new ArrayList();
            }
            ArrayList arrayList = this.f63063g;
            C19981l.m26522d(arrayList);
            arrayList.add(b.m26051a(0, 0, 219, name, " !\"#$&'(),/:;<=>?@[]\\^`{|}~"));
            ArrayList arrayList2 = this.f63063g;
            C19981l.m26522d(arrayList2);
            arrayList2.add(str != null ? b.m26051a(0, 0, 219, str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~") : null);
        }

        /* JADX INFO: renamed from: b */
        public final C19600u m26048b() {
            ArrayList arrayList;
            String str = this.f63057a;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            String strM26053c = b.m26053c(0, 0, this.f63058b, 7);
            String strM26053c2 = b.m26053c(0, 0, this.f63059c, 7);
            String str2 = this.f63060d;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iM26049c = m26049c();
            ArrayList arrayList2 = this.f63062f;
            ArrayList arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(b.m26053c(0, 0, (String) it.next(), 7));
            }
            ArrayList<String> arrayList4 = this.f63063g;
            if (arrayList4 != null) {
                ArrayList arrayList5 = new ArrayList(C10077p.m14397A(arrayList4, 10));
                for (String str3 : arrayList4) {
                    arrayList5.add(str3 != null ? b.m26053c(0, 0, str3, 3) : null);
                }
                arrayList = arrayList5;
            } else {
                arrayList = null;
            }
            String str4 = this.f63064h;
            return new C19600u(str, strM26053c, strM26053c2, str2, iM26049c, arrayList3, arrayList, str4 != null ? b.m26053c(0, 0, str4, 7) : null, toString());
        }

        /* JADX INFO: renamed from: c */
        public final int m26049c() {
            int i10 = this.f63061e;
            if (i10 != -1) {
                return i10;
            }
            String str = this.f63057a;
            C19981l.m26522d(str);
            if (str.equals("http")) {
                return 80;
            }
            if (str.equals("https")) {
                return C13449BR.titleResId;
            }
            return -1;
        }

        /* JADX WARN: Code duplicated, block: B:106:0x01c6  */
        /* JADX WARN: Code duplicated, block: B:108:0x01ce A[LOOP:5: B:108:0x01ce->B:241:?, LOOP_START, PHI: r1
          0x01ce: PHI (r1v17 int) = (r1v7 int), (r1v18 int) binds: [B:107:0x01cc, B:241:?] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:110:0x01d2  */
        /* JADX WARN: Code duplicated, block: B:113:0x01dd  */
        /* JADX WARN: Code duplicated, block: B:120:0x01ed  */
        /* JADX WARN: Code duplicated, block: B:127:0x020a  */
        /* JADX WARN: Code duplicated, block: B:131:0x0211  */
        /* JADX WARN: Code duplicated, block: B:133:0x0233  */
        /* JADX WARN: Code duplicated, block: B:135:0x0249  */
        /* JADX WARN: Code duplicated, block: B:136:0x024c  */
        /* JADX WARN: Code duplicated, block: B:138:0x0252  */
        /* JADX WARN: Code duplicated, block: B:139:0x0255  */
        /* JADX WARN: Code duplicated, block: B:143:0x025c  */
        /* JADX WARN: Code duplicated, block: B:198:0x035a  */
        /* JADX WARN: Code duplicated, block: B:235:0x01e6 A[EDGE_INSN: B:235:0x01e6->B:118:0x01e6 BREAK  A[LOOP:4: B:105:0x01c4->B:116:0x01e2], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:236:0x01e5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:238:0x01e2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:239:0x01da A[EDGE_INSN: B:239:0x01da->B:112:0x01da BREAK  A[LOOP:5: B:108:0x01ce->B:241:?], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:39:0x007f  */
        /* JADX WARN: Code duplicated, block: B:75:0x013a  */
        /* JADX WARN: Code duplicated, block: B:78:0x0145  */
        /* JADX WARN: Code duplicated, block: B:80:0x014b  */
        /* JADX INFO: renamed from: d */
        public final void m26050d(C19600u c19600u, String input) {
            int i10;
            int i11;
            int iM26464f;
            byte bCharAt;
            int i12;
            int i13;
            String str;
            int i14;
            int i15;
            char cCharAt;
            char cCharAt2;
            C19981l.m26525g(input, "input");
            byte[] bArr = C19958b.f64575a;
            int iM26472n = C19958b.m26472n(0, input.length(), input);
            int iM26473o = C19958b.m26473o(iM26472n, input.length(), input);
            if (iM26473o - iM26472n < 2) {
                i10 = -1;
                break;
            }
            char cCharAt3 = input.charAt(iM26472n);
            char c10 = 'a';
            if ((C19981l.m26526h(cCharAt3, 97) < 0 || C19981l.m26526h(cCharAt3, 122) > 0) && (C19981l.m26526h(cCharAt3, 65) < 0 || C19981l.m26526h(cCharAt3, 90) > 0)) {
                i10 = -1;
                break;
            }
            i10 = iM26472n + 1;
            while (true) {
                if (i10 < iM26473o) {
                    char cCharAt4 = input.charAt(i10);
                    if ((c10 > cCharAt4 || cCharAt4 >= '{') && (('A' > cCharAt4 || cCharAt4 >= '[') && !(('0' <= cCharAt4 && cCharAt4 < ':') || cCharAt4 == '+' || cCharAt4 == '-' || cCharAt4 == '.'))) {
                        if (cCharAt4 != ':') {
                            break;
                        } else {
                            break;
                        }
                    } else {
                        i10++;
                        c10 = 'a';
                    }
                }
                i10 = -1;
                break;
            }
            if (i10 == -1) {
                if (c19600u == null) {
                    throw new IllegalArgumentException(C0001b.m5e("Expected URL scheme 'http' or 'https' but no scheme was found for ", input.length() > 6 ? C1709B.m2886q0(6, input).concat("...") : input));
                }
                this.f63057a = c19600u.f63047a;
            } else if (C1732w.m2972D(input, "https:", iM26472n, true)) {
                this.f63057a = "https";
                iM26472n += 6;
            } else {
                if (!C1732w.m2972D(input, "http:", iM26472n, true)) {
                    StringBuilder sb2 = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                    String strSubstring = input.substring(0, i10);
                    C19981l.m26524f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb2.append(strSubstring);
                    sb2.append('\'');
                    throw new IllegalArgumentException(sb2.toString());
                }
                this.f63057a = "http";
                iM26472n += 5;
            }
            int i16 = 0;
            for (int i17 = iM26472n; i17 < iM26473o && ((cCharAt2 = input.charAt(i17)) == '\\' || cCharAt2 == '/'); i17++) {
                i16++;
            }
            ArrayList arrayList = this.f63062f;
            char c11 = '#';
            if (i16 >= 2 || c19600u == null) {
                i11 = iM26472n + i16;
                boolean z10 = false;
                boolean z11 = false;
                while (true) {
                    iM26464f = C19958b.m26464f(i11, iM26473o, input, "@/\\?#");
                    if (iM26464f != iM26473o) {
                        bCharAt = input.charAt(iM26464f);
                    } else {
                        bCharAt = -1;
                    }
                    if (bCharAt != -1 || bCharAt == c11 || bCharAt == 47 || bCharAt == 92 || bCharAt == 63) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (z10) {
                            this.f63059c += "%40" + b.m26051a(i11, iM26464f, 240, input, " \"':;<=>@[]^`{}|/\\?#");
                            z10 = z10;
                        } else {
                            boolean z12 = z10;
                            int iM26465g = C19958b.m26465g(input, ':', i11, iM26464f);
                            String strM26051a = b.m26051a(i11, iM26465g, 240, input, " \"':;<=>@[]^`{}|/\\?#");
                            if (z11) {
                                strM26051a = C1365k.m2299c(new StringBuilder(), this.f63058b, "%40", strM26051a);
                            }
                            this.f63058b = strM26051a;
                            if (iM26465g != iM26464f) {
                                this.f63059c = b.m26051a(iM26465g + 1, iM26464f, 240, input, " \"':;<=>@[]^`{}|/\\?#");
                                z10 = true;
                            } else {
                                z10 = z12;
                            }
                            z11 = true;
                        }
                        i11 = iM26464f + 1;
                        c11 = '#';
                    }
                }
                i12 = i11;
                while (true) {
                    if (i12 >= iM26464f) {
                        i12 = iM26464f;
                        break;
                    }
                    cCharAt = input.charAt(i12);
                    if (cCharAt == '[') {
                        if (cCharAt == ':') {
                            break;
                        }
                    } else {
                        do {
                            i12++;
                            if (i12 < iM26464f) {
                                break;
                            }
                        } while (input.charAt(i12) != ']');
                    }
                    i12++;
                }
                i13 = i12 + 1;
                if (i13 < iM26464f) {
                    this.f63060d = C0404b.m730k(b.m26053c(i11, i12, input, 4));
                    try {
                        i15 = Integer.parseInt(b.m26051a(i13, iM26464f, C13449BR.isProfileEditMode, input, ""));
                        if (1 <= i15 || i15 >= 65536) {
                            i15 = -1;
                        }
                    } catch (NumberFormatException unused) {
                    }
                    this.f63061e = i15;
                    if (i15 == -1) {
                        StringBuilder sb3 = new StringBuilder("Invalid URL port: \"");
                        String strSubstring2 = input.substring(i13, iM26464f);
                        C19981l.m26524f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb3.append(strSubstring2);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString().toString());
                    }
                } else {
                    this.f63060d = C0404b.m730k(b.m26053c(i11, i12, input, 4));
                    str = this.f63057a;
                    C19981l.m26522d(str);
                    if (str.equals("http")) {
                        i14 = 80;
                    } else if (str.equals("https")) {
                        i14 = C13449BR.titleResId;
                    } else {
                        i14 = -1;
                    }
                    this.f63061e = i14;
                }
                if (this.f63060d != null) {
                    StringBuilder sb4 = new StringBuilder("Invalid URL host: \"");
                    String strSubstring3 = input.substring(i11, i12);
                    C19981l.m26524f(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb4.append(strSubstring3);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
                iM26472n = iM26464f;
            } else if (C19981l.m26521c(c19600u.f63047a, this.f63057a)) {
                this.f63058b = c19600u.m26042e();
                this.f63059c = c19600u.m26038a();
                this.f63060d = c19600u.f63050d;
                this.f63061e = c19600u.f63051e;
                arrayList.clear();
                arrayList.addAll(c19600u.m26040c());
                if (iM26472n == iM26473o || input.charAt(iM26472n) == '#') {
                    String strM26041d = c19600u.m26041d();
                    this.f63063g = strM26041d != null ? b.m26054d(b.m26051a(0, 0, C13449BR.isDarkArtwork, strM26041d, " \"'<>#")) : null;
                }
            } else {
                i11 = iM26472n + i16;
                boolean z13 = false;
                boolean z14 = false;
                while (true) {
                    iM26464f = C19958b.m26464f(i11, iM26473o, input, "@/\\?#");
                    if (iM26464f != iM26473o) {
                        bCharAt = input.charAt(iM26464f);
                    } else {
                        bCharAt = -1;
                    }
                    if (bCharAt != -1) {
                        break;
                    } else {
                        break;
                    }
                }
                i12 = i11;
                while (true) {
                    if (i12 >= iM26464f) {
                        i12 = iM26464f;
                        break;
                    }
                    cCharAt = input.charAt(i12);
                    if (cCharAt == '[') {
                        if (cCharAt == ':') {
                            break;
                            break;
                        }
                    } else {
                        do {
                            i12++;
                            if (i12 < iM26464f) {
                                break;
                                break;
                            }
                        } while (input.charAt(i12) != ']');
                    }
                    i12++;
                }
                i13 = i12 + 1;
                if (i13 < iM26464f) {
                    this.f63060d = C0404b.m730k(b.m26053c(i11, i12, input, 4));
                    i15 = Integer.parseInt(b.m26051a(i13, iM26464f, C13449BR.isProfileEditMode, input, ""));
                    if (1 <= i15) {
                        i15 = -1;
                    } else {
                        i15 = -1;
                    }
                    this.f63061e = i15;
                    if (i15 == -1) {
                        StringBuilder sb5 = new StringBuilder("Invalid URL port: \"");
                        String strSubstring4 = input.substring(i13, iM26464f);
                        C19981l.m26524f(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb5.append(strSubstring4);
                        sb5.append('\"');
                        throw new IllegalArgumentException(sb5.toString().toString());
                    }
                } else {
                    this.f63060d = C0404b.m730k(b.m26053c(i11, i12, input, 4));
                    str = this.f63057a;
                    C19981l.m26522d(str);
                    if (str.equals("http")) {
                        i14 = 80;
                    } else if (str.equals("https")) {
                        i14 = C13449BR.titleResId;
                    } else {
                        i14 = -1;
                    }
                    this.f63061e = i14;
                }
                if (this.f63060d != null) {
                    StringBuilder sb6 = new StringBuilder("Invalid URL host: \"");
                    String strSubstring5 = input.substring(i11, i12);
                    C19981l.m26524f(strSubstring5, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb6.append(strSubstring5);
                    sb6.append('\"');
                    throw new IllegalArgumentException(sb6.toString().toString());
                }
                iM26472n = iM26464f;
            }
            int iM26464f2 = C19958b.m26464f(iM26472n, iM26473o, input, "?#");
            if (iM26472n != iM26464f2) {
                char cCharAt5 = input.charAt(iM26472n);
                if (cCharAt5 == '/' || cCharAt5 == '\\') {
                    arrayList.clear();
                    arrayList.add("");
                    iM26472n++;
                } else {
                    arrayList.set(arrayList.size() - 1, "");
                }
                while (iM26472n < iM26464f2) {
                    int iM26464f3 = C19958b.m26464f(iM26472n, iM26464f2, input, "/\\");
                    boolean z15 = iM26464f3 < iM26464f2;
                    String strM26051a2 = b.m26051a(iM26472n, iM26464f3, 240, input, " \"<>^`{}|/\\?#");
                    if (!strM26051a2.equals(".") && !strM26051a2.equalsIgnoreCase("%2e")) {
                        if (!strM26051a2.equals("..") && !strM26051a2.equalsIgnoreCase("%2e.") && !strM26051a2.equalsIgnoreCase(".%2e") && !strM26051a2.equalsIgnoreCase("%2e%2e")) {
                            if (((CharSequence) C2491c.m3973b(1, arrayList)).length() == 0) {
                                arrayList.set(arrayList.size() - 1, strM26051a2);
                            } else {
                                arrayList.add(strM26051a2);
                            }
                            if (z15) {
                                arrayList.add("");
                            }
                        } else if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                            arrayList.add("");
                        } else {
                            arrayList.set(arrayList.size() - 1, "");
                        }
                    }
                    iM26472n = z15 ? iM26464f3 + 1 : iM26464f3;
                }
            }
            if (iM26464f2 < iM26473o && input.charAt(iM26464f2) == '?') {
                int iM26465g2 = C19958b.m26465g(input, '#', iM26464f2, iM26473o);
                this.f63063g = b.m26054d(b.m26051a(iM26464f2 + 1, iM26465g2, C13449BR.isButtonEnabled, input, " \"'<>#"));
                iM26464f2 = iM26465g2;
            }
            if (iM26464f2 >= iM26473o || input.charAt(iM26464f2) != '#') {
                return;
            }
            this.f63064h = b.m26051a(iM26464f2 + 1, iM26473o, C13449BR.hideTitle, input, "");
        }

        /* JADX WARN: Code duplicated, block: B:34:0x008b  */
        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            String str = this.f63057a;
            if (str != null) {
                sb2.append(str);
                sb2.append("://");
            } else {
                sb2.append("//");
            }
            if (this.f63058b.length() > 0 || this.f63059c.length() > 0) {
                sb2.append(this.f63058b);
                if (this.f63059c.length() > 0) {
                    sb2.append(':');
                    sb2.append(this.f63059c);
                }
                sb2.append('@');
            }
            String str2 = this.f63060d;
            if (str2 != null) {
                if (C1708A.m2850G(str2, ':')) {
                    sb2.append('[');
                    sb2.append(this.f63060d);
                    sb2.append(']');
                } else {
                    sb2.append(this.f63060d);
                }
            }
            int i10 = -1;
            if (this.f63061e != -1 || this.f63057a != null) {
                int iM26049c = m26049c();
                String str3 = this.f63057a;
                if (str3 == null) {
                    sb2.append(':');
                    sb2.append(iM26049c);
                } else {
                    if (str3.equals("http")) {
                        i10 = 80;
                    } else if (str3.equals("https")) {
                        i10 = C13449BR.titleResId;
                    }
                    if (iM26049c != i10) {
                        sb2.append(':');
                        sb2.append(iM26049c);
                    }
                }
            }
            ArrayList arrayList = this.f63062f;
            C19981l.m26525g(arrayList, "<this>");
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                sb2.append('/');
                sb2.append((String) arrayList.get(i11));
            }
            if (this.f63063g != null) {
                sb2.append('?');
                ArrayList arrayList2 = this.f63063g;
                C19981l.m26522d(arrayList2);
                b.m26055e(arrayList2, sb2);
            }
            if (this.f63064h != null) {
                sb2.append('#');
                sb2.append(this.f63064h);
            }
            String string = sb2.toString();
            C19981l.m26524f(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }
    }

    /* JADX INFO: renamed from: jk.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static String m26051a(int i10, int i11, int i12, String str, String str2) throws EOFException {
            int i13 = (i12 & 1) != 0 ? 0 : i10;
            int length = (i12 & 2) != 0 ? str.length() : i11;
            boolean z10 = (i12 & 8) == 0;
            boolean z11 = (i12 & 16) == 0;
            boolean z12 = (i12 & 32) == 0;
            boolean z13 = (i12 & 64) == 0;
            C19981l.m26525g(str, "<this>");
            int iCharCount = i13;
            while (iCharCount < length) {
                int iCodePointAt = str.codePointAt(iCharCount);
                int i14 = 32;
                int i15 = 128;
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z13) || C1708A.m2850G(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z10 || (z11 && !m26052b(iCharCount, length, str)))) || (iCodePointAt == 43 && z12)))) {
                    C24742f c24742f = new C24742f();
                    c24742f.m30786L0(i13, iCharCount, str);
                    C24742f c24742f2 = null;
                    while (iCharCount < length) {
                        int iCodePointAt2 = str.codePointAt(iCharCount);
                        if (!z10 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                            if (iCodePointAt2 == 43 && z12) {
                                c24742f.m30787M0(z10 ? "+" : "%2B");
                            } else if (iCodePointAt2 < i14 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i15 && !z13) || C1708A.m2850G(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z10 || (z11 && !m26052b(iCharCount, length, str)))))) {
                                if (c24742f2 == null) {
                                    c24742f2 = new C24742f();
                                }
                                c24742f2.m30788N0(iCodePointAt2);
                                while (!c24742f2.m30796h()) {
                                    byte bM30801m = c24742f2.m30801m();
                                    c24742f.m30804o0(37);
                                    char[] cArr = C19600u.f63046k;
                                    c24742f.m30804o0(cArr[((bM30801m & 255) >> 4) & 15]);
                                    c24742f.m30804o0(cArr[bM30801m & 15]);
                                }
                            } else {
                                c24742f.m30788N0(iCodePointAt2);
                            }
                        }
                        iCharCount += Character.charCount(iCodePointAt2);
                        i14 = 32;
                        i15 = 128;
                    }
                    return c24742f.m30812z();
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strSubstring = str.substring(i13, length);
            C19981l.m26524f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m26052b(int i10, int i11, String str) {
            int i12 = i10 + 2;
            return i12 < i11 && str.charAt(i10) == '%' && C19958b.m26476r(str.charAt(i10 + 1)) != -1 && C19958b.m26476r(str.charAt(i12)) != -1;
        }

        /* JADX INFO: renamed from: c */
        public static String m26053c(int i10, int i11, String str, int i12) {
            int i13;
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = str.length();
            }
            boolean z10 = (i12 & 4) == 0;
            C19981l.m26525g(str, "<this>");
            int iCharCount = i10;
            while (iCharCount < i11) {
                char cCharAt = str.charAt(iCharCount);
                if (cCharAt == '%' || (cCharAt == '+' && z10)) {
                    C24742f c24742f = new C24742f();
                    c24742f.m30786L0(i10, iCharCount, str);
                    while (iCharCount < i11) {
                        int iCodePointAt = str.codePointAt(iCharCount);
                        if (iCodePointAt == 37 && (i13 = iCharCount + 2) < i11) {
                            int iM26476r = C19958b.m26476r(str.charAt(iCharCount + 1));
                            int iM26476r2 = C19958b.m26476r(str.charAt(i13));
                            if (iM26476r == -1 || iM26476r2 == -1) {
                                c24742f.m30788N0(iCodePointAt);
                                iCharCount += Character.charCount(iCodePointAt);
                            } else {
                                c24742f.m30804o0((iM26476r << 4) + iM26476r2);
                                iCharCount = Character.charCount(iCodePointAt) + i13;
                            }
                        } else if (iCodePointAt == 43 && z10) {
                            c24742f.m30804o0(32);
                            iCharCount++;
                        } else {
                            c24742f.m30788N0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        }
                    }
                    return c24742f.m30812z();
                }
                iCharCount++;
            }
            String strSubstring = str.substring(i10, i11);
            C19981l.m26524f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        /* JADX INFO: renamed from: d */
        public static ArrayList m26054d(String str) {
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i10 <= str.length()) {
                int iM2857N = C1708A.m2857N(str, '&', i10, 4);
                if (iM2857N == -1) {
                    iM2857N = str.length();
                }
                int iM2857N2 = C1708A.m2857N(str, '=', i10, 4);
                if (iM2857N2 == -1 || iM2857N2 > iM2857N) {
                    String strSubstring = str.substring(i10, iM2857N);
                    C19981l.m26524f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str.substring(i10, iM2857N2);
                    C19981l.m26524f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str.substring(iM2857N2 + 1, iM2857N);
                    C19981l.m26524f(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                }
                i10 = iM2857N + 1;
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: e */
        public static void m26055e(ArrayList arrayList, StringBuilder sb2) {
            C19981l.m26525g(arrayList, "<this>");
            C23533d c23533dM29865m = C23539j.m29865m(2, C23539j.m29866n(0, arrayList.size()));
            int i10 = c23533dM29865m.f78732a;
            int i11 = c23533dM29865m.f78733b;
            int i12 = c23533dM29865m.f78734c;
            if ((i12 <= 0 || i10 > i11) && (i12 >= 0 || i11 > i10)) {
                return;
            }
            while (true) {
                String str = (String) arrayList.get(i10);
                String str2 = (String) arrayList.get(i10 + 1);
                if (i10 > 0) {
                    sb2.append('&');
                }
                sb2.append(str);
                if (str2 != null) {
                    sb2.append('=');
                    sb2.append(str2);
                }
                if (i10 == i11) {
                    return;
                } else {
                    i10 += i12;
                }
            }
        }
    }

    public C19600u(String scheme, String str, String str2, String host, int i10, ArrayList arrayList, ArrayList arrayList2, String str3, String str4) {
        C19981l.m26525g(scheme, "scheme");
        C19981l.m26525g(host, "host");
        this.f63047a = scheme;
        this.f63048b = str;
        this.f63049c = str2;
        this.f63050d = host;
        this.f63051e = i10;
        this.f63052f = arrayList;
        this.f63053g = arrayList2;
        this.f63054h = str3;
        this.f63055i = str4;
        this.f63056j = scheme.equals("https");
    }

    /* JADX INFO: renamed from: a */
    public final String m26038a() {
        if (this.f63049c.length() == 0) {
            return "";
        }
        int length = this.f63047a.length() + 3;
        String str = this.f63055i;
        String strSubstring = str.substring(C1708A.m2857N(str, ':', length, 4) + 1, C1708A.m2857N(str, '@', 0, 6));
        C19981l.m26524f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: b */
    public final String m26039b() {
        int length = this.f63047a.length() + 3;
        String str = this.f63055i;
        int iM2857N = C1708A.m2857N(str, '/', length, 4);
        String strSubstring = str.substring(iM2857N, C19958b.m26464f(iM2857N, str.length(), str, "?#"));
        C19981l.m26524f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m26040c() {
        int length = this.f63047a.length() + 3;
        String str = this.f63055i;
        int iM2857N = C1708A.m2857N(str, '/', length, 4);
        int iM26464f = C19958b.m26464f(iM2857N, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iM2857N < iM26464f) {
            int i10 = iM2857N + 1;
            int iM26465g = C19958b.m26465g(str, '/', i10, iM26464f);
            String strSubstring = str.substring(i10, iM26465g);
            C19981l.m26524f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iM2857N = iM26465g;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final String m26041d() {
        if (this.f63053g == null) {
            return null;
        }
        String str = this.f63055i;
        int iM2857N = C1708A.m2857N(str, '?', 0, 6) + 1;
        String strSubstring = str.substring(iM2857N, C19958b.m26465g(str, '#', iM2857N, str.length()));
        C19981l.m26524f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: e */
    public final String m26042e() {
        if (this.f63048b.length() == 0) {
            return "";
        }
        int length = this.f63047a.length() + 3;
        String str = this.f63055i;
        String strSubstring = str.substring(length, C19958b.m26464f(length, str.length(), str, ":@"));
        C19981l.m26524f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C19600u) && C19981l.m26521c(((C19600u) obj).f63055i, this.f63055i);
    }

    /* JADX INFO: renamed from: f */
    public final a m26043f() {
        int i10;
        a aVar = new a();
        String scheme = this.f63047a;
        aVar.f63057a = scheme;
        aVar.f63058b = m26042e();
        aVar.f63059c = m26038a();
        aVar.f63060d = this.f63050d;
        C19981l.m26525g(scheme, "scheme");
        if (scheme.equals("http")) {
            i10 = 80;
        } else {
            i10 = scheme.equals("https") ? C13449BR.titleResId : -1;
        }
        int i11 = this.f63051e;
        aVar.f63061e = i11 != i10 ? i11 : -1;
        ArrayList arrayList = aVar.f63062f;
        arrayList.clear();
        arrayList.addAll(m26040c());
        String strM26041d = m26041d();
        String strSubstring = null;
        aVar.f63063g = strM26041d != null ? b.m26054d(b.m26051a(0, 0, C13449BR.isDarkArtwork, strM26041d, " \"'<>#")) : null;
        if (this.f63054h != null) {
            String str = this.f63055i;
            strSubstring = str.substring(C1708A.m2857N(str, '#', 0, 6) + 1);
            C19981l.m26524f(strSubstring, "this as java.lang.String).substring(startIndex)");
        }
        aVar.f63064h = strSubstring;
        return aVar;
    }

    /* JADX INFO: renamed from: g */
    public final a m26044g(String link) {
        C19981l.m26525g(link, "link");
        try {
            a aVar = new a();
            aVar.m26050d(this, link);
            return aVar;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public final String m26045h() {
        a aVarM26044g = m26044g("/...");
        C19981l.m26522d(aVarM26044g);
        aVarM26044g.f63058b = b.m26051a(0, 0, C13449BR.isSeeAllVisible, "", " \"':;<=>@[]^`{}|/\\?#");
        aVarM26044g.f63059c = b.m26051a(0, 0, C13449BR.isSeeAllVisible, "", " \"':;<=>@[]^`{}|/\\?#");
        return aVarM26044g.m26048b().f63055i;
    }

    public final int hashCode() {
        return this.f63055i.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final URI m26046i() {
        String strReplaceAll;
        a aVarM26043f = m26043f();
        String str = aVarM26043f.f63060d;
        if (str != null) {
            Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
            C19981l.m26524f(patternCompile, "compile(...)");
            strReplaceAll = patternCompile.matcher(str).replaceAll("");
            C19981l.m26524f(strReplaceAll, "replaceAll(...)");
        } else {
            strReplaceAll = null;
        }
        aVarM26043f.f63060d = strReplaceAll;
        ArrayList arrayList = aVarM26043f.f63062f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.set(i10, b.m26051a(0, 0, C13449BR.isFollowButtonInactive, (String) arrayList.get(i10), "[]"));
        }
        ArrayList arrayList2 = aVarM26043f.f63063g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                String str2 = (String) arrayList2.get(i11);
                arrayList2.set(i11, str2 != null ? b.m26051a(0, 0, C13449BR.inLibrary, str2, "\\^`{|}") : null);
            }
        }
        String str3 = aVarM26043f.f63064h;
        aVarM26043f.f63064h = str3 != null ? b.m26051a(0, 0, C13449BR.heroBGColor, str3, " \"#<>\\^`{|}") : null;
        String string = aVarM26043f.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e10) {
            try {
                Pattern patternCompile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                C19981l.m26524f(patternCompile2, "compile(...)");
                String strReplaceAll2 = patternCompile2.matcher(string).replaceAll("");
                C19981l.m26524f(strReplaceAll2, "replaceAll(...)");
                URI uriCreate = URI.create(strReplaceAll2);
                C19981l.m26524f(uriCreate, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final String toString() {
        return this.f63055i;
    }
}

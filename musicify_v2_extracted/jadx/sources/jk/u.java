package jk;

import J3.C1330c;
import com.apple.android.music.playback.BR;
import java.io.EOFException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import wk.C6716f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final char[] f61451k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f61453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f61456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f61457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f61458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f61459h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f61460i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f61461j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f61462a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f61465d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ArrayList f61467f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ArrayList f61468g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f61469h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f61463b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f61464c = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f61466e = -1;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f61467f = arrayList;
            arrayList.add("");
        }

        public final void a(String name, String str) {
            kotlin.jvm.internal.l.g(name, "name");
            if (this.f61468g == null) {
                this.f61468g = new ArrayList();
            }
            ArrayList arrayList = this.f61468g;
            kotlin.jvm.internal.l.d(arrayList);
            arrayList.add(b.a(0, 0, 219, name, " !\"#$&'(),/:;<=>?@[]\\^`{|}~"));
            ArrayList arrayList2 = this.f61468g;
            kotlin.jvm.internal.l.d(arrayList2);
            arrayList2.add(str != null ? b.a(0, 0, 219, str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~") : null);
        }

        public final u b() {
            ArrayList arrayList;
            String str = this.f61462a;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            String strC = b.c(0, 0, this.f61463b, 7);
            String strC2 = b.c(0, 0, this.f61464c, 7);
            String str2 = this.f61465d;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iC = c();
            ArrayList arrayList2 = this.f61467f;
            ArrayList arrayList3 = new ArrayList(p042bi.p.A(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(b.c(0, 0, (String) it.next(), 7));
            }
            ArrayList<String> arrayList4 = this.f61468g;
            if (arrayList4 != null) {
                ArrayList arrayList5 = new ArrayList(p042bi.p.A(arrayList4, 10));
                for (String str3 : arrayList4) {
                    arrayList5.add(str3 != null ? b.c(0, 0, str3, 3) : null);
                }
                arrayList = arrayList5;
            } else {
                arrayList = null;
            }
            String str4 = this.f61469h;
            return new u(str, strC, strC2, str2, iC, arrayList3, arrayList, str4 != null ? b.c(0, 0, str4, 7) : null, toString());
        }

        public final int c() {
            int i10 = this.f61466e;
            if (i10 != -1) {
                return i10;
            }
            String str = this.f61462a;
            kotlin.jvm.internal.l.d(str);
            if (str.equals("http")) {
                return 80;
            }
            if (str.equals("https")) {
                return BR.titleResId;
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
        public final void d(u uVar, String input) {
            int i10;
            int i11;
            int iF;
            byte bCharAt;
            int i12;
            int i13;
            String str;
            int i14;
            int i15;
            char cCharAt;
            char cCharAt2;
            kotlin.jvm.internal.l.g(input, "input");
            byte[] bArr = kk.b.f62957a;
            int iN = kk.b.n(0, input.length(), input);
            int iO = kk.b.o(iN, input.length(), input);
            if (iO - iN < 2) {
                i10 = -1;
                break;
            }
            char cCharAt3 = input.charAt(iN);
            char c10 = 'a';
            if ((kotlin.jvm.internal.l.h(cCharAt3, 97) < 0 || kotlin.jvm.internal.l.h(cCharAt3, 122) > 0) && (kotlin.jvm.internal.l.h(cCharAt3, 65) < 0 || kotlin.jvm.internal.l.h(cCharAt3, 90) > 0)) {
                i10 = -1;
                break;
            }
            i10 = iN + 1;
            while (true) {
                if (i10 < iO) {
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
                if (uVar == null) {
                    throw new IllegalArgumentException(A.b.e("Expected URL scheme 'http' or 'https' but no scheme was found for ", input.length() > 6 ? Gj.B.q0(6, input).concat("...") : input));
                }
                this.f61462a = uVar.f61452a;
            } else if (Gj.w.D(input, "https:", iN, true)) {
                this.f61462a = "https";
                iN += 6;
            } else {
                if (!Gj.w.D(input, "http:", iN, true)) {
                    StringBuilder sb2 = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                    String strSubstring = input.substring(0, i10);
                    kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb2.append(strSubstring);
                    sb2.append('\'');
                    throw new IllegalArgumentException(sb2.toString());
                }
                this.f61462a = "http";
                iN += 5;
            }
            int i16 = 0;
            for (int i17 = iN; i17 < iO && ((cCharAt2 = input.charAt(i17)) == '\\' || cCharAt2 == '/'); i17++) {
                i16++;
            }
            ArrayList arrayList = this.f61467f;
            char c11 = '#';
            if (i16 >= 2 || uVar == null) {
                i11 = iN + i16;
                boolean z10 = false;
                boolean z11 = false;
                while (true) {
                    iF = kk.b.f(i11, iO, input, "@/\\?#");
                    if (iF != iO) {
                        bCharAt = input.charAt(iF);
                    } else {
                        bCharAt = -1;
                    }
                    if (bCharAt != -1 || bCharAt == c11 || bCharAt == 47 || bCharAt == 92 || bCharAt == 63) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (z10) {
                            this.f61464c += "%40" + b.a(i11, iF, 240, input, " \"':;<=>@[]^`{}|/\\?#");
                            z10 = z10;
                        } else {
                            boolean z12 = z10;
                            int iG = kk.b.g(input, ':', i11, iF);
                            String strA = b.a(i11, iG, 240, input, " \"':;<=>@[]^`{}|/\\?#");
                            if (z11) {
                                strA = F9.k.c(new StringBuilder(), this.f61463b, "%40", strA);
                            }
                            this.f61463b = strA;
                            if (iG != iF) {
                                this.f61464c = b.a(iG + 1, iF, 240, input, " \"':;<=>@[]^`{}|/\\?#");
                                z10 = true;
                            } else {
                                z10 = z12;
                            }
                            z11 = true;
                        }
                        i11 = iF + 1;
                        c11 = '#';
                    }
                }
                i12 = i11;
                while (true) {
                    if (i12 >= iF) {
                        i12 = iF;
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
                            if (i12 < iF) {
                                break;
                            }
                        } while (input.charAt(i12) != ']');
                    }
                    i12++;
                }
                i13 = i12 + 1;
                if (i13 < iF) {
                    this.f61465d = Bh.b.k(b.c(i11, i12, input, 4));
                    try {
                        i15 = Integer.parseInt(b.a(i13, iF, BR.isProfileEditMode, input, ""));
                        if (1 <= i15 || i15 >= 65536) {
                            i15 = -1;
                        }
                    } catch (NumberFormatException unused) {
                    }
                    this.f61466e = i15;
                    if (i15 == -1) {
                        StringBuilder sb3 = new StringBuilder("Invalid URL port: \"");
                        String strSubstring2 = input.substring(i13, iF);
                        kotlin.jvm.internal.l.f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb3.append(strSubstring2);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString().toString());
                    }
                } else {
                    this.f61465d = Bh.b.k(b.c(i11, i12, input, 4));
                    str = this.f61462a;
                    kotlin.jvm.internal.l.d(str);
                    if (str.equals("http")) {
                        i14 = 80;
                    } else if (str.equals("https")) {
                        i14 = BR.titleResId;
                    } else {
                        i14 = -1;
                    }
                    this.f61466e = i14;
                }
                if (this.f61465d != null) {
                    StringBuilder sb4 = new StringBuilder("Invalid URL host: \"");
                    String strSubstring3 = input.substring(i11, i12);
                    kotlin.jvm.internal.l.f(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb4.append(strSubstring3);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
                iN = iF;
            } else if (kotlin.jvm.internal.l.c(uVar.f61452a, this.f61462a)) {
                this.f61463b = uVar.e();
                this.f61464c = uVar.a();
                this.f61465d = uVar.f61455d;
                this.f61466e = uVar.f61456e;
                arrayList.clear();
                arrayList.addAll(uVar.c());
                if (iN == iO || input.charAt(iN) == '#') {
                    String strD = uVar.d();
                    this.f61468g = strD != null ? b.d(b.a(0, 0, BR.isDarkArtwork, strD, " \"'<>#")) : null;
                }
            } else {
                i11 = iN + i16;
                boolean z13 = false;
                boolean z14 = false;
                while (true) {
                    iF = kk.b.f(i11, iO, input, "@/\\?#");
                    if (iF != iO) {
                        bCharAt = input.charAt(iF);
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
                    if (i12 >= iF) {
                        i12 = iF;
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
                            if (i12 < iF) {
                                break;
                                break;
                            }
                        } while (input.charAt(i12) != ']');
                    }
                    i12++;
                }
                i13 = i12 + 1;
                if (i13 < iF) {
                    this.f61465d = Bh.b.k(b.c(i11, i12, input, 4));
                    i15 = Integer.parseInt(b.a(i13, iF, BR.isProfileEditMode, input, ""));
                    if (1 <= i15) {
                        i15 = -1;
                    } else {
                        i15 = -1;
                    }
                    this.f61466e = i15;
                    if (i15 == -1) {
                        StringBuilder sb5 = new StringBuilder("Invalid URL port: \"");
                        String strSubstring4 = input.substring(i13, iF);
                        kotlin.jvm.internal.l.f(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb5.append(strSubstring4);
                        sb5.append('\"');
                        throw new IllegalArgumentException(sb5.toString().toString());
                    }
                } else {
                    this.f61465d = Bh.b.k(b.c(i11, i12, input, 4));
                    str = this.f61462a;
                    kotlin.jvm.internal.l.d(str);
                    if (str.equals("http")) {
                        i14 = 80;
                    } else if (str.equals("https")) {
                        i14 = BR.titleResId;
                    } else {
                        i14 = -1;
                    }
                    this.f61466e = i14;
                }
                if (this.f61465d != null) {
                    StringBuilder sb6 = new StringBuilder("Invalid URL host: \"");
                    String strSubstring5 = input.substring(i11, i12);
                    kotlin.jvm.internal.l.f(strSubstring5, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb6.append(strSubstring5);
                    sb6.append('\"');
                    throw new IllegalArgumentException(sb6.toString().toString());
                }
                iN = iF;
            }
            int iF2 = kk.b.f(iN, iO, input, "?#");
            if (iN != iF2) {
                char cCharAt5 = input.charAt(iN);
                if (cCharAt5 == '/' || cCharAt5 == '\\') {
                    arrayList.clear();
                    arrayList.add("");
                    iN++;
                } else {
                    arrayList.set(arrayList.size() - 1, "");
                }
                while (iN < iF2) {
                    int iF3 = kk.b.f(iN, iF2, input, "/\\");
                    boolean z15 = iF3 < iF2;
                    String strA2 = b.a(iN, iF3, 240, input, " \"<>^`{}|/\\?#");
                    if (!strA2.equals(".") && !strA2.equalsIgnoreCase("%2e")) {
                        if (!strA2.equals("..") && !strA2.equalsIgnoreCase("%2e.") && !strA2.equalsIgnoreCase(".%2e") && !strA2.equalsIgnoreCase("%2e%2e")) {
                            if (((CharSequence) C1330c.b(1, arrayList)).length() == 0) {
                                arrayList.set(arrayList.size() - 1, strA2);
                            } else {
                                arrayList.add(strA2);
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
                    iN = z15 ? iF3 + 1 : iF3;
                }
            }
            if (iF2 < iO && input.charAt(iF2) == '?') {
                int iG2 = kk.b.g(input, '#', iF2, iO);
                this.f61468g = b.d(b.a(iF2 + 1, iG2, BR.isButtonEnabled, input, " \"'<>#"));
                iF2 = iG2;
            }
            if (iF2 >= iO || input.charAt(iF2) != '#') {
                return;
            }
            this.f61469h = b.a(iF2 + 1, iO, BR.hideTitle, input, "");
        }

        /* JADX WARN: Code duplicated, block: B:34:0x008b  */
        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            String str = this.f61462a;
            if (str != null) {
                sb2.append(str);
                sb2.append("://");
            } else {
                sb2.append("//");
            }
            if (this.f61463b.length() > 0 || this.f61464c.length() > 0) {
                sb2.append(this.f61463b);
                if (this.f61464c.length() > 0) {
                    sb2.append(':');
                    sb2.append(this.f61464c);
                }
                sb2.append('@');
            }
            String str2 = this.f61465d;
            if (str2 != null) {
                if (Gj.A.G(str2, ':')) {
                    sb2.append('[');
                    sb2.append(this.f61465d);
                    sb2.append(']');
                } else {
                    sb2.append(this.f61465d);
                }
            }
            int i10 = -1;
            if (this.f61466e != -1 || this.f61462a != null) {
                int iC = c();
                String str3 = this.f61462a;
                if (str3 == null) {
                    sb2.append(':');
                    sb2.append(iC);
                } else {
                    if (str3.equals("http")) {
                        i10 = 80;
                    } else if (str3.equals("https")) {
                        i10 = BR.titleResId;
                    }
                    if (iC != i10) {
                        sb2.append(':');
                        sb2.append(iC);
                    }
                }
            }
            ArrayList arrayList = this.f61467f;
            kotlin.jvm.internal.l.g(arrayList, "<this>");
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                sb2.append('/');
                sb2.append((String) arrayList.get(i11));
            }
            if (this.f61468g != null) {
                sb2.append('?');
                ArrayList arrayList2 = this.f61468g;
                kotlin.jvm.internal.l.d(arrayList2);
                b.e(arrayList2, sb2);
            }
            if (this.f61469h != null) {
                sb2.append('#');
                sb2.append(this.f61469h);
            }
            String string = sb2.toString();
            kotlin.jvm.internal.l.f(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static String a(int i10, int i11, int i12, String str, String str2) throws EOFException {
            int i13 = (i12 & 1) != 0 ? 0 : i10;
            int length = (i12 & 2) != 0 ? str.length() : i11;
            boolean z10 = (i12 & 8) == 0;
            boolean z11 = (i12 & 16) == 0;
            boolean z12 = (i12 & 32) == 0;
            boolean z13 = (i12 & 64) == 0;
            kotlin.jvm.internal.l.g(str, "<this>");
            int iCharCount = i13;
            while (iCharCount < length) {
                int iCodePointAt = str.codePointAt(iCharCount);
                int i14 = 32;
                int i15 = 128;
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z13) || Gj.A.G(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z10 || (z11 && !b(iCharCount, length, str)))) || (iCodePointAt == 43 && z12)))) {
                    C6716f c6716f = new C6716f();
                    c6716f.L0(i13, iCharCount, str);
                    C6716f c6716f2 = null;
                    while (iCharCount < length) {
                        int iCodePointAt2 = str.codePointAt(iCharCount);
                        if (!z10 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                            if (iCodePointAt2 == 43 && z12) {
                                c6716f.M0(z10 ? "+" : "%2B");
                            } else if (iCodePointAt2 < i14 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i15 && !z13) || Gj.A.G(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z10 || (z11 && !b(iCharCount, length, str)))))) {
                                if (c6716f2 == null) {
                                    c6716f2 = new C6716f();
                                }
                                c6716f2.N0(iCodePointAt2);
                                while (!c6716f2.h()) {
                                    byte bM = c6716f2.m();
                                    c6716f.o0(37);
                                    char[] cArr = u.f61451k;
                                    c6716f.o0(cArr[((bM & 255) >> 4) & 15]);
                                    c6716f.o0(cArr[bM & 15]);
                                }
                            } else {
                                c6716f.N0(iCodePointAt2);
                            }
                        }
                        iCharCount += Character.charCount(iCodePointAt2);
                        i14 = 32;
                        i15 = 128;
                    }
                    return c6716f.z();
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strSubstring = str.substring(i13, length);
            kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public static boolean b(int i10, int i11, String str) {
            int i12 = i10 + 2;
            return i12 < i11 && str.charAt(i10) == '%' && kk.b.r(str.charAt(i10 + 1)) != -1 && kk.b.r(str.charAt(i12)) != -1;
        }

        public static String c(int i10, int i11, String str, int i12) {
            int i13;
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = str.length();
            }
            boolean z10 = (i12 & 4) == 0;
            kotlin.jvm.internal.l.g(str, "<this>");
            int iCharCount = i10;
            while (iCharCount < i11) {
                char cCharAt = str.charAt(iCharCount);
                if (cCharAt == '%' || (cCharAt == '+' && z10)) {
                    C6716f c6716f = new C6716f();
                    c6716f.L0(i10, iCharCount, str);
                    while (iCharCount < i11) {
                        int iCodePointAt = str.codePointAt(iCharCount);
                        if (iCodePointAt == 37 && (i13 = iCharCount + 2) < i11) {
                            int iR = kk.b.r(str.charAt(iCharCount + 1));
                            int iR2 = kk.b.r(str.charAt(i13));
                            if (iR == -1 || iR2 == -1) {
                                c6716f.N0(iCodePointAt);
                                iCharCount += Character.charCount(iCodePointAt);
                            } else {
                                c6716f.o0((iR << 4) + iR2);
                                iCharCount = Character.charCount(iCodePointAt) + i13;
                            }
                        } else if (iCodePointAt == 43 && z10) {
                            c6716f.o0(32);
                            iCharCount++;
                        } else {
                            c6716f.N0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        }
                    }
                    return c6716f.z();
                }
                iCharCount++;
            }
            String strSubstring = str.substring(i10, i11);
            kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public static ArrayList d(String str) {
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i10 <= str.length()) {
                int iN = Gj.A.N(str, '&', i10, 4);
                if (iN == -1) {
                    iN = str.length();
                }
                int iN2 = Gj.A.N(str, '=', i10, 4);
                if (iN2 == -1 || iN2 > iN) {
                    String strSubstring = str.substring(i10, iN);
                    kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str.substring(i10, iN2);
                    kotlin.jvm.internal.l.f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str.substring(iN2 + 1, iN);
                    kotlin.jvm.internal.l.f(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                }
                i10 = iN + 1;
            }
            return arrayList;
        }

        public static void e(ArrayList arrayList, StringBuilder sb2) {
            kotlin.jvm.internal.l.g(arrayList, "<this>");
            p425ui.d dVarM = p425ui.j.m(2, p425ui.j.n(0, arrayList.size()));
            int i10 = dVarM.f76976a;
            int i11 = dVarM.f76977b;
            int i12 = dVarM.f76978c;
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

    public u(String scheme, String str, String str2, String host, int i10, ArrayList arrayList, ArrayList arrayList2, String str3, String str4) {
        kotlin.jvm.internal.l.g(scheme, "scheme");
        kotlin.jvm.internal.l.g(host, "host");
        this.f61452a = scheme;
        this.f61453b = str;
        this.f61454c = str2;
        this.f61455d = host;
        this.f61456e = i10;
        this.f61457f = arrayList;
        this.f61458g = arrayList2;
        this.f61459h = str3;
        this.f61460i = str4;
        this.f61461j = scheme.equals("https");
    }

    public final String a() {
        if (this.f61454c.length() == 0) {
            return "";
        }
        int length = this.f61452a.length() + 3;
        String str = this.f61460i;
        String strSubstring = str.substring(Gj.A.N(str, ':', length, 4) + 1, Gj.A.N(str, '@', 0, 6));
        kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String b() {
        int length = this.f61452a.length() + 3;
        String str = this.f61460i;
        int iN = Gj.A.N(str, '/', length, 4);
        String strSubstring = str.substring(iN, kk.b.f(iN, str.length(), str, "?#"));
        kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final ArrayList c() {
        int length = this.f61452a.length() + 3;
        String str = this.f61460i;
        int iN = Gj.A.N(str, '/', length, 4);
        int iF = kk.b.f(iN, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iN < iF) {
            int i10 = iN + 1;
            int iG = kk.b.g(str, '/', i10, iF);
            String strSubstring = str.substring(i10, iG);
            kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iN = iG;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f61458g == null) {
            return null;
        }
        String str = this.f61460i;
        int iN = Gj.A.N(str, '?', 0, 6) + 1;
        String strSubstring = str.substring(iN, kk.b.g(str, '#', iN, str.length()));
        kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String e() {
        if (this.f61453b.length() == 0) {
            return "";
        }
        int length = this.f61452a.length() + 3;
        String str = this.f61460i;
        String strSubstring = str.substring(length, kk.b.f(length, str.length(), str, ":@"));
        kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof u) && kotlin.jvm.internal.l.c(((u) obj).f61460i, this.f61460i);
    }

    public final a f() {
        int i10;
        a aVar = new a();
        String scheme = this.f61452a;
        aVar.f61462a = scheme;
        aVar.f61463b = e();
        aVar.f61464c = a();
        aVar.f61465d = this.f61455d;
        kotlin.jvm.internal.l.g(scheme, "scheme");
        if (scheme.equals("http")) {
            i10 = 80;
        } else {
            i10 = scheme.equals("https") ? BR.titleResId : -1;
        }
        int i11 = this.f61456e;
        aVar.f61466e = i11 != i10 ? i11 : -1;
        ArrayList arrayList = aVar.f61467f;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        String strSubstring = null;
        aVar.f61468g = strD != null ? b.d(b.a(0, 0, BR.isDarkArtwork, strD, " \"'<>#")) : null;
        if (this.f61459h != null) {
            String str = this.f61460i;
            strSubstring = str.substring(Gj.A.N(str, '#', 0, 6) + 1);
            kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String).substring(startIndex)");
        }
        aVar.f61469h = strSubstring;
        return aVar;
    }

    public final a g(String link) {
        kotlin.jvm.internal.l.g(link, "link");
        try {
            a aVar = new a();
            aVar.d(this, link);
            return aVar;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final String h() {
        a aVarG = g("/...");
        kotlin.jvm.internal.l.d(aVarG);
        aVarG.f61463b = b.a(0, 0, BR.isSeeAllVisible, "", " \"':;<=>@[]^`{}|/\\?#");
        aVarG.f61464c = b.a(0, 0, BR.isSeeAllVisible, "", " \"':;<=>@[]^`{}|/\\?#");
        return aVarG.b().f61460i;
    }

    public final int hashCode() {
        return this.f61460i.hashCode();
    }

    public final URI i() {
        String strReplaceAll;
        a aVarF = f();
        String str = aVarF.f61465d;
        if (str != null) {
            Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
            kotlin.jvm.internal.l.f(patternCompile, "compile(...)");
            strReplaceAll = patternCompile.matcher(str).replaceAll("");
            kotlin.jvm.internal.l.f(strReplaceAll, "replaceAll(...)");
        } else {
            strReplaceAll = null;
        }
        aVarF.f61465d = strReplaceAll;
        ArrayList arrayList = aVarF.f61467f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.set(i10, b.a(0, 0, BR.isFollowButtonInactive, (String) arrayList.get(i10), "[]"));
        }
        ArrayList arrayList2 = aVarF.f61468g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                String str2 = (String) arrayList2.get(i11);
                arrayList2.set(i11, str2 != null ? b.a(0, 0, BR.inLibrary, str2, "\\^`{|}") : null);
            }
        }
        String str3 = aVarF.f61469h;
        aVarF.f61469h = str3 != null ? b.a(0, 0, BR.heroBGColor, str3, " \"#<>\\^`{|}") : null;
        String string = aVarF.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e10) {
            try {
                Pattern patternCompile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                kotlin.jvm.internal.l.f(patternCompile2, "compile(...)");
                String strReplaceAll2 = patternCompile2.matcher(string).replaceAll("");
                kotlin.jvm.internal.l.f(strReplaceAll2, "replaceAll(...)");
                URI uriCreate = URI.create(strReplaceAll2);
                kotlin.jvm.internal.l.f(uriCreate, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final String toString() {
        return this.f61460i;
    }
}

package p721jk;

import com.google.android.exoplayer2.util.Log;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p739kk.C19958b;

/* JADX INFO: renamed from: jk.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19583d {

    /* JADX INFO: renamed from: n */
    public static final C19583d f62951n;

    /* JADX INFO: renamed from: o */
    public static final C19583d f62952o;

    /* JADX INFO: renamed from: a */
    public final boolean f62953a;

    /* JADX INFO: renamed from: b */
    public final boolean f62954b;

    /* JADX INFO: renamed from: c */
    public final int f62955c;

    /* JADX INFO: renamed from: d */
    public final int f62956d;

    /* JADX INFO: renamed from: e */
    public final boolean f62957e;

    /* JADX INFO: renamed from: f */
    public final boolean f62958f;

    /* JADX INFO: renamed from: g */
    public final boolean f62959g;

    /* JADX INFO: renamed from: h */
    public final int f62960h;

    /* JADX INFO: renamed from: i */
    public final int f62961i;

    /* JADX INFO: renamed from: j */
    public final boolean f62962j;

    /* JADX INFO: renamed from: k */
    public final boolean f62963k;

    /* JADX INFO: renamed from: l */
    public final boolean f62964l;

    /* JADX INFO: renamed from: m */
    public String f62965m;

    /* JADX INFO: renamed from: jk.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public boolean f62966a;

        /* JADX INFO: renamed from: b */
        public boolean f62967b;

        /* JADX INFO: renamed from: c */
        public int f62968c = -1;

        /* JADX INFO: renamed from: d */
        public boolean f62969d;

        /* JADX INFO: renamed from: a */
        public final C19583d m25993a() {
            return new C19583d(this.f62966a, this.f62967b, -1, -1, false, false, false, this.f62968c, -1, this.f62969d, false, false, null);
        }
    }

    /* JADX INFO: renamed from: jk.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX WARN: Code duplicated, block: B:108:0x0067 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:109:0x006d A[EDGE_INSN: B:109:0x006d->B:22:0x006d BREAK  A[LOOP:2: B:16:0x004f->B:20:0x0060], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:15:0x0048  */
        /* JADX WARN: Code duplicated, block: B:17:0x0051  */
        /* JADX WARN: Code duplicated, block: B:20:0x0060 A[LOOP:2: B:16:0x004f->B:20:0x0060, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:51:0x010c  */
        /* JADX WARN: Code duplicated, block: B:54:0x0118  */
        /* JADX WARN: Code duplicated, block: B:56:0x0121  */
        /* JADX WARN: Code duplicated, block: B:58:0x0129  */
        /* JADX WARN: Code duplicated, block: B:59:0x012f  */
        /* JADX WARN: Code duplicated, block: B:61:0x0137  */
        /* JADX WARN: Code duplicated, block: B:63:0x0141  */
        /* JADX WARN: Code duplicated, block: B:65:0x014a  */
        /* JADX WARN: Code duplicated, block: B:66:0x014f  */
        /* JADX WARN: Code duplicated, block: B:68:0x0157  */
        /* JADX WARN: Code duplicated, block: B:69:0x015d  */
        /* JADX WARN: Code duplicated, block: B:71:0x0165  */
        /* JADX WARN: Code duplicated, block: B:72:0x016b  */
        /* JADX WARN: Code duplicated, block: B:74:0x0173  */
        /* JADX WARN: Code duplicated, block: B:75:0x0179  */
        /* JADX WARN: Code duplicated, block: B:77:0x0181  */
        /* JADX WARN: Code duplicated, block: B:78:0x0189  */
        /* JADX WARN: Code duplicated, block: B:80:0x0191  */
        /* JADX WARN: Code duplicated, block: B:81:0x0197  */
        /* JADX WARN: Code duplicated, block: B:83:0x01a0  */
        /* JADX WARN: Code duplicated, block: B:84:0x01a8  */
        /* JADX WARN: Code duplicated, block: B:86:0x01b0  */
        /* JADX WARN: Code duplicated, block: B:87:0x01b8  */
        /* JADX WARN: Code duplicated, block: B:89:0x01c0  */
        /* JADX INFO: renamed from: a */
        public static C19583d m25994a(C19599t c19599t) {
            int i10;
            int length;
            boolean z10;
            int length2;
            int i11;
            String string;
            String strSubstring;
            int length3;
            C19599t headers = c19599t;
            C19981l.m26525g(headers, "headers");
            int size = headers.size();
            boolean z11 = true;
            boolean z12 = true;
            int i12 = 0;
            String str = null;
            boolean z13 = false;
            boolean z14 = false;
            int iM26483y = -1;
            int iM26483y2 = -1;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            int iM26483y3 = -1;
            int iM26483y4 = -1;
            boolean z18 = false;
            boolean z19 = false;
            boolean z20 = false;
            while (i12 < size) {
                String strM26023e = headers.m26023e(i12);
                String strM26026q = headers.m26026q(i12);
                if (C1732w.m2980y(strM26023e, "Cache-Control", z11)) {
                    if (str == null) {
                        str = strM26026q;
                    }
                    i10 = 0;
                    while (i10 < strM26026q.length()) {
                        length = strM26026q.length();
                        z10 = z11;
                        length2 = i10;
                        while (true) {
                            if (length2 < length) {
                                i11 = size;
                                length2 = strM26026q.length();
                                break;
                            }
                            i11 = size;
                            if (C1708A.m2850G("=,;", strM26026q.charAt(length2))) {
                                break;
                            }
                            length2++;
                            size = i11;
                        }
                        String strSubstring2 = strM26026q.substring(i10, length2);
                        C19981l.m26524f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        string = C1708A.m2880k0(strSubstring2).toString();
                        if (length2 != strM26026q.length() || strM26026q.charAt(length2) == ',' || strM26026q.charAt(length2) == ';') {
                            i10 = length2 + 1;
                            strSubstring = null;
                        } else {
                            int length4 = length2 + 1;
                            byte[] bArr = C19958b.f64575a;
                            int length5 = strM26026q.length();
                            while (true) {
                                if (length4 >= length5) {
                                    length4 = strM26026q.length();
                                    break;
                                }
                                char cCharAt = strM26026q.charAt(length4);
                                int i13 = length5;
                                if (cCharAt != ' ' && cCharAt != '\t') {
                                    break;
                                }
                                length4++;
                                length5 = i13;
                            }
                            if (length4 >= strM26026q.length() || strM26026q.charAt(length4) != '\"') {
                                int length6 = strM26026q.length();
                                int i14 = length4;
                                while (true) {
                                    if (i14 >= length6) {
                                        length3 = strM26026q.length();
                                        break;
                                    }
                                    int i15 = length6;
                                    int i16 = i14;
                                    if (C1708A.m2850G(",;", strM26026q.charAt(i14))) {
                                        length3 = i16;
                                        break;
                                    }
                                    i14 = i16 + 1;
                                    length6 = i15;
                                }
                                String strSubstring3 = strM26026q.substring(length4, length3);
                                C19981l.m26524f(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                                String string2 = C1708A.m2880k0(strSubstring3).toString();
                                i10 = length3;
                                strSubstring = string2;
                            } else {
                                int i17 = length4 + 1;
                                int iM2857N = C1708A.m2857N(strM26026q, '\"', i17, 4);
                                strSubstring = strM26026q.substring(i17, iM2857N);
                                C19981l.m26524f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                                i10 = iM2857N + 1;
                            }
                        }
                        if ("no-cache".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z13 = z11;
                        } else if ("no-store".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z14 = z11;
                        } else {
                            if ("max-age".equalsIgnoreCase(string)) {
                                iM26483y = C19958b.m26483y(-1, strSubstring);
                            } else if ("s-maxage".equalsIgnoreCase(string)) {
                                iM26483y2 = C19958b.m26483y(-1, strSubstring);
                            } else if ("private".equalsIgnoreCase(string)) {
                                z11 = z10;
                                z15 = z11;
                            } else if ("public".equalsIgnoreCase(string)) {
                                z11 = z10;
                                z16 = z11;
                            } else if ("must-revalidate".equalsIgnoreCase(string)) {
                                z11 = z10;
                                z17 = z11;
                            } else if ("max-stale".equalsIgnoreCase(string)) {
                                iM26483y3 = C19958b.m26483y(Log.LOG_LEVEL_OFF, strSubstring);
                            } else if ("min-fresh".equalsIgnoreCase(string)) {
                                iM26483y4 = C19958b.m26483y(-1, strSubstring);
                            } else if ("only-if-cached".equalsIgnoreCase(string)) {
                                z11 = z10;
                                z18 = z11;
                            } else if ("no-transform".equalsIgnoreCase(string)) {
                                z11 = z10;
                                z19 = z11;
                            } else if ("immutable".equalsIgnoreCase(string)) {
                                z11 = z10;
                                z20 = z11;
                            }
                            z11 = z10;
                        }
                        size = i11;
                    }
                    i12++;
                    headers = c19599t;
                    z11 = z11;
                    size = size;
                } else {
                    if (C1732w.m2980y(strM26023e, "Pragma", z11)) {
                    }
                    i12++;
                    headers = c19599t;
                    z11 = z11;
                    size = size;
                }
                z12 = false;
                i10 = 0;
                while (i10 < strM26026q.length()) {
                    length = strM26026q.length();
                    z10 = z11;
                    length2 = i10;
                    while (true) {
                        if (length2 < length) {
                            i11 = size;
                            length2 = strM26026q.length();
                            break;
                        }
                        i11 = size;
                        if (C1708A.m2850G("=,;", strM26026q.charAt(length2))) {
                            break;
                            break;
                        }
                        length2++;
                        size = i11;
                    }
                    String strSubstring4 = strM26026q.substring(i10, length2);
                    C19981l.m26524f(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                    string = C1708A.m2880k0(strSubstring4).toString();
                    if (length2 != strM26026q.length()) {
                        i10 = length2 + 1;
                        strSubstring = null;
                    } else {
                        i10 = length2 + 1;
                        strSubstring = null;
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        z11 = z10;
                        z13 = z11;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        z11 = z10;
                        z14 = z11;
                    } else {
                        if ("max-age".equalsIgnoreCase(string)) {
                            iM26483y = C19958b.m26483y(-1, strSubstring);
                        } else if ("s-maxage".equalsIgnoreCase(string)) {
                            iM26483y2 = C19958b.m26483y(-1, strSubstring);
                        } else if ("private".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z15 = z11;
                        } else if ("public".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z16 = z11;
                        } else if ("must-revalidate".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z17 = z11;
                        } else if ("max-stale".equalsIgnoreCase(string)) {
                            iM26483y3 = C19958b.m26483y(Log.LOG_LEVEL_OFF, strSubstring);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            iM26483y4 = C19958b.m26483y(-1, strSubstring);
                        } else if ("only-if-cached".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z18 = z11;
                        } else if ("no-transform".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z19 = z11;
                        } else if ("immutable".equalsIgnoreCase(string)) {
                            z11 = z10;
                            z20 = z11;
                        }
                        z11 = z10;
                    }
                    size = i11;
                }
                i12++;
                headers = c19599t;
                z11 = z11;
                size = size;
            }
            return new C19583d(z13, z14, iM26483y, iM26483y2, z15, z16, z17, iM26483y3, iM26483y4, z18, z19, z20, !z12 ? null : str);
        }
    }

    static {
        a aVar = new a();
        aVar.f62966a = true;
        f62951n = aVar.m25993a();
        a aVar2 = new a();
        aVar2.f62969d = true;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        C19981l.m26525g(timeUnit, "timeUnit");
        int i10 = Log.LOG_LEVEL_OFF;
        long seconds = timeUnit.toSeconds(Log.LOG_LEVEL_OFF);
        if (seconds <= 2147483647L) {
            i10 = (int) seconds;
        }
        aVar2.f62968c = i10;
        f62952o = aVar2.m25993a();
    }

    public C19583d(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str) {
        this.f62953a = z10;
        this.f62954b = z11;
        this.f62955c = i10;
        this.f62956d = i11;
        this.f62957e = z12;
        this.f62958f = z13;
        this.f62959g = z14;
        this.f62960h = i12;
        this.f62961i = i13;
        this.f62962j = z15;
        this.f62963k = z16;
        this.f62964l = z17;
        this.f62965m = str;
    }

    public final String toString() {
        String str = this.f62965m;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f62953a) {
            sb2.append("no-cache, ");
        }
        if (this.f62954b) {
            sb2.append("no-store, ");
        }
        int i10 = this.f62955c;
        if (i10 != -1) {
            sb2.append("max-age=");
            sb2.append(i10);
            sb2.append(", ");
        }
        int i11 = this.f62956d;
        if (i11 != -1) {
            sb2.append("s-maxage=");
            sb2.append(i11);
            sb2.append(", ");
        }
        if (this.f62957e) {
            sb2.append("private, ");
        }
        if (this.f62958f) {
            sb2.append("public, ");
        }
        if (this.f62959g) {
            sb2.append("must-revalidate, ");
        }
        int i12 = this.f62960h;
        if (i12 != -1) {
            sb2.append("max-stale=");
            sb2.append(i12);
            sb2.append(", ");
        }
        int i13 = this.f62961i;
        if (i13 != -1) {
            sb2.append("min-fresh=");
            sb2.append(i13);
            sb2.append(", ");
        }
        if (this.f62962j) {
            sb2.append("only-if-cached, ");
        }
        if (this.f62963k) {
            sb2.append("no-transform, ");
        }
        if (this.f62964l) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String string = sb2.toString();
        C19981l.m26524f(string, "StringBuilder().apply(builderAction).toString()");
        this.f62965m = string;
        return string;
    }
}

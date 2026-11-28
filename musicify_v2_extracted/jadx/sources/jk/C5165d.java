package jk;

import com.google.android.exoplayer2.util.Log;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: jk.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5165d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C5165d f61359n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C5165d f61360o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f61362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f61365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f61366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f61367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f61368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f61369i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f61370j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f61371k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f61372m;

    /* JADX INFO: renamed from: jk.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f61373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f61374b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f61375c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f61376d;

        public final C5165d a() {
            return new C5165d(this.f61373a, this.f61374b, -1, -1, false, false, false, this.f61375c, -1, this.f61376d, false, false, null);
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
        public static C5165d a(t tVar) {
            int i10;
            int length;
            boolean z10;
            int length2;
            int i11;
            String string;
            String strSubstring;
            int length3;
            t headers = tVar;
            kotlin.jvm.internal.l.g(headers, "headers");
            int size = headers.size();
            boolean z11 = true;
            boolean z12 = true;
            int i12 = 0;
            String str = null;
            boolean z13 = false;
            boolean z14 = false;
            int iY = -1;
            int iY2 = -1;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            int iY3 = -1;
            int iY4 = -1;
            boolean z18 = false;
            boolean z19 = false;
            boolean z20 = false;
            while (i12 < size) {
                String strE = headers.e(i12);
                String strQ = headers.q(i12);
                if (Gj.w.y(strE, "Cache-Control", z11)) {
                    if (str == null) {
                        str = strQ;
                    }
                    i10 = 0;
                    while (i10 < strQ.length()) {
                        length = strQ.length();
                        z10 = z11;
                        length2 = i10;
                        while (true) {
                            if (length2 < length) {
                                i11 = size;
                                length2 = strQ.length();
                                break;
                            }
                            i11 = size;
                            if (Gj.A.G("=,;", strQ.charAt(length2))) {
                                break;
                            }
                            length2++;
                            size = i11;
                        }
                        String strSubstring2 = strQ.substring(i10, length2);
                        kotlin.jvm.internal.l.f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        string = Gj.A.k0(strSubstring2).toString();
                        if (length2 != strQ.length() || strQ.charAt(length2) == ',' || strQ.charAt(length2) == ';') {
                            i10 = length2 + 1;
                            strSubstring = null;
                        } else {
                            int length4 = length2 + 1;
                            byte[] bArr = kk.b.f62957a;
                            int length5 = strQ.length();
                            while (true) {
                                if (length4 >= length5) {
                                    length4 = strQ.length();
                                    break;
                                }
                                char cCharAt = strQ.charAt(length4);
                                int i13 = length5;
                                if (cCharAt != ' ' && cCharAt != '\t') {
                                    break;
                                }
                                length4++;
                                length5 = i13;
                            }
                            if (length4 >= strQ.length() || strQ.charAt(length4) != '\"') {
                                int length6 = strQ.length();
                                int i14 = length4;
                                while (true) {
                                    if (i14 >= length6) {
                                        length3 = strQ.length();
                                        break;
                                    }
                                    int i15 = length6;
                                    int i16 = i14;
                                    if (Gj.A.G(",;", strQ.charAt(i14))) {
                                        length3 = i16;
                                        break;
                                    }
                                    i14 = i16 + 1;
                                    length6 = i15;
                                }
                                String strSubstring3 = strQ.substring(length4, length3);
                                kotlin.jvm.internal.l.f(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                                String string2 = Gj.A.k0(strSubstring3).toString();
                                i10 = length3;
                                strSubstring = string2;
                            } else {
                                int i17 = length4 + 1;
                                int iN = Gj.A.N(strQ, '\"', i17, 4);
                                strSubstring = strQ.substring(i17, iN);
                                kotlin.jvm.internal.l.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                                i10 = iN + 1;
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
                                iY = kk.b.y(-1, strSubstring);
                            } else if ("s-maxage".equalsIgnoreCase(string)) {
                                iY2 = kk.b.y(-1, strSubstring);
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
                                iY3 = kk.b.y(Log.LOG_LEVEL_OFF, strSubstring);
                            } else if ("min-fresh".equalsIgnoreCase(string)) {
                                iY4 = kk.b.y(-1, strSubstring);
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
                    headers = tVar;
                    z11 = z11;
                    size = size;
                } else {
                    if (Gj.w.y(strE, "Pragma", z11)) {
                    }
                    i12++;
                    headers = tVar;
                    z11 = z11;
                    size = size;
                }
                z12 = false;
                i10 = 0;
                while (i10 < strQ.length()) {
                    length = strQ.length();
                    z10 = z11;
                    length2 = i10;
                    while (true) {
                        if (length2 < length) {
                            i11 = size;
                            length2 = strQ.length();
                            break;
                        }
                        i11 = size;
                        if (Gj.A.G("=,;", strQ.charAt(length2))) {
                            break;
                            break;
                        }
                        length2++;
                        size = i11;
                    }
                    String strSubstring4 = strQ.substring(i10, length2);
                    kotlin.jvm.internal.l.f(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                    string = Gj.A.k0(strSubstring4).toString();
                    if (length2 != strQ.length()) {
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
                            iY = kk.b.y(-1, strSubstring);
                        } else if ("s-maxage".equalsIgnoreCase(string)) {
                            iY2 = kk.b.y(-1, strSubstring);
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
                            iY3 = kk.b.y(Log.LOG_LEVEL_OFF, strSubstring);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            iY4 = kk.b.y(-1, strSubstring);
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
                headers = tVar;
                z11 = z11;
                size = size;
            }
            return new C5165d(z13, z14, iY, iY2, z15, z16, z17, iY3, iY4, z18, z19, z20, !z12 ? null : str);
        }
    }

    static {
        a aVar = new a();
        aVar.f61373a = true;
        f61359n = aVar.a();
        a aVar2 = new a();
        aVar2.f61376d = true;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        kotlin.jvm.internal.l.g(timeUnit, "timeUnit");
        int i10 = Log.LOG_LEVEL_OFF;
        long seconds = timeUnit.toSeconds(Log.LOG_LEVEL_OFF);
        if (seconds <= 2147483647L) {
            i10 = (int) seconds;
        }
        aVar2.f61375c = i10;
        f61360o = aVar2.a();
    }

    public C5165d(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str) {
        this.f61361a = z10;
        this.f61362b = z11;
        this.f61363c = i10;
        this.f61364d = i11;
        this.f61365e = z12;
        this.f61366f = z13;
        this.f61367g = z14;
        this.f61368h = i12;
        this.f61369i = i13;
        this.f61370j = z15;
        this.f61371k = z16;
        this.l = z17;
        this.f61372m = str;
    }

    public final String toString() {
        String str = this.f61372m;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f61361a) {
            sb2.append("no-cache, ");
        }
        if (this.f61362b) {
            sb2.append("no-store, ");
        }
        int i10 = this.f61363c;
        if (i10 != -1) {
            sb2.append("max-age=");
            sb2.append(i10);
            sb2.append(", ");
        }
        int i11 = this.f61364d;
        if (i11 != -1) {
            sb2.append("s-maxage=");
            sb2.append(i11);
            sb2.append(", ");
        }
        if (this.f61365e) {
            sb2.append("private, ");
        }
        if (this.f61366f) {
            sb2.append("public, ");
        }
        if (this.f61367g) {
            sb2.append("must-revalidate, ");
        }
        int i12 = this.f61368h;
        if (i12 != -1) {
            sb2.append("max-stale=");
            sb2.append(i12);
            sb2.append(", ");
        }
        int i13 = this.f61369i;
        if (i13 != -1) {
            sb2.append("min-fresh=");
            sb2.append(i13);
            sb2.append(", ");
        }
        if (this.f61370j) {
            sb2.append("only-if-cached, ");
        }
        if (this.f61371k) {
            sb2.append("no-transform, ");
        }
        if (this.l) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "StringBuilder().apply(builderAction).toString()");
        this.f61372m = string;
        return string;
    }
}

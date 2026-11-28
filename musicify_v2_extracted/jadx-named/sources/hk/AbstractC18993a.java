package hk;

import ai.C8537n;
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;
import p195J3.C2505j;
import p195J3.C2533x;
import p295O1.C4303q;
import p371Re.C5266e;

/* JADX INFO: renamed from: hk.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18993a {

    /* JADX INFO: renamed from: a */
    public int f60892a;

    /* JADX INFO: renamed from: b */
    public final C18970C f60893b;

    /* JADX INFO: renamed from: c */
    public String f60894c;

    /* JADX INFO: renamed from: d */
    public final StringBuilder f60895d;

    public AbstractC18993a() {
        C18970C c18970c = new C18970C();
        c18970c.f60826a = new Object[8];
        int[] iArr = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = -1;
        }
        c18970c.f60827b = iArr;
        c18970c.f60828c = -1;
        this.f60893b = c18970c;
        this.f60895d = new StringBuilder();
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m25205r(AbstractC18993a abstractC18993a, String str, int i10, String str2, int i11) {
        if ((i11 & 2) != 0) {
            i10 = abstractC18993a.f60892a;
        }
        if ((i11 & 4) != 0) {
            str2 = "";
        }
        abstractC18993a.m25220q(i10, str, str2);
        throw null;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m25206u(char c10) {
        return (c10 == ',' || c10 == ':' || c10 == ']' || c10 == '}') ? false : true;
    }

    /* JADX INFO: renamed from: A */
    public String mo25188A(int i10, int i11) {
        return mo25197t().subSequence(i10, i11).toString();
    }

    /* JADX INFO: renamed from: B */
    public final boolean m25207B() {
        int iMo25200z = mo25200z();
        CharSequence charSequenceMo25197t = mo25197t();
        if (iMo25200z >= charSequenceMo25197t.length() || iMo25200z == -1 || charSequenceMo25197t.charAt(iMo25200z) != ',') {
            return false;
        }
        this.f60892a++;
        return true;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m25208C(boolean z10) {
        int iMo25199y = mo25199y(mo25200z());
        int length = mo25197t().length() - iMo25199y;
        if (length >= 4 && iMo25199y != -1) {
            for (int i10 = 0; i10 < 4; i10++) {
                if ("null".charAt(i10) == mo25197t().charAt(iMo25199y + i10)) {
                }
            }
            if (length <= 4 || C5266e.m7719c(mo25197t().charAt(iMo25199y + 4)) != 0) {
                if (!z10) {
                    return true;
                }
                this.f60892a = iMo25199y + 4;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: D */
    public final void m25209D(char c10) {
        int i10 = this.f60892a;
        if (i10 > 0 && c10 == '\"') {
            try {
                this.f60892a = i10 - 1;
                String strM25216l = m25216l();
                this.f60892a = i10;
                if (C19981l.m26521c(strM25216l, "null")) {
                    m25220q(this.f60892a - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th2) {
                this.f60892a = i10;
                throw th2;
            }
        }
        String strM7720e = C5266e.m7720e(C5266e.m7719c(c10));
        int i11 = this.f60892a;
        int i12 = i11 - 1;
        m25205r(this, C2505j.m3999e("Expected ", strM7720e, ", but had '", (i11 == mo25197t().length() || i12 < 0) ? "EOF" : String.valueOf(mo25197t().charAt(i12)), "' instead"), i12, null, 4);
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final int m25210a(int i10, CharSequence charSequence) {
        int i11 = i10 + 4;
        if (i11 < charSequence.length()) {
            this.f60895d.append((char) (m25221s(i10 + 3, charSequence) + (m25221s(i10, charSequence) << 12) + (m25221s(i10 + 1, charSequence) << 8) + (m25221s(i10 + 2, charSequence) << 4)));
            return i11;
        }
        this.f60892a = i10;
        mo25196o();
        if (this.f60892a + 4 < charSequence.length()) {
            return m25210a(this.f60892a, charSequence);
        }
        m25205r(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public void mo25191b(int i10, int i11) {
        this.f60895d.append(mo25197t(), i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo25192c();

    /* JADX INFO: renamed from: d */
    public final void m25211d(int i10, String str) {
        if (mo25197t().length() - i10 < str.length()) {
            m25205r(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (str.charAt(i11) != (mo25197t().charAt(i10 + i11) | ' ')) {
                m25205r(this, "Expected valid boolean literal prefix, but had '" + m25216l() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.f60892a = str.length() + i10;
    }

    /* JADX INFO: renamed from: e */
    public abstract String mo25193e();

    /* JADX INFO: renamed from: f */
    public abstract byte mo25194f();

    /* JADX INFO: renamed from: g */
    public final byte m25212g(byte b10) {
        byte bMo25194f = mo25194f();
        if (bMo25194f == b10) {
            return bMo25194f;
        }
        String strM7720e = C5266e.m7720e(b10);
        int i10 = this.f60892a;
        int i11 = i10 - 1;
        m25205r(this, C2505j.m3999e("Expected ", strM7720e, ", but had '", (i10 == mo25197t().length() || i11 < 0) ? "EOF" : String.valueOf(mo25197t().charAt(i11)), "' instead"), i11, null, 4);
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo25195h(char c10);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX INFO: renamed from: i */
    public final long m25213i() {
        boolean z10;
        boolean z11;
        double dPow;
        int iMo25199y = mo25199y(mo25200z());
        ?? r10 = 0;
        if (iMo25199y >= mo25197t().length() || iMo25199y == -1) {
            m25205r(this, "EOF", 0, null, 6);
            throw null;
        }
        if (mo25197t().charAt(iMo25199y) == '\"') {
            iMo25199y++;
            if (iMo25199y == mo25197t().length()) {
                m25205r(this, "EOF", 0, null, 6);
                throw null;
            }
            z10 = true;
        } else {
            z10 = false;
        }
        int i10 = iMo25199y;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        long j10 = 0;
        long j11 = 0;
        while (true) {
            if (i10 == mo25197t().length()) {
                z10 = z10;
                z11 = z13;
                break;
            }
            char cCharAt = mo25197t().charAt(i10);
            if ((cCharAt != 'e' && cCharAt != 'E') || z13) {
                z10 = z10;
                if (cCharAt == '-' && z13) {
                    if (i10 == iMo25199y) {
                        m25205r(this, "Unexpected symbol '-' in numeric literal", 0, r10, 6);
                        throw r10;
                    }
                    i10++;
                    z12 = false;
                    r10 = r10;
                } else if (cCharAt != '+' || !z13) {
                    z11 = z13;
                    if (cCharAt != '-') {
                        if (C5266e.m7719c(cCharAt) != 0) {
                            break;
                        }
                        i10++;
                        int i11 = cCharAt - '0';
                        if (i11 < 0 || i11 >= 10) {
                            ?? r12 = r10;
                            m25205r(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", 0, r12, 6);
                            throw r12;
                        }
                        if (z11) {
                            j10 = (j10 * ((long) 10)) + ((long) i11);
                            z13 = z11;
                            r10 = r10;
                        } else {
                            boolean z15 = z12;
                            j11 = (j11 * ((long) 10)) - ((long) i11);
                            if (j11 > 0) {
                                m25205r(this, "Numeric value overflow", 0, null, 6);
                                throw null;
                            }
                            z12 = z15;
                            z13 = z11;
                            r10 = 0;
                        }
                    } else {
                        if (i10 != iMo25199y) {
                            m25205r(this, "Unexpected symbol '-' in numeric literal", 0, r10, 6);
                            throw r10;
                        }
                        i10++;
                        z10 = z10;
                        z13 = z11;
                        z14 = true;
                    }
                } else {
                    if (i10 == iMo25199y) {
                        m25205r(this, "Unexpected symbol '+' in numeric literal", 0, r10, 6);
                        throw r10;
                    }
                    i10++;
                    z12 = true;
                    r10 = r10;
                }
            } else {
                if (i10 == iMo25199y) {
                    m25205r(this, "Unexpected symbol " + cCharAt + " in numeric literal", 0, r10, 6);
                    throw r10;
                }
                i10++;
                z12 = true;
                z13 = true;
            }
        }
        boolean z16 = z12;
        boolean z17 = i10 != iMo25199y;
        if (iMo25199y == i10 || (z14 && iMo25199y == i10 - 1)) {
            m25205r(this, "Expected numeric literal", 0, null, 6);
            throw null;
        }
        if (z10) {
            if (!z17) {
                m25205r(this, "EOF", 0, null, 6);
                throw null;
            }
            if (mo25197t().charAt(i10) != '\"') {
                m25205r(this, "Expected closing quotation mark", 0, null, 6);
                throw null;
            }
            i10++;
        }
        this.f60892a = i10;
        if (z11) {
            double d10 = j11;
            if (!z16) {
                dPow = Math.pow(10.0d, -j10);
            } else {
                if (!z16) {
                    throw new C8537n();
                }
                dPow = Math.pow(10.0d, j10);
            }
            double d11 = d10 * dPow;
            if (d11 > 9.223372036854776E18d || d11 < -9.223372036854776E18d) {
                m25205r(this, "Numeric value overflow", 0, null, 6);
                throw null;
            }
            if (Math.floor(d11) != d11) {
                m25205r(this, "Can't convert " + d11 + " to Long", 0, null, 6);
                throw null;
            }
            j11 = (long) d11;
        }
        if (z14) {
            return j11;
        }
        if (j11 != Long.MIN_VALUE) {
            return -j11;
        }
        m25205r(this, "Numeric value overflow", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public final String m25214j() {
        String str = this.f60894c;
        if (str == null) {
            return mo25193e();
        }
        C19981l.m26522d(str);
        this.f60894c = null;
        return str;
    }

    /* JADX INFO: renamed from: k */
    public final String m25215k(int i10, int i11, CharSequence source) {
        C19981l.m26525g(source, "source");
        char cCharAt = source.charAt(i11);
        boolean z10 = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                mo25191b(i10, i11);
                int iMo25199y = mo25199y(i11 + 1);
                if (iMo25199y == -1) {
                    m25205r(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                    throw null;
                }
                int iM25210a = iMo25199y + 1;
                char cCharAt2 = mo25197t().charAt(iMo25199y);
                if (cCharAt2 == 'u') {
                    iM25210a = m25210a(iM25210a, mo25197t());
                } else {
                    char c10 = cCharAt2 < 'u' ? C19007m.f60920a[cCharAt2] : (char) 0;
                    if (c10 == 0) {
                        m25205r(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                        throw null;
                    }
                    this.f60895d.append(c10);
                }
                i10 = mo25199y(iM25210a);
                if (i10 == -1) {
                    m25205r(this, "Unexpected EOF", i10, null, 4);
                    throw null;
                }
            } else {
                i11++;
                if (i11 >= source.length()) {
                    mo25191b(i10, i11);
                    i10 = mo25199y(i11);
                    if (i10 == -1) {
                        m25205r(this, "Unexpected EOF", i10, null, 4);
                        throw null;
                    }
                } else {
                    continue;
                }
                cCharAt = source.charAt(i11);
            }
            i11 = i10;
            z10 = true;
            cCharAt = source.charAt(i11);
        }
        String strMo25188A = !z10 ? mo25188A(i10, i11) : m25218n(i10, i11);
        this.f60892a = i11 + 1;
        return strMo25188A;
    }

    /* JADX INFO: renamed from: l */
    public final String m25216l() {
        String str = this.f60894c;
        if (str != null) {
            C19981l.m26522d(str);
            this.f60894c = null;
            return str;
        }
        int iMo25200z = mo25200z();
        if (iMo25200z >= mo25197t().length() || iMo25200z == -1) {
            m25205r(this, "EOF", iMo25200z, null, 4);
            throw null;
        }
        byte bM7719c = C5266e.m7719c(mo25197t().charAt(iMo25200z));
        if (bM7719c == 1) {
            return m25214j();
        }
        if (bM7719c != 0) {
            m25205r(this, "Expected beginning of the string, but got " + mo25197t().charAt(iMo25200z), 0, null, 6);
            throw null;
        }
        boolean z10 = false;
        while (C5266e.m7719c(mo25197t().charAt(iMo25200z)) == 0) {
            iMo25200z++;
            if (iMo25200z >= mo25197t().length()) {
                mo25191b(this.f60892a, iMo25200z);
                int iMo25199y = mo25199y(iMo25200z);
                if (iMo25199y == -1) {
                    this.f60892a = iMo25200z;
                    return m25218n(0, 0);
                }
                iMo25200z = iMo25199y;
                z10 = true;
            }
        }
        String strMo25188A = !z10 ? mo25188A(this.f60892a, iMo25200z) : m25218n(this.f60892a, iMo25200z);
        this.f60892a = iMo25200z;
        return strMo25188A;
    }

    /* JADX INFO: renamed from: m */
    public final String m25217m() {
        String strM25216l = m25216l();
        if (!C19981l.m26521c(strM25216l, "null") || mo25197t().charAt(this.f60892a - 1) == '\"') {
            return strM25216l;
        }
        m25205r(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public final String m25218n(int i10, int i11) {
        mo25191b(i10, i11);
        StringBuilder sb2 = this.f60895d;
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        sb2.setLength(0);
        return string;
    }

    /* JADX INFO: renamed from: p */
    public final void m25219p() {
        if (mo25194f() == 10) {
            return;
        }
        m25205r(this, "Expected EOF after parsing, but had " + mo25197t().charAt(this.f60892a - 1) + " instead", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public final void m25220q(int i10, String message, String hint) {
        C19981l.m26525g(message, "message");
        C19981l.m26525g(hint, "hint");
        String strConcat = hint.length() == 0 ? "" : "\n".concat(hint);
        StringBuilder sbM32e = C0004e.m32e(message, " at path: ");
        sbM32e.append(this.f60893b.m25169a());
        sbM32e.append(strConcat);
        throw C4303q.m6506e(sbM32e.toString(), mo25197t(), i10);
    }

    /* JADX INFO: renamed from: s */
    public final int m25221s(int i10, CharSequence charSequence) {
        char cCharAt = charSequence.charAt(i10);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        m25205r(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: t */
    public abstract CharSequence mo25197t();

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JsonReader(source='");
        sb2.append((Object) mo25197t());
        sb2.append("', currentPosition=");
        return C2533x.m4043d(sb2, this.f60892a, ')');
    }

    /* JADX INFO: renamed from: v */
    public abstract String mo25198v(String str, boolean z10);

    /* JADX INFO: renamed from: w */
    public byte m25222w() {
        CharSequence charSequenceMo25197t = mo25197t();
        int i10 = this.f60892a;
        while (true) {
            int iMo25199y = mo25199y(i10);
            if (iMo25199y == -1) {
                this.f60892a = iMo25199y;
                return (byte) 10;
            }
            char cCharAt = charSequenceMo25197t.charAt(iMo25199y);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.f60892a = iMo25199y;
                return C5266e.m7719c(cCharAt);
            }
            i10 = iMo25199y + 1;
        }
    }

    /* JADX INFO: renamed from: x */
    public final String m25223x(boolean z10) {
        String strM25214j;
        byte bM25222w = m25222w();
        if (z10) {
            if (bM25222w != 1 && bM25222w != 0) {
                return null;
            }
            strM25214j = m25216l();
        } else {
            if (bM25222w != 1) {
                return null;
            }
            strM25214j = m25214j();
        }
        this.f60894c = strM25214j;
        return strM25214j;
    }

    /* JADX INFO: renamed from: y */
    public abstract int mo25199y(int i10);

    /* JADX INFO: renamed from: z */
    public abstract int mo25200z();

    /* JADX INFO: renamed from: o */
    public void mo25196o() {
    }
}

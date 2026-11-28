package hk;

import Re.C1906e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class X extends AbstractC5019a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f59327e;

    public X(String source) {
        kotlin.jvm.internal.l.g(source, "source");
        this.f59327e = source;
    }

    @Override // hk.AbstractC5019a
    public boolean c() {
        int i10 = this.f59330a;
        if (i10 == -1) {
            return false;
        }
        while (true) {
            String str = this.f59327e;
            if (i10 >= str.length()) {
                this.f59330a = i10;
                return false;
            }
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f59330a = i10;
                return AbstractC5019a.u(cCharAt);
            }
            i10++;
        }
    }

    @Override // hk.AbstractC5019a
    public final String e() {
        h('\"');
        int i10 = this.f59330a;
        String str = this.f59327e;
        int iN = Gj.A.N(str, '\"', i10, 4);
        if (iN == -1) {
            l();
            int i11 = this.f59330a;
            AbstractC5019a.r(this, F9.j.c("Expected quotation mark '\"', but had '", (i11 == str.length() || i11 < 0) ? "EOF" : String.valueOf(str.charAt(i11)), "' instead"), i11, null, 4);
            throw null;
        }
        for (int i12 = i10; i12 < iN; i12++) {
            if (str.charAt(i12) == '\\') {
                return k(this.f59330a, i12, str);
            }
        }
        this.f59330a = iN + 1;
        String strSubstring = str.substring(i10, iN);
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // hk.AbstractC5019a
    public byte f() {
        String str;
        int i10 = this.f59330a;
        while (true) {
            str = this.f59327e;
            if (i10 == -1 || i10 >= str.length()) {
                break;
            }
            int i11 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f59330a = i11;
                return C1906e.c(cCharAt);
            }
            i10 = i11;
        }
        this.f59330a = str.length();
        return (byte) 10;
    }

    @Override // hk.AbstractC5019a
    public void h(char c10) {
        int i10 = this.f59330a;
        if (i10 == -1) {
            D(c10);
            throw null;
        }
        while (true) {
            String str = this.f59327e;
            if (i10 >= str.length()) {
                this.f59330a = -1;
                D(c10);
                throw null;
            }
            int i11 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f59330a = i11;
                if (cCharAt == c10) {
                    return;
                }
                D(c10);
                throw null;
            }
            i10 = i11;
        }
    }

    @Override // hk.AbstractC5019a
    public final CharSequence t() {
        return this.f59327e;
    }

    @Override // hk.AbstractC5019a
    public final String v(String keyToMatch, boolean z10) {
        kotlin.jvm.internal.l.g(keyToMatch, "keyToMatch");
        int i10 = this.f59330a;
        try {
            if (f() != 6) {
                return null;
            }
            if (!kotlin.jvm.internal.l.c(x(z10), keyToMatch)) {
                return null;
            }
            this.f59332c = null;
            if (f() != 5) {
                return null;
            }
            return x(z10);
        } finally {
            this.f59330a = i10;
            this.f59332c = null;
        }
    }

    @Override // hk.AbstractC5019a
    public final int y(int i10) {
        if (i10 < this.f59327e.length()) {
            return i10;
        }
        return -1;
    }

    @Override // hk.AbstractC5019a
    public int z() {
        char cCharAt;
        int i10 = this.f59330a;
        if (i10 == -1) {
            return i10;
        }
        while (true) {
            String str = this.f59327e;
            if (i10 >= str.length() || !((cCharAt = str.charAt(i10)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i10++;
        }
        this.f59330a = i10;
        return i10;
    }
}

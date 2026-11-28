package hk;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p149Gj.C1708A;
import p371Re.C5266e;

/* JADX INFO: renamed from: hk.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C18990X extends AbstractC18993a {

    /* JADX INFO: renamed from: e */
    public final String f60889e;

    public C18990X(String source) {
        C19981l.m26525g(source, "source");
        this.f60889e = source;
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: c */
    public boolean mo25192c() {
        int i10 = this.f60892a;
        if (i10 == -1) {
            return false;
        }
        while (true) {
            String str = this.f60889e;
            if (i10 >= str.length()) {
                this.f60892a = i10;
                return false;
            }
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f60892a = i10;
                return AbstractC18993a.m25206u(cCharAt);
            }
            i10++;
        }
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: e */
    public final String mo25193e() {
        mo25195h('\"');
        int i10 = this.f60892a;
        String str = this.f60889e;
        int iM2857N = C1708A.m2857N(str, '\"', i10, 4);
        if (iM2857N == -1) {
            m25216l();
            int i11 = this.f60892a;
            AbstractC18993a.m25205r(this, C1364j.m2297c("Expected quotation mark '\"', but had '", (i11 == str.length() || i11 < 0) ? "EOF" : String.valueOf(str.charAt(i11)), "' instead"), i11, null, 4);
            throw null;
        }
        for (int i12 = i10; i12 < iM2857N; i12++) {
            if (str.charAt(i12) == '\\') {
                return m25215k(this.f60892a, i12, str);
            }
        }
        this.f60892a = iM2857N + 1;
        String strSubstring = str.substring(i10, iM2857N);
        C19981l.m26524f(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: f */
    public byte mo25194f() {
        String str;
        int i10 = this.f60892a;
        while (true) {
            str = this.f60889e;
            if (i10 == -1 || i10 >= str.length()) {
                break;
            }
            int i11 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f60892a = i11;
                return C5266e.m7719c(cCharAt);
            }
            i10 = i11;
        }
        this.f60892a = str.length();
        return (byte) 10;
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: h */
    public void mo25195h(char c10) {
        int i10 = this.f60892a;
        if (i10 == -1) {
            m25209D(c10);
            throw null;
        }
        while (true) {
            String str = this.f60889e;
            if (i10 >= str.length()) {
                this.f60892a = -1;
                m25209D(c10);
                throw null;
            }
            int i11 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f60892a = i11;
                if (cCharAt == c10) {
                    return;
                }
                m25209D(c10);
                throw null;
            }
            i10 = i11;
        }
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: t */
    public final CharSequence mo25197t() {
        return this.f60889e;
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: v */
    public final String mo25198v(String keyToMatch, boolean z10) {
        C19981l.m26525g(keyToMatch, "keyToMatch");
        int i10 = this.f60892a;
        try {
            if (mo25194f() != 6) {
                return null;
            }
            if (!C19981l.m26521c(m25223x(z10), keyToMatch)) {
                return null;
            }
            this.f60894c = null;
            if (mo25194f() != 5) {
                return null;
            }
            return m25223x(z10);
        } finally {
            this.f60892a = i10;
            this.f60894c = null;
        }
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: y */
    public final int mo25199y(int i10) {
        if (i10 < this.f60889e.length()) {
            return i10;
        }
        return -1;
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: z */
    public int mo25200z() {
        char cCharAt;
        int i10 = this.f60892a;
        if (i10 == -1) {
            return i10;
        }
        while (true) {
            String str = this.f60889e;
            if (i10 >= str.length() || !((cCharAt = str.charAt(i10)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i10++;
        }
        this.f60892a = i10;
        return i10;
    }
}

package hk;

import java.nio.charset.CharacterCodingException;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p118F9.C1364j;
import p149Gj.C1732w;
import p168Hi.C1987K;
import p371Re.C5266e;

/* JADX INFO: renamed from: hk.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C18986T extends AbstractC18993a {

    /* JADX INFO: renamed from: e */
    public final C1987K f60864e;

    /* JADX INFO: renamed from: f */
    public final char[] f60865f;

    /* JADX INFO: renamed from: g */
    public int f60866g = 128;

    /* JADX INFO: renamed from: h */
    public final C19000f f60867h;

    public C18986T(C1987K c1987k, char[] cArr) throws CharacterCodingException {
        this.f60864e = c1987k;
        this.f60865f = cArr;
        this.f60867h = new C19000f(cArr);
        m25189E(0);
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: A */
    public final String mo25188A(int i10, int i11) {
        C19000f c19000f = this.f60867h;
        return C1732w.m2976u(c19000f.f60910a, i10, Math.min(i11, c19000f.f60911b));
    }

    /* JADX INFO: renamed from: E */
    public final void m25189E(int i10) throws CharacterCodingException {
        C19000f c19000f = this.f60867h;
        char[] cArr = c19000f.f60910a;
        if (i10 != 0) {
            int i11 = this.f60892a;
            C20236f0.m26727i(cArr, cArr, 0, i11, i11 + i10);
        }
        int i12 = c19000f.f60911b;
        while (i10 != i12) {
            int iM25234a = ((C19008n) this.f60864e.f6457b).m25234a(cArr, i10, i12 - i10);
            if (iM25234a == -1) {
                c19000f.f60911b = Math.min(c19000f.f60910a.length, i10);
                this.f60866g = -1;
                break;
            }
            i10 += iM25234a;
        }
        this.f60892a = 0;
    }

    /* JADX INFO: renamed from: F */
    public final void m25190F() {
        C19006l c19006l = C19006l.f60919c;
        c19006l.getClass();
        char[] array = this.f60865f;
        C19981l.m26525g(array, "array");
        if (array.length == 16384) {
            c19006l.m25231a(array);
        } else {
            throw new IllegalArgumentException(("Inconsistent internal invariant: unexpected array size " + array.length).toString());
        }
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: b */
    public final void mo25191b(int i10, int i11) {
        this.f60895d.append(this.f60867h.f60910a, i10, i11 - i10);
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: c */
    public boolean mo25192c() throws CharacterCodingException {
        mo25196o();
        int i10 = this.f60892a;
        while (true) {
            int iMo25199y = mo25199y(i10);
            if (iMo25199y == -1) {
                this.f60892a = iMo25199y;
                return false;
            }
            char c10 = this.f60867h.f60910a[iMo25199y];
            if (c10 != ' ' && c10 != '\n' && c10 != '\r' && c10 != '\t') {
                this.f60892a = iMo25199y;
                return AbstractC18993a.m25206u(c10);
            }
            i10 = iMo25199y + 1;
        }
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: e */
    public final String mo25193e() throws CharacterCodingException {
        char[] cArr;
        mo25195h('\"');
        int i10 = this.f60892a;
        C19000f c19000f = this.f60867h;
        int i11 = c19000f.f60911b;
        int i12 = i10;
        while (true) {
            cArr = c19000f.f60910a;
            if (i12 >= i11) {
                i12 = -1;
                break;
            }
            if (cArr[i12] == '\"') {
                break;
            }
            i12++;
        }
        if (i12 == -1) {
            int iMo25199y = mo25199y(i10);
            if (iMo25199y != -1) {
                return m25215k(this.f60892a, iMo25199y, c19000f);
            }
            int i13 = this.f60892a;
            int i14 = i13 - 1;
            AbstractC18993a.m25205r(this, C1364j.m2297c("Expected quotation mark '\"', but had '", (i13 == c19000f.f60911b || i14 < 0) ? "EOF" : String.valueOf(c19000f.f60910a[i14]), "' instead"), i14, null, 4);
            throw null;
        }
        for (int i15 = i10; i15 < i12; i15++) {
            if (cArr[i15] == '\\') {
                return m25215k(this.f60892a, i15, c19000f);
            }
        }
        this.f60892a = i12 + 1;
        return C1732w.m2976u(cArr, i10, Math.min(i12, c19000f.f60911b));
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: f */
    public byte mo25194f() throws CharacterCodingException {
        mo25196o();
        int i10 = this.f60892a;
        while (true) {
            int iMo25199y = mo25199y(i10);
            if (iMo25199y == -1) {
                this.f60892a = iMo25199y;
                return (byte) 10;
            }
            int i11 = iMo25199y + 1;
            byte bM7719c = C5266e.m7719c(this.f60867h.f60910a[iMo25199y]);
            if (bM7719c != 3) {
                this.f60892a = i11;
                return bM7719c;
            }
            i10 = i11;
        }
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: h */
    public void mo25195h(char c10) throws CharacterCodingException {
        mo25196o();
        int i10 = this.f60892a;
        while (true) {
            int iMo25199y = mo25199y(i10);
            if (iMo25199y == -1) {
                this.f60892a = iMo25199y;
                m25209D(c10);
                throw null;
            }
            int i11 = iMo25199y + 1;
            char c11 = this.f60867h.f60910a[iMo25199y];
            if (c11 != ' ' && c11 != '\n' && c11 != '\r' && c11 != '\t') {
                this.f60892a = i11;
                if (c11 == c10) {
                    return;
                }
                m25209D(c10);
                throw null;
            }
            i10 = i11;
        }
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: o */
    public final void mo25196o() throws CharacterCodingException {
        int i10 = this.f60867h.f60911b - this.f60892a;
        if (i10 > this.f60866g) {
            return;
        }
        m25189E(i10);
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: t */
    public final CharSequence mo25197t() {
        return this.f60867h;
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: v */
    public final String mo25198v(String keyToMatch, boolean z10) {
        C19981l.m26525g(keyToMatch, "keyToMatch");
        return null;
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: y */
    public final int mo25199y(int i10) throws CharacterCodingException {
        C19000f c19000f = this.f60867h;
        if (i10 < c19000f.f60911b) {
            return i10;
        }
        this.f60892a = i10;
        mo25196o();
        return (this.f60892a != 0 || c19000f.length() == 0) ? -1 : 0;
    }

    @Override // hk.AbstractC18993a
    /* JADX INFO: renamed from: z */
    public int mo25200z() throws CharacterCodingException {
        int iMo25199y;
        char c10;
        int i10 = this.f60892a;
        while (true) {
            iMo25199y = mo25199y(i10);
            if (iMo25199y == -1 || !((c10 = this.f60867h.f60910a[iMo25199y]) == ' ' || c10 == '\n' || c10 == '\r' || c10 == '\t')) {
                break;
            }
            i10 = iMo25199y + 1;
        }
        this.f60892a = iMo25199y;
        return iMo25199y;
    }
}

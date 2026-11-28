package hk;

import Re.C1906e;
import java.nio.charset.CharacterCodingException;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class T extends AbstractC5019a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Hi.K f59302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final char[] f59303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f59304g = 128;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C5024f f59305h;

    public T(Hi.K k10, char[] cArr) throws CharacterCodingException {
        this.f59302e = k10;
        this.f59303f = cArr;
        this.f59305h = new C5024f(cArr);
        E(0);
    }

    @Override // hk.AbstractC5019a
    public final String A(int i10, int i11) {
        C5024f c5024f = this.f59305h;
        return Gj.w.u(c5024f.f59348a, i10, Math.min(i11, c5024f.f59349b));
    }

    public final void E(int i10) throws CharacterCodingException {
        C5024f c5024f = this.f59305h;
        char[] cArr = c5024f.f59348a;
        if (i10 != 0) {
            int i11 = this.f59330a;
            C5335f0.i(cArr, cArr, 0, i11, i11 + i10);
        }
        int i12 = c5024f.f59349b;
        while (i10 != i12) {
            int iA = ((C5032n) this.f59302e.f6400b).a(cArr, i10, i12 - i10);
            if (iA == -1) {
                c5024f.f59349b = Math.min(c5024f.f59348a.length, i10);
                this.f59304g = -1;
                break;
            }
            i10 += iA;
        }
        this.f59330a = 0;
    }

    public final void F() {
        C5030l c5030l = C5030l.f59357c;
        c5030l.getClass();
        char[] array = this.f59303f;
        kotlin.jvm.internal.l.g(array, "array");
        if (array.length == 16384) {
            c5030l.a(array);
        } else {
            throw new IllegalArgumentException(("Inconsistent internal invariant: unexpected array size " + array.length).toString());
        }
    }

    @Override // hk.AbstractC5019a
    public final void b(int i10, int i11) {
        this.f59333d.append(this.f59305h.f59348a, i10, i11 - i10);
    }

    @Override // hk.AbstractC5019a
    public boolean c() throws CharacterCodingException {
        o();
        int i10 = this.f59330a;
        while (true) {
            int iY = y(i10);
            if (iY == -1) {
                this.f59330a = iY;
                return false;
            }
            char c10 = this.f59305h.f59348a[iY];
            if (c10 != ' ' && c10 != '\n' && c10 != '\r' && c10 != '\t') {
                this.f59330a = iY;
                return AbstractC5019a.u(c10);
            }
            i10 = iY + 1;
        }
    }

    @Override // hk.AbstractC5019a
    public final String e() throws CharacterCodingException {
        char[] cArr;
        h('\"');
        int i10 = this.f59330a;
        C5024f c5024f = this.f59305h;
        int i11 = c5024f.f59349b;
        int i12 = i10;
        while (true) {
            cArr = c5024f.f59348a;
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
            int iY = y(i10);
            if (iY != -1) {
                return k(this.f59330a, iY, c5024f);
            }
            int i13 = this.f59330a;
            int i14 = i13 - 1;
            AbstractC5019a.r(this, F9.j.c("Expected quotation mark '\"', but had '", (i13 == c5024f.f59349b || i14 < 0) ? "EOF" : String.valueOf(c5024f.f59348a[i14]), "' instead"), i14, null, 4);
            throw null;
        }
        for (int i15 = i10; i15 < i12; i15++) {
            if (cArr[i15] == '\\') {
                return k(this.f59330a, i15, c5024f);
            }
        }
        this.f59330a = i12 + 1;
        return Gj.w.u(cArr, i10, Math.min(i12, c5024f.f59349b));
    }

    @Override // hk.AbstractC5019a
    public byte f() throws CharacterCodingException {
        o();
        int i10 = this.f59330a;
        while (true) {
            int iY = y(i10);
            if (iY == -1) {
                this.f59330a = iY;
                return (byte) 10;
            }
            int i11 = iY + 1;
            byte bC = C1906e.c(this.f59305h.f59348a[iY]);
            if (bC != 3) {
                this.f59330a = i11;
                return bC;
            }
            i10 = i11;
        }
    }

    @Override // hk.AbstractC5019a
    public void h(char c10) throws CharacterCodingException {
        o();
        int i10 = this.f59330a;
        while (true) {
            int iY = y(i10);
            if (iY == -1) {
                this.f59330a = iY;
                D(c10);
                throw null;
            }
            int i11 = iY + 1;
            char c11 = this.f59305h.f59348a[iY];
            if (c11 != ' ' && c11 != '\n' && c11 != '\r' && c11 != '\t') {
                this.f59330a = i11;
                if (c11 == c10) {
                    return;
                }
                D(c10);
                throw null;
            }
            i10 = i11;
        }
    }

    @Override // hk.AbstractC5019a
    public final void o() throws CharacterCodingException {
        int i10 = this.f59305h.f59349b - this.f59330a;
        if (i10 > this.f59304g) {
            return;
        }
        E(i10);
    }

    @Override // hk.AbstractC5019a
    public final CharSequence t() {
        return this.f59305h;
    }

    @Override // hk.AbstractC5019a
    public final String v(String keyToMatch, boolean z10) {
        kotlin.jvm.internal.l.g(keyToMatch, "keyToMatch");
        return null;
    }

    @Override // hk.AbstractC5019a
    public final int y(int i10) throws CharacterCodingException {
        C5024f c5024f = this.f59305h;
        if (i10 < c5024f.f59349b) {
            return i10;
        }
        this.f59330a = i10;
        o();
        return (this.f59330a != 0 || c5024f.length() == 0) ? -1 : 0;
    }

    @Override // hk.AbstractC5019a
    public int z() throws CharacterCodingException {
        int iY;
        char c10;
        int i10 = this.f59330a;
        while (true) {
            iY = y(i10);
            if (iY == -1 || !((c10 = this.f59305h.f59348a[iY]) == ' ' || c10 == '\n' || c10 == '\r' || c10 == '\t')) {
                break;
            }
            i10 = iY + 1;
        }
        this.f59330a = iY;
        return iY;
    }
}

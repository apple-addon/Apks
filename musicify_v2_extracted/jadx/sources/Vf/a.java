package Vf;

import F3.m;
import J3.C1358q;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f24227a;

    /* JADX INFO: renamed from: Vf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0252a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f24228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final char[] f24229b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f24230c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f24231d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f24232e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f24233f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final byte[] f24234g;

        public C0252a(String str, char[] cArr) {
            str.getClass();
            this.f24228a = str;
            cArr.getClass();
            this.f24229b = cArr;
            try {
                int length = cArr.length;
                RoundingMode roundingMode = RoundingMode.UNNECESSARY;
                int iC = Wf.b.c(length);
                this.f24231d = iC;
                int iMin = Math.min(8, Integer.lowestOneBit(iC));
                try {
                    this.f24232e = 8 / iMin;
                    this.f24233f = iC / iMin;
                    this.f24230c = cArr.length - 1;
                    byte[] bArr = new byte[128];
                    Arrays.fill(bArr, (byte) -1);
                    for (int i10 = 0; i10 < cArr.length; i10++) {
                        char c10 = cArr[i10];
                        if (!(c10 < 128)) {
                            throw new IllegalArgumentException(Bd.c.k("Non-ASCII character: %s", Character.valueOf(c10)));
                        }
                        if (!(bArr[c10] == -1)) {
                            throw new IllegalArgumentException(Bd.c.k("Duplicate character: %s", Character.valueOf(c10)));
                        }
                        bArr[c10] = (byte) i10;
                    }
                    this.f24234g = bArr;
                    boolean[] zArr = new boolean[this.f24232e];
                    for (int i11 = 0; i11 < this.f24233f; i11++) {
                        int i12 = this.f24231d;
                        RoundingMode roundingMode2 = RoundingMode.CEILING;
                        zArr[Wf.b.b(i11 * 8, i12)] = true;
                    }
                } catch (ArithmeticException e10) {
                    String str2 = new String(cArr);
                    throw new IllegalArgumentException(str2.length() != 0 ? "Illegal alphabet ".concat(str2) : new String("Illegal alphabet "), e10);
                }
            } catch (ArithmeticException e11) {
                throw new IllegalArgumentException(C1358q.b(35, cArr.length, "Illegal alphabet length "), e11);
            }
        }

        public final boolean equals(Object obj) {
            if (obj instanceof C0252a) {
                return Arrays.equals(this.f24229b, ((C0252a) obj).f24229b);
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(this.f24229b);
        }

        public final String toString() {
            return this.f24228a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final char[] f24235e;

        public b(C0252a c0252a) {
            super(c0252a, (Character) null);
            this.f24235e = new char[512];
            char[] cArr = c0252a.f24229b;
            m.n(cArr.length == 16);
            for (int i10 = 0; i10 < 256; i10++) {
                char[] cArr2 = this.f24235e;
                cArr2[i10] = cArr[i10 >>> 4];
                cArr2[i10 | 256] = cArr[i10 & 15];
            }
        }

        @Override // Vf.a.d, Vf.a
        public final void a(StringBuilder sb2, byte[] bArr, int i10) throws IOException {
            m.w(0, i10, bArr.length);
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = bArr[i11] & 255;
                char[] cArr = this.f24235e;
                sb2.append(cArr[i12]);
                sb2.append(cArr[i12 | 256]);
            }
        }

        @Override // Vf.a.d
        public final a c(C0252a c0252a, Character ch2) {
            return new b(c0252a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends d {
        public c(String str, String str2) {
            this(new C0252a(str, str2.toCharArray()), (Character) '=');
        }

        @Override // Vf.a.d, Vf.a
        public final void a(StringBuilder sb2, byte[] bArr, int i10) throws IOException {
            int i11 = 0;
            m.w(0, i10, bArr.length);
            for (int i12 = i10; i12 >= 3; i12 -= 3) {
                int i13 = i11 + 2;
                int i14 = ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11] & 255) << 16);
                i11 += 3;
                int i15 = i14 | (bArr[i13] & 255);
                C0252a c0252a = this.f24236b;
                sb2.append(c0252a.f24229b[i15 >>> 18]);
                char[] cArr = c0252a.f24229b;
                sb2.append(cArr[(i15 >>> 12) & 63]);
                sb2.append(cArr[(i15 >>> 6) & 63]);
                sb2.append(cArr[i15 & 63]);
            }
            if (i11 < i10) {
                b(sb2, bArr, i11, i10 - i11);
            }
        }

        @Override // Vf.a.d
        public final a c(C0252a c0252a, Character ch2) {
            return new c(c0252a, ch2);
        }

        public c(C0252a c0252a, Character ch2) {
            super(c0252a, ch2);
            m.n(c0252a.f24229b.length == 64);
        }
    }

    static {
        new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new d("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new d("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        f24227a = new b(new C0252a("base16()", "0123456789ABCDEF".toCharArray()));
    }

    public abstract void a(StringBuilder sb2, byte[] bArr, int i10) throws IOException;

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C0252a f24236b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Character f24237c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public transient a f24238d;

        /* JADX WARN: Code duplicated, block: B:9:0x0017  */
        public d(C0252a c0252a, Character ch2) {
            boolean z10;
            this.f24236b = c0252a;
            if (ch2 != null) {
                char cCharValue = ch2.charValue();
                byte[] bArr = c0252a.f24234g;
                if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = true;
            }
            m.q(z10, "Padding character %s was already in alphabet", ch2);
            this.f24237c = ch2;
        }

        @Override // Vf.a
        public void a(StringBuilder sb2, byte[] bArr, int i10) throws IOException {
            int i11 = 0;
            m.w(0, i10, bArr.length);
            while (i11 < i10) {
                C0252a c0252a = this.f24236b;
                b(sb2, bArr, i11, Math.min(c0252a.f24233f, i10 - i11));
                i11 += c0252a.f24233f;
            }
        }

        public final void b(StringBuilder sb2, byte[] bArr, int i10, int i11) throws IOException {
            m.w(i10, i10 + i11, bArr.length);
            C0252a c0252a = this.f24236b;
            int i12 = 0;
            m.n(i11 <= c0252a.f24233f);
            long j10 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                j10 = (j10 | ((long) (bArr[i10 + i13] & 255))) << 8;
            }
            int i14 = c0252a.f24231d;
            int i15 = ((i11 + 1) * 8) - i14;
            while (i12 < i11 * 8) {
                sb2.append(c0252a.f24229b[((int) (j10 >>> (i15 - i12))) & c0252a.f24230c]);
                i12 += i14;
            }
            Character ch2 = this.f24237c;
            if (ch2 != null) {
                while (i12 < c0252a.f24233f * 8) {
                    sb2.append(ch2.charValue());
                    i12 += i14;
                }
            }
        }

        public a c(C0252a c0252a, Character ch2) {
            return new d(c0252a, ch2);
        }

        public final boolean equals(Object obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f24236b.equals(dVar.f24236b) && C5335f0.r(this.f24237c, dVar.f24237c)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f24237c}) ^ Arrays.hashCode(this.f24236b.f24229b);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("BaseEncoding.");
            C0252a c0252a = this.f24236b;
            sb2.append(c0252a.f24228a);
            if (8 % c0252a.f24231d != 0) {
                Character ch2 = this.f24237c;
                if (ch2 == null) {
                    sb2.append(".omitPadding()");
                } else {
                    sb2.append(".withPadChar('");
                    sb2.append(ch2);
                    sb2.append("')");
                }
            }
            return sb2.toString();
        }

        public d(String str, String str2) {
            this(new C0252a(str, str2.toCharArray()), (Character) '=');
        }
    }
}

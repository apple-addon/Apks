package p453Vf;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import la.C20236f0;
import p035Bd.C0354c;
import p112F3.C1255m;
import p195J3.C2519q;
import p473Wf.C7479b;

/* JADX INFO: renamed from: Vf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC7217a {

    /* JADX INFO: renamed from: a */
    public static final b f24546a;

    /* JADX INFO: renamed from: Vf.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f24547a;

        /* JADX INFO: renamed from: b */
        public final char[] f24548b;

        /* JADX INFO: renamed from: c */
        public final int f24549c;

        /* JADX INFO: renamed from: d */
        public final int f24550d;

        /* JADX INFO: renamed from: e */
        public final int f24551e;

        /* JADX INFO: renamed from: f */
        public final int f24552f;

        /* JADX INFO: renamed from: g */
        public final byte[] f24553g;

        public a(String str, char[] cArr) {
            str.getClass();
            this.f24547a = str;
            cArr.getClass();
            this.f24548b = cArr;
            try {
                int length = cArr.length;
                RoundingMode roundingMode = RoundingMode.UNNECESSARY;
                int iM9900c = C7479b.m9900c(length);
                this.f24550d = iM9900c;
                int iMin = Math.min(8, Integer.lowestOneBit(iM9900c));
                try {
                    this.f24551e = 8 / iMin;
                    this.f24552f = iM9900c / iMin;
                    this.f24549c = cArr.length - 1;
                    byte[] bArr = new byte[128];
                    Arrays.fill(bArr, (byte) -1);
                    for (int i10 = 0; i10 < cArr.length; i10++) {
                        char c10 = cArr[i10];
                        if (!(c10 < 128)) {
                            throw new IllegalArgumentException(C0354c.m567k("Non-ASCII character: %s", Character.valueOf(c10)));
                        }
                        if (!(bArr[c10] == -1)) {
                            throw new IllegalArgumentException(C0354c.m567k("Duplicate character: %s", Character.valueOf(c10)));
                        }
                        bArr[c10] = (byte) i10;
                    }
                    this.f24553g = bArr;
                    boolean[] zArr = new boolean[this.f24551e];
                    for (int i11 = 0; i11 < this.f24552f; i11++) {
                        int i12 = this.f24550d;
                        RoundingMode roundingMode2 = RoundingMode.CEILING;
                        zArr[C7479b.m9899b(i11 * 8, i12)] = true;
                    }
                } catch (ArithmeticException e10) {
                    String str2 = new String(cArr);
                    throw new IllegalArgumentException(str2.length() != 0 ? "Illegal alphabet ".concat(str2) : new String("Illegal alphabet "), e10);
                }
            } catch (ArithmeticException e11) {
                throw new IllegalArgumentException(C2519q.m4020b(35, cArr.length, "Illegal alphabet length "), e11);
            }
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return Arrays.equals(this.f24548b, ((a) obj).f24548b);
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(this.f24548b);
        }

        public final String toString() {
            return this.f24547a;
        }
    }

    /* JADX INFO: renamed from: Vf.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends d {

        /* JADX INFO: renamed from: e */
        public final char[] f24554e;

        public b(a aVar) {
            super(aVar, (Character) null);
            this.f24554e = new char[512];
            char[] cArr = aVar.f24548b;
            C1255m.m2200n(cArr.length == 16);
            for (int i10 = 0; i10 < 256; i10++) {
                char[] cArr2 = this.f24554e;
                cArr2[i10] = cArr[i10 >>> 4];
                cArr2[i10 | 256] = cArr[i10 & 15];
            }
        }

        @Override // p453Vf.AbstractC7217a.d, p453Vf.AbstractC7217a
        /* JADX INFO: renamed from: a */
        public final void mo9697a(StringBuilder sb2, byte[] bArr, int i10) throws IOException {
            C1255m.m2209w(0, i10, bArr.length);
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = bArr[i11] & 255;
                char[] cArr = this.f24554e;
                sb2.append(cArr[i12]);
                sb2.append(cArr[i12 | 256]);
            }
        }

        @Override // p453Vf.AbstractC7217a.d
        /* JADX INFO: renamed from: c */
        public final AbstractC7217a mo9698c(a aVar, Character ch2) {
            return new b(aVar);
        }
    }

    /* JADX INFO: renamed from: Vf.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends d {
        public c(String str, String str2) {
            this(new a(str, str2.toCharArray()), (Character) '=');
        }

        @Override // p453Vf.AbstractC7217a.d, p453Vf.AbstractC7217a
        /* JADX INFO: renamed from: a */
        public final void mo9697a(StringBuilder sb2, byte[] bArr, int i10) throws IOException {
            int i11 = 0;
            C1255m.m2209w(0, i10, bArr.length);
            for (int i12 = i10; i12 >= 3; i12 -= 3) {
                int i13 = i11 + 2;
                int i14 = ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11] & 255) << 16);
                i11 += 3;
                int i15 = i14 | (bArr[i13] & 255);
                a aVar = this.f24555b;
                sb2.append(aVar.f24548b[i15 >>> 18]);
                char[] cArr = aVar.f24548b;
                sb2.append(cArr[(i15 >>> 12) & 63]);
                sb2.append(cArr[(i15 >>> 6) & 63]);
                sb2.append(cArr[i15 & 63]);
            }
            if (i11 < i10) {
                m9699b(sb2, bArr, i11, i10 - i11);
            }
        }

        @Override // p453Vf.AbstractC7217a.d
        /* JADX INFO: renamed from: c */
        public final AbstractC7217a mo9698c(a aVar, Character ch2) {
            return new c(aVar, ch2);
        }

        public c(a aVar, Character ch2) {
            super(aVar, ch2);
            C1255m.m2200n(aVar.f24548b.length == 64);
        }
    }

    static {
        new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new d("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new d("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        f24546a = new b(new a("base16()", "0123456789ABCDEF".toCharArray()));
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo9697a(StringBuilder sb2, byte[] bArr, int i10) throws IOException;

    /* JADX INFO: renamed from: Vf.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends AbstractC7217a {

        /* JADX INFO: renamed from: b */
        public final a f24555b;

        /* JADX INFO: renamed from: c */
        public final Character f24556c;

        /* JADX INFO: renamed from: d */
        public transient AbstractC7217a f24557d;

        /* JADX WARN: Code duplicated, block: B:9:0x0017  */
        public d(a aVar, Character ch2) {
            boolean z10;
            this.f24555b = aVar;
            if (ch2 != null) {
                char cCharValue = ch2.charValue();
                byte[] bArr = aVar.f24553g;
                if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = true;
            }
            C1255m.m2203q(z10, "Padding character %s was already in alphabet", ch2);
            this.f24556c = ch2;
        }

        @Override // p453Vf.AbstractC7217a
        /* JADX INFO: renamed from: a */
        public void mo9697a(StringBuilder sb2, byte[] bArr, int i10) throws IOException {
            int i11 = 0;
            C1255m.m2209w(0, i10, bArr.length);
            while (i11 < i10) {
                a aVar = this.f24555b;
                m9699b(sb2, bArr, i11, Math.min(aVar.f24552f, i10 - i11));
                i11 += aVar.f24552f;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m9699b(StringBuilder sb2, byte[] bArr, int i10, int i11) throws IOException {
            C1255m.m2209w(i10, i10 + i11, bArr.length);
            a aVar = this.f24555b;
            int i12 = 0;
            C1255m.m2200n(i11 <= aVar.f24552f);
            long j10 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                j10 = (j10 | ((long) (bArr[i10 + i13] & 255))) << 8;
            }
            int i14 = aVar.f24550d;
            int i15 = ((i11 + 1) * 8) - i14;
            while (i12 < i11 * 8) {
                sb2.append(aVar.f24548b[((int) (j10 >>> (i15 - i12))) & aVar.f24549c]);
                i12 += i14;
            }
            Character ch2 = this.f24556c;
            if (ch2 != null) {
                while (i12 < aVar.f24552f * 8) {
                    sb2.append(ch2.charValue());
                    i12 += i14;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public AbstractC7217a mo9698c(a aVar, Character ch2) {
            return new d(aVar, ch2);
        }

        public final boolean equals(Object obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f24555b.equals(dVar.f24555b) && C20236f0.m26736r(this.f24556c, dVar.f24556c)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f24556c}) ^ Arrays.hashCode(this.f24555b.f24548b);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("BaseEncoding.");
            a aVar = this.f24555b;
            sb2.append(aVar.f24547a);
            if (8 % aVar.f24550d != 0) {
                Character ch2 = this.f24556c;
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
            this(new a(str, str2.toCharArray()), (Character) '=');
        }
    }
}

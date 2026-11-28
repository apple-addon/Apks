package p939wk;

import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p088E0.C0938x;
import p118F9.C1357c;
import p149Gj.C1711b;
import p149Gj.C1732w;
import p195J3.C2462J;
import p195J3.C2533x;
import p961xk.C25208b;

/* JADX INFO: renamed from: wk.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C24745i implements Serializable, Comparable<C24745i> {

    /* JADX INFO: renamed from: d */
    public static final C24745i f84261d = new C24745i(new byte[0]);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public final byte[] f84262a;

    /* JADX INFO: renamed from: b */
    public transient int f84263b;

    /* JADX INFO: renamed from: c */
    public transient String f84264c;

    /* JADX INFO: renamed from: wk.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:66:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:68:0x00e8 A[RETURN] */
        /* JADX INFO: renamed from: a */
        public static C24745i m30818a(String str) {
            char c10;
            int i10;
            char cCharAt;
            char c11 = 'A';
            C19981l.m26525g(str, "<this>");
            byte[] bArr = C24737a.f84245a;
            int length = str.length();
            while (true) {
                c10 = '\t';
                if (length <= 0 || !((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
                    break;
                }
                length--;
            }
            int i11 = (int) ((((long) length) * 6) / 8);
            byte[] bArrCopyOf = new byte[i11];
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (true) {
                if (i12 >= length) {
                    int i16 = i13 % 4;
                    if (i16 != 1) {
                        if (i16 == 2) {
                            bArrCopyOf[i15] = (byte) ((i14 << 12) >> 16);
                            i15 = 1 + i15;
                        } else if (i16 == 3) {
                            int i17 = i14 << 6;
                            int i18 = 1 + i15;
                            bArrCopyOf[i15] = (byte) (i17 >> 16);
                            i15 += 2;
                            bArrCopyOf[i18] = (byte) (i17 >> 8);
                        }
                        if (i15 != i11) {
                            bArrCopyOf = Arrays.copyOf(bArrCopyOf, i15);
                            C19981l.m26524f(bArrCopyOf, "copyOf(...)");
                        }
                    }
                    if (bArrCopyOf != null) {
                        return new C24745i(bArrCopyOf);
                    }
                    return null;
                }
                char cCharAt2 = str.charAt(i12);
                char c12 = c11;
                if (c11 <= cCharAt2 && cCharAt2 < '[') {
                    i10 = cCharAt2 - 'A';
                } else if ('a' <= cCharAt2 && cCharAt2 < '{') {
                    i10 = cCharAt2 - 'G';
                } else if ('0' <= cCharAt2 && cCharAt2 < ':') {
                    i10 = cCharAt2 + 4;
                } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                    i10 = 62;
                } else {
                    if (cCharAt2 != '/' && cCharAt2 != '_') {
                        if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != c10) {
                            break;
                        }
                    } else {
                        i10 = 63;
                    }
                    i12++;
                    c11 = c12;
                    c10 = '\t';
                }
                int i19 = i10 | (i14 << 6);
                i13++;
                if (i13 % 4 == 0) {
                    bArrCopyOf[i15] = (byte) (i19 >> 16);
                    int i20 = i15 + 2;
                    bArrCopyOf[i15 + 1] = (byte) (i19 >> 8);
                    i15 += 3;
                    bArrCopyOf[i20] = (byte) i19;
                }
                i14 = i19;
                i12++;
                c11 = c12;
                c10 = '\t';
            }
            bArrCopyOf = null;
            if (bArrCopyOf != null) {
                return new C24745i(bArrCopyOf);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public static C24745i m30819b(String str) {
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                bArr[i10] = (byte) (C25208b.m31314a(str.charAt(i11 + 1)) + (C25208b.m31314a(str.charAt(i11)) << 4));
            }
            return new C24745i(bArr);
        }

        /* JADX INFO: renamed from: c */
        public static C24745i m30820c(String str) {
            C19981l.m26525g(str, "<this>");
            byte[] bytes = str.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            C24745i c24745i = new C24745i(bytes);
            c24745i.f84264c = str;
            return c24745i;
        }

        /* JADX INFO: renamed from: d */
        public static C24745i m30821d(byte[] bArr) {
            C24745i c24745i = C24745i.f84261d;
            int length = bArr.length;
            C0938x.m1638l(bArr.length, 0, length);
            return new C24745i(C20236f0.m26731m(bArr, 0, length));
        }
    }

    public C24745i(byte[] data) {
        C19981l.m26525g(data, "data");
        this.f84262a = data;
    }

    /* JADX INFO: renamed from: q */
    public static int m30813q(C24745i c24745i, C24745i other) {
        c24745i.getClass();
        C19981l.m26525g(other, "other");
        return c24745i.mo30762p(0, other.f84262a);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, NoSuchFieldException, IOException {
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "byteCount < 0: ").toString());
        }
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (i11 < i10) {
            int i12 = objectInputStream.read(bArr, i11, i10 - i11);
            if (i12 == -1) {
                throw new EOFException();
            }
            i11 += i12;
        }
        C24745i c24745i = new C24745i(bArr);
        Field declaredField = C24745i.class.getDeclaredField(CarrierLinkQueryParameters.ADAM_ID);
        declaredField.setAccessible(true);
        declaredField.set(this, c24745i.f84262a);
    }

    /* JADX INFO: renamed from: u */
    public static int m30814u(C24745i c24745i, C24745i other) {
        c24745i.getClass();
        C19981l.m26525g(other, "other");
        return c24745i.mo30765t(other.f84262a);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f84262a.length);
        objectOutputStream.write(this.f84262a);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ C24745i m30815y(C24745i c24745i, int i10, int i11, int i12) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = -1234567890;
        }
        return c24745i.mo30768x(i10, i11);
    }

    /* JADX INFO: renamed from: A */
    public final String m30816A() {
        String str = this.f84264c;
        if (str != null) {
            return str;
        }
        byte[] bArrMo30763r = mo30763r();
        C19981l.m26525g(bArrMo30763r, "<this>");
        String str2 = new String(bArrMo30763r, C1711b.f5563b);
        this.f84264c = str2;
        return str2;
    }

    /* JADX INFO: renamed from: B */
    public void mo30755B(C24742f buffer, int i10) {
        C19981l.m26525g(buffer, "buffer");
        buffer.m30793c0(i10, this.f84262a);
    }

    /* JADX INFO: renamed from: a */
    public String mo30758a() {
        byte[] bArr = this.f84262a;
        byte[] map = C24737a.f84245a;
        C19981l.m26525g(bArr, "<this>");
        C19981l.m26525g(map, "map");
        byte[] bArr2 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            byte b10 = bArr[i10];
            int i12 = i10 + 2;
            byte b11 = bArr[i10 + 1];
            i10 += 3;
            byte b12 = bArr[i12];
            bArr2[i11] = map[(b10 & 255) >> 2];
            bArr2[i11 + 1] = map[((b10 & 3) << 4) | ((b11 & 255) >> 4)];
            int i13 = i11 + 3;
            bArr2[i11 + 2] = map[((b11 & 15) << 2) | ((b12 & 255) >> 6)];
            i11 += 4;
            bArr2[i13] = map[b12 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 == 1) {
            byte b13 = bArr[i10];
            bArr2[i11] = map[(b13 & 255) >> 2];
            bArr2[i11 + 1] = map[(b13 & 3) << 4];
            bArr2[i11 + 2] = 61;
            bArr2[i11 + 3] = 61;
        } else if (length2 == 2) {
            int i14 = i10 + 1;
            byte b14 = bArr[i10];
            byte b15 = bArr[i14];
            bArr2[i11] = map[(b14 & 255) >> 2];
            bArr2[i11 + 1] = map[((b14 & 3) << 4) | ((b15 & 255) >> 4)];
            bArr2[i11 + 2] = map[(b15 & 15) << 2];
            bArr2[i11 + 3] = 61;
        }
        return new String(bArr2, C1711b.f5563b);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C24745i other) {
        C19981l.m26525g(other, "other");
        int iMo30760n = mo30760n();
        int iMo30760n2 = other.mo30760n();
        int iMin = Math.min(iMo30760n, iMo30760n2);
        for (int i10 = 0; i10 < iMin; i10++) {
            int iMo30764s = mo30764s(i10) & 255;
            int iMo30764s2 = other.mo30764s(i10) & 255;
            if (iMo30764s != iMo30764s2) {
                return iMo30764s < iMo30764s2 ? -1 : 1;
            }
        }
        if (iMo30760n == iMo30760n2) {
            return 0;
        }
        return iMo30760n < iMo30760n2 ? -1 : 1;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C24745i) {
            C24745i c24745i = (C24745i) obj;
            int iMo30760n = c24745i.mo30760n();
            byte[] bArr = this.f84262a;
            if (iMo30760n == bArr.length && c24745i.mo30766v(0, 0, bArr.length, bArr)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public C24745i mo30759g(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f84262a, 0, mo30760n());
        byte[] bArrDigest = messageDigest.digest();
        C19981l.m26522d(bArrDigest);
        return new C24745i(bArrDigest);
    }

    public int hashCode() {
        int i10 = this.f84263b;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = Arrays.hashCode(this.f84262a);
        this.f84263b = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: n */
    public int mo30760n() {
        return this.f84262a.length;
    }

    /* JADX INFO: renamed from: o */
    public String mo30761o() {
        byte[] bArr = this.f84262a;
        char[] cArr = new char[bArr.length * 2];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            char[] cArr2 = C25208b.f86002a;
            cArr[i10] = cArr2[(b10 >> 4) & 15];
            i10 += 2;
            cArr[i11] = cArr2[b10 & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: p */
    public int mo30762p(int i10, byte[] other) {
        C19981l.m26525g(other, "other");
        int length = this.f84262a.length - other.length;
        int iMax = Math.max(i10, 0);
        if (iMax > length) {
            return -1;
        }
        while (!C0938x.m1637k(iMax, this.f84262a, 0, other, other.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    /* JADX INFO: renamed from: r */
    public byte[] mo30763r() {
        return this.f84262a;
    }

    /* JADX INFO: renamed from: s */
    public byte mo30764s(int i10) {
        return this.f84262a[i10];
    }

    /* JADX INFO: renamed from: t */
    public int mo30765t(byte[] other) {
        C19981l.m26525g(other, "other");
        for (int iMin = Math.min(mo30760n(), this.f84262a.length - other.length); -1 < iMin; iMin--) {
            if (C0938x.m1637k(iMin, this.f84262a, 0, other, other.length)) {
                return iMin;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:182:0x01c3 A[EDGE_INSN: B:182:0x01c3->B:183:0x01c4 BREAK  A[LOOP:0: B:7:0x000e->B:247:0x000e]] */
    public String toString() {
        byte b10;
        int i10;
        C24745i c24745i = this;
        byte[] bArr = c24745i.f84262a;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        loop0: while (i11 < length) {
            byte b11 = bArr[i11];
            if (b11 < 0) {
                if ((b11 >> 5) != -2) {
                    if ((b11 >> 4) != -2) {
                        if ((b11 >> 3) != -2) {
                            if (i13 == 64) {
                                break;
                            }
                            i12 = -1;
                            break;
                        }
                        int i14 = i11 + 3;
                        if (length > i14) {
                            byte b12 = bArr[i11 + 1];
                            if ((b12 & 192) != 128) {
                                if (i13 == 64) {
                                    break;
                                }
                                i12 = -1;
                                break;
                            }
                            byte b13 = bArr[i11 + 2];
                            if ((b13 & 192) != 128) {
                                if (i13 == 64) {
                                    break;
                                }
                                i12 = -1;
                                break;
                            }
                            byte b14 = bArr[i14];
                            if ((b14 & 192) != 128) {
                                if (i13 == 64) {
                                    break;
                                }
                                i12 = -1;
                                break;
                            }
                            int i15 = (((b14 ^ 3678080) ^ (b13 << 6)) ^ (b12 << 12)) ^ (b11 << 18);
                            if (i15 <= 1114111) {
                                if (55296 <= i15 && i15 < 57344) {
                                    if (i13 == 64) {
                                        break;
                                    }
                                    i12 = -1;
                                    break;
                                }
                                if (i15 >= 65536) {
                                    int i16 = i13 + 1;
                                    if (i13 == 64) {
                                        break;
                                    }
                                    if ((i15 != 10 && i15 != 13 && ((i15 >= 0 && i15 < 32) || (127 <= i15 && i15 < 160))) || i15 == 65533) {
                                        i12 = -1;
                                        break;
                                    }
                                    i12 += i15 < 65536 ? 1 : 2;
                                    Unit unit = Unit.f64582a;
                                    i11 += 4;
                                    i13 = i16;
                                } else {
                                    if (i13 == 64) {
                                        break;
                                    }
                                    i12 = -1;
                                    break;
                                }
                            } else {
                                if (i13 == 64) {
                                    break;
                                }
                                i12 = -1;
                                break;
                            }
                        } else {
                            if (i13 == 64) {
                                break;
                            }
                            i12 = -1;
                            break;
                        }
                    } else {
                        int i17 = i11 + 2;
                        if (length > i17) {
                            byte b15 = bArr[i11 + 1];
                            if ((b15 & 192) != 128) {
                                if (i13 == 64) {
                                    break;
                                }
                                i12 = -1;
                                break;
                            }
                            byte b16 = bArr[i17];
                            if ((b16 & 192) != 128) {
                                if (i13 == 64) {
                                    break;
                                }
                                i12 = -1;
                                break;
                            }
                            int i18 = ((b16 ^ (-123008)) ^ (b15 << 6)) ^ (b11 << 12);
                            if (i18 >= 2048) {
                                if (55296 <= i18 && i18 < 57344) {
                                    if (i13 == 64) {
                                        break;
                                    }
                                    i12 = -1;
                                    break;
                                }
                                i10 = i13 + 1;
                                if (i13 == 64) {
                                    break;
                                }
                                if ((i18 != 10 && i18 != 13 && ((i18 >= 0 && i18 < 32) || (127 <= i18 && i18 < 160))) || i18 == 65533) {
                                    i12 = -1;
                                    break;
                                }
                                i12 += i18 < 65536 ? 1 : 2;
                                Unit unit2 = Unit.f64582a;
                                i11 += 3;
                                i13 = i10;
                            } else {
                                if (i13 == 64) {
                                    break;
                                }
                                i12 = -1;
                                break;
                            }
                        } else {
                            if (i13 == 64) {
                                break;
                            }
                            i12 = -1;
                            break;
                        }
                    }
                } else {
                    int i19 = i11 + 1;
                    if (length > i19) {
                        byte b17 = bArr[i19];
                        if ((b17 & 192) != 128) {
                            if (i13 == 64) {
                                break;
                            }
                            i12 = -1;
                            break;
                        }
                        int i20 = (b17 ^ 3968) ^ (b11 << 6);
                        if (i20 >= 128) {
                            i10 = i13 + 1;
                            if (i13 == 64) {
                                break;
                            }
                            if ((i20 != 10 && i20 != 13 && ((i20 >= 0 && i20 < 32) || (127 <= i20 && i20 < 160))) || i20 == 65533) {
                                i12 = -1;
                                break;
                            }
                            i12 += i20 < 65536 ? 1 : 2;
                            Unit unit3 = Unit.f64582a;
                            i11 += 2;
                            i13 = i10;
                        } else {
                            if (i13 == 64) {
                                break;
                            }
                            i12 = -1;
                            break;
                        }
                    } else {
                        if (i13 == 64) {
                            break;
                        }
                        i12 = -1;
                        break;
                    }
                }
            } else {
                int i21 = i13 + 1;
                if (i13 == 64) {
                    break;
                }
                if ((b11 == 10 || b11 == 13 || ((b11 < 0 || b11 >= 32) && (127 > b11 || b11 >= 160))) && b11 != 65533) {
                    i12 += b11 < 65536 ? 1 : 2;
                    i11++;
                    while (true) {
                        i13 = i21;
                        if (i11 < length && (b10 = bArr[i11]) >= 0) {
                            i11++;
                            i21 = i13 + 1;
                            if (i13 == 64) {
                                break loop0;
                            }
                            if ((b10 == 10 || b10 == 13 || ((b10 < 0 || b10 >= 32) && (127 > b10 || b10 >= 160))) && b10 != 65533) {
                                i12 += b10 < 65536 ? 1 : 2;
                            }
                        }
                    }
                }
                i12 = -1;
                break;
            }
        }
        if (i12 != -1) {
            String strM30816A = c24745i.m30816A();
            String strSubstring = strM30816A.substring(0, i12);
            C19981l.m26524f(strSubstring, "substring(...)");
            String strM2970B = C1732w.m2970B(C1732w.m2970B(C1732w.m2970B(strSubstring, "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
            if (i12 >= strM30816A.length()) {
                return C2462J.m3878c(']', "[text=", strM2970B);
            }
            return "[size=" + c24745i.f84262a.length + " text=" + strM2970B + "…]";
        }
        if (c24745i.f84262a.length <= 64) {
            return "[hex=" + c24745i.mo30761o() + ']';
        }
        StringBuilder sb2 = new StringBuilder("[size=");
        sb2.append(c24745i.f84262a.length);
        sb2.append(" hex=");
        byte[] bArr2 = c24745i.f84262a;
        if (64 > bArr2.length) {
            throw new IllegalArgumentException(C2533x.m4043d(new StringBuilder("endIndex > length("), c24745i.f84262a.length, ')').toString());
        }
        if (64 != bArr2.length) {
            c24745i = new C24745i(C20236f0.m26731m(bArr2, 0, 64));
        }
        sb2.append(c24745i.mo30761o());
        sb2.append("…]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: v */
    public boolean mo30766v(int i10, int i11, int i12, byte[] other) {
        C19981l.m26525g(other, "other");
        if (i10 < 0) {
            return false;
        }
        byte[] bArr = this.f84262a;
        return i10 <= bArr.length - i12 && i11 >= 0 && i11 <= other.length - i12 && C0938x.m1637k(i10, bArr, i11, other, i12);
    }

    /* JADX INFO: renamed from: w */
    public boolean mo30767w(int i10, C24745i other, int i11) {
        C19981l.m26525g(other, "other");
        return other.mo30766v(0, i10, i11, this.f84262a);
    }

    /* JADX INFO: renamed from: x */
    public C24745i mo30768x(int i10, int i11) {
        if (i11 == -1234567890) {
            i11 = mo30760n();
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.f84262a;
        if (i11 > bArr.length) {
            throw new IllegalArgumentException(C2533x.m4043d(new StringBuilder("endIndex > length("), this.f84262a.length, ')').toString());
        }
        if (i11 - i10 >= 0) {
            return (i10 == 0 && i11 == bArr.length) ? this : new C24745i(C20236f0.m26731m(bArr, i10, i11));
        }
        throw new IllegalArgumentException("endIndex < beginIndex");
    }

    /* JADX INFO: renamed from: z */
    public C24745i mo30769z() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f84262a;
            if (i10 >= bArr.length) {
                return this;
            }
            byte b10 = bArr[i10];
            if (b10 >= 65 && b10 <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                C19981l.m26524f(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i10] = (byte) (b10 + 32);
                for (int i11 = i10 + 1; i11 < bArrCopyOf.length; i11++) {
                    byte b11 = bArrCopyOf[i11];
                    if (b11 >= 65 && b11 <= 90) {
                        bArrCopyOf[i11] = (byte) (b11 + 32);
                    }
                }
                return new C24745i(bArrCopyOf);
            }
            i10++;
        }
    }
}

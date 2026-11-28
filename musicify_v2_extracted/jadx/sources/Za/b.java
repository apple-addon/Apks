package Za;

import com.google.android.exoplayer2.C;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f28252a = "0123456789ABCDEF".toCharArray();

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28253a;

        static {
            int[] iArr = new int[EnumC0319b.values().length];
            f28253a = iArr;
            try {
                iArr[EnumC0319b.AES_128.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28253a[EnumC0319b.AES_256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Za.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0319b {
        private static final /* synthetic */ EnumC0319b[] $VALUES;
        public static final EnumC0319b AES_128;
        public static final EnumC0319b AES_256;

        static {
            EnumC0319b enumC0319b = new EnumC0319b("AES_128", 0);
            AES_128 = enumC0319b;
            EnumC0319b enumC0319b2 = new EnumC0319b("AES_256", 1);
            AES_256 = enumC0319b2;
            $VALUES = new EnumC0319b[]{enumC0319b, enumC0319b2};
        }

        public EnumC0319b() {
            throw null;
        }

        public static EnumC0319b valueOf(String str) {
            return (EnumC0319b) Enum.valueOf(EnumC0319b.class, str);
        }

        public static EnumC0319b[] values() {
            return (EnumC0319b[]) $VALUES.clone();
        }
    }

    public static byte[] a(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("hexBinary needs to be even-length: ".concat(str));
        }
        byte[] bArr = new byte[length / 2];
        for (int i10 = 0; i10 < length; i10 += 2) {
            int iC = c(str.charAt(i10));
            int iC2 = c(str.charAt(i10 + 1));
            if (iC == -1 || iC2 == -1) {
                throw new IllegalArgumentException("contains illegal character for hexBinary: ".concat(str));
            }
            bArr[i10 / 2] = (byte) ((iC * 16) + iC2);
        }
        return bArr;
    }

    public static String b(String str, String str2, EnumC0319b enumC0319b) throws Za.a {
        byte[] bArrA = a(str);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, 16, bArrA.length);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArrA, 0, 16);
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            byte[] bArrCopyOf = new byte[0];
            int i10 = a.f28253a[enumC0319b.ordinal()];
            if (i10 == 1) {
                bArrCopyOf = Arrays.copyOf(a(str2), 16);
            } else if (i10 == 2) {
                bArrCopyOf = a(str2);
            }
            cipher.init(2, new SecretKeySpec(bArrCopyOf, "AES"), new IvParameterSpec(bArrCopyOfRange2));
            return new String(cipher.doFinal(bArrCopyOfRange), C.UTF8_NAME);
        } catch (Exception e10) {
            throw new Za.a(e10.getMessage(), e10.getCause());
        }
    }

    public static int c(char c10) {
        if ('0' <= c10 && c10 <= '9') {
            return c10 - '0';
        }
        if ('A' <= c10 && c10 <= 'F') {
            return c10 - '7';
        }
        if ('a' > c10 || c10 > 'f') {
            return -1;
        }
        return c10 - 'W';
    }

    public static String d(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b10 : bArr) {
            char[] cArr = f28252a;
            sb2.append(cArr[(b10 >> 4) & 15]);
            sb2.append(cArr[b10 & 15]);
        }
        return sb2.toString();
    }
}

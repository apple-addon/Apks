package p528Za;

import com.google.android.exoplayer2.C16311C;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: Za.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C8253b {

    /* JADX INFO: renamed from: a */
    public static final char[] f28654a = "0123456789ABCDEF".toCharArray();

    /* JADX INFO: renamed from: Za.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f28655a;

        static {
            int[] iArr = new int[b.values().length];
            f28655a = iArr;
            try {
                iArr[b.AES_128.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28655a[b.AES_256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Za.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b AES_128;
        public static final b AES_256;

        static {
            b bVar = new b("AES_128", 0);
            AES_128 = bVar;
            b bVar2 = new b("AES_256", 1);
            AES_256 = bVar2;
            $VALUES = new b[]{bVar, bVar2};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m10800a(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("hexBinary needs to be even-length: ".concat(str));
        }
        byte[] bArr = new byte[length / 2];
        for (int i10 = 0; i10 < length; i10 += 2) {
            int iM10802c = m10802c(str.charAt(i10));
            int iM10802c2 = m10802c(str.charAt(i10 + 1));
            if (iM10802c == -1 || iM10802c2 == -1) {
                throw new IllegalArgumentException("contains illegal character for hexBinary: ".concat(str));
            }
            bArr[i10 / 2] = (byte) ((iM10802c * 16) + iM10802c2);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public static String m10801b(String str, String str2, b bVar) throws C8252a {
        byte[] bArrM10800a = m10800a(str);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrM10800a, 16, bArrM10800a.length);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArrM10800a, 0, 16);
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            byte[] bArrCopyOf = new byte[0];
            int i10 = a.f28655a[bVar.ordinal()];
            if (i10 == 1) {
                bArrCopyOf = Arrays.copyOf(m10800a(str2), 16);
            } else if (i10 == 2) {
                bArrCopyOf = m10800a(str2);
            }
            cipher.init(2, new SecretKeySpec(bArrCopyOf, "AES"), new IvParameterSpec(bArrCopyOfRange2));
            return new String(cipher.doFinal(bArrCopyOfRange), C16311C.UTF8_NAME);
        } catch (Exception e10) {
            throw new C8252a(e10.getMessage(), e10.getCause());
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m10802c(char c10) {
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

    /* JADX INFO: renamed from: d */
    public static String m10803d(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b10 : bArr) {
            char[] cArr = f28654a;
            sb2.append(cArr[(b10 >> 4) & 15]);
            sb2.append(cArr[b10 & 15]);
        }
        return sb2.toString();
    }
}

package p949x8;

import android.util.Base64;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p149Gj.C1711b;

/* JADX INFO: renamed from: x8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24919a {
    /* JADX INFO: renamed from: a */
    public static String m31105a(String input, String key) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, IllegalArgumentException, InvalidAlgorithmParameterException {
        C19981l.m26525g(input, "input");
        C19981l.m26525g(key, "key");
        byte[] bArrDecode = Base64.decode(input, 2);
        C19981l.m26522d(bArrDecode);
        byte[] bArrM26731m = C20236f0.m26731m(bArrDecode, 16, bArrDecode.length);
        byte[] bArrM26731m2 = C20236f0.m26731m(bArrDecode, 0, 16);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        Charset charset = C1711b.f5563b;
        byte[] bytes = key.getBytes(charset);
        C19981l.m26524f(bytes, "getBytes(...)");
        byte[] bArrCopyOf = Arrays.copyOf(bytes, 16);
        C19981l.m26524f(bArrCopyOf, "copyOf(...)");
        cipher.init(2, new SecretKeySpec(bArrCopyOf, "AES"), new IvParameterSpec(bArrM26731m2));
        byte[] bArrDoFinal = cipher.doFinal(bArrM26731m);
        C19981l.m26522d(bArrDoFinal);
        return new String(bArrDoFinal, charset);
    }

    /* JADX INFO: renamed from: b */
    public static String m31106b(String input, String key) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        C19981l.m26525g(input, "input");
        C19981l.m26525g(key, "key");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        Charset charset = C1711b.f5563b;
        byte[] bytes = key.getBytes(charset);
        C19981l.m26524f(bytes, "getBytes(...)");
        byte[] bArrCopyOf = Arrays.copyOf(bytes, 16);
        C19981l.m26524f(bArrCopyOf, "copyOf(...)");
        cipher.init(1, new SecretKeySpec(bArrCopyOf, "AES"));
        byte[] bytes2 = input.getBytes(charset);
        C19981l.m26524f(bytes2, "getBytes(...)");
        byte[] bArrDoFinal = cipher.doFinal(bytes2);
        byte[] iv = cipher.getIV();
        C19981l.m26524f(iv, "getIV(...)");
        C19981l.m26522d(bArrDoFinal);
        int length = iv.length;
        int length2 = bArrDoFinal.length;
        byte[] bArrCopyOf2 = Arrays.copyOf(iv, length + length2);
        System.arraycopy(bArrDoFinal, 0, bArrCopyOf2, length, length2);
        C19981l.m26522d(bArrCopyOf2);
        String strEncodeToString = Base64.encodeToString(bArrCopyOf2, 2);
        C19981l.m26524f(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}

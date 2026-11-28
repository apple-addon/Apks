package p473x8;

import Gj.C1150b;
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
import kotlin.jvm.internal.l;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static String a(String input, String key) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, IllegalArgumentException, InvalidAlgorithmParameterException {
        l.g(input, "input");
        l.g(key, "key");
        byte[] bArrDecode = Base64.decode(input, 2);
        l.d(bArrDecode);
        byte[] bArrM = C5335f0.m(bArrDecode, 16, bArrDecode.length);
        byte[] bArrM2 = C5335f0.m(bArrDecode, 0, 16);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        Charset charset = C1150b.f5517b;
        byte[] bytes = key.getBytes(charset);
        l.f(bytes, "getBytes(...)");
        byte[] bArrCopyOf = Arrays.copyOf(bytes, 16);
        l.f(bArrCopyOf, "copyOf(...)");
        cipher.init(2, new SecretKeySpec(bArrCopyOf, "AES"), new IvParameterSpec(bArrM2));
        byte[] bArrDoFinal = cipher.doFinal(bArrM);
        l.d(bArrDoFinal);
        return new String(bArrDoFinal, charset);
    }

    public static String b(String input, String key) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        l.g(input, "input");
        l.g(key, "key");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        Charset charset = C1150b.f5517b;
        byte[] bytes = key.getBytes(charset);
        l.f(bytes, "getBytes(...)");
        byte[] bArrCopyOf = Arrays.copyOf(bytes, 16);
        l.f(bArrCopyOf, "copyOf(...)");
        cipher.init(1, new SecretKeySpec(bArrCopyOf, "AES"));
        byte[] bytes2 = input.getBytes(charset);
        l.f(bytes2, "getBytes(...)");
        byte[] bArrDoFinal = cipher.doFinal(bytes2);
        byte[] iv = cipher.getIV();
        l.f(iv, "getIV(...)");
        l.d(bArrDoFinal);
        int length = iv.length;
        int length2 = bArrDoFinal.length;
        byte[] bArrCopyOf2 = Arrays.copyOf(iv, length + length2);
        System.arraycopy(bArrDoFinal, 0, bArrCopyOf2, length, length2);
        l.d(bArrCopyOf2);
        String strEncodeToString = Base64.encodeToString(bArrCopyOf2, 2);
        l.f(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}

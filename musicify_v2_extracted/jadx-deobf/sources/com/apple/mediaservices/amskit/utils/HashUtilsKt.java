package com.apple.mediaservices.amskit.utils;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p138G8.C1592m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\u001a \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0000\u001a\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m26487d2 = {"AES_KEY_SIZE", "", "AES_IV_SIZE", "ase256cbc", "", "encryptedData", "key", "iv", "hmacSha256", "data", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class HashUtilsKt {
    private static final int AES_IV_SIZE = 16;
    private static final int AES_KEY_SIZE = 32;

    public static final byte[] ase256cbc(byte[] encryptedData, byte[] key, byte[] iv) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        C19981l.m26525g(encryptedData, "encryptedData");
        C19981l.m26525g(key, "key");
        C19981l.m26525g(iv, "iv");
        if (key.length != 32) {
            throw new IllegalArgumentException(C1592m.m2677b(key.length, " (expected 32 bytes)", new StringBuilder("Invalid key length: ")));
        }
        if (iv.length != 16) {
            throw new IllegalArgumentException(C1592m.m2677b(iv.length, " (expected 16 bytes)", new StringBuilder("Invalid IV length: ")));
        }
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, new SecretKeySpec(key, "AES"), new IvParameterSpec(iv));
        byte[] bArrDoFinal = cipher.doFinal(encryptedData);
        C19981l.m26524f(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    public static final byte[] hmacSha256(byte[] key, byte[] data) throws NoSuchAlgorithmException, InvalidKeyException {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(data, "data");
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(key, "HmacSHA256"));
        byte[] bArrDoFinal = mac.doFinal(data);
        C19981l.m26524f(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }
}

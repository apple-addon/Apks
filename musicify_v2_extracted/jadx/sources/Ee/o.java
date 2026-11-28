package Ee;

import android.util.Base64;
import java.security.SecureRandom;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SecureRandom f3383a = new SecureRandom();

    public static String a() {
        byte[] bArr = new byte[16];
        f3383a.nextBytes(bArr);
        return Base64.encodeToString(bArr, 11);
    }
}

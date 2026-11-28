package p102Ee;

import android.util.Base64;
import java.security.SecureRandom;

/* JADX INFO: renamed from: Ee.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1083o {

    /* JADX INFO: renamed from: a */
    public static final SecureRandom f3391a = new SecureRandom();

    /* JADX INFO: renamed from: a */
    public static String m1797a() {
        byte[] bArr = new byte[16];
        f3391a.nextBytes(bArr);
        return Base64.encodeToString(bArr, 11);
    }
}

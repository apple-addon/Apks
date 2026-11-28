package p717jg;

import java.security.SecureRandom;

/* JADX INFO: renamed from: jg.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19559r {

    /* JADX INFO: renamed from: a */
    public static final a f62832a = new a();

    /* JADX INFO: renamed from: jg.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends ThreadLocal<SecureRandom> {
        @Override // java.lang.ThreadLocal
        public final SecureRandom initialValue() {
            SecureRandom secureRandom = new SecureRandom();
            secureRandom.nextLong();
            return secureRandom;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m25939a(int i10) {
        byte[] bArr = new byte[i10];
        f62832a.get().nextBytes(bArr);
        return bArr;
    }
}

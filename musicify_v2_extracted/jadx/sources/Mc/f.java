package Mc;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p103ed.i;
import p103ed.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<Ic.f, String> f12434a = new i<>(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fd.a.c f12435b = p124fd.a.a(10, new a());

    /* JADX INFO: compiled from: MusicApp */
    public class a implements fd.a.b<b> {
        @Override // fd.a.b
        public final b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements fd.a.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MessageDigest f12436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final fd.d.a f12437b = new fd.d.a();

        public b(MessageDigest messageDigest) {
            this.f12436a = messageDigest;
        }

        @Override // fd.a.d
        public final fd.d.a e() {
            return this.f12437b;
        }
    }

    public final String a(Ic.f fVar) {
        String strA;
        synchronized (this.f12434a) {
            strA = this.f12434a.a(fVar);
        }
        if (strA == null) {
            b bVar = (b) this.f12435b.a();
            try {
                fVar.b(bVar.f12436a);
                byte[] bArrDigest = bVar.f12436a.digest();
                char[] cArr = l.f57243b;
                synchronized (cArr) {
                    for (int i10 = 0; i10 < bArrDigest.length; i10++) {
                        byte b10 = bArrDigest[i10];
                        int i11 = i10 * 2;
                        char[] cArr2 = l.f57242a;
                        cArr[i11] = cArr2[(b10 & 255) >>> 4];
                        cArr[i11 + 1] = cArr2[b10 & 15];
                    }
                    strA = new String(cArr);
                }
                this.f12435b.b(bVar);
            } catch (Throwable th2) {
                this.f12435b.b(bVar);
                throw th2;
            }
        }
        synchronized (this.f12434a) {
            this.f12434a.d(fVar, strA);
        }
        return strA;
    }
}

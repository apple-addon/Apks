package p265Mc;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p183Ic.InterfaceC2361f;
import p622ed.C18276i;
import p622ed.C18279l;
import p642fd.AbstractC18458d;
import p642fd.C18455a;

/* JADX INFO: renamed from: Mc.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3699f {

    /* JADX INFO: renamed from: a */
    public final C18276i<InterfaceC2361f, String> f12586a = new C18276i<>(1000);

    /* JADX INFO: renamed from: b */
    public final C18455a.c f12587b = C18455a.m24592a(10, new a());

    /* JADX INFO: renamed from: Mc.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements C18455a.b<b> {
        @Override // p642fd.C18455a.b
        /* JADX INFO: renamed from: a */
        public final b mo5152a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: Mc.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements C18455a.d {

        /* JADX INFO: renamed from: a */
        public final MessageDigest f12588a;

        /* JADX INFO: renamed from: b */
        public final AbstractC18458d.a f12589b = new AbstractC18458d.a();

        public b(MessageDigest messageDigest) {
            this.f12588a = messageDigest;
        }

        @Override // p642fd.C18455a.d
        /* JADX INFO: renamed from: e */
        public final AbstractC18458d.a mo5127e() {
            return this.f12589b;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m5723a(InterfaceC2361f interfaceC2361f) {
        String strM24283a;
        synchronized (this.f12586a) {
            strM24283a = this.f12586a.m24283a(interfaceC2361f);
        }
        if (strM24283a == null) {
            b bVar = (b) this.f12587b.m24594a();
            try {
                interfaceC2361f.mo3729b(bVar.f12588a);
                byte[] bArrDigest = bVar.f12588a.digest();
                char[] cArr = C18279l.f58760b;
                synchronized (cArr) {
                    for (int i10 = 0; i10 < bArrDigest.length; i10++) {
                        byte b10 = bArrDigest[i10];
                        int i11 = i10 * 2;
                        char[] cArr2 = C18279l.f58759a;
                        cArr[i11] = cArr2[(b10 & 255) >>> 4];
                        cArr[i11 + 1] = cArr2[b10 & 15];
                    }
                    strM24283a = new String(cArr);
                }
                this.f12587b.m24595b(bVar);
            } catch (Throwable th2) {
                this.f12587b.m24595b(bVar);
                throw th2;
            }
        }
        synchronized (this.f12586a) {
            this.f12586a.m24284d(interfaceC2361f, strM24283a);
        }
        return strM24283a;
    }
}

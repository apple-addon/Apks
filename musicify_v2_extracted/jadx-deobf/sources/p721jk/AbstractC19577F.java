package p721jk;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import p035Bd.C0354c;
import p149Gj.C1711b;
import p739kk.C19958b;
import p939wk.InterfaceC24744h;

/* JADX INFO: renamed from: jk.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19577F implements Closeable {
    /* JADX INFO: renamed from: a */
    public final InputStream m25980a() {
        return mo394h().mo30729K0();
    }

    /* JADX INFO: renamed from: b */
    public abstract long mo392b();

    /* JADX INFO: renamed from: c */
    public abstract C19602w mo393c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C19958b.m26462d(mo394h());
    }

    /* JADX INFO: renamed from: h */
    public abstract InterfaceC24744h mo394h();

    /* JADX INFO: renamed from: i */
    public final String m25981i() throws IOException {
        Charset charsetM26061a;
        InterfaceC24744h interfaceC24744hMo394h = mo394h();
        try {
            C19602w c19602wMo393c = mo393c();
            if (c19602wMo393c == null || (charsetM26061a = c19602wMo393c.m26061a(C1711b.f5563b)) == null) {
                charsetM26061a = C1711b.f5563b;
            }
            String strMo30747w0 = interfaceC24744hMo394h.mo30747w0(C19958b.m26477s(interfaceC24744hMo394h, charsetM26061a));
            interfaceC24744hMo394h.close();
            return strMo30747w0;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C0354c.m563g(interfaceC24744hMo394h, th2);
                throw th3;
            }
        }
    }
}

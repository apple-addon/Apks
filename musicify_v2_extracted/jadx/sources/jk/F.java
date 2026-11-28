package jk;

import Gj.C1150b;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import wk.InterfaceC6718h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class F implements Closeable {
    public final InputStream a() {
        return h().K0();
    }

    public abstract long b();

    public abstract w c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        kk.b.d(h());
    }

    public abstract InterfaceC6718h h();

    public final String i() throws IOException {
        Charset charsetA;
        InterfaceC6718h interfaceC6718hH = h();
        try {
            w wVarC = c();
            if (wVarC == null || (charsetA = wVarC.a(C1150b.f5517b)) == null) {
                charsetA = C1150b.f5517b;
            }
            String strW0 = interfaceC6718hH.w0(kk.b.s(interfaceC6718hH, charsetA));
            interfaceC6718hH.close();
            return strW0;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                Bd.c.g(interfaceC6718hH, th2);
                throw th3;
            }
        }
    }
}

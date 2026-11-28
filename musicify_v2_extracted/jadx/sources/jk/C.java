package jk;

import Gj.C1150b;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import wk.InterfaceC6717g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class C {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static B a(int i10, w wVar, byte[] bArr) {
            kotlin.jvm.internal.l.g(bArr, "<this>");
            kk.b.c(bArr.length, 0, i10);
            return new B(i10, wVar, bArr);
        }

        public static B b(String str, w wVar) {
            kotlin.jvm.internal.l.g(str, "<this>");
            Charset charset = C1150b.f5517b;
            if (wVar != null) {
                Pattern pattern = w.f61470e;
                Charset charsetA = wVar.a(null);
                if (charsetA == null) {
                    wVar = w.a.b(wVar + "; charset=utf-8");
                } else {
                    charset = charsetA;
                }
            }
            byte[] bytes = str.getBytes(charset);
            kotlin.jvm.internal.l.f(bytes, "this as java.lang.String).getBytes(charset)");
            return a(bytes.length, wVar, bytes);
        }
    }

    public long a() throws IOException {
        return -1L;
    }

    public abstract w b();

    public abstract void c(InterfaceC6717g interfaceC6717g) throws IOException;
}

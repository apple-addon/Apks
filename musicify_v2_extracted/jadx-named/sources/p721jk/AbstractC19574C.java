package p721jk;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1711b;
import p739kk.C19958b;
import p939wk.InterfaceC24743g;

/* JADX INFO: renamed from: jk.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19574C {

    /* JADX INFO: renamed from: jk.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C19573B m25971a(int i10, C19602w c19602w, byte[] bArr) {
            C19981l.m26525g(bArr, "<this>");
            C19958b.m26461c(bArr.length, 0, i10);
            return new C19573B(i10, c19602w, bArr);
        }

        /* JADX INFO: renamed from: b */
        public static C19573B m25972b(String str, C19602w c19602w) {
            C19981l.m26525g(str, "<this>");
            Charset charset = C1711b.f5563b;
            if (c19602w != null) {
                Pattern pattern = C19602w.f63065e;
                Charset charsetM26061a = c19602w.m26061a(null);
                if (charsetM26061a == null) {
                    c19602w = C19602w.a.m26063b(c19602w + "; charset=utf-8");
                } else {
                    charset = charsetM26061a;
                }
            }
            byte[] bytes = str.getBytes(charset);
            C19981l.m26524f(bytes, "this as java.lang.String).getBytes(charset)");
            return m25971a(bytes.length, c19602w, bytes);
        }
    }

    /* JADX INFO: renamed from: a */
    public long mo345a() throws IOException {
        return -1L;
    }

    /* JADX INFO: renamed from: b */
    public abstract C19602w mo346b();

    /* JADX INFO: renamed from: c */
    public abstract void mo347c(InterfaceC24743g interfaceC24743g) throws IOException;
}

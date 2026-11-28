package ok;

import java.util.List;
import java.util.regex.Pattern;
import jk.D;
import jk.m;
import jk.t;
import jk.u;
import kotlin.jvm.internal.l;
import wk.C6719i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    static {
        C6719i c6719i = C6719i.f82416d;
        C6719i.a.c("\"\\");
        C6719i.a.c("\t ,=");
    }

    public static final boolean a(D d10) {
        if (l.c(d10.f61293a.f61279b, "HEAD")) {
            return false;
        }
        int i10 = d10.f61296d;
        return (((i10 >= 100 && i10 < 200) || i10 == 204 || i10 == 304) && kk.b.k(d10) == -1 && !"chunked".equalsIgnoreCase(D.b("Transfer-Encoding", d10))) ? false : true;
    }

    public static final void b(m mVar, u url, t headers) {
        l.g(mVar, "<this>");
        l.g(url, "url");
        l.g(headers, "headers");
        if (mVar == m.f61431F) {
            return;
        }
        Pattern pattern = jk.l.f61412j;
        List<jk.l> listC = jk.l.b.c(url, headers);
        if (listC.isEmpty()) {
            return;
        }
        mVar.c(url, listC);
    }
}

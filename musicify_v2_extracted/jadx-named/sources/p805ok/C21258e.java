package p805ok;

import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C19981l;
import p721jk.C19575D;
import p721jk.C19591l;
import p721jk.C19599t;
import p721jk.C19600u;
import p721jk.InterfaceC19592m;
import p739kk.C19958b;
import p939wk.C24745i;

/* JADX INFO: renamed from: ok.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21258e {
    static {
        C24745i c24745i = C24745i.f84261d;
        C24745i.a.m30820c("\"\\");
        C24745i.a.m30820c("\t ,=");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m28034a(C19575D c19575d) {
        if (C19981l.m26521c(c19575d.f62882a.f62868b, "HEAD")) {
            return false;
        }
        int i10 = c19575d.f62885d;
        return (((i10 >= 100 && i10 < 200) || i10 == 204 || i10 == 304) && C19958b.m26469k(c19575d) == -1 && !"chunked".equalsIgnoreCase(C19575D.m25973b("Transfer-Encoding", c19575d))) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static final void m28035b(InterfaceC19592m interfaceC19592m, C19600u url, C19599t headers) {
        C19981l.m26525g(interfaceC19592m, "<this>");
        C19981l.m26525g(url, "url");
        C19981l.m26525g(headers, "headers");
        if (interfaceC19592m == InterfaceC19592m.f63026F) {
            return;
        }
        Pattern pattern = C19591l.f63006j;
        List<C19591l> listM26013c = C19591l.b.m26013c(url, headers);
        if (listM26013c.isEmpty()) {
            return;
        }
        interfaceC19592m.mo5746c(url, listM26013c);
    }
}

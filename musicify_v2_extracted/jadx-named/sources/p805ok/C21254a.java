package p805ok;

import bi.C10076o;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p721jk.AbstractC19574C;
import p721jk.AbstractC19577F;
import p721jk.C19572A;
import p721jk.C19575D;
import p721jk.C19591l;
import p721jk.C19599t;
import p721jk.C19600u;
import p721jk.C19602w;
import p721jk.InterfaceC19592m;
import p721jk.InterfaceC19601v;
import p739kk.C19958b;
import p939wk.C24752p;
import p939wk.C24758v;

/* JADX INFO: renamed from: ok.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21254a implements InterfaceC19601v {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19592m f69108a;

    public C21254a(InterfaceC19592m cookieJar) {
        C19981l.m26525g(cookieJar, "cookieJar");
        this.f69108a = cookieJar;
    }

    @Override // p721jk.InterfaceC19601v
    /* JADX INFO: renamed from: a */
    public final C19575D mo26056a(C21259f c21259f) throws IOException {
        boolean z10;
        AbstractC19577F abstractC19577F;
        C19572A c19572a = c21259f.f69116e;
        C19572A.a aVarM25962b = c19572a.m25962b();
        AbstractC19574C abstractC19574C = c19572a.f62870d;
        if (abstractC19574C != null) {
            C19602w c19602wMo346b = abstractC19574C.mo346b();
            if (c19602wMo346b != null) {
                aVarM25962b.m25966d("Content-Type", c19602wMo346b.f63067a);
            }
            long jMo345a = abstractC19574C.mo345a();
            if (jMo345a != -1) {
                aVarM25962b.m25966d("Content-Length", String.valueOf(jMo345a));
                aVarM25962b.f62875c.m26034g("Transfer-Encoding");
            } else {
                aVarM25962b.m25966d("Transfer-Encoding", "chunked");
                aVarM25962b.f62875c.m26034g("Content-Length");
            }
        }
        C19599t c19599t = c19572a.f62869c;
        String strM26022d = c19599t.m26022d("Host");
        int i10 = 0;
        C19600u c19600u = c19572a.f62867a;
        if (strM26022d == null) {
            aVarM25962b.m25966d("Host", C19958b.m26481w(c19600u, false));
        }
        if (c19599t.m26022d("Connection") == null) {
            aVarM25962b.m25966d("Connection", "Keep-Alive");
        }
        if (c19599t.m26022d("Accept-Encoding") == null && c19599t.m26022d("Range") == null) {
            aVarM25962b.m25966d("Accept-Encoding", AppleHeaderName.ContentTypeGzip);
            z10 = true;
        } else {
            z10 = false;
        }
        InterfaceC19592m interfaceC19592m = this.f69108a;
        List<C19591l> listMo5745b = interfaceC19592m.mo5745b(c19600u);
        if (!listMo5745b.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            for (Object obj : listMo5745b) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                C19591l c19591l = (C19591l) obj;
                if (i10 > 0) {
                    sb2.append("; ");
                }
                sb2.append(c19591l.f63010a);
                sb2.append('=');
                sb2.append(c19591l.f63011b);
                i10 = i11;
            }
            String string = sb2.toString();
            C19981l.m26524f(string, "StringBuilder().apply(builderAction).toString()");
            aVarM25962b.m25966d(AppleHeaderName.Cookie, string);
        }
        if (c19599t.m26022d(AppleHeaderName.UserAgent) == null) {
            aVarM25962b.m25966d(AppleHeaderName.UserAgent, "okhttp/4.12.0");
        }
        C19575D c19575dMo26058b = c21259f.mo26058b(aVarM25962b.m25964b());
        C19599t c19599t2 = c19575dMo26058b.f62887f;
        C21258e.m28035b(interfaceC19592m, c19600u, c19599t2);
        C19575D.a aVarM25976h = c19575dMo26058b.m25976h();
        aVarM25976h.f62895a = c19572a;
        if (z10 && AppleHeaderName.ContentTypeGzip.equalsIgnoreCase(C19575D.m25973b("Content-Encoding", c19575dMo26058b)) && C21258e.m28034a(c19575dMo26058b) && (abstractC19577F = c19575dMo26058b.f62888g) != null) {
            C24752p c24752p = new C24752p(abstractC19577F.mo394h());
            C19599t.a aVarM26024f = c19599t2.m26024f();
            aVarM26024f.m26034g("Content-Encoding");
            aVarM26024f.m26034g("Content-Length");
            aVarM25976h.m25979c(aVarM26024f.m26032e());
            aVarM25976h.f62901g = new C21260g(C19575D.m25973b("Content-Type", c19575dMo26058b), -1L, C24758v.m30835b(c24752p));
        }
        return aVarM25976h.m25978a();
    }
}

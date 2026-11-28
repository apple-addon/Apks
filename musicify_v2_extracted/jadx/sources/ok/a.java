package ok;

import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.io.IOException;
import java.util.List;
import jk.A;
import jk.C;
import jk.D;
import jk.F;
import jk.m;
import jk.t;
import jk.u;
import jk.v;
import jk.w;
import kotlin.jvm.internal.l;
import p042bi.o;
import wk.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f67430a;

    public a(m cookieJar) {
        l.g(cookieJar, "cookieJar");
        this.f67430a = cookieJar;
    }

    @Override // jk.v
    public final D a(f fVar) throws IOException {
        boolean z10;
        F f10;
        A a10 = fVar.f67438e;
        A.a aVarB = a10.b();
        C c10 = a10.f61281d;
        if (c10 != null) {
            w wVarB = c10.b();
            if (wVarB != null) {
                aVarB.d("Content-Type", wVarB.f61472a);
            }
            long jA = c10.a();
            if (jA != -1) {
                aVarB.d("Content-Length", String.valueOf(jA));
                aVarB.f61286c.g("Transfer-Encoding");
            } else {
                aVarB.d("Transfer-Encoding", "chunked");
                aVarB.f61286c.g("Content-Length");
            }
        }
        t tVar = a10.f61280c;
        String strD = tVar.d("Host");
        int i10 = 0;
        u uVar = a10.f61278a;
        if (strD == null) {
            aVarB.d("Host", kk.b.w(uVar, false));
        }
        if (tVar.d("Connection") == null) {
            aVarB.d("Connection", "Keep-Alive");
        }
        if (tVar.d("Accept-Encoding") == null && tVar.d("Range") == null) {
            aVarB.d("Accept-Encoding", AppleHeaderName.ContentTypeGzip);
            z10 = true;
        } else {
            z10 = false;
        }
        m mVar = this.f67430a;
        List<jk.l> listB = mVar.b(uVar);
        if (!listB.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            for (Object obj : listB) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    o.z();
                    throw null;
                }
                jk.l lVar = (jk.l) obj;
                if (i10 > 0) {
                    sb2.append("; ");
                }
                sb2.append(lVar.f61415a);
                sb2.append('=');
                sb2.append(lVar.f61416b);
                i10 = i11;
            }
            String string = sb2.toString();
            l.f(string, "StringBuilder().apply(builderAction).toString()");
            aVarB.d(AppleHeaderName.Cookie, string);
        }
        if (tVar.d(AppleHeaderName.UserAgent) == null) {
            aVarB.d(AppleHeaderName.UserAgent, "okhttp/4.12.0");
        }
        D dB = fVar.b(aVarB.b());
        t tVar2 = dB.f61298f;
        e.b(mVar, uVar, tVar2);
        D.a aVarH = dB.h();
        aVarH.f61305a = a10;
        if (z10 && AppleHeaderName.ContentTypeGzip.equalsIgnoreCase(D.b("Content-Encoding", dB)) && e.a(dB) && (f10 = dB.f61299g) != null) {
            p pVar = new p(f10.h());
            t.a aVarF = tVar2.f();
            aVarF.g("Content-Encoding");
            aVarF.g("Content-Length");
            aVarH.c(aVarF.e());
            aVarH.f61311g = new g(D.b("Content-Type", dB), -1L, wk.v.b(pVar));
        }
        return aVarH.a();
    }
}

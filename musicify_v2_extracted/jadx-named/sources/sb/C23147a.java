package sb;

import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.util.List;
import p149Gj.C1708A;
import p721jk.C19572A;
import p721jk.C19575D;
import p721jk.InterfaceC19601v;
import p805ok.C21259f;

/* JADX INFO: renamed from: sb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23147a implements InterfaceC19601v {
    @Override // p721jk.InterfaceC19601v
    /* JADX INFO: renamed from: a */
    public final C19575D mo26056a(C21259f c21259f) {
        String strM26022d;
        List<String> extraCookies;
        C19572A c19572a = c21259f.f69116e;
        Object objCast = Object.class.cast(c19572a.f62871e.get(Object.class));
        Request request = objCast instanceof Request ? (Request) objCast : null;
        if (request == null || !request.getIncludeDefaultCookies() || (strM26022d = c19572a.f62869c.m26022d(AppleHeaderName.Cookie)) == null) {
            strM26022d = "";
        }
        if (request != null && (extraCookies = request.getExtraCookies()) != null) {
            for (String str : extraCookies) {
                strM26022d = ((Object) strM26022d) + (C1708A.m2880k0(strM26022d).toString().length() == 0 ? "" : "; ") + str;
            }
        }
        C19572A.a aVarM25962b = c19572a.m25962b();
        aVarM25962b.m25966d(AppleHeaderName.Cookie, strM26022d);
        return c21259f.mo26058b(aVarM25962b.m25964b());
    }
}

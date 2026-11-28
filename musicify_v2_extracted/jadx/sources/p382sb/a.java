package p382sb;

import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.util.List;
import jk.A;
import jk.D;
import jk.v;
import ok.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements v {
    @Override // jk.v
    public final D a(f fVar) {
        String strD;
        List<String> extraCookies;
        A a10 = fVar.f67438e;
        Object objCast = Object.class.cast(a10.f61282e.get(Object.class));
        Request request = objCast instanceof Request ? (Request) objCast : null;
        if (request == null || !request.getIncludeDefaultCookies() || (strD = a10.f61280c.d(AppleHeaderName.Cookie)) == null) {
            strD = "";
        }
        if (request != null && (extraCookies = request.getExtraCookies()) != null) {
            for (String str : extraCookies) {
                strD = ((Object) strD) + (Gj.A.k0(strD).toString().length() == 0 ? "" : "; ") + str;
            }
        }
        A.a aVarB = a10.b();
        aVarB.d(AppleHeaderName.Cookie, strD);
        return fVar.b(aVarB.b());
    }
}

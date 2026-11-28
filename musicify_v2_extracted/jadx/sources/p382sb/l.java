package p382sb;

import com.apple.android.music.storeapi.modelprivate.Request;
import java.util.concurrent.TimeUnit;
import jk.A;
import jk.D;
import jk.v;
import ok.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements v {
    @Override // jk.v
    public final D a(f fVar) {
        f fVarD;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        A a10 = fVar.f67438e;
        Object objCast = Object.class.cast(a10.f61282e.get(Object.class));
        Request request = objCast instanceof Request ? (Request) objCast : null;
        Integer numValueOf = request != null ? Integer.valueOf(request.getReadTimeout()) : null;
        Integer numValueOf2 = request != null ? Integer.valueOf(request.getWriteTimeout()) : null;
        Integer numValueOf3 = request != null ? Integer.valueOf(request.getConnectTimeout()) : null;
        if (numValueOf == null || (iIntValue3 = numValueOf.intValue()) <= 0) {
            fVarD = fVar;
        } else {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            fVarD = fVar.a(iIntValue3);
        }
        if (numValueOf2 != null && (iIntValue2 = numValueOf2.intValue()) > 0) {
            TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
            fVarD = fVar.c(iIntValue2);
        }
        if (numValueOf3 != null && (iIntValue = numValueOf3.intValue()) > 0) {
            TimeUnit timeUnit3 = TimeUnit.MILLISECONDS;
            fVarD = fVar.d(iIntValue);
        }
        return fVarD.b(a10);
    }
}

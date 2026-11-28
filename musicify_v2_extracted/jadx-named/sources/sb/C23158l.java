package sb;

import com.apple.android.music.storeapi.modelprivate.Request;
import java.util.concurrent.TimeUnit;
import p721jk.C19572A;
import p721jk.C19575D;
import p721jk.InterfaceC19601v;
import p805ok.C21259f;

/* JADX INFO: renamed from: sb.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23158l implements InterfaceC19601v {
    @Override // p721jk.InterfaceC19601v
    /* JADX INFO: renamed from: a */
    public final C19575D mo26056a(C21259f c21259f) {
        C21259f c21259fMo26060d;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        C19572A c19572a = c21259f.f69116e;
        Object objCast = Object.class.cast(c19572a.f62871e.get(Object.class));
        Request request = objCast instanceof Request ? (Request) objCast : null;
        Integer numValueOf = request != null ? Integer.valueOf(request.getReadTimeout()) : null;
        Integer numValueOf2 = request != null ? Integer.valueOf(request.getWriteTimeout()) : null;
        Integer numValueOf3 = request != null ? Integer.valueOf(request.getConnectTimeout()) : null;
        if (numValueOf == null || (iIntValue3 = numValueOf.intValue()) <= 0) {
            c21259fMo26060d = c21259f;
        } else {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            c21259fMo26060d = c21259f.mo26057a(iIntValue3);
        }
        if (numValueOf2 != null && (iIntValue2 = numValueOf2.intValue()) > 0) {
            TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
            c21259fMo26060d = c21259f.mo26059c(iIntValue2);
        }
        if (numValueOf3 != null && (iIntValue = numValueOf3.intValue()) > 0) {
            TimeUnit timeUnit3 = TimeUnit.MILLISECONDS;
            c21259fMo26060d = c21259f.mo26060d(iIntValue);
        }
        return c21259fMo26060d.mo26058b(c19572a);
    }
}

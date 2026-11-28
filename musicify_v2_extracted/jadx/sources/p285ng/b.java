package p285ng;

import P0.o;
import Qe.a;
import Re.D1;
import Uf.L;
import android.os.Bundle;
import com.apple.android.music.mediaapi.models.RadioStation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements a.InterfaceC0171a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f66058a;

    public b(c cVar) {
        this.f66058a = cVar;
    }

    @Override // Re.H1
    public final void a(long j10, Bundle bundle, String str, String str2) {
        c cVar = this.f66058a;
        if (cVar.f66059a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            L<String> l = a.f66054a;
            String strQ = o.q(str2, D1.f17222d, D1.f17220b);
            if (strQ != null) {
                str2 = strQ;
            }
            bundle2.putString(RadioStation.Relationship.EVENTS, str2);
            cVar.f66060b.e(bundle2);
        }
    }
}

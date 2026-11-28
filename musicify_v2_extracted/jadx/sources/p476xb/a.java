package p476xb;

import I.W;
import com.apple.android.music.commerce.fragments.J;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import kotlin.jvm.internal.l;
import p400tb.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Request f83729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Response f83730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f83731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f83732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J f83733e;

    public a(Request request, Response response, int i10, g gVar, J j10) {
        l.g(request, "request");
        this.f83729a = request;
        this.f83730b = response;
        this.f83731c = i10;
        this.f83732d = gVar;
        this.f83733e = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.c(this.f83729a, aVar.f83729a) && this.f83730b.equals(aVar.f83730b) && this.f83731c == aVar.f83731c && l.c(this.f83732d, aVar.f83732d) && l.c(this.f83733e, aVar.f83733e);
    }

    public final int hashCode() {
        int iA = W.a(this.f83731c, (this.f83730b.hashCode() + (this.f83729a.hashCode() * 31)) * 31, 31);
        g gVar = this.f83732d;
        int iHashCode = (iA + (gVar == null ? 0 : gVar.hashCode())) * 31;
        J j10 = this.f83733e;
        return iHashCode + (j10 != null ? j10.hashCode() : 0);
    }

    public final String toString() {
        return "OperationContext(request=" + this.f83729a + ", response=" + this.f83730b + ", reTryCount=" + this.f83731c + ", failReAuthException=" + this.f83732d + ", actionListener=" + this.f83733e + ")";
    }
}

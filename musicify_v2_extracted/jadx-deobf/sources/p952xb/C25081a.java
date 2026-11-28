package p952xb;

import com.apple.android.music.commerce.fragments.C11327J;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import kotlin.jvm.internal.C19981l;
import p170I.C2084W;
import p883tb.C23314g;

/* JADX INFO: renamed from: xb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25081a {

    /* JADX INFO: renamed from: a */
    public final Request f85583a;

    /* JADX INFO: renamed from: b */
    public final Response f85584b;

    /* JADX INFO: renamed from: c */
    public final int f85585c;

    /* JADX INFO: renamed from: d */
    public final C23314g f85586d;

    /* JADX INFO: renamed from: e */
    public final C11327J f85587e;

    public C25081a(Request request, Response response, int i10, C23314g c23314g, C11327J c11327j) {
        C19981l.m26525g(request, "request");
        this.f85583a = request;
        this.f85584b = response;
        this.f85585c = i10;
        this.f85586d = c23314g;
        this.f85587e = c11327j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25081a)) {
            return false;
        }
        C25081a c25081a = (C25081a) obj;
        return C19981l.m26521c(this.f85583a, c25081a.f85583a) && this.f85584b.equals(c25081a.f85584b) && this.f85585c == c25081a.f85585c && C19981l.m26521c(this.f85586d, c25081a.f85586d) && C19981l.m26521c(this.f85587e, c25081a.f85587e);
    }

    public final int hashCode() {
        int iM3470a = C2084W.m3470a(this.f85585c, (this.f85584b.hashCode() + (this.f85583a.hashCode() * 31)) * 31, 31);
        C23314g c23314g = this.f85586d;
        int iHashCode = (iM3470a + (c23314g == null ? 0 : c23314g.hashCode())) * 31;
        C11327J c11327j = this.f85587e;
        return iHashCode + (c11327j != null ? c11327j.hashCode() : 0);
    }

    public final String toString() {
        return "OperationContext(request=" + this.f85583a + ", response=" + this.f85584b + ", reTryCount=" + this.f85585c + ", failReAuthException=" + this.f85586d + ", actionListener=" + this.f85587e + ")";
    }
}

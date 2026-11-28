package p883tb;

import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: tb.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23313f<B extends Response> {

    /* JADX INFO: renamed from: a */
    public final Request f77955a;

    /* JADX INFO: renamed from: b */
    public final B f77956b;

    public C23313f(Request request, B response) {
        C19981l.m26525g(request, "request");
        C19981l.m26525g(response, "response");
        this.f77955a = request;
        this.f77956b = response;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23313f)) {
            return false;
        }
        C23313f c23313f = (C23313f) obj;
        return C19981l.m26521c(this.f77955a, c23313f.f77955a) && C19981l.m26521c(this.f77956b, c23313f.f77956b);
    }

    public final int hashCode() {
        return this.f77956b.hashCode() + (this.f77955a.hashCode() * 31);
    }

    public final String toString() {
        return "Result(request=" + this.f77955a + ", response=" + this.f77956b + ")";
    }
}

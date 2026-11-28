package p400tb;

import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f<B extends Response> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Request f76210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f76211b;

    public f(Request request, B response) {
        l.g(request, "request");
        l.g(response, "response");
        this.f76210a = request;
        this.f76211b = response;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return l.c(this.f76210a, fVar.f76210a) && l.c(this.f76211b, fVar.f76211b);
    }

    public final int hashCode() {
        return this.f76211b.hashCode() + (this.f76210a.hashCode() * 31);
    }

    public final String toString() {
        return "Result(request=" + this.f76210a + ", response=" + this.f76211b + ")";
    }
}

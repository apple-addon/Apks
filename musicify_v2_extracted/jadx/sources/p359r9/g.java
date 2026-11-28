package p359r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Error f74884a;

    public g() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && l.c(this.f74884a, ((g) obj).f74884a);
    }

    public final int hashCode() {
        Error error = this.f74884a;
        if (error == null) {
            return 0;
        }
        return error.hashCode();
    }

    public final String toString() {
        return "LeaveCollaborationResponse(error=" + this.f74884a + ")";
    }

    public g(Error error) {
        this.f74884a = error;
    }
}

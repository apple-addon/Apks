package p359r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Error f74872a;

    public a() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && l.c(this.f74872a, ((a) obj).f74872a);
    }

    public final int hashCode() {
        Error error = this.f74872a;
        if (error == null) {
            return 0;
        }
        return error.hashCode();
    }

    public final String toString() {
        return "ApproveCollaborationResponse(error=" + this.f74872a + ")";
    }

    public a(Error error) {
        this.f74872a = error;
    }
}

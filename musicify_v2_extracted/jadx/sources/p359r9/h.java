package p359r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Error f74885a;

    public h() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && l.c(this.f74885a, ((h) obj).f74885a);
    }

    public final int hashCode() {
        Error error = this.f74885a;
        if (error == null) {
            return 0;
        }
        return error.hashCode();
    }

    public final String toString() {
        return "RemoveCollaborationResponse(error=" + this.f74885a + ")";
    }

    public h(Error error) {
        this.f74885a = error;
    }
}

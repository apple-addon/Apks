package p359r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Error f74880a;

    public e() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && l.c(this.f74880a, ((e) obj).f74880a);
    }

    public final int hashCode() {
        Error error = this.f74880a;
        if (error == null) {
            return 0;
        }
        return error.hashCode();
    }

    public final String toString() {
        return "InviteTypeCollaborationResponse(error=" + this.f74880a + ")";
    }

    public e(Error error) {
        this.f74880a = error;
    }
}

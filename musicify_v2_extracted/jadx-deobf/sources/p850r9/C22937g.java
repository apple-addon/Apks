package p850r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: r9.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22937g {

    /* JADX INFO: renamed from: a */
    public final Error f76606a;

    public C22937g() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C22937g) && C19981l.m26521c(this.f76606a, ((C22937g) obj).f76606a);
    }

    public final int hashCode() {
        Error error = this.f76606a;
        if (error == null) {
            return 0;
        }
        return error.hashCode();
    }

    public final String toString() {
        return "LeaveCollaborationResponse(error=" + this.f76606a + ")";
    }

    public C22937g(Error error) {
        this.f76606a = error;
    }
}

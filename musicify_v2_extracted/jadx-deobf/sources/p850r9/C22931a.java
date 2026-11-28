package p850r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: r9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22931a {

    /* JADX INFO: renamed from: a */
    public final Error f76594a;

    public C22931a() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C22931a) && C19981l.m26521c(this.f76594a, ((C22931a) obj).f76594a);
    }

    public final int hashCode() {
        Error error = this.f76594a;
        if (error == null) {
            return 0;
        }
        return error.hashCode();
    }

    public final String toString() {
        return "ApproveCollaborationResponse(error=" + this.f76594a + ")";
    }

    public C22931a(Error error) {
        this.f76594a = error;
    }
}

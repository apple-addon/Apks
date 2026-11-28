package p850r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: r9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22934d {

    /* JADX INFO: renamed from: a */
    public final Error f76600a;

    /* JADX INFO: renamed from: b */
    public final Long f76601b;

    public C22934d() {
        this(null, null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22934d)) {
            return false;
        }
        C22934d c22934d = (C22934d) obj;
        return C19981l.m26521c(this.f76600a, c22934d.f76600a) && C19981l.m26521c(this.f76601b, c22934d.f76601b);
    }

    public final int hashCode() {
        Error error = this.f76600a;
        int iHashCode = (error == null ? 0 : error.hashCode()) * 31;
        Long l = this.f76601b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "EndCollaborationResponse(error=" + this.f76600a + ", persistentId=" + this.f76601b + ")";
    }

    public C22934d(Error error, Long l, int i10) {
        error = (i10 & 1) != 0 ? null : error;
        l = (i10 & 2) != 0 ? null : l;
        this.f76600a = error;
        this.f76601b = l;
    }
}

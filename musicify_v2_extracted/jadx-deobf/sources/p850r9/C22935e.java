package p850r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: r9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22935e {

    /* JADX INFO: renamed from: a */
    public final Error f76602a;

    public C22935e() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C22935e) && C19981l.m26521c(this.f76602a, ((C22935e) obj).f76602a);
    }

    public final int hashCode() {
        Error error = this.f76602a;
        if (error == null) {
            return 0;
        }
        return error.hashCode();
    }

    public final String toString() {
        return "InviteTypeCollaborationResponse(error=" + this.f76602a + ")";
    }

    public C22935e(Error error) {
        this.f76602a = error;
    }
}

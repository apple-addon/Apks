package p850r9;

import com.apple.android.music.mediaapi.models.Error;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: r9.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22938h {

    /* JADX INFO: renamed from: a */
    public final Error f76607a;

    public C22938h() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C22938h) && C19981l.m26521c(this.f76607a, ((C22938h) obj).f76607a);
    }

    public final int hashCode() {
        Error error = this.f76607a;
        if (error == null) {
            return 0;
        }
        return error.hashCode();
    }

    public final String toString() {
        return "RemoveCollaborationResponse(error=" + this.f76607a + ")";
    }

    public C22938h(Error error) {
        this.f76607a = error;
    }
}

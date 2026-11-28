package p453w7;

import G5.f;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaEntity f80530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f80531b;

    public p0() {
        this(null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return l.c(this.f80530a, p0Var.f80530a) && l.c(this.f80531b, p0Var.f80531b);
    }

    public final int hashCode() {
        MediaEntity mediaEntity = this.f80530a;
        int iHashCode = (mediaEntity == null ? 0 : mediaEntity.hashCode()) * 31;
        f fVar = this.f80531b;
        return iHashCode + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        return "SuggestionsUIData(mediaEntity=" + this.f80530a + ", onClick=" + this.f80531b + ")";
    }

    public p0(MediaEntity mediaEntity, f fVar) {
        this.f80530a = mediaEntity;
        this.f80531b = fVar;
    }
}

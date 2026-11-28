package p927w7;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;
import p135G5.C1550f;

/* JADX INFO: renamed from: w7.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24377p0 {

    /* JADX INFO: renamed from: a */
    public final MediaEntity f82365a;

    /* JADX INFO: renamed from: b */
    public final C1550f f82366b;

    public C24377p0() {
        this(null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24377p0)) {
            return false;
        }
        C24377p0 c24377p0 = (C24377p0) obj;
        return C19981l.m26521c(this.f82365a, c24377p0.f82365a) && C19981l.m26521c(this.f82366b, c24377p0.f82366b);
    }

    public final int hashCode() {
        MediaEntity mediaEntity = this.f82365a;
        int iHashCode = (mediaEntity == null ? 0 : mediaEntity.hashCode()) * 31;
        C1550f c1550f = this.f82366b;
        return iHashCode + (c1550f != null ? c1550f.hashCode() : 0);
    }

    public final String toString() {
        return "SuggestionsUIData(mediaEntity=" + this.f82365a + ", onClick=" + this.f82366b + ")";
    }

    public C24377p0(MediaEntity mediaEntity, C1550f c1550f) {
        this.f82365a = mediaEntity;
        this.f82366b = c1550f;
    }
}

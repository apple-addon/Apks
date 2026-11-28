package p337q7;

import Qj.j0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<MediaEntity, Unit> f69507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f69508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MediaEntity f69509c;

    public j(l startAudioPreview, j0 previewStateFlow, MediaEntity mediaEntity) {
        kotlin.jvm.internal.l.g(startAudioPreview, "startAudioPreview");
        kotlin.jvm.internal.l.g(previewStateFlow, "previewStateFlow");
        this.f69507a = startAudioPreview;
        this.f69508b = previewStateFlow;
        this.f69509c = mediaEntity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.l.c(this.f69507a, jVar.f69507a) && kotlin.jvm.internal.l.c(this.f69508b, jVar.f69508b) && kotlin.jvm.internal.l.c(this.f69509c, jVar.f69509c);
    }

    public final int hashCode() {
        int iHashCode = (this.f69508b.hashCode() + (this.f69507a.hashCode() * 31)) * 31;
        MediaEntity mediaEntity = this.f69509c;
        return iHashCode + (mediaEntity == null ? 0 : mediaEntity.hashCode());
    }

    public final String toString() {
        return "PlaylistAudioPreviewState(startAudioPreview=" + this.f69507a + ", previewStateFlow=" + this.f69508b + ", itemPreviewed=" + this.f69509c + ")";
    }
}

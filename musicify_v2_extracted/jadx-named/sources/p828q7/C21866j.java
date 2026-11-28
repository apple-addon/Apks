package p828q7;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p355Qj.InterfaceC4871j0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: q7.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21866j {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<MediaEntity, Unit> f71215a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4871j0 f71216b;

    /* JADX INFO: renamed from: c */
    public final MediaEntity f71217c;

    public C21866j(InterfaceC21233l startAudioPreview, InterfaceC4871j0 previewStateFlow, MediaEntity mediaEntity) {
        C19981l.m26525g(startAudioPreview, "startAudioPreview");
        C19981l.m26525g(previewStateFlow, "previewStateFlow");
        this.f71215a = startAudioPreview;
        this.f71216b = previewStateFlow;
        this.f71217c = mediaEntity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21866j)) {
            return false;
        }
        C21866j c21866j = (C21866j) obj;
        return C19981l.m26521c(this.f71215a, c21866j.f71215a) && C19981l.m26521c(this.f71216b, c21866j.f71216b) && C19981l.m26521c(this.f71217c, c21866j.f71217c);
    }

    public final int hashCode() {
        int iHashCode = (this.f71216b.hashCode() + (this.f71215a.hashCode() * 31)) * 31;
        MediaEntity mediaEntity = this.f71217c;
        return iHashCode + (mediaEntity == null ? 0 : mediaEntity.hashCode());
    }

    public final String toString() {
        return "PlaylistAudioPreviewState(startAudioPreview=" + this.f71215a + ", previewStateFlow=" + this.f71216b + ", itemPreviewed=" + this.f71217c + ")";
    }
}

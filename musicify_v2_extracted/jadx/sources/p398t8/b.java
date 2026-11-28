package p398t8;

import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.playback.BR;
import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f76161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f76162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f76163c;

    public b(BaseContentItem baseContentItem) {
        if (baseContentItem != null) {
            String id2 = baseContentItem.getId();
            this.f76162b = id2;
            this.f76163c = baseContentItem.getPersistentId();
            baseContentItem.getContentType();
            this.f76161a = id2 == null || id2.isEmpty();
        }
    }

    public final boolean equals(Object obj) {
        b bVar;
        String str;
        if (this == obj) {
            return true;
        }
        return obj != null && obj.getClass() == b.class && (((str = (bVar = (b) obj).f76162b) != null && str.equals(this.f76162b)) || bVar.f76163c == this.f76163c);
    }

    public final String getId() {
        return this.f76161a ? String.valueOf(this.f76163c) : this.f76162b;
    }

    public final int hashCode() {
        String str = this.f76162b;
        return ((BR.isDividerVisible + (str == null ? 0 : str.hashCode())) * 31) + ((int) this.f76163c);
    }

    public final String toString() {
        return "ID : " + getId() + " , pId " + this.f76163c;
    }

    public b(String str, long j10) {
        this.f76162b = str;
        this.f76163c = j10;
        this.f76161a = str == null || str.isEmpty();
    }
}

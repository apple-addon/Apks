package D8;

import com.apple.android.music.model.BaseContentItem;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BaseContentItem f2754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2755b;

    public b(BaseContentItem item, String str) {
        l.g(item, "item");
        this.f2754a = item;
        this.f2755b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.c(this.f2754a, bVar.f2754a) && l.c(this.f2755b, bVar.f2755b);
    }

    public final int hashCode() {
        int iHashCode = this.f2754a.hashCode() * 31;
        String str = this.f2755b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "LyricsDownloadRequest(item=" + this.f2754a + ", lyricsTtml=" + this.f2755b + ")";
    }
}

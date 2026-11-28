package p074D8;

import com.apple.android.music.model.BaseContentItem;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: D8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0817b {

    /* JADX INFO: renamed from: a */
    public final BaseContentItem f2756a;

    /* JADX INFO: renamed from: b */
    public final String f2757b;

    public C0817b(BaseContentItem item, String str) {
        C19981l.m26525g(item, "item");
        this.f2756a = item;
        this.f2757b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0817b)) {
            return false;
        }
        C0817b c0817b = (C0817b) obj;
        return C19981l.m26521c(this.f2756a, c0817b.f2756a) && C19981l.m26521c(this.f2757b, c0817b.f2757b);
    }

    public final int hashCode() {
        int iHashCode = this.f2756a.hashCode() * 31;
        String str = this.f2757b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "LyricsDownloadRequest(item=" + this.f2756a + ", lyricsTtml=" + this.f2757b + ")";
    }
}

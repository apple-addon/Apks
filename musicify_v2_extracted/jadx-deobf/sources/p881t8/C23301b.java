package p881t8;

import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.playback.C13449BR;
import java.io.Serializable;

/* JADX INFO: renamed from: t8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23301b implements Serializable {

    /* JADX INFO: renamed from: a */
    public final boolean f77906a;

    /* JADX INFO: renamed from: b */
    public final String f77907b;

    /* JADX INFO: renamed from: c */
    public final long f77908c;

    public C23301b(BaseContentItem baseContentItem) {
        if (baseContentItem != null) {
            String id2 = baseContentItem.getId();
            this.f77907b = id2;
            this.f77908c = baseContentItem.getPersistentId();
            baseContentItem.getContentType();
            this.f77906a = id2 == null || id2.isEmpty();
        }
    }

    public final boolean equals(Object obj) {
        C23301b c23301b;
        String str;
        if (this == obj) {
            return true;
        }
        return obj != null && obj.getClass() == C23301b.class && (((str = (c23301b = (C23301b) obj).f77907b) != null && str.equals(this.f77907b)) || c23301b.f77908c == this.f77908c);
    }

    public final String getId() {
        return this.f77906a ? String.valueOf(this.f77908c) : this.f77907b;
    }

    public final int hashCode() {
        String str = this.f77907b;
        return ((C13449BR.isDividerVisible + (str == null ? 0 : str.hashCode())) * 31) + ((int) this.f77908c);
    }

    public final String toString() {
        return "ID : " + getId() + " , pId " + this.f77908c;
    }

    public C23301b(String str, long j10) {
        this.f77907b = str;
        this.f77908c = j10;
        this.f77906a = str == null || str.isEmpty();
    }
}

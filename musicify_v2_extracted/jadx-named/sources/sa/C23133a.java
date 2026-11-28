package sa;

import com.apple.android.music.remoteclient.generated.Item;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: sa.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23133a {

    /* JADX INFO: renamed from: a */
    public final long f77232a;

    /* JADX INFO: renamed from: b */
    public final Item.MediaType f77233b;

    public C23133a(long j10, Item.MediaType mediaType) {
        C19981l.m26525g(mediaType, "mediaType");
        this.f77232a = j10;
        this.f77233b = mediaType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23133a)) {
            return false;
        }
        C23133a c23133a = (C23133a) obj;
        return this.f77232a == c23133a.f77232a && this.f77233b == c23133a.f77233b;
    }

    public final int hashCode() {
        return this.f77233b.hashCode() + (Long.hashCode(this.f77232a) * 31);
    }

    public final String toString() {
        return "InsertItemMetadata(adamId=" + this.f77232a + ", mediaType=" + this.f77233b + ")";
    }
}

package p381sa;

import com.apple.android.music.remoteclient.generated.Item;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f75500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Item.MediaType f75501b;

    public a(long j10, Item.MediaType mediaType) {
        l.g(mediaType, "mediaType");
        this.f75500a = j10;
        this.f75501b = mediaType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f75500a == aVar.f75500a && this.f75501b == aVar.f75501b;
    }

    public final int hashCode() {
        return this.f75501b.hashCode() + (Long.hashCode(this.f75500a) * 31);
    }

    public final String toString() {
        return "InsertItemMetadata(adamId=" + this.f75500a + ", mediaType=" + this.f75501b + ")";
    }
}

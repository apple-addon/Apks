package G9;

import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p298o8.h<K9.g> f5152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, MediaEntity> f5153b;

    /* JADX WARN: Multi-variable type inference failed */
    public e(p298o8.h<K9.g> hVar, Map<String, ? extends MediaEntity> newMediaEntities) {
        kotlin.jvm.internal.l.g(newMediaEntities, "newMediaEntities");
        this.f5152a = hVar;
        this.f5153b = newMediaEntities;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.l.c(this.f5152a, eVar.f5152a) && kotlin.jvm.internal.l.c(this.f5153b, eVar.f5153b);
    }

    public final int hashCode() {
        return this.f5153b.hashCode() + (this.f5152a.hashCode() * 31);
    }

    public final String toString() {
        return "AnthemRevisionData(latestServerRevision=" + this.f5152a + ", newMediaEntities=" + this.f5153b + ")";
    }
}

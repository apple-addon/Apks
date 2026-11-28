package p139G9;

import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p222K9.C3250g;
import p793o8.C21136h;

/* JADX INFO: renamed from: G9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1610e {

    /* JADX INFO: renamed from: a */
    public final C21136h<C3250g> f5190a;

    /* JADX INFO: renamed from: b */
    public final Map<String, MediaEntity> f5191b;

    /* JADX WARN: Multi-variable type inference failed */
    public C1610e(C21136h<C3250g> c21136h, Map<String, ? extends MediaEntity> newMediaEntities) {
        C19981l.m26525g(newMediaEntities, "newMediaEntities");
        this.f5190a = c21136h;
        this.f5191b = newMediaEntities;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1610e)) {
            return false;
        }
        C1610e c1610e = (C1610e) obj;
        return C19981l.m26521c(this.f5190a, c1610e.f5190a) && C19981l.m26521c(this.f5191b, c1610e.f5191b);
    }

    public final int hashCode() {
        return this.f5191b.hashCode() + (this.f5190a.hashCode() * 31);
    }

    public final String toString() {
        return "AnthemRevisionData(latestServerRevision=" + this.f5190a + ", newMediaEntities=" + this.f5191b + ")";
    }
}

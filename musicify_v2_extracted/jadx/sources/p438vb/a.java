package p438vb;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("urls")
    private final Map<String, String> f77588a = null;

    public final String a(String key) {
        l.g(key, "key");
        Map<String, String> map = this.f77588a;
        if (map != null) {
            return map.get(key);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && l.c(this.f77588a, ((a) obj).f77588a);
    }

    public final int hashCode() {
        Map<String, String> map = this.f77588a;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        return "ICloudBag(urls=" + this.f77588a + ")";
    }
}

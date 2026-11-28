package p914vb;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: vb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23717a {

    /* JADX INFO: renamed from: a */
    @SerializedName("urls")
    private final Map<String, String> f79347a = null;

    /* JADX INFO: renamed from: a */
    public final String m30071a(String key) {
        C19981l.m26525g(key, "key");
        Map<String, String> map = this.f79347a;
        if (map != null) {
            return map.get(key);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C23717a) && C19981l.m26521c(this.f79347a, ((C23717a) obj).f79347a);
    }

    public final int hashCode() {
        Map<String, String> map = this.f79347a;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        return "ICloudBag(urls=" + this.f79347a + ")";
    }
}

package p174I3;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: I3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2208b {

    /* JADX INFO: renamed from: b */
    public static final C2208b f7083b = new C2208b(new HashMap());

    /* JADX INFO: renamed from: a */
    public final Map<String, Object> f7084a;

    public C2208b() {
        throw null;
    }

    public C2208b(HashMap map) {
        this.f7084a = Collections.unmodifiableMap(map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2208b) {
            return this.f7084a.equals(((C2208b) obj).f7084a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7084a.hashCode();
    }
}

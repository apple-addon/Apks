package Gd;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5359a;

    public d(ArrayList arrayList) {
        this.f5359a = arrayList;
    }

    @Override // Gd.n
    public final List<u> a() {
        return this.f5359a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            return this.f5359a.equals(((n) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f5359a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f5359a + "}";
    }
}

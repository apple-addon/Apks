package p143Gd;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Gd.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1645d extends AbstractC1655n {

    /* JADX INFO: renamed from: a */
    public final ArrayList f5400a;

    public C1645d(ArrayList arrayList) {
        this.f5400a = arrayList;
    }

    @Override // p143Gd.AbstractC1655n
    /* JADX INFO: renamed from: a */
    public final List<AbstractC1662u> mo2765a() {
        return this.f5400a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1655n) {
            return this.f5400a.equals(((AbstractC1655n) obj).mo2765a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f5400a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f5400a + "}";
    }
}

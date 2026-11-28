package p245le;

import java.util.Arrays;
import p206je.C5157d;
import p283ne.C5537l;

/* JADX INFO: renamed from: le.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5420z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5396a f64471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5157d f64472b;

    public /* synthetic */ C5420z(C5396a c5396a, C5157d c5157d) {
        this.f64471a = c5396a;
        this.f64472b = c5157d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5420z) {
            C5420z c5420z = (C5420z) obj;
            if (C5537l.a(this.f64471a, c5420z.f64471a) && C5537l.a(this.f64472b, c5420z.f64472b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f64471a, this.f64472b});
    }

    public final String toString() {
        C5537l.a aVar = new C5537l.a(this);
        aVar.a(this.f64471a, "key");
        aVar.a(this.f64472b, "feature");
        return aVar.toString();
    }
}

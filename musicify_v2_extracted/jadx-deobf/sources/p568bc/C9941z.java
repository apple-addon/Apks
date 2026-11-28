package p568bc;

import p138G8.C1592m;

/* JADX INFO: renamed from: bc.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C9941z {

    /* JADX INFO: renamed from: a */
    public final int f36423a;

    /* JADX INFO: renamed from: b */
    public final int f36424b;

    public C9941z(int i10, int i11) {
        this.f36423a = i10;
        this.f36424b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9941z)) {
            return false;
        }
        C9941z c9941z = (C9941z) obj;
        return this.f36423a == c9941z.f36423a && this.f36424b == c9941z.f36424b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f36424b) + (Integer.hashCode(this.f36423a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShelfRowConfig(topSongsNumOfRows=");
        sb2.append(this.f36423a);
        sb2.append(", concertNumOfColumns=");
        return C1592m.m2677b(this.f36424b, ")", sb2);
    }
}

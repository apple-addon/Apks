package p036bc;

import G8.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35869b;

    public z(int i10, int i11) {
        this.f35868a = i10;
        this.f35869b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f35868a == zVar.f35868a && this.f35869b == zVar.f35869b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f35869b) + (Integer.hashCode(this.f35868a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShelfRowConfig(topSongsNumOfRows=");
        sb2.append(this.f35868a);
        sb2.append(", concertNumOfColumns=");
        return m.b(this.f35869b, ")", sb2);
    }
}

package p193j1;

import H.C1151a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f59980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f59981b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f59980a == aVar.f59980a && Float.compare(this.f59981b, aVar.f59981b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f59981b) + (Long.hashCode(this.f59980a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DataPointAtTime(time=");
        sb2.append(this.f59980a);
        sb2.append(", dataPoint=");
        return C1151a.e(sb2, this.f59981b, ')');
    }
}

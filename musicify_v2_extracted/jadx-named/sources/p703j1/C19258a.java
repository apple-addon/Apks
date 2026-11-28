package p703j1;

import p150H.C1787a;

/* JADX INFO: renamed from: j1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19258a {

    /* JADX INFO: renamed from: a */
    public long f61550a;

    /* JADX INFO: renamed from: b */
    public float f61551b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19258a)) {
            return false;
        }
        C19258a c19258a = (C19258a) obj;
        return this.f61550a == c19258a.f61550a && Float.compare(this.f61551b, c19258a.f61551b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f61551b) + (Long.hashCode(this.f61550a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DataPointAtTime(time=");
        sb2.append(this.f61550a);
        sb2.append(", dataPoint=");
        return C1787a.m3019e(sb2, this.f61551b, ')');
    }
}

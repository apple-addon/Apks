package p214k1;

import F9.g;
import F9.h;
import J3.C1366x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f61758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f61759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f61760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61761d;

    public b(float f10, float f11, int i10, long j10) {
        this.f61758a = f10;
        this.f61759b = f11;
        this.f61760c = j10;
        this.f61761d = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return bVar.f61758a == this.f61758a && bVar.f61759b == this.f61759b && bVar.f61760c == this.f61760c && bVar.f61761d == this.f61761d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f61761d) + h.b(g.b(this.f61759b, Float.hashCode(this.f61758a) * 31, 31), 31, this.f61760c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RotaryScrollEvent(verticalScrollPixels=");
        sb2.append(this.f61758a);
        sb2.append(",horizontalScrollPixels=");
        sb2.append(this.f61759b);
        sb2.append(",uptimeMillis=");
        sb2.append(this.f61760c);
        sb2.append(",deviceId=");
        return C1366x.d(sb2, this.f61761d, ')');
    }
}

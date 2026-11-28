package p724k1;

import p118F9.C1361g;
import p118F9.C1362h;
import p195J3.C2533x;

/* JADX INFO: renamed from: k1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19640b {

    /* JADX INFO: renamed from: a */
    public final float f63360a;

    /* JADX INFO: renamed from: b */
    public final float f63361b;

    /* JADX INFO: renamed from: c */
    public final long f63362c;

    /* JADX INFO: renamed from: d */
    public final int f63363d;

    public C19640b(float f10, float f11, int i10, long j10) {
        this.f63360a = f10;
        this.f63361b = f11;
        this.f63362c = j10;
        this.f63363d = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C19640b)) {
            return false;
        }
        C19640b c19640b = (C19640b) obj;
        return c19640b.f63360a == this.f63360a && c19640b.f63361b == this.f63361b && c19640b.f63362c == this.f63362c && c19640b.f63363d == this.f63363d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f63363d) + C1362h.m2292b(C1361g.m2290b(this.f63361b, Float.hashCode(this.f63360a) * 31, 31), 31, this.f63362c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RotaryScrollEvent(verticalScrollPixels=");
        sb2.append(this.f63360a);
        sb2.append(",horizontalScrollPixels=");
        sb2.append(this.f63361b);
        sb2.append(",uptimeMillis=");
        sb2.append(this.f63362c);
        sb2.append(",deviceId=");
        return C2533x.m4043d(sb2, this.f63363d, ')');
    }
}

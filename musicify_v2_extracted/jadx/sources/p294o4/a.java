package p294o4;

import Yf.c;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class a implements z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f66835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f66836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f66837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f66838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f66839e;

    public a(long j10, long j11, long j12, long j13, long j14) {
        this.f66835a = j10;
        this.f66836b = j11;
        this.f66837c = j12;
        this.f66838d = j13;
        this.f66839e = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f66835a == aVar.f66835a && this.f66836b == aVar.f66836b && this.f66837c == aVar.f66837c && this.f66838d == aVar.f66838d && this.f66839e == aVar.f66839e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return c.b(this.f66839e) + ((c.b(this.f66838d) + ((c.b(this.f66837c) + ((c.b(this.f66836b) + ((c.b(this.f66835a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f66835a + ", photoSize=" + this.f66836b + ", photoPresentationTimestampUs=" + this.f66837c + ", videoStartPosition=" + this.f66838d + ", videoSize=" + this.f66839e;
    }
}

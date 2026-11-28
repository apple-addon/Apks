package p789o4;

import p512Yf.C7993c;
import p987z3.C25747z;

/* JADX INFO: renamed from: o4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class C21047a implements C25747z.a {

    /* JADX INFO: renamed from: a */
    public final long f68509a;

    /* JADX INFO: renamed from: b */
    public final long f68510b;

    /* JADX INFO: renamed from: c */
    public final long f68511c;

    /* JADX INFO: renamed from: d */
    public final long f68512d;

    /* JADX INFO: renamed from: e */
    public final long f68513e;

    public C21047a(long j10, long j11, long j12, long j13, long j14) {
        this.f68509a = j10;
        this.f68510b = j11;
        this.f68511c = j12;
        this.f68512d = j13;
        this.f68513e = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C21047a c21047a = (C21047a) obj;
            if (this.f68509a == c21047a.f68509a && this.f68510b == c21047a.f68510b && this.f68511c == c21047a.f68511c && this.f68512d == c21047a.f68512d && this.f68513e == c21047a.f68513e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C7993c.m10457b(this.f68513e) + ((C7993c.m10457b(this.f68512d) + ((C7993c.m10457b(this.f68511c) + ((C7993c.m10457b(this.f68510b) + ((C7993c.m10457b(this.f68509a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f68509a + ", photoSize=" + this.f68510b + ", photoPresentationTimestampUs=" + this.f68511c + ", videoStartPosition=" + this.f68512d + ", videoSize=" + this.f68513e;
    }
}

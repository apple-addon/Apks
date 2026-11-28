package p024b0;

import E1.Y;
import I.W;
import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.l;
import p042bi.y;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.M;
import p252m1.Z;
import p252m1.y0;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K0 implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J1 f34280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y f34282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a<O1> f34283d;

    public K0(J1 j10, int i10, Y y10, a<O1> aVar) {
        this.f34280a = j10;
        this.f34281b = i10;
        this.f34282c = y10;
        this.f34283d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K0)) {
            return false;
        }
        K0 k10 = (K0) obj;
        return l.c(this.f34280a, k10.f34280a) && this.f34281b == k10.f34281b && l.c(this.f34282c, k10.f34282c) && l.c(this.f34283d, k10.f34283d);
    }

    public final int hashCode() {
        return this.f34283d.hashCode() + ((this.f34282c.hashCode() + W.a(this.f34281b, this.f34280a.hashCode() * 31, 31)) * 31);
    }

    @Override // p252m1.M
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        long j11;
        if (z10.x(O1.a.g(j10)) < O1.a.h(j10)) {
            j11 = j10;
        } else {
            j11 = j10;
            j10 = O1.a.a(j11, 0, Log.LOG_LEVEL_OFF, 0, 0, 13);
        }
        y0 y0VarZ = z10.z(j10);
        int iMin = Math.min(y0VarZ.f65019a, O1.a.h(j11));
        return interfaceC5440d0.G0(iMin, y0VarZ.f65020b, y.f36259a, new J0(this, interfaceC5440d0, y0VarZ, iMin, 0));
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f34280a + ", cursorOffset=" + this.f34281b + ", transformedText=" + this.f34282c + ", textLayoutResultProvider=" + this.f34283d + ')';
    }
}

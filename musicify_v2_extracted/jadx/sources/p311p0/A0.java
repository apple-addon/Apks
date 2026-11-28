package p311p0;

import G4.C1135c;
import V0.C2558y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f67489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f67490b;

    public A0(long j10, long j11) {
        this.f67489a = j10;
        this.f67490b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A0)) {
            return false;
        }
        A0 a10 = (A0) obj;
        return C2558y.c(this.f67489a, a10.f67489a) && C2558y.c(this.f67490b, a10.f67490b);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f67490b) + (Long.hashCode(this.f67489a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionColors(selectionHandleColor=");
        C1135c.f(this.f67489a, ", selectionBackgroundColor=", sb2);
        sb2.append((Object) C2558y.i(this.f67490b));
        sb2.append(')');
        return sb2.toString();
    }
}

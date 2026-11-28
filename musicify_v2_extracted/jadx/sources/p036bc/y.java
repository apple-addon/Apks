package p036bc;

import A6.m;
import F9.h;
import J3.B;
import V0.C2558y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35867c;

    public y(long j10, long j11, long j12) {
        this.f35865a = j10;
        this.f35866b = j11;
        this.f35867c = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return C2558y.c(this.f35865a, yVar.f35865a) && C2558y.c(this.f35866b, yVar.f35866b) && C2558y.c(this.f35867c, yVar.f35867c);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f35867c) + h.b(Long.hashCode(this.f35865a) * 31, 31, this.f35866b);
    }

    public final String toString() {
        String strI = C2558y.i(this.f35865a);
        String strI2 = C2558y.i(this.f35866b);
        return B.a(m.b("SelectableColor(normal=", strI, ", highlighted=", strI2, ", selected="), C2558y.i(this.f35867c), ")");
    }
}

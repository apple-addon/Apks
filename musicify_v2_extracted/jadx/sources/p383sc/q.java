package p383sc;

import A6.m;
import V0.C2558y;
import kotlin.jvm.internal.l;
import p036bc.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q f75641f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f75642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f75643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f75644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2558y f75645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2558y f75646e;

    static {
        long j10 = h.f35793t0;
        f75641f = new q(j10, h.f35797v0, j10, null, null);
    }

    public q(long j10, long j11, long j12, C2558y c2558y, C2558y c2558y2) {
        this.f75642a = j10;
        this.f75643b = j11;
        this.f75644c = j12;
        this.f75645d = c2558y;
        this.f75646e = c2558y2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return C2558y.c(this.f75642a, qVar.f75642a) && C2558y.c(this.f75643b, qVar.f75643b) && C2558y.c(this.f75644c, qVar.f75644c) && l.c(this.f75645d, qVar.f75645d) && l.c(this.f75646e, qVar.f75646e);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        int iB = F9.h.b(F9.h.b(Long.hashCode(this.f75642a) * 31, 31, this.f75643b), 31, this.f75644c);
        C2558y c2558y = this.f75645d;
        int iHashCode = (iB + (c2558y == null ? 0 : Long.hashCode(c2558y.f23313a))) * 31;
        C2558y c2558y2 = this.f75646e;
        return iHashCode + (c2558y2 != null ? Long.hashCode(c2558y2.f23313a) : 0);
    }

    public final String toString() {
        String strI = C2558y.i(this.f75642a);
        String strI2 = C2558y.i(this.f75643b);
        String strI3 = C2558y.i(this.f75644c);
        StringBuilder sbB = m.b("WidgetPreviewColors(primaryText=", strI, ", secondaryText=", strI2, ", accent=");
        sbB.append(strI3);
        sbB.append(", background=");
        sbB.append(this.f75645d);
        sbB.append(", shield=");
        sbB.append(this.f75646e);
        sbB.append(")");
        return sbB.toString();
    }
}

package p268mh;

import F9.g;
import F9.i;
import H.C1151a;
import O1.f;
import V0.C2558y;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x f65612f = new x(0.0f, 29, 0, p042bi.x.f36258a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f65613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<z> f65614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f65615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f65616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f65617e;

    public x() {
        throw null;
    }

    public x(long j10, List list, float f10, float f11, z fallbackTint) {
        l.g(fallbackTint, "fallbackTint");
        this.f65613a = j10;
        this.f65614b = list;
        this.f65615c = f10;
        this.f65616d = f11;
        this.f65617e = fallbackTint;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return C2558y.c(this.f65613a, xVar.f65613a) && l.c(this.f65614b, xVar.f65614b) && f.e(this.f65615c, xVar.f65615c) && Float.compare(this.f65616d, xVar.f65616d) == 0 && l.c(this.f65617e, xVar.f65617e);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return this.f65617e.hashCode() + g.b(this.f65616d, g.b(this.f65615c, i.d(Long.hashCode(this.f65613a) * 31, 31, this.f65614b), 31), 31);
    }

    public final String toString() {
        String strI = C2558y.i(this.f65613a);
        String strG = f.g(this.f65615c);
        StringBuilder sbH = C1151a.h("HazeStyle(backgroundColor=", strI, ", tints=");
        sbH.append(this.f65614b);
        sbH.append(", blurRadius=");
        sbH.append(strG);
        sbH.append(", noiseFactor=");
        sbH.append(this.f65616d);
        sbH.append(", fallbackTint=");
        sbH.append(this.f65617e);
        sbH.append(")");
        return sbH.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public x(long j10, z zVar, float f10, float f11, int i10) {
        f11 = (i10 & 8) != 0 ? -1.0f : f11;
        z fallbackTint = z.f65619d;
        l.g(fallbackTint, "fallbackTint");
        this(j10, o.u(zVar), f10, f11, fallbackTint);
    }

    public x(float f10, int i10, long j10, List list) {
        this((i10 & 1) != 0 ? C2558y.f23311i : j10, list, (i10 & 4) != 0 ? Float.NaN : f10, (i10 & 8) != 0 ? -1.0f : 0.0f, z.f65619d);
    }
}

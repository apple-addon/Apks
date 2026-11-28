package U0;

import Ei.N;
import F9.g;
import F9.h;
import G4.L;
import H.C1151a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f21749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f21750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f21751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f21752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f21753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f21754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f21755g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f21756h;

    static {
        N.b(0.0f, 0.0f, 0.0f, 0.0f, 0L);
    }

    public e(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13) {
        this.f21749a = f10;
        this.f21750b = f11;
        this.f21751c = f12;
        this.f21752d = f13;
        this.f21753e = j10;
        this.f21754f = j11;
        this.f21755g = j12;
        this.f21756h = j13;
    }

    public final float a() {
        return this.f21752d - this.f21750b;
    }

    public final float b() {
        return this.f21751c - this.f21749a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f21749a, eVar.f21749a) == 0 && Float.compare(this.f21750b, eVar.f21750b) == 0 && Float.compare(this.f21751c, eVar.f21751c) == 0 && Float.compare(this.f21752d, eVar.f21752d) == 0 && a.a(this.f21753e, eVar.f21753e) && a.a(this.f21754f, eVar.f21754f) && a.a(this.f21755g, eVar.f21755g) && a.a(this.f21756h, eVar.f21756h);
    }

    public final int hashCode() {
        return Long.hashCode(this.f21756h) + h.b(h.b(h.b(g.b(this.f21752d, g.b(this.f21751c, g.b(this.f21750b, Float.hashCode(this.f21749a) * 31, 31), 31), 31), 31, this.f21753e), 31, this.f21754f), 31, this.f21755g);
    }

    public final String toString() {
        String str = L.f(this.f21749a) + ", " + L.f(this.f21750b) + ", " + L.f(this.f21751c) + ", " + L.f(this.f21752d);
        long j10 = this.f21753e;
        long j11 = this.f21754f;
        boolean zA = a.a(j10, j11);
        long j12 = this.f21755g;
        long j13 = this.f21756h;
        if (!zA || !a.a(j11, j12) || !a.a(j12, j13)) {
            StringBuilder sbH = C1151a.h("RoundRect(rect=", str, ", topLeft=");
            sbH.append((Object) a.b(j10));
            sbH.append(", topRight=");
            sbH.append((Object) a.b(j11));
            sbH.append(", bottomRight=");
            sbH.append((Object) a.b(j12));
            sbH.append(", bottomLeft=");
            sbH.append((Object) a.b(j13));
            sbH.append(')');
            return sbH.toString();
        }
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i10) == Float.intBitsToFloat(i11)) {
            StringBuilder sbH2 = C1151a.h("RoundRect(rect=", str, ", radius=");
            sbH2.append(L.f(Float.intBitsToFloat(i10)));
            sbH2.append(')');
            return sbH2.toString();
        }
        StringBuilder sbH3 = C1151a.h("RoundRect(rect=", str, ", x=");
        sbH3.append(L.f(Float.intBitsToFloat(i10)));
        sbH3.append(", y=");
        sbH3.append(L.f(Float.intBitsToFloat(i11)));
        sbH3.append(')');
        return sbH3.toString();
    }
}

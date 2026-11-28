package Ni;

import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f13553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F f13554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<p087dj.c, F> f13555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13556d;

    public z() {
        throw null;
    }

    public z(F f10, F f11) {
        p042bi.y yVar = p042bi.y.f36259a;
        this.f13553a = f10;
        this.f13554b = f11;
        this.f13555c = yVar;
        p020ai.l.b(new y(this, 0));
        F f12 = F.IGNORE;
        this.f13556d = f10 == f12 && f11 == f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f13553a == zVar.f13553a && this.f13554b == zVar.f13554b && kotlin.jvm.internal.l.c(this.f13555c, zVar.f13555c);
    }

    public final int hashCode() {
        int iHashCode = this.f13553a.hashCode() * 31;
        F f10 = this.f13554b;
        return this.f13555c.hashCode() + ((iHashCode + (f10 == null ? 0 : f10.hashCode())) * 31);
    }

    public final String toString() {
        return "Jsr305Settings(globalLevel=" + this.f13553a + ", migrationLevel=" + this.f13554b + ", userDefinedLevelForSpecificAnnotation=" + this.f13555c + ')';
    }
}

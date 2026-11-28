package V0;

import G4.C1135c;
import H.C1151a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e0 f23245d = new e0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23248c;

    public e0(long j10, long j11, float f10) {
        this.f23246a = j10;
        this.f23247b = j11;
        this.f23248c = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return C2558y.c(this.f23246a, e0Var.f23246a) && U0.c.b(this.f23247b, e0Var.f23247b) && this.f23248c == e0Var.f23248c;
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Float.hashCode(this.f23248c) + F9.h.b(Long.hashCode(this.f23246a) * 31, 31, this.f23247b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Shadow(color=");
        C1135c.f(this.f23246a, ", offset=", sb2);
        sb2.append((Object) U0.c.h(this.f23247b));
        sb2.append(", blurRadius=");
        return C1151a.e(sb2, this.f23248c, ')');
    }

    public /* synthetic */ e0() {
        this(F3.m.e(4278190080L), 0L, 0.0f);
    }
}

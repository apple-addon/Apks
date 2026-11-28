package V0;

import G4.C1135c;
import android.graphics.BlendModeColorFilter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends C2559z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23295c;

    public r(long j10, int i10) {
        super(new BlendModeColorFilter(F3.m.L(j10), C2535a.a(i10)));
        this.f23294b = j10;
        this.f23295c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (C2558y.c(this.f23294b, rVar.f23294b)) {
            return this.f23295c == rVar.f23295c;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Integer.hashCode(this.f23295c) + (Long.hashCode(this.f23294b) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BlendModeColorFilter(color=");
        C1135c.f(this.f23294b, ", blendMode=", sb2);
        sb2.append((Object) C2551q.b(this.f23295c));
        sb2.append(')');
        return sb2.toString();
    }
}

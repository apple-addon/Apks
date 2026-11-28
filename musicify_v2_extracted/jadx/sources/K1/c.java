package K1;

import V0.AbstractC2555v;
import V0.C2558y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9859a;

    public c(long j10) {
        this.f9859a = j10;
        if (j10 != 16) {
            return;
        }
        F1.a.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // K1.k
    public final long a() {
        return this.f9859a;
    }

    @Override // K1.k
    public final AbstractC2555v d() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && C2558y.c(this.f9859a, ((c) obj).f9859a);
    }

    @Override // K1.k
    public final float getAlpha() {
        return C2558y.d(this.f9859a);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f9859a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) C2558y.i(this.f9859a)) + ')';
    }
}

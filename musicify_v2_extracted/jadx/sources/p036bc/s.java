package p036bc;

import J3.C1344j;
import V0.C2558y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35859b;

    public s(long j10, long j11) {
        this.f35858a = j10;
        this.f35859b = j11;
    }

    public final long a(boolean z10) {
        return z10 ? this.f35858a : this.f35859b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return C2558y.c(this.f35858a, sVar.f35858a) && C2558y.c(this.f35859b, sVar.f35859b);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f35859b) + (Long.hashCode(this.f35858a) * 31);
    }

    public final String toString() {
        return C1344j.e("InteractiveColor(color=", C2558y.i(this.f35858a), ", disabledColor=", C2558y.i(this.f35859b), ")");
    }
}

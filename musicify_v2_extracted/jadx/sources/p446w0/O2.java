package p446w0;

import F9.j;
import S1.U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f78445a = U.Inherit;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f78446b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f78447c = true;

    public O2() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O2)) {
            return false;
        }
        O2 o10 = (O2) obj;
        return this.f78445a == o10.f78445a && this.f78447c == o10.f78447c && this.f78446b == o10.f78446b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f78447c) + j.b(this.f78445a.hashCode() * 31, 29791, this.f78446b);
    }

    public O2(int i10) {
    }
}

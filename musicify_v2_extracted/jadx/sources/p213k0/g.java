package p213k0;

import J3.C1366x;
import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61755a;

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f61755a == ((g) obj).f61755a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f61755a);
    }

    public final String toString() {
        return C1366x.d(new StringBuilder("TextHighlightType(value="), this.f61755a, ')');
    }
}

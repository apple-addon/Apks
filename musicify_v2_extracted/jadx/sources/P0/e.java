package P0;

import J3.C1366x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class e implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15263a;

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f15263a == ((e) obj).f15263a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f15263a);
    }

    public final String toString() {
        return C1366x.d(new StringBuilder("AndroidContentDataType(androidAutofillType="), this.f15263a, ')');
    }
}

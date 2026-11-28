package D1;

import J3.C1366x;

/* JADX INFO: renamed from: D1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1041a implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2494a;

    public C1041a(int i10) {
        this.f2494a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1041a) && this.f2494a == ((C1041a) obj).f2494a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2494a);
    }

    public final String toString() {
        return C1366x.d(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.f2494a, ')');
    }
}

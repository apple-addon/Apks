package Z2;

import J3.C1366x;

/* JADX INFO: renamed from: Z2.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2758i implements X2.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27770a;

    public C2758i(int i10) {
        this.f27770a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2758i) && this.f27770a == ((C2758i) obj).f27770a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27770a);
    }

    public final String toString() {
        return C1366x.d(new StringBuilder("AppWidgetId(appWidgetId="), this.f27770a, ')');
    }
}

package p254m3;

import F3.m;
import J3.C1366x;
import android.content.Context;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65083a;

    public d(int i10) {
        this.f65083a = i10;
    }

    @Override // p254m3.a
    public final long a(Context context) {
        return m.c(context.getColor(this.f65083a));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f65083a == ((d) obj).f65083a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f65083a);
    }

    public final String toString() {
        return C1366x.d(new StringBuilder("ResourceColorProvider(resId="), this.f65083a, ')');
    }
}

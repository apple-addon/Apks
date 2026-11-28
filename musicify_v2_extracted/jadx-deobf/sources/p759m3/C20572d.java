package p759m3;

import android.content.Context;
import p112F3.C1255m;
import p195J3.C2533x;

/* JADX INFO: renamed from: m3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20572d implements InterfaceC20569a {

    /* JADX INFO: renamed from: a */
    public final int f66734a;

    public C20572d(int i10) {
        this.f66734a = i10;
    }

    @Override // p759m3.InterfaceC20569a
    /* JADX INFO: renamed from: a */
    public final long mo24551a(Context context) {
        return C1255m.m2189c(context.getColor(this.f66734a));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20572d) && this.f66734a == ((C20572d) obj).f66734a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f66734a);
    }

    public final String toString() {
        return C2533x.m4043d(new StringBuilder("ResourceColorProvider(resId="), this.f66734a, ')');
    }
}

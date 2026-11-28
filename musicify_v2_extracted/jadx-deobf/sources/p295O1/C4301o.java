package p295O1;

import p150H.C1787a;
import p316P1.InterfaceC4573a;

/* JADX INFO: renamed from: O1.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4301o implements InterfaceC4573a {

    /* JADX INFO: renamed from: a */
    public final float f14590a;

    public C4301o(float f10) {
        this.f14590a = f10;
    }

    @Override // p316P1.InterfaceC4573a
    /* JADX INFO: renamed from: a */
    public final float mo6496a(float f10) {
        return f10 / this.f14590a;
    }

    @Override // p316P1.InterfaceC4573a
    /* JADX INFO: renamed from: b */
    public final float mo6497b(float f10) {
        return f10 * this.f14590a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4301o) && Float.compare(this.f14590a, ((C4301o) obj).f14590a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f14590a);
    }

    public final String toString() {
        return C1787a.m3019e(new StringBuilder("LinearFontScaleConverter(fontScale="), this.f14590a, ')');
    }
}

package Z2;

import p135g3.C4987a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G0 f27640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4987a.C0691a f27642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4987a.b f27643d;

    public F(G0 g10, int i10, C4987a.C0691a c0691a, C4987a.b bVar) {
        this.f27640a = g10;
        this.f27641b = i10;
        this.f27642c = c0691a;
        this.f27643d = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        return this.f27640a == f10.f27640a && this.f27641b == f10.f27641b && kotlin.jvm.internal.l.c(this.f27642c, f10.f27642c) && kotlin.jvm.internal.l.c(this.f27643d, f10.f27643d);
    }

    public final int hashCode() {
        int iA = I.W.a(this.f27641b, this.f27640a.hashCode() * 31, 31);
        C4987a.C0691a c0691a = this.f27642c;
        int iHashCode = (iA + (c0691a == null ? 0 : Integer.hashCode(c0691a.f58554a))) * 31;
        C4987a.b bVar = this.f27643d;
        return iHashCode + (bVar != null ? Integer.hashCode(bVar.f58555a) : 0);
    }

    public final String toString() {
        return "ContainerSelector(type=" + this.f27640a + ", numChildren=" + this.f27641b + ", horizontalAlignment=" + this.f27642c + ", verticalAlignment=" + this.f27643d + ')';
    }

    public /* synthetic */ F(G0 g10, int i10, C4987a.C0691a c0691a, C4987a.b bVar, int i11) {
        this(g10, i10, (i11 & 4) != 0 ? null : c0691a, (i11 & 8) != 0 ? null : bVar);
    }
}

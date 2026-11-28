package Y5;

import V0.C2559z;
import kotlin.Metadata;
import p252m1.InterfaceC5453k;
import p291o1.C5571k;
import p291o1.C5583s;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LY5/j;", "Lo1/Y;", "LY5/k;", "coil-compose-base_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class j extends Y<k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f26758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O0.c f26759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC5453k f26760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f26761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2559z f26762e;

    public j(b bVar, O0.c cVar, InterfaceC5453k interfaceC5453k, float f10, C2559z c2559z) {
        this.f26758a = bVar;
        this.f26759b = cVar;
        this.f26760c = interfaceC5453k;
        this.f26761d = f10;
        this.f26762e = c2559z;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        k kVar = new k();
        kVar.f26763L = this.f26758a;
        kVar.f26764M = this.f26759b;
        kVar.f26765Q = this.f26760c;
        kVar.f26766T = this.f26761d;
        kVar.f26767U = this.f26762e;
        return kVar;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        k kVar = (k) cVar;
        long jH = kVar.f26763L.h();
        b bVar = this.f26758a;
        boolean zA = U0.f.a(jH, bVar.h());
        kVar.f26763L = bVar;
        kVar.f26764M = this.f26759b;
        kVar.f26765Q = this.f26760c;
        kVar.f26766T = this.f26761d;
        kVar.f26767U = this.f26762e;
        if (!zA) {
            C5571k.g(kVar).P();
        }
        C5583s.a(kVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.l.c(this.f26758a, jVar.f26758a) && kotlin.jvm.internal.l.c(this.f26759b, jVar.f26759b) && kotlin.jvm.internal.l.c(this.f26760c, jVar.f26760c) && Float.compare(this.f26761d, jVar.f26761d) == 0 && kotlin.jvm.internal.l.c(this.f26762e, jVar.f26762e);
    }

    public final int hashCode() {
        int iB = F9.g.b(this.f26761d, (this.f26760c.hashCode() + ((this.f26759b.hashCode() + (this.f26758a.hashCode() * 31)) * 31)) * 31, 31);
        C2559z c2559z = this.f26762e;
        return iB + (c2559z == null ? 0 : c2559z.hashCode());
    }

    public final String toString() {
        return "ContentPainterElement(painter=" + this.f26758a + ", alignment=" + this.f26759b + ", contentScale=" + this.f26760c + ", alpha=" + this.f26761d + ", colorFilter=" + this.f26762e + ')';
    }
}

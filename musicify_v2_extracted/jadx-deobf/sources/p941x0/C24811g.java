package p941x0;

import p118F9.C1361g;
import p195J3.C2533x;
import p294O0.C4276e;
import p295O1.C4297k;

/* JADX INFO: renamed from: x0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24811g implements InterfaceC24814h0 {

    /* JADX INFO: renamed from: a */
    public final C4276e.b f84459a;

    /* JADX INFO: renamed from: b */
    public final C4276e.b f84460b;

    /* JADX INFO: renamed from: c */
    public final int f84461c;

    public C24811g(C4276e.b bVar, C4276e.b bVar2, int i10) {
        this.f84459a = bVar;
        this.f84460b = bVar2;
        this.f84461c = i10;
    }

    @Override // p941x0.InterfaceC24814h0
    /* JADX INFO: renamed from: a */
    public final int mo30859a(C4297k c4297k, long j10, int i10) {
        int iMo6430a = this.f84460b.mo6430a(0, c4297k.m6487b());
        return c4297k.f14586b + iMo6430a + (-this.f84459a.mo6430a(0, i10)) + this.f84461c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24811g)) {
            return false;
        }
        C24811g c24811g = (C24811g) obj;
        return this.f84459a.equals(c24811g.f84459a) && this.f84460b.equals(c24811g.f84460b) && this.f84461c == c24811g.f84461c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f84461c) + C1361g.m2290b(this.f84460b.f14540a, Float.hashCode(this.f84459a.f14540a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Vertical(menuAlignment=");
        sb2.append(this.f84459a);
        sb2.append(", anchorAlignment=");
        sb2.append(this.f84460b);
        sb2.append(", offset=");
        return C2533x.m4043d(sb2, this.f84461c, ')');
    }
}

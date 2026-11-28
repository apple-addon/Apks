package fk;

import ai.C8535l;
import ai.C8543t;
import bi.C10050B;
import bi.C10083v;
import dk.AbstractC18181i;
import dk.AbstractC18182j;
import dk.C18179g;
import dk.C18180h;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p449Vb.C7109N;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: fk.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18583x extends C18540b0 {

    /* JADX INFO: renamed from: m */
    public final AbstractC18181i.b f59922m;

    /* JADX INFO: renamed from: n */
    public final C8543t f59923n;

    public C18583x(final String str, final int i10) {
        super(str, null, i10);
        this.f59922m = AbstractC18181i.b.f58487a;
        this.f59923n = C8535l.m11031b(new InterfaceC21222a() { // from class: fk.w
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                int i11 = i10;
                InterfaceC18177e[] interfaceC18177eArr = new InterfaceC18177e[i11];
                for (int i12 = 0; i12 < i11; i12++) {
                    interfaceC18177eArr[i12] = C18180h.m24206c(str + '.' + this.f59851e[i12], AbstractC18182j.d.f58491a, new InterfaceC18177e[0], new C7109N(4));
                }
                return interfaceC18177eArr;
            }
        });
    }

    @Override // fk.C18540b0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof InterfaceC18177e)) {
            return false;
        }
        InterfaceC18177e interfaceC18177e = (InterfaceC18177e) obj;
        if (interfaceC18177e.getKind() != AbstractC18181i.b.f58487a) {
            return false;
        }
        return this.f59847a.equals(interfaceC18177e.mo24201h()) && C19981l.m26521c(C18538a0.m24718a(this), C18538a0.m24718a(interfaceC18177e));
    }

    @Override // fk.C18540b0, dk.InterfaceC18177e
    /* JADX INFO: renamed from: g */
    public final InterfaceC18177e mo24200g(int i10) {
        return ((InterfaceC18177e[]) this.f59923n.getValue())[i10];
    }

    @Override // fk.C18540b0, dk.InterfaceC18177e
    public final AbstractC18181i getKind() {
        return this.f59922m;
    }

    @Override // fk.C18540b0
    public final int hashCode() {
        int iHashCode = this.f59847a.hashCode();
        C18179g c18179g = new C18179g(this);
        int iHashCode2 = 1;
        while (c18179g.hasNext()) {
            int i10 = iHashCode2 * 31;
            String str = (String) c18179g.next();
            iHashCode2 = i10 + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // fk.C18540b0
    public final String toString() {
        return C10083v.m14454j0(new C10050B(this, 1), ", ", this.f59847a.concat("("), ")", null, 56);
    }
}

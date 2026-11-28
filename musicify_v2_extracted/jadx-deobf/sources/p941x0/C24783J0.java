package p941x0;

import p195J3.C2533x;
import p294O0.C4276e;
import p295O1.C4297k;
import p902ui.C23539j;

/* JADX INFO: renamed from: x0.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24783J0 implements InterfaceC24814h0 {

    /* JADX INFO: renamed from: a */
    public final C4276e.b f84385a;

    /* JADX INFO: renamed from: b */
    public final int f84386b;

    public C24783J0(C4276e.b bVar, int i10) {
        this.f84385a = bVar;
        this.f84386b = i10;
    }

    @Override // p941x0.InterfaceC24814h0
    /* JADX INFO: renamed from: a */
    public final int mo30859a(C4297k c4297k, long j10, int i10) {
        int i11 = (int) (j10 & 4294967295L);
        int i12 = this.f84386b;
        if (i10 < i11 - (i12 * 2)) {
            return C23539j.m29860h(this.f84385a.mo6430a(i10, i11), i12, (i11 - i12) - i10);
        }
        return Math.round((1 + 0.0f) * ((i11 - i10) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24783J0)) {
            return false;
        }
        C24783J0 c24783j0 = (C24783J0) obj;
        return this.f84385a.equals(c24783j0.f84385a) && this.f84386b == c24783j0.f84386b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f84386b) + (Float.hashCode(this.f84385a.f14540a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Vertical(alignment=");
        sb2.append(this.f84385a);
        sb2.append(", margin=");
        return C2533x.m4043d(sb2, this.f84386b, ')');
    }
}

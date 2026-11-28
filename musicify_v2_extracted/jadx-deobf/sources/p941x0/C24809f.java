package p941x0;

import p118F9.C1361g;
import p195J3.C2533x;
import p294O0.C4276e;
import p295O1.C4297k;
import p295O1.EnumC4300n;

/* JADX INFO: renamed from: x0.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24809f implements InterfaceC24812g0 {

    /* JADX INFO: renamed from: a */
    public final C4276e.a f84455a;

    /* JADX INFO: renamed from: b */
    public final C4276e.a f84456b;

    /* JADX INFO: renamed from: c */
    public final int f84457c;

    public C24809f(C4276e.a aVar, C4276e.a aVar2, int i10) {
        this.f84455a = aVar;
        this.f84456b = aVar2;
        this.f84457c = i10;
    }

    @Override // p941x0.InterfaceC24812g0
    /* JADX INFO: renamed from: a */
    public final int mo30858a(C4297k c4297k, long j10, int i10, EnumC4300n enumC4300n) {
        int iMo6429a = this.f84456b.mo6429a(0, c4297k.m6489d(), enumC4300n);
        int i11 = -this.f84455a.mo6429a(0, i10, enumC4300n);
        EnumC4300n enumC4300n2 = EnumC4300n.Ltr;
        int i12 = this.f84457c;
        if (enumC4300n != enumC4300n2) {
            i12 = -i12;
        }
        return c4297k.f14585a + iMo6429a + i11 + i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24809f)) {
            return false;
        }
        C24809f c24809f = (C24809f) obj;
        return this.f84455a.equals(c24809f.f84455a) && this.f84456b.equals(c24809f.f84456b) && this.f84457c == c24809f.f84457c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f84457c) + C1361g.m2290b(this.f84456b.f14539a, Float.hashCode(this.f84455a.f14539a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Horizontal(menuAlignment=");
        sb2.append(this.f84455a);
        sb2.append(", anchorAlignment=");
        sb2.append(this.f84456b);
        sb2.append(", offset=");
        return C2533x.m4043d(sb2, this.f84457c, ')');
    }
}

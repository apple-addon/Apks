package p978yg;

import java.util.List;
import p138G8.C1592m;

/* JADX INFO: renamed from: yg.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25420p extends AbstractC25403F.e.d.a.b.AbstractC26296b {

    /* JADX INFO: renamed from: a */
    public final String f87470a;

    /* JADX INFO: renamed from: b */
    public final String f87471b;

    /* JADX INFO: renamed from: c */
    public final List<AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a> f87472c;

    /* JADX INFO: renamed from: d */
    public final AbstractC25403F.e.d.a.b.AbstractC26296b f87473d;

    /* JADX INFO: renamed from: e */
    public final int f87474e;

    public C25420p() {
        throw null;
    }

    public C25420p(String str, String str2, List list, AbstractC25403F.e.d.a.b.AbstractC26296b abstractC26296b, int i10) {
        this.f87470a = str;
        this.f87471b = str2;
        this.f87472c = list;
        this.f87473d = abstractC26296b;
        this.f87474e = i10;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.AbstractC26296b
    /* JADX INFO: renamed from: a */
    public final AbstractC25403F.e.d.a.b.AbstractC26296b mo31521a() {
        return this.f87473d;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.AbstractC26296b
    /* JADX INFO: renamed from: b */
    public final List<AbstractC25403F.e.d.a.b.AbstractC26297d.AbstractC26298a> mo31522b() {
        return this.f87472c;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.AbstractC26296b
    /* JADX INFO: renamed from: c */
    public final int mo31523c() {
        return this.f87474e;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.AbstractC26296b
    /* JADX INFO: renamed from: d */
    public final String mo31524d() {
        return this.f87471b;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.AbstractC26296b
    /* JADX INFO: renamed from: e */
    public final String mo31525e() {
        return this.f87470a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.e.d.a.b.AbstractC26296b)) {
            return false;
        }
        AbstractC25403F.e.d.a.b.AbstractC26296b abstractC26296b = (AbstractC25403F.e.d.a.b.AbstractC26296b) obj;
        if (!this.f87470a.equals(abstractC26296b.mo31525e())) {
            return false;
        }
        String str = this.f87471b;
        if (str == null) {
            if (abstractC26296b.mo31524d() != null) {
                return false;
            }
        } else if (!str.equals(abstractC26296b.mo31524d())) {
            return false;
        }
        if (!this.f87472c.equals(abstractC26296b.mo31522b())) {
            return false;
        }
        AbstractC25403F.e.d.a.b.AbstractC26296b abstractC26296b2 = this.f87473d;
        if (abstractC26296b2 == null) {
            if (abstractC26296b.mo31521a() != null) {
                return false;
            }
        } else if (!abstractC26296b2.equals(abstractC26296b.mo31521a())) {
            return false;
        }
        return this.f87474e == abstractC26296b.mo31523c();
    }

    public final int hashCode() {
        int iHashCode = (this.f87470a.hashCode() ^ 1000003) * 1000003;
        String str = this.f87471b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f87472c.hashCode()) * 1000003;
        AbstractC25403F.e.d.a.b.AbstractC26296b abstractC26296b = this.f87473d;
        return this.f87474e ^ ((iHashCode2 ^ (abstractC26296b != null ? abstractC26296b.hashCode() : 0)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Exception{type=");
        sb2.append(this.f87470a);
        sb2.append(", reason=");
        sb2.append(this.f87471b);
        sb2.append(", frames=");
        sb2.append(this.f87472c);
        sb2.append(", causedBy=");
        sb2.append(this.f87473d);
        sb2.append(", overflowCount=");
        return C1592m.m2677b(this.f87474e, "}", sb2);
    }
}

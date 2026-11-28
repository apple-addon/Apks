package p978yg;

import p195J3.C2446B;

/* JADX INFO: renamed from: yg.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25419o extends AbstractC25403F.e.d.a.b.AbstractC26295a {

    /* JADX INFO: renamed from: a */
    public final long f87466a;

    /* JADX INFO: renamed from: b */
    public final long f87467b;

    /* JADX INFO: renamed from: c */
    public final String f87468c;

    /* JADX INFO: renamed from: d */
    public final String f87469d;

    public C25419o(String str, long j10, long j11, String str2) {
        this.f87466a = j10;
        this.f87467b = j11;
        this.f87468c = str;
        this.f87469d = str2;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.AbstractC26295a
    /* JADX INFO: renamed from: a */
    public final long mo31517a() {
        return this.f87466a;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.AbstractC26295a
    /* JADX INFO: renamed from: b */
    public final String mo31518b() {
        return this.f87468c;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.AbstractC26295a
    /* JADX INFO: renamed from: c */
    public final long mo31519c() {
        return this.f87467b;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.AbstractC26295a
    /* JADX INFO: renamed from: d */
    public final String mo31520d() {
        return this.f87469d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.e.d.a.b.AbstractC26295a)) {
            return false;
        }
        AbstractC25403F.e.d.a.b.AbstractC26295a abstractC26295a = (AbstractC25403F.e.d.a.b.AbstractC26295a) obj;
        if (this.f87466a != abstractC26295a.mo31517a() || this.f87467b != abstractC26295a.mo31519c() || !this.f87468c.equals(abstractC26295a.mo31518b())) {
            return false;
        }
        String str = this.f87469d;
        if (str == null) {
            return abstractC26295a.mo31520d() == null;
        }
        return str.equals(abstractC26295a.mo31520d());
    }

    public final int hashCode() {
        long j10 = this.f87466a;
        long j11 = this.f87467b;
        int iHashCode = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f87468c.hashCode()) * 1000003;
        String str = this.f87469d;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BinaryImage{baseAddress=");
        sb2.append(this.f87466a);
        sb2.append(", size=");
        sb2.append(this.f87467b);
        sb2.append(", name=");
        sb2.append(this.f87468c);
        sb2.append(", uuid=");
        return C2446B.m3847a(sb2, this.f87469d, "}");
    }
}

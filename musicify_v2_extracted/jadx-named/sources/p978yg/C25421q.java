package p978yg;

import p118F9.C1365k;

/* JADX INFO: renamed from: yg.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25421q extends AbstractC25403F.e.d.a.b.c {

    /* JADX INFO: renamed from: a */
    public final String f87475a;

    /* JADX INFO: renamed from: b */
    public final String f87476b;

    /* JADX INFO: renamed from: c */
    public final long f87477c;

    public C25421q(String str, String str2, long j10) {
        this.f87475a = str;
        this.f87476b = str2;
        this.f87477c = j10;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.c
    /* JADX INFO: renamed from: a */
    public final long mo31526a() {
        return this.f87477c;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.c
    /* JADX INFO: renamed from: b */
    public final String mo31527b() {
        return this.f87476b;
    }

    @Override // p978yg.AbstractC25403F.e.d.a.b.c
    /* JADX INFO: renamed from: c */
    public final String mo31528c() {
        return this.f87475a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.e.d.a.b.c)) {
            return false;
        }
        AbstractC25403F.e.d.a.b.c cVar = (AbstractC25403F.e.d.a.b.c) obj;
        return this.f87475a.equals(cVar.mo31528c()) && this.f87476b.equals(cVar.mo31527b()) && this.f87477c == cVar.mo31526a();
    }

    public final int hashCode() {
        int iHashCode = (((this.f87475a.hashCode() ^ 1000003) * 1000003) ^ this.f87476b.hashCode()) * 1000003;
        long j10 = this.f87477c;
        return ((int) ((j10 >>> 32) ^ j10)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Signal{name=");
        sb2.append(this.f87475a);
        sb2.append(", code=");
        sb2.append(this.f87476b);
        sb2.append(", address=");
        return C1365k.m2298b(this.f87477c, "}", sb2);
    }
}

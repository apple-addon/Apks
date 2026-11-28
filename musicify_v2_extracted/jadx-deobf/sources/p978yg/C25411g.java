package p978yg;

import java.util.Arrays;

/* JADX INFO: renamed from: yg.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25411g extends AbstractC25403F.d.a {

    /* JADX INFO: renamed from: a */
    public final String f87381a;

    /* JADX INFO: renamed from: b */
    public final byte[] f87382b;

    public C25411g(String str, byte[] bArr) {
        this.f87381a = str;
        this.f87382b = bArr;
    }

    @Override // p978yg.AbstractC25403F.d.a
    /* JADX INFO: renamed from: a */
    public final byte[] mo31467a() {
        return this.f87382b;
    }

    @Override // p978yg.AbstractC25403F.d.a
    /* JADX INFO: renamed from: b */
    public final String mo31468b() {
        return this.f87381a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25403F.d.a)) {
            return false;
        }
        AbstractC25403F.d.a aVar = (AbstractC25403F.d.a) obj;
        if (this.f87381a.equals(aVar.mo31468b())) {
            return Arrays.equals(this.f87382b, aVar instanceof C25411g ? ((C25411g) aVar).f87382b : aVar.mo31467a());
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f87382b) ^ ((this.f87381a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "File{filename=" + this.f87381a + ", contents=" + Arrays.toString(this.f87382b) + "}";
    }
}

package p978yg;

import p195J3.C2446B;

/* JADX INFO: renamed from: yg.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25426v extends AbstractC25403F.e.d.AbstractC26301d {

    /* JADX INFO: renamed from: a */
    public final String f87514a;

    public C25426v(String str) {
        this.f87514a = str;
    }

    @Override // p978yg.AbstractC25403F.e.d.AbstractC26301d
    /* JADX INFO: renamed from: a */
    public final String mo31547a() {
        return this.f87514a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC25403F.e.d.AbstractC26301d) {
            return this.f87514a.equals(((AbstractC25403F.e.d.AbstractC26301d) obj).mo31547a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f87514a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return C2446B.m3847a(new StringBuilder("Log{content="), this.f87514a, "}");
    }
}

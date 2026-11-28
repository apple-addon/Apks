package p978yg;

import p195J3.C2446B;

/* JADX INFO: renamed from: yg.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25398A extends AbstractC25403F.e.f {

    /* JADX INFO: renamed from: a */
    public final String f87160a;

    public C25398A(String str) {
        this.f87160a = str;
    }

    @Override // p978yg.AbstractC25403F.e.f
    /* JADX INFO: renamed from: a */
    public final String mo31414a() {
        return this.f87160a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC25403F.e.f) {
            return this.f87160a.equals(((AbstractC25403F.e.f) obj).mo31414a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f87160a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return C2446B.m3847a(new StringBuilder("User{identifier="), this.f87160a, "}");
    }
}

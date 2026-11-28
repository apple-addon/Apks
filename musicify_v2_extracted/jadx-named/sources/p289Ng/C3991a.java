package p289Ng;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Ng.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3991a extends AbstractC4000j {

    /* JADX INFO: renamed from: a */
    public final String f13606a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f13607b;

    public C3991a(String str, ArrayList arrayList) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f13606a = str;
        this.f13607b = arrayList;
    }

    @Override // p289Ng.AbstractC4000j
    /* JADX INFO: renamed from: a */
    public final List<String> mo6069a() {
        return this.f13607b;
    }

    @Override // p289Ng.AbstractC4000j
    /* JADX INFO: renamed from: b */
    public final String mo6070b() {
        return this.f13606a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC4000j)) {
            return false;
        }
        AbstractC4000j abstractC4000j = (AbstractC4000j) obj;
        return this.f13606a.equals(abstractC4000j.mo6070b()) && this.f13607b.equals(abstractC4000j.mo6069a());
    }

    public final int hashCode() {
        return this.f13607b.hashCode() ^ ((this.f13606a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f13606a + ", usedDates=" + this.f13607b + "}";
    }
}

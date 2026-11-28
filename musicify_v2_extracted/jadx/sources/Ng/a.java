package Ng;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f13437b;

    public a(String str, ArrayList arrayList) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f13436a = str;
        this.f13437b = arrayList;
    }

    @Override // Ng.j
    public final List<String> a() {
        return this.f13437b;
    }

    @Override // Ng.j
    public final String b() {
        return this.f13436a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f13436a.equals(jVar.b()) && this.f13437b.equals(jVar.a());
    }

    public final int hashCode() {
        return this.f13437b.hashCode() ^ ((this.f13436a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f13436a + ", usedDates=" + this.f13437b + "}";
    }
}

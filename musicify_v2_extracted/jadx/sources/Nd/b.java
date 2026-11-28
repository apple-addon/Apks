package Nd;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qd.a f13382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f13383b;

    public b(Qd.a aVar, HashMap map) {
        this.f13382a = aVar;
        this.f13383b = map;
    }

    @Override // Nd.e
    public final Qd.a a() {
        return this.f13382a;
    }

    @Override // Nd.e
    public final Map<Ed.e, e.a> c() {
        return this.f13383b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f13382a.equals(eVar.a()) && this.f13383b.equals(eVar.c());
    }

    public final int hashCode() {
        return this.f13383b.hashCode() ^ ((this.f13382a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f13382a + ", values=" + this.f13383b + "}";
    }
}

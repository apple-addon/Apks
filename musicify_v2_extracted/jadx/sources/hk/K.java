package hk;

import gk.AbstractC5005c;
import gk.C5006d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K extends AbstractC5020b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C5006d f59279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f59280h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f59281j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(AbstractC5005c json, C5006d value) {
        super(json, value, null);
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(value, "value");
        this.f59279g = value;
        this.f59280h = value.f58903a.size();
        this.f59281j = -1;
    }

    @Override // Ei.q0
    public final String r(p088dk.e descriptor, int i10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return String.valueOf(i10);
    }

    @Override // ek.a
    public final int v0(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        int i10 = this.f59281j;
        if (i10 >= this.f59280h - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f59281j = i11;
        return i11;
    }

    @Override // hk.AbstractC5020b
    public final gk.l x(String tag) {
        kotlin.jvm.internal.l.g(tag, "tag");
        return this.f59279g.f58903a.get(Integer.parseInt(tag));
    }

    @Override // hk.AbstractC5020b
    public final gk.l z() {
        return this.f59279g;
    }
}

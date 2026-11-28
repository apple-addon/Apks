package hk;

import gk.AbstractC5005c;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M extends I {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f59283H;
    public final gk.y l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final List<String> f59284x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f59285y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(AbstractC5005c json, gk.y value) {
        super(json, value, (String) null, 12);
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(value, "value");
        this.l = value;
        List<String> listM0 = p042bi.v.M0(value.f58943a.keySet());
        this.f59284x = listM0;
        this.f59285y = listM0.size() * 2;
        this.f59283H = -1;
    }

    @Override // hk.I
    /* JADX INFO: renamed from: F */
    public final gk.y z() {
        return this.l;
    }

    @Override // hk.I, hk.AbstractC5020b, ek.a, ek.b
    public final void c(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
    }

    @Override // hk.I, Ei.q0
    public final String r(p088dk.e descriptor, int i10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return this.f59284x.get(i10 / 2);
    }

    @Override // hk.I, ek.a
    public final int v0(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        int i10 = this.f59283H;
        if (i10 >= this.f59285y - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f59283H = i11;
        return i11;
    }

    @Override // hk.I, hk.AbstractC5020b
    public final gk.l x(String tag) {
        kotlin.jvm.internal.l.g(tag, "tag");
        return this.f59283H % 2 == 0 ? gk.m.c(tag) : (gk.l) p042bi.H.q(tag, this.l);
    }

    @Override // hk.I, hk.AbstractC5020b
    public final gk.l z() {
        return this.l;
    }
}

package R3;

import Uf.l0;
import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class O extends AbstractC1851a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final F3.n f16676h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final F3.f.a f16677i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p509z3.r f16678j;
    public final V3.i l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final M f16681n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C7059w f16682o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public F3.C f16683p;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f16679k = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f16680m = true;

    public O(C7059w.j jVar, F3.f.a aVar, V3.i iVar) {
        C7059w.f.a aVar2;
        C7059w.g gVar;
        this.f16677i = aVar;
        this.l = iVar;
        boolean z10 = true;
        C7059w.c.a aVar3 = new C7059w.c.a();
        C7059w.e.a aVar4 = new C7059w.e.a();
        List list = Collections.EMPTY_LIST;
        l0 l0Var = l0.f22820e;
        C7059w.f.a aVar5 = new C7059w.f.a();
        C7059w.h hVar = C7059w.h.f87090d;
        Uri uri = Uri.EMPTY;
        String string = jVar.f87106a.toString();
        string.getClass();
        Uf.E eY = Uf.E.y(Uf.E.E(jVar));
        if (aVar4.f87052b != null && aVar4.f87051a == null) {
            z10 = false;
        }
        F3.m.y(z10);
        if (uri != null) {
            C7059w.e eVar = aVar4.f87051a != null ? new C7059w.e(aVar4) : null;
            aVar2 = aVar5;
            gVar = new C7059w.g(uri, null, eVar, null, list, null, eY, com.google.android.exoplayer2.C.TIME_UNSET);
        } else {
            aVar2 = aVar5;
            gVar = null;
        }
        C7059w c7059w = new C7059w(string, new C7059w.d(aVar3), gVar, new C7059w.f(aVar2), p509z3.y.f87122L, hVar);
        this.f16682o = c7059w;
        z3.r.a aVar6 = new z3.r.a();
        aVar6.f86959n = p509z3.A.n((String) Tf.g.a(jVar.f87107b, "text/x-unknown"));
        aVar6.f86950d = jVar.f87108c;
        aVar6.f86951e = jVar.f87109d;
        aVar6.f86952f = jVar.f87110e;
        aVar6.f86948b = jVar.f87111f;
        String str = jVar.f87112g;
        aVar6.f86947a = str != null ? str : null;
        this.f16678j = new p509z3.r(aVar6);
        Map map = Collections.EMPTY_MAP;
        Uri uri2 = jVar.f87106a;
        F3.m.u(uri2, "The uri must be set.");
        this.f16676h = new F3.n(uri2, 1, null, 0L, 0L, -1L, null, 1, map);
        this.f16681n = new M(com.google.android.exoplayer2.C.TIME_UNSET, true, false, c7059w);
    }

    @Override // R3.InterfaceC1871v
    public final C7059w b() {
        return this.f16682o;
    }

    @Override // R3.InterfaceC1871v
    public final InterfaceC1870u h(InterfaceC1871v.b bVar, V3.b bVar2, long j10) {
        F3.C c10 = this.f16683p;
        z.a aVar = new z.a(this.f16703c.f16844c, 0, bVar);
        return new N(this.f16676h, this.f16677i, c10, this.f16678j, this.f16679k, this.l, aVar, this.f16680m, null);
    }

    @Override // R3.InterfaceC1871v
    public final void j(InterfaceC1870u interfaceC1870u) {
        ((N) interfaceC1870u).f16666j.c(null);
    }

    @Override // R3.AbstractC1851a
    public final void r(F3.C c10) {
        this.f16683p = c10;
        s(this.f16681n);
    }

    @Override // R3.InterfaceC1871v
    public final void maybeThrowSourceInfoRefreshError() {
    }

    @Override // R3.AbstractC1851a
    public final void t() {
    }
}

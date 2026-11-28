package p290o0;

import F7.C1124c;
import Qd.b;
import p173i1.C5058o;
import p173i1.InterfaceC5062t;
import p173i1.L;
import p173i1.M;
import p173i1.v;
import p311p0.Z;
import p506z0.InterfaceC6961c1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements InterfaceC6961c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f66370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z f66371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f66372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f66373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final O0.i f66374e;

    public i(long j10, Z z10, long j11) {
        m mVar = m.f66385c;
        this.f66370a = j10;
        this.f66371b = z10;
        this.f66372c = j11;
        this.f66373d = mVar;
        C1124c c1124c = new C1124c(this, 12);
        k kVar = new k(c1124c, z10, j10);
        l lVar = new l(c1124c, z10, j10);
        j jVar = new j(lVar, kVar);
        C5058o c5058o = M.f59444a;
        L l = new L(lVar, kVar, null, jVar, 4);
        InterfaceC5062t.f59526a.getClass();
        this.f66374e = b.h(l, v.f59529b);
    }

    @Override // p506z0.InterfaceC6961c1
    public final void d() {
        this.f66371b.e();
    }

    @Override // p506z0.InterfaceC6961c1
    public final void e() {
    }

    @Override // p506z0.InterfaceC6961c1
    public final void f() {
    }
}

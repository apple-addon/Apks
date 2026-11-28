package p348qj;

import Yi.m;
import java.util.List;
import p042bi.v;
import p042bi.x;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f74494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f74495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f74496c;

    public z(E e10, boolean z10, m mVar) {
        this.f74494a = e10;
        this.f74495b = z10;
        this.f74496c = mVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        List listM0;
        E e10 = this.f74494a;
        H hA = e10.a(e10.f74386a.f74463c);
        if (hA != null) {
            boolean z10 = this.f74495b;
            m mVar = this.f74496c;
            C6251n c6251n = e10.f74386a;
            listM0 = z10 ? v.M0(c6251n.f74461a.f74445e.c(hA, mVar)) : v.M0(c6251n.f74461a.f74445e.b(hA, mVar));
        } else {
            listM0 = null;
        }
        return listM0 == null ? x.f36258a : listM0;
    }
}

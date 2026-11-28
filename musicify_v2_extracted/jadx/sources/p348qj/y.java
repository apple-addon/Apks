package p348qj;

import java.util.List;
import p042bi.v;
import p042bi.x;
import p109ej.h;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f74491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h.d f74492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumC6240c f74493c;

    public y(E e10, h.d dVar, EnumC6240c enumC6240c) {
        this.f74491a = e10;
        this.f74492b = dVar;
        this.f74493c = enumC6240c;
    }

    @Override // p308oi.a
    public final Object invoke() {
        E e10 = this.f74491a;
        H hA = e10.a(e10.f74386a.f74463c);
        List listM0 = hA != null ? v.M0(e10.f74386a.f74461a.f74445e.d(hA, this.f74492b, this.f74493c)) : null;
        return listM0 == null ? x.f36258a : listM0;
    }
}

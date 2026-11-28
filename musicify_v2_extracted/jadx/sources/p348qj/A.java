package p348qj;

import java.util.List;
import p042bi.x;
import p109ej.h;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f74371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h.d f74372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumC6240c f74373c;

    public A(E e10, h.d dVar, EnumC6240c enumC6240c) {
        this.f74371a = e10;
        this.f74372b = dVar;
        this.f74373c = enumC6240c;
    }

    @Override // p308oi.a
    public final Object invoke() {
        E e10 = this.f74371a;
        H hA = e10.a(e10.f74386a.f74463c);
        List listH = hA != null ? e10.f74386a.f74461a.f74445e.h(hA, this.f74372b, this.f74373c) : null;
        return listH == null ? x.f36258a : listH;
    }
}

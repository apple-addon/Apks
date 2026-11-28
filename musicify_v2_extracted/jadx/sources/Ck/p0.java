package Ck;

import O.D0;
import U.InterfaceC2412l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p0 implements InterfaceC1028m<InterfaceC2412l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U.w f2389a;

    public p0(U.w wVar) {
        this.f2389a = wVar;
    }

    @Override // Ck.InterfaceC1028m
    public final D0 a() {
        return this.f2389a.a();
    }

    @Override // Ck.InterfaceC1028m
    public final boolean b() {
        return this.f2389a.b();
    }

    @Override // Ck.InterfaceC1028m
    public final long c() {
        return this.f2389a.c();
    }

    @Override // Ck.InterfaceC1028m
    public final int d() {
        return this.f2389a.d();
    }

    @Override // Ck.InterfaceC1028m
    public final ArrayList h() {
        U.w wVar = this.f2389a;
        List<InterfaceC2412l> listH = wVar.h();
        ArrayList arrayList = new ArrayList(p042bi.p.A(listH, 10));
        Iterator<T> it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(new o0((InterfaceC2412l) it.next(), wVar.a()));
        }
        return arrayList;
    }

    @Override // Ck.InterfaceC1028m
    public final List<InterfaceC1027l<InterfaceC2412l>> i(C1015a padding) {
        kotlin.jvm.internal.l.g(padding, "padding");
        return InterfaceC1028m.a.a(this, C1017b.a.a(a(), padding, b()));
    }

    @Override // Ck.InterfaceC1028m
    public final s0 j(C1017b c1017b) {
        return InterfaceC1028m.a.c(this, c1017b);
    }

    @Override // Ck.InterfaceC1028m
    public final int k() {
        return InterfaceC1028m.a.b(this);
    }

    @Override // Ck.InterfaceC1028m
    public final s0 l(C1015a padding) {
        kotlin.jvm.internal.l.g(padding, "padding");
        return j(C1017b.a.a(a(), padding, b()));
    }
}

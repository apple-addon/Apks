package Ck;

import O.D0;
import V.InterfaceC2523n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Ck.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1016a0 implements InterfaceC1028m<InterfaceC2523n> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V.E f2297a;

    public C1016a0(V.E e10) {
        this.f2297a = e10;
    }

    @Override // Ck.InterfaceC1028m
    public final D0 a() {
        return this.f2297a.a();
    }

    @Override // Ck.InterfaceC1028m
    public final boolean b() {
        return this.f2297a.b();
    }

    @Override // Ck.InterfaceC1028m
    public final long c() {
        return this.f2297a.c();
    }

    @Override // Ck.InterfaceC1028m
    public final int d() {
        return this.f2297a.d();
    }

    @Override // Ck.InterfaceC1028m
    public final ArrayList h() {
        List<InterfaceC2523n> listH = this.f2297a.h();
        ArrayList arrayList = new ArrayList(p042bi.p.A(listH, 10));
        Iterator<T> it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(new Z((InterfaceC2523n) it.next()));
        }
        return arrayList;
    }

    @Override // Ck.InterfaceC1028m
    public final List<InterfaceC1027l<InterfaceC2523n>> i(C1015a padding) {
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

package p503yi;

import Ei.InterfaceC1069b;
import Ei.n0;
import kotlin.jvm.internal.l;
import p308oi.a;

/* JADX INFO: renamed from: yi.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6942o implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1069b f85772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85773b;

    public C6942o(InterfaceC1069b interfaceC1069b, int i10) {
        this.f85772a = interfaceC1069b;
        this.f85773b = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        n0 n0Var = this.f85772a.g().get(this.f85773b);
        l.f(n0Var, "get(...)");
        return n0Var;
    }
}

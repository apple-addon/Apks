package X;

import W.y0;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C extends W.r<C2691s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.r<K, Integer, InterfaceC6988n, Integer, Unit> f25154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<Integer, Object> f25155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y0 f25156c;

    /* JADX WARN: Multi-variable type inference failed */
    public C(p308oi.r<? super K, ? super Integer, ? super InterfaceC6988n, ? super Integer, Unit> rVar, p308oi.l<? super Integer, ? extends Object> lVar, int i10) {
        this.f25154a = rVar;
        this.f25155b = lVar;
        y0 y0Var = new y0();
        y0Var.a(i10, new C2691s(lVar, rVar));
        this.f25156c = y0Var;
    }

    @Override // W.r
    public final y0 i() {
        return this.f25156c;
    }
}

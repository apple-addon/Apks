package p221k8;

import H.U;
import U0.d;
import kotlin.Unit;
import p200j8.C;
import p308oi.l;
import p308oi.q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P1 implements q<U, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l<C, Unit> f62125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<C, Unit> f62126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C f62127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C f62128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<d> f62129e;

    /* JADX WARN: Multi-variable type inference failed */
    public P1(l<? super C, Unit> lVar, l<? super C, Unit> lVar2, C c10, C c11, InterfaceC7000t0<d> interfaceC7000t0) {
        this.f62125a = lVar;
        this.f62126b = lVar2;
        this.f62127c = c10;
        this.f62128d = c11;
        this.f62129e = interfaceC7000t0;
    }

    @Override // p308oi.q
    public final Unit invoke(U u9, InterfaceC6988n interfaceC6988n, Integer num) {
        U AnimatedVisibility = u9;
        num.intValue();
        kotlin.jvm.internal.l.g(AnimatedVisibility, "$this$AnimatedVisibility");
        G1.a(this.f62125a, this.f62126b, this.f62127c, Float.intBitsToFloat((int) (this.f62129e.getValue().d() >> 32)) / 2, this.f62128d, interfaceC6988n, 0);
        return Unit.f62964a;
    }
}

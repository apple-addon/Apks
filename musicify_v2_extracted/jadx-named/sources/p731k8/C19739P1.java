package p731k8;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p150H.InterfaceC1775U;
import p419U0.C6544d;
import p710j8.C19329C;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.P1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19739P1 implements InterfaceC21238q<InterfaceC1775U, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<C19329C, Unit> f63735a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<C19329C, Unit> f63736b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19329C f63737c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19329C f63738d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0<C6544d> f63739e;

    /* JADX WARN: Multi-variable type inference failed */
    public C19739P1(InterfaceC21233l<? super C19329C, Unit> interfaceC21233l, InterfaceC21233l<? super C19329C, Unit> interfaceC21233l2, C19329C c19329c, C19329C c19329c2, InterfaceC25623t0<C6544d> interfaceC25623t0) {
        this.f63735a = interfaceC21233l;
        this.f63736b = interfaceC21233l2;
        this.f63737c = c19329c;
        this.f63738d = c19329c2;
        this.f63739e = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC1775U interfaceC1775U, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC1775U AnimatedVisibility = interfaceC1775U;
        num.intValue();
        C19981l.m26525g(AnimatedVisibility, "$this$AnimatedVisibility");
        C19712G1.m26280a(this.f63735a, this.f63736b, this.f63737c, Float.intBitsToFloat((int) (this.f63739e.getValue().m8822d() >> 32)) / 2, this.f63738d, interfaceC25604n, 0);
        return Unit.f64582a;
    }
}

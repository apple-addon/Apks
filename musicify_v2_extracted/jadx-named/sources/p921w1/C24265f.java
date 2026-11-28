package p921w1;

import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p786o1.InterfaceC20961G0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24265f extends InterfaceC4280i.c implements InterfaceC20961G0 {

    /* JADX INFO: renamed from: L */
    public boolean f81959L;

    /* JADX INFO: renamed from: M */
    public final boolean f81960M;

    /* JADX INFO: renamed from: Q */
    public InterfaceC21233l<? super InterfaceC24253L, Unit> f81961Q;

    public C24265f(InterfaceC21233l interfaceC21233l, boolean z10, boolean z11) {
        this.f81959L = z10;
        this.f81960M = z11;
        this.f81961Q = interfaceC21233l;
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: I0 */
    public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
        this.f81961Q.invoke(interfaceC24253L);
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: T */
    public final boolean mo27617T() {
        return this.f81960M;
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: X1 */
    public final boolean mo4828X1() {
        return this.f81959L;
    }
}

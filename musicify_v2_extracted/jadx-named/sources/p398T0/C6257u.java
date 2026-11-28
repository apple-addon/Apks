package p398T0;

import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: T0.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6257u extends AbstractC19983n implements InterfaceC21233l<C6228J, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21004a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6257u(int i10) {
        super(1);
        this.f21004a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(C6228J c6228j) {
        return Boolean.valueOf(c6228j.mo8508v(this.f21004a));
    }
}

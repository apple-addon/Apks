package p355Qj;

import java.util.List;
import kotlin.coroutines.Continuation;
import p292Nj.C4059J0;
import p334Pj.EnumC4675a;
import p376Rj.InterfaceC5503r;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Qj.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4875l0<T> implements InterfaceC4899x0<T>, InterfaceC4864g, InterfaceC5503r<T> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4871j0 f16334a;

    public C4875l0(InterfaceC4871j0 interfaceC4871j0, C4059J0 c4059j0) {
        this.f16334a = interfaceC4871j0;
    }

    @Override // p376Rj.InterfaceC5503r
    /* JADX INFO: renamed from: c */
    public final InterfaceC4864g<T> mo7108c(InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || enumC4675a != EnumC4675a.DROP_OLDEST) ? C4885q0.m7127d(this, interfaceC18310e, i10, enumC4675a) : this;
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super T> interfaceC4866h, Continuation<?> continuation) {
        return this.f16334a.collect(interfaceC4866h, continuation);
    }

    @Override // p355Qj.InterfaceC4879n0
    /* JADX INFO: renamed from: d */
    public final List<T> mo7097d() {
        return this.f16334a.mo7097d();
    }

    @Override // p355Qj.InterfaceC4899x0
    public final T getValue() {
        return this.f16334a.getValue();
    }
}

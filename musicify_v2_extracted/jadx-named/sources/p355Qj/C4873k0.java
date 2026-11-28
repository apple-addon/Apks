package p355Qj;

import java.util.List;
import kotlin.coroutines.Continuation;
import p292Nj.C4059J0;
import p334Pj.EnumC4675a;
import p376Rj.InterfaceC5503r;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Qj.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4873k0<T> implements InterfaceC4879n0<T>, InterfaceC4864g, InterfaceC5503r<T> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4869i0 f16331a;

    public C4873k0(InterfaceC4869i0 interfaceC4869i0, C4059J0 c4059j0) {
        this.f16331a = interfaceC4869i0;
    }

    @Override // p376Rj.InterfaceC5503r
    /* JADX INFO: renamed from: c */
    public final InterfaceC4864g<T> mo7108c(InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        return C4885q0.m7127d(this, interfaceC18310e, i10, enumC4675a);
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super T> interfaceC4866h, Continuation<?> continuation) {
        return this.f16331a.collect(interfaceC4866h, continuation);
    }

    @Override // p355Qj.InterfaceC4879n0
    /* JADX INFO: renamed from: d */
    public final List<T> mo7097d() {
        return this.f16331a.mo7097d();
    }
}

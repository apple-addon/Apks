package p446w0;

import Qj.InterfaceC1833h;
import U.L;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p308oi.l;
import p425ui.f;
import p466x0.M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X0<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f78749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<Long, Unit> f78750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M f78751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f78752d;

    /* JADX WARN: Multi-variable type inference failed */
    public X0(L l, l<? super Long, Unit> lVar, M m10, f fVar) {
        this.f78749a = l;
        this.f78750b = lVar;
        this.f78751c = m10;
        this.f78752d = fVar;
    }

    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        ((Number) obj).intValue();
        L l = this.f78749a;
        int iH = l.h() / 12;
        int iH2 = (l.h() % 12) + 1;
        this.f78750b.invoke(new Long(this.f78751c.e(this.f78752d.f76976a + iH, iH2).f82556e));
        return Unit.f62964a;
    }
}

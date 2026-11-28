package p920w0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;
import p418U.C6509L;
import p803oi.InterfaceC21233l;
import p902ui.C23535f;
import p941x0.AbstractC24786M;

/* JADX INFO: renamed from: w0.X0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24025X0<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6509L f80536a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<Long, Unit> f80537b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC24786M f80538c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C23535f f80539d;

    /* JADX WARN: Multi-variable type inference failed */
    public C24025X0(C6509L c6509l, InterfaceC21233l<? super Long, Unit> interfaceC21233l, AbstractC24786M abstractC24786M, C23535f c23535f) {
        this.f80536a = c6509l;
        this.f80537b = interfaceC21233l;
        this.f80538c = abstractC24786M;
        this.f80539d = c23535f;
    }

    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        ((Number) obj).intValue();
        C6509L c6509l = this.f80536a;
        int iM8757h = c6509l.m8757h() / 12;
        int iM8757h2 = (c6509l.m8757h() % 12) + 1;
        this.f80537b.invoke(new Long(this.f80538c.mo30867e(this.f80539d.f78732a + iM8757h, iM8757h2).f84401e));
        return Unit.f64582a;
    }
}

package p215K2;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;

/* JADX INFO: renamed from: K2.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.SingleProcessCoordinator", m24904f = "SingleProcessCoordinator.kt", m24905l = {50}, m24906m = "tryLock")
public final class C3126i0<T> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C8348c f10125a;

    /* JADX INFO: renamed from: b */
    public boolean f10126b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f10127c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3128j0 f10128d;

    /* JADX INFO: renamed from: e */
    public int f10129e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3126i0(C3128j0 c3128j0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f10128d = c3128j0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f10127c = obj;
        this.f10129e |= Integer.MIN_VALUE;
        return this.f10128d.mo4912d(null, this);
    }
}

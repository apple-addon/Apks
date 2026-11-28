package p984z0;

import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: z0.N0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25541N0<T> implements InterfaceC25539M0<T>, InterfaceC25623t0<T> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0<T> f87811a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18310e f87812b;

    public C25541N0(InterfaceC25623t0<T> interfaceC25623t0, InterfaceC18310e interfaceC18310e) {
        this.f87811a = interfaceC25623t0;
        this.f87812b = interfaceC18310e;
    }

    @Override // p292Nj.InterfaceC4052G
    public final InterfaceC18310e getCoroutineContext() {
        return this.f87812b;
    }

    @Override // p984z0.InterfaceC25516D1
    public final T getValue() {
        return this.f87811a.getValue();
    }

    @Override // p984z0.InterfaceC25623t0
    public final void setValue(T t9) {
        this.f87811a.setValue(t9);
    }
}

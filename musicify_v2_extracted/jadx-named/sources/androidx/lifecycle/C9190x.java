package androidx.lifecycle;

import kotlin.jvm.internal.C19981l;
import p292Nj.C4130u0;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: androidx.lifecycle.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9190x extends AbstractC9188v implements InterfaceC9129A {

    /* JADX INFO: renamed from: a */
    public final AbstractC9187u f32062a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18310e f32063b;

    public C9190x(AbstractC9187u abstractC9187u, InterfaceC18310e coroutineContext) {
        C19981l.m26525g(coroutineContext, "coroutineContext");
        this.f32062a = abstractC9187u;
        this.f32063b = coroutineContext;
        if (abstractC9187u.mo12770b() == AbstractC9187u.b.DESTROYED) {
            C4130u0.m6261e(coroutineContext, null);
        }
    }

    @Override // p292Nj.InterfaceC4052G
    public final InterfaceC18310e getCoroutineContext() {
        return this.f32063b;
    }

    @Override // androidx.lifecycle.InterfaceC9129A
    /* JADX INFO: renamed from: i */
    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
        AbstractC9187u abstractC9187u = this.f32062a;
        if (abstractC9187u.mo12770b().compareTo(AbstractC9187u.b.DESTROYED) <= 0) {
            abstractC9187u.mo12772d(this);
            C4130u0.m6261e(this.f32063b, null);
        }
    }
}

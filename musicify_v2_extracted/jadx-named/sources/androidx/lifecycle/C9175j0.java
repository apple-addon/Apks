package androidx.lifecycle;

import ai.C8541r;
import p292Nj.C4111l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: androidx.lifecycle.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9175j0 implements InterfaceC9129A {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC9187u.b f32036a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9187u f32037b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4111l f32038c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21222a<Object> f32039d;

    public C9175j0(AbstractC9187u.b bVar, AbstractC9187u abstractC9187u, C4111l c4111l, InterfaceC21222a interfaceC21222a) {
        this.f32036a = bVar;
        this.f32037b = abstractC9187u;
        this.f32038c = c4111l;
        this.f32039d = interfaceC21222a;
    }

    @Override // androidx.lifecycle.InterfaceC9129A
    /* JADX INFO: renamed from: i */
    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
        Object objM11033a;
        AbstractC9187u.a.Companion.getClass();
        AbstractC9187u.a aVarM12826c = AbstractC9187u.a.C26097a.m12826c(this.f32036a);
        C4111l c4111l = this.f32038c;
        AbstractC9187u abstractC9187u = this.f32037b;
        if (aVar != aVarM12826c) {
            if (aVar == AbstractC9187u.a.ON_DESTROY) {
                abstractC9187u.mo12772d(this);
                c4111l.resumeWith(C8541r.m11033a(new C9191y(null)));
                return;
            }
            return;
        }
        abstractC9187u.mo12772d(this);
        try {
            objM11033a = this.f32039d.invoke();
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        c4111l.resumeWith(objM11033a);
    }
}

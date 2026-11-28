package androidx.lifecycle;

import p728k5.C19677c;

/* JADX INFO: renamed from: androidx.lifecycle.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9185s implements InterfaceC9129A {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC9187u f32054a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19677c f32055b;

    public C9185s(AbstractC9187u abstractC9187u, C19677c c19677c) {
        this.f32054a = abstractC9187u;
        this.f32055b = c19677c;
    }

    @Override // androidx.lifecycle.InterfaceC9129A
    /* JADX INFO: renamed from: i */
    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
        if (aVar == AbstractC9187u.a.ON_START) {
            this.f32054a.mo12772d(this);
            this.f32055b.m26261d();
        }
    }
}

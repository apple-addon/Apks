package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9148S implements InterfaceC9129A {

    /* JADX INFO: renamed from: a */
    public final C9151V f31959a;

    public C9148S(C9151V c9151v) {
        this.f31959a = c9151v;
    }

    @Override // androidx.lifecycle.InterfaceC9129A
    /* JADX INFO: renamed from: i */
    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
        if (aVar == AbstractC9187u.a.ON_CREATE) {
            interfaceC9131C.getLifecycle().mo12772d(this);
            this.f31959a.m12801b();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + aVar).toString());
        }
    }
}

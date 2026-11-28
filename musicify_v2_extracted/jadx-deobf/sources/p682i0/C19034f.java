package p682i0;

import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: i0.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19034f implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19031c f60967a;

    public C19034f(C19031c c19031c) {
        this.f60967a = c19031c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        C19031c.a aVar = (C19031c.a) this.f60967a.f60957c.getValue();
        if (aVar != null) {
            aVar.close();
        }
    }
}

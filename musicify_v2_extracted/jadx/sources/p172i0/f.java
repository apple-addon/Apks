package p172i0;

import p506z0.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f59405a;

    public f(c cVar) {
        this.f59405a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p506z0.Q
    public final void dispose() {
        c.a aVar = (c.a) this.f59405a.f59395c.getValue();
        if (aVar != null) {
            aVar.close();
        }
    }
}

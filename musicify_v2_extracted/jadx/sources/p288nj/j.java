package p288nj;

import p308oi.a;
import p408tj.i;
import p408tj.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i<l> f66130b;

    public j(l storageManager, a<? extends l> aVar) {
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        this.f66130b = storageManager.c(new i(0, aVar));
    }

    @Override // p288nj.a
    public final l i() {
        return this.f66130b.invoke();
    }
}

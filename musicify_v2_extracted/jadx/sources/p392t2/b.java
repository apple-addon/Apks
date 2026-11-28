package p392t2;

import p253m2.g;
import p272n2.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e.a f75826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f75827b;

    public b(e.a aVar, int i10) {
        this.f75826a = aVar;
        this.f75827b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g.c cVar = this.f75826a.f65679a;
        if (cVar != null) {
            cVar.b(this.f75827b);
        }
    }
}

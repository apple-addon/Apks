package X5;

import D1.v;
import Nj.D;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m extends p108ei.a implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f25833a;

    /* JADX WARN: Illegal instructions before constructor call */
    public m(n nVar) {
        D.a aVar = D.a.f13561a;
        this.f25833a = nVar;
        super(aVar);
    }

    @Override // Nj.D
    public final void handleException(p108ei.e eVar, Throwable th2) {
        v vVar = this.f25833a.f25838e;
        if (vVar != null) {
            vVar.h("RealImageLoader", 6, null, th2);
        }
    }
}

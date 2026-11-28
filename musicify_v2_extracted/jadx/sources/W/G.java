package W;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24401b;

    public /* synthetic */ G(Object obj, int i10) {
        this.f24400a = i10;
        this.f24401b = obj;
    }

    @Override // p506z0.Q
    public final void dispose() {
        Unit unit;
        switch (this.f24400a) {
            case 0:
                ((H.a) this.f24401b).f24408d = null;
                return;
            default:
                p152h.h hVar = ((p110f.a) this.f24401b).f57439a;
                if (hVar != null) {
                    hVar.b();
                    unit = Unit.f62964a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    throw new IllegalStateException("Launcher has not been initialized");
                }
                return;
        }
    }
}

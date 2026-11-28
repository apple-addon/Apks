package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2640f0 f24443a;

    public T(C2640f0 c2640f0) {
        this.f24443a = c2640f0;
    }

    @Override // p506z0.Q
    public final void dispose() {
        C2640f0 c2640f0 = this.f24443a;
        D0 d10 = c2640f0.f24496d;
        if (d10 != null) {
            d10.f24372d = false;
        }
        c2640f0.f24496d = null;
    }
}

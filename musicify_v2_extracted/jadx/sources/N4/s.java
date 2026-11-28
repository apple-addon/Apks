package N4;

import android.media.MediaRouter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s<T> extends MediaRouter.VolumeCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t.b f12891a;

    public s(t.b bVar) {
        this.f12891a = bVar;
    }

    @Override // android.media.MediaRouter.VolumeCallback
    public final void onVolumeSetRequest(MediaRouter.RouteInfo routeInfo, int i10) {
        this.f12891a.getClass();
        t.b.c cVarM = t.b.m(routeInfo);
        if (cVarM != null) {
            cVarM.f12907a.j(i10);
        }
    }

    @Override // android.media.MediaRouter.VolumeCallback
    public final void onVolumeUpdateRequest(MediaRouter.RouteInfo routeInfo, int i10) {
        this.f12891a.getClass();
        t.b.c cVarM = t.b.m(routeInfo);
        if (cVarM != null) {
            cVarM.f12907a.k(i10);
        }
    }
}

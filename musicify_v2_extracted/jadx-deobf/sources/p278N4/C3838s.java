package p278N4;

import android.media.MediaRouter;

/* JADX INFO: renamed from: N4.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3838s<T> extends MediaRouter.VolumeCallback {

    /* JADX INFO: renamed from: a */
    public final AbstractC3839t.b f13051a;

    public C3838s(AbstractC3839t.b bVar) {
        this.f13051a = bVar;
    }

    @Override // android.media.MediaRouter.VolumeCallback
    public final void onVolumeSetRequest(MediaRouter.RouteInfo routeInfo, int i10) {
        this.f13051a.getClass();
        AbstractC3839t.b.c cVarM5916m = AbstractC3839t.b.m5916m(routeInfo);
        if (cVarM5916m != null) {
            cVarM5916m.f13068a.m5907j(i10);
        }
    }

    @Override // android.media.MediaRouter.VolumeCallback
    public final void onVolumeUpdateRequest(MediaRouter.RouteInfo routeInfo, int i10) {
        this.f13051a.getClass();
        AbstractC3839t.b.c cVarM5916m = AbstractC3839t.b.m5916m(routeInfo);
        if (cVarM5916m != null) {
            cVarM5916m.f13068a.m5908k(i10);
        }
    }
}

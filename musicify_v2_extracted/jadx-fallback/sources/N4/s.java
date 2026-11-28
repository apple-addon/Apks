package N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s<T> extends android.media.MediaRouter.VolumeCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N4.t.b f12891a;

    public s(N4.t.b r1) {
            r0 = this;
            r0.<init>()
            r0.f12891a = r1
            return
    }

    @Override // android.media.MediaRouter.VolumeCallback
    public final void onVolumeSetRequest(android.media.MediaRouter.RouteInfo r1, int r2) {
            r0 = this;
            N4.t$b r0 = r0.f12891a
            r0.getClass()
            N4.t$b$c r0 = N4.t.b.m(r1)
            if (r0 == 0) goto L10
            N4.m$g r0 = r0.f12907a
            r0.j(r2)
        L10:
            return
    }

    @Override // android.media.MediaRouter.VolumeCallback
    public final void onVolumeUpdateRequest(android.media.MediaRouter.RouteInfo r1, int r2) {
            r0 = this;
            N4.t$b r0 = r0.f12891a
            r0.getClass()
            N4.t$b$c r0 = N4.t.b.m(r1)
            if (r0 == 0) goto L10
            N4.m$g r0 = r0.f12907a
            r0.k(r2)
        L10:
            return
    }
}

package N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r<T> extends android.media.MediaRouter.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N4.t.b f12890a;

    public r(N4.t.b r1) {
            r0 = this;
            r0.<init>()
            r0.f12890a = r1
            return
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(android.media.MediaRouter r1, android.media.MediaRouter.RouteInfo r2) {
            r0 = this;
            N4.t$b r0 = r0.f12890a
            boolean r1 = r0.h(r2)
            if (r1 == 0) goto Lb
            r0.r()
        Lb:
            return
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(android.media.MediaRouter r3, android.media.MediaRouter.RouteInfo r4) {
            r2 = this;
            N4.t$b r2 = r2.f12890a
            r2.getClass()
            N4.t$b$c r3 = N4.t.b.m(r4)
            if (r3 != 0) goto L32
            int r3 = r2.i(r4)
            if (r3 < 0) goto L32
            java.util.ArrayList<N4.t$b$b> r4 = r2.f12897Q
            java.lang.Object r3 = r4.get(r3)
            N4.t$b$b r3 = (N4.t.b.C0124b) r3
            N4.g$a r4 = new N4.g$a
            java.lang.String r0 = r3.f12905b
            android.media.MediaRouter$RouteInfo r1 = r3.f12904a
            java.lang.String r1 = r2.l(r1)
            r4.<init>(r0, r1)
            r2.n(r3, r4)
            N4.g r4 = r4.c()
            r3.f12906c = r4
            r2.r()
        L32:
            return
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(android.media.MediaRouter r1, android.media.MediaRouter.RouteInfo r2, android.media.MediaRouter.RouteGroup r3, int r4) {
            r0 = this;
            N4.t$b r0 = r0.f12890a
            r0.getClass()
            return
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(android.media.MediaRouter r6, android.media.MediaRouter.RouteInfo r7) {
            r5 = this;
            N4.t$b r5 = r5.f12890a
            int r6 = r5.i(r7)
            if (r6 < 0) goto L83
            java.util.ArrayList<N4.t$b$b> r0 = r5.f12897Q
            java.lang.Object r6 = r0.get(r6)
            N4.t$b$b r6 = (N4.t.b.C0124b) r6
            android.view.Display r7 = r7.getPresentationDisplay()
            r0 = -1
            if (r7 == 0) goto L1c
            int r7 = r7.getDisplayId()
            goto L1d
        L1c:
            r7 = r0
        L1d:
            N4.g r1 = r6.f12906c
            android.os.Bundle r1 = r1.f12787a
            java.lang.String r2 = "presentationDisplayId"
            int r0 = r1.getInt(r2, r0)
            if (r7 == r0) goto L83
            N4.g r0 = r6.f12906c
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            if (r0 == 0) goto L7b
            android.os.Bundle r1 = new android.os.Bundle
            android.os.Bundle r3 = r0.f12787a
            r1.<init>(r3)
            java.util.ArrayList r3 = r0.c()
            java.util.ArrayList r4 = r0.b()
            java.util.HashSet r0 = r0.a()
            r1.putInt(r2, r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r4)
            java.lang.String r2 = "controlFilters"
            r1.putParcelableArrayList(r2, r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r3)
            java.lang.String r2 = "groupMemberIds"
            r1.putStringArrayList(r2, r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r0)
            java.lang.String r0 = "allowedPackages"
            r1.putStringArrayList(r0, r7)
            N4.g r7 = new N4.g
            r7.<init>(r1)
            r6.f12906c = r7
            r5.r()
            return
        L7b:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "descriptor must not be null"
            r5.<init>(r6)
            throw r5
        L83:
            return
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(android.media.MediaRouter r1, android.media.MediaRouter.RouteInfo r2) {
            r0 = this;
            N4.t$b r0 = r0.f12890a
            r0.getClass()
            N4.t$b$c r1 = N4.t.b.m(r2)
            if (r1 != 0) goto L19
            int r1 = r0.i(r2)
            if (r1 < 0) goto L19
            java.util.ArrayList<N4.t$b$b> r2 = r0.f12897Q
            r2.remove(r1)
            r0.r()
        L19:
            return
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(android.media.MediaRouter r2, int r3, android.media.MediaRouter.RouteInfo r4) {
            r1 = this;
            N4.t$b r1 = r1.f12890a
            android.media.MediaRouter r2 = r1.f12900k
            r3 = 8388611(0x800003, float:1.1754948E-38)
            android.media.MediaRouter$RouteInfo r2 = r2.getSelectedRoute(r3)
            if (r4 == r2) goto Le
            goto L5d
        Le:
            N4.t$b$c r2 = N4.t.b.m(r4)
            r3 = 0
            if (r2 == 0) goto L1b
            N4.m$g r1 = r2.f12907a
            r1.l(r3)
            return
        L1b:
            int r2 = r1.i(r4)
            if (r2 < 0) goto L5d
            java.util.ArrayList<N4.t$b$b> r4 = r1.f12897Q
            java.lang.Object r2 = r4.get(r2)
            N4.t$b$b r2 = (N4.t.b.C0124b) r2
            java.lang.String r2 = r2.f12905b
            N4.a r1 = r1.f12899j
            N4.a$b r4 = r1.f12717a
            r0 = 262(0x106, float:3.67E-43)
            r4.removeMessages(r0)
            N4.t$a r4 = r1.f12735t
            N4.m$f r1 = r1.d(r4)
            if (r1 == 0) goto L5d
            java.util.ArrayList r1 = r1.f12847b
            java.util.Iterator r1 = r1.iterator()
        L42:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L57
            java.lang.Object r4 = r1.next()
            N4.m$g r4 = (N4.m.g) r4
            java.lang.String r0 = r4.f12852b
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L42
            goto L58
        L57:
            r4 = 0
        L58:
            if (r4 == 0) goto L5d
            r4.l(r3)
        L5d:
            return
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUngrouped(android.media.MediaRouter r1, android.media.MediaRouter.RouteInfo r2, android.media.MediaRouter.RouteGroup r3) {
            r0 = this;
            N4.t$b r0 = r0.f12890a
            r0.getClass()
            return
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUnselected(android.media.MediaRouter r1, int r2, android.media.MediaRouter.RouteInfo r3) {
            r0 = this;
            N4.t$b r0 = r0.f12890a
            r0.getClass()
            return
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteVolumeChanged(android.media.MediaRouter r6, android.media.MediaRouter.RouteInfo r7) {
            r5 = this;
            N4.t$b r5 = r5.f12890a
            r5.getClass()
            N4.t$b$c r6 = N4.t.b.m(r7)
            if (r6 != 0) goto L83
            int r6 = r5.i(r7)
            if (r6 < 0) goto L83
            java.util.ArrayList<N4.t$b$b> r0 = r5.f12897Q
            java.lang.Object r6 = r0.get(r6)
            N4.t$b$b r6 = (N4.t.b.C0124b) r6
            int r7 = r7.getVolume()
            N4.g r0 = r6.f12906c
            android.os.Bundle r0 = r0.f12787a
            java.lang.String r1 = "volume"
            int r0 = r0.getInt(r1)
            if (r7 == r0) goto L83
            N4.g r0 = r6.f12906c
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            if (r0 == 0) goto L7b
            android.os.Bundle r2 = new android.os.Bundle
            android.os.Bundle r3 = r0.f12787a
            r2.<init>(r3)
            java.util.ArrayList r3 = r0.c()
            java.util.ArrayList r4 = r0.b()
            java.util.HashSet r0 = r0.a()
            r2.putInt(r1, r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r4)
            java.lang.String r1 = "controlFilters"
            r2.putParcelableArrayList(r1, r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r3)
            java.lang.String r1 = "groupMemberIds"
            r2.putStringArrayList(r1, r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r0)
            java.lang.String r0 = "allowedPackages"
            r2.putStringArrayList(r0, r7)
            N4.g r7 = new N4.g
            r7.<init>(r2)
            r6.f12906c = r7
            r5.r()
            return
        L7b:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "descriptor must not be null"
            r5.<init>(r6)
            throw r5
        L83:
            return
    }
}

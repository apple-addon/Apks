package N4;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r<T> extends MediaRouter.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t.b f12890a;

    public r(t.b bVar) {
        this.f12890a = bVar;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        t.b bVar = this.f12890a;
        if (bVar.h(routeInfo)) {
            bVar.r();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i10;
        t.b bVar = this.f12890a;
        bVar.getClass();
        if (t.b.m(routeInfo) != null || (i10 = bVar.i(routeInfo)) < 0) {
            return;
        }
        t.b.C0124b c0124b = bVar.f12897Q.get(i10);
        g.a aVar = new g.a(c0124b.f12905b, bVar.l(c0124b.f12904a));
        bVar.n(c0124b, aVar);
        c0124b.f12906c = aVar.c();
        bVar.r();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i10) {
        this.f12890a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        t.b bVar = this.f12890a;
        int i10 = bVar.i(routeInfo);
        if (i10 >= 0) {
            t.b.C0124b c0124b = bVar.f12897Q.get(i10);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != c0124b.f12906c.f12787a.getInt("presentationDisplayId", -1)) {
                g gVar = c0124b.f12906c;
                new ArrayList();
                new ArrayList();
                new HashSet();
                if (gVar == null) {
                    throw new IllegalArgumentException("descriptor must not be null");
                }
                Bundle bundle = new Bundle(gVar.f12787a);
                ArrayList arrayListC = gVar.c();
                ArrayList arrayListB = gVar.b();
                HashSet hashSetA = gVar.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(arrayListB));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(arrayListC));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(hashSetA));
                c0124b.f12906c = new g(bundle);
                bVar.r();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i10;
        t.b bVar = this.f12890a;
        bVar.getClass();
        if (t.b.m(routeInfo) != null || (i10 = bVar.i(routeInfo)) < 0) {
            return;
        }
        bVar.f12897Q.remove(i10);
        bVar.r();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i10, MediaRouter.RouteInfo routeInfo) {
        m.g gVar;
        t.b bVar = this.f12890a;
        if (routeInfo != bVar.f12900k.getSelectedRoute(8388611)) {
            return;
        }
        t.b.c cVarM = t.b.m(routeInfo);
        if (cVarM != null) {
            cVarM.f12907a.l(false);
            return;
        }
        int i11 = bVar.i(routeInfo);
        if (i11 >= 0) {
            String str = bVar.f12897Q.get(i11).f12905b;
            a aVar = bVar.f12899j;
            aVar.f12717a.removeMessages(BR.isTrackActionVisible);
            m.f fVarD = aVar.d(aVar.f12735t);
            if (fVarD != null) {
                Iterator it = fVarD.f12847b.iterator();
                do {
                    if (!it.hasNext()) {
                        gVar = null;
                        break;
                    }
                    gVar = (m.g) it.next();
                } while (!gVar.f12852b.equals(str));
                if (gVar != null) {
                    gVar.l(false);
                }
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUngrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup) {
        this.f12890a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUnselected(MediaRouter mediaRouter, int i10, MediaRouter.RouteInfo routeInfo) {
        this.f12890a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteVolumeChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i10;
        t.b bVar = this.f12890a;
        bVar.getClass();
        if (t.b.m(routeInfo) != null || (i10 = bVar.i(routeInfo)) < 0) {
            return;
        }
        t.b.C0124b c0124b = bVar.f12897Q.get(i10);
        int volume = routeInfo.getVolume();
        if (volume != c0124b.f12906c.f12787a.getInt("volume")) {
            g gVar = c0124b.f12906c;
            new ArrayList();
            new ArrayList();
            new HashSet();
            if (gVar == null) {
                throw new IllegalArgumentException("descriptor must not be null");
            }
            Bundle bundle = new Bundle(gVar.f12787a);
            ArrayList arrayListC = gVar.c();
            ArrayList arrayListB = gVar.b();
            HashSet hashSetA = gVar.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(arrayListB));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(arrayListC));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(hashSetA));
            c0124b.f12906c = new g(bundle);
            bVar.r();
        }
    }
}

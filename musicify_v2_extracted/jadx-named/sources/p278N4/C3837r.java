package p278N4;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: N4.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3837r<T> extends MediaRouter.Callback {

    /* JADX INFO: renamed from: a */
    public final AbstractC3839t.b f13050a;

    public C3837r(AbstractC3839t.b bVar) {
        this.f13050a = bVar;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        AbstractC3839t.b bVar = this.f13050a;
        if (bVar.m5918h(routeInfo)) {
            bVar.m5926r();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int iM5919i;
        AbstractC3839t.b bVar = this.f13050a;
        bVar.getClass();
        if (AbstractC3839t.b.m5916m(routeInfo) != null || (iM5919i = bVar.m5919i(routeInfo)) < 0) {
            return;
        }
        AbstractC3839t.b.C25986b c25986b = bVar.f13057Q.get(iM5919i);
        C3826g.a aVar = new C3826g.a(c25986b.f13066b, bVar.m5922l(c25986b.f13065a));
        bVar.mo5915n(c25986b, aVar);
        c25986b.f13067c = aVar.m5860c();
        bVar.m5926r();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i10) {
        this.f13050a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        AbstractC3839t.b bVar = this.f13050a;
        int iM5919i = bVar.m5919i(routeInfo);
        if (iM5919i >= 0) {
            AbstractC3839t.b.C25986b c25986b = bVar.f13057Q.get(iM5919i);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != c25986b.f13067c.f12945a.getInt("presentationDisplayId", -1)) {
                C3826g c3826g = c25986b.f13067c;
                new ArrayList();
                new ArrayList();
                new HashSet();
                if (c3826g == null) {
                    throw new IllegalArgumentException("descriptor must not be null");
                }
                Bundle bundle = new Bundle(c3826g.f12945a);
                ArrayList arrayListM5855c = c3826g.m5855c();
                ArrayList arrayListM5854b = c3826g.m5854b();
                HashSet hashSetM5853a = c3826g.m5853a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(arrayListM5854b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(arrayListM5855c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(hashSetM5853a));
                c25986b.f13067c = new C3826g(bundle);
                bVar.m5926r();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int iM5919i;
        AbstractC3839t.b bVar = this.f13050a;
        bVar.getClass();
        if (AbstractC3839t.b.m5916m(routeInfo) != null || (iM5919i = bVar.m5919i(routeInfo)) < 0) {
            return;
        }
        bVar.f13057Q.remove(iM5919i);
        bVar.m5926r();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i10, MediaRouter.RouteInfo routeInfo) {
        C3832m.g gVar;
        AbstractC3839t.b bVar = this.f13050a;
        if (routeInfo != bVar.f13060k.getSelectedRoute(8388611)) {
            return;
        }
        AbstractC3839t.b.c cVarM5916m = AbstractC3839t.b.m5916m(routeInfo);
        if (cVarM5916m != null) {
            cVarM5916m.f13068a.m5909l(false);
            return;
        }
        int iM5919i = bVar.m5919i(routeInfo);
        if (iM5919i >= 0) {
            String str = bVar.f13057Q.get(iM5919i).f13066b;
            C3820a c3820a = bVar.f13059j;
            c3820a.f12871a.removeMessages(C13449BR.isTrackActionVisible);
            C3832m.f fVarM5820d = c3820a.m5820d(c3820a.f12890t);
            if (fVarM5820d != null) {
                Iterator it = fVarM5820d.f13006b.iterator();
                do {
                    if (!it.hasNext()) {
                        gVar = null;
                        break;
                    }
                    gVar = (C3832m.g) it.next();
                } while (!gVar.f13011b.equals(str));
                if (gVar != null) {
                    gVar.m5909l(false);
                }
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUngrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup) {
        this.f13050a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUnselected(MediaRouter mediaRouter, int i10, MediaRouter.RouteInfo routeInfo) {
        this.f13050a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteVolumeChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int iM5919i;
        AbstractC3839t.b bVar = this.f13050a;
        bVar.getClass();
        if (AbstractC3839t.b.m5916m(routeInfo) != null || (iM5919i = bVar.m5919i(routeInfo)) < 0) {
            return;
        }
        AbstractC3839t.b.C25986b c25986b = bVar.f13057Q.get(iM5919i);
        int volume = routeInfo.getVolume();
        if (volume != c25986b.f13067c.f12945a.getInt("volume")) {
            C3826g c3826g = c25986b.f13067c;
            new ArrayList();
            new ArrayList();
            new HashSet();
            if (c3826g == null) {
                throw new IllegalArgumentException("descriptor must not be null");
            }
            Bundle bundle = new Bundle(c3826g.f12945a);
            ArrayList arrayListM5855c = c3826g.m5855c();
            ArrayList arrayListM5854b = c3826g.m5854b();
            HashSet hashSetM5853a = c3826g.m5853a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(arrayListM5854b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(arrayListM5855c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(hashSetM5853a));
            c25986b.f13067c = new C3826g(bundle);
            bVar.m5926r();
        }
    }
}

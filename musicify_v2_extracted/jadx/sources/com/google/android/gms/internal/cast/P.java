package com.google.android.gms.internal.cast;

import android.os.RemoteException;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
import java.util.Collections;
import p060ce.C3210j;
import p146ge.C4993b;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P extends N4.m.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4993b f52963d = new C4993b("MediaRouterCallback", null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O f52964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z f52965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4377d0 f52966c;

    public P(O o10, Z z10, C4377d0 c4377d0) {
        C5538m.h(o10);
        this.f52964a = o10;
        this.f52965b = z10;
        this.f52966c = c4377d0;
    }

    public final void a(N4.m mVar) {
        C4377d0 c4377d0 = this.f52966c;
        if (c4377d0 != null && c4377d0.f53106f && c4377d0.f53101a.f37242Q) {
            C3210j c3210j = c4377d0.f53107g;
            if ((c3210j != null ? c3210j.c() : null) == null) {
                mVar.getClass();
                N4.m.k(null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            mVar.getClass();
            for (N4.m.g gVar : N4.m.f()) {
                if (CastDevice.a0(gVar.f12868s) != null) {
                    arrayList.add(new N4.y.c(new N4.y.c.a(gVar.f12853c)));
                }
            }
            C4377d0.f53100j.a("updateRouteListingPreference with %d available routes", Integer.valueOf(arrayList.size()));
            N4.y.b bVar = new N4.y.b();
            bVar.f12966a = Collections.EMPTY_LIST;
            bVar.f12967b = true;
            bVar.f12966a = Collections.unmodifiableList(new ArrayList(arrayList));
            N4.m.k(new N4.y(bVar));
        }
    }

    @Override // N4.m.a
    public final void onRouteAdded(N4.m mVar, N4.m.g gVar) {
        try {
            this.f52964a.D0(gVar.f12853c, gVar.f12868s);
        } catch (RemoteException unused) {
            f52963d.b("Unable to call %s on %s.", "onRouteAdded", O.class.getSimpleName());
        }
        a(mVar);
    }

    @Override // N4.m.a
    public final void onRouteChanged(N4.m mVar, N4.m.g gVar) {
        if (gVar.g()) {
            try {
                this.f52964a.s0(gVar.f12853c, gVar.f12868s);
            } catch (RemoteException unused) {
                f52963d.b("Unable to call %s on %s.", "onRouteChanged", O.class.getSimpleName());
            }
            a(mVar);
        }
    }

    @Override // N4.m.a
    public final void onRouteConnected(N4.m mVar, N4.m.g gVar, N4.m.g gVar2) {
        int i10 = gVar.l;
        C4993b c4993b = f52963d;
        String str = gVar.f12853c;
        if (i10 != 1) {
            c4993b.c("ignore onRouteConnected for non-remote connected routeId: %s", str);
            return;
        }
        c4993b.c("onRouteConnected with connectedRouteId = %s", str);
        this.f52965b.l = true;
        try {
            O o10 = this.f52964a;
            if (o10.d() >= 251600000) {
                o10.V1(gVar2.f12853c, str, gVar.f12868s);
            } else {
                o10.i2(gVar2.f12853c, str, gVar.f12868s);
            }
        } catch (RemoteException unused) {
            c4993b.b("Unable to call %s on %s.", "onRouteConnected", O.class.getSimpleName());
        }
    }

    @Override // N4.m.a
    public final void onRouteDisconnected(N4.m mVar, N4.m.g gVar, N4.m.g gVar2, int i10) {
        C4993b c4993b = f52963d;
        if (gVar == null || gVar.l != 1) {
            c4993b.c("ignore onRouteDisconnected for invalid or non-remote disconnected route", new Object[0]);
            return;
        }
        String str = gVar2.f12853c;
        Integer numValueOf = Integer.valueOf(i10);
        String str2 = gVar.f12853c;
        c4993b.c("onRouteDisconnected with disconnectedRouteId = %s, requestedRouteId = %s, reason = %d", str2, str, numValueOf);
        this.f52965b.l = false;
        try {
            O o10 = this.f52964a;
            if (o10.d() < 251600000) {
                o10.s1(str2, i10, gVar.f12868s);
            } else {
                o10.L2(i10, gVar.f12868s, gVar2.f12853c, str2);
            }
        } catch (RemoteException unused) {
            c4993b.b("Unable to call %s on %s.", "onRouteDisconnected", O.class.getSimpleName());
        }
    }

    @Override // N4.m.a
    public final void onRouteRemoved(N4.m mVar, N4.m.g gVar) {
        try {
            this.f52964a.g0(gVar.f12853c, gVar.f12868s);
        } catch (RemoteException unused) {
            f52963d.b("Unable to call %s on %s.", "onRouteRemoved", O.class.getSimpleName());
        }
        a(mVar);
    }

    @Override // N4.m.a
    public final void onRouteSelected(N4.m mVar, N4.m.g gVar, int i10, N4.m.g gVar2) {
        int i11 = gVar.l;
        C4993b c4993b = f52963d;
        String str = gVar.f12853c;
        if (i11 != 1) {
            c4993b.c("ignore onRouteSelected for non-remote selected routeId: %s", str);
            return;
        }
        c4993b.c("onRouteSelected with reason = %d, routeId = %s", Integer.valueOf(i10), str);
        try {
            O o10 = this.f52964a;
            if (o10.d() >= 220400000) {
                o10.i2(gVar2.f12853c, str, gVar.f12868s);
            } else {
                o10.I(gVar2.f12853c, gVar.f12868s);
            }
        } catch (RemoteException unused) {
            c4993b.b("Unable to call %s on %s.", "onRouteSelected", O.class.getSimpleName());
        }
        a(mVar);
    }

    @Override // N4.m.a
    public final void onRouteUnselected(N4.m mVar, N4.m.g gVar, int i10) {
        int i11 = gVar.l;
        C4993b c4993b = f52963d;
        String str = gVar.f12853c;
        if (i11 != 1) {
            c4993b.c("ignore onRouteUnselected for non-remote routeId: %s", str);
            return;
        }
        c4993b.c("onRouteUnselected with reason = %d, routeId = %s", Integer.valueOf(i10), str);
        try {
            this.f52964a.s1(str, i10, gVar.f12868s);
        } catch (RemoteException unused) {
            c4993b.b("Unable to call %s on %s.", "onRouteUnselected", O.class.getSimpleName());
        }
        a(mVar);
    }
}

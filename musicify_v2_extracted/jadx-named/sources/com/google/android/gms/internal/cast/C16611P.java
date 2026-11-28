package com.google.android.gms.internal.cast;

import android.os.RemoteException;
import com.google.android.gms.cast.CastDevice;
import ge.C18732b;
import java.util.ArrayList;
import java.util.Collections;
import ne.C20856m;
import p278N4.C3832m;
import p278N4.C3844y;
import p582ce.C10317j;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16611P extends C3832m.a {

    /* JADX INFO: renamed from: d */
    public static final C18732b f54399d = new C18732b("MediaRouterCallback", null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC16603O f54400a;

    /* JADX INFO: renamed from: b */
    public final BinderC16690Z f54401b;

    /* JADX INFO: renamed from: c */
    public final C16726d0 f54402c;

    public C16611P(InterfaceC16603O interfaceC16603O, BinderC16690Z binderC16690Z, C16726d0 c16726d0) {
        C20856m.m27427h(interfaceC16603O);
        this.f54400a = interfaceC16603O;
        this.f54401b = binderC16690Z;
        this.f54402c = c16726d0;
    }

    /* JADX INFO: renamed from: a */
    public final void m20449a(C3832m c3832m) {
        C16726d0 c16726d0 = this.f54402c;
        if (c16726d0 != null && c16726d0.f54545f && c16726d0.f54540a.f37822Q) {
            C10317j c10317j = c16726d0.f54546g;
            if ((c10317j != null ? c10317j.m14804c() : null) == null) {
                c3832m.getClass();
                C3832m.m5886k(null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            c3832m.getClass();
            for (C3832m.g gVar : C3832m.m5882f()) {
                if (CastDevice.m20333a0(gVar.f13028s) != null) {
                    arrayList.add(new C3844y.c(new C3844y.c.a(gVar.f13012c)));
                }
            }
            C16726d0.f54539j.m24856a("updateRouteListingPreference with %d available routes", Integer.valueOf(arrayList.size()));
            C3844y.b bVar = new C3844y.b();
            bVar.f13129a = Collections.EMPTY_LIST;
            bVar.f13130b = true;
            bVar.f13129a = Collections.unmodifiableList(new ArrayList(arrayList));
            C3832m.m5886k(new C3844y(bVar));
        }
    }

    @Override // p278N4.C3832m.a
    public final void onRouteAdded(C3832m c3832m, C3832m.g gVar) {
        try {
            this.f54400a.mo20437D0(gVar.f13012c, gVar.f13028s);
        } catch (RemoteException unused) {
            f54399d.m24857b("Unable to call %s on %s.", "onRouteAdded", InterfaceC16603O.class.getSimpleName());
        }
        m20449a(c3832m);
    }

    @Override // p278N4.C3832m.a
    public final void onRouteChanged(C3832m c3832m, C3832m.g gVar) {
        if (gVar.m5904g()) {
            try {
                this.f54400a.mo20444s0(gVar.f13012c, gVar.f13028s);
            } catch (RemoteException unused) {
                f54399d.m24857b("Unable to call %s on %s.", "onRouteChanged", InterfaceC16603O.class.getSimpleName());
            }
            m20449a(c3832m);
        }
    }

    @Override // p278N4.C3832m.a
    public final void onRouteConnected(C3832m c3832m, C3832m.g gVar, C3832m.g gVar2) {
        int i10 = gVar.f13021l;
        C18732b c18732b = f54399d;
        String str = gVar.f13012c;
        if (i10 != 1) {
            c18732b.m24858c("ignore onRouteConnected for non-remote connected routeId: %s", str);
            return;
        }
        c18732b.m24858c("onRouteConnected with connectedRouteId = %s", str);
        this.f54401b.f54480l = true;
        try {
            InterfaceC16603O interfaceC16603O = this.f54400a;
            if (interfaceC16603O.mo20441d() >= 251600000) {
                interfaceC16603O.mo20440V1(gVar2.f13012c, str, gVar.f13028s);
            } else {
                interfaceC16603O.mo20443i2(gVar2.f13012c, str, gVar.f13028s);
            }
        } catch (RemoteException unused) {
            c18732b.m24857b("Unable to call %s on %s.", "onRouteConnected", InterfaceC16603O.class.getSimpleName());
        }
    }

    @Override // p278N4.C3832m.a
    public final void onRouteDisconnected(C3832m c3832m, C3832m.g gVar, C3832m.g gVar2, int i10) {
        C18732b c18732b = f54399d;
        if (gVar == null || gVar.f13021l != 1) {
            c18732b.m24858c("ignore onRouteDisconnected for invalid or non-remote disconnected route", new Object[0]);
            return;
        }
        String str = gVar2.f13012c;
        Integer numValueOf = Integer.valueOf(i10);
        String str2 = gVar.f13012c;
        c18732b.m24858c("onRouteDisconnected with disconnectedRouteId = %s, requestedRouteId = %s, reason = %d", str2, str, numValueOf);
        this.f54401b.f54480l = false;
        try {
            InterfaceC16603O interfaceC16603O = this.f54400a;
            if (interfaceC16603O.mo20441d() < 251600000) {
                interfaceC16603O.mo20445s1(str2, i10, gVar.f13028s);
            } else {
                interfaceC16603O.mo20439L2(i10, gVar.f13028s, gVar2.f13012c, str2);
            }
        } catch (RemoteException unused) {
            c18732b.m24857b("Unable to call %s on %s.", "onRouteDisconnected", InterfaceC16603O.class.getSimpleName());
        }
    }

    @Override // p278N4.C3832m.a
    public final void onRouteRemoved(C3832m c3832m, C3832m.g gVar) {
        try {
            this.f54400a.mo20442g0(gVar.f13012c, gVar.f13028s);
        } catch (RemoteException unused) {
            f54399d.m24857b("Unable to call %s on %s.", "onRouteRemoved", InterfaceC16603O.class.getSimpleName());
        }
        m20449a(c3832m);
    }

    @Override // p278N4.C3832m.a
    public final void onRouteSelected(C3832m c3832m, C3832m.g gVar, int i10, C3832m.g gVar2) {
        int i11 = gVar.f13021l;
        C18732b c18732b = f54399d;
        String str = gVar.f13012c;
        if (i11 != 1) {
            c18732b.m24858c("ignore onRouteSelected for non-remote selected routeId: %s", str);
            return;
        }
        c18732b.m24858c("onRouteSelected with reason = %d, routeId = %s", Integer.valueOf(i10), str);
        try {
            InterfaceC16603O interfaceC16603O = this.f54400a;
            if (interfaceC16603O.mo20441d() >= 220400000) {
                interfaceC16603O.mo20443i2(gVar2.f13012c, str, gVar.f13028s);
            } else {
                interfaceC16603O.mo20438I(gVar2.f13012c, gVar.f13028s);
            }
        } catch (RemoteException unused) {
            c18732b.m24857b("Unable to call %s on %s.", "onRouteSelected", InterfaceC16603O.class.getSimpleName());
        }
        m20449a(c3832m);
    }

    @Override // p278N4.C3832m.a
    public final void onRouteUnselected(C3832m c3832m, C3832m.g gVar, int i10) {
        int i11 = gVar.f13021l;
        C18732b c18732b = f54399d;
        String str = gVar.f13012c;
        if (i11 != 1) {
            c18732b.m24858c("ignore onRouteUnselected for non-remote routeId: %s", str);
            return;
        }
        c18732b.m24858c("onRouteUnselected with reason = %d, routeId = %s", Integer.valueOf(i10), str);
        try {
            this.f54400a.mo20445s1(str, i10, gVar.f13028s);
        } catch (RemoteException unused) {
            c18732b.m24857b("Unable to call %s on %s.", "onRouteUnselected", InterfaceC16603O.class.getSimpleName());
        }
        m20449a(c3832m);
    }
}

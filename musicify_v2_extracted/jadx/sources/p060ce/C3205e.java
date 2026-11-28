package p060ce;

import E1.S;
import Ei.N;
import Ve.k;
import Ve.l;
import android.content.Context;
import android.media.AudioManager;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.C4462n5;
import com.google.android.gms.internal.cast.C4498s2;
import com.google.android.gms.internal.cast.G;
import com.google.android.gms.internal.cast.L;
import com.google.android.gms.internal.cast.Z;
import com.google.android.gms.internal.measurement.C4625j2;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import p038be.A;
import p038be.C3115d;
import p038be.C3116e;
import p038be.Q;
import p082de.C4922a;
import p082de.C4928g;
import p082de.C4929h;
import p104ee.r;
import p146ge.C4993b;
import p146ge.C5001j;
import p146ge.K;
import p146ge.q;
import p206je.C5157d;
import p227ke.b;
import p227ke.c;
import p245le.AbstractC5411p;
import p245le.C5403h;
import p245le.C5404i;
import p245le.C5408m;
import p245le.InterfaceC5409n;
import p283ne.C5538m;
import p441ve.a;

/* JADX INFO: renamed from: ce.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3205e extends AbstractC3209i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C4993b f37257n = new C4993b("CastSession", null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f37258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f37259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC3221v f37260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3203c f37261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Z f37262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r f37263h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Q f37264i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C4929h f37265j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CastDevice f37266k;
    public C3116e.a l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C4462n5 f37267m;

    public C3205e(Context context, String str, String str2, C3203c c3203c, Z z10, r rVar) {
        a aVarE;
        super(context, str, str2);
        this.f37259d = new HashSet();
        this.f37258c = context.getApplicationContext();
        this.f37261f = c3203c;
        this.f37262g = z10;
        this.f37263h = rVar;
        D d10 = this.f37270a;
        InterfaceC3221v interfaceC3221vZ1 = null;
        if (d10 != null) {
            try {
                aVarE = d10.e();
            } catch (RemoteException unused) {
                AbstractC3209i.f37269b.b("Unable to call %s on %s.", "getWrappedObject", D.class.getSimpleName());
                aVarE = null;
            }
        } else {
            aVarE = null;
        }
        V v9 = new V(this);
        C4993b c4993b = G.f52907a;
        if (aVarE != null) {
            try {
                interfaceC3221vZ1 = G.a(context).Z1(c3203c, aVarE, v9);
            } catch (RemoteException | C3206f unused2) {
                G.f52907a.b("Unable to call %s on %s.", "newCastSessionImpl", L.class.getSimpleName());
            }
        }
        this.f37260e = interfaceC3221vZ1;
    }

    @Override // p060ce.AbstractC3209i
    public final void a(boolean z10) {
        InterfaceC3221v interfaceC3221v = this.f37260e;
        if (interfaceC3221v != null) {
            try {
                interfaceC3221v.s2(z10);
            } catch (RemoteException unused) {
                f37257n.b("Unable to call %s on %s.", "disconnectFromDevice", InterfaceC3221v.class.getSimpleName());
            }
            D d10 = this.f37270a;
            if (d10 == null) {
                return;
            }
            try {
                d10.i3(0);
            } catch (RemoteException unused2) {
                AbstractC3209i.f37269b.b("Unable to call %s on %s.", "notifySessionEnded", D.class.getSimpleName());
            }
        }
    }

    @Override // p060ce.AbstractC3209i
    public final long b() {
        C5538m.d("Must be called from the main thread.");
        C4929h c4929h = this.f37265j;
        if (c4929h == null) {
            return 0L;
        }
        return c4929h.i() - this.f37265j.b();
    }

    @Override // p060ce.AbstractC3209i
    public final void d(Bundle bundle) {
        this.f37266k = CastDevice.a0(bundle);
    }

    @Override // p060ce.AbstractC3209i
    public final void e(Bundle bundle) {
        this.f37266k = CastDevice.a0(bundle);
    }

    @Override // p060ce.AbstractC3209i
    public final void f(Bundle bundle) {
        q(bundle);
    }

    @Override // p060ce.AbstractC3209i
    public final void g(Bundle bundle) {
        q(bundle);
    }

    @Override // p060ce.AbstractC3209i
    public final void h(Bundle bundle) {
        CastDevice castDevice;
        CastDevice castDevice2;
        CastDevice castDeviceA0 = CastDevice.a0(bundle);
        if (castDeviceA0 == null || castDeviceA0.equals(this.f37266k)) {
            return;
        }
        String str = castDeviceA0.f52752d;
        boolean z10 = false;
        if (!TextUtils.isEmpty(str) && ((castDevice2 = this.f37266k) == null || !TextUtils.equals(castDevice2.f52752d, str))) {
            z10 = true;
        }
        this.f37266k = castDeviceA0;
        f37257n.a("update to device (%s) with name %s", castDeviceA0, true != z10 ? "unchanged" : "changed");
        if (!z10 || (castDevice = this.f37266k) == null) {
            return;
        }
        r rVar = this.f37263h;
        if (rVar != null) {
            r.f57290v.c("update Cast device to %s", castDevice);
            rVar.f57304o = castDevice;
            rVar.b();
        }
        Iterator it = new HashSet(this.f37259d).iterator();
        while (it.hasNext()) {
            ((C3116e.c) it.next()).onDeviceNameChanged();
        }
        C4462n5 c4462n5 = this.f37267m;
        if (c4462n5 != null) {
            c4462n5.f53215a.b().f53084u++;
        }
    }

    public final CastDevice j() {
        C5538m.d("Must be called from the main thread.");
        return this.f37266k;
    }

    public final C4929h k() {
        C5538m.d("Must be called from the main thread.");
        return this.f37265j;
    }

    public final double l() throws IllegalStateException {
        C5538m.d("Must be called from the main thread.");
        Q q2 = this.f37264i;
        if (q2 == null || !q2.j()) {
            return 0.0d;
        }
        q2.i();
        return q2.w;
    }

    public final void m(C3116e.c cVar) {
        C5538m.d("Must be called from the main thread.");
        if (cVar != null) {
            this.f37259d.remove(cVar);
        }
    }

    public final void n(final double d10) throws IOException {
        C5538m.d("Must be called from the main thread.");
        final Q q2 = this.f37264i;
        if (q2 == null || !q2.j()) {
            return;
        }
        if (Double.isInfinite(d10) || Double.isNaN(d10)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(d10).length() + 17);
            sb2.append("Volume cannot be ");
            sb2.append(d10);
            throw new IllegalArgumentException(sb2.toString());
        }
        AbstractC5411p.a aVarA = AbstractC5411p.a();
        aVarA.f64446a = new InterfaceC5409n() { // from class: be.H
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p245le.InterfaceC5409n
            public final void accept(Object obj, Object obj2) throws RemoteException {
                Q q10 = q2;
                q10.getClass();
                C5001j c5001j = (C5001j) ((K) obj).z();
                double d11 = q10.w;
                boolean z10 = q10.f35949x;
                c cVarA = C4498s2.a();
                Parcel parcelS = c5001j.s();
                parcelS.writeDouble(d10);
                parcelS.writeDouble(d11);
                int i10 = C4369c0.f53090a;
                parcelS.writeInt(z10 ? 1 : 0);
                C4369c0.b(parcelS, cVarA);
                c5001j.M3(parcelS, 7);
                ((l) obj2).b(null);
            }
        };
        aVarA.f64449d = 8411;
        q2.d(1, aVarA.a());
    }

    public final void o(String str, k kVar) {
        C4993b c4993b = f37257n;
        InterfaceC3221v interfaceC3221v = this.f37260e;
        if (interfaceC3221v == null) {
            return;
        }
        try {
            if (kVar.o()) {
                C3116e.a aVar = (C3116e.a) kVar.k();
                this.l = aVar;
                if (aVar.d() != null && aVar.d().a0()) {
                    c4993b.a("%s() -> success result", str);
                    C4929h c4929h = new C4929h(new q());
                    this.f37265j = c4929h;
                    c4929h.w(this.f37264i);
                    this.f37265j.t(new U(this));
                    this.f37265j.x();
                    this.f37263h.a(this.f37265j, j());
                    C3115d c3115dL = aVar.L();
                    C5538m.h(c3115dL);
                    String strR = aVar.r();
                    String strF = aVar.f();
                    C5538m.h(strF);
                    interfaceC3221v.h1(c3115dL, strR, strF, aVar.n());
                    return;
                }
                if (aVar.d() != null) {
                    c4993b.a("%s() -> failure result", str);
                    interfaceC3221v.q(aVar.d().f52827a);
                    return;
                }
            } else {
                Exception excJ = kVar.j();
                if (excJ instanceof b) {
                    interfaceC3221v.q(((b) excJ).f62858a.f52827a);
                    return;
                }
            }
            interfaceC3221v.q(2476);
        } catch (RemoteException unused) {
            c4993b.b("Unable to call %s on %s.", "methods", InterfaceC3221v.class.getSimpleName());
        }
    }

    public final void p(int i10) {
        r rVar = this.f37263h;
        if (rVar.f57306q) {
            rVar.f57306q = false;
            C4929h c4929h = rVar.f57303n;
            if (c4929h != null) {
                p104ee.q qVar = rVar.f57302m;
                C5538m.d("Must be called from the main thread.");
                if (qVar != null) {
                    c4929h.f56840j.remove(qVar);
                }
            }
            AudioManager audioManager = (AudioManager) rVar.f57291a.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            if (audioManager != null) {
                audioManager.abandonAudioFocus(null);
            }
            rVar.f57293c.j1(null);
            p104ee.b bVar = rVar.f57298h;
            if (bVar != null) {
                bVar.b();
                bVar.f57250e = null;
            }
            p104ee.b bVar2 = rVar.f57299i;
            if (bVar2 != null) {
                bVar2.b();
                bVar2.f57250e = null;
            }
            MediaSessionCompat mediaSessionCompat = rVar.f57305p;
            if (mediaSessionCompat != null) {
                mediaSessionCompat.c(null, null);
                rVar.f57305p.d(new MediaMetadataCompat(new Bundle()));
                rVar.d(0, null);
            }
            MediaSessionCompat mediaSessionCompat2 = rVar.f57305p;
            if (mediaSessionCompat2 != null) {
                mediaSessionCompat2.b(false);
                MediaSessionCompat.f fVar = rVar.f57305p.f29221a;
                fVar.f29240d = true;
                fVar.f29241e.kill();
                MediaSession mediaSession = fVar.f29237a;
                mediaSession.setCallback(null);
                mediaSession.release();
                rVar.f57305p = null;
            }
            rVar.f57303n = null;
            rVar.f57304o = null;
            rVar.h();
            if (i10 == 0) {
                rVar.j();
            }
        }
        Q q2 = this.f37264i;
        if (q2 != null) {
            AbstractC5411p.a aVarA = AbstractC5411p.a();
            aVarA.f64446a = C4625j2.f53785c;
            aVarA.f64449d = 8403;
            q2.d(1, aVarA.a());
            q2.h();
            C5403h.a aVar = C5404i.a(q2.f62873g, q2.l, "castDeviceControllerListenerKey").f64425c;
            C5538m.i(aVar, "Key must not be null");
            q2.c(aVar, 8415);
            this.f37264i = null;
        }
        this.f37266k = null;
        C4929h c4929h2 = this.f37265j;
        if (c4929h2 != null) {
            c4929h2.w(null);
            this.f37265j = null;
        }
    }

    public final void q(Bundle bundle) {
        CastDevice castDeviceA0 = CastDevice.a0(bundle);
        this.f37266k = castDeviceA0;
        boolean zL = false;
        if (castDeviceA0 == null) {
            C5538m.d("Must be called from the main thread.");
            C4993b c4993b = AbstractC3209i.f37269b;
            D d10 = this.f37270a;
            if (d10 != null) {
                try {
                    zL = d10.l();
                } catch (RemoteException unused) {
                    c4993b.b("Unable to call %s on %s.", "isResuming", D.class.getSimpleName());
                }
            }
            if (zL) {
                if (d10 == null) {
                    return;
                }
                try {
                    d10.E();
                    return;
                } catch (RemoteException unused2) {
                    c4993b.b("Unable to call %s on %s.", "notifyFailedToResumeSession", D.class.getSimpleName());
                    return;
                }
            }
            if (d10 == null) {
                return;
            }
            try {
                d10.x();
                return;
            } catch (RemoteException unused3) {
                c4993b.b("Unable to call %s on %s.", "notifyFailedToStartSession", D.class.getSimpleName());
                return;
            }
        }
        Q q2 = this.f37264i;
        if (q2 != null) {
            AbstractC5411p.a aVarA = AbstractC5411p.a();
            aVarA.f64446a = C4625j2.f53785c;
            aVarA.f64449d = 8403;
            q2.d(1, aVarA.a());
            q2.h();
            C5403h.a aVar = C5404i.a(q2.f62873g, q2.l, "castDeviceControllerListenerKey").f64425c;
            C5538m.i(aVar, "Key must not be null");
            q2.c(aVar, 8415);
            this.f37264i = null;
        }
        f37257n.a("Acquiring a connection to Google Play Services for %s", this.f37266k);
        CastDevice castDevice = this.f37266k;
        C5538m.h(castDevice);
        Bundle bundle2 = new Bundle();
        C3203c c3203c = this.f37261f;
        C4922a c4922a = c3203c == null ? null : c3203c.f37249f;
        C4928g c4928g = c4922a != null ? c4922a.f56773d : null;
        boolean z10 = c4922a != null && c4922a.f56774e;
        bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", c4928g != null);
        bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z10);
        Z z11 = this.f37262g;
        bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", z11.A());
        bundle2.putBoolean("com.google.android.gms.cast.EXTRA_USE_ROUTE_CONNECTION", z11.l);
        C3116e.b.a aVar2 = new C3116e.b.a(castDevice, new W(this));
        aVar2.f35994c = bundle2;
        C3116e.b bVar = new C3116e.b(aVar2);
        int i10 = C3116e.f35987a;
        Q q10 = new Q(this.f37258c, bVar);
        q10.f35937F.add(new X(this));
        this.f37264i = q10;
        C5403h c5403hA = C5404i.a(q10.f62873g, q10.l, "castDeviceControllerListenerKey");
        C5408m.a aVar3 = new C5408m.a();
        S s10 = new S(q10);
        N n10 = N.f3418a;
        q10.f35938G = 2;
        aVar3.f64440c = c5403hA;
        aVar3.f64438a = s10;
        aVar3.f64439b = n10;
        aVar3.f64441d = new C5157d[]{A.f35895a};
        aVar3.f64442e = 8428;
        q10.b(aVar3.a());
    }
}

package p582ce;

import android.content.Context;
import android.media.AudioManager;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import be.C9953A;
import be.C9969Q;
import be.C9984d;
import be.C9986e;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.internal.cast.BinderC16690Z;
import com.google.android.gms.internal.cast.C16539G;
import com.google.android.gms.internal.cast.C16717c0;
import com.google.android.gms.internal.cast.C16821n5;
import com.google.android.gms.internal.cast.C16863s2;
import com.google.android.gms.internal.cast.InterfaceC16579L;
import com.google.android.gms.internal.measurement.C17183j2;
import de.C18120a;
import de.C18126g;
import de.C18127h;
import ee.C18281b;
import ee.C18296q;
import ee.C18297r;
import ge.C18730K;
import ge.C18732b;
import ge.C18740j;
import ge.C18747q;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import je.C19514d;
import ke.C19921b;
import ke.C19922c;
import ne.C20856m;
import p089E1.C0958S;
import p106Ei.C1118N;
import p452Ve.AbstractC7201k;
import p452Ve.C7202l;
import p750le.AbstractC20376p;
import p750le.C20366h;
import p750le.C20368i;
import p750le.C20373m;
import p750le.InterfaceC20374n;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: ce.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10312e extends AbstractC10316i {

    /* JADX INFO: renamed from: n */
    public static final C18732b f37838n = new C18732b("CastSession", null);

    /* JADX INFO: renamed from: c */
    public final Context f37839c;

    /* JADX INFO: renamed from: d */
    public final HashSet f37840d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC10329v f37841e;

    /* JADX INFO: renamed from: f */
    public final C10310c f37842f;

    /* JADX INFO: renamed from: g */
    public final BinderC16690Z f37843g;

    /* JADX INFO: renamed from: h */
    public final C18297r f37844h;

    /* JADX INFO: renamed from: i */
    public C9969Q f37845i;

    /* JADX INFO: renamed from: j */
    public C18127h f37846j;

    /* JADX INFO: renamed from: k */
    public CastDevice f37847k;

    /* JADX INFO: renamed from: l */
    public C9986e.a f37848l;

    /* JADX INFO: renamed from: m */
    public C16821n5 f37849m;

    public C10312e(Context context, String str, String str2, C10310c c10310c, BinderC16690Z binderC16690Z, C18297r c18297r) {
        InterfaceC23743a interfaceC23743aMo14765e;
        super(context, str, str2);
        this.f37840d = new HashSet();
        this.f37839c = context.getApplicationContext();
        this.f37842f = c10310c;
        this.f37843g = binderC16690Z;
        this.f37844h = c18297r;
        InterfaceC10288D interfaceC10288D = this.f37852a;
        InterfaceC10329v interfaceC10329vMo20403Z1 = null;
        if (interfaceC10288D != null) {
            try {
                interfaceC23743aMo14765e = interfaceC10288D.mo14765e();
            } catch (RemoteException unused) {
                AbstractC10316i.f37851b.m24857b("Unable to call %s on %s.", "getWrappedObject", InterfaceC10288D.class.getSimpleName());
                interfaceC23743aMo14765e = null;
            }
        } else {
            interfaceC23743aMo14765e = null;
        }
        BinderC10305V binderC10305V = new BinderC10305V(this);
        C18732b c18732b = C16539G.f54343a;
        if (interfaceC23743aMo14765e != null) {
            try {
                interfaceC10329vMo20403Z1 = C16539G.m20387a(context).mo20403Z1(c10310c, interfaceC23743aMo14765e, binderC10305V);
            } catch (RemoteException | C10313f unused2) {
                C16539G.f54343a.m24857b("Unable to call %s on %s.", "newCastSessionImpl", InterfaceC16579L.class.getSimpleName());
            }
        }
        this.f37841e = interfaceC10329vMo20403Z1;
    }

    @Override // p582ce.AbstractC10316i
    /* JADX INFO: renamed from: a */
    public final void mo14785a(boolean z10) {
        InterfaceC10329v interfaceC10329v = this.f37841e;
        if (interfaceC10329v != null) {
            try {
                interfaceC10329v.mo14818s2(z10);
            } catch (RemoteException unused) {
                f37838n.m24857b("Unable to call %s on %s.", "disconnectFromDevice", InterfaceC10329v.class.getSimpleName());
            }
            InterfaceC10288D interfaceC10288D = this.f37852a;
            if (interfaceC10288D == null) {
                return;
            }
            try {
                interfaceC10288D.mo14767i3(0);
            } catch (RemoteException unused2) {
                AbstractC10316i.f37851b.m24857b("Unable to call %s on %s.", "notifySessionEnded", InterfaceC10288D.class.getSimpleName());
            }
        }
    }

    @Override // p582ce.AbstractC10316i
    /* JADX INFO: renamed from: b */
    public final long mo14786b() {
        C20856m.m27423d("Must be called from the main thread.");
        C18127h c18127h = this.f37846j;
        if (c18127h == null) {
            return 0L;
        }
        return c18127h.m24134i() - this.f37846j.m24127b();
    }

    @Override // p582ce.AbstractC10316i
    /* JADX INFO: renamed from: d */
    public final void mo14787d(Bundle bundle) {
        this.f37847k = CastDevice.m20333a0(bundle);
    }

    @Override // p582ce.AbstractC10316i
    /* JADX INFO: renamed from: e */
    public final void mo14788e(Bundle bundle) {
        this.f37847k = CastDevice.m20333a0(bundle);
    }

    @Override // p582ce.AbstractC10316i
    /* JADX INFO: renamed from: f */
    public final void mo14789f(Bundle bundle) {
        m14799q(bundle);
    }

    @Override // p582ce.AbstractC10316i
    /* JADX INFO: renamed from: g */
    public final void mo14790g(Bundle bundle) {
        m14799q(bundle);
    }

    @Override // p582ce.AbstractC10316i
    /* JADX INFO: renamed from: h */
    public final void mo14791h(Bundle bundle) {
        CastDevice castDevice;
        CastDevice castDevice2;
        CastDevice castDeviceM20333a0 = CastDevice.m20333a0(bundle);
        if (castDeviceM20333a0 == null || castDeviceM20333a0.equals(this.f37847k)) {
            return;
        }
        String str = castDeviceM20333a0.f54184d;
        boolean z10 = false;
        if (!TextUtils.isEmpty(str) && ((castDevice2 = this.f37847k) == null || !TextUtils.equals(castDevice2.f54184d, str))) {
            z10 = true;
        }
        this.f37847k = castDeviceM20333a0;
        f37838n.m24856a("update to device (%s) with name %s", castDeviceM20333a0, true != z10 ? "unchanged" : "changed");
        if (!z10 || (castDevice = this.f37847k) == null) {
            return;
        }
        C18297r c18297r = this.f37844h;
        if (c18297r != null) {
            C18297r.f58809v.m24858c("update Cast device to %s", castDevice);
            c18297r.f58824o = castDevice;
            c18297r.m24313b();
        }
        Iterator it = new HashSet(this.f37840d).iterator();
        while (it.hasNext()) {
            ((C9986e.c) it.next()).onDeviceNameChanged();
        }
        C16821n5 c16821n5 = this.f37849m;
        if (c16821n5 != null) {
            c16821n5.f54654a.m20391b().f54523u++;
        }
    }

    /* JADX INFO: renamed from: j */
    public final CastDevice m14792j() {
        C20856m.m27423d("Must be called from the main thread.");
        return this.f37847k;
    }

    /* JADX INFO: renamed from: k */
    public final C18127h m14793k() {
        C20856m.m27423d("Must be called from the main thread.");
        return this.f37846j;
    }

    /* JADX INFO: renamed from: l */
    public final double m14794l() throws IllegalStateException {
        C20856m.m27423d("Must be called from the main thread.");
        C9969Q c9969q = this.f37845i;
        if (c9969q == null || !c9969q.m14223j()) {
            return 0.0d;
        }
        c9969q.m14222i();
        return c9969q.f36505w;
    }

    /* JADX INFO: renamed from: m */
    public final void m14795m(C9986e.c cVar) {
        C20856m.m27423d("Must be called from the main thread.");
        if (cVar != null) {
            this.f37840d.remove(cVar);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m14796n(final double d10) throws IOException {
        C20856m.m27423d("Must be called from the main thread.");
        final C9969Q c9969q = this.f37845i;
        if (c9969q == null || !c9969q.m14223j()) {
            return;
        }
        if (Double.isInfinite(d10) || Double.isNaN(d10)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(d10).length() + 17);
            sb2.append("Volume cannot be ");
            sb2.append(d10);
            throw new IllegalArgumentException(sb2.toString());
        }
        AbstractC20376p.a aVarM26842a = AbstractC20376p.m26842a();
        aVarM26842a.f66090a = new InterfaceC20374n() { // from class: be.H
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p750le.InterfaceC20374n
            public final void accept(Object obj, Object obj2) throws RemoteException {
                C9969Q c9969q2 = c9969q;
                c9969q2.getClass();
                C18740j c18740j = (C18740j) ((C18730K) obj).m27411z();
                double d11 = c9969q2.f36505w;
                boolean z10 = c9969q2.f36506x;
                C19922c c19922cM20649a = C16863s2.m20649a();
                Parcel parcelM20487s = c18740j.m20487s();
                parcelM20487s.writeDouble(d10);
                parcelM20487s.writeDouble(d11);
                int i10 = C16717c0.f54529a;
                parcelM20487s.writeInt(z10 ? 1 : 0);
                C16717c0.m20495b(parcelM20487s, c19922cM20649a);
                c18740j.m20485M3(parcelM20487s, 7);
                ((C7202l) obj2).m9686b(null);
            }
        };
        aVarM26842a.f66093d = 8411;
        c9969q.m26404d(1, aVarM26842a.m26843a());
    }

    /* JADX INFO: renamed from: o */
    public final void m14797o(String str, AbstractC7201k abstractC7201k) {
        C18732b c18732b = f37838n;
        InterfaceC10329v interfaceC10329v = this.f37841e;
        if (interfaceC10329v == null) {
            return;
        }
        try {
            if (abstractC7201k.mo9675o()) {
                C9986e.a aVar = (C9986e.a) abstractC7201k.mo9671k();
                this.f37848l = aVar;
                if (aVar.mo5443d() != null && aVar.mo5443d().m20342a0()) {
                    c18732b.m24856a("%s() -> success result", str);
                    C18127h c18127h = new C18127h(new C18747q());
                    this.f37846j = c18127h;
                    c18127h.m24148w(this.f37845i);
                    this.f37846j.m24145t(new C10304U(this));
                    this.f37846j.m24149x();
                    this.f37844h.m24312a(this.f37846j, m14792j());
                    C9984d c9984dMo14230L = aVar.mo14230L();
                    C20856m.m27427h(c9984dMo14230L);
                    String strMo14233r = aVar.mo14233r();
                    String strMo14231f = aVar.mo14231f();
                    C20856m.m27427h(strMo14231f);
                    interfaceC10329v.mo14814h1(c9984dMo14230L, strMo14233r, strMo14231f, aVar.mo14232n());
                    return;
                }
                if (aVar.mo5443d() != null) {
                    c18732b.m24856a("%s() -> failure result", str);
                    interfaceC10329v.mo14817q(aVar.mo5443d().f54261a);
                    return;
                }
            } else {
                Exception excMo9670j = abstractC7201k.mo9670j();
                if (excMo9670j instanceof C19921b) {
                    interfaceC10329v.mo14817q(((C19921b) excMo9670j).f64474a.f54261a);
                    return;
                }
            }
            interfaceC10329v.mo14817q(2476);
        } catch (RemoteException unused) {
            c18732b.m24857b("Unable to call %s on %s.", "methods", InterfaceC10329v.class.getSimpleName());
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m14798p(int i10) {
        C18297r c18297r = this.f37844h;
        if (c18297r.f58826q) {
            c18297r.f58826q = false;
            C18127h c18127h = c18297r.f58823n;
            if (c18127h != null) {
                C18296q c18296q = c18297r.f58822m;
                C20856m.m27423d("Must be called from the main thread.");
                if (c18296q != null) {
                    c18127h.f58348j.remove(c18296q);
                }
            }
            AudioManager audioManager = (AudioManager) c18297r.f58810a.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            if (audioManager != null) {
                audioManager.abandonAudioFocus(null);
            }
            c18297r.f58812c.m20477j1(null);
            C18281b c18281b = c18297r.f58817h;
            if (c18281b != null) {
                c18281b.m24298b();
                c18281b.f58767e = null;
            }
            C18281b c18281b2 = c18297r.f58818i;
            if (c18281b2 != null) {
                c18281b2.m24298b();
                c18281b2.f58767e = null;
            }
            MediaSessionCompat mediaSessionCompat = c18297r.f58825p;
            if (mediaSessionCompat != null) {
                mediaSessionCompat.m11107c(null, null);
                c18297r.f58825p.m11108d(new MediaMetadataCompat(new Bundle()));
                c18297r.m24315d(0, null);
            }
            MediaSessionCompat mediaSessionCompat2 = c18297r.f58825p;
            if (mediaSessionCompat2 != null) {
                mediaSessionCompat2.m11106b(false);
                MediaSessionCompat.C8580f c8580f = c18297r.f58825p.f29637a;
                c8580f.f29656d = true;
                c8580f.f29657e.kill();
                MediaSession mediaSession = c8580f.f29653a;
                mediaSession.setCallback(null);
                mediaSession.release();
                c18297r.f58825p = null;
            }
            c18297r.f58823n = null;
            c18297r.f58824o = null;
            c18297r.m24319h();
            if (i10 == 0) {
                c18297r.m24321j();
            }
        }
        C9969Q c9969q = this.f37845i;
        if (c9969q != null) {
            AbstractC20376p.a aVarM26842a = AbstractC20376p.m26842a();
            aVarM26842a.f66090a = C17183j2.f55229c;
            aVarM26842a.f66093d = 8403;
            c9969q.m26404d(1, aVarM26842a.m26843a());
            c9969q.m14221h();
            C20366h.a aVar = C20368i.m26840a(c9969q.f64489g, c9969q.f36494l, "castDeviceControllerListenerKey").f66069c;
            C20856m.m27428i(aVar, "Key must not be null");
            c9969q.m26403c(aVar, 8415);
            this.f37845i = null;
        }
        this.f37847k = null;
        C18127h c18127h2 = this.f37846j;
        if (c18127h2 != null) {
            c18127h2.m24148w(null);
            this.f37846j = null;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m14799q(Bundle bundle) {
        CastDevice castDeviceM20333a0 = CastDevice.m20333a0(bundle);
        this.f37847k = castDeviceM20333a0;
        boolean zMo14768l = false;
        if (castDeviceM20333a0 == null) {
            C20856m.m27423d("Must be called from the main thread.");
            C18732b c18732b = AbstractC10316i.f37851b;
            InterfaceC10288D interfaceC10288D = this.f37852a;
            if (interfaceC10288D != null) {
                try {
                    zMo14768l = interfaceC10288D.mo14768l();
                } catch (RemoteException unused) {
                    c18732b.m24857b("Unable to call %s on %s.", "isResuming", InterfaceC10288D.class.getSimpleName());
                }
            }
            if (zMo14768l) {
                if (interfaceC10288D == null) {
                    return;
                }
                try {
                    interfaceC10288D.mo14763E();
                    return;
                } catch (RemoteException unused2) {
                    c18732b.m24857b("Unable to call %s on %s.", "notifyFailedToResumeSession", InterfaceC10288D.class.getSimpleName());
                    return;
                }
            }
            if (interfaceC10288D == null) {
                return;
            }
            try {
                interfaceC10288D.mo14769x();
                return;
            } catch (RemoteException unused3) {
                c18732b.m24857b("Unable to call %s on %s.", "notifyFailedToStartSession", InterfaceC10288D.class.getSimpleName());
                return;
            }
        }
        C9969Q c9969q = this.f37845i;
        if (c9969q != null) {
            AbstractC20376p.a aVarM26842a = AbstractC20376p.m26842a();
            aVarM26842a.f66090a = C17183j2.f55229c;
            aVarM26842a.f66093d = 8403;
            c9969q.m26404d(1, aVarM26842a.m26843a());
            c9969q.m14221h();
            C20366h.a aVar = C20368i.m26840a(c9969q.f64489g, c9969q.f36494l, "castDeviceControllerListenerKey").f66069c;
            C20856m.m27428i(aVar, "Key must not be null");
            c9969q.m26403c(aVar, 8415);
            this.f37845i = null;
        }
        f37838n.m24856a("Acquiring a connection to Google Play Services for %s", this.f37847k);
        CastDevice castDevice = this.f37847k;
        C20856m.m27427h(castDevice);
        Bundle bundle2 = new Bundle();
        C10310c c10310c = this.f37842f;
        C18120a c18120a = c10310c == null ? null : c10310c.f37829f;
        C18126g c18126g = c18120a != null ? c18120a.f58279d : null;
        boolean z10 = c18120a != null && c18120a.f58280e;
        bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", c18126g != null);
        bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z10);
        BinderC16690Z binderC16690Z = this.f37843g;
        bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", binderC16690Z.m20474A());
        bundle2.putBoolean("com.google.android.gms.cast.EXTRA_USE_ROUTE_CONNECTION", binderC16690Z.f54480l);
        C9986e.b.a aVar2 = new C9986e.b.a(castDevice, new C10306W(this));
        aVar2.f36552c = bundle2;
        C9986e.b bVar = new C9986e.b(aVar2);
        int i10 = C9986e.f36545a;
        C9969Q c9969q2 = new C9969Q(this.f37839c, bVar);
        c9969q2.f36492F.add(new C10307X(this));
        this.f37845i = c9969q2;
        C20366h c20366hM26840a = C20368i.m26840a(c9969q2.f64489g, c9969q2.f36494l, "castDeviceControllerListenerKey");
        C20373m.a aVar3 = new C20373m.a();
        C0958S c0958s = new C0958S(c9969q2);
        C1118N c1118n = C1118N.f3426a;
        c9969q2.f36493G = 2;
        aVar3.f66084c = c20366hM26840a;
        aVar3.f66082a = c0958s;
        aVar3.f66083b = c1118n;
        aVar3.f66085d = new C19514d[]{C9953A.f36450a};
        aVar3.f66086e = 8428;
        c9969q2.m26402b(aVar3.m26841a());
    }
}

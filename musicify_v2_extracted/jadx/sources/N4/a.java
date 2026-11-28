package N4;

import J3.C1334e;
import J4.RunnableC1374b;
import J4.RunnableC1407h2;
import K4.E;
import Z3.C2800h;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.MediaRouter2;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat;
import android.util.Log;
import androidx.mediarouter.media.MediaTransferReceiver;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.playback.BR;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.internal.cast.X;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import p038be.C3121j;
import p038be.C3124m;
import p038be.C3127p;
import p038be.C3128q;
import p060ce.AbstractC3213m;
import p082de.C4929h;
import p146ge.C4993b;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final /* synthetic */ int f12710G = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public N4.h f12711A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public N4.h f12712B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f12713C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public c f12714D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public MediaSessionCompat f12715E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final C0122a f12716F;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f12719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m.g f12720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public N4.i.e f12721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public X f12722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m.e f12723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f12724h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final x f12730o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final e f12731p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f12732q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f12733r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public N4.e f12734s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final t.a f12735t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p f12736u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public q f12737v;
    public m.g w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public m.g f12738x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public m.g f12739y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public N4.i.b f12740z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f12717a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f12718b = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<WeakReference<m>> f12725i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<m.g> f12726j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f12727k = new HashMap();
    public final HashMap l = new HashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<m.f> f12728m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList<f> f12729n = new ArrayList<>();

    /* JADX INFO: renamed from: N4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0122a {
        public C0122a() {
        }

        public final void a(N4.i.b bVar, N4.g gVar, ArrayList arrayList) {
            a aVar = a.this;
            if (bVar != aVar.f12740z || gVar == null) {
                if (bVar == aVar.f12721e) {
                    if (gVar != null) {
                        aVar.q(aVar.f12720d, gVar);
                    }
                    m.d dVarA = aVar.f12720d.a();
                    if (dVarA != null) {
                        dVarA.p(arrayList);
                        return;
                    }
                    return;
                }
                return;
            }
            m.f fVar = aVar.f12739y.f12851a;
            String strD = gVar.d();
            m.d dVar = new m.d(fVar, strD, aVar.b(fVar, strD));
            dVar.i(gVar);
            if (aVar.f12720d == dVar) {
                return;
            }
            aVar.k(aVar, dVar, aVar.f12740z, 3, true, aVar.f12739y, arrayList);
            aVar.f12739y = null;
            aVar.f12740z = null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList<m.b> f12742a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f12743b = new ArrayList();

        public b() {
        }

        public static void a(m.b bVar, int i10, Object obj, int i11) {
            m.g gVar;
            m.g gVar2;
            m mVar = bVar.f12829a;
            int i12 = 65280 & i10;
            m.a aVar = bVar.f12830b;
            if (i12 != 256) {
                if (i12 != 512) {
                    if (i12 == 768 && i10 == 769) {
                        aVar.onRouterParamsChanged(mVar, (q) obj);
                        return;
                    }
                    return;
                }
                m.f fVar = (m.f) obj;
                switch (i10) {
                    case CFTypes.kCFStringEncodingISOLatin1 /* 513 */:
                        aVar.onProviderAdded(mVar, fVar);
                        return;
                    case 514:
                        aVar.onProviderRemoved(mVar, fVar);
                        return;
                    case 515:
                        aVar.onProviderChanged(mVar, fVar);
                        return;
                    default:
                        return;
                }
            }
            if (i10 == 264 || i10 == 262) {
                i iVar = (i) obj;
                m.g gVar3 = iVar.f12751b;
                gVar = iVar.f12750a;
                gVar2 = gVar3;
            } else {
                gVar = null;
                if (i10 == 265 || i10 == 266) {
                    throw null;
                }
                gVar2 = (m.g) obj;
            }
            if (gVar2 != null) {
                boolean zD = true;
                if ((bVar.f12832d & 2) == 0 && !gVar2.h(bVar.f12831c)) {
                    q qVar = m.c().f12737v;
                    zD = ((qVar == null ? false : qVar.f12881d) && gVar2.d() && i10 == 262 && i11 == 3 && gVar != null) ? true ^ gVar.d() : false;
                }
                if (zD) {
                    switch (i10) {
                        case BR.isSwipingActionSupported /* 257 */:
                            aVar.onRouteAdded(mVar, gVar2);
                            return;
                        case BR.isTableTopPosture /* 258 */:
                            aVar.onRouteRemoved(mVar, gVar2);
                            return;
                        case BR.isTabletPortrait /* 259 */:
                            aVar.onRouteChanged(mVar, gVar2);
                            return;
                        case BR.isTitleEditable /* 260 */:
                            aVar.onRouteVolumeChanged(mVar, gVar2);
                            return;
                        case BR.isTitleVisible /* 261 */:
                            aVar.onRoutePresentationDisplayChanged(mVar, gVar2);
                            return;
                        case BR.isTrackActionVisible /* 262 */:
                            aVar.onRouteSelected(mVar, gVar2, i11, gVar2);
                            return;
                        case BR.isUberHeader /* 263 */:
                            aVar.onRouteUnselected(mVar, gVar2, i11);
                            return;
                        case BR.isUsedInSwipingLists /* 264 */:
                            aVar.onRouteSelected(mVar, gVar2, i11, gVar);
                            return;
                        case BR.itemChecked /* 265 */:
                            aVar.onRouteConnected(mVar, gVar, gVar2);
                            return;
                        case BR.label /* 266 */:
                            aVar.onRouteDisconnected(mVar, gVar, gVar2, i11);
                            return;
                        default:
                            return;
                    }
                }
            }
        }

        public final void b(int i10, Object obj) {
            obtainMessage(i10, obj).sendToTarget();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int iK;
            ArrayList<m.b> arrayList = this.f12742a;
            int i10 = message.what;
            Object obj = message.obj;
            int i11 = message.arg1;
            a aVar = a.this;
            if (i10 == 259 && aVar.h().f12853c.equals(((m.g) obj).f12853c)) {
                aVar.r(true);
            }
            ArrayList arrayList2 = this.f12743b;
            if (i10 == 262) {
                i iVar = (i) obj;
                m.g gVar = iVar.f12751b;
                if (iVar.f12752c) {
                    aVar.f12735t.q(gVar);
                }
                if (aVar.w != null && gVar.d()) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        aVar.f12735t.p((m.g) it.next());
                    }
                    arrayList2.clear();
                }
            } else if (i10 != 264) {
                switch (i10) {
                    case BR.isSwipingActionSupported /* 257 */:
                        aVar.f12735t.o((m.g) obj);
                        break;
                    case BR.isTableTopPosture /* 258 */:
                        aVar.f12735t.p((m.g) obj);
                        break;
                    case BR.isTabletPortrait /* 259 */:
                        t.a aVar2 = aVar.f12735t;
                        m.g gVar2 = (m.g) obj;
                        aVar2.getClass();
                        if (gVar2.c() != aVar2 && (iK = aVar2.k(gVar2)) >= 0) {
                            t.b.t(aVar2.f12898T.get(iK));
                        }
                        break;
                }
            } else {
                i iVar2 = (i) obj;
                m.g gVar3 = iVar2.f12751b;
                arrayList2.add(gVar3);
                aVar.f12735t.o(gVar3);
                if (iVar2.f12752c) {
                    aVar.f12735t.q(gVar3);
                }
            }
            try {
                int size = aVar.f12725i.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        Iterator<m.b> it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            a(it2.next(), i10, obj, i11);
                        }
                        return;
                    } else {
                        ArrayList<WeakReference<m>> arrayList3 = aVar.f12725i;
                        m mVar = arrayList3.get(size).get();
                        if (mVar == null) {
                            arrayList3.remove(size);
                        } else {
                            arrayList.addAll(mVar.f12828b);
                        }
                    }
                }
            } finally {
                arrayList.clear();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaSessionCompat f12745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public N4.d f12746b;

        public c(MediaSessionCompat mediaSessionCompat) {
            this.f12745a = mediaSessionCompat;
        }

        public final void a() {
            MediaSessionCompat mediaSessionCompat = this.f12745a;
            if (mediaSessionCompat != null) {
                int i10 = a.this.f12730o.f12962d;
                MediaSessionCompat.f fVar = mediaSessionCompat.f29221a;
                fVar.getClass();
                AudioAttributes.Builder builder = new AudioAttributes.Builder();
                builder.setLegacyStreamType(i10);
                fVar.f29237a.setPlaybackToLocal(builder.build());
                this.f12746b = null;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d extends N4.e.b {
        public d() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e extends N4.i.a {
        public e() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class f {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m.g f12750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final m.g f12751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f12752c;

        public i(m.g gVar, m.g gVar2, boolean z10) {
            this.f12750a = gVar;
            this.f12751b = gVar2;
            this.f12752c = z10;
        }
    }

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public a(Context context) {
        x xVar = new x();
        xVar.f12961c = 0;
        xVar.f12962d = 3;
        this.f12730o = xVar;
        this.f12731p = new e();
        this.f12716F = new C0122a();
        this.f12724h = context;
        this.f12732q = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i10 = MediaTransferReceiver.f32405a;
        Intent intent = new Intent(context, (Class<?>) MediaTransferReceiver.class);
        intent.setPackage(context.getPackageName());
        boolean z10 = context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0;
        this.f12733r = z10;
        int i11 = z.f12972a;
        Intent intent2 = new Intent(context, (Class<?>) z.class);
        intent2.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
        this.f12734s = z10 ? new N4.e(context, new d()) : null;
        t.a aVar = new t.a(context, this);
        this.f12735t = aVar;
        this.f12736u = new p(new Cf.h(this, 2));
        a(aVar, true);
        N4.i iVar = this.f12734s;
        if (iVar != null) {
            a(iVar, true);
        }
        w wVar = new w(context, this);
        this.f12719c = wVar;
        if (wVar.f12954g) {
            return;
        }
        wVar.f12954g = true;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
        intentFilter.addDataScheme("package");
        Handler handler = wVar.f12950c;
        wVar.f12948a.registerReceiver(wVar.f12955h, intentFilter, null, handler);
        handler.post(wVar.f12956i);
    }

    public final void a(N4.i iVar, boolean z10) {
        if (d(iVar) == null) {
            m.f fVar = new m.f(iVar, z10);
            this.f12728m.add(fVar);
            this.f12717a.b(CFTypes.kCFStringEncodingISOLatin1, fVar);
            p(fVar, iVar.f12800g);
            m.b();
            iVar.f12797d = this.f12731p;
            iVar.g(this.f12711A);
        }
    }

    public final String b(m.f fVar, String str) {
        String strFlattenToShortString = fVar.f12849d.f12813a.flattenToShortString();
        boolean z10 = fVar.f12848c;
        String strA = z10 ? str : C1334e.a(strFlattenToShortString, ":", str);
        HashMap map = this.l;
        if (!z10) {
            ArrayList<m.g> arrayList = this.f12726j;
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                }
                if (arrayList.get(i10).f12853c.equals(strA)) {
                    break;
                }
                i10++;
            }
            if (i10 >= 0) {
                int i11 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = strA + "_" + i11;
                    int size2 = arrayList.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size2) {
                            i12 = -1;
                            break;
                        }
                        if (arrayList.get(i12).f12853c.equals(str2)) {
                            break;
                        }
                        i12++;
                    }
                    if (i12 < 0) {
                        map.put(new p448w2.b(strFlattenToShortString, str), str2);
                        return str2;
                    }
                    i11++;
                }
            }
        }
        map.put(new p448w2.b(strFlattenToShortString, str), strA);
        return strA;
    }

    public final m.g c() {
        for (m.g gVar : this.f12726j) {
            if (gVar != this.w && gVar.c() == this.f12735t && gVar.m("android.media.intent.category.LIVE_AUDIO") && !gVar.m("android.media.intent.category.LIVE_VIDEO") && gVar.f()) {
                return gVar;
            }
        }
        return this.w;
    }

    public final m.f d(N4.i iVar) {
        for (m.f fVar : this.f12728m) {
            if (fVar.f12846a == iVar) {
                return fVar;
            }
        }
        return null;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f12727k.values().iterator();
        while (it.hasNext()) {
            ((g) it.next()).getClass();
        }
        return arrayList;
    }

    public final g f(m.d dVar) {
        for (g gVar : this.f12727k.values()) {
            gVar.getClass();
            if (dVar == null) {
                return gVar;
            }
        }
        return null;
    }

    public final N4.i.e g(m.g gVar) {
        N4.i.e eVar;
        if (gVar == this.f12720d && (eVar = this.f12721e) != null) {
            return eVar;
        }
        if (gVar instanceof m.d) {
            m.d dVar = (m.d) gVar;
            if (dVar.n()) {
                f(dVar);
                return null;
            }
        }
        N4.i.e eVar2 = (N4.i.e) this.f12718b.get(gVar.f12853c);
        if (eVar2 != null) {
            return eVar2;
        }
        Iterator it = this.f12727k.values().iterator();
        if (!it.hasNext()) {
            return eVar2;
        }
        ((g) it.next()).getClass();
        throw null;
    }

    public final m.g h() {
        m.g gVar = this.f12720d;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalStateException("There is no currently selected route.  The media router has not yet been fully initialized.");
    }

    public final boolean i() {
        if (!this.f12733r) {
            return false;
        }
        q qVar = this.f12737v;
        return qVar == null || qVar.f12879b;
    }

    public final void j() {
        if (this.f12720d.e()) {
            List<m.g> listUnmodifiableList = Collections.unmodifiableList(this.f12720d.f12871v);
            HashSet hashSet = new HashSet();
            Iterator it = listUnmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((m.g) it.next()).f12853c);
            }
            HashMap map = this.f12718b;
            Iterator it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    N4.i.e eVar = (N4.i.e) entry.getValue();
                    eVar.h(0);
                    eVar.d();
                    it2.remove();
                }
            }
            for (m.g gVar : listUnmodifiableList) {
                if (!map.containsKey(gVar.f12853c)) {
                    N4.i.e eVarD = gVar.c().d(gVar.f12852b, this.f12720d.f12852b);
                    if (eVarD != null) {
                        eVarD.e();
                        map.put(gVar.f12853c, eVarD);
                    }
                }
            }
        }
    }

    public final void k(a aVar, m.g gVar, N4.i.e eVar, int i10, boolean z10, m.g gVar2, ArrayList arrayList) {
        final X x10;
        m.e eVar2 = this.f12723g;
        if (eVar2 != null) {
            eVar2.a();
            this.f12723g = null;
        }
        m.e eVar3 = new m.e(aVar, gVar, eVar, i10, z10, gVar2, arrayList);
        this.f12723g = eVar3;
        if (eVar3.f12836b != 3 || (x10 = this.f12722f) == null) {
            eVar3.b();
            return;
        }
        final m.g gVar3 = this.f12720d;
        final m.g gVar4 = eVar3.f12839e;
        X.f53027c.a("Prepare transfer from Route(%s) to Route(%s)", gVar3, gVar4);
        T1.c.d dVarA = T1.c.a(new T1.c.InterfaceC0208c() { // from class: com.google.android.gms.internal.cast.W
            @Override // T1.c.InterfaceC0208c
            public final /* synthetic */ Object g(final T1.c.a aVar2) {
                final X x11 = x10;
                x11.getClass();
                final N4.m.g gVar5 = gVar3;
                final N4.m.g gVar6 = gVar4;
                return Boolean.valueOf(x11.f53029b.post(new Runnable() { // from class: com.google.android.gms.internal.cast.V
                    @Override // java.lang.Runnable
                    public final void run() {
                        Ve.F fD;
                        C4377d0 c4377d0 = x11.f53028a;
                        c4377d0.getClass();
                        Set set = c4377d0.f53102b;
                        boolean zIsEmpty = new HashSet(set).isEmpty();
                        C4993b c4993b = C4377d0.f53100j;
                        T1.c.a aVar3 = aVar2;
                        C3128q c3128q = null;
                        if (zIsEmpty) {
                            c4993b.a("No need to prepare transfer without any callback", new Object[0]);
                            aVar3.a(null);
                            return;
                        }
                        int i11 = 1;
                        if (gVar5.l != 1) {
                            c4993b.a("No need to prepare transfer when transferring from local", new Object[0]);
                            aVar3.a(null);
                            return;
                        }
                        C4929h c4929hD = c4377d0.d();
                        if (c4929hD == null || !c4929hD.j()) {
                            c4993b.a("No need to prepare transfer when there is no media session", new Object[0]);
                            aVar3.a(null);
                            return;
                        }
                        c4993b.a("Prepare route transfer for changing endpoint", new Object[0]);
                        N4.m.g gVar7 = gVar6;
                        if (gVar7.l == 0) {
                            C4507t3.a(N2.CAST_TRANSFER_TO_LOCAL_USED);
                        } else {
                            i11 = CastDevice.a0(gVar7.f12868s) == null ? 3 : 2;
                        }
                        c4377d0.f53105e = i11;
                        c4377d0.f53108h = aVar3;
                        c4993b.a("notify transferring with type = %d", Integer.valueOf(i11));
                        Iterator it = new HashSet(set).iterator();
                        while (it.hasNext()) {
                            ((AbstractC3213m) it.next()).onTransferring(c4377d0.f53105e);
                        }
                        c4377d0.f53109i = null;
                        C5538m.d("Must be called from the main thread.");
                        if (c4929hD.B()) {
                            c4929hD.f56838g = new Ve.l();
                            C4929h.f56831x.a("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                            MediaInfo mediaInfoE = c4929hD.e();
                            C3127p c3127pG = c4929hD.g();
                            if (mediaInfoE != null && c3127pG != null) {
                                Boolean bool = Boolean.TRUE;
                                long jB = c4929hD.b();
                                C3124m c3124m = c3127pG.f36062X;
                                double d10 = c3127pG.f36068d;
                                if (Double.compare(d10, 2.0d) > 0 || Double.compare(d10, 0.5d) < 0) {
                                    throw new IllegalArgumentException("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                                }
                                c3128q = new C3128q(new C3121j(mediaInfoE, c3124m, bool, jB, d10, c3127pG.l, c3127pG.f36055L, null, null, null, null, 0L), null);
                            }
                            if (c3128q != null) {
                                c4929hD.f56838g.b(c3128q);
                            } else {
                                c4929hD.f56838g.a(new p146ge.p());
                            }
                            fD = c4929hD.f56838g.f24187a;
                        } else {
                            fD = Ve.n.d(new p146ge.p());
                        }
                        C2800h c2800h = new C2800h(c4377d0);
                        fD.getClass();
                        fD.g(Ve.m.f24188a, c2800h);
                        fD.d(new b7(c4377d0));
                        HandlerC4496s0 handlerC4496s0 = c4377d0.f53103c;
                        C5538m.h(handlerC4496s0);
                        Oa.j jVar = c4377d0.f53104d;
                        C5538m.h(jVar);
                        handlerC4496s0.postDelayed(jVar, 20000L);
                    }
                }));
            }
        });
        m.e eVar4 = this.f12723g;
        a aVar2 = eVar4.f12842h.get();
        if (aVar2 == null || aVar2.f12723g != eVar4) {
            eVar4.a();
            return;
        }
        if (eVar4.f12843i != null) {
            throw new IllegalStateException("future is already set");
        }
        eVar4.f12843i = dVarA;
        RunnableC1374b runnableC1374b = new RunnableC1374b(eVar4, 1);
        final b bVar = aVar2.f12717a;
        Objects.requireNonNull(bVar);
        dVarA.f20786b.o(runnableC1374b, new Executor() { // from class: N4.n
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                bVar.post(runnable);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0044, code lost:
    
        if (r0 != 2) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(N4.m.g r4, int r5, boolean r6) {
        /*
            r3 = this;
            java.util.ArrayList<N4.m$g> r0 = r3.f12726j
            boolean r0 = r0.contains(r4)
            if (r0 != 0) goto Lc
            java.util.Objects.toString(r4)
            return
        Lc:
            boolean r0 = r4.f12857g
            if (r0 != 0) goto L14
            r4.toString()
            return
        L14:
            N4.m$g r0 = r3.f12720d
            if (r0 != r4) goto L19
            goto L46
        L19:
            if (r0 == 0) goto L20
            N4.m$d r0 = r0.a()
            goto L21
        L20:
            r0 = 0
        L21:
            if (r0 == 0) goto L4a
            java.util.ArrayList r1 = r0.f12871v
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)
            int r1 = r1.size()
            r2 = 1
            if (r1 != r2) goto L4a
            F.a r0 = r0.f12834x
            java.lang.String r1 = r4.f12853c
            java.lang.Object r0 = r0.get(r1)
            N4.i$b$a r0 = (N4.i.b.a) r0
            if (r0 == 0) goto L3f
            int r0 = r0.f12808b
            goto L40
        L3f:
            r0 = 4
        L40:
            r1 = 3
            if (r0 == r1) goto L46
            r1 = 2
            if (r0 != r1) goto L4a
        L46:
            r4.toString()
            return
        L4a:
            N4.i r0 = r4.c()
            N4.e r1 = r3.f12734s
            if (r0 != r1) goto L73
            N4.m$g r0 = r3.f12720d
            if (r0 == r4) goto L73
            java.lang.String r3 = r4.f12852b
            android.media.MediaRoute2Info r4 = r1.h(r3)
            if (r4 != 0) goto L5f
            return
        L5f:
            java.lang.String r5 = r1.f12764U
            boolean r5 = android.text.TextUtils.equals(r5, r3)
            if (r5 == 0) goto L6b
            r4.toString()
            return
        L6b:
            r1.f12764U = r3
            android.media.MediaRouter2 r3 = r1.f12765j
            r3.transferTo(r4)
            return
        L73:
            r3.m(r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: N4.a.l(N4.m$g, int, boolean):void");
    }

    public final void m(m.g gVar, int i10, boolean z10) {
        k kVar;
        if (this.f12720d == gVar) {
            return;
        }
        boolean z11 = gVar == this.w;
        if (this.f12738x != null && z11) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            for (int i11 = 3; i11 < stackTrace.length; i11++) {
                StackTraceElement stackTraceElement = stackTrace[i11];
                stackTraceElement.getClassName();
                stackTraceElement.getMethodName();
                stackTraceElement.getLineNumber();
            }
            if (this.f12720d != null) {
                Locale locale = Locale.US;
                m.b();
                m.g gVar2 = m.c().f12738x;
            }
            this.f12724h.getPackageName();
        }
        if (this.f12739y != null) {
            this.f12739y = null;
            N4.i.b bVar = this.f12740z;
            if (bVar != null) {
                bVar.h(3);
                this.f12740z.d();
                this.f12740z = null;
            }
        }
        if (i() && (kVar = gVar.f12851a.f12850e) != null && kVar.f12821b) {
            N4.i iVarC = gVar.c();
            String str = gVar.f12852b;
            Bundle bundle = new Bundle();
            bundle.putString("clientPackageName", this.f12724h.getPackageName());
            N4.i.b bVarA = iVarC.a(str, new N4.i.f(bundle));
            if (bVarA != null) {
                Executor mainExecutor = this.f12724h.getMainExecutor();
                C0122a c0122a = this.f12716F;
                synchronized (bVarA.f12802a) {
                    try {
                        if (mainExecutor == null) {
                            throw new NullPointerException("Executor shouldn't be null");
                        }
                        if (c0122a == null) {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                        bVarA.f12803b = mainExecutor;
                        bVarA.f12804c = c0122a;
                        ArrayList arrayList = bVarA.f12806e;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            N4.g gVar3 = bVarA.f12805d;
                            ArrayList arrayList2 = bVarA.f12806e;
                            bVarA.f12805d = null;
                            bVarA.f12806e = null;
                            bVarA.f12803b.execute(new RunnableC1407h2(bVarA, c0122a, gVar3, arrayList2, 1));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.f12739y = gVar;
                this.f12740z = bVarA;
                bVarA.e();
                return;
            }
            gVar.toString();
        }
        N4.i iVarC2 = gVar.c();
        String str2 = gVar.f12852b;
        Bundle bundle2 = new Bundle();
        bundle2.putString("clientPackageName", this.f12724h.getPackageName());
        N4.i.e eVarC = iVarC2.c(str2, new N4.i.f(bundle2));
        if (eVarC != null) {
            eVarC.e();
        }
        if (this.f12720d != null) {
            k(this, gVar, eVarC, i10, z10, null, null);
            return;
        }
        this.f12720d = gVar;
        this.f12721e = eVarC;
        b bVar2 = this.f12717a;
        bVar2.getClass();
        Message messageObtainMessage = bVar2.obtainMessage(BR.isTrackActionVisible, new i(null, gVar, z10));
        messageObtainMessage.arg1 = i10;
        messageObtainMessage.sendToTarget();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:72:0x0149  */
    /* JADX WARN: Code duplicated, block: B:79:0x0159  */
    public final void n() {
        int i10;
        int i11;
        l.a aVar = new l.a();
        p pVar = this.f12736u;
        long j10 = 0;
        pVar.f12875c = 0L;
        int i12 = 0;
        pVar.f12877e = false;
        pVar.f12876d = SystemClock.elapsedRealtime();
        pVar.f12873a.removeCallbacks(pVar.f12874b);
        ArrayList<WeakReference<m>> arrayList = this.f12725i;
        int size = arrayList.size();
        int i13 = 0;
        boolean z10 = false;
        while (true) {
            int i14 = size - 1;
            if (i14 < 0) {
                l.a aVar2 = aVar;
                long j11 = j10;
                p pVar2 = this.f12736u;
                if (pVar2.f12877e) {
                    long j12 = pVar2.f12875c;
                    if (j12 > j11) {
                        pVar2.f12873a.postDelayed(pVar2.f12874b, j12);
                    }
                }
                boolean z11 = pVar2.f12877e;
                this.f12713C = i13;
                l lVarA = z10 ? aVar2.a() : l.f12822c;
                l lVarA2 = aVar2.a();
                if (i()) {
                    N4.h hVar = this.f12712B;
                    if (hVar != null) {
                        hVar.a();
                        if (!hVar.f12793b.equals(lVarA2) || this.f12712B.b() != z11) {
                            if (lVarA2.d() || z11) {
                                this.f12712B = new N4.h(lVarA2, z11);
                            } else if (this.f12712B != null) {
                                this.f12712B = null;
                            }
                            this.f12734s.g(this.f12712B);
                        }
                    } else if (lVarA2.d()) {
                        this.f12712B = new N4.h(lVarA2, z11);
                        this.f12734s.g(this.f12712B);
                    } else {
                        this.f12712B = new N4.h(lVarA2, z11);
                        this.f12734s.g(this.f12712B);
                    }
                }
                N4.h hVar2 = this.f12711A;
                if (hVar2 != null) {
                    hVar2.a();
                    if (hVar2.f12793b.equals(lVarA) && this.f12711A.b() == z11) {
                        return;
                    }
                }
                if (!lVarA.d() || z11) {
                    this.f12711A = new N4.h(lVarA, z11);
                } else if (this.f12711A == null) {
                    return;
                } else {
                    this.f12711A = null;
                }
                Iterator<m.f> it = this.f12728m.iterator();
                while (it.hasNext()) {
                    N4.i iVar = it.next().f12846a;
                    if (iVar != this.f12734s) {
                        iVar.g(this.f12711A);
                    }
                }
                return;
            }
            m mVar = arrayList.get(i14).get();
            if (mVar == null) {
                arrayList.remove(i14);
            } else {
                ArrayList<m.b> arrayList2 = mVar.f12828b;
                int size2 = arrayList2.size();
                i13 += size2;
                int i15 = i12;
                while (i15 < size2) {
                    m.b bVar = arrayList2.get(i15);
                    l lVar = bVar.f12831c;
                    if (lVar == null) {
                        throw new IllegalArgumentException("selector must not be null");
                    }
                    ArrayList<String> arrayListC = lVar.c();
                    if (!arrayListC.isEmpty()) {
                        for (String str : arrayListC) {
                            if (str == null) {
                                throw new IllegalArgumentException("category must not be null");
                            }
                            if (aVar.f12825a == null) {
                                aVar.f12825a = new ArrayList<>();
                            }
                            if (!aVar.f12825a.contains(str)) {
                                aVar.f12825a.add(str);
                            }
                        }
                    }
                    int i16 = (bVar.f12832d & 1) != 0 ? 1 : i12;
                    p pVar3 = this.f12736u;
                    long j13 = j10;
                    long j14 = bVar.f12833e;
                    if (i16 == 0) {
                        pVar3.getClass();
                        i10 = i14;
                    } else {
                        i10 = i14;
                        long j15 = pVar3.f12876d;
                        if (j15 - j14 < 30000) {
                            pVar3.f12875c = Math.max(pVar3.f12875c, (j14 + 30000) - j15);
                            pVar3.f12877e = true;
                        }
                        if (i16 != 0) {
                            z10 = true;
                        }
                        i11 = bVar.f12832d;
                        if ((i11 & 4) != 0 && !this.f12732q) {
                            z10 = true;
                        }
                        if ((i11 & 8) != 0) {
                            z10 = true;
                        }
                        i15++;
                        j10 = j13;
                        i14 = i10;
                        aVar = aVar;
                        arrayList = arrayList;
                        i12 = 0;
                    }
                    if (i16 != 0) {
                        z10 = true;
                    }
                    i11 = bVar.f12832d;
                    if ((i11 & 4) != 0) {
                        z10 = true;
                    }
                    if ((i11 & 8) != 0) {
                        z10 = true;
                    }
                    i15++;
                    j10 = j13;
                    i14 = i10;
                    aVar = aVar;
                    arrayList = arrayList;
                    i12 = 0;
                }
            }
            j10 = j10;
            size = i14;
            aVar = aVar;
            arrayList = arrayList;
            i12 = 0;
        }
    }

    @SuppressLint({"NewApi"})
    public final void o() {
        MediaRouter2.RoutingController routingController;
        m.g gVar = this.f12720d;
        if (gVar == null) {
            c cVar = this.f12714D;
            if (cVar != null) {
                cVar.a();
                return;
            }
            return;
        }
        int i10 = gVar.f12865p;
        x xVar = this.f12730o;
        xVar.f12959a = i10;
        xVar.f12960b = gVar.f12866q;
        xVar.f12961c = (!gVar.e() || m.h()) ? gVar.f12864o : 0;
        xVar.f12962d = this.f12720d.f12862m;
        if (i() && this.f12720d.c() == this.f12734s) {
            N4.i.e eVar = this.f12721e;
            int i11 = N4.e.f12758V;
            xVar.f12963e = ((eVar instanceof N4.e.d) && (routingController = ((N4.e.d) eVar).f12771g) != null) ? routingController.getId() : null;
        } else {
            xVar.f12963e = null;
        }
        Iterator<f> it = this.f12729n.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw null;
        }
        c cVar2 = this.f12714D;
        if (cVar2 != null) {
            m.g gVar2 = this.f12720d;
            m.g gVar3 = this.w;
            if (gVar3 == null) {
                throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
            }
            if (gVar2 == gVar3 || gVar2 == this.f12738x) {
                cVar2.a();
                return;
            }
            int i12 = xVar.f12961c == 1 ? 2 : 0;
            int i13 = xVar.f12960b;
            int i14 = xVar.f12959a;
            String str = xVar.f12963e;
            MediaSessionCompat mediaSessionCompat = cVar2.f12745a;
            if (mediaSessionCompat != null) {
                N4.d dVar = cVar2.f12746b;
                if (dVar != null && i12 == 0 && i13 == 0) {
                    dVar.f80208d = i14;
                    if (dVar.f80209e == null) {
                        dVar.f80209e = new E(dVar, dVar.f80205a, dVar.f80206b, dVar.f80208d, dVar.f80207c, 1);
                    }
                    w3.d.a.a(dVar.f80209e, i14);
                    return;
                }
                N4.d dVar2 = new N4.d(cVar2, i12, i13, i14, str);
                cVar2.f12746b = dVar2;
                MediaSessionCompat.f fVar = mediaSessionCompat.f29221a;
                fVar.getClass();
                if (dVar2.f80209e == null) {
                    dVar2.f80209e = new E(dVar2, i12, i13, dVar2.f80208d, str, 1);
                }
                fVar.f29237a.setPlaybackToRemote(dVar2.f80209e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:67:0x014c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0150  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void p(m.f fVar, k kVar) {
        boolean z10;
        Iterator<N4.g> it;
        if (fVar.f12850e != kVar) {
            fVar.f12850e = kVar;
            ArrayList<m.g> arrayList = this.f12726j;
            ArrayList arrayList2 = fVar.f12847b;
            int i10 = 0;
            b bVar = this.f12717a;
            if (kVar != null) {
                List<N4.g> list = kVar.f12820a;
                int size = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 < size) {
                        N4.g gVar = list.get(i11);
                        if (gVar != null && gVar.e()) {
                            i11++;
                        } else if (kVar != this.f12735t.f12800g) {
                            if (kVar != null) {
                                kVar.toString();
                            } else {
                                Objects.toString(fVar.f12849d.f12813a);
                            }
                            z10 = false;
                        }
                    }
                    ArrayList<p448w2.b> arrayList3 = new ArrayList();
                    ArrayList<p448w2.b> arrayList4 = new ArrayList();
                    Iterator<N4.g> it2 = list.iterator();
                    int i12 = 0;
                    boolean z11 = false;
                    while (it2.hasNext()) {
                        N4.g next = it2.next();
                        if (next == null || !next.e()) {
                            it = it2;
                            Objects.toString(next);
                        } else {
                            String strD = next.d();
                            int size2 = arrayList2.size();
                            int i13 = 0;
                            while (true) {
                                if (i13 >= size2) {
                                    i13 = -1;
                                    break;
                                } else if (((m.g) arrayList2.get(i13)).f12852b.equals(strD)) {
                                    break;
                                } else {
                                    i13++;
                                }
                            }
                            if (i13 < 0) {
                                it = it2;
                                m.g gVar2 = new m.g(fVar, strD, b(fVar, strD), next.f12787a.getBoolean("isSystemRoute", false));
                                int i14 = i12 + 1;
                                arrayList2.add(i12, gVar2);
                                arrayList.add(gVar2);
                                if (next.c().isEmpty()) {
                                    gVar2.i(next);
                                    bVar.b(BR.isSwipingActionSupported, gVar2);
                                } else {
                                    arrayList3.add(new p448w2.b(gVar2, next));
                                }
                                i12 = i14;
                            } else {
                                it = it2;
                                if (i13 < i12) {
                                    next.toString();
                                } else {
                                    m.g gVar3 = (m.g) arrayList2.get(i13);
                                    int i15 = i12 + 1;
                                    Collections.swap(arrayList2, i13, i12);
                                    if (!next.c().isEmpty()) {
                                        arrayList4.add(new p448w2.b(gVar3, next));
                                    } else if (q(gVar3, next) != 0 && gVar3 == this.f12720d) {
                                        i12 = i15;
                                        z11 = true;
                                    }
                                    i12 = i15;
                                }
                            }
                        }
                        it2 = it;
                    }
                    for (p448w2.b bVar2 : arrayList3) {
                        m.g gVar4 = (m.g) bVar2.f80194a;
                        gVar4.i((N4.g) bVar2.f80195b);
                        bVar.b(BR.isSwipingActionSupported, gVar4);
                    }
                    boolean z12 = z11;
                    for (p448w2.b bVar3 : arrayList4) {
                        m.g gVar5 = (m.g) bVar3.f80194a;
                        if (q(gVar5, (N4.g) bVar3.f80195b) != 0 && gVar5 == this.f12720d) {
                            z12 = true;
                        }
                    }
                    z10 = z12;
                    i10 = i12;
                }
            } else {
                if (kVar != null) {
                    kVar.toString();
                } else {
                    Objects.toString(fVar.f12849d.f12813a);
                }
                z10 = false;
            }
            for (int size3 = arrayList2.size() - 1; size3 >= i10; size3--) {
                m.g gVar6 = (m.g) arrayList2.get(size3);
                gVar6.i(null);
                arrayList.remove(gVar6);
            }
            r(z10);
            for (int size4 = arrayList2.size() - 1; size4 >= i10; size4--) {
                bVar.b(BR.isTableTopPosture, (m.g) arrayList2.remove(size4));
            }
            bVar.b(515, fVar);
        }
    }

    public final int q(m.g gVar, N4.g gVar2) {
        int i10 = gVar.i(gVar2);
        if (i10 != 0) {
            int i11 = i10 & 1;
            b bVar = this.f12717a;
            if (i11 != 0) {
                bVar.b(BR.isTabletPortrait, gVar);
            }
            if ((i10 & 2) != 0) {
                bVar.b(BR.isTitleEditable, gVar);
            }
            if ((i10 & 4) != 0) {
                bVar.b(BR.isTitleVisible, gVar);
            }
        }
        return i10;
    }

    public final void r(boolean z10) {
        m.g gVar = this.w;
        if (gVar != null && !gVar.f()) {
            Objects.toString(this.w);
            this.w = null;
        }
        m.g gVar2 = this.w;
        ArrayList<m.g> arrayList = this.f12726j;
        if (gVar2 == null) {
            for (m.g gVar3 : arrayList) {
                if (gVar3.c() == this.f12735t && gVar3.f12852b.equals("DEFAULT_ROUTE") && gVar3.f()) {
                    this.w = gVar3;
                    Objects.toString(gVar3);
                    break;
                }
            }
        }
        m.g gVar4 = this.f12738x;
        if (gVar4 != null && !gVar4.f()) {
            Objects.toString(this.f12738x);
            this.f12738x = null;
        }
        if (this.f12738x == null) {
            for (m.g gVar5 : arrayList) {
                if (gVar5.c() == this.f12735t && gVar5.m("android.media.intent.category.LIVE_AUDIO") && !gVar5.m("android.media.intent.category.LIVE_VIDEO") && gVar5.f()) {
                    this.f12738x = gVar5;
                    Objects.toString(gVar5);
                    break;
                }
            }
        }
        m.g gVar6 = this.f12720d;
        if (gVar6 == null || !gVar6.f12857g) {
            Objects.toString(gVar6);
            m(c(), 0, true);
        } else if (z10) {
            j();
            o();
        }
    }
}

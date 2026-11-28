package N4;

import K3.A;
import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.RouteDiscoveryPreference;
import android.media.RouteListingPreference;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import android.util.SparseArray;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends i {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ int f12758V = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final c f12759H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final A f12760L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f12761M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public ArrayList f12762Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final ArrayMap f12763T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public String f12764U;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MediaRouter2 f12765j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final N4.a.d f12766k;
    public final ArrayMap l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final MediaRouter2.RouteCallback f12767x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final h f12768y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static void a(MediaRouter2 mediaRouter2, RouteListingPreference routeListingPreference) {
            mediaRouter2.setRouteListingPreference(routeListingPreference);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends MediaRouter2.ControllerCallback {
        public c() {
        }

        @Override // android.media.MediaRouter2.ControllerCallback
        public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
            e.this.j(routingController);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends i.b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f12770f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final MediaRouter2.RoutingController f12771g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Messenger f12772h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Messenger f12773i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final Handler f12775k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public N4.g f12778o;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final SparseArray<m.c> f12774j = new SparseArray<>();
        public final AtomicInteger l = new AtomicInteger(1);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final N4.f f12776m = new Runnable() { // from class: N4.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f12786a.f12777n = -1;
            }
        };

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f12777n = -1;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends Handler {
            public a() {
                super(Looper.getMainLooper());
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i10 = message.what;
                int i11 = message.arg1;
                Object obj = message.obj;
                Bundle bundlePeekData = message.peekData();
                d dVar = d.this;
                m.c cVar = dVar.f12774j.get(i11);
                if (cVar == null) {
                    return;
                }
                dVar.f12774j.remove(i11);
                if (i10 == 3) {
                    cVar.b((Bundle) obj);
                } else {
                    if (i10 != 4) {
                        return;
                    }
                    if (bundlePeekData != null) {
                        bundlePeekData.getString("error");
                    }
                    cVar.a((Bundle) obj);
                }
            }
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [N4.f] */
        public d(MediaRouter2.RoutingController routingController, String str) {
            this.f12771g = routingController;
            this.f12770f = str;
            int i10 = e.f12758V;
            Bundle controlHints = routingController.getControlHints();
            Messenger messenger = controlHints == null ? null : (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
            this.f12772h = messenger;
            this.f12773i = messenger != null ? new Messenger(new a()) : null;
            this.f12775k = new Handler(Looper.getMainLooper());
        }

        @Override // N4.i.e
        public final void d() {
            this.f12771g.release();
        }

        @Override // N4.i.e
        public final void f(int i10) {
            MediaRouter2.RoutingController routingController = this.f12771g;
            if (routingController == null) {
                return;
            }
            routingController.setVolume(i10);
            this.f12777n = i10;
            Handler handler = this.f12775k;
            N4.f fVar = this.f12776m;
            handler.removeCallbacks(fVar);
            handler.postDelayed(fVar, 1000L);
        }

        @Override // N4.i.e
        public final void i(int i10) {
            MediaRouter2.RoutingController routingController = this.f12771g;
            if (routingController == null) {
                return;
            }
            int volume = this.f12777n;
            if (volume < 0) {
                volume = routingController.getVolume();
            }
            int iMax = Math.max(0, Math.min(volume + i10, routingController.getVolumeMax()));
            this.f12777n = iMax;
            routingController.setVolume(iMax);
            Handler handler = this.f12775k;
            N4.f fVar = this.f12776m;
            handler.removeCallbacks(fVar);
            handler.postDelayed(fVar, 1000L);
        }

        @Override // N4.i.b
        public final void m(String str) {
            MediaRoute2Info mediaRoute2InfoH;
            if (str == null || str.isEmpty() || (mediaRoute2InfoH = e.this.h(str)) == null) {
                return;
            }
            this.f12771g.selectRoute(mediaRoute2InfoH);
        }

        @Override // N4.i.b
        public final void n(String str) {
            MediaRoute2Info mediaRoute2InfoH;
            if (str == null || str.isEmpty() || (mediaRoute2InfoH = e.this.h(str)) == null) {
                return;
            }
            this.f12771g.deselectRoute(mediaRoute2InfoH);
        }

        @Override // N4.i.b
        public final void o(ArrayList arrayList) {
            if (arrayList.isEmpty()) {
                return;
            }
            String str = (String) arrayList.get(0);
            e eVar = e.this;
            MediaRoute2Info mediaRoute2InfoH = eVar.h(str);
            if (mediaRoute2InfoH == null) {
                return;
            }
            eVar.f12765j.transferTo(mediaRoute2InfoH);
        }
    }

    /* JADX INFO: renamed from: N4.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0123e extends i.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f12782b;

        public C0123e(String str, d dVar) {
            this.f12781a = str;
            this.f12782b = dVar;
        }

        @Override // N4.i.e
        public final void f(int i10) {
            d dVar;
            MediaRouter2.RoutingController routingController;
            Messenger messenger;
            String str = this.f12781a;
            if (str == null || (dVar = this.f12782b) == null || (routingController = dVar.f12771g) == null || routingController.isReleased() || (messenger = dVar.f12772h) == null) {
                return;
            }
            int andIncrement = dVar.l.getAndIncrement();
            Message messageObtain = Message.obtain();
            messageObtain.what = 7;
            messageObtain.arg1 = andIncrement;
            Bundle bundle = new Bundle();
            bundle.putInt("volume", i10);
            bundle.putString("routeId", str);
            messageObtain.setData(bundle);
            messageObtain.replyTo = dVar.f12773i;
            try {
                messenger.send(messageObtain);
            } catch (DeadObjectException | RemoteException unused) {
            }
        }

        @Override // N4.i.e
        public final void i(int i10) {
            d dVar;
            MediaRouter2.RoutingController routingController;
            Messenger messenger;
            String str = this.f12781a;
            if (str == null || (dVar = this.f12782b) == null || (routingController = dVar.f12771g) == null || routingController.isReleased() || (messenger = dVar.f12772h) == null) {
                return;
            }
            int andIncrement = dVar.l.getAndIncrement();
            Message messageObtain = Message.obtain();
            messageObtain.what = 8;
            messageObtain.arg1 = andIncrement;
            Bundle bundle = new Bundle();
            bundle.putInt("volume", i10);
            bundle.putString("routeId", str);
            messageObtain.setData(bundle);
            messageObtain.replyTo = dVar.f12773i;
            try {
                messenger.send(messageObtain);
            } catch (DeadObjectException | RemoteException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f extends MediaRouter2.RouteCallback {
        public f() {
        }

        @Override // android.media.MediaRouter2.RouteCallback
        public final void onRoutesAdded(List<MediaRoute2Info> list) {
            e.this.i();
        }

        @Override // android.media.MediaRouter2.RouteCallback
        public final void onRoutesChanged(List<MediaRoute2Info> list) {
            e.this.i();
        }

        @Override // android.media.MediaRouter2.RouteCallback
        public final void onRoutesRemoved(List<MediaRoute2Info> list) {
            e.this.i();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g extends MediaRouter2.RouteCallback {
        public g() {
        }

        @Override // android.media.MediaRouter2.RouteCallback
        public final void onRoutesUpdated(List<MediaRoute2Info> list) {
            e.this.i();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h extends MediaRouter2.TransferCallback {
        public h() {
        }

        @Override // android.media.MediaRouter2.TransferCallback
        public final void onStop(MediaRouter2.RoutingController routingController) {
            e eVar = e.this;
            eVar.f12764U = null;
            i.e eVar2 = (i.e) eVar.l.remove(routingController);
            if (eVar2 == null) {
                Objects.toString(routingController);
                return;
            }
            N4.a aVar = N4.a.this;
            if (eVar2 != aVar.f12721e) {
                int i10 = N4.a.f12710G;
                return;
            }
            m.g gVarC = aVar.c();
            if (aVar.h() != gVarC) {
                aVar.m(gVarC, 2, true);
            }
        }

        @Override // android.media.MediaRouter2.TransferCallback
        public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
            e eVar = e.this;
            m.g gVar = null;
            eVar.f12764U = null;
            ArrayMap arrayMap = eVar.l;
            arrayMap.remove(routingController);
            MediaRouter2.RoutingController systemController = eVar.f12765j.getSystemController();
            N4.a.d dVar = eVar.f12766k;
            if (routingController2 == systemController) {
                N4.a aVar = N4.a.this;
                m.g gVarC = aVar.c();
                if (aVar.h() != gVarC) {
                    aVar.m(gVarC, 3, true);
                    return;
                }
                return;
            }
            List<MediaRoute2Info> selectedRoutes = routingController2.getSelectedRoutes();
            if (selectedRoutes.isEmpty()) {
                return;
            }
            String id2 = selectedRoutes.get(0).getId();
            arrayMap.put(routingController2, eVar.new d(routingController2, id2));
            N4.a aVar2 = N4.a.this;
            for (m.g gVar2 : aVar2.f12726j) {
                if (gVar2.c() == aVar2.f12734s && TextUtils.equals(id2, gVar2.f12852b)) {
                    gVar = gVar2;
                    break;
                }
            }
            if (gVar != null) {
                aVar2.m(gVar, 3, true);
            }
            eVar.j(routingController2);
        }

        @Override // android.media.MediaRouter2.TransferCallback
        public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
            e.this.f12764U = null;
            Objects.toString(mediaRoute2Info);
        }
    }

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public e(Context context, N4.a.d dVar) {
        super(context, null);
        this.l = new ArrayMap();
        this.f12768y = new h();
        this.f12759H = new c();
        this.f12762Q = new ArrayList();
        this.f12763T = new ArrayMap();
        this.f12765j = MediaRouter2.getInstance(context);
        this.f12766k = dVar;
        this.f12760L = new A(new Handler(Looper.getMainLooper()));
        if (Build.VERSION.SDK_INT >= 34) {
            this.f12767x = new g();
        } else {
            this.f12767x = new f();
        }
    }

    @Override // N4.i
    public final i.b a(String str, i.f fVar) {
        Iterator it = this.l.entrySet().iterator();
        while (it.hasNext()) {
            d dVar = (d) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, dVar.f12770f)) {
                return dVar;
            }
        }
        return null;
    }

    @Override // N4.i
    public final i.e b(String str) {
        return new C0123e((String) this.f12763T.get(str), null);
    }

    @Override // N4.i
    public final i.e d(String str, String str2) {
        String str3 = (String) this.f12763T.get(str);
        for (d dVar : this.l.values()) {
            N4.g gVar = dVar.f12778o;
            if (TextUtils.equals(str2, gVar != null ? gVar.d() : dVar.f12771g.getId())) {
                return new C0123e(str3, dVar);
            }
        }
        return new C0123e(str3, null);
    }

    @Override // N4.i
    public final void e(N4.h hVar) {
        ArrayList<String> arrayList;
        l lVar;
        RouteDiscoveryPreference routeDiscoveryPreferenceBuild;
        int i10 = m.f12826c == null ? 0 : m.c().f12713C;
        c cVar = this.f12759H;
        h hVar2 = this.f12768y;
        MediaRouter2.RouteCallback routeCallback = this.f12767x;
        MediaRouter2 mediaRouter2 = this.f12765j;
        if (i10 <= 0) {
            mediaRouter2.unregisterRouteCallback(routeCallback);
            mediaRouter2.unregisterTransferCallback(hVar2);
            mediaRouter2.unregisterControllerCallback(cVar);
            return;
        }
        q qVar = m.c().f12737v;
        boolean z10 = qVar == null ? false : qVar.f12881d;
        if (hVar == null) {
            hVar = new N4.h(l.f12822c, false);
        }
        hVar.a();
        ArrayList<String> arrayListC = hVar.f12793b.c();
        if (!z10) {
            arrayListC.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!arrayListC.contains("android.media.intent.category.LIVE_AUDIO")) {
            arrayListC.add("android.media.intent.category.LIVE_AUDIO");
        }
        if (arrayListC.isEmpty()) {
            arrayList = null;
        } else {
            arrayList = null;
            for (String str : arrayListC) {
                if (str == null) {
                    throw new IllegalArgumentException("category must not be null");
                }
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        if (arrayList == null) {
            lVar = l.f12822c;
        } else {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("controlCategories", arrayList);
            lVar = new l(bundle, arrayList);
        }
        boolean zB = hVar.b();
        if (lVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("selector", lVar.f12823a);
        bundle2.putBoolean("activeScan", zB);
        lVar.a();
        if (lVar.f12824b.contains(null)) {
            routeDiscoveryPreferenceBuild = new RouteDiscoveryPreference.Builder(new ArrayList(), false).build();
        } else {
            boolean z11 = bundle2.getBoolean("activeScan");
            ArrayList arrayList2 = new ArrayList();
            for (String str2 : lVar.c()) {
                str2.getClass();
                switch (str2) {
                    case "android.media.intent.category.REMOTE_PLAYBACK":
                        str2 = "android.media.route.feature.REMOTE_PLAYBACK";
                        break;
                    case "android.media.intent.category.LIVE_AUDIO":
                        str2 = "android.media.route.feature.LIVE_AUDIO";
                        break;
                    case "android.media.intent.category.LIVE_VIDEO":
                        str2 = "android.media.route.feature.LIVE_VIDEO";
                        break;
                    case "android.media.intent.category.REMOTE_AUDIO_PLAYBACK":
                        str2 = "android.media.route.feature.REMOTE_AUDIO_PLAYBACK";
                        break;
                    case "android.media.intent.category.REMOTE_VIDEO_PLAYBACK":
                        str2 = "android.media.route.feature.REMOTE_VIDEO_PLAYBACK";
                        break;
                }
                arrayList2.add(str2);
            }
            routeDiscoveryPreferenceBuild = new RouteDiscoveryPreference.Builder(arrayList2, z11).build();
        }
        A a10 = this.f12760L;
        mediaRouter2.registerRouteCallback(a10, routeCallback, routeDiscoveryPreferenceBuild);
        mediaRouter2.registerTransferCallback(a10, hVar2);
        mediaRouter2.registerControllerCallback(a10, cVar);
    }

    public final MediaRoute2Info h(String str) {
        if (str == null) {
            return null;
        }
        for (MediaRoute2Info mediaRoute2Info : this.f12762Q) {
            if (TextUtils.equals(mediaRoute2Info.getId(), str)) {
                return mediaRoute2Info;
            }
        }
        return null;
    }

    public final void i() {
        ArrayList arrayList = new ArrayList();
        ArraySet arraySet = new ArraySet();
        for (MediaRoute2Info mediaRoute2Info : this.f12765j.getRoutes()) {
            if (mediaRoute2Info != null && !arraySet.contains(mediaRoute2Info) && !mediaRoute2Info.isSystemRoute()) {
                if (this.f12761M) {
                    if (!mediaRoute2Info.getId().startsWith(this.f12794a.getPackageName() + "/")) {
                    }
                }
                arraySet.add(mediaRoute2Info);
                arrayList.add(mediaRoute2Info);
            }
        }
        if (arrayList.equals(this.f12762Q)) {
            return;
        }
        this.f12762Q = arrayList;
        ArrayMap arrayMap = this.f12763T;
        arrayMap.clear();
        for (MediaRoute2Info mediaRoute2Info2 : this.f12762Q) {
            Bundle extras = mediaRoute2Info2.getExtras();
            if (extras == null || extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") == null) {
                mediaRoute2Info2.toString();
            } else {
                arrayMap.put(mediaRoute2Info2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            }
        }
        ArrayList<N4.g> arrayList2 = new ArrayList();
        Iterator it = this.f12762Q.iterator();
        while (it.hasNext()) {
            N4.g gVarB = o.b((MediaRoute2Info) it.next());
            if (gVarB != null) {
                arrayList2.add(gVarB);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (!arrayList2.isEmpty()) {
            for (N4.g gVar : arrayList2) {
                if (gVar == null) {
                    throw new IllegalArgumentException("route must not be null");
                }
                if (arrayList3.contains(gVar)) {
                    throw new IllegalArgumentException("route descriptor already added");
                }
                arrayList3.add(gVar);
            }
        }
        f(new k(arrayList3, true));
    }

    public final void j(MediaRouter2.RoutingController routingController) {
        N4.g.a aVar;
        d dVar = (d) this.l.get(routingController);
        if (dVar == null) {
            Objects.toString(routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            routingController.toString();
            return;
        }
        ArrayList arrayListA = o.a(selectedRoutes);
        N4.g gVarB = o.b(selectedRoutes.get(0));
        Bundle controlHints = routingController.getControlHints();
        String string = this.f12794a.getString(R.string.mr_dialog_default_group_name);
        N4.g gVar = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    gVar = new N4.g(bundle);
                }
            } catch (Exception unused) {
            }
        }
        if (gVar == null) {
            aVar = new N4.g.a(routingController.getId(), string);
            Bundle bundle2 = aVar.f12788a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            aVar = new N4.g.a(gVar);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = aVar.f12788a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        aVar.f12790c.clear();
        aVar.a(gVarB.b());
        aVar.f12789b.clear();
        aVar.b(arrayListA);
        N4.g gVarC = aVar.c();
        ArrayList arrayListA2 = o.a(routingController.getSelectableRoutes());
        ArrayList arrayListA3 = o.a(routingController.getDeselectableRoutes());
        k kVar = this.f12800g;
        if (kVar == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<N4.g> list = kVar.f12820a;
        if (!list.isEmpty()) {
            for (N4.g gVar2 : list) {
                String strD = gVar2.d();
                arrayList.add(new i.b.a(gVar2, arrayListA.contains(strD) ? 3 : 1, arrayListA3.contains(strD), arrayListA2.contains(strD), true));
            }
        }
        dVar.f12778o = gVarC;
        dVar.l(gVarC, arrayList);
    }
}

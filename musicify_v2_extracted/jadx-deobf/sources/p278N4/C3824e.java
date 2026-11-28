package p278N4;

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
import p216K3.ExecutorC3153A;

/* JADX INFO: renamed from: N4.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3824e extends AbstractC3828i {

    /* JADX INFO: renamed from: V */
    public static final /* synthetic */ int f12914V = 0;

    /* JADX INFO: renamed from: H */
    public final c f12915H;

    /* JADX INFO: renamed from: L */
    public final ExecutorC3153A f12916L;

    /* JADX INFO: renamed from: M */
    public boolean f12917M;

    /* JADX INFO: renamed from: Q */
    public ArrayList f12918Q;

    /* JADX INFO: renamed from: T */
    public final ArrayMap f12919T;

    /* JADX INFO: renamed from: U */
    public String f12920U;

    /* JADX INFO: renamed from: j */
    public final MediaRouter2 f12921j;

    /* JADX INFO: renamed from: k */
    public final C3820a.d f12922k;

    /* JADX INFO: renamed from: l */
    public final ArrayMap f12923l;

    /* JADX INFO: renamed from: x */
    public final MediaRouter2.RouteCallback f12924x;

    /* JADX INFO: renamed from: y */
    public final h f12925y;

    /* JADX INFO: renamed from: N4.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m5846a(MediaRouter2 mediaRouter2, RouteListingPreference routeListingPreference) {
            mediaRouter2.setRouteListingPreference(routeListingPreference);
        }
    }

    /* JADX INFO: renamed from: N4.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
    }

    /* JADX INFO: renamed from: N4.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends MediaRouter2.ControllerCallback {
        public c() {
        }

        @Override // android.media.MediaRouter2.ControllerCallback
        public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
            C3824e.this.m5845j(routingController);
        }
    }

    /* JADX INFO: renamed from: N4.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends AbstractC3828i.b {

        /* JADX INFO: renamed from: f */
        public final String f12927f;

        /* JADX INFO: renamed from: g */
        public final MediaRouter2.RoutingController f12928g;

        /* JADX INFO: renamed from: h */
        public final Messenger f12929h;

        /* JADX INFO: renamed from: i */
        public final Messenger f12930i;

        /* JADX INFO: renamed from: k */
        public final Handler f12932k;

        /* JADX INFO: renamed from: o */
        public C3826g f12936o;

        /* JADX INFO: renamed from: j */
        public final SparseArray<C3832m.c> f12931j = new SparseArray<>();

        /* JADX INFO: renamed from: l */
        public final AtomicInteger f12933l = new AtomicInteger(1);

        /* JADX INFO: renamed from: m */
        public final RunnableC3825f f12934m = new Runnable() { // from class: N4.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f12944a.f12935n = -1;
            }
        };

        /* JADX INFO: renamed from: n */
        public int f12935n = -1;

        /* JADX INFO: renamed from: N4.e$d$a */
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
                C3832m.c cVar = dVar.f12931j.get(i11);
                if (cVar == null) {
                    return;
                }
                dVar.f12931j.remove(i11);
                if (i10 == 3) {
                    cVar.mo5892b((Bundle) obj);
                } else {
                    if (i10 != 4) {
                        return;
                    }
                    if (bundlePeekData != null) {
                        bundlePeekData.getString("error");
                    }
                    cVar.mo5891a((Bundle) obj);
                }
            }
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [N4.f] */
        public d(MediaRouter2.RoutingController routingController, String str) {
            this.f12928g = routingController;
            this.f12927f = str;
            int i10 = C3824e.f12914V;
            Bundle controlHints = routingController.getControlHints();
            Messenger messenger = controlHints == null ? null : (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
            this.f12929h = messenger;
            this.f12930i = messenger != null ? new Messenger(new a()) : null;
            this.f12932k = new Handler(Looper.getMainLooper());
        }

        @Override // p278N4.AbstractC3828i.e
        /* JADX INFO: renamed from: d */
        public final void mo5847d() {
            this.f12928g.release();
        }

        @Override // p278N4.AbstractC3828i.e
        /* JADX INFO: renamed from: f */
        public final void mo5848f(int i10) {
            MediaRouter2.RoutingController routingController = this.f12928g;
            if (routingController == null) {
                return;
            }
            routingController.setVolume(i10);
            this.f12935n = i10;
            Handler handler = this.f12932k;
            RunnableC3825f runnableC3825f = this.f12934m;
            handler.removeCallbacks(runnableC3825f);
            handler.postDelayed(runnableC3825f, 1000L);
        }

        @Override // p278N4.AbstractC3828i.e
        /* JADX INFO: renamed from: i */
        public final void mo5849i(int i10) {
            MediaRouter2.RoutingController routingController = this.f12928g;
            if (routingController == null) {
                return;
            }
            int volume = this.f12935n;
            if (volume < 0) {
                volume = routingController.getVolume();
            }
            int iMax = Math.max(0, Math.min(volume + i10, routingController.getVolumeMax()));
            this.f12935n = iMax;
            routingController.setVolume(iMax);
            Handler handler = this.f12932k;
            RunnableC3825f runnableC3825f = this.f12934m;
            handler.removeCallbacks(runnableC3825f);
            handler.postDelayed(runnableC3825f, 1000L);
        }

        @Override // p278N4.AbstractC3828i.b
        /* JADX INFO: renamed from: m */
        public final void mo5850m(String str) {
            MediaRoute2Info mediaRoute2InfoM5843h;
            if (str == null || str.isEmpty() || (mediaRoute2InfoM5843h = C3824e.this.m5843h(str)) == null) {
                return;
            }
            this.f12928g.selectRoute(mediaRoute2InfoM5843h);
        }

        @Override // p278N4.AbstractC3828i.b
        /* JADX INFO: renamed from: n */
        public final void mo5851n(String str) {
            MediaRoute2Info mediaRoute2InfoM5843h;
            if (str == null || str.isEmpty() || (mediaRoute2InfoM5843h = C3824e.this.m5843h(str)) == null) {
                return;
            }
            this.f12928g.deselectRoute(mediaRoute2InfoM5843h);
        }

        @Override // p278N4.AbstractC3828i.b
        /* JADX INFO: renamed from: o */
        public final void mo5852o(ArrayList arrayList) {
            if (arrayList.isEmpty()) {
                return;
            }
            String str = (String) arrayList.get(0);
            C3824e c3824e = C3824e.this;
            MediaRoute2Info mediaRoute2InfoM5843h = c3824e.m5843h(str);
            if (mediaRoute2InfoM5843h == null) {
                return;
            }
            c3824e.f12921j.transferTo(mediaRoute2InfoM5843h);
        }
    }

    /* JADX INFO: renamed from: N4.e$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e extends AbstractC3828i.e {

        /* JADX INFO: renamed from: a */
        public final String f12939a;

        /* JADX INFO: renamed from: b */
        public final d f12940b;

        public e(String str, d dVar) {
            this.f12939a = str;
            this.f12940b = dVar;
        }

        @Override // p278N4.AbstractC3828i.e
        /* JADX INFO: renamed from: f */
        public final void mo5848f(int i10) {
            d dVar;
            MediaRouter2.RoutingController routingController;
            Messenger messenger;
            String str = this.f12939a;
            if (str == null || (dVar = this.f12940b) == null || (routingController = dVar.f12928g) == null || routingController.isReleased() || (messenger = dVar.f12929h) == null) {
                return;
            }
            int andIncrement = dVar.f12933l.getAndIncrement();
            Message messageObtain = Message.obtain();
            messageObtain.what = 7;
            messageObtain.arg1 = andIncrement;
            Bundle bundle = new Bundle();
            bundle.putInt("volume", i10);
            bundle.putString("routeId", str);
            messageObtain.setData(bundle);
            messageObtain.replyTo = dVar.f12930i;
            try {
                messenger.send(messageObtain);
            } catch (DeadObjectException | RemoteException unused) {
            }
        }

        @Override // p278N4.AbstractC3828i.e
        /* JADX INFO: renamed from: i */
        public final void mo5849i(int i10) {
            d dVar;
            MediaRouter2.RoutingController routingController;
            Messenger messenger;
            String str = this.f12939a;
            if (str == null || (dVar = this.f12940b) == null || (routingController = dVar.f12928g) == null || routingController.isReleased() || (messenger = dVar.f12929h) == null) {
                return;
            }
            int andIncrement = dVar.f12933l.getAndIncrement();
            Message messageObtain = Message.obtain();
            messageObtain.what = 8;
            messageObtain.arg1 = andIncrement;
            Bundle bundle = new Bundle();
            bundle.putInt("volume", i10);
            bundle.putString("routeId", str);
            messageObtain.setData(bundle);
            messageObtain.replyTo = dVar.f12930i;
            try {
                messenger.send(messageObtain);
            } catch (DeadObjectException | RemoteException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: N4.e$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f extends MediaRouter2.RouteCallback {
        public f() {
        }

        @Override // android.media.MediaRouter2.RouteCallback
        public final void onRoutesAdded(List<MediaRoute2Info> list) {
            C3824e.this.m5844i();
        }

        @Override // android.media.MediaRouter2.RouteCallback
        public final void onRoutesChanged(List<MediaRoute2Info> list) {
            C3824e.this.m5844i();
        }

        @Override // android.media.MediaRouter2.RouteCallback
        public final void onRoutesRemoved(List<MediaRoute2Info> list) {
            C3824e.this.m5844i();
        }
    }

    /* JADX INFO: renamed from: N4.e$g */
    /* JADX INFO: compiled from: MusicApp */
    public class g extends MediaRouter2.RouteCallback {
        public g() {
        }

        @Override // android.media.MediaRouter2.RouteCallback
        public final void onRoutesUpdated(List<MediaRoute2Info> list) {
            C3824e.this.m5844i();
        }
    }

    /* JADX INFO: renamed from: N4.e$h */
    /* JADX INFO: compiled from: MusicApp */
    public class h extends MediaRouter2.TransferCallback {
        public h() {
        }

        @Override // android.media.MediaRouter2.TransferCallback
        public final void onStop(MediaRouter2.RoutingController routingController) {
            C3824e c3824e = C3824e.this;
            c3824e.f12920U = null;
            AbstractC3828i.e eVar = (AbstractC3828i.e) c3824e.f12923l.remove(routingController);
            if (eVar == null) {
                Objects.toString(routingController);
                return;
            }
            C3820a c3820a = C3820a.this;
            if (eVar != c3820a.f12875e) {
                int i10 = C3820a.f12864G;
                return;
            }
            C3832m.g gVarM5819c = c3820a.m5819c();
            if (c3820a.m5824h() != gVarM5819c) {
                c3820a.m5829m(gVarM5819c, 2, true);
            }
        }

        @Override // android.media.MediaRouter2.TransferCallback
        public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
            C3824e c3824e = C3824e.this;
            C3832m.g gVar = null;
            c3824e.f12920U = null;
            ArrayMap arrayMap = c3824e.f12923l;
            arrayMap.remove(routingController);
            MediaRouter2.RoutingController systemController = c3824e.f12921j.getSystemController();
            C3820a.d dVar = c3824e.f12922k;
            if (routingController2 == systemController) {
                C3820a c3820a = C3820a.this;
                C3832m.g gVarM5819c = c3820a.m5819c();
                if (c3820a.m5824h() != gVarM5819c) {
                    c3820a.m5829m(gVarM5819c, 3, true);
                    return;
                }
                return;
            }
            List<MediaRoute2Info> selectedRoutes = routingController2.getSelectedRoutes();
            if (selectedRoutes.isEmpty()) {
                return;
            }
            String id2 = selectedRoutes.get(0).getId();
            arrayMap.put(routingController2, c3824e.new d(routingController2, id2));
            C3820a c3820a2 = C3820a.this;
            for (C3832m.g gVar2 : c3820a2.f12880j) {
                if (gVar2.m5900c() == c3820a2.f12889s && TextUtils.equals(id2, gVar2.f13011b)) {
                    gVar = gVar2;
                    break;
                }
            }
            if (gVar != null) {
                c3820a2.m5829m(gVar, 3, true);
            }
            c3824e.m5845j(routingController2);
        }

        @Override // android.media.MediaRouter2.TransferCallback
        public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
            C3824e.this.f12920U = null;
            Objects.toString(mediaRoute2Info);
        }
    }

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public C3824e(Context context, C3820a.d dVar) {
        super(context, null);
        this.f12923l = new ArrayMap();
        this.f12925y = new h();
        this.f12915H = new c();
        this.f12918Q = new ArrayList();
        this.f12919T = new ArrayMap();
        this.f12921j = MediaRouter2.getInstance(context);
        this.f12922k = dVar;
        this.f12916L = new ExecutorC3153A(new Handler(Looper.getMainLooper()));
        if (Build.VERSION.SDK_INT >= 34) {
            this.f12924x = new g();
        } else {
            this.f12924x = new f();
        }
    }

    @Override // p278N4.AbstractC3828i
    /* JADX INFO: renamed from: a */
    public final AbstractC3828i.b mo5839a(String str, AbstractC3828i.f fVar) {
        Iterator it = this.f12923l.entrySet().iterator();
        while (it.hasNext()) {
            d dVar = (d) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, dVar.f12927f)) {
                return dVar;
            }
        }
        return null;
    }

    @Override // p278N4.AbstractC3828i
    /* JADX INFO: renamed from: b */
    public final AbstractC3828i.e mo5840b(String str) {
        return new e((String) this.f12919T.get(str), null);
    }

    @Override // p278N4.AbstractC3828i
    /* JADX INFO: renamed from: d */
    public final AbstractC3828i.e mo5841d(String str, String str2) {
        String str3 = (String) this.f12919T.get(str);
        for (d dVar : this.f12923l.values()) {
            C3826g c3826g = dVar.f12936o;
            if (TextUtils.equals(str2, c3826g != null ? c3826g.m5856d() : dVar.f12928g.getId())) {
                return new e(str3, dVar);
            }
        }
        return new e(str3, null);
    }

    @Override // p278N4.AbstractC3828i
    /* JADX INFO: renamed from: e */
    public final void mo5842e(C3827h c3827h) {
        ArrayList<String> arrayList;
        C3831l c3831l;
        RouteDiscoveryPreference routeDiscoveryPreferenceBuild;
        int i10 = C3832m.f12984c == null ? 0 : C3832m.m5879c().f12867C;
        c cVar = this.f12915H;
        h hVar = this.f12925y;
        MediaRouter2.RouteCallback routeCallback = this.f12924x;
        MediaRouter2 mediaRouter2 = this.f12921j;
        if (i10 <= 0) {
            mediaRouter2.unregisterRouteCallback(routeCallback);
            mediaRouter2.unregisterTransferCallback(hVar);
            mediaRouter2.unregisterControllerCallback(cVar);
            return;
        }
        C3836q c3836q = C3832m.m5879c().f12892v;
        boolean z10 = c3836q == null ? false : c3836q.f13041d;
        if (c3827h == null) {
            c3827h = new C3827h(C3831l.f12980c, false);
        }
        c3827h.m5861a();
        ArrayList<String> arrayListM5875c = c3827h.f12951b.m5875c();
        if (!z10) {
            arrayListM5875c.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!arrayListM5875c.contains("android.media.intent.category.LIVE_AUDIO")) {
            arrayListM5875c.add("android.media.intent.category.LIVE_AUDIO");
        }
        if (arrayListM5875c.isEmpty()) {
            arrayList = null;
        } else {
            arrayList = null;
            for (String str : arrayListM5875c) {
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
            c3831l = C3831l.f12980c;
        } else {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("controlCategories", arrayList);
            c3831l = new C3831l(bundle, arrayList);
        }
        boolean zM5862b = c3827h.m5862b();
        if (c3831l == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("selector", c3831l.f12981a);
        bundle2.putBoolean("activeScan", zM5862b);
        c3831l.m5874a();
        if (c3831l.f12982b.contains(null)) {
            routeDiscoveryPreferenceBuild = new RouteDiscoveryPreference.Builder(new ArrayList(), false).build();
        } else {
            boolean z11 = bundle2.getBoolean("activeScan");
            ArrayList arrayList2 = new ArrayList();
            for (String str2 : c3831l.m5875c()) {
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
        ExecutorC3153A executorC3153A = this.f12916L;
        mediaRouter2.registerRouteCallback(executorC3153A, routeCallback, routeDiscoveryPreferenceBuild);
        mediaRouter2.registerTransferCallback(executorC3153A, hVar);
        mediaRouter2.registerControllerCallback(executorC3153A, cVar);
    }

    /* JADX INFO: renamed from: h */
    public final MediaRoute2Info m5843h(String str) {
        if (str == null) {
            return null;
        }
        for (MediaRoute2Info mediaRoute2Info : this.f12918Q) {
            if (TextUtils.equals(mediaRoute2Info.getId(), str)) {
                return mediaRoute2Info;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final void m5844i() {
        ArrayList arrayList = new ArrayList();
        ArraySet arraySet = new ArraySet();
        for (MediaRoute2Info mediaRoute2Info : this.f12921j.getRoutes()) {
            if (mediaRoute2Info != null && !arraySet.contains(mediaRoute2Info) && !mediaRoute2Info.isSystemRoute()) {
                if (this.f12917M) {
                    if (!mediaRoute2Info.getId().startsWith(this.f12952a.getPackageName() + "/")) {
                    }
                }
                arraySet.add(mediaRoute2Info);
                arrayList.add(mediaRoute2Info);
            }
        }
        if (arrayList.equals(this.f12918Q)) {
            return;
        }
        this.f12918Q = arrayList;
        ArrayMap arrayMap = this.f12919T;
        arrayMap.clear();
        for (MediaRoute2Info mediaRoute2Info2 : this.f12918Q) {
            Bundle extras = mediaRoute2Info2.getExtras();
            if (extras == null || extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") == null) {
                mediaRoute2Info2.toString();
            } else {
                arrayMap.put(mediaRoute2Info2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            }
        }
        ArrayList<C3826g> arrayList2 = new ArrayList();
        Iterator it = this.f12918Q.iterator();
        while (it.hasNext()) {
            C3826g c3826gM5912b = C3834o.m5912b((MediaRoute2Info) it.next());
            if (c3826gM5912b != null) {
                arrayList2.add(c3826gM5912b);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (!arrayList2.isEmpty()) {
            for (C3826g c3826g : arrayList2) {
                if (c3826g == null) {
                    throw new IllegalArgumentException("route must not be null");
                }
                if (arrayList3.contains(c3826g)) {
                    throw new IllegalArgumentException("route descriptor already added");
                }
                arrayList3.add(c3826g);
            }
        }
        m5864f(new C3830k(arrayList3, true));
    }

    /* JADX INFO: renamed from: j */
    public final void m5845j(MediaRouter2.RoutingController routingController) {
        C3826g.a aVar;
        d dVar = (d) this.f12923l.get(routingController);
        if (dVar == null) {
            Objects.toString(routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            routingController.toString();
            return;
        }
        ArrayList arrayListM5911a = C3834o.m5911a(selectedRoutes);
        C3826g c3826gM5912b = C3834o.m5912b(selectedRoutes.get(0));
        Bundle controlHints = routingController.getControlHints();
        String string = this.f12952a.getString(R.string.mr_dialog_default_group_name);
        C3826g c3826g = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    c3826g = new C3826g(bundle);
                }
            } catch (Exception unused) {
            }
        }
        if (c3826g == null) {
            aVar = new C3826g.a(routingController.getId(), string);
            Bundle bundle2 = aVar.f12946a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            aVar = new C3826g.a(c3826g);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = aVar.f12946a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        aVar.f12948c.clear();
        aVar.m5858a(c3826gM5912b.m5854b());
        aVar.f12947b.clear();
        aVar.m5859b(arrayListM5911a);
        C3826g c3826gM5860c = aVar.m5860c();
        ArrayList arrayListM5911a2 = C3834o.m5911a(routingController.getSelectableRoutes());
        ArrayList arrayListM5911a3 = C3834o.m5911a(routingController.getDeselectableRoutes());
        C3830k c3830k = this.f12958g;
        if (c3830k == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<C3826g> list = c3830k.f12978a;
        if (!list.isEmpty()) {
            for (C3826g c3826g2 : list) {
                String strM5856d = c3826g2.m5856d();
                arrayList.add(new AbstractC3828i.b.a(c3826g2, arrayListM5911a.contains(strM5856d) ? 3 : 1, arrayListM5911a3.contains(strM5856d), arrayListM5911a2.contains(strM5856d), true));
            }
        }
        dVar.f12936o = c3826gM5860c;
        dVar.m5868l(c3826gM5860c, arrayList);
    }
}

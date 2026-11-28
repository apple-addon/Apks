package p278N4;

import android.content.Context;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.util.Log;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.playback.C13449BR;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Objects;
import p108F.C1199a;
import p196J4.RunnableC2674b;
import p278N4.C3820a.d;
import p399T1.C6265c;
import p922w2.C24287b;

/* JADX INFO: renamed from: N4.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3832m {

    /* JADX INFO: renamed from: c */
    public static C3820a f12984c;

    /* JADX INFO: renamed from: a */
    public final Context f12985a;

    /* JADX INFO: renamed from: b */
    public final ArrayList<b> f12986b = new ArrayList<>();

    /* JADX INFO: renamed from: N4.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        @Deprecated
        public void onRouteSelected(C3832m c3832m, g gVar) {
        }

        @Deprecated
        public void onRouteUnselected(C3832m c3832m, g gVar) {
        }

        public void onRouteSelected(C3832m c3832m, g gVar, int i10) {
            onRouteSelected(c3832m, gVar);
        }

        public void onRouteUnselected(C3832m c3832m, g gVar, int i10) {
            onRouteUnselected(c3832m, gVar);
        }

        public void onRouteSelected(C3832m c3832m, g gVar, int i10, g gVar2) {
            onRouteSelected(c3832m, gVar, i10);
        }

        public void onProviderAdded(C3832m c3832m, f fVar) {
        }

        public void onProviderChanged(C3832m c3832m, f fVar) {
        }

        public void onProviderRemoved(C3832m c3832m, f fVar) {
        }

        public void onRouteAdded(C3832m c3832m, g gVar) {
        }

        public void onRouteChanged(C3832m c3832m, g gVar) {
        }

        public void onRoutePresentationDisplayChanged(C3832m c3832m, g gVar) {
        }

        public void onRouteRemoved(C3832m c3832m, g gVar) {
        }

        public void onRouteVolumeChanged(C3832m c3832m, g gVar) {
        }

        public void onRouterParamsChanged(C3832m c3832m, C3836q c3836q) {
        }

        public void onRouteConnected(C3832m c3832m, g gVar, g gVar2) {
        }

        public void onRouteDisconnected(C3832m c3832m, g gVar, g gVar2, int i10) {
        }
    }

    /* JADX INFO: renamed from: N4.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C3832m f12987a;

        /* JADX INFO: renamed from: b */
        public final a f12988b;

        /* JADX INFO: renamed from: c */
        public C3831l f12989c = C3831l.f12980c;

        /* JADX INFO: renamed from: d */
        public int f12990d;

        /* JADX INFO: renamed from: e */
        public long f12991e;

        public b(C3832m c3832m, a aVar) {
            this.f12987a = c3832m;
            this.f12988b = aVar;
        }
    }

    /* JADX INFO: renamed from: N4.m$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends g {

        /* JADX INFO: renamed from: w */
        public final ArrayList f12992w;

        /* JADX INFO: renamed from: x */
        public final C1199a f12993x;

        public d(f fVar, String str, String str2) {
            super(fVar, str, str2, false);
            this.f12992w = new ArrayList();
            this.f12993x = new C1199a();
        }

        /* JADX INFO: renamed from: n */
        public final boolean m5893n() {
            C3832m.m5878b();
            return C3832m.m5879c().m5821e().contains(this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: o */
        public final boolean m5894o(g gVar) {
            AbstractC3828i.b.a aVar = (AbstractC3828i.b.a) this.f12993x.get(gVar.f13012c);
            return aVar != null && aVar.f12968d;
        }

        /* JADX INFO: renamed from: p */
        public final void m5895p(ArrayList arrayList) {
            g gVar;
            this.f13031v.clear();
            ArrayList arrayList2 = this.f12992w;
            arrayList2.clear();
            C1199a c1199a = this.f12993x;
            c1199a.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AbstractC3828i.b.a aVar = (AbstractC3828i.b.a) it.next();
                String strM5856d = aVar.f12965a.m5856d();
                Iterator it2 = this.f13010a.f13006b.iterator();
                do {
                    if (!it2.hasNext()) {
                        gVar = null;
                        break;
                    }
                    gVar = (g) it2.next();
                } while (!gVar.f13011b.equals(strM5856d));
                if (gVar != null) {
                    arrayList2.add(gVar);
                    c1199a.put(gVar.f13012c, aVar);
                    int i10 = aVar.f12966b;
                    if (i10 == 2 || i10 == 3) {
                        this.f13031v.add(gVar);
                    }
                }
            }
            C3832m.m5879c().f12871a.m5837b(C13449BR.isTabletPortrait, this);
        }
    }

    /* JADX INFO: renamed from: N4.m$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final AbstractC3828i.e f12994a;

        /* JADX INFO: renamed from: b */
        public final int f12995b;

        /* JADX INFO: renamed from: c */
        public final boolean f12996c;

        /* JADX INFO: renamed from: d */
        public final g f12997d;

        /* JADX INFO: renamed from: e */
        public final g f12998e;

        /* JADX INFO: renamed from: f */
        public final g f12999f;

        /* JADX INFO: renamed from: g */
        public final ArrayList f13000g;

        /* JADX INFO: renamed from: h */
        public final WeakReference<C3820a> f13001h;

        /* JADX INFO: renamed from: i */
        public C6265c.d f13002i = null;

        /* JADX INFO: renamed from: j */
        public boolean f13003j = false;

        /* JADX INFO: renamed from: k */
        public boolean f13004k = false;

        public e(C3820a c3820a, g gVar, AbstractC3828i.e eVar, int i10, boolean z10, g gVar2, ArrayList arrayList) {
            this.f13001h = new WeakReference<>(c3820a);
            this.f12998e = gVar;
            this.f12994a = eVar;
            this.f12995b = i10;
            this.f12996c = z10;
            this.f12997d = c3820a.f12874d;
            this.f12999f = gVar2;
            this.f13000g = arrayList != null ? new ArrayList(arrayList) : null;
            c3820a.f12871a.postDelayed(new RunnableC2674b(this, 1), 15000L);
        }

        /* JADX INFO: renamed from: a */
        public final void m5896a() {
            if (this.f13003j || this.f13004k) {
                return;
            }
            this.f13004k = true;
            AbstractC3828i.e eVar = this.f12994a;
            if (eVar != null) {
                eVar.mo5871h(0);
                eVar.mo5847d();
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m5897b() {
            C6265c.d dVar;
            d dVarM5899a;
            C3832m.m5878b();
            if (this.f13003j || this.f13004k) {
                return;
            }
            WeakReference<C3820a> weakReference = this.f13001h;
            C3820a c3820a = weakReference.get();
            if (c3820a == null || c3820a.f12877g != this || ((dVar = this.f13002i) != null && dVar.isCancelled())) {
                m5896a();
                return;
            }
            this.f13003j = true;
            c3820a.f12877g = null;
            C3820a c3820a2 = weakReference.get();
            int i10 = this.f12995b;
            g gVar = this.f12997d;
            if (c3820a2 != null && c3820a2.f12874d == gVar) {
                Message messageObtainMessage = c3820a2.f12871a.obtainMessage(C13449BR.isUberHeader, gVar);
                messageObtainMessage.arg1 = i10;
                messageObtainMessage.sendToTarget();
                AbstractC3828i.e eVar = c3820a2.f12875e;
                if (eVar != null) {
                    eVar.mo5871h(i10);
                    c3820a2.f12875e.mo5847d();
                }
                HashMap map = c3820a2.f12872b;
                if (!map.isEmpty()) {
                    for (AbstractC3828i.e eVar2 : map.values()) {
                        eVar2.mo5871h(i10);
                        eVar2.mo5847d();
                    }
                    map.clear();
                }
                c3820a2.f12875e = null;
            }
            C3820a c3820a3 = weakReference.get();
            if (c3820a3 == null) {
                return;
            }
            g gVar2 = this.f12998e;
            c3820a3.f12874d = gVar2;
            c3820a3.f12875e = this.f12994a;
            boolean z10 = this.f12996c;
            C3820a.b bVar = c3820a3.f12871a;
            g gVar3 = this.f12999f;
            if (gVar3 == null) {
                bVar.getClass();
                Message messageObtainMessage2 = bVar.obtainMessage(C13449BR.isTrackActionVisible, new C3820a.i(gVar, gVar2, z10));
                messageObtainMessage2.arg1 = i10;
                messageObtainMessage2.sendToTarget();
            } else {
                bVar.getClass();
                Message messageObtainMessage3 = bVar.obtainMessage(C13449BR.isUsedInSwipingLists, new C3820a.i(gVar3, gVar2, z10));
                messageObtainMessage3.arg1 = i10;
                messageObtainMessage3.sendToTarget();
            }
            c3820a3.f12872b.clear();
            c3820a3.m5826j();
            c3820a3.m5831o();
            ArrayList arrayList = this.f13000g;
            if (arrayList == null || (dVarM5899a = c3820a3.f12874d.m5899a()) == null) {
                return;
            }
            dVarM5899a.m5895p(arrayList);
        }
    }

    /* JADX INFO: renamed from: N4.m$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final AbstractC3828i f13005a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f13006b = new ArrayList();

        /* JADX INFO: renamed from: c */
        public final boolean f13007c;

        /* JADX INFO: renamed from: d */
        public final AbstractC3828i.d f13008d;

        /* JADX INFO: renamed from: e */
        public C3830k f13009e;

        public f(AbstractC3828i abstractC3828i, boolean z10) {
            this.f13005a = abstractC3828i;
            this.f13008d = abstractC3828i.f12953b;
            this.f13007c = z10;
        }

        public final String toString() {
            return "MediaRouter.RouteProviderInfo{ packageName=" + this.f13008d.f12971a.getPackageName() + " }";
        }
    }

    /* JADX INFO: renamed from: N4.m$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g {

        /* JADX INFO: renamed from: a */
        public final f f13010a;

        /* JADX INFO: renamed from: b */
        public final String f13011b;

        /* JADX INFO: renamed from: c */
        public final String f13012c;

        /* JADX INFO: renamed from: d */
        public String f13013d;

        /* JADX INFO: renamed from: e */
        public String f13014e;

        /* JADX INFO: renamed from: f */
        public Uri f13015f;

        /* JADX INFO: renamed from: g */
        public boolean f13016g;

        /* JADX INFO: renamed from: h */
        public final boolean f13017h;

        /* JADX INFO: renamed from: i */
        public int f13018i;

        /* JADX INFO: renamed from: j */
        public boolean f13019j;

        /* JADX INFO: renamed from: l */
        public int f13021l;

        /* JADX INFO: renamed from: m */
        public int f13022m;

        /* JADX INFO: renamed from: n */
        public int f13023n;

        /* JADX INFO: renamed from: o */
        public int f13024o;

        /* JADX INFO: renamed from: p */
        public int f13025p;

        /* JADX INFO: renamed from: q */
        public int f13026q;

        /* JADX INFO: renamed from: s */
        public Bundle f13028s;

        /* JADX INFO: renamed from: t */
        public IntentSender f13029t;

        /* JADX INFO: renamed from: u */
        public C3826g f13030u;

        /* JADX INFO: renamed from: k */
        public final ArrayList<IntentFilter> f13020k = new ArrayList<>();

        /* JADX INFO: renamed from: r */
        public int f13027r = -1;

        /* JADX INFO: renamed from: v */
        public ArrayList f13031v = new ArrayList();

        public g(f fVar, String str, String str2, boolean z10) {
            this.f13010a = fVar;
            this.f13011b = str;
            this.f13012c = str2;
            this.f13017h = z10;
        }

        /* JADX INFO: renamed from: b */
        public static AbstractC3828i.b m5898b() {
            C3832m.m5878b();
            AbstractC3828i.e eVar = C3832m.m5879c().f12875e;
            if (eVar instanceof AbstractC3828i.b) {
                return (AbstractC3828i.b) eVar;
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public final d m5899a() {
            if (this instanceof d) {
                return (d) this;
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final AbstractC3828i m5900c() {
            f fVar = this.f13010a;
            fVar.getClass();
            C3832m.m5878b();
            return fVar.f13005a;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m5901d() {
            C3832m.m5878b();
            g gVar = C3832m.m5879c().f12893w;
            if (gVar != null) {
                return (gVar == this) || this.f13023n == 3 || (TextUtils.equals(m5900c().f12953b.f12971a.getPackageName(), "android") && m5910m("android.media.intent.category.LIVE_AUDIO") && !m5910m("android.media.intent.category.LIVE_VIDEO"));
            }
            throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
        }

        /* JADX INFO: renamed from: e */
        public final boolean m5902e() {
            return !this.f13031v.isEmpty();
        }

        /* JADX INFO: renamed from: f */
        public final boolean m5903f() {
            return this.f13030u != null && this.f13016g;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m5904g() {
            C3832m.m5878b();
            return C3832m.m5879c().m5824h() == this;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m5905h(C3831l c3831l) {
            if (c3831l == null) {
                throw new IllegalArgumentException("selector must not be null");
            }
            C3832m.m5878b();
            ArrayList<IntentFilter> arrayList = this.f13020k;
            if (arrayList == null) {
                return false;
            }
            c3831l.m5874a();
            if (c3831l.f12982b.isEmpty()) {
                return false;
            }
            for (IntentFilter intentFilter : arrayList) {
                if (intentFilter != null) {
                    Iterator<String> it = c3831l.f12982b.iterator();
                    while (it.hasNext()) {
                        if (intentFilter.hasCategory(it.next())) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: i */
        public final int m5906i(C3826g c3826g) {
            int i10;
            g next;
            int iCountActions;
            if (this.f13030u != c3826g) {
                this.f13030u = c3826g;
                if (c3826g != null) {
                    String str = this.f13013d;
                    Bundle bundle = c3826g.f12945a;
                    if (Objects.equals(str, bundle.getString("name"))) {
                        i10 = 0;
                    } else {
                        this.f13013d = bundle.getString("name");
                        i10 = 1;
                    }
                    if (!Objects.equals(this.f13014e, bundle.getString(EmojiClass.COLUMN_EMOJI_STATUS))) {
                        this.f13014e = bundle.getString(EmojiClass.COLUMN_EMOJI_STATUS);
                        i10 = 1;
                    }
                    Uri uri = this.f13015f;
                    String string = bundle.getString("iconUri");
                    if (!Objects.equals(uri, string == null ? null : Uri.parse(string))) {
                        String string2 = bundle.getString("iconUri");
                        this.f13015f = string2 == null ? null : Uri.parse(string2);
                        i10 = 1;
                    }
                    if (this.f13016g != bundle.getBoolean("enabled", true)) {
                        this.f13016g = bundle.getBoolean("enabled", true);
                        i10 = 1;
                    }
                    if (this.f13018i != bundle.getInt("connectionState", 0)) {
                        this.f13018i = bundle.getInt("connectionState", 0);
                        i10 = 1;
                    }
                    ArrayList<IntentFilter> arrayList = this.f13020k;
                    ArrayList<IntentFilter> arrayListM5854b = c3826g.m5854b();
                    if (arrayList != arrayListM5854b) {
                        if (arrayList != null) {
                            ListIterator<IntentFilter> listIterator = arrayList.listIterator();
                            ListIterator<IntentFilter> listIterator2 = arrayListM5854b.listIterator();
                            while (true) {
                                if (listIterator.hasNext() && listIterator2.hasNext()) {
                                    IntentFilter next2 = listIterator.next();
                                    IntentFilter next3 = listIterator2.next();
                                    if (next2 != next3) {
                                        if (next2 != null && next3 != null && (iCountActions = next2.countActions()) == next3.countActions()) {
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 >= iCountActions) {
                                                    int iCountCategories = next2.countCategories();
                                                    if (iCountCategories == next3.countCategories()) {
                                                        int i12 = 0;
                                                        while (true) {
                                                            if (i12 >= iCountCategories) {
                                                                continue;
                                                            } else if (next2.getCategory(i12).equals(next3.getCategory(i12))) {
                                                                i12++;
                                                            }
                                                        }
                                                    }
                                                } else if (next2.getAction(i11).equals(next3.getAction(i11))) {
                                                    i11++;
                                                }
                                            }
                                        }
                                    }
                                } else if (listIterator.hasNext() || listIterator2.hasNext()) {
                                }
                                arrayList.clear();
                                arrayList.addAll(c3826g.m5854b());
                                i10 = 1;
                            }
                        } else {
                            arrayList.clear();
                            arrayList.addAll(c3826g.m5854b());
                            i10 = 1;
                        }
                    }
                    if (this.f13021l != bundle.getInt("playbackType", 1)) {
                        this.f13021l = bundle.getInt("playbackType", 1);
                        i10 = 1;
                    }
                    if (this.f13022m != bundle.getInt("playbackStream", -1)) {
                        this.f13022m = bundle.getInt("playbackStream", -1);
                        i10 = 1;
                    }
                    if (this.f13023n != bundle.getInt("deviceType")) {
                        this.f13023n = bundle.getInt("deviceType");
                        i10 = 1;
                    }
                    int i13 = 3;
                    if (this.f13024o != bundle.getInt("volumeHandling", 0)) {
                        this.f13024o = bundle.getInt("volumeHandling", 0);
                        i10 = 3;
                    }
                    if (this.f13025p != bundle.getInt("volume")) {
                        this.f13025p = bundle.getInt("volume");
                        i10 = 3;
                    }
                    if (this.f13026q != bundle.getInt("volumeMax")) {
                        this.f13026q = bundle.getInt("volumeMax");
                    } else {
                        i13 = i10;
                    }
                    if (this.f13027r != bundle.getInt("presentationDisplayId", -1)) {
                        this.f13027r = bundle.getInt("presentationDisplayId", -1);
                        i13 |= 5;
                    }
                    if (!Objects.equals(this.f13028s, bundle.getBundle("extras"))) {
                        this.f13028s = bundle.getBundle("extras");
                        i13 |= 1;
                    }
                    if (!Objects.equals(this.f13029t, (IntentSender) bundle.getParcelable("settingsIntent"))) {
                        this.f13029t = (IntentSender) bundle.getParcelable("settingsIntent");
                        i13 |= 1;
                    }
                    if (this.f13019j != bundle.getBoolean("canDisconnect", false)) {
                        this.f13019j = bundle.getBoolean("canDisconnect", false);
                        i13 |= 5;
                    }
                    ArrayList<String> arrayListM5855c = c3826g.m5855c();
                    ArrayList arrayList2 = new ArrayList();
                    boolean z10 = arrayListM5855c.size() != this.f13031v.size();
                    if (!arrayListM5855c.isEmpty()) {
                        C3820a c3820aM5879c = C3832m.m5879c();
                        for (String str2 : arrayListM5855c) {
                            c3820aM5879c.getClass();
                            String str3 = (String) c3820aM5879c.f12882l.get(new C24287b(this.f13010a.f13008d.f12971a.flattenToShortString(), str2));
                            Iterator<g> it = c3820aM5879c.f12880j.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!next.f13012c.equals(str3));
                            if (next != null) {
                                arrayList2.add(next);
                                if (!z10 && !this.f13031v.contains(next)) {
                                    z10 = true;
                                }
                            }
                        }
                    }
                    if (!z10) {
                        return i13;
                    }
                    this.f13031v = arrayList2;
                    return i13 | 1;
                }
            }
            return 0;
        }

        /* JADX INFO: renamed from: j */
        public final void m5907j(int i10) {
            C3832m.m5878b();
            C3820a c3820aM5879c = C3832m.m5879c();
            int iMin = Math.min(this.f13026q, Math.max(0, i10));
            AbstractC3828i.e eVarM5823g = c3820aM5879c.m5823g(this);
            if (eVarM5823g != null) {
                eVarM5823g.mo5848f(iMin);
            }
        }

        /* JADX INFO: renamed from: k */
        public final void m5908k(int i10) {
            AbstractC3828i.e eVarM5823g;
            C3832m.m5878b();
            if (i10 == 0 || (eVarM5823g = C3832m.m5879c().m5823g(this)) == null) {
                return;
            }
            eVarM5823g.mo5849i(i10);
        }

        /* JADX INFO: renamed from: l */
        public final void m5909l(boolean z10) {
            C3832m.m5878b();
            C3832m.m5879c().m5828l(this, 3, z10);
        }

        /* JADX INFO: renamed from: m */
        public final boolean m5910m(String str) {
            C3832m.m5878b();
            Iterator<IntentFilter> it = this.f13020k.iterator();
            while (it.hasNext()) {
                if (it.next().hasCategory(str)) {
                    return true;
                }
            }
            return false;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MediaRouter.RouteInfo{ uniqueId=");
            sb2.append(this.f13012c);
            sb2.append(", name=");
            sb2.append(this.f13013d);
            sb2.append(", description=");
            sb2.append(this.f13014e);
            sb2.append(", iconUri=");
            sb2.append(this.f13015f);
            sb2.append(", enabled=");
            sb2.append(this.f13016g);
            sb2.append(", isSystemRoute=");
            sb2.append(this.f13017h);
            sb2.append(", connectionState=");
            sb2.append(this.f13018i);
            sb2.append(", canDisconnect=");
            sb2.append(this.f13019j);
            sb2.append(", playbackType=");
            sb2.append(this.f13021l);
            sb2.append(", playbackStream=");
            sb2.append(this.f13022m);
            sb2.append(", deviceType=");
            sb2.append(this.f13023n);
            sb2.append(", volumeHandling=");
            sb2.append(this.f13024o);
            sb2.append(", volume=");
            sb2.append(this.f13025p);
            sb2.append(", volumeMax=");
            sb2.append(this.f13026q);
            sb2.append(", presentationDisplayId=");
            sb2.append(this.f13027r);
            sb2.append(", extras=");
            sb2.append(this.f13028s);
            sb2.append(", settingsIntent=");
            sb2.append(this.f13029t);
            sb2.append(", providerPackageName=");
            sb2.append(this.f13010a.f13008d.f12971a.getPackageName());
            if (m5902e()) {
                sb2.append(", members=[");
                int size = this.f13031v.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    if (this.f13031v.get(i10) != this) {
                        sb2.append(((g) this.f13031v.get(i10)).f13012c);
                    }
                }
                sb2.append(']');
            }
            sb2.append(" }");
            return sb2.toString();
        }
    }

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public C3832m(Context context) {
        this.f12985a = context;
    }

    /* JADX INFO: renamed from: b */
    public static void m5878b() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("The media router service must only be accessed on the application's main thread.");
        }
    }

    /* JADX INFO: renamed from: c */
    public static C3820a m5879c() {
        C3820a c3820a = f12984c;
        if (c3820a != null) {
            return c3820a;
        }
        throw new IllegalStateException("getGlobalRouter cannot be called when sGlobal is null");
    }

    /* JADX INFO: renamed from: d */
    public static C3832m m5880d(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        m5878b();
        if (f12984c == null) {
            f12984c = new C3820a(context.getApplicationContext());
        }
        ArrayList<WeakReference<C3832m>> arrayList = f12984c.f12879i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                C3832m c3832m = new C3832m(context);
                arrayList.add(new WeakReference<>(c3832m));
                return c3832m;
            }
            C3832m c3832m2 = arrayList.get(size).get();
            if (c3832m2 == null) {
                arrayList.remove(size);
            } else if (c3832m2.f12985a == context) {
                return c3832m2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static MediaSessionCompat.Token m5881e() {
        C3820a c3820a = f12984c;
        if (c3820a == null) {
            return null;
        }
        C3820a.c cVar = c3820a.f12868D;
        if (cVar != null) {
            MediaSessionCompat mediaSessionCompat = cVar.f12901a;
            if (mediaSessionCompat != null) {
                return mediaSessionCompat.f29637a.f29654b;
            }
            return null;
        }
        MediaSessionCompat mediaSessionCompat2 = c3820a.f12869E;
        if (mediaSessionCompat2 != null) {
            return mediaSessionCompat2.f29637a.f29654b;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static ArrayList m5882f() {
        m5878b();
        return m5879c().f12880j;
    }

    /* JADX INFO: renamed from: g */
    public static g m5883g() {
        m5878b();
        return m5879c().m5824h();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m5884h() {
        Bundle bundle;
        if (f12984c == null) {
            return false;
        }
        C3836q c3836q = m5879c().f12892v;
        return c3836q == null || (bundle = c3836q.f13043f) == null || bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m5885i(C3831l c3831l, int i10) {
        if (c3831l == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        m5878b();
        C3820a c3820aM5879c = m5879c();
        c3820aM5879c.getClass();
        if (!c3831l.m5876d()) {
            if ((i10 & 2) != 0 || !c3820aM5879c.f12887q) {
                C3836q c3836q = c3820aM5879c.f12892v;
                boolean z10 = c3836q != null && c3836q.f13040c && c3820aM5879c.m5825i();
                ArrayList<g> arrayList = c3820aM5879c.f12880j;
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    g gVar = arrayList.get(i11);
                    if (((i10 & 1) != 0 && gVar.m5901d()) || ((z10 && !gVar.m5901d() && gVar.m5900c() != c3820aM5879c.f12889s) || !gVar.m5905h(c3831l))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static void m5886k(C3844y c3844y) {
        m5878b();
        C3824e c3824e = m5879c().f12889s;
        if (c3824e == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        C3824e.a.m5846a(c3824e.f12921j, c3844y != null ? C3844y.a.m5941a(c3844y) : null);
    }

    /* JADX INFO: renamed from: l */
    public static void m5887l(C3836q c3836q) {
        m5878b();
        C3820a c3820aM5879c = m5879c();
        C3836q c3836q2 = c3820aM5879c.f12892v;
        c3820aM5879c.f12892v = c3836q;
        boolean zM5825i = c3820aM5879c.m5825i();
        C3820a.b bVar = c3820aM5879c.f12871a;
        if (zM5825i) {
            if (c3820aM5879c.f12889s == null) {
                C3824e c3824e = new C3824e(c3820aM5879c.f12878h, c3820aM5879c.new d());
                c3820aM5879c.f12889s = c3824e;
                c3820aM5879c.m5817a(c3824e, true);
                c3820aM5879c.m5830n();
            }
            C3824e c3824e2 = c3820aM5879c.f12889s;
            boolean z10 = c3836q.f13042e;
            c3824e2.f12917M = z10;
            c3824e2.m5844i();
            C3842w c3842w = c3820aM5879c.f12873c;
            c3842w.f13116f = z10;
            c3842w.f13113c.post(c3842w.f13119i);
            if ((c3836q2 != null && c3836q2.f13041d) != c3836q.f13041d) {
                C3824e c3824e3 = c3820aM5879c.f12889s;
                c3824e3.f12956e = c3820aM5879c.f12866B;
                if (!c3824e3.f12957f) {
                    c3824e3.f12957f = true;
                    c3824e3.f12954c.sendEmptyMessage(2);
                }
            }
        } else {
            C3824e c3824e4 = c3820aM5879c.f12889s;
            if (c3824e4 != null) {
                f fVarM5820d = c3820aM5879c.m5820d(c3824e4);
                if (fVarM5820d != null) {
                    m5878b();
                    c3824e4.f12955d = null;
                    c3824e4.m5865g(null);
                    c3820aM5879c.m5832p(fVarM5820d, null);
                    bVar.m5837b(514, fVarM5820d);
                    c3820aM5879c.f12883m.remove(fVarM5820d);
                }
                c3820aM5879c.f12889s = null;
                C3842w c3842w2 = c3820aM5879c.f12873c;
                c3842w2.f13113c.post(c3842w2.f13119i);
            }
        }
        bVar.m5837b(769, c3836q);
    }

    /* JADX INFO: renamed from: m */
    public static void m5888m(int i10) {
        if (i10 < 0 || i10 > 3) {
            throw new IllegalArgumentException("Unsupported reason to unselect route");
        }
        m5878b();
        C3820a c3820aM5879c = m5879c();
        g gVarM5819c = c3820aM5879c.m5819c();
        if (c3820aM5879c.m5824h() != gVarM5819c) {
            c3820aM5879c.m5828l(gVarM5819c, i10, true);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5889a(C3831l c3831l, a aVar, int i10) {
        b bVar;
        C3831l c3831l2;
        if (c3831l == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        m5878b();
        ArrayList<b> arrayList = this.f12986b;
        int size = arrayList.size();
        boolean z10 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            } else if (arrayList.get(i11).f12988b == aVar) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 < 0) {
            bVar = new b(this, aVar);
            arrayList.add(bVar);
        } else {
            bVar = arrayList.get(i11);
        }
        boolean z11 = true;
        if (i10 != bVar.f12990d) {
            bVar.f12990d = i10;
            z10 = true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        bVar.f12991e = jElapsedRealtime;
        C3831l c3831l3 = bVar.f12989c;
        c3831l3.m5874a();
        c3831l.m5874a();
        if (c3831l3.f12982b.containsAll(c3831l.f12982b)) {
            z11 = z10;
        } else {
            C3831l c3831l4 = bVar.f12989c;
            if (c3831l4 == null) {
                throw new IllegalArgumentException("selector must not be null");
            }
            c3831l4.m5874a();
            ArrayList<String> arrayList2 = !c3831l4.f12982b.isEmpty() ? new ArrayList<>(c3831l4.f12982b) : null;
            ArrayList<String> arrayListM5875c = c3831l.m5875c();
            if (!arrayListM5875c.isEmpty()) {
                for (String str : arrayListM5875c) {
                    if (str == null) {
                        throw new IllegalArgumentException("category must not be null");
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    if (!arrayList2.contains(str)) {
                        arrayList2.add(str);
                    }
                }
            }
            if (arrayList2 == null) {
                c3831l2 = C3831l.f12980c;
            } else {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList2);
                c3831l2 = new C3831l(bundle, arrayList2);
            }
            bVar.f12989c = c3831l2;
        }
        if (z11) {
            m5879c().m5830n();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m5890j(a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        m5878b();
        ArrayList<b> arrayList = this.f12986b;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (arrayList.get(i10).f12988b == aVar) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            arrayList.remove(i10);
            m5879c().m5830n();
        }
    }

    /* JADX INFO: renamed from: N4.m$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
        /* JADX INFO: renamed from: a */
        public void mo5891a(Bundle bundle) {
        }

        /* JADX INFO: renamed from: b */
        public void mo5892b(Bundle bundle) {
        }
    }
}

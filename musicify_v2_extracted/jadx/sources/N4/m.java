package N4;

import F.C1093a;
import J4.RunnableC1374b;
import N4.a.d;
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
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.playback.BR;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static N4.a f12826c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f12828b = new ArrayList<>();

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        @Deprecated
        public void onRouteSelected(m mVar, g gVar) {
        }

        @Deprecated
        public void onRouteUnselected(m mVar, g gVar) {
        }

        public void onRouteSelected(m mVar, g gVar, int i10) {
            onRouteSelected(mVar, gVar);
        }

        public void onRouteUnselected(m mVar, g gVar, int i10) {
            onRouteUnselected(mVar, gVar);
        }

        public void onRouteSelected(m mVar, g gVar, int i10, g gVar2) {
            onRouteSelected(mVar, gVar, i10);
        }

        public void onProviderAdded(m mVar, f fVar) {
        }

        public void onProviderChanged(m mVar, f fVar) {
        }

        public void onProviderRemoved(m mVar, f fVar) {
        }

        public void onRouteAdded(m mVar, g gVar) {
        }

        public void onRouteChanged(m mVar, g gVar) {
        }

        public void onRoutePresentationDisplayChanged(m mVar, g gVar) {
        }

        public void onRouteRemoved(m mVar, g gVar) {
        }

        public void onRouteVolumeChanged(m mVar, g gVar) {
        }

        public void onRouterParamsChanged(m mVar, q qVar) {
        }

        public void onRouteConnected(m mVar, g gVar, g gVar2) {
        }

        public void onRouteDisconnected(m mVar, g gVar, g gVar2, int i10) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f12829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f12830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public l f12831c = l.f12822c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12832d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f12833e;

        public b(m mVar, a aVar) {
            this.f12829a = mVar;
            this.f12830b = aVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends g {
        public final ArrayList w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final C1093a f12834x;

        public d(f fVar, String str, String str2) {
            super(fVar, str, str2, false);
            this.w = new ArrayList();
            this.f12834x = new C1093a();
        }

        public final boolean n() {
            m.b();
            return m.c().e().contains(this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean o(g gVar) {
            i.b.a aVar = (i.b.a) this.f12834x.get(gVar.f12853c);
            return aVar != null && aVar.f12810d;
        }

        public final void p(ArrayList arrayList) {
            g gVar;
            this.f12871v.clear();
            ArrayList arrayList2 = this.w;
            arrayList2.clear();
            C1093a c1093a = this.f12834x;
            c1093a.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                i.b.a aVar = (i.b.a) it.next();
                String strD = aVar.f12807a.d();
                Iterator it2 = this.f12851a.f12847b.iterator();
                do {
                    if (!it2.hasNext()) {
                        gVar = null;
                        break;
                    }
                    gVar = (g) it2.next();
                } while (!gVar.f12852b.equals(strD));
                if (gVar != null) {
                    arrayList2.add(gVar);
                    c1093a.put(gVar.f12853c, aVar);
                    int i10 = aVar.f12808b;
                    if (i10 == 2 || i10 == 3) {
                        this.f12871v.add(gVar);
                    }
                }
            }
            m.c().f12717a.b(BR.isTabletPortrait, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i.e f12835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f12837c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final g f12838d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final g f12839e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final g f12840f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final ArrayList f12841g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final WeakReference<N4.a> f12842h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public T1.c.d f12843i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f12844j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f12845k = false;

        public e(N4.a aVar, g gVar, i.e eVar, int i10, boolean z10, g gVar2, ArrayList arrayList) {
            this.f12842h = new WeakReference<>(aVar);
            this.f12839e = gVar;
            this.f12835a = eVar;
            this.f12836b = i10;
            this.f12837c = z10;
            this.f12838d = aVar.f12720d;
            this.f12840f = gVar2;
            this.f12841g = arrayList != null ? new ArrayList(arrayList) : null;
            aVar.f12717a.postDelayed(new RunnableC1374b(this, 1), 15000L);
        }

        public final void a() {
            if (this.f12844j || this.f12845k) {
                return;
            }
            this.f12845k = true;
            i.e eVar = this.f12835a;
            if (eVar != null) {
                eVar.h(0);
                eVar.d();
            }
        }

        public final void b() {
            T1.c.d dVar;
            d dVarA;
            m.b();
            if (this.f12844j || this.f12845k) {
                return;
            }
            WeakReference<N4.a> weakReference = this.f12842h;
            N4.a aVar = weakReference.get();
            if (aVar == null || aVar.f12723g != this || ((dVar = this.f12843i) != null && dVar.isCancelled())) {
                a();
                return;
            }
            this.f12844j = true;
            aVar.f12723g = null;
            N4.a aVar2 = weakReference.get();
            int i10 = this.f12836b;
            g gVar = this.f12838d;
            if (aVar2 != null && aVar2.f12720d == gVar) {
                Message messageObtainMessage = aVar2.f12717a.obtainMessage(BR.isUberHeader, gVar);
                messageObtainMessage.arg1 = i10;
                messageObtainMessage.sendToTarget();
                i.e eVar = aVar2.f12721e;
                if (eVar != null) {
                    eVar.h(i10);
                    aVar2.f12721e.d();
                }
                HashMap map = aVar2.f12718b;
                if (!map.isEmpty()) {
                    for (i.e eVar2 : map.values()) {
                        eVar2.h(i10);
                        eVar2.d();
                    }
                    map.clear();
                }
                aVar2.f12721e = null;
            }
            N4.a aVar3 = weakReference.get();
            if (aVar3 == null) {
                return;
            }
            g gVar2 = this.f12839e;
            aVar3.f12720d = gVar2;
            aVar3.f12721e = this.f12835a;
            boolean z10 = this.f12837c;
            N4.a.b bVar = aVar3.f12717a;
            g gVar3 = this.f12840f;
            if (gVar3 == null) {
                bVar.getClass();
                Message messageObtainMessage2 = bVar.obtainMessage(BR.isTrackActionVisible, new N4.a.i(gVar, gVar2, z10));
                messageObtainMessage2.arg1 = i10;
                messageObtainMessage2.sendToTarget();
            } else {
                bVar.getClass();
                Message messageObtainMessage3 = bVar.obtainMessage(BR.isUsedInSwipingLists, new N4.a.i(gVar3, gVar2, z10));
                messageObtainMessage3.arg1 = i10;
                messageObtainMessage3.sendToTarget();
            }
            aVar3.f12718b.clear();
            aVar3.j();
            aVar3.o();
            ArrayList arrayList = this.f12841g;
            if (arrayList == null || (dVarA = aVar3.f12720d.a()) == null) {
                return;
            }
            dVarA.p(arrayList);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i f12846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f12847b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f12848c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final i.d f12849d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public k f12850e;

        public f(i iVar, boolean z10) {
            this.f12846a = iVar;
            this.f12849d = iVar.f12795b;
            this.f12848c = z10;
        }

        public final String toString() {
            return "MediaRouter.RouteProviderInfo{ packageName=" + this.f12849d.f12813a.getPackageName() + " }";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f12851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f12852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f12853c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f12854d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f12855e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Uri f12856f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f12857g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f12858h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f12859i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f12860j;
        public int l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f12862m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f12863n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f12864o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f12865p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f12866q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public Bundle f12868s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public IntentSender f12869t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public N4.g f12870u;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final ArrayList<IntentFilter> f12861k = new ArrayList<>();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f12867r = -1;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public ArrayList f12871v = new ArrayList();

        public g(f fVar, String str, String str2, boolean z10) {
            this.f12851a = fVar;
            this.f12852b = str;
            this.f12853c = str2;
            this.f12858h = z10;
        }

        public static i.b b() {
            m.b();
            i.e eVar = m.c().f12721e;
            if (eVar instanceof i.b) {
                return (i.b) eVar;
            }
            return null;
        }

        public final d a() {
            if (this instanceof d) {
                return (d) this;
            }
            return null;
        }

        public final i c() {
            f fVar = this.f12851a;
            fVar.getClass();
            m.b();
            return fVar.f12846a;
        }

        public final boolean d() {
            m.b();
            g gVar = m.c().w;
            if (gVar != null) {
                return (gVar == this) || this.f12863n == 3 || (TextUtils.equals(c().f12795b.f12813a.getPackageName(), "android") && m("android.media.intent.category.LIVE_AUDIO") && !m("android.media.intent.category.LIVE_VIDEO"));
            }
            throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
        }

        public final boolean e() {
            return !this.f12871v.isEmpty();
        }

        public final boolean f() {
            return this.f12870u != null && this.f12857g;
        }

        public final boolean g() {
            m.b();
            return m.c().h() == this;
        }

        public final boolean h(l lVar) {
            if (lVar == null) {
                throw new IllegalArgumentException("selector must not be null");
            }
            m.b();
            ArrayList<IntentFilter> arrayList = this.f12861k;
            if (arrayList == null) {
                return false;
            }
            lVar.a();
            if (lVar.f12824b.isEmpty()) {
                return false;
            }
            for (IntentFilter intentFilter : arrayList) {
                if (intentFilter != null) {
                    Iterator<String> it = lVar.f12824b.iterator();
                    while (it.hasNext()) {
                        if (intentFilter.hasCategory(it.next())) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        public final int i(N4.g gVar) {
            int i10;
            g next;
            int iCountActions;
            if (this.f12870u != gVar) {
                this.f12870u = gVar;
                if (gVar != null) {
                    String str = this.f12854d;
                    Bundle bundle = gVar.f12787a;
                    if (Objects.equals(str, bundle.getString("name"))) {
                        i10 = 0;
                    } else {
                        this.f12854d = bundle.getString("name");
                        i10 = 1;
                    }
                    if (!Objects.equals(this.f12855e, bundle.getString(EmojiClass.COLUMN_EMOJI_STATUS))) {
                        this.f12855e = bundle.getString(EmojiClass.COLUMN_EMOJI_STATUS);
                        i10 = 1;
                    }
                    Uri uri = this.f12856f;
                    String string = bundle.getString("iconUri");
                    if (!Objects.equals(uri, string == null ? null : Uri.parse(string))) {
                        String string2 = bundle.getString("iconUri");
                        this.f12856f = string2 == null ? null : Uri.parse(string2);
                        i10 = 1;
                    }
                    if (this.f12857g != bundle.getBoolean("enabled", true)) {
                        this.f12857g = bundle.getBoolean("enabled", true);
                        i10 = 1;
                    }
                    if (this.f12859i != bundle.getInt("connectionState", 0)) {
                        this.f12859i = bundle.getInt("connectionState", 0);
                        i10 = 1;
                    }
                    ArrayList<IntentFilter> arrayList = this.f12861k;
                    ArrayList<IntentFilter> arrayListB = gVar.b();
                    if (arrayList != arrayListB) {
                        if (arrayList != null) {
                            ListIterator<IntentFilter> listIterator = arrayList.listIterator();
                            ListIterator<IntentFilter> listIterator2 = arrayListB.listIterator();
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
                                arrayList.addAll(gVar.b());
                                i10 = 1;
                            }
                        } else {
                            arrayList.clear();
                            arrayList.addAll(gVar.b());
                            i10 = 1;
                        }
                    }
                    if (this.l != bundle.getInt("playbackType", 1)) {
                        this.l = bundle.getInt("playbackType", 1);
                        i10 = 1;
                    }
                    if (this.f12862m != bundle.getInt("playbackStream", -1)) {
                        this.f12862m = bundle.getInt("playbackStream", -1);
                        i10 = 1;
                    }
                    if (this.f12863n != bundle.getInt("deviceType")) {
                        this.f12863n = bundle.getInt("deviceType");
                        i10 = 1;
                    }
                    int i13 = 3;
                    if (this.f12864o != bundle.getInt("volumeHandling", 0)) {
                        this.f12864o = bundle.getInt("volumeHandling", 0);
                        i10 = 3;
                    }
                    if (this.f12865p != bundle.getInt("volume")) {
                        this.f12865p = bundle.getInt("volume");
                        i10 = 3;
                    }
                    if (this.f12866q != bundle.getInt("volumeMax")) {
                        this.f12866q = bundle.getInt("volumeMax");
                    } else {
                        i13 = i10;
                    }
                    if (this.f12867r != bundle.getInt("presentationDisplayId", -1)) {
                        this.f12867r = bundle.getInt("presentationDisplayId", -1);
                        i13 |= 5;
                    }
                    if (!Objects.equals(this.f12868s, bundle.getBundle("extras"))) {
                        this.f12868s = bundle.getBundle("extras");
                        i13 |= 1;
                    }
                    if (!Objects.equals(this.f12869t, (IntentSender) bundle.getParcelable("settingsIntent"))) {
                        this.f12869t = (IntentSender) bundle.getParcelable("settingsIntent");
                        i13 |= 1;
                    }
                    if (this.f12860j != bundle.getBoolean("canDisconnect", false)) {
                        this.f12860j = bundle.getBoolean("canDisconnect", false);
                        i13 |= 5;
                    }
                    ArrayList<String> arrayListC = gVar.c();
                    ArrayList arrayList2 = new ArrayList();
                    boolean z10 = arrayListC.size() != this.f12871v.size();
                    if (!arrayListC.isEmpty()) {
                        N4.a aVarC = m.c();
                        for (String str2 : arrayListC) {
                            aVarC.getClass();
                            String str3 = (String) aVarC.l.get(new p448w2.b(this.f12851a.f12849d.f12813a.flattenToShortString(), str2));
                            Iterator<g> it = aVarC.f12726j.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!next.f12853c.equals(str3));
                            if (next != null) {
                                arrayList2.add(next);
                                if (!z10 && !this.f12871v.contains(next)) {
                                    z10 = true;
                                }
                            }
                        }
                    }
                    if (!z10) {
                        return i13;
                    }
                    this.f12871v = arrayList2;
                    return i13 | 1;
                }
            }
            return 0;
        }

        public final void j(int i10) {
            m.b();
            N4.a aVarC = m.c();
            int iMin = Math.min(this.f12866q, Math.max(0, i10));
            i.e eVarG = aVarC.g(this);
            if (eVarG != null) {
                eVarG.f(iMin);
            }
        }

        public final void k(int i10) {
            i.e eVarG;
            m.b();
            if (i10 == 0 || (eVarG = m.c().g(this)) == null) {
                return;
            }
            eVarG.i(i10);
        }

        public final void l(boolean z10) {
            m.b();
            m.c().l(this, 3, z10);
        }

        public final boolean m(String str) {
            m.b();
            Iterator<IntentFilter> it = this.f12861k.iterator();
            while (it.hasNext()) {
                if (it.next().hasCategory(str)) {
                    return true;
                }
            }
            return false;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MediaRouter.RouteInfo{ uniqueId=");
            sb2.append(this.f12853c);
            sb2.append(", name=");
            sb2.append(this.f12854d);
            sb2.append(", description=");
            sb2.append(this.f12855e);
            sb2.append(", iconUri=");
            sb2.append(this.f12856f);
            sb2.append(", enabled=");
            sb2.append(this.f12857g);
            sb2.append(", isSystemRoute=");
            sb2.append(this.f12858h);
            sb2.append(", connectionState=");
            sb2.append(this.f12859i);
            sb2.append(", canDisconnect=");
            sb2.append(this.f12860j);
            sb2.append(", playbackType=");
            sb2.append(this.l);
            sb2.append(", playbackStream=");
            sb2.append(this.f12862m);
            sb2.append(", deviceType=");
            sb2.append(this.f12863n);
            sb2.append(", volumeHandling=");
            sb2.append(this.f12864o);
            sb2.append(", volume=");
            sb2.append(this.f12865p);
            sb2.append(", volumeMax=");
            sb2.append(this.f12866q);
            sb2.append(", presentationDisplayId=");
            sb2.append(this.f12867r);
            sb2.append(", extras=");
            sb2.append(this.f12868s);
            sb2.append(", settingsIntent=");
            sb2.append(this.f12869t);
            sb2.append(", providerPackageName=");
            sb2.append(this.f12851a.f12849d.f12813a.getPackageName());
            if (e()) {
                sb2.append(", members=[");
                int size = this.f12871v.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    if (this.f12871v.get(i10) != this) {
                        sb2.append(((g) this.f12871v.get(i10)).f12853c);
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

    public m(Context context) {
        this.f12827a = context;
    }

    public static void b() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("The media router service must only be accessed on the application's main thread.");
        }
    }

    public static N4.a c() {
        N4.a aVar = f12826c;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("getGlobalRouter cannot be called when sGlobal is null");
    }

    public static m d(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        b();
        if (f12826c == null) {
            f12826c = new N4.a(context.getApplicationContext());
        }
        ArrayList<WeakReference<m>> arrayList = f12826c.f12725i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                m mVar = new m(context);
                arrayList.add(new WeakReference<>(mVar));
                return mVar;
            }
            m mVar2 = arrayList.get(size).get();
            if (mVar2 == null) {
                arrayList.remove(size);
            } else if (mVar2.f12827a == context) {
                return mVar2;
            }
        }
    }

    public static MediaSessionCompat.Token e() {
        N4.a aVar = f12826c;
        if (aVar == null) {
            return null;
        }
        N4.a.c cVar = aVar.f12714D;
        if (cVar != null) {
            MediaSessionCompat mediaSessionCompat = cVar.f12745a;
            if (mediaSessionCompat != null) {
                return mediaSessionCompat.f29221a.f29238b;
            }
            return null;
        }
        MediaSessionCompat mediaSessionCompat2 = aVar.f12715E;
        if (mediaSessionCompat2 != null) {
            return mediaSessionCompat2.f29221a.f29238b;
        }
        return null;
    }

    public static ArrayList f() {
        b();
        return c().f12726j;
    }

    public static g g() {
        b();
        return c().h();
    }

    public static boolean h() {
        Bundle bundle;
        if (f12826c == null) {
            return false;
        }
        q qVar = c().f12737v;
        return qVar == null || (bundle = qVar.f12883f) == null || bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true);
    }

    public static boolean i(l lVar, int i10) {
        if (lVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        b();
        N4.a aVarC = c();
        aVarC.getClass();
        if (!lVar.d()) {
            if ((i10 & 2) != 0 || !aVarC.f12732q) {
                q qVar = aVarC.f12737v;
                boolean z10 = qVar != null && qVar.f12880c && aVarC.i();
                ArrayList<g> arrayList = aVarC.f12726j;
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    g gVar = arrayList.get(i11);
                    if (((i10 & 1) != 0 && gVar.d()) || ((z10 && !gVar.d() && gVar.c() != aVarC.f12734s) || !gVar.h(lVar))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static void k(y yVar) {
        b();
        N4.e eVar = c().f12734s;
        if (eVar == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        N4.e.a.a(eVar.f12765j, yVar != null ? y.a.a(yVar) : null);
    }

    public static void l(q qVar) {
        b();
        N4.a aVarC = c();
        q qVar2 = aVarC.f12737v;
        aVarC.f12737v = qVar;
        boolean zI = aVarC.i();
        N4.a.b bVar = aVarC.f12717a;
        if (zI) {
            if (aVarC.f12734s == null) {
                N4.e eVar = new N4.e(aVarC.f12724h, aVarC.new d());
                aVarC.f12734s = eVar;
                aVarC.a(eVar, true);
                aVarC.n();
            }
            N4.e eVar2 = aVarC.f12734s;
            boolean z10 = qVar.f12882e;
            eVar2.f12761M = z10;
            eVar2.i();
            w wVar = aVarC.f12719c;
            wVar.f12953f = z10;
            wVar.f12950c.post(wVar.f12956i);
            if ((qVar2 != null && qVar2.f12881d) != qVar.f12881d) {
                N4.e eVar3 = aVarC.f12734s;
                eVar3.f12798e = aVarC.f12712B;
                if (!eVar3.f12799f) {
                    eVar3.f12799f = true;
                    eVar3.f12796c.sendEmptyMessage(2);
                }
            }
        } else {
            N4.e eVar4 = aVarC.f12734s;
            if (eVar4 != null) {
                f fVarD = aVarC.d(eVar4);
                if (fVarD != null) {
                    b();
                    eVar4.f12797d = null;
                    eVar4.g(null);
                    aVarC.p(fVarD, null);
                    bVar.b(514, fVarD);
                    aVarC.f12728m.remove(fVarD);
                }
                aVarC.f12734s = null;
                w wVar2 = aVarC.f12719c;
                wVar2.f12950c.post(wVar2.f12956i);
            }
        }
        bVar.b(769, qVar);
    }

    public static void m(int i10) {
        if (i10 < 0 || i10 > 3) {
            throw new IllegalArgumentException("Unsupported reason to unselect route");
        }
        b();
        N4.a aVarC = c();
        g gVarC = aVarC.c();
        if (aVarC.h() != gVarC) {
            aVarC.l(gVarC, i10, true);
        }
    }

    public final void a(l lVar, a aVar, int i10) {
        b bVar;
        l lVar2;
        if (lVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        b();
        ArrayList<b> arrayList = this.f12828b;
        int size = arrayList.size();
        boolean z10 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            } else if (arrayList.get(i11).f12830b == aVar) {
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
        if (i10 != bVar.f12832d) {
            bVar.f12832d = i10;
            z10 = true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        bVar.f12833e = jElapsedRealtime;
        l lVar3 = bVar.f12831c;
        lVar3.a();
        lVar.a();
        if (lVar3.f12824b.containsAll(lVar.f12824b)) {
            z11 = z10;
        } else {
            l lVar4 = bVar.f12831c;
            if (lVar4 == null) {
                throw new IllegalArgumentException("selector must not be null");
            }
            lVar4.a();
            ArrayList<String> arrayList2 = !lVar4.f12824b.isEmpty() ? new ArrayList<>(lVar4.f12824b) : null;
            ArrayList<String> arrayListC = lVar.c();
            if (!arrayListC.isEmpty()) {
                for (String str : arrayListC) {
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
                lVar2 = l.f12822c;
            } else {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList2);
                lVar2 = new l(bundle, arrayList2);
            }
            bVar.f12831c = lVar2;
        }
        if (z11) {
            c().n();
        }
    }

    public final void j(a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        b();
        ArrayList<b> arrayList = this.f12828b;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (arrayList.get(i10).f12830b == aVar) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            arrayList.remove(i10);
            c().n();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
        public void a(Bundle bundle) {
        }

        public void b(Bundle bundle) {
        }
    }
}

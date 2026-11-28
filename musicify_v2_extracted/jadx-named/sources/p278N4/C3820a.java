package p278N4;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.util.Log;
import androidx.mediarouter.media.MediaTransferReceiver;
import be.C10002m;
import be.C10006p;
import be.C10007q;
import be.C9996j;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.playback.C13449BR;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.internal.cast.C16674X;
import de.C18127h;
import ge.C18732b;
import ge.C18746p;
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
import ne.C20856m;
import p059Cf.RunnableC0636h;
import p195J3.C2495e;
import p196J4.RunnableC2674b;
import p196J4.RunnableC2713h2;
import p217K4.C3206E;
import p278N4.C3832m;
import p304Oa.RunnableC4433j;
import p399T1.C6265c;
import p452Ve.C7190F;
import p452Ve.C7202l;
import p452Ve.C7203m;
import p452Ve.C7204n;
import p521Z3.C8194h;
import p582ce.AbstractC10320m;
import p922w2.C24287b;
import p923w3.AbstractC24294d;

/* JADX INFO: renamed from: N4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3820a {

    /* JADX INFO: renamed from: G */
    public static final /* synthetic */ int f12864G = 0;

    /* JADX INFO: renamed from: A */
    public C3827h f12865A;

    /* JADX INFO: renamed from: B */
    public C3827h f12866B;

    /* JADX INFO: renamed from: C */
    public int f12867C;

    /* JADX INFO: renamed from: D */
    public c f12868D;

    /* JADX INFO: renamed from: E */
    public MediaSessionCompat f12869E;

    /* JADX INFO: renamed from: F */
    public final a f12870F;

    /* JADX INFO: renamed from: c */
    public final C3842w f12873c;

    /* JADX INFO: renamed from: d */
    public C3832m.g f12874d;

    /* JADX INFO: renamed from: e */
    public AbstractC3828i.e f12875e;

    /* JADX INFO: renamed from: f */
    public C16674X f12876f;

    /* JADX INFO: renamed from: g */
    public C3832m.e f12877g;

    /* JADX INFO: renamed from: h */
    public final Context f12878h;

    /* JADX INFO: renamed from: o */
    public final C3843x f12885o;

    /* JADX INFO: renamed from: p */
    public final e f12886p;

    /* JADX INFO: renamed from: q */
    public final boolean f12887q;

    /* JADX INFO: renamed from: r */
    public final boolean f12888r;

    /* JADX INFO: renamed from: s */
    public C3824e f12889s;

    /* JADX INFO: renamed from: t */
    public final AbstractC3839t.a f12890t;

    /* JADX INFO: renamed from: u */
    public final C3835p f12891u;

    /* JADX INFO: renamed from: v */
    public C3836q f12892v;

    /* JADX INFO: renamed from: w */
    public C3832m.g f12893w;

    /* JADX INFO: renamed from: x */
    public C3832m.g f12894x;

    /* JADX INFO: renamed from: y */
    public C3832m.g f12895y;

    /* JADX INFO: renamed from: z */
    public AbstractC3828i.b f12896z;

    /* JADX INFO: renamed from: a */
    public final b f12871a = new b();

    /* JADX INFO: renamed from: b */
    public final HashMap f12872b = new HashMap();

    /* JADX INFO: renamed from: i */
    public final ArrayList<WeakReference<C3832m>> f12879i = new ArrayList<>();

    /* JADX INFO: renamed from: j */
    public final ArrayList<C3832m.g> f12880j = new ArrayList<>();

    /* JADX INFO: renamed from: k */
    public final HashMap f12881k = new HashMap();

    /* JADX INFO: renamed from: l */
    public final HashMap f12882l = new HashMap();

    /* JADX INFO: renamed from: m */
    public final ArrayList<C3832m.f> f12883m = new ArrayList<>();

    /* JADX INFO: renamed from: n */
    public final ArrayList<f> f12884n = new ArrayList<>();

    /* JADX INFO: renamed from: N4.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final void m5835a(AbstractC3828i.b bVar, C3826g c3826g, ArrayList arrayList) {
            C3820a c3820a = C3820a.this;
            if (bVar != c3820a.f12896z || c3826g == null) {
                if (bVar == c3820a.f12875e) {
                    if (c3826g != null) {
                        c3820a.m5833q(c3820a.f12874d, c3826g);
                    }
                    C3832m.d dVarM5899a = c3820a.f12874d.m5899a();
                    if (dVarM5899a != null) {
                        dVarM5899a.m5895p(arrayList);
                        return;
                    }
                    return;
                }
                return;
            }
            C3832m.f fVar = c3820a.f12895y.f13010a;
            String strM5856d = c3826g.m5856d();
            C3832m.d dVar = new C3832m.d(fVar, strM5856d, c3820a.m5818b(fVar, strM5856d));
            dVar.m5906i(c3826g);
            if (c3820a.f12874d == dVar) {
                return;
            }
            c3820a.m5827k(c3820a, dVar, c3820a.f12896z, 3, true, c3820a.f12895y, arrayList);
            c3820a.f12895y = null;
            c3820a.f12896z = null;
        }
    }

    /* JADX INFO: renamed from: N4.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends Handler {

        /* JADX INFO: renamed from: a */
        public final ArrayList<C3832m.b> f12898a = new ArrayList<>();

        /* JADX INFO: renamed from: b */
        public final ArrayList f12899b = new ArrayList();

        public b() {
        }

        /* JADX INFO: renamed from: a */
        public static void m5836a(C3832m.b bVar, int i10, Object obj, int i11) {
            C3832m.g gVar;
            C3832m.g gVar2;
            C3832m c3832m = bVar.f12987a;
            int i12 = 65280 & i10;
            C3832m.a aVar = bVar.f12988b;
            if (i12 != 256) {
                if (i12 != 512) {
                    if (i12 == 768 && i10 == 769) {
                        aVar.onRouterParamsChanged(c3832m, (C3836q) obj);
                        return;
                    }
                    return;
                }
                C3832m.f fVar = (C3832m.f) obj;
                switch (i10) {
                    case CFTypes.kCFStringEncodingISOLatin1 /* 513 */:
                        aVar.onProviderAdded(c3832m, fVar);
                        return;
                    case 514:
                        aVar.onProviderRemoved(c3832m, fVar);
                        return;
                    case 515:
                        aVar.onProviderChanged(c3832m, fVar);
                        return;
                    default:
                        return;
                }
            }
            if (i10 == 264 || i10 == 262) {
                i iVar = (i) obj;
                C3832m.g gVar3 = iVar.f12907b;
                gVar = iVar.f12906a;
                gVar2 = gVar3;
            } else {
                gVar = null;
                if (i10 == 265 || i10 == 266) {
                    throw null;
                }
                gVar2 = (C3832m.g) obj;
            }
            if (gVar2 != null) {
                boolean zM5901d = true;
                if ((bVar.f12990d & 2) == 0 && !gVar2.m5905h(bVar.f12989c)) {
                    C3836q c3836q = C3832m.m5879c().f12892v;
                    zM5901d = ((c3836q == null ? false : c3836q.f13041d) && gVar2.m5901d() && i10 == 262 && i11 == 3 && gVar != null) ? true ^ gVar.m5901d() : false;
                }
                if (zM5901d) {
                    switch (i10) {
                        case C13449BR.isSwipingActionSupported /* 257 */:
                            aVar.onRouteAdded(c3832m, gVar2);
                            return;
                        case C13449BR.isTableTopPosture /* 258 */:
                            aVar.onRouteRemoved(c3832m, gVar2);
                            return;
                        case C13449BR.isTabletPortrait /* 259 */:
                            aVar.onRouteChanged(c3832m, gVar2);
                            return;
                        case C13449BR.isTitleEditable /* 260 */:
                            aVar.onRouteVolumeChanged(c3832m, gVar2);
                            return;
                        case C13449BR.isTitleVisible /* 261 */:
                            aVar.onRoutePresentationDisplayChanged(c3832m, gVar2);
                            return;
                        case C13449BR.isTrackActionVisible /* 262 */:
                            aVar.onRouteSelected(c3832m, gVar2, i11, gVar2);
                            return;
                        case C13449BR.isUberHeader /* 263 */:
                            aVar.onRouteUnselected(c3832m, gVar2, i11);
                            return;
                        case C13449BR.isUsedInSwipingLists /* 264 */:
                            aVar.onRouteSelected(c3832m, gVar2, i11, gVar);
                            return;
                        case C13449BR.itemChecked /* 265 */:
                            aVar.onRouteConnected(c3832m, gVar, gVar2);
                            return;
                        case C13449BR.label /* 266 */:
                            aVar.onRouteDisconnected(c3832m, gVar, gVar2, i11);
                            return;
                        default:
                            return;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m5837b(int i10, Object obj) {
            obtainMessage(i10, obj).sendToTarget();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int iM5921k;
            ArrayList<C3832m.b> arrayList = this.f12898a;
            int i10 = message.what;
            Object obj = message.obj;
            int i11 = message.arg1;
            C3820a c3820a = C3820a.this;
            if (i10 == 259 && c3820a.m5824h().f13012c.equals(((C3832m.g) obj).f13012c)) {
                c3820a.m5834r(true);
            }
            ArrayList arrayList2 = this.f12899b;
            if (i10 == 262) {
                i iVar = (i) obj;
                C3832m.g gVar = iVar.f12907b;
                if (iVar.f12908c) {
                    c3820a.f12890t.m5925q(gVar);
                }
                if (c3820a.f12893w != null && gVar.m5901d()) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        c3820a.f12890t.m5924p((C3832m.g) it.next());
                    }
                    arrayList2.clear();
                }
            } else if (i10 != 264) {
                switch (i10) {
                    case C13449BR.isSwipingActionSupported /* 257 */:
                        c3820a.f12890t.m5923o((C3832m.g) obj);
                        break;
                    case C13449BR.isTableTopPosture /* 258 */:
                        c3820a.f12890t.m5924p((C3832m.g) obj);
                        break;
                    case C13449BR.isTabletPortrait /* 259 */:
                        AbstractC3839t.a aVar = c3820a.f12890t;
                        C3832m.g gVar2 = (C3832m.g) obj;
                        aVar.getClass();
                        if (gVar2.m5900c() != aVar && (iM5921k = aVar.m5921k(gVar2)) >= 0) {
                            AbstractC3839t.b.m5917t(aVar.f13058T.get(iM5921k));
                        }
                        break;
                }
            } else {
                i iVar2 = (i) obj;
                C3832m.g gVar3 = iVar2.f12907b;
                arrayList2.add(gVar3);
                c3820a.f12890t.m5923o(gVar3);
                if (iVar2.f12908c) {
                    c3820a.f12890t.m5925q(gVar3);
                }
            }
            try {
                int size = c3820a.f12879i.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        Iterator<C3832m.b> it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            m5836a(it2.next(), i10, obj, i11);
                        }
                        return;
                    } else {
                        ArrayList<WeakReference<C3832m>> arrayList3 = c3820a.f12879i;
                        C3832m c3832m = arrayList3.get(size).get();
                        if (c3832m == null) {
                            arrayList3.remove(size);
                        } else {
                            arrayList.addAll(c3832m.f12986b);
                        }
                    }
                }
            } finally {
                arrayList.clear();
            }
        }
    }

    /* JADX INFO: renamed from: N4.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a */
        public final MediaSessionCompat f12901a;

        /* JADX INFO: renamed from: b */
        public C3823d f12902b;

        public c(MediaSessionCompat mediaSessionCompat) {
            this.f12901a = mediaSessionCompat;
        }

        /* JADX INFO: renamed from: a */
        public final void m5838a() {
            MediaSessionCompat mediaSessionCompat = this.f12901a;
            if (mediaSessionCompat != null) {
                int i10 = C3820a.this.f12885o.f13125d;
                MediaSessionCompat.C8580f c8580f = mediaSessionCompat.f29637a;
                c8580f.getClass();
                AudioAttributes.Builder builder = new AudioAttributes.Builder();
                builder.setLegacyStreamType(i10);
                c8580f.f29653a.setPlaybackToLocal(builder.build());
                this.f12902b = null;
            }
        }
    }

    /* JADX INFO: renamed from: N4.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d extends C3824e.b {
        public d() {
        }
    }

    /* JADX INFO: renamed from: N4.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class e extends AbstractC3828i.a {
        public e() {
        }
    }

    /* JADX INFO: renamed from: N4.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public final class f {
    }

    /* JADX INFO: renamed from: N4.a$g */
    /* JADX INFO: compiled from: MusicApp */
    public class g {
    }

    /* JADX INFO: renamed from: N4.a$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h {
    }

    /* JADX INFO: renamed from: N4.a$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i {

        /* JADX INFO: renamed from: a */
        public final C3832m.g f12906a;

        /* JADX INFO: renamed from: b */
        public final C3832m.g f12907b;

        /* JADX INFO: renamed from: c */
        public final boolean f12908c;

        public i(C3832m.g gVar, C3832m.g gVar2, boolean z10) {
            this.f12906a = gVar;
            this.f12907b = gVar2;
            this.f12908c = z10;
        }
    }

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public C3820a(Context context) {
        C3843x c3843x = new C3843x();
        c3843x.f13124c = 0;
        c3843x.f13125d = 3;
        this.f12885o = c3843x;
        this.f12886p = new e();
        this.f12870F = new a();
        this.f12878h = context;
        this.f12887q = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i10 = MediaTransferReceiver.f32898a;
        Intent intent = new Intent(context, (Class<?>) MediaTransferReceiver.class);
        intent.setPackage(context.getPackageName());
        boolean z10 = context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0;
        this.f12888r = z10;
        int i11 = C3845z.f13135a;
        Intent intent2 = new Intent(context, (Class<?>) C3845z.class);
        intent2.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
        this.f12889s = z10 ? new C3824e(context, new d()) : null;
        AbstractC3839t.a aVar = new AbstractC3839t.a(context, this);
        this.f12890t = aVar;
        this.f12891u = new C3835p(new RunnableC0636h(this, 2));
        m5817a(aVar, true);
        AbstractC3828i abstractC3828i = this.f12889s;
        if (abstractC3828i != null) {
            m5817a(abstractC3828i, true);
        }
        C3842w c3842w = new C3842w(context, this);
        this.f12873c = c3842w;
        if (c3842w.f13117g) {
            return;
        }
        c3842w.f13117g = true;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
        intentFilter.addDataScheme("package");
        Handler handler = c3842w.f13113c;
        c3842w.f13111a.registerReceiver(c3842w.f13118h, intentFilter, null, handler);
        handler.post(c3842w.f13119i);
    }

    /* JADX INFO: renamed from: a */
    public final void m5817a(AbstractC3828i abstractC3828i, boolean z10) {
        if (m5820d(abstractC3828i) == null) {
            C3832m.f fVar = new C3832m.f(abstractC3828i, z10);
            this.f12883m.add(fVar);
            this.f12871a.m5837b(CFTypes.kCFStringEncodingISOLatin1, fVar);
            m5832p(fVar, abstractC3828i.f12958g);
            C3832m.m5878b();
            abstractC3828i.f12955d = this.f12886p;
            abstractC3828i.m5865g(this.f12865A);
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m5818b(C3832m.f fVar, String str) {
        String strFlattenToShortString = fVar.f13008d.f12971a.flattenToShortString();
        boolean z10 = fVar.f13007c;
        String strM3980a = z10 ? str : C2495e.m3980a(strFlattenToShortString, ":", str);
        HashMap map = this.f12882l;
        if (!z10) {
            ArrayList<C3832m.g> arrayList = this.f12880j;
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                }
                if (arrayList.get(i10).f13012c.equals(strM3980a)) {
                    break;
                }
                i10++;
            }
            if (i10 >= 0) {
                int i11 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = strM3980a + "_" + i11;
                    int size2 = arrayList.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size2) {
                            i12 = -1;
                            break;
                        }
                        if (arrayList.get(i12).f13012c.equals(str2)) {
                            break;
                        }
                        i12++;
                    }
                    if (i12 < 0) {
                        map.put(new C24287b(strFlattenToShortString, str), str2);
                        return str2;
                    }
                    i11++;
                }
            }
        }
        map.put(new C24287b(strFlattenToShortString, str), strM3980a);
        return strM3980a;
    }

    /* JADX INFO: renamed from: c */
    public final C3832m.g m5819c() {
        for (C3832m.g gVar : this.f12880j) {
            if (gVar != this.f12893w && gVar.m5900c() == this.f12890t && gVar.m5910m("android.media.intent.category.LIVE_AUDIO") && !gVar.m5910m("android.media.intent.category.LIVE_VIDEO") && gVar.m5903f()) {
                return gVar;
            }
        }
        return this.f12893w;
    }

    /* JADX INFO: renamed from: d */
    public final C3832m.f m5820d(AbstractC3828i abstractC3828i) {
        for (C3832m.f fVar : this.f12883m) {
            if (fVar.f13005a == abstractC3828i) {
                return fVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList m5821e() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f12881k.values().iterator();
        while (it.hasNext()) {
            ((g) it.next()).getClass();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final g m5822f(C3832m.d dVar) {
        for (g gVar : this.f12881k.values()) {
            gVar.getClass();
            if (dVar == null) {
                return gVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC3828i.e m5823g(C3832m.g gVar) {
        AbstractC3828i.e eVar;
        if (gVar == this.f12874d && (eVar = this.f12875e) != null) {
            return eVar;
        }
        if (gVar instanceof C3832m.d) {
            C3832m.d dVar = (C3832m.d) gVar;
            if (dVar.m5893n()) {
                m5822f(dVar);
                return null;
            }
        }
        AbstractC3828i.e eVar2 = (AbstractC3828i.e) this.f12872b.get(gVar.f13012c);
        if (eVar2 != null) {
            return eVar2;
        }
        Iterator it = this.f12881k.values().iterator();
        if (!it.hasNext()) {
            return eVar2;
        }
        ((g) it.next()).getClass();
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public final C3832m.g m5824h() {
        C3832m.g gVar = this.f12874d;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalStateException("There is no currently selected route.  The media router has not yet been fully initialized.");
    }

    /* JADX INFO: renamed from: i */
    public final boolean m5825i() {
        if (!this.f12888r) {
            return false;
        }
        C3836q c3836q = this.f12892v;
        return c3836q == null || c3836q.f13039b;
    }

    /* JADX INFO: renamed from: j */
    public final void m5826j() {
        if (this.f12874d.m5902e()) {
            List<C3832m.g> listUnmodifiableList = Collections.unmodifiableList(this.f12874d.f13031v);
            HashSet hashSet = new HashSet();
            Iterator it = listUnmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((C3832m.g) it.next()).f13012c);
            }
            HashMap map = this.f12872b;
            Iterator it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    AbstractC3828i.e eVar = (AbstractC3828i.e) entry.getValue();
                    eVar.mo5871h(0);
                    eVar.mo5847d();
                    it2.remove();
                }
            }
            for (C3832m.g gVar : listUnmodifiableList) {
                if (!map.containsKey(gVar.f13012c)) {
                    AbstractC3828i.e eVarMo5841d = gVar.m5900c().mo5841d(gVar.f13011b, this.f12874d.f13011b);
                    if (eVarMo5841d != null) {
                        eVarMo5841d.mo5869e();
                        map.put(gVar.f13012c, eVarMo5841d);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m5827k(C3820a c3820a, C3832m.g gVar, AbstractC3828i.e eVar, int i10, boolean z10, C3832m.g gVar2, ArrayList arrayList) {
        final C16674X c16674x;
        C3832m.e eVar2 = this.f12877g;
        if (eVar2 != null) {
            eVar2.m5896a();
            this.f12877g = null;
        }
        C3832m.e eVar3 = new C3832m.e(c3820a, gVar, eVar, i10, z10, gVar2, arrayList);
        this.f12877g = eVar3;
        if (eVar3.f12995b != 3 || (c16674x = this.f12876f) == null) {
            eVar3.m5897b();
            return;
        }
        final C3832m.g gVar3 = this.f12874d;
        final C3832m.g gVar4 = eVar3.f12998e;
        C16674X.f54463c.m24856a("Prepare transfer from Route(%s) to Route(%s)", gVar3, gVar4);
        C6265c.d dVarM8604a = C6265c.m8604a(new C6265c.c() { // from class: com.google.android.gms.internal.cast.W
            @Override // p399T1.C6265c.c
            /* JADX INFO: renamed from: g */
            public final /* synthetic */ Object mo833g(final C6265c.a aVar) {
                final C16674X c16674x2 = c16674x;
                c16674x2.getClass();
                final C3832m.g gVar5 = gVar3;
                final C3832m.g gVar6 = gVar4;
                return Boolean.valueOf(c16674x2.f54465b.post(new Runnable() { // from class: com.google.android.gms.internal.cast.V
                    @Override // java.lang.Runnable
                    public final void run() {
                        C7190F c7190fM9692d;
                        C16726d0 c16726d0 = c16674x2.f54464a;
                        c16726d0.getClass();
                        Set set = c16726d0.f54541b;
                        boolean zIsEmpty = new HashSet(set).isEmpty();
                        C18732b c18732b = C16726d0.f54539j;
                        C6265c.a aVar2 = aVar;
                        C10007q c10007q = null;
                        if (zIsEmpty) {
                            c18732b.m24856a("No need to prepare transfer without any callback", new Object[0]);
                            aVar2.m8605a(null);
                            return;
                        }
                        int i11 = 1;
                        if (gVar5.f13021l != 1) {
                            c18732b.m24856a("No need to prepare transfer when transferring from local", new Object[0]);
                            aVar2.m8605a(null);
                            return;
                        }
                        C18127h c18127hM20518d = c16726d0.m20518d();
                        if (c18127hM20518d == null || !c18127hM20518d.m24135j()) {
                            c18732b.m24856a("No need to prepare transfer when there is no media session", new Object[0]);
                            aVar2.m8605a(null);
                            return;
                        }
                        c18732b.m24856a("Prepare route transfer for changing endpoint", new Object[0]);
                        C3832m.g gVar7 = gVar6;
                        if (gVar7.f13021l == 0) {
                            C16873t3.m20686a(EnumC16598N2.CAST_TRANSFER_TO_LOCAL_USED);
                        } else {
                            i11 = CastDevice.m20333a0(gVar7.f13028s) == null ? 3 : 2;
                        }
                        c16726d0.f54544e = i11;
                        c16726d0.f54547h = aVar2;
                        c18732b.m24856a("notify transferring with type = %d", Integer.valueOf(i11));
                        Iterator it = new HashSet(set).iterator();
                        while (it.hasNext()) {
                            ((AbstractC10320m) it.next()).onTransferring(c16726d0.f54544e);
                        }
                        c16726d0.f54548i = null;
                        C20856m.m27423d("Must be called from the main thread.");
                        if (c18127hM20518d.m24124B()) {
                            c18127hM20518d.f58346g = new C7202l();
                            C18127h.f58339x.m24856a("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                            MediaInfo mediaInfoM24130e = c18127hM20518d.m24130e();
                            C10006p c10006pM24132g = c18127hM20518d.m24132g();
                            if (mediaInfoM24130e != null && c10006pM24132g != null) {
                                Boolean bool = Boolean.TRUE;
                                long jM24127b = c18127hM20518d.m24127b();
                                C10002m c10002m = c10006pM24132g.f36621X;
                                double d10 = c10006pM24132g.f36627d;
                                if (Double.compare(d10, 2.0d) > 0 || Double.compare(d10, 0.5d) < 0) {
                                    throw new IllegalArgumentException("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                                }
                                c10007q = new C10007q(new C9996j(mediaInfoM24130e, c10002m, bool, jM24127b, d10, c10006pM24132g.f36634l, c10006pM24132g.f36614L, null, null, null, null, 0L), null);
                            }
                            if (c10007q != null) {
                                c18127hM20518d.f58346g.m9686b(c10007q);
                            } else {
                                c18127hM20518d.f58346g.m9685a(new C18746p());
                            }
                            c7190fM9692d = c18127hM20518d.f58346g.f24506a;
                        } else {
                            c7190fM9692d = C7204n.m9692d(new C18746p());
                        }
                        C8194h c8194h = new C8194h(c16726d0);
                        c7190fM9692d.getClass();
                        c7190fM9692d.mo9667g(C7203m.f24507a, c8194h);
                        c7190fM9692d.mo9664d(new C16715b7(c16726d0));
                        HandlerC16861s0 handlerC16861s0 = c16726d0.f54542c;
                        C20856m.m27427h(handlerC16861s0);
                        RunnableC4433j runnableC4433j = c16726d0.f54543d;
                        C20856m.m27427h(runnableC4433j);
                        handlerC16861s0.postDelayed(runnableC4433j, 20000L);
                    }
                }));
            }
        });
        C3832m.e eVar4 = this.f12877g;
        C3820a c3820a2 = eVar4.f13001h.get();
        if (c3820a2 == null || c3820a2.f12877g != eVar4) {
            eVar4.m5896a();
            return;
        }
        if (eVar4.f13002i != null) {
            throw new IllegalStateException("future is already set");
        }
        eVar4.f13002i = dVarM8604a;
        RunnableC2674b runnableC2674b = new RunnableC2674b(eVar4, 1);
        final b bVar = c3820a2.f12871a;
        Objects.requireNonNull(bVar);
        dVarM8604a.f21049b.mo8594o(runnableC2674b, new Executor() { // from class: N4.n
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
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5828l(C3832m.g gVar, int i10, boolean z10) {
        if (!this.f12880j.contains(gVar)) {
            Objects.toString(gVar);
            return;
        }
        if (!gVar.f13016g) {
            gVar.toString();
            return;
        }
        C3832m.g gVar2 = this.f12874d;
        if (gVar2 != gVar) {
            C3832m.d dVarM5899a = gVar2 != null ? gVar2.m5899a() : null;
            if (dVarM5899a != null && Collections.unmodifiableList(dVarM5899a.f13031v).size() == 1) {
                AbstractC3828i.b.a aVar = (AbstractC3828i.b.a) dVarM5899a.f12993x.get(gVar.f13012c);
                int i11 = aVar != null ? aVar.f12966b : 4;
                if (i11 != 3) {
                }
            }
            AbstractC3828i abstractC3828iM5900c = gVar.m5900c();
            C3824e c3824e = this.f12889s;
            if (abstractC3828iM5900c != c3824e || this.f12874d == gVar) {
                m5829m(gVar, i10, z10);
                return;
            }
            String str = gVar.f13011b;
            MediaRoute2Info mediaRoute2InfoM5843h = c3824e.m5843h(str);
            if (mediaRoute2InfoM5843h == null) {
                return;
            }
            if (TextUtils.equals(c3824e.f12920U, str)) {
                mediaRoute2InfoM5843h.toString();
                return;
            } else {
                c3824e.f12920U = str;
                c3824e.f12921j.transferTo(mediaRoute2InfoM5843h);
                return;
            }
        }
        gVar.toString();
    }

    /* JADX INFO: renamed from: m */
    public final void m5829m(C3832m.g gVar, int i10, boolean z10) {
        C3830k c3830k;
        if (this.f12874d == gVar) {
            return;
        }
        boolean z11 = gVar == this.f12893w;
        if (this.f12894x != null && z11) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            for (int i11 = 3; i11 < stackTrace.length; i11++) {
                StackTraceElement stackTraceElement = stackTrace[i11];
                stackTraceElement.getClassName();
                stackTraceElement.getMethodName();
                stackTraceElement.getLineNumber();
            }
            if (this.f12874d != null) {
                Locale locale = Locale.US;
                C3832m.m5878b();
                C3832m.g gVar2 = C3832m.m5879c().f12894x;
            }
            this.f12878h.getPackageName();
        }
        if (this.f12895y != null) {
            this.f12895y = null;
            AbstractC3828i.b bVar = this.f12896z;
            if (bVar != null) {
                bVar.mo5871h(3);
                this.f12896z.mo5847d();
                this.f12896z = null;
            }
        }
        if (m5825i() && (c3830k = gVar.f13010a.f13009e) != null && c3830k.f12979b) {
            AbstractC3828i abstractC3828iM5900c = gVar.m5900c();
            String str = gVar.f13011b;
            Bundle bundle = new Bundle();
            bundle.putString("clientPackageName", this.f12878h.getPackageName());
            AbstractC3828i.b bVarMo5839a = abstractC3828iM5900c.mo5839a(str, new AbstractC3828i.f(bundle));
            if (bVarMo5839a != null) {
                Executor mainExecutor = this.f12878h.getMainExecutor();
                a aVar = this.f12870F;
                synchronized (bVarMo5839a.f12960a) {
                    try {
                        if (mainExecutor == null) {
                            throw new NullPointerException("Executor shouldn't be null");
                        }
                        if (aVar == null) {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                        bVarMo5839a.f12961b = mainExecutor;
                        bVarMo5839a.f12962c = aVar;
                        ArrayList arrayList = bVarMo5839a.f12964e;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            C3826g c3826g = bVarMo5839a.f12963d;
                            ArrayList arrayList2 = bVarMo5839a.f12964e;
                            bVarMo5839a.f12963d = null;
                            bVarMo5839a.f12964e = null;
                            bVarMo5839a.f12961b.execute(new RunnableC2713h2(bVarMo5839a, aVar, c3826g, arrayList2, 1));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.f12895y = gVar;
                this.f12896z = bVarMo5839a;
                bVarMo5839a.mo5869e();
                return;
            }
            gVar.toString();
        }
        AbstractC3828i abstractC3828iM5900c2 = gVar.m5900c();
        String str2 = gVar.f13011b;
        Bundle bundle2 = new Bundle();
        bundle2.putString("clientPackageName", this.f12878h.getPackageName());
        AbstractC3828i.e eVarMo5863c = abstractC3828iM5900c2.mo5863c(str2, new AbstractC3828i.f(bundle2));
        if (eVarMo5863c != null) {
            eVarMo5863c.mo5869e();
        }
        if (this.f12874d != null) {
            m5827k(this, gVar, eVarMo5863c, i10, z10, null, null);
            return;
        }
        this.f12874d = gVar;
        this.f12875e = eVarMo5863c;
        b bVar2 = this.f12871a;
        bVar2.getClass();
        Message messageObtainMessage = bVar2.obtainMessage(C13449BR.isTrackActionVisible, new i(null, gVar, z10));
        messageObtainMessage.arg1 = i10;
        messageObtainMessage.sendToTarget();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:72:0x0149  */
    /* JADX WARN: Code duplicated, block: B:79:0x0159  */
    /* JADX INFO: renamed from: n */
    public final void m5830n() {
        int i10;
        int i11;
        C3831l.a aVar = new C3831l.a();
        C3835p c3835p = this.f12891u;
        long j10 = 0;
        c3835p.f13035c = 0L;
        int i12 = 0;
        c3835p.f13037e = false;
        c3835p.f13036d = SystemClock.elapsedRealtime();
        c3835p.f13033a.removeCallbacks(c3835p.f13034b);
        ArrayList<WeakReference<C3832m>> arrayList = this.f12879i;
        int size = arrayList.size();
        int i13 = 0;
        boolean z10 = false;
        while (true) {
            int i14 = size - 1;
            if (i14 < 0) {
                C3831l.a aVar2 = aVar;
                long j11 = j10;
                C3835p c3835p2 = this.f12891u;
                if (c3835p2.f13037e) {
                    long j12 = c3835p2.f13035c;
                    if (j12 > j11) {
                        c3835p2.f13033a.postDelayed(c3835p2.f13034b, j12);
                    }
                }
                boolean z11 = c3835p2.f13037e;
                this.f12867C = i13;
                C3831l c3831lM5877a = z10 ? aVar2.m5877a() : C3831l.f12980c;
                C3831l c3831lM5877a2 = aVar2.m5877a();
                if (m5825i()) {
                    C3827h c3827h = this.f12866B;
                    if (c3827h != null) {
                        c3827h.m5861a();
                        if (!c3827h.f12951b.equals(c3831lM5877a2) || this.f12866B.m5862b() != z11) {
                            if (c3831lM5877a2.m5876d() || z11) {
                                this.f12866B = new C3827h(c3831lM5877a2, z11);
                            } else if (this.f12866B != null) {
                                this.f12866B = null;
                            }
                            this.f12889s.m5865g(this.f12866B);
                        }
                    } else if (c3831lM5877a2.m5876d()) {
                        this.f12866B = new C3827h(c3831lM5877a2, z11);
                        this.f12889s.m5865g(this.f12866B);
                    } else {
                        this.f12866B = new C3827h(c3831lM5877a2, z11);
                        this.f12889s.m5865g(this.f12866B);
                    }
                }
                C3827h c3827h2 = this.f12865A;
                if (c3827h2 != null) {
                    c3827h2.m5861a();
                    if (c3827h2.f12951b.equals(c3831lM5877a) && this.f12865A.m5862b() == z11) {
                        return;
                    }
                }
                if (!c3831lM5877a.m5876d() || z11) {
                    this.f12865A = new C3827h(c3831lM5877a, z11);
                } else if (this.f12865A == null) {
                    return;
                } else {
                    this.f12865A = null;
                }
                Iterator<C3832m.f> it = this.f12883m.iterator();
                while (it.hasNext()) {
                    AbstractC3828i abstractC3828i = it.next().f13005a;
                    if (abstractC3828i != this.f12889s) {
                        abstractC3828i.m5865g(this.f12865A);
                    }
                }
                return;
            }
            C3832m c3832m = arrayList.get(i14).get();
            if (c3832m == null) {
                arrayList.remove(i14);
            } else {
                ArrayList<C3832m.b> arrayList2 = c3832m.f12986b;
                int size2 = arrayList2.size();
                i13 += size2;
                int i15 = i12;
                while (i15 < size2) {
                    C3832m.b bVar = arrayList2.get(i15);
                    C3831l c3831l = bVar.f12989c;
                    if (c3831l == null) {
                        throw new IllegalArgumentException("selector must not be null");
                    }
                    ArrayList<String> arrayListM5875c = c3831l.m5875c();
                    if (!arrayListM5875c.isEmpty()) {
                        for (String str : arrayListM5875c) {
                            if (str == null) {
                                throw new IllegalArgumentException("category must not be null");
                            }
                            if (aVar.f12983a == null) {
                                aVar.f12983a = new ArrayList<>();
                            }
                            if (!aVar.f12983a.contains(str)) {
                                aVar.f12983a.add(str);
                            }
                        }
                    }
                    int i16 = (bVar.f12990d & 1) != 0 ? 1 : i12;
                    C3835p c3835p3 = this.f12891u;
                    long j13 = j10;
                    long j14 = bVar.f12991e;
                    if (i16 == 0) {
                        c3835p3.getClass();
                        i10 = i14;
                    } else {
                        i10 = i14;
                        long j15 = c3835p3.f13036d;
                        if (j15 - j14 < 30000) {
                            c3835p3.f13035c = Math.max(c3835p3.f13035c, (j14 + 30000) - j15);
                            c3835p3.f13037e = true;
                        }
                        if (i16 != 0) {
                            z10 = true;
                        }
                        i11 = bVar.f12990d;
                        if ((i11 & 4) != 0 && !this.f12887q) {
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
                    i11 = bVar.f12990d;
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
    /* JADX INFO: renamed from: o */
    public final void m5831o() {
        MediaRouter2.RoutingController routingController;
        C3832m.g gVar = this.f12874d;
        if (gVar == null) {
            c cVar = this.f12868D;
            if (cVar != null) {
                cVar.m5838a();
                return;
            }
            return;
        }
        int i10 = gVar.f13025p;
        C3843x c3843x = this.f12885o;
        c3843x.f13122a = i10;
        c3843x.f13123b = gVar.f13026q;
        c3843x.f13124c = (!gVar.m5902e() || C3832m.m5884h()) ? gVar.f13024o : 0;
        c3843x.f13125d = this.f12874d.f13022m;
        if (m5825i() && this.f12874d.m5900c() == this.f12889s) {
            AbstractC3828i.e eVar = this.f12875e;
            int i11 = C3824e.f12914V;
            c3843x.f13126e = ((eVar instanceof C3824e.d) && (routingController = ((C3824e.d) eVar).f12928g) != null) ? routingController.getId() : null;
        } else {
            c3843x.f13126e = null;
        }
        Iterator<f> it = this.f12884n.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw null;
        }
        c cVar2 = this.f12868D;
        if (cVar2 != null) {
            C3832m.g gVar2 = this.f12874d;
            C3832m.g gVar3 = this.f12893w;
            if (gVar3 == null) {
                throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
            }
            if (gVar2 == gVar3 || gVar2 == this.f12894x) {
                cVar2.m5838a();
                return;
            }
            int i12 = c3843x.f13124c == 1 ? 2 : 0;
            int i13 = c3843x.f13123b;
            int i14 = c3843x.f13122a;
            String str = c3843x.f13126e;
            MediaSessionCompat mediaSessionCompat = cVar2.f12901a;
            if (mediaSessionCompat != null) {
                C3823d c3823d = cVar2.f12902b;
                if (c3823d != null && i12 == 0 && i13 == 0) {
                    c3823d.f82035d = i14;
                    if (c3823d.f82036e == null) {
                        c3823d.f82036e = new C3206E(c3823d, c3823d.f82032a, c3823d.f82033b, c3823d.f82035d, c3823d.f82034c, 1);
                    }
                    AbstractC24294d.a.m30514a(c3823d.f82036e, i14);
                    return;
                }
                C3823d c3823d2 = new C3823d(cVar2, i12, i13, i14, str);
                cVar2.f12902b = c3823d2;
                MediaSessionCompat.C8580f c8580f = mediaSessionCompat.f29637a;
                c8580f.getClass();
                if (c3823d2.f82036e == null) {
                    c3823d2.f82036e = new C3206E(c3823d2, i12, i13, c3823d2.f82035d, str, 1);
                }
                c8580f.f29653a.setPlaybackToRemote(c3823d2.f82036e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:67:0x014c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0150  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public final void m5832p(C3832m.f fVar, C3830k c3830k) {
        boolean z10;
        Iterator<C3826g> it;
        if (fVar.f13009e != c3830k) {
            fVar.f13009e = c3830k;
            ArrayList<C3832m.g> arrayList = this.f12880j;
            ArrayList arrayList2 = fVar.f13006b;
            int i10 = 0;
            b bVar = this.f12871a;
            if (c3830k != null) {
                List<C3826g> list = c3830k.f12978a;
                int size = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 < size) {
                        C3826g c3826g = list.get(i11);
                        if (c3826g != null && c3826g.m5857e()) {
                            i11++;
                        } else if (c3830k != this.f12890t.f12958g) {
                            if (c3830k != null) {
                                c3830k.toString();
                            } else {
                                Objects.toString(fVar.f13008d.f12971a);
                            }
                            z10 = false;
                        }
                    }
                    ArrayList<C24287b> arrayList3 = new ArrayList();
                    ArrayList<C24287b> arrayList4 = new ArrayList();
                    Iterator<C3826g> it2 = list.iterator();
                    int i12 = 0;
                    boolean z11 = false;
                    while (it2.hasNext()) {
                        C3826g next = it2.next();
                        if (next == null || !next.m5857e()) {
                            it = it2;
                            Objects.toString(next);
                        } else {
                            String strM5856d = next.m5856d();
                            int size2 = arrayList2.size();
                            int i13 = 0;
                            while (true) {
                                if (i13 >= size2) {
                                    i13 = -1;
                                    break;
                                } else if (((C3832m.g) arrayList2.get(i13)).f13011b.equals(strM5856d)) {
                                    break;
                                } else {
                                    i13++;
                                }
                            }
                            if (i13 < 0) {
                                it = it2;
                                C3832m.g gVar = new C3832m.g(fVar, strM5856d, m5818b(fVar, strM5856d), next.f12945a.getBoolean("isSystemRoute", false));
                                int i14 = i12 + 1;
                                arrayList2.add(i12, gVar);
                                arrayList.add(gVar);
                                if (next.m5855c().isEmpty()) {
                                    gVar.m5906i(next);
                                    bVar.m5837b(C13449BR.isSwipingActionSupported, gVar);
                                } else {
                                    arrayList3.add(new C24287b(gVar, next));
                                }
                                i12 = i14;
                            } else {
                                it = it2;
                                if (i13 < i12) {
                                    next.toString();
                                } else {
                                    C3832m.g gVar2 = (C3832m.g) arrayList2.get(i13);
                                    int i15 = i12 + 1;
                                    Collections.swap(arrayList2, i13, i12);
                                    if (!next.m5855c().isEmpty()) {
                                        arrayList4.add(new C24287b(gVar2, next));
                                    } else if (m5833q(gVar2, next) != 0 && gVar2 == this.f12874d) {
                                        i12 = i15;
                                        z11 = true;
                                    }
                                    i12 = i15;
                                }
                            }
                        }
                        it2 = it;
                    }
                    for (C24287b c24287b : arrayList3) {
                        C3832m.g gVar3 = (C3832m.g) c24287b.f82021a;
                        gVar3.m5906i((C3826g) c24287b.f82022b);
                        bVar.m5837b(C13449BR.isSwipingActionSupported, gVar3);
                    }
                    boolean z12 = z11;
                    for (C24287b c24287b2 : arrayList4) {
                        C3832m.g gVar4 = (C3832m.g) c24287b2.f82021a;
                        if (m5833q(gVar4, (C3826g) c24287b2.f82022b) != 0 && gVar4 == this.f12874d) {
                            z12 = true;
                        }
                    }
                    z10 = z12;
                    i10 = i12;
                }
            } else {
                if (c3830k != null) {
                    c3830k.toString();
                } else {
                    Objects.toString(fVar.f13008d.f12971a);
                }
                z10 = false;
            }
            for (int size3 = arrayList2.size() - 1; size3 >= i10; size3--) {
                C3832m.g gVar5 = (C3832m.g) arrayList2.get(size3);
                gVar5.m5906i(null);
                arrayList.remove(gVar5);
            }
            m5834r(z10);
            for (int size4 = arrayList2.size() - 1; size4 >= i10; size4--) {
                bVar.m5837b(C13449BR.isTableTopPosture, (C3832m.g) arrayList2.remove(size4));
            }
            bVar.m5837b(515, fVar);
        }
    }

    /* JADX INFO: renamed from: q */
    public final int m5833q(C3832m.g gVar, C3826g c3826g) {
        int iM5906i = gVar.m5906i(c3826g);
        if (iM5906i != 0) {
            int i10 = iM5906i & 1;
            b bVar = this.f12871a;
            if (i10 != 0) {
                bVar.m5837b(C13449BR.isTabletPortrait, gVar);
            }
            if ((iM5906i & 2) != 0) {
                bVar.m5837b(C13449BR.isTitleEditable, gVar);
            }
            if ((iM5906i & 4) != 0) {
                bVar.m5837b(C13449BR.isTitleVisible, gVar);
            }
        }
        return iM5906i;
    }

    /* JADX INFO: renamed from: r */
    public final void m5834r(boolean z10) {
        C3832m.g gVar = this.f12893w;
        if (gVar != null && !gVar.m5903f()) {
            Objects.toString(this.f12893w);
            this.f12893w = null;
        }
        C3832m.g gVar2 = this.f12893w;
        ArrayList<C3832m.g> arrayList = this.f12880j;
        if (gVar2 == null) {
            for (C3832m.g gVar3 : arrayList) {
                if (gVar3.m5900c() == this.f12890t && gVar3.f13011b.equals("DEFAULT_ROUTE") && gVar3.m5903f()) {
                    this.f12893w = gVar3;
                    Objects.toString(gVar3);
                    break;
                }
            }
        }
        C3832m.g gVar4 = this.f12894x;
        if (gVar4 != null && !gVar4.m5903f()) {
            Objects.toString(this.f12894x);
            this.f12894x = null;
        }
        if (this.f12894x == null) {
            for (C3832m.g gVar5 : arrayList) {
                if (gVar5.m5900c() == this.f12890t && gVar5.m5910m("android.media.intent.category.LIVE_AUDIO") && !gVar5.m5910m("android.media.intent.category.LIVE_VIDEO") && gVar5.m5903f()) {
                    this.f12894x = gVar5;
                    Objects.toString(gVar5);
                    break;
                }
            }
        }
        C3832m.g gVar6 = this.f12874d;
        if (gVar6 == null || !gVar6.f13016g) {
            Objects.toString(gVar6);
            m5829m(m5819c(), 0, true);
        } else if (z10) {
            m5826j();
            m5831o();
        }
    }
}

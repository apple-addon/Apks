package p082de;

import Ei.S;
import Ve.l;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.internal.cast.HandlerC4496s0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p038be.C3116e;
import p038be.C3121j;
import p038be.C3125n;
import p038be.C3126o;
import p038be.C3127p;
import p038be.Q;
import p146ge.C4992a;
import p146ge.C4993b;
import p146ge.q;
import p146ge.t;
import p227ke.k;
import p245le.AbstractC5411p;
import p283ne.C5538m;

/* JADX INFO: renamed from: de.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4929h implements C3116e.d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final C4993b f56831x = new C4993b("RemoteMediaClient", null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f56834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4944x f56835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4925d f56836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Q f56837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l f56838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArrayList f56839h = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CopyOnWriteArrayList f56840j = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ConcurrentHashMap f56841k = new ConcurrentHashMap();
    public final ConcurrentHashMap l = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f56832a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerC4496s0 f56833b = new HandlerC4496s0(Looper.getMainLooper());

    /* JADX INFO: renamed from: de.h$b */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public interface b {
        void a();

        void b();

        void c();

        void d();

        void e();

        void f();
    }

    /* JADX INFO: renamed from: de.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c extends k {
    }

    /* JADX INFO: renamed from: de.h$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void a(long j10, long j11);
    }

    static {
        String str = q.f58794y;
    }

    public C4929h(q qVar) {
        C4944x c4944x = new C4944x(this);
        this.f56835d = c4944x;
        this.f56834c = qVar;
        qVar.f58798h = new F(this);
        qVar.f58825c = c4944x;
        this.f56836e = new C4925d(this);
    }

    public static z A() {
        z zVar = new z(null);
        zVar.a(new y(zVar, new Status(17, null, null, null)));
        return zVar;
    }

    public static final void D(D d10) {
        try {
            d10.n();
        } catch (IllegalArgumentException e10) {
            throw e10;
        } catch (Throwable unused) {
            d10.a(new C(d10, new Status(2100, null, null, null)));
        }
    }

    public final boolean B() {
        return this.f56837f != null;
    }

    public final void C(HashSet hashSet) {
        MediaInfo mediaInfo;
        HashSet hashSet2 = new HashSet(hashSet);
        if (o() || n() || k() || y()) {
            Iterator it = hashSet2.iterator();
            while (it.hasNext()) {
                ((d) it.next()).a(b(), i());
            }
        } else {
            if (!m()) {
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    ((d) it2.next()).a(0L, 0L);
                }
                return;
            }
            C3125n c3125nD = d();
            if (c3125nD == null || (mediaInfo = c3125nD.f36041a) == null) {
                return;
            }
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                ((d) it3.next()).a(0L, mediaInfo.f52776e);
            }
        }
    }

    public final void a(d dVar) {
        C5538m.d("Must be called from the main thread.");
        if (dVar != null) {
            ConcurrentHashMap concurrentHashMap = this.f56841k;
            if (concurrentHashMap.containsKey(dVar)) {
                return;
            }
            ConcurrentHashMap concurrentHashMap2 = this.l;
            H h3 = (H) concurrentHashMap2.get(500L);
            if (h3 == null) {
                h3 = new H(this);
                concurrentHashMap2.put(500L, h3);
            }
            h3.f56753a.add(dVar);
            concurrentHashMap.put(dVar, h3);
            if (j()) {
                C4929h c4929h = h3.f56757e;
                HandlerC4496s0 handlerC4496s0 = c4929h.f56833b;
                G g10 = h3.f56755c;
                handlerC4496s0.removeCallbacks(g10);
                h3.f56756d = true;
                c4929h.f56833b.postDelayed(g10, h3.f56754b);
            }
        }
    }

    public final long b() {
        long jO;
        synchronized (this.f56832a) {
            C5538m.d("Must be called from the main thread.");
            jO = this.f56834c.o();
        }
        return jO;
    }

    public final C3125n c() {
        C5538m.d("Must be called from the main thread.");
        C3127p c3127pG = g();
        if (c3127pG == null) {
            return null;
        }
        return c3127pG.a0(c3127pG.f36067c);
    }

    public final C3125n d() {
        C5538m.d("Must be called from the main thread.");
        C3127p c3127pG = g();
        if (c3127pG == null) {
            return null;
        }
        return c3127pG.a0(c3127pG.f36075x);
    }

    public final MediaInfo e() {
        MediaInfo mediaInfo;
        synchronized (this.f56832a) {
            C5538m.d("Must be called from the main thread.");
            C3127p c3127p = this.f56834c.f58796f;
            mediaInfo = c3127p == null ? null : c3127p.f36065a;
        }
        return mediaInfo;
    }

    public final C4925d f() {
        C4925d c4925d;
        synchronized (this.f56832a) {
            C5538m.d("Must be called from the main thread.");
            c4925d = this.f56836e;
        }
        return c4925d;
    }

    public final C3127p g() {
        C3127p c3127p;
        synchronized (this.f56832a) {
            C5538m.d("Must be called from the main thread.");
            c3127p = this.f56834c.f58796f;
        }
        return c3127p;
    }

    public final int h() {
        int i10;
        synchronized (this.f56832a) {
            C5538m.d("Must be called from the main thread.");
            C3127p c3127pG = g();
            i10 = c3127pG != null ? c3127pG.f36069e : 1;
        }
        return i10;
    }

    public final long i() {
        long j10;
        synchronized (this.f56832a) {
            C5538m.d("Must be called from the main thread.");
            C3127p c3127p = this.f56834c.f58796f;
            MediaInfo mediaInfo = c3127p == null ? null : c3127p.f36065a;
            j10 = mediaInfo != null ? mediaInfo.f52776e : 0L;
        }
        return j10;
    }

    public final boolean j() {
        C5538m.d("Must be called from the main thread.");
        return k() || y() || o() || n() || m();
    }

    public final boolean k() {
        C5538m.d("Must be called from the main thread.");
        C3127p c3127pG = g();
        return c3127pG != null && c3127pG.f36069e == 4;
    }

    public final boolean l() {
        C5538m.d("Must be called from the main thread.");
        MediaInfo mediaInfoE = e();
        return mediaInfoE != null && mediaInfoE.f52773b == 2;
    }

    public final boolean m() {
        C5538m.d("Must be called from the main thread.");
        C3127p c3127pG = g();
        return (c3127pG == null || c3127pG.f36075x == 0) ? false : true;
    }

    public final boolean n() {
        int i10;
        C5538m.d("Must be called from the main thread.");
        C3127p c3127pG = g();
        if (c3127pG == null) {
            return false;
        }
        if (c3127pG.f36069e == 3) {
            return true;
        }
        if (!l()) {
            return false;
        }
        synchronized (this.f56832a) {
            C5538m.d("Must be called from the main thread.");
            C3127p c3127pG2 = g();
            i10 = c3127pG2 != null ? c3127pG2.f36070f : 0;
        }
        return i10 == 2;
    }

    public final boolean o() {
        C5538m.d("Must be called from the main thread.");
        C3127p c3127pG = g();
        return c3127pG != null && c3127pG.f36069e == 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0136  */
    @Override // p038be.C3116e.d
    public final void onMessageReceived(CastDevice castDevice, String str, String str2) {
        byte b10;
        int i10;
        int iB0;
        boolean z10;
        C3127p c3127p;
        int[] iArrH;
        byte b11;
        q qVar = this.f56834c;
        C4993b c4993b = qVar.f58823a;
        c4993b.a("message received: %s", str2);
        try {
            JSONObject jSONObject = new JSONObject(str2);
            String string = jSONObject.getString("type");
            long jOptLong = jSONObject.optLong("requestId", -1L);
            switch (string) {
                case "LOAD_CANCELLED":
                    b10 = 3;
                    break;
                case "QUEUE_ITEMS":
                    b10 = 8;
                    break;
                case "INVALID_REQUEST":
                    b10 = 4;
                    break;
                case "LOAD_FAILED":
                    b10 = 2;
                    break;
                case "ERROR":
                    b10 = 5;
                    break;
                case "QUEUE_CHANGE":
                    b10 = 7;
                    break;
                case "INVALID_PLAYER_STATE":
                    b10 = 1;
                    break;
                case "MEDIA_STATUS":
                    b10 = 0;
                    break;
                case "QUEUE_ITEM_IDS":
                    b10 = 6;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            t tVar = qVar.f58800j;
            List list = qVar.f58826d;
            switch (b10) {
                case 0:
                    JSONArray jSONArray = jSONObject.getJSONArray(EmojiClass.COLUMN_EMOJI_STATUS);
                    if (jSONArray.length() > 0) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(0);
                        boolean zC = tVar.c(jOptLong);
                        t tVar2 = qVar.f58804o;
                        if (!tVar2.b() || tVar2.c(jOptLong)) {
                            t tVar3 = qVar.f58805p;
                            i10 = (!tVar3.b() || tVar3.c(jOptLong)) ? 0 : 1;
                        }
                        if (zC || (c3127p = qVar.f58796f) == null) {
                            C3127p c3127p2 = new C3127p(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                            c3127p2.b0(0, jSONObject2);
                            qVar.f58796f = c3127p2;
                            qVar.f58795e = SystemClock.elapsedRealtime();
                            iB0 = 127;
                        } else {
                            iB0 = c3127p.b0(i10, jSONObject2);
                        }
                        if ((iB0 & 1) != 0) {
                            qVar.f58795e = SystemClock.elapsedRealtime();
                            qVar.f58799i = -1;
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((iB0 & 2) != 0) {
                            qVar.f58795e = SystemClock.elapsedRealtime();
                            z10 = true;
                        }
                        if ((iB0 & 128) != 0) {
                            qVar.f58795e = SystemClock.elapsedRealtime();
                        }
                        if ((iB0 & 4) != 0) {
                            qVar.j();
                        }
                        if ((iB0 & 8) != 0) {
                            qVar.k();
                        }
                        if ((iB0 & 16) != 0) {
                            qVar.l();
                        }
                        if ((iB0 & 32) != 0) {
                            qVar.f58795e = SystemClock.elapsedRealtime();
                            F f10 = qVar.f58798h;
                            if (f10 != null) {
                                C4929h c4929h = f10.f56751a;
                                Iterator it = c4929h.f56839h.iterator();
                                while (it.hasNext()) {
                                    ((b) it.next()).a();
                                }
                                Iterator it2 = c4929h.f56840j.iterator();
                                while (it2.hasNext()) {
                                    ((a) it2.next()).onAdBreakStatusUpdated();
                                }
                            }
                        }
                        if ((iB0 & 64) != 0) {
                            qVar.f58795e = SystemClock.elapsedRealtime();
                        } else if (z10) {
                        }
                        qVar.i();
                    } else {
                        qVar.f58796f = null;
                        qVar.i();
                        qVar.j();
                        qVar.k();
                        qVar.l();
                    }
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((t) it3.next()).d(jOptLong, 0, null);
                    }
                    break;
                case 1:
                    c4993b.c("received unexpected error: Invalid Player State.", new Object[0]);
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        ((t) it4.next()).d(jOptLong, 2100, q.n(jSONObject));
                    }
                    break;
                case 2:
                    tVar.d(jOptLong, 2100, q.n(jSONObject));
                    break;
                case 3:
                    tVar.d(jOptLong, 2101, q.n(jSONObject));
                    break;
                case 4:
                    c4993b.c("received unexpected error: Invalid Request.", new Object[0]);
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        ((t) it5.next()).d(jOptLong, 2001, q.n(jSONObject));
                    }
                    break;
                case 5:
                    Iterator it6 = list.iterator();
                    while (it6.hasNext()) {
                        ((t) it6.next()).d(jOptLong, 2100, q.n(jSONObject));
                    }
                    if (qVar.f58798h != null) {
                        MediaError mediaErrorA0 = MediaError.a0(jSONObject);
                        Iterator it7 = qVar.f58798h.f56751a.f56840j.iterator();
                        while (it7.hasNext()) {
                            ((a) it7.next()).onMediaError(mediaErrorA0);
                        }
                    }
                    break;
                case 6:
                    qVar.f58811v.d(jOptLong, 0, null);
                    qVar.g(jSONObject, "QUEUE_ITEM_IDS");
                    if (qVar.f58798h != null && (iArrH = q.h(jSONObject.getJSONArray("itemIds"))) != null) {
                        Iterator it8 = qVar.f58798h.f56751a.f56840j.iterator();
                        while (it8.hasNext()) {
                            ((a) it8.next()).zzb(iArrH);
                        }
                        break;
                    }
                    break;
                case 7:
                    qVar.f58812x.d(jOptLong, 0, null);
                    qVar.g(jSONObject, "QUEUE_CHANGE");
                    if (qVar.f58798h != null) {
                        String string2 = jSONObject.getString("changeType");
                        int[] iArrH2 = q.h(jSONObject.getJSONArray("itemIds"));
                        int iOptInt = jSONObject.optInt("insertBefore", 0);
                        if (iArrH2 != null) {
                            switch (string2) {
                                case "INSERT":
                                    b11 = 0;
                                    break;
                                case "REMOVE":
                                    b11 = 2;
                                    break;
                                case "UPDATE":
                                    b11 = 3;
                                    break;
                                case "ITEMS_CHANGE":
                                    b11 = 1;
                                    break;
                                default:
                                    b11 = -1;
                                    break;
                            }
                            if (b11 == 0) {
                                Iterator it9 = qVar.f58798h.f56751a.f56840j.iterator();
                                while (it9.hasNext()) {
                                    ((a) it9.next()).zzc(iArrH2, iOptInt);
                                }
                                break;
                            } else if (b11 == 1) {
                                Iterator it10 = qVar.f58798h.f56751a.f56840j.iterator();
                                while (it10.hasNext()) {
                                    ((a) it10.next()).zzd(iArrH2);
                                }
                                break;
                            } else if (b11 == 2) {
                                Iterator it11 = qVar.f58798h.f56751a.f56840j.iterator();
                                while (it11.hasNext()) {
                                    ((a) it11.next()).zze(iArrH2);
                                }
                                break;
                            } else if (b11 == 3) {
                                int[] iArrH3 = q.h(jSONObject.getJSONArray("itemIds"));
                                C5538m.i(iArrH3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                if (jSONArrayOptJSONArray != null) {
                                    ArrayList arrayListF = C4992a.f(iArrH3);
                                    int iOptInt2 = jSONObject.optInt("insertBefore", 0);
                                    int[] iArrH4 = q.h(jSONArrayOptJSONArray);
                                    C5538m.h(iArrH4);
                                    ArrayList arrayListF2 = C4992a.f(iArrH4);
                                    Iterator it12 = qVar.f58798h.f56751a.f56840j.iterator();
                                    while (it12.hasNext()) {
                                        ((a) it12.next()).zzg(arrayListF, arrayListF2, iOptInt2);
                                    }
                                } else {
                                    Iterator it13 = qVar.f58798h.f56751a.f56840j.iterator();
                                    while (it13.hasNext()) {
                                        ((a) it13.next()).zzb(iArrH3);
                                    }
                                }
                                break;
                            }
                        }
                    }
                    break;
                case 8:
                    qVar.w.d(jOptLong, 0, null);
                    qVar.g(jSONObject, "QUEUE_ITEMS");
                    if (qVar.f58798h != null) {
                        JSONArray jSONArray2 = jSONObject.getJSONArray("items");
                        C3125n[] c3125nArr = new C3125n[jSONArray2.length()];
                        for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                            c3125nArr[i11] = new C3125n.a(jSONArray2.getJSONObject(i11)).a();
                        }
                        Iterator it14 = qVar.f58798h.f56751a.f56840j.iterator();
                        while (it14.hasNext()) {
                            ((a) it14.next()).zzf(c3125nArr);
                        }
                    }
                    break;
            }
        } catch (JSONException e10) {
            c4993b.c("Message is malformed (%s); ignoring: %s", e10.getMessage(), str2);
        }
    }

    public final boolean p() {
        C5538m.d("Must be called from the main thread.");
        C3127p c3127pG = g();
        return c3127pG != null && c3127pG.f36058T;
    }

    public final BasePendingResult q(C3121j c3121j) {
        C5538m.d("Must be called from the main thread.");
        if (!B()) {
            return A();
        }
        r rVar = new r(this, c3121j);
        D(rVar);
        return rVar;
    }

    public final void r() {
        C5538m.d("Must be called from the main thread.");
        if (B()) {
            D(new C4932k(this));
        } else {
            A();
        }
    }

    public final void s() {
        C5538m.d("Must be called from the main thread.");
        if (B()) {
            D(new C4931j(this));
        } else {
            A();
        }
    }

    public final void t(a aVar) {
        C5538m.d("Must be called from the main thread.");
        if (aVar != null) {
            this.f56840j.add(aVar);
        }
    }

    public final BasePendingResult u(C3126o c3126o) {
        C5538m.d("Must be called from the main thread.");
        if (!B()) {
            return A();
        }
        C4942v c4942v = new C4942v(this, c3126o);
        D(c4942v);
        return c4942v;
    }

    public final void v() {
        C5538m.d("Must be called from the main thread.");
        int iH = h();
        if (iH == 4 || iH == 2) {
            C5538m.d("Must be called from the main thread.");
            if (B()) {
                D(new C4939s(this));
                return;
            } else {
                A();
                return;
            }
        }
        C5538m.d("Must be called from the main thread.");
        if (B()) {
            D(new C4941u(this));
        } else {
            A();
        }
    }

    public final void w(Q q2) {
        C3116e.d dVar;
        Q q10 = this.f56837f;
        if (q10 == q2) {
            return;
        }
        if (q10 != null) {
            q qVar = this.f56834c;
            List list = qVar.f58826d;
            synchronized (list) {
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((t) it.next()).e(2002);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            qVar.m();
            this.f56836e.e();
            C5538m.d("Must be called from the main thread.");
            String str = this.f56834c.f58824b;
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Channel namespace cannot be null or empty");
            }
            HashMap map = q10.f35935D;
            synchronized (map) {
                dVar = (C3116e.d) map.remove(str);
            }
            AbstractC5411p.a aVarA = AbstractC5411p.a();
            aVarA.f64446a = new S(q10, dVar, str, 3);
            aVarA.f64449d = 8414;
            q10.d(1, aVarA.a());
            this.f56835d.f56865a = null;
            this.f56833b.removeCallbacksAndMessages(null);
        }
        this.f56837f = q2;
        if (q2 != null) {
            this.f56835d.f56865a = q2;
        }
    }

    public final void x() {
        Q q2 = this.f56837f;
        if (q2 == null) {
            return;
        }
        C5538m.d("Must be called from the main thread.");
        q2.m(this.f56834c.f58824b, this);
        C5538m.d("Must be called from the main thread.");
        if (B()) {
            D(new W(this));
        } else {
            A();
        }
    }

    public final boolean y() {
        C5538m.d("Must be called from the main thread.");
        C3127p c3127pG = g();
        return c3127pG != null && c3127pG.f36069e == 5;
    }

    public final int z() {
        C3125n c3125nD;
        if (e() != null && j()) {
            if (k()) {
                return 6;
            }
            if (o()) {
                return 3;
            }
            if (n()) {
                return 2;
            }
            if (m() && (c3125nD = d()) != null && c3125nD.f36041a != null) {
                return 6;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: de.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        public void onAdBreakStatusUpdated() {
        }

        public void onMetadataUpdated() {
        }

        public void onPreloadStatusUpdated() {
        }

        public void onQueueStatusUpdated() {
        }

        public void onSendingRemoteMediaRequest() {
        }

        public void onStatusUpdated() {
        }

        public void zzh() {
        }

        public void onMediaError(MediaError mediaError) {
        }

        public void zzb(int[] iArr) {
        }

        public void zzd(int[] iArr) {
        }

        public void zze(int[] iArr) {
        }

        public void zzf(C3125n[] c3125nArr) {
        }

        public void zzc(int[] iArr, int i10) {
        }

        public void zzg(List list, List list2, int i10) {
        }

        public void zza(String str, long j10, int i10, long j11, long j12) {
        }
    }
}

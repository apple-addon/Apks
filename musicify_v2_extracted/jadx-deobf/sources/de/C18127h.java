package de;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import be.C10004n;
import be.C10005o;
import be.C10006p;
import be.C9969Q;
import be.C9986e;
import be.C9996j;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.internal.cast.HandlerC16861s0;
import ge.C18731a;
import ge.C18732b;
import ge.C18747q;
import ge.C18750t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import ke.InterfaceC19930k;
import ne.C20856m;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p106Ei.C1122S;
import p452Ve.C7202l;
import p750le.AbstractC20376p;

/* JADX INFO: renamed from: de.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18127h implements C9986e.d {

    /* JADX INFO: renamed from: x */
    public static final C18732b f58339x = new C18732b("RemoteMediaClient", null);

    /* JADX INFO: renamed from: c */
    public final C18747q f58342c;

    /* JADX INFO: renamed from: d */
    public final C18143x f58343d;

    /* JADX INFO: renamed from: e */
    public final C18123d f58344e;

    /* JADX INFO: renamed from: f */
    public C9969Q f58345f;

    /* JADX INFO: renamed from: g */
    public C7202l f58346g;

    /* JADX INFO: renamed from: h */
    public final CopyOnWriteArrayList f58347h = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j */
    public final CopyOnWriteArrayList f58348j = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: k */
    public final ConcurrentHashMap f58349k = new ConcurrentHashMap();

    /* JADX INFO: renamed from: l */
    public final ConcurrentHashMap f58350l = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final Object f58340a = new Object();

    /* JADX INFO: renamed from: b */
    public final HandlerC16861s0 f58341b = new HandlerC16861s0(Looper.getMainLooper());

    /* JADX INFO: renamed from: de.h$b */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public interface b {
        /* JADX INFO: renamed from: a */
        void m24152a();

        /* JADX INFO: renamed from: b */
        void m24153b();

        /* JADX INFO: renamed from: c */
        void m24154c();

        /* JADX INFO: renamed from: d */
        void m24155d();

        /* JADX INFO: renamed from: e */
        void m24156e();

        /* JADX INFO: renamed from: f */
        void m24157f();
    }

    /* JADX INFO: renamed from: de.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c extends InterfaceC19930k {
    }

    /* JADX INFO: renamed from: de.h$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo17519a(long j10, long j11);
    }

    static {
        String str = C18747q.f60352y;
    }

    public C18127h(C18747q c18747q) {
        C18143x c18143x = new C18143x(this);
        this.f58343d = c18143x;
        this.f58342c = c18747q;
        c18747q.f60356h = new C18102F(this);
        c18747q.f60385c = c18143x;
        this.f58344e = new C18123d(this);
    }

    /* JADX INFO: renamed from: A */
    public static C18145z m24122A() {
        C18145z c18145z = new C18145z(null);
        c18145z.m20344a(new C18144y(c18145z, new Status(17, null, null, null)));
        return c18145z;
    }

    /* JADX INFO: renamed from: D */
    public static final void m24123D(AbstractC18100D abstractC18100D) {
        try {
            abstractC18100D.m24085n();
        } catch (IllegalArgumentException e10) {
            throw e10;
        } catch (Throwable unused) {
            abstractC18100D.m20344a(new C18099C(abstractC18100D, new Status(2100, null, null, null)));
        }
    }

    /* JADX INFO: renamed from: B */
    public final boolean m24124B() {
        return this.f58345f != null;
    }

    /* JADX INFO: renamed from: C */
    public final void m24125C(HashSet hashSet) {
        MediaInfo mediaInfo;
        HashSet hashSet2 = new HashSet(hashSet);
        if (m24140o() || m24139n() || m24136k() || m24150y()) {
            Iterator it = hashSet2.iterator();
            while (it.hasNext()) {
                ((d) it.next()).mo17519a(m24127b(), m24134i());
            }
        } else {
            if (!m24138m()) {
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    ((d) it2.next()).mo17519a(0L, 0L);
                }
                return;
            }
            C10004n c10004nM24129d = m24129d();
            if (c10004nM24129d == null || (mediaInfo = c10004nM24129d.f36600a) == null) {
                return;
            }
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                ((d) it3.next()).mo17519a(0L, mediaInfo.f54209e);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m24126a(d dVar) {
        C20856m.m27423d("Must be called from the main thread.");
        if (dVar != null) {
            ConcurrentHashMap concurrentHashMap = this.f58349k;
            if (concurrentHashMap.containsKey(dVar)) {
                return;
            }
            ConcurrentHashMap concurrentHashMap2 = this.f58350l;
            C18104H c18104h = (C18104H) concurrentHashMap2.get(500L);
            if (c18104h == null) {
                c18104h = new C18104H(this);
                concurrentHashMap2.put(500L, c18104h);
            }
            c18104h.f58259a.add(dVar);
            concurrentHashMap.put(dVar, c18104h);
            if (m24135j()) {
                C18127h c18127h = c18104h.f58263e;
                HandlerC16861s0 handlerC16861s0 = c18127h.f58341b;
                C18103G c18103g = c18104h.f58261c;
                handlerC16861s0.removeCallbacks(c18103g);
                c18104h.f58262d = true;
                c18127h.f58341b.postDelayed(c18103g, c18104h.f58260b);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m24127b() {
        long jM24871o;
        synchronized (this.f58340a) {
            C20856m.m27423d("Must be called from the main thread.");
            jM24871o = this.f58342c.m24871o();
        }
        return jM24871o;
    }

    /* JADX INFO: renamed from: c */
    public final C10004n m24128c() {
        C20856m.m27423d("Must be called from the main thread.");
        C10006p c10006pM24132g = m24132g();
        if (c10006pM24132g == null) {
            return null;
        }
        return c10006pM24132g.m14251a0(c10006pM24132g.f36626c);
    }

    /* JADX INFO: renamed from: d */
    public final C10004n m24129d() {
        C20856m.m27423d("Must be called from the main thread.");
        C10006p c10006pM24132g = m24132g();
        if (c10006pM24132g == null) {
            return null;
        }
        return c10006pM24132g.m14251a0(c10006pM24132g.f36635x);
    }

    /* JADX INFO: renamed from: e */
    public final MediaInfo m24130e() {
        MediaInfo mediaInfo;
        synchronized (this.f58340a) {
            C20856m.m27423d("Must be called from the main thread.");
            C10006p c10006p = this.f58342c.f60354f;
            mediaInfo = c10006p == null ? null : c10006p.f36624a;
        }
        return mediaInfo;
    }

    /* JADX INFO: renamed from: f */
    public final C18123d m24131f() {
        C18123d c18123d;
        synchronized (this.f58340a) {
            C20856m.m27423d("Must be called from the main thread.");
            c18123d = this.f58344e;
        }
        return c18123d;
    }

    /* JADX INFO: renamed from: g */
    public final C10006p m24132g() {
        C10006p c10006p;
        synchronized (this.f58340a) {
            C20856m.m27423d("Must be called from the main thread.");
            c10006p = this.f58342c.f60354f;
        }
        return c10006p;
    }

    /* JADX INFO: renamed from: h */
    public final int m24133h() {
        int i10;
        synchronized (this.f58340a) {
            C20856m.m27423d("Must be called from the main thread.");
            C10006p c10006pM24132g = m24132g();
            i10 = c10006pM24132g != null ? c10006pM24132g.f36628e : 1;
        }
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public final long m24134i() {
        long j10;
        synchronized (this.f58340a) {
            C20856m.m27423d("Must be called from the main thread.");
            C10006p c10006p = this.f58342c.f60354f;
            MediaInfo mediaInfo = c10006p == null ? null : c10006p.f36624a;
            j10 = mediaInfo != null ? mediaInfo.f54209e : 0L;
        }
        return j10;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m24135j() {
        C20856m.m27423d("Must be called from the main thread.");
        return m24136k() || m24150y() || m24140o() || m24139n() || m24138m();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m24136k() {
        C20856m.m27423d("Must be called from the main thread.");
        C10006p c10006pM24132g = m24132g();
        return c10006pM24132g != null && c10006pM24132g.f36628e == 4;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m24137l() {
        C20856m.m27423d("Must be called from the main thread.");
        MediaInfo mediaInfoM24130e = m24130e();
        return mediaInfoM24130e != null && mediaInfoM24130e.f54206b == 2;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m24138m() {
        C20856m.m27423d("Must be called from the main thread.");
        C10006p c10006pM24132g = m24132g();
        return (c10006pM24132g == null || c10006pM24132g.f36635x == 0) ? false : true;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m24139n() {
        int i10;
        C20856m.m27423d("Must be called from the main thread.");
        C10006p c10006pM24132g = m24132g();
        if (c10006pM24132g == null) {
            return false;
        }
        if (c10006pM24132g.f36628e == 3) {
            return true;
        }
        if (!m24137l()) {
            return false;
        }
        synchronized (this.f58340a) {
            C20856m.m27423d("Must be called from the main thread.");
            C10006p c10006pM24132g2 = m24132g();
            i10 = c10006pM24132g2 != null ? c10006pM24132g2.f36629f : 0;
        }
        return i10 == 2;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m24140o() {
        C20856m.m27423d("Must be called from the main thread.");
        C10006p c10006pM24132g = m24132g();
        return c10006pM24132g != null && c10006pM24132g.f36628e == 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0136  */
    @Override // be.C9986e.d
    public final void onMessageReceived(CastDevice castDevice, String str, String str2) {
        byte b10;
        int i10;
        int iM14252b0;
        boolean z10;
        C10006p c10006p;
        int[] iArrM24860h;
        byte b11;
        C18747q c18747q = this.f58342c;
        C18732b c18732b = c18747q.f60383a;
        c18732b.m24856a("message received: %s", str2);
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
            C18750t c18750t = c18747q.f60358j;
            List list = c18747q.f60386d;
            switch (b10) {
                case 0:
                    JSONArray jSONArray = jSONObject.getJSONArray(EmojiClass.COLUMN_EMOJI_STATUS);
                    if (jSONArray.length() > 0) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(0);
                        boolean zM24874c = c18750t.m24874c(jOptLong);
                        C18750t c18750t2 = c18747q.f60363o;
                        if (!c18750t2.m24873b() || c18750t2.m24874c(jOptLong)) {
                            C18750t c18750t3 = c18747q.f60364p;
                            i10 = (!c18750t3.m24873b() || c18750t3.m24874c(jOptLong)) ? 0 : 1;
                        }
                        if (zM24874c || (c10006p = c18747q.f60354f) == null) {
                            C10006p c10006p2 = new C10006p(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                            c10006p2.m14252b0(0, jSONObject2);
                            c18747q.f60354f = c10006p2;
                            c18747q.f60353e = SystemClock.elapsedRealtime();
                            iM14252b0 = 127;
                        } else {
                            iM14252b0 = c10006p.m14252b0(i10, jSONObject2);
                        }
                        if ((iM14252b0 & 1) != 0) {
                            c18747q.f60353e = SystemClock.elapsedRealtime();
                            c18747q.f60357i = -1;
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((iM14252b0 & 2) != 0) {
                            c18747q.f60353e = SystemClock.elapsedRealtime();
                            z10 = true;
                        }
                        if ((iM14252b0 & 128) != 0) {
                            c18747q.f60353e = SystemClock.elapsedRealtime();
                        }
                        if ((iM14252b0 & 4) != 0) {
                            c18747q.m24867j();
                        }
                        if ((iM14252b0 & 8) != 0) {
                            c18747q.m24868k();
                        }
                        if ((iM14252b0 & 16) != 0) {
                            c18747q.m24869l();
                        }
                        if ((iM14252b0 & 32) != 0) {
                            c18747q.f60353e = SystemClock.elapsedRealtime();
                            C18102F c18102f = c18747q.f60356h;
                            if (c18102f != null) {
                                C18127h c18127h = c18102f.f58257a;
                                Iterator it = c18127h.f58347h.iterator();
                                while (it.hasNext()) {
                                    ((b) it.next()).m24152a();
                                }
                                Iterator it2 = c18127h.f58348j.iterator();
                                while (it2.hasNext()) {
                                    ((a) it2.next()).onAdBreakStatusUpdated();
                                }
                            }
                        }
                        if ((iM14252b0 & 64) != 0) {
                            c18747q.f60353e = SystemClock.elapsedRealtime();
                        } else if (z10) {
                        }
                        c18747q.m24866i();
                    } else {
                        c18747q.f60354f = null;
                        c18747q.m24866i();
                        c18747q.m24867j();
                        c18747q.m24868k();
                        c18747q.m24869l();
                    }
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((C18750t) it3.next()).m24875d(jOptLong, 0, null);
                    }
                    break;
                case 1:
                    c18732b.m24858c("received unexpected error: Invalid Player State.", new Object[0]);
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        ((C18750t) it4.next()).m24875d(jOptLong, 2100, C18747q.m24861n(jSONObject));
                    }
                    break;
                case 2:
                    c18750t.m24875d(jOptLong, 2100, C18747q.m24861n(jSONObject));
                    break;
                case 3:
                    c18750t.m24875d(jOptLong, 2101, C18747q.m24861n(jSONObject));
                    break;
                case 4:
                    c18732b.m24858c("received unexpected error: Invalid Request.", new Object[0]);
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        ((C18750t) it5.next()).m24875d(jOptLong, 2001, C18747q.m24861n(jSONObject));
                    }
                    break;
                case 5:
                    Iterator it6 = list.iterator();
                    while (it6.hasNext()) {
                        ((C18750t) it6.next()).m24875d(jOptLong, 2100, C18747q.m24861n(jSONObject));
                    }
                    if (c18747q.f60356h != null) {
                        MediaError mediaErrorM20337a0 = MediaError.m20337a0(jSONObject);
                        Iterator it7 = c18747q.f60356h.f58257a.f58348j.iterator();
                        while (it7.hasNext()) {
                            ((a) it7.next()).onMediaError(mediaErrorM20337a0);
                        }
                    }
                    break;
                case 6:
                    c18747q.f60370v.m24875d(jOptLong, 0, null);
                    c18747q.m24865g(jSONObject, "QUEUE_ITEM_IDS");
                    if (c18747q.f60356h != null && (iArrM24860h = C18747q.m24860h(jSONObject.getJSONArray("itemIds"))) != null) {
                        Iterator it8 = c18747q.f60356h.f58257a.f58348j.iterator();
                        while (it8.hasNext()) {
                            ((a) it8.next()).zzb(iArrM24860h);
                        }
                        break;
                    }
                    break;
                case 7:
                    c18747q.f60372x.m24875d(jOptLong, 0, null);
                    c18747q.m24865g(jSONObject, "QUEUE_CHANGE");
                    if (c18747q.f60356h != null) {
                        String string2 = jSONObject.getString("changeType");
                        int[] iArrM24860h2 = C18747q.m24860h(jSONObject.getJSONArray("itemIds"));
                        int iOptInt = jSONObject.optInt("insertBefore", 0);
                        if (iArrM24860h2 != null) {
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
                                Iterator it9 = c18747q.f60356h.f58257a.f58348j.iterator();
                                while (it9.hasNext()) {
                                    ((a) it9.next()).zzc(iArrM24860h2, iOptInt);
                                }
                                break;
                            } else if (b11 == 1) {
                                Iterator it10 = c18747q.f60356h.f58257a.f58348j.iterator();
                                while (it10.hasNext()) {
                                    ((a) it10.next()).zzd(iArrM24860h2);
                                }
                                break;
                            } else if (b11 == 2) {
                                Iterator it11 = c18747q.f60356h.f58257a.f58348j.iterator();
                                while (it11.hasNext()) {
                                    ((a) it11.next()).zze(iArrM24860h2);
                                }
                                break;
                            } else if (b11 == 3) {
                                int[] iArrM24860h3 = C18747q.m24860h(jSONObject.getJSONArray("itemIds"));
                                C20856m.m27428i(iArrM24860h3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                if (jSONArrayOptJSONArray != null) {
                                    ArrayList arrayListM24855f = C18731a.m24855f(iArrM24860h3);
                                    int iOptInt2 = jSONObject.optInt("insertBefore", 0);
                                    int[] iArrM24860h4 = C18747q.m24860h(jSONArrayOptJSONArray);
                                    C20856m.m27427h(iArrM24860h4);
                                    ArrayList arrayListM24855f2 = C18731a.m24855f(iArrM24860h4);
                                    Iterator it12 = c18747q.f60356h.f58257a.f58348j.iterator();
                                    while (it12.hasNext()) {
                                        ((a) it12.next()).zzg(arrayListM24855f, arrayListM24855f2, iOptInt2);
                                    }
                                } else {
                                    Iterator it13 = c18747q.f60356h.f58257a.f58348j.iterator();
                                    while (it13.hasNext()) {
                                        ((a) it13.next()).zzb(iArrM24860h3);
                                    }
                                }
                                break;
                            }
                        }
                    }
                    break;
                case 8:
                    c18747q.f60371w.m24875d(jOptLong, 0, null);
                    c18747q.m24865g(jSONObject, "QUEUE_ITEMS");
                    if (c18747q.f60356h != null) {
                        JSONArray jSONArray2 = jSONObject.getJSONArray("items");
                        C10004n[] c10004nArr = new C10004n[jSONArray2.length()];
                        for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                            c10004nArr[i11] = new C10004n.a(jSONArray2.getJSONObject(i11)).m14250a();
                        }
                        Iterator it14 = c18747q.f60356h.f58257a.f58348j.iterator();
                        while (it14.hasNext()) {
                            ((a) it14.next()).zzf(c10004nArr);
                        }
                    }
                    break;
            }
        } catch (JSONException e10) {
            c18732b.m24858c("Message is malformed (%s); ignoring: %s", e10.getMessage(), str2);
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m24141p() {
        C20856m.m27423d("Must be called from the main thread.");
        C10006p c10006pM24132g = m24132g();
        return c10006pM24132g != null && c10006pM24132g.f36617T;
    }

    /* JADX INFO: renamed from: q */
    public final BasePendingResult m24142q(C9996j c9996j) {
        C20856m.m27423d("Must be called from the main thread.");
        if (!m24124B()) {
            return m24122A();
        }
        C18137r c18137r = new C18137r(this, c9996j);
        m24123D(c18137r);
        return c18137r;
    }

    /* JADX INFO: renamed from: r */
    public final void m24143r() {
        C20856m.m27423d("Must be called from the main thread.");
        if (m24124B()) {
            m24123D(new C18130k(this));
        } else {
            m24122A();
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m24144s() {
        C20856m.m27423d("Must be called from the main thread.");
        if (m24124B()) {
            m24123D(new C18129j(this));
        } else {
            m24122A();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m24145t(a aVar) {
        C20856m.m27423d("Must be called from the main thread.");
        if (aVar != null) {
            this.f58348j.add(aVar);
        }
    }

    /* JADX INFO: renamed from: u */
    public final BasePendingResult m24146u(C10005o c10005o) {
        C20856m.m27423d("Must be called from the main thread.");
        if (!m24124B()) {
            return m24122A();
        }
        C18141v c18141v = new C18141v(this, c10005o);
        m24123D(c18141v);
        return c18141v;
    }

    /* JADX INFO: renamed from: v */
    public final void m24147v() {
        C20856m.m27423d("Must be called from the main thread.");
        int iM24133h = m24133h();
        if (iM24133h == 4 || iM24133h == 2) {
            C20856m.m27423d("Must be called from the main thread.");
            if (m24124B()) {
                m24123D(new C18138s(this));
                return;
            } else {
                m24122A();
                return;
            }
        }
        C20856m.m27423d("Must be called from the main thread.");
        if (m24124B()) {
            m24123D(new C18140u(this));
        } else {
            m24122A();
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m24148w(C9969Q c9969q) {
        C9986e.d dVar;
        C9969Q c9969q2 = this.f58345f;
        if (c9969q2 == c9969q) {
            return;
        }
        if (c9969q2 != null) {
            C18747q c18747q = this.f58342c;
            List list = c18747q.f60386d;
            synchronized (list) {
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((C18750t) it.next()).m24876e(2002);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            c18747q.m24870m();
            this.f58344e.m24094e();
            C20856m.m27423d("Must be called from the main thread.");
            String str = this.f58342c.f60384b;
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Channel namespace cannot be null or empty");
            }
            HashMap map = c9969q2.f36490D;
            synchronized (map) {
                dVar = (C9986e.d) map.remove(str);
            }
            AbstractC20376p.a aVarM26842a = AbstractC20376p.m26842a();
            aVarM26842a.f66090a = new C1122S(c9969q2, dVar, str, 3);
            aVarM26842a.f66093d = 8414;
            c9969q2.m26404d(1, aVarM26842a.m26843a());
            this.f58343d.f58374a = null;
            this.f58341b.removeCallbacksAndMessages(null);
        }
        this.f58345f = c9969q;
        if (c9969q != null) {
            this.f58343d.f58374a = c9969q;
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m24149x() {
        C9969Q c9969q = this.f58345f;
        if (c9969q == null) {
            return;
        }
        C20856m.m27423d("Must be called from the main thread.");
        c9969q.m14226m(this.f58342c.f60384b, this);
        C20856m.m27423d("Must be called from the main thread.");
        if (m24124B()) {
            m24123D(new C18118W(this));
        } else {
            m24122A();
        }
    }

    /* JADX INFO: renamed from: y */
    public final boolean m24150y() {
        C20856m.m27423d("Must be called from the main thread.");
        C10006p c10006pM24132g = m24132g();
        return c10006pM24132g != null && c10006pM24132g.f36628e == 5;
    }

    /* JADX INFO: renamed from: z */
    public final int m24151z() {
        C10004n c10004nM24129d;
        if (m24130e() != null && m24135j()) {
            if (m24136k()) {
                return 6;
            }
            if (m24140o()) {
                return 3;
            }
            if (m24139n()) {
                return 2;
            }
            if (m24138m() && (c10004nM24129d = m24129d()) != null && c10004nM24129d.f36600a != null) {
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

        public void zzf(C10004n[] c10004nArr) {
        }

        public void zzc(int[] iArr, int i10) {
        }

        public void zzg(List list, List list2, int i10) {
        }

        public void zza(String str, long j10, int i10, long j11, long j12) {
        }
    }
}

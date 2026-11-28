package ge;

import android.os.SystemClock;
import be.C10006p;
import be.C9994i;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.playback.queue.LookupType;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.internal.cast.HandlerC16861s0;
import de.C18102F;
import de.C18103G;
import de.C18104H;
import de.C18127h;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p088E0.C0938x;
import p129G.C1477b;

/* JADX INFO: renamed from: ge.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18747q extends C18752v {

    /* JADX INFO: renamed from: y */
    public static final String f60352y;

    /* JADX INFO: renamed from: e */
    public long f60353e;

    /* JADX INFO: renamed from: f */
    public C10006p f60354f;

    /* JADX INFO: renamed from: g */
    public Long f60355g;

    /* JADX INFO: renamed from: h */
    public C18102F f60356h;

    /* JADX INFO: renamed from: i */
    public int f60357i;

    /* JADX INFO: renamed from: j */
    public final C18750t f60358j;

    /* JADX INFO: renamed from: k */
    public final C18750t f60359k;

    /* JADX INFO: renamed from: l */
    public final C18750t f60360l;

    /* JADX INFO: renamed from: m */
    public final C18750t f60361m;

    /* JADX INFO: renamed from: n */
    public final C18750t f60362n;

    /* JADX INFO: renamed from: o */
    public final C18750t f60363o;

    /* JADX INFO: renamed from: p */
    public final C18750t f60364p;

    /* JADX INFO: renamed from: q */
    public final C18750t f60365q;

    /* JADX INFO: renamed from: r */
    public final C18750t f60366r;

    /* JADX INFO: renamed from: s */
    public final C18750t f60367s;

    /* JADX INFO: renamed from: t */
    public final C18750t f60368t;

    /* JADX INFO: renamed from: u */
    public final C18750t f60369u;

    /* JADX INFO: renamed from: v */
    public final C18750t f60370v;

    /* JADX INFO: renamed from: w */
    public final C18750t f60371w;

    /* JADX INFO: renamed from: x */
    public final C18750t f60372x;

    static {
        Pattern pattern = C18731a.f60326a;
        f60352y = "urn:x-cast:com.google.cast.media";
    }

    public C18747q() {
        super(f60352y);
        this.f60357i = -1;
        C18750t c18750t = new C18750t(86400000L, "load");
        this.f60358j = c18750t;
        C18750t c18750t2 = new C18750t(86400000L, "pause");
        this.f60359k = c18750t2;
        C18750t c18750t3 = new C18750t(86400000L, LookupType.PLAYBACK);
        this.f60360l = c18750t3;
        C18750t c18750t4 = new C18750t(86400000L, "stop");
        this.f60361m = c18750t4;
        C18750t c18750t5 = new C18750t(10000L, "seek");
        this.f60362n = c18750t5;
        C18750t c18750t6 = new C18750t(86400000L, "volume");
        this.f60363o = c18750t6;
        C18750t c18750t7 = new C18750t(86400000L, "mute");
        this.f60364p = c18750t7;
        C18750t c18750t8 = new C18750t(86400000L, EmojiClass.COLUMN_EMOJI_STATUS);
        this.f60365q = c18750t8;
        C18750t c18750t9 = new C18750t(86400000L, "activeTracks");
        C18750t c18750t10 = new C18750t(86400000L, "trackStyle");
        C18750t c18750t11 = new C18750t(86400000L, "queueInsert");
        this.f60366r = c18750t11;
        C18750t c18750t12 = new C18750t(86400000L, "queueUpdate");
        this.f60367s = c18750t12;
        C18750t c18750t13 = new C18750t(86400000L, "queueRemove");
        this.f60368t = c18750t13;
        C18750t c18750t14 = new C18750t(86400000L, "queueReorder");
        this.f60369u = c18750t14;
        C18750t c18750t15 = new C18750t(86400000L, "queueFetchItemIds");
        this.f60370v = c18750t15;
        C18750t c18750t16 = new C18750t(86400000L, "queueFetchItemRange");
        this.f60372x = c18750t16;
        this.f60371w = new C18750t(86400000L, "queueFetchItems");
        C18750t c18750t17 = new C18750t(86400000L, "setPlaybackRate");
        C18750t c18750t18 = new C18750t(86400000L, "skipAd");
        m24878a(c18750t);
        m24878a(c18750t2);
        m24878a(c18750t3);
        m24878a(c18750t4);
        m24878a(c18750t5);
        m24878a(c18750t6);
        m24878a(c18750t7);
        m24878a(c18750t8);
        m24878a(c18750t9);
        m24878a(c18750t10);
        m24878a(c18750t11);
        m24878a(c18750t12);
        m24878a(c18750t13);
        m24878a(c18750t14);
        m24878a(c18750t15);
        m24878a(c18750t16);
        m24878a(c18750t16);
        m24878a(c18750t17);
        m24878a(c18750t18);
        m24870m();
    }

    /* JADX INFO: renamed from: h */
    public static int[] m24860h(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        int[] iArr = new int[jSONArray.length()];
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            iArr[i10] = jSONArray.getInt(i10);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: n */
    public static C1477b m24861n(JSONObject jSONObject) {
        MediaError.m20337a0(jSONObject);
        C1477b c1477b = new C1477b();
        Pattern pattern = C18731a.f60326a;
        if (jSONObject.has("customData")) {
            jSONObject.optJSONObject("customData");
        }
        return c1477b;
    }

    /* JADX INFO: renamed from: d */
    public final void m24862d(InterfaceC18748r interfaceC18748r, int i10, int i11, Integer num) throws C18746p, IllegalStateException, IllegalArgumentException {
        JSONObject jSONObject = new JSONObject();
        long jM24880c = m24880c();
        try {
            jSONObject.put("requestId", jM24880c);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", m24863e());
            if (i10 != 0) {
                jSONObject.put("currentItemId", i10);
            }
            if (i11 != 0) {
                jSONObject.put("jump", i11);
            }
            String strM1643q = C0938x.m1643q(num);
            if (strM1643q != null) {
                jSONObject.put("repeatMode", strM1643q);
            }
            int i12 = this.f60357i;
            if (i12 != -1) {
                jSONObject.put("sequenceNumber", i12);
            }
        } catch (JSONException unused) {
        }
        m24879b(jM24880c, jSONObject.toString());
        this.f60367s.m24872a(jM24880c, new C18745o(this, interfaceC18748r));
    }

    /* JADX INFO: renamed from: e */
    public final long m24863e() throws C18746p {
        C10006p c10006p = this.f60354f;
        if (c10006p != null) {
            return c10006p.f36625b;
        }
        throw new C18746p();
    }

    /* JADX INFO: renamed from: f */
    public final long m24864f(long j10, long j11, double d10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f60353e;
        if (jElapsedRealtime < 0) {
            jElapsedRealtime = 0;
        }
        if (jElapsedRealtime == 0) {
            return j10;
        }
        long j12 = j10 + ((long) (jElapsedRealtime * d10));
        if (j11 > 0 && j12 > j11) {
            return j11;
        }
        if (j12 >= 0) {
            return j12;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: g */
    public final void m24865g(JSONObject jSONObject, String str) {
        if (jSONObject.has("sequenceNumber")) {
            this.f60357i = jSONObject.optInt("sequenceNumber", -1);
        } else {
            this.f60383a.m24858c(str.concat(" message is missing a sequence number."), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m24866i() {
        C18102F c18102f = this.f60356h;
        if (c18102f != null) {
            C18127h c18127h = c18102f.f58257a;
            c18127h.getClass();
            for (C18104H c18104h : c18127h.f58350l.values()) {
                if (c18127h.m24135j() && !c18104h.f58262d) {
                    C18127h c18127h2 = c18104h.f58263e;
                    HandlerC16861s0 handlerC16861s0 = c18127h2.f58341b;
                    C18103G c18103g = c18104h.f58261c;
                    handlerC16861s0.removeCallbacks(c18103g);
                    c18104h.f58262d = true;
                    c18127h2.f58341b.postDelayed(c18103g, c18104h.f58260b);
                } else if (!c18127h.m24135j() && c18104h.f58262d) {
                    c18104h.f58263e.f58341b.removeCallbacks(c18104h.f58261c);
                    c18104h.f58262d = false;
                }
                if (c18104h.f58262d && (c18127h.m24136k() || c18127h.m24150y() || c18127h.m24139n() || c18127h.m24138m())) {
                    c18127h.m24125C(c18104h.f58259a);
                }
            }
            Iterator it = c18127h.f58347h.iterator();
            while (it.hasNext()) {
                ((C18127h.b) it.next()).m24157f();
            }
            Iterator it2 = c18127h.f58348j.iterator();
            while (it2.hasNext()) {
                ((C18127h.a) it2.next()).onStatusUpdated();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m24867j() {
        C18102F c18102f = this.f60356h;
        if (c18102f != null) {
            C18127h c18127h = c18102f.f58257a;
            c18127h.getClass();
            Iterator it = c18127h.f58347h.iterator();
            while (it.hasNext()) {
                ((C18127h.b) it.next()).m24153b();
            }
            Iterator it2 = c18127h.f58348j.iterator();
            while (it2.hasNext()) {
                ((C18127h.a) it2.next()).onMetadataUpdated();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m24868k() {
        C18102F c18102f = this.f60356h;
        if (c18102f != null) {
            C18127h c18127h = c18102f.f58257a;
            Iterator it = c18127h.f58347h.iterator();
            while (it.hasNext()) {
                ((C18127h.b) it.next()).m24154c();
            }
            Iterator it2 = c18127h.f58348j.iterator();
            while (it2.hasNext()) {
                ((C18127h.a) it2.next()).onQueueStatusUpdated();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m24869l() {
        C18102F c18102f = this.f60356h;
        if (c18102f != null) {
            C18127h c18127h = c18102f.f58257a;
            Iterator it = c18127h.f58347h.iterator();
            while (it.hasNext()) {
                ((C18127h.b) it.next()).m24156e();
            }
            Iterator it2 = c18127h.f58348j.iterator();
            while (it2.hasNext()) {
                ((C18127h.a) it2.next()).onPreloadStatusUpdated();
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m24870m() {
        this.f60353e = 0L;
        this.f60354f = null;
        Iterator it = this.f60386d.iterator();
        while (it.hasNext()) {
            ((C18750t) it.next()).m24876e(2002);
        }
    }

    /* JADX INFO: renamed from: o */
    public final long m24871o() {
        C9994i c9994i;
        C10006p c10006p = this.f60354f;
        MediaInfo mediaInfo = c10006p == null ? null : c10006p.f36624a;
        long jM24864f = 0;
        if (mediaInfo != null && c10006p != null) {
            Long l = this.f60355g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    C10006p c10006p2 = this.f60354f;
                    if (c10006p2.f36620W != null) {
                        long jLongValue = l.longValue();
                        C10006p c10006p3 = this.f60354f;
                        if (c10006p3 != null && (c9994i = c10006p3.f36620W) != null) {
                            boolean z10 = c9994i.f36563d;
                            long j10 = c9994i.f36561b;
                            jM24864f = !z10 ? m24864f(j10, -1L, 1.0d) : j10;
                        }
                        return Math.min(jLongValue, jM24864f);
                    }
                    MediaInfo mediaInfo2 = c10006p2 == null ? null : c10006p2.f36624a;
                    if ((mediaInfo2 != null ? mediaInfo2.f54209e : 0L) >= 0) {
                        long jLongValue2 = l.longValue();
                        C10006p c10006p4 = this.f60354f;
                        MediaInfo mediaInfo3 = c10006p4 != null ? c10006p4.f36624a : null;
                        return Math.min(jLongValue2, mediaInfo3 != null ? mediaInfo3.f54209e : 0L);
                    }
                }
                return l.longValue();
            }
            if (this.f60353e != 0) {
                double d10 = c10006p.f36627d;
                jM24864f = c10006p.f36630g;
                int i10 = c10006p.f36628e;
                if (d10 != 0.0d && i10 == 2) {
                    return m24864f(jM24864f, mediaInfo.f54209e, d10);
                }
            }
        }
        return jM24864f;
    }
}

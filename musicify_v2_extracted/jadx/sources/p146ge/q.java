package p146ge;

import E0.x;
import G.b;
import android.os.SystemClock;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.playback.queue.LookupType;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.internal.cast.HandlerC4496s0;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p038be.C3120i;
import p038be.C3127p;
import p082de.C4929h;
import p082de.F;
import p082de.G;
import p082de.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends v {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f58794y;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f58795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3127p f58796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Long f58797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public F f58798h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f58799i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f58800j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final t f58801k;
    public final t l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final t f58802m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final t f58803n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final t f58804o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final t f58805p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final t f58806q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final t f58807r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final t f58808s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final t f58809t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final t f58810u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final t f58811v;
    public final t w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final t f58812x;

    static {
        Pattern pattern = C4992a.f58768a;
        f58794y = "urn:x-cast:com.google.cast.media";
    }

    public q() {
        super(f58794y);
        this.f58799i = -1;
        t tVar = new t(86400000L, "load");
        this.f58800j = tVar;
        t tVar2 = new t(86400000L, "pause");
        this.f58801k = tVar2;
        t tVar3 = new t(86400000L, LookupType.PLAYBACK);
        this.l = tVar3;
        t tVar4 = new t(86400000L, "stop");
        this.f58802m = tVar4;
        t tVar5 = new t(10000L, "seek");
        this.f58803n = tVar5;
        t tVar6 = new t(86400000L, "volume");
        this.f58804o = tVar6;
        t tVar7 = new t(86400000L, "mute");
        this.f58805p = tVar7;
        t tVar8 = new t(86400000L, EmojiClass.COLUMN_EMOJI_STATUS);
        this.f58806q = tVar8;
        t tVar9 = new t(86400000L, "activeTracks");
        t tVar10 = new t(86400000L, "trackStyle");
        t tVar11 = new t(86400000L, "queueInsert");
        this.f58807r = tVar11;
        t tVar12 = new t(86400000L, "queueUpdate");
        this.f58808s = tVar12;
        t tVar13 = new t(86400000L, "queueRemove");
        this.f58809t = tVar13;
        t tVar14 = new t(86400000L, "queueReorder");
        this.f58810u = tVar14;
        t tVar15 = new t(86400000L, "queueFetchItemIds");
        this.f58811v = tVar15;
        t tVar16 = new t(86400000L, "queueFetchItemRange");
        this.f58812x = tVar16;
        this.w = new t(86400000L, "queueFetchItems");
        t tVar17 = new t(86400000L, "setPlaybackRate");
        t tVar18 = new t(86400000L, "skipAd");
        a(tVar);
        a(tVar2);
        a(tVar3);
        a(tVar4);
        a(tVar5);
        a(tVar6);
        a(tVar7);
        a(tVar8);
        a(tVar9);
        a(tVar10);
        a(tVar11);
        a(tVar12);
        a(tVar13);
        a(tVar14);
        a(tVar15);
        a(tVar16);
        a(tVar16);
        a(tVar17);
        a(tVar18);
        m();
    }

    public static int[] h(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        int[] iArr = new int[jSONArray.length()];
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            iArr[i10] = jSONArray.getInt(i10);
        }
        return iArr;
    }

    public static b n(JSONObject jSONObject) {
        MediaError.a0(jSONObject);
        b bVar = new b();
        Pattern pattern = C4992a.f58768a;
        if (jSONObject.has("customData")) {
            jSONObject.optJSONObject("customData");
        }
        return bVar;
    }

    public final void d(r rVar, int i10, int i11, Integer num) throws p, IllegalStateException, IllegalArgumentException {
        JSONObject jSONObject = new JSONObject();
        long jC = c();
        try {
            jSONObject.put("requestId", jC);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", e());
            if (i10 != 0) {
                jSONObject.put("currentItemId", i10);
            }
            if (i11 != 0) {
                jSONObject.put("jump", i11);
            }
            String strQ = x.q(num);
            if (strQ != null) {
                jSONObject.put("repeatMode", strQ);
            }
            int i12 = this.f58799i;
            if (i12 != -1) {
                jSONObject.put("sequenceNumber", i12);
            }
        } catch (JSONException unused) {
        }
        b(jC, jSONObject.toString());
        this.f58808s.a(jC, new o(this, rVar));
    }

    public final long e() throws p {
        C3127p c3127p = this.f58796f;
        if (c3127p != null) {
            return c3127p.f36066b;
        }
        throw new p();
    }

    public final long f(long j10, long j11, double d10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f58795e;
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

    public final void g(JSONObject jSONObject, String str) {
        if (jSONObject.has("sequenceNumber")) {
            this.f58799i = jSONObject.optInt("sequenceNumber", -1);
        } else {
            this.f58823a.c(str.concat(" message is missing a sequence number."), new Object[0]);
        }
    }

    public final void i() {
        F f10 = this.f58798h;
        if (f10 != null) {
            C4929h c4929h = f10.f56751a;
            c4929h.getClass();
            for (H h3 : c4929h.l.values()) {
                if (c4929h.j() && !h3.f56756d) {
                    C4929h c4929h2 = h3.f56757e;
                    HandlerC4496s0 handlerC4496s0 = c4929h2.f56833b;
                    G g10 = h3.f56755c;
                    handlerC4496s0.removeCallbacks(g10);
                    h3.f56756d = true;
                    c4929h2.f56833b.postDelayed(g10, h3.f56754b);
                } else if (!c4929h.j() && h3.f56756d) {
                    h3.f56757e.f56833b.removeCallbacks(h3.f56755c);
                    h3.f56756d = false;
                }
                if (h3.f56756d && (c4929h.k() || c4929h.y() || c4929h.n() || c4929h.m())) {
                    c4929h.C(h3.f56753a);
                }
            }
            Iterator it = c4929h.f56839h.iterator();
            while (it.hasNext()) {
                ((C4929h.b) it.next()).f();
            }
            Iterator it2 = c4929h.f56840j.iterator();
            while (it2.hasNext()) {
                ((C4929h.a) it2.next()).onStatusUpdated();
            }
        }
    }

    public final void j() {
        F f10 = this.f58798h;
        if (f10 != null) {
            C4929h c4929h = f10.f56751a;
            c4929h.getClass();
            Iterator it = c4929h.f56839h.iterator();
            while (it.hasNext()) {
                ((C4929h.b) it.next()).b();
            }
            Iterator it2 = c4929h.f56840j.iterator();
            while (it2.hasNext()) {
                ((C4929h.a) it2.next()).onMetadataUpdated();
            }
        }
    }

    public final void k() {
        F f10 = this.f58798h;
        if (f10 != null) {
            C4929h c4929h = f10.f56751a;
            Iterator it = c4929h.f56839h.iterator();
            while (it.hasNext()) {
                ((C4929h.b) it.next()).c();
            }
            Iterator it2 = c4929h.f56840j.iterator();
            while (it2.hasNext()) {
                ((C4929h.a) it2.next()).onQueueStatusUpdated();
            }
        }
    }

    public final void l() {
        F f10 = this.f58798h;
        if (f10 != null) {
            C4929h c4929h = f10.f56751a;
            Iterator it = c4929h.f56839h.iterator();
            while (it.hasNext()) {
                ((C4929h.b) it.next()).e();
            }
            Iterator it2 = c4929h.f56840j.iterator();
            while (it2.hasNext()) {
                ((C4929h.a) it2.next()).onPreloadStatusUpdated();
            }
        }
    }

    public final void m() {
        this.f58795e = 0L;
        this.f58796f = null;
        Iterator it = this.f58826d.iterator();
        while (it.hasNext()) {
            ((t) it.next()).e(2002);
        }
    }

    public final long o() {
        C3120i c3120i;
        C3127p c3127p = this.f58796f;
        MediaInfo mediaInfo = c3127p == null ? null : c3127p.f36065a;
        long jF = 0;
        if (mediaInfo != null && c3127p != null) {
            Long l = this.f58797g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    C3127p c3127p2 = this.f58796f;
                    if (c3127p2.f36061W != null) {
                        long jLongValue = l.longValue();
                        C3127p c3127p3 = this.f58796f;
                        if (c3127p3 != null && (c3120i = c3127p3.f36061W) != null) {
                            boolean z10 = c3120i.f36005d;
                            long j10 = c3120i.f36003b;
                            jF = !z10 ? f(j10, -1L, 1.0d) : j10;
                        }
                        return Math.min(jLongValue, jF);
                    }
                    MediaInfo mediaInfo2 = c3127p2 == null ? null : c3127p2.f36065a;
                    if ((mediaInfo2 != null ? mediaInfo2.f52776e : 0L) >= 0) {
                        long jLongValue2 = l.longValue();
                        C3127p c3127p4 = this.f58796f;
                        MediaInfo mediaInfo3 = c3127p4 != null ? c3127p4.f36065a : null;
                        return Math.min(jLongValue2, mediaInfo3 != null ? mediaInfo3.f52776e : 0L);
                    }
                }
                return l.longValue();
            }
            if (this.f58795e != 0) {
                double d10 = c3127p.f36068d;
                jF = c3127p.f36071g;
                int i10 = c3127p.f36069e;
                if (d10 != 0.0d && i10 == 2) {
                    return f(jF, mediaInfo.f52776e, d10);
                }
            }
        }
        return jF;
    }
}

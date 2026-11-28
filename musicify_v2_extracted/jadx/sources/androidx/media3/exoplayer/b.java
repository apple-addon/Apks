package androidx.media3.exoplayer;

import C3.C1005x;
import C3.d0;
import F3.m;
import J3.R0;
import R3.H;
import Uf.E;
import Uf.G;
import Uf.l0;
import Uf.m0;
import android.text.TextUtils;
import com.apple.android.music.library3.librarypin.q;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import p509z3.C7059w;
import p509z3.M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements e {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final l0 f31660r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M.d f31661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M.b f31662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V3.e f31663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f31664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f31665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f31666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f31667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f31668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f31669i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f31670j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f31671k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f31672m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f31673n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final G<String, Integer> f31674o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ConcurrentHashMap<R0, C0371b> f31675p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f31676q;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements V3.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap<V3.a, R0> f31677a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final R0 f31678b;

        public a(R0 r10) {
            this.f31678b = r10;
        }

        @Override // V3.b
        public final synchronized void a(V3.a aVar) {
            b.this.f31663c.a(aVar);
            c(aVar);
        }

        @Override // V3.b
        public final synchronized V3.a allocate() {
            V3.a aVarAllocate;
            aVarAllocate = b.this.f31663c.allocate();
            this.f31677a.put(aVarAllocate, this.f31678b);
            C0371b c0371b = b.this.f31675p.get(this.f31678b);
            if (c0371b != null) {
                synchronized (c0371b) {
                    c0371b.f31683d++;
                }
            }
            return aVarAllocate;
        }

        @Override // V3.b
        public final synchronized void b(H.a aVar) {
            b.this.f31663c.b(aVar);
            while (aVar != null) {
                V3.a aVar2 = aVar.f16600c;
                aVar2.getClass();
                c(aVar2);
                aVar = aVar.f16601d;
                if (aVar == null || aVar.f16600c == null) {
                    aVar = null;
                }
            }
        }

        public final void c(V3.a aVar) {
            R0 r0Remove = this.f31677a.remove(aVar);
            r0Remove.getClass();
            C0371b c0371b = b.this.f31675p.get(r0Remove);
            if (c0371b != null) {
                synchronized (c0371b) {
                    c0371b.f31683d--;
                }
            }
        }

        @Override // V3.b
        public final synchronized int getIndividualAllocationLength() {
            return b.this.f31663c.f23381b;
        }

        @Override // V3.b
        public final synchronized void trim() {
            b.this.f31663c.trim();
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0371b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31680a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f31681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f31682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f31683d;
    }

    static {
        E.b bVar = E.f22670b;
        Object[] objArr = {"file", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "data", "android.resource", RawResourceDataSource.RAW_RESOURCE_SCHEME, "asset"};
        q.g(6, objArr);
        f31660r = E.s(6, objArr);
    }

    public b() {
        V3.e eVar = new V3.e();
        m0 m0Var = m0.f22823g;
        i(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 0, "bufferForPlaybackMs", "0");
        i(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 0, "bufferForPlaybackForLocalPlaybackMs", "0");
        i(2000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        i(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 0, "bufferForPlaybackAfterRebufferForLocalPlaybackMs", "0");
        i(50000, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, "minBufferMs", "bufferForPlaybackMs");
        i(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, "minBufferForLocalPlaybackMs", "bufferForPlaybackForLocalPlaybackMs");
        i(50000, 2000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        i(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, "minBufferForLocalPlaybackMs", "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        i(50000, 50000, "maxBufferMs", "minBufferMs");
        i(50000, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, "maxBufferForLocalPlaybackMs", "minBufferForLocalPlaybackMs");
        i(0, 0, "backBufferDurationMs", "0");
        this.f31661a = new M.d();
        this.f31662b = new M.b();
        this.f31663c = eVar;
        long j10 = 50000;
        this.f31664d = d0.N(j10);
        long j11 = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        this.f31665e = d0.N(j11);
        this.f31666f = d0.N(j10);
        this.f31667g = d0.N(j10);
        this.f31668h = d0.N(j11);
        this.f31669i = d0.N(j11);
        this.f31670j = d0.N(2000);
        this.f31671k = d0.N(j11);
        this.l = -1;
        this.f31672m = true;
        this.f31673n = d0.N(0);
        this.f31675p = new ConcurrentHashMap<>();
        this.f31674o = G.b(m0Var);
        this.f31676q = -1L;
    }

    public static void i(int i10, int i11, String str, String str2) {
        m.r(i10 >= i11, "%s cannot be less than %s", str, str2);
    }

    @Override // androidx.media3.exoplayer.e
    public final boolean a(e.a aVar) {
        long jMin;
        int i10;
        boolean zJ = j(aVar);
        long jB = d0.B(aVar.f31981d, aVar.f31982e);
        if (aVar.f31983f) {
            jMin = zJ ? this.f31671k : this.f31670j;
        } else {
            jMin = zJ ? this.f31669i : this.f31668h;
        }
        long j10 = aVar.f31984g;
        if (j10 != C.TIME_UNSET) {
            jMin = Math.min(j10 / 2, jMin);
        }
        if (jMin <= 0 || jB >= jMin) {
            return true;
        }
        if (!(zJ ? this.f31672m : false)) {
            R0 r10 = aVar.f31978a;
            C0371b c0371b = this.f31675p.get(r10);
            c0371b.getClass();
            synchronized (c0371b) {
                i10 = c0371b.f31683d;
            }
            int i11 = i10 * this.f31663c.f23381b;
            C0371b c0371b2 = this.f31675p.get(r10);
            c0371b2.getClass();
            if (i11 >= c0371b2.f31682c) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.e
    public final void b(R0 r10) {
        long id2 = Thread.currentThread().getId();
        long j10 = this.f31676q;
        m.x("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j10 == -1 || j10 == id2);
        this.f31676q = id2;
        ConcurrentHashMap<R0, C0371b> concurrentHashMap = this.f31675p;
        C0371b c0371b = concurrentHashMap.get(r10);
        if (c0371b == null) {
            concurrentHashMap.put(r10, new C0371b());
        } else {
            c0371b.f31680a++;
        }
        C0371b c0371b2 = concurrentHashMap.get(r10);
        c0371b2.getClass();
        Integer num = this.f31674o.get(r10.f7946a);
        int iIntValue = (num == null || num.intValue() == -1) ? this.l : num.intValue();
        if (iIntValue == -1) {
            iIntValue = 13107200;
        }
        c0371b2.f31682c = iIntValue;
        c0371b2.f31681b = false;
    }

    @Override // androidx.media3.exoplayer.e
    public final void c(R0 r10) {
        ConcurrentHashMap<R0, C0371b> concurrentHashMap = this.f31675p;
        C0371b c0371b = concurrentHashMap.get(r10);
        if (c0371b != null) {
            int i10 = c0371b.f31680a - 1;
            c0371b.f31680a = i10;
            if (i10 == 0) {
                concurrentHashMap.remove(r10);
                k();
            }
        }
    }

    @Override // androidx.media3.exoplayer.e
    public final void d(R0 r10) {
        ConcurrentHashMap<R0, C0371b> concurrentHashMap = this.f31675p;
        C0371b c0371b = concurrentHashMap.get(r10);
        if (c0371b != null) {
            int i10 = c0371b.f31680a - 1;
            c0371b.f31680a = i10;
            if (i10 == 0) {
                concurrentHashMap.remove(r10);
                k();
            }
        }
        if (concurrentHashMap.isEmpty()) {
            this.f31676q = -1L;
        }
    }

    @Override // androidx.media3.exoplayer.e
    public final boolean e(e.a aVar) {
        int i10;
        R0 r10 = aVar.f31978a;
        C0371b c0371b = this.f31675p.get(r10);
        c0371b.getClass();
        C0371b c0371b2 = this.f31675p.get(r10);
        c0371b2.getClass();
        synchronized (c0371b2) {
            i10 = c0371b2.f31683d;
        }
        int i11 = i10 * this.f31663c.f23381b;
        C0371b c0371b3 = this.f31675p.get(r10);
        c0371b3.getClass();
        boolean z10 = i11 >= c0371b3.f31682c;
        if (r10.equals(R0.f7945d)) {
            return !z10;
        }
        boolean zJ = j(aVar);
        long jMin = zJ ? this.f31665e : this.f31664d;
        long j10 = zJ ? this.f31667g : this.f31666f;
        float f10 = aVar.f31982e;
        if (f10 > 1.0f) {
            jMin = Math.min(d0.y(jMin, f10), j10);
        }
        long jMax = Math.max(jMin, 500000L);
        long j11 = aVar.f31981d;
        if (j11 < jMax) {
            boolean z11 = (zJ ? this.f31672m : false) || !z10;
            c0371b.f31681b = z11;
            if (!z11 && j11 < 500000) {
                C1005x.g("Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j11 >= j10 || z10) {
            c0371b.f31681b = false;
        }
        return c0371b.f31681b;
    }

    @Override // androidx.media3.exoplayer.e
    public final a f(R0 r10) {
        return new a(r10);
    }

    @Override // androidx.media3.exoplayer.e
    public final boolean g() {
        Iterator<C0371b> it = this.f31675p.values().iterator();
        while (it.hasNext()) {
            if (it.next().f31681b) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.e
    public final long getBackBufferDurationUs() {
        return this.f31673n;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.media3.exoplayer.e
    public final void h(e.a aVar, U3.q[] qVarArr) {
        R0 r10 = aVar.f31978a;
        Integer num = this.f31674o.get(r10.f7946a);
        int iIntValue = (num == null || num.intValue() == -1) ? this.l : num.intValue();
        C0371b c0371b = this.f31675p.get(r10);
        c0371b.getClass();
        if (iIntValue == -1) {
            boolean zJ = j(aVar);
            int length = qVarArr.length;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int i12 = 13107200;
                if (i10 < length) {
                    U3.q qVar = qVarArr[i10];
                    if (qVar != null) {
                        switch (qVar.getTrackGroup().f86552c) {
                            case -2:
                                i12 = 0;
                                i11 += i12;
                                break;
                            case -1:
                            case 1:
                                i11 += i12;
                                break;
                            case 0:
                                i12 = 144310272;
                                i11 += i12;
                                break;
                            case 2:
                                i12 = zJ ? 19660800 : 131072000;
                                i11 += i12;
                                break;
                            case 3:
                            case 5:
                            case 6:
                                i12 = 131072;
                                i11 += i12;
                                break;
                            case 4:
                                i12 = 26214400;
                                i11 += i12;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                    }
                    i10++;
                } else {
                    iIntValue = d0.j(i11, 13107200, 210239488);
                }
            }
        }
        c0371b.f31682c = iIntValue;
        k();
    }

    public final boolean j(e.a aVar) {
        Object obj = aVar.f31980c.f16825a;
        M.b bVar = this.f31662b;
        M m10 = aVar.f31979b;
        C7059w.g gVar = m10.m(m10.g(obj, bVar).f86506c, this.f31661a, 0L).f86534c.f86990b;
        if (gVar == null) {
            return false;
        }
        String scheme = gVar.f87082a.getScheme();
        return TextUtils.isEmpty(scheme) || f31660r.contains(scheme);
    }

    public final void k() {
        int i10 = 0;
        if (this.f31675p.isEmpty()) {
            V3.e eVar = this.f31663c;
            synchronized (eVar) {
                if (eVar.f23380a) {
                    eVar.c(0);
                }
            }
            return;
        }
        V3.e eVar2 = this.f31663c;
        Iterator<C0371b> it = this.f31675p.values().iterator();
        while (it.hasNext()) {
            i10 += it.next().f31682c;
        }
        eVar2.c(i10);
    }

    @Override // androidx.media3.exoplayer.e
    public final boolean retainBackBufferFromKeyframe() {
        return false;
    }
}

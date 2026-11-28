package androidx.media3.exoplayer;

import android.text.TextUtils;
import com.apple.android.music.library3.librarypin.C13019q;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1255m;
import p195J3.C2478R0;
import p360R3.C4964H;
import p422U3.InterfaceC6600q;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6767G;
import p434Uf.C6809l0;
import p434Uf.C6811m0;
import p441V3.C7027a;
import p441V3.C7031e;
import p441V3.InterfaceC7028b;
import p987z3.AbstractC25712M;
import p987z3.C25744w;

/* JADX INFO: renamed from: androidx.media3.exoplayer.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9199b implements InterfaceC9228e {

    /* JADX INFO: renamed from: r */
    public static final C6809l0 f32128r;

    /* JADX INFO: renamed from: a */
    public final AbstractC25712M.d f32129a;

    /* JADX INFO: renamed from: b */
    public final AbstractC25712M.b f32130b;

    /* JADX INFO: renamed from: c */
    public final C7031e f32131c;

    /* JADX INFO: renamed from: d */
    public final long f32132d;

    /* JADX INFO: renamed from: e */
    public final long f32133e;

    /* JADX INFO: renamed from: f */
    public final long f32134f;

    /* JADX INFO: renamed from: g */
    public final long f32135g;

    /* JADX INFO: renamed from: h */
    public final long f32136h;

    /* JADX INFO: renamed from: i */
    public final long f32137i;

    /* JADX INFO: renamed from: j */
    public final long f32138j;

    /* JADX INFO: renamed from: k */
    public final long f32139k;

    /* JADX INFO: renamed from: l */
    public final int f32140l;

    /* JADX INFO: renamed from: m */
    public final boolean f32141m;

    /* JADX INFO: renamed from: n */
    public final long f32142n;

    /* JADX INFO: renamed from: o */
    public final AbstractC6767G<String, Integer> f32143o;

    /* JADX INFO: renamed from: p */
    public final ConcurrentHashMap<C2478R0, b> f32144p;

    /* JADX INFO: renamed from: q */
    public long f32145q;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC7028b {

        /* JADX INFO: renamed from: a */
        public final HashMap<C7027a, C2478R0> f32146a = new HashMap<>();

        /* JADX INFO: renamed from: b */
        public final C2478R0 f32147b;

        public a(C2478R0 c2478r0) {
            this.f32147b = c2478r0;
        }

        @Override // p441V3.InterfaceC7028b
        /* JADX INFO: renamed from: a */
        public final synchronized void mo9527a(C7027a c7027a) {
            C9199b.this.f32131c.mo9527a(c7027a);
            m12849c(c7027a);
        }

        @Override // p441V3.InterfaceC7028b
        public final synchronized C7027a allocate() {
            C7027a c7027aAllocate;
            c7027aAllocate = C9199b.this.f32131c.allocate();
            this.f32146a.put(c7027aAllocate, this.f32147b);
            b bVar = C9199b.this.f32144p.get(this.f32147b);
            if (bVar != null) {
                synchronized (bVar) {
                    bVar.f32152d++;
                }
            }
            return c7027aAllocate;
        }

        @Override // p441V3.InterfaceC7028b
        /* JADX INFO: renamed from: b */
        public final synchronized void mo9528b(C4964H.a aVar) {
            C9199b.this.f32131c.mo9528b(aVar);
            while (aVar != null) {
                C7027a c7027a = aVar.f16805c;
                c7027a.getClass();
                m12849c(c7027a);
                aVar = aVar.f16806d;
                if (aVar == null || aVar.f16805c == null) {
                    aVar = null;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m12849c(C7027a c7027a) {
            C2478R0 c2478r0Remove = this.f32146a.remove(c7027a);
            c2478r0Remove.getClass();
            b bVar = C9199b.this.f32144p.get(c2478r0Remove);
            if (bVar != null) {
                synchronized (bVar) {
                    bVar.f32152d--;
                }
            }
        }

        @Override // p441V3.InterfaceC7028b
        public final synchronized int getIndividualAllocationLength() {
            return C9199b.this.f32131c.f23684b;
        }

        @Override // p441V3.InterfaceC7028b
        public final synchronized void trim() {
            C9199b.this.f32131c.trim();
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public int f32149a = 1;

        /* JADX INFO: renamed from: b */
        public boolean f32150b;

        /* JADX INFO: renamed from: c */
        public int f32151c;

        /* JADX INFO: renamed from: d */
        public int f32152d;
    }

    static {
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        Object[] objArr = {"file", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "data", "android.resource", RawResourceDataSource.RAW_RESOURCE_SCHEME, "asset"};
        C13019q.m16759g(6, objArr);
        f32128r = AbstractC6765E.m9123s(6, objArr);
    }

    public C9199b() {
        C7031e c7031e = new C7031e();
        C6811m0 c6811m0 = C6811m0.f23115g;
        m12838i(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 0, "bufferForPlaybackMs", "0");
        m12838i(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 0, "bufferForPlaybackForLocalPlaybackMs", "0");
        m12838i(2000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m12838i(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 0, "bufferForPlaybackAfterRebufferForLocalPlaybackMs", "0");
        m12838i(50000, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, "minBufferMs", "bufferForPlaybackMs");
        m12838i(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, "minBufferForLocalPlaybackMs", "bufferForPlaybackForLocalPlaybackMs");
        m12838i(50000, 2000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m12838i(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, "minBufferForLocalPlaybackMs", "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        m12838i(50000, 50000, "maxBufferMs", "minBufferMs");
        m12838i(50000, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, "maxBufferForLocalPlaybackMs", "minBufferForLocalPlaybackMs");
        m12838i(0, 0, "backBufferDurationMs", "0");
        this.f32129a = new AbstractC25712M.d();
        this.f32130b = new AbstractC25712M.b();
        this.f32131c = c7031e;
        long j10 = 50000;
        this.f32132d = C0519d0.m969N(j10);
        long j11 = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        this.f32133e = C0519d0.m969N(j11);
        this.f32134f = C0519d0.m969N(j10);
        this.f32135g = C0519d0.m969N(j10);
        this.f32136h = C0519d0.m969N(j11);
        this.f32137i = C0519d0.m969N(j11);
        this.f32138j = C0519d0.m969N(2000);
        this.f32139k = C0519d0.m969N(j11);
        this.f32140l = -1;
        this.f32141m = true;
        this.f32142n = C0519d0.m969N(0);
        this.f32144p = new ConcurrentHashMap<>();
        this.f32143o = AbstractC6767G.m9132b(c6811m0);
        this.f32145q = -1L;
    }

    /* JADX INFO: renamed from: i */
    public static void m12838i(int i10, int i11, String str, String str2) {
        C1255m.m2204r(i10 >= i11, "%s cannot be less than %s", str, str2);
    }

    @Override // androidx.media3.exoplayer.InterfaceC9228e
    /* JADX INFO: renamed from: a */
    public final boolean mo12839a(InterfaceC9228e.a aVar) {
        long jMin;
        int i10;
        boolean zM12847j = m12847j(aVar);
        long jM957B = C0519d0.m957B(aVar.f32457d, aVar.f32458e);
        if (aVar.f32459f) {
            jMin = zM12847j ? this.f32139k : this.f32138j;
        } else {
            jMin = zM12847j ? this.f32137i : this.f32136h;
        }
        long j10 = aVar.f32460g;
        if (j10 != C16311C.TIME_UNSET) {
            jMin = Math.min(j10 / 2, jMin);
        }
        if (jMin <= 0 || jM957B >= jMin) {
            return true;
        }
        if (!(zM12847j ? this.f32141m : false)) {
            C2478R0 c2478r0 = aVar.f32454a;
            b bVar = this.f32144p.get(c2478r0);
            bVar.getClass();
            synchronized (bVar) {
                i10 = bVar.f32152d;
            }
            int i11 = i10 * this.f32131c.f23684b;
            b bVar2 = this.f32144p.get(c2478r0);
            bVar2.getClass();
            if (i11 >= bVar2.f32151c) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9228e
    /* JADX INFO: renamed from: b */
    public final void mo12840b(C2478R0 c2478r0) {
        long id2 = Thread.currentThread().getId();
        long j10 = this.f32145q;
        C1255m.m2210x("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j10 == -1 || j10 == id2);
        this.f32145q = id2;
        ConcurrentHashMap<C2478R0, b> concurrentHashMap = this.f32144p;
        b bVar = concurrentHashMap.get(c2478r0);
        if (bVar == null) {
            concurrentHashMap.put(c2478r0, new b());
        } else {
            bVar.f32149a++;
        }
        b bVar2 = concurrentHashMap.get(c2478r0);
        bVar2.getClass();
        Integer num = this.f32143o.get(c2478r0.f8037a);
        int iIntValue = (num == null || num.intValue() == -1) ? this.f32140l : num.intValue();
        if (iIntValue == -1) {
            iIntValue = 13107200;
        }
        bVar2.f32151c = iIntValue;
        bVar2.f32150b = false;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9228e
    /* JADX INFO: renamed from: c */
    public final void mo12841c(C2478R0 c2478r0) {
        ConcurrentHashMap<C2478R0, b> concurrentHashMap = this.f32144p;
        b bVar = concurrentHashMap.get(c2478r0);
        if (bVar != null) {
            int i10 = bVar.f32149a - 1;
            bVar.f32149a = i10;
            if (i10 == 0) {
                concurrentHashMap.remove(c2478r0);
                m12848k();
            }
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC9228e
    /* JADX INFO: renamed from: d */
    public final void mo12842d(C2478R0 c2478r0) {
        ConcurrentHashMap<C2478R0, b> concurrentHashMap = this.f32144p;
        b bVar = concurrentHashMap.get(c2478r0);
        if (bVar != null) {
            int i10 = bVar.f32149a - 1;
            bVar.f32149a = i10;
            if (i10 == 0) {
                concurrentHashMap.remove(c2478r0);
                m12848k();
            }
        }
        if (concurrentHashMap.isEmpty()) {
            this.f32145q = -1L;
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC9228e
    /* JADX INFO: renamed from: e */
    public final boolean mo12843e(InterfaceC9228e.a aVar) {
        int i10;
        C2478R0 c2478r0 = aVar.f32454a;
        b bVar = this.f32144p.get(c2478r0);
        bVar.getClass();
        b bVar2 = this.f32144p.get(c2478r0);
        bVar2.getClass();
        synchronized (bVar2) {
            i10 = bVar2.f32152d;
        }
        int i11 = i10 * this.f32131c.f23684b;
        b bVar3 = this.f32144p.get(c2478r0);
        bVar3.getClass();
        boolean z10 = i11 >= bVar3.f32151c;
        if (c2478r0.equals(C2478R0.f8036d)) {
            return !z10;
        }
        boolean zM12847j = m12847j(aVar);
        long jMin = zM12847j ? this.f32133e : this.f32132d;
        long j10 = zM12847j ? this.f32135g : this.f32134f;
        float f10 = aVar.f32458e;
        if (f10 > 1.0f) {
            jMin = Math.min(C0519d0.m1011y(jMin, f10), j10);
        }
        long jMax = Math.max(jMin, 500000L);
        long j11 = aVar.f32457d;
        if (j11 < jMax) {
            boolean z11 = (zM12847j ? this.f32141m : false) || !z10;
            bVar.f32150b = z11;
            if (!z11 && j11 < 500000) {
                C0550x.m1062g("Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j11 >= j10 || z10) {
            bVar.f32150b = false;
        }
        return bVar.f32150b;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9228e
    /* JADX INFO: renamed from: f */
    public final a mo12844f(C2478R0 c2478r0) {
        return new a(c2478r0);
    }

    @Override // androidx.media3.exoplayer.InterfaceC9228e
    /* JADX INFO: renamed from: g */
    public final boolean mo12845g() {
        Iterator<b> it = this.f32144p.values().iterator();
        while (it.hasNext()) {
            if (it.next().f32150b) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9228e
    public final long getBackBufferDurationUs() {
        return this.f32142n;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.media3.exoplayer.InterfaceC9228e
    /* JADX INFO: renamed from: h */
    public final void mo12846h(InterfaceC9228e.a aVar, InterfaceC6600q[] interfaceC6600qArr) {
        C2478R0 c2478r0 = aVar.f32454a;
        Integer num = this.f32143o.get(c2478r0.f8037a);
        int iIntValue = (num == null || num.intValue() == -1) ? this.f32140l : num.intValue();
        b bVar = this.f32144p.get(c2478r0);
        bVar.getClass();
        if (iIntValue == -1) {
            boolean zM12847j = m12847j(aVar);
            int length = interfaceC6600qArr.length;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int i12 = 13107200;
                if (i10 < length) {
                    InterfaceC6600q interfaceC6600q = interfaceC6600qArr[i10];
                    if (interfaceC6600q != null) {
                        switch (interfaceC6600q.getTrackGroup().f88474c) {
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
                                i12 = zM12847j ? 19660800 : 131072000;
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
                    iIntValue = C0519d0.m996j(i11, 13107200, 210239488);
                }
            }
        }
        bVar.f32151c = iIntValue;
        m12848k();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m12847j(InterfaceC9228e.a aVar) {
        Object obj = aVar.f32456c.f17038a;
        AbstractC25712M.b bVar = this.f32130b;
        AbstractC25712M abstractC25712M = aVar.f32455b;
        C25744w.g gVar = abstractC25712M.mo3571m(abstractC25712M.mo3568g(obj, bVar).f88426c, this.f32129a, 0L).f88455c.f88926b;
        if (gVar == null) {
            return false;
        }
        String scheme = gVar.f89022a.getScheme();
        return TextUtils.isEmpty(scheme) || f32128r.contains(scheme);
    }

    /* JADX INFO: renamed from: k */
    public final void m12848k() {
        int i10 = 0;
        if (this.f32144p.isEmpty()) {
            C7031e c7031e = this.f32131c;
            synchronized (c7031e) {
                if (c7031e.f23683a) {
                    c7031e.m9531c(0);
                }
            }
            return;
        }
        C7031e c7031e2 = this.f32131c;
        Iterator<b> it = this.f32144p.values().iterator();
        while (it.hasNext()) {
            i10 += it.next().f32151c;
        }
        c7031e2.m9531c(i10);
    }

    @Override // androidx.media3.exoplayer.InterfaceC9228e
    public final boolean retainBackBufferFromKeyframe() {
        return false;
    }
}

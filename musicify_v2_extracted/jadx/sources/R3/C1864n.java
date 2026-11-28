package R3;

import C3.C1005x;
import C3.d0;
import J3.C1365w;
import Z3.C2802j;
import Z3.C2803k;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import p509z3.C7059w;

/* JADX INFO: renamed from: R3.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1864n implements InterfaceC1871v.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f16769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F3.f.a f16770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p450w4.e f16771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f16772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f16773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f16774f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f16775g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f16776h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16777i;

    /* JADX INFO: renamed from: R3.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2803k f16778a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public F3.f.a f16781d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p450w4.e f16783f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashMap f16779b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashMap f16780c = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f16782e = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f16784g = 3;

        public a(C2803k c2803k, p450w4.e eVar) {
            this.f16778a = c2803k;
            this.f16783f = eVar;
        }

        public final InterfaceC1871v.a a(int i10) throws ClassNotFoundException {
            Tf.r rVar;
            Tf.r rVar2;
            HashMap map = this.f16780c;
            InterfaceC1871v.a aVar = (InterfaceC1871v.a) map.get(Integer.valueOf(i10));
            if (aVar != null) {
                return aVar;
            }
            HashMap map2 = this.f16779b;
            Tf.r rVar3 = (Tf.r) map2.get(Integer.valueOf(i10));
            if (rVar3 == null) {
                final F3.f.a aVar2 = this.f16781d;
                aVar2.getClass();
                if (i10 == 0) {
                    final Class<? extends U> clsAsSubclass = Class.forName("androidx.media3.exoplayer.dash.DashMediaSource$Factory").asSubclass(InterfaceC1871v.a.class);
                    rVar = new Tf.r() { // from class: R3.i
                        @Override // Tf.r
                        public final Object get() {
                            return C1864n.f(clsAsSubclass, aVar2);
                        }
                    };
                } else if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            final Class<? extends U> clsAsSubclass2 = Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(InterfaceC1871v.a.class);
                            rVar2 = new Tf.r() { // from class: R3.l
                                @Override // Tf.r
                                public final Object get() {
                                    try {
                                        return (InterfaceC1871v.a) clsAsSubclass2.getConstructor(new Class[0]).newInstance(new Object[0]);
                                    } catch (Exception e10) {
                                        throw new IllegalStateException(e10);
                                    }
                                }
                            };
                        } else {
                            if (i10 != 4) {
                                throw new IllegalArgumentException(F9.c.a(i10, "Unrecognized contentType: "));
                            }
                            rVar2 = new Tf.r() { // from class: R3.m
                                @Override // Tf.r
                                public final Object get() {
                                    return new G.b(aVar2, this.f16767a.f16778a);
                                }
                            };
                        }
                        rVar3 = rVar2;
                    } else {
                        final Class clsAsSubclass3 = HlsMediaSource.Factory.class.asSubclass(InterfaceC1871v.a.class);
                        rVar = new Tf.r() { // from class: R3.k
                            @Override // Tf.r
                            public final Object get() {
                                return C1864n.f(clsAsSubclass3, aVar2);
                            }
                        };
                    }
                    map2.put(Integer.valueOf(i10), rVar3);
                } else {
                    final Class<? extends U> clsAsSubclass4 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(InterfaceC1871v.a.class);
                    rVar = new Tf.r() { // from class: R3.j
                        @Override // Tf.r
                        public final Object get() {
                            return C1864n.f(clsAsSubclass4, aVar2);
                        }
                    };
                }
                rVar3 = rVar;
                map2.put(Integer.valueOf(i10), rVar3);
            }
            InterfaceC1871v.a aVar3 = (InterfaceC1871v.a) rVar3.get();
            aVar3.d();
            aVar3.a(this.f16783f);
            aVar3.c(this.f16782e);
            aVar3.e(this.f16784g);
            map.put(Integer.valueOf(i10), aVar3);
            return aVar3;
        }
    }

    public C1864n(F3.f.a aVar, C2803k c2803k) {
        p450w4.e eVar = new p450w4.e();
        this.f16770b = aVar;
        this.f16771c = eVar;
        a aVar2 = new a(c2803k, eVar);
        this.f16769a = aVar2;
        if (aVar != aVar2.f16781d) {
            aVar2.f16781d = aVar;
            aVar2.f16779b.clear();
            aVar2.f16780c.clear();
        }
        this.f16772d = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f16773e = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f16774f = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f16775g = -3.4028235E38f;
        this.f16776h = -3.4028235E38f;
        this.f16777i = true;
    }

    public static InterfaceC1871v.a f(Class cls, F3.f.a aVar) {
        try {
            return (InterfaceC1871v.a) cls.getConstructor(F3.f.a.class).newInstance(aVar);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Override // R3.InterfaceC1871v.a
    public final void a(p450w4.e eVar) {
        this.f16771c = eVar;
        a aVar = this.f16769a;
        aVar.f16783f = eVar;
        C2803k c2803k = aVar.f16778a;
        synchronized (c2803k) {
            c2803k.f28101c = eVar;
        }
        Iterator it = aVar.f16780c.values().iterator();
        while (it.hasNext()) {
            ((InterfaceC1871v.a) it.next()).a(eVar);
        }
    }

    @Override // R3.InterfaceC1871v.a
    public final InterfaceC1871v b(C7059w c7059w) {
        C7059w c7059wA = c7059w;
        c7059wA.f86990b.getClass();
        String scheme = c7059wA.f86990b.f87082a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        if (Objects.equals(c7059wA.f86990b.f87083b, "application/x-image-uri")) {
            long j10 = c7059wA.f86990b.f87089h;
            int i10 = d0.f1720a;
            throw null;
        }
        C7059w.g gVar = c7059wA.f86990b;
        int iF = d0.F(gVar.f87082a, gVar.f87083b);
        if (c7059wA.f86990b.f87089h != com.google.android.exoplayer2.C.TIME_UNSET) {
            C2803k c2803k = this.f16769a.f16778a;
            synchronized (c2803k) {
                c2803k.f28103e = 1;
            }
            C2803k c2803k2 = this.f16769a.f16778a;
            synchronized (c2803k2) {
                c2803k2.f28104f = 1;
            }
        }
        try {
            InterfaceC1871v.a aVarA = this.f16769a.a(iF);
            C7059w.f.a aVarA2 = c7059wA.f86991c.a();
            C7059w.f fVar = c7059wA.f86991c;
            if (fVar.f87065a == com.google.android.exoplayer2.C.TIME_UNSET) {
                aVarA2.f87070a = this.f16772d;
            }
            if (fVar.f87068d == -3.4028235E38f) {
                aVarA2.f87073d = this.f16775g;
            }
            if (fVar.f87069e == -3.4028235E38f) {
                aVarA2.f87074e = this.f16776h;
            }
            if (fVar.f87066b == com.google.android.exoplayer2.C.TIME_UNSET) {
                aVarA2.f87071b = this.f16773e;
            }
            if (fVar.f87067c == com.google.android.exoplayer2.C.TIME_UNSET) {
                aVarA2.f87072c = this.f16774f;
            }
            C7059w.f fVar2 = new C7059w.f(aVarA2);
            if (!fVar2.equals(c7059wA.f86991c)) {
                C7059w.b bVarA = c7059wA.a();
                bVarA.l = fVar2.a();
                c7059wA = bVarA.a();
            }
            InterfaceC1871v interfaceC1871vB = aVarA.b(c7059wA);
            Uf.E<C7059w.j> e10 = c7059wA.f86990b.f87088g;
            if (!e10.isEmpty()) {
                InterfaceC1871v[] interfaceC1871vArr = new InterfaceC1871v[e10.size() + 1];
                interfaceC1871vArr[0] = interfaceC1871vB;
                for (int i11 = 0; i11 < e10.size(); i11++) {
                    if (this.f16777i) {
                        z3.r.a aVar = new z3.r.a();
                        aVar.f86959n = p509z3.A.n(e10.get(i11).f87107b);
                        aVar.f86950d = e10.get(i11).f87108c;
                        aVar.f86951e = e10.get(i11).f87109d;
                        aVar.f86952f = e10.get(i11).f87110e;
                        aVar.f86948b = e10.get(i11).f87111f;
                        aVar.f86947a = e10.get(i11).f87112g;
                        p509z3.r rVar = new p509z3.r(aVar);
                        H6.b bVar = new H6.b(this, 2, rVar);
                        F3.f.a aVar2 = this.f16770b;
                        A6.k kVar = new A6.k(bVar);
                        androidx.media3.exoplayer.drm.d dVar = new androidx.media3.exoplayer.drm.d();
                        V3.h hVar = new V3.h(-1);
                        if (this.f16771c.a(rVar)) {
                            z3.r.a aVarA3 = rVar.a();
                            aVarA3.f86959n = p509z3.A.n("application/x-media3-cues");
                            aVarA3.f86956j = rVar.f86915o;
                            aVarA3.f86937L = this.f16771c.b(rVar);
                            rVar = new p509z3.r(aVarA3);
                        }
                        C7059w c7059wC = C7059w.c(e10.get(i11).f87106a.toString());
                        c7059wC.f86990b.getClass();
                        interfaceC1871vArr[i11 + 1] = new G(c7059wC, aVar2, kVar, dVar.get(c7059wC), hVar, 1048576, rVar);
                    } else {
                        F3.f.a aVar3 = this.f16770b;
                        aVar3.getClass();
                        interfaceC1871vArr[i11 + 1] = new O(e10.get(i11), aVar3, new V3.h(-1));
                    }
                }
                interfaceC1871vB = new B(interfaceC1871vArr);
            }
            C7059w.d dVar2 = c7059wA.f86993e;
            if (dVar2.f87022b != 0 || dVar2.f87024d != Long.MIN_VALUE || dVar2.f87026f) {
                C1855e.a aVar4 = new C1855e.a(interfaceC1871vB);
                C7059w.d dVar3 = c7059wA.f86993e;
                long j11 = dVar3.f87022b;
                F3.m.n(j11 >= 0);
                F3.m.y(!aVar4.f16739h);
                aVar4.f16733b = j11;
                long j12 = dVar3.f87024d;
                F3.m.y(!aVar4.f16739h);
                aVar4.f16734c = j12;
                boolean z10 = !dVar3.f87027g;
                F3.m.y(!aVar4.f16739h);
                aVar4.f16735d = z10;
                boolean z11 = dVar3.f87025e;
                F3.m.y(!aVar4.f16739h);
                aVar4.f16736e = z11;
                boolean z12 = dVar3.f87026f;
                F3.m.y(!aVar4.f16739h);
                aVar4.f16737f = z12;
                boolean z13 = dVar3.f87028h;
                F3.m.y(!aVar4.f16739h);
                aVar4.f16738g = z13;
                F3.m.y(!aVar4.f16739h);
                aVar4.f16739h = true;
                interfaceC1871vB = new C1855e(aVar4);
            }
            c7059wA.f86990b.getClass();
            if (c7059wA.f86990b.f87085d == null) {
                return interfaceC1871vB;
            }
            C1005x.g("Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return interfaceC1871vB;
        } catch (ClassNotFoundException e11) {
            throw new IllegalStateException(e11);
        }
    }

    @Override // R3.InterfaceC1871v.a
    @Deprecated
    public final void c(boolean z10) {
        this.f16777i = z10;
        a aVar = this.f16769a;
        aVar.f16782e = z10;
        C2803k c2803k = aVar.f16778a;
        synchronized (c2803k) {
            c2803k.f28100b = z10;
        }
        Iterator it = aVar.f16780c.values().iterator();
        while (it.hasNext()) {
            ((InterfaceC1871v.a) it.next()).c(z10);
        }
    }

    @Override // R3.InterfaceC1871v.a
    public final void d() {
        this.f16769a.getClass();
    }

    @Override // R3.InterfaceC1871v.a
    public final void e(int i10) {
        a aVar = this.f16769a;
        aVar.f16784g = i10;
        C2803k c2803k = aVar.f16778a;
        synchronized (c2803k) {
            c2803k.f28102d = i10;
        }
    }

    /* JADX INFO: renamed from: R3.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC2806n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.r f16785a;

        public b(p509z3.r rVar) {
            this.f16785a = rVar;
        }

        @Override // Z3.InterfaceC2806n
        public final void a(InterfaceC2808p interfaceC2808p) {
            Z3.M mTrack = interfaceC2808p.track(0, 3);
            interfaceC2808p.b(new Z3.F.b(com.google.android.exoplayer2.C.TIME_UNSET));
            interfaceC2808p.endTracks();
            p509z3.r rVar = this.f16785a;
            z3.r.a aVarA = rVar.a();
            aVarA.f86959n = p509z3.A.n("text/x-unknown");
            aVarA.f86956j = rVar.f86915o;
            C1365w.a(aVarA, mTrack);
        }

        @Override // Z3.InterfaceC2806n
        public final boolean b(InterfaceC2807o interfaceC2807o) {
            return true;
        }

        @Override // Z3.InterfaceC2806n
        public final int c(InterfaceC2807o interfaceC2807o, Z3.E e10) throws IOException {
            return ((C2802j) interfaceC2807o).g(Log.LOG_LEVEL_OFF) == -1 ? -1 : 0;
        }

        @Override // Z3.InterfaceC2806n
        public final void release() {
        }

        @Override // Z3.InterfaceC2806n
        public final void seek(long j10, long j11) {
        }
    }
}

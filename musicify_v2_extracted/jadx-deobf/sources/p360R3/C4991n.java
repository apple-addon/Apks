package p360R3;

import androidx.media3.exoplayer.drm.C9205d;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import p006A6.C0085k;
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1255m;
import p112F3.InterfaceC1248f;
import p118F9.C1357c;
import p157H6.C1901b;
import p195J3.C2531w;
import p413Tf.InterfaceC6476r;
import p434Uf.AbstractC6765E;
import p441V3.C7034h;
import p521Z3.C8175E;
import p521Z3.C8196j;
import p521Z3.C8197k;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;
import p924w4.C24299e;
import p987z3.C25700A;
import p987z3.C25739r;
import p987z3.C25744w;

/* JADX INFO: renamed from: R3.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4991n implements InterfaceC4999v.a {

    /* JADX INFO: renamed from: a */
    public final a f16981a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1248f.a f16982b;

    /* JADX INFO: renamed from: c */
    public C24299e f16983c;

    /* JADX INFO: renamed from: d */
    public final long f16984d;

    /* JADX INFO: renamed from: e */
    public final long f16985e;

    /* JADX INFO: renamed from: f */
    public final long f16986f;

    /* JADX INFO: renamed from: g */
    public final float f16987g;

    /* JADX INFO: renamed from: h */
    public final float f16988h;

    /* JADX INFO: renamed from: i */
    public boolean f16989i;

    /* JADX INFO: renamed from: R3.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C8197k f16990a;

        /* JADX INFO: renamed from: d */
        public InterfaceC1248f.a f16993d;

        /* JADX INFO: renamed from: f */
        public C24299e f16995f;

        /* JADX INFO: renamed from: b */
        public final HashMap f16991b = new HashMap();

        /* JADX INFO: renamed from: c */
        public final HashMap f16992c = new HashMap();

        /* JADX INFO: renamed from: e */
        public boolean f16994e = true;

        /* JADX INFO: renamed from: g */
        public int f16996g = 3;

        public a(C8197k c8197k, C24299e c24299e) {
            this.f16990a = c8197k;
            this.f16995f = c24299e;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC4999v.a m7288a(int i10) throws ClassNotFoundException {
            InterfaceC6476r interfaceC6476r;
            InterfaceC6476r interfaceC6476r2;
            HashMap map = this.f16992c;
            InterfaceC4999v.a aVar = (InterfaceC4999v.a) map.get(Integer.valueOf(i10));
            if (aVar != null) {
                return aVar;
            }
            HashMap map2 = this.f16991b;
            InterfaceC6476r interfaceC6476r3 = (InterfaceC6476r) map2.get(Integer.valueOf(i10));
            if (interfaceC6476r3 == null) {
                final InterfaceC1248f.a aVar2 = this.f16993d;
                aVar2.getClass();
                if (i10 == 0) {
                    final Class<? extends U> clsAsSubclass = Class.forName("androidx.media3.exoplayer.dash.DashMediaSource$Factory").asSubclass(InterfaceC4999v.a.class);
                    interfaceC6476r = new InterfaceC6476r() { // from class: R3.i
                        @Override // p413Tf.InterfaceC6476r
                        public final Object get() {
                            return C4991n.m7283f(clsAsSubclass, aVar2);
                        }
                    };
                } else if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            final Class<? extends U> clsAsSubclass2 = Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(InterfaceC4999v.a.class);
                            interfaceC6476r2 = new InterfaceC6476r() { // from class: R3.l
                                @Override // p413Tf.InterfaceC6476r
                                public final Object get() {
                                    try {
                                        return (InterfaceC4999v.a) clsAsSubclass2.getConstructor(new Class[0]).newInstance(new Object[0]);
                                    } catch (Exception e10) {
                                        throw new IllegalStateException(e10);
                                    }
                                }
                            };
                        } else {
                            if (i10 != 4) {
                                throw new IllegalArgumentException(C1357c.m2282a(i10, "Unrecognized contentType: "));
                            }
                            interfaceC6476r2 = new InterfaceC6476r() { // from class: R3.m
                                @Override // p413Tf.InterfaceC6476r
                                public final Object get() {
                                    return new C4963G.b(aVar2, this.f16979a.f16990a);
                                }
                            };
                        }
                        interfaceC6476r3 = interfaceC6476r2;
                    } else {
                        final Class clsAsSubclass3 = HlsMediaSource.Factory.class.asSubclass(InterfaceC4999v.a.class);
                        interfaceC6476r = new InterfaceC6476r() { // from class: R3.k
                            @Override // p413Tf.InterfaceC6476r
                            public final Object get() {
                                return C4991n.m7283f(clsAsSubclass3, aVar2);
                            }
                        };
                    }
                    map2.put(Integer.valueOf(i10), interfaceC6476r3);
                } else {
                    final Class<? extends U> clsAsSubclass4 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(InterfaceC4999v.a.class);
                    interfaceC6476r = new InterfaceC6476r() { // from class: R3.j
                        @Override // p413Tf.InterfaceC6476r
                        public final Object get() {
                            return C4991n.m7283f(clsAsSubclass4, aVar2);
                        }
                    };
                }
                interfaceC6476r3 = interfaceC6476r;
                map2.put(Integer.valueOf(i10), interfaceC6476r3);
            }
            InterfaceC4999v.a aVar3 = (InterfaceC4999v.a) interfaceC6476r3.get();
            aVar3.mo7286d();
            aVar3.mo7284a(this.f16995f);
            aVar3.mo7285c(this.f16994e);
            aVar3.mo7287e(this.f16996g);
            map.put(Integer.valueOf(i10), aVar3);
            return aVar3;
        }
    }

    public C4991n(InterfaceC1248f.a aVar, C8197k c8197k) {
        C24299e c24299e = new C24299e();
        this.f16982b = aVar;
        this.f16983c = c24299e;
        a aVar2 = new a(c8197k, c24299e);
        this.f16981a = aVar2;
        if (aVar != aVar2.f16993d) {
            aVar2.f16993d = aVar;
            aVar2.f16991b.clear();
            aVar2.f16992c.clear();
        }
        this.f16984d = C16311C.TIME_UNSET;
        this.f16985e = C16311C.TIME_UNSET;
        this.f16986f = C16311C.TIME_UNSET;
        this.f16987g = -3.4028235E38f;
        this.f16988h = -3.4028235E38f;
        this.f16989i = true;
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC4999v.a m7283f(Class cls, InterfaceC1248f.a aVar) {
        try {
            return (InterfaceC4999v.a) cls.getConstructor(InterfaceC1248f.a.class).newInstance(aVar);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Override // p360R3.InterfaceC4999v.a
    /* JADX INFO: renamed from: a */
    public final void mo7284a(C24299e c24299e) {
        this.f16983c = c24299e;
        a aVar = this.f16981a;
        aVar.f16995f = c24299e;
        C8197k c8197k = aVar.f16990a;
        synchronized (c8197k) {
            c8197k.f28498c = c24299e;
        }
        Iterator it = aVar.f16992c.values().iterator();
        while (it.hasNext()) {
            ((InterfaceC4999v.a) it.next()).mo7284a(c24299e);
        }
    }

    @Override // p360R3.InterfaceC4999v.a
    /* JADX INFO: renamed from: b */
    public final InterfaceC4999v mo7224b(C25744w c25744w) {
        C25744w c25744wM32163a = c25744w;
        c25744wM32163a.f88926b.getClass();
        String scheme = c25744wM32163a.f88926b.f89022a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        if (Objects.equals(c25744wM32163a.f88926b.f89023b, "application/x-image-uri")) {
            long j10 = c25744wM32163a.f88926b.f89029h;
            int i10 = C0519d0.f1713a;
            throw null;
        }
        C25744w.g gVar = c25744wM32163a.f88926b;
        int iM961F = C0519d0.m961F(gVar.f89022a, gVar.f89023b);
        if (c25744wM32163a.f88926b.f89029h != C16311C.TIME_UNSET) {
            C8197k c8197k = this.f16981a.f16990a;
            synchronized (c8197k) {
                c8197k.f28500e = 1;
            }
            C8197k c8197k2 = this.f16981a.f16990a;
            synchronized (c8197k2) {
                c8197k2.f28501f = 1;
            }
        }
        try {
            InterfaceC4999v.a aVarM7288a = this.f16981a.m7288a(iM961F);
            C25744w.f.a aVarM32167a = c25744wM32163a.f88927c.m32167a();
            C25744w.f fVar = c25744wM32163a.f88927c;
            if (fVar.f89004a == C16311C.TIME_UNSET) {
                aVarM32167a.f89009a = this.f16984d;
            }
            if (fVar.f89007d == -3.4028235E38f) {
                aVarM32167a.f89012d = this.f16987g;
            }
            if (fVar.f89008e == -3.4028235E38f) {
                aVarM32167a.f89013e = this.f16988h;
            }
            if (fVar.f89005b == C16311C.TIME_UNSET) {
                aVarM32167a.f89010b = this.f16985e;
            }
            if (fVar.f89006c == C16311C.TIME_UNSET) {
                aVarM32167a.f89011c = this.f16986f;
            }
            C25744w.f fVar2 = new C25744w.f(aVarM32167a);
            if (!fVar2.equals(c25744wM32163a.f88927c)) {
                C25744w.b bVarM32161a = c25744wM32163a.m32161a();
                bVarM32161a.f88948l = fVar2.m32167a();
                c25744wM32163a = bVarM32161a.m32163a();
            }
            InterfaceC4999v interfaceC4999vMo7224b = aVarM7288a.mo7224b(c25744wM32163a);
            AbstractC6765E<C25744w.j> abstractC6765E = c25744wM32163a.f88926b.f89028g;
            if (!abstractC6765E.isEmpty()) {
                InterfaceC4999v[] interfaceC4999vArr = new InterfaceC4999v[abstractC6765E.size() + 1];
                interfaceC4999vArr[0] = interfaceC4999vMo7224b;
                for (int i11 = 0; i11 < abstractC6765E.size(); i11++) {
                    if (this.f16989i) {
                        C25739r.a aVar = new C25739r.a();
                        aVar.f88893n = C25700A.m32069n(abstractC6765E.get(i11).f89048b);
                        aVar.f88883d = abstractC6765E.get(i11).f89049c;
                        aVar.f88884e = abstractC6765E.get(i11).f89050d;
                        aVar.f88885f = abstractC6765E.get(i11).f89051e;
                        aVar.f88881b = abstractC6765E.get(i11).f89052f;
                        aVar.f88880a = abstractC6765E.get(i11).f89053g;
                        C25739r c25739r = new C25739r(aVar);
                        C1901b c1901b = new C1901b(this, 2, c25739r);
                        InterfaceC1248f.a aVar2 = this.f16982b;
                        C0085k c0085k = new C0085k(c1901b);
                        C9205d c9205d = new C9205d();
                        C7034h c7034h = new C7034h(-1);
                        if (this.f16983c.mo30516a(c25739r)) {
                            C25739r.a aVarM32155a = c25739r.m32155a();
                            aVarM32155a.f88893n = C25700A.m32069n("application/x-media3-cues");
                            aVarM32155a.f88889j = c25739r.f88847o;
                            aVarM32155a.f88870L = this.f16983c.mo30517b(c25739r);
                            c25739r = new C25739r(aVarM32155a);
                        }
                        C25744w c25744wM32160c = C25744w.m32160c(abstractC6765E.get(i11).f89047a.toString());
                        c25744wM32160c.f88926b.getClass();
                        interfaceC4999vArr[i11 + 1] = new C4963G(c25744wM32160c, aVar2, c0085k, c9205d.get(c25744wM32160c), c7034h, 1048576, c25739r);
                    } else {
                        InterfaceC1248f.a aVar3 = this.f16982b;
                        aVar3.getClass();
                        interfaceC4999vArr[i11 + 1] = new C4971O(abstractC6765E.get(i11), aVar3, new C7034h(-1));
                    }
                }
                interfaceC4999vMo7224b = new C4958B(interfaceC4999vArr);
            }
            C25744w.d dVar = c25744wM32163a.f88929e;
            if (dVar.f88960b != 0 || dVar.f88962d != Long.MIN_VALUE || dVar.f88964f) {
                C4982e.a aVar4 = new C4982e.a(interfaceC4999vMo7224b);
                C25744w.d dVar2 = c25744wM32163a.f88929e;
                long j11 = dVar2.f88960b;
                C1255m.m2200n(j11 >= 0);
                C1255m.m2211y(!aVar4.f16951h);
                aVar4.f16945b = j11;
                long j12 = dVar2.f88962d;
                C1255m.m2211y(!aVar4.f16951h);
                aVar4.f16946c = j12;
                boolean z10 = !dVar2.f88965g;
                C1255m.m2211y(!aVar4.f16951h);
                aVar4.f16947d = z10;
                boolean z11 = dVar2.f88963e;
                C1255m.m2211y(!aVar4.f16951h);
                aVar4.f16948e = z11;
                boolean z12 = dVar2.f88964f;
                C1255m.m2211y(!aVar4.f16951h);
                aVar4.f16949f = z12;
                boolean z13 = dVar2.f88966h;
                C1255m.m2211y(!aVar4.f16951h);
                aVar4.f16950g = z13;
                C1255m.m2211y(!aVar4.f16951h);
                aVar4.f16951h = true;
                interfaceC4999vMo7224b = new C4982e(aVar4);
            }
            c25744wM32163a.f88926b.getClass();
            if (c25744wM32163a.f88926b.f89025d == null) {
                return interfaceC4999vMo7224b;
            }
            C0550x.m1062g("Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return interfaceC4999vMo7224b;
        } catch (ClassNotFoundException e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Override // p360R3.InterfaceC4999v.a
    @Deprecated
    /* JADX INFO: renamed from: c */
    public final void mo7285c(boolean z10) {
        this.f16989i = z10;
        a aVar = this.f16981a;
        aVar.f16994e = z10;
        C8197k c8197k = aVar.f16990a;
        synchronized (c8197k) {
            c8197k.f28497b = z10;
        }
        Iterator it = aVar.f16992c.values().iterator();
        while (it.hasNext()) {
            ((InterfaceC4999v.a) it.next()).mo7285c(z10);
        }
    }

    @Override // p360R3.InterfaceC4999v.a
    /* JADX INFO: renamed from: d */
    public final void mo7286d() {
        this.f16981a.getClass();
    }

    @Override // p360R3.InterfaceC4999v.a
    /* JADX INFO: renamed from: e */
    public final void mo7287e(int i10) {
        a aVar = this.f16981a;
        aVar.f16996g = i10;
        C8197k c8197k = aVar.f16990a;
        synchronized (c8197k) {
            c8197k.f28499d = i10;
        }
    }

    /* JADX INFO: renamed from: R3.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC8200n {

        /* JADX INFO: renamed from: a */
        public final C25739r f16997a;

        public b(C25739r c25739r) {
            this.f16997a = c25739r;
        }

        @Override // p521Z3.InterfaceC8200n
        /* JADX INFO: renamed from: a */
        public final void mo2597a(InterfaceC8202p interfaceC8202p) {
            InterfaceC8183M interfaceC8183MTrack = interfaceC8202p.track(0, 3);
            interfaceC8202p.mo5365b(new InterfaceC8176F.b(C16311C.TIME_UNSET));
            interfaceC8202p.endTracks();
            C25739r c25739r = this.f16997a;
            C25739r.a aVarM32155a = c25739r.m32155a();
            aVarM32155a.f88893n = C25700A.m32069n("text/x-unknown");
            aVarM32155a.f88889j = c25739r.f88847o;
            C2531w.m4039a(aVarM32155a, interfaceC8183MTrack);
        }

        @Override // p521Z3.InterfaceC8200n
        /* JADX INFO: renamed from: b */
        public final boolean mo2598b(InterfaceC8201o interfaceC8201o) {
            return true;
        }

        @Override // p521Z3.InterfaceC8200n
        /* JADX INFO: renamed from: c */
        public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
            return ((C8196j) interfaceC8201o).m10729g(Log.LOG_LEVEL_OFF) == -1 ? -1 : 0;
        }

        @Override // p521Z3.InterfaceC8200n
        public final void release() {
        }

        @Override // p521Z3.InterfaceC8200n
        public final void seek(long j10, long j11) {
        }
    }
}

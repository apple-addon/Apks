package p195J3;

import android.os.Looper;
import android.util.SparseArray;
import androidx.media3.exoplayer.C9200c;
import androidx.media3.exoplayer.drm.C9223v;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import p000A.C0001b;
import p000A.C0002c;
import p000A.C0004e;
import p003A3.C0051f;
import p006A6.C0080f;
import p006A6.C0081g;
import p006A6.C0087m;
import p025B3.C0229a;
import p025B3.C0230b;
import p025B3.C0231c;
import p047C3.C0519d0;
import p047C3.C0532k;
import p047C3.C0549w;
import p047C3.InterfaceC0530j;
import p047C3.InterfaceC0546t;
import p048C4.C0558f;
import p112F3.C1255m;
import p118F9.C1356b;
import p118F9.C1358d;
import p118F9.C1359e;
import p118F9.C1360f;
import p118F9.C1361g;
import p118F9.C1362h;
import p118F9.C1363i;
import p118F9.C1364j;
import p118F9.C1365k;
import p133G3.C1491f;
import p134G4.C1505A;
import p134G4.C1513I;
import p134G4.C1524f;
import p138G8.C1592m;
import p138G8.C1597r;
import p138G8.C1601v;
import p155H4.C1893a;
import p157H6.C1902c;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p163Hd.C1960w;
import p170I.C2044B0;
import p170I.C2084W;
import p174I3.C2212d;
import p174I3.C2214e;
import p174I3.C2216f;
import p174I3.C2226k;
import p177I6.C2282P;
import p179I8.C2316a;
import p360R3.C4994q;
import p360R3.C4997t;
import p360R3.InterfaceC4999v;
import p371Re.C5173M;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6767G;
import p434Uf.C6809l0;
import p434Uf.C6811m0;
import p987z3.AbstractC25712M;
import p987z3.C25703D;
import p987z3.C25704E;
import p987z3.C25715P;
import p987z3.C25716Q;
import p987z3.C25721W;
import p987z3.C25727f;
import p987z3.C25736o;
import p987z3.C25739r;
import p987z3.C25744w;
import p987z3.C25746y;
import p987z3.C25747z;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J3.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2464K implements InterfaceC2487a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0530j f7960a;

    /* JADX INFO: renamed from: b */
    public final AbstractC25712M.b f7961b;

    /* JADX INFO: renamed from: c */
    public final AbstractC25712M.d f7962c;

    /* JADX INFO: renamed from: d */
    public final a f7963d;

    /* JADX INFO: renamed from: e */
    public final SparseArray<InterfaceC2489b.a> f7964e;

    /* JADX INFO: renamed from: f */
    public C0549w<InterfaceC2489b> f7965f;

    /* JADX INFO: renamed from: g */
    public C9200c f7966g;

    /* JADX INFO: renamed from: h */
    public InterfaceC0546t f7967h;

    /* JADX INFO: renamed from: i */
    public boolean f7968i;

    /* JADX INFO: renamed from: J3.K$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC25712M.b f7969a;

        /* JADX INFO: renamed from: b */
        public AbstractC6765E<InterfaceC4999v.b> f7970b;

        /* JADX INFO: renamed from: c */
        public C6811m0 f7971c;

        /* JADX INFO: renamed from: d */
        public InterfaceC4999v.b f7972d;

        /* JADX INFO: renamed from: e */
        public InterfaceC4999v.b f7973e;

        /* JADX INFO: renamed from: f */
        public InterfaceC4999v.b f7974f;

        public a(AbstractC25712M.b bVar) {
            this.f7969a = bVar;
            AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
            this.f7970b = C6809l0.f23112e;
            this.f7971c = C6811m0.f23115g;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static InterfaceC4999v.b m3917b(C9200c c9200c, AbstractC6765E abstractC6765E, InterfaceC4999v.b bVar, AbstractC25712M.b bVar2) {
            AbstractC25712M currentTimeline = c9200c.getCurrentTimeline();
            int currentPeriodIndex = c9200c.getCurrentPeriodIndex();
            Object objMo3570l = currentTimeline.m32091p() ? null : currentTimeline.mo3570l(currentPeriodIndex);
            int iM32093b = (c9200c.isPlayingAd() || currentTimeline.m32091p()) ? -1 : currentTimeline.mo3567f(currentPeriodIndex, bVar2, false).m32093b(C0519d0.m969N(c9200c.getCurrentPosition()) - bVar2.f88428e);
            for (int i10 = 0; i10 < abstractC6765E.size(); i10++) {
                InterfaceC4999v.b bVar3 = (InterfaceC4999v.b) abstractC6765E.get(i10);
                if (m3918c(bVar3, objMo3570l, c9200c.isPlayingAd(), c9200c.getCurrentAdGroupIndex(), c9200c.getCurrentAdIndexInAdGroup(), iM32093b)) {
                    return bVar3;
                }
            }
            if (abstractC6765E.isEmpty() && bVar != null && m3918c(bVar, objMo3570l, c9200c.isPlayingAd(), c9200c.getCurrentAdGroupIndex(), c9200c.getCurrentAdIndexInAdGroup(), iM32093b)) {
                return bVar;
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public static boolean m3918c(InterfaceC4999v.b bVar, Object obj, boolean z10, int i10, int i11, int i12) {
            if (!bVar.f17038a.equals(obj)) {
                return false;
            }
            int i13 = bVar.f17039b;
            if (z10 && i13 == i10 && bVar.f17040c == i11) {
                return true;
            }
            return !z10 && i13 == -1 && bVar.f17042e == i12;
        }

        /* JADX INFO: renamed from: a */
        public final void m3919a(AbstractC6767G.a<InterfaceC4999v.b, AbstractC25712M> aVar, InterfaceC4999v.b bVar, AbstractC25712M abstractC25712M) {
            if (bVar == null) {
                return;
            }
            if (abstractC25712M.mo3564b(bVar.f17038a) != -1) {
                aVar.mo9098d(bVar, abstractC25712M);
                return;
            }
            AbstractC25712M abstractC25712M2 = (AbstractC25712M) this.f7971c.get(bVar);
            if (abstractC25712M2 != null) {
                aVar.mo9098d(bVar, abstractC25712M2);
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m3920d(AbstractC25712M abstractC25712M) {
            AbstractC6767G.a<InterfaceC4999v.b, AbstractC25712M> aVarM9131a = AbstractC6767G.m9131a();
            if (this.f7970b.isEmpty()) {
                m3919a(aVarM9131a, this.f7973e, abstractC25712M);
                if (!Objects.equals(this.f7974f, this.f7973e)) {
                    m3919a(aVarM9131a, this.f7974f, abstractC25712M);
                }
                if (!Objects.equals(this.f7972d, this.f7973e) && !Objects.equals(this.f7972d, this.f7974f)) {
                    m3919a(aVarM9131a, this.f7972d, abstractC25712M);
                }
            } else {
                for (int i10 = 0; i10 < this.f7970b.size(); i10++) {
                    m3919a(aVarM9131a, this.f7970b.get(i10), abstractC25712M);
                }
                if (!this.f7970b.contains(this.f7972d)) {
                    m3919a(aVarM9131a, this.f7972d, abstractC25712M);
                }
            }
            this.f7971c = aVarM9131a.m9136a(true);
        }
    }

    public C2464K(InterfaceC0530j interfaceC0530j) {
        interfaceC0530j.getClass();
        this.f7960a = interfaceC0530j;
        int i10 = C0519d0.f1713a;
        Looper looperMyLooper = Looper.myLooper();
        this.f7965f = new C0549w<>((looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper).getThread());
        AbstractC25712M.b bVar = new AbstractC25712M.b();
        this.f7961b = bVar;
        this.f7962c = new AbstractC25712M.d();
        this.f7963d = new a(bVar);
        this.f7964e = new SparseArray<>();
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: A */
    public final void mo3882A(int i10, int i11, boolean z10) {
        InterfaceC2489b.a aVarM3889H = m3889H();
        m3890I(aVarM3889H, 1033, new C0004e(aVarM3889H, i10, i11, z10));
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: B */
    public final void mo3883B(Exception exc) {
        m3890I(m3889H(), 1029, new C2521r());
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: C */
    public final void mo3884C(int i10, long j10, long j11) {
        InterfaceC2489b.a aVarM3889H = m3889H();
        m3890I(aVarM3889H, 1011, new C2454F(aVarM3889H, i10, j10, j11));
    }

    /* JADX INFO: renamed from: D */
    public final InterfaceC2489b.a m3885D() {
        return m3886E(this.f7963d.f7972d);
    }

    /* JADX INFO: renamed from: E */
    public final InterfaceC2489b.a m3886E(InterfaceC4999v.b bVar) {
        this.f7966g.getClass();
        AbstractC25712M abstractC25712M = bVar == null ? null : (AbstractC25712M) this.f7963d.f7971c.get(bVar);
        if (bVar != null && abstractC25712M != null) {
            return m3887F(abstractC25712M, abstractC25712M.mo3568g(bVar.f17038a, this.f7961b).f88426c, bVar);
        }
        int iMo4095Z = this.f7966g.mo4095Z();
        AbstractC25712M currentTimeline = this.f7966g.getCurrentTimeline();
        if (iMo4095Z >= currentTimeline.mo3618o()) {
            currentTimeline = AbstractC25712M.f88414a;
        }
        return m3887F(currentTimeline, iMo4095Z, null);
    }

    /* JADX INFO: renamed from: F */
    public final InterfaceC2489b.a m3887F(AbstractC25712M abstractC25712M, int i10, InterfaceC4999v.b bVar) {
        InterfaceC4999v.b bVar2 = abstractC25712M.m32091p() ? null : bVar;
        long jElapsedRealtime = this.f7960a.elapsedRealtime();
        boolean z10 = abstractC25712M.equals(this.f7966g.getCurrentTimeline()) && i10 == this.f7966g.mo4095Z();
        long jM991e0 = 0;
        if (bVar2 == null || !bVar2.m7293b()) {
            if (z10) {
                jM991e0 = this.f7966g.getContentPosition();
            } else if (!abstractC25712M.m32091p()) {
                jM991e0 = C0519d0.m991e0(abstractC25712M.mo3571m(i10, this.f7962c, 0L).f88465m);
            }
        } else if (z10 && this.f7966g.getCurrentAdGroupIndex() == bVar2.f17039b && this.f7966g.getCurrentAdIndexInAdGroup() == bVar2.f17040c) {
            jM991e0 = this.f7966g.getCurrentPosition();
        }
        return new InterfaceC2489b.a(jElapsedRealtime, abstractC25712M, i10, bVar2, jM991e0, this.f7966g.getCurrentTimeline(), this.f7966g.mo4095Z(), this.f7963d.f7972d, this.f7966g.getCurrentPosition(), this.f7966g.getTotalBufferedDuration());
    }

    /* JADX INFO: renamed from: G */
    public final InterfaceC2489b.a m3888G(int i10, InterfaceC4999v.b bVar) {
        this.f7966g.getClass();
        if (bVar != null) {
            return ((AbstractC25712M) this.f7963d.f7971c.get(bVar)) != null ? m3886E(bVar) : m3887F(AbstractC25712M.f88414a, i10, bVar);
        }
        AbstractC25712M currentTimeline = this.f7966g.getCurrentTimeline();
        if (i10 >= currentTimeline.mo3618o()) {
            currentTimeline = AbstractC25712M.f88414a;
        }
        return m3887F(currentTimeline, i10, null);
    }

    /* JADX INFO: renamed from: H */
    public final InterfaceC2489b.a m3889H() {
        return m3886E(this.f7963d.f7974f);
    }

    /* JADX INFO: renamed from: I */
    public final void m3890I(InterfaceC2489b.a aVar, int i10, C0549w.a<InterfaceC2489b> aVar2) {
        this.f7964e.put(i10, aVar);
        this.f7965f.m1055f(i10, aVar2);
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: a */
    public final void mo3891a(C2214e c2214e) {
        InterfaceC2489b.a aVarM3886E = m3886E(this.f7963d.f7973e);
        m3890I(aVarM3886E, 1020, new C1597r(aVarM3886E, c2214e));
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: b */
    public final void mo3892b(String str) {
        InterfaceC2489b.a aVarM3889H = m3889H();
        m3890I(aVarM3889H, 1019, new C1364j(aVarM3889H, str));
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: c */
    public final void mo3893c(C9200c c9200c, Looper looper) {
        C1255m.m2211y(this.f7966g == null || this.f7963d.f7970b.isEmpty());
        c9200c.getClass();
        this.f7966g = c9200c;
        this.f7967h = this.f7960a.createHandler(looper, null);
        C0549w<InterfaceC2489b> c0549w = this.f7965f;
        C2493d c2493d = new C2493d(this, c9200c);
        c0549w.getClass();
        InterfaceC0530j interfaceC0530j = this.f7960a;
        C1255m.m2211y(interfaceC0530j != null);
        this.f7965f = new C0549w<>(c0549w.f1816e, looper, looper.getThread(), interfaceC0530j, c2493d, c0549w.f1821j);
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: d */
    public final void mo3894d(C2473O0 c2473o0) {
        this.f7965f.m1050a(c2473o0);
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: e */
    public final void mo3895e() {
        if (this.f7968i) {
            return;
        }
        InterfaceC2489b.a aVarM3885D = m3885D();
        this.f7968i = true;
        m3890I(aVarM3885D, -1, new C2212d());
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: f */
    public final void mo3896f(String str) {
        m3890I(m3889H(), 1012, new C2458H());
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: g */
    public final void mo3897g(C2214e c2214e) {
        m3890I(m3889H(), 1007, new C0230b());
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: h */
    public final void mo3898h(C25739r c25739r, C2216f c2216f) {
        InterfaceC2489b.a aVarM3889H = m3889H();
        m3890I(aVarM3889H, 1017, new C1939b(aVarM3889H, c25739r, c2216f));
    }

    @Override // p360R3.InterfaceC5003z
    /* JADX INFO: renamed from: i */
    public final void mo3899i(int i10, InterfaceC4999v.b bVar, C4994q c4994q, C4997t c4997t) {
        m3890I(m3888G(i10, bVar), 1002, new C2044B0());
    }

    @Override // p360R3.InterfaceC5003z
    /* JADX INFO: renamed from: j */
    public final void mo3900j(int i10, InterfaceC4999v.b bVar, C4997t c4997t) {
        InterfaceC2489b.a aVarM3888G = m3888G(i10, bVar);
        m3890I(aVarM3888G, 1005, new C1524f(aVarM3888G, c4997t));
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: k */
    public final void mo3901k(C6809l0 c6809l0, InterfaceC4999v.b bVar) {
        C9200c c9200c = this.f7966g;
        c9200c.getClass();
        a aVar = this.f7963d;
        aVar.getClass();
        aVar.f7970b = AbstractC6765E.m9125y(c6809l0);
        if (!c6809l0.isEmpty()) {
            aVar.f7973e = (InterfaceC4999v.b) c6809l0.get(0);
            bVar.getClass();
            aVar.f7974f = bVar;
        }
        if (aVar.f7972d == null) {
            aVar.f7972d = a.m3917b(c9200c, aVar.f7970b, aVar.f7973e, aVar.f7969a);
        }
        aVar.m3920d(c9200c.getCurrentTimeline());
    }

    @Override // p360R3.InterfaceC5003z
    /* JADX INFO: renamed from: l */
    public final void mo3902l(int i10, InterfaceC4999v.b bVar, C4997t c4997t) {
        InterfaceC2489b.a aVarM3888G = m3888G(i10, bVar);
        m3890I(aVarM3888G, 1004, new C2527u(aVarM3888G, c4997t));
    }

    @Override // p360R3.InterfaceC5003z
    /* JADX INFO: renamed from: m */
    public final void mo3903m(int i10, InterfaceC4999v.b bVar, C4994q c4994q, C4997t c4997t) {
        InterfaceC2489b.a aVarM3888G = m3888G(i10, bVar);
        m3890I(aVarM3888G, 1001, new C1938a(aVarM3888G, c4994q, c4997t));
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: n */
    public final void mo3904n(Exception exc) {
        m3890I(m3889H(), 1014, new C2448C());
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: o */
    public final void mo3905o(long j10) {
        InterfaceC2489b.a aVarM3889H = m3889H();
        m3890I(aVarM3889H, 1010, new C2456G(aVarM3889H, j10));
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onAudioAttributesChanged(C25727f c25727f) {
        m3890I(m3889H(), 20, new C2282P());
    }

    @Override // p195J3.InterfaceC2487a
    public final void onAudioDecoderInitialized(String str, long j10, long j11) {
        InterfaceC2489b.a aVarM3889H = m3889H();
        m3890I(aVarM3889H, 1008, new C1362h(aVarM3889H, str, j11, j10));
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onAudioSessionIdChanged(int i10) {
        m3890I(m3889H(), 21, new C1491f());
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onAvailableCommandsChanged(InterfaceC25705F.a aVar) {
        InterfaceC2489b.a aVarM3885D = m3885D();
        m3890I(aVarM3885D, 13, new C2462J(aVarM3885D, aVar));
    }

    @Override // p441V3.InterfaceC7030d.a
    public final void onBandwidthSample(final int i10, final long j10, final long j11) {
        a aVar = this.f7963d;
        final InterfaceC2489b.a aVarM3886E = m3886E(aVar.f7970b.isEmpty() ? null : (InterfaceC4999v.b) C5173M.m7511d(aVar.f7970b));
        m3890I(aVarM3886E, 1006, new C0549w.a(i10, j10, j11) { // from class: J3.D

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f7953b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ long f7954c;

            @Override // p047C3.C0549w.a
            public final void invoke(Object obj) {
                ((InterfaceC2489b) obj).mo3937c(this.f7952a, this.f7953b, this.f7954c);
            }
        });
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onCues(List<C0229a> list) {
        m3890I(m3885D(), 27, new C2495e());
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onDeviceInfoChanged(C25736o c25736o) {
        m3890I(m3885D(), 29, new C2505j());
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onDeviceVolumeChanged(int i10, boolean z10) {
        m3890I(m3885D(), 30, new C0001b());
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
    public final void onDrmKeysLoaded(int i10, InterfaceC4999v.b bVar, C9223v c9223v) {
        InterfaceC2489b.a aVarM3888G = m3888G(i10, bVar);
        m3890I(aVarM3888G, 1023, new C1361g(aVarM3888G, c9223v));
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
    public final void onDrmKeysRestored(int i10, InterfaceC4999v.b bVar) {
        InterfaceC2489b.a aVarM3888G = m3888G(i10, bVar);
        m3890I(aVarM3888G, 1025, new C2511m(aVarM3888G));
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
    public final void onDrmSessionAcquired(int i10, InterfaceC4999v.b bVar, int i11) {
        m3890I(m3888G(i10, bVar), 1022, new C2503i());
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
    public final void onDrmSessionManagerError(int i10, InterfaceC4999v.b bVar, Exception exc) {
        m3890I(m3888G(i10, bVar), 1024, new C2507k());
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
    public final void onDrmSessionReleased(int i10, InterfaceC4999v.b bVar) {
        m3890I(m3888G(i10, bVar), 1027, new C1592m());
    }

    @Override // p195J3.InterfaceC2487a
    public final void onDroppedFrames(int i10, long j10) {
        m3890I(m3886E(this.f7963d.f7973e), 1018, new C2533x());
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onIsLoadingChanged(boolean z10) {
        InterfaceC2489b.a aVarM3885D = m3885D();
        m3890I(aVarM3885D, 3, new C0080f(aVarM3885D, z10));
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onIsPlayingChanged(boolean z10) {
        m3890I(m3885D(), 7, new C1360f());
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onMaxSeekToPreviousPositionChanged(long j10) {
        InterfaceC2489b.a aVarM3885D = m3885D();
        m3890I(aVarM3885D, 18, new C2452E(aVarM3885D, j10));
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onMediaItemTransition(C25744w c25744w, int i10) {
        InterfaceC2489b.a aVarM3885D = m3885D();
        m3890I(aVarM3885D, 1, new C1356b(aVarM3885D, c25744w, i10));
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onMediaMetadataChanged(C25746y c25746y) {
        m3890I(m3885D(), 14, new C2525t());
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onMetadata(C25747z c25747z) {
        InterfaceC2489b.a aVarM3885D = m3885D();
        m3890I(aVarM3885D, 28, new C1359e(aVarM3885D, c25747z));
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPlayWhenReadyChanged(boolean z10, int i10) {
        m3890I(m3885D(), 5, new C0002c());
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPlaybackParametersChanged(C25704E c25704e) {
        InterfaceC2489b.a aVarM3885D = m3885D();
        m3890I(aVarM3885D, 12, new C2491c(aVarM3885D, c25704e));
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPlaybackStateChanged(int i10) {
        m3890I(m3885D(), 4, new C2501h());
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPlaybackSuppressionReasonChanged(int i10) {
        m3890I(m3885D(), 6, new C1363i());
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPlayerError(C25703D c25703d) {
        InterfaceC4999v.b bVar;
        InterfaceC2489b.a aVarM3885D = (!(c25703d instanceof C2226k) || (bVar = ((C2226k) c25703d).f7164L) == null) ? m3885D() : m3886E(bVar);
        m3890I(aVarM3885D, 10, new C2499g(aVarM3885D, c25703d));
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPlayerErrorChanged(C25703D c25703d) {
        InterfaceC4999v.b bVar;
        InterfaceC2489b.a aVarM3885D = (!(c25703d instanceof C2226k) || (bVar = ((C2226k) c25703d).f7164L) == null) ? m3885D() : m3886E(bVar);
        m3890I(aVarM3885D, 10, new C1365k(aVarM3885D, c25703d));
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPlayerStateChanged(boolean z10, int i10) {
        InterfaceC2489b.a aVarM3885D = m3885D();
        m3890I(aVarM3885D, -1, new C1358d(aVarM3885D, z10, i10));
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPlaylistMetadataChanged(C25746y c25746y) {
        InterfaceC2489b.a aVarM3885D = m3885D();
        m3890I(aVarM3885D, 15, new C2444A(aVarM3885D, c25746y));
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPositionDiscontinuity(int i10) {
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onRepeatModeChanged(int i10) {
        m3890I(m3885D(), 8, new C2519q());
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onSeekBackIncrementChanged(long j10) {
        InterfaceC2489b.a aVarM3885D = m3885D();
        m3890I(aVarM3885D, 16, new C1505A(aVarM3885D, j10));
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onSeekForwardIncrementChanged(long j10) {
        m3890I(m3885D(), 17, new C0087m());
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onShuffleModeEnabledChanged(boolean z10) {
        m3890I(m3885D(), 9, new C2523s());
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onSkipSilenceEnabledChanged(boolean z10) {
        InterfaceC2489b.a aVarM3889H = m3889H();
        m3890I(aVarM3889H, 23, new C1513I(aVarM3889H, z10));
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onSurfaceSizeChanged(int i10, int i11) {
        m3890I(m3889H(), 24, new C1893a());
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onTimelineChanged(AbstractC25712M abstractC25712M, int i10) {
        C9200c c9200c = this.f7966g;
        c9200c.getClass();
        a aVar = this.f7963d;
        aVar.f7972d = a.m3917b(c9200c, aVar.f7970b, aVar.f7973e, aVar.f7969a);
        aVar.m3920d(c9200c.getCurrentTimeline());
        InterfaceC2489b.a aVarM3885D = m3885D();
        m3890I(aVarM3885D, 0, new C2491c(aVarM3885D, i10));
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onTrackSelectionParametersChanged(C25715P c25715p) {
        m3890I(m3885D(), 19, new C2535y());
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onTracksChanged(C25716Q c25716q) {
        m3890I(m3885D(), 2, new C0532k());
    }

    @Override // p195J3.InterfaceC2487a
    public final void onVideoDecoderInitialized(String str, long j10, long j11) {
        InterfaceC2489b.a aVarM3889H = m3889H();
        m3890I(aVarM3889H, 1016, new C2084W(aVarM3889H, str, j11, j10));
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onVideoSizeChanged(C25721W c25721w) {
        InterfaceC2489b.a aVarM3889H = m3889H();
        m3890I(aVarM3889H, 25, new C2513n(aVarM3889H, c25721w));
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onVolumeChanged(float f10) {
        m3890I(m3889H(), 22, new C1902c());
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: p */
    public final void mo3906p(C0558f c0558f) {
        InterfaceC2489b.a aVarM3889H = m3889H();
        m3890I(aVarM3889H, 1031, new C2537z(aVarM3889H, c0558f));
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: q */
    public final void mo3907q(Exception exc) {
        InterfaceC2489b.a aVarM3889H = m3889H();
        m3890I(aVarM3889H, 1030, new C1356b(aVarM3889H, exc));
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: r */
    public final void mo3908r(C2214e c2214e) {
        InterfaceC2489b.a aVarM3886E = m3886E(this.f7963d.f7973e);
        m3890I(aVarM3886E, 1013, new C0051f(aVarM3886E, c2214e));
    }

    @Override // p195J3.InterfaceC2487a
    public final void release() {
        InterfaceC0546t interfaceC0546t = this.f7967h;
        interfaceC0546t.getClass();
        interfaceC0546t.post(new RunnableC2517p(this, 0));
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: s */
    public final void mo3909s(long j10, Object obj) {
        InterfaceC2489b.a aVarM3889H = m3889H();
        m3890I(aVarM3889H, 26, new C0081g(aVarM3889H, obj, j10));
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: t */
    public final void mo3910t(int i10) {
        m3890I(m3885D(), 1034, new C2497f());
    }

    @Override // p360R3.InterfaceC5003z
    /* JADX INFO: renamed from: u */
    public final void mo3911u(int i10, InterfaceC4999v.b bVar, C4994q c4994q, C4997t c4997t, IOException iOException, boolean z10) {
        InterfaceC2489b.a aVarM3888G = m3888G(i10, bVar);
        m3890I(aVarM3888G, 1003, new C1601v(aVarM3888G, c4994q, c4997t, iOException, z10));
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: v */
    public final void mo3912v(C0558f c0558f) {
        InterfaceC2489b.a aVarM3889H = m3889H();
        m3890I(aVarM3889H, 1032, new C2460I(aVarM3889H, c0558f));
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: w */
    public final void mo3913w(int i10, long j10) {
        m3890I(m3886E(this.f7963d.f7973e), 1021, new C2316a());
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: x */
    public final void mo3914x(C2214e c2214e) {
        InterfaceC2489b.a aVarM3889H = m3889H();
        m3890I(aVarM3889H, 1015, new C1960w(aVarM3889H, c2214e));
    }

    @Override // p360R3.InterfaceC5003z
    /* JADX INFO: renamed from: y */
    public final void mo3915y(int i10, InterfaceC4999v.b bVar, C4994q c4994q, C4997t c4997t, int i11) {
        InterfaceC2489b.a aVarM3888G = m3888G(i10, bVar);
        m3890I(aVarM3888G, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, new C2529v(aVarM3888G, c4994q, c4997t, i11));
    }

    @Override // p195J3.InterfaceC2487a
    /* JADX INFO: renamed from: z */
    public final void mo3916z(C25739r c25739r, C2216f c2216f) {
        m3890I(m3889H(), 1009, new C2446B());
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPositionDiscontinuity(final InterfaceC25705F.d dVar, final InterfaceC25705F.d dVar2, final int i10) {
        if (i10 == 1) {
            this.f7968i = false;
        }
        C9200c c9200c = this.f7966g;
        c9200c.getClass();
        a aVar = this.f7963d;
        aVar.f7972d = a.m3917b(c9200c, aVar.f7970b, aVar.f7973e, aVar.f7969a);
        final InterfaceC2489b.a aVarM3885D = m3885D();
        m3890I(aVarM3885D, 11, new C0549w.a(aVarM3885D, i10, dVar, dVar2) { // from class: J3.o

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f8060a;

            {
                this.f8060a = i10;
            }

            @Override // p047C3.C0549w.a
            public final void invoke(Object obj) {
                InterfaceC2489b interfaceC2489b = (InterfaceC2489b) obj;
                interfaceC2489b.getClass();
                interfaceC2489b.onPositionDiscontinuity(this.f8060a);
            }
        });
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onCues(C0231c c0231c) {
        m3890I(m3885D(), 27, new C2509l());
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onRenderedFirstFrame() {
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onLoadingChanged(boolean z10) {
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onEvents(InterfaceC25705F interfaceC25705F, InterfaceC25705F.b bVar) {
    }
}

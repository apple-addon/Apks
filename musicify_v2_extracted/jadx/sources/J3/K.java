package J3;

import C3.C0993k;
import C3.C1004w;
import C3.InterfaceC0992j;
import C3.InterfaceC1001t;
import G4.C1138f;
import I3.C1283d;
import I3.C1284e;
import I3.C1285f;
import I3.C1290k;
import R3.C1867q;
import R3.C1869t;
import R3.InterfaceC1871v;
import android.os.Looper;
import android.util.SparseArray;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import p509z3.C7043f;
import p509z3.C7052o;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K implements InterfaceC1326a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0992j f7871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z3.M.b f7872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z3.M.d f7873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f7874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray<InterfaceC1328b.a> f7875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C1004w<InterfaceC1328b> f7876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.media3.exoplayer.c f7877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC1001t f7878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7879i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z3.M.b f7880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Uf.E<InterfaceC1871v.b> f7881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Uf.m0 f7882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public InterfaceC1871v.b f7883d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public InterfaceC1871v.b f7884e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public InterfaceC1871v.b f7885f;

        public a(z3.M.b bVar) {
            this.f7880a = bVar;
            Uf.E.b bVar2 = Uf.E.f22670b;
            this.f7881b = Uf.l0.f22820e;
            this.f7882c = Uf.m0.f22823g;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static InterfaceC1871v.b b(androidx.media3.exoplayer.c cVar, Uf.E e10, InterfaceC1871v.b bVar, z3.M.b bVar2) {
            p509z3.M currentTimeline = cVar.getCurrentTimeline();
            int currentPeriodIndex = cVar.getCurrentPeriodIndex();
            Object objL = currentTimeline.p() ? null : currentTimeline.l(currentPeriodIndex);
            int iB = (cVar.isPlayingAd() || currentTimeline.p()) ? -1 : currentTimeline.f(currentPeriodIndex, bVar2, false).b(C3.d0.N(cVar.getCurrentPosition()) - bVar2.f86508e);
            for (int i10 = 0; i10 < e10.size(); i10++) {
                InterfaceC1871v.b bVar3 = (InterfaceC1871v.b) e10.get(i10);
                if (c(bVar3, objL, cVar.isPlayingAd(), cVar.getCurrentAdGroupIndex(), cVar.getCurrentAdIndexInAdGroup(), iB)) {
                    return bVar3;
                }
            }
            if (e10.isEmpty() && bVar != null && c(bVar, objL, cVar.isPlayingAd(), cVar.getCurrentAdGroupIndex(), cVar.getCurrentAdIndexInAdGroup(), iB)) {
                return bVar;
            }
            return null;
        }

        public static boolean c(InterfaceC1871v.b bVar, Object obj, boolean z10, int i10, int i11, int i12) {
            if (!bVar.f16825a.equals(obj)) {
                return false;
            }
            int i13 = bVar.f16826b;
            if (z10 && i13 == i10 && bVar.f16827c == i11) {
                return true;
            }
            return !z10 && i13 == -1 && bVar.f16829e == i12;
        }

        public final void a(Uf.G.a<InterfaceC1871v.b, p509z3.M> aVar, InterfaceC1871v.b bVar, p509z3.M m10) {
            if (bVar == null) {
                return;
            }
            if (m10.b(bVar.f16825a) != -1) {
                aVar.d(bVar, m10);
                return;
            }
            p509z3.M m11 = (p509z3.M) this.f7882c.get(bVar);
            if (m11 != null) {
                aVar.d(bVar, m11);
            }
        }

        public final void d(p509z3.M m10) {
            Uf.G.a<InterfaceC1871v.b, p509z3.M> aVarA = Uf.G.a();
            if (this.f7881b.isEmpty()) {
                a(aVarA, this.f7884e, m10);
                if (!Objects.equals(this.f7885f, this.f7884e)) {
                    a(aVarA, this.f7885f, m10);
                }
                if (!Objects.equals(this.f7883d, this.f7884e) && !Objects.equals(this.f7883d, this.f7885f)) {
                    a(aVarA, this.f7883d, m10);
                }
            } else {
                for (int i10 = 0; i10 < this.f7881b.size(); i10++) {
                    a(aVarA, this.f7881b.get(i10), m10);
                }
                if (!this.f7881b.contains(this.f7883d)) {
                    a(aVarA, this.f7883d, m10);
                }
            }
            this.f7882c = aVarA.a(true);
        }
    }

    public K(InterfaceC0992j interfaceC0992j) {
        interfaceC0992j.getClass();
        this.f7871a = interfaceC0992j;
        int i10 = C3.d0.f1720a;
        Looper looperMyLooper = Looper.myLooper();
        this.f7876f = new C1004w<>((looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper).getThread());
        z3.M.b bVar = new z3.M.b();
        this.f7872b = bVar;
        this.f7873c = new z3.M.d();
        this.f7874d = new a(bVar);
        this.f7875e = new SparseArray<>();
    }

    @Override // J3.InterfaceC1326a
    public final void A(int i10, int i11, boolean z10) {
        InterfaceC1328b.a aVarH = H();
        I(aVarH, 1033, new A.e(aVarH, i10, i11, z10));
    }

    @Override // J3.InterfaceC1326a
    public final void B(Exception exc) {
        I(H(), 1029, new r());
    }

    @Override // J3.InterfaceC1326a
    public final void C(int i10, long j10, long j11) {
        InterfaceC1328b.a aVarH = H();
        I(aVarH, 1011, new F(aVarH, i10, j10, j11));
    }

    public final InterfaceC1328b.a D() {
        return E(this.f7874d.f7883d);
    }

    public final InterfaceC1328b.a E(InterfaceC1871v.b bVar) {
        this.f7877g.getClass();
        p509z3.M m10 = bVar == null ? null : (p509z3.M) this.f7874d.f7882c.get(bVar);
        if (bVar != null && m10 != null) {
            return F(m10, m10.g(bVar.f16825a, this.f7872b).f86506c, bVar);
        }
        int iZ = this.f7877g.Z();
        p509z3.M currentTimeline = this.f7877g.getCurrentTimeline();
        if (iZ >= currentTimeline.o()) {
            currentTimeline = p509z3.M.f86495a;
        }
        return F(currentTimeline, iZ, null);
    }

    public final InterfaceC1328b.a F(p509z3.M m10, int i10, InterfaceC1871v.b bVar) {
        InterfaceC1871v.b bVar2 = m10.p() ? null : bVar;
        long jElapsedRealtime = this.f7871a.elapsedRealtime();
        boolean z10 = m10.equals(this.f7877g.getCurrentTimeline()) && i10 == this.f7877g.Z();
        long jE0 = 0;
        if (bVar2 == null || !bVar2.b()) {
            if (z10) {
                jE0 = this.f7877g.getContentPosition();
            } else if (!m10.p()) {
                jE0 = C3.d0.e0(m10.m(i10, this.f7873c, 0L).f86543m);
            }
        } else if (z10 && this.f7877g.getCurrentAdGroupIndex() == bVar2.f16826b && this.f7877g.getCurrentAdIndexInAdGroup() == bVar2.f16827c) {
            jE0 = this.f7877g.getCurrentPosition();
        }
        return new InterfaceC1328b.a(jElapsedRealtime, m10, i10, bVar2, jE0, this.f7877g.getCurrentTimeline(), this.f7877g.Z(), this.f7874d.f7883d, this.f7877g.getCurrentPosition(), this.f7877g.getTotalBufferedDuration());
    }

    public final InterfaceC1328b.a G(int i10, InterfaceC1871v.b bVar) {
        this.f7877g.getClass();
        if (bVar != null) {
            return ((p509z3.M) this.f7874d.f7882c.get(bVar)) != null ? E(bVar) : F(p509z3.M.f86495a, i10, bVar);
        }
        p509z3.M currentTimeline = this.f7877g.getCurrentTimeline();
        if (i10 >= currentTimeline.o()) {
            currentTimeline = p509z3.M.f86495a;
        }
        return F(currentTimeline, i10, null);
    }

    public final InterfaceC1328b.a H() {
        return E(this.f7874d.f7885f);
    }

    public final void I(InterfaceC1328b.a aVar, int i10, C1004w.a<InterfaceC1328b> aVar2) {
        this.f7875e.put(i10, aVar);
        this.f7876f.f(i10, aVar2);
    }

    @Override // J3.InterfaceC1326a
    public final void a(C1284e c1284e) {
        InterfaceC1328b.a aVarE = E(this.f7874d.f7884e);
        I(aVarE, 1020, new G8.r(aVarE, c1284e));
    }

    @Override // J3.InterfaceC1326a
    public final void b(String str) {
        InterfaceC1328b.a aVarH = H();
        I(aVarH, 1019, new F9.j(aVarH, str));
    }

    @Override // J3.InterfaceC1326a
    public final void c(androidx.media3.exoplayer.c cVar, Looper looper) {
        F3.m.y(this.f7877g == null || this.f7874d.f7881b.isEmpty());
        cVar.getClass();
        this.f7877g = cVar;
        this.f7878h = this.f7871a.createHandler(looper, null);
        C1004w<InterfaceC1328b> c1004w = this.f7876f;
        C1332d c1332d = new C1332d(this, cVar);
        c1004w.getClass();
        InterfaceC0992j interfaceC0992j = this.f7871a;
        F3.m.y(interfaceC0992j != null);
        this.f7876f = new C1004w<>(c1004w.f1822e, looper, looper.getThread(), interfaceC0992j, c1332d, c1004w.f1827j);
    }

    @Override // J3.InterfaceC1326a
    public final void d(O0 o10) {
        this.f7876f.a(o10);
    }

    @Override // J3.InterfaceC1326a
    public final void e() {
        if (this.f7879i) {
            return;
        }
        InterfaceC1328b.a aVarD = D();
        this.f7879i = true;
        I(aVarD, -1, new C1283d());
    }

    @Override // J3.InterfaceC1326a
    public final void f(String str) {
        I(H(), 1012, new H());
    }

    @Override // J3.InterfaceC1326a
    public final void g(C1284e c1284e) {
        I(H(), 1007, new B3.b());
    }

    @Override // J3.InterfaceC1326a
    public final void h(p509z3.r rVar, C1285f c1285f) {
        InterfaceC1328b.a aVarH = H();
        I(aVarH, 1017, new Hd.b(aVarH, rVar, c1285f));
    }

    @Override // R3.z
    public final void i(int i10, InterfaceC1871v.b bVar, C1867q c1867q, C1869t c1869t) {
        I(G(i10, bVar), 1002, new I.B0());
    }

    @Override // R3.z
    public final void j(int i10, InterfaceC1871v.b bVar, C1869t c1869t) {
        InterfaceC1328b.a aVarG = G(i10, bVar);
        I(aVarG, 1005, new C1138f(aVarG, c1869t));
    }

    @Override // J3.InterfaceC1326a
    public final void k(Uf.l0 l0Var, InterfaceC1871v.b bVar) {
        androidx.media3.exoplayer.c cVar = this.f7877g;
        cVar.getClass();
        a aVar = this.f7874d;
        aVar.getClass();
        aVar.f7881b = Uf.E.y(l0Var);
        if (!l0Var.isEmpty()) {
            aVar.f7884e = (InterfaceC1871v.b) l0Var.get(0);
            bVar.getClass();
            aVar.f7885f = bVar;
        }
        if (aVar.f7883d == null) {
            aVar.f7883d = a.b(cVar, aVar.f7881b, aVar.f7884e, aVar.f7880a);
        }
        aVar.d(cVar.getCurrentTimeline());
    }

    @Override // R3.z
    public final void l(int i10, InterfaceC1871v.b bVar, C1869t c1869t) {
        InterfaceC1328b.a aVarG = G(i10, bVar);
        I(aVarG, 1004, new C1363u(aVarG, c1869t));
    }

    @Override // R3.z
    public final void m(int i10, InterfaceC1871v.b bVar, C1867q c1867q, C1869t c1869t) {
        InterfaceC1328b.a aVarG = G(i10, bVar);
        I(aVarG, 1001, new Hd.a(aVarG, c1867q, c1869t));
    }

    @Override // J3.InterfaceC1326a
    public final void n(Exception exc) {
        I(H(), 1014, new C());
    }

    @Override // J3.InterfaceC1326a
    public final void o(long j10) {
        InterfaceC1328b.a aVarH = H();
        I(aVarH, 1010, new G(aVarH, j10));
    }

    @Override // z3.F.c
    public final void onAudioAttributesChanged(C7043f c7043f) {
        I(H(), 20, new I6.P());
    }

    @Override // J3.InterfaceC1326a
    public final void onAudioDecoderInitialized(String str, long j10, long j11) {
        InterfaceC1328b.a aVarH = H();
        I(aVarH, 1008, new F9.h(aVarH, str, j11, j10));
    }

    @Override // z3.F.c
    public final void onAudioSessionIdChanged(int i10) {
        I(H(), 21, new G3.f());
    }

    @Override // z3.F.c
    public final void onAvailableCommandsChanged(z3.F.a aVar) {
        InterfaceC1328b.a aVarD = D();
        I(aVarD, 13, new J(aVarD, aVar));
    }

    @Override // V3.d.a
    public final void onBandwidthSample(final int i10, final long j10, final long j11) {
        a aVar = this.f7874d;
        final InterfaceC1328b.a aVarE = E(aVar.f7881b.isEmpty() ? null : (InterfaceC1871v.b) Re.M.d(aVar.f7881b));
        I(aVarE, 1006, new C1004w.a(i10, j10, j11) { // from class: J3.D

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f7864b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ long f7865c;

            @Override // C3.C1004w.a
            public final void invoke(Object obj) {
                ((InterfaceC1328b) obj).c(this.f7863a, this.f7864b, this.f7865c);
            }
        });
    }

    @Override // z3.F.c
    public final void onCues(List<B3.a> list) {
        I(D(), 27, new C1334e());
    }

    @Override // z3.F.c
    public final void onDeviceInfoChanged(C7052o c7052o) {
        I(D(), 29, new C1344j());
    }

    @Override // z3.F.c
    public final void onDeviceVolumeChanged(int i10, boolean z10) {
        I(D(), 30, new A.b());
    }

    @Override // androidx.media3.exoplayer.drm.j
    public final void onDrmKeysLoaded(int i10, InterfaceC1871v.b bVar, androidx.media3.exoplayer.drm.v vVar) {
        InterfaceC1328b.a aVarG = G(i10, bVar);
        I(aVarG, 1023, new F9.g(aVarG, vVar));
    }

    @Override // androidx.media3.exoplayer.drm.j
    public final void onDrmKeysRestored(int i10, InterfaceC1871v.b bVar) {
        InterfaceC1328b.a aVarG = G(i10, bVar);
        I(aVarG, 1025, new C1350m(aVarG));
    }

    @Override // androidx.media3.exoplayer.drm.j
    public final void onDrmSessionAcquired(int i10, InterfaceC1871v.b bVar, int i11) {
        I(G(i10, bVar), 1022, new C1342i());
    }

    @Override // androidx.media3.exoplayer.drm.j
    public final void onDrmSessionManagerError(int i10, InterfaceC1871v.b bVar, Exception exc) {
        I(G(i10, bVar), 1024, new C1346k());
    }

    @Override // androidx.media3.exoplayer.drm.j
    public final void onDrmSessionReleased(int i10, InterfaceC1871v.b bVar) {
        I(G(i10, bVar), 1027, new G8.m());
    }

    @Override // J3.InterfaceC1326a
    public final void onDroppedFrames(int i10, long j10) {
        I(E(this.f7874d.f7884e), 1018, new C1366x());
    }

    @Override // z3.F.c
    public final void onIsLoadingChanged(boolean z10) {
        InterfaceC1328b.a aVarD = D();
        I(aVarD, 3, new A6.f(aVarD, z10));
    }

    @Override // z3.F.c
    public final void onIsPlayingChanged(boolean z10) {
        I(D(), 7, new F9.f());
    }

    @Override // z3.F.c
    public final void onMaxSeekToPreviousPositionChanged(long j10) {
        InterfaceC1328b.a aVarD = D();
        I(aVarD, 18, new E(aVarD, j10));
    }

    @Override // z3.F.c
    public final void onMediaItemTransition(C7059w c7059w, int i10) {
        InterfaceC1328b.a aVarD = D();
        I(aVarD, 1, new F9.b(aVarD, c7059w, i10));
    }

    @Override // z3.F.c
    public final void onMediaMetadataChanged(p509z3.y yVar) {
        I(D(), 14, new C1362t());
    }

    @Override // z3.F.c
    public final void onMetadata(p509z3.z zVar) {
        InterfaceC1328b.a aVarD = D();
        I(aVarD, 28, new F9.e(aVarD, zVar));
    }

    @Override // z3.F.c
    public final void onPlayWhenReadyChanged(boolean z10, int i10) {
        I(D(), 5, new A.c());
    }

    @Override // z3.F.c
    public final void onPlaybackParametersChanged(p509z3.E e10) {
        InterfaceC1328b.a aVarD = D();
        I(aVarD, 12, new C1330c(aVarD, e10));
    }

    @Override // z3.F.c
    public final void onPlaybackStateChanged(int i10) {
        I(D(), 4, new C1340h());
    }

    @Override // z3.F.c
    public final void onPlaybackSuppressionReasonChanged(int i10) {
        I(D(), 6, new F9.i());
    }

    @Override // z3.F.c
    public final void onPlayerError(p509z3.D d10) {
        InterfaceC1871v.b bVar;
        InterfaceC1328b.a aVarD = (!(d10 instanceof C1290k) || (bVar = ((C1290k) d10).f7093L) == null) ? D() : E(bVar);
        I(aVarD, 10, new C1338g(aVarD, d10));
    }

    @Override // z3.F.c
    public final void onPlayerErrorChanged(p509z3.D d10) {
        InterfaceC1871v.b bVar;
        InterfaceC1328b.a aVarD = (!(d10 instanceof C1290k) || (bVar = ((C1290k) d10).f7093L) == null) ? D() : E(bVar);
        I(aVarD, 10, new F9.k(aVarD, d10));
    }

    @Override // z3.F.c
    public final void onPlayerStateChanged(boolean z10, int i10) {
        InterfaceC1328b.a aVarD = D();
        I(aVarD, -1, new F9.d(aVarD, z10, i10));
    }

    @Override // z3.F.c
    public final void onPlaylistMetadataChanged(p509z3.y yVar) {
        InterfaceC1328b.a aVarD = D();
        I(aVarD, 15, new A(aVarD, yVar));
    }

    @Override // z3.F.c
    public final void onPositionDiscontinuity(int i10) {
    }

    @Override // z3.F.c
    public final void onRepeatModeChanged(int i10) {
        I(D(), 8, new C1358q());
    }

    @Override // z3.F.c
    public final void onSeekBackIncrementChanged(long j10) {
        InterfaceC1328b.a aVarD = D();
        I(aVarD, 16, new G4.A(aVarD, j10));
    }

    @Override // z3.F.c
    public final void onSeekForwardIncrementChanged(long j10) {
        I(D(), 17, new A6.m());
    }

    @Override // z3.F.c
    public final void onShuffleModeEnabledChanged(boolean z10) {
        I(D(), 9, new C1361s());
    }

    @Override // z3.F.c
    public final void onSkipSilenceEnabledChanged(boolean z10) {
        InterfaceC1328b.a aVarH = H();
        I(aVarH, 23, new G4.I(aVarH, z10));
    }

    @Override // z3.F.c
    public final void onSurfaceSizeChanged(int i10, int i11) {
        I(H(), 24, new H4.a());
    }

    @Override // z3.F.c
    public final void onTimelineChanged(p509z3.M m10, int i10) {
        androidx.media3.exoplayer.c cVar = this.f7877g;
        cVar.getClass();
        a aVar = this.f7874d;
        aVar.f7883d = a.b(cVar, aVar.f7881b, aVar.f7884e, aVar.f7880a);
        aVar.d(cVar.getCurrentTimeline());
        InterfaceC1328b.a aVarD = D();
        I(aVarD, 0, new C1330c(aVarD, i10));
    }

    @Override // z3.F.c
    public final void onTrackSelectionParametersChanged(p509z3.P p8) {
        I(D(), 19, new C1367y());
    }

    @Override // z3.F.c
    public final void onTracksChanged(p509z3.Q q2) {
        I(D(), 2, new C0993k());
    }

    @Override // J3.InterfaceC1326a
    public final void onVideoDecoderInitialized(String str, long j10, long j11) {
        InterfaceC1328b.a aVarH = H();
        I(aVarH, 1016, new I.W(aVarH, str, j11, j10));
    }

    @Override // z3.F.c
    public final void onVideoSizeChanged(p509z3.W w) {
        InterfaceC1328b.a aVarH = H();
        I(aVarH, 25, new C1352n(aVarH, w));
    }

    @Override // z3.F.c
    public final void onVolumeChanged(float f10) {
        I(H(), 22, new H6.c());
    }

    @Override // J3.InterfaceC1326a
    public final void p(C4.f fVar) {
        InterfaceC1328b.a aVarH = H();
        I(aVarH, 1031, new C1368z(aVarH, fVar));
    }

    @Override // J3.InterfaceC1326a
    public final void q(Exception exc) {
        InterfaceC1328b.a aVarH = H();
        I(aVarH, 1030, new F9.b(aVarH, exc));
    }

    @Override // J3.InterfaceC1326a
    public final void r(C1284e c1284e) {
        InterfaceC1328b.a aVarE = E(this.f7874d.f7884e);
        I(aVarE, 1013, new A3.f(aVarE, c1284e));
    }

    @Override // J3.InterfaceC1326a
    public final void release() {
        InterfaceC1001t interfaceC1001t = this.f7878h;
        interfaceC1001t.getClass();
        interfaceC1001t.post(new RunnableC1356p(this, 0));
    }

    @Override // J3.InterfaceC1326a
    public final void s(long j10, Object obj) {
        InterfaceC1328b.a aVarH = H();
        I(aVarH, 26, new A6.g(aVarH, obj, j10));
    }

    @Override // J3.InterfaceC1326a
    public final void t(int i10) {
        I(D(), 1034, new C1336f());
    }

    @Override // R3.z
    public final void u(int i10, InterfaceC1871v.b bVar, C1867q c1867q, C1869t c1869t, IOException iOException, boolean z10) {
        InterfaceC1328b.a aVarG = G(i10, bVar);
        I(aVarG, 1003, new G8.v(aVarG, c1867q, c1869t, iOException, z10));
    }

    @Override // J3.InterfaceC1326a
    public final void v(C4.f fVar) {
        InterfaceC1328b.a aVarH = H();
        I(aVarH, 1032, new I(aVarH, fVar));
    }

    @Override // J3.InterfaceC1326a
    public final void w(int i10, long j10) {
        I(E(this.f7874d.f7884e), 1021, new I8.a());
    }

    @Override // J3.InterfaceC1326a
    public final void x(C1284e c1284e) {
        InterfaceC1328b.a aVarH = H();
        I(aVarH, 1015, new Hd.w(aVarH, c1284e));
    }

    @Override // R3.z
    public final void y(int i10, InterfaceC1871v.b bVar, C1867q c1867q, C1869t c1869t, int i11) {
        InterfaceC1328b.a aVarG = G(i10, bVar);
        I(aVarG, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, new C1364v(aVarG, c1867q, c1869t, i11));
    }

    @Override // J3.InterfaceC1326a
    public final void z(p509z3.r rVar, C1285f c1285f) {
        I(H(), 1009, new B());
    }

    @Override // z3.F.c
    public final void onPositionDiscontinuity(final z3.F.d dVar, final z3.F.d dVar2, final int i10) {
        if (i10 == 1) {
            this.f7879i = false;
        }
        androidx.media3.exoplayer.c cVar = this.f7877g;
        cVar.getClass();
        a aVar = this.f7874d;
        aVar.f7883d = a.b(cVar, aVar.f7881b, aVar.f7884e, aVar.f7880a);
        final InterfaceC1328b.a aVarD = D();
        I(aVarD, 11, new C1004w.a(aVarD, i10, dVar, dVar2) { // from class: J3.o

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f7969a;

            {
                this.f7969a = i10;
            }

            @Override // C3.C1004w.a
            public final void invoke(Object obj) {
                InterfaceC1328b interfaceC1328b = (InterfaceC1328b) obj;
                interfaceC1328b.getClass();
                interfaceC1328b.onPositionDiscontinuity(this.f7969a);
            }
        });
    }

    @Override // z3.F.c
    public final void onCues(B3.c cVar) {
        I(D(), 27, new C1348l());
    }

    @Override // z3.F.c
    public final void onRenderedFirstFrame() {
    }

    @Override // z3.F.c
    public final void onLoadingChanged(boolean z10) {
    }

    @Override // z3.F.c
    public final void onEvents(p509z3.F f10, z3.F.b bVar) {
    }
}

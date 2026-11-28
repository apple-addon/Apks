package androidx.media3.exoplayer.hls;

import C3.C1005x;
import C3.d0;
import F3.C;
import F3.f;
import F3.n;
import F9.g;
import J3.R0;
import L3.c;
import L3.d;
import L3.m;
import M3.a;
import M3.b;
import M3.i;
import R3.AbstractC1851a;
import R3.InterfaceC1870u;
import R3.InterfaceC1871v;
import R3.M;
import R3.z;
import Uf.E;
import V3.h;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.media3.exoplayer.drm.j;
import androidx.media3.exoplayer.drm.k;
import com.apple.android.music.library3.W;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p450w4.e;
import p509z3.B;
import p509z3.C7051n;
import p509z3.C7059w;
import p509z3.I;
import p509z3.x;
import p509z3.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class HlsMediaSource extends AbstractC1851a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f32029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f32030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final W f32031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k f32032k;
    public final h l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f32033m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f32034n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f32035o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b f32036p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f32037q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f32038r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C7059w.f f32039s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C f32040t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C7059w f32041u;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Factory implements InterfaceC1871v.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f32042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d f32043b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e f32044c;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final androidx.media3.exoplayer.drm.d f32050i = new androidx.media3.exoplayer.drm.d();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final a f32047f = new a();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final g f32048g = b.f11978V;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final h f32051j = new h(-1);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final W f32049h = new W();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f32053m = 1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final long f32054n = com.google.android.exoplayer2.C.TIME_UNSET;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f32052k = true;
        public boolean l = true;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f32046e = 3;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f32045d = true;

        public Factory(f.a aVar) {
            this.f32042a = new c(aVar);
        }

        @Override // R3.InterfaceC1871v.a
        public final void a(e eVar) {
            this.f32044c = eVar;
        }

        @Override // R3.InterfaceC1871v.a
        public final InterfaceC1871v b(C7059w c7059w) {
            c7059w.f86990b.getClass();
            if (this.f32043b == null) {
                d dVar = new d();
                dVar.f11392a = new e();
                dVar.f11394c = 3;
                this.f32043b = dVar;
            }
            e eVar = this.f32044c;
            if (eVar != null) {
                this.f32043b.f11392a = eVar;
            }
            d dVar2 = this.f32043b;
            dVar2.f11393b = this.f32045d;
            dVar2.f11394c = this.f32046e;
            a aVar = this.f32047f;
            List<I> list = c7059w.f86990b.f87086e;
            i cVar = aVar;
            if (!list.isEmpty()) {
                cVar = new M3.c(aVar, list);
            }
            k kVar = this.f32050i.get(c7059w);
            h hVar = this.f32051j;
            this.f32048g.getClass();
            c cVar2 = this.f32042a;
            return new HlsMediaSource(c7059w, cVar2, dVar2, this.f32049h, kVar, hVar, new b(cVar2, hVar, cVar), this.f32054n, this.f32052k, this.l, this.f32053m);
        }

        @Override // R3.InterfaceC1871v.a
        @Deprecated
        public final void c(boolean z10) {
            this.f32045d = z10;
        }

        @Override // R3.InterfaceC1871v.a
        public final void d() {
            this.l = false;
        }

        @Override // R3.InterfaceC1871v.a
        public final void e(int i10) {
            this.f32046e = i10;
        }
    }

    static {
        x.a("media3.exoplayer.hls");
    }

    public HlsMediaSource() {
        throw null;
    }

    public HlsMediaSource(C7059w c7059w, c cVar, d dVar, W w, k kVar, h hVar, b bVar, long j10, boolean z10, boolean z11, int i10) {
        this.f32041u = c7059w;
        this.f32039s = c7059w.f86991c;
        this.f32030i = cVar;
        this.f32029h = dVar;
        this.f32031j = w;
        this.f32032k = kVar;
        this.l = hVar;
        this.f32036p = bVar;
        this.f32037q = j10;
        this.f32033m = z10;
        this.f32034n = z11;
        this.f32035o = i10;
        this.f32038r = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static M3.d.c u(E e10, long j10) {
        M3.d.c cVar = null;
        for (int i10 = 0; i10 < e10.size(); i10++) {
            M3.d.c cVar2 = (M3.d.c) e10.get(i10);
            long j11 = cVar2.f12088e;
            if (j11 > j10 || !cVar2.f12077x) {
                if (j11 > j10) {
                    break;
                }
            } else {
                cVar = cVar2;
            }
        }
        return cVar;
    }

    @Override // R3.InterfaceC1871v
    public final synchronized C7059w b() {
        return this.f32041u;
    }

    @Override // R3.InterfaceC1871v
    public final boolean g(C7059w c7059w) {
        C7059w c7059wB = b();
        C7059w.g gVar = c7059wB.f86990b;
        gVar.getClass();
        C7059w.g gVar2 = c7059w.f86990b;
        return gVar2 != null && gVar2.f87082a.equals(gVar.f87082a) && gVar2.f87086e.equals(gVar.f87086e) && Objects.equals(gVar2.f87084c, gVar.f87084c) && c7059wB.f86991c.equals(c7059w.f86991c);
    }

    @Override // R3.InterfaceC1871v
    public final InterfaceC1870u h(InterfaceC1871v.b bVar, V3.b bVar2, long j10) {
        z.a aVar = new z.a(this.f16703c.f16844c, 0, bVar);
        j.a aVar2 = new j.a(this.f16704d.f31943c, 0, bVar);
        C c10 = this.f32040t;
        R0 r10 = this.f16707g;
        r10.getClass();
        return new L3.i(this.f32029h, this.f32036p, this.f32030i, c10, this.f32032k, aVar2, this.l, aVar, bVar2, this.f32031j, this.f32033m, this.f32034n, this.f32035o, r10);
    }

    @Override // R3.InterfaceC1871v
    public final synchronized void i(C7059w c7059w) {
        this.f32041u = c7059w;
    }

    @Override // R3.InterfaceC1871v
    public final void j(InterfaceC1870u interfaceC1870u) {
        L3.i iVar = (L3.i) interfaceC1870u;
        iVar.f11464b.f11989e.remove(iVar);
        for (m mVar : iVar.f11458W) {
            if (mVar.f11509g0) {
                for (m.b bVar : mVar.f11494Y) {
                    bVar.j();
                    androidx.media3.exoplayer.drm.f fVar = bVar.f16618h;
                    if (fVar != null) {
                        fVar.d(bVar.f16615e);
                        bVar.f16618h = null;
                        bVar.f16617g = null;
                    }
                }
            }
            L3.f fVar2 = mVar.f11502d;
            fVar2.f11401g.b(fVar2.f11399e[fVar2.f11411r.getSelectedIndexInTrackGroup()].c());
            fVar2.f11407n = null;
            mVar.l.c(mVar);
            mVar.f11490U.removeCallbacksAndMessages(null);
            mVar.f11516k0 = true;
            mVar.f11491V.clear();
        }
        iVar.f11465b0 = false;
        iVar.f11455T = null;
    }

    @Override // R3.InterfaceC1871v
    public final void maybeThrowSourceInfoRefreshError() throws IOException {
        IOException iOException;
        b bVar = this.f32036p;
        V3.j jVar = bVar.f11991g;
        if (jVar != null) {
            IOException iOException2 = jVar.f23422c;
            if (iOException2 != null) {
                throw iOException2;
            }
            V3.j.c<? extends V3.j.d> cVar = jVar.f23421b;
            if (cVar != null && (iOException = cVar.f23429e) != null && cVar.f23430f > cVar.f23425a) {
                throw iOException;
            }
        }
        B b10 = bVar.l;
        if (b10 != null) {
            throw b10;
        }
        Uri uri = bVar.f11981M;
        if (uri != null) {
            bVar.p(uri);
        }
    }

    @Override // R3.AbstractC1851a
    public final void r(C c10) {
        this.f32040t = c10;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        R0 r10 = this.f16707g;
        r10.getClass();
        k kVar = this.f32032k;
        kVar.d(looperMyLooper, r10);
        kVar.prepare();
        z.a aVar = new z.a(this.f16703c.f16844c, 0, null);
        C7059w.g gVar = b().f86990b;
        gVar.getClass();
        b bVar = this.f32036p;
        bVar.getClass();
        bVar.f11992h = d0.p(null);
        bVar.f11990f = aVar;
        bVar.f11993j = this;
        Map map = Collections.EMPTY_MAP;
        Uri uri = gVar.f87082a;
        F3.m.u(uri, "The uri must be set.");
        V3.k kVar2 = new V3.k(bVar.f11985a.f11390a.createDataSource(), new n(uri, 1, null, 0L, 0L, -1L, null, 1, map), bVar.f11986b.createPlaylistParser());
        F3.m.y(bVar.f11991g == null);
        V3.j jVar = new V3.j("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        bVar.f11991g = jVar;
        jVar.d(kVar2, bVar, bVar.f11987c.getMinimumLoadableRetryCount(kVar2.f23438c));
    }

    @Override // R3.AbstractC1851a
    public final void t() {
        b bVar = this.f32036p;
        bVar.f11981M = null;
        bVar.f11982Q = null;
        bVar.f11994k = null;
        bVar.f11995x = null;
        bVar.f11996y = null;
        bVar.f11979H = null;
        bVar.f11980L = null;
        bVar.l = null;
        bVar.f11984U = com.google.android.exoplayer2.C.TIME_UNSET;
        bVar.f11991g.c(null);
        bVar.f11991g = null;
        HashMap<Uri, b.c> map = bVar.f11988d;
        Iterator<b.c> it = map.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = it.next().f12011b.values().iterator();
            while (it2.hasNext()) {
                ((b.C0112b) it2.next()).f12000c.c(null);
            }
        }
        bVar.f11992h.removeCallbacksAndMessages(null);
        bVar.f11992h = null;
        map.clear();
        this.f32032k.release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v(M3.d dVar) {
        int i10;
        M m10;
        boolean z10;
        long j10;
        long jN;
        boolean z11 = dVar.f12026p;
        long j11 = dVar.f12019h;
        long jE0 = z11 ? d0.e0(j11) : com.google.android.exoplayer2.C.TIME_UNSET;
        int i11 = dVar.f12015d;
        long j12 = (i11 == 2 || i11 == 1) ? jE0 : com.google.android.exoplayer2.C.TIME_UNSET;
        b bVar = this.f32036p;
        M3.f fVar = bVar.f11994k;
        fVar.getClass();
        Bd.c cVar = new Bd.c(2);
        boolean z12 = bVar.f11983T;
        long j13 = dVar.f12031u;
        long j14 = 0;
        E<C7051n> e10 = dVar.f12033x;
        E e11 = dVar.f12028r;
        boolean z13 = dVar.f12018g;
        long j15 = dVar.f12016e;
        if (z12) {
            long j16 = j11 - bVar.f11984U;
            boolean z14 = dVar.f12025o;
            long j17 = z14 ? j16 + j13 : -9223372036854775807L;
            long jN2 = z11 ? d0.N(d0.z(this.f32037q)) - (j11 + j13) : 0L;
            long j18 = this.f32039s.f87065a;
            M3.d.g gVar = dVar.f12032v;
            if (j18 != com.google.android.exoplayer2.C.TIME_UNSET) {
                jN = d0.N(j18);
                z10 = z13;
            } else {
                if (j15 != com.google.android.exoplayer2.C.TIME_UNSET) {
                    z10 = z13;
                    j10 = j13 - j15;
                } else {
                    z10 = z13;
                    long j19 = gVar.f12097d;
                    if (j19 == com.google.android.exoplayer2.C.TIME_UNSET || dVar.f12024n == com.google.android.exoplayer2.C.TIME_UNSET) {
                        j10 = gVar.f12096c;
                        if (j10 == com.google.android.exoplayer2.C.TIME_UNSET) {
                            j10 = dVar.f12023m * 3;
                        }
                    } else {
                        j10 = j19;
                    }
                }
                jN = j10 + jN2;
            }
            long j20 = j13 + jN2;
            long jK = d0.k(jN, jN2, j20);
            C7059w.f fVar2 = b().f86991c;
            boolean z15 = fVar2.f87068d == -3.4028235E38f && fVar2.f87069e == -3.4028235E38f && gVar.f12096c == com.google.android.exoplayer2.C.TIME_UNSET && gVar.f12097d == com.google.android.exoplayer2.C.TIME_UNSET;
            C7059w.f.a aVarA = this.f32039s.a();
            boolean z16 = z15;
            aVarA.f87070a = d0.e0(jK);
            aVarA.f87073d = z16 ? 1.0f : this.f32039s.f87068d;
            aVarA.f87074e = z16 ? 1.0f : this.f32039s.f87069e;
            this.f32039s = new C7059w.f(aVarA);
            C7059w c7059w = this.f32041u;
            if (c7059w == null) {
                C1005x.b("updateLiveConfiguration() ERROR invalid mediaItem");
            } else {
                y yVar = c7059w.f86992d;
                if (yVar == null) {
                    C1005x.b("updateLiveConfiguration() ERROR invalid mediaMetadata");
                } else {
                    Bundle bundle = yVar.f87167J;
                    if (bundle == null) {
                        C1005x.b("updateLiveConfiguration() ERROR invalid extras");
                    } else {
                        bundle.putLong("targetLiveOffset", d0.e0(jK));
                    }
                }
            }
            long jN3 = j15 != com.google.android.exoplayer2.C.TIME_UNSET ? j15 : j20 - d0.N(this.f32039s.f87065a);
            if (z10) {
                j14 = jN3;
            } else {
                M3.d.c cVarU = u(dVar.f12029s, jN3);
                if (cVarU != null) {
                    jN3 = cVarU.f12088e;
                } else if (!e11.isEmpty()) {
                    M3.d.e eVar = (M3.d.e) e11.get(d0.d(e11, Long.valueOf(jN3), true));
                    M3.d.c cVarU2 = u(eVar.f12083y, jN3);
                    jN3 = cVarU2 != null ? cVarU2.f12088e : eVar.f12088e;
                }
                j14 = jN3;
            }
            i10 = 0;
            if (this.f32038r) {
                this.f32038r = false;
                long j21 = fVar.f12110o;
                if (j21 != com.google.android.exoplayer2.C.TIME_UNSET) {
                    j14 = j21;
                }
            }
            m10 = new M(j12, jE0, j17, dVar.f12031u, j16, j14, true, !z14, i11 == 2 && dVar.f12017f, cVar, b(), this.f32039s, E.y(e10));
        } else {
            i10 = 0;
            if (j15 != com.google.android.exoplayer2.C.TIME_UNSET && !e11.isEmpty()) {
                j14 = (z13 || j15 == j13) ? j15 : ((M3.d.e) e11.get(d0.d(e11, Long.valueOf(j15), true))).f12088e;
            }
            C7059w c7059wB = b();
            E eY = E.y(e10);
            long j22 = dVar.f12031u;
            m10 = new M(j12, jE0, j22, j22, 0L, j14, true, false, true, cVar, c7059wB, null, eY);
        }
        C1005x.b("onPrimaryPlaylistRefreshed() refreshing playlist...");
        C7059w c7059w2 = this.f32041u;
        if (c7059w2 == null) {
            C1005x.b("addSessionDataToMediaItem() ERROR invalid mediaItem");
        } else {
            y yVar2 = c7059w2.f86992d;
            if (yVar2 == null) {
                C1005x.b("addSessionDataToMediaItem() ERROR invalid mediaMetadata");
            } else {
                Bundle bundle2 = yVar2.f87167J;
                if (bundle2 == null) {
                    C1005x.b("addSessionDataToMediaItem() ERROR invalid extras");
                } else {
                    List<M3.f.b> list = fVar.f12109n;
                    if (list == null || list.isEmpty()) {
                        C1005x.b("addSessionDataToMediaItem() ERROR invalid sessionData from MVP");
                    } else {
                        C1005x.b("addSessionDataToMediaItem() numOfElements: " + list.size());
                        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
                        int i12 = i10;
                        for (M3.f.b bVar2 : list) {
                            Bundle bundle3 = new Bundle();
                            bundle3.putString("data-id", bVar2.f12115a);
                            bundle3.putString("language", bVar2.f12117c);
                            bundle3.putString("uri", bVar2.f12118d);
                            bundle3.putString("value", bVar2.f12116b);
                            sparseArray.append(i12, bundle3);
                            i12++;
                        }
                        bundle2.putSparseParcelableArray("session-data", sparseArray);
                    }
                }
            }
        }
        s(m10);
    }
}

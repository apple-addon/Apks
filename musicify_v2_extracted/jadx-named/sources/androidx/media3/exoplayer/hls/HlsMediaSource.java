package androidx.media3.exoplayer.hls;

import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.media3.exoplayer.drm.C9205d;
import androidx.media3.exoplayer.drm.InterfaceC9207f;
import androidx.media3.exoplayer.drm.InterfaceC9211j;
import androidx.media3.exoplayer.drm.InterfaceC9212k;
import com.apple.android.music.library3.C12957W;
import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p035Bd.C0354c;
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1255m;
import p112F3.C1256n;
import p112F3.InterfaceC1241C;
import p112F3.InterfaceC1248f;
import p118F9.C1361g;
import p195J3.C2478R0;
import p237L3.C3444c;
import p237L3.C3445d;
import p237L3.C3447f;
import p237L3.C3450i;
import p237L3.C3454m;
import p256M3.C3599a;
import p256M3.C3600b;
import p256M3.C3601c;
import p256M3.C3602d;
import p256M3.C3604f;
import p256M3.InterfaceC3607i;
import p360R3.AbstractC4978a;
import p360R3.C4969M;
import p360R3.InterfaceC4998u;
import p360R3.InterfaceC4999v;
import p360R3.InterfaceC5003z;
import p434Uf.AbstractC6765E;
import p441V3.C7034h;
import p441V3.C7036j;
import p441V3.C7037k;
import p441V3.InterfaceC7028b;
import p924w4.C24299e;
import p987z3.C25701B;
import p987z3.C25708I;
import p987z3.C25735n;
import p987z3.C25744w;
import p987z3.C25745x;
import p987z3.C25746y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class HlsMediaSource extends AbstractC4978a {

    /* JADX INFO: renamed from: h */
    public final C3445d f32507h;

    /* JADX INFO: renamed from: i */
    public final C3444c f32508i;

    /* JADX INFO: renamed from: j */
    public final C12957W f32509j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC9212k f32510k;

    /* JADX INFO: renamed from: l */
    public final C7034h f32511l;

    /* JADX INFO: renamed from: m */
    public final boolean f32512m;

    /* JADX INFO: renamed from: n */
    public final boolean f32513n;

    /* JADX INFO: renamed from: o */
    public final int f32514o;

    /* JADX INFO: renamed from: p */
    public final C3600b f32515p;

    /* JADX INFO: renamed from: q */
    public final long f32516q;

    /* JADX INFO: renamed from: r */
    public boolean f32517r;

    /* JADX INFO: renamed from: s */
    public C25744w.f f32518s;

    /* JADX INFO: renamed from: t */
    public InterfaceC1241C f32519t;

    /* JADX INFO: renamed from: u */
    public C25744w f32520u;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Factory implements InterfaceC4999v.a {

        /* JADX INFO: renamed from: a */
        public final C3444c f32521a;

        /* JADX INFO: renamed from: b */
        public C3445d f32522b;

        /* JADX INFO: renamed from: c */
        public C24299e f32523c;

        /* JADX INFO: renamed from: i */
        public final C9205d f32529i = new C9205d();

        /* JADX INFO: renamed from: f */
        public final C3599a f32526f = new C3599a();

        /* JADX INFO: renamed from: g */
        public final C1361g f32527g = C3600b.f12119V;

        /* JADX INFO: renamed from: j */
        public final C7034h f32530j = new C7034h(-1);

        /* JADX INFO: renamed from: h */
        public final C12957W f32528h = new C12957W();

        /* JADX INFO: renamed from: m */
        public final int f32533m = 1;

        /* JADX INFO: renamed from: n */
        public final long f32534n = C16311C.TIME_UNSET;

        /* JADX INFO: renamed from: k */
        public final boolean f32531k = true;

        /* JADX INFO: renamed from: l */
        public boolean f32532l = true;

        /* JADX INFO: renamed from: e */
        public int f32525e = 3;

        /* JADX INFO: renamed from: d */
        public boolean f32524d = true;

        public Factory(InterfaceC1248f.a aVar) {
            this.f32521a = new C3444c(aVar);
        }

        @Override // p360R3.InterfaceC4999v.a
        /* JADX INFO: renamed from: a */
        public final void mo7284a(C24299e c24299e) {
            this.f32523c = c24299e;
        }

        @Override // p360R3.InterfaceC4999v.a
        /* JADX INFO: renamed from: b */
        public final InterfaceC4999v mo7224b(C25744w c25744w) {
            c25744w.f88926b.getClass();
            if (this.f32522b == null) {
                C3445d c3445d = new C3445d();
                c3445d.f11518a = new C24299e();
                c3445d.f11520c = 3;
                this.f32522b = c3445d;
            }
            C24299e c24299e = this.f32523c;
            if (c24299e != null) {
                this.f32522b.f11518a = c24299e;
            }
            C3445d c3445d2 = this.f32522b;
            c3445d2.f11519b = this.f32524d;
            c3445d2.f11520c = this.f32525e;
            C3599a c3599a = this.f32526f;
            List<C25708I> list = c25744w.f88926b.f89026e;
            InterfaceC3607i c3601c = c3599a;
            if (!list.isEmpty()) {
                c3601c = new C3601c(c3599a, list);
            }
            InterfaceC9212k interfaceC9212k = this.f32529i.get(c25744w);
            C7034h c7034h = this.f32530j;
            this.f32527g.getClass();
            C3444c c3444c = this.f32521a;
            return new HlsMediaSource(c25744w, c3444c, c3445d2, this.f32528h, interfaceC9212k, c7034h, new C3600b(c3444c, c7034h, c3601c), this.f32534n, this.f32531k, this.f32532l, this.f32533m);
        }

        @Override // p360R3.InterfaceC4999v.a
        @Deprecated
        /* JADX INFO: renamed from: c */
        public final void mo7285c(boolean z10) {
            this.f32524d = z10;
        }

        @Override // p360R3.InterfaceC4999v.a
        /* JADX INFO: renamed from: d */
        public final void mo7286d() {
            this.f32532l = false;
        }

        @Override // p360R3.InterfaceC4999v.a
        /* JADX INFO: renamed from: e */
        public final void mo7287e(int i10) {
            this.f32525e = i10;
        }
    }

    static {
        C25745x.m32169a("media3.exoplayer.hls");
    }

    public HlsMediaSource() {
        throw null;
    }

    public HlsMediaSource(C25744w c25744w, C3444c c3444c, C3445d c3445d, C12957W c12957w, InterfaceC9212k interfaceC9212k, C7034h c7034h, C3600b c3600b, long j10, boolean z10, boolean z11, int i10) {
        this.f32520u = c25744w;
        this.f32518s = c25744w.f88927c;
        this.f32508i = c3444c;
        this.f32507h = c3445d;
        this.f32509j = c12957w;
        this.f32510k = interfaceC9212k;
        this.f32511l = c7034h;
        this.f32515p = c3600b;
        this.f32516q = j10;
        this.f32512m = z10;
        this.f32513n = z11;
        this.f32514o = i10;
        this.f32517r = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public static C3602d.c m13035u(AbstractC6765E abstractC6765E, long j10) {
        C3602d.c cVar = null;
        for (int i10 = 0; i10 < abstractC6765E.size(); i10++) {
            C3602d.c cVar2 = (C3602d.c) abstractC6765E.get(i10);
            long j11 = cVar2.f12235e;
            if (j11 > j10 || !cVar2.f12224x) {
                if (j11 > j10) {
                    break;
                }
            } else {
                cVar = cVar2;
            }
        }
        return cVar;
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: b */
    public final synchronized C25744w mo7198b() {
        return this.f32520u;
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: g */
    public final boolean mo7199g(C25744w c25744w) {
        C25744w c25744wMo7198b = mo7198b();
        C25744w.g gVar = c25744wMo7198b.f88926b;
        gVar.getClass();
        C25744w.g gVar2 = c25744w.f88926b;
        return gVar2 != null && gVar2.f89022a.equals(gVar.f89022a) && gVar2.f89026e.equals(gVar.f89026e) && Objects.equals(gVar2.f89024c, gVar.f89024c) && c25744wMo7198b.f88927c.equals(c25744w.f88927c);
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: h */
    public final InterfaceC4998u mo7200h(InterfaceC4999v.b bVar, InterfaceC7028b interfaceC7028b, long j10) {
        InterfaceC5003z.a aVar = new InterfaceC5003z.a(this.f16913c.f17057c, 0, bVar);
        InterfaceC9211j.a aVar2 = new InterfaceC9211j.a(this.f16914d.f32419c, 0, bVar);
        InterfaceC1241C interfaceC1241C = this.f32519t;
        C2478R0 c2478r0 = this.f16917g;
        c2478r0.getClass();
        return new C3450i(this.f32507h, this.f32515p, this.f32508i, interfaceC1241C, this.f32510k, aVar2, this.f32511l, aVar, interfaceC7028b, this.f32509j, this.f32512m, this.f32513n, this.f32514o, c2478r0);
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: i */
    public final synchronized void mo7201i(C25744w c25744w) {
        this.f32520u = c25744w;
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: j */
    public final void mo7202j(InterfaceC4998u interfaceC4998u) {
        C3450i c3450i = (C3450i) interfaceC4998u;
        c3450i.f11594b.f12130e.remove(c3450i);
        for (C3454m c3454m : c3450i.f11588W) {
            if (c3454m.f11640g0) {
                for (C3454m.b bVar : c3454m.f11625Y) {
                    bVar.m7235j();
                    InterfaceC9207f interfaceC9207f = bVar.f16823h;
                    if (interfaceC9207f != null) {
                        interfaceC9207f.mo12962d(bVar.f16820e);
                        bVar.f16823h = null;
                        bVar.f16822g = null;
                    }
                }
            }
            C3447f c3447f = c3454m.f11633d;
            c3447f.f11527g.m5582b(c3447f.f11525e[c3447f.f11538r.getSelectedIndexInTrackGroup()].m5624c());
            c3447f.f11534n = null;
            c3454m.f11648l.m9538c(c3454m);
            c3454m.f11621U.removeCallbacksAndMessages(null);
            c3454m.f11647k0 = true;
            c3454m.f11622V.clear();
        }
        c3450i.f11595b0 = false;
        c3450i.f11585T = null;
    }

    @Override // p360R3.InterfaceC4999v
    public final void maybeThrowSourceInfoRefreshError() throws IOException {
        IOException iOException;
        C3600b c3600b = this.f32515p;
        C7036j c7036j = c3600b.f12132g;
        if (c7036j != null) {
            IOException iOException2 = c7036j.f23726c;
            if (iOException2 != null) {
                throw iOException2;
            }
            C7036j.c<? extends C7036j.d> cVar = c7036j.f23725b;
            if (cVar != null && (iOException = cVar.f23733e) != null && cVar.f23734f > cVar.f23729a) {
                throw iOException;
            }
        }
        C25701B c25701b = c3600b.f12136l;
        if (c25701b != null) {
            throw c25701b;
        }
        Uri uri = c3600b.f12122M;
        if (uri != null) {
            c3600b.m5592p(uri);
        }
    }

    @Override // p360R3.AbstractC4978a
    /* JADX INFO: renamed from: r */
    public final void mo7203r(InterfaceC1241C interfaceC1241C) {
        this.f32519t = interfaceC1241C;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        C2478R0 c2478r0 = this.f16917g;
        c2478r0.getClass();
        InterfaceC9212k interfaceC9212k = this.f32510k;
        interfaceC9212k.mo12977d(looperMyLooper, c2478r0);
        interfaceC9212k.prepare();
        InterfaceC5003z.a aVar = new InterfaceC5003z.a(this.f16913c.f17057c, 0, null);
        C25744w.g gVar = mo7198b().f88926b;
        gVar.getClass();
        C3600b c3600b = this.f32515p;
        c3600b.getClass();
        c3600b.f12133h = C0519d0.m1002p(null);
        c3600b.f12131f = aVar;
        c3600b.f12134j = this;
        Map map = Collections.EMPTY_MAP;
        Uri uri = gVar.f89022a;
        C1255m.m2207u(uri, "The uri must be set.");
        C7037k c7037k = new C7037k(c3600b.f12126a.f11516a.createDataSource(), new C1256n(uri, 1, null, 0L, 0L, -1L, null, 1, map), c3600b.f12127b.createPlaylistParser());
        C1255m.m2211y(c3600b.f12132g == null);
        C7036j c7036j = new C7036j("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        c3600b.f12132g = c7036j;
        c7036j.m9539d(c7037k, c3600b, c3600b.f12128c.getMinimumLoadableRetryCount(c7037k.f23742c));
    }

    @Override // p360R3.AbstractC4978a
    /* JADX INFO: renamed from: t */
    public final void mo7204t() {
        C3600b c3600b = this.f32515p;
        c3600b.f12122M = null;
        c3600b.f12123Q = null;
        c3600b.f12135k = null;
        c3600b.f12137x = null;
        c3600b.f12138y = null;
        c3600b.f12120H = null;
        c3600b.f12121L = null;
        c3600b.f12136l = null;
        c3600b.f12125U = C16311C.TIME_UNSET;
        c3600b.f12132g.m9538c(null);
        c3600b.f12132g = null;
        HashMap<Uri, C3600b.c> map = c3600b.f12129d;
        Iterator<C3600b.c> it = map.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = it.next().f12154b.values().iterator();
            while (it2.hasNext()) {
                ((C3600b.b) it2.next()).f12142c.m9538c(null);
            }
        }
        c3600b.f12133h.removeCallbacksAndMessages(null);
        c3600b.f12133h = null;
        map.clear();
        this.f32510k.release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    public final void m13036v(C3602d c3602d) {
        int i10;
        C4969M c4969m;
        boolean z10;
        long j10;
        long jM969N;
        boolean z11 = c3602d.f12170p;
        long j11 = c3602d.f12162h;
        long jM991e0 = z11 ? C0519d0.m991e0(j11) : C16311C.TIME_UNSET;
        int i11 = c3602d.f12158d;
        long j12 = (i11 == 2 || i11 == 1) ? jM991e0 : C16311C.TIME_UNSET;
        C3600b c3600b = this.f32515p;
        C3604f c3604f = c3600b.f12135k;
        c3604f.getClass();
        C0354c c0354c = new C0354c(2);
        boolean z12 = c3600b.f12124T;
        long j13 = c3602d.f12175u;
        long j14 = 0;
        AbstractC6765E<C25735n> abstractC6765E = c3602d.f12178x;
        AbstractC6765E abstractC6765E2 = c3602d.f12172r;
        boolean z13 = c3602d.f12161g;
        long j15 = c3602d.f12159e;
        if (z12) {
            long j16 = j11 - c3600b.f12125U;
            boolean z14 = c3602d.f12169o;
            long j17 = z14 ? j16 + j13 : -9223372036854775807L;
            long jM969N2 = z11 ? C0519d0.m969N(C0519d0.m1012z(this.f32516q)) - (j11 + j13) : 0L;
            long j18 = this.f32518s.f89004a;
            C3602d.g gVar = c3602d.f12176v;
            if (j18 != C16311C.TIME_UNSET) {
                jM969N = C0519d0.m969N(j18);
                z10 = z13;
            } else {
                if (j15 != C16311C.TIME_UNSET) {
                    z10 = z13;
                    j10 = j13 - j15;
                } else {
                    z10 = z13;
                    long j19 = gVar.f12245d;
                    if (j19 == C16311C.TIME_UNSET || c3602d.f12168n == C16311C.TIME_UNSET) {
                        j10 = gVar.f12244c;
                        if (j10 == C16311C.TIME_UNSET) {
                            j10 = c3602d.f12167m * 3;
                        }
                    } else {
                        j10 = j19;
                    }
                }
                jM969N = j10 + jM969N2;
            }
            long j20 = j13 + jM969N2;
            long jM997k = C0519d0.m997k(jM969N, jM969N2, j20);
            C25744w.f fVar = mo7198b().f88927c;
            boolean z15 = fVar.f89007d == -3.4028235E38f && fVar.f89008e == -3.4028235E38f && gVar.f12244c == C16311C.TIME_UNSET && gVar.f12245d == C16311C.TIME_UNSET;
            C25744w.f.a aVarM32167a = this.f32518s.m32167a();
            boolean z16 = z15;
            aVarM32167a.f89009a = C0519d0.m991e0(jM997k);
            aVarM32167a.f89012d = z16 ? 1.0f : this.f32518s.f89007d;
            aVarM32167a.f89013e = z16 ? 1.0f : this.f32518s.f89008e;
            this.f32518s = new C25744w.f(aVarM32167a);
            C25744w c25744w = this.f32520u;
            if (c25744w == null) {
                C0550x.m1057b("updateLiveConfiguration() ERROR invalid mediaItem");
            } else {
                C25746y c25746y = c25744w.f88928d;
                if (c25746y == null) {
                    C0550x.m1057b("updateLiveConfiguration() ERROR invalid mediaMetadata");
                } else {
                    Bundle bundle = c25746y.f89108J;
                    if (bundle == null) {
                        C0550x.m1057b("updateLiveConfiguration() ERROR invalid extras");
                    } else {
                        bundle.putLong("targetLiveOffset", C0519d0.m991e0(jM997k));
                    }
                }
            }
            long jM969N3 = j15 != C16311C.TIME_UNSET ? j15 : j20 - C0519d0.m969N(this.f32518s.f89004a);
            if (z10) {
                j14 = jM969N3;
            } else {
                C3602d.c cVarM13035u = m13035u(c3602d.f12173s, jM969N3);
                if (cVarM13035u != null) {
                    jM969N3 = cVarM13035u.f12235e;
                } else if (!abstractC6765E2.isEmpty()) {
                    C3602d.e eVar = (C3602d.e) abstractC6765E2.get(C0519d0.m988d(abstractC6765E2, Long.valueOf(jM969N3), true));
                    C3602d.c cVarM13035u2 = m13035u(eVar.f12230y, jM969N3);
                    jM969N3 = cVarM13035u2 != null ? cVarM13035u2.f12235e : eVar.f12235e;
                }
                j14 = jM969N3;
            }
            i10 = 0;
            if (this.f32517r) {
                this.f32517r = false;
                long j21 = c3604f.f12259o;
                if (j21 != C16311C.TIME_UNSET) {
                    j14 = j21;
                }
            }
            c4969m = new C4969M(j12, jM991e0, j17, c3602d.f12175u, j16, j14, true, !z14, i11 == 2 && c3602d.f12160f, c0354c, mo7198b(), this.f32518s, AbstractC6765E.m9125y(abstractC6765E));
        } else {
            i10 = 0;
            if (j15 != C16311C.TIME_UNSET && !abstractC6765E2.isEmpty()) {
                j14 = (z13 || j15 == j13) ? j15 : ((C3602d.e) abstractC6765E2.get(C0519d0.m988d(abstractC6765E2, Long.valueOf(j15), true))).f12235e;
            }
            C25744w c25744wMo7198b = mo7198b();
            AbstractC6765E abstractC6765EM9125y = AbstractC6765E.m9125y(abstractC6765E);
            long j22 = c3602d.f12175u;
            c4969m = new C4969M(j12, jM991e0, j22, j22, 0L, j14, true, false, true, c0354c, c25744wMo7198b, null, abstractC6765EM9125y);
        }
        C0550x.m1057b("onPrimaryPlaylistRefreshed() refreshing playlist...");
        C25744w c25744w2 = this.f32520u;
        if (c25744w2 == null) {
            C0550x.m1057b("addSessionDataToMediaItem() ERROR invalid mediaItem");
        } else {
            C25746y c25746y2 = c25744w2.f88928d;
            if (c25746y2 == null) {
                C0550x.m1057b("addSessionDataToMediaItem() ERROR invalid mediaMetadata");
            } else {
                Bundle bundle2 = c25746y2.f89108J;
                if (bundle2 == null) {
                    C0550x.m1057b("addSessionDataToMediaItem() ERROR invalid extras");
                } else {
                    List<C3604f.b> list = c3604f.f12258n;
                    if (list == null || list.isEmpty()) {
                        C0550x.m1057b("addSessionDataToMediaItem() ERROR invalid sessionData from MVP");
                    } else {
                        C0550x.m1057b("addSessionDataToMediaItem() numOfElements: " + list.size());
                        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
                        int i12 = i10;
                        for (C3604f.b bVar : list) {
                            Bundle bundle3 = new Bundle();
                            bundle3.putString("data-id", bVar.f12264a);
                            bundle3.putString("language", bVar.f12266c);
                            bundle3.putString("uri", bVar.f12267d);
                            bundle3.putString("value", bVar.f12265b);
                            sparseArray.append(i12, bundle3);
                            i12++;
                        }
                        bundle2.putSparseParcelableArray("session-data", sparseArray);
                    }
                }
            }
        }
        m7275s(c4969m);
    }
}

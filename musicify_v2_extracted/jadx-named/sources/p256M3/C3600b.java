package p256M3;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import p047C3.C0519d0;
import p047C3.RunnableC0509X;
import p112F3.C1239A;
import p112F3.C1253k;
import p112F3.C1255m;
import p112F3.C1256n;
import p112F3.C1262t;
import p112F3.C1265w;
import p112F3.InterfaceC1248f;
import p118F9.C1361g;
import p237L3.C3444c;
import p360R3.C4994q;
import p360R3.InterfaceC5003z;
import p371Re.C5173M;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6772L;
import p441V3.C7034h;
import p441V3.C7036j;
import p441V3.C7037k;
import p441V3.InterfaceC7035i;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25739r;

/* JADX INFO: renamed from: M3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3600b implements C7036j.a<C7037k<AbstractC3605g>> {

    /* JADX INFO: renamed from: V */
    public static final C1361g f12119V = new C1361g(8);

    /* JADX INFO: renamed from: H */
    public AbstractC6765E<C3611m> f12120H;

    /* JADX INFO: renamed from: L */
    public AbstractC6765E<C3611m> f12121L;

    /* JADX INFO: renamed from: M */
    public Uri f12122M;

    /* JADX INFO: renamed from: Q */
    public C3602d f12123Q;

    /* JADX INFO: renamed from: T */
    public boolean f12124T;

    /* JADX INFO: renamed from: a */
    public final C3444c f12126a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3607i f12127b;

    /* JADX INFO: renamed from: c */
    public final C7034h f12128c;

    /* JADX INFO: renamed from: f */
    public InterfaceC5003z.a f12131f;

    /* JADX INFO: renamed from: g */
    public C7036j f12132g;

    /* JADX INFO: renamed from: h */
    public Handler f12133h;

    /* JADX INFO: renamed from: j */
    public HlsMediaSource f12134j;

    /* JADX INFO: renamed from: k */
    public C3604f f12135k;

    /* JADX INFO: renamed from: l */
    public C25701B f12136l;

    /* JADX INFO: renamed from: x */
    public AbstractC6765E<C3611m> f12137x;

    /* JADX INFO: renamed from: y */
    public AbstractC6765E<C3611m> f12138y;

    /* JADX INFO: renamed from: e */
    public final CopyOnWriteArrayList<InterfaceC3608j> f12130e = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: d */
    public final HashMap<Uri, c> f12129d = new HashMap<>();

    /* JADX INFO: renamed from: U */
    public long f12125U = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: M3.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC3608j {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p256M3.InterfaceC3608j
        /* JADX INFO: renamed from: b */
        public final boolean mo5352b(Uri uri, InterfaceC7035i.c cVar, boolean z10) {
            c cVar2;
            C3600b c3600b = C3600b.this;
            if (c3600b.f12123Q == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                HashMap<Uri, c> map = c3600b.f12129d;
                c cVar3 = map.get(uri);
                cVar3.getClass();
                C3611m c3611m = cVar3.f12153a;
                int size = c3611m.f12370b.size();
                Iterator it = AbstractC6772L.m9153y(c3611m.f12370b.values()).iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    if (c3600b.m5589m((Uri) it.next(), jElapsedRealtime)) {
                        i10++;
                    }
                }
                int size2 = c3600b.f12137x.size();
                AbstractC6765E.b bVarListIterator = c3600b.f12137x.listIterator(0);
                int i11 = 0;
                while (bVarListIterator.hasNext()) {
                    if (c3600b.m5588l((C3611m) bVarListIterator.next(), jElapsedRealtime)) {
                        i11++;
                    }
                }
                InterfaceC7035i.b bVarM9535b = c3600b.f12128c.m9535b(new InterfaceC7035i.a(size, i10, size2, i11), cVar);
                if (bVarM9535b != null && (cVar2 = map.get(uri)) != null) {
                    return c.m5600c(cVar2, uri, bVarM9535b.f23718b);
                }
            }
            return false;
        }

        @Override // p256M3.InterfaceC3608j
        public final void onPlaylistChanged() {
            C3600b.this.f12130e.remove(this);
        }
    }

    /* JADX INFO: renamed from: M3.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements C7036j.a<C7037k<AbstractC3605g>> {

        /* JADX INFO: renamed from: a */
        public final Uri f12140a;

        /* JADX INFO: renamed from: b */
        public final String f12141b;

        /* JADX INFO: renamed from: c */
        public final C7036j f12142c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC1248f f12143d;

        /* JADX INFO: renamed from: e */
        public C3602d f12144e;

        /* JADX INFO: renamed from: f */
        public long f12145f;

        /* JADX INFO: renamed from: g */
        public long f12146g;

        /* JADX INFO: renamed from: h */
        public long f12147h;

        /* JADX INFO: renamed from: j */
        public long f12148j;

        /* JADX INFO: renamed from: k */
        public boolean f12149k;

        /* JADX INFO: renamed from: l */
        public IOException f12150l;

        /* JADX INFO: renamed from: x */
        public boolean f12151x;

        public b(Uri uri, String str) {
            this.f12140a = uri;
            this.f12141b = str;
            C3600b.this.getClass();
            this.f12142c = new C7036j("DefaultHlsPlaylistTracker:MediaPlaylist");
            this.f12143d = C3600b.this.f12126a.f11516a.createDataSource();
        }

        /* JADX INFO: renamed from: a */
        public final Uri m5594a() {
            C3602d c3602d = this.f12144e;
            Uri uri = this.f12140a;
            if (c3602d != null) {
                C3602d.g gVar = c3602d.f12176v;
                if (gVar.f12242a != C16311C.TIME_UNSET || gVar.f12246e) {
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    C3602d c3602d2 = this.f12144e;
                    if (c3602d2.f12176v.f12246e) {
                        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(c3602d2.f12165k + ((long) c3602d2.f12172r.size())));
                        C3602d c3602d3 = this.f12144e;
                        if (c3602d3.f12168n != C16311C.TIME_UNSET) {
                            AbstractC6765E abstractC6765E = c3602d3.f12173s;
                            int size = abstractC6765E.size();
                            if (!abstractC6765E.isEmpty() && ((C3602d.c) C5173M.m7511d(abstractC6765E)).f12225y) {
                                size--;
                            }
                            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                        }
                    }
                    C3602d.g gVar2 = this.f12144e.f12176v;
                    if (gVar2.f12242a != C16311C.TIME_UNSET) {
                        builderBuildUpon.appendQueryParameter("_HLS_skip", gVar2.f12243b ? "v2" : "YES");
                    }
                    return builderBuildUpon.build();
                }
            }
            return uri;
        }

        /* JADX INFO: renamed from: b */
        public final void m5595b(Uri uri) {
            C3600b c3600b = C3600b.this;
            C7037k.a<AbstractC3605g> aVarMo5580a = c3600b.f12127b.mo5580a(c3600b.f12135k, this.f12144e);
            Map map = Collections.EMPTY_MAP;
            C1255m.m2207u(uri, "The uri must be set.");
            C7037k c7037k = new C7037k(this.f12143d, new C1256n(uri, 1, null, 0L, 0L, -1L, null, 1, map), aVarMo5580a);
            this.f12142c.m9539d(c7037k, this, c3600b.f12128c.getMinimumLoadableRetryCount(c7037k.f23742c));
        }

        @Override // p441V3.C7036j.a
        /* JADX INFO: renamed from: c */
        public final void mo5366c(C7036j.d dVar, long j10, long j11, boolean z10) {
            C7037k c7037k = (C7037k) dVar;
            long j12 = c7037k.f23740a;
            C1239A c1239a = c7037k.f23743d;
            C4994q c4994q = new C4994q(c7037k.f23741b, c1239a.f3716c, c1239a.f3717d, j10, j11, c1239a.f3715b);
            C3600b c3600b = C3600b.this;
            c3600b.f12128c.getClass();
            c3600b.f12131f.m7295b(c4994q, 4, -1, null, 0, null, C16311C.TIME_UNSET, C16311C.TIME_UNSET);
        }

        /* JADX INFO: renamed from: d */
        public final void m5596d(Uri uri) {
            this.f12148j = 0L;
            if (this.f12149k) {
                return;
            }
            C7036j c7036j = this.f12142c;
            if (c7036j.m9537b() || c7036j.f23726c != null) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = this.f12147h;
            if (jElapsedRealtime >= j10) {
                m5595b(uri);
            } else {
                this.f12149k = true;
                C3600b.this.f12133h.postDelayed(new RunnableC0509X(this, 1, uri), j10 - jElapsedRealtime);
            }
        }

        @Override // p441V3.C7036j.a
        /* JADX INFO: renamed from: e */
        public final void mo5367e(C7036j.d dVar, long j10, long j11, int i10) {
            C4994q c4994q;
            C7037k c7037k = (C7037k) dVar;
            if (i10 == 0) {
                long j12 = c7037k.f23740a;
                c4994q = new C4994q(c7037k.f23741b, j10);
            } else {
                long j13 = c7037k.f23740a;
                C1239A c1239a = c7037k.f23743d;
                c4994q = new C4994q(c7037k.f23741b, c1239a.f3716c, c1239a.f3717d, j10, j11, c1239a.f3715b);
            }
            C3600b.this.f12131f.m7298e(c4994q, c7037k.f23742c, -1, null, 0, null, C16311C.TIME_UNSET, C16311C.TIME_UNSET, i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p441V3.C7036j.a
        /* JADX INFO: renamed from: f */
        public final void mo5368f(C7036j.d dVar, long j10, long j11) {
            C7037k c7037k = (C7037k) dVar;
            AbstractC3605g abstractC3605g = (AbstractC3605g) c7037k.f23745f;
            C1256n c1256n = c7037k.f23741b;
            C1239A c1239a = c7037k.f23743d;
            C4994q c4994q = new C4994q(c1256n, c1239a.f3716c, c1239a.f3717d, j10, j11, c1239a.f3715b);
            if (abstractC3605g instanceof C3602d) {
                m5597g((C3602d) abstractC3605g, c4994q);
                C3600b.this.f12131f.m7296c(c4994q, 4, -1, null, 0, null, C16311C.TIME_UNSET, C16311C.TIME_UNSET);
            } else {
                C25701B c25701bM32072b = C25701B.m32072b("Loaded playlist has unexpected type.");
                this.f12150l = c25701bM32072b;
                C3600b.this.f12131f.m7297d(c4994q, 4, -1, null, 0, null, C16311C.TIME_UNSET, C16311C.TIME_UNSET, c25701bM32072b, true);
            }
            C3600b.this.f12128c.getClass();
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0243  */
        /* JADX WARN: Code duplicated, block: B:103:0x0257  */
        /* JADX WARN: Code duplicated, block: B:105:0x025f  */
        /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:48:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:49:0x0101  */
        /* JADX WARN: Code duplicated, block: B:51:0x0105  */
        /* JADX WARN: Code duplicated, block: B:52:0x0108  */
        /* JADX WARN: Code duplicated, block: B:54:0x010b  */
        /* JADX WARN: Code duplicated, block: B:55:0x010d  */
        /* JADX WARN: Code duplicated, block: B:57:0x011a  */
        /* JADX WARN: Code duplicated, block: B:58:0x0121  */
        /* JADX WARN: Code duplicated, block: B:60:0x0124  */
        /* JADX WARN: Code duplicated, block: B:65:0x0197  */
        /* JADX WARN: Code duplicated, block: B:67:0x01a4  */
        /* JADX WARN: Code duplicated, block: B:69:0x01a8  */
        /* JADX WARN: Code duplicated, block: B:74:0x01c1 A[LOOP:0: B:72:0x01bb->B:74:0x01c1, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:75:0x01cb  */
        /* JADX WARN: Code duplicated, block: B:77:0x01ce  */
        /* JADX WARN: Code duplicated, block: B:79:0x01e0  */
        /* JADX WARN: Code duplicated, block: B:80:0x01e7  */
        /* JADX WARN: Code duplicated, block: B:82:0x01fa  */
        /* JADX WARN: Code duplicated, block: B:84:0x0201  */
        /* JADX WARN: Code duplicated, block: B:86:0x0205  */
        /* JADX WARN: Code duplicated, block: B:89:0x0216 A[LOOP:1: B:87:0x0210->B:89:0x0216, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:92:0x022c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:94:0x022f  */
        /* JADX WARN: Code duplicated, block: B:95:0x0231 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:96:0x0233  */
        /* JADX WARN: Code duplicated, block: B:98:0x023e  */
        /* JADX WARN: Code duplicated, block: B:99:0x0241  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: g */
        public final void m5597g(C3602d c3602d, C4994q c4994q) {
            long j10;
            long j11;
            boolean z10;
            AbstractC6765E abstractC6765E;
            C3602d c3602d2;
            int i10;
            int i11;
            AbstractC6765E abstractC6765E2;
            C3602d.e eVar;
            int i12;
            C3602d c3602d3;
            Uri uri;
            CopyOnWriteArrayList<InterfaceC3608j> copyOnWriteArrayList;
            boolean z11;
            long size;
            C3602d c3602d4;
            IOException c3610l;
            boolean z12;
            InterfaceC7035i.c cVar;
            Iterator<InterfaceC3608j> it;
            C3602d c3602d5;
            boolean z13;
            long j12;
            long j13;
            Iterator<InterfaceC3608j> it2;
            int size2;
            int size3;
            int size4;
            C3602d c3602d6 = this.f12144e;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f12145f = jElapsedRealtime;
            C3600b c3600b = C3600b.this;
            c3600b.getClass();
            if (c3602d6 != null) {
                long j14 = c3602d.f12165k;
                long j15 = c3602d6.f12165k;
                if (j14 <= j15) {
                    boolean z14 = c3602d6.f12169o;
                    AbstractC6765E abstractC6765E3 = c3602d6.f12173s;
                    AbstractC6765E abstractC6765E4 = c3602d6.f12172r;
                    boolean z15 = c3602d.f12169o;
                    if (j14 < j15 || ((size2 = c3602d.f12172r.size() - abstractC6765E4.size()) == 0 ? !((size3 = c3602d.f12173s.size()) > (size4 = abstractC6765E3.size()) || (size3 == size4 && z15 && !z14)) : size2 <= 0)) {
                        c3602d3 = (!z15 || z14) ? c3602d6 : new C3602d(c3602d6.f12158d, c3602d6.f12277a, c3602d6.f12278b, c3602d6.f12159e, c3602d6.f12161g, c3602d6.f12162h, c3602d6.f12163i, c3602d6.f12164j, c3602d6.f12165k, c3602d6.f12166l, c3602d6.f12167m, c3602d6.f12168n, c3602d6.f12279c, true, c3602d6.f12170p, c3602d6.f12171q, abstractC6765E4, abstractC6765E3, c3602d6.f12176v, c3602d6.f12174t, c3602d6.f12177w, c3602d6.f12178x, c3602d6.f12179y);
                    }
                }
                this.f12144e = c3602d3;
                uri = this.f12140a;
                copyOnWriteArrayList = c3600b.f12130e;
                z11 = c3602d3.f12169o;
                if (c3602d3 != c3602d6) {
                    this.f12150l = null;
                    this.f12146g = jElapsedRealtime;
                    if (uri.equals(c3600b.f12122M)) {
                        if (c3600b.f12123Q == null) {
                            c3600b.f12124T = !z11;
                            c3600b.f12125U = c3602d3.f12162h;
                        }
                        c3600b.f12123Q = c3602d3;
                        c3600b.f12134j.m13036v(c3602d3);
                    }
                    it2 = copyOnWriteArrayList.iterator();
                    while (it2.hasNext()) {
                        it2.next().onPlaylistChanged();
                    }
                } else if (!z11) {
                    size = c3602d.f12165k + ((long) c3602d.f12172r.size());
                    c3602d4 = this.f12144e;
                    if (size < c3602d4.f12165k) {
                        c3610l = new C3609k();
                        z12 = true;
                    } else {
                        if (jElapsedRealtime - this.f12146g > C0519d0.m991e0(c3602d4.f12167m) * 3.5d) {
                            c3610l = new C3610l();
                        } else {
                            c3610l = null;
                        }
                        z12 = false;
                    }
                    if (c3610l != null) {
                        this.f12150l = c3610l;
                        cVar = new InterfaceC7035i.c(1, c3610l);
                        it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            it.next().mo5352b(uri, cVar, z12);
                        }
                    }
                }
                c3602d5 = this.f12144e;
                z13 = c3602d5.f12176v.f12246e;
                j12 = c3602d5.f12167m;
                if (z13) {
                    if (c3602d5 == c3602d6) {
                        j13 = c3602d5.f12168n;
                        if (j13 != C16311C.TIME_UNSET) {
                            j12 = j13 / 2;
                        } else {
                            j12 /= 2;
                        }
                    } else {
                        j12 = 0;
                    }
                } else if (c3602d5 == c3602d6) {
                    j12 /= 2;
                }
                this.f12147h = (C0519d0.m991e0(j12) + jElapsedRealtime) - c4994q.f17009e;
                if (this.f12144e.f12169o) {
                }
                if (!uri.equals(c3600b.f12122M) || this.f12151x) {
                    m5596d(m5594a());
                }
                return;
            }
            c3602d.getClass();
            boolean z16 = c3602d.f12170p;
            long j16 = c3602d.f12165k;
            if (!z16) {
                C3602d c3602d7 = c3600b.f12123Q;
                j10 = c3602d7 != null ? c3602d7.f12162h : 0L;
                if (c3602d6 != null) {
                    AbstractC6765E abstractC6765E5 = c3602d6.f12172r;
                    int size5 = abstractC6765E5.size();
                    long j17 = c3602d6.f12165k;
                    int i13 = (int) (j16 - j17);
                    C3602d.e eVar2 = i13 < abstractC6765E5.size() ? (C3602d.e) abstractC6765E5.get(i13) : null;
                    long j18 = c3602d6.f12162h;
                    if (eVar2 != null) {
                        j10 = eVar2.f12235e + j18;
                    } else {
                        j11 = j16;
                        if (size5 == j11 - j17) {
                            j10 = j18 + c3602d6.f12175u;
                        }
                    }
                }
                long j19 = j10;
                z10 = c3602d.f12163i;
                abstractC6765E = c3602d.f12172r;
                if (z10) {
                    i12 = c3602d.f12164j;
                } else {
                    c3602d2 = c3600b.f12123Q;
                    if (c3602d2 != null) {
                        i10 = c3602d2.f12164j;
                    } else {
                        i10 = 0;
                    }
                    if (c3602d6 == null) {
                        i11 = (int) (j11 - c3602d6.f12165k);
                        abstractC6765E2 = c3602d6.f12172r;
                        if (i11 < abstractC6765E2.size()) {
                            eVar = (C3602d.e) abstractC6765E2.get(i11);
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            i10 = (c3602d6.f12164j + eVar.f12234d) - ((C3602d.e) abstractC6765E.get(0)).f12234d;
                        }
                    }
                    i12 = i10;
                }
                c3602d3 = new C3602d(c3602d.f12158d, c3602d.f12277a, c3602d.f12278b, c3602d.f12159e, c3602d.f12161g, j19, true, i12, c3602d.f12165k, c3602d.f12166l, c3602d.f12167m, c3602d.f12168n, c3602d.f12279c, c3602d.f12169o, c3602d.f12170p, c3602d.f12171q, abstractC6765E, c3602d.f12173s, c3602d.f12176v, c3602d.f12174t, c3602d.f12177w, c3602d.f12178x, c3602d.f12179y);
                this.f12144e = c3602d3;
                uri = this.f12140a;
                copyOnWriteArrayList = c3600b.f12130e;
                z11 = c3602d3.f12169o;
                if (c3602d3 != c3602d6) {
                    this.f12150l = null;
                    this.f12146g = jElapsedRealtime;
                    if (uri.equals(c3600b.f12122M)) {
                        if (c3600b.f12123Q == null) {
                            c3600b.f12124T = !z11;
                            c3600b.f12125U = c3602d3.f12162h;
                        }
                        c3600b.f12123Q = c3602d3;
                        c3600b.f12134j.m13036v(c3602d3);
                    }
                    it2 = copyOnWriteArrayList.iterator();
                    while (it2.hasNext()) {
                        it2.next().onPlaylistChanged();
                    }
                } else if (!z11) {
                    size = c3602d.f12165k + ((long) c3602d.f12172r.size());
                    c3602d4 = this.f12144e;
                    if (size < c3602d4.f12165k) {
                        c3610l = new C3609k();
                        z12 = true;
                    } else {
                        if (jElapsedRealtime - this.f12146g > C0519d0.m991e0(c3602d4.f12167m) * 3.5d) {
                            c3610l = new C3610l();
                        } else {
                            c3610l = null;
                        }
                        z12 = false;
                    }
                    if (c3610l != null) {
                        this.f12150l = c3610l;
                        cVar = new InterfaceC7035i.c(1, c3610l);
                        it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            it.next().mo5352b(uri, cVar, z12);
                        }
                    }
                }
                c3602d5 = this.f12144e;
                z13 = c3602d5.f12176v.f12246e;
                j12 = c3602d5.f12167m;
                if (z13) {
                    if (c3602d5 == c3602d6) {
                        j12 /= 2;
                    }
                } else if (c3602d5 == c3602d6) {
                    j13 = c3602d5.f12168n;
                    if (j13 != C16311C.TIME_UNSET) {
                        j12 = j13 / 2;
                    } else {
                        j12 /= 2;
                    }
                } else {
                    j12 = 0;
                }
                this.f12147h = (C0519d0.m991e0(j12) + jElapsedRealtime) - c4994q.f17009e;
                if (this.f12144e.f12169o) {
                    if (uri.equals(c3600b.f12122M)) {
                    }
                    m5596d(m5594a());
                }
            }
            j10 = c3602d.f12162h;
            j11 = j16;
            long j110 = j10;
            z10 = c3602d.f12163i;
            abstractC6765E = c3602d.f12172r;
            if (z10) {
                i12 = c3602d.f12164j;
            } else {
                c3602d2 = c3600b.f12123Q;
                if (c3602d2 != null) {
                    i10 = c3602d2.f12164j;
                } else {
                    i10 = 0;
                }
                if (c3602d6 == null) {
                    i11 = (int) (j11 - c3602d6.f12165k);
                    abstractC6765E2 = c3602d6.f12172r;
                    if (i11 < abstractC6765E2.size()) {
                        eVar = (C3602d.e) abstractC6765E2.get(i11);
                    } else {
                        eVar = null;
                    }
                    if (eVar != null) {
                        i10 = (c3602d6.f12164j + eVar.f12234d) - ((C3602d.e) abstractC6765E.get(0)).f12234d;
                    }
                }
                i12 = i10;
            }
            c3602d3 = new C3602d(c3602d.f12158d, c3602d.f12277a, c3602d.f12278b, c3602d.f12159e, c3602d.f12161g, j110, true, i12, c3602d.f12165k, c3602d.f12166l, c3602d.f12167m, c3602d.f12168n, c3602d.f12279c, c3602d.f12169o, c3602d.f12170p, c3602d.f12171q, abstractC6765E, c3602d.f12173s, c3602d.f12176v, c3602d.f12174t, c3602d.f12177w, c3602d.f12178x, c3602d.f12179y);
            this.f12144e = c3602d3;
            uri = this.f12140a;
            copyOnWriteArrayList = c3600b.f12130e;
            z11 = c3602d3.f12169o;
            if (c3602d3 != c3602d6) {
                this.f12150l = null;
                this.f12146g = jElapsedRealtime;
                if (uri.equals(c3600b.f12122M)) {
                    if (c3600b.f12123Q == null) {
                        c3600b.f12124T = !z11;
                        c3600b.f12125U = c3602d3.f12162h;
                    }
                    c3600b.f12123Q = c3602d3;
                    c3600b.f12134j.m13036v(c3602d3);
                }
                it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    it2.next().onPlaylistChanged();
                }
            } else if (!z11) {
                size = c3602d.f12165k + ((long) c3602d.f12172r.size());
                c3602d4 = this.f12144e;
                if (size < c3602d4.f12165k) {
                    c3610l = new C3609k();
                    z12 = true;
                } else {
                    if (jElapsedRealtime - this.f12146g > C0519d0.m991e0(c3602d4.f12167m) * 3.5d) {
                        c3610l = new C3610l();
                    } else {
                        c3610l = null;
                    }
                    z12 = false;
                }
                if (c3610l != null) {
                    this.f12150l = c3610l;
                    cVar = new InterfaceC7035i.c(1, c3610l);
                    it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        it.next().mo5352b(uri, cVar, z12);
                    }
                }
            }
            c3602d5 = this.f12144e;
            z13 = c3602d5.f12176v.f12246e;
            j12 = c3602d5.f12167m;
            if (z13) {
                if (c3602d5 == c3602d6) {
                    j12 /= 2;
                }
            } else if (c3602d5 == c3602d6) {
                j13 = c3602d5.f12168n;
                if (j13 != C16311C.TIME_UNSET) {
                    j12 = j13 / 2;
                } else {
                    j12 /= 2;
                }
            } else {
                j12 = 0;
            }
            this.f12147h = (C0519d0.m991e0(j12) + jElapsedRealtime) - c4994q.f17009e;
            if (this.f12144e.f12169o) {
                if (uri.equals(c3600b.f12122M)) {
                }
                m5596d(m5594a());
            }
        }

        @Override // p441V3.C7036j.a
        /* JADX INFO: renamed from: j */
        public final C7036j.b mo5369j(C7036j.d dVar, long j10, long j11, IOException iOException, int i10) {
            C7037k c7037k = (C7037k) dVar;
            long j12 = c7037k.f23740a;
            C1239A c1239a = c7037k.f23743d;
            Uri uri = c1239a.f3716c;
            C4994q c4994q = new C4994q(c7037k.f23741b, uri, c1239a.f3717d, j10, j11, c1239a.f3715b);
            boolean z10 = uri.getQueryParameter("_HLS_msn") != null;
            boolean z11 = iOException instanceof C3606h.a;
            C7036j.b bVar = C7036j.f23722e;
            Uri uri2 = this.f12140a;
            C3600b c3600b = C3600b.this;
            int i11 = c7037k.f23742c;
            if (z10 || z11) {
                int i12 = iOException instanceof C1265w ? ((C1265w) iOException).f3823c : Log.LOG_LEVEL_OFF;
                if (z11 || i12 == 400 || i12 == 503) {
                    this.f12147h = SystemClock.elapsedRealtime();
                    m5596d(uri2);
                    InterfaceC5003z.a aVar = c3600b.f12131f;
                    int i13 = C0519d0.f1713a;
                    aVar.m7297d(c4994q, i11, -1, null, 0, null, C16311C.TIME_UNSET, C16311C.TIME_UNSET, iOException, true);
                    return bVar;
                }
            }
            InterfaceC7035i.c cVar = new InterfaceC7035i.c(i10, iOException);
            Iterator<InterfaceC3608j> it = c3600b.f12130e.iterator();
            boolean z12 = false;
            while (it.hasNext()) {
                z12 |= !it.next().mo5352b(uri2, cVar, false);
            }
            C7034h c7034h = c3600b.f12128c;
            if (z12) {
                long jMo9534a = c7034h.mo9534a(cVar);
                bVar = jMo9534a != C16311C.TIME_UNSET ? new C7036j.b(0, jMo9534a) : C7036j.f23723f;
            }
            int i14 = bVar.f23727a;
            boolean z13 = i14 == 0 || i14 == 1;
            c3600b.f12131f.m7297d(c4994q, i11, -1, null, 0, null, C16311C.TIME_UNSET, C16311C.TIME_UNSET, iOException, !z13);
            if (!z13) {
                c7034h.getClass();
            }
            return bVar;
        }
    }

    /* JADX INFO: renamed from: M3.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a */
        public final C3611m f12153a;

        /* JADX INFO: renamed from: b */
        public final HashMap f12154b;

        public c(C3611m c3611m) {
            this.f12153a = c3611m;
            HashMap map = new HashMap();
            Iterator it = AbstractC6772L.m9153y(c3611m.f12370b.keySet()).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Uri uri = c3611m.f12370b.get(str);
                uri.getClass();
                map.put(uri, C3600b.this.new b(uri, str));
            }
            this.f12154b = map;
        }

        /* JADX INFO: renamed from: a */
        public static C3602d m5598a(c cVar, Uri uri) {
            HashMap map = cVar.f12154b;
            C1255m.m2211y(map.containsKey(uri));
            b bVar = (b) map.get(uri);
            bVar.getClass();
            return bVar.f12144e;
        }

        /* JADX INFO: renamed from: b */
        public static void m5599b(c cVar, Uri uri, boolean z10) {
            HashMap map = cVar.f12154b;
            C1255m.m2211y(map.containsKey(uri));
            b bVar = (b) map.get(uri);
            bVar.getClass();
            bVar.m5596d(z10 ? bVar.m5594a() : bVar.f12140a);
        }

        /* JADX INFO: renamed from: c */
        public static boolean m5600c(c cVar, Uri uri, long j10) {
            HashMap map = cVar.f12154b;
            C1255m.m2211y(map.containsKey(uri));
            b bVar = (b) map.get(uri);
            bVar.getClass();
            bVar.f12148j = SystemClock.elapsedRealtime() + j10;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Iterator it = map.values().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                C3600b c3600b = C3600b.this;
                if (!zHasNext) {
                    Uri uri2 = c3600b.f12122M;
                    if (uri2 == null || uri.equals(uri2)) {
                        AbstractC6765E<C3611m> abstractC6765E = c3600b.f12137x;
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        boolean z10 = false;
                        for (int i10 = 0; i10 < abstractC6765E.size(); i10++) {
                            Uri uriM5624c = abstractC6765E.get(i10).m5624c();
                            c cVar2 = c3600b.f12129d.get(uriM5624c);
                            cVar2.getClass();
                            HashMap map2 = cVar2.f12154b;
                            C1255m.m2211y(map2.containsKey(uriM5624c));
                            b bVar2 = (b) map2.get(uriM5624c);
                            bVar2.getClass();
                            if (jElapsedRealtime2 > bVar2.f12148j) {
                                c3600b.f12122M = uriM5624c;
                                Uri uriM5587k = c3600b.m5587k(uriM5624c);
                                C1255m.m2211y(map2.containsKey(uriM5624c));
                                b bVar3 = (b) map2.get(uriM5624c);
                                bVar3.getClass();
                                bVar3.m5596d(uriM5587k);
                                z10 = true;
                                break;
                            }
                        }
                        if (!z10) {
                            return false;
                        }
                    }
                    return true;
                }
                b bVar4 = (b) it.next();
                String str = bVar4.f12141b;
                C3611m c3611m = cVar.f12153a;
                if (!str.equals(c3611m.f12372d) && jElapsedRealtime > bVar4.f12148j) {
                    Uri uriM5624c2 = c3611m.m5624c();
                    HashMap<String, Uri> map3 = c3611m.f12370b;
                    String str2 = bVar4.f12141b;
                    C1255m.m2211y(map3.containsKey(str2));
                    c3611m.f12372d = str2;
                    if (uriM5624c2.equals(c3600b.f12122M)) {
                        c3600b.m5591o(bVar4.f12140a);
                    }
                    b bVar5 = (b) map.get(uriM5624c2);
                    bVar5.getClass();
                    bVar4.f12151x = bVar5.f12151x;
                    bVar5.f12151x = false;
                    return true;
                }
            }
        }
    }

    public C3600b(C3444c c3444c, C7034h c7034h, InterfaceC3607i interfaceC3607i) {
        this.f12126a = c3444c;
        this.f12127b = interfaceC3607i;
        this.f12128c = c7034h;
    }

    /* JADX INFO: renamed from: a */
    public final void m5581a(List<C3611m> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            C3611m c3611m = list.get(i10);
            c cVar = new c(c3611m);
            Iterator it = AbstractC6772L.m9153y(c3611m.f12370b.values()).iterator();
            while (it.hasNext()) {
                this.f12129d.put((Uri) it.next(), cVar);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5582b(Uri uri) {
        c cVar = this.f12129d.get(uri);
        if (cVar != null) {
            HashMap map = cVar.f12154b;
            C1255m.m2211y(map.containsKey(uri));
            b bVar = (b) map.get(uri);
            bVar.getClass();
            bVar.f12151x = false;
        }
    }

    @Override // p441V3.C7036j.a
    /* JADX INFO: renamed from: c */
    public final void mo5366c(C7036j.d dVar, long j10, long j11, boolean z10) {
        C7037k c7037k = (C7037k) dVar;
        long j12 = c7037k.f23740a;
        C1239A c1239a = c7037k.f23743d;
        C4994q c4994q = new C4994q(c7037k.f23741b, c1239a.f3716c, c1239a.f3717d, j10, j11, c1239a.f3715b);
        this.f12128c.getClass();
        this.f12131f.m7295b(c4994q, 4, -1, null, 0, null, C16311C.TIME_UNSET, C16311C.TIME_UNSET);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m5583d(Uri uri, long j10) {
        c cVar = this.f12129d.get(uri);
        if (cVar != null) {
            return c.m5600c(cVar, uri, j10);
        }
        return false;
    }

    @Override // p441V3.C7036j.a
    /* JADX INFO: renamed from: e */
    public final void mo5367e(C7036j.d dVar, long j10, long j11, int i10) {
        C4994q c4994q;
        C7037k c7037k = (C7037k) dVar;
        if (i10 == 0) {
            long j12 = c7037k.f23740a;
            c4994q = new C4994q(c7037k.f23741b, j10);
        } else {
            long j13 = c7037k.f23740a;
            C1239A c1239a = c7037k.f23743d;
            c4994q = new C4994q(c7037k.f23741b, c1239a.f3716c, c1239a.f3717d, j10, j11, c1239a.f3715b);
        }
        this.f12131f.m7298e(c4994q, c7037k.f23742c, -1, null, 0, null, C16311C.TIME_UNSET, C16311C.TIME_UNSET, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p441V3.C7036j.a
    /* JADX INFO: renamed from: f */
    public final void mo5368f(C7036j.d dVar, long j10, long j11) {
        C3604f c3604f;
        C7037k c7037k = (C7037k) dVar;
        AbstractC3605g abstractC3605g = (AbstractC3605g) c7037k.f23745f;
        boolean z10 = abstractC3605g instanceof C3602d;
        if (z10) {
            String str = abstractC3605g.f12277a;
            C3604f c3604f2 = C3604f.f12247p;
            Uri uri = Uri.parse(str);
            C25739r.a aVar = new C25739r.a();
            aVar.f88880a = "0";
            aVar.f88892m = C25700A.m32069n(MimeTypes.APPLICATION_M3U8);
            List listSingletonList = Collections.singletonList(new C3604f.c(uri, new C25739r(aVar), null, null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            Map map = Collections.EMPTY_MAP;
            c3604f = new C3604f(listSingletonList, null);
        } else {
            c3604f = (C3604f) abstractC3605g;
        }
        this.f12135k = c3604f;
        try {
            this.f12137x = C3611m.m5622b(c3604f.f12249e);
            this.f12138y = C3611m.m5621a(c3604f.f12250f);
            this.f12120H = C3611m.m5621a(c3604f.f12251g);
            this.f12121L = C3611m.m5621a(c3604f.f12252h);
            C3611m c3611m = this.f12137x.get(0);
            for (int i10 = 0; i10 < this.f12137x.size(); i10++) {
                C3611m c3611m2 = this.f12137x.get(i10);
                if ((c3611m2.f12369a.f12373a.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
                    c3611m = c3611m2;
                    break;
                }
            }
            this.f12122M = c3611m.m5624c();
            this.f12130e.add(new a());
            m5581a(this.f12137x);
            m5581a(this.f12138y);
            m5581a(this.f12120H);
            m5581a(this.f12121L);
            C1256n c1256n = c7037k.f23741b;
            C1239A c1239a = c7037k.f23743d;
            C4994q c4994q = new C4994q(c1256n, c1239a.f3716c, c1239a.f3717d, j10, j11, c1239a.f3715b);
            c cVar = this.f12129d.get(this.f12122M);
            cVar.getClass();
            if (z10) {
                Uri uri2 = c7037k.f23743d.f3716c;
                HashMap map2 = cVar.f12154b;
                C1255m.m2211y(map2.containsKey(uri2));
                b bVar = (b) map2.get(uri2);
                bVar.getClass();
                bVar.m5597g((C3602d) abstractC3605g, c4994q);
            } else {
                c.m5599b(cVar, this.f12122M, false);
            }
            this.f12128c.getClass();
            this.f12131f.m7296c(c4994q, 4, -1, null, 0, null, C16311C.TIME_UNSET, C16311C.TIME_UNSET);
        } catch (C25701B e10) {
            this.f12136l = e10;
        }
    }

    /* JADX INFO: renamed from: g */
    public final C3602d m5584g(Uri uri, boolean z10) {
        HashMap<Uri, c> map = this.f12129d;
        c cVar = map.get(uri);
        if (cVar == null) {
            return null;
        }
        C3602d c3602dM5598a = c.m5598a(cVar, uri);
        if (c3602dM5598a != null && z10) {
            m5591o(uri);
            c cVar2 = map.get(uri);
            cVar2.getClass();
            HashMap map2 = cVar2.f12154b;
            C1255m.m2211y(map2.containsKey(uri));
            b bVar = (b) map2.get(uri);
            bVar.getClass();
            if (!bVar.f12151x) {
                C1255m.m2211y(map2.containsKey(uri));
                b bVar2 = (b) map2.get(uri);
                bVar2.getClass();
                bVar2.f12151x = true;
                C3602d c3602dM5598a2 = c.m5598a(cVar2, uri);
                if (c3602dM5598a2 != null && !c3602dM5598a2.f12169o) {
                    c.m5599b(cVar2, uri, true);
                }
            }
        }
        return c3602dM5598a;
    }

    /* JADX INFO: renamed from: h */
    public final C3611m m5585h(Uri uri) {
        c cVar = this.f12129d.get(uri);
        if (cVar != null) {
            return cVar.f12153a;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC6765E m5586i(int i10) {
        if (i10 == 0) {
            return this.f12137x;
        }
        if (i10 == 1) {
            return this.f12138y;
        }
        if (i10 == 2) {
            return this.f12120H;
        }
        if (i10 != 3) {
            return null;
        }
        return this.f12121L;
    }

    @Override // p441V3.C7036j.a
    /* JADX INFO: renamed from: j */
    public final C7036j.b mo5369j(C7036j.d dVar, long j10, long j11, IOException iOException, int i10) {
        long jMin;
        C7037k c7037k = (C7037k) dVar;
        long j12 = c7037k.f23740a;
        C1239A c1239a = c7037k.f23743d;
        C4994q c4994q = new C4994q(c7037k.f23741b, c1239a.f3716c, c1239a.f3717d, j10, j11, c1239a.f3715b);
        this.f12128c.getClass();
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i10 - 1) * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 5000);
                break;
            }
            if ((cause instanceof C25701B) || (cause instanceof FileNotFoundException) || (cause instanceof C1262t) || (cause instanceof C7036j.g) || ((cause instanceof C1253k) && ((C1253k) cause).f3762a == 2008)) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        boolean z10 = jMin == C16311C.TIME_UNSET;
        long j13 = jMin;
        this.f12131f.m7297d(c4994q, c7037k.f23742c, -1, null, 0, null, C16311C.TIME_UNSET, C16311C.TIME_UNSET, iOException, z10);
        return z10 ? C7036j.f23723f : new C7036j.b(0, j13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public final Uri m5587k(Uri uri) {
        C3602d.d dVar;
        C3602d c3602d = this.f12123Q;
        if (c3602d == null || !c3602d.f12176v.f12246e || (dVar = (C3602d.d) c3602d.f12174t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(dVar.f12227b));
        int i10 = dVar.f12228c;
        if (i10 != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i10));
        }
        return builderBuildUpon.build();
    }

    /* JADX INFO: renamed from: l */
    public final boolean m5588l(C3611m c3611m, long j10) {
        c cVar = this.f12129d.get(c3611m.m5624c());
        if (cVar == null) {
            return false;
        }
        Iterator it = cVar.f12154b.values().iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            z10 &= j10 <= ((b) it.next()).f12148j;
        }
        return z10;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m5589m(Uri uri, long j10) {
        c cVar = this.f12129d.get(uri);
        if (cVar != null) {
            HashMap map = cVar.f12154b;
            C1255m.m2211y(map.containsKey(uri));
            b bVar = (b) map.get(uri);
            bVar.getClass();
            if (j10 <= bVar.f12148j) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m5590n(Uri uri) {
        int i10;
        c cVar = this.f12129d.get(uri);
        if (cVar == null) {
            return false;
        }
        HashMap map = cVar.f12154b;
        C1255m.m2211y(map.containsKey(uri));
        b bVar = (b) map.get(uri);
        bVar.getClass();
        if (bVar.f12144e == null) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jMax = Math.max(30000L, C0519d0.m991e0(bVar.f12144e.f12175u));
        C3602d c3602d = bVar.f12144e;
        return c3602d.f12169o || (i10 = c3602d.f12158d) == 2 || i10 == 1 || bVar.f12145f + jMax > jElapsedRealtime;
    }

    /* JADX INFO: renamed from: o */
    public final void m5591o(Uri uri) {
        if (uri.equals(this.f12122M)) {
            return;
        }
        List<C3604f.c> list = this.f12135k.f12249e;
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (uri.equals(list.get(i10).f12268a)) {
                C3602d c3602d = this.f12123Q;
                if (c3602d == null || !c3602d.f12169o) {
                    this.f12122M = uri;
                    c cVar = this.f12129d.get(uri);
                    cVar.getClass();
                    C3602d c3602dM5598a = c.m5598a(cVar, uri);
                    if (c3602dM5598a != null && c3602dM5598a.f12169o) {
                        this.f12123Q = c3602dM5598a;
                        this.f12134j.m13036v(c3602dM5598a);
                        return;
                    }
                    Uri uriM5587k = m5587k(uri);
                    HashMap map = cVar.f12154b;
                    C1255m.m2211y(map.containsKey(uri));
                    b bVar = (b) map.get(uri);
                    bVar.getClass();
                    bVar.m5596d(uriM5587k);
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m5592p(Uri uri) throws IOException {
        IOException iOException;
        c cVar = this.f12129d.get(uri);
        if (cVar != null) {
            HashMap map = cVar.f12154b;
            C1255m.m2211y(map.containsKey(uri));
            b bVar = (b) map.get(uri);
            bVar.getClass();
            C7036j c7036j = bVar.f12142c;
            IOException iOException2 = c7036j.f23726c;
            if (iOException2 != null) {
                throw iOException2;
            }
            C7036j.c<? extends C7036j.d> cVar2 = c7036j.f23725b;
            if (cVar2 != null && (iOException = cVar2.f23733e) != null && cVar2.f23734f > cVar2.f23729a) {
                throw iOException;
            }
            IOException iOException3 = bVar.f12150l;
            if (iOException3 != null) {
                throw iOException3;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m5593q(Uri uri) {
        c cVar = this.f12129d.get(uri);
        if (cVar != null) {
            c.m5599b(cVar, uri, true);
        }
    }
}

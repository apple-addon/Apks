package M3;

import C3.X;
import C3.d0;
import F3.A;
import F3.n;
import F3.t;
import F3.w;
import R3.C1867q;
import R3.z;
import Re.M;
import Uf.E;
import Uf.L;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C;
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
import p509z3.B;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements V3.j.a<V3.k<g>> {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final F9.g f11978V = new F9.g(8);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public E<m> f11979H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public E<m> f11980L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Uri f11981M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public d f11982Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f11983T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L3.c f11985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f11986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V3.h f11987c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public z.a f11990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public V3.j f11991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f11992h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HlsMediaSource f11993j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f11994k;
    public B l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public E<m> f11995x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public E<m> f11996y;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArrayList<j> f11989e = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap<Uri, c> f11988d = new HashMap<>();

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f11984U = C.TIME_UNSET;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements j {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // M3.j
        public final boolean b(Uri uri, V3.i.c cVar, boolean z10) {
            c cVar2;
            b bVar = b.this;
            if (bVar.f11982Q == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                HashMap<Uri, c> map = bVar.f11988d;
                c cVar3 = map.get(uri);
                cVar3.getClass();
                m mVar = cVar3.f12010a;
                int size = mVar.f12219b.size();
                Iterator it = L.y(mVar.f12219b.values()).iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    if (bVar.m((Uri) it.next(), jElapsedRealtime)) {
                        i10++;
                    }
                }
                int size2 = bVar.f11995x.size();
                E.b bVarListIterator = bVar.f11995x.listIterator(0);
                int i11 = 0;
                while (bVarListIterator.hasNext()) {
                    if (bVar.l((m) bVarListIterator.next(), jElapsedRealtime)) {
                        i11++;
                    }
                }
                V3.i.b bVarB = bVar.f11987c.b(new V3.i.a(size, i10, size2, i11), cVar);
                if (bVarB != null && (cVar2 = map.get(uri)) != null) {
                    return c.c(cVar2, uri, bVarB.f23414b);
                }
            }
            return false;
        }

        @Override // M3.j
        public final void onPlaylistChanged() {
            b.this.f11989e.remove(this);
        }
    }

    /* JADX INFO: renamed from: M3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0112b implements V3.j.a<V3.k<g>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f11998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f11999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final V3.j f12000c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final F3.f f12001d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public d f12002e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f12003f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f12004g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f12005h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f12006j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f12007k;
        public IOException l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f12008x;

        public C0112b(Uri uri, String str) {
            this.f11998a = uri;
            this.f11999b = str;
            b.this.getClass();
            this.f12000c = new V3.j("DefaultHlsPlaylistTracker:MediaPlaylist");
            this.f12001d = b.this.f11985a.f11390a.createDataSource();
        }

        public final Uri a() {
            d dVar = this.f12002e;
            Uri uri = this.f11998a;
            if (dVar != null) {
                d.g gVar = dVar.f12032v;
                if (gVar.f12094a != C.TIME_UNSET || gVar.f12098e) {
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    d dVar2 = this.f12002e;
                    if (dVar2.f12032v.f12098e) {
                        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(dVar2.f12022k + ((long) dVar2.f12028r.size())));
                        d dVar3 = this.f12002e;
                        if (dVar3.f12024n != C.TIME_UNSET) {
                            E e10 = dVar3.f12029s;
                            int size = e10.size();
                            if (!e10.isEmpty() && ((d.c) M.d(e10)).f12078y) {
                                size--;
                            }
                            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                        }
                    }
                    d.g gVar2 = this.f12002e.f12032v;
                    if (gVar2.f12094a != C.TIME_UNSET) {
                        builderBuildUpon.appendQueryParameter("_HLS_skip", gVar2.f12095b ? "v2" : "YES");
                    }
                    return builderBuildUpon.build();
                }
            }
            return uri;
        }

        public final void b(Uri uri) {
            b bVar = b.this;
            V3.k.a<g> aVarA = bVar.f11986b.a(bVar.f11994k, this.f12002e);
            Map map = Collections.EMPTY_MAP;
            F3.m.u(uri, "The uri must be set.");
            V3.k kVar = new V3.k(this.f12001d, new n(uri, 1, null, 0L, 0L, -1L, null, 1, map), aVarA);
            this.f12000c.d(kVar, this, bVar.f11987c.getMinimumLoadableRetryCount(kVar.f23438c));
        }

        @Override // V3.j.a
        public final void c(V3.j.d dVar, long j10, long j11, boolean z10) {
            V3.k kVar = (V3.k) dVar;
            long j12 = kVar.f23436a;
            A a10 = kVar.f23439d;
            C1867q c1867q = new C1867q(kVar.f23437b, a10.f3706c, a10.f3707d, j10, j11, a10.f3705b);
            b bVar = b.this;
            bVar.f11987c.getClass();
            bVar.f11990f.b(c1867q, 4, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
        }

        public final void d(Uri uri) {
            this.f12006j = 0L;
            if (this.f12007k) {
                return;
            }
            V3.j jVar = this.f12000c;
            if (jVar.b() || jVar.f23422c != null) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = this.f12005h;
            if (jElapsedRealtime >= j10) {
                b(uri);
            } else {
                this.f12007k = true;
                b.this.f11992h.postDelayed(new X(this, 1, uri), j10 - jElapsedRealtime);
            }
        }

        @Override // V3.j.a
        public final void e(V3.j.d dVar, long j10, long j11, int i10) {
            C1867q c1867q;
            V3.k kVar = (V3.k) dVar;
            if (i10 == 0) {
                long j12 = kVar.f23436a;
                c1867q = new C1867q(kVar.f23437b, j10);
            } else {
                long j13 = kVar.f23436a;
                A a10 = kVar.f23439d;
                c1867q = new C1867q(kVar.f23437b, a10.f3706c, a10.f3707d, j10, j11, a10.f3705b);
            }
            b.this.f11990f.e(c1867q, kVar.f23438c, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // V3.j.a
        public final void f(V3.j.d dVar, long j10, long j11) {
            V3.k kVar = (V3.k) dVar;
            g gVar = (g) kVar.f23441f;
            n nVar = kVar.f23437b;
            A a10 = kVar.f23439d;
            C1867q c1867q = new C1867q(nVar, a10.f3706c, a10.f3707d, j10, j11, a10.f3705b);
            if (gVar instanceof d) {
                g((d) gVar, c1867q);
                b.this.f11990f.c(c1867q, 4, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
            } else {
                B b10 = B.b("Loaded playlist has unexpected type.");
                this.l = b10;
                b.this.f11990f.d(c1867q, 4, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, b10, true);
            }
            b.this.f11987c.getClass();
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
        public final void g(d dVar, C1867q c1867q) {
            long j10;
            long j11;
            boolean z10;
            E e10;
            d dVar2;
            int i10;
            int i11;
            E e11;
            d.e eVar;
            int i12;
            d dVar3;
            Uri uri;
            CopyOnWriteArrayList<j> copyOnWriteArrayList;
            boolean z11;
            long size;
            d dVar4;
            IOException lVar;
            boolean z12;
            V3.i.c cVar;
            Iterator<j> it;
            d dVar5;
            boolean z13;
            long j12;
            long j13;
            Iterator<j> it2;
            int size2;
            int size3;
            int size4;
            d dVar6 = this.f12002e;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f12003f = jElapsedRealtime;
            b bVar = b.this;
            bVar.getClass();
            if (dVar6 != null) {
                long j14 = dVar.f12022k;
                long j15 = dVar6.f12022k;
                if (j14 <= j15) {
                    boolean z14 = dVar6.f12025o;
                    E e12 = dVar6.f12029s;
                    E e13 = dVar6.f12028r;
                    boolean z15 = dVar.f12025o;
                    if (j14 < j15 || ((size2 = dVar.f12028r.size() - e13.size()) == 0 ? !((size3 = dVar.f12029s.size()) > (size4 = e12.size()) || (size3 == size4 && z15 && !z14)) : size2 <= 0)) {
                        dVar3 = (!z15 || z14) ? dVar6 : new d(dVar6.f12015d, dVar6.f12128a, dVar6.f12129b, dVar6.f12016e, dVar6.f12018g, dVar6.f12019h, dVar6.f12020i, dVar6.f12021j, dVar6.f12022k, dVar6.l, dVar6.f12023m, dVar6.f12024n, dVar6.f12130c, true, dVar6.f12026p, dVar6.f12027q, e13, e12, dVar6.f12032v, dVar6.f12030t, dVar6.w, dVar6.f12033x, dVar6.f12034y);
                    }
                }
                this.f12002e = dVar3;
                uri = this.f11998a;
                copyOnWriteArrayList = bVar.f11989e;
                z11 = dVar3.f12025o;
                if (dVar3 != dVar6) {
                    this.l = null;
                    this.f12004g = jElapsedRealtime;
                    if (uri.equals(bVar.f11981M)) {
                        if (bVar.f11982Q == null) {
                            bVar.f11983T = !z11;
                            bVar.f11984U = dVar3.f12019h;
                        }
                        bVar.f11982Q = dVar3;
                        bVar.f11993j.v(dVar3);
                    }
                    it2 = copyOnWriteArrayList.iterator();
                    while (it2.hasNext()) {
                        it2.next().onPlaylistChanged();
                    }
                } else if (!z11) {
                    size = dVar.f12022k + ((long) dVar.f12028r.size());
                    dVar4 = this.f12002e;
                    if (size < dVar4.f12022k) {
                        lVar = new k();
                        z12 = true;
                    } else {
                        if (jElapsedRealtime - this.f12004g > d0.e0(dVar4.f12023m) * 3.5d) {
                            lVar = new l();
                        } else {
                            lVar = null;
                        }
                        z12 = false;
                    }
                    if (lVar != null) {
                        this.l = lVar;
                        cVar = new V3.i.c(1, lVar);
                        it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            it.next().b(uri, cVar, z12);
                        }
                    }
                }
                dVar5 = this.f12002e;
                z13 = dVar5.f12032v.f12098e;
                j12 = dVar5.f12023m;
                if (z13) {
                    if (dVar5 == dVar6) {
                        j13 = dVar5.f12024n;
                        if (j13 != C.TIME_UNSET) {
                            j12 = j13 / 2;
                        } else {
                            j12 /= 2;
                        }
                    } else {
                        j12 = 0;
                    }
                } else if (dVar5 == dVar6) {
                    j12 /= 2;
                }
                this.f12005h = (d0.e0(j12) + jElapsedRealtime) - c1867q.f16797e;
                if (this.f12002e.f12025o) {
                }
                if (!uri.equals(bVar.f11981M) || this.f12008x) {
                    d(a());
                }
                return;
            }
            dVar.getClass();
            boolean z16 = dVar.f12026p;
            long j16 = dVar.f12022k;
            if (!z16) {
                d dVar7 = bVar.f11982Q;
                j10 = dVar7 != null ? dVar7.f12019h : 0L;
                if (dVar6 != null) {
                    E e14 = dVar6.f12028r;
                    int size5 = e14.size();
                    long j17 = dVar6.f12022k;
                    int i13 = (int) (j16 - j17);
                    d.e eVar2 = i13 < e14.size() ? (d.e) e14.get(i13) : null;
                    long j18 = dVar6.f12019h;
                    if (eVar2 != null) {
                        j10 = eVar2.f12088e + j18;
                    } else {
                        j11 = j16;
                        if (size5 == j11 - j17) {
                            j10 = j18 + dVar6.f12031u;
                        }
                    }
                }
                long j19 = j10;
                z10 = dVar.f12020i;
                e10 = dVar.f12028r;
                if (z10) {
                    i12 = dVar.f12021j;
                } else {
                    dVar2 = bVar.f11982Q;
                    if (dVar2 != null) {
                        i10 = dVar2.f12021j;
                    } else {
                        i10 = 0;
                    }
                    if (dVar6 == null) {
                        i11 = (int) (j11 - dVar6.f12022k);
                        e11 = dVar6.f12028r;
                        if (i11 < e11.size()) {
                            eVar = (d.e) e11.get(i11);
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            i10 = (dVar6.f12021j + eVar.f12087d) - ((d.e) e10.get(0)).f12087d;
                        }
                    }
                    i12 = i10;
                }
                dVar3 = new d(dVar.f12015d, dVar.f12128a, dVar.f12129b, dVar.f12016e, dVar.f12018g, j19, true, i12, dVar.f12022k, dVar.l, dVar.f12023m, dVar.f12024n, dVar.f12130c, dVar.f12025o, dVar.f12026p, dVar.f12027q, e10, dVar.f12029s, dVar.f12032v, dVar.f12030t, dVar.w, dVar.f12033x, dVar.f12034y);
                this.f12002e = dVar3;
                uri = this.f11998a;
                copyOnWriteArrayList = bVar.f11989e;
                z11 = dVar3.f12025o;
                if (dVar3 != dVar6) {
                    this.l = null;
                    this.f12004g = jElapsedRealtime;
                    if (uri.equals(bVar.f11981M)) {
                        if (bVar.f11982Q == null) {
                            bVar.f11983T = !z11;
                            bVar.f11984U = dVar3.f12019h;
                        }
                        bVar.f11982Q = dVar3;
                        bVar.f11993j.v(dVar3);
                    }
                    it2 = copyOnWriteArrayList.iterator();
                    while (it2.hasNext()) {
                        it2.next().onPlaylistChanged();
                    }
                } else if (!z11) {
                    size = dVar.f12022k + ((long) dVar.f12028r.size());
                    dVar4 = this.f12002e;
                    if (size < dVar4.f12022k) {
                        lVar = new k();
                        z12 = true;
                    } else {
                        if (jElapsedRealtime - this.f12004g > d0.e0(dVar4.f12023m) * 3.5d) {
                            lVar = new l();
                        } else {
                            lVar = null;
                        }
                        z12 = false;
                    }
                    if (lVar != null) {
                        this.l = lVar;
                        cVar = new V3.i.c(1, lVar);
                        it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            it.next().b(uri, cVar, z12);
                        }
                    }
                }
                dVar5 = this.f12002e;
                z13 = dVar5.f12032v.f12098e;
                j12 = dVar5.f12023m;
                if (z13) {
                    if (dVar5 == dVar6) {
                        j12 /= 2;
                    }
                } else if (dVar5 == dVar6) {
                    j13 = dVar5.f12024n;
                    if (j13 != C.TIME_UNSET) {
                        j12 = j13 / 2;
                    } else {
                        j12 /= 2;
                    }
                } else {
                    j12 = 0;
                }
                this.f12005h = (d0.e0(j12) + jElapsedRealtime) - c1867q.f16797e;
                if (this.f12002e.f12025o) {
                    if (uri.equals(bVar.f11981M)) {
                    }
                    d(a());
                }
            }
            j10 = dVar.f12019h;
            j11 = j16;
            long j110 = j10;
            z10 = dVar.f12020i;
            e10 = dVar.f12028r;
            if (z10) {
                i12 = dVar.f12021j;
            } else {
                dVar2 = bVar.f11982Q;
                if (dVar2 != null) {
                    i10 = dVar2.f12021j;
                } else {
                    i10 = 0;
                }
                if (dVar6 == null) {
                    i11 = (int) (j11 - dVar6.f12022k);
                    e11 = dVar6.f12028r;
                    if (i11 < e11.size()) {
                        eVar = (d.e) e11.get(i11);
                    } else {
                        eVar = null;
                    }
                    if (eVar != null) {
                        i10 = (dVar6.f12021j + eVar.f12087d) - ((d.e) e10.get(0)).f12087d;
                    }
                }
                i12 = i10;
            }
            dVar3 = new d(dVar.f12015d, dVar.f12128a, dVar.f12129b, dVar.f12016e, dVar.f12018g, j110, true, i12, dVar.f12022k, dVar.l, dVar.f12023m, dVar.f12024n, dVar.f12130c, dVar.f12025o, dVar.f12026p, dVar.f12027q, e10, dVar.f12029s, dVar.f12032v, dVar.f12030t, dVar.w, dVar.f12033x, dVar.f12034y);
            this.f12002e = dVar3;
            uri = this.f11998a;
            copyOnWriteArrayList = bVar.f11989e;
            z11 = dVar3.f12025o;
            if (dVar3 != dVar6) {
                this.l = null;
                this.f12004g = jElapsedRealtime;
                if (uri.equals(bVar.f11981M)) {
                    if (bVar.f11982Q == null) {
                        bVar.f11983T = !z11;
                        bVar.f11984U = dVar3.f12019h;
                    }
                    bVar.f11982Q = dVar3;
                    bVar.f11993j.v(dVar3);
                }
                it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    it2.next().onPlaylistChanged();
                }
            } else if (!z11) {
                size = dVar.f12022k + ((long) dVar.f12028r.size());
                dVar4 = this.f12002e;
                if (size < dVar4.f12022k) {
                    lVar = new k();
                    z12 = true;
                } else {
                    if (jElapsedRealtime - this.f12004g > d0.e0(dVar4.f12023m) * 3.5d) {
                        lVar = new l();
                    } else {
                        lVar = null;
                    }
                    z12 = false;
                }
                if (lVar != null) {
                    this.l = lVar;
                    cVar = new V3.i.c(1, lVar);
                    it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        it.next().b(uri, cVar, z12);
                    }
                }
            }
            dVar5 = this.f12002e;
            z13 = dVar5.f12032v.f12098e;
            j12 = dVar5.f12023m;
            if (z13) {
                if (dVar5 == dVar6) {
                    j12 /= 2;
                }
            } else if (dVar5 == dVar6) {
                j13 = dVar5.f12024n;
                if (j13 != C.TIME_UNSET) {
                    j12 = j13 / 2;
                } else {
                    j12 /= 2;
                }
            } else {
                j12 = 0;
            }
            this.f12005h = (d0.e0(j12) + jElapsedRealtime) - c1867q.f16797e;
            if (this.f12002e.f12025o) {
                if (uri.equals(bVar.f11981M)) {
                }
                d(a());
            }
        }

        @Override // V3.j.a
        public final V3.j.b j(V3.j.d dVar, long j10, long j11, IOException iOException, int i10) {
            V3.k kVar = (V3.k) dVar;
            long j12 = kVar.f23436a;
            A a10 = kVar.f23439d;
            Uri uri = a10.f3706c;
            C1867q c1867q = new C1867q(kVar.f23437b, uri, a10.f3707d, j10, j11, a10.f3705b);
            boolean z10 = uri.getQueryParameter("_HLS_msn") != null;
            boolean z11 = iOException instanceof h.a;
            V3.j.b bVar = V3.j.f23418e;
            Uri uri2 = this.f11998a;
            b bVar2 = b.this;
            int i11 = kVar.f23438c;
            if (z10 || z11) {
                int i12 = iOException instanceof w ? ((w) iOException).f3811c : Log.LOG_LEVEL_OFF;
                if (z11 || i12 == 400 || i12 == 503) {
                    this.f12005h = SystemClock.elapsedRealtime();
                    d(uri2);
                    z.a aVar = bVar2.f11990f;
                    int i13 = d0.f1720a;
                    aVar.d(c1867q, i11, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, iOException, true);
                    return bVar;
                }
            }
            V3.i.c cVar = new V3.i.c(i10, iOException);
            Iterator<j> it = bVar2.f11989e.iterator();
            boolean z12 = false;
            while (it.hasNext()) {
                z12 |= !it.next().b(uri2, cVar, false);
            }
            V3.h hVar = bVar2.f11987c;
            if (z12) {
                long jA = hVar.a(cVar);
                bVar = jA != C.TIME_UNSET ? new V3.j.b(0, jA) : V3.j.f23419f;
            }
            int i14 = bVar.f23423a;
            boolean z13 = i14 == 0 || i14 == 1;
            bVar2.f11990f.d(c1867q, i11, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, iOException, !z13);
            if (!z13) {
                hVar.getClass();
            }
            return bVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f12010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashMap f12011b;

        public c(m mVar) {
            this.f12010a = mVar;
            HashMap map = new HashMap();
            Iterator it = L.y(mVar.f12219b.keySet()).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Uri uri = mVar.f12219b.get(str);
                uri.getClass();
                map.put(uri, b.this.new C0112b(uri, str));
            }
            this.f12011b = map;
        }

        public static d a(c cVar, Uri uri) {
            HashMap map = cVar.f12011b;
            F3.m.y(map.containsKey(uri));
            C0112b c0112b = (C0112b) map.get(uri);
            c0112b.getClass();
            return c0112b.f12002e;
        }

        public static void b(c cVar, Uri uri, boolean z10) {
            HashMap map = cVar.f12011b;
            F3.m.y(map.containsKey(uri));
            C0112b c0112b = (C0112b) map.get(uri);
            c0112b.getClass();
            c0112b.d(z10 ? c0112b.a() : c0112b.f11998a);
        }

        public static boolean c(c cVar, Uri uri, long j10) {
            HashMap map = cVar.f12011b;
            F3.m.y(map.containsKey(uri));
            C0112b c0112b = (C0112b) map.get(uri);
            c0112b.getClass();
            c0112b.f12006j = SystemClock.elapsedRealtime() + j10;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Iterator it = map.values().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                b bVar = b.this;
                if (!zHasNext) {
                    Uri uri2 = bVar.f11981M;
                    if (uri2 == null || uri.equals(uri2)) {
                        E<m> e10 = bVar.f11995x;
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        boolean z10 = false;
                        for (int i10 = 0; i10 < e10.size(); i10++) {
                            Uri uriC = e10.get(i10).c();
                            c cVar2 = bVar.f11988d.get(uriC);
                            cVar2.getClass();
                            HashMap map2 = cVar2.f12011b;
                            F3.m.y(map2.containsKey(uriC));
                            C0112b c0112b2 = (C0112b) map2.get(uriC);
                            c0112b2.getClass();
                            if (jElapsedRealtime2 > c0112b2.f12006j) {
                                bVar.f11981M = uriC;
                                Uri uriK = bVar.k(uriC);
                                F3.m.y(map2.containsKey(uriC));
                                C0112b c0112b3 = (C0112b) map2.get(uriC);
                                c0112b3.getClass();
                                c0112b3.d(uriK);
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
                C0112b c0112b4 = (C0112b) it.next();
                String str = c0112b4.f11999b;
                m mVar = cVar.f12010a;
                if (!str.equals(mVar.f12221d) && jElapsedRealtime > c0112b4.f12006j) {
                    Uri uriC2 = mVar.c();
                    HashMap<String, Uri> map3 = mVar.f12219b;
                    String str2 = c0112b4.f11999b;
                    F3.m.y(map3.containsKey(str2));
                    mVar.f12221d = str2;
                    if (uriC2.equals(bVar.f11981M)) {
                        bVar.o(c0112b4.f11998a);
                    }
                    C0112b c0112b5 = (C0112b) map.get(uriC2);
                    c0112b5.getClass();
                    c0112b4.f12008x = c0112b5.f12008x;
                    c0112b5.f12008x = false;
                    return true;
                }
            }
        }
    }

    public b(L3.c cVar, V3.h hVar, i iVar) {
        this.f11985a = cVar;
        this.f11986b = iVar;
        this.f11987c = hVar;
    }

    public final void a(List<m> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            m mVar = list.get(i10);
            c cVar = new c(mVar);
            Iterator it = L.y(mVar.f12219b.values()).iterator();
            while (it.hasNext()) {
                this.f11988d.put((Uri) it.next(), cVar);
            }
        }
    }

    public final void b(Uri uri) {
        c cVar = this.f11988d.get(uri);
        if (cVar != null) {
            HashMap map = cVar.f12011b;
            F3.m.y(map.containsKey(uri));
            C0112b c0112b = (C0112b) map.get(uri);
            c0112b.getClass();
            c0112b.f12008x = false;
        }
    }

    @Override // V3.j.a
    public final void c(V3.j.d dVar, long j10, long j11, boolean z10) {
        V3.k kVar = (V3.k) dVar;
        long j12 = kVar.f23436a;
        A a10 = kVar.f23439d;
        C1867q c1867q = new C1867q(kVar.f23437b, a10.f3706c, a10.f3707d, j10, j11, a10.f3705b);
        this.f11987c.getClass();
        this.f11990f.b(c1867q, 4, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
    }

    public final boolean d(Uri uri, long j10) {
        c cVar = this.f11988d.get(uri);
        if (cVar != null) {
            return c.c(cVar, uri, j10);
        }
        return false;
    }

    @Override // V3.j.a
    public final void e(V3.j.d dVar, long j10, long j11, int i10) {
        C1867q c1867q;
        V3.k kVar = (V3.k) dVar;
        if (i10 == 0) {
            long j12 = kVar.f23436a;
            c1867q = new C1867q(kVar.f23437b, j10);
        } else {
            long j13 = kVar.f23436a;
            A a10 = kVar.f23439d;
            c1867q = new C1867q(kVar.f23437b, a10.f3706c, a10.f3707d, j10, j11, a10.f3705b);
        }
        this.f11990f.e(c1867q, kVar.f23438c, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // V3.j.a
    public final void f(V3.j.d dVar, long j10, long j11) {
        f fVar;
        V3.k kVar = (V3.k) dVar;
        g gVar = (g) kVar.f23441f;
        boolean z10 = gVar instanceof d;
        if (z10) {
            String str = gVar.f12128a;
            f fVar2 = f.f12099p;
            Uri uri = Uri.parse(str);
            r.a aVar = new r.a();
            aVar.f86947a = "0";
            aVar.f86958m = p509z3.A.n(MimeTypes.APPLICATION_M3U8);
            List listSingletonList = Collections.singletonList(new f.c(uri, new r(aVar), null, null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            Map map = Collections.EMPTY_MAP;
            fVar = new f(listSingletonList, null);
        } else {
            fVar = (f) gVar;
        }
        this.f11994k = fVar;
        try {
            this.f11995x = m.b(fVar.f12101e);
            this.f11996y = m.a(fVar.f12102f);
            this.f11979H = m.a(fVar.f12103g);
            this.f11980L = m.a(fVar.f12104h);
            m mVar = this.f11995x.get(0);
            for (int i10 = 0; i10 < this.f11995x.size(); i10++) {
                m mVar2 = this.f11995x.get(i10);
                if ((mVar2.f12218a.f12222a.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
                    mVar = mVar2;
                    break;
                }
            }
            this.f11981M = mVar.c();
            this.f11989e.add(new a());
            a(this.f11995x);
            a(this.f11996y);
            a(this.f11979H);
            a(this.f11980L);
            n nVar = kVar.f23437b;
            A a10 = kVar.f23439d;
            C1867q c1867q = new C1867q(nVar, a10.f3706c, a10.f3707d, j10, j11, a10.f3705b);
            c cVar = this.f11988d.get(this.f11981M);
            cVar.getClass();
            if (z10) {
                Uri uri2 = kVar.f23439d.f3706c;
                HashMap map2 = cVar.f12011b;
                F3.m.y(map2.containsKey(uri2));
                C0112b c0112b = (C0112b) map2.get(uri2);
                c0112b.getClass();
                c0112b.g((d) gVar, c1867q);
            } else {
                c.b(cVar, this.f11981M, false);
            }
            this.f11987c.getClass();
            this.f11990f.c(c1867q, 4, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
        } catch (B e10) {
            this.l = e10;
        }
    }

    public final d g(Uri uri, boolean z10) {
        HashMap<Uri, c> map = this.f11988d;
        c cVar = map.get(uri);
        if (cVar == null) {
            return null;
        }
        d dVarA = c.a(cVar, uri);
        if (dVarA != null && z10) {
            o(uri);
            c cVar2 = map.get(uri);
            cVar2.getClass();
            HashMap map2 = cVar2.f12011b;
            F3.m.y(map2.containsKey(uri));
            C0112b c0112b = (C0112b) map2.get(uri);
            c0112b.getClass();
            if (!c0112b.f12008x) {
                F3.m.y(map2.containsKey(uri));
                C0112b c0112b2 = (C0112b) map2.get(uri);
                c0112b2.getClass();
                c0112b2.f12008x = true;
                d dVarA2 = c.a(cVar2, uri);
                if (dVarA2 != null && !dVarA2.f12025o) {
                    c.b(cVar2, uri, true);
                }
            }
        }
        return dVarA;
    }

    public final m h(Uri uri) {
        c cVar = this.f11988d.get(uri);
        if (cVar != null) {
            return cVar.f12010a;
        }
        return null;
    }

    public final E i(int i10) {
        if (i10 == 0) {
            return this.f11995x;
        }
        if (i10 == 1) {
            return this.f11996y;
        }
        if (i10 == 2) {
            return this.f11979H;
        }
        if (i10 != 3) {
            return null;
        }
        return this.f11980L;
    }

    @Override // V3.j.a
    public final V3.j.b j(V3.j.d dVar, long j10, long j11, IOException iOException, int i10) {
        long jMin;
        V3.k kVar = (V3.k) dVar;
        long j12 = kVar.f23436a;
        A a10 = kVar.f23439d;
        C1867q c1867q = new C1867q(kVar.f23437b, a10.f3706c, a10.f3707d, j10, j11, a10.f3705b);
        this.f11987c.getClass();
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i10 - 1) * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 5000);
                break;
            }
            if ((cause instanceof B) || (cause instanceof FileNotFoundException) || (cause instanceof t) || (cause instanceof V3.j.g) || ((cause instanceof F3.k) && ((F3.k) cause).f3751a == 2008)) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        boolean z10 = jMin == C.TIME_UNSET;
        long j13 = jMin;
        this.f11990f.d(c1867q, kVar.f23438c, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, iOException, z10);
        return z10 ? V3.j.f23419f : new V3.j.b(0, j13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Uri k(Uri uri) {
        d.C0113d c0113d;
        d dVar = this.f11982Q;
        if (dVar == null || !dVar.f12032v.f12098e || (c0113d = (d.C0113d) dVar.f12030t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(c0113d.f12080b));
        int i10 = c0113d.f12081c;
        if (i10 != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i10));
        }
        return builderBuildUpon.build();
    }

    public final boolean l(m mVar, long j10) {
        c cVar = this.f11988d.get(mVar.c());
        if (cVar == null) {
            return false;
        }
        Iterator it = cVar.f12011b.values().iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            z10 &= j10 <= ((C0112b) it.next()).f12006j;
        }
        return z10;
    }

    public final boolean m(Uri uri, long j10) {
        c cVar = this.f11988d.get(uri);
        if (cVar != null) {
            HashMap map = cVar.f12011b;
            F3.m.y(map.containsKey(uri));
            C0112b c0112b = (C0112b) map.get(uri);
            c0112b.getClass();
            if (j10 <= c0112b.f12006j) {
                return true;
            }
        }
        return false;
    }

    public final boolean n(Uri uri) {
        int i10;
        c cVar = this.f11988d.get(uri);
        if (cVar == null) {
            return false;
        }
        HashMap map = cVar.f12011b;
        F3.m.y(map.containsKey(uri));
        C0112b c0112b = (C0112b) map.get(uri);
        c0112b.getClass();
        if (c0112b.f12002e == null) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jMax = Math.max(30000L, d0.e0(c0112b.f12002e.f12031u));
        d dVar = c0112b.f12002e;
        return dVar.f12025o || (i10 = dVar.f12015d) == 2 || i10 == 1 || c0112b.f12003f + jMax > jElapsedRealtime;
    }

    public final void o(Uri uri) {
        if (uri.equals(this.f11981M)) {
            return;
        }
        List<f.c> list = this.f11994k.f12101e;
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (uri.equals(list.get(i10).f12119a)) {
                d dVar = this.f11982Q;
                if (dVar == null || !dVar.f12025o) {
                    this.f11981M = uri;
                    c cVar = this.f11988d.get(uri);
                    cVar.getClass();
                    d dVarA = c.a(cVar, uri);
                    if (dVarA != null && dVarA.f12025o) {
                        this.f11982Q = dVarA;
                        this.f11993j.v(dVarA);
                        return;
                    }
                    Uri uriK = k(uri);
                    HashMap map = cVar.f12011b;
                    F3.m.y(map.containsKey(uri));
                    C0112b c0112b = (C0112b) map.get(uri);
                    c0112b.getClass();
                    c0112b.d(uriK);
                    return;
                }
                return;
            }
        }
    }

    public final void p(Uri uri) throws IOException {
        IOException iOException;
        c cVar = this.f11988d.get(uri);
        if (cVar != null) {
            HashMap map = cVar.f12011b;
            F3.m.y(map.containsKey(uri));
            C0112b c0112b = (C0112b) map.get(uri);
            c0112b.getClass();
            V3.j jVar = c0112b.f12000c;
            IOException iOException2 = jVar.f23422c;
            if (iOException2 != null) {
                throw iOException2;
            }
            V3.j.c<? extends V3.j.d> cVar2 = jVar.f23421b;
            if (cVar2 != null && (iOException = cVar2.f23429e) != null && cVar2.f23430f > cVar2.f23425a) {
                throw iOException;
            }
            IOException iOException3 = c0112b.l;
            if (iOException3 != null) {
                throw iOException3;
            }
        }
    }

    public final void q(Uri uri) {
        c cVar = this.f11988d.get(uri);
        if (cVar != null) {
            c.b(cVar, uri, true);
        }
    }
}

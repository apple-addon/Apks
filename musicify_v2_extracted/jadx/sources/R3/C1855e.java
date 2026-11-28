package R3;

import C3.d0;
import com.apple.android.music.playback.model.PlaybackSource;
import java.io.IOException;
import java.util.ArrayList;
import p509z3.C7038a;
import p509z3.C7059w;

/* JADX INFO: renamed from: R3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1855e extends V {
    public final long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f16722m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f16723n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f16724o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f16725p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f16726q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList<C1854d> f16727r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final z3.M.d f16728s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public b f16729t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f16730u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f16731v;
    public long w;

    /* JADX INFO: renamed from: R3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC1871v f16732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f16733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f16734c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f16735d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f16736e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f16737f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f16738g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f16739h;

        public a(InterfaceC1871v interfaceC1871v) {
            interfaceC1871v.getClass();
            this.f16732a = interfaceC1871v;
            this.f16735d = true;
            this.f16734c = Long.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: R3.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC1865o {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f16740f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f16741g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f16742h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f16743i;

        public b(p509z3.M m10, long j10, long j11, boolean z10) throws c {
            super(m10);
            if (j11 != Long.MIN_VALUE && j11 < j10) {
                throw new c(2, j10, j11);
            }
            boolean z11 = false;
            if (m10.h() != 1) {
                throw new c(0);
            }
            z3.M.d dVarM = m10.m(0, new z3.M.d(), 0L);
            long jMax = Math.max(0L, j10);
            if (!z10 && !dVarM.l && jMax != 0 && !dVarM.f86540i) {
                throw new c(1);
            }
            long jMax2 = j11 == Long.MIN_VALUE ? dVarM.f86544n : Math.max(0L, j11);
            long j12 = dVarM.f86544n;
            long j13 = com.google.android.exoplayer2.C.TIME_UNSET;
            if (j12 != com.google.android.exoplayer2.C.TIME_UNSET) {
                jMax2 = jMax2 > j12 ? j12 : jMax2;
                if (jMax > jMax2) {
                    jMax = jMax2;
                }
            }
            this.f16740f = jMax;
            this.f16741g = jMax2;
            this.f16742h = jMax2 != com.google.android.exoplayer2.C.TIME_UNSET ? jMax2 - jMax : j13;
            if (dVarM.f86541j && (jMax2 == com.google.android.exoplayer2.C.TIME_UNSET || (j12 != com.google.android.exoplayer2.C.TIME_UNSET && jMax2 == j12))) {
                z11 = true;
            }
            this.f16743i = z11;
        }

        @Override // R3.AbstractC1865o, p509z3.M
        public final z3.M.b f(int i10, z3.M.b bVar, boolean z10) {
            this.f16786e.f(0, bVar, z10);
            long j10 = bVar.f86508e - this.f16740f;
            long j11 = this.f16742h;
            long j12 = com.google.android.exoplayer2.C.TIME_UNSET;
            if (j11 != com.google.android.exoplayer2.C.TIME_UNSET) {
                j12 = j11 - j10;
            }
            bVar.i(bVar.f86504a, bVar.f86505b, 0, j12, j10, C7038a.f86695f, false);
            return bVar;
        }

        @Override // R3.AbstractC1865o, p509z3.M
        public final z3.M.d m(int i10, z3.M.d dVar, long j10) {
            this.f16786e.m(0, dVar, 0L);
            long j11 = dVar.f86547q;
            long j12 = this.f16740f;
            dVar.f86547q = j11 + j12;
            dVar.f86544n = this.f16742h;
            dVar.f86541j = this.f16743i;
            long j13 = dVar.f86543m;
            if (j13 != com.google.android.exoplayer2.C.TIME_UNSET) {
                long jMax = Math.max(j13, j12);
                dVar.f86543m = jMax;
                long j14 = this.f16741g;
                if (j14 != com.google.android.exoplayer2.C.TIME_UNSET) {
                    jMax = Math.min(jMax, j14);
                }
                dVar.f86543m = jMax - j12;
            }
            long jE0 = d0.e0(j12);
            long j15 = dVar.f86537f;
            if (j15 != com.google.android.exoplayer2.C.TIME_UNSET) {
                dVar.f86537f = j15 + jE0;
            }
            long j16 = dVar.f86538g;
            if (j16 != com.google.android.exoplayer2.C.TIME_UNSET) {
                dVar.f86538g = j16 + jE0;
            }
            return dVar;
        }
    }

    /* JADX INFO: renamed from: R3.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends IOException {
        public c(int i10) {
            this(i10, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET);
        }

        public c(int i10, long j10, long j11) {
            String str;
            StringBuilder sb2 = new StringBuilder("Illegal clipping: ");
            if (i10 != 0) {
                if (i10 == 1) {
                    str = "not seekable to start";
                } else if (i10 != 2) {
                    str = PlaybackSource.UNKNOWN;
                } else {
                    F3.m.y((j10 == com.google.android.exoplayer2.C.TIME_UNSET || j11 == com.google.android.exoplayer2.C.TIME_UNSET) ? false : true);
                    str = "start exceeds end. Start time: " + j10 + ", End time: " + j11;
                }
            } else {
                str = "invalid period count";
            }
            sb2.append(str);
            super(sb2.toString());
        }
    }

    public C1855e(a aVar) {
        super(aVar.f16732a);
        this.l = aVar.f16733b;
        this.f16722m = aVar.f16734c;
        this.f16723n = aVar.f16735d;
        this.f16724o = aVar.f16736e;
        this.f16725p = aVar.f16737f;
        this.f16726q = aVar.f16738g;
        this.f16727r = new ArrayList<>();
        this.f16728s = new z3.M.d();
    }

    @Override // R3.V
    public final void A(p509z3.M m10) {
        if (this.f16730u != null) {
            return;
        }
        D(m10);
    }

    public final void D(p509z3.M m10) {
        long j10;
        long j11;
        long j12;
        z3.M.d dVar = this.f16728s;
        m10.n(0, dVar);
        long j13 = dVar.f86547q;
        b bVar = this.f16729t;
        ArrayList<C1854d> arrayList = this.f16727r;
        long j14 = this.f16722m;
        if (bVar == null || arrayList.isEmpty() || this.f16724o) {
            boolean z10 = this.f16725p;
            j10 = this.l;
            if (z10) {
                long j15 = dVar.f86543m;
                j10 += j15;
                j11 = j15 + j14;
            } else {
                j11 = j14;
            }
            this.f16731v = j13 + j10;
            this.w = j14 == Long.MIN_VALUE ? Long.MIN_VALUE : j13 + j11;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                C1854d c1854d = arrayList.get(i10);
                long j16 = this.f16731v;
                long j17 = this.w;
                c1854d.f16716f = j16;
                c1854d.f16717g = j17;
            }
            j12 = j11;
        } else {
            j10 = this.f16731v - j13;
            j12 = j14 != Long.MIN_VALUE ? this.w - j13 : Long.MIN_VALUE;
        }
        try {
            b bVar2 = new b(m10, j10, j12, this.f16726q);
            this.f16729t = bVar2;
            s(bVar2);
        } catch (c e10) {
            this.f16730u = e10;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                arrayList.get(i11).f16718h = this.f16730u;
            }
        }
    }

    @Override // R3.InterfaceC1871v
    public final boolean g(C7059w c7059w) {
        InterfaceC1871v interfaceC1871v = this.f16700k;
        return interfaceC1871v.b().f86993e.equals(c7059w.f86993e) && interfaceC1871v.g(c7059w);
    }

    @Override // R3.InterfaceC1871v
    public final InterfaceC1870u h(InterfaceC1871v.b bVar, V3.b bVar2, long j10) {
        C1854d c1854d = new C1854d(this.f16700k.h(bVar, bVar2, j10), this.f16723n, this.f16731v, this.w);
        this.f16727r.add(c1854d);
        return c1854d;
    }

    @Override // R3.InterfaceC1871v
    public final void j(InterfaceC1870u interfaceC1870u) {
        ArrayList<C1854d> arrayList = this.f16727r;
        F3.m.y(arrayList.remove(interfaceC1870u));
        this.f16700k.j(((C1854d) interfaceC1870u).f16711a);
        if (!arrayList.isEmpty() || this.f16724o) {
            return;
        }
        b bVar = this.f16729t;
        bVar.getClass();
        D(bVar.f16786e);
    }

    @Override // R3.AbstractC1857g, R3.InterfaceC1871v
    public final void maybeThrowSourceInfoRefreshError() throws IOException {
        c cVar = this.f16730u;
        if (cVar != null) {
            throw cVar;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // R3.AbstractC1857g, R3.AbstractC1851a
    public final void t() {
        super.t();
        this.f16730u = null;
        this.f16729t = null;
    }
}

package p360R3;

import com.apple.android.music.playback.model.PlaybackSource;
import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.util.ArrayList;
import p047C3.C0519d0;
import p112F3.C1255m;
import p441V3.InterfaceC7028b;
import p987z3.AbstractC25712M;
import p987z3.C25722a;
import p987z3.C25744w;

/* JADX INFO: renamed from: R3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4982e extends AbstractC4977V {

    /* JADX INFO: renamed from: l */
    public final long f16932l;

    /* JADX INFO: renamed from: m */
    public final long f16933m;

    /* JADX INFO: renamed from: n */
    public final boolean f16934n;

    /* JADX INFO: renamed from: o */
    public final boolean f16935o;

    /* JADX INFO: renamed from: p */
    public final boolean f16936p;

    /* JADX INFO: renamed from: q */
    public final boolean f16937q;

    /* JADX INFO: renamed from: r */
    public final ArrayList<C4981d> f16938r;

    /* JADX INFO: renamed from: s */
    public final AbstractC25712M.d f16939s;

    /* JADX INFO: renamed from: t */
    public b f16940t;

    /* JADX INFO: renamed from: u */
    public c f16941u;

    /* JADX INFO: renamed from: v */
    public long f16942v;

    /* JADX INFO: renamed from: w */
    public long f16943w;

    /* JADX INFO: renamed from: R3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC4999v f16944a;

        /* JADX INFO: renamed from: b */
        public long f16945b;

        /* JADX INFO: renamed from: c */
        public long f16946c;

        /* JADX INFO: renamed from: d */
        public boolean f16947d;

        /* JADX INFO: renamed from: e */
        public boolean f16948e;

        /* JADX INFO: renamed from: f */
        public boolean f16949f;

        /* JADX INFO: renamed from: g */
        public boolean f16950g;

        /* JADX INFO: renamed from: h */
        public boolean f16951h;

        public a(InterfaceC4999v interfaceC4999v) {
            interfaceC4999v.getClass();
            this.f16944a = interfaceC4999v;
            this.f16947d = true;
            this.f16946c = Long.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: R3.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC4992o {

        /* JADX INFO: renamed from: f */
        public final long f16952f;

        /* JADX INFO: renamed from: g */
        public final long f16953g;

        /* JADX INFO: renamed from: h */
        public final long f16954h;

        /* JADX INFO: renamed from: i */
        public final boolean f16955i;

        public b(AbstractC25712M abstractC25712M, long j10, long j11, boolean z10) throws c {
            super(abstractC25712M);
            if (j11 != Long.MIN_VALUE && j11 < j10) {
                throw new c(2, j10, j11);
            }
            boolean z11 = false;
            if (abstractC25712M.mo3617h() != 1) {
                throw new c(0);
            }
            AbstractC25712M.d dVarMo3571m = abstractC25712M.mo3571m(0, new AbstractC25712M.d(), 0L);
            long jMax = Math.max(0L, j10);
            if (!z10 && !dVarMo3571m.f88464l && jMax != 0 && !dVarMo3571m.f88461i) {
                throw new c(1);
            }
            long jMax2 = j11 == Long.MIN_VALUE ? dVarMo3571m.f88466n : Math.max(0L, j11);
            long j12 = dVarMo3571m.f88466n;
            long j13 = C16311C.TIME_UNSET;
            if (j12 != C16311C.TIME_UNSET) {
                jMax2 = jMax2 > j12 ? j12 : jMax2;
                if (jMax > jMax2) {
                    jMax = jMax2;
                }
            }
            this.f16952f = jMax;
            this.f16953g = jMax2;
            this.f16954h = jMax2 != C16311C.TIME_UNSET ? jMax2 - jMax : j13;
            if (dVarMo3571m.f88462j && (jMax2 == C16311C.TIME_UNSET || (j12 != C16311C.TIME_UNSET && jMax2 == j12))) {
                z11 = true;
            }
            this.f16955i = z11;
        }

        @Override // p360R3.AbstractC4992o, p987z3.AbstractC25712M
        /* JADX INFO: renamed from: f */
        public final AbstractC25712M.b mo3567f(int i10, AbstractC25712M.b bVar, boolean z10) {
            this.f16998e.mo3567f(0, bVar, z10);
            long j10 = bVar.f88428e - this.f16952f;
            long j11 = this.f16954h;
            long j12 = C16311C.TIME_UNSET;
            if (j11 != C16311C.TIME_UNSET) {
                j12 = j11 - j10;
            }
            bVar.m32100i(bVar.f88424a, bVar.f88425b, 0, j12, j10, C25722a.f88621f, false);
            return bVar;
        }

        @Override // p360R3.AbstractC4992o, p987z3.AbstractC25712M
        /* JADX INFO: renamed from: m */
        public final AbstractC25712M.d mo3571m(int i10, AbstractC25712M.d dVar, long j10) {
            this.f16998e.mo3571m(0, dVar, 0L);
            long j11 = dVar.f88469q;
            long j12 = this.f16952f;
            dVar.f88469q = j11 + j12;
            dVar.f88466n = this.f16954h;
            dVar.f88462j = this.f16955i;
            long j13 = dVar.f88465m;
            if (j13 != C16311C.TIME_UNSET) {
                long jMax = Math.max(j13, j12);
                dVar.f88465m = jMax;
                long j14 = this.f16953g;
                if (j14 != C16311C.TIME_UNSET) {
                    jMax = Math.min(jMax, j14);
                }
                dVar.f88465m = jMax - j12;
            }
            long jM991e0 = C0519d0.m991e0(j12);
            long j15 = dVar.f88458f;
            if (j15 != C16311C.TIME_UNSET) {
                dVar.f88458f = j15 + jM991e0;
            }
            long j16 = dVar.f88459g;
            if (j16 != C16311C.TIME_UNSET) {
                dVar.f88459g = j16 + jM991e0;
            }
            return dVar;
        }
    }

    /* JADX INFO: renamed from: R3.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends IOException {
        public c(int i10) {
            this(i10, C16311C.TIME_UNSET, C16311C.TIME_UNSET);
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
                    C1255m.m2211y((j10 == C16311C.TIME_UNSET || j11 == C16311C.TIME_UNSET) ? false : true);
                    str = "start exceeds end. Start time: " + j10 + ", End time: " + j11;
                }
            } else {
                str = "invalid period count";
            }
            sb2.append(str);
            super(sb2.toString());
        }
    }

    public C4982e(a aVar) {
        super(aVar.f16944a);
        this.f16932l = aVar.f16945b;
        this.f16933m = aVar.f16946c;
        this.f16934n = aVar.f16947d;
        this.f16935o = aVar.f16948e;
        this.f16936p = aVar.f16949f;
        this.f16937q = aVar.f16950g;
        this.f16938r = new ArrayList<>();
        this.f16939s = new AbstractC25712M.d();
    }

    @Override // p360R3.AbstractC4977V
    /* JADX INFO: renamed from: A */
    public final void mo7257A(AbstractC25712M abstractC25712M) {
        if (this.f16941u != null) {
            return;
        }
        m7279D(abstractC25712M);
    }

    /* JADX INFO: renamed from: D */
    public final void m7279D(AbstractC25712M abstractC25712M) {
        long j10;
        long j11;
        long j12;
        AbstractC25712M.d dVar = this.f16939s;
        abstractC25712M.m32090n(0, dVar);
        long j13 = dVar.f88469q;
        b bVar = this.f16940t;
        ArrayList<C4981d> arrayList = this.f16938r;
        long j14 = this.f16933m;
        if (bVar == null || arrayList.isEmpty() || this.f16935o) {
            boolean z10 = this.f16936p;
            j10 = this.f16932l;
            if (z10) {
                long j15 = dVar.f88465m;
                j10 += j15;
                j11 = j15 + j14;
            } else {
                j11 = j14;
            }
            this.f16942v = j13 + j10;
            this.f16943w = j14 == Long.MIN_VALUE ? Long.MIN_VALUE : j13 + j11;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                C4981d c4981d = arrayList.get(i10);
                long j16 = this.f16942v;
                long j17 = this.f16943w;
                c4981d.f16926f = j16;
                c4981d.f16927g = j17;
            }
            j12 = j11;
        } else {
            j10 = this.f16942v - j13;
            j12 = j14 != Long.MIN_VALUE ? this.f16943w - j13 : Long.MIN_VALUE;
        }
        try {
            b bVar2 = new b(abstractC25712M, j10, j12, this.f16937q);
            this.f16940t = bVar2;
            m7275s(bVar2);
        } catch (c e10) {
            this.f16941u = e10;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                arrayList.get(i11).f16928h = this.f16941u;
            }
        }
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: g */
    public final boolean mo7199g(C25744w c25744w) {
        InterfaceC4999v interfaceC4999v = this.f16910k;
        return interfaceC4999v.mo7198b().f88929e.equals(c25744w.f88929e) && interfaceC4999v.mo7199g(c25744w);
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: h */
    public final InterfaceC4998u mo7200h(InterfaceC4999v.b bVar, InterfaceC7028b interfaceC7028b, long j10) {
        C4981d c4981d = new C4981d(this.f16910k.mo7200h(bVar, interfaceC7028b, j10), this.f16934n, this.f16942v, this.f16943w);
        this.f16938r.add(c4981d);
        return c4981d;
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: j */
    public final void mo7202j(InterfaceC4998u interfaceC4998u) {
        ArrayList<C4981d> arrayList = this.f16938r;
        C1255m.m2211y(arrayList.remove(interfaceC4998u));
        this.f16910k.mo7202j(((C4981d) interfaceC4998u).f16921a);
        if (!arrayList.isEmpty() || this.f16935o) {
            return;
        }
        b bVar = this.f16940t;
        bVar.getClass();
        m7279D(bVar.f16998e);
    }

    @Override // p360R3.AbstractC4984g, p360R3.InterfaceC4999v
    public final void maybeThrowSourceInfoRefreshError() throws IOException {
        c cVar = this.f16941u;
        if (cVar != null) {
            throw cVar;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // p360R3.AbstractC4984g, p360R3.AbstractC4978a
    /* JADX INFO: renamed from: t */
    public final void mo7204t() {
        super.mo7204t();
        this.f16941u = null;
        this.f16940t = null;
    }
}

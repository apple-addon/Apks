package X3;

import C3.C1000s;
import C3.C1005x;
import C3.InterfaceC0992j;
import C3.InterfaceC1001t;
import C3.L;
import C3.Q;
import C3.S;
import C3.T;
import C3.d0;
import I3.RunnableC1303y;
import J4.Y0;
import J4.Z0;
import Uf.l0;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import p509z3.C7049l;
import p509z3.U;
import p509z3.V;
import p509z3.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements V.b {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final ExecutorC2708b f25678u = new ExecutorC2708b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f25679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f25680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray<c> f25681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f25682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2711e f25683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Q f25684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CopyOnWriteArraySet<d> f25685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f25686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f25687i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public T<g> f25688j = new T<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p509z3.r f25689k;
    public InterfaceC1001t l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public n f25690m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Pair<Surface, L> f25691n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f25692o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f25693p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f25694q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f25695r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f25696s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f25697t;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f25698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final o f25699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public f f25700c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f25701d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f25703f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f25704g = 15000;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final p f25705h = new p();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Q f25702e = InterfaceC0992j.f1768a;

        public a(Context context, o oVar) {
            this.f25698a = context.getApplicationContext();
            this.f25699b = oVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements J.a {
        public b() {
        }

        @Override // X3.J.a
        public final void a() {
            Iterator<d> it = k.this.f25685g.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }

        @Override // X3.J.a
        public final void d() {
            Iterator<d> it = k.this.f25685g.iterator();
            while (it.hasNext()) {
                it.next().d();
            }
        }

        @Override // X3.J.a
        public final void onVideoSizeChanged(W w) {
            Iterator<d> it = k.this.f25685g.iterator();
            while (it.hasNext()) {
                it.next().onVideoSizeChanged(w);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements J, d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Uf.E<Object> f25708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p509z3.r f25709c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f25710d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f25711e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f25712f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public J.a f25713g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Executor f25714h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f25715i;

        public c(Context context) {
            this.f25707a = d0.J(context) ? 1 : 5;
            Uf.E.b bVar = Uf.E.f22670b;
            this.f25708b = l0.f22820e;
            this.f25711e = com.google.android.exoplayer2.C.TIME_UNSET;
            this.f25713g = J.a.f25574a;
            this.f25714h = k.f25678u;
        }

        @Override // X3.k.d
        public final void a() {
            J.a aVar = this.f25713g;
            Executor executor = this.f25714h;
            Objects.requireNonNull(aVar);
            executor.execute(new Z0(aVar, 2));
        }

        @Override // X3.J
        public final void b() {
            if (this.f25715i) {
                k.a(k.this, false);
                throw null;
            }
        }

        @Override // X3.J
        public final Surface c() {
            F3.m.y(this.f25715i);
            throw null;
        }

        @Override // X3.k.d
        public final void d() {
            J.a aVar = this.f25713g;
            Executor executor = this.f25714h;
            Objects.requireNonNull(aVar);
            executor.execute(new Y0(aVar, 1));
        }

        @Override // X3.J
        public final void e(long j10) {
            this.f25710d = j10;
        }

        @Override // X3.J
        public final void f() {
            long j10 = this.f25711e;
            k kVar = k.this;
            if (kVar.f25694q >= j10) {
                kVar.f25683e.f();
                kVar.f25695r = true;
            }
        }

        @Override // X3.J
        public final void g(List<Object> list) {
            if (this.f25708b.equals(list)) {
                return;
            }
            this.f25708b = Uf.E.y(list);
            p509z3.r rVar = this.f25709c;
            if (rVar != null) {
                w(rVar);
            }
        }

        @Override // X3.J
        public final boolean h(boolean z10) {
            boolean z11 = false;
            boolean z12 = z10 && this.f25715i;
            k kVar = k.this;
            if (z12 && kVar.f25692o == 0) {
                z11 = true;
            }
            return kVar.f25683e.f25580a.b(z11);
        }

        @Override // X3.J
        public final void i() {
            k kVar = k.this;
            int iH = kVar.f25688j.h();
            C2711e c2711e = kVar.f25683e;
            if (iH == 0) {
                c2711e.i();
                return;
            }
            T<g> t9 = new T<>();
            boolean z10 = true;
            while (kVar.f25688j.h() > 0) {
                g gVarE = kVar.f25688j.e();
                gVarE.getClass();
                if (z10) {
                    int i10 = gVarE.f25720b;
                    if (i10 == 0 || i10 == 1) {
                        gVarE = new g(gVarE.f25719a, 0, gVarE.f25721c);
                    } else {
                        c2711e.i();
                    }
                    z10 = false;
                }
                t9.a(gVarE.f25721c, gVarE);
            }
            kVar.f25688j = t9;
        }

        @Override // X3.J
        public final boolean isEnded() {
            if (!this.f25715i) {
                return false;
            }
            k kVar = k.this;
            return kVar.f25692o == 0 && kVar.f25695r && kVar.f25683e.isEnded();
        }

        @Override // X3.J
        public final boolean isInitialized() {
            return this.f25715i;
        }

        @Override // X3.J
        public final void j(float f10) {
            k kVar = k.this;
            kVar.f25687i.c(f10);
            kVar.f25683e.j(f10);
        }

        @Override // X3.J
        public final void k(p509z3.r rVar, long j10, int i10, List list) {
            F3.m.y(this.f25715i);
            this.f25708b = Uf.E.y(list);
            this.f25709c = rVar;
            k kVar = k.this;
            kVar.f25695r = false;
            w(rVar);
            long j11 = this.f25711e;
            boolean z10 = j11 == com.google.android.exoplayer2.C.TIME_UNSET;
            if (kVar.f25682d || z10) {
                long j12 = z10 ? -4611686018427387904L : j11 + 1;
                kVar.f25688j.a(j12, new g(j10 + this.f25710d, i10, j12));
            }
        }

        @Override // X3.J
        public final void l() {
            k kVar = k.this;
            if (kVar.f25682d) {
                kVar.f25683e.l();
            }
        }

        @Override // X3.J
        public final void m() {
            k kVar = k.this;
            if (kVar.f25682d) {
                kVar.f25683e.m();
            }
        }

        @Override // X3.J
        public final void n(int i10) {
            k.this.f25683e.n(i10);
        }

        @Override // X3.J
        public final void o() {
            k kVar = k.this;
            kVar.getClass();
            L l = L.f1641c;
            kVar.b(null, l.f1642a, l.f1643b);
            kVar.f25691n = null;
        }

        @Override // X3.k.d
        public final void onVideoSizeChanged(W w) {
            this.f25714h.execute(new l(this.f25713g, 0, w));
        }

        @Override // X3.J
        public final void p(Surface surface, L l) {
            k kVar = k.this;
            Pair<Surface, L> pair = kVar.f25691n;
            if (pair != null && ((Surface) pair.first).equals(surface) && ((L) kVar.f25691n.second).equals(l)) {
                return;
            }
            kVar.f25691n = Pair.create(surface, l);
            kVar.b(surface, l.f1642a, l.f1643b);
        }

        @Override // X3.J
        public final void q(boolean z10) {
            boolean z11 = this.f25715i;
            k kVar = k.this;
            if (z11) {
                throw null;
            }
            this.f25711e = com.google.android.exoplayer2.C.TIME_UNSET;
            k.a(kVar, z10);
        }

        @Override // X3.J
        public final boolean r(long j10, C2715i.a aVar) {
            int i10;
            F3.m.y(this.f25715i);
            long j11 = j10 + this.f25710d;
            k kVar = k.this;
            p pVar = kVar.f25687i;
            long j12 = pVar.f25741a;
            long j13 = j12 == com.google.android.exoplayer2.C.TIME_UNSET ? -9223372036854775807L : (long) (((j11 - j12) * pVar.f25743c) + pVar.f25742b);
            if (j13 != com.google.android.exoplayer2.C.TIME_UNSET) {
                long j14 = kVar.f25686h;
                if (j14 != com.google.android.exoplayer2.C.TIME_UNSET && j13 < j14 && (i10 = this.f25712f) < 2) {
                    this.f25712f = i10 + 1;
                    aVar.b();
                    return true;
                }
            }
            int i11 = kVar.f25696s;
            if (i11 == -1 || i11 != kVar.f25697t) {
                return false;
            }
            throw null;
        }

        @Override // X3.J
        public final void release() {
            k kVar = k.this;
            if (kVar.f25693p == 2) {
                return;
            }
            InterfaceC1001t interfaceC1001t = kVar.l;
            if (interfaceC1001t != null) {
                interfaceC1001t.b();
            }
            kVar.f25691n = null;
            kVar.f25693p = 2;
        }

        @Override // X3.J
        public final void render(long j10, long j11) throws J.c {
            k.this.f25683e.render(j10 + this.f25710d, j11);
        }

        @Override // X3.J
        public final void s(C2714h c2714h, Zf.h hVar) {
            this.f25713g = c2714h;
            this.f25714h = hVar;
        }

        @Override // X3.J
        public final void t(n nVar) {
            k kVar = k.this;
            kVar.f25690m = nVar;
            kVar.f25683e.f25589j = nVar;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x005c  */
        /* JADX WARN: Code duplicated, block: B:28:0x005f A[Catch: a -> 0x005a, TryCatch #0 {a -> 0x005a, blocks: (B:14:0x0030, B:17:0x0038, B:23:0x0044, B:28:0x005f, B:30:0x0063, B:41:0x007d, B:42:0x0080, B:35:0x006e), top: B:47:0x0030 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x0063 A[Catch: a -> 0x005a, TryCatch #0 {a -> 0x005a, blocks: (B:14:0x0030, B:17:0x0038, B:23:0x0044, B:28:0x005f, B:30:0x0063, B:41:0x007d, B:42:0x0080, B:35:0x006e), top: B:47:0x0030 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x006a  */
        /* JADX WARN: Code duplicated, block: B:34:0x006c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:35:0x006e A[Catch: a -> 0x005a, TryCatch #0 {a -> 0x005a, blocks: (B:14:0x0030, B:17:0x0038, B:23:0x0044, B:28:0x005f, B:30:0x0063, B:41:0x007d, B:42:0x0080, B:35:0x006e), top: B:47:0x0030 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x0076  */
        /* JADX WARN: Code duplicated, block: B:39:0x0079  */
        /* JADX WARN: Code duplicated, block: B:41:0x007d A[Catch: a -> 0x005a, TryCatch #0 {a -> 0x005a, blocks: (B:14:0x0030, B:17:0x0038, B:23:0x0044, B:28:0x005f, B:30:0x0063, B:41:0x007d, B:42:0x0080, B:35:0x006e), top: B:47:0x0030 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x0080 A[Catch: a -> 0x005a, TRY_LEAVE, TryCatch #0 {a -> 0x005a, blocks: (B:14:0x0030, B:17:0x0038, B:23:0x0044, B:28:0x005f, B:30:0x0063, B:41:0x007d, B:42:0x0080, B:35:0x006e), top: B:47:0x0030 }] */
        /* JADX WARN: Instruction removed from duplicated block: B:42:0x0080, please report this as an issue */
        @Override // X3.J
        public final boolean u(p509z3.r rVar) throws J.c {
            boolean zC = true;
            F3.m.y(!this.f25715i);
            k kVar = k.this;
            F3.m.y(kVar.f25693p == 0);
            C7049l c7049l = rVar.f86883E;
            if (c7049l == null || !c7049l.d()) {
                c7049l = C7049l.f86771h;
            }
            int i10 = c7049l.f86779c;
            if (i10 == 7) {
                try {
                    int i11 = Build.VERSION.SDK_INT;
                    if (i11 >= 34) {
                        if (i10 == 6) {
                            if (Build.VERSION.SDK_INT >= 33 || !C1000s.c("EGL_EXT_gl_colorspace_bt2020_pq")) {
                                zC = false;
                            }
                        } else if (i10 == 7) {
                            zC = C1000s.c("EGL_EXT_gl_colorspace_bt2020_hlg");
                        }
                        if (!zC) {
                            Locale locale = Locale.US;
                            C1005x.g("Color transfer " + i10 + " is not supported. Falling back to OpenGl tone mapping.");
                            c7049l = C7049l.f86771h;
                        } else if (i10 != 2 || i10 == 10) {
                            c7049l = C7049l.f86771h;
                        }
                    } else {
                        if (i11 >= 33 && C1000s.c("EGL_EXT_gl_colorspace_bt2020_pq")) {
                            c7049l = new C7049l(c7049l.f86777a, c7049l.f86778b, 6, c7049l.f86781e, c7049l.f86782f, c7049l.f86780d);
                        } else {
                            if (i10 == 6) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    zC = false;
                                } else {
                                    zC = false;
                                }
                            } else if (i10 == 7) {
                                zC = C1000s.c("EGL_EXT_gl_colorspace_bt2020_hlg");
                            }
                            if (!zC) {
                                Locale locale2 = Locale.US;
                                C1005x.g("Color transfer " + i10 + " is not supported. Falling back to OpenGl tone mapping.");
                                c7049l = C7049l.f86771h;
                            } else if (i10 != 2) {
                                c7049l = C7049l.f86771h;
                            } else {
                                c7049l = C7049l.f86771h;
                            }
                        }
                    }
                } catch (C1000s.a e10) {
                    throw new J.c(e10, rVar);
                }
            } else {
                if (i10 == 6) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        zC = false;
                    } else {
                        zC = false;
                    }
                } else if (i10 == 7) {
                    zC = C1000s.c("EGL_EXT_gl_colorspace_bt2020_hlg");
                }
                if (!zC) {
                    Locale locale3 = Locale.US;
                    C1005x.g("Color transfer " + i10 + " is not supported. Falling back to OpenGl tone mapping.");
                    c7049l = C7049l.f86771h;
                } else if (i10 != 2) {
                    c7049l = C7049l.f86771h;
                } else {
                    c7049l = C7049l.f86771h;
                }
            }
            Looper looperMyLooper = Looper.myLooper();
            looperMyLooper.getClass();
            S sCreateHandler = kVar.f25684f.createHandler(looperMyLooper, null);
            kVar.l = sCreateHandler;
            kVar.f25680b.a(kVar.f25679a, c7049l, kVar, new I3.T(sCreateHandler)).f();
            throw null;
        }

        @Override // X3.J
        public final void v(boolean z10) {
            k kVar = k.this;
            if (kVar.f25682d) {
                kVar.f25683e.v(z10);
            }
        }

        public final void w(p509z3.r rVar) {
            z3.r.a aVarA = rVar.a();
            C7049l c7049l = rVar.f86883E;
            if (c7049l == null || !c7049l.d()) {
                c7049l = C7049l.f86771h;
            }
            aVarA.f86929D = c7049l;
            aVarA.a();
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements U.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Tf.r<Class<?>> f25717a = Tf.s.a(new m());
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements V.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f25718a = new e();

        @Override // z3.V.a
        public final V a(Context context, C7049l c7049l, V.b bVar, I3.T t9) {
            try {
                return ((V.a) Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory").getConstructor(U.b.class).newInstance(this.f25718a)).a(context, c7049l, bVar, t9);
            } catch (Exception e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f25719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f25721c;

        public g(long j10, int i10, long j11) {
            this.f25719a = j10;
            this.f25720b = i10;
            this.f25721c = j11;
        }
    }

    public k(a aVar) {
        this.f25679a = aVar.f25698a;
        f fVar = aVar.f25700c;
        fVar.getClass();
        this.f25680b = fVar;
        this.f25681c = new SparseArray<>();
        Uf.E.b bVar = Uf.E.f22670b;
        l0 l0Var = l0.f22820e;
        this.f25682d = aVar.f25701d;
        Q q2 = aVar.f25702e;
        this.f25684f = q2;
        long j10 = aVar.f25704g;
        this.f25686h = j10 != com.google.android.exoplayer2.C.TIME_UNSET ? -j10 : -9223372036854775807L;
        p pVar = aVar.f25705h;
        this.f25687i = pVar;
        this.f25683e = new C2711e(aVar.f25699b, pVar, q2);
        this.f25685g = new CopyOnWriteArraySet<>();
        this.f25689k = new p509z3.r(new z3.r.a());
        this.f25694q = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f25696s = -1;
        this.f25693p = 0;
    }

    public static void a(k kVar, boolean z10) {
        int i10 = 1;
        if (kVar.f25693p == 1) {
            kVar.f25692o++;
            C2711e c2711e = kVar.f25683e;
            c2711e.q(z10);
            while (kVar.f25688j.h() > 1) {
                kVar.f25688j.e();
            }
            if (kVar.f25688j.h() == 1) {
                g gVarE = kVar.f25688j.e();
                gVarE.getClass();
                Uf.E.b bVar = Uf.E.f22670b;
                c2711e.k(kVar.f25689k, gVarE.f25719a, gVarE.f25720b, l0.f22820e);
            }
            kVar.f25694q = com.google.android.exoplayer2.C.TIME_UNSET;
            if (z10) {
                kVar.f25695r = false;
            }
            InterfaceC1001t interfaceC1001t = kVar.l;
            interfaceC1001t.getClass();
            interfaceC1001t.post(new RunnableC1303y(kVar, i10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        default void a() {
        }

        default void d() {
        }

        default void onVideoSizeChanged(W w) {
        }
    }

    public final void b(Surface surface, int i10, int i11) {
    }
}

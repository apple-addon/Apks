package J4;

import C3.C1005x;
import C3.InterfaceC0997o;
import G4.C1135c;
import J3.C1352n;
import J3.C1358q;
import J3.C1364v;
import J3.C1367y;
import J4.m4.b;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.media.session.MediaSession;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import p509z3.BinderC7046i;
import p509z3.C7043f;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i4 extends r.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final WeakReference<G2> f8625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1419k<IBinder> f8626h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Set<C1452q2.e> f8627i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Uf.k0 f8628j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Uf.m0 f8629k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f8630m;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements C1452q2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC1449q f8631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f8632b;

        public a(InterfaceC1449q interfaceC1449q, int i10) {
            this.f8631a = interfaceC1449q;
            this.f8632b = i10;
        }

        @Override // J4.C1452q2.d
        public final void B() {
            com.apple.android.music.library3.librarypin.o.h(this.f8631a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // J4.C1452q2.d
        public final void a(int i10, List<C1394f> list) throws RemoteException {
            int i11 = 0;
            int i12 = this.f8632b;
            InterfaceC1449q interfaceC1449q = this.f8631a;
            if (i12 >= 7) {
                Uf.E.b bVar = Uf.E.f22670b;
                Uf.E.a aVar = new Uf.E.a();
                while (i11 < list.size()) {
                    aVar.c(list.get(i11).o(i12));
                    i11++;
                }
                interfaceC1449q.R0(i10, aVar.g());
                return;
            }
            Uf.l0 l0VarJ = C1394f.j(list, true, true, 9);
            Uf.E.b bVar2 = Uf.E.f22670b;
            Uf.E.a aVar2 = new Uf.E.a();
            while (i11 < l0VarJ.size()) {
                aVar2.c(((C1394f) l0VarJ.get(i11)).o(i12));
                i11++;
            }
            interfaceC1449q.G(i10, aVar2.g());
        }

        @Override // J4.C1452q2.d
        public final void b(int i10, u4 u4Var, boolean z10, boolean z11, int i11) throws RemoteException {
            this.f8631a.M2(i10, u4Var.a(z10, z11).c(i11));
        }

        @Override // J4.C1452q2.d
        public final void c(int i10, v4 v4Var) throws RemoteException {
            this.f8631a.L1(i10, v4Var.b());
        }

        @Override // J4.C1452q2.d
        public final void d(int i10, s4 s4Var, z3.F.a aVar) throws RemoteException {
            this.f8631a.Y2(i10, s4Var.b(), aVar.c());
        }

        @Override // J4.C1452q2.d
        public final void e(int i10, r4 r4Var, Bundle bundle) throws RemoteException {
            this.f8631a.P2(i10, r4Var.b(), bundle);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != a.class) {
                return false;
            }
            return Objects.equals(this.f8631a.asBinder(), ((a) obj).f8631a.asBinder());
        }

        @Override // J4.C1452q2.d
        public final void f(int i10, Bundle bundle) throws RemoteException {
            this.f8631a.z3(i10, bundle);
        }

        @Override // J4.C1452q2.d
        public final void g(int i10, int i11, A1.a aVar, String str) throws RemoteException {
            this.f8631a.O2(i10, i11, aVar == null ? null : aVar.b(), str);
        }

        @Override // J4.C1452q2.d
        public final void h(int i10, z3.F.a aVar) throws RemoteException {
            this.f8631a.J2(i10, aVar.c());
        }

        public final int hashCode() {
            return Objects.hash(this.f8631a.asBinder());
        }

        @Override // J4.C1452q2.d
        public final void i(int i10, int i11, A1.a aVar, String str) throws RemoteException {
            this.f8631a.t3(i10, i11, aVar == null ? null : aVar.b(), str);
        }

        @Override // J4.C1452q2.d
        public final void j(int i10, m4 m4Var, z3.F.a aVar, boolean z10, boolean z11) throws RemoteException {
            Bundle bundleT;
            int i11 = this.f8632b;
            F3.m.y(i11 != 0);
            boolean z12 = z10 || !aVar.a(17);
            boolean z13 = z11 || !aVar.a(30);
            InterfaceC1449q interfaceC1449q = this.f8631a;
            if (i11 < 2) {
                interfaceC1449q.C3(i10, m4Var.q(aVar, z10, true).t(i11), z12);
                return;
            }
            m4 m4VarQ = m4Var.q(aVar, z10, z11);
            if (interfaceC1449q instanceof BinderC1495z1) {
                bundleT = new Bundle();
                bundleT.putBinder(m4.f8788o0, m4VarQ.new b());
            } else {
                bundleT = m4VarQ.t(i11);
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean(m4.a.f8822d, z12);
            bundle.putBoolean(m4.a.f8823e, z13);
            interfaceC1449q.Q2(i10, bundleT, bundle);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
        
            if (r3 != 4) goto L25;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // J4.C1452q2.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void k(int r10, J4.C1468u<?> r11) throws android.os.RemoteException {
            /*
                r9 = this;
                r0 = 1
                android.os.Bundle r1 = new android.os.Bundle
                r1.<init>()
                java.lang.String r2 = J4.C1468u.f9018g
                int r3 = r11.f9023a
                r1.putInt(r2, r3)
                java.lang.String r2 = J4.C1468u.f9019h
                long r3 = r11.f9024b
                r1.putLong(r2, r3)
                J4.A1$a r2 = r11.f9027e
                if (r2 == 0) goto L21
                android.os.Bundle r2 = r2.b()
                java.lang.String r3 = J4.C1468u.f9020i
                r1.putBundle(r3, r2)
            L21:
                J4.t4 r2 = r11.f9028f
                if (r2 == 0) goto L2e
                android.os.Bundle r2 = r2.b()
                java.lang.String r3 = J4.C1468u.l
                r1.putBundle(r3, r2)
            L2e:
                java.lang.String r2 = J4.C1468u.f9022k
                int r3 = r11.f9026d
                r1.putInt(r2, r3)
                V r11 = r11.f9025c
                if (r11 != 0) goto L3a
                goto L80
            L3a:
                if (r3 == r0) goto L86
                java.lang.String r2 = J4.C1468u.f9021j
                r4 = 2
                r5 = 0
                int r6 = r9.f8632b
                if (r3 == r4) goto L77
                r4 = 3
                if (r3 == r4) goto L4b
                r11 = 4
                if (r3 == r11) goto L86
                goto L80
            L4b:
                z3.i r3 = new z3.i
                Uf.E r11 = (Uf.E) r11
                Uf.E$b r4 = Uf.E.f22670b
                Uf.E$a r4 = new Uf.E$a
                r4.<init>()
                r7 = r5
            L57:
                int r8 = r11.size()
                if (r7 >= r8) goto L6c
                java.lang.Object r8 = r11.get(r7)
                z3.w r8 = (p509z3.C7059w) r8
                android.os.Bundle r8 = r8.d(r6, r5)
                r4.c(r8)
                int r7 = r7 + r0
                goto L57
            L6c:
                Uf.l0 r11 = r4.g()
                r3.<init>(r11)
                r1.putBinder(r2, r3)
                goto L80
            L77:
                z3.w r11 = (p509z3.C7059w) r11
                android.os.Bundle r11 = r11.d(r6, r5)
                r1.putBundle(r2, r11)
            L80:
                J4.q r9 = r9.f8631a
                r9.W0(r10, r1)
                return
            L86:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                r9.<init>()
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: J4.i4.a.k(int, J4.u):void");
        }

        @Override // J4.C1452q2.d
        public final void w(int i10) throws RemoteException {
            this.f8631a.w(i10);
        }

        @Override // J4.C1452q2.d
        public final void y(int i10, int i11, int i12) throws RemoteException {
            this.f8631a.y(i10, i11, i12);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(n4 n4Var, C1452q2.e eVar);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void b(n4 n4Var, C1452q2.e eVar, List<C7059w> list);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void a(n4 n4Var, C1452q2.f fVar);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Zf.q<v4> f8633a;
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f<T, K extends G2> {
        T g(K k10, C1452q2.e eVar, int i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g implements SurfaceHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Surface f8634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f8635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public SurfaceHolder.Callback f8636c;

        public g(Surface surface) {
            this.f8635b = new Rect();
            this.f8634a = surface;
        }

        @Override // android.view.SurfaceHolder
        public final void addCallback(SurfaceHolder.Callback callback) {
            this.f8636c = callback;
        }

        @Override // android.view.SurfaceHolder
        public final Surface getSurface() {
            return this.f8634a;
        }

        @Override // android.view.SurfaceHolder
        public final Rect getSurfaceFrame() {
            return this.f8635b;
        }

        @Override // android.view.SurfaceHolder
        public final boolean isCreating() {
            return false;
        }

        @Override // android.view.SurfaceHolder
        public final Canvas lockCanvas() {
            throw new UnsupportedOperationException();
        }

        @Override // android.view.SurfaceHolder
        public final void removeCallback(SurfaceHolder.Callback callback) {
            if (this.f8636c == callback) {
                this.f8636c = null;
            }
        }

        @Override // android.view.SurfaceHolder
        public final void setFixedSize(int i10, int i11) {
            this.f8635b.set(0, 0, i10, i11);
            SurfaceHolder.Callback callback = this.f8636c;
            if (callback != null) {
                callback.surfaceChanged(this, 1, i10, i11);
            }
        }

        @Override // android.view.SurfaceHolder
        public final Canvas lockCanvas(Rect rect) {
            throw new UnsupportedOperationException();
        }

        public g(Surface surface, int i10, int i11) {
            Rect rect = new Rect();
            this.f8635b = rect;
            this.f8634a = surface;
            rect.set(0, 0, i10, i11);
        }

        @Override // android.view.SurfaceHolder
        public final void setSizeFromLayout() {
        }

        @Override // android.view.SurfaceHolder
        public final void setFormat(int i10) {
        }

        @Override // android.view.SurfaceHolder
        public final void setKeepScreenOn(boolean z10) {
        }

        @Override // android.view.SurfaceHolder
        public final void setType(int i10) {
        }

        @Override // android.view.SurfaceHolder
        public final void unlockCanvasAndPost(Canvas canvas) {
        }
    }

    public i4(G2 g10) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.f8625g = new WeakReference<>(g10);
        this.f8626h = new C1419k<>(g10);
        this.f8627i = Collections.synchronizedSet(new HashSet());
        this.f8628j = Uf.k0.f22814j;
        this.f8629k = Uf.m0.f22823g;
    }

    public static void Q3(G2 g10, C1452q2.e eVar, int i10, v4 v4Var) {
        try {
            C1452q2.d dVar = eVar.f8960d;
            dVar.getClass();
            dVar.c(i10, v4Var);
            g10.f8079c.a(true, true);
        } catch (RemoteException e10) {
            C1005x.h("Failed to send result to controller " + eVar, e10);
        }
    }

    public static D9.o R3(InterfaceC0997o interfaceC0997o) {
        return new D9.o(new G0(interfaceC0997o, 3), 3);
    }

    public static <T, K extends G2> Zf.q<Void> j1(final K k10, C1452q2.e eVar, int i10, f<Zf.q<T>, K> fVar, final InterfaceC0997o<Zf.q<T>> interfaceC0997o) {
        if (k10.p()) {
            return Zf.o.f28426b;
        }
        final Zf.q<T> qVarG = fVar.g(k10, eVar, i10);
        final Zf.v vVar = new Zf.v();
        qVarG.o(new Runnable() { // from class: J4.f4
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC0997o interfaceC0997o2 = interfaceC0997o;
                Zf.q qVar = qVarG;
                boolean zP = k10.p();
                Zf.v vVar2 = vVar;
                if (zP) {
                    vVar2.l(null);
                    return;
                }
                try {
                    interfaceC0997o2.accept(qVar);
                    vVar2.l(null);
                } catch (Throwable th2) {
                    vVar2.m(th2);
                }
            }
        }, Zf.h.INSTANCE);
        return vVar;
    }

    public final <K extends G2> void A(InterfaceC1449q interfaceC1449q, final int i10, final r4 r4Var, final int i11, final f<Zf.q<Void>, K> fVar) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final G2 g10 = this.f8625g.get();
            if (g10 != null && !g10.p()) {
                final C1452q2.e eVarG = this.f8626h.g(interfaceC1449q.asBinder());
                if (eVarG == null) {
                    return;
                }
                C3.d0.S(g10.l, new Runnable() { // from class: J4.U3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1419k<IBinder> c1419k = this.f8290a.f8626h;
                        C1452q2.e eVar = eVarG;
                        if (c1419k.k(eVar)) {
                            G2 g11 = g10;
                            r4 r4Var2 = r4Var;
                            int i12 = i10;
                            if (r4Var2 != null) {
                                if (!c1419k.n(eVar, r4Var2)) {
                                    i4.Q3(g11, eVar, i12, new v4(-4));
                                    return;
                                }
                            } else if (!c1419k.m(eVar, i11)) {
                                i4.Q3(g11, eVar, i12, new v4(-4));
                                return;
                            }
                            fVar.g(g11, eVar, i12);
                        }
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // J4.r
    public final void A2(InterfaceC1449q interfaceC1449q, int i10, final boolean z10, final int i11) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 34, R3(new InterfaceC0997o() { // from class: J4.O3
            @Override // C3.InterfaceC0997o
            public final void accept(Object obj) {
                ((n4) obj).o(i11, z10);
            }
        }));
    }

    @Override // J4.r
    public final void B1(InterfaceC1449q interfaceC1449q, int i10, final int i11, Bundle bundle) {
        C1452q2.e eVarG;
        if (interfaceC1449q == null || bundle == null || i11 < 0 || (eVarG = this.f8626h.g(interfaceC1449q.asBinder())) == null) {
            return;
        }
        try {
            P3(eVarG, i10, 20, new Fd.b(new X3(new G8.g(C7059w.b(eVarG.f8959c, bundle), 2), new c() { // from class: J4.x3
                @Override // J4.i4.c
                public final void b(n4 n4Var, C1452q2.e eVar, List list) {
                    n4Var.V(this.f9104a.M3(eVar, n4Var, i11), list);
                }
            }), 4));
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // J4.r
    public final void B2(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle, final long j10) {
        C1452q2.e eVarG;
        if (interfaceC1449q == null || bundle == null || (eVarG = this.f8626h.g(interfaceC1449q.asBinder())) == null) {
            return;
        }
        try {
            final C7059w c7059wB = C7059w.b(eVarG.f8959c, bundle);
            P3(eVarG, i10, 31, new Fd.b(new C1486x2(new f() { // from class: J4.P3
                @Override // J4.i4.f
                public final Object g(G2 g10, C1452q2.e eVar, int i11) {
                    return g10.x(eVar, Uf.E.E(c7059wB), 0, j10);
                }
            }, new J3.r()), 4));
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // J4.r
    public final void B3(InterfaceC1449q interfaceC1449q, int i10) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 26, R3(new I.W(2)));
    }

    @Override // J4.r
    public final void F(InterfaceC1449q interfaceC1449q, int i10, final int i11) {
        if (interfaceC1449q == null || i11 < 0) {
            return;
        }
        O3(interfaceC1449q, i10, 20, new D9.o(new b() { // from class: J4.T3
            @Override // J4.i4.b
            public final void a(n4 n4Var, C1452q2.e eVar) {
                n4Var.t(this.f8280a.M3(eVar, n4Var, i11));
            }
        }, 3));
    }

    @Override // J4.r
    public final void F1(InterfaceC1449q interfaceC1449q, int i10) {
        C1452q2.e eVarG;
        if (interfaceC1449q == null || (eVarG = this.f8626h.g(interfaceC1449q.asBinder())) == null) {
            return;
        }
        P3(eVarG, i10, 11, R3(new H4.a()));
    }

    @Override // J4.r
    public final void G2(InterfaceC1449q interfaceC1449q, int i10) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 2, R3(new J3.I(1)));
    }

    @Override // J4.r
    public final void H(InterfaceC1449q interfaceC1449q, int i10) {
        if (interfaceC1449q == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            G2 g10 = this.f8625g.get();
            if (g10 != null && !g10.p()) {
                C3.d0.S(g10.l, new I3.Z(this, 1, interfaceC1449q));
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // J4.r
    public final void H0(InterfaceC1449q interfaceC1449q, int i10, final int i11, final long j10) {
        if (interfaceC1449q == null || i11 < 0) {
            return;
        }
        O3(interfaceC1449q, i10, 10, new D9.o(new b() { // from class: J4.v3
            @Override // J4.i4.b
            public final void a(n4 n4Var, C1452q2.e eVar) {
                n4Var.seekTo(this.f9071a.M3(eVar, n4Var, i11), j10);
            }
        }, 3));
    }

    @Override // J4.r
    public final void H1(InterfaceC1449q interfaceC1449q, int i10, int i11, int i12) {
        if (interfaceC1449q == null || i11 < 0 || i12 < i11) {
            return;
        }
        O3(interfaceC1449q, i10, 20, new D9.o(new D0(i11, i12, this), 3));
    }

    @Override // J4.r
    public final void I1(InterfaceC1449q interfaceC1449q, int i10, IBinder iBinder, final boolean z10) {
        C1452q2.e eVarG;
        if (interfaceC1449q == null || iBinder == null || (eVarG = this.f8626h.g(interfaceC1449q.asBinder())) == null) {
            return;
        }
        try {
            Uf.E<Bundle> eA = BinderC7046i.a(iBinder);
            Uf.E.b bVar = Uf.E.f22670b;
            Uf.E.a aVar = new Uf.E.a();
            for (int i11 = 0; i11 < eA.size(); i11++) {
                Bundle bundle = eA.get(i11);
                bundle.getClass();
                aVar.c(C7059w.b(eVarG.f8959c, bundle));
            }
            final Uf.l0 l0VarG = aVar.g();
            P3(eVarG, i10, 20, new Fd.b(new C1486x2(new f() { // from class: J4.Y3
                @Override // J4.i4.f
                public final Object g(G2 g10, C1452q2.e eVar, int i12) {
                    boolean z11 = z10;
                    return g10.x(eVar, l0VarG, z11 ? -1 : g10.f8095t.Z(), z11 ? com.google.android.exoplayer2.C.TIME_UNSET : g10.f8095t.getCurrentPosition());
                }
            }, new J3.r()), 4));
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // J4.r
    public final void I2(InterfaceC1449q interfaceC1449q, int i10, final boolean z10) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 1, R3(new InterfaceC0997o() { // from class: J4.t3
            @Override // C3.InterfaceC0997o
            public final void accept(Object obj) {
                ((n4) obj).setPlayWhenReady(z10);
            }
        }));
    }

    @Override // J4.r
    public final void J1(InterfaceC1449q interfaceC1449q, int i10, final int i11, final int i12, IBinder iBinder) {
        C1452q2.e eVarG;
        if (interfaceC1449q == null || iBinder == null || i11 < 0 || i12 < i11 || (eVarG = this.f8626h.g(interfaceC1449q.asBinder())) == null) {
            return;
        }
        try {
            Uf.E<Bundle> eA = BinderC7046i.a(iBinder);
            Uf.E.b bVar = Uf.E.f22670b;
            Uf.E.a aVar = new Uf.E.a();
            for (int i13 = 0; i13 < eA.size(); i13++) {
                Bundle bundle = eA.get(i13);
                bundle.getClass();
                aVar.c(C7059w.b(eVarG.f8959c, bundle));
            }
            P3(eVarG, i10, 20, new Fd.b(new X3(new Fd.b(aVar.g(), 3), new c() { // from class: J4.q3
                @Override // J4.i4.c
                public final void b(n4 n4Var, C1452q2.e eVar, List list) {
                    i4 i4Var = this.f8965a;
                    n4Var.s(i4Var.M3(eVar, n4Var, i11), i4Var.M3(eVar, n4Var, i12), list);
                }
            }), 4));
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // J4.r
    public final void K1(final InterfaceC1449q interfaceC1449q, final int i10, Bundle bundle, Bundle bundle2, final boolean z10) {
        final Bundle bundleN = C3.d0.n(bundle2);
        if (interfaceC1449q == null || bundle == null || bundleN == null) {
            return;
        }
        try {
            final r4 r4VarA = r4.a(bundle);
            if (!C1394f.n(r4VarA.f8990b)) {
                A(interfaceC1449q, i10, r4VarA, 0, new Fd.b(new f() { // from class: J4.z3
                    @Override // J4.i4.f
                    public final Object g(G2 g10, C1452q2.e eVar, int i11) {
                        i4.e eVar2 = z10 ? new i4.e() : null;
                        Zf.q<v4> qVarT = g10.t(eVar, r4VarA, bundleN);
                        if (eVar2 != null) {
                            eVar2.f8633a = qVarT;
                        }
                        return qVarT;
                    }
                }, 4));
                return;
            }
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                final G2 g10 = this.f8625g.get();
                if (g10 != null && !g10.p()) {
                    final C1452q2.e eVarG = this.f8626h.g(interfaceC1449q.asBinder());
                    if (eVarG == null) {
                        return;
                    }
                    C3.d0.S(g10.l, new Runnable() { // from class: J4.W3
                        @Override // java.lang.Runnable
                        public final void run() {
                            r4 r4Var = r4VarA;
                            String str = r4Var.f8990b;
                            G2 g11 = g10;
                            int i11 = i10;
                            i4 i4Var = this.f8327a;
                            C1419k<IBinder> c1419k = i4Var.f8626h;
                            C1452q2.e eVar = eVarG;
                            if (c1419k.k(eVar)) {
                                try {
                                    C1394f c1394fD = C1394f.d(r4Var);
                                    if (!c1394fD.b()) {
                                        C1005x.g("Can't execute predefined custom command: " + str);
                                        i4.Q3(g11, eVar, i11, new v4(-6));
                                        return;
                                    }
                                    boolean zBooleanValue = false;
                                    r4 r4Var2 = c1394fD.f8543a;
                                    if (r4Var2 != null) {
                                        F3.m.y(r4Var2.f8989a == 40010);
                                        i4Var.A(interfaceC1449q, i11, null, 40010, new Fd.b(new C1352n(c1394fD, 4), 4));
                                        return;
                                    }
                                    n4 n4Var = g11.f8095t;
                                    Object obj = c1394fD.f8552j;
                                    int i12 = c1394fD.f8544b;
                                    if (i12 == 1) {
                                        if (obj != null) {
                                            zBooleanValue = ((Boolean) obj).booleanValue();
                                        } else if (!n4Var.getPlayWhenReady()) {
                                            zBooleanValue = true;
                                        }
                                    }
                                    if (zBooleanValue) {
                                        i4Var.N3(eVar, i11);
                                    } else if (i12 == 31) {
                                        obj.getClass();
                                        i4Var.P3(eVar, i11, 31, new Fd.b(new C1486x2(new C1457r3((C7059w) obj, true), new J3.r()), 4));
                                    } else {
                                        i4Var.P3(eVar, i11, i12, i4.R3(new G8.g(c1394fD, 3)));
                                    }
                                    c1419k.d(eVar);
                                } catch (RuntimeException e10) {
                                    C1005x.h("Failed to convert predefined custom command: " + str, e10);
                                    i4.Q3(g11, eVar, i11, new v4(-3));
                                }
                            }
                        }
                    });
                }
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for SessionCommand", e10);
        }
    }

    @Override // J4.r
    public final void L(InterfaceC1449q interfaceC1449q, int i10, final Surface surface, final int i11, final int i12) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 27, R3(new InterfaceC0997o() { // from class: J4.w3
            @Override // C3.InterfaceC0997o
            public final void accept(Object obj) {
                n4 n4Var = (n4) obj;
                i4 i4Var = this.f9091a;
                i4Var.f8625g.get().getClass();
                Surface surface2 = surface;
                if (surface2 == null) {
                    n4Var.f0(null);
                    i4Var.f8630m = null;
                } else {
                    i4.g gVar = new i4.g(surface2, i11, i12);
                    i4Var.f8630m = gVar;
                    n4Var.f0(gVar);
                }
            }
        }));
    }

    @Override // J4.r
    public final void L3(InterfaceC1449q interfaceC1449q, int i10) {
        C1452q2.e eVarG;
        if (interfaceC1449q == null || (eVarG = this.f8626h.g(interfaceC1449q.asBinder())) == null) {
            return;
        }
        P3(eVarG, i10, 9, R3(new Hd.b(2)));
    }

    @Override // J4.r
    public final void M(InterfaceC1449q interfaceC1449q, int i10) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 6, R3(new C1367y()));
    }

    public final int M3(C1452q2.e eVar, n4 n4Var, int i10) {
        if (n4Var.h(17)) {
            C1419k<IBinder> c1419k = this.f8626h;
            if (!c1419k.l(eVar, 17) && c1419k.l(eVar, 16)) {
                return n4Var.Z() + i10;
            }
        }
        return i10;
    }

    @Override // J4.r
    public final void N2(InterfaceC1449q interfaceC1449q, int i10, final int i11, final int i12) {
        if (interfaceC1449q == null || i11 < 0 || i12 < 0) {
            return;
        }
        O3(interfaceC1449q, i10, 20, R3(new InterfaceC0997o() { // from class: J4.Q3
            @Override // C3.InterfaceC0997o
            public final void accept(Object obj) {
                ((n4) obj).a0(i11, i12);
            }
        }));
    }

    public final void N3(C1452q2.e eVar, int i10) {
        P3(eVar, i10, 1, R3(new Q0(this, eVar)));
    }

    @Override // J4.r
    public final void O(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) {
        if (interfaceC1449q == null || bundle == null) {
            return;
        }
        try {
            O3(interfaceC1449q, i10, 13, R3(new G8.r(new p509z3.E(bundle.getFloat(p509z3.E.f86452e, 1.0f), bundle.getFloat(p509z3.E.f86453f, 1.0f)), 5)));
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for PlaybackParameters", e10);
        }
    }

    @Override // J4.r
    public final void O0(InterfaceC1449q interfaceC1449q, int i10, final int i11) {
        if (interfaceC1449q == null || i11 < 0) {
            return;
        }
        O3(interfaceC1449q, i10, 10, new D9.o(new b() { // from class: J4.s3
            @Override // J4.i4.b
            public final void a(n4 n4Var, C1452q2.e eVar) {
                n4Var.seekToDefaultPosition(this.f8998a.M3(eVar, n4Var, i11));
            }
        }, 3));
    }

    public final void O3(InterfaceC1449q interfaceC1449q, int i10, int i11, D9.o oVar) {
        C1452q2.e eVarG = this.f8626h.g(interfaceC1449q.asBinder());
        if (eVarG != null) {
            P3(eVarG, i10, i11, oVar);
        }
    }

    @Override // J4.r
    public final void P0(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle, Bundle bundle2) {
        K1(interfaceC1449q, i10, bundle, bundle2, false);
    }

    public final <K extends G2> void P3(final C1452q2.e eVar, final int i10, final int i11, final f<Zf.q<Void>, K> fVar) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final G2 g10 = this.f8625g.get();
            if (g10 != null && !g10.p()) {
                C3.d0.S(g10.l, new Runnable() { // from class: J4.V3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1419k<IBinder> c1419k = this.f8310a.f8626h;
                        final C1452q2.e eVar2 = eVar;
                        int i12 = i11;
                        boolean zL = c1419k.l(eVar2, i12);
                        final G2 g11 = g10;
                        final int i13 = i10;
                        if (!zL) {
                            i4.Q3(g11, eVar2, i13, new v4(-4));
                            return;
                        }
                        g11.z(eVar2);
                        g11.f8081e.getClass();
                        final i4.f fVar2 = fVar;
                        if (i12 != 27) {
                            c1419k.b(eVar2, i12, new C1419k.a() { // from class: J4.c4
                                @Override // J4.C1419k.a
                                public final Zf.q run() {
                                    return (Zf.q) fVar2.g(g11, eVar2, i13);
                                }
                            });
                        } else {
                            fVar2.g(g11, eVar2, i13);
                            c1419k.b(eVar2, i12, new b4());
                        }
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // J4.r
    public final void S(InterfaceC1449q interfaceC1449q, int i10, final int i11, final int i12) {
        if (interfaceC1449q == null || i11 < 0) {
            return;
        }
        O3(interfaceC1449q, i10, 33, R3(new InterfaceC0997o() { // from class: J4.J3
            @Override // C3.InterfaceC0997o
            public final void accept(Object obj) {
                ((n4) obj).R(i11, i12);
            }
        }));
    }

    public final m4 S3(m4 m4Var) {
        Uf.E<z3.Q.a> e10 = m4Var.f8795F.f86676a;
        Uf.B.a aVar = new Uf.B.a(4);
        Uf.G.a aVarA = Uf.G.a();
        for (int i10 = 0; i10 < e10.size(); i10++) {
            p509z3.N n10 = e10.get(i10).f86682b;
            String string = (String) this.f8628j.get(n10);
            if (string == null) {
                StringBuilder sb2 = new StringBuilder();
                int i11 = this.l;
                this.l = i11 + 1;
                int i12 = C3.d0.f1720a;
                sb2.append(Integer.toString(i11, 36));
                sb2.append("-");
                sb2.append(n10.f86551b);
                string = sb2.toString();
            }
            aVar.h(n10, string);
            aVarA.d(n10.f86551b, string);
        }
        this.f8628j = aVar.c();
        this.f8629k = aVarA.a(false);
        Uf.E.a aVar2 = new Uf.E.a();
        for (int i13 = 0; i13 < e10.size(); i13++) {
            z3.Q.a aVar3 = e10.get(i13);
            aVar2.c(new z3.Q.a(T3(aVar3.f86682b), aVar3.f86683c, aVar3.f86684d, aVar3.f86685e));
        }
        m4 m4VarB = m4Var.b(new p509z3.Q(aVar2.g()));
        p509z3.P p8 = m4VarB.f8796G;
        if (p8.f86605H.isEmpty()) {
            return m4VarB;
        }
        z3.P.b bVarC = p8.a().c();
        Uf.z0<p509z3.O> z0VarR = p8.f86605H.values().iterator();
        while (z0VarR.hasNext()) {
            p509z3.O next = z0VarR.next();
            bVarC.a(new p509z3.O(T3(next.f86557a), next.f86558b));
        }
        return m4VarB.o(bVarC.b());
    }

    @Override // J4.r
    public final void T2(InterfaceC1449q interfaceC1449q, int i10, final int i11, Bundle bundle) {
        C1452q2.e eVarG;
        if (interfaceC1449q == null || bundle == null || i11 < 0 || (eVarG = this.f8626h.g(interfaceC1449q.asBinder())) == null) {
            return;
        }
        try {
            P3(eVarG, i10, 20, new Fd.b(new X3(new N0(C7059w.b(eVarG.f8959c, bundle), 2), new c() { // from class: J4.B3
                @Override // J4.i4.c
                public final void b(n4 n4Var, C1452q2.e eVar, List list) {
                    i4 i4Var = this.f8011a;
                    i4Var.getClass();
                    int size = list.size();
                    int i12 = i11;
                    if (size != 1) {
                        n4Var.s(i4Var.M3(eVar, n4Var, i12), i4Var.M3(eVar, n4Var, i12 + 1), list);
                    } else {
                        n4Var.P((C7059w) list.get(0), i4Var.M3(eVar, n4Var, i12));
                    }
                }
            }), 4));
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    public final p509z3.N T3(p509z3.N n10) {
        String str = (String) this.f8628j.get(n10);
        if (str == null) {
            str = n10.f86551b;
        }
        int i10 = 0;
        while (true) {
            int i11 = n10.f86550a;
            p509z3.r[] rVarArr = n10.f86553d;
            if (i10 >= i11) {
                return new p509z3.N(str, rVarArr);
            }
            if (rVarArr[i10].f86913m != null) {
                p509z3.r[] rVarArr2 = new p509z3.r[i11];
                for (int i12 = 0; i12 < n10.f86550a; i12++) {
                    p509z3.r rVar = rVarArr[i12];
                    String str2 = rVar.f86913m;
                    String str3 = str2 != null ? (String) this.f8629k.get(str2) : null;
                    if (str3 != null) {
                        z3.r.a aVarA = rVar.a();
                        aVarA.l = str3;
                        rVarArr2[i12] = new p509z3.r(aVarA);
                    } else {
                        rVarArr2[i12] = rVar;
                    }
                }
                return new p509z3.N(str, rVarArr2);
            }
            i10++;
        }
    }

    @Override // J4.r
    public final void U(InterfaceC1449q interfaceC1449q, int i10) {
        C1452q2.e eVarG;
        if (interfaceC1449q == null || (eVarG = this.f8626h.g(interfaceC1449q.asBinder())) == null) {
            return;
        }
        P3(eVarG, i10, 12, R3(new Hd.a(2)));
    }

    @Override // J4.r
    public final void U2(InterfaceC1449q interfaceC1449q, int i10, final int i11, final int i12, final int i13) {
        if (interfaceC1449q == null || i11 < 0 || i12 < i11 || i13 < 0) {
            return;
        }
        O3(interfaceC1449q, i10, 20, R3(new InterfaceC0997o() { // from class: J4.G3
            @Override // C3.InterfaceC0997o
            public final void accept(Object obj) {
                ((n4) obj).b0(i11, i12, i13);
            }
        }));
    }

    @Override // J4.r
    public final void V(InterfaceC1449q interfaceC1449q, int i10, Surface surface) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 27, R3(new N3(this, surface)));
    }

    @Override // J4.r
    public final void X(InterfaceC1449q interfaceC1449q, int i10, final int i11) {
        if (interfaceC1449q == null) {
            return;
        }
        if (i11 == 2 || i11 == 0 || i11 == 1) {
            O3(interfaceC1449q, i10, 15, R3(new InterfaceC0997o() { // from class: J4.K3
                @Override // C3.InterfaceC0997o
                public final void accept(Object obj) {
                    ((n4) obj).setRepeatMode(i11);
                }
            }));
        }
    }

    @Override // J4.r
    public final void X2(InterfaceC1449q interfaceC1449q, int i10) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 8, R3(new C1358q()));
    }

    @Override // J4.r
    public final void Y(InterfaceC1449q interfaceC1449q, int i10, IBinder iBinder) {
        C1452q2.e eVarG;
        if (interfaceC1449q == null || iBinder == null || (eVarG = this.f8626h.g(interfaceC1449q.asBinder())) == null) {
            return;
        }
        try {
            Uf.E<Bundle> eA = BinderC7046i.a(iBinder);
            Uf.E.b bVar = Uf.E.f22670b;
            Uf.E.a aVar = new Uf.E.a();
            for (int i11 = 0; i11 < eA.size(); i11++) {
                Bundle bundle = eA.get(i11);
                bundle.getClass();
                aVar.c(C7059w.b(eVarG.f8959c, bundle));
            }
            P3(eVarG, i10, 20, new Fd.b(new X3(new I3.F(aVar.g(), 3), new C1135c()), 4));
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // J4.r
    public final void a0(InterfaceC1449q interfaceC1449q, int i10, boolean z10) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 26, R3(new C3(z10)));
    }

    @Override // J4.r
    public final void b1(InterfaceC1449q interfaceC1449q, int i10, final int i11) {
        if (interfaceC1449q == null || i11 < 0) {
            return;
        }
        O3(interfaceC1449q, i10, 25, R3(new InterfaceC0997o() { // from class: J4.R3
            @Override // C3.InterfaceC0997o
            public final void accept(Object obj) {
                ((n4) obj).e0(i11);
            }
        }));
    }

    @Override // J4.r
    public final void b3(InterfaceC1449q interfaceC1449q, int i10) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 24, R3(new G4.I(3)));
    }

    @Override // J4.r
    public final void c1(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) {
        G2 g10 = this.f8625g.get();
        if (interfaceC1449q == null || bundle == null || g10 == null) {
            com.apple.android.music.library3.librarypin.o.h(interfaceC1449q);
            return;
        }
        try {
            Context context = g10.f8082f;
            C1424l c1424lA = C1424l.a(bundle);
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            String str = c1424lA.f8694c;
            if (com.apple.android.music.library3.librarypin.o.e(callingUid, context, str) == 1) {
                C1005x.g("Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                com.apple.android.music.library3.librarypin.o.h(interfaceC1449q);
                return;
            }
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            if (callingPid == 0) {
                callingPid = c1424lA.f8695d;
            }
            try {
                K4.B.b bVar = new K4.B.b(str, callingPid, callingUid);
                boolean zB = K4.B.a(context).b(bVar);
                int i11 = c1424lA.f8692a;
                int i12 = c1424lA.f8693b;
                s(interfaceC1449q, new C1452q2.e(bVar, i11, i12, zB, new a(interfaceC1449q, i12), c1424lA.f8696e));
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for ConnectionRequest", e10);
        }
    }

    @Override // J4.r
    public final void d1(InterfaceC1449q interfaceC1449q, int i10) {
        C1452q2.e eVarG;
        if (interfaceC1449q == null || (eVarG = this.f8626h.g(interfaceC1449q.asBinder())) == null) {
            return;
        }
        N3(eVarG, i10);
    }

    @Override // J4.r
    public final void e0(InterfaceC1449q interfaceC1449q, int i10) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 20, R3(new F9.g(6)));
    }

    @Override // J4.r
    public final void e1(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) {
        f3(interfaceC1449q, i10, bundle, true);
    }

    @Override // J4.r
    public final void e3(InterfaceC1449q interfaceC1449q, int i10) {
        C1452q2.e eVarG;
        if (interfaceC1449q == null || (eVarG = this.f8626h.g(interfaceC1449q.asBinder())) == null) {
            return;
        }
        P3(eVarG, i10, 7, R3(new C1364v(1)));
    }

    @Override // J4.r
    public final void f0(InterfaceC1449q interfaceC1449q, int i10) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 4, R3(new J3.G(1)));
    }

    @Override // J4.r
    public final void f1(InterfaceC1449q interfaceC1449q, int i10) {
        C1452q2.e eVarG;
        if (interfaceC1449q == null || (eVarG = this.f8626h.g(interfaceC1449q.asBinder())) == null) {
            return;
        }
        P3(eVarG, i10, 3, R3(new A6.m()));
    }

    @Override // J4.r
    public final void f3(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle, boolean z10) {
        C1452q2.e eVarG;
        if (interfaceC1449q == null || bundle == null || (eVarG = this.f8626h.g(interfaceC1449q.asBinder())) == null) {
            return;
        }
        try {
            P3(eVarG, i10, 31, new Fd.b(new C1486x2(new C1457r3(C7059w.b(eVarG.f8959c, bundle), z10), new J3.r()), 4));
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // J4.r
    public final void g3(InterfaceC1449q interfaceC1449q, int i10, final float f10) {
        if (interfaceC1449q == null || f10 <= 0.0f) {
            return;
        }
        O3(interfaceC1449q, i10, 13, R3(new InterfaceC0997o() { // from class: J4.u3
            @Override // C3.InterfaceC0997o
            public final void accept(Object obj) {
                ((n4) obj).j(f10);
            }
        }));
    }

    @Override // J4.r
    public final void i0(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) {
        C1452q2.e eVarG;
        if (interfaceC1449q == null || bundle == null || (eVarG = this.f8626h.g(interfaceC1449q.asBinder())) == null) {
            return;
        }
        try {
            P3(eVarG, i10, 19, R3(new C2.c(p509z3.y.b(eVarG.f8959c, bundle), 5)));
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for MediaMetadata", e10);
        }
    }

    @Override // J4.r
    public final void j0(InterfaceC1449q interfaceC1449q, int i10) {
        C1452q2.e eVarG;
        if (interfaceC1449q == null || (eVarG = this.f8626h.g(interfaceC1449q.asBinder())) == null) {
            return;
        }
        P3(eVarG, i10, 1, R3(new C1480w1()));
    }

    @Override // J4.r
    public final void k2(InterfaceC1449q interfaceC1449q, int i10, final boolean z10) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 14, R3(new InterfaceC0997o() { // from class: J4.M3
            @Override // C3.InterfaceC0997o
            public final void accept(Object obj) {
                ((n4) obj).setShuffleModeEnabled(z10);
            }
        }));
    }

    @Override // J4.r
    public final void l2(InterfaceC1449q interfaceC1449q, int i10, IBinder iBinder, final int i11, final long j10) {
        C1452q2.e eVarG;
        if (interfaceC1449q == null || iBinder == null) {
            return;
        }
        if ((i11 == -1 || i11 >= 0) && (eVarG = this.f8626h.g(interfaceC1449q.asBinder())) != null) {
            try {
                Uf.E<Bundle> eA = BinderC7046i.a(iBinder);
                Uf.E.b bVar = Uf.E.f22670b;
                Uf.E.a aVar = new Uf.E.a();
                for (int i12 = 0; i12 < eA.size(); i12++) {
                    Bundle bundle = eA.get(i12);
                    bundle.getClass();
                    aVar.c(C7059w.b(eVarG.f8959c, bundle));
                }
                final Uf.l0 l0VarG = aVar.g();
                P3(eVarG, i10, 20, new Fd.b(new C1486x2(new f() { // from class: J4.H3
                    @Override // J4.i4.f
                    public final Object g(G2 g10, C1452q2.e eVar, int i13) {
                        int i14 = i11;
                        return g10.x(eVar, l0VarG, i14 == -1 ? g10.f8095t.Z() : i14, i14 == -1 ? g10.f8095t.getCurrentPosition() : j10);
                    }
                }, new J3.r()), 4));
            } catch (RuntimeException e10) {
                C1005x.h("Ignoring malformed Bundle for MediaItem", e10);
            }
        }
    }

    @Override // J4.r
    public final void p0(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) {
        if (interfaceC1449q == null || bundle == null) {
            return;
        }
        try {
            O3(interfaceC1449q, i10, 29, R3(new N(this, p509z3.P.b(bundle))));
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for TrackSelectionParameters", e10);
        }
    }

    @Override // J4.r
    public final void p1(InterfaceC1449q interfaceC1449q, int i10, final int i11) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 34, R3(new InterfaceC0997o() { // from class: J4.E3
            @Override // C3.InterfaceC0997o
            public final void accept(Object obj) {
                ((n4) obj).q(i11);
            }
        }));
    }

    @Override // J4.r
    public final void p3(InterfaceC1449q interfaceC1449q, int i10, final int i11) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 34, R3(new InterfaceC0997o() { // from class: J4.A3
            @Override // C3.InterfaceC0997o
            public final void accept(Object obj) {
                ((n4) obj).z(i11);
            }
        }));
    }

    @Override // J4.r
    public final void q1(InterfaceC1449q interfaceC1449q, int i10, final int i11, IBinder iBinder) {
        C1452q2.e eVarG;
        if (interfaceC1449q == null || iBinder == null || i11 < 0 || (eVarG = this.f8626h.g(interfaceC1449q.asBinder())) == null) {
            return;
        }
        try {
            Uf.E<Bundle> eA = BinderC7046i.a(iBinder);
            Uf.E.b bVar = Uf.E.f22670b;
            Uf.E.a aVar = new Uf.E.a();
            for (int i12 = 0; i12 < eA.size(); i12++) {
                Bundle bundle = eA.get(i12);
                bundle.getClass();
                aVar.c(C7059w.b(eVarG.f8959c, bundle));
            }
            P3(eVarG, i10, 20, new Fd.b(new X3(new G8.s(aVar.g(), 3), new c() { // from class: J4.D3
                @Override // J4.i4.c
                public final void b(n4 n4Var, C1452q2.e eVar, List list) {
                    n4Var.V(this.f8034a.M3(eVar, n4Var, i11), list);
                }
            }), 4));
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    public final void s(final InterfaceC1449q interfaceC1449q, final C1452q2.e eVar) {
        if (interfaceC1449q == null) {
            com.apple.android.music.library3.librarypin.o.h(interfaceC1449q);
            return;
        }
        final G2 g10 = this.f8625g.get();
        if (g10 == null || g10.p()) {
            com.apple.android.music.library3.librarypin.o.h(interfaceC1449q);
            return;
        }
        this.f8627i.add(eVar);
        C3.d0.S(g10.l, new Runnable() { // from class: J4.F3
            @Override // java.lang.Runnable
            public final void run() {
                Bundle bundleB;
                C1452q2.e eVar2 = eVar;
                G2 g11 = g10;
                InterfaceC1449q interfaceC1449q2 = interfaceC1449q;
                i4 i4Var = this.f8059a;
                i4Var.getClass();
                C1419k<IBinder> c1419k = i4Var.f8626h;
                boolean z10 = false;
                try {
                    i4Var.f8627i.remove(eVar2);
                    if (g11.p()) {
                        com.apple.android.music.library3.librarypin.o.h(interfaceC1449q2);
                        return;
                    }
                    i4.a aVar = (i4.a) eVar2.f8960d;
                    aVar.getClass();
                    IBinder iBinderAsBinder = aVar.f8631a.asBinder();
                    C1452q2.c cVarS = g11.s(eVar2);
                    if (c1419k.k(eVar2)) {
                        C1005x.g("Controller " + eVar2 + " has sent connection request multiple times");
                    }
                    c1419k.a(iBinderAsBinder, eVar2, cVarS.f8953a, cVarS.f8954b);
                    q4 q4VarJ = c1419k.j(eVar2);
                    if (q4VarJ == null) {
                        C1005x.g("Ignoring connection request from unknown controller info");
                        com.apple.android.music.library3.librarypin.o.h(interfaceC1449q2);
                        return;
                    }
                    n4 n4Var = g11.f8095t;
                    m4 m4Var = g11.f8094s;
                    z3.F.a aVar2 = cVarS.f8954b;
                    m4 m4VarS3 = i4Var.S3(m4Var);
                    MediaSession.Token tokenJ = g11.j();
                    PendingIntent pendingIntent = g11.f8096u;
                    Uf.E e10 = cVarS.f8955c;
                    if (e10 == null) {
                        e10 = g11.f8074B;
                    }
                    Uf.E e11 = cVarS.f8956d;
                    if (e11 == null) {
                        e11 = g11.f8075C;
                    }
                    C1429m c1429m = new C1429m(1010001300, 9, i4Var, pendingIntent, e10, e11, g11.f8093r, cVarS.f8953a, aVar2, n4Var.L(), g11.f8086j.f9097a.u(), g11.f8076D, m4VarS3, tokenJ);
                    if (g11.p()) {
                        com.apple.android.music.library3.librarypin.o.h(interfaceC1449q2);
                        return;
                    }
                    try {
                        int iB = q4VarJ.b();
                        if (interfaceC1449q2 instanceof BinderC1495z1) {
                            bundleB = new Bundle();
                            bundleB.putBinder(C1429m.f8716B, new C1429m.a(c1429m));
                        } else {
                            bundleB = c1429m.b(eVar2.f8959c);
                        }
                        interfaceC1449q2.o0(iB, bundleB);
                        z10 = true;
                    } catch (RemoteException unused) {
                    }
                    if (z10 && (!g11.f8073A || !G2.q(eVar2))) {
                        g11.f8081e.p(g11.f8087k, eVar2);
                    }
                    if (z10) {
                        return;
                    }
                    com.apple.android.music.library3.librarypin.o.h(interfaceC1449q2);
                } catch (Throwable th2) {
                    if (0 == 0) {
                        com.apple.android.music.library3.librarypin.o.h(interfaceC1449q2);
                    }
                    throw th2;
                }
            }
        });
    }

    @Override // J4.r
    public final void s3(InterfaceC1449q interfaceC1449q, int i10) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 24, R3(new A.e(3)));
    }

    @Override // J4.r
    public final void t1(InterfaceC1449q interfaceC1449q, int i10) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 26, R3(new Hd.w(2)));
    }

    @Override // J4.r
    public final void t2(InterfaceC1449q interfaceC1449q, int i10, final long j10) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 5, R3(new InterfaceC0997o() { // from class: J4.S3
            @Override // C3.InterfaceC0997o
            public final void accept(Object obj) {
                ((n4) obj).seekTo(j10);
            }
        }));
    }

    @Override // J4.r
    public final void u1(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle, final boolean z10) {
        if (interfaceC1449q == null || bundle == null) {
            return;
        }
        try {
            final C7043f c7043fA = C7043f.a(bundle);
            O3(interfaceC1449q, i10, 35, R3(new InterfaceC0997o() { // from class: J4.L3
                @Override // C3.InterfaceC0997o
                public final void accept(Object obj) {
                    ((n4) obj).u(c7043fA, z10);
                }
            }));
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for AudioAttributes", e10);
        }
    }

    @Override // J4.r
    public final void x2(InterfaceC1449q interfaceC1449q, int i10, final int i11, final int i12) {
        if (interfaceC1449q == null) {
            return;
        }
        O3(interfaceC1449q, i10, 27, R3(new InterfaceC0997o() { // from class: J4.y3
            @Override // C3.InterfaceC0997o
            public final void accept(Object obj) {
                i4 i4Var = this.f9132a;
                i4Var.f8625g.get().getClass();
                i4.g gVar = i4Var.f8630m;
                if (gVar != null) {
                    gVar.setFixedSize(i11, i12);
                }
            }
        }));
    }

    @Override // J4.r
    public final void y0(InterfaceC1449q interfaceC1449q) {
        if (interfaceC1449q == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            G2 g10 = this.f8625g.get();
            if (g10 != null && !g10.p()) {
                C1452q2.e eVarG = this.f8626h.g(interfaceC1449q.asBinder());
                if (eVarG != null) {
                    C3.d0.S(g10.l, new C3.k0(this, 1, eVarG));
                }
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // J4.r
    public final void y2(InterfaceC1449q interfaceC1449q, int i10, float f10) {
        if (interfaceC1449q == null || f10 < 0.0f || f10 > 1.0f) {
            return;
        }
        O3(interfaceC1449q, i10, 24, R3(new C1454r0(f10)));
    }

    @Override // J4.r
    public final void z2(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) {
        C1419k.b<IBinder> bVar;
        if (interfaceC1449q == null || bundle == null) {
            return;
        }
        try {
            v4 v4VarA = v4.a(bundle);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                C1419k<IBinder> c1419k = this.f8626h;
                IBinder iBinderAsBinder = interfaceC1449q.asBinder();
                synchronized (c1419k.f8651a) {
                    try {
                        C1452q2.e eVarG = c1419k.g(iBinderAsBinder);
                        bVar = eVarG != null ? c1419k.f8653c.get(eVarG) : null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                q4 q4Var = bVar != null ? bVar.f8656b : null;
                if (q4Var == null) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                } else {
                    q4Var.d(i10, v4VarA);
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                }
            } catch (Throwable th3) {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
                throw th3;
            }
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for SessionResult", e10);
        }
    }
}

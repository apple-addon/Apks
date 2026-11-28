package p196J4;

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
import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import p000A.C0004e;
import p006A6.C0087m;
import p046C2.C0477c;
import p047C3.C0519d0;
import p047C3.C0550x;
import p047C3.InterfaceC0540o;
import p047C3.RunnableC0533k0;
import p075D9.C0838o;
import p112F3.C1255m;
import p118F9.C1361g;
import p122Fd.C1415b;
import p134G4.C1513I;
import p134G4.C1521c;
import p138G8.C1586g;
import p138G8.C1597r;
import p138G8.C1598s;
import p155H4.C1893a;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p163Hd.C1960w;
import p170I.C2084W;
import p174I3.C2186F;
import p174I3.RunnableC2205Z;
import p195J3.C2456G;
import p195J3.C2460I;
import p195J3.C2513n;
import p195J3.C2519q;
import p195J3.C2521r;
import p195J3.C2529v;
import p195J3.C2535y;
import p196J4.C2745m4.b;
import p217K4.C3203B;
import p434Uf.AbstractC6762B;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6767G;
import p434Uf.AbstractC6837z0;
import p434Uf.C6807k0;
import p434Uf.C6809l0;
import p434Uf.C6811m0;
import p533Zf.C8295o;
import p533Zf.C8302v;
import p533Zf.EnumC8288h;
import p533Zf.InterfaceFutureC8297q;
import p987z3.BinderC25730i;
import p987z3.C25704E;
import p987z3.C25713N;
import p987z3.C25714O;
import p987z3.C25715P;
import p987z3.C25716Q;
import p987z3.C25727f;
import p987z3.C25739r;
import p987z3.C25744w;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.i4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC2721i4 extends InterfaceC2770r.a {

    /* JADX INFO: renamed from: g */
    public final WeakReference<C2572G2> f8723g;

    /* JADX INFO: renamed from: h */
    public final C2728k<IBinder> f8724h;

    /* JADX INFO: renamed from: i */
    public final Set<C2767q2.e> f8725i;

    /* JADX INFO: renamed from: j */
    public C6807k0 f8726j;

    /* JADX INFO: renamed from: k */
    public C6811m0 f8727k;

    /* JADX INFO: renamed from: l */
    public int f8728l;

    /* JADX INFO: renamed from: m */
    public g f8729m;

    /* JADX INFO: renamed from: J4.i4$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements C2767q2.d {

        /* JADX INFO: renamed from: a */
        public final InterfaceC2764q f8730a;

        /* JADX INFO: renamed from: b */
        public final int f8731b;

        public a(InterfaceC2764q interfaceC2764q, int i10) {
            this.f8730a = interfaceC2764q;
            this.f8731b = i10;
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: B */
        public final void mo4294B() {
            C13017o.m16733h(this.f8730a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: a */
        public final void mo4295a(int i10, List<C2698f> list) throws RemoteException {
            int i11 = 0;
            int i12 = this.f8731b;
            InterfaceC2764q interfaceC2764q = this.f8730a;
            if (i12 >= 7) {
                AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                AbstractC6765E.a aVar = new AbstractC6765E.a();
                while (i11 < list.size()) {
                    aVar.m9111c(list.get(i11).m4371o(i12));
                    i11++;
                }
                interfaceC2764q.mo4577R0(i10, aVar.m9128g());
                return;
            }
            C6809l0 c6809l0M4362j = C2698f.m4362j(list, true, true, 9);
            AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
            AbstractC6765E.a aVar2 = new AbstractC6765E.a();
            while (i11 < c6809l0M4362j.size()) {
                aVar2.m9111c(((C2698f) c6809l0M4362j.get(i11)).m4371o(i12));
                i11++;
            }
            interfaceC2764q.mo4570G(i10, aVar2.m9128g());
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: b */
        public final void mo4296b(int i10, C2793u4 c2793u4, boolean z10, boolean z11, int i11) throws RemoteException {
            this.f8730a.mo4573M2(i10, c2793u4.m4651a(z10, z11).m4652c(i11));
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: c */
        public final void mo4452c(int i10, C2799v4 c2799v4) throws RemoteException {
            this.f8730a.mo4572L1(i10, c2799v4.m4654b());
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: d */
        public final void mo4453d(int i10, C2781s4 c2781s4, InterfaceC25705F.a aVar) throws RemoteException {
            this.f8730a.mo4579Y2(i10, c2781s4.m4617b(), aVar.m32078c());
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: e */
        public final void mo4297e(int i10, C2775r4 c2775r4, Bundle bundle) throws RemoteException {
            this.f8730a.mo4575P2(i10, c2775r4.m4614b(), bundle);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != a.class) {
                return false;
            }
            return Objects.equals(this.f8730a.asBinder(), ((a) obj).f8730a.asBinder());
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: f */
        public final void mo4298f(int i10, Bundle bundle) throws RemoteException {
            this.f8730a.mo4584z3(i10, bundle);
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: g */
        public final void mo4251g(int i10, int i11, AbstractServiceC2541A1.a aVar, String str) throws RemoteException {
            this.f8730a.mo4574O2(i10, i11, aVar == null ? null : aVar.m4059b(), str);
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: h */
        public final void mo4299h(int i10, InterfaceC25705F.a aVar) throws RemoteException {
            this.f8730a.mo4571J2(i10, aVar.m32078c());
        }

        public final int hashCode() {
            return Objects.hash(this.f8730a.asBinder());
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: i */
        public final void mo4252i(int i10, int i11, AbstractServiceC2541A1.a aVar, String str) throws RemoteException {
            this.f8730a.mo4581t3(i10, i11, aVar == null ? null : aVar.m4059b(), str);
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: j */
        public final void mo4454j(int i10, C2745m4 c2745m4, InterfaceC25705F.a aVar, boolean z10, boolean z11) throws RemoteException {
            Bundle bundleM4518t;
            int i11 = this.f8731b;
            C1255m.m2211y(i11 != 0);
            boolean z12 = z10 || !aVar.m32077a(17);
            boolean z13 = z11 || !aVar.m32077a(30);
            InterfaceC2764q interfaceC2764q = this.f8730a;
            if (i11 < 2) {
                interfaceC2764q.mo4569C3(i10, c2745m4.m4516q(aVar, z10, true).m4518t(i11), z12);
                return;
            }
            C2745m4 c2745m4M4516q = c2745m4.m4516q(aVar, z10, z11);
            if (interfaceC2764q instanceof BinderC2820z1) {
                bundleM4518t = new Bundle();
                bundleM4518t.putBinder(C2745m4.f8890o0, c2745m4M4516q.new b());
            } else {
                bundleM4518t = c2745m4M4516q.m4518t(i11);
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean(C2745m4.a.f8926d, z12);
            bundle.putBoolean(C2745m4.a.f8927e, z13);
            interfaceC2764q.mo4576Q2(i10, bundleM4518t, bundle);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
        
            if (r3 != 4) goto L25;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: k */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void mo4455k(int i10, C2788u<?> c2788u) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putInt(C2788u.f9126g, c2788u.f9132a);
            bundle.putLong(C2788u.f9127h, c2788u.f9133b);
            AbstractServiceC2541A1.a aVar = c2788u.f9136e;
            if (aVar != null) {
                bundle.putBundle(C2788u.f9128i, aVar.m4059b());
            }
            C2787t4 c2787t4 = c2788u.f9137f;
            if (c2787t4 != null) {
                bundle.putBundle(C2788u.f9131l, c2787t4.m4644b());
            }
            String str = C2788u.f9130k;
            int i11 = c2788u.f9135d;
            bundle.putInt(str, i11);
            V v9 = c2788u.f9134c;
            if (v9 != 0) {
                if (i11 != 1) {
                    String str2 = C2788u.f9129j;
                    int i12 = this.f8731b;
                    if (i11 == 2) {
                        bundle.putBundle(str2, ((C25744w) v9).m32162d(i12, false));
                    } else if (i11 == 3) {
                        AbstractC6765E abstractC6765E = (AbstractC6765E) v9;
                        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                        AbstractC6765E.a aVar2 = new AbstractC6765E.a();
                        for (int i13 = 0; i13 < abstractC6765E.size(); i13++) {
                            aVar2.m9111c(((C25744w) abstractC6765E.get(i13)).m32162d(i12, false));
                        }
                        bundle.putBinder(str2, new BinderC25730i(aVar2.m9128g()));
                    }
                }
                throw new IllegalStateException();
            }
            this.f8730a.mo4578W0(i10, bundle);
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: w */
        public final void mo4456w(int i10) throws RemoteException {
            this.f8730a.mo4582w(i10);
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: y */
        public final void mo4457y(int i10, int i11, int i12) throws RemoteException {
            this.f8730a.mo4583y(i10, i11, i12);
        }
    }

    /* JADX INFO: renamed from: J4.i4$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo4206a(C2751n4 c2751n4, C2767q2.e eVar);
    }

    /* JADX INFO: renamed from: J4.i4$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: b */
        void mo2627b(C2751n4 c2751n4, C2767q2.e eVar, List<C25744w> list);
    }

    /* JADX INFO: renamed from: J4.i4$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo4027a(C2751n4 c2751n4, C2767q2.f fVar);
    }

    /* JADX INFO: renamed from: J4.i4$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a */
        public InterfaceFutureC8297q<C2799v4> f8732a;
    }

    /* JADX INFO: renamed from: J4.i4$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface f<T, K extends C2572G2> {
        /* JADX INFO: renamed from: g */
        T mo1488g(K k10, C2767q2.e eVar, int i10);
    }

    /* JADX INFO: renamed from: J4.i4$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g implements SurfaceHolder {

        /* JADX INFO: renamed from: a */
        public final Surface f8733a;

        /* JADX INFO: renamed from: b */
        public final Rect f8734b;

        /* JADX INFO: renamed from: c */
        public SurfaceHolder.Callback f8735c;

        public g(Surface surface) {
            this.f8734b = new Rect();
            this.f8733a = surface;
        }

        @Override // android.view.SurfaceHolder
        public final void addCallback(SurfaceHolder.Callback callback) {
            this.f8735c = callback;
        }

        @Override // android.view.SurfaceHolder
        public final Surface getSurface() {
            return this.f8733a;
        }

        @Override // android.view.SurfaceHolder
        public final Rect getSurfaceFrame() {
            return this.f8734b;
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
            if (this.f8735c == callback) {
                this.f8735c = null;
            }
        }

        @Override // android.view.SurfaceHolder
        public final void setFixedSize(int i10, int i11) {
            this.f8734b.set(0, 0, i10, i11);
            SurfaceHolder.Callback callback = this.f8735c;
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
            this.f8734b = rect;
            this.f8733a = surface;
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

    public BinderC2721i4(C2572G2 c2572g2) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.f8723g = new WeakReference<>(c2572g2);
        this.f8724h = new C2728k<>(c2572g2);
        this.f8725i = Collections.synchronizedSet(new HashSet());
        this.f8726j = C6807k0.f23106j;
        this.f8727k = C6811m0.f23115g;
    }

    /* JADX INFO: renamed from: Q3 */
    public static void m4384Q3(C2572G2 c2572g2, C2767q2.e eVar, int i10, C2799v4 c2799v4) {
        try {
            C2767q2.d dVar = eVar.f9068d;
            dVar.getClass();
            dVar.mo4452c(i10, c2799v4);
            c2572g2.f8170c.m4237a(true, true);
        } catch (RemoteException e10) {
            C0550x.m1063h("Failed to send result to controller " + eVar, e10);
        }
    }

    /* JADX INFO: renamed from: R3 */
    public static C0838o m4385R3(InterfaceC0540o interfaceC0540o) {
        return new C0838o(new C2570G0(interfaceC0540o, 3), 3);
    }

    /* JADX INFO: renamed from: j1 */
    public static <T, K extends C2572G2> InterfaceFutureC8297q<Void> m4386j1(final K k10, C2767q2.e eVar, int i10, f<InterfaceFutureC8297q<T>, K> fVar, final InterfaceC0540o<InterfaceFutureC8297q<T>> interfaceC0540o) {
        if (k10.m4226p()) {
            return C8295o.f28833b;
        }
        final InterfaceFutureC8297q<T> interfaceFutureC8297qMo1488g = fVar.mo1488g(k10, eVar, i10);
        final C8302v c8302v = new C8302v();
        interfaceFutureC8297qMo1488g.mo8594o(new Runnable() { // from class: J4.f4
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC0540o interfaceC0540o2 = interfaceC0540o;
                InterfaceFutureC8297q interfaceFutureC8297q = interfaceFutureC8297qMo1488g;
                boolean zM4226p = k10.m4226p();
                C8302v c8302v2 = c8302v;
                if (zM4226p) {
                    c8302v2.m10833l(null);
                    return;
                }
                try {
                    interfaceC0540o2.accept(interfaceFutureC8297q);
                    c8302v2.m10833l(null);
                } catch (Throwable th2) {
                    c8302v2.m10834m(th2);
                }
            }
        }, EnumC8288h.INSTANCE);
        return c8302v;
    }

    /* JADX INFO: renamed from: A */
    public final <K extends C2572G2> void m4387A(InterfaceC2764q interfaceC2764q, final int i10, final C2775r4 c2775r4, final int i11, final f<InterfaceFutureC8297q<Void>, K> fVar) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final C2572G2 c2572g2 = this.f8723g.get();
            if (c2572g2 != null && !c2572g2.m4226p()) {
                final C2767q2.e eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder());
                if (eVarM4465g == null) {
                    return;
                }
                C0519d0.m974S(c2572g2.f8179l, new Runnable() { // from class: J4.U3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2728k<IBinder> c2728k = this.f8383a.f8724h;
                        C2767q2.e eVar = eVarM4465g;
                        if (c2728k.m4469k(eVar)) {
                            C2572G2 c2572g3 = c2572g2;
                            C2775r4 c2775r5 = c2775r4;
                            int i12 = i10;
                            if (c2775r5 != null) {
                                if (!c2728k.m4472n(eVar, c2775r5)) {
                                    BinderC2721i4.m4384Q3(c2572g3, eVar, i12, new C2799v4(-4));
                                    return;
                                }
                            } else if (!c2728k.m4471m(eVar, i11)) {
                                BinderC2721i4.m4384Q3(c2572g3, eVar, i12, new C2799v4(-4));
                                return;
                            }
                            fVar.mo1488g(c2572g3, eVar, i12);
                        }
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: A2 */
    public final void mo4388A2(InterfaceC2764q interfaceC2764q, int i10, final boolean z10, final int i11) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 34, m4385R3(new InterfaceC0540o() { // from class: J4.O3
            @Override // p047C3.InterfaceC0540o
            public final void accept(Object obj) {
                ((C2751n4) obj).mo4124o(i11, z10);
            }
        }));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: B1 */
    public final void mo4389B1(InterfaceC2764q interfaceC2764q, int i10, final int i11, Bundle bundle) {
        C2767q2.e eVarM4465g;
        if (interfaceC2764q == null || bundle == null || i11 < 0 || (eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder())) == null) {
            return;
        }
        try {
            m4412P3(eVarM4465g, i10, 20, new C1415b(new C2657X3(new C1586g(C25744w.m32159b(eVarM4465g.f9067c, bundle), 2), new c() { // from class: J4.x3
                @Override // p196J4.BinderC2721i4.c
                /* JADX INFO: renamed from: b */
                public final void mo2627b(C2751n4 c2751n4, C2767q2.e eVar, List list) {
                    c2751n4.mo4091V(this.f9214a.m4405M3(eVar, c2751n4, i11), list);
                }
            }), 4));
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: B2 */
    public final void mo4390B2(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle, final long j10) {
        C2767q2.e eVarM4465g;
        if (interfaceC2764q == null || bundle == null || (eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder())) == null) {
            return;
        }
        try {
            final C25744w c25744wM32159b = C25744w.m32159b(eVarM4465g.f9067c, bundle);
            m4412P3(eVarM4465g, i10, 31, new C1415b(new C2809x2(new f() { // from class: J4.P3
                @Override // p196J4.BinderC2721i4.f
                /* JADX INFO: renamed from: g */
                public final Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i11) {
                    return c2572g2.m4233x(eVar, AbstractC6765E.m9119E(c25744wM32159b), 0, j10);
                }
            }, new C2521r()), 4));
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: B3 */
    public final void mo4391B3(InterfaceC2764q interfaceC2764q, int i10) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 26, m4385R3(new C2084W(2)));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: F */
    public final void mo4392F(InterfaceC2764q interfaceC2764q, int i10, final int i11) {
        if (interfaceC2764q == null || i11 < 0) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 20, new C0838o(new b() { // from class: J4.T3
            @Override // p196J4.BinderC2721i4.b
            /* JADX INFO: renamed from: a */
            public final void mo4206a(C2751n4 c2751n4, C2767q2.e eVar) {
                c2751n4.mo4132t(this.f8373a.m4405M3(eVar, c2751n4, i11));
            }
        }, 3));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: F1 */
    public final void mo4393F1(InterfaceC2764q interfaceC2764q, int i10) {
        C2767q2.e eVarM4465g;
        if (interfaceC2764q == null || (eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder())) == null) {
            return;
        }
        m4412P3(eVarM4465g, i10, 11, m4385R3(new C1893a()));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: G2 */
    public final void mo4394G2(InterfaceC2764q interfaceC2764q, int i10) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 2, m4385R3(new C2460I(1)));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: H */
    public final void mo4395H(InterfaceC2764q interfaceC2764q, int i10) {
        if (interfaceC2764q == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            C2572G2 c2572g2 = this.f8723g.get();
            if (c2572g2 != null && !c2572g2.m4226p()) {
                C0519d0.m974S(c2572g2.f8179l, new RunnableC2205Z(this, 1, interfaceC2764q));
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: H0 */
    public final void mo4396H0(InterfaceC2764q interfaceC2764q, int i10, final int i11, final long j10) {
        if (interfaceC2764q == null || i11 < 0) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 10, new C0838o(new b() { // from class: J4.v3
            @Override // p196J4.BinderC2721i4.b
            /* JADX INFO: renamed from: a */
            public final void mo4206a(C2751n4 c2751n4, C2767q2.e eVar) {
                c2751n4.seekTo(this.f9181a.m4405M3(eVar, c2751n4, i11), j10);
            }
        }, 3));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: H1 */
    public final void mo4397H1(InterfaceC2764q interfaceC2764q, int i10, int i11, int i12) {
        if (interfaceC2764q == null || i11 < 0 || i12 < i11) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 20, new C0838o(new C2555D0(i11, i12, this), 3));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: I1 */
    public final void mo4398I1(InterfaceC2764q interfaceC2764q, int i10, IBinder iBinder, final boolean z10) {
        C2767q2.e eVarM4465g;
        if (interfaceC2764q == null || iBinder == null || (eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder())) == null) {
            return;
        }
        try {
            AbstractC6765E<Bundle> abstractC6765EM32136a = BinderC25730i.m32136a(iBinder);
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            AbstractC6765E.a aVar = new AbstractC6765E.a();
            for (int i11 = 0; i11 < abstractC6765EM32136a.size(); i11++) {
                Bundle bundle = abstractC6765EM32136a.get(i11);
                bundle.getClass();
                aVar.m9111c(C25744w.m32159b(eVarM4465g.f9067c, bundle));
            }
            final C6809l0 c6809l0M9128g = aVar.m9128g();
            m4412P3(eVarM4465g, i10, 20, new C1415b(new C2809x2(new f() { // from class: J4.Y3
                @Override // p196J4.BinderC2721i4.f
                /* JADX INFO: renamed from: g */
                public final Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i12) {
                    boolean z11 = z10;
                    return c2572g2.m4233x(eVar, c6809l0M9128g, z11 ? -1 : c2572g2.f8187t.mo4095Z(), z11 ? C16311C.TIME_UNSET : c2572g2.f8187t.getCurrentPosition());
                }
            }, new C2521r()), 4));
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: I2 */
    public final void mo4399I2(InterfaceC2764q interfaceC2764q, int i10, final boolean z10) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 1, m4385R3(new InterfaceC0540o() { // from class: J4.t3
            @Override // p047C3.InterfaceC0540o
            public final void accept(Object obj) {
                ((C2751n4) obj).setPlayWhenReady(z10);
            }
        }));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: J1 */
    public final void mo4400J1(InterfaceC2764q interfaceC2764q, int i10, final int i11, final int i12, IBinder iBinder) {
        C2767q2.e eVarM4465g;
        if (interfaceC2764q == null || iBinder == null || i11 < 0 || i12 < i11 || (eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder())) == null) {
            return;
        }
        try {
            AbstractC6765E<Bundle> abstractC6765EM32136a = BinderC25730i.m32136a(iBinder);
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            AbstractC6765E.a aVar = new AbstractC6765E.a();
            for (int i13 = 0; i13 < abstractC6765EM32136a.size(); i13++) {
                Bundle bundle = abstractC6765EM32136a.get(i13);
                bundle.getClass();
                aVar.m9111c(C25744w.m32159b(eVarM4465g.f9067c, bundle));
            }
            m4412P3(eVarM4465g, i10, 20, new C1415b(new C2657X3(new C1415b(aVar.m9128g(), 3), new c() { // from class: J4.q3
                @Override // p196J4.BinderC2721i4.c
                /* JADX INFO: renamed from: b */
                public final void mo2627b(C2751n4 c2751n4, C2767q2.e eVar, List list) {
                    BinderC2721i4 binderC2721i4 = this.f9073a;
                    c2751n4.mo4131s(binderC2721i4.m4405M3(eVar, c2751n4, i11), binderC2721i4.m4405M3(eVar, c2751n4, i12), list);
                }
            }), 4));
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: K1 */
    public final void mo4401K1(final InterfaceC2764q interfaceC2764q, final int i10, Bundle bundle, Bundle bundle2, final boolean z10) {
        final Bundle bundleM1000n = C0519d0.m1000n(bundle2);
        if (interfaceC2764q == null || bundle == null || bundleM1000n == null) {
            return;
        }
        try {
            final C2775r4 c2775r4M4613a = C2775r4.m4613a(bundle);
            if (!C2698f.m4366n(c2775r4M4613a.f9098b)) {
                m4387A(interfaceC2764q, i10, c2775r4M4613a, 0, new C1415b(new f() { // from class: J4.z3
                    @Override // p196J4.BinderC2721i4.f
                    /* JADX INFO: renamed from: g */
                    public final Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i11) {
                        BinderC2721i4.e eVar2 = z10 ? new BinderC2721i4.e() : null;
                        InterfaceFutureC8297q<C2799v4> interfaceFutureC8297qM4229t = c2572g2.m4229t(eVar, c2775r4M4613a, bundleM1000n);
                        if (eVar2 != null) {
                            eVar2.f8732a = interfaceFutureC8297qM4229t;
                        }
                        return interfaceFutureC8297qM4229t;
                    }
                }, 4));
                return;
            }
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                final C2572G2 c2572g2 = this.f8723g.get();
                if (c2572g2 != null && !c2572g2.m4226p()) {
                    final C2767q2.e eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder());
                    if (eVarM4465g == null) {
                        return;
                    }
                    C0519d0.m974S(c2572g2.f8179l, new Runnable() { // from class: J4.W3
                        @Override // java.lang.Runnable
                        public final void run() {
                            C2775r4 c2775r4 = c2775r4M4613a;
                            String str = c2775r4.f9098b;
                            C2572G2 c2572g3 = c2572g2;
                            int i11 = i10;
                            BinderC2721i4 binderC2721i4 = this.f8420a;
                            C2728k<IBinder> c2728k = binderC2721i4.f8724h;
                            C2767q2.e eVar = eVarM4465g;
                            if (c2728k.m4469k(eVar)) {
                                try {
                                    C2698f c2698fM4359d = C2698f.m4359d(c2775r4);
                                    if (!c2698fM4359d.m4367b()) {
                                        C0550x.m1062g("Can't execute predefined custom command: " + str);
                                        BinderC2721i4.m4384Q3(c2572g3, eVar, i11, new C2799v4(-6));
                                        return;
                                    }
                                    boolean zBooleanValue = false;
                                    C2775r4 c2775r5 = c2698fM4359d.f8641a;
                                    if (c2775r5 != null) {
                                        C1255m.m2211y(c2775r5.f9097a == 40010);
                                        binderC2721i4.m4387A(interfaceC2764q, i11, null, 40010, new C1415b(new C2513n(c2698fM4359d, 4), 4));
                                        return;
                                    }
                                    C2751n4 c2751n4 = c2572g3.f8187t;
                                    Object obj = c2698fM4359d.f8650j;
                                    int i12 = c2698fM4359d.f8642b;
                                    if (i12 == 1) {
                                        if (obj != null) {
                                            zBooleanValue = ((Boolean) obj).booleanValue();
                                        } else if (!c2751n4.getPlayWhenReady()) {
                                            zBooleanValue = true;
                                        }
                                    }
                                    if (zBooleanValue) {
                                        binderC2721i4.m4407N3(eVar, i11);
                                    } else if (i12 == 31) {
                                        obj.getClass();
                                        binderC2721i4.m4412P3(eVar, i11, 31, new C1415b(new C2809x2(new C2774r3((C25744w) obj, true), new C2521r()), 4));
                                    } else {
                                        binderC2721i4.m4412P3(eVar, i11, i12, BinderC2721i4.m4385R3(new C1586g(c2698fM4359d, 3)));
                                    }
                                    c2728k.m4462d(eVar);
                                } catch (RuntimeException e10) {
                                    C0550x.m1063h("Failed to convert predefined custom command: " + str, e10);
                                    BinderC2721i4.m4384Q3(c2572g3, eVar, i11, new C2799v4(-3));
                                }
                            }
                        }
                    });
                }
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for SessionCommand", e10);
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: L */
    public final void mo4402L(InterfaceC2764q interfaceC2764q, int i10, final Surface surface, final int i11, final int i12) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 27, m4385R3(new InterfaceC0540o() { // from class: J4.w3
            @Override // p047C3.InterfaceC0540o
            public final void accept(Object obj) {
                C2751n4 c2751n4 = (C2751n4) obj;
                BinderC2721i4 binderC2721i4 = this.f9201a;
                binderC2721i4.f8723g.get().getClass();
                Surface surface2 = surface;
                if (surface2 == null) {
                    c2751n4.mo4107f0(null);
                    binderC2721i4.f8729m = null;
                } else {
                    BinderC2721i4.g gVar = new BinderC2721i4.g(surface2, i11, i12);
                    binderC2721i4.f8729m = gVar;
                    c2751n4.mo4107f0(gVar);
                }
            }
        }));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: L3 */
    public final void mo4403L3(InterfaceC2764q interfaceC2764q, int i10) {
        C2767q2.e eVarM4465g;
        if (interfaceC2764q == null || (eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder())) == null) {
            return;
        }
        m4412P3(eVarM4465g, i10, 9, m4385R3(new C1939b(2)));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: M */
    public final void mo4404M(InterfaceC2764q interfaceC2764q, int i10) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 6, m4385R3(new C2535y()));
    }

    /* JADX INFO: renamed from: M3 */
    public final int m4405M3(C2767q2.e eVar, C2751n4 c2751n4, int i10) {
        if (c2751n4.mo4110h(17)) {
            C2728k<IBinder> c2728k = this.f8724h;
            if (!c2728k.m4470l(eVar, 17) && c2728k.m4470l(eVar, 16)) {
                return c2751n4.mo4095Z() + i10;
            }
        }
        return i10;
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: N2 */
    public final void mo4406N2(InterfaceC2764q interfaceC2764q, int i10, final int i11, final int i12) {
        if (interfaceC2764q == null || i11 < 0 || i12 < 0) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 20, m4385R3(new InterfaceC0540o() { // from class: J4.Q3
            @Override // p047C3.InterfaceC0540o
            public final void accept(Object obj) {
                ((C2751n4) obj).mo4097a0(i11, i12);
            }
        }));
    }

    /* JADX INFO: renamed from: N3 */
    public final void m4407N3(C2767q2.e eVar, int i10) {
        m4412P3(eVar, i10, 1, m4385R3(new C2620Q0(this, eVar)));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: O */
    public final void mo4408O(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) {
        if (interfaceC2764q == null || bundle == null) {
            return;
        }
        try {
            m4410O3(interfaceC2764q, i10, 13, m4385R3(new C1597r(new C25704E(bundle.getFloat(C25704E.f88370e, 1.0f), bundle.getFloat(C25704E.f88371f, 1.0f)), 5)));
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for PlaybackParameters", e10);
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: O0 */
    public final void mo4409O0(InterfaceC2764q interfaceC2764q, int i10, final int i11) {
        if (interfaceC2764q == null || i11 < 0) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 10, new C0838o(new b() { // from class: J4.s3
            @Override // p196J4.BinderC2721i4.b
            /* JADX INFO: renamed from: a */
            public final void mo4206a(C2751n4 c2751n4, C2767q2.e eVar) {
                c2751n4.seekToDefaultPosition(this.f9106a.m4405M3(eVar, c2751n4, i11));
            }
        }, 3));
    }

    /* JADX INFO: renamed from: O3 */
    public final void m4410O3(InterfaceC2764q interfaceC2764q, int i10, int i11, C0838o c0838o) {
        C2767q2.e eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder());
        if (eVarM4465g != null) {
            m4412P3(eVarM4465g, i10, i11, c0838o);
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: P0 */
    public final void mo4411P0(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle, Bundle bundle2) {
        mo4401K1(interfaceC2764q, i10, bundle, bundle2, false);
    }

    /* JADX INFO: renamed from: P3 */
    public final <K extends C2572G2> void m4412P3(final C2767q2.e eVar, final int i10, final int i11, final f<InterfaceFutureC8297q<Void>, K> fVar) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final C2572G2 c2572g2 = this.f8723g.get();
            if (c2572g2 != null && !c2572g2.m4226p()) {
                C0519d0.m974S(c2572g2.f8179l, new Runnable() { // from class: J4.V3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2728k<IBinder> c2728k = this.f8403a.f8724h;
                        final C2767q2.e eVar2 = eVar;
                        int i12 = i11;
                        boolean zM4470l = c2728k.m4470l(eVar2, i12);
                        final C2572G2 c2572g3 = c2572g2;
                        final int i13 = i10;
                        if (!zM4470l) {
                            BinderC2721i4.m4384Q3(c2572g3, eVar2, i13, new C2799v4(-4));
                            return;
                        }
                        c2572g3.m4235z(eVar2);
                        c2572g3.f8172e.getClass();
                        final BinderC2721i4.f fVar2 = fVar;
                        if (i12 != 27) {
                            c2728k.m4460b(eVar2, i12, new C2728k.a() { // from class: J4.c4
                                @Override // p196J4.C2728k.a
                                public final InterfaceFutureC8297q run() {
                                    return (InterfaceFutureC8297q) fVar2.mo1488g(c2572g3, eVar2, i13);
                                }
                            });
                        } else {
                            fVar2.mo1488g(c2572g3, eVar2, i13);
                            c2728k.m4460b(eVar2, i12, new C2679b4());
                        }
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: S */
    public final void mo4413S(InterfaceC2764q interfaceC2764q, int i10, final int i11, final int i12) {
        if (interfaceC2764q == null || i11 < 0) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 33, m4385R3(new InterfaceC0540o() { // from class: J4.J3
            @Override // p047C3.InterfaceC0540o
            public final void accept(Object obj) {
                ((C2751n4) obj).mo4087R(i11, i12);
            }
        }));
    }

    /* JADX INFO: renamed from: S3 */
    public final C2745m4 m4414S3(C2745m4 c2745m4) {
        AbstractC6765E<C25716Q.a> abstractC6765E = c2745m4.f8897F.f88602a;
        AbstractC6762B.a aVar = new AbstractC6762B.a(4);
        AbstractC6767G.a aVarM9131a = AbstractC6767G.m9131a();
        for (int i10 = 0; i10 < abstractC6765E.size(); i10++) {
            C25713N c25713n = abstractC6765E.get(i10).f88608b;
            String string = (String) this.f8726j.get(c25713n);
            if (string == null) {
                StringBuilder sb2 = new StringBuilder();
                int i11 = this.f8728l;
                this.f8728l = i11 + 1;
                int i12 = C0519d0.f1713a;
                sb2.append(Integer.toString(i11, 36));
                sb2.append("-");
                sb2.append(c25713n.f88473b);
                string = sb2.toString();
            }
            aVar.m9102h(c25713n, string);
            aVarM9131a.mo9098d(c25713n.f88473b, string);
        }
        this.f8726j = aVar.mo9097c();
        this.f8727k = aVarM9131a.m9136a(false);
        AbstractC6765E.a aVar2 = new AbstractC6765E.a();
        for (int i13 = 0; i13 < abstractC6765E.size(); i13++) {
            C25716Q.a aVar3 = abstractC6765E.get(i13);
            aVar2.m9111c(new C25716Q.a(m4416T3(aVar3.f88608b), aVar3.f88609c, aVar3.f88610d, aVar3.f88611e));
        }
        C2745m4 c2745m4M4501b = c2745m4.m4501b(new C25716Q(aVar2.m9128g()));
        C25715P c25715p = c2745m4M4501b.f8898G;
        if (c25715p.f88527H.isEmpty()) {
            return c2745m4M4501b;
        }
        C25715P.b bVarMo8948c = c25715p.mo8944a().mo8948c();
        AbstractC6837z0<C25714O> abstractC6837z0Mo9110r = c25715p.f88527H.values().iterator();
        while (abstractC6837z0Mo9110r.hasNext()) {
            C25714O next = abstractC6837z0Mo9110r.next();
            bVarMo8948c.mo8946a(new C25714O(m4416T3(next.f88479a), next.f88480b));
        }
        return c2745m4M4501b.m4514o(bVarMo8948c.mo8947b());
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: T2 */
    public final void mo4415T2(InterfaceC2764q interfaceC2764q, int i10, final int i11, Bundle bundle) {
        C2767q2.e eVarM4465g;
        if (interfaceC2764q == null || bundle == null || i11 < 0 || (eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder())) == null) {
            return;
        }
        try {
            m4412P3(eVarM4465g, i10, 20, new C1415b(new C2657X3(new C2605N0(C25744w.m32159b(eVarM4465g.f9067c, bundle), 2), new c() { // from class: J4.B3
                @Override // p196J4.BinderC2721i4.c
                /* JADX INFO: renamed from: b */
                public final void mo2627b(C2751n4 c2751n4, C2767q2.e eVar, List list) {
                    BinderC2721i4 binderC2721i4 = this.f8102a;
                    binderC2721i4.getClass();
                    int size = list.size();
                    int i12 = i11;
                    if (size != 1) {
                        c2751n4.mo4131s(binderC2721i4.m4405M3(eVar, c2751n4, i12), binderC2721i4.m4405M3(eVar, c2751n4, i12 + 1), list);
                    } else {
                        c2751n4.mo4085P((C25744w) list.get(0), binderC2721i4.m4405M3(eVar, c2751n4, i12));
                    }
                }
            }), 4));
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    /* JADX INFO: renamed from: T3 */
    public final C25713N m4416T3(C25713N c25713n) {
        String str = (String) this.f8726j.get(c25713n);
        if (str == null) {
            str = c25713n.f88473b;
        }
        int i10 = 0;
        while (true) {
            int i11 = c25713n.f88472a;
            C25739r[] c25739rArr = c25713n.f88475d;
            if (i10 >= i11) {
                return new C25713N(str, c25739rArr);
            }
            if (c25739rArr[i10].f88845m != null) {
                C25739r[] c25739rArr2 = new C25739r[i11];
                for (int i12 = 0; i12 < c25713n.f88472a; i12++) {
                    C25739r c25739r = c25739rArr[i12];
                    String str2 = c25739r.f88845m;
                    String str3 = str2 != null ? (String) this.f8727k.get(str2) : null;
                    if (str3 != null) {
                        C25739r.a aVarM32155a = c25739r.m32155a();
                        aVarM32155a.f88891l = str3;
                        c25739rArr2[i12] = new C25739r(aVarM32155a);
                    } else {
                        c25739rArr2[i12] = c25739r;
                    }
                }
                return new C25713N(str, c25739rArr2);
            }
            i10++;
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: U */
    public final void mo4417U(InterfaceC2764q interfaceC2764q, int i10) {
        C2767q2.e eVarM4465g;
        if (interfaceC2764q == null || (eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder())) == null) {
            return;
        }
        m4412P3(eVarM4465g, i10, 12, m4385R3(new C1938a(2)));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: U2 */
    public final void mo4418U2(InterfaceC2764q interfaceC2764q, int i10, final int i11, final int i12, final int i13) {
        if (interfaceC2764q == null || i11 < 0 || i12 < i11 || i13 < 0) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 20, m4385R3(new InterfaceC0540o() { // from class: J4.G3
            @Override // p047C3.InterfaceC0540o
            public final void accept(Object obj) {
                ((C2751n4) obj).mo4099b0(i11, i12, i13);
            }
        }));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: V */
    public final void mo4419V(InterfaceC2764q interfaceC2764q, int i10, Surface surface) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 27, m4385R3(new C2608N3(this, surface)));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: X */
    public final void mo4420X(InterfaceC2764q interfaceC2764q, int i10, final int i11) {
        if (interfaceC2764q == null) {
            return;
        }
        if (i11 == 2 || i11 == 0 || i11 == 1) {
            m4410O3(interfaceC2764q, i10, 15, m4385R3(new InterfaceC0540o() { // from class: J4.K3
                @Override // p047C3.InterfaceC0540o
                public final void accept(Object obj) {
                    ((C2751n4) obj).setRepeatMode(i11);
                }
            }));
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: X2 */
    public final void mo4421X2(InterfaceC2764q interfaceC2764q, int i10) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 8, m4385R3(new C2519q()));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: Y */
    public final void mo4422Y(InterfaceC2764q interfaceC2764q, int i10, IBinder iBinder) {
        C2767q2.e eVarM4465g;
        if (interfaceC2764q == null || iBinder == null || (eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder())) == null) {
            return;
        }
        try {
            AbstractC6765E<Bundle> abstractC6765EM32136a = BinderC25730i.m32136a(iBinder);
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            AbstractC6765E.a aVar = new AbstractC6765E.a();
            for (int i11 = 0; i11 < abstractC6765EM32136a.size(); i11++) {
                Bundle bundle = abstractC6765EM32136a.get(i11);
                bundle.getClass();
                aVar.m9111c(C25744w.m32159b(eVarM4465g.f9067c, bundle));
            }
            m4412P3(eVarM4465g, i10, 20, new C1415b(new C2657X3(new C2186F(aVar.m9128g(), 3), new C1521c()), 4));
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: a0 */
    public final void mo4423a0(InterfaceC2764q interfaceC2764q, int i10, boolean z10) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 26, m4385R3(new C2553C3(z10)));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: b1 */
    public final void mo4424b1(InterfaceC2764q interfaceC2764q, int i10, final int i11) {
        if (interfaceC2764q == null || i11 < 0) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 25, m4385R3(new InterfaceC0540o() { // from class: J4.R3
            @Override // p047C3.InterfaceC0540o
            public final void accept(Object obj) {
                ((C2751n4) obj).mo4105e0(i11);
            }
        }));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: b3 */
    public final void mo4425b3(InterfaceC2764q interfaceC2764q, int i10) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 24, m4385R3(new C1513I(3)));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: c1 */
    public final void mo4426c1(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) {
        C2572G2 c2572g2 = this.f8723g.get();
        if (interfaceC2764q == null || bundle == null || c2572g2 == null) {
            C13017o.m16733h(interfaceC2764q);
            return;
        }
        try {
            Context context = c2572g2.f8173f;
            C2734l c2734lM4492a = C2734l.m4492a(bundle);
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            String str = c2734lM4492a.f8794c;
            if (C13017o.m16730e(callingUid, context, str) == 1) {
                C0550x.m1062g("Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                C13017o.m16733h(interfaceC2764q);
                return;
            }
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            if (callingPid == 0) {
                callingPid = c2734lM4492a.f8795d;
            }
            try {
                C3203B.b bVar = new C3203B.b(str, callingPid, callingUid);
                boolean zM5052b = C3203B.m5051a(context).m5052b(bVar);
                int i11 = c2734lM4492a.f8792a;
                int i12 = c2734lM4492a.f8793b;
                m4443s(interfaceC2764q, new C2767q2.e(bVar, i11, i12, zM5052b, new a(interfaceC2764q, i12), c2734lM4492a.f8796e));
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for ConnectionRequest", e10);
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: d1 */
    public final void mo4427d1(InterfaceC2764q interfaceC2764q, int i10) {
        C2767q2.e eVarM4465g;
        if (interfaceC2764q == null || (eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder())) == null) {
            return;
        }
        m4407N3(eVarM4465g, i10);
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: e0 */
    public final void mo4428e0(InterfaceC2764q interfaceC2764q, int i10) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 20, m4385R3(new C1361g(6)));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: e1 */
    public final void mo4429e1(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) {
        mo4433f3(interfaceC2764q, i10, bundle, true);
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: e3 */
    public final void mo4430e3(InterfaceC2764q interfaceC2764q, int i10) {
        C2767q2.e eVarM4465g;
        if (interfaceC2764q == null || (eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder())) == null) {
            return;
        }
        m4412P3(eVarM4465g, i10, 7, m4385R3(new C2529v(1)));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: f0 */
    public final void mo4431f0(InterfaceC2764q interfaceC2764q, int i10) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 4, m4385R3(new C2456G(1)));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: f1 */
    public final void mo4432f1(InterfaceC2764q interfaceC2764q, int i10) {
        C2767q2.e eVarM4465g;
        if (interfaceC2764q == null || (eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder())) == null) {
            return;
        }
        m4412P3(eVarM4465g, i10, 3, m4385R3(new C0087m()));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: f3 */
    public final void mo4433f3(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle, boolean z10) {
        C2767q2.e eVarM4465g;
        if (interfaceC2764q == null || bundle == null || (eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder())) == null) {
            return;
        }
        try {
            m4412P3(eVarM4465g, i10, 31, new C1415b(new C2809x2(new C2774r3(C25744w.m32159b(eVarM4465g.f9067c, bundle), z10), new C2521r()), 4));
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: g3 */
    public final void mo4434g3(InterfaceC2764q interfaceC2764q, int i10, final float f10) {
        if (interfaceC2764q == null || f10 <= 0.0f) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 13, m4385R3(new InterfaceC0540o() { // from class: J4.u3
            @Override // p047C3.InterfaceC0540o
            public final void accept(Object obj) {
                ((C2751n4) obj).mo4114j(f10);
            }
        }));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: i0 */
    public final void mo4435i0(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) {
        C2767q2.e eVarM4465g;
        if (interfaceC2764q == null || bundle == null || (eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder())) == null) {
            return;
        }
        try {
            m4412P3(eVarM4465g, i10, 19, m4385R3(new C0477c(C25746y.m32170b(eVarM4465g.f9067c, bundle), 5)));
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for MediaMetadata", e10);
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: j0 */
    public final void mo4436j0(InterfaceC2764q interfaceC2764q, int i10) {
        C2767q2.e eVarM4465g;
        if (interfaceC2764q == null || (eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder())) == null) {
            return;
        }
        m4412P3(eVarM4465g, i10, 1, m4385R3(new C2802w1()));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: k2 */
    public final void mo4437k2(InterfaceC2764q interfaceC2764q, int i10, final boolean z10) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 14, m4385R3(new InterfaceC0540o() { // from class: J4.M3
            @Override // p047C3.InterfaceC0540o
            public final void accept(Object obj) {
                ((C2751n4) obj).setShuffleModeEnabled(z10);
            }
        }));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: l2 */
    public final void mo4438l2(InterfaceC2764q interfaceC2764q, int i10, IBinder iBinder, final int i11, final long j10) {
        C2767q2.e eVarM4465g;
        if (interfaceC2764q == null || iBinder == null) {
            return;
        }
        if ((i11 == -1 || i11 >= 0) && (eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder())) != null) {
            try {
                AbstractC6765E<Bundle> abstractC6765EM32136a = BinderC25730i.m32136a(iBinder);
                AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                AbstractC6765E.a aVar = new AbstractC6765E.a();
                for (int i12 = 0; i12 < abstractC6765EM32136a.size(); i12++) {
                    Bundle bundle = abstractC6765EM32136a.get(i12);
                    bundle.getClass();
                    aVar.m9111c(C25744w.m32159b(eVarM4465g.f9067c, bundle));
                }
                final C6809l0 c6809l0M9128g = aVar.m9128g();
                m4412P3(eVarM4465g, i10, 20, new C1415b(new C2809x2(new f() { // from class: J4.H3
                    @Override // p196J4.BinderC2721i4.f
                    /* JADX INFO: renamed from: g */
                    public final Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i13) {
                        int i14 = i11;
                        return c2572g2.m4233x(eVar, c6809l0M9128g, i14 == -1 ? c2572g2.f8187t.mo4095Z() : i14, i14 == -1 ? c2572g2.f8187t.getCurrentPosition() : j10);
                    }
                }, new C2521r()), 4));
            } catch (RuntimeException e10) {
                C0550x.m1063h("Ignoring malformed Bundle for MediaItem", e10);
            }
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: p0 */
    public final void mo4439p0(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) {
        if (interfaceC2764q == null || bundle == null) {
            return;
        }
        try {
            m4410O3(interfaceC2764q, i10, 29, m4385R3(new C2604N(this, C25715P.m32108b(bundle))));
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for TrackSelectionParameters", e10);
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: p1 */
    public final void mo4440p1(InterfaceC2764q interfaceC2764q, int i10, final int i11) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 34, m4385R3(new InterfaceC0540o() { // from class: J4.E3
            @Override // p047C3.InterfaceC0540o
            public final void accept(Object obj) {
                ((C2751n4) obj).mo4127q(i11);
            }
        }));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: p3 */
    public final void mo4441p3(InterfaceC2764q interfaceC2764q, int i10, final int i11) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 34, m4385R3(new InterfaceC0540o() { // from class: J4.A3
            @Override // p047C3.InterfaceC0540o
            public final void accept(Object obj) {
                ((C2751n4) obj).mo4138z(i11);
            }
        }));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: q1 */
    public final void mo4442q1(InterfaceC2764q interfaceC2764q, int i10, final int i11, IBinder iBinder) {
        C2767q2.e eVarM4465g;
        if (interfaceC2764q == null || iBinder == null || i11 < 0 || (eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder())) == null) {
            return;
        }
        try {
            AbstractC6765E<Bundle> abstractC6765EM32136a = BinderC25730i.m32136a(iBinder);
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            AbstractC6765E.a aVar = new AbstractC6765E.a();
            for (int i12 = 0; i12 < abstractC6765EM32136a.size(); i12++) {
                Bundle bundle = abstractC6765EM32136a.get(i12);
                bundle.getClass();
                aVar.m9111c(C25744w.m32159b(eVarM4465g.f9067c, bundle));
            }
            m4412P3(eVarM4465g, i10, 20, new C1415b(new C2657X3(new C1598s(aVar.m9128g(), 3), new c() { // from class: J4.D3
                @Override // p196J4.BinderC2721i4.c
                /* JADX INFO: renamed from: b */
                public final void mo2627b(C2751n4 c2751n4, C2767q2.e eVar, List list) {
                    c2751n4.mo4091V(this.f8125a.m4405M3(eVar, c2751n4, i11), list);
                }
            }), 4));
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for MediaItem", e10);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m4443s(final InterfaceC2764q interfaceC2764q, final C2767q2.e eVar) {
        if (interfaceC2764q == null) {
            C13017o.m16733h(interfaceC2764q);
            return;
        }
        final C2572G2 c2572g2 = this.f8723g.get();
        if (c2572g2 == null || c2572g2.m4226p()) {
            C13017o.m16733h(interfaceC2764q);
            return;
        }
        this.f8725i.add(eVar);
        C0519d0.m974S(c2572g2.f8179l, new Runnable() { // from class: J4.F3
            @Override // java.lang.Runnable
            public final void run() {
                Bundle bundleM4498b;
                C2767q2.e eVar2 = eVar;
                C2572G2 c2572g3 = c2572g2;
                InterfaceC2764q interfaceC2764q2 = interfaceC2764q;
                BinderC2721i4 binderC2721i4 = this.f8150a;
                binderC2721i4.getClass();
                C2728k<IBinder> c2728k = binderC2721i4.f8724h;
                boolean z10 = false;
                try {
                    binderC2721i4.f8725i.remove(eVar2);
                    if (c2572g3.m4226p()) {
                        C13017o.m16733h(interfaceC2764q2);
                        return;
                    }
                    BinderC2721i4.a aVar = (BinderC2721i4.a) eVar2.f9068d;
                    aVar.getClass();
                    IBinder iBinderAsBinder = aVar.f8730a.asBinder();
                    C2767q2.c cVarM4228s = c2572g3.m4228s(eVar2);
                    if (c2728k.m4469k(eVar2)) {
                        C0550x.m1062g("Controller " + eVar2 + " has sent connection request multiple times");
                    }
                    c2728k.m4459a(iBinderAsBinder, eVar2, cVarM4228s.f9061a, cVarM4228s.f9062b);
                    C2769q4 c2769q4M4468j = c2728k.m4468j(eVar2);
                    if (c2769q4M4468j == null) {
                        C0550x.m1062g("Ignoring connection request from unknown controller info");
                        C13017o.m16733h(interfaceC2764q2);
                        return;
                    }
                    C2751n4 c2751n4 = c2572g3.f8187t;
                    C2745m4 c2745m4 = c2572g3.f8186s;
                    InterfaceC25705F.a aVar2 = cVarM4228s.f9062b;
                    C2745m4 c2745m4M4414S3 = binderC2721i4.m4414S3(c2745m4);
                    MediaSession.Token tokenM4220j = c2572g3.m4220j();
                    PendingIntent pendingIntent = c2572g3.f8188u;
                    AbstractC6765E abstractC6765E = cVarM4228s.f9063c;
                    if (abstractC6765E == null) {
                        abstractC6765E = c2572g3.f8165B;
                    }
                    AbstractC6765E abstractC6765E2 = cVarM4228s.f9064d;
                    if (abstractC6765E2 == null) {
                        abstractC6765E2 = c2572g3.f8166C;
                    }
                    C2740m c2740m = new C2740m(1010001300, 9, binderC2721i4, pendingIntent, abstractC6765E, abstractC6765E2, c2572g3.f8185r, cVarM4228s.f9061a, aVar2, c2751n4.mo4081L(), c2572g3.f8177j.f9207a.mo4661u(), c2572g3.f8167D, c2745m4M4414S3, tokenM4220j);
                    if (c2572g3.m4226p()) {
                        C13017o.m16733h(interfaceC2764q2);
                        return;
                    }
                    try {
                        int iM4607b = c2769q4M4468j.m4607b();
                        if (interfaceC2764q2 instanceof BinderC2820z1) {
                            bundleM4498b = new Bundle();
                            bundleM4498b.putBinder(C2740m.f8816B, new C2740m.a(c2740m));
                        } else {
                            bundleM4498b = c2740m.m4498b(eVar2.f9067c);
                        }
                        interfaceC2764q2.mo4580o0(iM4607b, bundleM4498b);
                        z10 = true;
                    } catch (RemoteException unused) {
                    }
                    if (z10 && (!c2572g3.f8164A || !C2572G2.m4210q(eVar2))) {
                        c2572g3.f8172e.mo4605p(c2572g3.f8178k, eVar2);
                    }
                    if (z10) {
                        return;
                    }
                    C13017o.m16733h(interfaceC2764q2);
                } catch (Throwable th2) {
                    if (0 == 0) {
                        C13017o.m16733h(interfaceC2764q2);
                    }
                    throw th2;
                }
            }
        });
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: s3 */
    public final void mo4444s3(InterfaceC2764q interfaceC2764q, int i10) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 24, m4385R3(new C0004e(3)));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: t1 */
    public final void mo4445t1(InterfaceC2764q interfaceC2764q, int i10) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 26, m4385R3(new C1960w(2)));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: t2 */
    public final void mo4446t2(InterfaceC2764q interfaceC2764q, int i10, final long j10) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 5, m4385R3(new InterfaceC0540o() { // from class: J4.S3
            @Override // p047C3.InterfaceC0540o
            public final void accept(Object obj) {
                ((C2751n4) obj).seekTo(j10);
            }
        }));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: u1 */
    public final void mo4447u1(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle, final boolean z10) {
        if (interfaceC2764q == null || bundle == null) {
            return;
        }
        try {
            final C25727f c25727fM32128a = C25727f.m32128a(bundle);
            m4410O3(interfaceC2764q, i10, 35, m4385R3(new InterfaceC0540o() { // from class: J4.L3
                @Override // p047C3.InterfaceC0540o
                public final void accept(Object obj) {
                    ((C2751n4) obj).mo4133u(c25727fM32128a, z10);
                }
            }));
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for AudioAttributes", e10);
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: x2 */
    public final void mo4448x2(InterfaceC2764q interfaceC2764q, int i10, final int i11, final int i12) {
        if (interfaceC2764q == null) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 27, m4385R3(new InterfaceC0540o() { // from class: J4.y3
            @Override // p047C3.InterfaceC0540o
            public final void accept(Object obj) {
                BinderC2721i4 binderC2721i4 = this.f9243a;
                binderC2721i4.f8723g.get().getClass();
                BinderC2721i4.g gVar = binderC2721i4.f8729m;
                if (gVar != null) {
                    gVar.setFixedSize(i11, i12);
                }
            }
        }));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: y0 */
    public final void mo4449y0(InterfaceC2764q interfaceC2764q) {
        if (interfaceC2764q == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            C2572G2 c2572g2 = this.f8723g.get();
            if (c2572g2 != null && !c2572g2.m4226p()) {
                C2767q2.e eVarM4465g = this.f8724h.m4465g(interfaceC2764q.asBinder());
                if (eVarM4465g != null) {
                    C0519d0.m974S(c2572g2.f8179l, new RunnableC0533k0(this, 1, eVarM4465g));
                }
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: y2 */
    public final void mo4450y2(InterfaceC2764q interfaceC2764q, int i10, float f10) {
        if (interfaceC2764q == null || f10 < 0.0f || f10 > 1.0f) {
            return;
        }
        m4410O3(interfaceC2764q, i10, 24, m4385R3(new C2771r0(f10)));
    }

    @Override // p196J4.InterfaceC2770r
    /* JADX INFO: renamed from: z2 */
    public final void mo4451z2(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) {
        C2728k.b<IBinder> bVar;
        if (interfaceC2764q == null || bundle == null) {
            return;
        }
        try {
            C2799v4 c2799v4M4653a = C2799v4.m4653a(bundle);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                C2728k<IBinder> c2728k = this.f8724h;
                IBinder iBinderAsBinder = interfaceC2764q.asBinder();
                synchronized (c2728k.f8750a) {
                    try {
                        C2767q2.e eVarM4465g = c2728k.m4465g(iBinderAsBinder);
                        bVar = eVarM4465g != null ? c2728k.f8752c.get(eVarM4465g) : null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                C2769q4 c2769q4 = bVar != null ? bVar.f8755b : null;
                if (c2769q4 == null) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                } else {
                    c2769q4.m4609d(i10, c2799v4M4653a);
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                }
            } catch (Throwable th3) {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
                throw th3;
            }
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for SessionResult", e10);
        }
    }
}

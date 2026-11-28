package J4;

import C3.C1004w;
import C3.C1005x;
import C3.InterfaceC0992j;
import F.C1094b;
import I3.C1299u;
import I3.C1300v;
import I3.C1302x;
import I6.C1323t;
import J3.C1338g;
import J3.C1352n;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import p509z3.BinderC7046i;
import p509z3.C7038a;
import p509z3.C7043f;
import p509z3.C7052o;
import p509z3.C7057u;
import p509z3.C7059w;

/* JADX INFO: renamed from: J4.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1391e1 implements B.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Surface f8488A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public i4.g f8489B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public r f8491D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public MediaController f8492E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f8493F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f8494G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public m4 f8495H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public Bundle f8496I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f8497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q4 f8498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BinderC1495z1 f8499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f8500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w4 f8501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f8502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1400g0 f8503g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f8504h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C1004w<z3.F.c> f8505i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f8506j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C1094b<Integer> f8507k;
    public final SparseArray<B.c> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Handler f8508m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public w4 f8509n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d f8510o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f8511p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public PendingIntent f8513r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Uf.E<C1394f> f8514s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Uf.E<C1394f> f8515t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Uf.l0 f8516u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Uf.l0 f8517v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public z3.F.a f8518x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public z3.F.a f8519y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public z3.F.a f8520z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public m4 f8512q = m4.f8755H;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public C3.L f8490C = C3.L.f1641c;
    public s4 w = s4.f9000b;

    /* JADX INFO: renamed from: J4.e1$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f8521a;

        public a(Looper looper) {
            this.f8521a = new Handler(looper, new Handler.Callback() { // from class: J4.d1
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    C1391e1.a aVar = this.f8476a;
                    aVar.getClass();
                    if (message.what == 1) {
                        aVar.a();
                    }
                    return true;
                }
            });
        }

        public final void a() {
            C1391e1 c1391e1 = C1391e1.this;
            r rVar = c1391e1.f8491D;
            if (rVar == null || !rVar.asBinder().isBinderAlive()) {
                return;
            }
            try {
                c1391e1.f8491D.y0(c1391e1.f8499c);
            } catch (RemoteException e10) {
                C1005x.h("Error in sending flushCommandQueue", e10);
            }
        }
    }

    /* JADX INFO: renamed from: J4.e1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f8523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f8524b;

        public b(int i10, long j10) {
            this.f8523a = i10;
            this.f8524b = j10;
        }
    }

    /* JADX INFO: renamed from: J4.e1$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void e(r rVar, int i10) throws RemoteException;
    }

    /* JADX INFO: renamed from: J4.e1$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bundle f8525a;

        public d(Bundle bundle) {
            this.f8525a = bundle;
        }

        @Override // android.content.ServiceConnection
        public final void onBindingDied(ComponentName componentName) {
            C1391e1 c1391e1 = C1391e1.this;
            B bT0 = c1391e1.t0();
            B bT1 = c1391e1.t0();
            Objects.requireNonNull(bT1);
            bT0.p0(new RunnableC1430m0(bT1, 0));
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            B bT0;
            RunnableC1430m0 runnableC1430m0;
            C1391e1 c1391e1 = C1391e1.this;
            try {
                try {
                    if (c1391e1.f8501e.f9097a.v().equals(componentName.getPackageName())) {
                        InterfaceC1458s interfaceC1458sS = InterfaceC1458s.a.s(iBinder);
                        if (interfaceC1458sS != null) {
                            String packageName = c1391e1.f8500d.getPackageName();
                            int iMyPid = Process.myPid();
                            Bundle bundle = this.f8525a;
                            c1391e1.f8497a.getClass();
                            interfaceC1458sS.R1(c1391e1.f8499c, new C1424l(packageName, iMyPid, bundle).b());
                            return;
                        }
                        C1005x.d("Service interface is missing.");
                        bT0 = c1391e1.t0();
                        B bT1 = c1391e1.t0();
                        Objects.requireNonNull(bT1);
                        runnableC1430m0 = new RunnableC1430m0(bT1, 0);
                    } else {
                        C1005x.d("Expected connection to " + c1391e1.f8501e.f9097a.v() + " but is connected to " + componentName);
                        bT0 = c1391e1.t0();
                        B bT2 = c1391e1.t0();
                        Objects.requireNonNull(bT2);
                        runnableC1430m0 = new RunnableC1430m0(bT2, 0);
                    }
                    bT0.p0(runnableC1430m0);
                } catch (RemoteException unused) {
                    C1005x.g("Service " + componentName + " has died prematurely");
                    B bT3 = c1391e1.t0();
                    B bT4 = c1391e1.t0();
                    Objects.requireNonNull(bT4);
                    bT3.p0(new RunnableC1430m0(bT4, 0));
                }
            } catch (Throwable th2) {
                B bT5 = c1391e1.t0();
                B bT6 = c1391e1.t0();
                Objects.requireNonNull(bT6);
                bT5.p0(new RunnableC1430m0(bT6, 0));
                throw th2;
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C1391e1 c1391e1 = C1391e1.this;
            B bT0 = c1391e1.t0();
            B bT1 = c1391e1.t0();
            Objects.requireNonNull(bT1);
            bT0.p0(new RunnableC1430m0(bT1, 0));
        }
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [J4.g0] */
    public C1391e1(Context context, B b10, w4 w4Var, Bundle bundle, Looper looper) {
        Uf.l0 l0Var = Uf.l0.f22820e;
        this.f8514s = l0Var;
        this.f8515t = l0Var;
        this.f8516u = l0Var;
        this.f8517v = l0Var;
        Uf.m0 m0Var = Uf.m0.f22823g;
        z3.F.a aVar = z3.F.a.f86457b;
        this.f8518x = aVar;
        this.f8519y = aVar;
        this.f8520z = e(aVar, aVar);
        this.f8505i = new C1004w<>(looper, InterfaceC0992j.f1768a, new C1302x(this, 1));
        this.f8508m = new Handler(looper);
        this.f8497a = b10;
        F3.m.u(context, "context must not be null");
        F3.m.u(w4Var, "token must not be null");
        this.f8500d = context;
        this.f8498b = new q4();
        this.f8499c = new BinderC1495z1(this);
        this.f8507k = new C1094b<>(null);
        this.f8501e = w4Var;
        this.f8502f = bundle;
        this.f8503g = new IBinder.DeathRecipient() { // from class: J4.g0
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                C1391e1 c1391e1 = this.f8581a;
                B bT0 = c1391e1.t0();
                B bT1 = c1391e1.t0();
                Objects.requireNonNull(bT1);
                bT0.p0(new RunnableC1430m0(bT1, 0));
            }
        };
        this.f8504h = new e();
        this.f8496I = Bundle.EMPTY;
        this.f8510o = w4Var.f9097a.getType() != 0 ? new d(bundle) : null;
        this.f8506j = new a(looper);
        this.f8493F = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f8494G = com.google.android.exoplayer2.C.TIME_UNSET;
        this.l = new SparseArray<>();
    }

    public static m4 A0(m4 m4Var, int i10, int i11, boolean z10, long j10, long j11) {
        int i12;
        int i13;
        int iA;
        boolean z11;
        m4 m4VarB0;
        p509z3.M m10 = m4Var.f8806j;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i14 = 0;
        for (int i15 = 0; i15 < m10.o(); i15++) {
            if (i15 < i10 || i15 >= i11) {
                arrayList.add(m10.m(i15, new z3.M.d(), 0L));
            }
        }
        H0(m10, arrayList, arrayList2);
        z3.M.c cVarF = f(arrayList, arrayList2);
        z3.F.d dVar = m4Var.f8799c.f9050a;
        int i16 = dVar.f86470b;
        z3.M.d dVar2 = new z3.M.d();
        boolean z12 = i16 >= i10 && i16 < i11;
        if (cVarF.p()) {
            i13 = -1;
            i12 = 1;
        } else {
            if (z12) {
                int iO = m10.o();
                iA = i16;
                while (true) {
                    z11 = m4Var.f8805i;
                    i12 = 1;
                    if (i14 >= iO || (iA = m10.e(iA, m4Var.f8804h, z11)) == -1) {
                        iA = -1;
                        break;
                    }
                    if (iA < i10 || iA >= i11) {
                        break;
                    }
                    i14++;
                }
                if (iA == -1) {
                    iA = cVarF.a(z11);
                } else if (iA >= i11) {
                    iA -= i11 - i10;
                }
                cVarF.m(iA, dVar2, 0L);
                i14 = dVar2.f86545o;
            } else {
                i12 = 1;
                i14 = dVar.f86473e;
                if (i16 >= i11) {
                    iA = i16 - (i11 - i10);
                    if (i14 != -1) {
                        for (int i17 = i10; i17 < i11; i17++) {
                            z3.M.d dVar3 = new z3.M.d();
                            m10.n(i17, dVar3);
                            i14 -= (dVar3.f86546p - dVar3.f86545o) + 1;
                        }
                    }
                } else {
                    i13 = i16;
                }
            }
            i13 = iA;
        }
        if (!z12) {
            m4VarB0 = B0(m4Var, cVarF, i13, i14, j10, j11, 4);
        } else if (i13 == -1) {
            m4VarB0 = C0(m4Var, cVarF, u4.f9039k, u4.l, 4);
        } else if (z10) {
            m4VarB0 = B0(m4Var, cVarF, i13, i14, j10, j11, 4);
        } else {
            z3.M.d dVar4 = new z3.M.d();
            cVarF.m(i13, dVar4, 0L);
            long jE0 = C3.d0.e0(dVar4.f86543m);
            long jE1 = C3.d0.e0(dVar4.f86544n);
            z3.F.d dVar5 = new z3.F.d(null, i13, dVar4.f86534c, null, i14, jE0, jE0, -1, -1);
            m4VarB0 = C0(m4Var, cVarF, dVar5, new u4(dVar5, false, SystemClock.elapsedRealtime(), jE1, jE0, k4.b(jE0, jE1), 0L, com.google.android.exoplayer2.C.TIME_UNSET, jE1, jE0), 4);
        }
        int i18 = m4VarB0.f8790A;
        return (i18 == i12 || i18 == 4 || i10 >= i11 || i11 != m10.o() || i16 < i10) ? m4VarB0 : m4VarB0.f(4, null);
    }

    public static m4 B0(m4 m4Var, z3.M.c cVar, int i10, int i11, long j10, long j11, int i12) {
        z3.M.d dVar = new z3.M.d();
        cVar.m(i10, dVar, 0L);
        C7059w c7059w = dVar.f86534c;
        z3.F.d dVar2 = m4Var.f8799c.f9050a;
        z3.F.d dVar3 = new z3.F.d(null, i10, c7059w, null, i11, j10, j11, dVar2.f86476h, dVar2.f86477i);
        u4 u4Var = m4Var.f8799c;
        return C0(m4Var, cVar, dVar3, new u4(dVar3, u4Var.f9051b, SystemClock.elapsedRealtime(), u4Var.f9053d, u4Var.f9054e, u4Var.f9055f, u4Var.f9056g, u4Var.f9057h, u4Var.f9058i, u4Var.f9059j), i12);
    }

    public static m4 C0(m4 m4Var, p509z3.M m10, z3.F.d dVar, u4 u4Var, int i10) {
        p509z3.D d10 = m4Var.f8797a;
        z3.F.d dVar2 = m4Var.f8799c.f9050a;
        F3.m.y(m10.p() || u4Var.f9050a.f86470b < m10.o());
        return new m4(d10, m4Var.f8798b, u4Var, dVar2, dVar, i10, m4Var.f8803g, m4Var.f8804h, m4Var.f8805i, m4Var.l, m10, m4Var.f8807k, m4Var.f8808m, m4Var.f8809n, m4Var.f8810o, m4Var.f8812q, m4Var.f8811p, m4Var.f8813r, m4Var.f8814s, m4Var.f8815t, m4Var.f8816u, m4Var.f8817v, m4Var.w, m4Var.f8820z, m4Var.f8790A, m4Var.f8818x, m4Var.f8819y, m4Var.f8791B, m4Var.f8792C, m4Var.f8793D, m4Var.f8794E, m4Var.f8795F, m4Var.f8796G);
    }

    public static void H0(p509z3.M m10, ArrayList arrayList, ArrayList arrayList2) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            z3.M.d dVar = (z3.M.d) arrayList.get(i10);
            int i11 = dVar.f86545o;
            int i12 = dVar.f86546p;
            if (i11 == -1 || i12 == -1) {
                dVar.f86545o = arrayList2.size();
                dVar.f86546p = arrayList2.size();
                z3.M.b bVar = new z3.M.b();
                bVar.i(null, null, i10, com.google.android.exoplayer2.C.TIME_UNSET, 0L, C7038a.f86695f, true);
                arrayList2.add(bVar);
            } else {
                dVar.f86545o = arrayList2.size();
                dVar.f86546p = (i12 - i11) + arrayList2.size();
                while (i11 <= i12) {
                    z3.M.b bVar2 = new z3.M.b();
                    m10.f(i11, bVar2, false);
                    bVar2.f86506c = i10;
                    arrayList2.add(bVar2);
                    i11++;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    public static Uf.l0 K0(Uf.l0 l0Var, List list, Bundle bundle, s4 s4Var, z3.F.a aVar, int i10) {
        boolean z10;
        if (!list.isEmpty()) {
            return C1394f.g(list, s4Var, aVar);
        }
        boolean z11 = false;
        if (bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS")) {
            z10 = false;
        } else {
            if (aVar.f86459a.a(6, 7)) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        if (!bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
            if (!aVar.f86459a.a(8, 9)) {
                z11 = true;
            }
        }
        return C1394f.j(l0Var, z10, z11, i10);
    }

    public static Uf.l0 L0(List list, List list2, s4 s4Var, z3.F.a aVar, Bundle bundle) {
        if (list.isEmpty()) {
            list = C1394f.k(list2, aVar, bundle);
        }
        return C1394f.g(list, s4Var, aVar);
    }

    public static z3.M.c f(ArrayList arrayList, ArrayList arrayList2) {
        Uf.E.a aVar = new Uf.E.a();
        aVar.e(arrayList);
        Uf.l0 l0VarG = aVar.g();
        Uf.E.a aVar2 = new Uf.E.a();
        aVar2.e(arrayList2);
        Uf.l0 l0VarG2 = aVar2.g();
        int size = arrayList.size();
        K4.g.b bVar = k4.f8686a;
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = i10;
        }
        return new z3.M.c(l0VarG, l0VarG2, iArr);
    }

    public static int s0(m4 m4Var) {
        return m4Var.f8799c.f9050a.f86470b;
    }

    public static m4 z0(m4 m4Var, int i10, List<C7059w> list, long j10, long j11) {
        int size;
        p509z3.M m10 = m4Var.f8806j;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size2 = 0;
        for (int i11 = 0; i11 < m10.o(); i11++) {
            arrayList.add(m10.m(i11, new z3.M.d(), 0L));
        }
        for (int i12 = 0; i12 < list.size(); i12++) {
            C7059w c7059w = list.get(i12);
            z3.M.d dVar = new z3.M.d();
            dVar.b(0, c7059w, null, 0L, 0L, 0L, true, false, null, 0L, com.google.android.exoplayer2.C.TIME_UNSET, -1, -1, 0L);
            arrayList.add(i12 + i10, dVar);
        }
        H0(m10, arrayList, arrayList2);
        z3.M.c cVarF = f(arrayList, arrayList2);
        if (m4Var.f8806j.p()) {
            size = 0;
        } else {
            u4 u4Var = m4Var.f8799c;
            int i13 = u4Var.f9050a.f86470b;
            size2 = i13 >= i10 ? list.size() + i13 : i13;
            int i14 = u4Var.f9050a.f86473e;
            size = i14 >= i10 ? list.size() + i14 : i14;
        }
        return B0(m4Var, cVarF, size2, size, j10, j11, 5);
    }

    @Override // J4.B.b
    public final p509z3.Q A() {
        return this.f8512q.f8795F;
    }

    @Override // J4.B.b
    public final boolean B() {
        return u0() != -1;
    }

    @Override // J4.B.b
    public final B3.c C() {
        return this.f8512q.f8813r;
    }

    @Override // J4.B.b
    @Deprecated
    public final void D(final boolean z10) {
        if (y0(26)) {
            h(new C1425l0(this, z10));
            m4 m4Var = this.f8512q;
            if (m4Var.f8816u != z10) {
                this.f8512q = m4Var.c(m4Var.f8815t, z10);
                C1004w.a<z3.F.c> aVar = new C1004w.a() { // from class: J4.n0
                    @Override // C3.C1004w.a
                    public final void invoke(Object obj) {
                        ((z3.F.c) obj).onDeviceVolumeChanged(this.f8828a.f8512q.f8815t, z10);
                    }
                };
                C1004w<z3.F.c> c1004w = this.f8505i;
                c1004w.c(30, aVar);
                c1004w.b();
            }
        }
    }

    public final void D0(int i10, int i11, int i12) {
        int i13;
        int i14;
        p509z3.M m10 = this.f8512q.f8806j;
        int iO = m10.o();
        int iMin = Math.min(i11, iO);
        int i15 = iMin - i10;
        int iMin2 = Math.min(i12, iO - i15);
        if (i10 >= iO || i10 == iMin || i10 == iMin2) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i16 = 0; i16 < iO; i16++) {
            arrayList.add(m10.m(i16, new z3.M.d(), 0L));
        }
        C3.d0.M(i10, iMin, iMin2, arrayList);
        H0(m10, arrayList, arrayList2);
        z3.M.c cVarF = f(arrayList, arrayList2);
        if (cVarF.p()) {
            return;
        }
        int iS0 = s0(this.f8512q);
        if (iS0 >= i10 && iS0 < iMin) {
            i14 = (iS0 - i10) + iMin2;
        } else {
            if (iMin > iS0 || iMin2 <= iS0) {
                if (iMin <= iS0 || iMin2 > iS0) {
                    i13 = iS0;
                } else {
                    i14 = iS0 + i15;
                }
                z3.M.d dVar = new z3.M.d();
                int i17 = this.f8512q.f8799c.f9050a.f86473e - m10.m(iS0, dVar, 0L).f86545o;
                cVarF.m(i13, dVar, 0L);
                R0(B0(this.f8512q, cVarF, i13, dVar.f86545o + i17, getCurrentPosition(), getContentPosition(), 5), 0, null, null, null);
            }
            i14 = iS0 - i15;
        }
        i13 = i14;
        z3.M.d dVar2 = new z3.M.d();
        int i18 = this.f8512q.f8799c.f9050a.f86473e - m10.m(iS0, dVar2, 0L).f86545o;
        cVarF.m(i13, dVar2, 0L);
        R0(B0(this.f8512q, cVarF, i13, dVar2.f86545o + i18, getCurrentPosition(), getContentPosition(), 5), 0, null, null, null);
    }

    @Override // J4.B.b
    public final void E(final p509z3.y yVar) {
        if (y0(19)) {
            h(new c() { // from class: J4.Q
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i10) throws RemoteException {
                    C1391e1 c1391e1 = this.f8228a;
                    rVar.i0(c1391e1.f8499c, i10, yVar.c(c1391e1.x0()));
                }
            });
            if (this.f8512q.f8808m.equals(yVar)) {
                return;
            }
            this.f8512q = this.f8512q.g(yVar);
            S s10 = new S(yVar, 0);
            C1004w<z3.F.c> c1004w = this.f8505i;
            c1004w.c(15, s10);
            c1004w.b();
        }
    }

    public final void E0(m4 m4Var, m4 m4Var2, Integer num, Integer num2, Integer num3, final Integer num4) {
        C1004w<z3.F.c> c1004w = this.f8505i;
        if (num != null) {
            c1004w.c(0, new E0(m4Var2, num));
        }
        if (num3 != null) {
            c1004w.c(11, new P(m4Var2, num3));
        }
        final C7059w c7059wS = m4Var2.s();
        if (num4 != null) {
            c1004w.c(1, new C1004w.a() { // from class: J4.O0
                @Override // C3.C1004w.a
                public final void invoke(Object obj) {
                    ((z3.F.c) obj).onMediaItemTransition(c7059wS, num4.intValue());
                }
            });
        }
        p509z3.D d10 = m4Var.f8797a;
        p509z3.D d11 = m4Var2.f8797a;
        if (d10 != d11 && (d10 == null || !d10.a(d11))) {
            c1004w.c(10, new G8.p(d11, 1));
            if (d11 != null) {
                c1004w.c(10, new P0(d11, 0));
            }
        }
        if (!m4Var.f8795F.equals(m4Var2.f8795F)) {
            c1004w.c(2, new G8.r(m4Var2, 3));
        }
        if (!m4Var.f8791B.equals(m4Var2.f8791B)) {
            c1004w.c(14, new Ea.m(m4Var2, 4));
        }
        if (m4Var.f8819y != m4Var2.f8819y) {
            c1004w.c(3, new G8.s(m4Var2, 2));
        }
        if (m4Var.f8790A != m4Var2.f8790A) {
            c1004w.c(4, new G8.t(m4Var2, 5));
        }
        if (num2 != null) {
            c1004w.c(5, new Q0(m4Var2, num2));
        }
        if (m4Var.f8820z != m4Var2.f8820z) {
            c1004w.c(6, new F0(m4Var2));
        }
        if (m4Var.f8818x != m4Var2.f8818x) {
            c1004w.c(7, new G0(m4Var2, 0));
        }
        if (!m4Var.f8803g.equals(m4Var2.f8803g)) {
            c1004w.c(12, new H0(m4Var2));
        }
        if (m4Var.f8804h != m4Var2.f8804h) {
            c1004w.c(8, new Fd.b(m4Var2, 1));
        }
        if (m4Var.f8805i != m4Var2.f8805i) {
            c1004w.c(9, new I0(m4Var2));
        }
        if (!m4Var.f8808m.equals(m4Var2.f8808m)) {
            c1004w.c(15, new C1338g(m4Var2, 1));
        }
        if (m4Var.f8809n != m4Var2.f8809n) {
            c1004w.c(22, new K(m4Var2, 1));
        }
        if (!m4Var.f8812q.equals(m4Var2.f8812q)) {
            c1004w.c(20, new K0(m4Var2));
        }
        if (m4Var.f8811p != m4Var2.f8811p) {
            c1004w.c(21, new L0(m4Var2));
        }
        if (!m4Var.f8813r.f872a.equals(m4Var2.f8813r.f872a)) {
            c1004w.c(27, new M0(m4Var2));
            c1004w.c(27, new C1352n(m4Var2, 2));
        }
        if (!m4Var.f8814s.equals(m4Var2.f8814s)) {
            c1004w.c(29, new G8.g(m4Var2, 1));
        }
        if (m4Var.f8815t != m4Var2.f8815t || m4Var.f8816u != m4Var2.f8816u) {
            c1004w.c(30, new S(m4Var2, 1));
        }
        if (!m4Var.l.equals(m4Var2.l)) {
            c1004w.c(25, new G8.i(m4Var2, 1));
        }
        if (m4Var.f8792C != m4Var2.f8792C) {
            c1004w.c(16, new U(m4Var2));
        }
        if (m4Var.f8793D != m4Var2.f8793D) {
            c1004w.c(17, new G8.k(m4Var2));
        }
        if (m4Var.f8794E != m4Var2.f8794E) {
            c1004w.c(18, new N0(m4Var2, 0));
        }
        if (!m4Var.f8796G.equals(m4Var2.f8796G)) {
            c1004w.c(19, new Y(m4Var2, 1));
        }
        c1004w.b();
    }

    @Override // J4.B.b
    public final void F() {
        if (y0(24)) {
            h(new I3.J(this, 1));
            m4 m4Var = this.f8512q;
            if (m4Var.f8809n != 0.0f) {
                this.f8512q = m4Var.p(0.0f);
                G4.I i10 = new G4.I(2);
                C1004w<z3.F.c> c1004w = this.f8505i;
                c1004w.c(22, i10);
                c1004w.b();
            }
        }
    }

    public final void F0(m4 m4Var, m4.a aVar) {
        m4 m4Var2;
        m4.a aVar2;
        if (k()) {
            boolean z10 = x0() < 6;
            m4 m4Var3 = this.f8495H;
            if (m4Var3 != null) {
                z3.F.a aVar3 = this.f8520z;
                w4 w4Var = this.f8509n;
                w4Var.getClass();
                this.f8495H = k4.e(m4Var3, m4Var, aVar, aVar3, z10, w4Var);
                if (!this.f8507k.isEmpty()) {
                    return;
                }
                m4 m4Var4 = this.f8495H;
                m4.a aVar4 = m4.a.f8821c;
                this.f8495H = null;
                m4Var2 = m4Var4;
                aVar2 = aVar4;
            } else {
                m4Var2 = m4Var;
                aVar2 = aVar;
            }
            m4 m4Var5 = this.f8512q;
            z3.F.a aVar5 = this.f8520z;
            w4 w4Var2 = this.f8509n;
            w4Var2.getClass();
            m4 m4VarE = k4.e(m4Var5, m4Var2, aVar2, aVar5, z10, w4Var2);
            this.f8512q = m4VarE;
            boolean zEquals = m4Var5.f8800d.equals(m4Var2.f8800d);
            z3.F.d dVar = m4Var5.f8801e;
            Integer numValueOf = (zEquals && dVar.equals(m4Var2.f8801e)) ? null : Integer.valueOf(m4VarE.f8802f);
            boolean zEquals2 = Objects.equals(m4Var5.s(), m4VarE.s());
            Integer numValueOf2 = !zEquals2 ? Integer.valueOf(m4VarE.f8798b) : null;
            if (zEquals2 && numValueOf != null && (numValueOf.intValue() == 0 || numValueOf.intValue() == 1)) {
                int i10 = dVar.f86470b;
                z3.F.d dVar2 = m4VarE.f8801e;
                if (i10 != dVar2.f86470b) {
                    numValueOf2 = Integer.valueOf(numValueOf.intValue() != 0 ? 2 : 1);
                } else if (m4Var5.f8804h != 0 && numValueOf.intValue() == 0 && m4Var5.f8800d.f86476h == -1 && dVar2.f86476h == -1) {
                    numValueOf2 = 0;
                }
            }
            Integer numValueOf3 = !m4Var5.f8806j.equals(m4VarE.f8806j) ? Integer.valueOf(m4VarE.f8807k) : null;
            int i11 = m4Var5.w;
            int i12 = m4VarE.w;
            E0(m4Var5, m4VarE, numValueOf3, (i11 == i12 && m4Var5.f8817v == m4VarE.f8817v) ? null : Integer.valueOf(i12), numValueOf, numValueOf2);
        }
    }

    @Override // J4.B.b
    @Deprecated
    public final void G() {
        if (y0(26)) {
            h(new C1299u(this));
            m4 m4Var = this.f8512q;
            int i10 = m4Var.f8815t + 1;
            int i11 = m4Var.f8814s.f86814c;
            if (i11 == 0 || i10 <= i11) {
                this.f8512q = m4Var.c(i10, m4Var.f8816u);
                C1395f0 c1395f0 = new C1395f0(this, i10);
                C1004w<z3.F.c> c1004w = this.f8505i;
                c1004w.c(30, c1395f0);
                c1004w.b();
            }
        }
    }

    public final void G0(final int i10, final int i11) {
        C3.L l = this.f8490C;
        if (l.f1642a == i10 && l.f1643b == i11) {
            return;
        }
        this.f8490C = new C3.L(i10, i11);
        this.f8505i.f(24, new C1004w.a() { // from class: J4.s0
            @Override // C3.C1004w.a
            public final void invoke(Object obj) {
                ((z3.F.c) obj).onSurfaceSizeChanged(i10, i11);
            }
        });
    }

    @Override // J4.B.b
    public final p509z3.P H() {
        return this.f8512q.f8796G;
    }

    @Override // J4.B.b
    public final void I() {
        if (y0(9)) {
            h(new C1300v(this, 1));
            p509z3.M m10 = this.f8512q.f8806j;
            if (m10.p() || isPlayingAd()) {
                return;
            }
            if (B()) {
                M0(u0(), 1, com.google.android.exoplayer2.C.TIME_UNSET);
                return;
            }
            z3.M.d dVarM = m10.m(s0(this.f8512q), new z3.M.d(), 0L);
            if (dVarM.f86541j && dVarM.a()) {
                M0(s0(this.f8512q), 1, com.google.android.exoplayer2.C.TIME_UNSET);
            }
        }
    }

    public final void I0(int i10, int i11) {
        int iO = this.f8512q.f8806j.o();
        int iMin = Math.min(i11, iO);
        if (i10 >= iO || i10 == iMin || iO == 0) {
            return;
        }
        boolean z10 = s0(this.f8512q) >= i10 && s0(this.f8512q) < iMin;
        m4 m4VarA0 = A0(this.f8512q, i10, iMin, false, getCurrentPosition(), getContentPosition());
        int i12 = this.f8512q.f8799c.f9050a.f86470b;
        R0(m4VarA0, 0, null, z10 ? 4 : null, i12 >= i10 && i12 < iMin ? 3 : null);
    }

    @Override // J4.B.b
    public final int J() {
        return this.f8512q.f8815t;
    }

    public final void J0(int i10, int i11, List<C7059w> list) {
        int iO = this.f8512q.f8806j.o();
        if (i10 > iO) {
            return;
        }
        if (this.f8512q.f8806j.p()) {
            O0(list, -1, com.google.android.exoplayer2.C.TIME_UNSET, false);
            return;
        }
        int iMin = Math.min(i11, iO);
        m4 m4VarA0 = A0(z0(this.f8512q, iMin, list, getCurrentPosition(), getContentPosition()), i10, iMin, true, getCurrentPosition(), getContentPosition());
        int i12 = this.f8512q.f8799c.f9050a.f86470b;
        boolean z10 = i12 >= i10 && i12 < iMin;
        R0(m4VarA0, 0, null, z10 ? 4 : null, z10 ? 3 : null);
    }

    @Override // J4.B.b
    public final long K() {
        return this.f8512q.f8799c.f9057h;
    }

    @Override // J4.B.b
    public final z3.F.a L() {
        return this.f8520z;
    }

    @Override // J4.B.b
    public final void M(p509z3.P p8) {
        if (y0(29)) {
            h(new D9.j(this, p8));
            m4 m4Var = this.f8512q;
            if (p8 != m4Var.f8796G) {
                this.f8512q = m4Var.o(p8);
                D9.k kVar = new D9.k(p8, 1);
                C1004w<z3.F.c> c1004w = this.f8505i;
                c1004w.c(19, kVar);
                c1004w.b();
            }
        }
    }

    public final void M0(int i10, int i11, long j10) {
        boolean z10;
        boolean z11;
        p509z3.M m10 = this.f8512q.f8806j;
        if ((m10.p() || i10 < m10.o()) && !isPlayingAd()) {
            m4 m4Var = this.f8512q;
            m4 m4VarF = m4Var.f(m4Var.f8790A == 1 ? 1 : 2, m4Var.f8797a);
            b bVarV0 = v0(m10, i10, j10);
            if (bVarV0 == null) {
                long j11 = 0;
                long j12 = j10 == com.google.android.exoplayer2.C.TIME_UNSET ? 0L : j10;
                if (j10 != com.google.android.exoplayer2.C.TIME_UNSET) {
                    j11 = j10;
                }
                z3.F.d dVar = new z3.F.d(null, i10, null, null, i10, j12, j11, -1, -1);
                m4 m4Var2 = this.f8512q;
                p509z3.M m11 = m4Var2.f8806j;
                boolean z12 = this.f8512q.f8799c.f9051b;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                u4 u4Var = this.f8512q.f8799c;
                m4VarF = C0(m4Var2, m11, dVar, new u4(dVar, z12, jElapsedRealtime, u4Var.f9053d, j10 == com.google.android.exoplayer2.C.TIME_UNSET ? 0L : j10, 0, 0L, u4Var.f9057h, u4Var.f9058i, j10 == com.google.android.exoplayer2.C.TIME_UNSET ? 0L : j10), 1);
                z11 = true;
                z10 = false;
            } else {
                u4 u4Var2 = m4VarF.f8799c;
                int i12 = u4Var2.f9050a.f86473e;
                z3.M.b bVar = new z3.M.b();
                m10.f(i12, bVar, false);
                z3.M.b bVar2 = new z3.M.b();
                int i13 = bVarV0.f8523a;
                m10.f(i13, bVar2, false);
                boolean z13 = i12 != i13;
                long jN = C3.d0.N(getCurrentPosition()) - bVar.f86508e;
                long j13 = bVarV0.f8524b;
                if (z13 || j13 != jN) {
                    z3.F.d dVar2 = u4Var2.f9050a;
                    F3.m.y(dVar2.f86476h == -1);
                    z3.F.d dVar3 = new z3.F.d(null, bVar.f86506c, dVar2.f86471c, null, i12, C3.d0.e0(bVar.f86508e + jN), C3.d0.e0(bVar.f86508e + jN), -1, -1);
                    z10 = false;
                    m10.f(i13, bVar2, false);
                    z3.M.d dVar4 = new z3.M.d();
                    m10.n(bVar2.f86506c, dVar4);
                    long jE0 = C3.d0.e0(bVar2.f86508e + j13);
                    z3.F.d dVar5 = new z3.F.d(null, bVar2.f86506c, dVar4.f86534c, null, i13, jE0, jE0, -1, -1);
                    z11 = true;
                    m4 m4VarH = m4VarF.h(dVar3, dVar5, 1);
                    if (z13 || j13 < jN) {
                        m4VarF = m4VarH.j(new u4(dVar5, false, SystemClock.elapsedRealtime(), C3.d0.e0(dVar4.f86544n), jE0, k4.b(jE0, C3.d0.e0(dVar4.f86544n)), 0L, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, jE0));
                    } else {
                        long jMax = Math.max(0L, C3.d0.N(m4VarH.f8799c.f9056g) - (j13 - jN));
                        long jE1 = C3.d0.e0(bVar2.f86508e + j13 + jMax);
                        m4VarF = m4VarH.j(new u4(dVar5, false, SystemClock.elapsedRealtime(), C3.d0.e0(dVar4.f86544n), jE1, k4.b(jE1, C3.d0.e0(dVar4.f86544n)), C3.d0.e0(jMax), com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, jE1));
                    }
                } else {
                    z10 = false;
                    z11 = true;
                }
            }
            boolean zP = this.f8512q.f8806j.p();
            u4 u4Var3 = m4VarF.f8799c;
            boolean z14 = (zP || u4Var3.f9050a.f86470b == this.f8512q.f8799c.f9050a.f86470b) ? z10 : z11;
            if (z14 || u4Var3.f9050a.f86474f != this.f8512q.f8799c.f9050a.f86474f) {
                R0(m4VarF, null, null, Integer.valueOf(i11), z14 ? Integer.valueOf(i11) : null);
            }
        }
    }

    @Override // J4.B.b
    public final long N() {
        return this.f8512q.f8794E;
    }

    public final void N0(int i10, long j10) {
        long currentPosition = getCurrentPosition() + j10;
        long duration = getDuration();
        if (duration != com.google.android.exoplayer2.C.TIME_UNSET) {
            currentPosition = Math.min(currentPosition, duration);
        }
        M0(s0(this.f8512q), i10, Math.max(currentPosition, 0L));
    }

    @Override // J4.B.b
    public final p509z3.W O() {
        return this.f8512q.l;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:45:0x0117  */
    /* JADX WARN: Code duplicated, block: B:54:0x017d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0191  */
    /* JADX WARN: Code duplicated, block: B:58:0x0197  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ad  */
    public final void O0(List<C7059w> list, int i10, long j10, boolean z10) {
        long j11;
        b bVarV0;
        z3.F.d dVar;
        u4 u4Var;
        int i11;
        Integer num;
        long j12;
        long j13;
        long j14;
        long j15;
        int iA = i10;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z11 = false;
        int i12 = 0;
        while (i12 < list.size()) {
            C7059w c7059w = list.get(i12);
            Uf.L<String> l = C1463t.f9003a;
            z3.M.d dVar2 = new z3.M.d();
            int i13 = i12;
            dVar2.b(0, c7059w, null, 0L, 0L, 0L, true, false, null, 0L, com.google.android.exoplayer2.C.TIME_UNSET, i13, i13, 0L);
            arrayList.add(dVar2);
            z3.M.b bVar = new z3.M.b();
            bVar.i(null, null, i13, com.google.android.exoplayer2.C.TIME_UNSET, 0L, C7038a.f86695f, true);
            arrayList2.add(bVar);
            i12 = i13 + 1;
        }
        z3.M.c cVarF = f(arrayList, arrayList2);
        boolean zP = cVarF.p();
        Uf.l0 l0Var = cVarF.f86512e;
        if (!zP && iA >= l0Var.f22822d) {
            throw new C7057u();
        }
        if (!z10) {
            if (iA == -1) {
                z3.F.d dVar3 = this.f8512q.f8799c.f9050a;
                int i14 = dVar3.f86470b;
                if (cVarF.p() || i14 < l0Var.f22822d) {
                    j11 = dVar3.f86474f;
                    iA = i14;
                } else {
                    iA = cVarF.a(this.f8512q.f8805i);
                    z11 = true;
                }
            } else {
                j11 = j10;
            }
            bVarV0 = v0(cVarF, iA, j11);
            if (bVarV0 == null) {
                if (j11 == com.google.android.exoplayer2.C.TIME_UNSET) {
                    j12 = 0;
                } else {
                    j12 = j11;
                }
                if (j11 == com.google.android.exoplayer2.C.TIME_UNSET) {
                    j13 = 0;
                } else {
                    j13 = j11;
                }
                z3.F.d dVar4 = new z3.F.d(null, iA, null, null, iA, j12, j13, -1, -1);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (j11 == com.google.android.exoplayer2.C.TIME_UNSET) {
                    j14 = 0;
                } else {
                    j14 = j11;
                }
                if (j11 == com.google.android.exoplayer2.C.TIME_UNSET) {
                    j15 = 0;
                } else {
                    j15 = j11;
                }
                u4Var = new u4(dVar4, false, jElapsedRealtime, com.google.android.exoplayer2.C.TIME_UNSET, j14, 0, 0L, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, j15);
                dVar = dVar4;
            } else {
                C7059w c7059w2 = list.get(iA);
                long j16 = bVarV0.f8524b;
                dVar = new z3.F.d(null, iA, c7059w2, null, bVarV0.f8523a, C3.d0.e0(j16), C3.d0.e0(j16), -1, -1);
                u4Var = new u4(dVar, false, SystemClock.elapsedRealtime(), com.google.android.exoplayer2.C.TIME_UNSET, C3.d0.e0(j16), 0, 0L, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, C3.d0.e0(j16));
            }
            m4 m4VarC0 = C0(this.f8512q, cVarF, dVar, u4Var, 4);
            i11 = m4VarC0.f8790A;
            if (iA != -1 && i11 != 1) {
                if (!cVarF.p() || z11) {
                    i11 = 4;
                } else {
                    i11 = 2;
                }
            }
            m4 m4VarF = m4VarC0.f(i11, this.f8512q.f8797a);
            if (this.f8512q.f8806j.p()) {
                num = null;
            } else {
                num = 4;
            }
            R0(m4VarF, 0, null, num, (this.f8512q.f8806j.p() || !m4VarF.f8806j.p()) ? 3 : null);
        }
        iA = cVarF.p() ? 0 : cVarF.a(this.f8512q.f8805i);
        j11 = -9223372036854775807L;
        bVarV0 = v0(cVarF, iA, j11);
        if (bVarV0 == null) {
            if (j11 == com.google.android.exoplayer2.C.TIME_UNSET) {
                j12 = 0;
            } else {
                j12 = j11;
            }
            if (j11 == com.google.android.exoplayer2.C.TIME_UNSET) {
                j13 = 0;
            } else {
                j13 = j11;
            }
            z3.F.d dVar5 = new z3.F.d(null, iA, null, null, iA, j12, j13, -1, -1);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (j11 == com.google.android.exoplayer2.C.TIME_UNSET) {
                j14 = 0;
            } else {
                j14 = j11;
            }
            if (j11 == com.google.android.exoplayer2.C.TIME_UNSET) {
                j15 = 0;
            } else {
                j15 = j11;
            }
            u4Var = new u4(dVar5, false, jElapsedRealtime2, com.google.android.exoplayer2.C.TIME_UNSET, j14, 0, 0L, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, j15);
            dVar = dVar5;
        } else {
            C7059w c7059w3 = list.get(iA);
            long j17 = bVarV0.f8524b;
            dVar = new z3.F.d(null, iA, c7059w3, null, bVarV0.f8523a, C3.d0.e0(j17), C3.d0.e0(j17), -1, -1);
            u4Var = new u4(dVar, false, SystemClock.elapsedRealtime(), com.google.android.exoplayer2.C.TIME_UNSET, C3.d0.e0(j17), 0, 0L, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, C3.d0.e0(j17));
        }
        m4 m4VarC1 = C0(this.f8512q, cVarF, dVar, u4Var, 4);
        i11 = m4VarC1.f8790A;
        if (iA != -1) {
            if (cVarF.p()) {
                i11 = 4;
            } else {
                i11 = 4;
            }
        }
        m4 m4VarF2 = m4VarC1.f(i11, this.f8512q.f8797a);
        if (this.f8512q.f8806j.p()) {
            num = 4;
        } else {
            num = null;
        }
        R0(m4VarF2, 0, null, num, (this.f8512q.f8806j.p() || !m4VarF2.f8806j.p()) ? 3 : null);
    }

    @Override // J4.B.b
    public final void P(final C7059w c7059w, final int i10) {
        if (y0(20)) {
            F3.m.n(i10 >= 0);
            h(new c() { // from class: J4.W0
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i11) throws RemoteException {
                    C1391e1 c1391e1 = this.f8318a;
                    int iX0 = c1391e1.x0();
                    int i12 = i10;
                    C7059w c7059w2 = c7059w;
                    BinderC1495z1 binderC1495z1 = c1391e1.f8499c;
                    if (iX0 >= 2) {
                        rVar.T2(binderC1495z1, i11, i12, c7059w2.d(c1391e1.x0(), true));
                    } else {
                        rVar.B1(binderC1495z1, i11, i12 + 1, c7059w2.d(c1391e1.x0(), true));
                        rVar.F(binderC1495z1, i11, i12);
                    }
                }
            });
            J0(i10, i10 + 1, Uf.E.E(c7059w));
        }
    }

    public final void P0(boolean z10) {
        m4 m4Var = this.f8512q;
        int i10 = m4Var.f8820z;
        int i11 = i10 == 1 ? 0 : i10;
        if (m4Var.f8817v == z10 && i10 == i11) {
            return;
        }
        this.f8493F = k4.c(m4Var, this.f8493F, this.f8494G, t0().f7999f);
        this.f8494G = SystemClock.elapsedRealtime();
        R0(this.f8512q.d(1, i11, z10), null, 1, null, null);
    }

    @Override // J4.B.b
    public final C7052o Q() {
        return this.f8512q.f8814s;
    }

    public final void Q0(final Surface surface, final int i10, final int i11) {
        if (k()) {
            if (x0() >= 8) {
                i(new c() { // from class: J4.c1
                    @Override // J4.C1391e1.c
                    public final void e(r rVar, int i12) throws RemoteException {
                        rVar.L(this.f8454a.f8499c, i12, surface, i10, i11);
                    }
                });
            } else {
                i(new P(this, surface));
            }
        }
    }

    @Override // J4.B.b
    public final void R(final int i10, final int i11) {
        if (y0(33)) {
            h(new c() { // from class: J4.V
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i12) throws RemoteException {
                    rVar.S(this.f8297a.f8499c, i12, i10, i11);
                }
            });
            m4 m4Var = this.f8512q;
            C7052o c7052o = m4Var.f8814s;
            if (m4Var.f8815t == i10 || c7052o.f86813b > i10) {
                return;
            }
            int i12 = c7052o.f86814c;
            if (i12 == 0 || i10 <= i12) {
                this.f8512q = m4Var.c(i10, m4Var.f8816u);
                C1004w.a<z3.F.c> aVar = new C1004w.a() { // from class: J4.W
                    @Override // C3.C1004w.a
                    public final void invoke(Object obj) {
                        ((z3.F.c) obj).onDeviceVolumeChanged(i10, this.f8316a.f8512q.f8816u);
                    }
                };
                C1004w<z3.F.c> c1004w = this.f8505i;
                c1004w.c(30, aVar);
                c1004w.b();
            }
        }
    }

    public final void R0(m4 m4Var, Integer num, Integer num2, Integer num3, Integer num4) {
        m4 m4Var2 = this.f8512q;
        this.f8512q = m4Var;
        E0(m4Var2, m4Var, num, num2, num3, num4);
    }

    @Override // J4.B.b
    public final void S(C7059w c7059w) {
        if (y0(31)) {
            h(new M(this, 0, c7059w));
            O0(Collections.singletonList(c7059w), -1, com.google.android.exoplayer2.C.TIME_UNSET, true);
        }
    }

    @Override // J4.B.b
    public final void T(final List<C7059w> list, final int i10, final long j10) {
        if (y0(20)) {
            h(new c() { // from class: J4.F
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i11) throws RemoteException {
                    C1391e1 c1391e1 = this.f8047a;
                    c1391e1.getClass();
                    Uf.E.b bVar = Uf.E.f22670b;
                    Uf.E.a aVar = new Uf.E.a();
                    int i12 = 0;
                    while (true) {
                        List list2 = list;
                        if (i12 >= list2.size()) {
                            rVar.l2(c1391e1.f8499c, i11, new BinderC7046i(aVar.g()), i10, j10);
                            return;
                        }
                        aVar.c(((C7059w) list2.get(i12)).d(c1391e1.x0(), true));
                        i12++;
                    }
                }
            });
            O0(list, i10, j10, false);
        }
    }

    @Override // J4.B.b
    public final long U() {
        return this.f8512q.f8793D;
    }

    @Override // J4.B.b
    public final void V(int i10, List<C7059w> list) {
        if (y0(20)) {
            F3.m.n(i10 >= 0);
            h(new I(this, i10, list));
            c(i10, list);
        }
    }

    @Override // J4.B.b
    public final void W(final C7059w c7059w, final long j10) {
        if (y0(31)) {
            h(new c() { // from class: J4.a1
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i10) throws RemoteException {
                    C1391e1 c1391e1 = this.f8380a;
                    rVar.B2(c1391e1.f8499c, i10, c7059w.d(c1391e1.x0(), true), j10);
                }
            });
            O0(Collections.singletonList(c7059w), -1, j10, false);
        }
    }

    @Override // J4.B.b
    public final p509z3.y X() {
        return this.f8512q.f8808m;
    }

    @Override // J4.B.b
    public final void Y(z3.F.c cVar) {
        this.f8505i.a(cVar);
    }

    @Override // J4.B.b
    public final int Z() {
        return s0(this.f8512q);
    }

    @Override // J4.B.b
    public final p509z3.D a() {
        return this.f8512q.f8797a;
    }

    @Override // J4.B.b
    public final void a0(final int i10, final int i11) {
        if (y0(20)) {
            F3.m.n(i10 >= 0 && i11 >= 0);
            h(new c() { // from class: J4.u0
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i12) throws RemoteException {
                    rVar.N2(this.f9029a.f8499c, i12, i10, i11);
                }
            });
            D0(i10, i10 + 1, i11);
        }
    }

    @Override // J4.B.b
    public final void b(p509z3.E e10) {
        if (y0(13)) {
            h(new J0(this, e10));
            if (this.f8512q.f8803g.equals(e10)) {
                return;
            }
            this.f8512q = this.f8512q.e(e10);
            G8.l lVar = new G8.l(e10, 1);
            C1004w<z3.F.c> c1004w = this.f8505i;
            c1004w.c(12, lVar);
            c1004w.b();
        }
    }

    @Override // J4.B.b
    public final void b0(final int i10, final int i11, final int i12) {
        if (y0(20)) {
            F3.m.n(i10 >= 0 && i10 <= i11 && i12 >= 0);
            h(new c() { // from class: J4.c0
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i13) throws RemoteException {
                    rVar.U2(this.f8450a.f8499c, i13, i10, i11, i12);
                }
            });
            D0(i10, i11, i12);
        }
    }

    public final void c(int i10, List<C7059w> list) {
        if (list.isEmpty()) {
            return;
        }
        if (this.f8512q.f8806j.p()) {
            O0(list, -1, com.google.android.exoplayer2.C.TIME_UNSET, false);
        } else {
            R0(z0(this.f8512q, Math.min(i10, this.f8512q.f8806j.o()), list, getCurrentPosition(), getContentPosition()), 0, null, null, this.f8512q.f8806j.p() ? 3 : null);
        }
    }

    @Override // J4.B.b
    public final void c0(List<C7059w> list) {
        if (y0(20)) {
            h(new N(this, list));
            c(this.f8512q.f8806j.o(), list);
        }
    }

    public final void d() {
        i4.g gVar = this.f8489B;
        if (gVar != null) {
            gVar.removeCallback(this.f8504h);
            this.f8489B = null;
        }
        if (this.f8488A != null) {
            this.f8488A = null;
        }
    }

    @Override // J4.B.b
    public final boolean d0() {
        return this.f8512q.f8816u;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        if (r7.f86459a.a(25, 33, 26, 34) == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final z3.F.a e(z3.F.a r7, z3.F.a r8) {
        /*
            r6 = this;
            z3.F$a r7 = J4.k4.d(r7, r8)
            J4.m4 r6 = r6.f8512q
            z3.o r6 = r6.f8814s
            int r6 = r6.f86812a
            if (r6 != 0) goto Le
            r6 = 1
            goto Lf
        Le:
            r6 = 0
        Lf:
            r8 = 32
            boolean r0 = r7.a(r8)
            r1 = 34
            r2 = 26
            r3 = 33
            r4 = 25
            if (r0 == 0) goto L2e
            if (r6 == 0) goto L2d
            int[] r0 = new int[]{r4, r3, r2, r1}
            z3.q r5 = r7.f86459a
            boolean r0 = r5.a(r0)
            if (r0 != 0) goto L2e
        L2d:
            return r7
        L2e:
            z3.F$a$a r0 = new z3.F$a$a
            r0.<init>(r7)
            z3.q$a r7 = r0.f86461a
            r7.a(r8)
            r0.c(r4, r6)
            r0.c(r3, r6)
            r0.c(r2, r6)
            r0.c(r1, r6)
            z3.F$a r6 = r0.b()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: J4.C1391e1.e(z3.F$a, z3.F$a):z3.F$a");
    }

    @Override // J4.B.b
    @Deprecated
    public final void e0(final int i10) {
        if (y0(25)) {
            h(new c() { // from class: J4.y0
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i11) throws RemoteException {
                    rVar.b1(this.f9126a.f8499c, i11, i10);
                }
            });
            m4 m4Var = this.f8512q;
            C7052o c7052o = m4Var.f8814s;
            if (m4Var.f8815t == i10 || c7052o.f86813b > i10) {
                return;
            }
            int i11 = c7052o.f86814c;
            if (i11 == 0 || i10 <= i11) {
                this.f8512q = m4Var.c(i10, m4Var.f8816u);
                C1004w.a<z3.F.c> aVar = new C1004w.a() { // from class: J4.z0
                    @Override // C3.C1004w.a
                    public final void invoke(Object obj) {
                        ((z3.F.c) obj).onDeviceVolumeChanged(i10, this.f9147a.f8512q.f8816u);
                    }
                };
                C1004w<z3.F.c> c1004w = this.f8505i;
                c1004w.c(30, aVar);
                c1004w.b();
            }
        }
    }

    @Override // J4.B.b
    public final void f0(i4.g gVar) {
        if (y0(27)) {
            if (gVar == null) {
                if (y0(27)) {
                    d();
                    Q0(null, 0, 0);
                    G0(0, 0);
                    return;
                }
                return;
            }
            if (this.f8489B == gVar) {
                return;
            }
            d();
            this.f8489B = gVar;
            gVar.f8636c = this.f8504h;
            Surface surface = gVar.f8634a;
            if (surface == null || !surface.isValid()) {
                this.f8488A = null;
                Q0(null, 0, 0);
                G0(0, 0);
            } else {
                this.f8488A = surface;
                Rect rect = gVar.f8635b;
                Q0(surface, rect.width(), rect.height());
                G0(rect.width(), rect.height());
            }
        }
    }

    public final Zf.q<v4> g(r rVar, c cVar, boolean z10) {
        MediaController mediaController;
        if (rVar == null) {
            return F9.i.e(-4);
        }
        if (Build.VERSION.SDK_INT >= 31 && (mediaController = this.f8492E) != null) {
            mediaController.getTransportControls().sendCustomAction("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST", (Bundle) null);
        }
        v4 v4Var = new v4(1);
        q4 q4Var = this.f8498b;
        q4.a aVarA = q4Var.a(v4Var);
        C1094b<Integer> c1094b = this.f8507k;
        int i10 = aVarA.f8974h;
        if (z10) {
            if (c1094b.isEmpty()) {
                this.f8495H = this.f8512q;
            }
            c1094b.add(Integer.valueOf(i10));
        }
        try {
            cVar.e(rVar, i10);
            return aVarA;
        } catch (RemoteException e10) {
            C1005x.h("Cannot connect to the service or the session is gone", e10);
            c1094b.remove(Integer.valueOf(i10));
            q4Var.d(i10, new v4(-100));
            return aVarA;
        }
    }

    @Override // J4.B.b
    public final void g0() {
        if (y0(12)) {
            h(new C1352n(this, 1));
            N0(1, this.f8512q.f8793D);
        }
    }

    @Override // J4.B.b
    public final C7043f getAudioAttributes() {
        return this.f8512q.f8812q;
    }

    @Override // J4.B.b
    public final int getBufferedPercentage() {
        return this.f8512q.f8799c.f9055f;
    }

    @Override // J4.B.b
    public final long getBufferedPosition() {
        return this.f8512q.f8799c.f9054e;
    }

    @Override // J4.B.b
    public final long getContentBufferedPosition() {
        return this.f8512q.f8799c.f9059j;
    }

    @Override // J4.B.b
    public final long getContentDuration() {
        return this.f8512q.f8799c.f9058i;
    }

    @Override // J4.B.b
    public final long getContentPosition() {
        u4 u4Var = this.f8512q.f8799c;
        return !u4Var.f9051b ? getCurrentPosition() : u4Var.f9050a.f86475g;
    }

    @Override // J4.B.b
    public final int getCurrentAdGroupIndex() {
        return this.f8512q.f8799c.f9050a.f86476h;
    }

    @Override // J4.B.b
    public final int getCurrentAdIndexInAdGroup() {
        return this.f8512q.f8799c.f9050a.f86477i;
    }

    @Override // J4.B.b
    public final int getCurrentPeriodIndex() {
        return this.f8512q.f8799c.f9050a.f86473e;
    }

    @Override // J4.B.b
    public final long getCurrentPosition() {
        long jC = k4.c(this.f8512q, this.f8493F, this.f8494G, t0().f7999f);
        this.f8493F = jC;
        return jC;
    }

    @Override // J4.B.b
    public final p509z3.M getCurrentTimeline() {
        return this.f8512q.f8806j;
    }

    @Override // J4.B.b
    public final long getDuration() {
        return this.f8512q.f8799c.f9053d;
    }

    @Override // J4.B.b
    public final boolean getPlayWhenReady() {
        return this.f8512q.f8817v;
    }

    @Override // J4.B.b
    public final p509z3.E getPlaybackParameters() {
        return this.f8512q.f8803g;
    }

    @Override // J4.B.b
    public final int getPlaybackState() {
        return this.f8512q.f8790A;
    }

    @Override // J4.B.b
    public final int getPlaybackSuppressionReason() {
        return this.f8512q.f8820z;
    }

    @Override // J4.B.b
    public final int getRepeatMode() {
        return this.f8512q.f8804h;
    }

    @Override // J4.B.b
    public final boolean getShuffleModeEnabled() {
        return this.f8512q.f8805i;
    }

    @Override // J4.B.b
    public final long getTotalBufferedDuration() {
        return this.f8512q.f8799c.f9056g;
    }

    @Override // J4.B.b
    public final float getVolume() {
        return this.f8512q.f8809n;
    }

    public final void h(c cVar) {
        a aVar = this.f8506j;
        if (C1391e1.this.f8491D != null) {
            Handler handler = aVar.f8521a;
            if (!handler.hasMessages(1)) {
                handler.sendEmptyMessage(1);
            }
        }
        g(this.f8491D, cVar, true);
    }

    @Override // J4.B.b
    public final void h0() {
        if (y0(11)) {
            h(new G8.v(this));
            N0(7, -this.f8512q.f8792C);
        }
    }

    public final void i(c cVar) {
        a aVar = this.f8506j;
        if (C1391e1.this.f8491D != null) {
            Handler handler = aVar.f8521a;
            if (!handler.hasMessages(1)) {
                handler.sendEmptyMessage(1);
            }
        }
        Zf.q<v4> qVarG = g(this.f8491D, cVar, true);
        try {
            C1463t.v(qVarG);
        } catch (ExecutionException e10) {
            throw new IllegalStateException(e10);
        } catch (TimeoutException e11) {
            if (qVarG instanceof q4.a) {
                int i10 = ((q4.a) qVarG).f8974h;
                this.f8507k.remove(Integer.valueOf(i10));
                this.f8498b.d(i10, new v4(-1));
            }
            C1005x.h("Synchronous command takes too long on the session side.", e11);
        }
    }

    @Override // J4.B.b
    public final p509z3.y i0() {
        return this.f8512q.f8791B;
    }

    @Override // J4.B.b
    public final boolean isLoading() {
        return this.f8512q.f8819y;
    }

    @Override // J4.B.b
    public final boolean isPlaying() {
        return this.f8512q.f8818x;
    }

    @Override // J4.B.b
    public final boolean isPlayingAd() {
        return this.f8512q.f8799c.f9051b;
    }

    @Override // J4.B.b
    public final void j(final float f10) {
        if (y0(13)) {
            h(new c() { // from class: J4.X
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i10) throws RemoteException {
                    rVar.g3(this.f8333a.f8499c, i10, f10);
                }
            });
            p509z3.E e10 = this.f8512q.f8803g;
            if (e10.f86454a != f10) {
                p509z3.E e11 = new p509z3.E(f10, e10.f86455b);
                this.f8512q = this.f8512q.e(e11);
                Y y10 = new Y(e11, 0);
                C1004w<z3.F.c> c1004w = this.f8505i;
                c1004w.c(12, y10);
                c1004w.b();
            }
        }
    }

    @Override // J4.B.b
    public final void j0(List list) {
        if (y0(20)) {
            h(new H(this, list));
            O0(list, -1, com.google.android.exoplayer2.C.TIME_UNSET, true);
        }
    }

    @Override // J4.B.b
    public final boolean k() {
        return this.f8491D != null;
    }

    @Override // J4.B.b
    public final long k0() {
        return this.f8512q.f8792C;
    }

    @Override // J4.B.b
    public final void l() {
        if (y0(20)) {
            h(new C1323t(this, 1));
            I0(0, Log.LOG_LEVEL_OFF);
        }
    }

    @Override // J4.B.b
    public final s4 l0() {
        return this.w;
    }

    @Override // J4.B.b
    public final void m(z3.F.c cVar) {
        this.f8505i.e(cVar);
    }

    @Override // J4.B.b
    public final Bundle m0() {
        return this.f8496I;
    }

    @Override // J4.B.b
    public final void n() {
        if (y0(6)) {
            h(new Z(this, 0));
            if (w0() != -1) {
                M0(w0(), 1, com.google.android.exoplayer2.C.TIME_UNSET);
            }
        }
    }

    @Override // J4.B.b
    public final void n0() {
        r rVar;
        w4 w4Var = this.f8501e;
        int type = w4Var.f9097a.getType();
        w4.a aVar = w4Var.f9097a;
        Context context = this.f8500d;
        Bundle bundle = this.f8502f;
        if (type == 0) {
            this.f8510o = null;
            Object objW = aVar.w();
            objW.getClass();
            IBinder iBinder = (IBinder) objW;
            int i10 = r.a.f8976f;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSession");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof r)) {
                r.a.C0074a c0074a = new r.a.C0074a();
                c0074a.f8977f = iBinder;
                rVar = c0074a;
            } else {
                rVar = (r) iInterfaceQueryLocalInterface;
            }
            int iB = this.f8498b.b();
            String packageName = context.getPackageName();
            int iMyPid = Process.myPid();
            this.f8497a.getClass();
            try {
                rVar.c1(this.f8499c, iB, new C1424l(packageName, iMyPid, bundle).b());
                return;
            } catch (RemoteException e10) {
                C1005x.h("Failed to call connection request.", e10);
            }
        } else {
            this.f8510o = new d(bundle);
            Intent intent = new Intent("androidx.media3.session.MediaSessionService");
            intent.setClassName(aVar.v(), aVar.x());
            try {
                if (context.bindService(intent, this.f8510o, 4097)) {
                    return;
                }
                C1005x.g("bind to " + w4Var + " failed");
            } catch (SecurityException e11) {
                C1005x.h("bind to " + w4Var + " not allowed", e11);
            }
        }
        B bT0 = t0();
        B bT1 = t0();
        Objects.requireNonNull(bT1);
        bT0.p0(new RunnableC1430m0(bT1, 0));
    }

    @Override // J4.B.b
    public final void o(final int i10, final boolean z10) {
        if (y0(34)) {
            h(new c() { // from class: J4.a0
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i11) throws RemoteException {
                    rVar.A2(this.f8377a.f8499c, i11, z10, i10);
                }
            });
            m4 m4Var = this.f8512q;
            if (m4Var.f8816u != z10) {
                this.f8512q = m4Var.c(m4Var.f8815t, z10);
                C1004w.a<z3.F.c> aVar = new C1004w.a() { // from class: J4.b0
                    @Override // C3.C1004w.a
                    public final void invoke(Object obj) {
                        ((z3.F.c) obj).onDeviceVolumeChanged(this.f8433a.f8512q.f8815t, z10);
                    }
                };
                C1004w<z3.F.c> c1004w = this.f8505i;
                c1004w.c(30, aVar);
                c1004w.b();
            }
        }
    }

    @Override // J4.B.b
    public final Uf.E<C1394f> o0() {
        return this.f8516u;
    }

    @Override // J4.B.b
    @Deprecated
    public final void p() {
        if (y0(26)) {
            h(new C2.f(this));
            m4 m4Var = this.f8512q;
            final int i10 = m4Var.f8815t - 1;
            if (i10 >= m4Var.f8814s.f86813b) {
                this.f8512q = m4Var.c(i10, m4Var.f8816u);
                C1004w.a<z3.F.c> aVar = new C1004w.a() { // from class: J4.A0
                    @Override // C3.C1004w.a
                    public final void invoke(Object obj) {
                        ((z3.F.c) obj).onDeviceVolumeChanged(i10, this.f7979a.f8512q.f8816u);
                    }
                };
                C1004w<z3.F.c> c1004w = this.f8505i;
                c1004w.c(30, aVar);
                c1004w.b();
            }
        }
    }

    @Override // J4.B.b
    public final Zf.q<v4> p0(final r4 r4Var, final Bundle bundle) {
        if (x0() >= 7) {
            return x0() < 7 ? p0(r4Var, bundle) : r0(r4Var, new T0(this, r4Var, bundle));
        }
        return r0(r4Var, new c() { // from class: J4.T
            @Override // J4.C1391e1.c
            public final void e(r rVar, int i10) throws RemoteException {
                C1391e1 c1391e1 = this.f8269a;
                c1391e1.getClass();
                rVar.P0(c1391e1.f8499c, i10, r4Var.b(), bundle);
            }
        });
    }

    @Override // J4.B.b
    public final void pause() {
        if (y0(1)) {
            h(new G8.w(this, 1));
            P0(false);
        }
    }

    @Override // J4.B.b
    public final void play() {
        if (!y0(1)) {
            C1005x.g("Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
        } else {
            h(new I3.B(this));
            P0(true);
        }
    }

    @Override // J4.B.b
    public final void prepare() {
        if (y0(2)) {
            h(new C1420k0(this, 0));
            m4 m4Var = this.f8512q;
            if (m4Var.f8790A == 1) {
                R0(m4Var.f(m4Var.f8806j.p() ? 4 : 2, null), null, null, null, null);
            }
        }
    }

    @Override // J4.B.b
    public final void q(final int i10) {
        if (y0(34)) {
            h(new c() { // from class: J4.h0
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i11) throws RemoteException {
                    rVar.p1(this.f8595a.f8499c, i11, i10);
                }
            });
            m4 m4Var = this.f8512q;
            final int i11 = m4Var.f8815t + 1;
            int i12 = m4Var.f8814s.f86814c;
            if (i12 == 0 || i11 <= i12) {
                this.f8512q = m4Var.c(i11, m4Var.f8816u);
                C1004w.a<z3.F.c> aVar = new C1004w.a() { // from class: J4.i0
                    @Override // C3.C1004w.a
                    public final void invoke(Object obj) {
                        ((z3.F.c) obj).onDeviceVolumeChanged(i11, this.f8618a.f8512q.f8816u);
                    }
                };
                C1004w<z3.F.c> c1004w = this.f8505i;
                c1004w.c(30, aVar);
                c1004w.b();
            }
        }
    }

    @Override // J4.B.b
    public final Bundle q0() {
        return this.f8502f;
    }

    @Override // J4.B.b
    public final void r(C7059w c7059w) {
        if (y0(31)) {
            h(new X0(this, 0, c7059w));
            O0(Collections.singletonList(c7059w), -1, com.google.android.exoplayer2.C.TIME_UNSET, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    public final Zf.q<v4> r0(r4 r4Var, c cVar) {
        r rVar;
        F3.m.n(r4Var.f8989a == 0);
        s4 s4Var = this.w;
        s4Var.getClass();
        if (s4Var.f9002a.contains(r4Var)) {
            rVar = this.f8491D;
        } else {
            String str = r4Var.f8990b;
            if (C1394f.n(str)) {
                rVar = this.f8491D;
            } else {
                C1005x.g("Controller isn't allowed to call custom session command:".concat(str));
                rVar = null;
            }
        }
        return g(rVar, cVar, false);
    }

    @Override // J4.B.b
    public final void release() {
        r rVar = this.f8491D;
        if (this.f8511p) {
            return;
        }
        this.f8511p = true;
        this.f8509n = null;
        this.f8508m.removeCallbacksAndMessages(null);
        d();
        a aVar = this.f8506j;
        Handler handler = aVar.f8521a;
        if (handler.hasMessages(1)) {
            aVar.a();
        }
        handler.removeCallbacksAndMessages(null);
        this.f8491D = null;
        if (rVar != null && rVar.asBinder().isBinderAlive()) {
            int iB = this.f8498b.b();
            try {
                rVar.asBinder().unlinkToDeath(this.f8503g, 0);
                rVar.H(this.f8499c, iB);
            } catch (RemoteException unused) {
            }
        }
        this.f8505i.d();
        q4 q4Var = this.f8498b;
        Y0 y10 = new Y0(this, 0);
        synchronized (q4Var.f8968a) {
            try {
                Handler handlerP = C3.d0.p(null);
                q4Var.f8972e = handlerP;
                q4Var.f8971d = y10;
                if (q4Var.f8970c.isEmpty()) {
                    q4Var.c();
                } else {
                    handlerP.postDelayed(new p4(q4Var, 0), 30000L);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // J4.B.b
    public final void s(final int i10, final int i11, final List<C7059w> list) {
        if (y0(20)) {
            F3.m.n(i10 >= 0 && i10 <= i11);
            h(new c() { // from class: J4.b1
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i12) throws RemoteException {
                    C1391e1 c1391e1 = this.f8435a;
                    c1391e1.getClass();
                    Uf.E.b bVar = Uf.E.f22670b;
                    Uf.E.a aVar = new Uf.E.a();
                    int i13 = 0;
                    while (true) {
                        List list2 = list;
                        if (i13 >= list2.size()) {
                            break;
                        }
                        aVar.c(((C7059w) list2.get(i13)).d(c1391e1.x0(), true));
                        i13++;
                    }
                    BinderC7046i binderC7046i = new BinderC7046i(aVar.g());
                    int iX0 = c1391e1.x0();
                    int i14 = i10;
                    int i15 = i11;
                    if (iX0 >= 2) {
                        rVar.J1(c1391e1.f8499c, i12, i14, i15, binderC7046i);
                        return;
                    }
                    BinderC1495z1 binderC1495z1 = c1391e1.f8499c;
                    rVar.q1(binderC1495z1, i12, i15, binderC7046i);
                    rVar.H1(binderC1495z1, i12, i14, i15);
                }
            });
            J0(i10, i11, list);
        }
    }

    @Override // J4.B.b
    public final void seekTo(final long j10) {
        if (y0(5)) {
            h(new c() { // from class: J4.R0
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i10) throws RemoteException {
                    rVar.t2(this.f8241a.f8499c, i10, j10);
                }
            });
            M0(s0(this.f8512q), 1, j10);
        }
    }

    @Override // J4.B.b
    public final void seekToDefaultPosition() {
        if (y0(4)) {
            h(new U(this));
            M0(s0(this.f8512q), 1, com.google.android.exoplayer2.C.TIME_UNSET);
        }
    }

    @Override // J4.B.b
    public final void setPlayWhenReady(final boolean z10) {
        if (y0(1)) {
            h(new c() { // from class: J4.t0
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i10) throws RemoteException {
                    rVar.I2(this.f9004a.f8499c, i10, z10);
                }
            });
            P0(z10);
        } else if (z10) {
            C1005x.g("Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
        }
    }

    @Override // J4.B.b
    public final void setRepeatMode(final int i10) {
        if (y0(15)) {
            h(new c() { // from class: J4.w0
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i11) throws RemoteException {
                    rVar.X(this.f9085a.f8499c, i11, i10);
                }
            });
            m4 m4Var = this.f8512q;
            if (m4Var.f8804h != i10) {
                this.f8512q = m4Var.i(i10);
                C1004w.a<z3.F.c> aVar = new C1004w.a() { // from class: J4.x0
                    @Override // C3.C1004w.a
                    public final void invoke(Object obj) {
                        ((z3.F.c) obj).onRepeatModeChanged(i10);
                    }
                };
                C1004w<z3.F.c> c1004w = this.f8505i;
                c1004w.c(8, aVar);
                c1004w.b();
            }
        }
    }

    @Override // J4.B.b
    public final void setShuffleModeEnabled(final boolean z10) {
        if (y0(14)) {
            h(new c() { // from class: J4.d0
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i10) throws RemoteException {
                    rVar.k2(this.f8474a.f8499c, i10, z10);
                }
            });
            m4 m4Var = this.f8512q;
            if (m4Var.f8805i != z10) {
                this.f8512q = m4Var.k(z10);
                C1004w.a<z3.F.c> aVar = new C1004w.a() { // from class: J4.e0
                    @Override // C3.C1004w.a
                    public final void invoke(Object obj) {
                        ((z3.F.c) obj).onShuffleModeEnabledChanged(z10);
                    }
                };
                C1004w<z3.F.c> c1004w = this.f8505i;
                c1004w.c(9, aVar);
                c1004w.b();
            }
        }
    }

    @Override // J4.B.b
    public final void setVideoSurface(Surface surface) {
        if (y0(27)) {
            d();
            this.f8488A = surface;
            int i10 = surface == null ? 0 : -1;
            Q0(surface, i10, i10);
            G0(i10, i10);
        }
    }

    @Override // J4.B.b
    public final void setVolume(final float f10) {
        if (y0(24)) {
            h(new c() { // from class: J4.o0
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i10) throws RemoteException {
                    rVar.y2(this.f8840a.f8499c, i10, f10);
                }
            });
            m4 m4Var = this.f8512q;
            if (m4Var.f8809n != f10) {
                this.f8512q = m4Var.p(f10);
                C1004w.a<z3.F.c> aVar = new C1004w.a() { // from class: J4.p0
                    @Override // C3.C1004w.a
                    public final void invoke(Object obj) {
                        ((z3.F.c) obj).onVolumeChanged(f10);
                    }
                };
                C1004w<z3.F.c> c1004w = this.f8505i;
                c1004w.c(22, aVar);
                c1004w.b();
            }
        }
    }

    @Override // J4.B.b
    public final void stop() {
        if (y0(3)) {
            h(new C1415j0(this, 0));
            m4 m4Var = this.f8512q;
            u4 u4Var = this.f8512q.f8799c;
            z3.F.d dVar = u4Var.f9050a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            u4 u4Var2 = this.f8512q.f8799c;
            long j10 = u4Var2.f9053d;
            long j11 = u4Var2.f9050a.f86474f;
            int iB = k4.b(j11, j10);
            u4 u4Var3 = this.f8512q.f8799c;
            m4 m4VarJ = m4Var.j(new u4(dVar, u4Var.f9051b, jElapsedRealtime, j10, j11, iB, 0L, u4Var3.f9057h, u4Var3.f9058i, u4Var3.f9050a.f86474f));
            this.f8512q = m4VarJ;
            if (m4VarJ.f8790A != 1) {
                this.f8512q = m4VarJ.f(1, m4VarJ.f8797a);
                J3.A a10 = new J3.A(1);
                C1004w<z3.F.c> c1004w = this.f8505i;
                c1004w.c(4, a10);
                c1004w.b();
            }
        }
    }

    @Override // J4.B.b
    public final void t(final int i10) {
        if (y0(20)) {
            F3.m.n(i10 >= 0);
            h(new c() { // from class: J4.S0
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i11) throws RemoteException {
                    rVar.F(this.f8257a.f8499c, i11, i10);
                }
            });
            I0(i10, i10 + 1);
        }
    }

    public B t0() {
        return this.f8497a;
    }

    @Override // J4.B.b
    public final void u(final C7043f c7043f, final boolean z10) {
        if (y0(35)) {
            h(new c() { // from class: J4.B0
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i10) throws RemoteException {
                    C1391e1 c1391e1 = this.f8002a;
                    c1391e1.getClass();
                    rVar.u1(c1391e1.f8499c, i10, c7043f.d(), z10);
                }
            });
            if (this.f8512q.f8812q.equals(c7043f)) {
                return;
            }
            this.f8512q = this.f8512q.a(c7043f);
            D9.o oVar = new D9.o(c7043f, 1);
            C1004w<z3.F.c> c1004w = this.f8505i;
            c1004w.c(20, oVar);
            c1004w.b();
        }
    }

    public final int u0() {
        if (this.f8512q.f8806j.p()) {
            return -1;
        }
        m4 m4Var = this.f8512q;
        p509z3.M m10 = m4Var.f8806j;
        int iS0 = s0(m4Var);
        m4 m4Var2 = this.f8512q;
        int i10 = m4Var2.f8804h;
        if (i10 == 1) {
            i10 = 0;
        }
        return m10.e(iS0, i10, m4Var2.f8805i);
    }

    @Override // J4.B.b
    public final void v(int i10, int i11) {
        if (y0(20)) {
            F3.m.n(i10 >= 0 && i11 >= i10);
            h(new D0(i10, i11, this));
            I0(i10, i11);
        }
    }

    public final b v0(p509z3.M m10, int i10, long j10) {
        if (m10.p()) {
            return null;
        }
        z3.M.d dVar = new z3.M.d();
        z3.M.b bVar = new z3.M.b();
        if (i10 == -1 || i10 >= m10.o()) {
            i10 = m10.a(this.f8512q.f8805i);
            j10 = C3.d0.e0(m10.m(i10, dVar, 0L).f86543m);
        }
        long jN = C3.d0.N(j10);
        F3.m.s(i10, m10.o());
        m10.n(i10, dVar);
        if (jN == com.google.android.exoplayer2.C.TIME_UNSET) {
            jN = dVar.f86543m;
            if (jN == com.google.android.exoplayer2.C.TIME_UNSET) {
                return null;
            }
        }
        int i11 = dVar.f86545o;
        m10.f(i11, bVar, false);
        while (i11 < dVar.f86546p && bVar.f86508e != jN) {
            int i12 = i11 + 1;
            if (m10.f(i12, bVar, false).f86508e > jN) {
                break;
            }
            i11 = i12;
        }
        m10.f(i11, bVar, false);
        return new b(i11, jN - bVar.f86508e);
    }

    @Override // J4.B.b
    public final void w() {
        if (y0(7)) {
            h(new G8.t(this, 4));
            p509z3.M m10 = this.f8512q.f8806j;
            if (m10.p() || isPlayingAd()) {
                return;
            }
            boolean z10 = w0() != -1;
            z3.M.d dVarM = m10.m(s0(this.f8512q), new z3.M.d(), 0L);
            if (dVarM.f86541j && dVarM.a()) {
                if (z10) {
                    M0(w0(), 1, com.google.android.exoplayer2.C.TIME_UNSET);
                }
            } else if (!z10 || getCurrentPosition() > this.f8512q.f8794E) {
                M0(s0(this.f8512q), 1, 0L);
            } else {
                M0(w0(), 1, com.google.android.exoplayer2.C.TIME_UNSET);
            }
        }
    }

    public final int w0() {
        if (this.f8512q.f8806j.p()) {
            return -1;
        }
        m4 m4Var = this.f8512q;
        p509z3.M m10 = m4Var.f8806j;
        int iS0 = s0(m4Var);
        m4 m4Var2 = this.f8512q;
        int i10 = m4Var2.f8804h;
        if (i10 == 1) {
            i10 = 0;
        }
        return m10.k(iS0, i10, m4Var2.f8805i);
    }

    @Override // J4.B.b
    public final void x() {
        if (y0(24)) {
            final float f10 = this.f8512q.f8810o;
            h(new c() { // from class: J4.q0
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i10) throws RemoteException {
                    C1391e1 c1391e1 = this.f8931a;
                    int iX0 = c1391e1.x0();
                    BinderC1495z1 binderC1495z1 = c1391e1.f8499c;
                    if (iX0 >= 6) {
                        rVar.b3(binderC1495z1, i10);
                    } else {
                        rVar.y2(binderC1495z1, i10, f10);
                    }
                }
            });
            m4 m4Var = this.f8512q;
            float f11 = m4Var.f8809n;
            if (f11 == m4Var.f8810o || f11 != 0.0f) {
                return;
            }
            this.f8512q = m4Var.p(f10);
            C1454r0 c1454r0 = new C1454r0(f10);
            C1004w<z3.F.c> c1004w = this.f8505i;
            c1004w.c(22, c1454r0);
            c1004w.b();
        }
    }

    public final int x0() {
        w4 w4Var = this.f8509n;
        w4Var.getClass();
        return w4Var.f9097a.y();
    }

    @Override // J4.B.b
    public final void y() {
        if (y0(8)) {
            h(new C2.c(this, 3));
            if (u0() != -1) {
                M0(u0(), 1, com.google.android.exoplayer2.C.TIME_UNSET);
            }
        }
    }

    public final boolean y0(int i10) {
        if (this.f8520z.a(i10)) {
            return true;
        }
        A3.f.f(i10, "Controller isn't allowed to call command= ");
        return false;
    }

    @Override // J4.B.b
    public final void z(final int i10) {
        if (y0(34)) {
            h(new c() { // from class: J4.v0
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i11) throws RemoteException {
                    rVar.p3(this.f9063a.f8499c, i11, i10);
                }
            });
            m4 m4Var = this.f8512q;
            final int i11 = m4Var.f8815t - 1;
            if (i11 >= m4Var.f8814s.f86813b) {
                this.f8512q = m4Var.c(i11, m4Var.f8816u);
                C1004w.a<z3.F.c> aVar = new C1004w.a() { // from class: J4.C0
                    @Override // C3.C1004w.a
                    public final void invoke(Object obj) {
                        ((z3.F.c) obj).onDeviceVolumeChanged(i11, this.f8015a.f8512q.f8816u);
                    }
                };
                C1004w<z3.F.c> c1004w = this.f8505i;
                c1004w.c(30, aVar);
                c1004w.b();
            }
        }
    }

    @Override // J4.B.b
    public final void seekTo(final int i10, final long j10) {
        if (y0(10)) {
            F3.m.n(i10 >= 0);
            h(new c() { // from class: J4.V0
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i11) throws RemoteException {
                    rVar.H0(this.f8300a.f8499c, i11, i10, j10);
                }
            });
            M0(i10, 1, j10);
        }
    }

    @Override // J4.B.b
    public final void seekToDefaultPosition(final int i10) {
        if (y0(10)) {
            F3.m.n(i10 >= 0);
            h(new c() { // from class: J4.E
                @Override // J4.C1391e1.c
                public final void e(r rVar, int i11) throws RemoteException {
                    rVar.O0(this.f8036a.f8499c, i11, i10);
                }
            });
            M0(i10, 1, com.google.android.exoplayer2.C.TIME_UNSET);
        }
    }

    /* JADX INFO: renamed from: J4.e1$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
        public e() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            C1391e1.this.getClass();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C1391e1.this.getClass();
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            C1391e1.this.getClass();
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i10, final int i11, final int i12) {
            C1391e1 c1391e1 = C1391e1.this;
            if (c1391e1.f8489B == surfaceHolder && c1391e1.k()) {
                if (c1391e1.x0() >= 8) {
                    c1391e1.i(new c() { // from class: J4.f1
                        @Override // J4.C1391e1.c
                        public final void e(r rVar, int i13) throws RemoteException {
                            C1391e1 c1391e2 = C1391e1.this;
                            rVar.x2(c1391e2.f8499c, i13, i11, i12);
                        }
                    });
                }
                c1391e1.G0(i11, i12);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            C1391e1 c1391e1 = C1391e1.this;
            if (c1391e1.f8489B != surfaceHolder) {
                return;
            }
            c1391e1.f8488A = surfaceHolder.getSurface();
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            c1391e1.Q0(c1391e1.f8488A, surfaceFrame.width(), surfaceFrame.height());
            c1391e1.G0(surfaceFrame.width(), surfaceFrame.height());
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            C1391e1 c1391e1 = C1391e1.this;
            if (c1391e1.f8489B != surfaceHolder) {
                return;
            }
            c1391e1.f8488A = null;
            c1391e1.Q0(null, 0, 0);
            c1391e1.G0(0, 0);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }
}

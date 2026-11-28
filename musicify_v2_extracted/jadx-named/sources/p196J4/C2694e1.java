package p196J4;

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
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import p003A3.C0051f;
import p025B3.C0231c;
import p046C2.C0477c;
import p046C2.C0480f;
import p047C3.C0498L;
import p047C3.C0519d0;
import p047C3.C0549w;
import p047C3.C0550x;
import p047C3.InterfaceC0530j;
import p075D9.C0833j;
import p075D9.C0834k;
import p075D9.C0838o;
import p098Ea.C1054m;
import p108F.C1201b;
import p112F3.C1255m;
import p118F9.C1363i;
import p122Fd.C1415b;
import p134G4.C1513I;
import p138G8.C1586g;
import p138G8.C1588i;
import p138G8.C1590k;
import p138G8.C1591l;
import p138G8.C1595p;
import p138G8.C1597r;
import p138G8.C1598s;
import p138G8.C1599t;
import p138G8.C1601v;
import p138G8.C1602w;
import p174I3.C2181B;
import p174I3.C2190J;
import p174I3.C2246u;
import p174I3.C2248v;
import p174I3.C2252x;
import p177I6.C2307t;
import p195J3.C2444A;
import p195J3.C2499g;
import p195J3.C2513n;
import p217K4.AbstractServiceC3214g;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6772L;
import p434Uf.C6809l0;
import p434Uf.C6811m0;
import p533Zf.InterfaceFutureC8297q;
import p987z3.AbstractC25712M;
import p987z3.BinderC25730i;
import p987z3.C25703D;
import p987z3.C25704E;
import p987z3.C25715P;
import p987z3.C25716Q;
import p987z3.C25721W;
import p987z3.C25722a;
import p987z3.C25727f;
import p987z3.C25736o;
import p987z3.C25742u;
import p987z3.C25744w;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2694e1 implements C2544B.b {

    /* JADX INFO: renamed from: A */
    public Surface f8583A;

    /* JADX INFO: renamed from: B */
    public BinderC2721i4.g f8584B;

    /* JADX INFO: renamed from: D */
    public InterfaceC2770r f8586D;

    /* JADX INFO: renamed from: E */
    public MediaController f8587E;

    /* JADX INFO: renamed from: F */
    public long f8588F;

    /* JADX INFO: renamed from: G */
    public long f8589G;

    /* JADX INFO: renamed from: H */
    public C2745m4 f8590H;

    /* JADX INFO: renamed from: I */
    public Bundle f8591I;

    /* JADX INFO: renamed from: a */
    public final C2544B f8592a;

    /* JADX INFO: renamed from: b */
    public final C2769q4 f8593b;

    /* JADX INFO: renamed from: c */
    public final BinderC2820z1 f8594c;

    /* JADX INFO: renamed from: d */
    public final Context f8595d;

    /* JADX INFO: renamed from: e */
    public final C2805w4 f8596e;

    /* JADX INFO: renamed from: f */
    public final Bundle f8597f;

    /* JADX INFO: renamed from: g */
    public final C2705g0 f8598g;

    /* JADX INFO: renamed from: h */
    public final e f8599h;

    /* JADX INFO: renamed from: i */
    public final C0549w<InterfaceC25705F.c> f8600i;

    /* JADX INFO: renamed from: j */
    public final a f8601j;

    /* JADX INFO: renamed from: k */
    public final C1201b<Integer> f8602k;

    /* JADX INFO: renamed from: l */
    public final SparseArray<C2544B.c> f8603l;

    /* JADX INFO: renamed from: m */
    public final Handler f8604m;

    /* JADX INFO: renamed from: n */
    public C2805w4 f8605n;

    /* JADX INFO: renamed from: o */
    public d f8606o;

    /* JADX INFO: renamed from: p */
    public boolean f8607p;

    /* JADX INFO: renamed from: r */
    public PendingIntent f8609r;

    /* JADX INFO: renamed from: s */
    public AbstractC6765E<C2698f> f8610s;

    /* JADX INFO: renamed from: t */
    public AbstractC6765E<C2698f> f8611t;

    /* JADX INFO: renamed from: u */
    public C6809l0 f8612u;

    /* JADX INFO: renamed from: v */
    public C6809l0 f8613v;

    /* JADX INFO: renamed from: x */
    public InterfaceC25705F.a f8615x;

    /* JADX INFO: renamed from: y */
    public InterfaceC25705F.a f8616y;

    /* JADX INFO: renamed from: z */
    public InterfaceC25705F.a f8617z;

    /* JADX INFO: renamed from: q */
    public C2745m4 f8608q = C2745m4.f8857H;

    /* JADX INFO: renamed from: C */
    public C0498L f8585C = C0498L.f1634c;

    /* JADX INFO: renamed from: w */
    public C2781s4 f8614w = C2781s4.f9108b;

    /* JADX INFO: renamed from: J4.e1$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a */
        public final Handler f8618a;

        public a(Looper looper) {
            this.f8618a = new Handler(looper, new Handler.Callback() { // from class: J4.d1
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    C2694e1.a aVar = this.f8571a;
                    aVar.getClass();
                    if (message.what == 1) {
                        aVar.m4356a();
                    }
                    return true;
                }
            });
        }

        /* JADX INFO: renamed from: a */
        public final void m4356a() {
            C2694e1 c2694e1 = C2694e1.this;
            InterfaceC2770r interfaceC2770r = c2694e1.f8586D;
            if (interfaceC2770r == null || !interfaceC2770r.asBinder().isBinderAlive()) {
                return;
            }
            try {
                c2694e1.f8586D.mo4449y0(c2694e1.f8594c);
            } catch (RemoteException e10) {
                C0550x.m1063h("Error in sending flushCommandQueue", e10);
            }
        }
    }

    /* JADX INFO: renamed from: J4.e1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f8620a;

        /* JADX INFO: renamed from: b */
        public final long f8621b;

        public b(int i10, long j10) {
            this.f8620a = i10;
            this.f8621b = j10;
        }
    }

    /* JADX INFO: renamed from: J4.e1$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: e */
        void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException;
    }

    /* JADX INFO: renamed from: J4.e1$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        public final Bundle f8622a;

        public d(Bundle bundle) {
            this.f8622a = bundle;
        }

        @Override // android.content.ServiceConnection
        public final void onBindingDied(ComponentName componentName) {
            C2694e1 c2694e1 = C2694e1.this;
            C2544B c2544bMo4350t0 = c2694e1.mo4350t0();
            C2544B c2544bMo4350t1 = c2694e1.mo4350t0();
            Objects.requireNonNull(c2544bMo4350t1);
            c2544bMo4350t0.m4126p0(new RunnableC2741m0(c2544bMo4350t1, 0));
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C2544B c2544bMo4350t0;
            RunnableC2741m0 runnableC2741m0;
            C2694e1 c2694e1 = C2694e1.this;
            try {
                try {
                    if (c2694e1.f8596e.f9207a.mo4662v().equals(componentName.getPackageName())) {
                        InterfaceC2776s interfaceC2776sM4615s = InterfaceC2776s.a.m4615s(iBinder);
                        if (interfaceC2776sM4615s != null) {
                            String packageName = c2694e1.f8595d.getPackageName();
                            int iMyPid = Process.myPid();
                            Bundle bundle = this.f8622a;
                            c2694e1.f8592a.getClass();
                            interfaceC2776sM4615s.mo4484R1(c2694e1.f8594c, new C2734l(packageName, iMyPid, bundle).m4493b());
                            return;
                        }
                        C0550x.m1059d("Service interface is missing.");
                        c2544bMo4350t0 = c2694e1.mo4350t0();
                        C2544B c2544bMo4350t1 = c2694e1.mo4350t0();
                        Objects.requireNonNull(c2544bMo4350t1);
                        runnableC2741m0 = new RunnableC2741m0(c2544bMo4350t1, 0);
                    } else {
                        C0550x.m1059d("Expected connection to " + c2694e1.f8596e.f9207a.mo4662v() + " but is connected to " + componentName);
                        c2544bMo4350t0 = c2694e1.mo4350t0();
                        C2544B c2544bMo4350t2 = c2694e1.mo4350t0();
                        Objects.requireNonNull(c2544bMo4350t2);
                        runnableC2741m0 = new RunnableC2741m0(c2544bMo4350t2, 0);
                    }
                    c2544bMo4350t0.m4126p0(runnableC2741m0);
                } catch (RemoteException unused) {
                    C0550x.m1062g("Service " + componentName + " has died prematurely");
                    C2544B c2544bMo4350t3 = c2694e1.mo4350t0();
                    C2544B c2544bMo4350t4 = c2694e1.mo4350t0();
                    Objects.requireNonNull(c2544bMo4350t4);
                    c2544bMo4350t3.m4126p0(new RunnableC2741m0(c2544bMo4350t4, 0));
                }
            } catch (Throwable th2) {
                C2544B c2544bMo4350t5 = c2694e1.mo4350t0();
                C2544B c2544bMo4350t6 = c2694e1.mo4350t0();
                Objects.requireNonNull(c2544bMo4350t6);
                c2544bMo4350t5.m4126p0(new RunnableC2741m0(c2544bMo4350t6, 0));
                throw th2;
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C2694e1 c2694e1 = C2694e1.this;
            C2544B c2544bMo4350t0 = c2694e1.mo4350t0();
            C2544B c2544bMo4350t1 = c2694e1.mo4350t0();
            Objects.requireNonNull(c2544bMo4350t1);
            c2544bMo4350t0.m4126p0(new RunnableC2741m0(c2544bMo4350t1, 0));
        }
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [J4.g0] */
    public C2694e1(Context context, C2544B c2544b, C2805w4 c2805w4, Bundle bundle, Looper looper) {
        C6809l0 c6809l0 = C6809l0.f23112e;
        this.f8610s = c6809l0;
        this.f8611t = c6809l0;
        this.f8612u = c6809l0;
        this.f8613v = c6809l0;
        C6811m0 c6811m0 = C6811m0.f23115g;
        InterfaceC25705F.a aVar = InterfaceC25705F.a.f88375b;
        this.f8615x = aVar;
        this.f8616y = aVar;
        this.f8617z = m4345e(aVar, aVar);
        this.f8600i = new C0549w<>(looper, InterfaceC0530j.f1762a, new C2252x(this, 1));
        this.f8604m = new Handler(looper);
        this.f8592a = c2544b;
        C1255m.m2207u(context, "context must not be null");
        C1255m.m2207u(c2805w4, "token must not be null");
        this.f8595d = context;
        this.f8593b = new C2769q4();
        this.f8594c = new BinderC2820z1(this);
        this.f8602k = new C1201b<>(null);
        this.f8596e = c2805w4;
        this.f8597f = bundle;
        this.f8598g = new IBinder.DeathRecipient() { // from class: J4.g0
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                C2694e1 c2694e1 = this.f8679a;
                C2544B c2544bMo4350t0 = c2694e1.mo4350t0();
                C2544B c2544bMo4350t1 = c2694e1.mo4350t0();
                Objects.requireNonNull(c2544bMo4350t1);
                c2544bMo4350t0.m4126p0(new RunnableC2741m0(c2544bMo4350t1, 0));
            }
        };
        this.f8599h = new e();
        this.f8591I = Bundle.EMPTY;
        this.f8606o = c2805w4.f9207a.getType() != 0 ? new d(bundle) : null;
        this.f8601j = new a(looper);
        this.f8588F = C16311C.TIME_UNSET;
        this.f8589G = C16311C.TIME_UNSET;
        this.f8603l = new SparseArray<>();
    }

    /* JADX INFO: renamed from: A0 */
    public static C2745m4 m4322A0(C2745m4 c2745m4, int i10, int i11, boolean z10, long j10, long j11) {
        int i12;
        int i13;
        int iMo3563a;
        boolean z11;
        C2745m4 c2745m4M4323B0;
        AbstractC25712M abstractC25712M = c2745m4.f8908j;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i14 = 0;
        for (int i15 = 0; i15 < abstractC25712M.mo3618o(); i15++) {
            if (i15 < i10 || i15 >= i11) {
                arrayList.add(abstractC25712M.mo3571m(i15, new AbstractC25712M.d(), 0L));
            }
        }
        m4325H0(abstractC25712M, arrayList, arrayList2);
        AbstractC25712M.c cVarM4328f = m4328f(arrayList, arrayList2);
        InterfaceC25705F.d dVar = c2745m4.f8901c.f9160a;
        int i16 = dVar.f88389b;
        AbstractC25712M.d dVar2 = new AbstractC25712M.d();
        boolean z12 = i16 >= i10 && i16 < i11;
        if (cVarM4328f.m32091p()) {
            i13 = -1;
            i12 = 1;
        } else {
            if (z12) {
                int iMo3618o = abstractC25712M.mo3618o();
                iMo3563a = i16;
                while (true) {
                    z11 = c2745m4.f8907i;
                    i12 = 1;
                    if (i14 >= iMo3618o || (iMo3563a = abstractC25712M.mo3566e(iMo3563a, c2745m4.f8906h, z11)) == -1) {
                        iMo3563a = -1;
                        break;
                    }
                    if (iMo3563a < i10 || iMo3563a >= i11) {
                        break;
                    }
                    i14++;
                }
                if (iMo3563a == -1) {
                    iMo3563a = cVarM4328f.mo3563a(z11);
                } else if (iMo3563a >= i11) {
                    iMo3563a -= i11 - i10;
                }
                cVarM4328f.mo3571m(iMo3563a, dVar2, 0L);
                i14 = dVar2.f88467o;
            } else {
                i12 = 1;
                i14 = dVar.f88392e;
                if (i16 >= i11) {
                    iMo3563a = i16 - (i11 - i10);
                    if (i14 != -1) {
                        for (int i17 = i10; i17 < i11; i17++) {
                            AbstractC25712M.d dVar3 = new AbstractC25712M.d();
                            abstractC25712M.m32090n(i17, dVar3);
                            i14 -= (dVar3.f88468p - dVar3.f88467o) + 1;
                        }
                    }
                } else {
                    i13 = i16;
                }
            }
            i13 = iMo3563a;
        }
        if (!z12) {
            c2745m4M4323B0 = m4323B0(c2745m4, cVarM4328f, i13, i14, j10, j11, 4);
        } else if (i13 == -1) {
            c2745m4M4323B0 = m4324C0(c2745m4, cVarM4328f, C2793u4.f9148k, C2793u4.f9149l, 4);
        } else if (z10) {
            c2745m4M4323B0 = m4323B0(c2745m4, cVarM4328f, i13, i14, j10, j11, 4);
        } else {
            AbstractC25712M.d dVar4 = new AbstractC25712M.d();
            cVarM4328f.mo3571m(i13, dVar4, 0L);
            long jM991e0 = C0519d0.m991e0(dVar4.f88465m);
            long jM991e1 = C0519d0.m991e0(dVar4.f88466n);
            InterfaceC25705F.d dVar5 = new InterfaceC25705F.d(null, i13, dVar4.f88455c, null, i14, jM991e0, jM991e0, -1, -1);
            c2745m4M4323B0 = m4324C0(c2745m4, cVarM4328f, dVar5, new C2793u4(dVar5, false, SystemClock.elapsedRealtime(), jM991e1, jM991e0, C2733k4.m4486b(jM991e0, jM991e1), 0L, C16311C.TIME_UNSET, jM991e1, jM991e0), 4);
        }
        int i18 = c2745m4M4323B0.f8892A;
        return (i18 == i12 || i18 == 4 || i10 >= i11 || i11 != abstractC25712M.mo3618o() || i16 < i10) ? c2745m4M4323B0 : c2745m4M4323B0.m4505f(4, null);
    }

    /* JADX INFO: renamed from: B0 */
    public static C2745m4 m4323B0(C2745m4 c2745m4, AbstractC25712M.c cVar, int i10, int i11, long j10, long j11, int i12) {
        AbstractC25712M.d dVar = new AbstractC25712M.d();
        cVar.mo3571m(i10, dVar, 0L);
        C25744w c25744w = dVar.f88455c;
        InterfaceC25705F.d dVar2 = c2745m4.f8901c.f9160a;
        InterfaceC25705F.d dVar3 = new InterfaceC25705F.d(null, i10, c25744w, null, i11, j10, j11, dVar2.f88395h, dVar2.f88396i);
        C2793u4 c2793u4 = c2745m4.f8901c;
        return m4324C0(c2745m4, cVar, dVar3, new C2793u4(dVar3, c2793u4.f9161b, SystemClock.elapsedRealtime(), c2793u4.f9163d, c2793u4.f9164e, c2793u4.f9165f, c2793u4.f9166g, c2793u4.f9167h, c2793u4.f9168i, c2793u4.f9169j), i12);
    }

    /* JADX INFO: renamed from: C0 */
    public static C2745m4 m4324C0(C2745m4 c2745m4, AbstractC25712M abstractC25712M, InterfaceC25705F.d dVar, C2793u4 c2793u4, int i10) {
        C25703D c25703d = c2745m4.f8899a;
        InterfaceC25705F.d dVar2 = c2745m4.f8901c.f9160a;
        C1255m.m2211y(abstractC25712M.m32091p() || c2793u4.f9160a.f88389b < abstractC25712M.mo3618o());
        return new C2745m4(c25703d, c2745m4.f8900b, c2793u4, dVar2, dVar, i10, c2745m4.f8905g, c2745m4.f8906h, c2745m4.f8907i, c2745m4.f8910l, abstractC25712M, c2745m4.f8909k, c2745m4.f8911m, c2745m4.f8912n, c2745m4.f8913o, c2745m4.f8915q, c2745m4.f8914p, c2745m4.f8916r, c2745m4.f8917s, c2745m4.f8918t, c2745m4.f8919u, c2745m4.f8920v, c2745m4.f8921w, c2745m4.f8924z, c2745m4.f8892A, c2745m4.f8922x, c2745m4.f8923y, c2745m4.f8893B, c2745m4.f8894C, c2745m4.f8895D, c2745m4.f8896E, c2745m4.f8897F, c2745m4.f8898G);
    }

    /* JADX INFO: renamed from: H0 */
    public static void m4325H0(AbstractC25712M abstractC25712M, ArrayList arrayList, ArrayList arrayList2) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            AbstractC25712M.d dVar = (AbstractC25712M.d) arrayList.get(i10);
            int i11 = dVar.f88467o;
            int i12 = dVar.f88468p;
            if (i11 == -1 || i12 == -1) {
                dVar.f88467o = arrayList2.size();
                dVar.f88468p = arrayList2.size();
                AbstractC25712M.b bVar = new AbstractC25712M.b();
                bVar.m32100i(null, null, i10, C16311C.TIME_UNSET, 0L, C25722a.f88621f, true);
                arrayList2.add(bVar);
            } else {
                dVar.f88467o = arrayList2.size();
                dVar.f88468p = (i12 - i11) + arrayList2.size();
                while (i11 <= i12) {
                    AbstractC25712M.b bVar2 = new AbstractC25712M.b();
                    abstractC25712M.mo3567f(i11, bVar2, false);
                    bVar2.f88426c = i10;
                    arrayList2.add(bVar2);
                    i11++;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    /* JADX INFO: renamed from: K0 */
    public static C6809l0 m4326K0(C6809l0 c6809l0, List list, Bundle bundle, C2781s4 c2781s4, InterfaceC25705F.a aVar, int i10) {
        boolean z10;
        if (!list.isEmpty()) {
            return C2698f.m4360g(list, c2781s4, aVar);
        }
        boolean z11 = false;
        if (bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS")) {
            z10 = false;
        } else {
            if (aVar.f88377a.m32148a(6, 7)) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        if (!bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
            if (!aVar.f88377a.m32148a(8, 9)) {
                z11 = true;
            }
        }
        return C2698f.m4362j(c6809l0, z10, z11, i10);
    }

    /* JADX INFO: renamed from: L0 */
    public static C6809l0 m4327L0(List list, List list2, C2781s4 c2781s4, InterfaceC25705F.a aVar, Bundle bundle) {
        if (list.isEmpty()) {
            list = C2698f.m4363k(list2, aVar, bundle);
        }
        return C2698f.m4360g(list, c2781s4, aVar);
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC25712M.c m4328f(ArrayList arrayList, ArrayList arrayList2) {
        AbstractC6765E.a aVar = new AbstractC6765E.a();
        aVar.m9113e(arrayList);
        C6809l0 c6809l0M9128g = aVar.m9128g();
        AbstractC6765E.a aVar2 = new AbstractC6765E.a();
        aVar2.m9113e(arrayList2);
        C6809l0 c6809l0M9128g2 = aVar2.m9128g();
        int size = arrayList.size();
        AbstractServiceC3214g.b bVar = C2733k4.f8785a;
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = i10;
        }
        return new AbstractC25712M.c(c6809l0M9128g, c6809l0M9128g2, iArr);
    }

    /* JADX INFO: renamed from: s0 */
    public static int m4329s0(C2745m4 c2745m4) {
        return c2745m4.f8901c.f9160a.f88389b;
    }

    /* JADX INFO: renamed from: z0 */
    public static C2745m4 m4330z0(C2745m4 c2745m4, int i10, List<C25744w> list, long j10, long j11) {
        int size;
        AbstractC25712M abstractC25712M = c2745m4.f8908j;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size2 = 0;
        for (int i11 = 0; i11 < abstractC25712M.mo3618o(); i11++) {
            arrayList.add(abstractC25712M.mo3571m(i11, new AbstractC25712M.d(), 0L));
        }
        for (int i12 = 0; i12 < list.size(); i12++) {
            C25744w c25744w = list.get(i12);
            AbstractC25712M.d dVar = new AbstractC25712M.d();
            dVar.m32102b(0, c25744w, null, 0L, 0L, 0L, true, false, null, 0L, C16311C.TIME_UNSET, -1, -1, 0L);
            arrayList.add(i12 + i10, dVar);
        }
        m4325H0(abstractC25712M, arrayList, arrayList2);
        AbstractC25712M.c cVarM4328f = m4328f(arrayList, arrayList2);
        if (c2745m4.f8908j.m32091p()) {
            size = 0;
        } else {
            C2793u4 c2793u4 = c2745m4.f8901c;
            int i13 = c2793u4.f9160a.f88389b;
            size2 = i13 >= i10 ? list.size() + i13 : i13;
            int i14 = c2793u4.f9160a.f88392e;
            size = i14 >= i10 ? list.size() + i14 : i14;
        }
        return m4323B0(c2745m4, cVarM4328f, size2, size, j10, j11, 5);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: A */
    public final C25716Q mo4145A() {
        return this.f8608q.f8897F;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: B */
    public final boolean mo4146B() {
        return m4351u0() != -1;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: C */
    public final C0231c mo4147C() {
        return this.f8608q.f8916r;
    }

    @Override // p196J4.C2544B.b
    @Deprecated
    /* JADX INFO: renamed from: D */
    public final void mo4148D(final boolean z10) {
        if (m4355y0(26)) {
            m4347h(new C2735l0(this, z10));
            C2745m4 c2745m4 = this.f8608q;
            if (c2745m4.f8919u != z10) {
                this.f8608q = c2745m4.m4502c(c2745m4.f8918t, z10);
                C0549w.a<InterfaceC25705F.c> aVar = new C0549w.a() { // from class: J4.n0
                    @Override // p047C3.C0549w.a
                    public final void invoke(Object obj) {
                        ((InterfaceC25705F.c) obj).onDeviceVolumeChanged(this.f8932a.f8608q.f8918t, z10);
                    }
                };
                C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
                c0549w.m1052c(30, aVar);
                c0549w.m1051b();
            }
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m4331D0(int i10, int i11, int i12) {
        int i13;
        int i14;
        AbstractC25712M abstractC25712M = this.f8608q.f8908j;
        int iMo3618o = abstractC25712M.mo3618o();
        int iMin = Math.min(i11, iMo3618o);
        int i15 = iMin - i10;
        int iMin2 = Math.min(i12, iMo3618o - i15);
        if (i10 >= iMo3618o || i10 == iMin || i10 == iMin2) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i16 = 0; i16 < iMo3618o; i16++) {
            arrayList.add(abstractC25712M.mo3571m(i16, new AbstractC25712M.d(), 0L));
        }
        C0519d0.m968M(i10, iMin, iMin2, arrayList);
        m4325H0(abstractC25712M, arrayList, arrayList2);
        AbstractC25712M.c cVarM4328f = m4328f(arrayList, arrayList2);
        if (cVarM4328f.m32091p()) {
            return;
        }
        int iM4329s0 = m4329s0(this.f8608q);
        if (iM4329s0 >= i10 && iM4329s0 < iMin) {
            i14 = (iM4329s0 - i10) + iMin2;
        } else {
            if (iMin > iM4329s0 || iMin2 <= iM4329s0) {
                if (iMin <= iM4329s0 || iMin2 > iM4329s0) {
                    i13 = iM4329s0;
                } else {
                    i14 = iM4329s0 + i15;
                }
                AbstractC25712M.d dVar = new AbstractC25712M.d();
                int i17 = this.f8608q.f8901c.f9160a.f88392e - abstractC25712M.mo3571m(iM4329s0, dVar, 0L).f88467o;
                cVarM4328f.mo3571m(i13, dVar, 0L);
                m4342R0(m4323B0(this.f8608q, cVarM4328f, i13, dVar.f88467o + i17, getCurrentPosition(), getContentPosition(), 5), 0, null, null, null);
            }
            i14 = iM4329s0 - i15;
        }
        i13 = i14;
        AbstractC25712M.d dVar2 = new AbstractC25712M.d();
        int i18 = this.f8608q.f8901c.f9160a.f88392e - abstractC25712M.mo3571m(iM4329s0, dVar2, 0L).f88467o;
        cVarM4328f.mo3571m(i13, dVar2, 0L);
        m4342R0(m4323B0(this.f8608q, cVarM4328f, i13, dVar2.f88467o + i18, getCurrentPosition(), getContentPosition(), 5), 0, null, null, null);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: E */
    public final void mo4149E(final C25746y c25746y) {
        if (m4355y0(19)) {
            m4347h(new c() { // from class: J4.Q
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
                    C2694e1 c2694e1 = this.f8321a;
                    interfaceC2770r.mo4435i0(c2694e1.f8594c, i10, c25746y.m32172c(c2694e1.m4354x0()));
                }
            });
            if (this.f8608q.f8911m.equals(c25746y)) {
                return;
            }
            this.f8608q = this.f8608q.m4506g(c25746y);
            C2628S c2628s = new C2628S(c25746y, 0);
            C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
            c0549w.m1052c(15, c2628s);
            c0549w.m1051b();
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m4332E0(C2745m4 c2745m4, C2745m4 c2745m5, Integer num, Integer num2, Integer num3, final Integer num4) {
        C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
        if (num != null) {
            c0549w.m1052c(0, new C2560E0(c2745m5, num));
        }
        if (num3 != null) {
            c0549w.m1052c(11, new C2614P(c2745m5, num3));
        }
        final C25744w c25744wM4517s = c2745m5.m4517s();
        if (num4 != null) {
            c0549w.m1052c(1, new C0549w.a() { // from class: J4.O0
                @Override // p047C3.C0549w.a
                public final void invoke(Object obj) {
                    ((InterfaceC25705F.c) obj).onMediaItemTransition(c25744wM4517s, num4.intValue());
                }
            });
        }
        C25703D c25703d = c2745m4.f8899a;
        C25703D c25703d2 = c2745m5.f8899a;
        if (c25703d != c25703d2 && (c25703d == null || !c25703d.mo3600a(c25703d2))) {
            c0549w.m1052c(10, new C1595p(c25703d2, 1));
            if (c25703d2 != null) {
                c0549w.m1052c(10, new C2615P0(c25703d2, 0));
            }
        }
        if (!c2745m4.f8897F.equals(c2745m5.f8897F)) {
            c0549w.m1052c(2, new C1597r(c2745m5, 3));
        }
        if (!c2745m4.f8893B.equals(c2745m5.f8893B)) {
            c0549w.m1052c(14, new C1054m(c2745m5, 4));
        }
        if (c2745m4.f8923y != c2745m5.f8923y) {
            c0549w.m1052c(3, new C1598s(c2745m5, 2));
        }
        if (c2745m4.f8892A != c2745m5.f8892A) {
            c0549w.m1052c(4, new C1599t(c2745m5, 5));
        }
        if (num2 != null) {
            c0549w.m1052c(5, new C2620Q0(c2745m5, num2));
        }
        if (c2745m4.f8924z != c2745m5.f8924z) {
            c0549w.m1052c(6, new C2565F0(c2745m5));
        }
        if (c2745m4.f8922x != c2745m5.f8922x) {
            c0549w.m1052c(7, new C2570G0(c2745m5, 0));
        }
        if (!c2745m4.f8905g.equals(c2745m5.f8905g)) {
            c0549w.m1052c(12, new C2575H0(c2745m5));
        }
        if (c2745m4.f8906h != c2745m5.f8906h) {
            c0549w.m1052c(8, new C1415b(c2745m5, 1));
        }
        if (c2745m4.f8907i != c2745m5.f8907i) {
            c0549w.m1052c(9, new C2580I0(c2745m5));
        }
        if (!c2745m4.f8911m.equals(c2745m5.f8911m)) {
            c0549w.m1052c(15, new C2499g(c2745m5, 1));
        }
        if (c2745m4.f8912n != c2745m5.f8912n) {
            c0549w.m1052c(22, new C2589K(c2745m5, 1));
        }
        if (!c2745m4.f8915q.equals(c2745m5.f8915q)) {
            c0549w.m1052c(20, new C2590K0(c2745m5));
        }
        if (c2745m4.f8914p != c2745m5.f8914p) {
            c0549w.m1052c(21, new C2595L0(c2745m5));
        }
        if (!c2745m4.f8916r.f853a.equals(c2745m5.f8916r.f853a)) {
            c0549w.m1052c(27, new C2600M0(c2745m5));
            c0549w.m1052c(27, new C2513n(c2745m5, 2));
        }
        if (!c2745m4.f8917s.equals(c2745m5.f8917s)) {
            c0549w.m1052c(29, new C1586g(c2745m5, 1));
        }
        if (c2745m4.f8918t != c2745m5.f8918t || c2745m4.f8919u != c2745m5.f8919u) {
            c0549w.m1052c(30, new C2628S(c2745m5, 1));
        }
        if (!c2745m4.f8910l.equals(c2745m5.f8910l)) {
            c0549w.m1052c(25, new C1588i(c2745m5, 1));
        }
        if (c2745m4.f8894C != c2745m5.f8894C) {
            c0549w.m1052c(16, new C2638U(c2745m5));
        }
        if (c2745m4.f8895D != c2745m5.f8895D) {
            c0549w.m1052c(17, new C1590k(c2745m5));
        }
        if (c2745m4.f8896E != c2745m5.f8896E) {
            c0549w.m1052c(18, new C2605N0(c2745m5, 0));
        }
        if (!c2745m4.f8898G.equals(c2745m5.f8898G)) {
            c0549w.m1052c(19, new C2658Y(c2745m5, 1));
        }
        c0549w.m1051b();
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: F */
    public final void mo4150F() {
        if (m4355y0(24)) {
            m4347h(new C2190J(this, 1));
            C2745m4 c2745m4 = this.f8608q;
            if (c2745m4.f8912n != 0.0f) {
                this.f8608q = c2745m4.m4515p(0.0f);
                C1513I c1513i = new C1513I(2);
                C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
                c0549w.m1052c(22, c1513i);
                c0549w.m1051b();
            }
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final void m4333F0(C2745m4 c2745m4, C2745m4.a aVar) {
        C2745m4 c2745m5;
        C2745m4.a aVar2;
        if (mo4184k()) {
            boolean z10 = m4354x0() < 6;
            C2745m4 c2745m6 = this.f8590H;
            if (c2745m6 != null) {
                InterfaceC25705F.a aVar3 = this.f8617z;
                C2805w4 c2805w4 = this.f8605n;
                c2805w4.getClass();
                this.f8590H = C2733k4.m4489e(c2745m6, c2745m4, aVar, aVar3, z10, c2805w4);
                if (!this.f8602k.isEmpty()) {
                    return;
                }
                C2745m4 c2745m7 = this.f8590H;
                C2745m4.a aVar4 = C2745m4.a.f8925c;
                this.f8590H = null;
                c2745m5 = c2745m7;
                aVar2 = aVar4;
            } else {
                c2745m5 = c2745m4;
                aVar2 = aVar;
            }
            C2745m4 c2745m8 = this.f8608q;
            InterfaceC25705F.a aVar5 = this.f8617z;
            C2805w4 c2805w5 = this.f8605n;
            c2805w5.getClass();
            C2745m4 c2745m4M4489e = C2733k4.m4489e(c2745m8, c2745m5, aVar2, aVar5, z10, c2805w5);
            this.f8608q = c2745m4M4489e;
            boolean zEquals = c2745m8.f8902d.equals(c2745m5.f8902d);
            InterfaceC25705F.d dVar = c2745m8.f8903e;
            Integer numValueOf = (zEquals && dVar.equals(c2745m5.f8903e)) ? null : Integer.valueOf(c2745m4M4489e.f8904f);
            boolean zEquals2 = Objects.equals(c2745m8.m4517s(), c2745m4M4489e.m4517s());
            Integer numValueOf2 = !zEquals2 ? Integer.valueOf(c2745m4M4489e.f8900b) : null;
            if (zEquals2 && numValueOf != null && (numValueOf.intValue() == 0 || numValueOf.intValue() == 1)) {
                int i10 = dVar.f88389b;
                InterfaceC25705F.d dVar2 = c2745m4M4489e.f8903e;
                if (i10 != dVar2.f88389b) {
                    numValueOf2 = Integer.valueOf(numValueOf.intValue() != 0 ? 2 : 1);
                } else if (c2745m8.f8906h != 0 && numValueOf.intValue() == 0 && c2745m8.f8902d.f88395h == -1 && dVar2.f88395h == -1) {
                    numValueOf2 = 0;
                }
            }
            Integer numValueOf3 = !c2745m8.f8908j.equals(c2745m4M4489e.f8908j) ? Integer.valueOf(c2745m4M4489e.f8909k) : null;
            int i11 = c2745m8.f8921w;
            int i12 = c2745m4M4489e.f8921w;
            m4332E0(c2745m8, c2745m4M4489e, numValueOf3, (i11 == i12 && c2745m8.f8920v == c2745m4M4489e.f8920v) ? null : Integer.valueOf(i12), numValueOf, numValueOf2);
        }
    }

    @Override // p196J4.C2544B.b
    @Deprecated
    /* JADX INFO: renamed from: G */
    public final void mo4151G() {
        if (m4355y0(26)) {
            m4347h(new C2246u(this));
            C2745m4 c2745m4 = this.f8608q;
            int i10 = c2745m4.f8918t + 1;
            int i11 = c2745m4.f8917s.f88745c;
            if (i11 == 0 || i10 <= i11) {
                this.f8608q = c2745m4.m4502c(i10, c2745m4.f8919u);
                C2699f0 c2699f0 = new C2699f0(this, i10);
                C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
                c0549w.m1052c(30, c2699f0);
                c0549w.m1051b();
            }
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final void m4334G0(final int i10, final int i11) {
        C0498L c0498l = this.f8585C;
        if (c0498l.f1635a == i10 && c0498l.f1636b == i11) {
            return;
        }
        this.f8585C = new C0498L(i10, i11);
        this.f8600i.m1055f(24, new C0549w.a() { // from class: J4.s0
            @Override // p047C3.C0549w.a
            public final void invoke(Object obj) {
                ((InterfaceC25705F.c) obj).onSurfaceSizeChanged(i10, i11);
            }
        });
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: H */
    public final C25715P mo4152H() {
        return this.f8608q.f8898G;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: I */
    public final void mo4153I() {
        if (m4355y0(9)) {
            m4347h(new C2248v(this, 1));
            AbstractC25712M abstractC25712M = this.f8608q.f8908j;
            if (abstractC25712M.m32091p() || isPlayingAd()) {
                return;
            }
            if (mo4146B()) {
                m4337M0(m4351u0(), 1, C16311C.TIME_UNSET);
                return;
            }
            AbstractC25712M.d dVarMo3571m = abstractC25712M.mo3571m(m4329s0(this.f8608q), new AbstractC25712M.d(), 0L);
            if (dVarMo3571m.f88462j && dVarMo3571m.m32101a()) {
                m4337M0(m4329s0(this.f8608q), 1, C16311C.TIME_UNSET);
            }
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final void m4335I0(int i10, int i11) {
        int iMo3618o = this.f8608q.f8908j.mo3618o();
        int iMin = Math.min(i11, iMo3618o);
        if (i10 >= iMo3618o || i10 == iMin || iMo3618o == 0) {
            return;
        }
        boolean z10 = m4329s0(this.f8608q) >= i10 && m4329s0(this.f8608q) < iMin;
        C2745m4 c2745m4M4322A0 = m4322A0(this.f8608q, i10, iMin, false, getCurrentPosition(), getContentPosition());
        int i12 = this.f8608q.f8901c.f9160a.f88389b;
        m4342R0(c2745m4M4322A0, 0, null, z10 ? 4 : null, i12 >= i10 && i12 < iMin ? 3 : null);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: J */
    public final int mo4154J() {
        return this.f8608q.f8918t;
    }

    /* JADX INFO: renamed from: J0 */
    public final void m4336J0(int i10, int i11, List<C25744w> list) {
        int iMo3618o = this.f8608q.f8908j.mo3618o();
        if (i10 > iMo3618o) {
            return;
        }
        if (this.f8608q.f8908j.m32091p()) {
            m4339O0(list, -1, C16311C.TIME_UNSET, false);
            return;
        }
        int iMin = Math.min(i11, iMo3618o);
        C2745m4 c2745m4M4322A0 = m4322A0(m4330z0(this.f8608q, iMin, list, getCurrentPosition(), getContentPosition()), i10, iMin, true, getCurrentPosition(), getContentPosition());
        int i12 = this.f8608q.f8901c.f9160a.f88389b;
        boolean z10 = i12 >= i10 && i12 < iMin;
        m4342R0(c2745m4M4322A0, 0, null, z10 ? 4 : null, z10 ? 3 : null);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: K */
    public final long mo4155K() {
        return this.f8608q.f8901c.f9167h;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: L */
    public final InterfaceC25705F.a mo4156L() {
        return this.f8617z;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: M */
    public final void mo4157M(C25715P c25715p) {
        if (m4355y0(29)) {
            m4347h(new C0833j(this, c25715p));
            C2745m4 c2745m4 = this.f8608q;
            if (c25715p != c2745m4.f8898G) {
                this.f8608q = c2745m4.m4514o(c25715p);
                C0834k c0834k = new C0834k(c25715p, 1);
                C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
                c0549w.m1052c(19, c0834k);
                c0549w.m1051b();
            }
        }
    }

    /* JADX INFO: renamed from: M0 */
    public final void m4337M0(int i10, int i11, long j10) {
        boolean z10;
        boolean z11;
        AbstractC25712M abstractC25712M = this.f8608q.f8908j;
        if ((abstractC25712M.m32091p() || i10 < abstractC25712M.mo3618o()) && !isPlayingAd()) {
            C2745m4 c2745m4 = this.f8608q;
            C2745m4 c2745m4M4505f = c2745m4.m4505f(c2745m4.f8892A == 1 ? 1 : 2, c2745m4.f8899a);
            b bVarM4352v0 = m4352v0(abstractC25712M, i10, j10);
            if (bVarM4352v0 == null) {
                long j11 = 0;
                long j12 = j10 == C16311C.TIME_UNSET ? 0L : j10;
                if (j10 != C16311C.TIME_UNSET) {
                    j11 = j10;
                }
                InterfaceC25705F.d dVar = new InterfaceC25705F.d(null, i10, null, null, i10, j12, j11, -1, -1);
                C2745m4 c2745m5 = this.f8608q;
                AbstractC25712M abstractC25712M2 = c2745m5.f8908j;
                boolean z12 = this.f8608q.f8901c.f9161b;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C2793u4 c2793u4 = this.f8608q.f8901c;
                c2745m4M4505f = m4324C0(c2745m5, abstractC25712M2, dVar, new C2793u4(dVar, z12, jElapsedRealtime, c2793u4.f9163d, j10 == C16311C.TIME_UNSET ? 0L : j10, 0, 0L, c2793u4.f9167h, c2793u4.f9168i, j10 == C16311C.TIME_UNSET ? 0L : j10), 1);
                z11 = true;
                z10 = false;
            } else {
                C2793u4 c2793u5 = c2745m4M4505f.f8901c;
                int i12 = c2793u5.f9160a.f88392e;
                AbstractC25712M.b bVar = new AbstractC25712M.b();
                abstractC25712M.mo3567f(i12, bVar, false);
                AbstractC25712M.b bVar2 = new AbstractC25712M.b();
                int i13 = bVarM4352v0.f8620a;
                abstractC25712M.mo3567f(i13, bVar2, false);
                boolean z13 = i12 != i13;
                long jM969N = C0519d0.m969N(getCurrentPosition()) - bVar.f88428e;
                long j13 = bVarM4352v0.f8621b;
                if (z13 || j13 != jM969N) {
                    InterfaceC25705F.d dVar2 = c2793u5.f9160a;
                    C1255m.m2211y(dVar2.f88395h == -1);
                    InterfaceC25705F.d dVar3 = new InterfaceC25705F.d(null, bVar.f88426c, dVar2.f88390c, null, i12, C0519d0.m991e0(bVar.f88428e + jM969N), C0519d0.m991e0(bVar.f88428e + jM969N), -1, -1);
                    z10 = false;
                    abstractC25712M.mo3567f(i13, bVar2, false);
                    AbstractC25712M.d dVar4 = new AbstractC25712M.d();
                    abstractC25712M.m32090n(bVar2.f88426c, dVar4);
                    long jM991e0 = C0519d0.m991e0(bVar2.f88428e + j13);
                    InterfaceC25705F.d dVar5 = new InterfaceC25705F.d(null, bVar2.f88426c, dVar4.f88455c, null, i13, jM991e0, jM991e0, -1, -1);
                    z11 = true;
                    C2745m4 c2745m4M4507h = c2745m4M4505f.m4507h(dVar3, dVar5, 1);
                    if (z13 || j13 < jM969N) {
                        c2745m4M4505f = c2745m4M4507h.m4509j(new C2793u4(dVar5, false, SystemClock.elapsedRealtime(), C0519d0.m991e0(dVar4.f88466n), jM991e0, C2733k4.m4486b(jM991e0, C0519d0.m991e0(dVar4.f88466n)), 0L, C16311C.TIME_UNSET, C16311C.TIME_UNSET, jM991e0));
                    } else {
                        long jMax = Math.max(0L, C0519d0.m969N(c2745m4M4507h.f8901c.f9166g) - (j13 - jM969N));
                        long jM991e1 = C0519d0.m991e0(bVar2.f88428e + j13 + jMax);
                        c2745m4M4505f = c2745m4M4507h.m4509j(new C2793u4(dVar5, false, SystemClock.elapsedRealtime(), C0519d0.m991e0(dVar4.f88466n), jM991e1, C2733k4.m4486b(jM991e1, C0519d0.m991e0(dVar4.f88466n)), C0519d0.m991e0(jMax), C16311C.TIME_UNSET, C16311C.TIME_UNSET, jM991e1));
                    }
                } else {
                    z10 = false;
                    z11 = true;
                }
            }
            boolean zM32091p = this.f8608q.f8908j.m32091p();
            C2793u4 c2793u6 = c2745m4M4505f.f8901c;
            boolean z14 = (zM32091p || c2793u6.f9160a.f88389b == this.f8608q.f8901c.f9160a.f88389b) ? z10 : z11;
            if (z14 || c2793u6.f9160a.f88393f != this.f8608q.f8901c.f9160a.f88393f) {
                m4342R0(c2745m4M4505f, null, null, Integer.valueOf(i11), z14 ? Integer.valueOf(i11) : null);
            }
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: N */
    public final long mo4158N() {
        return this.f8608q.f8896E;
    }

    /* JADX INFO: renamed from: N0 */
    public final void m4338N0(int i10, long j10) {
        long currentPosition = getCurrentPosition() + j10;
        long duration = getDuration();
        if (duration != C16311C.TIME_UNSET) {
            currentPosition = Math.min(currentPosition, duration);
        }
        m4337M0(m4329s0(this.f8608q), i10, Math.max(currentPosition, 0L));
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: O */
    public final C25721W mo4159O() {
        return this.f8608q.f8910l;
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
    /* JADX INFO: renamed from: O0 */
    public final void m4339O0(List<C25744w> list, int i10, long j10, boolean z10) {
        long j11;
        b bVarM4352v0;
        InterfaceC25705F.d dVar;
        C2793u4 c2793u4;
        int i11;
        Integer num;
        long j12;
        long j13;
        long j14;
        long j15;
        int iMo3563a = i10;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z11 = false;
        int i12 = 0;
        while (i12 < list.size()) {
            C25744w c25744w = list.get(i12);
            AbstractC6772L<String> abstractC6772L = C2782t.f9111a;
            AbstractC25712M.d dVar2 = new AbstractC25712M.d();
            int i13 = i12;
            dVar2.m32102b(0, c25744w, null, 0L, 0L, 0L, true, false, null, 0L, C16311C.TIME_UNSET, i13, i13, 0L);
            arrayList.add(dVar2);
            AbstractC25712M.b bVar = new AbstractC25712M.b();
            bVar.m32100i(null, null, i13, C16311C.TIME_UNSET, 0L, C25722a.f88621f, true);
            arrayList2.add(bVar);
            i12 = i13 + 1;
        }
        AbstractC25712M.c cVarM4328f = m4328f(arrayList, arrayList2);
        boolean zM32091p = cVarM4328f.m32091p();
        C6809l0 c6809l0 = cVarM4328f.f88432e;
        if (!zM32091p && iMo3563a >= c6809l0.f23114d) {
            throw new C25742u();
        }
        if (!z10) {
            if (iMo3563a == -1) {
                InterfaceC25705F.d dVar3 = this.f8608q.f8901c.f9160a;
                int i14 = dVar3.f88389b;
                if (cVarM4328f.m32091p() || i14 < c6809l0.f23114d) {
                    j11 = dVar3.f88393f;
                    iMo3563a = i14;
                } else {
                    iMo3563a = cVarM4328f.mo3563a(this.f8608q.f8907i);
                    z11 = true;
                }
            } else {
                j11 = j10;
            }
            bVarM4352v0 = m4352v0(cVarM4328f, iMo3563a, j11);
            if (bVarM4352v0 == null) {
                if (j11 == C16311C.TIME_UNSET) {
                    j12 = 0;
                } else {
                    j12 = j11;
                }
                if (j11 == C16311C.TIME_UNSET) {
                    j13 = 0;
                } else {
                    j13 = j11;
                }
                InterfaceC25705F.d dVar4 = new InterfaceC25705F.d(null, iMo3563a, null, null, iMo3563a, j12, j13, -1, -1);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (j11 == C16311C.TIME_UNSET) {
                    j14 = 0;
                } else {
                    j14 = j11;
                }
                if (j11 == C16311C.TIME_UNSET) {
                    j15 = 0;
                } else {
                    j15 = j11;
                }
                c2793u4 = new C2793u4(dVar4, false, jElapsedRealtime, C16311C.TIME_UNSET, j14, 0, 0L, C16311C.TIME_UNSET, C16311C.TIME_UNSET, j15);
                dVar = dVar4;
            } else {
                C25744w c25744w2 = list.get(iMo3563a);
                long j16 = bVarM4352v0.f8621b;
                dVar = new InterfaceC25705F.d(null, iMo3563a, c25744w2, null, bVarM4352v0.f8620a, C0519d0.m991e0(j16), C0519d0.m991e0(j16), -1, -1);
                c2793u4 = new C2793u4(dVar, false, SystemClock.elapsedRealtime(), C16311C.TIME_UNSET, C0519d0.m991e0(j16), 0, 0L, C16311C.TIME_UNSET, C16311C.TIME_UNSET, C0519d0.m991e0(j16));
            }
            C2745m4 c2745m4M4324C0 = m4324C0(this.f8608q, cVarM4328f, dVar, c2793u4, 4);
            i11 = c2745m4M4324C0.f8892A;
            if (iMo3563a != -1 && i11 != 1) {
                if (!cVarM4328f.m32091p() || z11) {
                    i11 = 4;
                } else {
                    i11 = 2;
                }
            }
            C2745m4 c2745m4M4505f = c2745m4M4324C0.m4505f(i11, this.f8608q.f8899a);
            if (this.f8608q.f8908j.m32091p()) {
                num = null;
            } else {
                num = 4;
            }
            m4342R0(c2745m4M4505f, 0, null, num, (this.f8608q.f8908j.m32091p() || !c2745m4M4505f.f8908j.m32091p()) ? 3 : null);
        }
        iMo3563a = cVarM4328f.m32091p() ? 0 : cVarM4328f.mo3563a(this.f8608q.f8907i);
        j11 = -9223372036854775807L;
        bVarM4352v0 = m4352v0(cVarM4328f, iMo3563a, j11);
        if (bVarM4352v0 == null) {
            if (j11 == C16311C.TIME_UNSET) {
                j12 = 0;
            } else {
                j12 = j11;
            }
            if (j11 == C16311C.TIME_UNSET) {
                j13 = 0;
            } else {
                j13 = j11;
            }
            InterfaceC25705F.d dVar5 = new InterfaceC25705F.d(null, iMo3563a, null, null, iMo3563a, j12, j13, -1, -1);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (j11 == C16311C.TIME_UNSET) {
                j14 = 0;
            } else {
                j14 = j11;
            }
            if (j11 == C16311C.TIME_UNSET) {
                j15 = 0;
            } else {
                j15 = j11;
            }
            c2793u4 = new C2793u4(dVar5, false, jElapsedRealtime2, C16311C.TIME_UNSET, j14, 0, 0L, C16311C.TIME_UNSET, C16311C.TIME_UNSET, j15);
            dVar = dVar5;
        } else {
            C25744w c25744w3 = list.get(iMo3563a);
            long j17 = bVarM4352v0.f8621b;
            dVar = new InterfaceC25705F.d(null, iMo3563a, c25744w3, null, bVarM4352v0.f8620a, C0519d0.m991e0(j17), C0519d0.m991e0(j17), -1, -1);
            c2793u4 = new C2793u4(dVar, false, SystemClock.elapsedRealtime(), C16311C.TIME_UNSET, C0519d0.m991e0(j17), 0, 0L, C16311C.TIME_UNSET, C16311C.TIME_UNSET, C0519d0.m991e0(j17));
        }
        C2745m4 c2745m4M4324C1 = m4324C0(this.f8608q, cVarM4328f, dVar, c2793u4, 4);
        i11 = c2745m4M4324C1.f8892A;
        if (iMo3563a != -1) {
            if (cVarM4328f.m32091p()) {
                i11 = 4;
            } else {
                i11 = 4;
            }
        }
        C2745m4 c2745m4M4505f2 = c2745m4M4324C1.m4505f(i11, this.f8608q.f8899a);
        if (this.f8608q.f8908j.m32091p()) {
            num = 4;
        } else {
            num = null;
        }
        m4342R0(c2745m4M4505f2, 0, null, num, (this.f8608q.f8908j.m32091p() || !c2745m4M4505f2.f8908j.m32091p()) ? 3 : null);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: P */
    public final void mo4160P(final C25744w c25744w, final int i10) {
        if (m4355y0(20)) {
            C1255m.m2200n(i10 >= 0);
            m4347h(new c() { // from class: J4.W0
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i11) throws RemoteException {
                    C2694e1 c2694e1 = this.f8411a;
                    int iM4354x0 = c2694e1.m4354x0();
                    int i12 = i10;
                    C25744w c25744w2 = c25744w;
                    BinderC2820z1 binderC2820z1 = c2694e1.f8594c;
                    if (iM4354x0 >= 2) {
                        interfaceC2770r.mo4415T2(binderC2820z1, i11, i12, c25744w2.m32162d(c2694e1.m4354x0(), true));
                    } else {
                        interfaceC2770r.mo4389B1(binderC2820z1, i11, i12 + 1, c25744w2.m32162d(c2694e1.m4354x0(), true));
                        interfaceC2770r.mo4392F(binderC2820z1, i11, i12);
                    }
                }
            });
            m4336J0(i10, i10 + 1, AbstractC6765E.m9119E(c25744w));
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final void m4340P0(boolean z10) {
        C2745m4 c2745m4 = this.f8608q;
        int i10 = c2745m4.f8924z;
        int i11 = i10 == 1 ? 0 : i10;
        if (c2745m4.f8920v == z10 && i10 == i11) {
            return;
        }
        this.f8588F = C2733k4.m4487c(c2745m4, this.f8588F, this.f8589G, mo4350t0().f8090f);
        this.f8589G = SystemClock.elapsedRealtime();
        m4342R0(this.f8608q.m4503d(1, i11, z10), null, 1, null, null);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: Q */
    public final C25736o mo4161Q() {
        return this.f8608q.f8917s;
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m4341Q0(final Surface surface, final int i10, final int i11) {
        if (mo4184k()) {
            if (m4354x0() >= 8) {
                m4348i(new c() { // from class: J4.c1
                    @Override // p196J4.C2694e1.c
                    /* JADX INFO: renamed from: e */
                    public final void mo829e(InterfaceC2770r interfaceC2770r, int i12) throws RemoteException {
                        interfaceC2770r.mo4402L(this.f8549a.f8594c, i12, surface, i10, i11);
                    }
                });
            } else {
                m4348i(new C2614P(this, surface));
            }
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: R */
    public final void mo4162R(final int i10, final int i11) {
        if (m4355y0(33)) {
            m4347h(new c() { // from class: J4.V
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i12) throws RemoteException {
                    interfaceC2770r.mo4413S(this.f8390a.f8594c, i12, i10, i11);
                }
            });
            C2745m4 c2745m4 = this.f8608q;
            C25736o c25736o = c2745m4.f8917s;
            if (c2745m4.f8918t == i10 || c25736o.f88744b > i10) {
                return;
            }
            int i12 = c25736o.f88745c;
            if (i12 == 0 || i10 <= i12) {
                this.f8608q = c2745m4.m4502c(i10, c2745m4.f8919u);
                C0549w.a<InterfaceC25705F.c> aVar = new C0549w.a() { // from class: J4.W
                    @Override // p047C3.C0549w.a
                    public final void invoke(Object obj) {
                        ((InterfaceC25705F.c) obj).onDeviceVolumeChanged(i10, this.f8409a.f8608q.f8919u);
                    }
                };
                C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
                c0549w.m1052c(30, aVar);
                c0549w.m1051b();
            }
        }
    }

    /* JADX INFO: renamed from: R0 */
    public final void m4342R0(C2745m4 c2745m4, Integer num, Integer num2, Integer num3, Integer num4) {
        C2745m4 c2745m5 = this.f8608q;
        this.f8608q = c2745m4;
        m4332E0(c2745m5, c2745m4, num, num2, num3, num4);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: S */
    public final void mo4163S(C25744w c25744w) {
        if (m4355y0(31)) {
            m4347h(new C2599M(this, 0, c25744w));
            m4339O0(Collections.singletonList(c25744w), -1, C16311C.TIME_UNSET, true);
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: T */
    public final void mo4164T(final List<C25744w> list, final int i10, final long j10) {
        if (m4355y0(20)) {
            m4347h(new c() { // from class: J4.F
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i11) throws RemoteException {
                    C2694e1 c2694e1 = this.f8138a;
                    c2694e1.getClass();
                    AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                    AbstractC6765E.a aVar = new AbstractC6765E.a();
                    int i12 = 0;
                    while (true) {
                        List list2 = list;
                        if (i12 >= list2.size()) {
                            interfaceC2770r.mo4438l2(c2694e1.f8594c, i11, new BinderC25730i(aVar.m9128g()), i10, j10);
                            return;
                        }
                        aVar.m9111c(((C25744w) list2.get(i12)).m32162d(c2694e1.m4354x0(), true));
                        i12++;
                    }
                }
            });
            m4339O0(list, i10, j10, false);
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: U */
    public final long mo4165U() {
        return this.f8608q.f8895D;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: V */
    public final void mo4166V(int i10, List<C25744w> list) {
        if (m4355y0(20)) {
            C1255m.m2200n(i10 >= 0);
            m4347h(new C2579I(this, i10, list));
            m4343c(i10, list);
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: W */
    public final void mo4167W(final C25744w c25744w, final long j10) {
        if (m4355y0(31)) {
            m4347h(new c() { // from class: J4.a1
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
                    C2694e1 c2694e1 = this.f8473a;
                    interfaceC2770r.mo4390B2(c2694e1.f8594c, i10, c25744w.m32162d(c2694e1.m4354x0(), true), j10);
                }
            });
            m4339O0(Collections.singletonList(c25744w), -1, j10, false);
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: X */
    public final C25746y mo4168X() {
        return this.f8608q.f8911m;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: Y */
    public final void mo4169Y(InterfaceC25705F.c cVar) {
        this.f8600i.m1050a(cVar);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: Z */
    public final int mo4170Z() {
        return m4329s0(this.f8608q);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: a */
    public final C25703D mo4171a() {
        return this.f8608q.f8899a;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: a0 */
    public final void mo4172a0(final int i10, final int i11) {
        if (m4355y0(20)) {
            C1255m.m2200n(i10 >= 0 && i11 >= 0);
            m4347h(new c() { // from class: J4.u0
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i12) throws RemoteException {
                    interfaceC2770r.mo4406N2(this.f9138a.f8594c, i12, i10, i11);
                }
            });
            m4331D0(i10, i10 + 1, i11);
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: b */
    public final void mo4173b(C25704E c25704e) {
        if (m4355y0(13)) {
            m4347h(new C2585J0(this, c25704e));
            if (this.f8608q.f8905g.equals(c25704e)) {
                return;
            }
            this.f8608q = this.f8608q.m4504e(c25704e);
            C1591l c1591l = new C1591l(c25704e, 1);
            C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
            c0549w.m1052c(12, c1591l);
            c0549w.m1051b();
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: b0 */
    public final void mo4174b0(final int i10, final int i11, final int i12) {
        if (m4355y0(20)) {
            C1255m.m2200n(i10 >= 0 && i10 <= i11 && i12 >= 0);
            m4347h(new c() { // from class: J4.c0
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i13) throws RemoteException {
                    interfaceC2770r.mo4418U2(this.f8545a.f8594c, i13, i10, i11, i12);
                }
            });
            m4331D0(i10, i11, i12);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4343c(int i10, List<C25744w> list) {
        if (list.isEmpty()) {
            return;
        }
        if (this.f8608q.f8908j.m32091p()) {
            m4339O0(list, -1, C16311C.TIME_UNSET, false);
        } else {
            m4342R0(m4330z0(this.f8608q, Math.min(i10, this.f8608q.f8908j.mo3618o()), list, getCurrentPosition(), getContentPosition()), 0, null, null, this.f8608q.f8908j.m32091p() ? 3 : null);
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: c0 */
    public final void mo4175c0(List<C25744w> list) {
        if (m4355y0(20)) {
            m4347h(new C2604N(this, list));
            m4343c(this.f8608q.f8908j.mo3618o(), list);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4344d() {
        BinderC2721i4.g gVar = this.f8584B;
        if (gVar != null) {
            gVar.removeCallback(this.f8599h);
            this.f8584B = null;
        }
        if (this.f8583A != null) {
            this.f8583A = null;
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: d0 */
    public final boolean mo4176d0() {
        return this.f8608q.f8919u;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        if (r7.f88377a.m32148a(25, 33, 26, 34) == false) goto L11;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC25705F.a m4345e(InterfaceC25705F.a aVar, InterfaceC25705F.a aVar2) {
        InterfaceC25705F.a aVarM4488d = C2733k4.m4488d(aVar, aVar2);
        boolean z10 = this.f8608q.f8917s.f88743a == 0;
        if (aVarM4488d.m32077a(32)) {
            if (z10) {
            }
            return aVarM4488d;
        }
        InterfaceC25705F.a.C26306a c26306a = new InterfaceC25705F.a.C26306a(aVarM4488d);
        c26306a.f88379a.m32150a(32);
        c26306a.m32081c(25, z10);
        c26306a.m32081c(33, z10);
        c26306a.m32081c(26, z10);
        c26306a.m32081c(34, z10);
        return c26306a.m32080b();
    }

    @Override // p196J4.C2544B.b
    @Deprecated
    /* JADX INFO: renamed from: e0 */
    public final void mo4177e0(final int i10) {
        if (m4355y0(25)) {
            m4347h(new c() { // from class: J4.y0
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i11) throws RemoteException {
                    interfaceC2770r.mo4424b1(this.f9237a.f8594c, i11, i10);
                }
            });
            C2745m4 c2745m4 = this.f8608q;
            C25736o c25736o = c2745m4.f8917s;
            if (c2745m4.f8918t == i10 || c25736o.f88744b > i10) {
                return;
            }
            int i11 = c25736o.f88745c;
            if (i11 == 0 || i10 <= i11) {
                this.f8608q = c2745m4.m4502c(i10, c2745m4.f8919u);
                C0549w.a<InterfaceC25705F.c> aVar = new C0549w.a() { // from class: J4.z0
                    @Override // p047C3.C0549w.a
                    public final void invoke(Object obj) {
                        ((InterfaceC25705F.c) obj).onDeviceVolumeChanged(i10, this.f9258a.f8608q.f8919u);
                    }
                };
                C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
                c0549w.m1052c(30, aVar);
                c0549w.m1051b();
            }
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: f0 */
    public final void mo4178f0(BinderC2721i4.g gVar) {
        if (m4355y0(27)) {
            if (gVar == null) {
                if (m4355y0(27)) {
                    m4344d();
                    m4341Q0(null, 0, 0);
                    m4334G0(0, 0);
                    return;
                }
                return;
            }
            if (this.f8584B == gVar) {
                return;
            }
            m4344d();
            this.f8584B = gVar;
            gVar.f8735c = this.f8599h;
            Surface surface = gVar.f8733a;
            if (surface == null || !surface.isValid()) {
                this.f8583A = null;
                m4341Q0(null, 0, 0);
                m4334G0(0, 0);
            } else {
                this.f8583A = surface;
                Rect rect = gVar.f8734b;
                m4341Q0(surface, rect.width(), rect.height());
                m4334G0(rect.width(), rect.height());
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceFutureC8297q<C2799v4> m4346g(InterfaceC2770r interfaceC2770r, c cVar, boolean z10) {
        MediaController mediaController;
        if (interfaceC2770r == null) {
            return C1363i.m2294e(-4);
        }
        if (Build.VERSION.SDK_INT >= 31 && (mediaController = this.f8587E) != null) {
            mediaController.getTransportControls().sendCustomAction("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST", (Bundle) null);
        }
        C2799v4 c2799v4 = new C2799v4(1);
        C2769q4 c2769q4 = this.f8593b;
        C2769q4.a aVarM4606a = c2769q4.m4606a(c2799v4);
        C1201b<Integer> c1201b = this.f8602k;
        int i10 = aVarM4606a.f9082h;
        if (z10) {
            if (c1201b.isEmpty()) {
                this.f8590H = this.f8608q;
            }
            c1201b.add(Integer.valueOf(i10));
        }
        try {
            cVar.mo829e(interfaceC2770r, i10);
            return aVarM4606a;
        } catch (RemoteException e10) {
            C0550x.m1063h("Cannot connect to the service or the session is gone", e10);
            c1201b.remove(Integer.valueOf(i10));
            c2769q4.m4609d(i10, new C2799v4(-100));
            return aVarM4606a;
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: g0 */
    public final void mo4179g0() {
        if (m4355y0(12)) {
            m4347h(new C2513n(this, 1));
            m4338N0(1, this.f8608q.f8895D);
        }
    }

    @Override // p196J4.C2544B.b
    public final C25727f getAudioAttributes() {
        return this.f8608q.f8915q;
    }

    @Override // p196J4.C2544B.b
    public final int getBufferedPercentage() {
        return this.f8608q.f8901c.f9165f;
    }

    @Override // p196J4.C2544B.b
    public final long getBufferedPosition() {
        return this.f8608q.f8901c.f9164e;
    }

    @Override // p196J4.C2544B.b
    public final long getContentBufferedPosition() {
        return this.f8608q.f8901c.f9169j;
    }

    @Override // p196J4.C2544B.b
    public final long getContentDuration() {
        return this.f8608q.f8901c.f9168i;
    }

    @Override // p196J4.C2544B.b
    public final long getContentPosition() {
        C2793u4 c2793u4 = this.f8608q.f8901c;
        return !c2793u4.f9161b ? getCurrentPosition() : c2793u4.f9160a.f88394g;
    }

    @Override // p196J4.C2544B.b
    public final int getCurrentAdGroupIndex() {
        return this.f8608q.f8901c.f9160a.f88395h;
    }

    @Override // p196J4.C2544B.b
    public final int getCurrentAdIndexInAdGroup() {
        return this.f8608q.f8901c.f9160a.f88396i;
    }

    @Override // p196J4.C2544B.b
    public final int getCurrentPeriodIndex() {
        return this.f8608q.f8901c.f9160a.f88392e;
    }

    @Override // p196J4.C2544B.b
    public final long getCurrentPosition() {
        long jM4487c = C2733k4.m4487c(this.f8608q, this.f8588F, this.f8589G, mo4350t0().f8090f);
        this.f8588F = jM4487c;
        return jM4487c;
    }

    @Override // p196J4.C2544B.b
    public final AbstractC25712M getCurrentTimeline() {
        return this.f8608q.f8908j;
    }

    @Override // p196J4.C2544B.b
    public final long getDuration() {
        return this.f8608q.f8901c.f9163d;
    }

    @Override // p196J4.C2544B.b
    public final boolean getPlayWhenReady() {
        return this.f8608q.f8920v;
    }

    @Override // p196J4.C2544B.b
    public final C25704E getPlaybackParameters() {
        return this.f8608q.f8905g;
    }

    @Override // p196J4.C2544B.b
    public final int getPlaybackState() {
        return this.f8608q.f8892A;
    }

    @Override // p196J4.C2544B.b
    public final int getPlaybackSuppressionReason() {
        return this.f8608q.f8924z;
    }

    @Override // p196J4.C2544B.b
    public final int getRepeatMode() {
        return this.f8608q.f8906h;
    }

    @Override // p196J4.C2544B.b
    public final boolean getShuffleModeEnabled() {
        return this.f8608q.f8907i;
    }

    @Override // p196J4.C2544B.b
    public final long getTotalBufferedDuration() {
        return this.f8608q.f8901c.f9166g;
    }

    @Override // p196J4.C2544B.b
    public final float getVolume() {
        return this.f8608q.f8912n;
    }

    /* JADX INFO: renamed from: h */
    public final void m4347h(c cVar) {
        a aVar = this.f8601j;
        if (C2694e1.this.f8586D != null) {
            Handler handler = aVar.f8618a;
            if (!handler.hasMessages(1)) {
                handler.sendEmptyMessage(1);
            }
        }
        m4346g(this.f8586D, cVar, true);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: h0 */
    public final void mo4180h0() {
        if (m4355y0(11)) {
            m4347h(new C1601v(this));
            m4338N0(7, -this.f8608q.f8894C);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m4348i(c cVar) {
        a aVar = this.f8601j;
        if (C2694e1.this.f8586D != null) {
            Handler handler = aVar.f8618a;
            if (!handler.hasMessages(1)) {
                handler.sendEmptyMessage(1);
            }
        }
        InterfaceFutureC8297q<C2799v4> interfaceFutureC8297qM4346g = m4346g(this.f8586D, cVar, true);
        try {
            C2782t.m4639v(interfaceFutureC8297qM4346g);
        } catch (ExecutionException e10) {
            throw new IllegalStateException(e10);
        } catch (TimeoutException e11) {
            if (interfaceFutureC8297qM4346g instanceof C2769q4.a) {
                int i10 = ((C2769q4.a) interfaceFutureC8297qM4346g).f9082h;
                this.f8602k.remove(Integer.valueOf(i10));
                this.f8593b.m4609d(i10, new C2799v4(-1));
            }
            C0550x.m1063h("Synchronous command takes too long on the session side.", e11);
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: i0 */
    public final C25746y mo4181i0() {
        return this.f8608q.f8893B;
    }

    @Override // p196J4.C2544B.b
    public final boolean isLoading() {
        return this.f8608q.f8923y;
    }

    @Override // p196J4.C2544B.b
    public final boolean isPlaying() {
        return this.f8608q.f8922x;
    }

    @Override // p196J4.C2544B.b
    public final boolean isPlayingAd() {
        return this.f8608q.f8901c.f9161b;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: j */
    public final void mo4182j(final float f10) {
        if (m4355y0(13)) {
            m4347h(new c() { // from class: J4.X
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
                    interfaceC2770r.mo4434g3(this.f8426a.f8594c, i10, f10);
                }
            });
            C25704E c25704e = this.f8608q.f8905g;
            if (c25704e.f88372a != f10) {
                C25704E c25704e2 = new C25704E(f10, c25704e.f88373b);
                this.f8608q = this.f8608q.m4504e(c25704e2);
                C2658Y c2658y = new C2658Y(c25704e2, 0);
                C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
                c0549w.m1052c(12, c2658y);
                c0549w.m1051b();
            }
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: j0 */
    public final void mo4183j0(List list) {
        if (m4355y0(20)) {
            m4347h(new C2574H(this, list));
            m4339O0(list, -1, C16311C.TIME_UNSET, true);
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: k */
    public final boolean mo4184k() {
        return this.f8586D != null;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: k0 */
    public final long mo4185k0() {
        return this.f8608q.f8894C;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: l */
    public final void mo4186l() {
        if (m4355y0(20)) {
            m4347h(new C2307t(this, 1));
            m4335I0(0, Log.LOG_LEVEL_OFF);
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: l0 */
    public final C2781s4 mo4054l0() {
        return this.f8614w;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: m */
    public final void mo4187m(InterfaceC25705F.c cVar) {
        this.f8600i.m1054e(cVar);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: m0 */
    public final Bundle mo4188m0() {
        return this.f8591I;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: n */
    public final void mo4189n() {
        if (m4355y0(6)) {
            m4347h(new C2663Z(this, 0));
            if (m4353w0() != -1) {
                m4337M0(m4353w0(), 1, C16311C.TIME_UNSET);
            }
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: n0 */
    public final void mo4190n0() {
        InterfaceC2770r interfaceC2770r;
        C2805w4 c2805w4 = this.f8596e;
        int type = c2805w4.f9207a.getType();
        C2805w4.a aVar = c2805w4.f9207a;
        Context context = this.f8595d;
        Bundle bundle = this.f8597f;
        if (type == 0) {
            this.f8606o = null;
            Object objMo4663w = aVar.mo4663w();
            objMo4663w.getClass();
            IBinder iBinder = (IBinder) objMo4663w;
            int i10 = InterfaceC2770r.a.f9084f;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSession");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2770r)) {
                InterfaceC2770r.a.C25969a c25969a = new InterfaceC2770r.a.C25969a();
                c25969a.f9085f = iBinder;
                interfaceC2770r = c25969a;
            } else {
                interfaceC2770r = (InterfaceC2770r) iInterfaceQueryLocalInterface;
            }
            int iM4607b = this.f8593b.m4607b();
            String packageName = context.getPackageName();
            int iMyPid = Process.myPid();
            this.f8592a.getClass();
            try {
                interfaceC2770r.mo4426c1(this.f8594c, iM4607b, new C2734l(packageName, iMyPid, bundle).m4493b());
                return;
            } catch (RemoteException e10) {
                C0550x.m1063h("Failed to call connection request.", e10);
            }
        } else {
            this.f8606o = new d(bundle);
            Intent intent = new Intent("androidx.media3.session.MediaSessionService");
            intent.setClassName(aVar.mo4662v(), aVar.mo4664x());
            try {
                if (context.bindService(intent, this.f8606o, 4097)) {
                    return;
                }
                C0550x.m1062g("bind to " + c2805w4 + " failed");
            } catch (SecurityException e11) {
                C0550x.m1063h("bind to " + c2805w4 + " not allowed", e11);
            }
        }
        C2544B c2544bMo4350t0 = mo4350t0();
        C2544B c2544bMo4350t1 = mo4350t0();
        Objects.requireNonNull(c2544bMo4350t1);
        c2544bMo4350t0.m4126p0(new RunnableC2741m0(c2544bMo4350t1, 0));
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: o */
    public final void mo4191o(final int i10, final boolean z10) {
        if (m4355y0(34)) {
            m4347h(new c() { // from class: J4.a0
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i11) throws RemoteException {
                    interfaceC2770r.mo4388A2(this.f8470a.f8594c, i11, z10, i10);
                }
            });
            C2745m4 c2745m4 = this.f8608q;
            if (c2745m4.f8919u != z10) {
                this.f8608q = c2745m4.m4502c(c2745m4.f8918t, z10);
                C0549w.a<InterfaceC25705F.c> aVar = new C0549w.a() { // from class: J4.b0
                    @Override // p047C3.C0549w.a
                    public final void invoke(Object obj) {
                        ((InterfaceC25705F.c) obj).onDeviceVolumeChanged(this.f8528a.f8608q.f8918t, z10);
                    }
                };
                C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
                c0549w.m1052c(30, aVar);
                c0549w.m1051b();
            }
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: o0 */
    public final AbstractC6765E<C2698f> mo4192o0() {
        return this.f8612u;
    }

    @Override // p196J4.C2544B.b
    @Deprecated
    /* JADX INFO: renamed from: p */
    public final void mo4193p() {
        if (m4355y0(26)) {
            m4347h(new C0480f(this));
            C2745m4 c2745m4 = this.f8608q;
            final int i10 = c2745m4.f8918t - 1;
            if (i10 >= c2745m4.f8917s.f88744b) {
                this.f8608q = c2745m4.m4502c(i10, c2745m4.f8919u);
                C0549w.a<InterfaceC25705F.c> aVar = new C0549w.a() { // from class: J4.A0
                    @Override // p047C3.C0549w.a
                    public final void invoke(Object obj) {
                        ((InterfaceC25705F.c) obj).onDeviceVolumeChanged(i10, this.f8070a.f8608q.f8919u);
                    }
                };
                C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
                c0549w.m1052c(30, aVar);
                c0549w.m1051b();
            }
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: p0 */
    public final InterfaceFutureC8297q<C2799v4> mo4055p0(final C2775r4 c2775r4, final Bundle bundle) {
        if (m4354x0() >= 7) {
            return m4354x0() < 7 ? mo4055p0(c2775r4, bundle) : m4349r0(c2775r4, new C2634T0(this, c2775r4, bundle));
        }
        return m4349r0(c2775r4, new c() { // from class: J4.T
            @Override // p196J4.C2694e1.c
            /* JADX INFO: renamed from: e */
            public final void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
                C2694e1 c2694e1 = this.f8362a;
                c2694e1.getClass();
                interfaceC2770r.mo4411P0(c2694e1.f8594c, i10, c2775r4.m4614b(), bundle);
            }
        });
    }

    @Override // p196J4.C2544B.b
    public final void pause() {
        if (m4355y0(1)) {
            m4347h(new C1602w(this, 1));
            m4340P0(false);
        }
    }

    @Override // p196J4.C2544B.b
    public final void play() {
        if (!m4355y0(1)) {
            C0550x.m1062g("Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
        } else {
            m4347h(new C2181B(this));
            m4340P0(true);
        }
    }

    @Override // p196J4.C2544B.b
    public final void prepare() {
        if (m4355y0(2)) {
            m4347h(new C2729k0(this, 0));
            C2745m4 c2745m4 = this.f8608q;
            if (c2745m4.f8892A == 1) {
                m4342R0(c2745m4.m4505f(c2745m4.f8908j.m32091p() ? 4 : 2, null), null, null, null, null);
            }
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: q */
    public final void mo4194q(final int i10) {
        if (m4355y0(34)) {
            m4347h(new c() { // from class: J4.h0
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i11) throws RemoteException {
                    interfaceC2770r.mo4440p1(this.f8693a.f8594c, i11, i10);
                }
            });
            C2745m4 c2745m4 = this.f8608q;
            final int i11 = c2745m4.f8918t + 1;
            int i12 = c2745m4.f8917s.f88745c;
            if (i12 == 0 || i11 <= i12) {
                this.f8608q = c2745m4.m4502c(i11, c2745m4.f8919u);
                C0549w.a<InterfaceC25705F.c> aVar = new C0549w.a() { // from class: J4.i0
                    @Override // p047C3.C0549w.a
                    public final void invoke(Object obj) {
                        ((InterfaceC25705F.c) obj).onDeviceVolumeChanged(i11, this.f8716a.f8608q.f8919u);
                    }
                };
                C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
                c0549w.m1052c(30, aVar);
                c0549w.m1051b();
            }
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: q0 */
    public final Bundle mo4195q0() {
        return this.f8597f;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: r */
    public final void mo4196r(C25744w c25744w) {
        if (m4355y0(31)) {
            m4347h(new C2654X0(this, 0, c25744w));
            m4339O0(Collections.singletonList(c25744w), -1, C16311C.TIME_UNSET, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX INFO: renamed from: r0 */
    public final InterfaceFutureC8297q<C2799v4> m4349r0(C2775r4 c2775r4, c cVar) {
        InterfaceC2770r interfaceC2770r;
        C1255m.m2200n(c2775r4.f9097a == 0);
        C2781s4 c2781s4 = this.f8614w;
        c2781s4.getClass();
        if (c2781s4.f9110a.contains(c2775r4)) {
            interfaceC2770r = this.f8586D;
        } else {
            String str = c2775r4.f9098b;
            if (C2698f.m4366n(str)) {
                interfaceC2770r = this.f8586D;
            } else {
                C0550x.m1062g("Controller isn't allowed to call custom session command:".concat(str));
                interfaceC2770r = null;
            }
        }
        return m4346g(interfaceC2770r, cVar, false);
    }

    @Override // p196J4.C2544B.b
    public final void release() {
        InterfaceC2770r interfaceC2770r = this.f8586D;
        if (this.f8607p) {
            return;
        }
        this.f8607p = true;
        this.f8605n = null;
        this.f8604m.removeCallbacksAndMessages(null);
        m4344d();
        a aVar = this.f8601j;
        Handler handler = aVar.f8618a;
        if (handler.hasMessages(1)) {
            aVar.m4356a();
        }
        handler.removeCallbacksAndMessages(null);
        this.f8586D = null;
        if (interfaceC2770r != null && interfaceC2770r.asBinder().isBinderAlive()) {
            int iM4607b = this.f8593b.m4607b();
            try {
                interfaceC2770r.asBinder().unlinkToDeath(this.f8598g, 0);
                interfaceC2770r.mo4395H(this.f8594c, iM4607b);
            } catch (RemoteException unused) {
            }
        }
        this.f8600i.m1053d();
        C2769q4 c2769q4 = this.f8593b;
        RunnableC2659Y0 runnableC2659Y0 = new RunnableC2659Y0(this, 0);
        synchronized (c2769q4.f9076a) {
            try {
                Handler handlerM1002p = C0519d0.m1002p(null);
                c2769q4.f9080e = handlerM1002p;
                c2769q4.f9079d = runnableC2659Y0;
                if (c2769q4.f9078c.isEmpty()) {
                    c2769q4.m4608c();
                } else {
                    handlerM1002p.postDelayed(new RunnableC2763p4(c2769q4, 0), 30000L);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: s */
    public final void mo4197s(final int i10, final int i11, final List<C25744w> list) {
        if (m4355y0(20)) {
            C1255m.m2200n(i10 >= 0 && i10 <= i11);
            m4347h(new c() { // from class: J4.b1
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i12) throws RemoteException {
                    C2694e1 c2694e1 = this.f8530a;
                    c2694e1.getClass();
                    AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                    AbstractC6765E.a aVar = new AbstractC6765E.a();
                    int i13 = 0;
                    while (true) {
                        List list2 = list;
                        if (i13 >= list2.size()) {
                            break;
                        }
                        aVar.m9111c(((C25744w) list2.get(i13)).m32162d(c2694e1.m4354x0(), true));
                        i13++;
                    }
                    BinderC25730i binderC25730i = new BinderC25730i(aVar.m9128g());
                    int iM4354x0 = c2694e1.m4354x0();
                    int i14 = i10;
                    int i15 = i11;
                    if (iM4354x0 >= 2) {
                        interfaceC2770r.mo4400J1(c2694e1.f8594c, i12, i14, i15, binderC25730i);
                        return;
                    }
                    BinderC2820z1 binderC2820z1 = c2694e1.f8594c;
                    interfaceC2770r.mo4442q1(binderC2820z1, i12, i15, binderC25730i);
                    interfaceC2770r.mo4397H1(binderC2820z1, i12, i14, i15);
                }
            });
            m4336J0(i10, i11, list);
        }
    }

    @Override // p196J4.C2544B.b
    public final void seekTo(final long j10) {
        if (m4355y0(5)) {
            m4347h(new c() { // from class: J4.R0
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
                    interfaceC2770r.mo4446t2(this.f8334a.f8594c, i10, j10);
                }
            });
            m4337M0(m4329s0(this.f8608q), 1, j10);
        }
    }

    @Override // p196J4.C2544B.b
    public final void seekToDefaultPosition() {
        if (m4355y0(4)) {
            m4347h(new C2638U(this));
            m4337M0(m4329s0(this.f8608q), 1, C16311C.TIME_UNSET);
        }
    }

    @Override // p196J4.C2544B.b
    public final void setPlayWhenReady(final boolean z10) {
        if (m4355y0(1)) {
            m4347h(new c() { // from class: J4.t0
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
                    interfaceC2770r.mo4399I2(this.f9112a.f8594c, i10, z10);
                }
            });
            m4340P0(z10);
        } else if (z10) {
            C0550x.m1062g("Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
        }
    }

    @Override // p196J4.C2544B.b
    public final void setRepeatMode(final int i10) {
        if (m4355y0(15)) {
            m4347h(new c() { // from class: J4.w0
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i11) throws RemoteException {
                    interfaceC2770r.mo4420X(this.f9195a.f8594c, i11, i10);
                }
            });
            C2745m4 c2745m4 = this.f8608q;
            if (c2745m4.f8906h != i10) {
                this.f8608q = c2745m4.m4508i(i10);
                C0549w.a<InterfaceC25705F.c> aVar = new C0549w.a() { // from class: J4.x0
                    @Override // p047C3.C0549w.a
                    public final void invoke(Object obj) {
                        ((InterfaceC25705F.c) obj).onRepeatModeChanged(i10);
                    }
                };
                C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
                c0549w.m1052c(8, aVar);
                c0549w.m1051b();
            }
        }
    }

    @Override // p196J4.C2544B.b
    public final void setShuffleModeEnabled(final boolean z10) {
        if (m4355y0(14)) {
            m4347h(new c() { // from class: J4.d0
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
                    interfaceC2770r.mo4437k2(this.f8569a.f8594c, i10, z10);
                }
            });
            C2745m4 c2745m4 = this.f8608q;
            if (c2745m4.f8907i != z10) {
                this.f8608q = c2745m4.m4510k(z10);
                C0549w.a<InterfaceC25705F.c> aVar = new C0549w.a() { // from class: J4.e0
                    @Override // p047C3.C0549w.a
                    public final void invoke(Object obj) {
                        ((InterfaceC25705F.c) obj).onShuffleModeEnabledChanged(z10);
                    }
                };
                C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
                c0549w.m1052c(9, aVar);
                c0549w.m1051b();
            }
        }
    }

    @Override // p196J4.C2544B.b
    public final void setVideoSurface(Surface surface) {
        if (m4355y0(27)) {
            m4344d();
            this.f8583A = surface;
            int i10 = surface == null ? 0 : -1;
            m4341Q0(surface, i10, i10);
            m4334G0(i10, i10);
        }
    }

    @Override // p196J4.C2544B.b
    public final void setVolume(final float f10) {
        if (m4355y0(24)) {
            m4347h(new c() { // from class: J4.o0
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
                    interfaceC2770r.mo4450y2(this.f8945a.f8594c, i10, f10);
                }
            });
            C2745m4 c2745m4 = this.f8608q;
            if (c2745m4.f8912n != f10) {
                this.f8608q = c2745m4.m4515p(f10);
                C0549w.a<InterfaceC25705F.c> aVar = new C0549w.a() { // from class: J4.p0
                    @Override // p047C3.C0549w.a
                    public final void invoke(Object obj) {
                        ((InterfaceC25705F.c) obj).onVolumeChanged(f10);
                    }
                };
                C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
                c0549w.m1052c(22, aVar);
                c0549w.m1051b();
            }
        }
    }

    @Override // p196J4.C2544B.b
    public final void stop() {
        if (m4355y0(3)) {
            m4347h(new C2723j0(this, 0));
            C2745m4 c2745m4 = this.f8608q;
            C2793u4 c2793u4 = this.f8608q.f8901c;
            InterfaceC25705F.d dVar = c2793u4.f9160a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C2793u4 c2793u5 = this.f8608q.f8901c;
            long j10 = c2793u5.f9163d;
            long j11 = c2793u5.f9160a.f88393f;
            int iM4486b = C2733k4.m4486b(j11, j10);
            C2793u4 c2793u6 = this.f8608q.f8901c;
            C2745m4 c2745m4M4509j = c2745m4.m4509j(new C2793u4(dVar, c2793u4.f9161b, jElapsedRealtime, j10, j11, iM4486b, 0L, c2793u6.f9167h, c2793u6.f9168i, c2793u6.f9160a.f88393f));
            this.f8608q = c2745m4M4509j;
            if (c2745m4M4509j.f8892A != 1) {
                this.f8608q = c2745m4M4509j.m4505f(1, c2745m4M4509j.f8899a);
                C2444A c2444a = new C2444A(1);
                C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
                c0549w.m1052c(4, c2444a);
                c0549w.m1051b();
            }
        }
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: t */
    public final void mo4198t(final int i10) {
        if (m4355y0(20)) {
            C1255m.m2200n(i10 >= 0);
            m4347h(new c() { // from class: J4.S0
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i11) throws RemoteException {
                    interfaceC2770r.mo4392F(this.f8350a.f8594c, i11, i10);
                }
            });
            m4335I0(i10, i10 + 1);
        }
    }

    /* JADX INFO: renamed from: t0 */
    public C2544B mo4350t0() {
        return this.f8592a;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: u */
    public final void mo4199u(final C25727f c25727f, final boolean z10) {
        if (m4355y0(35)) {
            m4347h(new c() { // from class: J4.B0
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
                    C2694e1 c2694e1 = this.f8093a;
                    c2694e1.getClass();
                    interfaceC2770r.mo4447u1(c2694e1.f8594c, i10, c25727f.m32131d(), z10);
                }
            });
            if (this.f8608q.f8915q.equals(c25727f)) {
                return;
            }
            this.f8608q = this.f8608q.m4500a(c25727f);
            C0838o c0838o = new C0838o(c25727f, 1);
            C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
            c0549w.m1052c(20, c0838o);
            c0549w.m1051b();
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final int m4351u0() {
        if (this.f8608q.f8908j.m32091p()) {
            return -1;
        }
        C2745m4 c2745m4 = this.f8608q;
        AbstractC25712M abstractC25712M = c2745m4.f8908j;
        int iM4329s0 = m4329s0(c2745m4);
        C2745m4 c2745m5 = this.f8608q;
        int i10 = c2745m5.f8906h;
        if (i10 == 1) {
            i10 = 0;
        }
        return abstractC25712M.mo3566e(iM4329s0, i10, c2745m5.f8907i);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: v */
    public final void mo4200v(int i10, int i11) {
        if (m4355y0(20)) {
            C1255m.m2200n(i10 >= 0 && i11 >= i10);
            m4347h(new C2555D0(i10, i11, this));
            m4335I0(i10, i11);
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final b m4352v0(AbstractC25712M abstractC25712M, int i10, long j10) {
        if (abstractC25712M.m32091p()) {
            return null;
        }
        AbstractC25712M.d dVar = new AbstractC25712M.d();
        AbstractC25712M.b bVar = new AbstractC25712M.b();
        if (i10 == -1 || i10 >= abstractC25712M.mo3618o()) {
            i10 = abstractC25712M.mo3563a(this.f8608q.f8907i);
            j10 = C0519d0.m991e0(abstractC25712M.mo3571m(i10, dVar, 0L).f88465m);
        }
        long jM969N = C0519d0.m969N(j10);
        C1255m.m2205s(i10, abstractC25712M.mo3618o());
        abstractC25712M.m32090n(i10, dVar);
        if (jM969N == C16311C.TIME_UNSET) {
            jM969N = dVar.f88465m;
            if (jM969N == C16311C.TIME_UNSET) {
                return null;
            }
        }
        int i11 = dVar.f88467o;
        abstractC25712M.mo3567f(i11, bVar, false);
        while (i11 < dVar.f88468p && bVar.f88428e != jM969N) {
            int i12 = i11 + 1;
            if (abstractC25712M.mo3567f(i12, bVar, false).f88428e > jM969N) {
                break;
            }
            i11 = i12;
        }
        abstractC25712M.mo3567f(i11, bVar, false);
        return new b(i11, jM969N - bVar.f88428e);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: w */
    public final void mo4201w() {
        if (m4355y0(7)) {
            m4347h(new C1599t(this, 4));
            AbstractC25712M abstractC25712M = this.f8608q.f8908j;
            if (abstractC25712M.m32091p() || isPlayingAd()) {
                return;
            }
            boolean z10 = m4353w0() != -1;
            AbstractC25712M.d dVarMo3571m = abstractC25712M.mo3571m(m4329s0(this.f8608q), new AbstractC25712M.d(), 0L);
            if (dVarMo3571m.f88462j && dVarMo3571m.m32101a()) {
                if (z10) {
                    m4337M0(m4353w0(), 1, C16311C.TIME_UNSET);
                }
            } else if (!z10 || getCurrentPosition() > this.f8608q.f8896E) {
                m4337M0(m4329s0(this.f8608q), 1, 0L);
            } else {
                m4337M0(m4353w0(), 1, C16311C.TIME_UNSET);
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final int m4353w0() {
        if (this.f8608q.f8908j.m32091p()) {
            return -1;
        }
        C2745m4 c2745m4 = this.f8608q;
        AbstractC25712M abstractC25712M = c2745m4.f8908j;
        int iM4329s0 = m4329s0(c2745m4);
        C2745m4 c2745m5 = this.f8608q;
        int i10 = c2745m5.f8906h;
        if (i10 == 1) {
            i10 = 0;
        }
        return abstractC25712M.mo3569k(iM4329s0, i10, c2745m5.f8907i);
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: x */
    public final void mo4202x() {
        if (m4355y0(24)) {
            final float f10 = this.f8608q.f8913o;
            m4347h(new c() { // from class: J4.q0
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
                    C2694e1 c2694e1 = this.f9038a;
                    int iM4354x0 = c2694e1.m4354x0();
                    BinderC2820z1 binderC2820z1 = c2694e1.f8594c;
                    if (iM4354x0 >= 6) {
                        interfaceC2770r.mo4425b3(binderC2820z1, i10);
                    } else {
                        interfaceC2770r.mo4450y2(binderC2820z1, i10, f10);
                    }
                }
            });
            C2745m4 c2745m4 = this.f8608q;
            float f11 = c2745m4.f8912n;
            if (f11 == c2745m4.f8913o || f11 != 0.0f) {
                return;
            }
            this.f8608q = c2745m4.m4515p(f10);
            C2771r0 c2771r0 = new C2771r0(f10);
            C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
            c0549w.m1052c(22, c2771r0);
            c0549w.m1051b();
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final int m4354x0() {
        C2805w4 c2805w4 = this.f8605n;
        c2805w4.getClass();
        return c2805w4.f9207a.mo4665y();
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: y */
    public final void mo4203y() {
        if (m4355y0(8)) {
            m4347h(new C0477c(this, 3));
            if (m4351u0() != -1) {
                m4337M0(m4351u0(), 1, C16311C.TIME_UNSET);
            }
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final boolean m4355y0(int i10) {
        if (this.f8617z.m32077a(i10)) {
            return true;
        }
        C0051f.m134f(i10, "Controller isn't allowed to call command= ");
        return false;
    }

    @Override // p196J4.C2544B.b
    /* JADX INFO: renamed from: z */
    public final void mo4204z(final int i10) {
        if (m4355y0(34)) {
            m4347h(new c() { // from class: J4.v0
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i11) throws RemoteException {
                    interfaceC2770r.mo4441p3(this.f9173a.f8594c, i11, i10);
                }
            });
            C2745m4 c2745m4 = this.f8608q;
            final int i11 = c2745m4.f8918t - 1;
            if (i11 >= c2745m4.f8917s.f88744b) {
                this.f8608q = c2745m4.m4502c(i11, c2745m4.f8919u);
                C0549w.a<InterfaceC25705F.c> aVar = new C0549w.a() { // from class: J4.C0
                    @Override // p047C3.C0549w.a
                    public final void invoke(Object obj) {
                        ((InterfaceC25705F.c) obj).onDeviceVolumeChanged(i11, this.f8106a.f8608q.f8919u);
                    }
                };
                C0549w<InterfaceC25705F.c> c0549w = this.f8600i;
                c0549w.m1052c(30, aVar);
                c0549w.m1051b();
            }
        }
    }

    @Override // p196J4.C2544B.b
    public final void seekTo(final int i10, final long j10) {
        if (m4355y0(10)) {
            C1255m.m2200n(i10 >= 0);
            m4347h(new c() { // from class: J4.V0
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i11) throws RemoteException {
                    interfaceC2770r.mo4396H0(this.f8393a.f8594c, i11, i10, j10);
                }
            });
            m4337M0(i10, 1, j10);
        }
    }

    @Override // p196J4.C2544B.b
    public final void seekToDefaultPosition(final int i10) {
        if (m4355y0(10)) {
            C1255m.m2200n(i10 >= 0);
            m4347h(new c() { // from class: J4.E
                @Override // p196J4.C2694e1.c
                /* JADX INFO: renamed from: e */
                public final void mo829e(InterfaceC2770r interfaceC2770r, int i11) throws RemoteException {
                    interfaceC2770r.mo4409O0(this.f8127a.f8594c, i11, i10);
                }
            });
            m4337M0(i10, 1, C16311C.TIME_UNSET);
        }
    }

    /* JADX INFO: renamed from: J4.e1$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
        public e() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            C2694e1.this.getClass();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C2694e1.this.getClass();
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            C2694e1.this.getClass();
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i10, final int i11, final int i12) {
            C2694e1 c2694e1 = C2694e1.this;
            if (c2694e1.f8584B == surfaceHolder && c2694e1.mo4184k()) {
                if (c2694e1.m4354x0() >= 8) {
                    c2694e1.m4348i(new c() { // from class: J4.f1
                        @Override // p196J4.C2694e1.c
                        /* JADX INFO: renamed from: e */
                        public final void mo829e(InterfaceC2770r interfaceC2770r, int i13) throws RemoteException {
                            C2694e1 c2694e2 = C2694e1.this;
                            interfaceC2770r.mo4448x2(c2694e2.f8594c, i13, i11, i12);
                        }
                    });
                }
                c2694e1.m4334G0(i11, i12);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            C2694e1 c2694e1 = C2694e1.this;
            if (c2694e1.f8584B != surfaceHolder) {
                return;
            }
            c2694e1.f8583A = surfaceHolder.getSurface();
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            c2694e1.m4341Q0(c2694e1.f8583A, surfaceFrame.width(), surfaceFrame.height());
            c2694e1.m4334G0(surfaceFrame.width(), surfaceFrame.height());
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            C2694e1 c2694e1 = C2694e1.this;
            if (c2694e1.f8584B != surfaceHolder) {
                return;
            }
            c2694e1.f8583A = null;
            c2694e1.m4341Q0(null, 0, 0);
            c2694e1.m4334G0(0, 0);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }
}

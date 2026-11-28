package p750le;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import je.C19512b;
import je.C19515e;
import ke.AbstractC19925f;
import ne.AbstractC20834b;
import ne.AbstractC20846h;
import ne.C20807A;
import ne.C20840e;
import ne.C20857n;
import ne.C20858o;
import ne.C20859p;
import p108F.C1201b;
import p144Ge.C1670e;
import p144Ge.HandlerC1671f;
import p174I3.C2212d;
import p452Ve.C7190F;
import p452Ve.C7202l;
import p899ue.C23512a;
import pe.C21635c;
import se.C23188b;

/* JADX INFO: renamed from: le.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20360e implements Handler.Callback {

    /* JADX INFO: renamed from: M */
    public static final Status f66042M = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* JADX INFO: renamed from: Q */
    public static final Status f66043Q = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* JADX INFO: renamed from: T */
    public static final Object f66044T = new Object();

    /* JADX INFO: renamed from: U */
    public static C20360e f66045U;

    /* JADX INFO: renamed from: H */
    public final HandlerC1671f f66046H;

    /* JADX INFO: renamed from: L */
    public volatile boolean f66047L;

    /* JADX INFO: renamed from: c */
    public C20859p f66050c;

    /* JADX INFO: renamed from: d */
    public C21635c f66051d;

    /* JADX INFO: renamed from: e */
    public final Context f66052e;

    /* JADX INFO: renamed from: f */
    public final C19515e f66053f;

    /* JADX INFO: renamed from: g */
    public final C20807A f66054g;

    /* JADX INFO: renamed from: a */
    public long f66048a = 10000;

    /* JADX INFO: renamed from: b */
    public boolean f66049b = false;

    /* JADX INFO: renamed from: h */
    public final AtomicInteger f66055h = new AtomicInteger(1);

    /* JADX INFO: renamed from: j */
    public final AtomicInteger f66056j = new AtomicInteger(0);

    /* JADX INFO: renamed from: k */
    public final ConcurrentHashMap f66057k = new ConcurrentHashMap(5, 0.75f, 1);

    /* JADX INFO: renamed from: l */
    public C20379s f66058l = null;

    /* JADX INFO: renamed from: x */
    public final C1201b f66059x = new C1201b(null);

    /* JADX INFO: renamed from: y */
    public final C1201b f66060y = new C1201b(null);

    public C20360e(Context context, Looper looper, C19515e c19515e) {
        this.f66047L = true;
        this.f66052e = context;
        HandlerC1671f handlerC1671f = new HandlerC1671f(looper, this);
        Looper.getMainLooper();
        this.f66046H = handlerC1671f;
        this.f66053f = c19515e;
        this.f66054g = new C20807A(c19515e);
        PackageManager packageManager = context.getPackageManager();
        if (C23188b.f77413d == null) {
            C23188b.f77413d = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (C23188b.f77413d.booleanValue()) {
            this.f66047L = false;
        }
        handlerC1671f.sendMessage(handlerC1671f.obtainMessage(6));
    }

    /* JADX INFO: renamed from: c */
    public static Status m26822c(C20352a c20352a, C19512b c19512b) {
        String str = c20352a.f66026b.f64472b;
        String strValueOf = String.valueOf(c19512b);
        return new Status(17, C2212d.m3578e(new StringBuilder(String.valueOf(str).length() + 63 + strValueOf.length()), "API: ", str, " is not available on this device. Connection failed with: ", strValueOf), c19512b.f62731c, c19512b);
    }

    /* JADX INFO: renamed from: d */
    public static C20360e m26823d(Context context) {
        C20360e c20360e;
        HandlerThread handlerThread;
        synchronized (f66044T) {
            if (f66045U == null) {
                synchronized (AbstractC20846h.f67675a) {
                    try {
                        handlerThread = AbstractC20846h.f67677c;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            AbstractC20846h.f67677c = handlerThread2;
                            handlerThread2.start();
                            handlerThread = AbstractC20846h.f67677c;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                f66045U = new C20360e(context.getApplicationContext(), handlerThread.getLooper(), C19515e.f62742d);
            }
            c20360e = f66045U;
        }
        return c20360e;
    }

    /* JADX INFO: renamed from: a */
    public final C20385y m26824a(AbstractC19925f abstractC19925f) {
        ConcurrentHashMap concurrentHashMap = this.f66057k;
        C20352a c20352a = abstractC19925f.f64488f;
        C20385y c20385y = (C20385y) concurrentHashMap.get(c20352a);
        if (c20385y == null) {
            c20385y = new C20385y(this, abstractC19925f);
            concurrentHashMap.put(c20352a, c20385y);
        }
        if (c20385y.f66104g.mo1503g()) {
            this.f66060y.add(c20352a);
        }
        c20385y.m26860p();
        return c20385y;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    /* JADX INFO: renamed from: b */
    public final void m26825b(C7202l c7202l, int i10, AbstractC19925f abstractC19925f) {
        C20332F c20332f;
        C20360e c20360e;
        if (i10 != 0) {
            C20352a c20352a = abstractC19925f.f64488f;
            if (m26827f()) {
                C20858o c20858o = C20857n.m27430a().f67694a;
                boolean z10 = true;
                if (c20858o != null) {
                    if (c20858o.f67696b) {
                        C20385y c20385y = (C20385y) this.f66057k.get(c20352a);
                        if (c20385y != null) {
                            Object obj = c20385y.f66104g;
                            if (obj instanceof AbstractC20834b) {
                                AbstractC20834b abstractC20834b = (AbstractC20834b) obj;
                                if (abstractC20834b.f67603Z == null || abstractC20834b.m27397b()) {
                                    z10 = c20858o.f67697c;
                                } else {
                                    C20840e c20840eM26803a = C20332F.m26803a(c20385y, abstractC20834b, i10);
                                    if (c20840eM26803a != null) {
                                        c20385y.f66114q++;
                                        z10 = c20840eM26803a.f67645c;
                                    }
                                }
                            }
                        } else {
                            z10 = c20858o.f67697c;
                        }
                    }
                    c20332f = null;
                    c20360e = this;
                }
                c20360e = this;
                c20332f = new C20332F(c20360e, i10, c20352a, z10 ? System.currentTimeMillis() : 0L, z10 ? SystemClock.elapsedRealtime() : 0L);
            } else {
                c20332f = null;
                c20360e = this;
            }
            if (c20332f != null) {
                C7190F c7190f = c7202l.f24506a;
                final HandlerC1671f handlerC1671f = c20360e.f66046H;
                Objects.requireNonNull(handlerC1671f);
                c7190f.mo9663c(new Executor() { // from class: le.C
                    @Override // java.util.concurrent.Executor
                    public final /* synthetic */ void execute(Runnable runnable) {
                        handlerC1671f.post(runnable);
                    }
                }, c20332f);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m26826e(C20379s c20379s) {
        synchronized (f66044T) {
            try {
                if (this.f66058l != c20379s) {
                    this.f66058l = c20379s;
                    this.f66059x.clear();
                }
                this.f66059x.addAll(c20379s.f66097f);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m26827f() {
        int i10;
        if (this.f66049b) {
            return false;
        }
        C20858o c20858o = C20857n.m27430a().f67694a;
        if (c20858o != null && !c20858o.f67696b) {
            return false;
        }
        SparseIntArray sparseIntArray = this.f66054g.f67553a;
        synchronized (sparseIntArray) {
            i10 = sparseIntArray.get(203400000, -1);
        }
        return i10 == -1 || i10 == 0;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m26828g(C19512b c19512b, int i10) {
        C19515e c19515e = this.f66053f;
        c19515e.getClass();
        Context context = this.f66052e;
        if (!C23512a.m29829i(context)) {
            int i11 = c19512b.f62730b;
            PendingIntent activity = c19512b.f62731c;
            if (!((i11 == 0 || activity == null) ? false : true)) {
                activity = null;
                Intent intentM25889a = c19515e.m25889a(i11, context, null);
                if (intentM25889a != null) {
                    activity = PendingIntent.getActivity(context, 0, intentM25889a, 201326592);
                }
            }
            if (activity != null) {
                int i12 = GoogleApiActivity.f54252b;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", activity);
                intent.putExtra("failing_client_id", i10);
                intent.putExtra("notify_manager", true);
                c19515e.m25888f(context, i11, PendingIntent.getActivity(context, 0, intent, C1670e.f5442a | 134217728));
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final void m26829h(C19512b c19512b, int i10) {
        if (m26828g(c19512b, i10)) {
            return;
        }
        HandlerC1671f handlerC1671f = this.f66046H;
        handlerC1671f.sendMessage(handlerC1671f.obtainMessage(5, i10, 0, c19512b));
    }

    /* JADX WARN: Code duplicated, block: B:159:0x030d  */
    /* JADX WARN: Code duplicated, block: B:161:0x0313  */
    /* JADX WARN: Code duplicated, block: B:163:0x034b  */
    /* JADX WARN: Code duplicated, block: B:165:0x0355  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v10 le.y, still in use, count: 2, list:
          (r4v10 le.y) from 0x0305: IGET (r4v10 le.y) A[WRAPPED] (LINE:774) le.y.l int
          (r4v10 le.y) from 0x030b: PHI (r4 I:??) = (r4v7 le.y), (r4v10 le.y) binds: [B:157:0x030a, B:213:0x030b] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r18) {
        /*
            Method dump skipped, instruction units count: 1062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p750le.C20360e.handleMessage(android.os.Message):boolean");
    }
}

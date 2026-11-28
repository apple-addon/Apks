package p245le;

import F.C1094b;
import Ge.e;
import Ge.f;
import I3.C1283d;
import Ve.F;
import Ve.l;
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
import p206je.C5155b;
import p206je.C5158e;
import p283ne.A;
import p283ne.AbstractC5527b;
import p283ne.AbstractC5533h;
import p283ne.C5530e;
import p283ne.C5539n;
import p283ne.C5540o;
import p283ne.C5541p;
import p324pe.c;
import p384se.b;
import p423ue.a;

/* JADX INFO: renamed from: le.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5400e implements Handler.Callback {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final Status f64399M = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final Status f64400Q = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final Object f64401T = new Object();

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static C5400e f64402U;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final f f64403H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public volatile boolean f64404L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C5541p f64407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f64408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f64409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C5158e f64410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final A f64411g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f64405a = 10000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f64406b = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicInteger f64412h = new AtomicInteger(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicInteger f64413j = new AtomicInteger(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ConcurrentHashMap f64414k = new ConcurrentHashMap(5, 0.75f, 1);
    public C5413s l = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C1094b f64415x = new C1094b(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C1094b f64416y = new C1094b(null);

    public C5400e(Context context, Looper looper, C5158e c5158e) {
        this.f64404L = true;
        this.f64409e = context;
        f fVar = new f(looper, this);
        Looper.getMainLooper();
        this.f64403H = fVar;
        this.f64410f = c5158e;
        this.f64411g = new A(c5158e);
        PackageManager packageManager = context.getPackageManager();
        if (b.f75679d == null) {
            b.f75679d = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (b.f75679d.booleanValue()) {
            this.f64404L = false;
        }
        fVar.sendMessage(fVar.obtainMessage(6));
    }

    public static Status c(C5396a c5396a, C5155b c5155b) {
        String str = c5396a.f64383b.f62856b;
        String strValueOf = String.valueOf(c5155b);
        return new Status(17, C1283d.e(new StringBuilder(String.valueOf(str).length() + 63 + strValueOf.length()), "API: ", str, " is not available on this device. Connection failed with: ", strValueOf), c5155b.f61142c, c5155b);
    }

    public static C5400e d(Context context) {
        C5400e c5400e;
        HandlerThread handlerThread;
        synchronized (f64401T) {
            if (f64402U == null) {
                synchronized (AbstractC5533h.f66017a) {
                    try {
                        handlerThread = AbstractC5533h.f66019c;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            AbstractC5533h.f66019c = handlerThread2;
                            handlerThread2.start();
                            handlerThread = AbstractC5533h.f66019c;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                f64402U = new C5400e(context.getApplicationContext(), handlerThread.getLooper(), C5158e.f61153d);
            }
            c5400e = f64402U;
        }
        return c5400e;
    }

    public final C5419y a(p227ke.f fVar) {
        ConcurrentHashMap concurrentHashMap = this.f64414k;
        C5396a c5396a = fVar.f62872f;
        C5419y c5419y = (C5419y) concurrentHashMap.get(c5396a);
        if (c5419y == null) {
            c5419y = new C5419y(this, fVar);
            concurrentHashMap.put(c5396a, c5419y);
        }
        if (c5419y.f64460g.g()) {
            this.f64416y.add(c5396a);
        }
        c5419y.p();
        return c5419y;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    public final void b(l lVar, int i10, p227ke.f fVar) {
        F f10;
        C5400e c5400e;
        if (i10 != 0) {
            C5396a c5396a = fVar.f62872f;
            if (f()) {
                C5540o c5540o = C5539n.a().f66036a;
                boolean z10 = true;
                if (c5540o != null) {
                    if (c5540o.f66038b) {
                        C5419y c5419y = (C5419y) this.f64414k.get(c5396a);
                        if (c5419y != null) {
                            Object obj = c5419y.f64460g;
                            if (obj instanceof AbstractC5527b) {
                                AbstractC5527b abstractC5527b = (AbstractC5527b) obj;
                                if (abstractC5527b.f65947Z == null || abstractC5527b.b()) {
                                    z10 = c5540o.f66039c;
                                } else {
                                    C5530e c5530eA = F.a(c5419y, abstractC5527b, i10);
                                    if (c5530eA != null) {
                                        c5419y.f64469q++;
                                        z10 = c5530eA.f65988c;
                                    }
                                }
                            }
                        } else {
                            z10 = c5540o.f66039c;
                        }
                    }
                    f10 = null;
                    c5400e = this;
                }
                c5400e = this;
                f10 = new F(c5400e, i10, c5396a, z10 ? System.currentTimeMillis() : 0L, z10 ? SystemClock.elapsedRealtime() : 0L);
            } else {
                f10 = null;
                c5400e = this;
            }
            if (f10 != null) {
                F f11 = lVar.f24187a;
                final f fVar2 = c5400e.f64403H;
                Objects.requireNonNull(fVar2);
                f11.c(new Executor() { // from class: le.C
                    @Override // java.util.concurrent.Executor
                    public final /* synthetic */ void execute(Runnable runnable) {
                        fVar2.post(runnable);
                    }
                }, f10);
            }
        }
    }

    public final void e(C5413s c5413s) {
        synchronized (f64401T) {
            try {
                if (this.l != c5413s) {
                    this.l = c5413s;
                    this.f64415x.clear();
                }
                this.f64415x.addAll(c5413s.f64453f);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean f() {
        int i10;
        if (this.f64406b) {
            return false;
        }
        C5540o c5540o = C5539n.a().f66036a;
        if (c5540o != null && !c5540o.f66038b) {
            return false;
        }
        SparseIntArray sparseIntArray = this.f64411g.f65897a;
        synchronized (sparseIntArray) {
            i10 = sparseIntArray.get(203400000, -1);
        }
        return i10 == -1 || i10 == 0;
    }

    public final boolean g(C5155b c5155b, int i10) {
        C5158e c5158e = this.f64410f;
        c5158e.getClass();
        Context context = this.f64409e;
        if (!a.i(context)) {
            int i11 = c5155b.f61141b;
            PendingIntent activity = c5155b.f61142c;
            if (!((i11 == 0 || activity == null) ? false : true)) {
                activity = null;
                Intent intentA = c5158e.a(i11, context, null);
                if (intentA != null) {
                    activity = PendingIntent.getActivity(context, 0, intentA, 201326592);
                }
            }
            if (activity != null) {
                int i12 = GoogleApiActivity.f52818b;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", activity);
                intent.putExtra("failing_client_id", i10);
                intent.putExtra("notify_manager", true);
                c5158e.f(context, i11, PendingIntent.getActivity(context, 0, intent, e.f5401a | 134217728));
                return true;
            }
        }
        return false;
    }

    public final void h(C5155b c5155b, int i10) {
        if (g(c5155b, i10)) {
            return;
        }
        f fVar = this.f64403H;
        fVar.sendMessage(fVar.obtainMessage(5, i10, 0, c5155b));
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
        throw new UnsupportedOperationException("Method not decompiled: p245le.C5400e.handleMessage(android.os.Message):boolean");
    }
}

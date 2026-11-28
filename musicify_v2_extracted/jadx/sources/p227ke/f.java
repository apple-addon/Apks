package p227ke;

import Ee.g;
import Ei.k0;
import F.C1094b;
import Ve.F;
import Ve.l;
import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.H;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.GoogleApiActivity;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Collections;
import java.util.WeakHashMap;
import ke.a.d;
import p206je.C5158e;
import p245le.C5396a;
import p245le.C5400e;
import p245le.C5403h;
import p245le.C5408m;
import p245le.C5413s;
import p245le.D;
import p245le.I;
import p245le.InterfaceC5402g;
import p245le.J;
import p245le.K;
import p245le.L;
import p245le.P;
import p245le.V;
import p245le.W;
import p245le.X;
import p245le.g0;
import p245le.i0;
import p283ne.C5529d;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f<O extends ke.a.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f62867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f62868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f62869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p227ke.a f62870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ke.a.d f62871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C5396a f62872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Looper f62873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f62874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final D f62875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k0 f62876j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C5400e f62877k;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f62878c = new a(new k0(9), Looper.getMainLooper());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k0 f62879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Looper f62880b;

        public a(k0 k0Var, Looper looper) {
            this.f62879a = k0Var;
            this.f62880b = looper;
        }
    }

    public f() {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0098  */
    /* JADX WARN: Code duplicated, block: B:23:0x009e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:49:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public f(Context context, Activity activity, p227ke.a aVar, ke.a.d dVar, a aVar2) {
        g0 g0Var;
        InterfaceC5402g interfaceC5402g;
        i0 i0Var;
        i0 i0Var2;
        boolean zIsRemoving;
        C5538m.i(context, "Null context is not permitted.");
        C5538m.i(aVar, "Api must not be null.");
        C5538m.i(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        C5538m.i(applicationContext, "The provided context did not have an application context.");
        this.f62867a = applicationContext;
        int i10 = Build.VERSION.SDK_INT;
        String attributionTag = context.getAttributionTag();
        this.f62868b = attributionTag;
        this.f62869c = i10 >= 31 ? new g(context.getAttributionSource()) : null;
        this.f62870d = aVar;
        this.f62871e = dVar;
        this.f62873g = aVar2.f62880b;
        C5396a c5396a = new C5396a(aVar, dVar, attributionTag);
        this.f62872f = c5396a;
        this.f62875i = new D(this);
        C5400e c5400eD = C5400e.d(applicationContext);
        this.f62877k = c5400eD;
        this.f62874h = c5400eD.f64412h.getAndIncrement();
        this.f62876j = aVar2.f62879a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            if (activity instanceof ActivityC2871t) {
                ActivityC2871t activityC2871t = (ActivityC2871t) activity;
                WeakHashMap weakHashMap = i0.f64431b;
                H hM = activityC2871t.M();
                WeakHashMap weakHashMap2 = i0.f64431b;
                WeakReference weakReference = (WeakReference) weakHashMap2.get(activityC2871t);
                if (weakReference != null) {
                    i0 i0Var3 = (i0) weakReference.get();
                    interfaceC5402g = i0Var3;
                    if (i0Var3 == null) {
                        try {
                            i0Var = (i0) hM.E("SLifecycleFragmentImpl");
                            if (i0Var != null) {
                                zIsRemoving = i0Var.isRemoving();
                                i0Var2 = i0Var;
                                if (zIsRemoving) {
                                    i0 i0Var4 = new i0();
                                    C2853a c2853a = new C2853a(hM);
                                    c2853a.d(0, i0Var4, "SLifecycleFragmentImpl", 1);
                                    c2853a.h(true);
                                    i0Var2 = i0Var4;
                                }
                            } else {
                                i0 i0Var5 = new i0();
                                C2853a c2853a2 = new C2853a(hM);
                                c2853a2.d(0, i0Var5, "SLifecycleFragmentImpl", 1);
                                c2853a2.h(true);
                                i0Var2 = i0Var5;
                            }
                            weakHashMap2.put(activityC2871t, new WeakReference(i0Var2));
                            interfaceC5402g = i0Var2;
                        } catch (ClassCastException e10) {
                            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e10);
                        }
                    }
                } else {
                    i0Var = (i0) hM.E("SLifecycleFragmentImpl");
                    if (i0Var != null) {
                        zIsRemoving = i0Var.isRemoving();
                        i0Var2 = i0Var;
                        if (zIsRemoving) {
                            i0 i0Var6 = new i0();
                            C2853a c2853a3 = new C2853a(hM);
                            c2853a3.d(0, i0Var6, "SLifecycleFragmentImpl", 1);
                            c2853a3.h(true);
                            i0Var2 = i0Var6;
                        }
                    } else {
                        i0 i0Var7 = new i0();
                        C2853a c2853a4 = new C2853a(hM);
                        c2853a4.d(0, i0Var7, "SLifecycleFragmentImpl", 1);
                        c2853a4.h(true);
                        i0Var2 = i0Var7;
                    }
                    weakHashMap2.put(activityC2871t, new WeakReference(i0Var2));
                    interfaceC5402g = i0Var2;
                }
            } else {
                WeakHashMap weakHashMap3 = g0.f64421b;
                WeakReference weakReference2 = (WeakReference) weakHashMap3.get(activity);
                if (weakReference2 != null) {
                    g0 g0Var2 = (g0) weakReference2.get();
                    interfaceC5402g = g0Var2;
                    if (g0Var2 == null) {
                        try {
                            g0Var = (g0) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                            if (g0Var != null || g0Var.isRemoving()) {
                                g0Var = new g0();
                                activity.getFragmentManager().beginTransaction().add(g0Var, "LifecycleFragmentImpl").commitAllowingStateLoss();
                            }
                            g0 g0Var3 = g0Var;
                            weakHashMap3.put(activity, new WeakReference(g0Var3));
                            interfaceC5402g = g0Var3;
                        } catch (ClassCastException e11) {
                            throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e11);
                        }
                    }
                } else {
                    g0Var = (g0) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                    if (g0Var != null) {
                        g0Var = new g0();
                        activity.getFragmentManager().beginTransaction().add(g0Var, "LifecycleFragmentImpl").commitAllowingStateLoss();
                    } else {
                        g0Var = new g0();
                        activity.getFragmentManager().beginTransaction().add(g0Var, "LifecycleFragmentImpl").commitAllowingStateLoss();
                    }
                    g0 g0Var4 = g0Var;
                    weakHashMap3.put(activity, new WeakReference(g0Var4));
                    interfaceC5402g = g0Var4;
                }
            }
            C5413s c5413s = (C5413s) interfaceC5402g.D();
            c5413s = c5413s == null ? new C5413s(interfaceC5402g, c5400eD, C5158e.f61153d) : c5413s;
            c5413s.f64453f.add(c5396a);
            c5400eD.e(c5413s);
        }
        Ge.f fVar = c5400eD.f64403H;
        fVar.sendMessage(fVar.obtainMessage(7, this));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    public final C5529d.a a() {
        Account accountS;
        GoogleSignInAccount googleSignInAccountU;
        GoogleSignInAccount googleSignInAccountU2;
        C5529d.a aVar = new C5529d.a();
        ke.a.d dVar = this.f62871e;
        boolean z10 = dVar instanceof ke.a.d.b;
        if (z10 && (googleSignInAccountU2 = ((ke.a.d.b) dVar).u()) != null) {
            String str = googleSignInAccountU2.f52698c;
            if (str == null) {
                accountS = null;
            } else {
                accountS = new Account(str, "com.google");
            }
        } else if (dVar instanceof ke.a.d.InterfaceC0742a) {
            accountS = ((ke.a.d.InterfaceC0742a) dVar).S();
        } else {
            accountS = null;
        }
        aVar.f65975a = accountS;
        Collection collectionA0 = (!z10 || (googleSignInAccountU = ((ke.a.d.b) dVar).u()) == null) ? Collections.EMPTY_SET : googleSignInAccountU.a0();
        if (aVar.f65976b == null) {
            aVar.f65976b = new C1094b(null);
        }
        aVar.f65976b.addAll(collectionA0);
        Context context = this.f62867a;
        aVar.f65978d = context.getClass().getName();
        aVar.f65977c = context.getPackageName();
        return aVar;
    }

    public final F b(C5408m c5408m) {
        C5538m.i(c5408m.f64436a.f64433a.f64425c, "Listener has already been released.");
        L l = c5408m.f64437b;
        C5538m.i(l.f64450a, "Listener has already been released.");
        K k10 = c5408m.f64436a;
        C5400e c5400e = this.f62877k;
        c5400e.getClass();
        l lVar = new l();
        c5400e.b(lVar, k10.f64435c, this);
        I i10 = new I(new V(new J(k10, l), lVar), c5400e.f64413j.get(), this);
        Ge.f fVar = c5400e.f64403H;
        fVar.sendMessage(fVar.obtainMessage(8, i10));
        return lVar.f24187a;
    }

    public final F c(C5403h.a aVar, int i10) {
        C5400e c5400e = this.f62877k;
        c5400e.getClass();
        l lVar = new l();
        c5400e.b(lVar, i10, this);
        I i11 = new I(new X(aVar, lVar), c5400e.f64413j.get(), this);
        Ge.f fVar = c5400e.f64403H;
        fVar.sendMessage(fVar.obtainMessage(13, i11));
        return lVar.f24187a;
    }

    public final F d(int i10, P p8) {
        l lVar = new l();
        C5400e c5400e = this.f62877k;
        c5400e.getClass();
        c5400e.b(lVar, p8.f64445c, this);
        I i11 = new I(new W(i10, p8, lVar, this.f62876j), c5400e.f64413j.get(), this);
        Ge.f fVar = c5400e.f64403H;
        fVar.sendMessage(fVar.obtainMessage(4, i11));
        return lVar.f24187a;
    }
}

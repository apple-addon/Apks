package ke;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9008a;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.GoogleApiActivity;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Collections;
import java.util.WeakHashMap;
import je.C19515e;
import ke.C19920a.d;
import ne.C20838d;
import ne.C20856m;
import p102Ee.C1075g;
import p106Ei.C1151k0;
import p108F.C1201b;
import p144Ge.HandlerC1671f;
import p452Ve.C7190F;
import p452Ve.C7202l;
import p750le.C20330D;
import p750le.C20335I;
import p750le.C20336J;
import p750le.C20337K;
import p750le.C20338L;
import p750le.C20342P;
import p750le.C20347V;
import p750le.C20348W;
import p750le.C20349X;
import p750le.C20352a;
import p750le.C20360e;
import p750le.C20366h;
import p750le.C20369i0;
import p750le.C20373m;
import p750le.C20379s;
import p750le.FragmentC20365g0;
import p750le.InterfaceC20364g;

/* JADX INFO: renamed from: ke.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19925f<O extends C19920a.d> {

    /* JADX INFO: renamed from: a */
    public final Context f64483a;

    /* JADX INFO: renamed from: b */
    public final String f64484b;

    /* JADX INFO: renamed from: c */
    public final C1075g f64485c;

    /* JADX INFO: renamed from: d */
    public final C19920a f64486d;

    /* JADX INFO: renamed from: e */
    public final C19920a.d f64487e;

    /* JADX INFO: renamed from: f */
    public final C20352a f64488f;

    /* JADX INFO: renamed from: g */
    public final Looper f64489g;

    /* JADX INFO: renamed from: h */
    public final int f64490h;

    /* JADX INFO: renamed from: i */
    public final C20330D f64491i;

    /* JADX INFO: renamed from: j */
    public final C1151k0 f64492j;

    /* JADX INFO: renamed from: k */
    public final C20360e f64493k;

    /* JADX INFO: renamed from: ke.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: c */
        public static final a f64494c = new a(new C1151k0(9), Looper.getMainLooper());

        /* JADX INFO: renamed from: a */
        public final C1151k0 f64495a;

        /* JADX INFO: renamed from: b */
        public final Looper f64496b;

        public a(C1151k0 c1151k0, Looper looper) {
            this.f64495a = c1151k0;
            this.f64496b = looper;
        }
    }

    public AbstractC19925f() {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0098  */
    /* JADX WARN: Code duplicated, block: B:23:0x009e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:49:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public AbstractC19925f(Context context, Activity activity, C19920a c19920a, C19920a.d dVar, a aVar) {
        FragmentC20365g0 fragmentC20365g0;
        InterfaceC20364g interfaceC20364g;
        C20369i0 c20369i0;
        C20369i0 c20369i1;
        boolean zIsRemoving;
        C20856m.m27428i(context, "Null context is not permitted.");
        C20856m.m27428i(c19920a, "Api must not be null.");
        C20856m.m27428i(aVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        C20856m.m27428i(applicationContext, "The provided context did not have an application context.");
        this.f64483a = applicationContext;
        int i10 = Build.VERSION.SDK_INT;
        String attributionTag = context.getAttributionTag();
        this.f64484b = attributionTag;
        this.f64485c = i10 >= 31 ? new C1075g(context.getAttributionSource()) : null;
        this.f64486d = c19920a;
        this.f64487e = dVar;
        this.f64489g = aVar.f64496b;
        C20352a c20352a = new C20352a(c19920a, dVar, attributionTag);
        this.f64488f = c20352a;
        this.f64491i = new C20330D(this);
        C20360e c20360eM26823d = C20360e.m26823d(applicationContext);
        this.f64493k = c20360eM26823d;
        this.f64490h = c20360eM26823d.f66055h.getAndIncrement();
        this.f64492j = aVar.f64495a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            if (activity instanceof ActivityC9033t) {
                ActivityC9033t activityC9033t = (ActivityC9033t) activity;
                WeakHashMap weakHashMap = C20369i0.f66075b;
                C8990H c8990hM12337M = activityC9033t.m12337M();
                WeakHashMap weakHashMap2 = C20369i0.f66075b;
                WeakReference weakReference = (WeakReference) weakHashMap2.get(activityC9033t);
                if (weakReference != null) {
                    C20369i0 c20369i2 = (C20369i0) weakReference.get();
                    interfaceC20364g = c20369i2;
                    if (c20369i2 == null) {
                        try {
                            c20369i0 = (C20369i0) c8990hM12337M.m12158E("SLifecycleFragmentImpl");
                            if (c20369i0 != null) {
                                zIsRemoving = c20369i0.isRemoving();
                                c20369i1 = c20369i0;
                                if (zIsRemoving) {
                                    C20369i0 c20369i3 = new C20369i0();
                                    C9008a c9008a = new C9008a(c8990hM12337M);
                                    c9008a.mo12268d(0, c20369i3, "SLifecycleFragmentImpl", 1);
                                    c9008a.m12297h(true);
                                    c20369i1 = c20369i3;
                                }
                            } else {
                                C20369i0 c20369i4 = new C20369i0();
                                C9008a c9008a2 = new C9008a(c8990hM12337M);
                                c9008a2.mo12268d(0, c20369i4, "SLifecycleFragmentImpl", 1);
                                c9008a2.m12297h(true);
                                c20369i1 = c20369i4;
                            }
                            weakHashMap2.put(activityC9033t, new WeakReference(c20369i1));
                            interfaceC20364g = c20369i1;
                        } catch (ClassCastException e10) {
                            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e10);
                        }
                    }
                } else {
                    c20369i0 = (C20369i0) c8990hM12337M.m12158E("SLifecycleFragmentImpl");
                    if (c20369i0 != null) {
                        zIsRemoving = c20369i0.isRemoving();
                        c20369i1 = c20369i0;
                        if (zIsRemoving) {
                            C20369i0 c20369i5 = new C20369i0();
                            C9008a c9008a3 = new C9008a(c8990hM12337M);
                            c9008a3.mo12268d(0, c20369i5, "SLifecycleFragmentImpl", 1);
                            c9008a3.m12297h(true);
                            c20369i1 = c20369i5;
                        }
                    } else {
                        C20369i0 c20369i6 = new C20369i0();
                        C9008a c9008a4 = new C9008a(c8990hM12337M);
                        c9008a4.mo12268d(0, c20369i6, "SLifecycleFragmentImpl", 1);
                        c9008a4.m12297h(true);
                        c20369i1 = c20369i6;
                    }
                    weakHashMap2.put(activityC9033t, new WeakReference(c20369i1));
                    interfaceC20364g = c20369i1;
                }
            } else {
                WeakHashMap weakHashMap3 = FragmentC20365g0.f66065b;
                WeakReference weakReference2 = (WeakReference) weakHashMap3.get(activity);
                if (weakReference2 != null) {
                    FragmentC20365g0 fragmentC20365g1 = (FragmentC20365g0) weakReference2.get();
                    interfaceC20364g = fragmentC20365g1;
                    if (fragmentC20365g1 == null) {
                        try {
                            fragmentC20365g0 = (FragmentC20365g0) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                            if (fragmentC20365g0 != null || fragmentC20365g0.isRemoving()) {
                                fragmentC20365g0 = new FragmentC20365g0();
                                activity.getFragmentManager().beginTransaction().add(fragmentC20365g0, "LifecycleFragmentImpl").commitAllowingStateLoss();
                            }
                            FragmentC20365g0 fragmentC20365g2 = fragmentC20365g0;
                            weakHashMap3.put(activity, new WeakReference(fragmentC20365g2));
                            interfaceC20364g = fragmentC20365g2;
                        } catch (ClassCastException e11) {
                            throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e11);
                        }
                    }
                } else {
                    fragmentC20365g0 = (FragmentC20365g0) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                    if (fragmentC20365g0 != null) {
                        fragmentC20365g0 = new FragmentC20365g0();
                        activity.getFragmentManager().beginTransaction().add(fragmentC20365g0, "LifecycleFragmentImpl").commitAllowingStateLoss();
                    } else {
                        fragmentC20365g0 = new FragmentC20365g0();
                        activity.getFragmentManager().beginTransaction().add(fragmentC20365g0, "LifecycleFragmentImpl").commitAllowingStateLoss();
                    }
                    FragmentC20365g0 fragmentC20365g3 = fragmentC20365g0;
                    weakHashMap3.put(activity, new WeakReference(fragmentC20365g3));
                    interfaceC20364g = fragmentC20365g3;
                }
            }
            C20379s c20379s = (C20379s) interfaceC20364g.mo26834D();
            c20379s = c20379s == null ? new C20379s(interfaceC20364g, c20360eM26823d, C19515e.f62742d) : c20379s;
            c20379s.f66097f.add(c20352a);
            c20360eM26823d.m26826e(c20379s);
        }
        HandlerC1671f handlerC1671f = c20360eM26823d.f66046H;
        handlerC1671f.sendMessage(handlerC1671f.obtainMessage(7, this));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    /* JADX INFO: renamed from: a */
    public final C20838d.a m26401a() {
        Account accountM26387S;
        GoogleSignInAccount googleSignInAccountM26388u;
        GoogleSignInAccount googleSignInAccountM26388u2;
        C20838d.a aVar = new C20838d.a();
        C19920a.d dVar = this.f64487e;
        boolean z10 = dVar instanceof C19920a.d.b;
        if (z10 && (googleSignInAccountM26388u2 = ((C19920a.d.b) dVar).m26388u()) != null) {
            String str = googleSignInAccountM26388u2.f54128c;
            if (str == null) {
                accountM26387S = null;
            } else {
                accountM26387S = new Account(str, "com.google");
            }
        } else if (dVar instanceof C19920a.d.a) {
            accountM26387S = ((C19920a.d.a) dVar).m26387S();
        } else {
            accountM26387S = null;
        }
        aVar.f67632a = accountM26387S;
        Collection collectionM20328a0 = (!z10 || (googleSignInAccountM26388u = ((C19920a.d.b) dVar).m26388u()) == null) ? Collections.EMPTY_SET : googleSignInAccountM26388u.m20328a0();
        if (aVar.f67633b == null) {
            aVar.f67633b = new C1201b(null);
        }
        aVar.f67633b.addAll(collectionM20328a0);
        Context context = this.f64483a;
        aVar.f67635d = context.getClass().getName();
        aVar.f67634c = context.getPackageName();
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public final C7190F m26402b(C20373m c20373m) {
        C20856m.m27428i(c20373m.f66080a.f66077a.f66069c, "Listener has already been released.");
        C20338L c20338l = c20373m.f66081b;
        C20856m.m27428i(c20338l.f66094a, "Listener has already been released.");
        C20337K c20337k = c20373m.f66080a;
        C20360e c20360e = this.f64493k;
        c20360e.getClass();
        C7202l c7202l = new C7202l();
        c20360e.m26825b(c7202l, c20337k.f66079c, this);
        C20335I c20335i = new C20335I(new C20347V(new C20336J(c20337k, c20338l), c7202l), c20360e.f66056j.get(), this);
        HandlerC1671f handlerC1671f = c20360e.f66046H;
        handlerC1671f.sendMessage(handlerC1671f.obtainMessage(8, c20335i));
        return c7202l.f24506a;
    }

    /* JADX INFO: renamed from: c */
    public final C7190F m26403c(C20366h.a aVar, int i10) {
        C20360e c20360e = this.f64493k;
        c20360e.getClass();
        C7202l c7202l = new C7202l();
        c20360e.m26825b(c7202l, i10, this);
        C20335I c20335i = new C20335I(new C20349X(aVar, c7202l), c20360e.f66056j.get(), this);
        HandlerC1671f handlerC1671f = c20360e.f66046H;
        handlerC1671f.sendMessage(handlerC1671f.obtainMessage(13, c20335i));
        return c7202l.f24506a;
    }

    /* JADX INFO: renamed from: d */
    public final C7190F m26404d(int i10, C20342P c20342p) {
        C7202l c7202l = new C7202l();
        C20360e c20360e = this.f64493k;
        c20360e.getClass();
        c20360e.m26825b(c7202l, c20342p.f66089c, this);
        C20335I c20335i = new C20335I(new C20348W(i10, c20342p, c7202l, this.f64492j), c20360e.f66056j.get(), this);
        HandlerC1671f handlerC1671f = c20360e.f66046H;
        handlerC1671f.sendMessage(handlerC1671f.obtainMessage(4, c20335i));
        return c7202l.f24506a;
    }
}

package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.g0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import p468x2.InterfaceC6764h;

/* JADX INFO: renamed from: androidx.fragment.app.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ActivityC2871t extends p089e.i implements p215k2.a {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ int f31143b0 = 0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f31146Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f31147Z;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final C2874w f31144W = new C2874w(new a());

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final androidx.lifecycle.D f31145X = new androidx.lifecycle.D(this);

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f31148a0 = true;

    /* JADX INFO: renamed from: androidx.fragment.app.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC2876y<ActivityC2871t> implements p235l2.b, p235l2.c, p215k2.r, p215k2.s, g0, p089e.C, p152h.i, p218k5.e, K, InterfaceC6764h {
        public a() {
            super(ActivityC2871t.this);
        }

        @Override // p215k2.s
        public final void D(E e10) {
            ActivityC2871t.this.D(e10);
        }

        @Override // p235l2.b
        public final void F(p448w2.a<Configuration> aVar) {
            ActivityC2871t.this.F(aVar);
        }

        @Override // p235l2.b
        public final void a(p448w2.a<Configuration> aVar) {
            ActivityC2871t.this.a(aVar);
        }

        @Override // androidx.fragment.app.K
        public final void b(G g10, ComponentCallbacksC2867o componentCallbacksC2867o) {
            ActivityC2871t.this.getClass();
        }

        @Override // androidx.fragment.app.AbstractC2873v
        public final View c(int i10) {
            return ActivityC2871t.this.findViewById(i10);
        }

        @Override // p215k2.s
        public final void d(E e10) {
            ActivityC2871t.this.d(e10);
        }

        @Override // p152h.i
        public final p152h.e e() {
            return ActivityC2871t.this.f57012j;
        }

        @Override // androidx.fragment.app.AbstractC2873v
        public final boolean f() {
            Window window = ActivityC2871t.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.fragment.app.AbstractC2876y
        public final void g(PrintWriter printWriter, String[] strArr) {
            ActivityC2871t.this.dump("  ", null, printWriter, strArr);
        }

        @Override // androidx.lifecycle.C
        public final AbstractC2922u getLifecycle() {
            return ActivityC2871t.this.f31145X;
        }

        @Override // p218k5.e
        public final p218k5.c getSavedStateRegistry() {
            return ActivityC2871t.this.f57007d.f61877b;
        }

        @Override // androidx.lifecycle.g0
        public final androidx.lifecycle.f0 getViewModelStore() {
            return ActivityC2871t.this.getViewModelStore();
        }

        @Override // p235l2.c
        public final void h(C c10) {
            ActivityC2871t.this.h(c10);
        }

        @Override // androidx.fragment.app.AbstractC2876y
        public final ActivityC2871t i() {
            return ActivityC2871t.this;
        }

        @Override // androidx.fragment.app.AbstractC2876y
        public final LayoutInflater j() {
            ActivityC2871t activityC2871t = ActivityC2871t.this;
            return activityC2871t.getLayoutInflater().cloneInContext(activityC2871t);
        }

        @Override // androidx.fragment.app.AbstractC2876y
        public final boolean k(String str) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
                return false;
            }
            ActivityC2871t activityC2871t = ActivityC2871t.this;
            if (i10 >= 32) {
                return activityC2871t.shouldShowRequestPermissionRationale(str);
            }
            if (i10 != 31) {
                return activityC2871t.shouldShowRequestPermissionRationale(str);
            }
            try {
                return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activityC2871t.getApplication().getPackageManager(), str)).booleanValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return activityC2871t.shouldShowRequestPermissionRationale(str);
            }
        }

        @Override // androidx.fragment.app.AbstractC2876y
        public final void l() {
            ActivityC2871t.this.invalidateOptionsMenu();
        }

        @Override // p089e.C
        public final p089e.y m0() {
            return ActivityC2871t.this.m0();
        }

        @Override // p468x2.InterfaceC6764h
        public final void n(G.c cVar) {
            ActivityC2871t.this.n(cVar);
        }

        @Override // p215k2.r
        public final void q(D d10) {
            ActivityC2871t.this.q(d10);
        }

        @Override // p215k2.r
        public final void s(D d10) {
            ActivityC2871t.this.s(d10);
        }

        @Override // p235l2.c
        public final void y(C c10) {
            ActivityC2871t.this.y(c10);
        }

        @Override // p468x2.InterfaceC6764h
        public final void z(G.c cVar) {
            ActivityC2871t.this.z(cVar);
        }
    }

    public ActivityC2871t() {
        this.f57007d.f61877b.c("android:support:lifecycle", new k5.c.b() { // from class: androidx.fragment.app.p
            @Override // k5.c.b
            public final Bundle a() {
                int i10 = ActivityC2871t.f31143b0;
                ActivityC2871t activityC2871t = this.f31137a;
                while (ActivityC2871t.N(activityC2871t.M(), AbstractC2922u.b.CREATED)) {
                }
                activityC2871t.f31145X.g(AbstractC2922u.a.ON_STOP);
                return new Bundle();
            }
        });
        int i10 = 0;
        F(new C2869q(this, i10));
        this.f57014x.add(new r(this, i10));
        J(new p131g.b() { // from class: androidx.fragment.app.s
            @Override // p131g.b
            public final void a(p089e.i iVar) {
                ActivityC2871t.a aVar = this.f31142a.f31144W.f31157a;
                aVar.f31162d.c(aVar, aVar, null);
            }
        });
    }

    public static boolean N(G g10, AbstractC2922u.b bVar) {
        boolean zN = false;
        for (ComponentCallbacksC2867o componentCallbacksC2867o : g10.f30883c.f()) {
            if (componentCallbacksC2867o != null) {
                if (componentCallbacksC2867o.getHost() != null) {
                    zN |= N(componentCallbacksC2867o.getChildFragmentManager(), bVar);
                }
                Z z10 = componentCallbacksC2867o.mViewLifecycleOwner;
                if (z10 != null) {
                    z10.b();
                    if (z10.f31025e.f31431d.a(AbstractC2922u.b.STARTED)) {
                        componentCallbacksC2867o.mViewLifecycleOwner.f31025e.i(bVar);
                        zN = true;
                    }
                }
                if (componentCallbacksC2867o.mLifecycleRegistry.f31431d.a(AbstractC2922u.b.STARTED)) {
                    componentCallbacksC2867o.mLifecycleRegistry.i(bVar);
                    zN = true;
                }
            }
        }
        return zN;
    }

    public final H M() {
        return this.f31144W.f31157a.f31162d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0038  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                    }
                    break;
                case 100470631:
                    if (str2.equals("--dump-dumpable")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 472614934:
                    if (str2.equals("--list-dumpables")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture")) {
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill")) {
                    }
                    break;
            }
            return;
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.f31146Y);
        printWriter.print(" mResumed=");
        printWriter.print(this.f31147Z);
        printWriter.print(" mStopped=");
        printWriter.print(this.f31148a0);
        if (getApplication() != null) {
            androidx.loader.app.a.a(this).b(str3, fileDescriptor, printWriter, strArr);
        }
        this.f31144W.f31157a.f31162d.v(str, fileDescriptor, printWriter, strArr);
    }

    @Override // p089e.i, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        this.f31144W.a();
        super.onActivityResult(i10, i11, intent);
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f31145X.g(AbstractC2922u.a.ON_CREATE);
        H h3 = this.f31144W.f31157a.f31162d;
        h3.f30872G = false;
        h3.f30873H = false;
        h3.f30879N.f30944f = false;
        h3.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = this.f31144W.f31157a.f31162d.f30886f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f31144W.f31157a.f31162d.l();
        this.f31145X.g(AbstractC2922u.a.ON_DESTROY);
    }

    @Override // p089e.i, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 6) {
            return this.f31144W.f31157a.f31162d.j(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f31147Z = false;
        this.f31144W.f31157a.f31162d.u(5);
        this.f31145X.g(AbstractC2922u.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f31145X.g(AbstractC2922u.a.ON_RESUME);
        H h3 = this.f31144W.f31157a.f31162d;
        h3.f30872G = false;
        h3.f30873H = false;
        h3.f30879N.f30944f = false;
        h3.u(7);
    }

    @Override // p089e.i, android.app.Activity
    public final void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        this.f31144W.a();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        C2874w c2874w = this.f31144W;
        c2874w.a();
        super.onResume();
        this.f31147Z = true;
        c2874w.f31157a.f31162d.y(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        C2874w c2874w = this.f31144W;
        c2874w.a();
        super.onStart();
        this.f31148a0 = false;
        boolean z10 = this.f31146Y;
        a aVar = c2874w.f31157a;
        if (!z10) {
            this.f31146Y = true;
            H h3 = aVar.f31162d;
            h3.f30872G = false;
            h3.f30873H = false;
            h3.f30879N.f30944f = false;
            h3.u(4);
        }
        aVar.f31162d.y(true);
        this.f31145X.g(AbstractC2922u.a.ON_START);
        H h10 = aVar.f31162d;
        h10.f30872G = false;
        h10.f30873H = false;
        h10.f30879N.f30944f = false;
        h10.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f31144W.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f31148a0 = true;
        while (N(M(), AbstractC2922u.b.CREATED)) {
        }
        H h3 = this.f31144W.f31157a.f31162d;
        h3.f30873H = true;
        h3.f30879N.f30944f = true;
        h3.u(4);
        this.f31145X.g(AbstractC2922u.a.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = this.f31144W.f31157a.f31162d.f30886f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }
}

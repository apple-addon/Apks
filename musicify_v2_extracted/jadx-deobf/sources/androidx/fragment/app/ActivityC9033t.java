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
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9134D;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.loader.app.AbstractC9194a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import p609e.ActivityC18198i;
import p609e.C18214y;
import p609e.InterfaceC18185C;
import p647g.InterfaceC18590b;
import p661h.AbstractC18836e;
import p661h.InterfaceC18840i;
import p725k2.InterfaceC19641a;
import p725k2.InterfaceC19658r;
import p725k2.InterfaceC19659s;
import p728k5.C19677c;
import p728k5.InterfaceC19679e;
import p742l2.InterfaceC20118b;
import p742l2.InterfaceC20119c;
import p922w2.InterfaceC24286a;
import p943x2.InterfaceC24886h;

/* JADX INFO: renamed from: androidx.fragment.app.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ActivityC9033t extends ActivityC18198i implements InterfaceC19641a {

    /* JADX INFO: renamed from: b0 */
    public static final /* synthetic */ int f31606b0 = 0;

    /* JADX INFO: renamed from: Y */
    public boolean f31609Y;

    /* JADX INFO: renamed from: Z */
    public boolean f31610Z;

    /* JADX INFO: renamed from: W */
    public final C9036w f31607W = new C9036w(new a());

    /* JADX INFO: renamed from: X */
    public final C9134D f31608X = new C9134D(this);

    /* JADX INFO: renamed from: a0 */
    public boolean f31611a0 = true;

    /* JADX INFO: renamed from: androidx.fragment.app.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC9038y<ActivityC9033t> implements InterfaceC20118b, InterfaceC20119c, InterfaceC19658r, InterfaceC19659s, InterfaceC9169g0, InterfaceC18185C, InterfaceC18840i, InterfaceC19679e, InterfaceC8993K, InterfaceC24886h {
        public a() {
            super(ActivityC9033t.this);
        }

        @Override // p725k2.InterfaceC19659s
        /* JADX INFO: renamed from: D */
        public final void mo12338D(C8987E c8987e) {
            ActivityC9033t.this.mo12338D(c8987e);
        }

        @Override // p742l2.InterfaceC20118b
        /* JADX INFO: renamed from: F */
        public final void mo12339F(InterfaceC24286a<Configuration> interfaceC24286a) {
            ActivityC9033t.this.mo12339F(interfaceC24286a);
        }

        @Override // p742l2.InterfaceC20118b
        /* JADX INFO: renamed from: a */
        public final void mo12340a(InterfaceC24286a<Configuration> interfaceC24286a) {
            ActivityC9033t.this.mo12340a(interfaceC24286a);
        }

        @Override // androidx.fragment.app.InterfaceC8993K
        /* JADX INFO: renamed from: b */
        public final void mo5670b(AbstractC8989G abstractC8989G, ComponentCallbacksC9028o componentCallbacksC9028o) {
            ActivityC9033t.this.getClass();
        }

        @Override // androidx.fragment.app.AbstractC9035v
        /* JADX INFO: renamed from: c */
        public final View mo12146c(int i10) {
            return ActivityC9033t.this.findViewById(i10);
        }

        @Override // p725k2.InterfaceC19659s
        /* JADX INFO: renamed from: d */
        public final void mo12341d(C8987E c8987e) {
            ActivityC9033t.this.mo12341d(c8987e);
        }

        @Override // p661h.InterfaceC18840i
        /* JADX INFO: renamed from: e */
        public final AbstractC18836e mo12342e() {
            return ActivityC9033t.this.f58524j;
        }

        @Override // androidx.fragment.app.AbstractC9035v
        /* JADX INFO: renamed from: f */
        public final boolean mo12147f() {
            Window window = ActivityC9033t.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.fragment.app.AbstractC9038y
        /* JADX INFO: renamed from: g */
        public final void mo12343g(PrintWriter printWriter, String[] strArr) {
            ActivityC9033t.this.dump("  ", null, printWriter, strArr);
        }

        @Override // androidx.lifecycle.InterfaceC9131C
        public final AbstractC9187u getLifecycle() {
            return ActivityC9033t.this.f31608X;
        }

        @Override // p728k5.InterfaceC19679e
        public final C19677c getSavedStateRegistry() {
            return ActivityC9033t.this.f58519d.f63481b;
        }

        @Override // androidx.lifecycle.InterfaceC9169g0
        public final C9167f0 getViewModelStore() {
            return ActivityC9033t.this.getViewModelStore();
        }

        @Override // p742l2.InterfaceC20119c
        /* JADX INFO: renamed from: h */
        public final void mo12344h(C8980C c8980c) {
            ActivityC9033t.this.mo12344h(c8980c);
        }

        @Override // androidx.fragment.app.AbstractC9038y
        /* JADX INFO: renamed from: i */
        public final ActivityC9033t mo12345i() {
            return ActivityC9033t.this;
        }

        @Override // androidx.fragment.app.AbstractC9038y
        /* JADX INFO: renamed from: j */
        public final LayoutInflater mo12346j() {
            ActivityC9033t activityC9033t = ActivityC9033t.this;
            return activityC9033t.getLayoutInflater().cloneInContext(activityC9033t);
        }

        @Override // androidx.fragment.app.AbstractC9038y
        /* JADX INFO: renamed from: k */
        public final boolean mo12347k(String str) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
                return false;
            }
            ActivityC9033t activityC9033t = ActivityC9033t.this;
            if (i10 >= 32) {
                return activityC9033t.shouldShowRequestPermissionRationale(str);
            }
            if (i10 != 31) {
                return activityC9033t.shouldShowRequestPermissionRationale(str);
            }
            try {
                return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activityC9033t.getApplication().getPackageManager(), str)).booleanValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return activityC9033t.shouldShowRequestPermissionRationale(str);
            }
        }

        @Override // androidx.fragment.app.AbstractC9038y
        /* JADX INFO: renamed from: l */
        public final void mo12348l() {
            ActivityC9033t.this.invalidateOptionsMenu();
        }

        @Override // p609e.InterfaceC18185C
        /* JADX INFO: renamed from: m0 */
        public final C18214y mo12349m0() {
            return ActivityC9033t.this.mo12349m0();
        }

        @Override // p943x2.InterfaceC24886h
        /* JADX INFO: renamed from: n */
        public final void mo11335n(AbstractC8989G.c cVar) {
            ActivityC9033t.this.mo11335n(cVar);
        }

        @Override // p725k2.InterfaceC19658r
        /* JADX INFO: renamed from: q */
        public final void mo12350q(C8981D c8981d) {
            ActivityC9033t.this.mo12350q(c8981d);
        }

        @Override // p725k2.InterfaceC19658r
        /* JADX INFO: renamed from: s */
        public final void mo12351s(C8981D c8981d) {
            ActivityC9033t.this.mo12351s(c8981d);
        }

        @Override // p742l2.InterfaceC20119c
        /* JADX INFO: renamed from: y */
        public final void mo12352y(C8980C c8980c) {
            ActivityC9033t.this.mo12352y(c8980c);
        }

        @Override // p943x2.InterfaceC24886h
        /* JADX INFO: renamed from: z */
        public final void mo11345z(AbstractC8989G.c cVar) {
            ActivityC9033t.this.mo11345z(cVar);
        }
    }

    public ActivityC9033t() {
        this.f58519d.f63481b.m26260c("android:support:lifecycle", new C19677c.b() { // from class: androidx.fragment.app.p
            @Override // p728k5.C19677c.b
            /* JADX INFO: renamed from: a */
            public final Bundle mo12148a() {
                int i10 = ActivityC9033t.f31606b0;
                ActivityC9033t activityC9033t = this.f31600a;
                while (ActivityC9033t.m12336N(activityC9033t.m12337M(), AbstractC9187u.b.CREATED)) {
                }
                activityC9033t.f31608X.m12775g(AbstractC9187u.a.ON_STOP);
                return new Bundle();
            }
        });
        int i10 = 0;
        mo12339F(new C9030q(this, i10));
        this.f58527x.add(new C9031r(this, i10));
        m24213J(new InterfaceC18590b() { // from class: androidx.fragment.app.s
            @Override // p647g.InterfaceC18590b
            /* JADX INFO: renamed from: a */
            public final void mo12335a(ActivityC18198i activityC18198i) {
                ActivityC9033t.a aVar = this.f31605a.f31607W.f31620a;
                aVar.f31625d.m12180c(aVar, aVar, null);
            }
        });
    }

    /* JADX INFO: renamed from: N */
    public static boolean m12336N(AbstractC8989G abstractC8989G, AbstractC9187u.b bVar) {
        boolean zM12336N = false;
        for (ComponentCallbacksC9028o componentCallbacksC9028o : abstractC8989G.f31340c.m12262f()) {
            if (componentCallbacksC9028o != null) {
                if (componentCallbacksC9028o.getHost() != null) {
                    zM12336N |= m12336N(componentCallbacksC9028o.getChildFragmentManager(), bVar);
                }
                C9007Z c9007z = componentCallbacksC9028o.mViewLifecycleOwner;
                if (c9007z != null) {
                    c9007z.m12295b();
                    if (c9007z.f31486e.f31896d.m12827a(AbstractC9187u.b.STARTED)) {
                        componentCallbacksC9028o.mViewLifecycleOwner.f31486e.m12777i(bVar);
                        zM12336N = true;
                    }
                }
                if (componentCallbacksC9028o.mLifecycleRegistry.f31896d.m12827a(AbstractC9187u.b.STARTED)) {
                    componentCallbacksC9028o.mLifecycleRegistry.m12777i(bVar);
                    zM12336N = true;
                }
            }
        }
        return zM12336N;
    }

    /* JADX INFO: renamed from: M */
    public final C8990H m12337M() {
        return this.f31607W.f31620a.f31625d;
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
        printWriter.print(this.f31609Y);
        printWriter.print(" mResumed=");
        printWriter.print(this.f31610Z);
        printWriter.print(" mStopped=");
        printWriter.print(this.f31611a0);
        if (getApplication() != null) {
            AbstractC9194a.m12829a(this).m12828b(str3, fileDescriptor, printWriter, strArr);
        }
        this.f31607W.f31620a.f31625d.m12210v(str, fileDescriptor, printWriter, strArr);
    }

    @Override // p609e.ActivityC18198i, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        this.f31607W.m12354a();
        super.onActivityResult(i10, i11, intent);
    }

    @Override // p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f31608X.m12775g(AbstractC9187u.a.ON_CREATE);
        C8990H c8990h = this.f31607W.f31620a.f31625d;
        c8990h.f31329G = false;
        c8990h.f31330H = false;
        c8990h.f31336N.f31403f = false;
        c8990h.m12209u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = this.f31607W.f31620a.f31625d.f31343f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f31607W.f31620a.f31625d.m12198l();
        this.f31608X.m12775g(AbstractC9187u.a.ON_DESTROY);
    }

    @Override // p609e.ActivityC18198i, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 6) {
            return this.f31607W.f31620a.f31625d.m12194j(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f31610Z = false;
        this.f31607W.f31620a.f31625d.m12209u(5);
        this.f31608X.m12775g(AbstractC9187u.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f31608X.m12775g(AbstractC9187u.a.ON_RESUME);
        C8990H c8990h = this.f31607W.f31620a.f31625d;
        c8990h.f31329G = false;
        c8990h.f31330H = false;
        c8990h.f31336N.f31403f = false;
        c8990h.m12209u(7);
    }

    @Override // p609e.ActivityC18198i, android.app.Activity
    public final void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        this.f31607W.m12354a();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        C9036w c9036w = this.f31607W;
        c9036w.m12354a();
        super.onResume();
        this.f31610Z = true;
        c9036w.f31620a.f31625d.m12213y(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        C9036w c9036w = this.f31607W;
        c9036w.m12354a();
        super.onStart();
        this.f31611a0 = false;
        boolean z10 = this.f31609Y;
        a aVar = c9036w.f31620a;
        if (!z10) {
            this.f31609Y = true;
            C8990H c8990h = aVar.f31625d;
            c8990h.f31329G = false;
            c8990h.f31330H = false;
            c8990h.f31336N.f31403f = false;
            c8990h.m12209u(4);
        }
        aVar.f31625d.m12213y(true);
        this.f31608X.m12775g(AbstractC9187u.a.ON_START);
        C8990H c8990h2 = aVar.f31625d;
        c8990h2.f31329G = false;
        c8990h2.f31330H = false;
        c8990h2.f31336N.f31403f = false;
        c8990h2.m12209u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f31607W.m12354a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f31611a0 = true;
        while (m12336N(m12337M(), AbstractC9187u.b.CREATED)) {
        }
        C8990H c8990h = this.f31607W.f31620a.f31625d;
        c8990h.f31330H = true;
        c8990h.f31336N.f31403f = true;
        c8990h.m12209u(4);
        this.f31608X.m12775g(AbstractC9187u.a.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = this.f31607W.f31620a.f31625d.f31343f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }
}

package p089e;

import Ei.N;
import I.C1273x0;
import Jc.a;
import W.K;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.lifecycle.D;
import kotlin.jvm.internal.l;
import p218k5.c;
import p218k5.d;
import p218k5.e;
import p256m5.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class m extends Dialog implements C, C, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public D f57033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f57034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f57035c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, int i10) {
        super(context, i10);
        l.g(context, "context");
        this.f57034b = new d(new b(this, new C1273x0(this, 9)));
        this.f57035c = new y(new R3.D(this, 2));
    }

    public static void a(m mVar) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l.g(view, "view");
        b();
        super.addContentView(view, layoutParams);
    }

    public final void b() {
        Window window = getWindow();
        l.d(window);
        View decorView = window.getDecorView();
        l.f(decorView, "window!!.decorView");
        a.e(decorView, this);
        Window window2 = getWindow();
        l.d(window2);
        View decorView2 = window2.getDecorView();
        l.f(decorView2, "window!!.decorView");
        N.h(decorView2, this);
        Window window3 = getWindow();
        l.d(window3);
        View decorView3 = window3.getDecorView();
        l.f(decorView3, "window!!.decorView");
        K.h(decorView3, this);
    }

    @Override // androidx.lifecycle.C
    public final AbstractC2922u getLifecycle() {
        D d10 = this.f57033a;
        if (d10 != null) {
            return d10;
        }
        D d11 = new D(this);
        this.f57033a = d11;
        return d11;
    }

    @Override // p218k5.e
    public final c getSavedStateRegistry() {
        return this.f57034b.f61877b;
    }

    @Override // p089e.C
    public final y m0() {
        return this.f57035c;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f57035c.d();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            l.f(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            y yVar = this.f57035c;
            yVar.f57050e = onBackInvokedDispatcher;
            yVar.e(yVar.f57052g);
        }
        this.f57034b.a(bundle);
        D d10 = this.f57033a;
        if (d10 == null) {
            d10 = new D(this);
            this.f57033a = d10;
        }
        d10.g(AbstractC2922u.a.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        l.f(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.f57034b.b(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        D d10 = this.f57033a;
        if (d10 == null) {
            d10 = new D(this);
            this.f57033a = d10;
        }
        d10.g(AbstractC2922u.a.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        D d10 = this.f57033a;
        if (d10 == null) {
            d10 = new D(this);
            this.f57033a = d10;
        }
        d10.g(AbstractC2922u.a.ON_DESTROY);
        this.f57033a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i10) {
        b();
        super.setContentView(i10);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        l.g(view, "view");
        b();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l.g(view, "view");
        b();
        super.setContentView(view, layoutParams);
    }
}

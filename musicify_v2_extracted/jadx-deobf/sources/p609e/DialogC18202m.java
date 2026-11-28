package p609e;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9134D;
import androidx.lifecycle.InterfaceC9131C;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1118N;
import p170I.C2162x0;
import p204Jc.C2859a;
import p360R3.RunnableC4960D;
import p457W.C7296K;
import p728k5.C19677c;
import p728k5.C19678d;
import p728k5.InterfaceC19679e;
import p761m5.C20577b;

/* JADX INFO: renamed from: e.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DialogC18202m extends Dialog implements InterfaceC9131C, InterfaceC18185C, InterfaceC19679e {

    /* JADX INFO: renamed from: a */
    public C9134D f58546a;

    /* JADX INFO: renamed from: b */
    public final C19678d f58547b;

    /* JADX INFO: renamed from: c */
    public final C18214y f58548c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC18202m(Context context, int i10) {
        super(context, i10);
        C19981l.m26525g(context, "context");
        this.f58547b = new C19678d(new C20577b(this, new C2162x0(this, 9)));
        this.f58548c = new C18214y(new RunnableC4960D(this, 2));
    }

    /* JADX INFO: renamed from: a */
    public static void m24219a(DialogC18202m dialogC18202m) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        C19981l.m26525g(view, "view");
        m24220b();
        super.addContentView(view, layoutParams);
    }

    /* JADX INFO: renamed from: b */
    public final void m24220b() {
        Window window = getWindow();
        C19981l.m26522d(window);
        View decorView = window.getDecorView();
        C19981l.m26524f(decorView, "window!!.decorView");
        C2859a.m4707e(decorView, this);
        Window window2 = getWindow();
        C19981l.m26522d(window2);
        View decorView2 = window2.getDecorView();
        C19981l.m26524f(decorView2, "window!!.decorView");
        C1118N.m1835h(decorView2, this);
        Window window3 = getWindow();
        C19981l.m26522d(window3);
        View decorView3 = window3.getDecorView();
        C19981l.m26524f(decorView3, "window!!.decorView");
        C7296K.m9765h(decorView3, this);
    }

    @Override // androidx.lifecycle.InterfaceC9131C
    public final AbstractC9187u getLifecycle() {
        C9134D c9134d = this.f58546a;
        if (c9134d != null) {
            return c9134d;
        }
        C9134D c9134d2 = new C9134D(this);
        this.f58546a = c9134d2;
        return c9134d2;
    }

    @Override // p728k5.InterfaceC19679e
    public final C19677c getSavedStateRegistry() {
        return this.f58547b.f63481b;
    }

    @Override // p609e.InterfaceC18185C
    /* JADX INFO: renamed from: m0 */
    public final C18214y mo12349m0() {
        return this.f58548c;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f58548c.m24234d();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            C19981l.m26524f(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            C18214y c18214y = this.f58548c;
            c18214y.f58563e = onBackInvokedDispatcher;
            c18214y.m24235e(c18214y.f58565g);
        }
        this.f58547b.m26262a(bundle);
        C9134D c9134d = this.f58546a;
        if (c9134d == null) {
            c9134d = new C9134D(this);
            this.f58546a = c9134d;
        }
        c9134d.m12775g(AbstractC9187u.a.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        C19981l.m26524f(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.f58547b.m26263b(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        C9134D c9134d = this.f58546a;
        if (c9134d == null) {
            c9134d = new C9134D(this);
            this.f58546a = c9134d;
        }
        c9134d.m12775g(AbstractC9187u.a.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        C9134D c9134d = this.f58546a;
        if (c9134d == null) {
            c9134d = new C9134D(this);
            this.f58546a = c9134d;
        }
        c9134d.m12775g(AbstractC9187u.a.ON_DESTROY);
        this.f58546a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i10) {
        m24220b();
        super.setContentView(i10);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        C19981l.m26525g(view, "view");
        m24220b();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        C19981l.m26525g(view, "view");
        m24220b();
        super.setContentView(view, layoutParams);
    }
}

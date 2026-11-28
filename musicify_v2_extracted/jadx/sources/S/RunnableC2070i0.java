package S;

import android.os.Build;
import android.view.View;
import java.util.List;
import p468x2.InterfaceC6773q;

/* JADX INFO: renamed from: S.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2070i0 extends x2.U.b implements Runnable, InterfaceC6773q, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w1 f18782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p468x2.V f18785e;

    public RunnableC2070i0(w1 w1Var) {
        super(!w1Var.f18886u ? 1 : 0);
        this.f18782b = w1Var;
    }

    @Override // x2.U.b
    public final void a(p468x2.U u9) {
        this.f18783c = false;
        this.f18784d = false;
        p468x2.V v9 = this.f18785e;
        if (u9.f82808a.f82812a.getDurationMillis() > 0 && v9 != null) {
            w1 w1Var = this.f18782b;
            w1Var.getClass();
            x2.V.k kVar = v9.f82818a;
            w1Var.f18885t.f(C1.a(kVar.g(8)));
            w1Var.f18884s.f(C1.a(kVar.g(8)));
            w1.b(w1Var, v9);
        }
        this.f18785e = null;
    }

    @Override // x2.U.b
    public final void b() {
        this.f18783c = true;
        this.f18784d = true;
    }

    @Override // x2.U.b
    public final p468x2.V c(p468x2.V v9, List<p468x2.U> list) {
        w1 w1Var = this.f18782b;
        w1.b(w1Var, v9);
        return w1Var.f18886u ? p468x2.V.f82817b : v9;
    }

    @Override // x2.U.b
    public final x2.U.a d(p468x2.U u9, x2.U.a aVar) {
        this.f18783c = false;
        return aVar;
    }

    @Override // p468x2.InterfaceC6773q
    public final p468x2.V f(View view, p468x2.V v9) {
        this.f18785e = v9;
        w1 w1Var = this.f18782b;
        w1Var.getClass();
        x2.V.k kVar = v9.f82818a;
        w1Var.f18884s.f(C1.a(kVar.g(8)));
        if (this.f18783c) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.f18784d) {
            w1Var.f18885t.f(C1.a(kVar.g(8)));
            w1.b(w1Var, v9);
        }
        return w1Var.f18886u ? p468x2.V.f82817b : v9;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f18783c) {
            this.f18783c = false;
            this.f18784d = false;
            p468x2.V v9 = this.f18785e;
            if (v9 != null) {
                w1 w1Var = this.f18782b;
                w1Var.getClass();
                w1Var.f18885t.f(C1.a(v9.f82818a.g(8)));
                w1.b(w1Var, v9);
                this.f18785e = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}

package p377S;

import android.os.Build;
import android.view.View;
import java.util.List;
import p943x2.C24876U;
import p943x2.C24877V;
import p943x2.InterfaceC24895q;

/* JADX INFO: renamed from: S.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC5597i0 extends C24876U.b implements Runnable, InterfaceC24895q, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b */
    public final C5640w1 f19023b;

    /* JADX INFO: renamed from: c */
    public boolean f19024c;

    /* JADX INFO: renamed from: d */
    public boolean f19025d;

    /* JADX INFO: renamed from: e */
    public C24877V f19026e;

    public RunnableC5597i0(C5640w1 c5640w1) {
        super(!c5640w1.f19128u ? 1 : 0);
        this.f19023b = c5640w1;
    }

    @Override // p943x2.C24876U.b
    /* JADX INFO: renamed from: a */
    public final void mo8220a(C24876U c24876u) {
        this.f19024c = false;
        this.f19025d = false;
        C24877V c24877v = this.f19026e;
        if (c24876u.f84656a.f84660a.getDurationMillis() > 0 && c24877v != null) {
            C5640w1 c5640w1 = this.f19023b;
            c5640w1.getClass();
            C24877V.k kVar = c24877v.f84666a;
            c5640w1.f19127t.m8233f(C5520C1.m8125a(kVar.mo30999g(8)));
            c5640w1.f19126s.m8233f(C5520C1.m8125a(kVar.mo30999g(8)));
            C5640w1.m8238b(c5640w1, c24877v);
        }
        this.f19026e = null;
    }

    @Override // p943x2.C24876U.b
    /* JADX INFO: renamed from: b */
    public final void mo8221b() {
        this.f19024c = true;
        this.f19025d = true;
    }

    @Override // p943x2.C24876U.b
    /* JADX INFO: renamed from: c */
    public final C24877V mo7167c(C24877V c24877v, List<C24876U> list) {
        C5640w1 c5640w1 = this.f19023b;
        C5640w1.m8238b(c5640w1, c24877v);
        return c5640w1.f19128u ? C24877V.f84665b : c24877v;
    }

    @Override // p943x2.C24876U.b
    /* JADX INFO: renamed from: d */
    public final C24876U.a mo7168d(C24876U c24876u, C24876U.a aVar) {
        this.f19024c = false;
        return aVar;
    }

    @Override // p943x2.InterfaceC24895q
    /* JADX INFO: renamed from: f */
    public final C24877V mo223f(View view, C24877V c24877v) {
        this.f19026e = c24877v;
        C5640w1 c5640w1 = this.f19023b;
        c5640w1.getClass();
        C24877V.k kVar = c24877v.f84666a;
        c5640w1.f19126s.m8233f(C5520C1.m8125a(kVar.mo30999g(8)));
        if (this.f19024c) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.f19025d) {
            c5640w1.f19127t.m8233f(C5520C1.m8125a(kVar.mo30999g(8)));
            C5640w1.m8238b(c5640w1, c24877v);
        }
        return c5640w1.f19128u ? C24877V.f84665b : c24877v;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f19024c) {
            this.f19024c = false;
            this.f19025d = false;
            C24877V c24877v = this.f19026e;
            if (c24877v != null) {
                C5640w1 c5640w1 = this.f19023b;
                c5640w1.getClass();
                c5640w1.f19127t.m8233f(C5520C1.m8125a(c24877v.f84666a.mo30999g(8)));
                C5640w1.m8238b(c5640w1, c24877v);
                this.f19026e = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}

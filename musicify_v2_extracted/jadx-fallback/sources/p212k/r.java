package p212k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class r extends p089e.m implements p212k.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p212k.h f61661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p212k.q f61662e;

    public r(android.content.Context r5, int r6) {
            r4 = this;
            r0 = 1
            r1 = 2130969065(0x7f0401e9, float:1.7546801E38)
            if (r6 != 0) goto L15
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r3 = r5.getTheme()
            r3.resolveAttribute(r1, r2, r0)
            int r2 = r2.resourceId
            goto L16
        L15:
            r2 = r6
        L16:
            r4.<init>(r5, r2)
            k.q r2 = new k.q
            r2.<init>(r4)
            r4.f61662e = r2
            k.f r4 = r4.c()
            if (r6 != 0) goto L34
            android.util.TypedValue r6 = new android.util.TypedValue
            r6.<init>()
            android.content.res.Resources$Theme r5 = r5.getTheme()
            r5.resolveAttribute(r1, r6, r0)
            int r6 = r6.resourceId
        L34:
            r5 = r4
            k.h r5 = (p212k.h) r5
            r5.f61613w0 = r6
            r4.j()
            return
    }

    @Override // p089e.m, android.app.Dialog
    public final void addContentView(android.view.View r1, android.view.ViewGroup.LayoutParams r2) {
            r0 = this;
            k.f r0 = r0.c()
            r0.c(r1, r2)
            return
    }

    public final p212k.f c() {
            r3 = this;
            k.h r0 = r3.f61661d
            if (r0 != 0) goto L15
            k.f$c r0 = p212k.f.f61551a
            k.h r0 = new k.h
            android.content.Context r1 = r3.getContext()
            android.view.Window r2 = r3.getWindow()
            r0.<init>(r1, r2, r3, r3)
            r3.f61661d = r0
        L15:
            k.h r3 = r3.f61661d
            return r3
    }

    public final void d() {
            r1 = this;
            android.view.Window r0 = r1.getWindow()
            android.view.View r0 = r0.getDecorView()
            Jc.a.e(r0, r1)
            android.view.Window r0 = r1.getWindow()
            android.view.View r0 = r0.getDecorView()
            W.K.h(r0, r1)
            android.view.Window r0 = r1.getWindow()
            android.view.View r0 = r0.getDecorView()
            Ei.N.h(r0, r1)
            return
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
            r0 = this;
            super.dismiss()
            k.f r0 = r0.c()
            r0.k()
            return
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(android.view.KeyEvent r2) {
            r1 = this;
            android.view.Window r0 = r1.getWindow()
            r0.getDecorView()
            k.q r1 = r1.f61662e
            if (r1 != 0) goto Ld
            r1 = 0
            return r1
        Ld:
            k.r r1 = r1.f61660a
            boolean r1 = super.dispatchKeyEvent(r2)
            return r1
    }

    @Override // android.app.Dialog
    public final <T extends android.view.View> T findViewById(int r1) {
            r0 = this;
            k.f r0 = r0.c()
            android.view.View r0 = r0.e(r1)
            return r0
    }

    @Override // p212k.e
    public final void g(p289o.b r1) {
            r0 = this;
            return
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
            r0 = this;
            k.f r0 = r0.c()
            r0.h()
            return
    }

    @Override // p089e.m, android.app.Dialog
    public void onCreate(android.os.Bundle r2) {
            r1 = this;
            k.f r0 = r1.c()
            r0.g()
            super.onCreate(r2)
            k.f r1 = r1.c()
            r1.j()
            return
    }

    @Override // p089e.m, android.app.Dialog
    public final void onStop() {
            r0 = this;
            super.onStop()
            k.f r0 = r0.c()
            r0.l()
            return
    }

    @Override // p212k.e
    public final void p(p289o.b r1) {
            r0 = this;
            return
    }

    @Override // p089e.m, android.app.Dialog
    public void setContentView(int r1) {
            r0 = this;
            r0.d()
            k.f r0 = r0.c()
            r0.o(r1)
            return
    }

    @Override // p089e.m, android.app.Dialog
    public void setContentView(android.view.View r1) {
            r0 = this;
            r0.d()
            k.f r0 = r0.c()
            r0.p(r1)
            return
    }

    @Override // p089e.m, android.app.Dialog
    public void setContentView(android.view.View r1, android.view.ViewGroup.LayoutParams r2) {
            r0 = this;
            r0.d()
            k.f r0 = r0.c()
            r0.q(r1, r2)
            return
    }

    @Override // android.app.Dialog
    public void setTitle(int r2) {
            r1 = this;
            super.setTitle(r2)
            k.f r0 = r1.c()
            android.content.Context r1 = r1.getContext()
            java.lang.String r1 = r1.getString(r2)
            r0.r(r1)
            return
    }

    @Override // android.app.Dialog
    public void setTitle(java.lang.CharSequence r1) {
            r0 = this;
            super.setTitle(r1)
            k.f r0 = r0.c()
            r0.r(r1)
            return
    }
}

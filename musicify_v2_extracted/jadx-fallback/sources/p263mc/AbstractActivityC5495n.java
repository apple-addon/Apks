package p263mc;

/* JADX INFO: renamed from: mc.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lmc/n;", "Lk/d;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractActivityC5495n extends p212k.d {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f65396d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.os.Bundle f65397e0;

    public AbstractActivityC5495n() {
            r1 = this;
            r1.<init>()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1.f65397e0 = r0
            return
    }

    public abstract androidx.fragment.app.ComponentCallbacksC2867o S();

    public abstract java.lang.String T();

    @Override // androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r11) {
            r10 = this;
            super.onCreate(r11)
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r10.setResult(r0)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 0
            r4 = 31
            if (r2 < r4) goto Lde
            int[] r5 = p246lf.a.f64473a
            if (r2 >= r4) goto L18
            goto Lde
        L18:
            int r4 = p352r2.a.f74663a
            r4 = 33
            if (r2 >= r4) goto Lac
            r4 = 32
            if (r2 < r4) goto L84
            java.lang.String r2 = android.os.Build.VERSION.CODENAME
            java.lang.String r4 = "CODENAME"
            kotlin.jvm.internal.l.f(r2, r4)
            java.lang.String r4 = "REL"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L32
            goto L84
        L32:
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r5 = r2.toUpperCase(r4)
            java.lang.String r6 = "this as java.lang.String).toUpperCase(Locale.ROOT)"
            kotlin.jvm.internal.l.f(r5, r6)
            java.lang.String r7 = "BAKLAVA"
            boolean r5 = r5.equals(r7)
            if (r5 == 0) goto L47
            r5 = r1
            goto L48
        L47:
            r5 = r3
        L48:
            java.lang.String r8 = "Tiramisu"
            java.lang.String r9 = r8.toUpperCase(r4)
            kotlin.jvm.internal.l.f(r9, r6)
            boolean r7 = r9.equals(r7)
            if (r7 == 0) goto L58
            goto L59
        L58:
            r1 = r3
        L59:
            if (r5 == 0) goto L68
            if (r1 == 0) goto L68
            int r2 = r5.intValue()
            int r1 = r1.intValue()
            if (r2 < r1) goto L84
            goto Lac
        L68:
            if (r5 != 0) goto L81
            if (r1 != 0) goto L81
            java.lang.String r1 = r2.toUpperCase(r4)
            kotlin.jvm.internal.l.f(r1, r6)
            java.lang.String r2 = r8.toUpperCase(r4)
            kotlin.jvm.internal.l.f(r2, r6)
            int r1 = r1.compareTo(r2)
            if (r1 < 0) goto L84
            goto Lac
        L81:
            if (r5 == 0) goto L84
            goto Lac
        L84:
            java.lang.String r1 = android.os.Build.MANUFACTURER
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toLowerCase(r2)
            java.util.Map<java.lang.String, lf.a$c> r4 = p246lf.a.f64474b
            java.lang.Object r1 = r4.get(r1)
            lf.a$c r1 = (lf.a.c) r1
            if (r1 != 0) goto La4
            java.lang.String r1 = android.os.Build.BRAND
            java.lang.String r1 = r1.toLowerCase(r2)
            java.util.Map<java.lang.String, lf.a$c> r2 = p246lf.a.f64475c
            java.lang.Object r1 = r2.get(r1)
            lf.a$c r1 = (lf.a.c) r1
        La4:
            if (r1 == 0) goto Lde
            boolean r1 = r1.a()
            if (r1 == 0) goto Lde
        Lac:
            int[] r1 = p246lf.a.f64473a
            android.content.res.TypedArray r1 = r10.obtainStyledAttributes(r1)
            int r2 = r1.getResourceId(r0, r0)
            r1.recycle()
            android.content.res.Resources$Theme r1 = r10.getTheme()
            r4 = 1
            r1.applyStyle(r2, r4)
            android.view.Window r1 = r10.getWindow()
            if (r1 == 0) goto Ld8
            android.view.View r1 = r1.peekDecorView()
            if (r1 == 0) goto Ld8
            android.content.Context r1 = r1.getContext()
            if (r1 == 0) goto Ld8
            android.content.res.Resources$Theme r1 = r1.getTheme()
            goto Ld9
        Ld8:
            r1 = r3
        Ld9:
            if (r1 == 0) goto Lde
            r1.applyStyle(r2, r4)
        Lde:
            android.content.Intent r1 = r10.getIntent()
            java.lang.String r2 = "appWidgetId"
            if (r1 == 0) goto Lf1
            android.os.Bundle r1 = r1.getExtras()
            if (r1 == 0) goto Lf1
            int r1 = r1.getInt(r2)
            goto Lf2
        Lf1:
            r1 = r0
        Lf2:
            r10.f65396d0 = r1
            if (r1 != 0) goto Lfd
            r10.setResult(r0)
            r10.finish()
            return
        Lfd:
            r1 = 2131558441(0x7f0d0029, float:1.8742198E38)
            r10.setContentView(r1)
            int r1 = r10.f65396d0
            android.os.Bundle r4 = r10.f65397e0
            r4.putInt(r2, r1)
            java.lang.String r1 = r10.T()
            java.lang.String r2 = "toolbar-title"
            r4.putString(r2, r1)
            if (r11 != 0) goto L13b
            androidx.fragment.app.o r11 = r10.S()
            r11.setArguments(r4)
            androidx.fragment.app.H r1 = r10.M()
            boolean r1 = r1.Q()
            if (r1 != 0) goto L13b
            androidx.fragment.app.H r10 = r10.M()
            r10.getClass()
            androidx.fragment.app.a r1 = new androidx.fragment.app.a
            r1.<init>(r10)
            r10 = 2131362017(0x7f0a00e1, float:1.8343803E38)
            r1.e(r10, r11, r3)
            r1.h(r0)
        L13b:
            return
    }

    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStart() {
            r2 = this;
            super.onStart()
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r2 = p202ja.h1.f60832g
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.set(r0)
            ja.E0 r2 = p202ja.h1.c()
            O2.e$a<java.lang.Boolean> r1 = p202ja.h1.f60830e
            r2.h(r1, r0)
            return
    }
}

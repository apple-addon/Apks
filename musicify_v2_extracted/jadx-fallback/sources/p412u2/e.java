package p412u2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.common.MainActivity f76405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p412u2.f f76406b;

    public e(com.apple.android.music.common.MainActivity r1) {
            r0 = this;
            r0.<init>()
            r0.f76405a = r1
            F9.i r1 = new F9.i
            r1.<init>()
            r0.f76406b = r1
            return
    }

    public void a() {
            r5 = this;
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            com.apple.android.music.common.MainActivity r1 = r5.f76405a
            android.content.res.Resources$Theme r2 = r1.getTheme()
            r3 = 2130970184(0x7f040648, float:1.754907E38)
            r4 = 1
            r2.resolveAttribute(r3, r0, r4)
            r3 = 2130970182(0x7f040646, float:1.7549067E38)
            boolean r3 = r2.resolveAttribute(r3, r0, r4)
            if (r3 == 0) goto L20
            int r3 = r0.resourceId
            Bj.a.f(r1, r3)
        L20:
            r1 = 2130969875(0x7f040513, float:1.7548444E38)
            r2.resolveAttribute(r1, r0, r4)
            r5.c(r2, r0)
            return
    }

    public void b(J4.C1420k0 r3) {
            r2 = this;
            r2.f76406b = r3
            com.apple.android.music.common.MainActivity r3 = r2.f76405a
            r0 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r3 = r3.findViewById(r0)
            android.view.ViewTreeObserver r0 = r3.getViewTreeObserver()
            u2.a r1 = new u2.a
            r1.<init>(r2, r3)
            r0.addOnPreDrawListener(r1)
            return
    }

    public final void c(android.content.res.Resources.Theme r3, android.util.TypedValue r4) {
            r2 = this;
            r0 = 2130969723(0x7f04047b, float:1.7548136E38)
            r1 = 1
            boolean r3 = r3.resolveAttribute(r0, r4, r1)
            if (r3 == 0) goto L13
            int r3 = r4.resourceId
            if (r3 == 0) goto L13
            com.apple.android.music.common.MainActivity r2 = r2.f76405a
            r2.setTheme(r3)
        L13:
            return
    }
}

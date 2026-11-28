package p089e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {
    static {
            r0 = 230(0xe6, float:3.22E-43)
            r1 = 255(0xff, float:3.57E-43)
            android.graphics.Color.argb(r0, r1, r1, r1)
            r0 = 128(0x80, float:1.8E-43)
            r1 = 27
            android.graphics.Color.argb(r0, r1, r1, r1)
            return
    }

    public static final void a(p212k.d r8, p089e.G r9, p089e.G r10) {
            android.view.Window r0 = r8.getWindow()
            android.view.View r5 = r0.getDecorView()
            java.lang.String r0 = "window.decorView"
            kotlin.jvm.internal.l.f(r5, r0)
            android.content.res.Resources r0 = r5.getResources()
            java.lang.String r1 = "view.resources"
            kotlin.jvm.internal.l.f(r0, r1)
            oi.l<android.content.res.Resources, java.lang.Boolean> r2 = r9.f56987d
            java.lang.Object r0 = r2.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            android.content.res.Resources r0 = r5.getResources()
            kotlin.jvm.internal.l.f(r0, r1)
            oi.l<android.content.res.Resources, java.lang.Boolean> r1 = r10.f56987d
            java.lang.Object r0 = r1.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r7 = r0.booleanValue()
            e.r r1 = new e.r
            r1.<init>()
            android.view.Window r4 = r8.getWindow()
            java.lang.String r0 = "window"
            kotlin.jvm.internal.l.f(r4, r0)
            r2 = r9
            r3 = r10
            r1.b(r2, r3, r4, r5, r6, r7)
            android.view.Window r8 = r8.getWindow()
            kotlin.jvm.internal.l.f(r8, r0)
            r1.a(r8)
            return
    }

    public static void b(com.apple.android.music.common.MainActivity r3, p089e.G r4) {
            e.D r0 = p089e.D.f56981a
            java.lang.String r1 = "detectDarkMode"
            kotlin.jvm.internal.l.g(r0, r1)
            e.G r1 = new e.G
            r2 = 0
            r1.<init>(r2, r2, r2, r0)
            a(r3, r1, r4)
            return
    }
}

package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Zg.x f28575a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ck.q0 f28576b = null;

    static {
            Zg.x r0 = new Zg.x
            r0.<init>()
            Zg.x.f28575a = r0
            Kg.d r0 = new Kg.d
            r0.<init>()
            Zg.g r1 = Zg.C2815g.f28507a
            java.lang.Class<Zg.w> r2 = Zg.w.class
            r0.a(r2, r1)
            Zg.h r1 = Zg.C2816h.f28511a
            java.lang.Class<Zg.D> r2 = Zg.D.class
            r0.a(r2, r1)
            Zg.e r1 = Zg.C2813e.f28498a
            java.lang.Class<Zg.j> r2 = Zg.C2818j.class
            r0.a(r2, r1)
            Zg.d r1 = Zg.C2812d.f28491a
            java.lang.Class<Zg.b> r2 = Zg.C2810b.class
            r0.a(r2, r1)
            Zg.c r1 = Zg.C2811c.f28484a
            java.lang.Class<Zg.a> r2 = Zg.C2809a.class
            r0.a(r2, r1)
            Zg.f r1 = Zg.C2814f.f28502a
            java.lang.Class<Zg.q> r2 = Zg.q.class
            r0.a(r2, r1)
            r1 = 1
            r0.f11017d = r1
            Ck.q0 r1 = new Ck.q0
            r1.<init>(r0)
            Zg.x.f28576b = r1
            return
    }

    public static Zg.C2810b a(p229kg.f r13) {
            r13.a()
            java.lang.String r0 = "firebaseApp.applicationContext"
            android.content.Context r1 = r13.f62893a
            kotlin.jvm.internal.l.f(r1, r0)
            java.lang.String r3 = r1.getPackageName()
            android.content.pm.PackageManager r0 = r1.getPackageManager()
            r2 = 0
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r3, r2)
            long r4 = r0.getLongVersionCode()
            java.lang.String r5 = java.lang.String.valueOf(r4)
            Zg.b r8 = new Zg.b
            r13.a()
            kg.g r4 = r13.f62895c
            java.lang.String r9 = r4.f62907b
            java.lang.String r4 = "firebaseApp.options.applicationId"
            kotlin.jvm.internal.l.f(r9, r4)
            java.lang.String r4 = android.os.Build.MODEL
            java.lang.String r6 = "MODEL"
            kotlin.jvm.internal.l.f(r4, r6)
            java.lang.String r4 = android.os.Build.VERSION.RELEASE
            java.lang.String r6 = "RELEASE"
            kotlin.jvm.internal.l.f(r4, r6)
            Zg.p r10 = Zg.p.LOG_ENVIRONMENT_PROD
            r4 = r2
            Zg.a r2 = new Zg.a
            java.lang.String r6 = "packageName"
            kotlin.jvm.internal.l.f(r3, r6)
            java.lang.String r0 = r0.versionName
            if (r0 != 0) goto L4a
            r0 = r5
        L4a:
            java.lang.String r6 = android.os.Build.MANUFACTURER
            java.lang.String r7 = "MANUFACTURER"
            kotlin.jvm.internal.l.f(r6, r7)
            r13.a()
            int r6 = android.os.Process.myPid()
            java.util.ArrayList r7 = Zg.r.a(r1)
            java.util.Iterator r7 = r7.iterator()
        L60:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto L72
            java.lang.Object r11 = r7.next()
            r12 = r11
            Zg.q r12 = (Zg.q) r12
            int r12 = r12.f28537b
            if (r12 != r6) goto L60
            goto L73
        L72:
            r11 = 0
        L73:
            Zg.q r11 = (Zg.q) r11
            if (r11 != 0) goto L9c
            int r7 = android.os.Build.VERSION.SDK_INT
            r11 = 33
            if (r7 < r11) goto L87
            java.lang.String r7 = p385sg.f.a()
            java.lang.String r11 = "myProcessName()"
            kotlin.jvm.internal.l.f(r7, r11)
            goto L97
        L87:
            java.lang.String r7 = android.app.Application.getProcessName()
            if (r7 == 0) goto L8e
            goto L97
        L8e:
            java.lang.String r7 = p384se.f.a()
            if (r7 == 0) goto L95
            goto L97
        L95:
            java.lang.String r7 = ""
        L97:
            Zg.q r11 = new Zg.q
            r11.<init>(r7, r6, r4, r4)
        L9c:
            r6 = r11
            r13.a()
            java.util.ArrayList r7 = Zg.r.a(r1)
            r4 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            r8.<init>(r9, r10, r2)
            return r8
    }
}

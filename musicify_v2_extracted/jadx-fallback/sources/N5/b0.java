package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b0 implements Re.Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f13021b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13022a;

    public /* synthetic */ b0(int r1) {
            r0 = this;
            r0.f13022a = r1
            r0.<init>()
            return
    }

    public static final void b(java.lang.AutoCloseable r0, java.lang.Throwable r1) {
            if (r0 == 0) goto L10
            if (r1 != 0) goto L8
            r0.close()
            return
        L8:
            r0.close()     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r0 = move-exception
            L0.a.g(r1, r0)
        L10:
            return
    }

    public static Bf.d c(int r1) {
            if (r1 == 0) goto L11
            r0 = 1
            if (r1 == r0) goto Lb
            Bf.i r1 = new Bf.i
            r1.<init>()
            return r1
        Lb:
            Bf.e r1 = new Bf.e
            r1.<init>()
            return r1
        L11:
            Bf.i r1 = new Bf.i
            r1.<init>()
            return r1
    }

    public static final N5.Z d(android.content.Context r13, androidx.work.a r14) {
            r7 = 2
            r8 = 0
            r9 = 1
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "configuration"
            kotlin.jvm.internal.l.g(r14, r0)
            V5.c r10 = new V5.c
            java.util.concurrent.ExecutorService r0 = r14.f34052c
            r10.<init>(r0)
            android.content.Context r0 = r13.getApplicationContext()
            java.lang.String r3 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            java.lang.String r4 = "getSerialTaskExecutor(...)"
            androidx.work.impl.utils.m r5 = r10.f23499a
            kotlin.jvm.internal.l.f(r5, r4)
            android.content.res.Resources r4 = r13.getResources()
            r6 = 2131034146(0x7f050022, float:1.7678801E38)
            boolean r4 = r4.getBoolean(r6)
            java.lang.String r6 = "clock"
            C4.f r11 = r14.f34053d
            kotlin.jvm.internal.l.g(r11, r6)
            java.lang.Class<androidx.work.impl.WorkDatabase> r6 = androidx.work.impl.WorkDatabase.class
            if (r4 == 0) goto L43
            androidx.room.w$a r4 = new androidx.room.w$a
            r12 = 0
            r4.<init>(r0, r6, r12)
            r4.f33819i = r9
            goto L50
        L43:
            java.lang.String r4 = "androidx.work.workdb"
            androidx.room.w$a r4 = androidx.room.C2985t.a(r0, r6, r4)
            J4.M0 r6 = new J4.M0
            r6.<init>(r0)
            r4.f33818h = r6
        L50:
            r4.f33816f = r5
            N5.a r5 = new N5.a
            r5.<init>(r11)
            java.util.ArrayList r6 = r4.f33814d
            r6.add(r5)
            h5.a[] r5 = new p157h5.a[r9]
            N5.g r6 = N5.C1656g.f13040c
            r5[r8] = r6
            r4.a(r5)
            N5.q r5 = new N5.q
            r6 = 3
            r5.<init>(r0, r7, r6)
            h5.a[] r6 = new p157h5.a[r9]
            r6[r8] = r5
            r4.a(r6)
            h5.a[] r5 = new p157h5.a[r9]
            N5.h r6 = N5.C1657h.f13042c
            r5[r8] = r6
            r4.a(r5)
            h5.a[] r5 = new p157h5.a[r9]
            N5.i r6 = N5.C1658i.f13048c
            r5[r8] = r6
            r4.a(r5)
            N5.q r5 = new N5.q
            r6 = 5
            r11 = 6
            r5.<init>(r0, r6, r11)
            h5.a[] r6 = new p157h5.a[r9]
            r6[r8] = r5
            r4.a(r6)
            h5.a[] r5 = new p157h5.a[r9]
            N5.j r6 = N5.C1659j.f13050c
            r5[r8] = r6
            r4.a(r5)
            h5.a[] r5 = new p157h5.a[r9]
            N5.k r6 = N5.C1660k.f13074c
            r5[r8] = r6
            r4.a(r5)
            h5.a[] r5 = new p157h5.a[r9]
            N5.l r6 = N5.C1661l.f13077c
            r5[r8] = r6
            r4.a(r5)
            N5.c0 r5 = new N5.c0
            r5.<init>(r0)
            h5.a[] r6 = new p157h5.a[r9]
            r6[r8] = r5
            r4.a(r6)
            N5.q r5 = new N5.q
            r6 = 10
            r11 = 11
            r5.<init>(r0, r6, r11)
            h5.a[] r6 = new p157h5.a[r9]
            r6[r8] = r5
            r4.a(r6)
            h5.a[] r5 = new p157h5.a[r9]
            N5.c r6 = N5.C1652c.f13023c
            r5[r8] = r6
            r4.a(r5)
            h5.a[] r5 = new p157h5.a[r9]
            N5.d r6 = N5.C1653d.f13025c
            r5[r8] = r6
            r4.a(r5)
            h5.a[] r5 = new p157h5.a[r9]
            N5.e r6 = N5.C1654e.f13027c
            r5[r8] = r6
            r4.a(r5)
            h5.a[] r5 = new p157h5.a[r9]
            N5.f r6 = N5.C1655f.f13032c
            r5[r8] = r6
            r4.a(r5)
            N5.q r5 = new N5.q
            r6 = 21
            r11 = 22
            r5.<init>(r0, r6, r11)
            h5.a[] r0 = new p157h5.a[r9]
            r0[r8] = r5
            r4.a(r0)
            r4.f33825p = r8
            r4.f33826q = r9
            r4.f33827r = r9
            androidx.room.w r0 = r4.b()
            r11 = r0
            androidx.work.impl.WorkDatabase r11 = (androidx.work.impl.WorkDatabase) r11
            S5.p r0 = new S5.p
            android.content.Context r4 = r13.getApplicationContext()
            kotlin.jvm.internal.l.f(r4, r3)
            r0.<init>(r4, r10)
            N5.p r4 = new N5.p
            android.content.Context r3 = r13.getApplicationContext()
            r4.<init>(r3, r14, r10, r11)
            N5.a0 r3 = N5.a0.f13020a
            java.lang.String r5 = "schedulersCreator"
            kotlin.jvm.internal.l.g(r3, r5)
            r3.getClass()
            r6 = r10
            V5.b r6 = (V5.b) r6
            java.lang.String r3 = "p0"
            kotlin.jvm.internal.l.g(r13, r3)
            java.lang.String r3 = "p1"
            kotlin.jvm.internal.l.g(r14, r3)
            java.lang.String r3 = "p2"
            kotlin.jvm.internal.l.g(r6, r3)
            java.lang.String r3 = "p3"
            kotlin.jvm.internal.l.g(r11, r3)
            java.lang.String r3 = "p4"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "p5"
            kotlin.jvm.internal.l.g(r4, r3)
            int r3 = N5.C1669u.f13120a
            P5.c r12 = new P5.c
            r12.<init>(r13, r11, r14)
            java.lang.Class<androidx.work.impl.background.systemjob.SystemJobService> r3 = androidx.work.impl.background.systemjob.SystemJobService.class
            androidx.work.impl.utils.j.a(r13, r3, r9)
            M5.r r3 = M5.r.a()
            r3.getClass()
            r3 = r0
            O5.c r0 = new O5.c
            N5.X r5 = new N5.X
            r5.<init>(r4, r6)
            r1 = r13
            r2 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            N5.r[] r1 = new N5.r[r7]
            r1[r8] = r12
            r1[r9] = r0
            java.util.List r0 = p042bi.o.t(r1)
            r5 = r0
            java.util.List r5 = (java.util.List) r5
            N5.Z r0 = new N5.Z
            android.content.Context r1 = r13.getApplicationContext()
            r2 = r14
            r7 = r3
            r6 = r4
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static java.lang.String e(int r1) {
            r0 = 204(0xcc, float:2.86E-43)
            if (r1 == r0) goto L70
            r0 = 409(0x199, float:5.73E-43)
            if (r1 == r0) goto L6d
            r0 = 429(0x1ad, float:6.01E-43)
            if (r1 == r0) goto L6a
            r0 = 503(0x1f7, float:7.05E-43)
            if (r1 == r0) goto L67
            r0 = 301(0x12d, float:4.22E-43)
            if (r1 == r0) goto L64
            r0 = 302(0x12e, float:4.23E-43)
            if (r1 == r0) goto L61
            r0 = 400(0x190, float:5.6E-43)
            if (r1 == r0) goto L5e
            r0 = 401(0x191, float:5.62E-43)
            if (r1 == r0) goto L5b
            r0 = 413(0x19d, float:5.79E-43)
            if (r1 == r0) goto L58
            r0 = 414(0x19e, float:5.8E-43)
            if (r1 == r0) goto L55
            r0 = 500(0x1f4, float:7.0E-43)
            if (r1 == r0) goto L52
            r0 = 501(0x1f5, float:7.02E-43)
            if (r1 == r0) goto L4f
            switch(r1) {
                case 200: goto L4c;
                case 201: goto L49;
                case 202: goto L46;
                default: goto L33;
            }
        L33:
            switch(r1) {
                case 403: goto L43;
                case 404: goto L40;
                case 405: goto L3d;
                default: goto L36;
            }
        L36:
            java.lang.String r0 = "LOG ONLY UNKNOWN code: "
            java.lang.String r1 = F9.c.a(r1, r0)
            return r1
        L3d:
            java.lang.String r1 = "LOG ONLY The method can’t be used for the request."
            return r1
        L40:
            java.lang.String r1 = "LOG ONLY The requested resource doesn't exist."
            return r1
        L43:
            java.lang.String r1 = "LOG ONLY The request wasn’t accepted due to an issue with the music user token or because it’s using incorrect authentication."
            return r1
        L46:
            java.lang.String r1 = "LOG ONLY Modification request was accepted but may not have completed."
            return r1
        L49:
            java.lang.String r1 = "LOG ONLY Creation request was successful."
            return r1
        L4c:
            java.lang.String r1 = "LOG ONLY The request was successful; no errors or faults."
            return r1
        L4f:
            java.lang.String r1 = "LOG ONLY Endpoint is currently unavailable and reserved for future use."
            return r1
        L52:
            java.lang.String r1 = "LOG ONLY There's an error processing the request."
            return r1
        L55:
            java.lang.String r1 = "LOG ONLY The URI of the request is too long and won’t be processed"
            return r1
        L58:
            java.lang.String r1 = "LOG ONLY The body of the request is too large."
            return r1
        L5b:
            java.lang.String r1 = "LOG ONLY Authorization is missing or invalid due to an issue with the developer token"
            return r1
        L5e:
            java.lang.String r1 = "LOG ONLY The request wasn't accepted as formed."
            return r1
        L61:
            java.lang.String r1 = "LOG ONLY Content definitely available at a specific URL."
            return r1
        L64:
            java.lang.String r1 = "LOG ONLY Content may be available at a different URL."
            return r1
        L67:
            java.lang.String r1 = "LOG ONLY The service is currently unavailable to process requests."
            return r1
        L6a:
            java.lang.String r1 = "LOG ONLY The user has made too many requests. See Simulate the Too Many Requests Error."
            return r1
        L6d:
            java.lang.String r1 = "LOG ONLY A modification or creation request couldn't be processed because there’s a conflict with the current state of the resource."
            return r1
        L70:
            java.lang.String r1 = "LOG ONLY Modification was successful, but there’s no content in the response."
            return r1
    }

    public static final android.view.ViewParent f(android.view.View r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            android.view.ViewParent r0 = r1.getParent()
            if (r0 == 0) goto Lc
            return r0
        Lc:
            r0 = 2131364702(0x7f0a0b5e, float:1.8349249E38)
            java.lang.Object r1 = r1.getTag(r0)
            boolean r0 = r1 instanceof android.view.ViewParent
            if (r0 == 0) goto L1a
            android.view.ViewParent r1 = (android.view.ViewParent) r1
            return r1
        L1a:
            r1 = 0
            return r1
    }

    public static final boolean g(Ei.U r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            Hi.U r1 = r1.getGetter()
            if (r1 != 0) goto Ld
            r1 = 1
            return r1
        Ld:
            r1 = 0
            return r1
    }

    public static final boolean h(java.lang.Throwable r2) {
            java.lang.Class r2 = r2.getClass()
        L4:
            java.lang.String r0 = r2.getCanonicalName()
            java.lang.String r1 = "com.intellij.openapi.progress.ProcessCanceledException"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L12
            r2 = 1
            return r2
        L12:
            java.lang.Class r2 = r2.getSuperclass()
            if (r2 != 0) goto L4
            r2 = 0
            return r2
    }

    public static void i(android.animation.AnimatorSet r10, java.util.ArrayList r11) {
            int r0 = r11.size()
            r1 = 0
            r3 = 0
            r4 = r3
        L8:
            if (r4 >= r0) goto L20
            java.lang.Object r5 = r11.get(r4)
            android.animation.Animator r5 = (android.animation.Animator) r5
            long r6 = r5.getStartDelay()
            long r8 = r5.getDuration()
            long r8 = r8 + r6
            long r1 = java.lang.Math.max(r1, r8)
            int r4 = r4 + 1
            goto L8
        L20:
            int[] r0 = new int[]{r3, r3}
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofInt(r0)
            r0.setDuration(r1)
            r11.add(r3, r0)
            r10.playTogether(r11)
            return
    }

    public static void j(android.view.ViewGroup r1, float r2) {
            android.graphics.drawable.Drawable r1 = r1.getBackground()
            boolean r0 = r1 instanceof Bf.g
            if (r0 == 0) goto Ld
            Bf.g r1 = (Bf.g) r1
            r1.l(r2)
        Ld:
            return
    }

    public static void k(android.view.View r3, Bf.g r4) {
            Bf.g$b r0 = r4.f1316a
            of.a r0 = r0.f1330b
            if (r0 == 0) goto L2f
            boolean r0 = r0.f67418a
            if (r0 == 0) goto L2f
            android.view.ViewParent r3 = r3.getParent()
            r0 = 0
        Lf:
            boolean r1 = r3 instanceof android.view.View
            if (r1 == 0) goto L22
            r1 = r3
            android.view.View r1 = (android.view.View) r1
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            float r1 = x2.E.d.d(r1)
            float r0 = r0 + r1
            android.view.ViewParent r3 = r3.getParent()
            goto Lf
        L22:
            Bf.g$b r3 = r4.f1316a
            float r1 = r3.l
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 == 0) goto L2f
            r3.l = r0
            r4.u()
        L2f:
            return
    }

    public static void l(android.view.ViewGroup r2) {
            android.graphics.drawable.Drawable r0 = r2.getBackground()
            boolean r1 = r0 instanceof Bf.g
            if (r1 == 0) goto Ld
            Bf.g r0 = (Bf.g) r0
            k(r2, r0)
        Ld:
            return
    }

    public static java.lang.String m(int r1) {
            r0 = 204(0xcc, float:2.86E-43)
            if (r1 == r0) goto L70
            r0 = 409(0x199, float:5.73E-43)
            if (r1 == r0) goto L6d
            r0 = 429(0x1ad, float:6.01E-43)
            if (r1 == r0) goto L6a
            r0 = 503(0x1f7, float:7.05E-43)
            if (r1 == r0) goto L67
            r0 = 301(0x12d, float:4.22E-43)
            if (r1 == r0) goto L64
            r0 = 302(0x12e, float:4.23E-43)
            if (r1 == r0) goto L61
            r0 = 400(0x190, float:5.6E-43)
            if (r1 == r0) goto L5e
            r0 = 401(0x191, float:5.62E-43)
            if (r1 == r0) goto L5b
            r0 = 413(0x19d, float:5.79E-43)
            if (r1 == r0) goto L58
            r0 = 414(0x19e, float:5.8E-43)
            if (r1 == r0) goto L55
            r0 = 500(0x1f4, float:7.0E-43)
            if (r1 == r0) goto L52
            r0 = 501(0x1f5, float:7.02E-43)
            if (r1 == r0) goto L4f
            switch(r1) {
                case 200: goto L4c;
                case 201: goto L49;
                case 202: goto L46;
                default: goto L33;
            }
        L33:
            switch(r1) {
                case 403: goto L43;
                case 404: goto L40;
                case 405: goto L3d;
                default: goto L36;
            }
        L36:
            java.lang.String r0 = "LOG ONLY HTTP UNKNOWN code: "
            java.lang.String r1 = F9.c.a(r1, r0)
            return r1
        L3d:
            java.lang.String r1 = "LOG ONLY HTTP Method Not Allowed"
            return r1
        L40:
            java.lang.String r1 = "LOG ONLY HTTP Not Found"
            return r1
        L43:
            java.lang.String r1 = "LOG ONLY HTTP Forbidden"
            return r1
        L46:
            java.lang.String r1 = "LOG ONLY HTTP Accepted"
            return r1
        L49:
            java.lang.String r1 = "LOG ONLY HTTP Created"
            return r1
        L4c:
            java.lang.String r1 = "LOG ONLY HTTP OK"
            return r1
        L4f:
            java.lang.String r1 = "LOG ONLY HTTP Not Implemeneted"
            return r1
        L52:
            java.lang.String r1 = "LOG ONLY HTTP Internal Server Error"
            return r1
        L55:
            java.lang.String r1 = "LOG ONLY HTTP URI Too Long"
            return r1
        L58:
            java.lang.String r1 = "LOG ONLY HTTP Payload Too Large"
            return r1
        L5b:
            java.lang.String r1 = "LOG ONLY HTTP Unauthorized"
            return r1
        L5e:
            java.lang.String r1 = "LOG ONLY HTTP Bad Request"
            return r1
        L61:
            java.lang.String r1 = "LOG ONLY HTTP Found"
            return r1
        L64:
            java.lang.String r1 = "LOG ONLY HTTP Moved Permanently"
            return r1
        L67:
            java.lang.String r1 = "LOG ONLY HTTP Service Unavailable"
            return r1
        L6a:
            java.lang.String r1 = "LOG ONLY HTTP Too Many Requests"
            return r1
        L6d:
            java.lang.String r1 = "LOG ONLY HTTP Conflict"
            return r1
        L70:
            java.lang.String r1 = "LOG ONLY HTTP No Content"
            return r1
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f13022a
            switch(r2) {
                case 5: goto L12;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            java.lang.String r2 = r2.l0()
            return r2
        L12:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.f0()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
    }
}

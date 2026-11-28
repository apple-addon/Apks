package Z2;

/* JADX INFO: renamed from: Z2.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2753f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p216k3.h f27754b;

    public AbstractC2753f0(int r1) {
            r0 = this;
            r0.<init>()
            r1 = 2131559070(0x7f0d029e, float:1.8743474E38)
            r0.f27753a = r1
            k3.h r1 = p216k3.h.f61863a
            r0.f27754b = r1
            return
    }

    public static java.lang.Object g(Z2.AbstractC2753f0 r8, android.content.Context r9, int r10, p150gi.c r11) {
            r8.getClass()
            java.util.concurrent.atomic.AtomicBoolean r0 = Z2.n1.f27832a
            boolean r0 = r0.get()
            if (r0 == 0) goto L11
            java.lang.String r0 = "GlanceAppWidget::update"
            r1 = 0
            android.os.Trace.beginAsyncSection(r0, r1)
        L11:
            Z2.i r4 = new Z2.i
            r4.<init>(r10)
            Z2.e0 r6 = new Z2.e0
            r10 = 4
            r0 = 0
            r6.<init>(r10, r0)
            r5 = 0
            r2 = r8
            r3 = r9
            r7 = r11
            java.lang.Object r8 = r2.b(r3, r4, r5, r6, r7)
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            if (r8 != r9) goto L2a
            return r8
        L2a:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    public final java.lang.Object a(android.content.Context r7, int r8, p150gi.c r9) {
            r6 = this;
            boolean r0 = r9 instanceof Z2.Z
            if (r0 == 0) goto L13
            r0 = r9
            Z2.Z r0 = (Z2.Z) r0
            int r1 = r0.f27714f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f27714f = r1
            goto L18
        L13:
            Z2.Z r0 = new Z2.Z
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f27712d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f27714f
            r3 = 0
            k3.h r6 = r6.f27754b
            switch(r2) {
                case 0: goto L8a;
                case 1: goto L7e;
                case 2: goto L68;
                case 3: goto L5f;
                case 4: goto L56;
                case 5: goto L4d;
                case 6: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2c:
            Z2.i r6 = r0.f27710b
            android.content.Context r7 = r0.f27709a
            p020ai.r.b(r9)
            if (r6 == 0) goto L4c
            boolean r8 = Z2.C2781u.b(r6)
            if (r8 == 0) goto L4c
            int r8 = r6.f27770a
            java.lang.String r8 = Z2.q1.b(r8)
            java.io.File r7 = J2.a.d(r7, r8)
            r7.delete()     // Catch: java.lang.Exception -> L49
            goto L4c
        L49:
            java.util.Objects.toString(r6)
        L4c:
            throw r3
        L4d:
            Z2.i r6 = r0.f27710b
            android.content.Context r7 = r0.f27709a
            p020ai.r.b(r9)
            goto L109
        L56:
            Z2.i r6 = r0.f27710b
            android.content.Context r7 = r0.f27709a
            p020ai.r.b(r9)
            goto L13b
        L5f:
            Z2.i r6 = r0.f27710b
            android.content.Context r7 = r0.f27709a
            p020ai.r.b(r9)
            goto Ld7
        L68:
            int r7 = r0.f27711c
            Z2.i r8 = r0.f27710b
            android.content.Context r2 = r0.f27709a
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L74 java.util.concurrent.CancellationException -> L79
            r9 = r7
            r7 = r2
            goto Lbf
        L74:
            r9 = r8
            r8 = r7
            r7 = r2
            goto Lf2
        L79:
            r9 = r8
            r8 = r7
            r7 = r2
            goto L124
        L7e:
            int r8 = r0.f27711c
            Z2.i r7 = r0.f27710b
            android.content.Context r2 = r0.f27709a
            p020ai.r.b(r9)
            r9 = r7
            r7 = r2
            goto Lad
        L8a:
            p020ai.r.b(r9)
            Z2.i r9 = new Z2.i
            r9.<init>(r8)
            j3.r r2 = p195j3.s.f60111a
            Z2.a0 r4 = new Z2.a0
            r4.<init>(r9, r3)
            r0.f27709a = r7
            r0.f27710b = r9
            r0.f27711c = r8
            r3 = 1
            r0.f27714f = r3
            r2.getClass()
            java.lang.Object r2 = p195j3.r.b(r2, r4, r0)
            if (r2 != r1) goto Lad
            goto L139
        Lad:
            r0.f27709a = r7     // Catch: java.lang.Throwable -> Lf2 java.util.concurrent.CancellationException -> L124
            r0.f27710b = r9     // Catch: java.lang.Throwable -> Lf2 java.util.concurrent.CancellationException -> L124
            r0.f27711c = r8     // Catch: java.lang.Throwable -> Lf2 java.util.concurrent.CancellationException -> L124
            r2 = 2
            r0.f27714f = r2     // Catch: java.lang.Throwable -> Lf2 java.util.concurrent.CancellationException -> L124
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lf2 java.util.concurrent.CancellationException -> L124
            if (r2 != r1) goto Lbc
            goto L139
        Lbc:
            r5 = r9
            r9 = r8
            r8 = r5
        Lbf:
            if (r6 == 0) goto Ld8
            k3.f r2 = p216k3.f.f61860a
            java.lang.String r9 = Z2.C2781u.a(r9)
            r0.f27709a = r7
            r0.f27710b = r8
            r3 = 3
            r0.f27714f = r3
            java.lang.Object r6 = r2.b(r7, r6, r9, r0)
            if (r6 != r1) goto Ld6
            goto L139
        Ld6:
            r6 = r8
        Ld7:
            r8 = r6
        Ld8:
            if (r8 == 0) goto L14f
            boolean r6 = Z2.C2781u.b(r8)
            if (r6 == 0) goto L14f
            int r6 = r8.f27770a
            java.lang.String r6 = Z2.q1.b(r6)
            java.io.File r6 = J2.a.d(r7, r6)
            r6.delete()     // Catch: java.lang.Exception -> Lee
            goto L14f
        Lee:
            java.util.Objects.toString(r8)
            goto L14f
        Lf2:
            if (r6 == 0) goto L10a
            k3.f r2 = p216k3.f.f61860a
            java.lang.String r8 = Z2.C2781u.a(r8)
            r0.f27709a = r7
            r0.f27710b = r9
            r3 = 5
            r0.f27714f = r3
            java.lang.Object r6 = r2.b(r7, r6, r8, r0)
            if (r6 != r1) goto L108
            goto L139
        L108:
            r6 = r9
        L109:
            r9 = r6
        L10a:
            if (r9 == 0) goto L14f
            boolean r6 = Z2.C2781u.b(r9)
            if (r6 == 0) goto L14f
            int r6 = r9.f27770a
            java.lang.String r6 = Z2.q1.b(r6)
            java.io.File r6 = J2.a.d(r7, r6)
        L11c:
            r6.delete()     // Catch: java.lang.Exception -> L120
            goto L14f
        L120:
            java.util.Objects.toString(r9)
            goto L14f
        L124:
            if (r6 == 0) goto L13c
            k3.f r2 = p216k3.f.f61860a
            java.lang.String r8 = Z2.C2781u.a(r8)
            r0.f27709a = r7
            r0.f27710b = r9
            r3 = 4
            r0.f27714f = r3
            java.lang.Object r6 = r2.b(r7, r6, r8, r0)
            if (r6 != r1) goto L13a
        L139:
            return r1
        L13a:
            r6 = r9
        L13b:
            r9 = r6
        L13c:
            if (r9 == 0) goto L14f
            boolean r6 = Z2.C2781u.b(r9)
            if (r6 == 0) goto L14f
            int r6 = r9.f27770a
            java.lang.String r6 = Z2.q1.b(r6)
            java.io.File r6 = J2.a.d(r7, r6)
            goto L11c
        L14f:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final java.lang.Object b(android.content.Context r9, Z2.C2758i r10, android.os.Bundle r11, p308oi.r r12, p150gi.c r13) {
            r8 = this;
            j3.r r0 = p195j3.s.f60111a
            Z2.b0 r1 = new Z2.b0
            r7 = 0
            r4 = r8
            r2 = r9
            r3 = r10
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.getClass()
            java.lang.Object r8 = p195j3.r.b(r0, r1, r13)
            return r8
    }

    public abstract Z2.k1 c();

    public void d(android.content.Context r1, X2.r r2, int r3, java.lang.Throwable r4) throws java.lang.Throwable {
            r0 = this;
            int r0 = r0.f27753a
            if (r0 == 0) goto L15
            android.widget.RemoteViews r2 = new android.widget.RemoteViews
            java.lang.String r4 = r1.getPackageName()
            r2.<init>(r4, r0)
            android.appwidget.AppWidgetManager r0 = android.appwidget.AppWidgetManager.getInstance(r1)
            r0.updateAppWidget(r3, r2)
            return
        L15:
            throw r4
    }

    public abstract p129fi.a e(android.content.Context r1, X2.r r2, p150gi.c r3);

    public final java.lang.Object f(android.content.Context r2, X2.r r3, p150gi.c r4) {
            r1 = this;
            boolean r0 = r3 instanceof Z2.C2758i
            if (r0 == 0) goto L1a
            Z2.i r3 = (Z2.C2758i) r3
            boolean r0 = Z2.C2781u.b(r3)
            if (r0 == 0) goto L1a
            int r3 = r3.f27770a
            java.lang.Object r1 = g(r1, r2, r3, r4)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L17
            return r1
        L17:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Invalid Glance ID"
            r1.<init>(r2)
            throw r1
    }
}

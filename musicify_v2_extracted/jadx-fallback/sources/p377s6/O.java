package p377s6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f75262a = 0;

    static {
            int r0 = p377s6.P.f75263a
            return
    }

    public static java.lang.String a(java.lang.Exception r3) {
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            java.lang.Class r1 = r3.getClass()     // Catch: java.lang.Throwable -> L38
            java.lang.String r1 = r1.getSimpleName()     // Catch: java.lang.Throwable -> L38
            java.lang.String r3 = r3.getMessage()     // Catch: java.lang.Throwable -> L38
            if (r3 != 0) goto L14
            java.lang.String r3 = ""
        L14:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L38
            r2.<init>()     // Catch: java.lang.Throwable -> L38
            r2.append(r1)     // Catch: java.lang.Throwable -> L38
            java.lang.String r1 = ":"
            r2.append(r1)     // Catch: java.lang.Throwable -> L38
            r2.append(r3)     // Catch: java.lang.Throwable -> L38
            java.lang.String r3 = r2.toString()     // Catch: java.lang.Throwable -> L38
            int r1 = com.google.android.gms.internal.play_billing.C.f53942a     // Catch: java.lang.Throwable -> L38
            int r1 = r3.length()     // Catch: java.lang.Throwable -> L38
            r2 = 40
            if (r1 <= r2) goto L37
            r1 = 0
            java.lang.String r3 = r3.substring(r1, r2)     // Catch: java.lang.Throwable -> L38
        L37:
            return r3
        L38:
            java.lang.String r3 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r3)
            return r0
    }

    public static com.google.android.gms.internal.play_billing.C4822u2 b(com.google.android.gms.internal.play_billing.A2 r3, int r4, com.android.billingclient.api.d r5, java.lang.String r6, com.google.android.gms.internal.play_billing.F2 r7) {
            com.google.android.gms.internal.play_billing.y2 r0 = com.google.android.gms.internal.play_billing.B2.u()     // Catch: java.lang.Throwable -> L57
            int r1 = r5.f37672a     // Catch: java.lang.Throwable -> L57
            r0.h(r1)     // Catch: java.lang.Throwable -> L57
            java.lang.String r1 = r5.f37674c     // Catch: java.lang.Throwable -> L57
            r0.e()     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.internal.play_billing.p1 r2 = r0.f54127b     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.internal.play_billing.B2 r2 = (com.google.android.gms.internal.play_billing.B2) r2     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.internal.play_billing.B2.w(r2, r1)     // Catch: java.lang.Throwable -> L57
            int r5 = r5.f37673b     // Catch: java.lang.Throwable -> L57
            if (r5 == 0) goto L23
            r0.e()     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.internal.play_billing.p1 r1 = r0.f54127b     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.internal.play_billing.B2 r1 = (com.google.android.gms.internal.play_billing.B2) r1     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.internal.play_billing.B2.y(r1, r5)     // Catch: java.lang.Throwable -> L57
        L23:
            if (r3 == 0) goto L28
            r0.g(r3)     // Catch: java.lang.Throwable -> L57
        L28:
            if (r6 == 0) goto L34
            r0.e()     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.internal.play_billing.p1 r3 = r0.f54127b     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.internal.play_billing.B2 r3 = (com.google.android.gms.internal.play_billing.B2) r3     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.internal.play_billing.B2.v(r3, r6)     // Catch: java.lang.Throwable -> L57
        L34:
            com.google.android.gms.internal.play_billing.t2 r3 = com.google.android.gms.internal.play_billing.C4822u2.w()     // Catch: java.lang.Throwable -> L57
            r3.g(r0)     // Catch: java.lang.Throwable -> L57
            r3.i(r4)     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.internal.play_billing.F2 r4 = com.google.android.gms.internal.play_billing.F2.zza     // Catch: java.lang.Throwable -> L57
            boolean r4 = r7.equals(r4)     // Catch: java.lang.Throwable -> L57
            if (r4 != 0) goto L50
            r3.e()     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.internal.play_billing.p1 r4 = r3.f54127b     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.internal.play_billing.u2 r4 = (com.google.android.gms.internal.play_billing.C4822u2) r4     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.internal.play_billing.C4822u2.z(r4, r7)     // Catch: java.lang.Throwable -> L57
        L50:
            com.google.android.gms.internal.play_billing.p1 r3 = r3.b()     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.internal.play_billing.u2 r3 = (com.google.android.gms.internal.play_billing.C4822u2) r3     // Catch: java.lang.Throwable -> L57
            return r3
        L57:
            java.lang.String r3 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r3)
            r3 = 0
            return r3
    }

    public static com.google.android.gms.internal.play_billing.C4834x2 c(int r2, com.google.android.gms.internal.play_billing.F2 r3) {
            com.google.android.gms.internal.play_billing.w2 r0 = com.google.android.gms.internal.play_billing.C4834x2.u()     // Catch: java.lang.Exception -> L27
            r0.e()     // Catch: java.lang.Exception -> L27
            com.google.android.gms.internal.play_billing.p1 r1 = r0.f54127b     // Catch: java.lang.Exception -> L27
            com.google.android.gms.internal.play_billing.x2 r1 = (com.google.android.gms.internal.play_billing.C4834x2) r1     // Catch: java.lang.Exception -> L27
            com.google.android.gms.internal.play_billing.C4834x2.t(r1, r2)     // Catch: java.lang.Exception -> L27
            com.google.android.gms.internal.play_billing.F2 r2 = com.google.android.gms.internal.play_billing.F2.zza     // Catch: java.lang.Exception -> L27
            boolean r2 = r3.equals(r2)     // Catch: java.lang.Exception -> L27
            if (r2 != 0) goto L20
            r0.e()     // Catch: java.lang.Exception -> L27
            com.google.android.gms.internal.play_billing.p1 r2 = r0.f54127b     // Catch: java.lang.Exception -> L27
            com.google.android.gms.internal.play_billing.x2 r2 = (com.google.android.gms.internal.play_billing.C4834x2) r2     // Catch: java.lang.Exception -> L27
            com.google.android.gms.internal.play_billing.C4834x2.w(r2, r3)     // Catch: java.lang.Exception -> L27
        L20:
            com.google.android.gms.internal.play_billing.p1 r2 = r0.b()     // Catch: java.lang.Exception -> L27
            com.google.android.gms.internal.play_billing.x2 r2 = (com.google.android.gms.internal.play_billing.C4834x2) r2     // Catch: java.lang.Exception -> L27
            return r2
        L27:
            java.lang.String r2 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r2)
            r2 = 0
            return r2
    }
}

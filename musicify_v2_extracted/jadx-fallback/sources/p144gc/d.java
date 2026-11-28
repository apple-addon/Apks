package p144gc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static p144gc.d f58709g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p144gc.e f58710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f58711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f58712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f58713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<gc.d.c> f58714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<gc.d.c> f58715f;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                r0 = 0
                p202ja.C5143u0.m(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f58716a;

        public b(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                r0.f58716a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                r1 = 0
                p202ja.C5143u0.m(r1)
                r1 = 2131364279(0x7f0a09b7, float:1.834839E38)
                android.content.Context r0 = r0.f58716a
                M9.p.a(r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f58717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f58718b;

        public c(long r1, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f58717a = r3
                r0.f58718b = r1
                return
        }
    }

    public d() {
            r2 = this;
            r2.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f58711b = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f58712c = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f58713d = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r2.f58714e = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r2.f58715f = r0
            gc.e r0 = new gc.e
            r0.<init>()
            r1 = 0
            r0.f58719a = r1
            r2.f58710a = r0
            return
    }

    public static java.lang.String a(android.content.Context r1) {
            android.telephony.TelephonyManager r0 = p262mb.a.c(r1)
            if (r0 == 0) goto L2e
            android.telephony.TelephonyManager r0 = p262mb.a.c(r1)
            java.lang.String r0 = r0.getNetworkOperator()
            if (r0 == 0) goto L2e
            android.telephony.TelephonyManager r0 = p262mb.a.c(r1)
            java.lang.String r0 = r0.getNetworkOperator()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2e
            android.telephony.TelephonyManager r0 = p262mb.a.c(r1)
            r0.getNetworkOperator()
            android.telephony.TelephonyManager r1 = p262mb.a.c(r1)
            java.lang.String r1 = r1.getNetworkOperator()
            return r1
        L2e:
            r1 = 0
            return r1
    }

    public static android.net.wifi.WifiInfo b(android.content.Context r1) {
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r0 = "wifi"
            java.lang.Object r1 = r1.getSystemService(r0)
            android.net.wifi.WifiManager r1 = (android.net.wifi.WifiManager) r1
            if (r1 == 0) goto L19
            boolean r0 = r1.isWifiEnabled()
            if (r0 == 0) goto L19
            android.net.wifi.WifiInfo r1 = r1.getConnectionInfo()
            return r1
        L19:
            r1 = 0
            return r1
    }

    public static boolean c(android.content.Context r1) {
            mb.a r0 = p262mb.a.f()
            mb.b r0 = (p262mb.b) r0
            boolean r1 = r0.h(r1)
            return r1
    }

    public static synchronized p144gc.d d() {
            java.lang.Class<gc.d> r0 = p144gc.d.class
            monitor-enter(r0)
            gc.d r1 = p144gc.d.f58709g     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            gc.d r1 = new gc.d     // Catch: java.lang.Throwable -> Lf
            r1.<init>()     // Catch: java.lang.Throwable -> Lf
            p144gc.d.f58709g = r1     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r1 = move-exception
            goto L15
        L11:
            gc.d r1 = p144gc.d.f58709g     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return r1
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
    }

    public static boolean e(android.content.Context r1) {
            mb.a r0 = p262mb.a.f()
            mb.b r0 = (p262mb.b) r0
            boolean r1 = r0.e(r1)
            return r1
    }

    public static boolean f(android.content.Context r1) {
            mb.a r0 = p262mb.a.f()
            mb.b r0 = (p262mb.b) r0
            boolean r1 = r0.g(r1)
            return r1
    }

    public static boolean g() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            mb.a r1 = p262mb.a.f()
            mb.b r1 = (p262mb.b) r1
            boolean r0 = r1.a(r0)
            return r0
    }

    public static boolean h(android.content.Context r1) {
            mb.a r0 = p262mb.a.f()
            mb.b r0 = (p262mb.b) r0
            boolean r0 = r0.b(r1)
            if (r0 != 0) goto Ld
            goto L1f
        Ld:
            java.lang.String r0 = "connectivity"
            java.lang.Object r1 = r1.getSystemService(r0)
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1
            int r1 = r1.getRestrictBackgroundStatus()
            r0 = 2
            if (r1 == r0) goto L21
            r0 = 3
            if (r1 == r0) goto L21
        L1f:
            r1 = 0
            return r1
        L21:
            r1 = 1
            return r1
    }

    public static void i(android.content.Context r2) {
            r0 = -1
            r1 = 0
            j(r2, r0, r1)
            return
    }

    public static void j(android.content.Context r6, int r7, com.apple.android.music.amplify.AmplifyRedeemCodeFragment.a r8) {
            boolean r0 = r6 instanceof androidx.fragment.app.ActivityC2871t
            if (r0 == 0) goto L9d
            r0 = r6
            androidx.fragment.app.t r0 = (androidx.fragment.app.ActivityC2871t) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = 2132019084(0x7f14078c, float:1.9676493E38)
            java.lang.String r2 = r0.getString(r2)
            r1.append(r2)
            if (r7 < 0) goto L36
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "<br><br> "
            r2.<init>(r3)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            r3 = 2132019961(0x7f140af9, float:1.9678272E38)
            java.lang.String r7 = r0.getString(r3, r7)
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            goto L38
        L36:
            java.lang.String r7 = ""
        L38:
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            android.text.Spanned r7 = android.text.Html.fromHtml(r7)
            r1 = 2132019085(0x7f14078d, float:1.9676495E38)
            java.lang.String r1 = r0.getString(r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 1
            r2.<init>(r3)
            com.apple.android.music.commerce.fragments.b$d r4 = new com.apple.android.music.commerce.fragments.b$d
            r5 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r6 = r6.getString(r5)
            gc.b r5 = new gc.b
            r5.<init>(r8)
            r4.<init>(r6, r5)
            com.apple.android.music.commerce.fragments.b$c r6 = I6.P.d(r2, r4)
            java.lang.String r7 = r7.toString()
            r6.f40224b = r7
            r6.f40225c = r2
            r6.f40226d = r3
            r6.f40223a = r1
            com.apple.android.music.commerce.fragments.b r6 = com.apple.android.music.commerce.fragments.C3368b.e1(r6)
            if (r8 == 0) goto L7e
            gc.c r7 = new gc.c
            r7.<init>(r8)
            r6.f40216a = r7
        L7e:
            androidx.fragment.app.H r7 = r0.M()
            java.lang.String r8 = "b"
            androidx.fragment.app.o r0 = r7.E(r8)
            com.apple.android.music.commerce.fragments.b r0 = (com.apple.android.music.commerce.fragments.C3368b) r0
            boolean r1 = r7.Q()
            if (r1 == 0) goto L91
            goto L9d
        L91:
            if (r0 == 0) goto L96
            com.apple.android.music.utils.ExtensionsKt.w(r0)
        L96:
            r6.show(r7, r8)
            r6 = 0
            p202ja.C5143u0.m(r6)
        L9d:
            return
    }

    public static void k(android.content.Context r7) {
            boolean r0 = r7 instanceof androidx.fragment.app.ActivityC2871t
            if (r0 == 0) goto L5a
            r0 = r7
            androidx.fragment.app.t r0 = (androidx.fragment.app.ActivityC2871t) r0
            r1 = 2132018050(0x7f140382, float:1.9674396E38)
            java.lang.String r1 = r0.getString(r1)
            r2 = 2132018047(0x7f14037f, float:1.967439E38)
            java.lang.String r2 = r0.getString(r2)
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 2
            r3.<init>(r4)
            com.apple.android.music.commerce.fragments.b$d r4 = new com.apple.android.music.commerce.fragments.b$d
            r5 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r5 = r0.getString(r5)
            gc.d$a r6 = new gc.d$a
            r6.<init>()
            r4.<init>(r5, r6)
            r3.add(r4)
            com.apple.android.music.commerce.fragments.b$d r4 = new com.apple.android.music.commerce.fragments.b$d
            r5 = 2132019512(0x7f140938, float:1.967736E38)
            java.lang.String r5 = r0.getString(r5)
            gc.d$b r6 = new gc.d$b
            r6.<init>(r7)
            r4.<init>(r5, r6)
            com.apple.android.music.commerce.fragments.b$c r7 = I6.P.d(r3, r4)
            r7.f40223a = r1
            r7.f40224b = r2
            r7.f40225c = r3
            r1 = 1
            r7.f40226d = r1
            com.apple.android.music.commerce.fragments.b r7 = com.apple.android.music.commerce.fragments.C3368b.e1(r7)
            androidx.fragment.app.H r0 = r0.M()
            java.lang.String r1 = "b"
            r7.show(r0, r1)
        L5a:
            r7 = 0
            p202ja.C5143u0.m(r7)
            return
    }
}

package p227ke;

import ke.a.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f<O extends ke.a.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f62867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f62868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ee.g f62869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p227ke.a f62870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ke.a.d f62871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p245le.C5396a f62872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.os.Looper f62873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f62874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p245le.D f62875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Ei.k0 f62876j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p245le.C5400e f62877k;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ke.f.a f62878c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ei.k0 f62879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.os.Looper f62880b;

        static {
                Ei.k0 r0 = new Ei.k0
                r1 = 9
                r0.<init>(r1)
                android.os.Looper r1 = android.os.Looper.getMainLooper()
                ke.f$a r2 = new ke.f$a
                r2.<init>(r0, r1)
                ke.f.a.f62878c = r2
                return
        }

        public a(Ei.k0 r1, android.os.Looper r2) {
                r0 = this;
                r0.<init>()
                r0.f62879a = r1
                r0.f62880b = r2
                return
        }
    }

    public f() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public f(android.content.Context r5, android.app.Activity r6, p227ke.a r7, ke.a.d r8, ke.f.a r9) {
            r4 = this;
            r4.<init>()
            java.lang.String r0 = "Null context is not permitted."
            p283ne.C5538m.i(r5, r0)
            java.lang.String r0 = "Api must not be null."
            p283ne.C5538m.i(r7, r0)
            java.lang.String r0 = "Settings must not be null; use Settings.DEFAULT_SETTINGS instead."
            p283ne.C5538m.i(r9, r0)
            android.content.Context r0 = r5.getApplicationContext()
            java.lang.String r1 = "The provided context did not have an application context."
            p283ne.C5538m.i(r0, r1)
            r4.f62867a = r0
            int r1 = android.os.Build.VERSION.SDK_INT
            java.lang.String r2 = r5.getAttributionTag()
            r4.f62868b = r2
            r3 = 31
            if (r1 < r3) goto L33
            Ee.g r1 = new Ee.g
            android.content.AttributionSource r5 = J3.C1353n0.a(r5)
            r1.<init>(r5)
            goto L34
        L33:
            r1 = 0
        L34:
            r4.f62869c = r1
            r4.f62870d = r7
            r4.f62871e = r8
            android.os.Looper r5 = r9.f62880b
            r4.f62873g = r5
            le.a r5 = new le.a
            r5.<init>(r7, r8, r2)
            r4.f62872f = r5
            le.D r7 = new le.D
            r7.<init>(r4)
            r4.f62875i = r7
            le.e r7 = p245le.C5400e.d(r0)
            r4.f62877k = r7
            java.util.concurrent.atomic.AtomicInteger r8 = r7.f64412h
            int r8 = r8.getAndIncrement()
            r4.f62874h = r8
            Ei.k0 r8 = r9.f62879a
            r4.f62876j = r8
            if (r6 == 0) goto L12a
            boolean r8 = r6 instanceof com.google.android.gms.common.api.GoogleApiActivity
            if (r8 != 0) goto L12a
            android.os.Looper r8 = android.os.Looper.myLooper()
            android.os.Looper r9 = android.os.Looper.getMainLooper()
            if (r8 != r9) goto L12a
            boolean r8 = r6 instanceof androidx.fragment.app.ActivityC2871t
            if (r8 == 0) goto Lc2
            androidx.fragment.app.t r6 = (androidx.fragment.app.ActivityC2871t) r6
            java.util.WeakHashMap r8 = p245le.i0.f64431b
            java.lang.String r8 = "SLifecycleFragmentImpl"
            androidx.fragment.app.H r9 = r6.M()
            java.util.WeakHashMap r0 = p245le.i0.f64431b
            java.lang.Object r1 = r0.get(r6)
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
            if (r1 == 0) goto L90
            java.lang.Object r1 = r1.get()
            le.i0 r1 = (p245le.i0) r1
            if (r1 == 0) goto L90
            goto L109
        L90:
            androidx.fragment.app.o r1 = r9.E(r8)     // Catch: java.lang.ClassCastException -> Lb9
            le.i0 r1 = (p245le.i0) r1     // Catch: java.lang.ClassCastException -> Lb9
            if (r1 == 0) goto L9e
            boolean r2 = r1.isRemoving()
            if (r2 == 0) goto Lb0
        L9e:
            le.i0 r1 = new le.i0
            r1.<init>()
            androidx.fragment.app.a r2 = new androidx.fragment.app.a
            r2.<init>(r9)
            r9 = 0
            r3 = 1
            r2.d(r9, r1, r8, r3)
            r2.h(r3)
        Lb0:
            java.lang.ref.WeakReference r8 = new java.lang.ref.WeakReference
            r8.<init>(r1)
            r0.put(r6, r8)
            goto L109
        Lb9:
            r4 = move-exception
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl"
            r5.<init>(r6, r4)
            throw r5
        Lc2:
            java.lang.String r8 = "LifecycleFragmentImpl"
            java.util.WeakHashMap r9 = p245le.g0.f64421b
            java.lang.Object r0 = r9.get(r6)
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            if (r0 == 0) goto Ld7
            java.lang.Object r0 = r0.get()
            r1 = r0
            le.g0 r1 = (p245le.g0) r1
            if (r1 != 0) goto L109
        Ld7:
            android.app.FragmentManager r0 = r6.getFragmentManager()     // Catch: java.lang.ClassCastException -> L121
            android.app.Fragment r0 = r0.findFragmentByTag(r8)     // Catch: java.lang.ClassCastException -> L121
            le.g0 r0 = (p245le.g0) r0     // Catch: java.lang.ClassCastException -> L121
            if (r0 == 0) goto Lec
            boolean r1 = r0.isRemoving()
            if (r1 == 0) goto Lea
            goto Lec
        Lea:
            r1 = r0
            goto L101
        Lec:
            le.g0 r0 = new le.g0
            r0.<init>()
            android.app.FragmentManager r1 = r6.getFragmentManager()
            android.app.FragmentTransaction r1 = r1.beginTransaction()
            android.app.FragmentTransaction r8 = r1.add(r0, r8)
            r8.commitAllowingStateLoss()
            goto Lea
        L101:
            java.lang.ref.WeakReference r8 = new java.lang.ref.WeakReference
            r8.<init>(r1)
            r9.put(r6, r8)
        L109:
            le.f r6 = r1.D()
            le.s r6 = (p245le.C5413s) r6
            if (r6 != 0) goto L118
            le.s r6 = new le.s
            je.e r8 = p206je.C5158e.f61153d
            r6.<init>(r1, r7, r8)
        L118:
            F.b r8 = r6.f64453f
            r8.add(r5)
            r7.e(r6)
            goto L12a
        L121:
            r4 = move-exception
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl"
            r5.<init>(r6, r4)
            throw r5
        L12a:
            Ge.f r5 = r7.f64403H
            r6 = 7
            android.os.Message r4 = r5.obtainMessage(r6, r4)
            r5.sendMessage(r4)
            return
    }

    public final p283ne.C5529d.a a() {
            r7 = this;
            ne.d$a r0 = new ne.d$a
            r0.<init>()
            ke.a$d r1 = r7.f62871e
            boolean r2 = r1 instanceof ke.a.d.b
            r3 = 0
            if (r2 == 0) goto L22
            r4 = r1
            ke.a$d$b r4 = (ke.a.d.b) r4
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r4 = r4.u()
            if (r4 == 0) goto L22
            java.lang.String r4 = r4.f52698c
            if (r4 != 0) goto L1a
            goto L2e
        L1a:
            android.accounts.Account r5 = new android.accounts.Account
            java.lang.String r6 = "com.google"
            r5.<init>(r4, r6)
            goto L2f
        L22:
            boolean r4 = r1 instanceof ke.a.d.InterfaceC0742a
            if (r4 == 0) goto L2e
            r4 = r1
            ke.a$d$a r4 = (ke.a.d.InterfaceC0742a) r4
            android.accounts.Account r5 = r4.S()
            goto L2f
        L2e:
            r5 = r3
        L2f:
            r0.f65975a = r5
            if (r2 == 0) goto L43
            ke.a$d$b r1 = (ke.a.d.b) r1
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r1 = r1.u()
            if (r1 != 0) goto L3e
            java.util.Set r1 = java.util.Collections.EMPTY_SET
            goto L45
        L3e:
            java.util.HashSet r1 = r1.a0()
            goto L45
        L43:
            java.util.Set r1 = java.util.Collections.EMPTY_SET
        L45:
            F.b r2 = r0.f65976b
            if (r2 != 0) goto L50
            F.b r2 = new F.b
            r2.<init>(r3)
            r0.f65976b = r2
        L50:
            F.b r2 = r0.f65976b
            r2.addAll(r1)
            android.content.Context r7 = r7.f62867a
            java.lang.Class r1 = r7.getClass()
            java.lang.String r1 = r1.getName()
            r0.f65978d = r1
            java.lang.String r7 = r7.getPackageName()
            r0.f65977c = r7
            return r0
    }

    public final Ve.F b(p245le.C5408m r6) {
            r5 = this;
            le.K r0 = r6.f64436a
            le.h r0 = r0.f64433a
            le.h$a r0 = r0.f64425c
            java.lang.String r1 = "Listener has already been released."
            p283ne.C5538m.i(r0, r1)
            le.L r0 = r6.f64437b
            le.h$a r2 = r0.f64450a
            p283ne.C5538m.i(r2, r1)
            le.K r6 = r6.f64436a
            le.e r1 = r5.f62877k
            r1.getClass()
            Ve.l r2 = new Ve.l
            r2.<init>()
            int r3 = r6.f64435c
            r1.b(r2, r3, r5)
            le.V r3 = new le.V
            le.J r4 = new le.J
            r4.<init>(r6, r0)
            r3.<init>(r4, r2)
            java.util.concurrent.atomic.AtomicInteger r6 = r1.f64413j
            le.I r0 = new le.I
            int r6 = r6.get()
            r0.<init>(r3, r6, r5)
            Ge.f r5 = r1.f64403H
            r6 = 8
            android.os.Message r6 = r5.obtainMessage(r6, r0)
            r5.sendMessage(r6)
            Ve.F r5 = r2.f24187a
            return r5
    }

    public final Ve.F c(p245le.C5403h.a r4, int r5) {
            r3 = this;
            le.e r0 = r3.f62877k
            r0.getClass()
            Ve.l r1 = new Ve.l
            r1.<init>()
            r0.b(r1, r5, r3)
            le.X r5 = new le.X
            r5.<init>(r4, r1)
            java.util.concurrent.atomic.AtomicInteger r4 = r0.f64413j
            le.I r2 = new le.I
            int r4 = r4.get()
            r2.<init>(r5, r4, r3)
            Ge.f r3 = r0.f64403H
            r4 = 13
            android.os.Message r4 = r3.obtainMessage(r4, r2)
            r3.sendMessage(r4)
            Ve.F r3 = r1.f24187a
            return r3
    }

    public final Ve.F d(int r5, p245le.P r6) {
            r4 = this;
            Ve.l r0 = new Ve.l
            r0.<init>()
            le.e r1 = r4.f62877k
            r1.getClass()
            int r2 = r6.f64445c
            r1.b(r0, r2, r4)
            le.W r2 = new le.W
            Ei.k0 r3 = r4.f62876j
            r2.<init>(r5, r6, r0, r3)
            java.util.concurrent.atomic.AtomicInteger r5 = r1.f64413j
            le.I r6 = new le.I
            int r5 = r5.get()
            r6.<init>(r2, r5, r4)
            Ge.f r4 = r1.f64403H
            r5 = 4
            android.os.Message r5 = r4.obtainMessage(r5, r6)
            r4.sendMessage(r5)
            Ve.F r4 = r0.f24187a
            return r4
    }
}

package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2911i implements androidx.lifecycle.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.InterfaceC2910h f31561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.A f31562b;

    /* JADX INFO: renamed from: androidx.lifecycle.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31563a = null;

        static {
                androidx.lifecycle.u$a[] r0 = androidx.lifecycle.AbstractC2922u.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_START     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_RESUME     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_PAUSE     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_STOP     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_DESTROY     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_ANY     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                androidx.lifecycle.C2911i.a.f31563a = r0
                return
        }
    }

    public C2911i(androidx.lifecycle.InterfaceC2910h r2, androidx.lifecycle.A r3) {
            r1 = this;
            java.lang.String r0 = "defaultLifecycleObserver"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f31561a = r2
            r1.f31562b = r3
            return
    }

    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C r3, androidx.lifecycle.AbstractC2922u.a r4) {
            r2 = this;
            int[] r0 = androidx.lifecycle.C2911i.a.f31563a
            int r1 = r4.ordinal()
            r0 = r0[r1]
            androidx.lifecycle.h r1 = r2.f31561a
            switch(r0) {
                case 1: goto L2f;
                case 2: goto L2b;
                case 3: goto L27;
                case 4: goto L23;
                case 5: goto L1f;
                case 6: goto L1b;
                case 7: goto L13;
                default: goto Ld;
            }
        Ld:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L13:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "ON_ANY must not been send by anybody"
            r2.<init>(r3)
            throw r2
        L1b:
            r1.onDestroy(r3)
            goto L32
        L1f:
            r1.onStop(r3)
            goto L32
        L23:
            r1.onPause(r3)
            goto L32
        L27:
            r1.onResume(r3)
            goto L32
        L2b:
            r1.onStart(r3)
            goto L32
        L2f:
            r1.onCreate(r3)
        L32:
            androidx.lifecycle.A r2 = r2.f31562b
            if (r2 == 0) goto L39
            r2.i(r3, r4)
        L39:
            return
    }
}

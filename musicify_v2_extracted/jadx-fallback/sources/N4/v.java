package N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v extends N4.i implements android.content.ServiceConnection {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ int f12910Q = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public N4.v.a f12911H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f12912L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C2.b f12913M;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.content.ComponentName f12914j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final N4.v.c f12915k;
    public final java.util.ArrayList<N4.v.b> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f12916x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f12917y;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements android.os.IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Messenger f12918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final N4.v.d f12919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.os.Messenger f12920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12921d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12922e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f12923f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f12924g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final android.util.SparseArray<N4.m.c> f12925h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ N4.v f12926i;

        /* JADX INFO: renamed from: N4.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class RunnableC0125a implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ N4.v.a f12927a;

            public RunnableC0125a(N4.v.a r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f12927a = r1
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r2 = this;
                    N4.v$a r2 = r2.f12927a
                    N4.v r0 = r2.f12926i
                    N4.v$a r1 = r0.f12911H
                    if (r1 != r2) goto Lb
                    r0.j()
                Lb:
                    return
            }
        }

        public a(N4.v r1, android.os.Messenger r2) {
                r0 = this;
                r0.<init>()
                r0.f12926i = r1
                r1 = 1
                r0.f12921d = r1
                r0.f12922e = r1
                android.util.SparseArray r1 = new android.util.SparseArray
                r1.<init>()
                r0.f12925h = r1
                r0.f12918a = r2
                N4.v$d r1 = new N4.v$d
                r1.<init>(r0)
                r0.f12919b = r1
                android.os.Messenger r2 = new android.os.Messenger
                r2.<init>(r1)
                r0.f12920c = r2
                return
        }

        public final void a(int r7) {
                r6 = this;
                int r2 = r6.f12921d
                int r0 = r2 + 1
                r6.f12921d = r0
                r5 = 0
                r1 = 5
                r4 = 0
                r0 = r6
                r3 = r7
                r0.b(r1, r2, r3, r4, r5)
                return
        }

        public final boolean b(int r2, int r3, int r4, android.os.Bundle r5, android.os.Bundle r6) {
                r1 = this;
                android.os.Message r0 = android.os.Message.obtain()
                r0.what = r2
                r0.arg1 = r3
                r0.arg2 = r4
                r0.obj = r5
                r0.setData(r6)
                android.os.Messenger r2 = r1.f12920c
                r0.replyTo = r2
                android.os.Messenger r1 = r1.f12918a     // Catch: java.lang.Throwable -> L1a
                r1.send(r0)     // Catch: java.lang.Throwable -> L1a
                r1 = 1
                return r1
            L1a:
                r1 = 0
                return r1
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
                r2 = this;
                N4.v r0 = r2.f12926i
                N4.v$a$a r1 = new N4.v$a$a
                r1.<init>(r2)
                N4.v$c r2 = r0.f12915k
                r2.post(r1)
                return
        }

        public final void c(int r8, int r9) {
                r7 = this;
                java.lang.String r0 = "volume"
                android.os.Bundle r6 = F9.f.b(r9, r0)
                int r3 = r7.f12921d
                int r9 = r3 + 1
                r7.f12921d = r9
                r5 = 0
                r2 = 7
                r1 = r7
                r4 = r8
                r1.b(r2, r3, r4, r5, r6)
                return
        }

        public final void d(int r8, int r9) {
                r7 = this;
                java.lang.String r0 = "volume"
                android.os.Bundle r6 = F9.f.b(r9, r0)
                int r3 = r7.f12921d
                int r9 = r3 + 1
                r7.f12921d = r9
                r5 = 0
                r2 = 8
                r1 = r7
                r4 = r8
                r1.b(r2, r3, r4, r5, r6)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(N4.v.a r1);

        int b();

        void c();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends android.os.Handler {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.ref.WeakReference<N4.v.a> f12928a;

        public d(N4.v.a r2) {
                r1 = this;
                r1.<init>()
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r2)
                r1.f12928a = r0
                return
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r20) {
                r19 = this;
                r0 = r20
                r1 = 1
                r2 = r19
                java.lang.ref.WeakReference<N4.v$a> r2 = r2.f12928a
                java.lang.Object r2 = r2.get()
                N4.v$a r2 = (N4.v.a) r2
                if (r2 == 0) goto L1dd
                int r3 = r0.what
                int r4 = r0.arg1
                int r5 = r0.arg2
                java.lang.Object r6 = r0.obj
                android.os.Bundle r0 = r0.peekData()
                android.util.SparseArray<N4.m$c> r7 = r2.f12925h
                N4.v r8 = r2.f12926i
                r9 = 0
                java.util.ArrayList<N4.v$b> r10 = r8.l
                r11 = 0
                switch(r3) {
                    case 0: goto L1c2;
                    case 1: goto L1dd;
                    case 2: goto L170;
                    case 3: goto L159;
                    case 4: goto L13a;
                    case 5: goto L122;
                    case 6: goto Lff;
                    case 7: goto L6d;
                    case 8: goto L28;
                    default: goto L26;
                }
            L26:
                goto L1bf
            L28:
                N4.v$a r0 = r8.f12911H
                if (r0 != r2) goto L1bf
                java.util.Iterator r0 = r10.iterator()
            L30:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L43
                java.lang.Object r2 = r0.next()
                N4.v$b r2 = (N4.v.b) r2
                int r3 = r2.b()
                if (r3 != r5) goto L30
                r9 = r2
            L43:
                C2.b r0 = r8.f12913M
                if (r0 == 0) goto L60
                boolean r2 = r9 instanceof N4.i.e
                if (r2 == 0) goto L60
                r2 = r9
                N4.i$e r2 = (N4.i.e) r2
                java.lang.Object r0 = r0.f1595b
                N4.w r0 = (N4.w) r0
                N4.a r0 = r0.f12949b
                N4.i$e r3 = r0.f12721e
                if (r3 != r2) goto L60
                N4.m$g r2 = r0.c()
                r3 = 2
                r0.l(r2, r3, r1)
            L60:
                if (r9 == 0) goto L1bf
                r10.remove(r9)
                r9.c()
                r8.l()
                goto L1bf
            L6d:
                if (r6 == 0) goto L73
                boolean r0 = r6 instanceof android.os.Bundle
                if (r0 == 0) goto L1bf
            L73:
                android.os.Bundle r6 = (android.os.Bundle) r6
                int r0 = r2.f12923f
                if (r0 == 0) goto L1bf
                java.lang.String r0 = "groupRoute"
                android.os.Parcelable r0 = r6.getParcelable(r0)
                android.os.Bundle r0 = (android.os.Bundle) r0
                if (r0 == 0) goto L89
                N4.g r3 = new N4.g
                r3.<init>(r0)
                goto L8a
            L89:
                r3 = r9
            L8a:
                java.lang.String r0 = "dynamicRoutes"
                java.util.ArrayList r0 = r6.getParcelableArrayList(r0)
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.Iterator r0 = r0.iterator()
            L99:
                boolean r6 = r0.hasNext()
                if (r6 == 0) goto Lda
                java.lang.Object r6 = r0.next()
                android.os.Bundle r6 = (android.os.Bundle) r6
                if (r6 != 0) goto La9
                r13 = r9
                goto Ld6
            La9:
                java.lang.String r7 = "mrDescriptor"
                android.os.Bundle r7 = r6.getBundle(r7)
                if (r7 == 0) goto Lb8
                N4.g r12 = new N4.g
                r12.<init>(r7)
                r14 = r12
                goto Lb9
            Lb8:
                r14 = r9
            Lb9:
                java.lang.String r7 = "selectionState"
                int r15 = r6.getInt(r7, r1)
                java.lang.String r7 = "isUnselectable"
                boolean r16 = r6.getBoolean(r7, r11)
                java.lang.String r7 = "isGroupable"
                boolean r17 = r6.getBoolean(r7, r11)
                java.lang.String r7 = "isTransferable"
                boolean r18 = r6.getBoolean(r7, r11)
                N4.i$b$a r13 = new N4.i$b$a
                r13.<init>(r14, r15, r16, r17, r18)
            Ld6:
                r4.add(r13)
                goto L99
            Lda:
                N4.v$a r0 = r8.f12911H
                if (r0 != r2) goto L1dd
                java.util.Iterator r0 = r10.iterator()
            Le2:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto Lf5
                java.lang.Object r1 = r0.next()
                N4.v$b r1 = (N4.v.b) r1
                int r2 = r1.b()
                if (r2 != r5) goto Le2
                r9 = r1
            Lf5:
                boolean r0 = r9 instanceof N4.v.e
                if (r0 == 0) goto L1dd
                N4.v$e r9 = (N4.v.e) r9
                r9.l(r3, r4)
                return
            Lff:
                boolean r0 = r6 instanceof android.os.Bundle
                if (r0 == 0) goto L1bf
                android.os.Bundle r6 = (android.os.Bundle) r6
                java.lang.Object r0 = r7.get(r4)
                N4.m$c r0 = (N4.m.c) r0
                if (r6 == 0) goto L11d
                java.lang.String r1 = "routeId"
                boolean r1 = r6.containsKey(r1)
                if (r1 == 0) goto L11d
                r7.remove(r4)
                r0.b(r6)
                goto L1bf
            L11d:
                r0.a(r6)
                goto L1bf
            L122:
                if (r6 == 0) goto L128
                boolean r0 = r6 instanceof android.os.Bundle
                if (r0 == 0) goto L1bf
            L128:
                android.os.Bundle r6 = (android.os.Bundle) r6
                int r0 = r2.f12923f
                if (r0 == 0) goto L1bf
                N4.k r0 = N4.k.a(r6)
                N4.v$a r1 = r8.f12911H
                if (r1 != r2) goto L1dd
                r8.f(r0)
                return
            L13a:
                if (r6 == 0) goto L140
                boolean r1 = r6 instanceof android.os.Bundle
                if (r1 == 0) goto L1bf
            L140:
                if (r0 != 0) goto L143
                goto L148
            L143:
                java.lang.String r1 = "error"
                r0.getString(r1)
            L148:
                android.os.Bundle r6 = (android.os.Bundle) r6
                java.lang.Object r0 = r7.get(r4)
                N4.m$c r0 = (N4.m.c) r0
                if (r0 == 0) goto L1bf
                r7.remove(r4)
                r0.a(r6)
                return
            L159:
                if (r6 == 0) goto L15f
                boolean r0 = r6 instanceof android.os.Bundle
                if (r0 == 0) goto L1bf
            L15f:
                android.os.Bundle r6 = (android.os.Bundle) r6
                java.lang.Object r0 = r7.get(r4)
                N4.m$c r0 = (N4.m.c) r0
                if (r0 == 0) goto L1bf
                r7.remove(r4)
                r0.b(r6)
                return
            L170:
                if (r6 == 0) goto L176
                boolean r0 = r6 instanceof android.os.Bundle
                if (r0 == 0) goto L1bf
            L176:
                android.os.Bundle r6 = (android.os.Bundle) r6
                int r0 = r2.f12923f
                if (r0 != 0) goto L1bf
                int r0 = r2.f12924g
                if (r4 != r0) goto L1bf
                if (r5 < r1) goto L1bf
                r2.f12924g = r11
                r2.f12923f = r5
                N4.k r0 = N4.k.a(r6)
                N4.v$a r3 = r8.f12911H
                if (r3 != r2) goto L191
                r8.f(r0)
            L191:
                N4.v$a r0 = r8.f12911H
                if (r0 != r2) goto L1dd
                r8.f12912L = r1
                int r0 = r10.size()
            L19b:
                if (r11 >= r0) goto L1aa
                java.lang.Object r2 = r10.get(r11)
                N4.v$b r2 = (N4.v.b) r2
                N4.v$a r3 = r8.f12911H
                r2.a(r3)
                int r11 = r11 + r1
                goto L19b
            L1aa:
                N4.h r0 = r8.f12798e
                if (r0 == 0) goto L1dd
                N4.v$a r2 = r8.f12911H
                int r4 = r2.f12921d
                int r1 = r1 + r4
                r2.f12921d = r1
                r5 = 0
                r7 = 0
                r3 = 10
                android.os.Bundle r6 = r0.f12792a
                r2.b(r3, r4, r5, r6, r7)
                return
            L1bf:
                int r0 = N4.v.f12910Q
                return
            L1c2:
                int r0 = r2.f12924g
                if (r4 != r0) goto L1cf
                r2.f12924g = r11
                N4.v$a r0 = r8.f12911H
                if (r0 != r2) goto L1cf
                r8.k()
            L1cf:
                java.lang.Object r0 = r7.get(r4)
                N4.m$c r0 = (N4.m.c) r0
                if (r0 == 0) goto L1dd
                r7.remove(r4)
                r0.a(r9)
            L1dd:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e extends N4.i.b implements N4.v.b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.String f12929f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final N4.i.f f12930g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public java.lang.String f12931h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public java.lang.String f12932i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f12933j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f12934k;
        public int l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public N4.v.a f12935m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f12936n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final /* synthetic */ N4.v f12937o;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends N4.m.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ N4.v.e f12938a;

            public a(N4.v.e r1) {
                    r0 = this;
                    r0.f12938a = r1
                    r0.<init>()
                    return
            }

            @Override // N4.m.c
            public final void a(android.os.Bundle r1) {
                    r0 = this;
                    java.util.Objects.toString(r1)
                    return
            }

            @Override // N4.m.c
            public final void b(android.os.Bundle r2) {
                    r1 = this;
                    java.lang.String r0 = "groupableTitle"
                    java.lang.String r0 = r2.getString(r0)
                    N4.v$e r1 = r1.f12938a
                    r1.f12931h = r0
                    java.lang.String r0 = "transferableTitle"
                    java.lang.String r2 = r2.getString(r0)
                    r1.f12932i = r2
                    return
            }
        }

        public e(N4.v r1, java.lang.String r2, N4.i.f r3) {
                r0 = this;
                r0.f12937o = r1
                r0.<init>()
                r1 = -1
                r0.f12934k = r1
                r0.f12936n = r1
                r0.f12929f = r2
                r0.f12930g = r3
                return
        }

        @Override // N4.v.b
        public final void a(N4.v.a r8) {
                r7 = this;
                N4.v$e$a r0 = new N4.v$e$a
                r0.<init>(r7)
                r7.f12935m = r8
                int r4 = r8.f12922e
                int r1 = r4 + 1
                r8.f12922e = r1
                int r3 = r8.f12921d
                int r1 = r3 + 1
                r8.f12921d = r1
                android.os.Bundle r6 = new android.os.Bundle
                r6.<init>()
                java.lang.String r1 = "memberRouteId"
                java.lang.String r2 = r7.f12929f
                r6.putString(r1, r2)
                N4.i$f r1 = r7.f12930g
                android.os.Bundle r1 = r1.f12815a
                java.lang.String r2 = "routeControllerOptions"
                r6.putParcelable(r2, r1)
                r2 = 11
                r5 = 0
                r1 = r8
                r1.b(r2, r3, r4, r5, r6)
                android.util.SparseArray<N4.m$c> r8 = r1.f12925h
                r8.put(r3, r0)
                r7.f12936n = r4
                boolean r8 = r7.f12933j
                if (r8 == 0) goto L55
                r1.a(r4)
                int r8 = r7.f12934k
                if (r8 < 0) goto L49
                int r0 = r7.f12936n
                r1.c(r0, r8)
                r8 = -1
                r7.f12934k = r8
            L49:
                int r8 = r7.l
                if (r8 == 0) goto L55
                int r0 = r7.f12936n
                r1.d(r0, r8)
                r8 = 0
                r7.l = r8
            L55:
                return
        }

        @Override // N4.v.b
        public final int b() {
                r0 = this;
                int r0 = r0.f12936n
                return r0
        }

        @Override // N4.v.b
        public final void c() {
                r6 = this;
                N4.v$a r0 = r6.f12935m
                if (r0 == 0) goto L18
                int r3 = r6.f12936n
                int r2 = r0.f12921d
                int r1 = r2 + 1
                r0.f12921d = r1
                r1 = 4
                r4 = 0
                r5 = 0
                r0.b(r1, r2, r3, r4, r5)
                r0 = 0
                r6.f12935m = r0
                r0 = 0
                r6.f12936n = r0
            L18:
                return
        }

        @Override // N4.i.e
        public final void d() {
                r2 = this;
                N4.v r0 = r2.f12937o
                java.util.ArrayList<N4.v$b> r1 = r0.l
                r1.remove(r2)
                r2.c()
                r0.l()
                return
        }

        @Override // N4.i.e
        public final void e() {
                r1 = this;
                r0 = 1
                r1.f12933j = r0
                N4.v$a r0 = r1.f12935m
                if (r0 == 0) goto Lc
                int r1 = r1.f12936n
                r0.a(r1)
            Lc:
                return
        }

        @Override // N4.i.e
        public final void f(int r2) {
                r1 = this;
                N4.v$a r0 = r1.f12935m
                if (r0 == 0) goto La
                int r1 = r1.f12936n
                r0.c(r1, r2)
                return
            La:
                r1.f12934k = r2
                r2 = 0
                r1.l = r2
                return
        }

        @Override // N4.i.e
        public final void g() {
                r1 = this;
                r0 = 0
                r1.h(r0)
                return
        }

        @Override // N4.i.e
        public final void h(int r8) {
                r7 = this;
                r0 = 0
                r7.f12933j = r0
                N4.v$a r1 = r7.f12935m
                if (r1 == 0) goto L1a
                int r4 = r7.f12936n
                java.lang.String r7 = "unselectReason"
                android.os.Bundle r6 = F9.f.b(r8, r7)
                int r3 = r1.f12921d
                int r7 = r3 + 1
                r1.f12921d = r7
                r5 = 0
                r2 = 6
                r1.b(r2, r3, r4, r5, r6)
            L1a:
                return
        }

        @Override // N4.i.e
        public final void i(int r2) {
                r1 = this;
                N4.v$a r0 = r1.f12935m
                if (r0 == 0) goto La
                int r1 = r1.f12936n
                r0.d(r1, r2)
                return
            La:
                int r0 = r1.l
                int r0 = r0 + r2
                r1.l = r0
                return
        }

        @Override // N4.i.b
        public final java.lang.String j() {
                r0 = this;
                java.lang.String r0 = r0.f12931h
                return r0
        }

        @Override // N4.i.b
        public final java.lang.String k() {
                r0 = this;
                java.lang.String r0 = r0.f12932i
                return r0
        }

        @Override // N4.i.b
        public final void m(java.lang.String r7) {
                r6 = this;
                N4.v$a r0 = r6.f12935m
                if (r0 == 0) goto L18
                int r3 = r6.f12936n
                java.lang.String r6 = "memberRouteId"
                android.os.Bundle r5 = F9.g.d(r6, r7)
                int r2 = r0.f12921d
                int r6 = r2 + 1
                r0.f12921d = r6
                r4 = 0
                r1 = 12
                r0.b(r1, r2, r3, r4, r5)
            L18:
                return
        }

        @Override // N4.i.b
        public final void n(java.lang.String r7) {
                r6 = this;
                N4.v$a r0 = r6.f12935m
                if (r0 == 0) goto L18
                int r3 = r6.f12936n
                java.lang.String r6 = "memberRouteId"
                android.os.Bundle r5 = F9.g.d(r6, r7)
                int r2 = r0.f12921d
                int r6 = r2 + 1
                r0.f12921d = r6
                r4 = 0
                r1 = 13
                r0.b(r1, r2, r3, r4, r5)
            L18:
                return
        }

        @Override // N4.i.b
        public final void o(java.util.ArrayList r7) {
                r6 = this;
                N4.v$a r0 = r6.f12935m
                if (r0 == 0) goto L21
                int r3 = r6.f12936n
                android.os.Bundle r5 = new android.os.Bundle
                r5.<init>()
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>(r7)
                java.lang.String r7 = "memberRouteIds"
                r5.putStringArrayList(r7, r6)
                int r2 = r0.f12921d
                int r6 = r2 + 1
                r0.f12921d = r6
                r4 = 0
                r1 = 14
                r0.b(r1, r2, r3, r4, r5)
            L21:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class f extends N4.i.e implements N4.v.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f12939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f12940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final N4.i.f f12941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f12942d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12943e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f12944f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public N4.v.a f12945g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f12946h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ N4.v f12947i;

        public f(N4.v r1, java.lang.String r2, java.lang.String r3, N4.i.f r4) {
                r0 = this;
                r0.f12947i = r1
                r0.<init>()
                r1 = -1
                r0.f12943e = r1
                r0.f12939a = r2
                r0.f12940b = r3
                r0.f12941c = r4
                return
        }

        @Override // N4.v.b
        public final void a(N4.v.a r7) {
                r6 = this;
                r6.f12945g = r7
                int r3 = r7.f12922e
                int r0 = r3 + 1
                r7.f12922e = r0
                android.os.Bundle r5 = new android.os.Bundle
                r5.<init>()
                java.lang.String r0 = "routeId"
                java.lang.String r1 = r6.f12939a
                r5.putString(r0, r1)
                java.lang.String r0 = "routeGroupId"
                java.lang.String r1 = r6.f12940b
                r5.putString(r0, r1)
                N4.i$f r0 = r6.f12941c
                android.os.Bundle r0 = r0.f12815a
                java.lang.String r1 = "routeControllerOptions"
                r5.putParcelable(r1, r0)
                int r2 = r7.f12921d
                int r0 = r2 + 1
                r7.f12921d = r0
                r4 = 0
                r1 = 3
                r0 = r7
                r0.b(r1, r2, r3, r4, r5)
                r6.f12946h = r3
                boolean r7 = r6.f12942d
                if (r7 == 0) goto L51
                r0.a(r3)
                int r7 = r6.f12943e
                if (r7 < 0) goto L45
                int r1 = r6.f12946h
                r0.c(r1, r7)
                r7 = -1
                r6.f12943e = r7
            L45:
                int r7 = r6.f12944f
                if (r7 == 0) goto L51
                int r1 = r6.f12946h
                r0.d(r1, r7)
                r7 = 0
                r6.f12944f = r7
            L51:
                return
        }

        @Override // N4.v.b
        public final int b() {
                r0 = this;
                int r0 = r0.f12946h
                return r0
        }

        @Override // N4.v.b
        public final void c() {
                r6 = this;
                N4.v$a r0 = r6.f12945g
                if (r0 == 0) goto L18
                int r3 = r6.f12946h
                int r2 = r0.f12921d
                int r1 = r2 + 1
                r0.f12921d = r1
                r1 = 4
                r4 = 0
                r5 = 0
                r0.b(r1, r2, r3, r4, r5)
                r0 = 0
                r6.f12945g = r0
                r0 = 0
                r6.f12946h = r0
            L18:
                return
        }

        @Override // N4.i.e
        public final void d() {
                r2 = this;
                N4.v r0 = r2.f12947i
                java.util.ArrayList<N4.v$b> r1 = r0.l
                r1.remove(r2)
                r2.c()
                r0.l()
                return
        }

        @Override // N4.i.e
        public final void e() {
                r1 = this;
                r0 = 1
                r1.f12942d = r0
                N4.v$a r0 = r1.f12945g
                if (r0 == 0) goto Lc
                int r1 = r1.f12946h
                r0.a(r1)
            Lc:
                return
        }

        @Override // N4.i.e
        public final void f(int r2) {
                r1 = this;
                N4.v$a r0 = r1.f12945g
                if (r0 == 0) goto La
                int r1 = r1.f12946h
                r0.c(r1, r2)
                return
            La:
                r1.f12943e = r2
                r2 = 0
                r1.f12944f = r2
                return
        }

        @Override // N4.i.e
        public final void g() {
                r1 = this;
                r0 = 0
                r1.h(r0)
                return
        }

        @Override // N4.i.e
        public final void h(int r8) {
                r7 = this;
                r0 = 0
                r7.f12942d = r0
                N4.v$a r1 = r7.f12945g
                if (r1 == 0) goto L1a
                int r4 = r7.f12946h
                java.lang.String r7 = "unselectReason"
                android.os.Bundle r6 = F9.f.b(r8, r7)
                int r3 = r1.f12921d
                int r7 = r3 + 1
                r1.f12921d = r7
                r5 = 0
                r2 = 6
                r1.b(r2, r3, r4, r5, r6)
            L1a:
                return
        }

        @Override // N4.i.e
        public final void i(int r2) {
                r1 = this;
                N4.v$a r0 = r1.f12945g
                if (r0 == 0) goto La
                int r1 = r1.f12946h
                r0.d(r1, r2)
                return
            La:
                int r0 = r1.f12944f
                int r0 = r0 + r2
                r1.f12944f = r0
                return
        }
    }

    static {
            java.lang.String r0 = "MediaRouteProviderProxy"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            return
    }

    public v(android.content.Context r2, android.content.ComponentName r3) {
            r1 = this;
            N4.i$d r0 = new N4.i$d
            r0.<init>(r3)
            r1.<init>(r2, r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.l = r2
            r1.f12914j = r3
            N4.v$c r2 = new N4.v$c
            r2.<init>()
            r1.f12915k = r2
            return
    }

    @Override // N4.i
    public final N4.i.b a(java.lang.String r5, N4.i.f r6) {
            r4 = this;
            if (r5 == 0) goto L3b
            N4.k r0 = r4.f12800g
            if (r0 == 0) goto L39
            java.util.List<N4.g> r0 = r0.f12820a
            int r1 = r0.size()
            r2 = 0
        Ld:
            if (r2 >= r1) goto L39
            java.lang.Object r3 = r0.get(r2)
            N4.g r3 = (N4.g) r3
            java.lang.String r3 = r3.d()
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L36
            N4.v$e r0 = new N4.v$e
            r0.<init>(r4, r5, r6)
            java.util.ArrayList<N4.v$b> r5 = r4.l
            r5.add(r0)
            boolean r5 = r4.f12912L
            if (r5 == 0) goto L32
            N4.v$a r5 = r4.f12911H
            r0.a(r5)
        L32:
            r4.l()
            return r0
        L36:
            int r2 = r2 + 1
            goto Ld
        L39:
            r4 = 0
            return r4
        L3b:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "initialMemberRouteId cannot be null."
            r4.<init>(r5)
            throw r4
    }

    @Override // N4.i
    public final N4.i.e c(java.lang.String r2, N4.i.f r3) {
            r1 = this;
            if (r2 == 0) goto L8
            r0 = 0
            N4.v$f r1 = r1.i(r2, r0, r3)
            return r1
        L8:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "routeId cannot be null"
            r1.<init>(r2)
            throw r1
    }

    @Override // N4.i
    public final N4.i.e d(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            if (r2 == 0) goto L13
            if (r3 == 0) goto Lb
            N4.i$f r0 = N4.i.f.f12814b
            N4.v$f r1 = r1.i(r2, r3, r0)
            return r1
        Lb:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "routeGroupId cannot be null"
            r1.<init>(r2)
            throw r1
        L13:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "routeId cannot be null"
            r1.<init>(r2)
            throw r1
    }

    @Override // N4.i
    public final void e(N4.h r8) {
            r7 = this;
            boolean r0 = r7.f12912L
            if (r0 == 0) goto L1b
            N4.v$a r1 = r7.f12911H
            int r3 = r1.f12921d
            int r0 = r3 + 1
            r1.f12921d = r0
            if (r8 == 0) goto L12
            android.os.Bundle r8 = r8.f12792a
        L10:
            r5 = r8
            goto L14
        L12:
            r8 = 0
            goto L10
        L14:
            r4 = 0
            r6 = 0
            r2 = 10
            r1.b(r2, r3, r4, r5, r6)
        L1b:
            r7.l()
            return
    }

    public final void h() {
            r3 = this;
            boolean r0 = r3.f12917y
            if (r0 != 0) goto L1a
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.media.MediaRouteProviderService"
            r0.<init>(r1)
            android.content.ComponentName r1 = r3.f12914j
            r0.setComponent(r1)
            android.content.Context r1 = r3.f12794a     // Catch: java.lang.SecurityException -> L1a
            r2 = 4097(0x1001, float:5.741E-42)
            boolean r0 = r1.bindService(r0, r3, r2)     // Catch: java.lang.SecurityException -> L1a
            r3.f12917y = r0     // Catch: java.lang.SecurityException -> L1a
        L1a:
            return
    }

    public final N4.v.f i(java.lang.String r5, java.lang.String r6, N4.i.f r7) {
            r4 = this;
            N4.k r0 = r4.f12800g
            if (r0 == 0) goto L37
            java.util.List<N4.g> r0 = r0.f12820a
            int r1 = r0.size()
            r2 = 0
        Lb:
            if (r2 >= r1) goto L37
            java.lang.Object r3 = r0.get(r2)
            N4.g r3 = (N4.g) r3
            java.lang.String r3 = r3.d()
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L34
            N4.v$f r0 = new N4.v$f
            r0.<init>(r4, r5, r6, r7)
            java.util.ArrayList<N4.v$b> r5 = r4.l
            r5.add(r0)
            boolean r5 = r4.f12912L
            if (r5 == 0) goto L30
            N4.v$a r5 = r4.f12911H
            r0.a(r5)
        L30:
            r4.l()
            return r0
        L34:
            int r2 = r2 + 1
            goto Lb
        L37:
            r4 = 0
            return r4
    }

    public final void j() {
            r11 = this;
            N4.v$a r0 = r11.f12911H
            if (r0 == 0) goto L48
            r0 = 0
            r11.f(r0)
            r1 = 0
            r11.f12912L = r1
            java.util.ArrayList<N4.v$b> r2 = r11.l
            int r3 = r2.size()
            r4 = r1
        L12:
            if (r4 >= r3) goto L20
            java.lang.Object r5 = r2.get(r4)
            N4.v$b r5 = (N4.v.b) r5
            r5.c()
            int r4 = r4 + 1
            goto L12
        L20:
            N4.v$a r5 = r11.f12911H
            r9 = 0
            r10 = 0
            r6 = 2
            r7 = 0
            r8 = 0
            r5.b(r6, r7, r8, r9, r10)
            N4.v$d r2 = r5.f12919b
            java.lang.ref.WeakReference<N4.v$a> r2 = r2.f12928a
            r2.clear()
            android.os.Messenger r2 = r5.f12918a
            android.os.IBinder r2 = r2.getBinder()
            r2.unlinkToDeath(r5, r1)
            N4.v r1 = r5.f12926i
            N4.u r2 = new N4.u
            r2.<init>(r5)
            N4.v$c r1 = r1.f12915k
            r1.post(r2)
            r11.f12911H = r0
        L48:
            return
    }

    public final void k() {
            r1 = this;
            boolean r0 = r1.f12917y
            if (r0 == 0) goto L13
            r0 = 0
            r1.f12917y = r0
            r1.j()
            android.content.Context r0 = r1.f12794a     // Catch: java.lang.IllegalArgumentException -> L10
            r0.unbindService(r1)     // Catch: java.lang.IllegalArgumentException -> L10
            return
        L10:
            r1.toString()
        L13:
            return
    }

    public final void l() {
            r1 = this;
            boolean r0 = r1.f12916x
            if (r0 == 0) goto L15
            N4.h r0 = r1.f12798e
            if (r0 == 0) goto L9
            goto L11
        L9:
            java.util.ArrayList<N4.v$b> r0 = r1.l
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L15
        L11:
            r1.h()
            return
        L15:
            r1.k()
            return
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName r7, android.os.IBinder r8) {
            r6 = this;
            boolean r7 = r6.f12917y
            if (r7 == 0) goto L44
            r6.j()
            if (r8 == 0) goto Lf
            android.os.Messenger r7 = new android.os.Messenger
            r7.<init>(r8)
            goto L10
        Lf:
            r7 = 0
        L10:
            if (r7 == 0) goto L41
            android.os.IBinder r8 = r7.getBinder()     // Catch: java.lang.NullPointerException -> L41
            if (r8 == 0) goto L41
            N4.v$a r0 = new N4.v$a
            r0.<init>(r6, r7)
            int r2 = r0.f12921d
            int r7 = r2 + 1
            r0.f12921d = r7
            r0.f12924g = r2
            r4 = 0
            r5 = 0
            r1 = 1
            r3 = 4
            boolean r7 = r0.b(r1, r2, r3, r4, r5)
            if (r7 != 0) goto L30
            goto L44
        L30:
            android.os.Messenger r7 = r0.f12918a     // Catch: android.os.RemoteException -> L3d
            android.os.IBinder r7 = r7.getBinder()     // Catch: android.os.RemoteException -> L3d
            r8 = 0
            r7.linkToDeath(r0, r8)     // Catch: android.os.RemoteException -> L3d
            r6.f12911H = r0
            goto L44
        L3d:
            r0.binderDied()
            goto L44
        L41:
            r6.toString()
        L44:
            return
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName r1) {
            r0 = this;
            r0.j()
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Service connection "
            r0.<init>(r1)
            android.content.ComponentName r2 = r2.f12914j
            java.lang.String r2 = r2.flattenToShortString()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

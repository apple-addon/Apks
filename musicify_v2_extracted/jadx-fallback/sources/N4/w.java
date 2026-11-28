package N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f12948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N4.a f12949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Handler f12950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.content.pm.PackageManager f12951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList<N4.v> f12952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final N4.w.a f12955h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final N4.w.b f12956i;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ N4.w f12957a;

        public a(N4.w r1) {
                r0 = this;
                r0.f12957a = r1
                r0.<init>()
                return
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(android.content.Context r1, android.content.Intent r2) {
                r0 = this;
                N4.w r0 = r0.f12957a
                r0.a()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ N4.w f12958a;

        public b(N4.w r1) {
                r0 = this;
                r0.<init>()
                r0.f12958a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                N4.w r0 = r0.f12958a
                r0.a()
                return
        }
    }

    public w(android.content.Context r2, N4.a r3) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f12952e = r0
            N4.w$a r0 = new N4.w$a
            r0.<init>(r1)
            r1.f12955h = r0
            N4.w$b r0 = new N4.w$b
            r0.<init>(r1)
            r1.f12956i = r0
            r1.f12948a = r2
            r1.f12949b = r3
            android.os.Handler r3 = new android.os.Handler
            r3.<init>()
            r1.f12950c = r3
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            r1.f12951d = r2
            return
    }

    public final void a() {
            r15 = this;
            boolean r0 = r15.f12954g
            if (r0 != 0) goto L6
            goto L17b
        L6:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.media.MediaRoute2ProviderService"
            r0.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            android.content.pm.PackageManager r2 = r15.f12951d
            r3 = 0
            java.util.List r0 = r2.queryIntentServices(r0, r3)
            java.util.Iterator r0 = r0.iterator()
        L22:
            boolean r4 = r0.hasNext()
            android.content.Context r5 = r15.f12948a
            if (r4 == 0) goto L47
            java.lang.Object r4 = r0.next()
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            android.content.pm.ServiceInfo r4 = r4.serviceInfo
            boolean r6 = r15.f12953f
            if (r6 == 0) goto L43
            java.lang.String r5 = r5.getPackageName()
            java.lang.String r6 = r4.packageName
            boolean r5 = android.text.TextUtils.equals(r5, r6)
            if (r5 != 0) goto L43
            goto L22
        L43:
            r1.add(r4)
            goto L22
        L47:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r4 = "android.media.MediaRouteProviderService"
            r0.<init>(r4)
            java.util.List r0 = r2.queryIntentServices(r0, r3)
            java.util.Iterator r0 = r0.iterator()
            r2 = r3
        L57:
            boolean r4 = r0.hasNext()
            java.util.ArrayList<N4.v> r6 = r15.f12952e
            r7 = 1
            N4.a r8 = r15.f12949b
            if (r4 == 0) goto L136
            java.lang.Object r4 = r0.next()
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            android.content.pm.ServiceInfo r4 = r4.serviceInfo
            if (r4 != 0) goto L6d
            goto L57
        L6d:
            N4.a r9 = N4.m.f12826c
            if (r9 != 0) goto L73
            r9 = r3
            goto L7b
        L73:
            N4.a r9 = N4.m.c()
            boolean r9 = r9.i()
        L7b:
            if (r9 == 0) goto La9
            boolean r9 = r1.isEmpty()
            if (r9 == 0) goto L84
            goto La9
        L84:
            java.util.Iterator r9 = r1.iterator()
        L88:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto La9
            java.lang.Object r10 = r9.next()
            android.content.pm.ServiceInfo r10 = (android.content.pm.ServiceInfo) r10
            java.lang.String r11 = r4.packageName
            java.lang.String r12 = r10.packageName
            boolean r11 = r11.equals(r12)
            if (r11 == 0) goto L88
            java.lang.String r11 = r4.name
            java.lang.String r10 = r10.name
            boolean r10 = r11.equals(r10)
            if (r10 == 0) goto L88
            goto L57
        La9:
            java.lang.String r9 = r4.packageName
            java.lang.String r10 = r4.name
            int r11 = r6.size()
            r12 = r3
        Lb2:
            if (r12 >= r11) goto Ld4
            java.lang.Object r13 = r6.get(r12)
            N4.v r13 = (N4.v) r13
            android.content.ComponentName r13 = r13.f12914j
            java.lang.String r14 = r13.getPackageName()
            boolean r14 = r14.equals(r9)
            if (r14 == 0) goto Ld1
            java.lang.String r13 = r13.getClassName()
            boolean r13 = r13.equals(r10)
            if (r13 == 0) goto Ld1
            goto Ld5
        Ld1:
            int r12 = r12 + 1
            goto Lb2
        Ld4:
            r12 = -1
        Ld5:
            if (r12 >= 0) goto L100
            N4.v r9 = new N4.v
            android.content.ComponentName r10 = new android.content.ComponentName
            java.lang.String r11 = r4.packageName
            java.lang.String r4 = r4.name
            r10.<init>(r11, r4)
            r9.<init>(r5, r10)
            C2.b r4 = new C2.b
            r4.<init>(r15, r9)
            r9.f12913M = r4
            boolean r4 = r9.f12916x
            if (r4 != 0) goto Lf5
            r9.f12916x = r7
            r9.l()
        Lf5:
            int r4 = r2 + 1
            r6.add(r2, r9)
            r8.a(r9, r3)
        Lfd:
            r2 = r4
            goto L57
        L100:
            if (r12 < r2) goto L57
            java.lang.Object r4 = r6.get(r12)
            N4.v r4 = (N4.v) r4
            boolean r8 = r4.f12916x
            if (r8 != 0) goto L111
            r4.f12916x = r7
            r4.l()
        L111:
            N4.v$a r8 = r4.f12911H
            if (r8 != 0) goto L130
            boolean r8 = r4.f12916x
            if (r8 == 0) goto L127
            N4.h r8 = r4.f12798e
            if (r8 == 0) goto L11e
            goto L128
        L11e:
            java.util.ArrayList<N4.v$b> r8 = r4.l
            boolean r8 = r8.isEmpty()
            if (r8 != 0) goto L127
            goto L128
        L127:
            r7 = r3
        L128:
            if (r7 == 0) goto L130
            r4.k()
            r4.h()
        L130:
            int r4 = r2 + 1
            java.util.Collections.swap(r6, r12, r2)
            goto Lfd
        L136:
            int r15 = r6.size()
            if (r2 >= r15) goto L17b
            int r15 = r6.size()
            int r15 = r15 - r7
        L141:
            if (r15 < r2) goto L17b
            java.lang.Object r0 = r6.get(r15)
            N4.v r0 = (N4.v) r0
            N4.m$f r1 = r8.d(r0)
            r4 = 0
            if (r1 == 0) goto L16a
            r0.getClass()
            N4.m.b()
            r0.f12797d = r4
            r0.g(r4)
            r8.p(r1, r4)
            N4.a$b r5 = r8.f12717a
            r7 = 514(0x202, float:7.2E-43)
            r5.b(r7, r1)
            java.util.ArrayList<N4.m$f> r5 = r8.f12728m
            r5.remove(r1)
        L16a:
            r6.remove(r0)
            r0.f12913M = r4
            boolean r1 = r0.f12916x
            if (r1 == 0) goto L178
            r0.f12916x = r3
            r0.l()
        L178:
            int r15 = r15 + (-1)
            goto L141
        L17b:
            return
    }
}

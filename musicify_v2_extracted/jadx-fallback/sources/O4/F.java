package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f14624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R4.e f14625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Intent f14626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O4.H f14627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList f14628e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.os.Bundle f14630b;

        public a(int r1, android.os.Bundle r2) {
                r0 = this;
                r0.<init>()
                r0.f14629a = r1
                r0.f14630b = r2
                return
        }
    }

    public F(O4.C1812w r5) {
            r4 = this;
            java.lang.String r0 = "navController"
            kotlin.jvm.internal.l.g(r5, r0)
            android.content.Context r0 = r5.f14734a
            r4.<init>()
            r4.f14624a = r0
            R4.e r1 = new R4.e
            r1.<init>(r0)
            r4.f14625b = r1
            I.Y0 r1 = new I.Y0
            r2 = 1
            r1.<init>(r2)
            Fj.i r1 = Fj.p.x(r1, r0)
            I.Z0 r2 = new I.Z0
            r3 = 1
            r2.<init>(r3)
            Fj.e r1 = Fj.t.I(r1, r2)
            java.lang.Object r1 = Fj.t.E(r1)
            android.app.Activity r1 = (android.app.Activity) r1
            if (r1 == 0) goto L39
            android.content.Intent r2 = new android.content.Intent
            java.lang.Class r1 = r1.getClass()
            r2.<init>(r0, r1)
            goto L4c
        L39:
            android.content.pm.PackageManager r1 = r0.getPackageManager()
            java.lang.String r0 = r0.getPackageName()
            android.content.Intent r2 = r1.getLaunchIntentForPackage(r0)
            if (r2 != 0) goto L4c
            android.content.Intent r2 = new android.content.Intent
            r2.<init>()
        L4c:
            r0 = 268468224(0x10008000, float:2.5342157E-29)
            r2.addFlags(r0)
            r4.f14626c = r2
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.f14628e = r0
            R4.m r5 = r5.f14735b
            O4.H r5 = r5.g()
            r4.f14627d = r5
            return
    }

    public final p215k2.x a() {
            r10 = this;
            O4.H r0 = r10.f14627d
            if (r0 == 0) goto Lae
            java.util.ArrayList r1 = r10.f14628e
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto La6
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r1 = r1.iterator()
            r4 = 0
        L1b:
            boolean r5 = r1.hasNext()
            r6 = 0
            if (r5 == 0) goto L6e
            java.lang.Object r5 = r1.next()
            O4.F$a r5 = (O4.F.a) r5
            int r7 = r5.f14629a
            O4.G r8 = r10.b(r7)
            if (r8 == 0) goto L4a
            int[] r4 = r8.e(r4)
            int r7 = r4.length
        L35:
            if (r6 >= r7) goto L48
            r9 = r4[r6]
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r2.add(r9)
            android.os.Bundle r9 = r5.f14630b
            r3.add(r9)
            int r6 = r6 + 1
            goto L35
        L48:
            r4 = r8
            goto L1b
        L4a:
            int r1 = O4.G.f14631f
            R4.e r10 = r10.f14625b
            java.lang.String r10 = O4.G.a.a(r10, r7)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Navigation destination "
            r2.<init>(r3)
            r2.append(r10)
            java.lang.String r10 = " cannot be found in the navigation graph "
            r2.append(r10)
            r2.append(r0)
            java.lang.String r10 = r2.toString()
            r1.<init>(r10)
            throw r1
        L6e:
            int[] r0 = p042bi.v.L0(r2)
            android.content.Intent r1 = r10.f14626c
            java.lang.String r2 = "android-support-nav:controller:deepLinkIds"
            r1.putExtra(r2, r0)
            java.lang.String r0 = "android-support-nav:controller:deepLinkArgs"
            r1.putParcelableArrayListExtra(r0, r3)
            k2.x r0 = new k2.x
            android.content.Context r10 = r10.f14624a
            r0.<init>(r10)
            android.content.Intent r10 = new android.content.Intent
            r10.<init>(r1)
            r0.d(r10)
            java.util.ArrayList<android.content.Intent> r10 = r0.f61837a
            int r2 = r10.size()
        L93:
            if (r6 >= r2) goto La5
            java.lang.Object r3 = r10.get(r6)
            android.content.Intent r3 = (android.content.Intent) r3
            if (r3 == 0) goto La2
            java.lang.String r4 = "android-support-nav:controller:deepLinkIntent"
            r3.putExtra(r4, r1)
        La2:
            int r6 = r6 + 1
            goto L93
        La5:
            return r0
        La6:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "You must call setDestination() or addDestination() before constructing the deep link"
            r10.<init>(r0)
            throw r10
        Lae:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "You must call setGraph() before constructing the deep link"
            r10.<init>(r0)
            throw r10
    }

    public final O4.G b(int r4) {
            r3 = this;
            bi.l r0 = new bi.l
            r0.<init>()
            O4.H r3 = r3.f14627d
            kotlin.jvm.internal.l.d(r3)
            r0.addLast(r3)
        Ld:
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L3d
            java.lang.Object r3 = r0.removeFirst()
            O4.G r3 = (O4.G) r3
            R4.o r1 = r3.f14633b
            int r1 = r1.f16919e
            if (r1 != r4) goto L20
            return r3
        L20:
            boolean r1 = r3 instanceof O4.H
            if (r1 == 0) goto Ld
            O4.H r3 = (O4.H) r3
            java.util.Iterator r3 = r3.iterator()
        L2a:
            r1 = r3
            R4.p r1 = (R4.p) r1
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Ld
            java.lang.Object r1 = r1.next()
            O4.G r1 = (O4.G) r1
            r0.addLast(r1)
            goto L2a
        L3d:
            r3 = 0
            return r3
    }

    public final void c() {
            r4 = this;
            java.util.ArrayList r0 = r4.f14628e
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3a
            java.lang.Object r1 = r0.next()
            O4.F$a r1 = (O4.F.a) r1
            int r1 = r1.f14629a
            O4.G r2 = r4.b(r1)
            if (r2 == 0) goto L1b
            goto L6
        L1b:
            int r0 = O4.G.f14631f
            R4.e r0 = r4.f14625b
            java.lang.String r0 = O4.G.a.a(r0, r1)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Navigation destination "
            java.lang.String r3 = " cannot be found in the navigation graph "
            java.lang.StringBuilder r0 = H.C1151a.h(r2, r0, r3)
            O4.H r4 = r4.f14627d
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r1.<init>(r4)
            throw r1
        L3a:
            return
    }
}

package p495y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements jk.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.text.SimpleDateFormat f85104a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.Map<java.lang.String, java.lang.String> f85105b = null;

    static {
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy-MM-dd HH:mm:ss ZZZ"
            java.util.Locale r2 = java.util.Locale.US
            r0.<init>(r1, r2)
            p495y9.c.f85104a = r0
            java.lang.String r0 = "v1"
            java.lang.String r1 = "/v1/"
            java.util.Map r0 = F9.d.a(r0, r1)
            p495y9.c.f85105b = r0
            return
    }

    public static java.lang.String b(jk.A r14, java.util.Map r15) {
            java.lang.String r0 = c(r14)
            int r1 = r0.length()
            if (r1 <= 0) goto L1b
            java.lang.String r1 = "POST"
            java.lang.String r2 = r14.f61279b
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L1b
            boolean r1 = e(r14)
            if (r1 == 0) goto L1b
            return r0
        L1b:
            java.lang.String r0 = "headers"
            java.lang.Object r0 = r15.get(r0)
            boolean r1 = r0 instanceof java.util.Collection
            r2 = 0
            if (r1 == 0) goto L29
            java.util.Collection r0 = (java.util.Collection) r0
            goto L2a
        L29:
            r0 = r2
        L2a:
            r1 = 0
            if (r0 == 0) goto L36
            java.lang.String[] r3 = new java.lang.String[r1]
            java.lang.Object[] r0 = r0.toArray(r3)
            java.lang.String[] r0 = (java.lang.String[]) r0
            goto L37
        L36:
            r0 = r2
        L37:
            java.lang.String r3 = ""
            if (r0 == 0) goto L72
            int r4 = r0.length
            if (r4 != 0) goto L3f
            goto L72
        L3f:
            java.util.ArrayList r5 = new java.util.ArrayList
            int r4 = r0.length
            r5.<init>(r4)
            int r4 = r0.length
            r6 = r1
        L47:
            if (r6 >= r4) goto L66
            r7 = r0[r6]
            jk.t r8 = r14.f61280c
            java.lang.String r7 = r8.d(r7)
            if (r7 == 0) goto L5c
            java.lang.CharSequence r7 = Gj.A.k0(r7)
            java.lang.String r7 = r7.toString()
            goto L5d
        L5c:
            r7 = r2
        L5d:
            if (r7 != 0) goto L60
            r7 = r3
        L60:
            r5.add(r7)
            int r6 = r6 + 1
            goto L47
        L66:
            r8 = 0
            r10 = 62
            java.lang.String r6 = ""
            r7 = 0
            r9 = 0
            java.lang.String r0 = p042bi.v.j0(r5, r6, r7, r8, r9, r10)
            goto L73
        L72:
            r0 = r3
        L73:
            java.lang.String r4 = "fields"
            java.lang.Object r4 = r15.get(r4)
            boolean r5 = r4 instanceof java.util.Collection
            if (r5 == 0) goto L80
            java.util.Collection r4 = (java.util.Collection) r4
            goto L81
        L80:
            r4 = r2
        L81:
            if (r4 == 0) goto L8c
            java.lang.String[] r5 = new java.lang.String[r1]
            java.lang.Object[] r4 = r4.toArray(r5)
            java.lang.String[] r4 = (java.lang.String[]) r4
            goto L8d
        L8c:
            r4 = r2
        L8d:
            jk.u r14 = r14.f61278a
            if (r4 == 0) goto L103
            int r5 = r4.length
            if (r5 != 0) goto L96
            goto L103
        L96:
            java.util.ArrayList r6 = new java.util.ArrayList
            int r5 = r4.length
            r6.<init>(r5)
            int r5 = r4.length
            r7 = r1
        L9e:
            if (r7 >= r5) goto Lf7
            r8 = r4[r7]
            r14.getClass()
            java.lang.String r9 = "name"
            kotlin.jvm.internal.l.g(r8, r9)
            java.util.ArrayList r9 = r14.f61458g
            if (r9 != 0) goto Lb0
        Lae:
            r8 = r2
            goto Le2
        Lb0:
            int r10 = r9.size()
            ui.f r10 = p425ui.j.n(r1, r10)
            r11 = 2
            ui.d r10 = p425ui.j.m(r11, r10)
            int r11 = r10.f76976a
            int r12 = r10.f76977b
            int r10 = r10.f76978c
            if (r10 <= 0) goto Lc7
            if (r11 <= r12) goto Lcb
        Lc7:
            if (r10 >= 0) goto Lae
            if (r12 > r11) goto Lae
        Lcb:
            java.lang.Object r13 = r9.get(r11)
            boolean r13 = r8.equals(r13)
            if (r13 == 0) goto Lde
            int r11 = r11 + 1
            java.lang.Object r8 = r9.get(r11)
            java.lang.String r8 = (java.lang.String) r8
            goto Le2
        Lde:
            if (r11 == r12) goto Lae
            int r11 = r11 + r10
            goto Lcb
        Le2:
            if (r8 == 0) goto Led
            java.lang.CharSequence r8 = Gj.A.k0(r8)
            java.lang.String r8 = r8.toString()
            goto Lee
        Led:
            r8 = r2
        Lee:
            if (r8 != 0) goto Lf1
            r8 = r3
        Lf1:
            r6.add(r8)
            int r7 = r7 + 1
            goto L9e
        Lf7:
            r9 = 0
            r11 = 62
            java.lang.String r7 = ""
            r8 = 0
            r10 = 0
            java.lang.String r1 = p042bi.v.j0(r6, r7, r8, r9, r10, r11)
            goto L104
        L103:
            r1 = r3
        L104:
            java.lang.String r4 = "path"
            java.lang.Object r15 = r15.get(r4)
            boolean r4 = r15 instanceof java.lang.Boolean
            if (r4 == 0) goto L111
            r2 = r15
            java.lang.Boolean r2 = (java.lang.Boolean) r2
        L111:
            java.lang.String r14 = r14.b()
            java.lang.Boolean r15 = java.lang.Boolean.TRUE
            boolean r15 = kotlin.jvm.internal.l.c(r2, r15)
            if (r15 == 0) goto L11e
            r3 = r14
        L11e:
            java.lang.String r14 = J3.C1334e.a(r0, r1, r3)
            return r14
    }

    public static java.lang.String c(jk.A r3) {
            jk.C r3 = r3.f61281d
            if (r3 != 0) goto L5
            goto L1b
        L5:
            wk.f r0 = new wk.f     // Catch: java.lang.Exception -> L1b
            r0.<init>()     // Catch: java.lang.Exception -> L1b
            r3.c(r0)     // Catch: java.lang.Exception -> L1b
            java.lang.String r3 = new java.lang.String     // Catch: java.lang.Exception -> L1b
            long r1 = r0.f82414b     // Catch: java.lang.Exception -> L1b
            byte[] r0 = r0.n(r1)     // Catch: java.lang.Exception -> L1b
            java.nio.charset.Charset r1 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L1b
            r3.<init>(r0, r1)     // Catch: java.lang.Exception -> L1b
            return r3
        L1b:
            java.lang.String r3 = ""
            return r3
    }

    public static java.util.Map d(jk.u r13) {
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            r1 = 0
            if (r0 == 0) goto Lc
            com.apple.android.music.storeapi.model.Bag r0 = r0.getBag()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            java.lang.String r2 = "signed-actions"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            java.util.ArrayList r2 = p042bi.o.v(r2)
            java.util.ArrayList r3 = r13.f61457f
            int r4 = r3.size()
            r5 = 2
            r6 = 0
            if (r4 >= r5) goto L22
            goto L6e
        L22:
            java.lang.Object r4 = p042bi.v.l0(r3)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r13 = r13.b()
            java.lang.String r5 = "/v1/me/social/"
            boolean r7 = Gj.w.E(r13, r5, r6)
            if (r7 == 0) goto L3d
            java.lang.String[] r13 = new java.lang.String[]{r5, r4}
            java.util.List r3 = p042bi.o.t(r13)
            goto L6e
        L3d:
            java.lang.String r5 = "/v1/social/"
            boolean r13 = Gj.w.E(r13, r5, r6)
            if (r13 == 0) goto L4e
            java.lang.String[] r13 = new java.lang.String[]{r5, r4}
            java.util.List r3 = p042bi.o.t(r13)
            goto L6e
        L4e:
            java.util.List r13 = p042bi.v.W(r3)
            r7 = r13
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            r10 = 0
            r12 = 62
            java.lang.String r8 = "/"
            r9 = 0
            r11 = 0
            java.lang.String r13 = p042bi.v.j0(r7, r8, r9, r10, r11, r12)
            java.lang.String r3 = "/"
            java.lang.String r13 = F9.j.c(r3, r13, r3)
            java.lang.String[] r13 = new java.lang.String[]{r13, r4}
            java.util.List r3 = p042bi.o.t(r13)
        L6e:
            java.util.Collection r3 = (java.util.Collection) r3
            r2.addAll(r3)
            java.util.ArrayList r13 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r2, r3)
            r13.<init>(r3)
            java.util.Iterator r2 = r2.iterator()
        L82:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto La4
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.util.Map<java.lang.String, java.lang.String> r4 = p495y9.c.f85105b
            java.lang.Object r4 = r4.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto La0
            int r5 = r4.length()
            if (r5 != 0) goto L9f
            goto La0
        L9f:
            r3 = r4
        La0:
            r13.add(r3)
            goto L82
        La4:
            r13.toString()
            if (r0 == 0) goto Lba
            bi.y r1 = p042bi.y.f36259a
            java.lang.String[] r2 = new java.lang.String[r6]
            java.lang.Object[] r13 = r13.toArray(r2)
            java.lang.String[] r13 = (java.lang.String[]) r13
            java.lang.Object r13 = r0.valueFromPath(r1, r13)
            java.util.Map r13 = (java.util.Map) r13
            return r13
        Lba:
            return r1
    }

    public static boolean e(jk.A r3) {
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto L46
            com.apple.android.music.storeapi.model.Bag r0 = r0.getBag()
            if (r0 != 0) goto Ld
            goto L46
        Ld:
            r1 = 0
            java.lang.String r2 = "sign-sap-request"
            java.lang.Object r0 = r0.valueFromPath(r1, r2)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L19
            goto L46
        L19:
            jk.u r3 = r3.f61278a     // Catch: java.lang.Throwable -> L22
            java.lang.String r3 = r3.f61460i     // Catch: java.lang.Throwable -> L22
            android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch: java.lang.Throwable -> L22
            goto L27
        L22:
            r3 = move-exception
            ai.q$a r3 = p020ai.r.a(r3)
        L27:
            boolean r2 = r3 instanceof ai.q.a
            if (r2 == 0) goto L2c
            goto L2d
        L2c:
            r1 = r3
        L2d:
            android.net.Uri r1 = (android.net.Uri) r1
            if (r1 != 0) goto L32
            goto L46
        L32:
            ob.e r3 = new ob.e
            lb.b r2 = D1.v.e()
            lb.b$b r2 = r2.h()
            com.apple.android.music.foothill.impl.e r2 = r2.f64311b
            r3.<init>(r2)
            boolean r3 = p301ob.e.i(r1, r0)
            return r3
        L46:
            r3 = 0
            return r3
    }

    @Override // jk.v
    public final jk.D a(ok.f r7) {
            r6 = this;
            java.lang.System.currentTimeMillis()
            lb.b r6 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r6 = r6.d()
            com.apple.android.music.storeapi.model.BagConfig r6 = r6.lastBagConfig()
            jk.A r0 = r7.f67438e
            if (r6 == 0) goto Ld5
            boolean r6 = r6.getHasSignedActions()
            r1 = 1
            if (r6 != r1) goto Ld5
            java.lang.String r6 = r0.f61279b
            java.lang.String r1 = "GET"
            boolean r1 = r6.contentEquals(r1)
            java.lang.String r2 = "POST"
            if (r1 != 0) goto L44
            boolean r1 = r6.contentEquals(r2)
            if (r1 != 0) goto L44
            java.lang.String r1 = "PUT"
            boolean r1 = r6.contentEquals(r1)
            if (r1 != 0) goto L44
            java.lang.String r1 = "DELETE"
            boolean r1 = r6.contentEquals(r1)
            if (r1 != 0) goto L44
            java.lang.String r1 = "PATCH"
            boolean r6 = r6.contentEquals(r1)
            if (r6 == 0) goto Ld5
        L44:
            jk.u r6 = r0.f61278a
            java.util.Map r6 = d(r6)
            if (r6 == 0) goto Ld5
            jk.A$a r6 = r0.b()
            java.text.SimpleDateFormat r0 = p495y9.c.f85104a
            java.util.Date r1 = new java.util.Date
            r1.<init>()
            java.lang.String r0 = r0.format(r1)
            java.lang.String r1 = "format(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r1 = "X-Request-TimeStamp"
            r6.a(r1, r0)
            jk.A r0 = r6.b()
            jk.u r6 = r0.f61278a
            java.util.Map r6 = d(r6)
            java.lang.String r1 = ""
            ei.f r3 = p108ei.f.f57341a
            r4 = 0
            if (r6 == 0) goto L99
            boolean r5 = r6.isEmpty()
            if (r5 == 0) goto L7d
            goto L99
        L7d:
            java.util.Set r2 = r6.keySet()
            java.util.Objects.toString(r2)
            java.lang.String r6 = b(r0, r6)     // Catch: R8.b -> Lbf
            y9.b r2 = new y9.b     // Catch: R8.b -> Lbf
            r2.<init>(r6, r4)     // Catch: R8.b -> Lbf
            java.lang.Object r6 = Nj.C1699g.d(r3, r2)     // Catch: R8.b -> Lbf
            java.lang.String r6 = (java.lang.String) r6     // Catch: R8.b -> Lbf
            if (r6 != 0) goto L96
            goto L97
        L96:
            r1 = r6
        L97:
            r4 = r1
            goto Lbf
        L99:
            java.lang.String r6 = r0.f61279b
            boolean r6 = kotlin.jvm.internal.l.c(r6, r2)
            if (r6 == 0) goto Lbf
            boolean r6 = e(r0)
            if (r6 == 0) goto Lbf
            java.lang.String r6 = c(r0)
            int r2 = r6.length()
            if (r2 <= 0) goto Lbf
            y9.b r2 = new y9.b     // Catch: R8.b -> Lbf
            r2.<init>(r6, r4)     // Catch: R8.b -> Lbf
            java.lang.Object r6 = Nj.C1699g.d(r3, r2)     // Catch: R8.b -> Lbf
            java.lang.String r6 = (java.lang.String) r6     // Catch: R8.b -> Lbf
            if (r6 != 0) goto L96
            goto L97
        Lbf:
            if (r4 == 0) goto Ld5
            int r6 = r4.length()
            if (r6 != 0) goto Lc8
            goto Ld5
        Lc8:
            jk.A$a r6 = r0.b()
            java.lang.String r0 = "X-Apple-ActionSignature"
            r6.a(r0, r4)
            jk.A r0 = r6.b()
        Ld5:
            jk.D r6 = r7.b(r0)
            jk.A r7 = r6.f61293a
            jk.u r7 = r7.f61278a
            java.lang.System.currentTimeMillis()
            return r6
    }
}

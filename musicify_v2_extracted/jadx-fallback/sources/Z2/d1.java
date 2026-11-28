package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d1 {
    public static final void a(java.util.ArrayList r2) {
            if (r2 == 0) goto L9
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L9
            goto L23
        L9:
            java.util.Iterator r2 = r2.iterator()
        Ld:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L23
            java.lang.Object r0 = r2.next()
            X2.k r0 = (X2.k) r0
            boolean r1 = r0 instanceof Z2.Q
            if (r1 == 0) goto Ld
            Z2.Q r0 = (Z2.Q) r0
            r0.getClass()
            goto Ld
        L23:
            return
    }

    public static final void b(android.widget.RemoteViews r3, Z2.o1 r4, Z2.C2788x0 r5, java.util.ArrayList r6) {
            r0 = 10
            java.util.List r6 = p042bi.v.G0(r6, r0)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            r0 = 0
        Ld:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L2b
            java.lang.Object r1 = r6.next()
            int r2 = r0 + 1
            if (r0 < 0) goto L26
            X2.k r1 = (X2.k) r1
            Z2.o1 r0 = r4.b(r5, r0)
            d(r3, r0, r1)
            r0 = r2
            goto Ld
        L26:
            p042bi.o.z()
            r3 = 0
            throw r3
        L2b:
            return
    }

    public static final java.lang.String c(long r2) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L2e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            float r1 = O1.h.c(r2)
            java.lang.String r1 = O1.f.g(r1)
            r0.append(r1)
            r1 = 120(0x78, float:1.68E-43)
            r0.append(r1)
            float r2 = O1.h.b(r2)
            java.lang.String r2 = O1.f.g(r2)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
        L2e:
            java.lang.String r2 = "Unspecified"
            return r2
    }

    public static final void d(android.widget.RemoteViews r35, Z2.o1 r36, X2.k r37) {
            r0 = r37
            boolean r1 = r0 instanceof p135g3.n
            if (r1 == 0) goto L5b
            r7 = r0
            g3.n r7 = (p135g3.n) r7
            Z2.G0 r2 = Z2.G0.Box
            java.util.ArrayList r0 = r7.f25531c
            int r3 = r0.size()
            X2.s r4 = r7.f58572d
            g3.a r0 = r7.f58573e
            int r1 = r0.f58552a
            g3.a$a r5 = new g3.a$a
            r5.<init>(r1)
            g3.a$b r6 = new g3.a$b
            int r0 = r0.f58553b
            r6.<init>(r0)
            r0 = r35
            r1 = r36
            Z2.x0 r2 = Z2.D0.b(r0, r1, r2, r3, r4, r5, r6)
            r3 = r1
            r1 = r0
            X2.s r0 = r7.f58572d
            Z2.C2787x.a(r3, r1, r0, r2)
            java.util.ArrayList r0 = r7.f25531c
            java.util.Iterator r4 = r0.iterator()
        L38:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L57
            java.lang.Object r5 = r4.next()
            X2.k r5 = (X2.k) r5
            X2.s r6 = r5.a()
            Z2.a r8 = new Z2.a
            g3.a r9 = r7.f58573e
            r8.<init>(r9)
            X2.s r6 = r6.d(r8)
            r5.c(r6)
            goto L38
        L57:
            b(r1, r3, r2, r0)
            return
        L5b:
            r1 = r35
            r3 = r36
            boolean r2 = r0 instanceof X2.l
            r10 = 31
            r11 = 0
            r7 = 16
            if (r2 == 0) goto Ld5
            r8 = r0
            X2.l r8 = (X2.l) r8
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r10) goto Lcd
            Z2.G0 r0 = Z2.G0.Button
            X2.s r2 = r8.f25521d
            Z2.x0 r9 = Z2.D0.c(r1, r3, r0, r2)
            java.lang.String r3 = r8.f25532a
            l3.f r4 = r8.f25533b
            int r5 = r8.f25534c
            r6 = 16
            int r2 = r9.f27924a
            r0 = r1
            r1 = r36
            p093e3.d.a(r0, r1, r2, r3, r4, r5, r6)
            r3 = r1
            r1 = r0
            X2.s r0 = r8.f25521d
            boolean r2 = r8.f25522e
            Z2.U r4 = new Z2.U
            r4.<init>(r2)
            X2.s r0 = r0.d(r4)
            float r2 = (float) r7
            X2.s r0 = Z2.H.a(r0, r2)
            r8.f25521d = r0
            Z2.c1 r4 = Z2.c1.f27739a
            java.lang.Object r0 = r0.b(r11, r4)
            if (r0 != 0) goto Lc7
            X2.s r0 = r8.f25521d
            r4 = 8
            float r4 = (float) r4
            g3.u r10 = new g3.u
            g3.s r11 = p135g3.t.e(r2)
            g3.s r12 = p135g3.t.e(r4)
            g3.s r13 = p135g3.t.e(r2)
            g3.s r14 = p135g3.t.e(r4)
            r15 = 9
            r10.<init>(r11, r12, r13, r14, r15)
            X2.s r0 = r0.d(r10)
            r8.f25521d = r0
        Lc7:
            X2.s r0 = r8.f25521d
            Z2.C2787x.a(r3, r1, r0, r9)
            return
        Lcd:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Buttons in Android R and below are emulated using a EmittableBox containing the text."
            r0.<init>(r1)
            throw r0
        Ld5:
            boolean r2 = r0 instanceof p135g3.p
            java.lang.String r8 = "setGravity"
            r12 = 1
            r9 = 80
            r13 = 48
            r14 = 8388613(0x800005, float:1.175495E-38)
            r15 = 8388611(0x800003, float:1.1754948E-38)
            r4 = 2
            if (r2 == 0) goto L176
            r11 = r0
            g3.p r11 = (p135g3.p) r11
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r10) goto Lfa
            X2.s r0 = r11.f58577d
            boolean r0 = Z2.X0.a(r0)
            if (r0 == 0) goto Lfa
            Z2.G0 r0 = Z2.G0.RadioRow
        Lf8:
            r2 = r0
            goto Lfd
        Lfa:
            Z2.G0 r0 = Z2.G0.Row
            goto Lf8
        Lfd:
            java.util.ArrayList r0 = r11.f25531c
            int r0 = r0.size()
            r5 = r4
            X2.s r4 = r11.f58577d
            int r6 = r11.f58579f
            g3.a$b r10 = new g3.a$b
            r10.<init>(r6)
            r6 = r5
            r5 = 0
            r34 = r3
            r3 = r0
            r0 = r1
            r1 = r34
            r34 = r10
            r10 = r6
            r6 = r34
            Z2.x0 r2 = Z2.D0.b(r0, r1, r2, r3, r4, r5, r6)
            int r1 = r11.f58578e
            int r3 = r11.f58579f
            if (r1 != 0) goto L126
        L124:
            r14 = r15
            goto L131
        L126:
            if (r1 != r10) goto L129
            goto L131
        L129:
            if (r1 != r12) goto L12d
            r14 = r12
            goto L131
        L12d:
            p135g3.C4987a.C0691a.b(r1)
            goto L124
        L131:
            if (r3 != 0) goto L135
        L133:
            r7 = r13
            goto L140
        L135:
            if (r3 != r10) goto L139
            r7 = r9
            goto L140
        L139:
            if (r3 != r12) goto L13c
            goto L140
        L13c:
            p135g3.C4987a.b.b(r3)
            goto L133
        L140:
            r1 = r14 | r7
            int r3 = r2.f27924a
            r0.setInt(r3, r8, r1)
            r5 = 0
            r9 = 61439(0xefff, float:8.6094E-41)
            r1 = 0
            r3 = r2
            r2 = 0
            r4 = r3
            r3 = 0
            r7 = r4
            r4 = 0
            r8 = r7
            r7 = 0
            r10 = r8
            r8 = 0
            r12 = r10
            r10 = r0
            r0 = r36
            Z2.o1 r1 = Z2.o1.a(r0, r1, r2, r3, r4, r5, r7, r8, r9)
            r3 = r0
            X2.s r0 = r11.f58577d
            Z2.C2787x.a(r1, r10, r0, r12)
            java.util.ArrayList r0 = r11.f25531c
            b(r10, r3, r12, r0)
            X2.s r1 = r11.f58577d
            boolean r1 = Z2.X0.a(r1)
            if (r1 == 0) goto L865
            a(r0)
            return
        L176:
            r5 = r4
            boolean r1 = r0 instanceof p135g3.o
            if (r1 == 0) goto L202
            r11 = r0
            g3.o r11 = (p135g3.o) r11
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r10) goto L18e
            X2.s r0 = r11.f58574d
            boolean r0 = Z2.X0.a(r0)
            if (r0 == 0) goto L18e
            Z2.G0 r0 = Z2.G0.RadioColumn
        L18c:
            r2 = r0
            goto L191
        L18e:
            Z2.G0 r0 = Z2.G0.Column
            goto L18c
        L191:
            java.util.ArrayList r0 = r11.f25531c
            int r0 = r0.size()
            X2.s r4 = r11.f58574d
            int r1 = r11.f58576f
            r6 = r5
            g3.a$a r5 = new g3.a$a
            r5.<init>(r1)
            r10 = r6
            r6 = 0
            r1 = r3
            r3 = r0
            r0 = r35
            Z2.x0 r2 = Z2.D0.b(r0, r1, r2, r3, r4, r5, r6)
            int r1 = r11.f58576f
            int r3 = r11.f58575e
            if (r1 != 0) goto L1b3
        L1b1:
            r14 = r15
            goto L1be
        L1b3:
            if (r1 != r10) goto L1b6
            goto L1be
        L1b6:
            if (r1 != r12) goto L1ba
            r14 = r12
            goto L1be
        L1ba:
            p135g3.C4987a.C0691a.b(r1)
            goto L1b1
        L1be:
            if (r3 != 0) goto L1c2
        L1c0:
            r7 = r13
            goto L1cd
        L1c2:
            if (r3 != r10) goto L1c6
            r7 = r9
            goto L1cd
        L1c6:
            if (r3 != r12) goto L1c9
            goto L1cd
        L1c9:
            p135g3.C4987a.b.b(r3)
            goto L1c0
        L1cd:
            r1 = r14 | r7
            int r3 = r2.f27924a
            r0.setInt(r3, r8, r1)
            r5 = 0
            r9 = 61439(0xefff, float:8.6094E-41)
            r1 = 0
            r3 = r2
            r2 = 0
            r4 = r3
            r3 = 0
            r7 = r4
            r4 = 0
            r8 = r7
            r7 = 0
            r10 = r8
            r8 = 0
            r13 = r0
            r0 = r36
            Z2.o1 r1 = Z2.o1.a(r0, r1, r2, r3, r4, r5, r7, r8, r9)
            r3 = r0
            X2.s r0 = r11.f58574d
            Z2.C2787x.a(r1, r13, r0, r10)
            java.util.ArrayList r0 = r11.f25531c
            b(r13, r3, r10, r0)
            X2.s r1 = r11.f58574d
            boolean r1 = Z2.X0.a(r1)
            if (r1 == 0) goto L865
            a(r0)
            return
        L202:
            r13 = r35
            boolean r1 = r0 instanceof p236l3.a
            if (r1 == 0) goto L229
            r7 = r0
            l3.a r7 = (p236l3.a) r7
            Z2.G0 r0 = Z2.G0.Text
            X2.s r1 = r7.f63407d
            Z2.x0 r8 = Z2.D0.c(r13, r3, r0, r1)
            java.lang.String r3 = r7.f25532a
            l3.f r4 = r7.f25533b
            int r5 = r7.f25534c
            r6 = 48
            int r2 = r8.f27924a
            r1 = r36
            r0 = r13
            p093e3.d.a(r0, r1, r2, r3, r4, r5, r6)
            X2.s r0 = r7.f63407d
            Z2.C2787x.a(r1, r13, r0, r8)
            return
        L229:
            r1 = r3
            boolean r2 = r0 instanceof p027b3.c
            g3.a r3 = p135g3.C4987a.f58548e
            if (r2 == 0) goto L256
            b3.c r0 = (p027b3.c) r0
            java.util.ArrayList r2 = r0.f25531c
            int r2 = r2.size()
            if (r2 != r12) goto L24e
            g3.a r2 = r0.f25528d
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L24e
            java.util.ArrayList r0 = r0.f25531c
            java.lang.Object r0 = p042bi.v.b0(r0)
            X2.k r0 = (X2.k) r0
            d(r13, r1, r0)
            return
        L24e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Lazy list items can only have a single child align at the center start of the view. The normalization of the composition tree failed."
            r0.<init>(r1)
            throw r0
        L256:
            boolean r2 = r0 instanceof p027b3.a
            r15 = 1048576(0x100000, float:1.469368E-39)
            r4 = 0
            long r6 = r1.f27850j
            Z2.z0 r8 = r1.f27844d
            boolean r9 = r1.f27846f
            android.content.Context r5 = r1.f27841a
            java.lang.String r10 = "Glance does not support nested list views."
            r14 = 184549384(0xb000008, float:2.4651927E-32)
            if (r2 == 0) goto L376
            b3.a r0 = (p027b3.a) r0
            Z2.G0 r2 = Z2.G0.List
            X2.s r3 = r0.f35001d
            Z2.x0 r2 = Z2.D0.c(r13, r1, r2, r3)
            if (r9 != 0) goto L370
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
            android.app.PendingIntent r3 = android.app.PendingIntent.getActivity(r5, r4, r3, r14, r11)
            r5 = r6
            int r7 = r2.f27924a
            r13.setPendingIntentTemplate(r7, r3)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            r3 = r4
            r4 = 0
            r9 = 64479(0xfbdf, float:9.0354E-41)
            r1 = 0
            r16 = r2
            r2 = 0
            r17 = r3
            r3 = 0
            r18 = r5
            r5 = 0
            r20 = r8
            r8 = 0
            r12 = r0
            r21 = r11
            r22 = r16
            r11 = r20
            r0 = r36
            Z2.o1 r23 = Z2.o1.a(r0, r1, r2, r3, r4, r5, r7, r8, r9)
            r1 = r0
            java.util.ArrayList r0 = r12.f25531c
            java.util.Iterator r0 = r0.iterator()
            r4 = 0
            r30 = 0
        L2b9:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L314
            java.lang.Object r2 = r0.next()
            int r3 = r30 + 1
            if (r30 < 0) goto L310
            X2.k r2 = (X2.k) r2
            java.lang.String r5 = "null cannot be cast to non-null type androidx.glance.appwidget.lazy.EmittableLazyListItem"
            kotlin.jvm.internal.l.e(r2, r5)
            r5 = r2
            b3.c r5 = (p027b3.c) r5
            long r5 = r5.f35004f
            java.util.concurrent.atomic.AtomicInteger r8 = new java.util.concurrent.atomic.AtomicInteger
            r8.<init>(r15)
            r27 = 0
            r32 = 64447(0xfbbf, float:9.031E-41)
            r24 = 0
            r26 = 0
            r28 = 0
            r31 = 0
            r25 = r8
            Z2.o1 r8 = Z2.o1.a(r23, r24, r25, r26, r27, r28, r30, r31, r32)
            java.util.List r9 = Bd.c.l(r2)
            int r2 = r11.a(r2)
            android.widget.RemoteViews r2 = e(r8, r9, r2)
            java.lang.Long r8 = java.lang.Long.valueOf(r5)
            r10.add(r8)
            r14.add(r2)
            if (r4 != 0) goto L30c
            r8 = -4611686018427387904(0xc000000000000000, double:-2.0)
            int r2 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r2 <= 0) goto L30a
            goto L30c
        L30a:
            r4 = 0
            goto L30d
        L30c:
            r4 = 1
        L30d:
            r30 = r3
            goto L2b9
        L310:
            p042bi.o.z()
            throw r21
        L314:
            int r0 = Z2.D0.f27629c
            r2 = 1
            if (r0 >= r2) goto L34a
            java.util.ArrayList r0 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r14, r2)
            r0.<init>(r2)
            java.util.Iterator r2 = r14.iterator()
        L328:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L340
            java.lang.Object r3 = r2.next()
            android.widget.RemoteViews r3 = (android.widget.RemoteViews) r3
            int r3 = r3.getLayoutId()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.add(r3)
            goto L328
        L340:
            java.util.List r0 = p042bi.v.U(r0)
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
        L34a:
            Z2.Y0 r2 = new Z2.Y0
            long[] r3 = p042bi.v.N0(r10)
            r5 = 0
            android.widget.RemoteViews[] r5 = new android.widget.RemoteViews[r5]
            java.lang.Object[] r5 = r14.toArray(r5)
            android.widget.RemoteViews[] r5 = (android.widget.RemoteViews[]) r5
            r6 = 1
            int r0 = java.lang.Math.max(r0, r6)
            r2.<init>(r3, r5, r4, r0)
            java.lang.String r0 = c(r18)
            Z2.C2782u0.a(r13, r1, r7, r0, r2)
            X2.s r0 = r12.f35001d
            r2 = r22
            Z2.C2787x.a(r1, r13, r0, r2)
            return
        L370:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r10)
            throw r0
        L376:
            r18 = r6
            r21 = r11
            r11 = r8
            boolean r2 = r0 instanceof Z2.L
            if (r2 == 0) goto L412
            Z2.L r0 = (Z2.L) r0
            java.util.ArrayList r2 = r0.f25531c
            boolean r2 = r2.isEmpty()
            java.lang.String r3 = "remoteViews"
            if (r2 == 0) goto L394
            android.widget.RemoteViews r2 = r0.f27660f
            if (r2 == 0) goto L390
            goto L3e5
        L390:
            kotlin.jvm.internal.l.m(r3)
            throw r21
        L394:
            int r2 = r0.f27659e
            r4 = -1
            if (r2 == r4) goto L40a
            android.widget.RemoteViews r2 = r0.f27660f
            if (r2 == 0) goto L406
            android.widget.RemoteViews r3 = new android.widget.RemoteViews
            r3.<init>(r2)
            int r2 = r0.f27659e
            r3.removeAllViews(r2)
            java.util.ArrayList r2 = r0.f25531c
            java.util.Iterator r2 = r2.iterator()
            r4 = 0
        L3ae:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L3e4
            java.lang.Object r5 = r2.next()
            int r6 = r4 + 1
            if (r4 < 0) goto L3e0
            X2.k r5 = (X2.k) r5
            X2.s r7 = r5.a()
            Z2.Z0 r7 = Z2.D0.a(r1, r7, r4)
            Z2.o1 r8 = r1.c(r7)
            android.widget.RemoteViews r7 = r7.f27715a
            d(r7, r8, r5)
            int r5 = r0.f27659e
            int r8 = android.os.Build.VERSION.SDK_INT
            r9 = 31
            if (r8 < r9) goto L3db
            Z2.b1.a(r3, r5, r7, r4)
            goto L3de
        L3db:
            r3.addView(r5, r7)
        L3de:
            r4 = r6
            goto L3ae
        L3e0:
            p042bi.o.z()
            throw r21
        L3e4:
            r2 = r3
        L3e5:
            Z2.G0 r3 = Z2.G0.Frame
            X2.s r4 = r0.f27658d
            Z2.x0 r3 = Z2.D0.c(r13, r1, r3, r4)
            X2.s r0 = r0.f27658d
            Z2.C2787x.a(r1, r13, r0, r3)
            int r0 = r3.f27924a
            r13.removeAllViews(r0)
            int r1 = android.os.Build.VERSION.SDK_INT
            r9 = 31
            if (r1 < r9) goto L402
            r3 = 0
            Z2.b1.a(r13, r0, r2, r3)
            return
        L402:
            r13.addView(r0, r2)
            return
        L406:
            kotlin.jvm.internal.l.m(r3)
            throw r21
        L40a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "To add children to an `AndroidRemoteViews`, its `containerViewId` must be set."
            r0.<init>(r1)
            throw r0
        L412:
            boolean r2 = r0 instanceof Z2.M
            java.lang.String r4 = "setEnabled"
            r6 = 12
            if (r2 == 0) goto L44c
            Z2.M r0 = (Z2.M) r0
            int r2 = android.os.Build.VERSION.SDK_INT
            r9 = 31
            if (r2 < r9) goto L425
            Z2.G0 r3 = Z2.G0.CheckBox
            goto L427
        L425:
            Z2.G0 r3 = Z2.G0.CheckBoxBackport
        L427:
            X2.s r0 = r0.f27662d
            Z2.D0.c(r13, r1, r3, r0)
            if (r2 < r9) goto L43a
            r0 = 2131362284(0x7f0a01ec, float:1.8344344E38)
            r3 = 0
            int r0 = Re.M.f(r13, r1, r0, r3, r6)
            p093e3.a.a(r13, r0)
            throw r21
        L43a:
            r3 = 0
            r0 = 2131362285(0x7f0a01ed, float:1.8344346E38)
            int r0 = Re.M.f(r13, r1, r0, r3, r6)
            r2 = 2131362286(0x7f0a01ee, float:1.8344348E38)
            Re.M.f(r13, r1, r2, r3, r6)
            r13.setBoolean(r0, r4, r3)
            throw r21
        L44c:
            boolean r2 = r0 instanceof p135g3.q
            if (r2 == 0) goto L460
            g3.q r0 = (p135g3.q) r0
            Z2.G0 r2 = Z2.G0.Frame
            X2.s r3 = r0.f58580a
            Z2.x0 r2 = Z2.D0.c(r13, r1, r2, r3)
            X2.s r0 = r0.f58580a
            Z2.C2787x.a(r1, r13, r0, r2)
            return
        L460:
            boolean r2 = r0 instanceof Z2.T
            if (r2 == 0) goto L49b
            Z2.T r0 = (Z2.T) r0
            int r2 = android.os.Build.VERSION.SDK_INT
            r9 = 31
            if (r2 < r9) goto L46f
            Z2.G0 r3 = Z2.G0.Swtch
            goto L471
        L46f:
            Z2.G0 r3 = Z2.G0.SwtchBackport
        L471:
            X2.s r0 = r0.f27683d
            Z2.x0 r0 = Z2.D0.c(r13, r1, r3, r0)
            if (r2 < r9) goto L47f
            int r0 = r0.f27924a
            p093e3.a.a(r13, r0)
            throw r21
        L47f:
            r0 = 2131364490(0x7f0a0a8a, float:1.8348819E38)
            r3 = 0
            Re.M.f(r13, r1, r0, r3, r6)
            r0 = 2131364491(0x7f0a0a8b, float:1.834882E38)
            int r0 = Re.M.f(r13, r1, r0, r3, r6)
            r2 = 2131364492(0x7f0a0a8c, float:1.8348823E38)
            int r1 = Re.M.f(r13, r1, r2, r3, r6)
            r13.setBoolean(r0, r4, r3)
            r13.setBoolean(r1, r4, r3)
            throw r21
        L49b:
            boolean r2 = r0 instanceof X2.n
            r7 = 0
            if (r2 == 0) goto L5fd
            X2.n r0 = (X2.n) r0
            boolean r2 = X2.D.c(r0)
            int r3 = r0.f25527e
            if (r3 != 0) goto L4b2
            if (r2 == 0) goto L4af
            Z2.G0 r2 = Z2.G0.ImageCropDecorative
            goto L4cd
        L4af:
            Z2.G0 r2 = Z2.G0.ImageCrop
            goto L4cd
        L4b2:
            r6 = 1
            if (r3 != r6) goto L4bd
            if (r2 == 0) goto L4ba
            Z2.G0 r2 = Z2.G0.ImageFitDecorative
            goto L4cd
        L4ba:
            Z2.G0 r2 = Z2.G0.ImageFit
            goto L4cd
        L4bd:
            r10 = 2
            if (r3 != r10) goto L4c8
            if (r2 == 0) goto L4c5
            Z2.G0 r2 = Z2.G0.ImageFillBoundsDecorative
            goto L4cd
        L4c5:
            Z2.G0 r2 = Z2.G0.ImageFillBounds
            goto L4cd
        L4c8:
            p135g3.m.a(r3)
            Z2.G0 r2 = Z2.G0.ImageFit
        L4cd:
            X2.s r3 = r0.f25523a
            Z2.x0 r2 = Z2.D0.c(r13, r1, r2, r3)
            X2.E r3 = r0.f25524b
            boolean r4 = r3 instanceof X2.C2699a
            int r6 = r2.f27924a
            if (r4 == 0) goto L4e3
            X2.a r3 = (X2.C2699a) r3
            int r3 = r3.f25505a
            r13.setImageViewResource(r6, r3)
            goto L50c
        L4e3:
            boolean r4 = r3 instanceof X2.C2703e
            if (r4 == 0) goto L4ef
            X2.e r3 = (X2.C2703e) r3
            android.graphics.Bitmap r3 = r3.f25511a
            r13.setImageViewBitmap(r6, r3)
            goto L50c
        L4ef:
            boolean r4 = r3 instanceof Z2.p1
            if (r4 == 0) goto L4fe
            Z2.p1 r3 = (Z2.p1) r3
            r3.getClass()
            r4 = r21
            r13.setImageViewUri(r6, r4)
            goto L50c
        L4fe:
            r4 = r21
            boolean r8 = r3 instanceof X2.v
            if (r8 == 0) goto L5f5
            X2.v r3 = (X2.v) r3
            r3.getClass()
            r13.setImageViewIcon(r6, r4)
        L50c:
            X2.g r3 = r0.f25525c
            java.lang.String r4 = "setImageAlpha"
            if (r3 == 0) goto L591
            boolean r8 = r3 instanceof X2.F
            java.lang.String r9 = "setColorFilter"
            if (r8 == 0) goto L55c
            X2.F r3 = (X2.F) r3
            int r8 = android.os.Build.VERSION.SDK_INT
            m3.a r3 = r3.f25504a
            r10 = 31
            if (r8 < r10) goto L550
            boolean r8 = r3 instanceof p114f3.c
            if (r8 == 0) goto L538
            f3.c r3 = (p114f3.c) r3
            long r10 = r3.f57869a
            int r5 = F3.m.L(r10)
            long r10 = r3.f57870b
            int r3 = F3.m.L(r10)
            B2.d.f(r13, r6, r9, r5, r3)
            goto L591
        L538:
            boolean r8 = r3 instanceof p254m3.d
            if (r8 == 0) goto L544
            m3.d r3 = (p254m3.d) r3
            int r3 = r3.f65083a
            B2.d.d(r13, r6, r9, r3)
            goto L591
        L544:
            long r10 = r3.a(r5)
            int r3 = F3.m.L(r10)
            r13.setInt(r6, r9, r3)
            goto L591
        L550:
            long r10 = r3.a(r5)
            int r3 = F3.m.L(r10)
            r13.setInt(r6, r9, r3)
            goto L591
        L55c:
            boolean r8 = r3 instanceof Z2.m1
            if (r8 == 0) goto L589
            int r8 = android.os.Build.VERSION.SDK_INT
            r10 = 30
            if (r8 > r10) goto L583
            Z2.m1 r3 = (Z2.m1) r3
            m3.d r3 = r3.f27823a
            int r3 = r3.f65083a
            int r3 = r5.getColor(r3)
            long r10 = F3.m.c(r3)
            int r3 = F3.m.L(r10)
            r13.setInt(r6, r9, r3)
            int r3 = android.graphics.Color.alpha(r3)
            r13.setInt(r6, r4, r3)
            goto L591
        L583:
            java.lang.Throwable r3 = new java.lang.Throwable
            r3.<init>()
            goto L591
        L589:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "An unsupported ColorFilter was used."
            r0.<init>(r1)
            throw r0
        L591:
            java.lang.Float r3 = r0.f25526d
            if (r3 == 0) goto L5b2
            float r3 = r3.floatValue()
            r5 = 1065353216(0x3f800000, float:1.0)
            float r3 = p425ui.j.g(r3, r7, r5)
            r5 = 255(0xff, float:3.57E-43)
            float r7 = (float) r5
            float r3 = r3 * r7
            double r7 = (double) r3
            double r7 = java.lang.Math.rint(r7)
            float r3 = (float) r7
            int r3 = (int) r3
            r7 = 0
            int r3 = p425ui.j.h(r3, r7, r5)
            r13.setInt(r6, r4, r3)
        L5b2:
            X2.s r3 = r0.f25523a
            Z2.C2787x.a(r1, r13, r3, r2)
            int r1 = r0.f25527e
            r2 = 1
            if (r1 != r2) goto L5ee
            X2.s r1 = r0.f25523a
            e3.b r2 = p093e3.b.f57095a
            r4 = 0
            java.lang.Object r1 = r1.b(r4, r2)
            g3.E r1 = (p135g3.E) r1
            if (r1 == 0) goto L5cc
            m3.b r1 = r1.f58545a
            goto L5cd
        L5cc:
            r1 = 0
        L5cd:
            m3.b$e r2 = m3.b.e.f65081a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L5ec
            X2.s r0 = r0.f25523a
            e3.c r1 = p093e3.c.f57096a
            r4 = 0
            java.lang.Object r0 = r0.b(r4, r1)
            g3.r r0 = (p135g3.r) r0
            if (r0 == 0) goto L5e5
            m3.b r11 = r0.f58581a
            goto L5e6
        L5e5:
            r11 = 0
        L5e6:
            boolean r0 = kotlin.jvm.internal.l.c(r11, r2)
            if (r0 == 0) goto L5ee
        L5ec:
            r12 = 1
            goto L5ef
        L5ee:
            r12 = 0
        L5ef:
            java.lang.String r0 = "setAdjustViewBounds"
            r13.setBoolean(r6, r0, r12)
            return
        L5f5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "An unsupported ImageProvider type was used."
            r0.<init>(r1)
            throw r0
        L5fd:
            boolean r2 = r0 instanceof Z2.P
            if (r2 == 0) goto L650
            Z2.P r0 = (Z2.P) r0
            Z2.G0 r2 = Z2.G0.LinearProgressIndicator
            X2.s r3 = r0.f27672a
            Z2.x0 r2 = Z2.D0.c(r13, r1, r2, r3)
            r3 = 100
            float r4 = (float) r3
            float r7 = r7 * r4
            int r4 = (int) r7
            int r5 = r2.f27924a
            r7 = 0
            r13.setProgressBar(r5, r3, r4, r7)
            int r3 = android.os.Build.VERSION.SDK_INT
            r9 = 31
            if (r3 < r9) goto L64a
            m3.c r3 = r0.f27673b
            java.lang.String r4 = "setProgressTintList"
            if (r3 == 0) goto L630
            long r6 = r3.f65082a
            int r3 = F3.m.L(r6)
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r3)
            B2.d.h(r13, r5, r4, r3)
            goto L633
        L630:
            java.util.Objects.toString(r3)
        L633:
            m3.c r3 = r0.f27674c
            java.lang.String r4 = "setProgressBackgroundTintList"
            if (r3 == 0) goto L647
            long r6 = r3.f65082a
            int r3 = F3.m.L(r6)
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r3)
            B2.d.h(r13, r5, r4, r3)
            goto L64a
        L647:
            java.util.Objects.toString(r3)
        L64a:
            X2.s r0 = r0.f27672a
            Z2.C2787x.a(r1, r13, r0, r2)
            return
        L650:
            boolean r2 = r0 instanceof Z2.N
            if (r2 == 0) goto L688
            Z2.N r0 = (Z2.N) r0
            Z2.G0 r2 = Z2.G0.CircularProgressIndicator
            X2.s r3 = r0.f27667a
            Z2.x0 r2 = Z2.D0.c(r13, r1, r2, r3)
            int r3 = r2.f27924a
            r6 = 1
            r7 = 0
            r13.setProgressBar(r3, r7, r7, r6)
            int r4 = android.os.Build.VERSION.SDK_INT
            r9 = 31
            if (r4 < r9) goto L682
            m3.c r4 = r0.f27668b
            java.lang.String r5 = "setIndeterminateTintList"
            if (r4 == 0) goto L67f
            long r6 = r4.f65082a
            int r4 = F3.m.L(r6)
            android.content.res.ColorStateList r4 = android.content.res.ColorStateList.valueOf(r4)
            B2.d.h(r13, r3, r5, r4)
            goto L682
        L67f:
            java.util.Objects.toString(r4)
        L682:
            X2.s r0 = r0.f27667a
            Z2.C2787x.a(r1, r13, r0, r2)
            return
        L688:
            boolean r2 = r0 instanceof p027b3.d
            if (r2 == 0) goto L7e9
            r12 = r0
            b3.d r12 = (p027b3.d) r12
            b3.g$b r0 = r12.f35006e
            b3.g$b r2 = new b3.g$b
            r6 = 1
            r2.<init>(r6)
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L6a0
            Z2.G0 r0 = Z2.G0.VerticalGridOneColumn
            goto L6de
        L6a0:
            b3.g$b r2 = new b3.g$b
            r6 = 2
            r2.<init>(r6)
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L6af
            Z2.G0 r0 = Z2.G0.VerticalGridTwoColumns
            goto L6de
        L6af:
            b3.g$b r2 = new b3.g$b
            r3 = 3
            r2.<init>(r3)
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L6be
            Z2.G0 r0 = Z2.G0.VerticalGridThreeColumns
            goto L6de
        L6be:
            b3.g$b r2 = new b3.g$b
            r3 = 4
            r2.<init>(r3)
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 == 0) goto L6cd
            Z2.G0 r0 = Z2.G0.VerticalGridFourColumns
            goto L6de
        L6cd:
            b3.g$b r2 = new b3.g$b
            r3 = 5
            r2.<init>(r3)
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L6dc
            Z2.G0 r0 = Z2.G0.VerticalGridFiveColumns
            goto L6de
        L6dc:
            Z2.G0 r0 = Z2.G0.VerticalGridAutoFit
        L6de:
            X2.s r2 = r12.f35005d
            Z2.x0 r0 = Z2.D0.c(r13, r1, r0, r2)
            if (r9 != 0) goto L7e3
            b3.g$b r2 = r12.f35006e
            if (r2 == 0) goto L6fb
            int r2 = r2.f35008a
            r6 = 1
            if (r6 > r2) goto L6f3
            r3 = 6
            if (r2 >= r3) goto L6f3
            goto L6fb
        L6f3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Only counts from 1 to 5 are supported."
            r0.<init>(r1)
            throw r0
        L6fb:
            android.content.Intent r2 = new android.content.Intent
            r2.<init>()
            r3 = 0
            r4 = 0
            android.app.PendingIntent r2 = android.app.PendingIntent.getActivity(r5, r3, r2, r14, r4)
            int r7 = r0.f27924a
            r13.setPendingIntentTemplate(r7, r2)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            r4 = 0
            r9 = 64479(0xfbdf, float:9.0354E-41)
            r1 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            r8 = 0
            r33 = r0
            r0 = r36
            Z2.o1 r22 = Z2.o1.a(r0, r1, r2, r3, r4, r5, r7, r8, r9)
            r1 = r0
            java.util.ArrayList r0 = r12.f25531c
            java.util.Iterator r0 = r0.iterator()
            r4 = 0
            r29 = 0
        L731:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L783
            java.lang.Object r2 = r0.next()
            int r4 = r29 + 1
            if (r29 < 0) goto L77d
            X2.k r2 = (X2.k) r2
            java.lang.String r3 = "null cannot be cast to non-null type androidx.glance.appwidget.lazy.EmittableLazyVerticalGridListItem"
            kotlin.jvm.internal.l.e(r2, r3)
            r3 = r2
            b3.f r3 = (p027b3.f) r3
            java.util.concurrent.atomic.AtomicInteger r3 = new java.util.concurrent.atomic.AtomicInteger
            r3.<init>(r15)
            r26 = 0
            r31 = 64447(0xfbbf, float:9.031E-41)
            r23 = 0
            r25 = 0
            r27 = 0
            r30 = 0
            r24 = r3
            Z2.o1 r3 = Z2.o1.a(r22, r23, r24, r25, r26, r27, r29, r30, r31)
            java.util.List r5 = Bd.c.l(r2)
            int r2 = r11.a(r2)
            android.widget.RemoteViews r2 = e(r3, r5, r2)
            r5 = 0
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            r10.add(r3)
            r14.add(r2)
            r29 = r4
            r4 = 1
            goto L731
        L77d:
            p042bi.o.z()
            r21 = 0
            throw r21
        L783:
            int r0 = Z2.D0.f27629c
            r6 = 1
            if (r0 >= r6) goto L7b9
            java.util.ArrayList r0 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r14, r2)
            r0.<init>(r2)
            java.util.Iterator r2 = r14.iterator()
        L797:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L7af
            java.lang.Object r3 = r2.next()
            android.widget.RemoteViews r3 = (android.widget.RemoteViews) r3
            int r3 = r3.getLayoutId()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.add(r3)
            goto L797
        L7af:
            java.util.List r0 = p042bi.v.U(r0)
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
        L7b9:
            Z2.Y0 r2 = new Z2.Y0
            long[] r3 = p042bi.v.N0(r10)
            r5 = 0
            android.widget.RemoteViews[] r5 = new android.widget.RemoteViews[r5]
            java.lang.Object[] r5 = r14.toArray(r5)
            android.widget.RemoteViews[] r5 = (android.widget.RemoteViews[]) r5
            r6 = 1
            int r0 = java.lang.Math.max(r0, r6)
            r2.<init>(r3, r5, r4, r0)
            java.lang.String r0 = c(r18)
            Z2.C2782u0.a(r13, r1, r7, r0, r2)
            int r0 = android.os.Build.VERSION.SDK_INT
            r9 = 31
            X2.s r0 = r12.f35005d
            r2 = r33
            Z2.C2787x.a(r1, r13, r0, r2)
            return
        L7e3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r10)
            throw r0
        L7e9:
            boolean r2 = r0 instanceof p027b3.f
            if (r2 == 0) goto L814
            b3.f r0 = (p027b3.f) r0
            java.util.ArrayList r2 = r0.f25531c
            int r2 = r2.size()
            r6 = 1
            if (r2 != r6) goto L80c
            g3.a r2 = r0.f25528d
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L80c
            java.util.ArrayList r0 = r0.f25531c
            java.lang.Object r0 = p042bi.v.b0(r0)
            X2.k r0 = (X2.k) r0
            d(r13, r1, r0)
            return
        L80c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Lazy vertical grid items can only have a single child align at the center start of the view. The normalization of the composition tree failed."
            r0.<init>(r1)
            throw r0
        L814:
            boolean r2 = r0 instanceof Z2.Q
            if (r2 == 0) goto L849
            Z2.Q r0 = (Z2.Q) r0
            int r2 = android.os.Build.VERSION.SDK_INT
            r9 = 31
            if (r2 < r9) goto L823
            Z2.G0 r3 = Z2.G0.RadioButton
            goto L825
        L823:
            Z2.G0 r3 = Z2.G0.RadioButtonBackport
        L825:
            X2.s r0 = r0.f27676d
            Z2.x0 r0 = Z2.D0.c(r13, r1, r3, r0)
            if (r2 < r9) goto L835
            int r0 = r0.f27924a
            p093e3.a.a(r13, r0)
            r21 = 0
            throw r21
        L835:
            r21 = 0
            r0 = 2131364127(0x7f0a091f, float:1.8348082E38)
            r3 = 0
            Re.M.f(r13, r1, r0, r3, r6)
            r0 = 2131364126(0x7f0a091e, float:1.834808E38)
            int r0 = Re.M.f(r13, r1, r0, r3, r6)
            r13.setBoolean(r0, r4, r3)
            throw r21
        L849:
            boolean r2 = r0 instanceof Z2.S
            if (r2 == 0) goto L887
            Z2.S r0 = (Z2.S) r0
            java.util.ArrayList r2 = r0.f25531c
            int r2 = r2.size()
            java.util.ArrayList r0 = r0.f25531c
            r6 = 1
            if (r2 > r6) goto L866
            java.lang.Object r0 = p042bi.v.d0(r0)
            X2.k r0 = (X2.k) r0
            if (r0 == 0) goto L865
            d(r13, r1, r0)
        L865:
            return
        L866:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Size boxes can only have at most one child "
            r1.<init>(r2)
            int r0 = r0.size()
            r1.append(r0)
            java.lang.String r0 = ". The normalization of the composition tree failed."
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L887:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unknown element type "
            r2.<init>(r3)
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getCanonicalName()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
    }

    public static final android.widget.RemoteViews e(Z2.o1 r20, java.util.List<? extends X2.k> r21, int r22) {
            r0 = r20
            r1 = r22
            r2 = r21
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r3 = r2 instanceof java.util.Collection
            if (r3 == 0) goto L16
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L16
            goto L42
        L16:
            java.util.Iterator r2 = r2.iterator()
        L1a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L42
            java.lang.Object r3 = r2.next()
            X2.k r3 = (X2.k) r3
            boolean r3 = r3 instanceof Z2.S
            if (r3 != 0) goto L1a
            java.lang.Object r2 = p042bi.v.z0(r21)
            X2.k r2 = (X2.k) r2
            X2.s r3 = r2.a()
            Z2.Z0 r1 = Z2.D0.a(r0, r3, r1)
            Z2.o1 r0 = r0.c(r1)
            android.widget.RemoteViews r1 = r1.f27715a
            d(r1, r0, r2)
            return r1
        L42:
            java.lang.Object r2 = p042bi.v.b0(r21)
            java.lang.String r3 = "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox"
            kotlin.jvm.internal.l.e(r2, r3)
            Z2.S r2 = (Z2.S) r2
            Z2.k1 r2 = r2.f27681e
            r4 = r21
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r7 = p042bi.p.A(r4, r6)
            r5.<init>(r7)
            java.util.Iterator r4 = r4.iterator()
        L62:
            boolean r7 = r4.hasNext()
            r8 = 0
            if (r7 == 0) goto Lba
            java.lang.Object r7 = r4.next()
            X2.k r7 = (X2.k) r7
            kotlin.jvm.internal.l.e(r7, r3)
            r9 = r7
            Z2.S r9 = (Z2.S) r9
            long r10 = r9.f27680d
            X2.s r9 = r9.a()
            Z2.Z0 r9 = Z2.D0.a(r0, r9, r1)
            Z2.x0 r12 = r9.f27716b
            Z2.o1 r12 = r0.b(r12, r8)
            java.util.concurrent.atomic.AtomicBoolean r14 = new java.util.concurrent.atomic.AtomicBoolean
            r14.<init>(r8)
            r15 = r10
            r10 = r12
            java.util.concurrent.atomic.AtomicInteger r12 = new java.util.concurrent.atomic.AtomicInteger
            r8 = -1
            r12.<init>(r8)
            r18 = 0
            r19 = 64703(0xfcbf, float:9.0668E-41)
            r11 = 0
            r13 = 0
            r17 = 0
            Z2.o1 r8 = Z2.o1.a(r10, r11, r12, r13, r14, r15, r17, r18, r19)
            android.widget.RemoteViews r9 = r9.f27715a
            d(r9, r8, r7)
            android.util.SizeF r7 = new android.util.SizeF
            float r8 = O1.h.c(r15)
            float r10 = O1.h.b(r15)
            r7.<init>(r8, r10)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r7, r9)
            r5.add(r8)
            goto L62
        Lba:
            boolean r0 = r2 instanceof Z2.k1.c
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = p042bi.v.z0(r5)
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r0 = r0.getSecond()
            android.widget.RemoteViews r0 = (android.widget.RemoteViews) r0
            return r0
        Lcb:
            boolean r0 = r2 instanceof Z2.k1.b
            if (r0 != 0) goto Lde
            Z2.k1$a r0 = Z2.k1.a.f27794a
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 == 0) goto Ld8
            goto Lde
        Ld8:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        Lde:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto Led
            java.util.Map r0 = p042bi.H.y(r5)
            android.widget.RemoteViews r0 = Z2.C2754g.a(r0)
            return r0
        Led:
            int r0 = r5.size()
            r1 = 2
            r2 = 1
            if (r0 == r2) goto L104
            int r0 = r5.size()
            if (r0 != r1) goto Lfc
            goto L104
        Lfc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "unsupported views size"
            r0.<init>(r1)
            throw r0
        L104:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r3 = p042bi.p.A(r5, r6)
            r0.<init>(r3)
            java.util.Iterator r3 = r5.iterator()
        L111:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L127
            java.lang.Object r4 = r3.next()
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r4 = r4.getSecond()
            android.widget.RemoteViews r4 = (android.widget.RemoteViews) r4
            r0.add(r4)
            goto L111
        L127:
            int r3 = r0.size()
            if (r3 == r2) goto L149
            if (r3 != r1) goto L141
            android.widget.RemoteViews r1 = new android.widget.RemoteViews
            java.lang.Object r3 = r0.get(r8)
            android.widget.RemoteViews r3 = (android.widget.RemoteViews) r3
            java.lang.Object r0 = r0.get(r2)
            android.widget.RemoteViews r0 = (android.widget.RemoteViews) r0
            r1.<init>(r3, r0)
            return r1
        L141:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "There must be between 1 and 2 views."
            r0.<init>(r1)
            throw r0
        L149:
            java.lang.Object r0 = r0.get(r8)
            android.widget.RemoteViews r0 = (android.widget.RemoteViews) r0
            return r0
    }

    public static final android.widget.RemoteViews f(android.content.Context r17, int r18, Z2.a1 r19, Z2.C2792z0 r20, int r21, android.content.ComponentName r22, Z2.C2780t0 r23) {
            Z2.o1 r0 = new Z2.o1
            android.content.res.Resources r1 = r17.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.getLayoutDirection()
            r2 = 0
            r3 = 1
            if (r1 != r3) goto L13
            goto L14
        L13:
            r3 = r2
        L14:
            java.util.concurrent.atomic.AtomicInteger r7 = new java.util.concurrent.atomic.AtomicInteger
            r1 = -1
            r7.<init>(r1)
            Z2.x0 r8 = new Z2.x0
            r1 = 0
            r4 = 7
            r8.<init>(r2, r2, r1, r4)
            java.util.concurrent.atomic.AtomicBoolean r9 = new java.util.concurrent.atomic.AtomicBoolean
            r9.<init>(r2)
            r13 = 0
            r14 = 0
            r5 = -1
            r6 = 0
            r10 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r12 = -1
            r1 = r17
            r2 = r18
            r4 = r20
            r15 = r22
            r16 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r16)
            r1 = r19
            java.util.ArrayList r1 = r1.f25531c
            r2 = r21
            android.widget.RemoteViews r0 = e(r0, r1, r2)
            return r0
    }
}

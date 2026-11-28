package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<Y2.b, X2.s.b, Y2.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Z2.q1.a f27874a = null;

        static {
                Z2.q1$a r0 = new Z2.q1$a
                r0.<init>()
                Z2.q1.a.f27874a = r0
                return
        }

        @Override // p308oi.p
        public final Y2.b invoke(Y2.b r1, X2.s.b r2) {
                r0 = this;
                X2.s$b r2 = (X2.s.b) r2
                boolean r0 = r2 instanceof Y2.b
                if (r0 == 0) goto L7
                return r2
            L7:
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<Z2.C2756h, X2.s.b, Z2.C2756h> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Z2.q1.b f27875a = null;

        static {
                Z2.q1$b r0 = new Z2.q1$b
                r0.<init>()
                Z2.q1.b.f27875a = r0
                return
        }

        @Override // p308oi.p
        public final Z2.C2756h invoke(Z2.C2756h r1, X2.s.b r2) {
                r0 = this;
                X2.s$b r2 = (X2.s.b) r2
                boolean r0 = r2 instanceof Z2.C2756h
                if (r0 == 0) goto L7
                return r2
            L7:
                return r1
        }
    }

    public static final p049c3.h a(android.content.Context r6, X2.k r7) {
            c3.h$a r0 = p049c3.h.E()
            boolean r1 = r7 instanceof p135g3.n
            if (r1 == 0) goto Lc
            c3.i r1 = p049c3.i.BOX
            goto Lac
        Lc:
            boolean r1 = r7 instanceof X2.l
            if (r1 == 0) goto L14
            c3.i r1 = p049c3.i.BUTTON
            goto Lac
        L14:
            boolean r1 = r7 instanceof p135g3.p
            if (r1 == 0) goto L2b
            r1 = r7
            g3.p r1 = (p135g3.p) r1
            X2.s r1 = r1.f58577d
            boolean r1 = Z2.X0.a(r1)
            if (r1 == 0) goto L27
            c3.i r1 = p049c3.i.RADIO_ROW
            goto Lac
        L27:
            c3.i r1 = p049c3.i.ROW
            goto Lac
        L2b:
            boolean r1 = r7 instanceof p135g3.o
            if (r1 == 0) goto L42
            r1 = r7
            g3.o r1 = (p135g3.o) r1
            X2.s r1 = r1.f58574d
            boolean r1 = Z2.X0.a(r1)
            if (r1 == 0) goto L3e
            c3.i r1 = p049c3.i.RADIO_COLUMN
            goto Lac
        L3e:
            c3.i r1 = p049c3.i.COLUMN
            goto Lac
        L42:
            boolean r1 = r7 instanceof p236l3.a
            if (r1 == 0) goto L4a
            c3.i r1 = p049c3.i.TEXT
            goto Lac
        L4a:
            boolean r1 = r7 instanceof p027b3.c
            if (r1 == 0) goto L52
            c3.i r1 = p049c3.i.LIST_ITEM
            goto Lac
        L52:
            boolean r1 = r7 instanceof p027b3.a
            if (r1 == 0) goto L59
            c3.i r1 = p049c3.i.LAZY_COLUMN
            goto Lac
        L59:
            boolean r1 = r7 instanceof Z2.L
            if (r1 == 0) goto L60
            c3.i r1 = p049c3.i.ANDROID_REMOTE_VIEWS
            goto Lac
        L60:
            boolean r1 = r7 instanceof Z2.M
            if (r1 == 0) goto L67
            c3.i r1 = p049c3.i.CHECK_BOX
            goto Lac
        L67:
            boolean r1 = r7 instanceof p135g3.q
            if (r1 == 0) goto L6e
            c3.i r1 = p049c3.i.SPACER
            goto Lac
        L6e:
            boolean r1 = r7 instanceof Z2.T
            if (r1 == 0) goto L75
            c3.i r1 = p049c3.i.SWITCH
            goto Lac
        L75:
            boolean r1 = r7 instanceof X2.n
            if (r1 == 0) goto L7c
            c3.i r1 = p049c3.i.IMAGE
            goto Lac
        L7c:
            boolean r1 = r7 instanceof Z2.P
            if (r1 == 0) goto L83
            c3.i r1 = p049c3.i.LINEAR_PROGRESS_INDICATOR
            goto Lac
        L83:
            boolean r1 = r7 instanceof Z2.N
            if (r1 == 0) goto L8a
            c3.i r1 = p049c3.i.CIRCULAR_PROGRESS_INDICATOR
            goto Lac
        L8a:
            boolean r1 = r7 instanceof p027b3.d
            if (r1 == 0) goto L91
            c3.i r1 = p049c3.i.LAZY_VERTICAL_GRID
            goto Lac
        L91:
            boolean r1 = r7 instanceof p027b3.f
            if (r1 == 0) goto L98
            c3.i r1 = p049c3.i.LIST_ITEM
            goto Lac
        L98:
            boolean r1 = r7 instanceof Z2.a1
            if (r1 == 0) goto L9f
            c3.i r1 = p049c3.i.REMOTE_VIEWS_ROOT
            goto Lac
        L9f:
            boolean r1 = r7 instanceof Z2.Q
            if (r1 == 0) goto La6
            c3.i r1 = p049c3.i.RADIO_BUTTON
            goto Lac
        La6:
            boolean r1 = r7 instanceof Z2.S
            if (r1 == 0) goto L252
            c3.i r1 = p049c3.i.SIZE_BOX
        Lac:
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r2 = r0.f31385b
            c3.h r2 = (p049c3.h) r2
            p049c3.h.r(r2, r1)
            X2.s r1 = r7.a()
            Z2.r1 r2 = Z2.r1.f27894a
            r3 = 0
            java.lang.Object r1 = r1.b(r3, r2)
            g3.E r1 = (p135g3.E) r1
            if (r1 == 0) goto Lc9
            m3.b r1 = r1.f58545a
            if (r1 != 0) goto Lcb
        Lc9:
            m3.b$e r1 = m3.b.e.f65081a
        Lcb:
            c3.d r1 = c(r1, r6)
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r2 = r0.f31385b
            c3.h r2 = (p049c3.h) r2
            p049c3.h.s(r2, r1)
            X2.s r1 = r7.a()
            Z2.s1 r2 = Z2.s1.f27900a
            java.lang.Object r1 = r1.b(r3, r2)
            g3.r r1 = (p135g3.r) r1
            if (r1 == 0) goto Leb
            m3.b r1 = r1.f58581a
            if (r1 != 0) goto Led
        Leb:
            m3.b$e r1 = m3.b.e.f65081a
        Led:
            c3.d r1 = c(r1, r6)
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r2 = r0.f31385b
            c3.h r2 = (p049c3.h) r2
            p049c3.h.t(r2, r1)
            X2.s r1 = r7.a()
            Z2.q1$a r2 = Z2.q1.a.f27874a
            java.lang.Object r1 = r1.b(r3, r2)
            r2 = 0
            r4 = 1
            if (r1 == 0) goto L10b
            r1 = r4
            goto L10c
        L10b:
            r1 = r2
        L10c:
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r5 = r0.f31385b
            c3.h r5 = (p049c3.h) r5
            p049c3.h.y(r5, r1)
            X2.s r1 = r7.a()
            Z2.q1$b r5 = Z2.q1.b.f27875a
            java.lang.Object r1 = r1.b(r3, r5)
            if (r1 == 0) goto L12e
            c3.j r1 = p049c3.j.BACKGROUND_NODE
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r3 = r0.f31385b
            c3.h r3 = (p049c3.h) r3
            p049c3.h.x(r3, r1)
        L12e:
            boolean r1 = r7 instanceof X2.n
            if (r1 == 0) goto L19f
            r1 = r7
            X2.n r1 = (X2.n) r1
            int r3 = r1.f25527e
            if (r3 != r4) goto L13c
            c3.c r3 = p049c3.c.FIT
            goto L146
        L13c:
            if (r3 != 0) goto L141
            c3.c r3 = p049c3.c.CROP
            goto L146
        L141:
            r5 = 2
            if (r3 != r5) goto L181
            c3.c r3 = p049c3.c.FILL_BOUNDS
        L146:
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r5 = r0.f31385b
            c3.h r5 = (p049c3.h) r5
            p049c3.h.w(r5, r3)
            boolean r3 = X2.D.c(r1)
            r3 = r3 ^ r4
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r5 = r0.f31385b
            c3.h r5 = (p049c3.h) r5
            p049c3.h.A(r5, r3)
            X2.g r3 = r1.f25525c
            if (r3 == 0) goto L165
            r3 = r4
            goto L166
        L165:
            r3 = r2
        L166:
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r5 = r0.f31385b
            c3.h r5 = (p049c3.h) r5
            p049c3.h.B(r5, r3)
            java.lang.Float r1 = r1.f25526d
            if (r1 == 0) goto L175
            r2 = r4
        L175:
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r1 = r0.f31385b
            c3.h r1 = (p049c3.h) r1
            p049c3.h.C(r1, r2)
            goto L212
        L181:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Unknown content scale "
            r7.<init>(r0)
            int r0 = r1.f25527e
            java.lang.String r0 = p135g3.m.a(r0)
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L19f:
            boolean r1 = r7 instanceof p135g3.o
            if (r1 == 0) goto L1b7
            r1 = r7
            g3.o r1 = (p135g3.o) r1
            int r1 = r1.f58576f
            c3.e r1 = e(r1)
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r2 = r0.f31385b
            c3.h r2 = (p049c3.h) r2
            p049c3.h.u(r2, r1)
            goto L212
        L1b7:
            boolean r1 = r7 instanceof p135g3.p
            if (r1 == 0) goto L1cf
            r1 = r7
            g3.p r1 = (p135g3.p) r1
            int r1 = r1.f58579f
            c3.k r1 = d(r1)
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r2 = r0.f31385b
            c3.h r2 = (p049c3.h) r2
            p049c3.h.v(r2, r1)
            goto L212
        L1cf:
            boolean r1 = r7 instanceof p135g3.n
            if (r1 == 0) goto L1fb
            r1 = r7
            g3.n r1 = (p135g3.n) r1
            g3.a r2 = r1.f58573e
            int r2 = r2.f58552a
            c3.e r2 = e(r2)
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r3 = r0.f31385b
            c3.h r3 = (p049c3.h) r3
            p049c3.h.u(r3, r2)
            g3.a r1 = r1.f58573e
            int r1 = r1.f58553b
            c3.k r1 = d(r1)
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r2 = r0.f31385b
            c3.h r2 = (p049c3.h) r2
            p049c3.h.v(r2, r1)
            goto L212
        L1fb:
            boolean r1 = r7 instanceof p027b3.a
            if (r1 == 0) goto L212
            r1 = r7
            b3.a r1 = (p027b3.a) r1
            int r1 = r1.f35002e
            c3.e r1 = e(r1)
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r2 = r0.f31385b
            c3.h r2 = (p049c3.h) r2
            p049c3.h.u(r2, r1)
        L212:
            boolean r1 = r7 instanceof X2.p
            if (r1 == 0) goto L24b
            boolean r1 = r7 instanceof p027b3.b
            if (r1 != 0) goto L24b
            X2.p r7 = (X2.p) r7
            java.util.ArrayList r7 = r7.f25531c
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r7, r2)
            r1.<init>(r2)
            java.util.Iterator r7 = r7.iterator()
        L22d:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L241
            java.lang.Object r2 = r7.next()
            X2.k r2 = (X2.k) r2
            c3.h r2 = a(r6, r2)
            r1.add(r2)
            goto L22d
        L241:
            r0.f()
            MessageType extends androidx.glance.appwidget.protobuf.x<MessageType, BuilderType> r6 = r0.f31385b
            c3.h r6 = (p049c3.h) r6
            p049c3.h.z(r6, r1)
        L24b:
            androidx.glance.appwidget.protobuf.x r6 = r0.c()
            c3.h r6 = (p049c3.h) r6
            return r6
        L252:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown element type "
            r0.<init>(r1)
            java.lang.Class r7 = r7.getClass()
            java.lang.String r7 = r7.getCanonicalName()
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r6.<init>(r7)
            throw r6
    }

    public static final java.lang.String b(int r1) {
            java.lang.String r0 = "appWidgetLayout-"
            java.lang.String r1 = F9.c.a(r1, r0)
            return r1
    }

    public static final p049c3.d c(p254m3.b r2, android.content.Context r3) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L10
            boolean r2 = r2 instanceof p254m3.b.C0770b
            if (r2 == 0) goto Ld
            c3.d r2 = p049c3.d.EXPAND
            return r2
        Ld:
            c3.d r2 = p049c3.d.WRAP
            return r2
        L10:
            m3.b r2 = Z2.D0.e(r2, r3)
            boolean r3 = r2 instanceof m3.b.a
            if (r3 == 0) goto L1b
            c3.d r2 = p049c3.d.EXACT
            return r2
        L1b:
            boolean r3 = r2 instanceof m3.b.e
            if (r3 == 0) goto L22
            c3.d r2 = p049c3.d.WRAP
            return r2
        L22:
            boolean r3 = r2 instanceof m3.b.c
            if (r3 == 0) goto L29
            c3.d r2 = p049c3.d.FILL
            return r2
        L29:
            boolean r2 = r2 instanceof p254m3.b.C0770b
            if (r2 == 0) goto L30
            c3.d r2 = p049c3.d.EXPAND
            return r2
        L30:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "After resolution, no other type should be present"
            r2.<init>(r3)
            throw r2
    }

    public static final p049c3.k d(int r3) {
            if (r3 != 0) goto L5
            c3.k r3 = p049c3.k.TOP
            return r3
        L5:
            r0 = 1
            if (r3 != r0) goto Lb
            c3.k r3 = p049c3.k.CENTER_VERTICALLY
            return r3
        Lb:
            r0 = 2
            if (r3 != r0) goto L11
            c3.k r3 = p049c3.k.BOTTOM
            return r3
        L11:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "unknown vertical alignment "
            r1.<init>(r2)
            java.lang.String r3 = p135g3.C4987a.b.b(r3)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final p049c3.e e(int r3) {
            if (r3 != 0) goto L5
            c3.e r3 = p049c3.e.START
            return r3
        L5:
            r0 = 1
            if (r3 != r0) goto Lb
            c3.e r3 = p049c3.e.CENTER_HORIZONTALLY
            return r3
        Lb:
            r0 = 2
            if (r3 != r0) goto L11
            c3.e r3 = p049c3.e.END
            return r3
        L11:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "unknown horizontal alignment "
            r1.<init>(r2)
            java.lang.String r3 = p135g3.C4987a.C0691a.b(r3)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }
}

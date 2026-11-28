package Wi;

import Wi.f.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f<A, S extends Wi.f.a<? extends A>> implements p348qj.InterfaceC6244g<A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ji.g f25093a;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<A> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static Wi.u a(p348qj.H r4, boolean r5, boolean r6, java.lang.Boolean r7, boolean r8, Ji.g r9, p065cj.e r10) {
                java.lang.String r0 = "container"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "jvmMetadataVersion"
                kotlin.jvm.internal.l.g(r10, r0)
                r0 = 0
                Ei.b0 r1 = r4.f74394c
                if (r5 == 0) goto L91
                if (r7 == 0) goto L74
                boolean r5 = r4 instanceof qj.H.a
                if (r5 == 0) goto L2f
                r5 = r4
                qj.H$a r5 = (qj.H.a) r5
                Yi.b$c r2 = Yi.b.c.INTERFACE
                Yi.b$c r3 = r5.f74398g
                if (r3 != r2) goto L2f
                java.lang.String r4 = "DefaultImpls"
                dj.f r4 = p087dj.f.o(r4)
                dj.b r5 = r5.f74397f
                dj.b r4 = r5.d(r4)
                Wi.u r4 = Wi.t.a(r9, r4, r10)
                return r4
            L2f:
                boolean r5 = r7.booleanValue()
                if (r5 == 0) goto L91
                boolean r5 = r4 instanceof qj.H.b
                if (r5 == 0) goto L91
                boolean r5 = r1 instanceof Wi.p
                if (r5 == 0) goto L41
                r5 = r1
                Wi.p r5 = (Wi.p) r5
                goto L42
            L41:
                r5 = r0
            L42:
                if (r5 == 0) goto L47
                lj.b r5 = r5.f25134c
                goto L48
            L47:
                r5 = r0
            L48:
                if (r5 == 0) goto L91
                dj.c r4 = new dj.c
                java.lang.String r5 = r5.d()
                java.lang.String r6 = "getInternalName(...)"
                kotlin.jvm.internal.l.f(r5, r6)
                r6 = 47
                r7 = 46
                java.lang.String r5 = Gj.w.C(r5, r6, r7)
                r4.<init>(r5)
                dj.b r5 = new dj.b
                dj.c r6 = r4.b()
                dj.d r4 = r4.f56897a
                dj.f r4 = r4.f()
                r5.<init>(r6, r4)
                Wi.u r4 = Wi.t.a(r9, r5, r10)
                return r4
            L74:
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "isConst should not be null for property (container="
                r5.<init>(r6)
                r5.append(r4)
                r4 = 41
                r5.append(r4)
                java.lang.String r4 = r5.toString()
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r4 = r4.toString()
                r5.<init>(r4)
                throw r5
            L91:
                if (r6 == 0) goto Lc7
                boolean r5 = r4 instanceof qj.H.a
                if (r5 == 0) goto Lc7
                r5 = r4
                qj.H$a r5 = (qj.H.a) r5
                Yi.b$c r6 = Yi.b.c.COMPANION_OBJECT
                Yi.b$c r7 = r5.f74398g
                if (r7 != r6) goto Lc7
                qj.H$a r5 = r5.f74396e
                if (r5 == 0) goto Lc7
                Yi.b$c r6 = Yi.b.c.CLASS
                Yi.b$c r7 = r5.f74398g
                if (r7 == r6) goto Lb8
                Yi.b$c r6 = Yi.b.c.ENUM_CLASS
                if (r7 == r6) goto Lb8
                if (r8 == 0) goto Lc7
                Yi.b$c r6 = Yi.b.c.INTERFACE
                if (r7 == r6) goto Lb8
                Yi.b$c r6 = Yi.b.c.ANNOTATION_CLASS
                if (r7 != r6) goto Lc7
            Lb8:
                Ei.b0 r4 = r5.f74394c
                boolean r5 = r4 instanceof Wi.w
                if (r5 == 0) goto Lc1
                Wi.w r4 = (Wi.w) r4
                goto Lc2
            Lc1:
                r4 = r0
            Lc2:
                if (r4 == 0) goto Le3
                Wi.u r4 = r4.f25151b
                return r4
            Lc7:
                boolean r4 = r4 instanceof qj.H.b
                if (r4 == 0) goto Le3
                boolean r4 = r1 instanceof Wi.p
                if (r4 == 0) goto Le3
                java.lang.String r4 = "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource"
                kotlin.jvm.internal.l.e(r1, r4)
                Wi.p r1 = (Wi.p) r1
                Wi.u r4 = r1.f25135d
                if (r4 != 0) goto Le2
                dj.b r4 = r1.b()
                Wi.u r4 = Wi.t.a(r9, r4, r10)
            Le2:
                return r4
            Le3:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<Wi.f.c> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ Wi.f.c[] $VALUES = null;
        public static final Wi.f.c BACKING_FIELD = null;
        public static final Wi.f.c DELEGATE_FIELD = null;
        public static final Wi.f.c PROPERTY = null;

        static {
                Wi.f$c r0 = new Wi.f$c
                java.lang.String r1 = "PROPERTY"
                r2 = 0
                r0.<init>(r1, r2)
                Wi.f.c.PROPERTY = r0
                Wi.f$c r1 = new Wi.f$c
                java.lang.String r2 = "BACKING_FIELD"
                r3 = 1
                r1.<init>(r2, r3)
                Wi.f.c.BACKING_FIELD = r1
                Wi.f$c r2 = new Wi.f$c
                java.lang.String r3 = "DELEGATE_FIELD"
                r4 = 2
                r2.<init>(r3, r4)
                Wi.f.c.DELEGATE_FIELD = r2
                Wi.f$c[] r0 = new Wi.f.c[]{r0, r1, r2}
                Wi.f.c.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                Wi.f.c.$ENTRIES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Wi.f.c valueOf(java.lang.String r1) {
                java.lang.Class<Wi.f$c> r0 = Wi.f.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Wi.f$c r1 = (Wi.f.c) r1
                return r1
        }

        public static Wi.f.c[] values() {
                Wi.f$c[] r0 = Wi.f.c.$VALUES
                java.lang.Object r0 = r0.clone()
                Wi.f$c[] r0 = (Wi.f.c[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25094a = null;

        static {
                qj.c[] r0 = p348qj.EnumC6240c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                qj.c r1 = p348qj.EnumC6240c.PROPERTY_GETTER     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                qj.c r1 = p348qj.EnumC6240c.PROPERTY_SETTER     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                qj.c r1 = p348qj.EnumC6240c.PROPERTY     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Wi.f.d.f25094a = r0
                return
        }
    }

    public f(Ji.g r1) {
            r0 = this;
            r0.<init>()
            r0.f25093a = r1
            return
    }

    public static /* synthetic */ java.util.List m(Wi.f r9, p348qj.H r10, Wi.x r11, java.lang.Boolean r12, boolean r13, int r14) {
            r0 = r14 & 4
            r1 = 0
            if (r0 == 0) goto L7
            r5 = r1
            goto L9
        L7:
            r0 = 1
            r5 = r0
        L9:
            r0 = r14 & 16
            if (r0 == 0) goto Le
            r12 = 0
        Le:
            r7 = r12
            r12 = r14 & 32
            if (r12 == 0) goto L15
            r8 = r1
            goto L16
        L15:
            r8 = r13
        L16:
            r6 = 0
            r2 = r9
            r3 = r10
            r4 = r11
            java.util.List r9 = r2.l(r3, r4, r5, r6, r7, r8)
            return r9
    }

    public static Wi.x n(ej.h.d r8, p021aj.c r9, p021aj.g r10, p348qj.EnumC6240c r11, boolean r12) {
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r11, r0)
            boolean r0 = r8 instanceof Yi.c
            r1 = 0
            if (r0 == 0) goto L25
            ej.f r11 = p065cj.h.f37361a
            Yi.c r8 = (Yi.c) r8
            cj.d$b r8 = p065cj.h.a(r8, r9, r10)
            if (r8 != 0) goto L20
            goto Lb7
        L20:
            Wi.x r8 = Wi.x.a.a(r8)
            return r8
        L25:
            boolean r0 = r8 instanceof Yi.h
            if (r0 == 0) goto L3a
            ej.f r11 = p065cj.h.f37361a
            Yi.h r8 = (Yi.h) r8
            cj.d$b r8 = p065cj.h.c(r8, r9, r10)
            if (r8 != 0) goto L35
            goto Lb7
        L35:
            Wi.x r8 = Wi.x.a.a(r8)
            return r8
        L3a:
            boolean r0 = r8 instanceof Yi.m
            if (r0 == 0) goto Lb7
            ej.h$f<Yi.m, bj.a$c> r0 = p043bj.a.f36264d
            java.lang.String r2 = "propertySignature"
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.Object r0 = p021aj.e.a(r8, r0)
            bj.a$c r0 = (bj.a.c) r0
            if (r0 != 0) goto L4e
            goto Lb7
        L4e:
            int[] r2 = Wi.f.d.f25094a
            int r11 = r11.ordinal()
            r11 = r2[r11]
            r2 = 1
            if (r11 == r2) goto L93
            r2 = 2
            if (r11 == r2) goto L6d
            r0 = 3
            if (r11 == r0) goto L60
            goto Lb7
        L60:
            r2 = r8
            Yi.m r2 = (Yi.m) r2
            r5 = 1
            r6 = 1
            r3 = r9
            r4 = r10
            r7 = r12
            Wi.x r8 = Wi.h.a(r2, r3, r4, r5, r6, r7)
            return r8
        L6d:
            r3 = r9
            int r8 = r0.f36298b
            r9 = 8
            r8 = r8 & r9
            if (r8 != r9) goto L92
            bj.a$b r8 = r0.f36302f
            java.lang.String r9 = "getSetter(...)"
            kotlin.jvm.internal.l.f(r8, r9)
            int r9 = r8.f36289c
            java.lang.String r9 = r3.c(r9)
            int r8 = r8.f36290d
            java.lang.String r8 = r3.c(r8)
            Wi.x r10 = new Wi.x
            java.lang.String r8 = r9.concat(r8)
            r10.<init>(r8)
            return r10
        L92:
            return r1
        L93:
            r3 = r9
            int r8 = r0.f36298b
            r9 = 4
            r8 = r8 & r9
            if (r8 != r9) goto Lb7
            bj.a$b r8 = r0.f36301e
            java.lang.String r9 = "getGetter(...)"
            kotlin.jvm.internal.l.f(r8, r9)
            int r9 = r8.f36289c
            java.lang.String r9 = r3.c(r9)
            int r8 = r8.f36290d
            java.lang.String r8 = r3.c(r8)
            Wi.x r10 = new Wi.x
            java.lang.String r8 = r9.concat(r8)
            r10.<init>(r8)
            return r10
        Lb7:
            return r1
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.ArrayList a(qj.H.a r4) {
            r3 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r4, r0)
            Ei.b0 r0 = r4.f74394c
            boolean r1 = r0 instanceof Wi.w
            r2 = 0
            if (r1 == 0) goto Lf
            Wi.w r0 = (Wi.w) r0
            goto L10
        Lf:
            r0 = r2
        L10:
            if (r0 == 0) goto L14
            Wi.u r2 = r0.f25151b
        L14:
            if (r2 == 0) goto L25
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 1
            r4.<init>(r0)
            Wi.g r0 = new Wi.g
            r0.<init>(r3, r4)
            r2.a(r0)
            return r4
        L25:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Class for loading annotations is not found: "
            r0.<init>(r1)
            dj.b r4 = r4.f74397f
            dj.c r4 = r4.a()
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.List<A> b(p348qj.H r2, Yi.m r3) {
            r1 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r3, r0)
            Wi.f$c r0 = Wi.f.c.BACKING_FIELD
            java.util.List r1 = r1.r(r2, r3, r0)
            return r1
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.List<A> c(p348qj.H r2, Yi.m r3) {
            r1 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r3, r0)
            Wi.f$c r0 = Wi.f.c.DELEGATE_FIELD
            java.util.List r1 = r1.r(r2, r3, r0)
            return r1
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.List d(p348qj.H r10, ej.h.d r11, p348qj.EnumC6240c r12) {
            r9 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r12, r0)
            qj.c r0 = p348qj.EnumC6240c.PROPERTY
            if (r12 != r0) goto L17
            Yi.m r11 = (Yi.m) r11
            Wi.f$c r12 = Wi.f.c.PROPERTY
            java.util.List r9 = r9.r(r10, r11, r12)
            return r9
        L17:
            aj.g r0 = r10.f74393b
            r1 = 0
            aj.c r2 = r10.f74392a
            Wi.x r5 = n(r11, r2, r0, r12, r1)
            if (r5 != 0) goto L25
            bi.x r9 = p042bi.x.f36258a
            return r9
        L25:
            r6 = 0
            r7 = 0
            r8 = 60
            r3 = r9
            r4 = r10
            java.util.List r9 = m(r3, r4, r5, r6, r7, r8)
            return r9
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.ArrayList f(Yi.p r4, p021aj.c r5) {
            r3 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r5, r0)
            ej.h$f<Yi.p, java.util.List<Yi.a>> r0 = p043bj.a.f36266f
            java.lang.Object r4 = r4.f(r0)
            java.lang.String r0 = "getExtension(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r4, r1)
            r0.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L26:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L42
            java.lang.Object r1 = r4.next()
            Yi.a r1 = (Yi.a) r1
            kotlin.jvm.internal.l.d(r1)
            r2 = r3
            Wi.j r2 = (Wi.j) r2
            qj.f r2 = r2.f25102e
            Fi.c r1 = r2.a(r1, r5)
            r0.add(r1)
            goto L26
        L42:
            return r0
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.List h(p348qj.H r7, ej.h.d r8, p348qj.EnumC6240c r9) {
            r6 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r9, r0)
            aj.g r0 = r7.f74393b
            r1 = 0
            aj.c r2 = r7.f74392a
            Wi.x r8 = n(r8, r2, r0, r9, r1)
            if (r8 == 0) goto L32
            Wi.x r2 = new Wi.x
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r8 = r8.f25152a
            java.lang.String r0 = "@0"
            java.lang.String r8 = J3.B.a(r9, r8, r0)
            r2.<init>(r8)
            r3 = 0
            r4 = 0
            r5 = 60
            r0 = r6
            r1 = r7
            java.util.List r6 = m(r0, r1, r2, r3, r4, r5)
            return r6
        L32:
            bi.x r6 = p042bi.x.f36258a
            return r6
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.List<A> i(p348qj.H r9, Yi.f r10) {
            r8 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r9, r0)
            int r10 = r10.f27135d
            aj.c r0 = r9.f74392a
            java.lang.String r10 = r0.c(r10)
            r0 = r9
            qj.H$a r0 = (qj.H.a) r0
            dj.b r0 = r0.f74397f
            java.lang.String r0 = r0.b()
            java.lang.String r0 = p065cj.b.b(r0)
            java.lang.String r1 = "desc"
            kotlin.jvm.internal.l.g(r0, r1)
            Wi.x r4 = new Wi.x
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r10)
            r10 = 35
            r1.append(r10)
            r1.append(r0)
            java.lang.String r10 = r1.toString()
            r4.<init>(r10)
            r5 = 0
            r6 = 0
            r7 = 60
            r2 = r8
            r3 = r9
            java.util.List r8 = m(r2, r3, r4, r5, r6, r7)
            return r8
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.List j(p348qj.H r8, ej.h.d r9, p348qj.EnumC6240c r10, int r11, Yi.t r12) {
            r7 = this;
            java.lang.String r12 = "callableProto"
            kotlin.jvm.internal.l.g(r9, r12)
            java.lang.String r12 = "kind"
            kotlin.jvm.internal.l.g(r10, r12)
            aj.g r12 = r8.f74393b
            aj.c r0 = r8.f74392a
            r1 = 0
            Wi.x r10 = n(r9, r0, r12, r10, r1)
            if (r10 == 0) goto L8e
            boolean r12 = r9 instanceof Yi.h
            r0 = 64
            r2 = 32
            r3 = 1
            if (r12 == 0) goto L2c
            Yi.h r9 = (Yi.h) r9
            int r9 = r9.f27170c
            r12 = r9 & 32
            if (r12 != r2) goto L27
            goto L2a
        L27:
            r9 = r9 & r0
            if (r9 != r0) goto L51
        L2a:
            r1 = r3
            goto L51
        L2c:
            boolean r12 = r9 instanceof Yi.m
            if (r12 == 0) goto L3d
            Yi.m r9 = (Yi.m) r9
            int r9 = r9.f27234c
            r12 = r9 & 32
            if (r12 != r2) goto L39
            goto L3c
        L39:
            r9 = r9 & r0
            if (r9 != r0) goto L51
        L3c:
            goto L2a
        L3d:
            boolean r12 = r9 instanceof Yi.c
            if (r12 == 0) goto L76
            r9 = r8
            qj.H$a r9 = (qj.H.a) r9
            Yi.b$c r12 = Yi.b.c.ENUM_CLASS
            Yi.b$c r2 = r9.f74398g
            if (r2 != r12) goto L4c
            r1 = 2
            goto L51
        L4c:
            boolean r9 = r9.f74399h
            if (r9 == 0) goto L51
            goto L2a
        L51:
            int r11 = r11 + r1
            Wi.x r3 = new Wi.x
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = r10.f25152a
            r9.append(r10)
            r9.append(r0)
            r9.append(r11)
            java.lang.String r9 = r9.toString()
            r3.<init>(r9)
            r4 = 0
            r5 = 0
            r6 = 60
            r1 = r7
            r2 = r8
            java.util.List r7 = m(r1, r2, r3, r4, r5, r6)
            return r7
        L76:
            java.lang.UnsupportedOperationException r7 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "Unsupported message: "
            r8.<init>(r10)
            java.lang.Class r9 = r9.getClass()
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L8e:
            bi.x r7 = p042bi.x.f36258a
            return r7
    }

    @Override // p348qj.InterfaceC6244g
    public final java.util.ArrayList k(Yi.r r4, p021aj.c r5) {
            r3 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r5, r0)
            ej.h$f<Yi.r, java.util.List<Yi.a>> r0 = p043bj.a.f36268h
            java.lang.Object r4 = r4.f(r0)
            java.lang.String r0 = "getExtension(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r4, r1)
            r0.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L26:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L42
            java.lang.Object r1 = r4.next()
            Yi.a r1 = (Yi.a) r1
            kotlin.jvm.internal.l.d(r1)
            r2 = r3
            Wi.j r2 = (Wi.j) r2
            qj.f r2 = r2.f25102e
            Fi.c r1 = r2.a(r1, r5)
            r0.add(r1)
            goto L26
        L42:
            return r0
    }

    public final java.util.List<A> l(p348qj.H r9, Wi.x r10, boolean r11, boolean r12, java.lang.Boolean r13, boolean r14) {
            r8 = this;
            r0 = r8
            Wi.j r0 = (Wi.j) r0
            cj.e r7 = r0.f25103f
            Ji.g r6 = r8.f25093a
            r1 = r9
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            Wi.u r9 = Wi.f.b.a(r1, r2, r3, r4, r5, r6, r7)
            if (r9 != 0) goto L2a
            boolean r9 = r1 instanceof qj.H.a
            r11 = 0
            if (r9 == 0) goto L29
            r9 = r1
            qj.H$a r9 = (qj.H.a) r9
            Ei.b0 r9 = r9.f74394c
            boolean r12 = r9 instanceof Wi.w
            if (r12 == 0) goto L23
            Wi.w r9 = (Wi.w) r9
            goto L24
        L23:
            r9 = r11
        L24:
            if (r9 == 0) goto L29
            Wi.u r9 = r9.f25151b
            goto L2a
        L29:
            r9 = r11
        L2a:
            bi.x r11 = p042bi.x.f36258a
            if (r9 != 0) goto L2f
            goto L45
        L2f:
            Wi.e r8 = (Wi.e) r8
            tj.g<Wi.u, Wi.i<A, C>> r8 = r8.f25092b
            tj.c$k r8 = (tj.c.k) r8
            java.lang.Object r8 = r8.invoke(r9)
            Wi.i r8 = (Wi.i) r8
            java.util.HashMap r8 = r8.f25097a
            java.lang.Object r8 = r8.get(r10)
            java.util.List r8 = (java.util.List) r8
            if (r8 != 0) goto L46
        L45:
            return r11
        L46:
            return r8
    }

    public final boolean o(p087dj.b r3) {
            r2 = this;
            dj.b r0 = r3.e()
            if (r0 == 0) goto L3b
            dj.f r0 = r3.f()
            java.lang.String r0 = r0.e()
            java.lang.String r1 = "Container"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L17
            goto L3b
        L17:
            r0 = r2
            Wi.j r0 = (Wi.j) r0
            cj.e r0 = r0.f25103f
            Ji.g r2 = r2.f25093a
            Wi.u r2 = Wi.t.a(r2, r3, r0)
            if (r2 == 0) goto L3b
            java.util.LinkedHashSet r3 = Ai.b.f494a
            kotlin.jvm.internal.B r3 = new kotlin.jvm.internal.B
            r3.<init>()
            Ai.a r0 = new Ai.a
            r0.<init>(r3)
            Ji.f r2 = (Ji.f) r2
            r2.a(r0)
            boolean r2 = r3.f62965a
            if (r2 == 0) goto L3b
            r2 = 1
            return r2
        L3b:
            r2 = 0
            return r2
    }

    public abstract Wi.k p(p087dj.b r1, Ei.b0 r2, java.util.List r3);

    public final Wi.k q(p087dj.b r2, Ji.b r3, java.util.List r4) {
            r1 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.LinkedHashSet r0 = Ai.b.f494a
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto Lf
            r1 = 0
            return r1
        Lf:
            Wi.k r1 = r1.p(r2, r3, r4)
            return r1
    }

    public final java.util.List<A> r(p348qj.H r11, Yi.m r12, Wi.f.c r13) {
            r10 = this;
            aj.b$a r0 = p021aj.b.f29137B
            int r1 = r12.f27235d
            java.lang.Boolean r5 = r0.c(r1)
            boolean r6 = p065cj.h.d(r12)
            Wi.f$c r0 = Wi.f.c.PROPERTY
            bi.x r1 = p042bi.x.f36258a
            aj.g r2 = r11.f74393b
            aj.c r3 = r11.f74392a
            if (r13 != r0) goto L28
            r13 = 40
            Wi.x r4 = Wi.h.b(r12, r3, r2, r13)
            if (r4 != 0) goto L1f
            goto L47
        L1f:
            r7 = 8
            r2 = r10
            r3 = r11
            java.util.List r10 = m(r2, r3, r4, r5, r6, r7)
            return r10
        L28:
            r9 = r2
            r2 = r10
            r10 = r9
            r9 = r3
            r3 = r11
            r11 = r9
            r0 = 48
            Wi.x r4 = Wi.h.b(r12, r11, r10, r0)
            if (r4 != 0) goto L37
            goto L47
        L37:
            java.lang.String r10 = r4.f25152a
            java.lang.String r11 = "$delegate"
            r12 = 0
            boolean r10 = Gj.A.F(r10, r11, r12)
            Wi.f$c r11 = Wi.f.c.DELEGATE_FIELD
            if (r13 != r11) goto L45
            r12 = 1
        L45:
            if (r10 == r12) goto L48
        L47:
            return r1
        L48:
            r7 = r5
            r5 = 1
            r8 = r6
            r6 = 1
            java.util.List r10 = r2.l(r3, r4, r5, r6, r7, r8)
            return r10
    }
}

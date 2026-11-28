package p523zi;

import java.lang.reflect.Member;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i<M extends java.lang.reflect.Member> implements p523zi.h<M> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M f87548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.reflect.Type f87549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Class<?> f87550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.List<java.lang.reflect.Type> f87551d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p523zi.i<java.lang.reflect.Constructor<?>> implements p523zi.g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.Object f87552e;

        public a(java.lang.reflect.Constructor<?> r5, java.lang.Object r6) {
                r4 = this;
                java.lang.String r0 = "constructor"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.Class r0 = r5.getDeclaringClass()
                java.lang.String r1 = "getDeclaringClass(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                java.lang.reflect.Type[] r1 = r5.getGenericParameterTypes()
                java.lang.String r2 = "getGenericParameterTypes(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                int r2 = r1.length
                r3 = 2
                if (r2 > r3) goto L1f
                r1 = 0
                java.lang.reflect.Type[] r1 = new java.lang.reflect.Type[r1]
                goto L26
            L1f:
                int r2 = r1.length
                r3 = 1
                int r2 = r2 - r3
                java.lang.Object[] r1 = p242la.C5335f0.n(r1, r3, r2)
            L26:
                java.lang.reflect.Type[] r1 = (java.lang.reflect.Type[]) r1
                r2 = 0
                r4.<init>(r5, r0, r2, r1)
                r4.f87552e = r6
                return
        }

        @Override // p523zi.h
        public final java.lang.Object call(java.lang.Object[] r4) {
                r3 = this;
                java.lang.String r0 = "args"
                kotlin.jvm.internal.l.g(r4, r0)
                zi.h.a.a(r3, r4)
                M extends java.lang.reflect.Member r0 = r3.f87548a
                java.lang.reflect.Constructor r0 = (java.lang.reflect.Constructor) r0
                i6.q r1 = new i6.q
                r2 = 3
                r1.<init>(r2)
                java.lang.Object r3 = r3.f87552e
                r1.a(r3)
                r1.b(r4)
                r3 = 0
                r1.a(r3)
                java.lang.Object r3 = r1.f59666a
                java.util.ArrayList r3 = (java.util.ArrayList) r3
                int r4 = r3.size()
                java.lang.Object[] r4 = new java.lang.Object[r4]
                java.lang.Object[] r3 = r3.toArray(r4)
                java.lang.Object r3 = r0.newInstance(r3)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p523zi.i<java.lang.reflect.Constructor<?>> {
        @Override // p523zi.h
        public final java.lang.Object call(java.lang.Object[] r3) {
                r2 = this;
                java.lang.String r0 = "args"
                kotlin.jvm.internal.l.g(r3, r0)
                zi.h.a.a(r2, r3)
                M extends java.lang.reflect.Member r2 = r2.f87548a
                java.lang.reflect.Constructor r2 = (java.lang.reflect.Constructor) r2
                i6.q r0 = new i6.q
                r1 = 2
                r0.<init>(r1)
                r0.b(r3)
                r3 = 0
                r0.a(r3)
                java.lang.Object r3 = r0.f59666a
                java.util.ArrayList r3 = (java.util.ArrayList) r3
                int r0 = r3.size()
                java.lang.Object[] r0 = new java.lang.Object[r0]
                java.lang.Object[] r3 = r3.toArray(r0)
                java.lang.Object r2 = r2.newInstance(r3)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p523zi.i<java.lang.reflect.Constructor<?>> implements p523zi.g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.Object f87553e;

        public c(java.lang.reflect.Constructor<?> r4, java.lang.Object r5) {
                r3 = this;
                java.lang.String r0 = "constructor"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.Class r0 = r4.getDeclaringClass()
                java.lang.String r1 = "getDeclaringClass(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                java.lang.reflect.Type[] r1 = r4.getGenericParameterTypes()
                java.lang.String r2 = "getGenericParameterTypes(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                r2 = 0
                r3.<init>(r4, r0, r2, r1)
                r3.f87553e = r5
                return
        }

        @Override // p523zi.h
        public final java.lang.Object call(java.lang.Object[] r4) {
                r3 = this;
                java.lang.String r0 = "args"
                kotlin.jvm.internal.l.g(r4, r0)
                zi.h.a.a(r3, r4)
                M extends java.lang.reflect.Member r0 = r3.f87548a
                java.lang.reflect.Constructor r0 = (java.lang.reflect.Constructor) r0
                i6.q r1 = new i6.q
                r2 = 2
                r1.<init>(r2)
                java.lang.Object r3 = r3.f87553e
                r1.a(r3)
                r1.b(r4)
                java.lang.Object r3 = r1.f59666a
                java.util.ArrayList r3 = (java.util.ArrayList) r3
                int r4 = r3.size()
                java.lang.Object[] r4 = new java.lang.Object[r4]
                java.lang.Object[] r3 = r3.toArray(r4)
                java.lang.Object r3 = r0.newInstance(r3)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p523zi.i<java.lang.reflect.Constructor<?>> {
        @Override // p523zi.h
        public final java.lang.Object call(java.lang.Object[] r2) {
                r1 = this;
                java.lang.String r0 = "args"
                kotlin.jvm.internal.l.g(r2, r0)
                zi.h.a.a(r1, r2)
                M extends java.lang.reflect.Member r1 = r1.f87548a
                java.lang.reflect.Constructor r1 = (java.lang.reflect.Constructor) r1
                int r0 = r2.length
                java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r0)
                java.lang.Object r1 = r1.newInstance(r2)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e extends p523zi.i<java.lang.reflect.Field> {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends zi.i.e implements p523zi.g {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final java.lang.Object f87554e;

            public a(java.lang.reflect.Field r2, java.lang.Object r3) {
                    r1 = this;
                    java.lang.String r0 = "field"
                    kotlin.jvm.internal.l.g(r2, r0)
                    r0 = 0
                    r1.<init>(r2, r0)
                    r1.f87554e = r3
                    return
            }

            @Override // zi.i.e, p523zi.h
            public final java.lang.Object call(java.lang.Object[] r2) {
                    r1 = this;
                    java.lang.String r0 = "args"
                    kotlin.jvm.internal.l.g(r2, r0)
                    zi.h.a.a(r1, r2)
                    M extends java.lang.reflect.Member r2 = r1.f87548a
                    java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
                    java.lang.Object r1 = r1.f87554e
                    java.lang.Object r1 = r2.get(r1)
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends zi.i.e implements p523zi.g {
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends zi.i.e {
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends zi.i.e {
            @Override // p523zi.i
            public final void d(java.lang.Object[] r2) {
                    r1 = this;
                    java.lang.String r0 = "args"
                    kotlin.jvm.internal.l.g(r2, r0)
                    zi.h.a.a(r1, r2)
                    java.lang.Object r2 = p042bi.n.S(r2)
                    r1.e(r2)
                    return
            }
        }

        /* JADX INFO: renamed from: zi.i$e$e, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0926e extends zi.i.e {
        }

        public e(java.lang.reflect.Field r3, boolean r4) {
                r2 = this;
                java.lang.reflect.Type r0 = r3.getGenericType()
                java.lang.String r1 = "getGenericType(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                if (r4 == 0) goto L10
                java.lang.Class r4 = r3.getDeclaringClass()
                goto L11
            L10:
                r4 = 0
            L11:
                r1 = 0
                java.lang.reflect.Type[] r1 = new java.lang.reflect.Type[r1]
                r2.<init>(r3, r0, r4, r1)
                return
        }

        @Override // p523zi.h
        public java.lang.Object call(java.lang.Object[] r2) {
                r1 = this;
                java.lang.String r0 = "args"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.d(r2)
                M extends java.lang.reflect.Member r0 = r1.f87548a
                java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
                java.lang.Class<?> r1 = r1.f87550c
                if (r1 == 0) goto L15
                java.lang.Object r1 = p042bi.n.Q(r2)
                goto L16
            L15:
                r1 = 0
            L16:
                java.lang.Object r1 = r0.get(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class f extends p523zi.i<java.lang.reflect.Field> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f87555e;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends zi.i.f implements p523zi.g {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final java.lang.Object f87556f;

            public a(java.lang.reflect.Field r2, boolean r3, java.lang.Object r4) {
                    r1 = this;
                    java.lang.String r0 = "field"
                    kotlin.jvm.internal.l.g(r2, r0)
                    r0 = 0
                    r1.<init>(r2, r3, r0)
                    r1.f87556f = r4
                    return
            }

            @Override // zi.i.f, p523zi.h
            public final java.lang.Object call(java.lang.Object[] r2) {
                    r1 = this;
                    java.lang.String r0 = "args"
                    kotlin.jvm.internal.l.g(r2, r0)
                    r1.d(r2)
                    M extends java.lang.reflect.Member r0 = r1.f87548a
                    java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
                    java.lang.Object r1 = r1.f87556f
                    java.lang.Object r2 = p042bi.n.Q(r2)
                    r0.set(r1, r2)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends zi.i.f implements p523zi.g {
            @Override // zi.i.f, p523zi.h
            public final java.lang.Object call(java.lang.Object[] r2) {
                    r1 = this;
                    java.lang.String r0 = "args"
                    kotlin.jvm.internal.l.g(r2, r0)
                    r1.d(r2)
                    M extends java.lang.reflect.Member r1 = r1.f87548a
                    java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
                    r0 = 0
                    java.lang.Object r2 = p042bi.n.c0(r2)
                    r1.set(r0, r2)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends zi.i.f {
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends zi.i.f {
            @Override // zi.i.f, p523zi.i
            public final void d(java.lang.Object[] r2) {
                    r1 = this;
                    java.lang.String r0 = "args"
                    kotlin.jvm.internal.l.g(r2, r0)
                    super.d(r2)
                    java.lang.Object r2 = p042bi.n.S(r2)
                    r1.e(r2)
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends zi.i.f {
        }

        public f(java.lang.reflect.Field r5, boolean r6, boolean r7) {
                r4 = this;
                java.lang.String r0 = "TYPE"
                java.lang.Class r1 = java.lang.Void.TYPE
                kotlin.jvm.internal.l.f(r1, r0)
                if (r7 == 0) goto Le
                java.lang.Class r7 = r5.getDeclaringClass()
                goto Lf
            Le:
                r7 = 0
            Lf:
                java.lang.reflect.Type r0 = r5.getGenericType()
                r2 = 1
                java.lang.reflect.Type[] r2 = new java.lang.reflect.Type[r2]
                r3 = 0
                r2[r3] = r0
                r4.<init>(r5, r1, r7, r2)
                r4.f87555e = r6
                return
        }

        @Override // p523zi.h
        public java.lang.Object call(java.lang.Object[] r2) {
                r1 = this;
                java.lang.String r0 = "args"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.d(r2)
                M extends java.lang.reflect.Member r0 = r1.f87548a
                java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
                java.lang.Class<?> r1 = r1.f87550c
                if (r1 == 0) goto L15
                java.lang.Object r1 = p042bi.n.Q(r2)
                goto L16
            L15:
                r1 = 0
            L16:
                java.lang.Object r2 = p042bi.n.c0(r2)
                r0.set(r1, r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        @Override // p523zi.i
        public void d(java.lang.Object[] r2) {
                r1 = this;
                java.lang.String r0 = "args"
                kotlin.jvm.internal.l.g(r2, r0)
                zi.h.a.a(r1, r2)
                boolean r1 = r1.f87555e
                if (r1 == 0) goto L1b
                java.lang.Object r1 = p042bi.n.c0(r2)
                if (r1 == 0) goto L13
                goto L1b
            L13:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "null is not allowed as a value for this property."
                r1.<init>(r2)
                throw r1
            L1b:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g extends p523zi.i<java.lang.reflect.Method> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f87557e;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends zi.i.g implements p523zi.g {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final java.lang.Object f87558f;

            public a(java.lang.reflect.Method r3, java.lang.Object r4) {
                    r2 = this;
                    java.lang.String r0 = "method"
                    kotlin.jvm.internal.l.g(r3, r0)
                    r0 = 4
                    r1 = 0
                    r2.<init>(r0, r3, r1)
                    r2.f87558f = r4
                    return
            }

            @Override // p523zi.h
            public final java.lang.Object call(java.lang.Object[] r2) {
                    r1 = this;
                    java.lang.String r0 = "args"
                    kotlin.jvm.internal.l.g(r2, r0)
                    zi.h.a.a(r1, r2)
                    java.lang.Object r0 = r1.f87558f
                    java.lang.Object r1 = r1.f(r2, r0)
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends zi.i.g implements p523zi.g {
            public b(java.lang.reflect.Method r3) {
                    r2 = this;
                    java.lang.String r0 = "method"
                    kotlin.jvm.internal.l.g(r3, r0)
                    r0 = 4
                    r1 = 0
                    r2.<init>(r0, r3, r1)
                    return
            }

            @Override // p523zi.h
            public final java.lang.Object call(java.lang.Object[] r2) {
                    r1 = this;
                    java.lang.String r0 = "args"
                    kotlin.jvm.internal.l.g(r2, r0)
                    zi.h.a.a(r1, r2)
                    r0 = 0
                    java.lang.Object r1 = r1.f(r2, r0)
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends zi.i.g implements p523zi.g {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final boolean f87559f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final java.lang.Object f87560g;

            public c(java.lang.reflect.Method r5, boolean r6, java.lang.Object r7) {
                    r4 = this;
                    java.lang.String r0 = "method"
                    kotlin.jvm.internal.l.g(r5, r0)
                    java.lang.reflect.Type[] r0 = r5.getGenericParameterTypes()
                    java.lang.String r1 = "getGenericParameterTypes(...)"
                    kotlin.jvm.internal.l.f(r0, r1)
                    int r1 = r0.length
                    r2 = 0
                    r3 = 1
                    if (r1 > r3) goto L16
                    java.lang.reflect.Type[] r0 = new java.lang.reflect.Type[r2]
                    goto L1b
                L16:
                    int r1 = r0.length
                    java.lang.Object[] r0 = p242la.C5335f0.n(r0, r3, r1)
                L1b:
                    java.lang.reflect.Type[] r0 = (java.lang.reflect.Type[]) r0
                    r4.<init>(r5, r2, r0)
                    r4.f87559f = r6
                    r4.f87560g = r7
                    return
            }

            @Override // p523zi.h
            public final java.lang.Object call(java.lang.Object[] r3) {
                    r2 = this;
                    java.lang.String r0 = "args"
                    kotlin.jvm.internal.l.g(r3, r0)
                    zi.h.a.a(r2, r3)
                    i6.q r0 = new i6.q
                    r1 = 2
                    r0.<init>(r1)
                    java.lang.Object r1 = r2.f87560g
                    r0.a(r1)
                    r0.b(r3)
                    java.lang.Object r3 = r0.f59666a
                    java.util.ArrayList r3 = (java.util.ArrayList) r3
                    int r0 = r3.size()
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    java.lang.Object[] r3 = r3.toArray(r0)
                    r0 = 0
                    java.lang.Object r2 = r2.f(r3, r0)
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends zi.i.g implements p523zi.g {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final java.lang.Object[] f87561f;

            public d(java.lang.reflect.Method r4, java.lang.Object[] r5) {
                    r3 = this;
                    java.lang.String r0 = "method"
                    kotlin.jvm.internal.l.g(r4, r0)
                    java.lang.String r0 = "boundReceiverComponents"
                    kotlin.jvm.internal.l.g(r5, r0)
                    java.lang.reflect.Type[] r0 = r4.getGenericParameterTypes()
                    java.lang.String r1 = "getGenericParameterTypes(...)"
                    kotlin.jvm.internal.l.f(r0, r1)
                    int r1 = r5.length
                    java.util.List r0 = p042bi.n.O(r1, r0)
                    java.util.Collection r0 = (java.util.Collection) r0
                    r1 = 0
                    java.lang.reflect.Type[] r2 = new java.lang.reflect.Type[r1]
                    java.lang.Object[] r0 = r0.toArray(r2)
                    java.lang.reflect.Type[] r0 = (java.lang.reflect.Type[]) r0
                    r3.<init>(r4, r1, r0)
                    r3.f87561f = r5
                    return
            }

            @Override // p523zi.h
            public final java.lang.Object call(java.lang.Object[] r3) {
                    r2 = this;
                    java.lang.String r0 = "args"
                    kotlin.jvm.internal.l.g(r3, r0)
                    zi.h.a.a(r2, r3)
                    i6.q r0 = new i6.q
                    r1 = 2
                    r0.<init>(r1)
                    java.lang.Object[] r1 = r2.f87561f
                    r0.b(r1)
                    r0.b(r3)
                    java.lang.Object r3 = r0.f59666a
                    java.util.ArrayList r3 = (java.util.ArrayList) r3
                    int r0 = r3.size()
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    java.lang.Object[] r3 = r3.toArray(r0)
                    r0 = 0
                    java.lang.Object r2 = r2.f(r3, r0)
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends zi.i.g {
            public e(java.lang.reflect.Method r3) {
                    r2 = this;
                    java.lang.String r0 = "method"
                    kotlin.jvm.internal.l.g(r3, r0)
                    r0 = 6
                    r1 = 0
                    r2.<init>(r0, r3, r1)
                    return
            }

            @Override // p523zi.h
            public final java.lang.Object call(java.lang.Object[] r5) {
                    r4 = this;
                    java.lang.String r0 = "args"
                    kotlin.jvm.internal.l.g(r5, r0)
                    zi.h.a.a(r4, r5)
                    r0 = 0
                    r1 = r5[r0]
                    int r2 = r5.length
                    r3 = 1
                    if (r2 > r3) goto L12
                    java.lang.Object[] r5 = new java.lang.Object[r0]
                    goto L17
                L12:
                    int r0 = r5.length
                    java.lang.Object[] r5 = p242la.C5335f0.n(r5, r3, r0)
                L17:
                    java.lang.Object r4 = r4.f(r5, r1)
                    return r4
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class f extends zi.i.g {
            public f(java.lang.reflect.Method r3) {
                    r2 = this;
                    java.lang.String r0 = "method"
                    kotlin.jvm.internal.l.g(r3, r0)
                    r0 = 4
                    r1 = 1
                    r2.<init>(r0, r3, r1)
                    return
            }

            @Override // p523zi.h
            public final java.lang.Object call(java.lang.Object[] r3) {
                    r2 = this;
                    java.lang.String r0 = "args"
                    kotlin.jvm.internal.l.g(r3, r0)
                    zi.h.a.a(r2, r3)
                    java.lang.Object r0 = p042bi.n.S(r3)
                    r2.e(r0)
                    int r0 = r3.length
                    r1 = 1
                    if (r0 > r1) goto L17
                    r3 = 0
                    java.lang.Object[] r3 = new java.lang.Object[r3]
                    goto L1c
                L17:
                    int r0 = r3.length
                    java.lang.Object[] r3 = p242la.C5335f0.n(r3, r1, r0)
                L1c:
                    r0 = 0
                    java.lang.Object r2 = r2.f(r3, r0)
                    return r2
            }
        }

        /* JADX INFO: renamed from: zi.i$g$g, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0927g extends zi.i.g {
            public C0927g(java.lang.reflect.Method r3) {
                    r2 = this;
                    java.lang.String r0 = "method"
                    kotlin.jvm.internal.l.g(r3, r0)
                    r0 = 6
                    r1 = 0
                    r2.<init>(r0, r3, r1)
                    return
            }

            @Override // p523zi.h
            public final java.lang.Object call(java.lang.Object[] r2) {
                    r1 = this;
                    java.lang.String r0 = "args"
                    kotlin.jvm.internal.l.g(r2, r0)
                    zi.h.a.a(r1, r2)
                    r0 = 0
                    java.lang.Object r1 = r1.f(r2, r0)
                    return r1
            }
        }

        public /* synthetic */ g(int r1, java.lang.reflect.Method r2, boolean r3) {
                r0 = this;
                r1 = r1 & 2
                if (r1 == 0) goto Le
                int r1 = r2.getModifiers()
                boolean r1 = java.lang.reflect.Modifier.isStatic(r1)
                r3 = r1 ^ 1
            Le:
                java.lang.reflect.Type[] r1 = r2.getGenericParameterTypes()
                r0.<init>(r2, r3, r1)
                return
        }

        public g(java.lang.reflect.Method r3, boolean r4, java.lang.reflect.Type[] r5) {
                r2 = this;
                java.lang.reflect.Type r0 = r3.getGenericReturnType()
                java.lang.String r1 = "getGenericReturnType(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                if (r4 == 0) goto L10
                java.lang.Class r4 = r3.getDeclaringClass()
                goto L11
            L10:
                r4 = 0
            L11:
                r2.<init>(r3, r0, r4, r5)
                java.lang.Class r3 = java.lang.Void.TYPE
                boolean r3 = r0.equals(r3)
                r2.f87557e = r3
                return
        }

        public final java.lang.Object f(java.lang.Object[] r3, java.lang.Object r4) {
                r2 = this;
                java.lang.String r0 = "args"
                kotlin.jvm.internal.l.g(r3, r0)
                M extends java.lang.reflect.Member r0 = r2.f87548a
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0
                int r1 = r3.length
                java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r1)
                java.lang.Object r3 = r0.invoke(r4, r3)
                boolean r2 = r2.f87557e
                if (r2 == 0) goto L19
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
            L19:
                return r3
        }
    }

    public i(java.lang.reflect.Member r1, java.lang.reflect.Type r2, java.lang.Class r3, java.lang.reflect.Type[] r4) {
            r0 = this;
            r0.<init>()
            r0.f87548a = r1
            r0.f87549b = r2
            r0.f87550c = r3
            if (r3 == 0) goto L2a
            i6.q r1 = new i6.q
            r2 = 2
            r1.<init>(r2)
            r1.a(r3)
            r1.b(r4)
            java.lang.Object r1 = r1.f59666a
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r2 = r1.size()
            java.lang.reflect.Type[] r2 = new java.lang.reflect.Type[r2]
            java.lang.Object[] r1 = r1.toArray(r2)
            java.util.List r1 = p042bi.o.t(r1)
            goto L2e
        L2a:
            java.util.List r1 = p042bi.n.m0(r4)
        L2e:
            r0.f87551d = r1
            return
    }

    @Override // p523zi.h
    public final M a() {
            r0 = this;
            M extends java.lang.reflect.Member r0 = r0.f87548a
            return r0
    }

    @Override // p523zi.h
    public final java.util.List<java.lang.reflect.Type> b() {
            r0 = this;
            java.util.List<java.lang.reflect.Type> r0 = r0.f87551d
            return r0
    }

    @Override // p523zi.h
    public final boolean c() {
            r0 = this;
            r0 = 0
            return r0
    }

    public void d(java.lang.Object[] r1) {
            r0 = this;
            zi.h.a.a(r0, r1)
            return
    }

    public final void e(java.lang.Object r1) {
            r0 = this;
            if (r1 == 0) goto Lf
            M extends java.lang.reflect.Member r0 = r0.f87548a
            java.lang.Class r0 = r0.getDeclaringClass()
            boolean r0 = r0.isInstance(r1)
            if (r0 == 0) goto Lf
            return
        Lf:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "An object member requires the object instance passed as the first argument."
            r0.<init>(r1)
            throw r0
    }

    @Override // p523zi.h
    public final java.lang.reflect.Type getReturnType() {
            r0 = this;
            java.lang.reflect.Type r0 = r0.f87549b
            return r0
    }
}

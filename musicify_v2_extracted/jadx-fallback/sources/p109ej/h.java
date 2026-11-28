package p109ej;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h extends p109ej.a implements java.io.Serializable {

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57380a = null;

        static {
                ej.y[] r0 = p109ej.y.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                ej.h.a.f57380a = r0
                ej.y r1 = p109ej.y.MESSAGE     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = ej.h.a.f57380a     // Catch: java.lang.NoSuchFieldError -> L1d
                ej.y r1 = p109ej.y.ENUM     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<MessageType extends p109ej.h, BuilderType extends ej.h.b> extends p109ej.a.AbstractC0676a<BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p109ej.c f57381a;

        public b() {
                r1 = this;
                r1.<init>()
                ej.o r0 = p109ej.c.f57350a
                r1.f57381a = r0
                return
        }

        public BuilderType c() {
                r1 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "This is supposed to be overridden by subclasses."
                r1.<init>(r0)
                throw r1
        }

        public /* bridge */ /* synthetic */ java.lang.Object clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                ej.h$b r0 = r0.c()
                return r0
        }

        public abstract BuilderType e(MessageType r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<MessageType extends ej.h.d<MessageType>, BuilderType extends ej.h.c<MessageType, BuilderType>> extends ej.h.b<MessageType, BuilderType> implements p109ej.q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p109ej.g<ej.h.e> f57382b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f57383c;

        public c() {
                r1 = this;
                r1.<init>()
                ej.g r0 = p109ej.g.f57374d
                r1.f57382b = r0
                return
        }

        public final void f(MessageType r4) {
                r3 = this;
                boolean r0 = r3.f57383c
                if (r0 != 0) goto Lf
                ej.g<ej.h$e> r0 = r3.f57382b
                ej.g r0 = r0.b()
                r3.f57382b = r0
                r0 = 1
                r3.f57383c = r0
            Lf:
                ej.g<ej.h$e> r3 = r3.f57382b
                ej.g<ej.h$e> r4 = r4.f57384a
                r3.getClass()
                r0 = 0
            L17:
                ej.t r1 = r4.f57375a
                java.util.List<ej.u<K, V>$b> r1 = r1.f57422b
                int r1 = r1.size()
                ej.t r2 = r4.f57375a
                if (r0 >= r1) goto L31
                java.util.List<ej.u<K, V>$b> r1 = r2.f57422b
                java.lang.Object r1 = r1.get(r0)
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                r3.h(r1)
                int r0 = r0 + 1
                goto L17
            L31:
                java.lang.Iterable r4 = r2.c()
                java.util.Iterator r4 = r4.iterator()
            L39:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L49
                java.lang.Object r0 = r4.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                r3.h(r0)
                goto L39
            L49:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d<MessageType extends ej.h.d<MessageType>> extends p109ej.h implements p109ej.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p109ej.g<ej.h.e> f57384a;

        /* JADX INFO: compiled from: MusicApp */
        public class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.util.Iterator<java.util.Map.Entry<ej.h.e, java.lang.Object>> f57385a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public java.util.Map.Entry<ej.h.e, java.lang.Object> f57386b;

            public a(ej.h.d r2) {
                    r1 = this;
                    r1.<init>()
                    ej.g<ej.h$e> r2 = r2.f57384a
                    boolean r0 = r2.f57377c
                    ej.t r2 = r2.f57375a
                    if (r0 == 0) goto L1d
                    ej.k$b r0 = new ej.k$b
                    java.util.Set r2 = r2.entrySet()
                    ej.u$d r2 = (ej.u.d) r2
                    java.util.Iterator r2 = r2.iterator()
                    r0.<init>()
                    r0.f57398a = r2
                    goto L27
                L1d:
                    java.util.Set r2 = r2.entrySet()
                    ej.u$d r2 = (ej.u.d) r2
                    java.util.Iterator r0 = r2.iterator()
                L27:
                    r1.f57385a = r0
                    boolean r2 = r0.hasNext()
                    if (r2 == 0) goto L37
                    java.lang.Object r2 = r0.next()
                    java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                    r1.f57386b = r2
                L37:
                    return
            }

            public final void a(int r5, p109ej.e r6) throws java.io.IOException {
                    r4 = this;
                L0:
                    java.util.Map$Entry<ej.h$e, java.lang.Object> r0 = r4.f57386b
                    if (r0 == 0) goto L60
                    java.lang.Object r0 = r0.getKey()
                    ej.h$e r0 = (ej.h.e) r0
                    int r0 = r0.f57387a
                    if (r0 >= r5) goto L60
                    java.util.Map$Entry<ej.h$e, java.lang.Object> r0 = r4.f57386b
                    java.lang.Object r0 = r0.getKey()
                    ej.h$e r0 = (ej.h.e) r0
                    java.util.Map$Entry<ej.h$e, java.lang.Object> r1 = r4.f57386b
                    java.lang.Object r1 = r1.getValue()
                    ej.g r2 = p109ej.g.f57374d
                    ej.x r2 = r0.f57388b
                    int r3 = r0.f57387a
                    boolean r0 = r0.f57389c
                    if (r0 == 0) goto L3a
                    java.util.List r1 = (java.util.List) r1
                    java.util.Iterator r0 = r1.iterator()
                L2c:
                    boolean r1 = r0.hasNext()
                    if (r1 == 0) goto L4b
                    java.lang.Object r1 = r0.next()
                    p109ej.g.l(r6, r2, r3, r1)
                    goto L2c
                L3a:
                    boolean r0 = r1 instanceof p109ej.k
                    if (r0 == 0) goto L48
                    ej.k r1 = (p109ej.k) r1
                    ej.p r0 = r1.a()
                    p109ej.g.l(r6, r2, r3, r0)
                    goto L4b
                L48:
                    p109ej.g.l(r6, r2, r3, r1)
                L4b:
                    java.util.Iterator<java.util.Map$Entry<ej.h$e, java.lang.Object>> r0 = r4.f57385a
                    boolean r1 = r0.hasNext()
                    if (r1 == 0) goto L5c
                    java.lang.Object r0 = r0.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    r4.f57386b = r0
                    goto L0
                L5c:
                    r0 = 0
                    r4.f57386b = r0
                    goto L0
                L60:
                    return
            }
        }

        public d() {
                r1 = this;
                r1.<init>()
                ej.g r0 = new ej.g
                r0.<init>()
                r1.f57384a = r0
                return
        }

        public d(ej.h.c<MessageType, ?> r2) {
                r1 = this;
                r1.<init>()
                ej.g<ej.h$e> r0 = r2.f57382b
                r0.g()
                r0 = 0
                r2.f57383c = r0
                ej.g<ej.h$e> r2 = r2.f57382b
                r1.f57384a = r2
                return
        }

        public final boolean d() {
                r4 = this;
                r0 = 0
                r1 = r0
            L2:
                ej.g<ej.h$e> r2 = r4.f57384a
                ej.t r2 = r2.f57375a
                java.util.List<ej.u<K, V>$b> r3 = r2.f57422b
                int r3 = r3.size()
                if (r1 >= r3) goto L20
                java.util.List<ej.u<K, V>$b> r2 = r2.f57422b
                java.lang.Object r2 = r2.get(r1)
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                boolean r2 = p109ej.g.f(r2)
                if (r2 != 0) goto L1d
                goto L3a
            L1d:
                int r1 = r1 + 1
                goto L2
            L20:
                java.lang.Iterable r4 = r2.c()
                java.util.Iterator r4 = r4.iterator()
            L28:
                boolean r1 = r4.hasNext()
                if (r1 == 0) goto L3b
                java.lang.Object r1 = r4.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                boolean r1 = p109ej.g.f(r1)
                if (r1 != 0) goto L28
            L3a:
                return r0
            L3b:
                r4 = 1
                return r4
        }

        public final int e() {
                r4 = this;
                r0 = 0
                r1 = r0
            L2:
                ej.g<ej.h$e> r2 = r4.f57384a
                ej.t r2 = r2.f57375a
                java.util.List<ej.u<K, V>$b> r3 = r2.f57422b
                int r3 = r3.size()
                if (r0 >= r3) goto L28
                java.util.List<ej.u<K, V>$b> r2 = r2.f57422b
                java.lang.Object r2 = r2.get(r0)
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r3 = r2.getKey()
                ej.g$b r3 = (ej.g.b) r3
                java.lang.Object r2 = r2.getValue()
                int r2 = p109ej.g.d(r3, r2)
                int r1 = r1 + r2
                int r0 = r0 + 1
                goto L2
            L28:
                java.lang.Iterable r4 = r2.c()
                java.util.Iterator r4 = r4.iterator()
            L30:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L4c
                java.lang.Object r0 = r4.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r2 = r0.getKey()
                ej.g$b r2 = (ej.g.b) r2
                java.lang.Object r0 = r0.getValue()
                int r0 = p109ej.g.d(r2, r0)
                int r1 = r1 + r0
                goto L30
            L4c:
                return r1
        }

        public final <Type> Type f(ej.h.f<MessageType, Type> r3) {
                r2 = this;
                r2.j(r3)
                ej.g<ej.h$e> r2 = r2.f57384a
                ej.h$e r0 = r3.f57393d
                java.lang.Object r2 = r2.e(r0)
                if (r2 != 0) goto L10
                Type r2 = r3.f57391b
                return r2
            L10:
                boolean r1 = r0.f57389c
                if (r1 == 0) goto L3d
                ej.x r0 = r0.f57388b
                ej.y r0 = r0.a()
                ej.y r1 = p109ej.y.ENUM
                if (r0 != r1) goto L3c
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.List r2 = (java.util.List) r2
                java.util.Iterator r2 = r2.iterator()
            L29:
                boolean r1 = r2.hasNext()
                if (r1 == 0) goto L3b
                java.lang.Object r1 = r2.next()
                java.lang.Object r1 = r3.a(r1)
                r0.add(r1)
                goto L29
            L3b:
                return r0
            L3c:
                return r2
            L3d:
                java.lang.Object r2 = r3.a(r2)
                return r2
        }

        public final <Type> boolean g(ej.h.f<MessageType, Type> r2) {
                r1 = this;
                r1.j(r2)
                ej.g<ej.h$e> r1 = r1.f57384a
                r1.getClass()
                ej.h$e r2 = r2.f57393d
                boolean r0 = r2.f57389c
                if (r0 != 0) goto L1a
                ej.t r1 = r1.f57375a
                java.lang.Object r1 = r1.get(r2)
                if (r1 == 0) goto L18
                r1 = 1
                return r1
            L18:
                r1 = 0
                return r1
            L1a:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "hasField() can only be called on non-repeated fields."
                r1.<init>(r2)
                throw r1
        }

        public final void h() {
                r0 = this;
                ej.g<ej.h$e> r0 = r0.f57384a
                r0.g()
                return
        }

        public final boolean i(p109ej.d r9, p109ej.e r10, p109ej.f r11, int r12) throws java.io.IOException {
                r8 = this;
                ej.p r0 = r8.getDefaultInstanceForType()
                r1 = r12 & 7
                int r2 = r12 >>> 3
                r11.getClass()
                ej.f$a r3 = new ej.f$a
                r3.<init>(r2, r0)
                java.util.Map<ej.f$a, ej.h$f<?, ?>> r0 = r11.f57371a
                java.lang.Object r0 = r0.get(r3)
                ej.h$f r0 = (ej.h.f) r0
                r2 = 2
                r3 = 0
                r4 = 1
                if (r0 != 0) goto L20
            L1d:
                r5 = r3
                r1 = r4
                goto L3f
            L20:
                ej.h$e r5 = r0.f57393d
                ej.x r6 = r5.f57388b
                ej.g r7 = p109ej.g.f57374d
                int r6 = r6.e()
                if (r1 != r6) goto L2f
                r1 = r3
                r5 = r1
                goto L3f
            L2f:
                boolean r6 = r5.f57389c
                if (r6 == 0) goto L1d
                ej.x r5 = r5.f57388b
                boolean r5 = r5.g()
                if (r5 == 0) goto L1d
                if (r1 != r2) goto L1d
                r1 = r3
                r5 = r4
            L3f:
                if (r1 == 0) goto L46
                boolean r8 = r9.q(r12, r10)
                return r8
            L46:
                r10 = 0
                ej.g<ej.h$e> r8 = r8.f57384a
                if (r5 == 0) goto L7a
                int r11 = r9.k()
                int r11 = r9.d(r11)
                ej.h$e r12 = r0.f57393d
                ej.x r0 = r12.f57388b
                ej.x r1 = p109ej.x.ENUM
                if (r0 != r1) goto L66
                int r8 = r9.b()
                if (r8 > 0) goto L62
                goto L76
            L62:
                r9.k()
                throw r10
            L66:
                int r10 = r9.b()
                if (r10 <= 0) goto L76
                ej.x r10 = r12.f57388b
                java.lang.Object r10 = p109ej.g.i(r9, r10)
                r8.a(r12, r10)
                goto L66
            L76:
                r9.c(r11)
                return r4
            L7a:
                int[] r12 = ej.h.a.f57380a
                ej.h$e r1 = r0.f57393d
                ej.x r1 = r1.f57388b
                ej.y r1 = r1.a()
                int r1 = r1.ordinal()
                r12 = r12[r1]
                ej.h$e r1 = r0.f57393d
                if (r12 == r4) goto L9e
                if (r12 == r2) goto L97
                ej.x r10 = r1.f57388b
                java.lang.Object r9 = p109ej.g.i(r9, r10)
                goto L102
            L97:
                r9.k()
                r1.getClass()
                throw r10
            L9e:
                boolean r12 = r1.f57389c
                if (r12 != 0) goto Lae
                java.lang.Object r12 = r8.e(r1)
                ej.p r12 = (p109ej.p) r12
                if (r12 == 0) goto Lae
                ej.p$a r10 = r12.toBuilder()
            Lae:
                if (r10 != 0) goto Lb6
                ej.h r10 = r0.f57392c
                ej.p$a r10 = r10.newBuilderForType()
            Lb6:
                ej.x r12 = p109ej.x.GROUP
                java.lang.String r2 = "Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit."
                ej.x r5 = r1.f57388b
                r6 = 64
                if (r5 != r12) goto Ldf
                int r12 = r9.f57365i
                if (r12 >= r6) goto Ld9
                int r12 = r12 + r4
                r9.f57365i = r12
                r10.d0(r9, r11)
                int r11 = r1.f57387a
                int r11 = r11 << 3
                r11 = r11 | 4
                r9.a(r11)
                int r11 = r9.f57365i
                int r11 = r11 - r4
                r9.f57365i = r11
                goto Lfe
            Ld9:
                ej.j r8 = new ej.j
                r8.<init>(r2)
                throw r8
            Ldf:
                int r12 = r9.k()
                int r5 = r9.f57365i
                if (r5 >= r6) goto L116
                int r12 = r9.d(r12)
                int r2 = r9.f57365i
                int r2 = r2 + r4
                r9.f57365i = r2
                r10.d0(r9, r11)
                r9.a(r3)
                int r11 = r9.f57365i
                int r11 = r11 - r4
                r9.f57365i = r11
                r9.c(r12)
            Lfe:
                ej.p r9 = r10.build()
            L102:
                boolean r10 = r1.f57389c
                if (r10 == 0) goto L10e
                java.lang.Object r9 = r0.b(r9)
                r8.a(r1, r9)
                return r4
            L10e:
                java.lang.Object r9 = r0.b(r9)
                r8.j(r1, r9)
                return r4
            L116:
                ej.j r8 = new ej.j
                r8.<init>(r2)
                throw r8
        }

        public final void j(ej.h.f<MessageType, ?> r1) {
                r0 = this;
                ej.h$d r1 = r1.f57390a
                ej.p r0 = r0.getDefaultInstanceForType()
                if (r1 != r0) goto L9
                return
            L9:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings."
                r0.<init>(r1)
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements ej.g.b<ej.h.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p109ej.x f57388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f57389c;

        public e(int r1, p109ej.x r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f57387a = r1
                r0.f57388b = r2
                r0.f57389c = r3
                return
        }

        @Override // java.lang.Comparable
        public final int compareTo(java.lang.Object r1) {
                r0 = this;
                ej.h$e r1 = (ej.h.e) r1
                int r0 = r0.f57387a
                int r1 = r1.f57387a
                int r0 = r0 - r1
                return r0
        }

        @Override // ej.g.b
        public final int getNumber() {
                r0 = this;
                int r0 = r0.f57387a
                return r0
        }

        @Override // ej.g.b
        public final p109ej.y h() {
                r0 = this;
                ej.x r0 = r0.f57388b
                ej.y r0 = r0.a()
                return r0
        }

        @Override // ej.g.b
        public final boolean i() {
                r0 = this;
                boolean r0 = r0.f57389c
                return r0
        }

        @Override // ej.g.b
        public final p109ej.x j() {
                r0 = this;
                ej.x r0 = r0.f57388b
                return r0
        }

        @Override // ej.g.b
        public final boolean k() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // ej.g.b
        public final ej.h.b m(ej.p.a r1, p109ej.p r2) {
                r0 = this;
                ej.h$b r1 = (ej.h.b) r1
                ej.h r2 = (p109ej.h) r2
                ej.h$b r0 = r1.e(r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f<ContainingType extends p109ej.p, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ej.h.d f57390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Type f57391b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p109ej.h f57392c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ej.h.e f57393d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.reflect.Method f57394e;

        public f(ej.h.d r3, java.lang.Object r4, p109ej.h r5, ej.h.e r6, java.lang.Class r7) {
                r2 = this;
                r2.<init>()
                if (r3 == 0) goto L57
                ej.x r0 = p109ej.x.MESSAGE
                ej.x r1 = r6.f57388b
                if (r1 != r0) goto L16
                if (r5 == 0) goto Le
                goto L16
            Le:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "Null messageDefaultInstance"
                r2.<init>(r3)
                throw r2
            L16:
                r2.f57390a = r3
                r2.f57391b = r4
                r2.f57392c = r5
                r2.f57393d = r6
                java.lang.Class<ej.i$a> r3 = ej.i.a.class
                boolean r3 = r3.isAssignableFrom(r7)
                if (r3 == 0) goto L53
                java.lang.String r3 = "valueOf"
                java.lang.Class r4 = java.lang.Integer.TYPE
                java.lang.Class[] r4 = new java.lang.Class[]{r4}
                java.lang.reflect.Method r3 = r7.getMethod(r3, r4)     // Catch: java.lang.NoSuchMethodException -> L35
                r2.f57394e = r3
                return
            L35:
                r2 = move-exception
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                java.lang.String r4 = r7.getName()
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                int r6 = r4.length()
                int r6 = r6 + 52
                r5.<init>(r6)
                java.lang.String r6 = "Generated message class \""
                java.lang.String r7 = "\" missing method \"valueOf\"."
                java.lang.String r4 = F9.k.c(r5, r6, r4, r7)
                r3.<init>(r4, r2)
                throw r3
            L53:
                r3 = 0
                r2.f57394e = r3
                return
            L57:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "Null containingTypeDefaultInstance"
                r2.<init>(r3)
                throw r2
        }

        public final java.lang.Object a(java.lang.Object r3) {
                r2 = this;
                ej.h$e r0 = r2.f57393d
                ej.x r0 = r0.f57388b
                ej.y r0 = r0.a()
                ej.y r1 = p109ej.y.ENUM
                if (r0 != r1) goto L3e
                java.lang.reflect.Method r2 = r2.f57394e
                java.lang.Integer r3 = (java.lang.Integer) r3
                java.lang.Object[] r3 = new java.lang.Object[]{r3}
                r0 = 0
                java.lang.Object r2 = r2.invoke(r0, r3)     // Catch: java.lang.reflect.InvocationTargetException -> L1a java.lang.IllegalAccessException -> L35
                return r2
            L1a:
                r2 = move-exception
                java.lang.Throwable r2 = r2.getCause()
                boolean r3 = r2 instanceof java.lang.RuntimeException
                if (r3 != 0) goto L32
                boolean r3 = r2 instanceof java.lang.Error
                if (r3 == 0) goto L2a
                java.lang.Error r2 = (java.lang.Error) r2
                throw r2
            L2a:
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                java.lang.String r0 = "Unexpected exception thrown by generated accessor method."
                r3.<init>(r0, r2)
                throw r3
            L32:
                java.lang.RuntimeException r2 = (java.lang.RuntimeException) r2
                throw r2
            L35:
                r2 = move-exception
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                java.lang.String r0 = "Couldn't use Java reflection to implement protocol message reflection."
                r3.<init>(r0, r2)
                throw r3
            L3e:
                return r3
        }

        public final java.lang.Object b(java.lang.Object r2) {
                r1 = this;
                ej.h$e r1 = r1.f57393d
                ej.x r1 = r1.f57388b
                ej.y r1 = r1.a()
                ej.y r0 = p109ej.y.ENUM
                if (r1 != r0) goto L17
                ej.i$a r2 = (ej.i.a) r2
                int r1 = r2.getNumber()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                return r1
            L17:
                return r2
        }
    }

    public h() {
            r0 = this;
            r0.<init>()
            return
    }

    public static ej.h.f b(ej.h.d r6, p109ej.h r7, int r8, p109ej.x r9, java.lang.Class r10) {
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            ej.h$f r0 = new ej.h$f
            ej.h$e r4 = new ej.h$e
            r1 = 1
            r4.<init>(r8, r9, r1)
            r1 = r6
            r3 = r7
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public static ej.h.f c(ej.h.d r3, java.io.Serializable r4, p109ej.h r5, int r6, p109ej.x r7, java.lang.Class r8) {
            r0 = r6
            r6 = r5
            r5 = r4
            r4 = r3
            ej.h$f r3 = new ej.h$f
            r1 = r7
            ej.h$e r7 = new ej.h$e
            r2 = 0
            r7.<init>(r0, r1, r2)
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
    }
}

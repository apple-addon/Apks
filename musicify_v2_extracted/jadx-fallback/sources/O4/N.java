package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class N<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O4.C1803m f14672b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final O4.N.a f14673c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O4.C1801k f14674d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O4.C1802l f14675e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O4.C1806p f14676f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O4.C1804n f14677g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final O4.C1805o f14678h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final O4.C1799i f14679i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final O4.C1797g f14680j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final O4.C1798h f14681k = null;
    public static final O4.C1795e l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final O4.C1793c f14682m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final O4.C1794d f14683n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final O4.Y f14684o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final O4.W f14685p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final O4.X f14686q = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f14687a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends O4.N<java.lang.Integer> {
        @Override // O4.N
        public final java.lang.Object a(java.lang.String r1, android.os.Bundle r2) {
                r0 = this;
                java.lang.String r0 = "bundle"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r1, r0)
                int r0 = p218k5.b.a(r1, r2)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                return r0
        }

        @Override // O4.N
        public final java.lang.String b() {
                r0 = this;
                java.lang.String r0 = "reference"
                return r0
        }

        @Override // O4.N
        public final java.lang.Integer d(java.lang.String r2) {
                r1 = this;
                java.lang.String r1 = "value"
                kotlin.jvm.internal.l.g(r2, r1)
                r1 = 0
                java.lang.String r0 = "0x"
                boolean r1 = Gj.w.E(r2, r0, r1)
                if (r1 == 0) goto L22
                r1 = 2
                java.lang.String r1 = r2.substring(r1)
                java.lang.String r2 = "substring(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                r2 = 16
                Gj.C1149a.h(r2)
                int r1 = java.lang.Integer.parseInt(r1, r2)
                goto L26
            L22:
                int r1 = java.lang.Integer.parseInt(r2)
            L26:
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                return r1
        }

        @Override // O4.N
        public final void e(android.os.Bundle r1, java.lang.String r2, java.lang.Integer r3) {
                r0 = this;
                java.lang.Number r3 = (java.lang.Number) r3
                int r0 = r3.intValue()
                java.lang.String r3 = "key"
                kotlin.jvm.internal.l.g(r2, r3)
                r1.putInt(r2, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static O4.N a(java.lang.String r2, java.lang.String r3) {
                java.lang.String r0 = "integer"
                boolean r0 = r0.equals(r2)
                O4.Y r1 = O4.N.f14684o
                if (r0 == 0) goto Le
                O4.m r0 = O4.N.f14672b
                goto Lad
            Le:
                java.lang.String r0 = "integer[]"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L1a
                O4.k r0 = O4.N.f14674d
                goto Lad
            L1a:
                java.lang.String r0 = "List<Int>"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L26
                O4.l r0 = O4.N.f14675e
                goto Lad
            L26:
                java.lang.String r0 = "long"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L32
                O4.p r0 = O4.N.f14676f
                goto Lad
            L32:
                java.lang.String r0 = "long[]"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L3e
                O4.n r0 = O4.N.f14677g
                goto Lad
            L3e:
                java.lang.String r0 = "List<Long>"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L4a
                O4.o r0 = O4.N.f14678h
                goto Lad
            L4a:
                java.lang.String r0 = "boolean"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L55
                O4.e r0 = O4.N.l
                goto Lad
            L55:
                java.lang.String r0 = "boolean[]"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L60
                O4.c r0 = O4.N.f14682m
                goto Lad
            L60:
                java.lang.String r0 = "List<Boolean>"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L6b
                O4.d r0 = O4.N.f14683n
                goto Lad
            L6b:
                java.lang.String r0 = "string"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L75
                r0 = r1
                goto Lad
            L75:
                java.lang.String r0 = "string[]"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L80
                O4.W r0 = O4.N.f14685p
                goto Lad
            L80:
                java.lang.String r0 = "List<String>"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L8b
                O4.X r0 = O4.N.f14686q
                goto Lad
            L8b:
                java.lang.String r0 = "float"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L96
                O4.i r0 = O4.N.f14679i
                goto Lad
            L96:
                java.lang.String r0 = "float[]"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto La1
                O4.g r0 = O4.N.f14680j
                goto Lad
            La1:
                java.lang.String r0 = "List<Float>"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto Lac
                O4.h r0 = O4.N.f14681k
                goto Lad
            Lac:
                r0 = 0
            Lad:
                if (r0 != 0) goto L119
                java.lang.String r0 = "reference"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto Lba
                O4.N$a r2 = O4.N.f14673c
                return r2
            Lba:
                if (r2 == 0) goto L118
                int r0 = r2.length()
                if (r0 != 0) goto Lc3
                goto L118
            Lc3:
                java.lang.String r0 = "."
                r1 = 0
                boolean r0 = Gj.w.E(r2, r0, r1)     // Catch: java.lang.ClassNotFoundException -> L111
                if (r0 == 0) goto Ld3
                if (r3 == 0) goto Ld3
                java.lang.String r3 = r3.concat(r2)     // Catch: java.lang.ClassNotFoundException -> L111
                goto Ld4
            Ld3:
                r3 = r2
            Ld4:
                java.lang.String r0 = "[]"
                boolean r2 = Gj.w.x(r2, r0, r1)     // Catch: java.lang.ClassNotFoundException -> L111
                if (r2 == 0) goto Leb
                int r0 = r3.length()     // Catch: java.lang.ClassNotFoundException -> L111
                int r0 = r0 + (-2)
                java.lang.String r3 = r3.substring(r1, r0)     // Catch: java.lang.ClassNotFoundException -> L111
                java.lang.String r0 = "substring(...)"
                kotlin.jvm.internal.l.f(r3, r0)     // Catch: java.lang.ClassNotFoundException -> L111
            Leb:
                java.lang.Class r0 = java.lang.Class.forName(r3)     // Catch: java.lang.ClassNotFoundException -> L111
                O4.N r2 = b(r0, r2)     // Catch: java.lang.ClassNotFoundException -> L111
                if (r2 == 0) goto Lf6
                return r2
            Lf6:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.ClassNotFoundException -> L111
                r2.<init>()     // Catch: java.lang.ClassNotFoundException -> L111
                r2.append(r3)     // Catch: java.lang.ClassNotFoundException -> L111
                java.lang.String r3 = " is not Serializable or Parcelable."
                r2.append(r3)     // Catch: java.lang.ClassNotFoundException -> L111
                java.lang.String r2 = r2.toString()     // Catch: java.lang.ClassNotFoundException -> L111
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch: java.lang.ClassNotFoundException -> L111
                java.lang.String r2 = r2.toString()     // Catch: java.lang.ClassNotFoundException -> L111
                r3.<init>(r2)     // Catch: java.lang.ClassNotFoundException -> L111
                throw r3     // Catch: java.lang.ClassNotFoundException -> L111
            L111:
                r2 = move-exception
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                r3.<init>(r2)
                throw r3
            L118:
                return r1
            L119:
                return r0
        }

        public static O4.N b(java.lang.Class r1, boolean r2) {
                java.lang.Class<android.os.Parcelable> r0 = android.os.Parcelable.class
                boolean r0 = r0.isAssignableFrom(r1)
                if (r0 == 0) goto L16
                if (r2 == 0) goto L10
                O4.N$d r2 = new O4.N$d
                r2.<init>(r1)
                return r2
            L10:
                O4.N$e r2 = new O4.N$e
                r2.<init>(r1)
                return r2
            L16:
                java.lang.Class<java.lang.Enum> r0 = java.lang.Enum.class
                boolean r0 = r0.isAssignableFrom(r1)
                if (r0 == 0) goto L26
                if (r2 != 0) goto L26
                O4.N$c r2 = new O4.N$c
                r2.<init>(r1)
                return r2
            L26:
                java.lang.Class<java.io.Serializable> r0 = java.io.Serializable.class
                boolean r0 = r0.isAssignableFrom(r1)
                if (r0 == 0) goto L3c
                if (r2 == 0) goto L36
                O4.N$f r2 = new O4.N$f
                r2.<init>(r1)
                return r2
            L36:
                O4.N$g r2 = new O4.N$g
                r2.<init>(r1)
                return r2
            L3c:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<D extends java.lang.Enum<?>> extends O4.N.g<D> {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final java.lang.Class<D> f14688s;

        public c(java.lang.Class<D> r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0, r2)
                boolean r0 = r2.isEnum()
                if (r0 == 0) goto Ld
                r1.f14688s = r2
                return
            Ld:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r2)
                java.lang.String r2 = " is not an Enum type."
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r1 = r1.toString()
                r2.<init>(r1)
                throw r2
        }

        @Override // O4.N.g, O4.N
        public final java.lang.String b() {
                r0 = this;
                java.lang.Class<D extends java.lang.Enum<?>> r0 = r0.f14688s
                java.lang.String r0 = r0.getName()
                return r0
        }

        @Override // O4.N.g, O4.N
        public final /* bridge */ /* synthetic */ java.lang.Object d(java.lang.String r1) {
                r0 = this;
                java.lang.Enum r0 = r0.h(r1)
                return r0
        }

        @Override // O4.N.g
        public final /* bridge */ /* synthetic */ java.io.Serializable g(java.lang.String r1) {
                r0 = this;
                java.lang.Enum r0 = r0.h(r1)
                return r0
        }

        public final D h(java.lang.String r7) {
                r6 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r7, r0)
                java.lang.Class<D extends java.lang.Enum<?>> r6 = r6.f14688s
                java.lang.Object[] r0 = r6.getEnumConstants()
                java.lang.String r1 = "getEnumConstants(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                int r1 = r0.length
                r2 = 0
            L12:
                if (r2 >= r1) goto L28
                r3 = r0[r2]
                r4 = r3
                java.lang.Enum r4 = (java.lang.Enum) r4
                java.lang.String r4 = r4.name()
                r5 = 1
                boolean r4 = Gj.w.y(r4, r7, r5)
                if (r4 == 0) goto L25
                goto L29
            L25:
                int r2 = r2 + 1
                goto L12
            L28:
                r3 = 0
            L29:
                java.lang.Enum r3 = (java.lang.Enum) r3
                if (r3 == 0) goto L2e
                return r3
            L2e:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Enum value "
                java.lang.String r2 = " not found for type "
                java.lang.StringBuilder r7 = H.C1151a.h(r1, r7, r2)
                java.lang.String r6 = r6.getName()
                r7.append(r6)
                r6 = 46
                r7.append(r6)
                java.lang.String r6 = r7.toString()
                r0.<init>(r6)
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<D extends android.os.Parcelable> extends O4.N<D[]> {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final java.lang.Class<D[]> f14689r;

        public d(java.lang.Class<D> r3) {
                r2 = this;
                java.lang.String r0 = "[L"
                r1 = 1
                r2.<init>(r1)
                java.lang.Class<android.os.Parcelable> r1 = android.os.Parcelable.class
                boolean r1 = r1.isAssignableFrom(r3)
                if (r1 == 0) goto L31
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.ClassNotFoundException -> L2a
                r1.<init>(r0)     // Catch: java.lang.ClassNotFoundException -> L2a
                java.lang.String r3 = r3.getName()     // Catch: java.lang.ClassNotFoundException -> L2a
                r1.append(r3)     // Catch: java.lang.ClassNotFoundException -> L2a
                r3 = 59
                r1.append(r3)     // Catch: java.lang.ClassNotFoundException -> L2a
                java.lang.String r3 = r1.toString()     // Catch: java.lang.ClassNotFoundException -> L2a
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.ClassNotFoundException -> L2a
                r2.f14689r = r3
                return
            L2a:
                r2 = move-exception
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                r3.<init>(r2)
                throw r3
            L31:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r3)
                java.lang.String r3 = " does not implement Parcelable."
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r2 = r2.toString()
                r3.<init>(r2)
                throw r3
        }

        @Override // O4.N
        public final java.lang.Object a(java.lang.String r1, android.os.Bundle r2) {
                r0 = this;
                java.lang.String r0 = "bundle"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.Object r0 = r2.get(r1)
                android.os.Parcelable[] r0 = (android.os.Parcelable[]) r0
                return r0
        }

        @Override // O4.N
        public final java.lang.String b() {
                r0 = this;
                java.lang.Class<D extends android.os.Parcelable[]> r0 = r0.f14689r
                java.lang.String r0 = r0.getName()
                return r0
        }

        @Override // O4.N
        public final java.lang.Object d(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Arrays don't support default values."
                r0.<init>(r1)
                throw r0
        }

        @Override // O4.N
        public final void e(android.os.Bundle r2, java.lang.String r3, java.lang.Object r4) {
                r1 = this;
                android.os.Parcelable[] r4 = (android.os.Parcelable[]) r4
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.Class<D extends android.os.Parcelable[]> r1 = r1.f14689r
                r1.cast(r4)
                r2.putParcelableArray(r3, r4)
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L4
                r2 = 1
                return r2
            L4:
                if (r3 == 0) goto L1e
                java.lang.Class r0 = r3.getClass()
                java.lang.Class<O4.N$d> r1 = O4.N.d.class
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L13
                goto L1e
            L13:
                O4.N$d r3 = (O4.N.d) r3
                java.lang.Class<D extends android.os.Parcelable[]> r2 = r2.f14689r
                java.lang.Class<D extends android.os.Parcelable[]> r3 = r3.f14689r
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                return r2
            L1e:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r0 = this;
                java.lang.Class<D extends android.os.Parcelable[]> r0 = r0.f14689r
                int r0 = r0.hashCode()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<D> extends O4.N<D> {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final java.lang.Class<D> f14690r;

        public e(java.lang.Class<D> r2) {
                r1 = this;
                r0 = 1
                r1.<init>(r0)
                java.lang.Class<android.os.Parcelable> r0 = android.os.Parcelable.class
                boolean r0 = r0.isAssignableFrom(r2)
                if (r0 != 0) goto L30
                java.lang.Class<java.io.Serializable> r0 = java.io.Serializable.class
                boolean r0 = r0.isAssignableFrom(r2)
                if (r0 == 0) goto L15
                goto L30
            L15:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r2)
                java.lang.String r2 = " does not implement Parcelable or Serializable."
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r1 = r1.toString()
                r2.<init>(r1)
                throw r2
            L30:
                r1.f14690r = r2
                return
        }

        @Override // O4.N
        public final java.lang.Object a(java.lang.String r1, android.os.Bundle r2) {
                r0 = this;
                java.lang.String r0 = "bundle"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.Object r0 = r2.get(r1)
                return r0
        }

        @Override // O4.N
        public final java.lang.String b() {
                r0 = this;
                java.lang.Class<D> r0 = r0.f14690r
                java.lang.String r0 = r0.getName()
                return r0
        }

        @Override // O4.N
        public final D d(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Parcelables don't support default values."
                r0.<init>(r1)
                throw r0
        }

        @Override // O4.N
        public final void e(android.os.Bundle r2, java.lang.String r3, D r4) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.Class<D> r1 = r1.f14690r
                r1.cast(r4)
                if (r4 == 0) goto L1b
                boolean r1 = r4 instanceof android.os.Parcelable
                if (r1 == 0) goto L11
                goto L1b
            L11:
                boolean r1 = r4 instanceof java.io.Serializable
                if (r1 == 0) goto L1a
                java.io.Serializable r4 = (java.io.Serializable) r4
                r2.putSerializable(r3, r4)
            L1a:
                return
            L1b:
                android.os.Parcelable r4 = (android.os.Parcelable) r4
                r2.putParcelable(r3, r4)
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L4
                r2 = 1
                return r2
            L4:
                if (r3 == 0) goto L1e
                java.lang.Class r0 = r3.getClass()
                java.lang.Class<O4.N$e> r1 = O4.N.e.class
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L13
                goto L1e
            L13:
                O4.N$e r3 = (O4.N.e) r3
                java.lang.Class<D> r2 = r2.f14690r
                java.lang.Class<D> r3 = r3.f14690r
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                return r2
            L1e:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r0 = this;
                java.lang.Class<D> r0 = r0.f14690r
                int r0 = r0.hashCode()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f<D extends java.io.Serializable> extends O4.N<D[]> {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final java.lang.Class<D[]> f14691r;

        public f(java.lang.Class<D> r3) {
                r2 = this;
                java.lang.String r0 = "[L"
                r1 = 1
                r2.<init>(r1)
                java.lang.Class<java.io.Serializable> r1 = java.io.Serializable.class
                boolean r1 = r1.isAssignableFrom(r3)
                if (r1 == 0) goto L31
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.ClassNotFoundException -> L2a
                r1.<init>(r0)     // Catch: java.lang.ClassNotFoundException -> L2a
                java.lang.String r3 = r3.getName()     // Catch: java.lang.ClassNotFoundException -> L2a
                r1.append(r3)     // Catch: java.lang.ClassNotFoundException -> L2a
                r3 = 59
                r1.append(r3)     // Catch: java.lang.ClassNotFoundException -> L2a
                java.lang.String r3 = r1.toString()     // Catch: java.lang.ClassNotFoundException -> L2a
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.ClassNotFoundException -> L2a
                r2.f14691r = r3
                return
            L2a:
                r2 = move-exception
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                r3.<init>(r2)
                throw r3
            L31:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r3)
                java.lang.String r3 = " does not implement Serializable."
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r2 = r2.toString()
                r3.<init>(r2)
                throw r3
        }

        @Override // O4.N
        public final java.lang.Object a(java.lang.String r1, android.os.Bundle r2) {
                r0 = this;
                java.lang.String r0 = "bundle"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.Object r0 = r2.get(r1)
                java.io.Serializable[] r0 = (java.io.Serializable[]) r0
                return r0
        }

        @Override // O4.N
        public final java.lang.String b() {
                r0 = this;
                java.lang.Class<D extends java.io.Serializable[]> r0 = r0.f14691r
                java.lang.String r0 = r0.getName()
                return r0
        }

        @Override // O4.N
        public final java.lang.Object d(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Arrays don't support default values."
                r0.<init>(r1)
                throw r0
        }

        @Override // O4.N
        public final void e(android.os.Bundle r2, java.lang.String r3, java.lang.Object r4) {
                r1 = this;
                java.io.Serializable[] r4 = (java.io.Serializable[]) r4
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.Class<D extends java.io.Serializable[]> r1 = r1.f14691r
                r1.cast(r4)
                r2.putSerializable(r3, r4)
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L4
                r2 = 1
                return r2
            L4:
                if (r3 == 0) goto L1e
                java.lang.Class r0 = r3.getClass()
                java.lang.Class<O4.N$f> r1 = O4.N.f.class
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L13
                goto L1e
            L13:
                O4.N$f r3 = (O4.N.f) r3
                java.lang.Class<D extends java.io.Serializable[]> r2 = r2.f14691r
                java.lang.Class<D extends java.io.Serializable[]> r3 = r3.f14691r
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                return r2
            L1e:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r0 = this;
                java.lang.Class<D extends java.io.Serializable[]> r0 = r0.f14691r
                int r0 = r0.hashCode()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g<D extends java.io.Serializable> extends O4.N<D> {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final java.lang.Class<D> f14692r;

        public g(int r1, java.lang.Class r2) {
                r0 = this;
                r1 = 0
                r0.<init>(r1)
                java.lang.Class<java.io.Serializable> r1 = java.io.Serializable.class
                boolean r1 = r1.isAssignableFrom(r2)
                if (r1 == 0) goto Lf
                r0.f14692r = r2
                return
            Lf:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r2)
                java.lang.String r1 = " does not implement Serializable."
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r0 = r0.toString()
                r1.<init>(r0)
                throw r1
        }

        public g(java.lang.Class<D> r2) {
                r1 = this;
                r0 = 1
                r1.<init>(r0)
                java.lang.Class<java.io.Serializable> r0 = java.io.Serializable.class
                boolean r0 = r0.isAssignableFrom(r2)
                if (r0 == 0) goto L30
                boolean r0 = r2.isEnum()
                if (r0 != 0) goto L15
                r1.f14692r = r2
                return
            L15:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r2)
                java.lang.String r2 = " is an Enum. You should use EnumType instead."
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r1 = r1.toString()
                r2.<init>(r1)
                throw r2
            L30:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r2)
                java.lang.String r2 = " does not implement Serializable."
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r1 = r1.toString()
                r2.<init>(r1)
                throw r2
        }

        @Override // O4.N
        public final java.lang.Object a(java.lang.String r1, android.os.Bundle r2) {
                r0 = this;
                java.lang.String r0 = "bundle"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.Object r0 = r2.get(r1)
                java.io.Serializable r0 = (java.io.Serializable) r0
                return r0
        }

        @Override // O4.N
        public java.lang.String b() {
                r0 = this;
                java.lang.Class<D extends java.io.Serializable> r0 = r0.f14692r
                java.lang.String r0 = r0.getName()
                return r0
        }

        @Override // O4.N
        public /* bridge */ /* synthetic */ java.lang.Object d(java.lang.String r1) {
                r0 = this;
                java.io.Serializable r0 = r0.g(r1)
                return r0
        }

        @Override // O4.N
        public final void e(android.os.Bundle r2, java.lang.String r3, java.lang.Object r4) {
                r1 = this;
                java.io.Serializable r4 = (java.io.Serializable) r4
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.Class<D extends java.io.Serializable> r1 = r1.f14692r
                r1.cast(r4)
                r2.putSerializable(r3, r4)
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L4
                r1 = 1
                return r1
            L4:
                boolean r0 = r2 instanceof O4.N.g
                if (r0 != 0) goto La
                r1 = 0
                return r1
            La:
                O4.N$g r2 = (O4.N.g) r2
                java.lang.Class<D extends java.io.Serializable> r2 = r2.f14692r
                java.lang.Class<D extends java.io.Serializable> r1 = r1.f14692r
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                return r1
        }

        public D g(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Serializables don't support default values."
                r0.<init>(r1)
                throw r0
        }

        public final int hashCode() {
                r0 = this;
                java.lang.Class<D extends java.io.Serializable> r0 = r0.f14692r
                int r0 = r0.hashCode()
                return r0
        }
    }

    static {
            O4.m r0 = new O4.m
            r1 = 0
            r0.<init>(r1)
            O4.N.f14672b = r0
            O4.N$a r0 = new O4.N$a
            r0.<init>(r1)
            O4.N.f14673c = r0
            O4.k r0 = new O4.k
            r2 = 1
            r0.<init>(r2)
            O4.N.f14674d = r0
            O4.l r0 = new O4.l
            r0.<init>(r2)
            O4.N.f14675e = r0
            O4.p r0 = new O4.p
            r0.<init>(r1)
            O4.N.f14676f = r0
            O4.n r0 = new O4.n
            r0.<init>(r2)
            O4.N.f14677g = r0
            O4.o r0 = new O4.o
            r0.<init>(r2)
            O4.N.f14678h = r0
            O4.i r0 = new O4.i
            r0.<init>(r1)
            O4.N.f14679i = r0
            O4.g r0 = new O4.g
            r0.<init>(r2)
            O4.N.f14680j = r0
            O4.h r0 = new O4.h
            r0.<init>(r2)
            O4.N.f14681k = r0
            O4.e r0 = new O4.e
            r0.<init>(r1)
            O4.N.l = r0
            O4.c r0 = new O4.c
            r0.<init>(r2)
            O4.N.f14682m = r0
            O4.d r0 = new O4.d
            r0.<init>(r2)
            O4.N.f14683n = r0
            O4.Y r0 = new O4.Y
            r0.<init>(r2)
            O4.N.f14684o = r0
            O4.W r0 = new O4.W
            r0.<init>(r2)
            O4.N.f14685p = r0
            O4.X r0 = new O4.X
            r0.<init>(r2)
            O4.N.f14686q = r0
            return
    }

    public N(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f14687a = r1
            return
    }

    public abstract java.lang.Object a(java.lang.String r1, android.os.Bundle r2);

    public java.lang.String b() {
            r0 = this;
            java.lang.String r0 = "nav_type"
            return r0
    }

    public java.lang.Object c(java.lang.Object r1, java.lang.String r2) {
            r0 = this;
            java.lang.Object r0 = r0.d(r2)
            return r0
    }

    public abstract T d(java.lang.String r1);

    public abstract void e(android.os.Bundle r1, java.lang.String r2, T r3);

    public java.lang.String f(T r1) {
            r0 = this;
            java.lang.String r0 = java.lang.String.valueOf(r1)
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.b()
            return r0
    }
}

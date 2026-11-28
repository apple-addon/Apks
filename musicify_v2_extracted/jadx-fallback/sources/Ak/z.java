package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class z<T> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Ak.z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Method f711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f712b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ak.InterfaceC0954h<T, jk.C> f713c;

        public a(java.lang.reflect.Method r1, int r2, Ak.InterfaceC0954h<T, jk.C> r3) {
                r0 = this;
                r0.<init>()
                r0.f711a = r1
                r0.f712b = r2
                r0.f713c = r3
                return
        }

        @Override // Ak.z
        public final void a(Ak.C r5, T r6) {
                r4 = this;
                java.lang.reflect.Method r0 = r4.f711a
                r1 = 0
                int r2 = r4.f712b
                if (r6 == 0) goto L2d
                Ak.h<T, jk.C> r4 = r4.f713c     // Catch: java.io.IOException -> L12
                java.lang.Object r4 = r4.convert(r6)     // Catch: java.io.IOException -> L12
                jk.C r4 = (jk.C) r4     // Catch: java.io.IOException -> L12
                r5.f585k = r4
                return
            L12:
                r4 = move-exception
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r3 = "Unable to convert "
                r5.<init>(r3)
                r5.append(r6)
                java.lang.String r6 = " to RequestBody"
                r5.append(r6)
                java.lang.String r5 = r5.toString()
                java.lang.Object[] r6 = new java.lang.Object[r1]
                java.lang.IllegalArgumentException r4 = Ak.K.l(r0, r4, r2, r5, r6)
                throw r4
            L2d:
                java.lang.String r4 = "Body parameter value must not be null."
                java.lang.Object[] r5 = new java.lang.Object[r1]
                java.lang.IllegalArgumentException r4 = Ak.K.k(r0, r2, r4, r5)
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends Ak.z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ak.C0948b.d f715b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f716c;

        public b(java.lang.String r3, boolean r4) {
                r2 = this;
                Ak.b$d r0 = Ak.C0948b.d.f645a
                r2.<init>()
                java.lang.String r1 = "name == null"
                java.util.Objects.requireNonNull(r3, r1)
                r2.f714a = r3
                r2.f715b = r0
                r2.f716c = r4
                return
        }

        @Override // Ak.z
        public final void a(Ak.C r2, T r3) throws java.io.IOException {
                r1 = this;
                if (r3 != 0) goto L3
                goto Le
            L3:
                Ak.b$d r0 = r1.f715b
                r0.getClass()
                java.lang.String r3 = r3.toString()
                if (r3 != 0) goto Lf
            Le:
                return
            Lf:
                java.lang.String r0 = r1.f714a
                boolean r1 = r1.f716c
                r2.a(r0, r3, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends Ak.z<java.util.Map<java.lang.String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Method f717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f718b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f719c;

        public c(int r1, java.lang.reflect.Method r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f717a = r2
                r0.f718b = r1
                r0.f719c = r3
                return
        }

        @Override // Ak.z
        public final void a(Ak.C r8, java.lang.Object r9) throws java.io.IOException {
                r7 = this;
                java.util.Map r9 = (java.util.Map) r9
                java.lang.reflect.Method r0 = r7.f717a
                r1 = 0
                int r2 = r7.f718b
                if (r9 == 0) goto L7e
                java.util.Set r9 = r9.entrySet()
                java.util.Iterator r9 = r9.iterator()
            L11:
                boolean r3 = r9.hasNext()
                if (r3 == 0) goto L7d
                java.lang.Object r3 = r9.next()
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                java.lang.Object r4 = r3.getKey()
                java.lang.String r4 = (java.lang.String) r4
                if (r4 == 0) goto L74
                java.lang.Object r3 = r3.getValue()
                java.lang.String r5 = "'."
                if (r3 == 0) goto L67
                java.lang.String r6 = r3.toString()
                if (r6 == 0) goto L39
                boolean r3 = r7.f719c
                r8.a(r4, r6, r3)
                goto L11
            L39:
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                java.lang.String r8 = "Field map value '"
                r7.<init>(r8)
                r7.append(r3)
                java.lang.String r8 = "' converted to null by "
                r7.append(r8)
                java.lang.Class<Ak.b$d> r8 = Ak.C0948b.d.class
                java.lang.String r8 = r8.getName()
                r7.append(r8)
                java.lang.String r8 = " for key '"
                r7.append(r8)
                r7.append(r4)
                r7.append(r5)
                java.lang.String r7 = r7.toString()
                java.lang.Object[] r8 = new java.lang.Object[r1]
                java.lang.IllegalArgumentException r7 = Ak.K.k(r0, r2, r7, r8)
                throw r7
            L67:
                java.lang.String r7 = "Field map contained null value for key '"
                java.lang.String r7 = F9.j.c(r7, r4, r5)
                java.lang.Object[] r8 = new java.lang.Object[r1]
                java.lang.IllegalArgumentException r7 = Ak.K.k(r0, r2, r7, r8)
                throw r7
            L74:
                java.lang.String r7 = "Field map contained null key."
                java.lang.Object[] r8 = new java.lang.Object[r1]
                java.lang.IllegalArgumentException r7 = Ak.K.k(r0, r2, r7, r8)
                throw r7
            L7d:
                return
            L7e:
                java.lang.String r7 = "Field map was null."
                java.lang.Object[] r8 = new java.lang.Object[r1]
                java.lang.IllegalArgumentException r7 = Ak.K.k(r0, r2, r7, r8)
                throw r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends Ak.z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ak.C0948b.d f721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f722c;

        public d(java.lang.String r3, boolean r4) {
                r2 = this;
                Ak.b$d r0 = Ak.C0948b.d.f645a
                r2.<init>()
                java.lang.String r1 = "name == null"
                java.util.Objects.requireNonNull(r3, r1)
                r2.f720a = r3
                r2.f721b = r0
                r2.f722c = r4
                return
        }

        @Override // Ak.z
        public final void a(Ak.C r2, T r3) throws java.io.IOException {
                r1 = this;
                if (r3 != 0) goto L3
                goto Le
            L3:
                Ak.b$d r0 = r1.f721b
                r0.getClass()
                java.lang.String r3 = r3.toString()
                if (r3 != 0) goto Lf
            Le:
                return
            Lf:
                java.lang.String r0 = r1.f720a
                boolean r1 = r1.f722c
                r2.b(r0, r3, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> extends Ak.z<java.util.Map<java.lang.String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Method f723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f725c;

        public e(int r1, java.lang.reflect.Method r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f723a = r2
                r0.f724b = r1
                r0.f725c = r3
                return
        }

        @Override // Ak.z
        public final void a(Ak.C r7, java.lang.Object r8) throws java.io.IOException {
                r6 = this;
                java.util.Map r8 = (java.util.Map) r8
                java.lang.reflect.Method r0 = r6.f723a
                r1 = 0
                int r2 = r6.f724b
                if (r8 == 0) goto L4e
                java.util.Set r8 = r8.entrySet()
                java.util.Iterator r8 = r8.iterator()
            L11:
                boolean r3 = r8.hasNext()
                if (r3 == 0) goto L4d
                java.lang.Object r3 = r8.next()
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                java.lang.Object r4 = r3.getKey()
                java.lang.String r4 = (java.lang.String) r4
                if (r4 == 0) goto L44
                java.lang.Object r3 = r3.getValue()
                if (r3 == 0) goto L35
                java.lang.String r3 = r3.toString()
                boolean r5 = r6.f725c
                r7.b(r4, r3, r5)
                goto L11
            L35:
                java.lang.String r6 = "Header map contained null value for key '"
                java.lang.String r7 = "'."
                java.lang.String r6 = F9.j.c(r6, r4, r7)
                java.lang.Object[] r7 = new java.lang.Object[r1]
                java.lang.IllegalArgumentException r6 = Ak.K.k(r0, r2, r6, r7)
                throw r6
            L44:
                java.lang.String r6 = "Header map contained null key."
                java.lang.Object[] r7 = new java.lang.Object[r1]
                java.lang.IllegalArgumentException r6 = Ak.K.k(r0, r2, r6, r7)
                throw r6
            L4d:
                return
            L4e:
                java.lang.String r6 = "Header map was null."
                java.lang.Object[] r7 = new java.lang.Object[r1]
                java.lang.IllegalArgumentException r6 = Ak.K.k(r0, r2, r6, r7)
                throw r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends Ak.z<jk.t> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Method f726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f727b;

        public f(java.lang.reflect.Method r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f726a = r1
                r0.f727b = r2
                return
        }

        @Override // Ak.z
        public final void a(Ak.C r4, jk.t r5) throws java.io.IOException {
                r3 = this;
                jk.t r5 = (jk.t) r5
                r0 = 0
                if (r5 == 0) goto L1f
                jk.t$a r3 = r4.f580f
                r3.getClass()
                int r4 = r5.size()
            Le:
                if (r0 >= r4) goto L1e
                java.lang.String r1 = r5.e(r0)
                java.lang.String r2 = r5.q(r0)
                r3.c(r1, r2)
                int r0 = r0 + 1
                goto Le
            L1e:
                return
            L1f:
                java.lang.Object[] r4 = new java.lang.Object[r0]
                java.lang.reflect.Method r5 = r3.f726a
                int r3 = r3.f727b
                java.lang.String r0 = "Headers parameter must not be null."
                java.lang.IllegalArgumentException r3 = Ak.K.k(r5, r3, r0, r4)
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g<T> extends Ak.z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Method f728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final jk.t f730c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Ak.InterfaceC0954h<T, jk.C> f731d;

        public g(java.lang.reflect.Method r1, int r2, jk.t r3, Ak.InterfaceC0954h<T, jk.C> r4) {
                r0 = this;
                r0.<init>()
                r0.f728a = r1
                r0.f729b = r2
                r0.f730c = r3
                r0.f731d = r4
                return
        }

        @Override // Ak.z
        public final void a(Ak.C r3, T r4) {
                r2 = this;
                if (r4 != 0) goto L3
                return
            L3:
                Ak.h<T, jk.C> r0 = r2.f731d     // Catch: java.io.IOException -> L11
                java.lang.Object r0 = r0.convert(r4)     // Catch: java.io.IOException -> L11
                jk.C r0 = (jk.C) r0     // Catch: java.io.IOException -> L11
                jk.t r2 = r2.f730c
                r3.c(r2, r0)
                return
            L11:
                r3 = move-exception
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Unable to convert "
                r0.<init>(r1)
                r0.append(r4)
                java.lang.String r4 = " to RequestBody"
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                java.lang.Object[] r3 = new java.lang.Object[]{r3}
                java.lang.reflect.Method r0 = r2.f728a
                int r2 = r2.f729b
                java.lang.IllegalArgumentException r2 = Ak.K.k(r0, r2, r4, r3)
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h<T> extends Ak.z<java.util.Map<java.lang.String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Method f732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ak.InterfaceC0954h<T, jk.C> f734c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f735d;

        public h(java.lang.reflect.Method r1, int r2, Ak.InterfaceC0954h<T, jk.C> r3, java.lang.String r4) {
                r0 = this;
                r0.<init>()
                r0.f732a = r1
                r0.f733b = r2
                r0.f734c = r3
                r0.f735d = r4
                return
        }

        @Override // Ak.z
        public final void a(Ak.C r9, java.lang.Object r10) throws java.io.IOException {
                r8 = this;
                java.util.Map r10 = (java.util.Map) r10
                java.lang.reflect.Method r0 = r8.f732a
                r1 = 0
                int r2 = r8.f733b
                if (r10 == 0) goto L66
                java.util.Set r10 = r10.entrySet()
                java.util.Iterator r10 = r10.iterator()
            L11:
                boolean r3 = r10.hasNext()
                if (r3 == 0) goto L65
                java.lang.Object r3 = r10.next()
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                java.lang.Object r4 = r3.getKey()
                java.lang.String r4 = (java.lang.String) r4
                if (r4 == 0) goto L5c
                java.lang.Object r3 = r3.getValue()
                if (r3 == 0) goto L4d
                java.lang.String r5 = "form-data; name=\""
                java.lang.String r6 = "\""
                java.lang.String r4 = F9.j.c(r5, r4, r6)
                java.lang.String r5 = "Content-Disposition"
                java.lang.String r6 = "Content-Transfer-Encoding"
                java.lang.String r7 = r8.f735d
                java.lang.String[] r4 = new java.lang.String[]{r5, r4, r6, r7}
                jk.t r4 = jk.t.b.c(r4)
                Ak.h<T, jk.C> r5 = r8.f734c
                java.lang.Object r3 = r5.convert(r3)
                jk.C r3 = (jk.C) r3
                r9.c(r4, r3)
                goto L11
            L4d:
                java.lang.String r8 = "Part map contained null value for key '"
                java.lang.String r9 = "'."
                java.lang.String r8 = F9.j.c(r8, r4, r9)
                java.lang.Object[] r9 = new java.lang.Object[r1]
                java.lang.IllegalArgumentException r8 = Ak.K.k(r0, r2, r8, r9)
                throw r8
            L5c:
                java.lang.String r8 = "Part map contained null key."
                java.lang.Object[] r9 = new java.lang.Object[r1]
                java.lang.IllegalArgumentException r8 = Ak.K.k(r0, r2, r8, r9)
                throw r8
            L65:
                return
            L66:
                java.lang.String r8 = "Part map was null."
                java.lang.Object[] r9 = new java.lang.Object[r1]
                java.lang.IllegalArgumentException r8 = Ak.K.k(r0, r2, r8, r9)
                throw r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i<T> extends Ak.z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Method f736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f737b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f738c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Ak.C0948b.d f739d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f740e;

        public i(java.lang.reflect.Method r2, int r3, java.lang.String r4, boolean r5) {
                r1 = this;
                Ak.b$d r0 = Ak.C0948b.d.f645a
                r1.<init>()
                r1.f736a = r2
                r1.f737b = r3
                java.lang.String r2 = "name == null"
                java.util.Objects.requireNonNull(r4, r2)
                r1.f738c = r4
                r1.f739d = r0
                r1.f740e = r5
                return
        }

        @Override // Ak.z
        public final void a(Ak.C r18, T r19) throws java.io.IOException {
                r17 = this;
                r0 = r17
                r1 = r18
                r2 = 0
                java.lang.String r3 = r0.f738c
                if (r19 == 0) goto Lf2
                Ak.b$d r4 = r0.f739d
                r4.getClass()
                java.lang.String r4 = r19.toString()
                java.lang.String r5 = r1.f577c
                if (r5 == 0) goto Lec
                int r5 = r4.length()
                r6 = r2
            L1b:
                if (r6 >= r5) goto Lb7
                int r7 = r4.codePointAt(r6)
                boolean r8 = r0.f740e
                r9 = 37
                r10 = 47
                r11 = -1
                java.lang.String r12 = " \"<>^`{}|\\?#"
                r13 = 127(0x7f, float:1.78E-43)
                r14 = 32
                if (r7 < r14) goto L45
                if (r7 >= r13) goto L45
                int r15 = r12.indexOf(r7)
                if (r15 != r11) goto L45
                if (r8 != 0) goto L3f
                if (r7 == r10) goto L45
                if (r7 != r9) goto L3f
                goto L45
            L3f:
                int r7 = java.lang.Character.charCount(r7)
                int r6 = r6 + r7
                goto L1b
            L45:
                wk.f r0 = new wk.f
                r0.<init>()
                r0.L0(r2, r6, r4)
                r2 = 0
            L4e:
                if (r6 >= r5) goto Lb2
                int r7 = r4.codePointAt(r6)
                if (r8 == 0) goto L67
                r15 = 9
                if (r7 == r15) goto Laa
                r15 = 10
                if (r7 == r15) goto Laa
                r15 = 12
                if (r7 == r15) goto Laa
                r15 = 13
                if (r7 != r15) goto L67
                goto Laa
            L67:
                if (r7 < r14) goto L7c
                if (r7 >= r13) goto L7c
                int r15 = r12.indexOf(r7)
                if (r15 != r11) goto L7c
                if (r8 != 0) goto L78
                if (r7 == r10) goto L7c
                if (r7 != r9) goto L78
                goto L7c
            L78:
                r0.N0(r7)
                goto Laa
            L7c:
                if (r2 != 0) goto L83
                wk.f r2 = new wk.f
                r2.<init>()
            L83:
                r2.N0(r7)
            L86:
                boolean r15 = r2.h()
                if (r15 != 0) goto Laa
                byte r15 = r2.m()
                r10 = r15 & 255(0xff, float:3.57E-43)
                r0.o0(r9)
                char[] r16 = Ak.C.l
                int r10 = r10 >> 4
                r10 = r10 & 15
                char r10 = r16[r10]
                r0.o0(r10)
                r10 = r15 & 15
                char r10 = r16[r10]
                r0.o0(r10)
                r10 = 47
                goto L86
            Laa:
                int r7 = java.lang.Character.charCount(r7)
                int r6 = r6 + r7
                r10 = 47
                goto L4e
            Lb2:
                java.lang.String r0 = r0.z()
                goto Lb8
            Lb7:
                r0 = r4
            Lb8:
                java.lang.String r2 = r1.f577c
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "{"
                r5.<init>(r6)
                r5.append(r3)
                java.lang.String r3 = "}"
                r5.append(r3)
                java.lang.String r3 = r5.toString()
                java.lang.String r0 = r2.replace(r3, r0)
                java.util.regex.Pattern r2 = Ak.C.f574m
                java.util.regex.Matcher r2 = r2.matcher(r0)
                boolean r2 = r2.matches()
                if (r2 != 0) goto Le0
                r1.f577c = r0
                return
            Le0:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "@Path parameters shouldn't perform path traversal ('.' or '..'): "
                java.lang.String r1 = r1.concat(r4)
                r0.<init>(r1)
                throw r0
            Lec:
                java.lang.AssertionError r0 = new java.lang.AssertionError
                r0.<init>()
                throw r0
            Lf2:
                java.lang.String r1 = "Path parameter \""
                java.lang.String r4 = "\" value must not be null."
                java.lang.String r1 = F9.j.c(r1, r3, r4)
                java.lang.Object[] r2 = new java.lang.Object[r2]
                java.lang.reflect.Method r3 = r0.f736a
                int r0 = r0.f737b
                java.lang.IllegalArgumentException r0 = Ak.K.k(r3, r0, r1, r2)
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j<T> extends Ak.z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ak.C0948b.d f742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f743c;

        public j(java.lang.String r3, boolean r4) {
                r2 = this;
                Ak.b$d r0 = Ak.C0948b.d.f645a
                r2.<init>()
                java.lang.String r1 = "name == null"
                java.util.Objects.requireNonNull(r3, r1)
                r2.f741a = r3
                r2.f742b = r0
                r2.f743c = r4
                return
        }

        @Override // Ak.z
        public final void a(Ak.C r2, T r3) throws java.io.IOException {
                r1 = this;
                if (r3 != 0) goto L3
                goto Le
            L3:
                Ak.b$d r0 = r1.f742b
                r0.getClass()
                java.lang.String r3 = r3.toString()
                if (r3 != 0) goto Lf
            Le:
                return
            Lf:
                java.lang.String r0 = r1.f741a
                boolean r1 = r1.f743c
                r2.d(r0, r3, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k<T> extends Ak.z<java.util.Map<java.lang.String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Method f744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f746c;

        public k(int r1, java.lang.reflect.Method r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f744a = r2
                r0.f745b = r1
                r0.f746c = r3
                return
        }

        @Override // Ak.z
        public final void a(Ak.C r8, java.lang.Object r9) throws java.io.IOException {
                r7 = this;
                java.util.Map r9 = (java.util.Map) r9
                java.lang.reflect.Method r0 = r7.f744a
                r1 = 0
                int r2 = r7.f745b
                if (r9 == 0) goto L7e
                java.util.Set r9 = r9.entrySet()
                java.util.Iterator r9 = r9.iterator()
            L11:
                boolean r3 = r9.hasNext()
                if (r3 == 0) goto L7d
                java.lang.Object r3 = r9.next()
                java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                java.lang.Object r4 = r3.getKey()
                java.lang.String r4 = (java.lang.String) r4
                if (r4 == 0) goto L74
                java.lang.Object r3 = r3.getValue()
                java.lang.String r5 = "'."
                if (r3 == 0) goto L67
                java.lang.String r6 = r3.toString()
                if (r6 == 0) goto L39
                boolean r3 = r7.f746c
                r8.d(r4, r6, r3)
                goto L11
            L39:
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                java.lang.String r8 = "Query map value '"
                r7.<init>(r8)
                r7.append(r3)
                java.lang.String r8 = "' converted to null by "
                r7.append(r8)
                java.lang.Class<Ak.b$d> r8 = Ak.C0948b.d.class
                java.lang.String r8 = r8.getName()
                r7.append(r8)
                java.lang.String r8 = " for key '"
                r7.append(r8)
                r7.append(r4)
                r7.append(r5)
                java.lang.String r7 = r7.toString()
                java.lang.Object[] r8 = new java.lang.Object[r1]
                java.lang.IllegalArgumentException r7 = Ak.K.k(r0, r2, r7, r8)
                throw r7
            L67:
                java.lang.String r7 = "Query map contained null value for key '"
                java.lang.String r7 = F9.j.c(r7, r4, r5)
                java.lang.Object[] r8 = new java.lang.Object[r1]
                java.lang.IllegalArgumentException r7 = Ak.K.k(r0, r2, r7, r8)
                throw r7
            L74:
                java.lang.String r7 = "Query map contained null key."
                java.lang.Object[] r8 = new java.lang.Object[r1]
                java.lang.IllegalArgumentException r7 = Ak.K.k(r0, r2, r7, r8)
                throw r7
            L7d:
                return
            L7e:
                java.lang.String r7 = "Query map was null"
                java.lang.Object[] r8 = new java.lang.Object[r1]
                java.lang.IllegalArgumentException r7 = Ak.K.k(r0, r2, r7, r8)
                throw r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l<T> extends Ak.z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f747a;

        public l(boolean r1) {
                r0 = this;
                r0.<init>()
                r0.f747a = r1
                return
        }

        @Override // Ak.z
        public final void a(Ak.C r2, T r3) throws java.io.IOException {
                r1 = this;
                if (r3 != 0) goto L3
                return
            L3:
                java.lang.String r3 = r3.toString()
                r0 = 0
                boolean r1 = r1.f747a
                r2.d(r3, r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends Ak.z<jk.x.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Ak.z.m f748a = null;

        static {
                Ak.z$m r0 = new Ak.z$m
                r0.<init>()
                Ak.z.m.f748a = r0
                return
        }

        @Override // Ak.z
        public final void a(Ak.C r1, jk.x.b r2) throws java.io.IOException {
                r0 = this;
                jk.x$b r2 = (jk.x.b) r2
                if (r2 == 0) goto Le
                jk.x$a r0 = r1.f583i
                r0.getClass()
                java.util.ArrayList r0 = r0.f61487c
                r0.add(r2)
            Le:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends Ak.z<java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Method f749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f750b;

        public n(java.lang.reflect.Method r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f749a = r1
                r0.f750b = r2
                return
        }

        @Override // Ak.z
        public final void a(Ak.C r2, java.lang.Object r3) {
                r1 = this;
                if (r3 == 0) goto L9
                java.lang.String r1 = r3.toString()
                r2.f577c = r1
                return
            L9:
                r2 = 0
                java.lang.Object[] r2 = new java.lang.Object[r2]
                java.lang.reflect.Method r3 = r1.f749a
                int r1 = r1.f750b
                java.lang.String r0 = "@Url parameter is null."
                java.lang.IllegalArgumentException r1 = Ak.K.k(r3, r1, r0, r2)
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o<T> extends Ak.z<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Class<T> f751a;

        public o(java.lang.Class<T> r1) {
                r0 = this;
                r0.<init>()
                r0.f751a = r1
                return
        }

        @Override // Ak.z
        public final void a(Ak.C r1, T r2) {
                r0 = this;
                jk.A$a r1 = r1.f579e
                java.lang.Class<T> r0 = r0.f751a
                r1.g(r0, r2)
                return
        }
    }

    public abstract void a(Ak.C r1, T r2) throws java.io.IOException;
}

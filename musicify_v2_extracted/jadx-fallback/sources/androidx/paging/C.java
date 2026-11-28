package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class C<T> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends androidx.paging.C<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T4.D f32453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32455c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32456d;

        /* JADX INFO: renamed from: androidx.paging.C$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0382a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f32457a = null;

            static {
                    T4.D[] r0 = T4.D.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    T4.D r1 = T4.D.APPEND     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    T4.D r1 = T4.D.PREPEND     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    androidx.paging.C.a.C0382a.f32457a = r0
                    return
            }
        }

        public a(T4.D r2, int r3, int r4, int r5) {
                r1 = this;
                java.lang.String r0 = "loadType"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f32453a = r2
                r1.f32454b = r3
                r1.f32455c = r4
                r1.f32456d = r5
                T4.D r3 = T4.D.REFRESH
                if (r2 == r3) goto L49
                int r2 = r1.b()
                if (r2 <= 0) goto L2d
                if (r5 < 0) goto L1d
                return
            L1d:
                java.lang.String r1 = "Invalid placeholdersRemaining "
                java.lang.String r1 = F9.c.a(r5, r1)
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r1 = r1.toString()
                r2.<init>(r1)
                throw r2
            L2d:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "Drop count must be > 0, but was "
                r2.<init>(r3)
                int r1 = r1.b()
                r2.append(r1)
                java.lang.String r1 = r2.toString()
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r1 = r1.toString()
                r2.<init>(r1)
                throw r2
            L49:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "Drop load type must be PREPEND or APPEND"
                r1.<init>(r2)
                throw r1
        }

        public final int b() {
                r1 = this;
                int r0 = r1.f32455c
                int r1 = r1.f32454b
                int r0 = r0 - r1
                int r0 = r0 + 1
                return r0
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.paging.C.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.paging.C$a r5 = (androidx.paging.C.a) r5
                T4.D r1 = r5.f32453a
                T4.D r3 = r4.f32453a
                if (r3 == r1) goto L13
                return r2
            L13:
                int r1 = r4.f32454b
                int r3 = r5.f32454b
                if (r1 == r3) goto L1a
                return r2
            L1a:
                int r1 = r4.f32455c
                int r3 = r5.f32455c
                if (r1 == r3) goto L21
                return r2
            L21:
                int r4 = r4.f32456d
                int r5 = r5.f32456d
                if (r4 == r5) goto L28
                return r2
            L28:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                T4.D r0 = r3.f32453a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                int r2 = r3.f32454b
                int r0 = I.W.a(r2, r0, r1)
                int r2 = r3.f32455c
                int r0 = I.W.a(r2, r0, r1)
                int r3 = r3.f32456d
                int r3 = java.lang.Integer.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r3 = this;
                int[] r0 = androidx.paging.C.a.C0382a.f32457a
                T4.D r1 = r3.f32453a
                int r1 = r1.ordinal()
                r0 = r0[r1]
                r1 = 1
                if (r0 == r1) goto L1b
                r1 = 2
                if (r0 != r1) goto L13
                java.lang.String r0 = "front"
                goto L1d
            L13:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Drop load type must be PREPEND or APPEND"
                r3.<init>(r0)
                throw r3
            L1b:
                java.lang.String r0 = "end"
            L1d:
                java.lang.String r1 = "PageEvent.Drop from the "
                java.lang.String r2 = " (\n                    |   minPageOffset: "
                java.lang.StringBuilder r0 = H.C1151a.h(r1, r0, r2)
                int r1 = r3.f32454b
                r0.append(r1)
                java.lang.String r1 = "\n                    |   maxPageOffset: "
                r0.append(r1)
                int r1 = r3.f32455c
                r0.append(r1)
                java.lang.String r1 = "\n                    |   placeholdersRemaining: "
                r0.append(r1)
                int r3 = r3.f32456d
                r0.append(r3)
                java.lang.String r3 = "\n                    |)"
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                java.lang.String r3 = Gj.s.m(r3)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends androidx.paging.C<T> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final androidx.paging.C.b<java.lang.Object> f32458g = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T4.D f32459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.List<androidx.paging.n0<T>> f32460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32461c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32462d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final androidx.paging.C2951y f32463e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final androidx.paging.C2951y f32464f;

        static {
                androidx.paging.n0<java.lang.Object> r0 = androidx.paging.n0.f32825e
                java.util.List r3 = Bd.c.l(r0)
                androidx.paging.y r6 = new androidx.paging.y
                androidx.paging.x$c r0 = androidx.paging.AbstractC2950x.c.f32877c
                androidx.paging.x$c r1 = androidx.paging.AbstractC2950x.c.f32876b
                r6.<init>(r0, r1, r1)
                androidx.paging.C$b r1 = new androidx.paging.C$b
                T4.D r2 = T4.D.REFRESH
                r4 = 0
                r5 = 0
                r7 = 0
                r1.<init>(r2, r3, r4, r5, r6, r7)
                androidx.paging.C.b.f32458g = r1
                return
        }

        public b(T4.D r1, java.util.List<androidx.paging.n0<T>> r2, int r3, int r4, androidx.paging.C2951y r5, androidx.paging.C2951y r6) {
                r0 = this;
                r0.<init>()
                r0.f32459a = r1
                r0.f32460b = r2
                r0.f32461c = r3
                r0.f32462d = r4
                r0.f32463e = r5
                r0.f32464f = r6
                T4.D r0 = T4.D.APPEND
                if (r1 == r0) goto L26
                if (r3 < 0) goto L16
                goto L26
            L16:
                java.lang.String r0 = "Prepend insert defining placeholdersBefore must be > 0, but was "
                java.lang.String r0 = F9.c.a(r3, r0)
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r0 = r0.toString()
                r1.<init>(r0)
                throw r1
            L26:
                T4.D r0 = T4.D.PREPEND
                if (r1 == r0) goto L3d
                if (r4 < 0) goto L2d
                goto L3d
            L2d:
                java.lang.String r0 = "Append insert defining placeholdersAfter must be > 0, but was "
                java.lang.String r0 = F9.c.a(r4, r0)
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r0 = r0.toString()
                r1.<init>(r0)
                throw r1
            L3d:
                T4.D r0 = T4.D.REFRESH
                if (r1 != r0) goto L52
                java.util.Collection r2 = (java.util.Collection) r2
                boolean r0 = r2.isEmpty()
                if (r0 != 0) goto L4a
                goto L52
            L4a:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself."
                r0.<init>(r1)
                throw r0
            L52:
                return
        }

        @Override // androidx.paging.C
        public final java.lang.Object a(E7.n r18, kotlin.coroutines.Continuation r19) {
                r17 = this;
                r0 = r17
                r1 = r19
                boolean r2 = r1 instanceof androidx.paging.D
                if (r2 == 0) goto L17
                r2 = r1
                androidx.paging.D r2 = (androidx.paging.D) r2
                int r3 = r2.f32468H
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L17
                int r3 = r3 - r4
                r2.f32468H = r3
                goto L1e
            L17:
                androidx.paging.D r2 = new androidx.paging.D
                gi.c r1 = (p150gi.c) r1
                r2.<init>(r0, r1)
            L1e:
                java.lang.Object r1 = r2.f32479x
                fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
                int r4 = r2.f32468H
                r5 = 10
                r6 = 1
                if (r4 == 0) goto L60
                if (r4 != r6) goto L58
                java.util.Collection r0 = r2.l
                java.util.Collection r0 = (java.util.Collection) r0
                java.util.Collection r4 = r2.f32478k
                java.util.Collection r4 = (java.util.Collection) r4
                java.util.Iterator r7 = r2.f32477j
                java.util.Collection r8 = r2.f32476h
                java.util.Collection r8 = (java.util.Collection) r8
                int[] r9 = r2.f32475g
                androidx.paging.n0 r10 = r2.f32474f
                java.util.Iterator r11 = r2.f32473e
                java.util.Collection r12 = r2.f32472d
                java.util.Collection r12 = (java.util.Collection) r12
                T4.D r13 = r2.f32471c
                androidx.paging.C$b r14 = r2.f32470b
                oi.p r15 = r2.f32469a
                p020ai.r.b(r1)
                r16 = r7
                r7 = r2
                r2 = r15
                r15 = r10
                r10 = r13
                r13 = r8
                r8 = r12
                r12 = r16
                goto Ldf
            L58:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L60:
                p020ai.r.b(r1)
                java.util.List<androidx.paging.n0<T>> r1 = r0.f32460b
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.ArrayList r4 = new java.util.ArrayList
                int r7 = p042bi.p.A(r1, r5)
                r4.<init>(r7)
                java.util.Iterator r1 = r1.iterator()
                T4.D r7 = r0.f32459a
                r9 = r7
                r7 = r4
                r4 = r2
                r2 = r1
                r1 = r18
            L7c:
                boolean r8 = r2.hasNext()
                if (r8 == 0) goto Lfe
                java.lang.Object r8 = r2.next()
                androidx.paging.n0 r8 = (androidx.paging.n0) r8
                int[] r10 = r8.f32826a
                java.util.List<T> r11 = r8.f32827b
                java.lang.Iterable r11 = (java.lang.Iterable) r11
                java.util.ArrayList r12 = new java.util.ArrayList
                int r13 = p042bi.p.A(r11, r5)
                r12.<init>(r13)
                java.util.Iterator r11 = r11.iterator()
                r13 = r10
                r10 = r9
                r9 = r13
                r13 = r8
                r8 = r7
                r7 = r4
                r4 = r2
                r2 = r1
                r1 = r0
                r0 = r8
            La5:
                boolean r14 = r11.hasNext()
                if (r14 == 0) goto Le8
                java.lang.Object r14 = r11.next()
                r7.f32469a = r2
                r7.f32470b = r1
                r7.f32471c = r10
                r15 = r8
                java.util.Collection r15 = (java.util.Collection) r15
                r7.f32472d = r15
                r7.f32473e = r4
                r7.f32474f = r13
                r7.f32475g = r9
                r15 = r12
                java.util.Collection r15 = (java.util.Collection) r15
                r7.f32476h = r15
                r7.f32477j = r11
                r7.f32478k = r15
                r15 = r0
                java.util.Collection r15 = (java.util.Collection) r15
                r7.l = r15
                r7.f32468H = r6
                java.lang.Object r14 = r2.invoke(r14, r7)
                if (r14 != r3) goto Ld7
                return r3
            Ld7:
                r15 = r14
                r14 = r1
                r1 = r15
                r15 = r13
                r13 = r12
                r12 = r11
                r11 = r4
                r4 = r13
            Ldf:
                r4.add(r1)
                r4 = r11
                r11 = r12
                r12 = r13
                r1 = r14
                r13 = r15
                goto La5
            Le8:
                java.util.List r12 = (java.util.List) r12
                int r11 = r13.f32828c
                androidx.paging.n0 r14 = new androidx.paging.n0
                java.util.List<java.lang.Integer> r13 = r13.f32829d
                r14.<init>(r9, r12, r11, r13)
                r0.add(r14)
                r0 = r1
                r1 = r2
                r2 = r4
                r4 = r7
                r7 = r8
                r9 = r10
                goto L7c
            Lfe:
                r10 = r7
                java.util.List r10 = (java.util.List) r10
                int r11 = r0.f32461c
                androidx.paging.C$b r8 = new androidx.paging.C$b
                androidx.paging.y r13 = r0.f32463e
                androidx.paging.y r14 = r0.f32464f
                int r12 = r0.f32462d
                r8.<init>(r9, r10, r11, r12, r13, r14)
                return r8
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.paging.C.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.paging.C$b r5 = (androidx.paging.C.b) r5
                T4.D r1 = r5.f32459a
                T4.D r3 = r4.f32459a
                if (r3 == r1) goto L13
                return r2
            L13:
                java.util.List<androidx.paging.n0<T>> r1 = r4.f32460b
                java.util.List<androidx.paging.n0<T>> r3 = r5.f32460b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L1e
                return r2
            L1e:
                int r1 = r4.f32461c
                int r3 = r5.f32461c
                if (r1 == r3) goto L25
                return r2
            L25:
                int r1 = r4.f32462d
                int r3 = r5.f32462d
                if (r1 == r3) goto L2c
                return r2
            L2c:
                androidx.paging.y r1 = r4.f32463e
                androidx.paging.y r3 = r5.f32463e
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L37
                return r2
            L37:
                androidx.paging.y r4 = r4.f32464f
                androidx.paging.y r5 = r5.f32464f
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L42
                return r2
            L42:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                T4.D r0 = r3.f32459a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.util.List<androidx.paging.n0<T>> r2 = r3.f32460b
                int r0 = F9.i.d(r0, r1, r2)
                int r2 = r3.f32461c
                int r0 = I.W.a(r2, r0, r1)
                int r2 = r3.f32462d
                int r0 = I.W.a(r2, r0, r1)
                androidx.paging.y r2 = r3.f32463e
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                androidx.paging.y r3 = r3.f32464f
                if (r3 != 0) goto L29
                r3 = 0
                goto L2d
            L29:
                int r3 = r3.hashCode()
            L2d:
                int r2 = r2 + r3
                return r2
        }

        public final java.lang.String toString() {
                r6 = this;
                java.util.List<androidx.paging.n0<T>> r0 = r6.f32460b
                r1 = r0
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.Iterator r1 = r1.iterator()
                r2 = 0
            La:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto L1e
                java.lang.Object r3 = r1.next()
                androidx.paging.n0 r3 = (androidx.paging.n0) r3
                java.util.List<T> r3 = r3.f32827b
                int r3 = r3.size()
                int r2 = r2 + r3
                goto La
            L1e:
                java.lang.String r1 = "none"
                r3 = -1
                int r4 = r6.f32461c
                if (r4 == r3) goto L2a
                java.lang.String r4 = java.lang.String.valueOf(r4)
                goto L2b
            L2a:
                r4 = r1
            L2b:
                int r5 = r6.f32462d
                if (r5 == r3) goto L33
                java.lang.String r1 = java.lang.String.valueOf(r5)
            L33:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r5 = "PageEvent.Insert for "
                r3.<init>(r5)
                T4.D r5 = r6.f32459a
                r3.append(r5)
                java.lang.String r5 = ", with "
                r3.append(r5)
                r3.append(r2)
                java.lang.String r2 = " items (\n                    |   first item: "
                r3.append(r2)
                java.lang.Object r2 = p042bi.v.d0(r0)
                androidx.paging.n0 r2 = (androidx.paging.n0) r2
                r5 = 0
                if (r2 == 0) goto L5e
                java.util.List<T> r2 = r2.f32827b
                if (r2 == 0) goto L5e
                java.lang.Object r2 = p042bi.v.d0(r2)
                goto L5f
            L5e:
                r2 = r5
            L5f:
                r3.append(r2)
                java.lang.String r2 = "\n                    |   last item: "
                r3.append(r2)
                java.lang.Object r0 = p042bi.v.m0(r0)
                androidx.paging.n0 r0 = (androidx.paging.n0) r0
                if (r0 == 0) goto L77
                java.util.List<T> r0 = r0.f32827b
                if (r0 == 0) goto L77
                java.lang.Object r5 = p042bi.v.m0(r0)
            L77:
                r3.append(r5)
                java.lang.String r0 = "\n                    |   placeholdersBefore: "
                r3.append(r0)
                r3.append(r4)
                java.lang.String r0 = "\n                    |   placeholdersAfter: "
                r3.append(r0)
                r3.append(r1)
                java.lang.String r0 = "\n                    |   sourceLoadStates: "
                r3.append(r0)
                androidx.paging.y r0 = r6.f32463e
                r3.append(r0)
                java.lang.String r0 = "\n                    "
                r3.append(r0)
                java.lang.String r0 = r3.toString()
                androidx.paging.y r6 = r6.f32464f
                if (r6 == 0) goto Lba
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r0)
                java.lang.String r0 = "|   mediatorLoadStates: "
                r1.append(r0)
                r1.append(r6)
                r6 = 10
                r1.append(r6)
                java.lang.String r0 = r1.toString()
            Lba:
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                r6.append(r0)
                java.lang.String r0 = "|)"
                r6.append(r0)
                java.lang.String r6 = r6.toString()
                java.lang.String r6 = Gj.s.m(r6)
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends androidx.paging.C<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.paging.C2951y f32465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.paging.C2951y f32466b;

        public c(androidx.paging.C2951y r2, androidx.paging.C2951y r3) {
                r1 = this;
                java.lang.String r0 = "source"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f32465a = r2
                r1.f32466b = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.paging.C.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.paging.C$c r5 = (androidx.paging.C.c) r5
                androidx.paging.y r1 = r5.f32465a
                androidx.paging.y r3 = r4.f32465a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                androidx.paging.y r4 = r4.f32466b
                androidx.paging.y r5 = r5.f32466b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                androidx.paging.y r0 = r1.f32465a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                androidx.paging.y r1 = r1.f32466b
                if (r1 != 0) goto Le
                r1 = 0
                goto L12
            Le:
                int r1 = r1.hashCode()
            L12:
                int r0 = r0 + r1
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PageEvent.LoadStateUpdate (\n                    |   sourceLoadStates: "
                r0.<init>(r1)
                androidx.paging.y r1 = r2.f32465a
                r0.append(r1)
                java.lang.String r1 = "\n                    "
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                androidx.paging.y r2 = r2.f32466b
                if (r2 == 0) goto L32
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r0)
                java.lang.String r0 = "|   mediatorLoadStates: "
                r1.append(r0)
                r1.append(r2)
                r2 = 10
                r1.append(r2)
                java.lang.String r0 = r1.toString()
            L32:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r0)
                java.lang.String r0 = "|)"
                r2.append(r0)
                java.lang.String r2 = r2.toString()
                java.lang.String r2 = Gj.s.m(r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends androidx.paging.C<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<T> f32467a;

        public d(java.util.List r2) {
                r1 = this;
                java.lang.String r0 = "data"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f32467a = r2
                return
        }

        @Override // androidx.paging.C
        public final java.lang.Object a(E7.n r8, kotlin.coroutines.Continuation r9) {
                r7 = this;
                boolean r0 = r9 instanceof androidx.paging.E
                if (r0 == 0) goto L13
                r0 = r9
                androidx.paging.E r0 = (androidx.paging.E) r0
                int r1 = r0.f32488h
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f32488h = r1
                goto L1a
            L13:
                androidx.paging.E r0 = new androidx.paging.E
                gi.c r9 = (p150gi.c) r9
                r0.<init>(r7, r9)
            L1a:
                java.lang.Object r9 = r0.f32486f
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f32488h
                r3 = 1
                if (r2 == 0) goto L43
                if (r2 != r3) goto L3b
                java.util.Collection r7 = r0.f32485e
                java.util.Collection r7 = (java.util.Collection) r7
                java.util.Iterator r8 = r0.f32484d
                java.util.Collection r2 = r0.f32483c
                java.util.Collection r2 = (java.util.Collection) r2
                oi.p r4 = r0.f32482b
                androidx.paging.C$d r5 = r0.f32481a
                p020ai.r.b(r9)
                r6 = r0
                r0 = r8
                r8 = r5
                r5 = r6
                goto L84
            L3b:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L43:
                p020ai.r.b(r9)
                java.util.List<T> r9 = r7.f32467a
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.ArrayList r2 = new java.util.ArrayList
                r4 = 10
                int r4 = p042bi.p.A(r9, r4)
                r2.<init>(r4)
                java.util.Iterator r9 = r9.iterator()
                r6 = r8
                r8 = r7
                r7 = r2
                r2 = r0
                r0 = r6
            L5e:
                boolean r4 = r9.hasNext()
                if (r4 == 0) goto L8c
                java.lang.Object r4 = r9.next()
                r2.f32481a = r8
                r2.f32482b = r0
                r5 = r7
                java.util.Collection r5 = (java.util.Collection) r5
                r2.f32483c = r5
                r2.f32484d = r9
                r2.f32485e = r5
                r2.f32488h = r3
                java.lang.Object r4 = r0.invoke(r4, r2)
                if (r4 != r1) goto L7e
                return r1
            L7e:
                r5 = r0
                r0 = r9
                r9 = r4
                r4 = r5
                r5 = r2
                r2 = r7
            L84:
                r7.add(r9)
                r9 = r0
                r7 = r2
                r0 = r4
                r2 = r5
                goto L5e
            L8c:
                java.util.List r7 = (java.util.List) r7
                r8.getClass()
                androidx.paging.C$d r8 = new androidx.paging.C$d
                r8.<init>(r7)
                return r8
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L3
                goto L16
            L3:
                boolean r0 = r2 instanceof androidx.paging.C.d
                if (r0 != 0) goto L8
                goto L14
            L8:
                androidx.paging.C$d r2 = (androidx.paging.C.d) r2
                java.util.List<T> r2 = r2.f32467a
                java.util.List<T> r1 = r1.f32467a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 != 0) goto L16
            L14:
                r1 = 0
                return r1
            L16:
                r1 = 1
                return r1
        }

        public final int hashCode() {
                r0 = this;
                java.util.List<T> r0 = r0.f32467a
                int r0 = r0.hashCode()
                int r0 = r0 * 961
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PageEvent.StaticList with "
                r0.<init>(r1)
                java.util.List<T> r2 = r2.f32467a
                int r1 = r2.size()
                r0.append(r1)
                java.lang.String r1 = " items (\n                    |   first item: "
                r0.append(r1)
                java.lang.Object r1 = p042bi.v.d0(r2)
                r0.append(r1)
                java.lang.String r1 = "\n                    |   last item: "
                r0.append(r1)
                java.lang.Object r2 = p042bi.v.m0(r2)
                r0.append(r2)
                java.lang.String r2 = "\n                    |   sourceLoadStates: null\n                    "
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r2)
                java.lang.String r2 = "|)"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                java.lang.String r2 = Gj.s.m(r2)
                return r2
        }
    }

    public C() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.Object a(E7.n r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            return r0
    }
}

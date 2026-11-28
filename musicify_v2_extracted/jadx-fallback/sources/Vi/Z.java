package Vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f24282a;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f24283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Vi.Z f24284b;

        /* JADX INFO: renamed from: Vi.Z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class C0253a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.String f24285a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.lang.String f24286b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final java.util.ArrayList f24287c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public kotlin.Pair<java.lang.String, Vi.c0> f24288d;

            public C0253a(Vi.Z.a r1, java.lang.String r2, java.lang.String r3) {
                    r0 = this;
                    r0.<init>()
                    r0.f24285a = r2
                    r0.f24286b = r3
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    r0.f24287c = r1
                    kotlin.Pair r1 = new kotlin.Pair
                    java.lang.String r2 = "V"
                    r3 = 0
                    r1.<init>(r2, r3)
                    r0.f24288d = r1
                    return
            }

            public final void a(java.lang.String r4, Vi.C2611h... r5) {
                    r3 = this;
                    java.lang.String r0 = "type"
                    kotlin.jvm.internal.l.g(r4, r0)
                    java.util.ArrayList r3 = r3.f24287c
                    int r0 = r5.length
                    if (r0 != 0) goto Lc
                    r5 = 0
                    goto L4c
                Lc:
                    bi.B r5 = p042bi.n.r0(r5)
                    r0 = 10
                    int r0 = p042bi.p.A(r5, r0)
                    int r0 = p042bi.G.n(r0)
                    r1 = 16
                    if (r0 >= r1) goto L1f
                    r0 = r1
                L1f:
                    java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
                    r1.<init>(r0)
                    java.util.Iterator r5 = r5.iterator()
                L28:
                    r0 = r5
                    bi.C r0 = (p042bi.C) r0
                    java.util.Iterator<T> r2 = r0.f36212a
                    boolean r2 = r2.hasNext()
                    if (r2 == 0) goto L47
                    java.lang.Object r0 = r0.next()
                    bi.A r0 = (p042bi.A) r0
                    int r2 = r0.f36208a
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                    T r0 = r0.f36209b
                    Vi.h r0 = (Vi.C2611h) r0
                    r1.put(r2, r0)
                    goto L28
                L47:
                    Vi.c0 r5 = new Vi.c0
                    r5.<init>(r1)
                L4c:
                    kotlin.Pair r0 = new kotlin.Pair
                    r0.<init>(r4, r5)
                    r3.add(r0)
                    return
            }

            public final void b(java.lang.String r4, Vi.C2611h... r5) {
                    r3 = this;
                    java.lang.String r0 = "type"
                    kotlin.jvm.internal.l.g(r4, r0)
                    bi.B r5 = p042bi.n.r0(r5)
                    r0 = 10
                    int r0 = p042bi.p.A(r5, r0)
                    int r0 = p042bi.G.n(r0)
                    r1 = 16
                    if (r0 >= r1) goto L18
                    r0 = r1
                L18:
                    java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
                    r1.<init>(r0)
                    java.util.Iterator r5 = r5.iterator()
                L21:
                    r0 = r5
                    bi.C r0 = (p042bi.C) r0
                    java.util.Iterator<T> r2 = r0.f36212a
                    boolean r2 = r2.hasNext()
                    if (r2 == 0) goto L40
                    java.lang.Object r0 = r0.next()
                    bi.A r0 = (p042bi.A) r0
                    int r2 = r0.f36208a
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                    T r0 = r0.f36209b
                    Vi.h r0 = (Vi.C2611h) r0
                    r1.put(r2, r0)
                    goto L21
                L40:
                    Vi.c0 r5 = new Vi.c0
                    r5.<init>(r1)
                    kotlin.Pair r0 = new kotlin.Pair
                    r0.<init>(r4, r5)
                    r3.f24288d = r0
                    return
            }

            public final void c(p249lj.c r3) {
                    r2 = this;
                    java.lang.String r0 = "type"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r3 = r3.n()
                    java.lang.String r0 = "getDesc(...)"
                    kotlin.jvm.internal.l.f(r3, r0)
                    kotlin.Pair r0 = new kotlin.Pair
                    r1 = 0
                    r0.<init>(r3, r1)
                    r2.f24288d = r0
                    return
            }
        }

        public a(Vi.Z r2, java.lang.String r3) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = "className"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.f24284b = r2
                r1.f24283a = r3
                return
        }

        public final void a(java.lang.String r10, java.lang.String r11, p308oi.l<? super Vi.Z.a.C0253a, kotlin.Unit> r12) {
                r9 = this;
                Vi.Z r0 = r9.f24284b
                java.util.LinkedHashMap r0 = r0.f24282a
                Vi.Z$a$a r1 = new Vi.Z$a$a
                r1.<init>(r9, r10, r11)
                r12.invoke(r1)
                java.util.ArrayList r10 = r1.f24287c
                java.util.ArrayList r2 = new java.util.ArrayList
                r11 = 10
                int r12 = p042bi.p.A(r10, r11)
                r2.<init>(r12)
                java.util.Iterator r12 = r10.iterator()
            L1d:
                boolean r3 = r12.hasNext()
                if (r3 == 0) goto L33
                java.lang.Object r3 = r12.next()
                kotlin.Pair r3 = (kotlin.Pair) r3
                java.lang.Object r3 = r3.getFirst()
                java.lang.String r3 = (java.lang.String) r3
                r2.add(r3)
                goto L1d
            L33:
                kotlin.Pair<java.lang.String, Vi.c0> r12 = r1.f24288d
                java.lang.Object r12 = r12.getFirst()
                java.lang.String r12 = (java.lang.String) r12
                java.lang.String r3 = r1.f24285a
                java.lang.String r4 = "ret"
                kotlin.jvm.internal.l.g(r12, r4)
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                r8.append(r3)
                r3 = 40
                r8.append(r3)
                Wi.A r6 = Wi.A.f25068a
                r4 = 0
                r5 = 0
                java.lang.String r3 = ""
                r7 = 30
                java.lang.String r2 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
                r8.append(r2)
                r2 = 41
                r8.append(r2)
                int r2 = r12.length()
                r3 = 1
                if (r2 <= r3) goto L72
                java.lang.String r2 = "L"
                r3 = 59
                java.lang.String r12 = J3.J.c(r3, r2, r12)
            L72:
                r8.append(r12)
                java.lang.String r12 = r8.toString()
                java.lang.String r9 = r9.f24283a
                java.lang.String r2 = "internalName"
                kotlin.jvm.internal.l.g(r9, r2)
                java.lang.String r2 = "jvmDescriptor"
                kotlin.jvm.internal.l.g(r12, r2)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r9)
                r9 = 46
                r2.append(r9)
                r2.append(r12)
                java.lang.String r9 = r2.toString()
                kotlin.Pair<java.lang.String, Vi.c0> r12 = r1.f24288d
                java.lang.Object r12 = r12.getSecond()
                Vi.c0 r12 = (Vi.c0) r12
                java.util.ArrayList r2 = new java.util.ArrayList
                int r11 = p042bi.p.A(r10, r11)
                r2.<init>(r11)
                java.util.Iterator r10 = r10.iterator()
            Lae:
                boolean r11 = r10.hasNext()
                if (r11 == 0) goto Lc4
                java.lang.Object r11 = r10.next()
                kotlin.Pair r11 = (kotlin.Pair) r11
                java.lang.Object r11 = r11.getSecond()
                Vi.c0 r11 = (Vi.c0) r11
                r2.add(r11)
                goto Lae
            Lc4:
                Vi.S r10 = new Vi.S
                java.lang.String r11 = r1.f24286b
                r10.<init>(r12, r2, r11)
                kotlin.Pair r11 = new kotlin.Pair
                r11.<init>(r9, r10)
                java.lang.Object r9 = r11.getFirst()
                java.lang.Object r10 = r11.getSecond()
                r0.put(r9, r10)
                return
        }
    }

    public Z() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f24282a = r0
            return
    }
}

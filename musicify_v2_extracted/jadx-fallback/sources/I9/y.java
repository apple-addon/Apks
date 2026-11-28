package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K9.h f7547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f7548b;

    public y(com.apple.android.music.mediaapi.repository.MediaApiResponse r2, int r3) {
            r1 = this;
            r3 = r3 & 1
            r0 = 0
            if (r3 == 0) goto L6
            r2 = r0
        L6:
            r1.<init>()
            K9.f r3 = K9.f.f10716a
            r3.getClass()
            r3 = 0
            K9.h r2 = K9.f.b(r2, r0, r3)
            r1.f7547a = r2
            java.util.Objects.toString(r2)
            K9.h r2 = r1.f7547a
            o8.b<K9.g> r2 = r2.f10723b
            java.util.List r2 = r2.b()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L2b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r2.next()
            K9.g r0 = (K9.g) r0
            java.lang.Long r0 = r0.f10720d
            if (r0 == 0) goto L2b
            r3.add(r0)
            goto L2b
        L3f:
            r1.f7548b = r3
            return
    }

    public static void d(p298o8.b r11) {
            r0 = 0
            java.util.List r1 = r11.a(r0)
            java.lang.Object r2 = p042bi.v.d0(r1)
            o8.h r2 = (p298o8.h) r2
            bi.J r1 = p042bi.s.F(r1)
            java.util.Iterator r1 = r1.iterator()
        L13:
            r3 = r1
            bi.J$a r3 = (bi.J.a) r3
            java.util.ListIterator<T> r3 = r3.f36218a
            boolean r4 = r3.hasPrevious()
            if (r4 == 0) goto L39
            java.lang.Object r3 = r3.previous()
            r4 = r3
            o8.h r4 = (p298o8.h) r4
            java.lang.String r5 = r4.f67093a
            boolean r5 = r4.equals(r2)
            if (r5 != 0) goto L13
            r5 = 0
            java.lang.String r4 = r4.f67093a
            java.lang.String r6 = "Rev"
            boolean r4 = Gj.A.F(r4, r6, r5)
            if (r4 != 0) goto L13
            r0 = r3
        L39:
            o8.h r0 = (p298o8.h) r0
            r1 = 10
            if (r0 == 0) goto L82
            java.util.List<o8.a<T>> r0 = r0.f67094b
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L4c:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L5e
            java.lang.Object r3 = r0.next()
            boolean r4 = r3 instanceof p298o8.a.C0786a
            if (r4 == 0) goto L4c
            r2.add(r3)
            goto L4c
        L5e:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r3 = p042bi.p.A(r2, r1)
            r0.<init>(r3)
            java.util.Iterator r2 = r2.iterator()
        L6b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L7d
            java.lang.Object r3 = r2.next()
            o8.a$a r3 = (p298o8.a.C0786a) r3
            java.lang.String r3 = r3.f67058a
            r0.add(r3)
            goto L6b
        L7d:
            java.util.Set r0 = p042bi.v.R0(r0)
            goto L84
        L82:
            bi.z r0 = p042bi.z.f36260a
        L84:
            java.util.List r11 = r11.b()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r2 = new java.util.ArrayList
            int r1 = p042bi.p.A(r11, r1)
            r2.<init>(r1)
            java.util.Iterator r11 = r11.iterator()
        L97:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto Lc9
            java.lang.Object r1 = r11.next()
            K9.g r1 = (K9.g) r1
            java.lang.String r3 = r1.f10717a
            boolean r3 = r0.contains(r3)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r1.f10721e
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r4.shallowCopy()
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r10.getAttributes()
            if (r4 == 0) goto Lb8
            r4.setHasSparkle(r3)
        Lb8:
            java.lang.String r6 = r1.f10717a
            java.lang.String r7 = r1.f10718b
            java.lang.String r8 = r1.f10719c
            K9.g r5 = new K9.g
            java.lang.Long r9 = r1.f10720d
            r5.<init>(r6, r7, r8, r9, r10)
            r2.add(r5)
            goto L97
        Lc9:
            return
    }

    public final void a(K9.j r22) {
            r21 = this;
            r0 = r21
            r1 = r22
            java.lang.String r2 = "selectedEntities"
            kotlin.jvm.internal.l.g(r1, r2)
            java.util.LinkedHashMap<java.lang.String, java.util.ArrayList<java.lang.String>> r2 = r1.f10732b
            java.util.HashMap r3 = r1.f10734d
            java.util.LinkedHashMap<java.lang.String, K9.j$a> r4 = r1.f10733c
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L21:
            boolean r7 = r2.hasNext()
            r8 = 0
            if (r7 == 0) goto Ldb
            java.lang.Object r7 = r2.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r9 = r7.getKey()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r7 = r7.getValue()
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            java.lang.Object r10 = r3.get(r9)
            com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10
            if (r10 == 0) goto L49
            K9.h r11 = r0.f7547a
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.repository.MediaApiResponse> r11 = r11.f10727f
            r11.put(r9, r10)
        L49:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r7 = r7.iterator()
        L52:
            boolean r10 = r7.hasNext()
            if (r10 == 0) goto Ld6
            java.lang.Object r10 = r7.next()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r10 = r4.get(r10)
            K9.j$a r10 = (K9.j.a) r10
            if (r10 == 0) goto Lce
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r10.f10735a
            if (r10 == 0) goto Lce
            java.lang.String r11 = r10.getId()
            if (r11 != 0) goto L91
            java.lang.String r11 = r10.catalogId()
            if (r11 != 0) goto L91
            java.lang.String r11 = r10.getUniversalCloudLibraryId()
            if (r11 != 0) goto L91
            java.lang.Long r11 = r10.getPersistentId()
            if (r11 == 0) goto L87
            java.lang.String r11 = r11.toString()
            goto L88
        L87:
            r11 = r8
        L88:
            if (r11 != 0) goto L91
            r10.toString()
            r5.add(r10)
            goto Lce
        L91:
            r14 = r11
            java.util.UUID r11 = java.util.UUID.randomUUID()
            java.lang.String r12 = r11.toString()
            java.lang.String r11 = "toString(...)"
            kotlin.jvm.internal.l.f(r12, r11)
            java.util.UUID r13 = java.util.UUID.randomUUID()
            java.lang.String r13 = r13.toString()
            kotlin.jvm.internal.l.f(r13, r11)
            K9.g r18 = new K9.g
            java.lang.Long r15 = r10.getPersistentId()
            r16 = r10
            r11 = r18
            r11.<init>(r12, r13, r14, r15, r16)
            r16 = r12
            r17 = r13
            K9.h r10 = r0.f7547a
            java.util.LinkedHashMap r10 = r10.f10724c
            r10.put(r14, r11)
            o8.a$a r15 = new o8.a$a
            o8.f$c r19 = o8.f.c.f67086a
            r20 = 0
            r18 = r11
            r15.<init>(r16, r17, r18, r19, r20)
            goto Lcf
        Lce:
            r15 = r8
        Lcf:
            if (r15 == 0) goto L52
            r9.add(r15)
            goto L52
        Ld6:
            p042bi.s.D(r9, r6)
            goto L21
        Ldb:
            boolean r2 = r6.isEmpty()
            if (r2 != 0) goto Lf3
            o8.h r2 = new o8.h
            long r3 = java.lang.System.nanoTime()
            java.lang.String r7 = "Rev"
            java.lang.String r3 = C3.J.b(r3, r7)
            r2.<init>(r3, r6)
            r0.b(r2, r8)
        Lf3:
            K9.i r0 = r1.b()
            r0.a()
            r5.size()
            return
    }

    public final void b(p298o8.h r6, p064ci.c r7) {
            r5 = this;
            ci.b r0 = Bd.c.i()
            if (r7 == 0) goto L15
            boolean r1 = r7.isEmpty()
            if (r1 == 0) goto Ld
            goto L15
        Ld:
            o8.a$f r1 = new o8.a$f
            r1.<init>(r7)
            r0.add(r1)
        L15:
            java.util.List<o8.a<T>> r7 = r6.f67094b
            java.util.Collection r7 = (java.util.Collection) r7
            r0.addAll(r7)
            ci.b r7 = Bd.c.d(r0)
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto La4
            K9.h r0 = r5.f7547a
            o8.b<K9.g> r0 = r0.f10723b
            o8.h r1 = new o8.h
            java.lang.String r6 = r6.f67093a
            r1.<init>(r6, r7)
            r0.e(r1)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r0 = 0
            java.util.ListIterator r7 = r7.listIterator(r0)
        L3e:
            r0 = r7
            ci.b$b r0 = (p064ci.b.C0454b) r0
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L53
            java.lang.Object r0 = r0.next()
            boolean r1 = r0 instanceof p298o8.a.C0786a
            if (r1 == 0) goto L3e
            r6.add(r0)
            goto L3e
        L53:
            java.util.Iterator r6 = r6.iterator()
        L57:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L8f
            java.lang.Object r7 = r6.next()
            o8.a$a r7 = (p298o8.a.C0786a) r7
            T r7 = r7.f67060c
            K9.g r7 = (K9.g) r7
            K9.h r0 = r5.f7547a
            java.util.HashMap r0 = r0.f10725d
            java.lang.String r1 = r7.f10719c
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L57
            java.lang.Long r0 = r7.f10720d
            if (r0 == 0) goto L8b
            long r1 = r0.longValue()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L8b
            K9.h r1 = r5.f7547a
            java.util.HashMap r1 = r1.f10725d
            java.lang.String r7 = r7.f10719c
            r1.put(r7, r0)
            goto L57
        L8b:
            r7.toString()
            goto L57
        L8f:
            K9.h r6 = r5.f7547a
            o8.b<K9.g> r6 = r6.f10723b
            r6.size()
            K9.h r6 = r5.f7547a
            java.util.HashMap r6 = r6.f10725d
            r6.size()
            K9.h r5 = r5.f7547a
            o8.b<K9.g> r5 = r5.f10723b
            d(r5)
        La4:
            return
    }

    public final java.util.ArrayList c() {
            r6 = this;
            K9.h r0 = r6.f7547a
            o8.b<K9.g> r0 = r0.f10723b
            java.util.List r0 = r0.b()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L5f
            java.lang.Object r2 = r0.next()
            K9.g r2 = (K9.g) r2
            java.lang.Long r3 = r2.f10720d
            java.lang.Long r3 = Gj.r.i(r3)
            if (r3 != 0) goto L59
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f10721e
            java.lang.String r3 = r2.getId()
            r4 = 0
            if (r3 == 0) goto L3b
            K9.h r5 = r6.f7547a
            java.util.HashMap r5 = r5.f10725d
            java.lang.Object r3 = r5.get(r3)
            java.lang.Long r3 = (java.lang.Long) r3
            goto L3c
        L3b:
            r3 = r4
        L3c:
            java.lang.Long r3 = Gj.r.i(r3)
            if (r3 != 0) goto L59
            r2.getId()
            r2.getPersistentId()
            java.lang.String r2 = r2.getId()
            if (r2 == 0) goto L58
            K9.h r3 = r6.f7547a
            java.util.HashMap r3 = r3.f10725d
            java.lang.Object r2 = r3.get(r2)
            java.lang.Long r2 = (java.lang.Long) r2
        L58:
            r3 = r4
        L59:
            if (r3 == 0) goto L13
            r1.add(r3)
            goto L13
        L5f:
            r1.size()
            return r1
    }

    public final java.lang.String e(java.lang.String r1) {
            r0 = this;
            K9.h r0 = r0.f7547a
            o8.b<K9.g> r0 = r0.f10723b
            java.util.Map r0 = r0.getMetadata()
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final void f(int r8, int r9) {
            r7 = this;
            K9.h r0 = r7.f7547a
            o8.b<K9.g> r0 = r0.f10723b
            java.lang.Object r0 = r0.d(r8)
            K9.g r0 = (K9.g) r0
            if (r0 == 0) goto L7d
            if (r8 >= r9) goto Lf
            goto L11
        Lf:
            int r9 = r9 + (-1)
        L11:
            if (r9 >= 0) goto L17
            o8.f$b r8 = o8.f.b.f67085a
        L15:
            r4 = r8
            goto L3a
        L17:
            K9.h r8 = r7.f7547a
            o8.b<K9.g> r8 = r8.f10723b
            java.lang.Object r8 = r8.d(r9)
            K9.g r8 = (K9.g) r8
            if (r8 == 0) goto L37
            K9.h r9 = r7.f7547a
            o8.b<K9.g> r9 = r9.f10723b
            java.lang.String r8 = r8.f10717a
            java.lang.String r8 = r9.f(r8)
            if (r8 != 0) goto L30
            return
        L30:
            o8.f$a r9 = new o8.f$a
            r9.<init>(r8)
            r4 = r9
            goto L3a
        L37:
            o8.f$c r8 = o8.f.c.f67086a
            goto L15
        L3a:
            java.util.UUID r8 = java.util.UUID.randomUUID()
            java.lang.String r3 = r8.toString()
            java.lang.String r8 = "toString(...)"
            kotlin.jvm.internal.l.f(r3, r8)
            K9.h r7 = r7.f7547a
            o8.b<K9.g> r7 = r7.f10723b
            long r8 = java.lang.System.nanoTime()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Rev"
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            java.lang.String r9 = "revisionId"
            kotlin.jvm.internal.l.g(r8, r9)
            java.lang.String r2 = r0.f10717a
            java.lang.String r9 = "position"
            kotlin.jvm.internal.l.g(r4, r9)
            o8.h r9 = new o8.h
            o8.a$c r1 = new o8.a$c
            r5 = 0
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.List r0 = Bd.c.l(r1)
            r9.<init>(r8, r0)
            r7.e(r9)
            return
        L7d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Attempt to move an item that no longer exists!"
            r7.<init>(r8)
            throw r7
    }

    public final int g() {
            r0 = this;
            K9.h r0 = r0.f7547a
            o8.b<K9.g> r0 = r0.f10723b
            int r0 = r0.size()
            return r0
    }

    public final void h(java.util.List<java.lang.Integer> r6) {
            r5 = this;
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
        Lb:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L38
            java.lang.Object r1 = r6.next()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            K9.h r2 = r5.f7547a
            o8.b<K9.g> r2 = r2.f10723b
            java.lang.Object r1 = r2.d(r1)
            K9.g r1 = (K9.g) r1
            r2 = 0
            if (r1 == 0) goto L32
            o8.a$d r3 = new o8.a$d
            java.lang.String r1 = r1.f10717a
            r4 = 14
            r3.<init>(r4, r2, r1, r2)
            r2 = r3
        L32:
            if (r2 == 0) goto Lb
            r0.add(r2)
            goto Lb
        L38:
            boolean r6 = r0.isEmpty()
            if (r6 != 0) goto L54
            K9.h r5 = r5.f7547a
            o8.b<K9.g> r5 = r5.f10723b
            o8.h r6 = new o8.h
            long r1 = java.lang.System.nanoTime()
            java.lang.String r3 = "Rev"
            java.lang.String r1 = C3.J.b(r1, r3)
            r6.<init>(r1, r0)
            r5.e(r6)
        L54:
            return
    }

    public final void i(p064ci.c r5) {
            r4 = this;
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L32
            K9.h r4 = r4.f7547a
            o8.b<K9.g> r4 = r4.f10723b
            long r0 = java.lang.System.nanoTime()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Rev"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r1 = "revisionId"
            kotlin.jvm.internal.l.g(r0, r1)
            o8.h r1 = new o8.h
            o8.a$f r2 = new o8.a$f
            r2.<init>(r5)
            java.util.List r5 = Bd.c.l(r2)
            r1.<init>(r0, r5)
            r4.e(r1)
        L32:
            return
    }
}

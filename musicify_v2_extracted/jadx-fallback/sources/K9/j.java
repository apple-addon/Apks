package K9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ee.f f10731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashMap<java.lang.String, java.util.ArrayList<java.lang.String>> f10732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.LinkedHashMap<java.lang.String, K9.j.a> f10733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap f10734d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.mediaapi.models.MediaEntity f10735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10737c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f10738d;

        public a(com.apple.android.music.mediaapi.models.MediaEntity r1, long r2, int r4, int r5) {
                r0 = this;
                r0.<init>()
                r0.f10735a = r1
                r0.f10736b = r2
                r0.f10737c = r4
                r0.f10738d = r5
                return
        }

        public final boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof K9.j.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                K9.j$a r8 = (K9.j.a) r8
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r8.f10735a
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r7.f10735a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                long r3 = r7.f10736b
                long r5 = r8.f10736b
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L20
                return r2
            L20:
                int r1 = r7.f10737c
                int r3 = r8.f10737c
                if (r1 == r3) goto L27
                return r2
            L27:
                int r7 = r7.f10738d
                int r8 = r8.f10738d
                if (r7 == r8) goto L2e
                return r2
            L2e:
                return r0
        }

        public final int hashCode() {
                r4 = this;
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r4.f10735a
                if (r0 != 0) goto L6
                r0 = 0
                goto La
            L6:
                int r0 = r0.hashCode()
            La:
                r1 = 31
                int r0 = r0 * r1
                long r2 = r4.f10736b
                int r0 = F9.h.b(r0, r1, r2)
                int r2 = r4.f10737c
                int r0 = I.W.a(r2, r0, r1)
                int r4 = r4.f10738d
                int r4 = java.lang.Integer.hashCode(r4)
                int r4 = r4 + r0
                return r4
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "SelectedItem(entity="
                r0.<init>(r1)
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f10735a
                r0.append(r1)
                java.lang.String r1 = ", persistentId="
                r0.append(r1)
                long r1 = r3.f10736b
                r0.append(r1)
                java.lang.String r1 = ", insertIndex="
                r0.append(r1)
                int r1 = r3.f10737c
                r0.append(r1)
                java.lang.String r1 = ", refCount="
                r0.append(r1)
                int r3 = r3.f10738d
                r0.append(r3)
                java.lang.String r3 = ")"
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    public j(Ee.f r1) {
            r0 = this;
            r0.<init>()
            r0.f10731a = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f10732b = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f10733c = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f10734d = r1
            return
    }

    public final void a() {
            r1 = this;
            java.util.LinkedHashMap<java.lang.String, java.util.ArrayList<java.lang.String>> r0 = r1.f10732b
            r0.clear()
            java.util.LinkedHashMap<java.lang.String, K9.j$a> r0 = r1.f10733c
            r0.clear()
            java.util.HashMap r1 = r1.f10734d
            r1.clear()
            return
    }

    public final K9.i b() {
            r14 = this;
            K9.c r0 = new K9.c
            r1 = 0
            r0.<init>(r1)
            java.util.LinkedHashMap<java.lang.String, K9.j$a> r1 = r14.f10733c
            java.util.Set r2 = r1.entrySet()
            java.lang.String r3 = "<get-entries>(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L1c:
            boolean r4 = r2.hasNext()
            r5 = -1
            if (r4 == 0) goto L38
            java.lang.Object r4 = r2.next()
            r6 = r4
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r6 = r6.getValue()
            K9.j$a r6 = (K9.j.a) r6
            int r6 = r6.f10737c
            if (r6 == r5) goto L1c
            r3.add(r4)
            goto L1c
        L38:
            r2 = 10
            int r2 = p042bi.p.A(r3, r2)
            int r2 = p042bi.G.n(r2)
            r4 = 16
            if (r2 >= r4) goto L47
            r2 = r4
        L47:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>(r2)
            java.util.Iterator r2 = r3.iterator()
        L50:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L7d
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r6 = r3.getKey()
            java.lang.Object r3 = r3.getValue()
            K9.j$a r3 = (K9.j.a) r3
            int r3 = r3.f10737c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r6, r3)
            java.lang.Object r3 = r7.getFirst()
            java.lang.Object r6 = r7.getSecond()
            r4.put(r3, r6)
            goto L50
        L7d:
            java.util.LinkedHashMap<java.lang.String, java.util.ArrayList<java.lang.String>> r2 = r14.f10732b
            java.util.Collection r3 = r2.values()
            r3.size()
            r4.size()
            java.util.Collection r2 = r2.values()
            java.lang.String r3 = "<get-values>(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L98:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L11c
            java.lang.Object r3 = r2.next()
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            kotlin.jvm.internal.l.d(r3)
            java.util.Iterator r3 = r3.iterator()
        Lab:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L98
            java.lang.Object r6 = r3.next()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r4.get(r6)
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 == 0) goto Lc4
            int r7 = r7.intValue()
            goto Lc5
        Lc4:
            r7 = r5
        Lc5:
            java.lang.String r8 = "id"
            kotlin.jvm.internal.l.g(r6, r8)
            java.io.Serializable r8 = r0.f10706a
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            r8.size()
            boolean r9 = r8.isEmpty()
            if (r9 != 0) goto Le8
            int r9 = r8.size()
            if (r7 < r9) goto Lde
            goto Le8
        Lde:
            if (r7 < 0) goto Le4
            r8.add(r7, r6)
            goto Leb
        Le4:
            r8.add(r6)
            goto Leb
        Le8:
            r8.add(r6)
        Leb:
            java.lang.Object r7 = r0.f10707b
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            long r8 = E5.c.f3195b
            r10 = 1
            long r12 = r8 + r10
            E5.c.f3195b = r12
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r7.add(r8)
            java.lang.Object r7 = r0.f10708c
            java.util.LinkedHashMap r7 = (java.util.LinkedHashMap) r7
            java.lang.Object r8 = r7.get(r6)
            java.lang.Long r8 = (java.lang.Long) r8
            if (r8 == 0) goto L114
            long r8 = r8.longValue()
            long r8 = r8 + r10
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            goto L118
        L114:
            java.lang.Long r8 = java.lang.Long.valueOf(r10)
        L118:
            r7.put(r6, r8)
            goto Lab
        L11c:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L12e:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L15d
            java.lang.Object r4 = r1.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r4 = r4.getValue()
            K9.j$a r4 = (K9.j.a) r4
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r4.f10735a
            if (r6 == 0) goto L14d
            r2.put(r5, r6)
        L14d:
            long r6 = r4.f10736b
            r8 = 0
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 <= 0) goto L12e
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
            r3.put(r5, r4)
            goto L12e
        L15d:
            K9.i r1 = new K9.i
            java.util.HashMap r14 = r14.f10734d
            java.util.LinkedHashMap r14 = p042bi.H.B(r14)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.<init>()
            r1.f10728a = r0
            r1.f10729b = r3
            r1.f10730c = r14
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
            return r1
    }

    public final void c(java.lang.String r8, java.lang.String r9, long r10, com.apple.android.music.mediaapi.models.MediaEntity r12, int r13) {
            r7 = this;
            java.util.LinkedHashMap<java.lang.String, java.util.ArrayList<java.lang.String>> r0 = r7.f10732b
            java.lang.Object r1 = r0.get(r9)
            if (r1 != 0) goto L10
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.put(r9, r1)
        L10:
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r8)
            java.util.LinkedHashMap<java.lang.String, K9.j$a> r7 = r7.f10733c
            java.lang.Object r9 = r7.get(r8)
            K9.j$a r9 = (K9.j.a) r9
            if (r9 == 0) goto L44
            if (r12 != 0) goto L23
            com.apple.android.music.mediaapi.models.MediaEntity r12 = r9.f10735a
        L23:
            r1 = r12
            r2 = 0
            int r12 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r12 <= 0) goto L2c
        L2a:
            r2 = r10
            goto L2f
        L2c:
            long r10 = r9.f10736b
            goto L2a
        L2f:
            r10 = -1
            if (r13 == r10) goto L34
        L32:
            r4 = r13
            goto L37
        L34:
            int r13 = r9.f10737c
            goto L32
        L37:
            int r9 = r9.f10738d
            int r5 = r9 + 1
            K9.j$a r0 = new K9.j$a
            r0.<init>(r1, r2, r4, r5)
            r7.put(r8, r0)
            return
        L44:
            K9.j$a r1 = new K9.j$a
            r6 = 1
            r3 = r10
            r2 = r12
            r5 = r13
            r1.<init>(r2, r3, r5, r6)
            r7.put(r8, r1)
            return
    }

    public final void d(K9.h r9, java.util.List<java.lang.String> r10) {
            r8 = this;
            java.lang.String r0 = "playlistEditSessionData"
            kotlin.jvm.internal.l.g(r9, r0)
            if (r10 != 0) goto Lb
            java.util.ArrayList r10 = r9.a()
        Lb:
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
        L11:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r10.next()
            r2 = r0
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = r9.f10722a
            if (r0 != 0) goto L24
            r3 = r2
            goto L25
        L24:
            r3 = r0
        L25:
            java.util.HashMap r0 = r9.f10725d
            java.lang.Object r0 = r0.get(r2)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L35
            long r0 = r0.longValue()
        L33:
            r4 = r0
            goto L38
        L35:
            r0 = 0
            goto L33
        L38:
            java.util.LinkedHashMap r0 = r9.f10724c
            java.lang.Object r0 = r0.get(r2)
            K9.g r0 = (K9.g) r0
            if (r0 == 0) goto L46
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f10721e
        L44:
            r6 = r0
            goto L48
        L46:
            r0 = 0
            goto L44
        L48:
            r7 = -1
            r1 = r8
            r1.c(r2, r3, r4, r6, r7)
            r8 = r1
            goto L11
        L4f:
            r1 = r8
            java.util.HashMap r8 = r1.f10734d
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.repository.MediaApiResponse> r9 = r9.f10727f
            r8.putAll(r9)
            return
    }

    public final void e(java.lang.String r8, java.lang.String r9) {
            r7 = this;
            java.util.LinkedHashMap<java.lang.String, java.util.ArrayList<java.lang.String>> r0 = r7.f10732b
            java.lang.Object r9 = r0.get(r9)
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            r0 = 0
            r1 = 14
            Ee.f r2 = r7.f10731a
            if (r9 == 0) goto L5b
            boolean r3 = r9.isEmpty()
            if (r3 == 0) goto L16
            goto L5b
        L16:
            boolean r9 = r9.remove(r8)
            if (r9 != 0) goto L24
            if (r2 == 0) goto L62
            java.lang.String r7 = "remove, cannot find the id specified in the list"
            Ee.f.b(r2, r7, r0, r1)
            return
        L24:
            java.util.LinkedHashMap<java.lang.String, K9.j$a> r7 = r7.f10733c
            java.lang.Object r9 = r7.get(r8)
            K9.j$a r9 = (K9.j.a) r9
            if (r9 != 0) goto L42
            if (r2 == 0) goto L62
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "remove, item not found for id "
            r7.<init>(r9)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            Ee.f.b(r2, r7, r0, r1)
            return
        L42:
            int r0 = r9.f10738d
            int r6 = r0 + (-1)
            if (r6 > 0) goto L4c
            r7.remove(r8)
            return
        L4c:
            K9.j$a r1 = new K9.j$a
            long r3 = r9.f10736b
            int r5 = r9.f10737c
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r9.f10735a
            r1.<init>(r2, r3, r5, r6)
            r7.put(r8, r1)
            return
        L5b:
            if (r2 == 0) goto L62
            java.lang.String r7 = "remove , list of songs is null or empty"
            Ee.f.b(r2, r7, r0, r1)
        L62:
            return
    }
}

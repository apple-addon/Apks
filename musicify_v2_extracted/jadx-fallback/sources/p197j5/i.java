package p197j5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String[] f60198a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements java.util.Comparator {
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
                r0 = this;
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r0 = r1.getKey()
                java.lang.Integer r0 = (java.lang.Integer) r0
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r1 = r2.getKey()
                java.lang.Integer r1 = (java.lang.Integer) r1
                int r0 = com.apple.android.music.library3.librarypin.o.g(r0, r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements java.util.Comparator {
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
                r0 = this;
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r0 = r1.getKey()
                java.lang.Integer r0 = (java.lang.Integer) r0
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r1 = r2.getKey()
                java.lang.Integer r1 = (java.lang.Integer) r1
                int r0 = com.apple.android.music.library3.librarypin.o.g(r0, r1)
                return r0
        }
    }

    static {
            java.lang.String r7 = "prefix="
            java.lang.String r8 = "uncompress="
            java.lang.String r0 = "tokenize="
            java.lang.String r1 = "compress="
            java.lang.String r2 = "content="
            java.lang.String r3 = "languageid="
            java.lang.String r4 = "matchinfo="
            java.lang.String r5 = "notindexed="
            java.lang.String r6 = "order="
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
            p197j5.i.f60198a = r0
            return
    }

    public static final java.util.Set<java.lang.String> a(java.lang.String r14) {
            java.lang.String r0 = "createStatement"
            kotlin.jvm.internal.l.g(r14, r0)
            int r0 = r14.length()
            if (r0 != 0) goto Le
            bi.z r14 = p042bi.z.f36260a
            return r14
        Le:
            r0 = 40
            r1 = 0
            r2 = 6
            int r0 = Gj.A.N(r14, r0, r1, r2)
            r3 = 1
            int r0 = r0 + r3
            r4 = 41
            int r2 = Gj.A.R(r14, r4, r1, r2)
            java.lang.String r14 = r14.substring(r0, r2)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.l.f(r14, r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            bi.l r4 = new bi.l
            r4.<init>()
            r5 = -1
            r6 = r1
            r7 = r6
        L34:
            int r8 = r14.length()
            if (r6 >= r8) goto Lf3
            char r8 = r14.charAt(r6)
            int r9 = r7 + 1
            r10 = 34
            if (r8 == r10) goto Lce
            r10 = 39
            if (r8 == r10) goto Lce
            r10 = 44
            if (r8 == r10) goto L84
            r7 = 91
            if (r8 == r7) goto L75
            r10 = 93
            if (r8 == r10) goto L5a
            r7 = 96
            if (r8 == r7) goto Lce
            goto Lee
        L5a:
            boolean r8 = r4.isEmpty()
            if (r8 != 0) goto Lee
            java.lang.Object r8 = r4.q()
            java.lang.Character r8 = (java.lang.Character) r8
            if (r8 != 0) goto L6a
            goto Lee
        L6a:
            char r8 = r8.charValue()
            if (r8 != r7) goto Lee
            p042bi.s.M(r4)
            goto Lee
        L75:
            boolean r7 = r4.isEmpty()
            if (r7 == 0) goto Lee
            java.lang.Character r7 = java.lang.Character.valueOf(r8)
            r4.addFirst(r7)
            goto Lee
        L84:
            boolean r8 = r4.isEmpty()
            if (r8 == 0) goto Lee
            int r5 = r5 + 1
            java.lang.String r5 = r14.substring(r5, r7)
            kotlin.jvm.internal.l.f(r5, r0)
            int r8 = r5.length()
            int r8 = r8 - r3
            r10 = r1
            r11 = r10
        L9a:
            if (r10 > r8) goto Lbf
            if (r11 != 0) goto La0
            r12 = r10
            goto La1
        La0:
            r12 = r8
        La1:
            char r12 = r5.charAt(r12)
            r13 = 32
            int r12 = kotlin.jvm.internal.l.h(r12, r13)
            if (r12 > 0) goto Laf
            r12 = r3
            goto Lb0
        Laf:
            r12 = r1
        Lb0:
            if (r11 != 0) goto Lb9
            if (r12 != 0) goto Lb6
            r11 = r3
            goto L9a
        Lb6:
            int r10 = r10 + 1
            goto L9a
        Lb9:
            if (r12 != 0) goto Lbc
            goto Lbf
        Lbc:
            int r8 = r8 + (-1)
            goto L9a
        Lbf:
            int r8 = r8 + 1
            java.lang.CharSequence r5 = r5.subSequence(r10, r8)
            java.lang.String r5 = r5.toString()
            r2.add(r5)
            r5 = r7
            goto Lee
        Lce:
            boolean r7 = r4.isEmpty()
            if (r7 == 0) goto Ldc
            java.lang.Character r7 = java.lang.Character.valueOf(r8)
            r4.addFirst(r7)
            goto Lee
        Ldc:
            java.lang.Object r7 = r4.q()
            java.lang.Character r7 = (java.lang.Character) r7
            if (r7 != 0) goto Le5
            goto Lee
        Le5:
            char r7 = r7.charValue()
            if (r7 != r8) goto Lee
            p042bi.s.M(r4)
        Lee:
            int r6 = r6 + 1
            r7 = r9
            goto L34
        Lf3:
            int r5 = r5 + r3
            java.lang.String r14 = r14.substring(r5)
            kotlin.jvm.internal.l.f(r14, r0)
            java.lang.CharSequence r14 = Gj.A.k0(r14)
            java.lang.String r14 = r14.toString()
            r2.add(r14)
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.Iterator r0 = r2.iterator()
        L10f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L132
            java.lang.Object r2 = r0.next()
            r3 = r2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String[] r4 = p197j5.i.f60198a
            r5 = r1
        L11f:
            r6 = 9
            if (r5 >= r6) goto L10f
            r6 = r4[r5]
            boolean r6 = Gj.w.E(r3, r6, r1)
            if (r6 == 0) goto L12f
            r14.add(r2)
            goto L10f
        L12f:
            int r5 = r5 + 1
            goto L11f
        L132:
            java.util.Set r14 = p042bi.v.R0(r14)
            return r14
    }

    public static final java.util.List<p197j5.e> b(p295o5.c r10) {
            java.lang.String r0 = "id"
            int r0 = Bi.e.c(r10, r0)
            java.lang.String r1 = "seq"
            int r1 = Bi.e.c(r10, r1)
            java.lang.String r2 = "from"
            int r2 = Bi.e.c(r10, r2)
            java.lang.String r3 = "to"
            int r3 = Bi.e.c(r10, r3)
            ci.b r4 = Bd.c.i()
        L1c:
            boolean r5 = r10.H0()
            if (r5 == 0) goto L3d
            j5.e r5 = new j5.e
            long r6 = r10.n0(r0)
            int r6 = (int) r6
            long r7 = r10.n0(r1)
            int r7 = (int) r7
            java.lang.String r8 = r10.y0(r2)
            java.lang.String r9 = r10.y0(r3)
            r5.<init>(r6, r7, r8, r9)
            r4.add(r5)
            goto L1c
        L3d:
            ci.b r10 = Bd.c.d(r4)
            java.util.List r10 = p042bi.v.D0(r10)
            return r10
    }

    public static final j5.j.d c(p295o5.a r12, java.lang.String r13, boolean r14) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PRAGMA index_xinfo(`"
            r0.<init>(r1)
            r0.append(r13)
            java.lang.String r1 = "`)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            o5.c r12 = r12.J0(r0)
            java.lang.String r0 = "seqno"
            int r0 = Bi.e.c(r12, r0)     // Catch: java.lang.Throwable -> L68
            java.lang.String r1 = "cid"
            int r1 = Bi.e.c(r12, r1)     // Catch: java.lang.Throwable -> L68
            java.lang.String r2 = "name"
            int r2 = Bi.e.c(r12, r2)     // Catch: java.lang.Throwable -> L68
            java.lang.String r3 = "desc"
            int r3 = Bi.e.c(r12, r3)     // Catch: java.lang.Throwable -> L68
            r4 = -1
            if (r0 == r4) goto Lf7
            if (r1 == r4) goto Lf7
            if (r2 == r4) goto Lf7
            if (r3 != r4) goto L3a
            goto Lf7
        L3a:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L68
            r4.<init>()     // Catch: java.lang.Throwable -> L68
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L68
            r5.<init>()     // Catch: java.lang.Throwable -> L68
        L44:
            boolean r6 = r12.H0()     // Catch: java.lang.Throwable -> L68
            if (r6 == 0) goto L7c
            long r6 = r12.n0(r1)     // Catch: java.lang.Throwable -> L68
            int r6 = (int) r6     // Catch: java.lang.Throwable -> L68
            if (r6 >= 0) goto L52
            goto L44
        L52:
            long r6 = r12.n0(r0)     // Catch: java.lang.Throwable -> L68
            int r6 = (int) r6     // Catch: java.lang.Throwable -> L68
            java.lang.String r7 = r12.y0(r2)     // Catch: java.lang.Throwable -> L68
            long r8 = r12.n0(r3)     // Catch: java.lang.Throwable -> L68
            r10 = 0
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 <= 0) goto L6b
            java.lang.String r8 = "DESC"
            goto L6d
        L68:
            r13 = move-exception
            goto Lfc
        L6b:
            java.lang.String r8 = "ASC"
        L6d:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L68
            r4.put(r9, r7)     // Catch: java.lang.Throwable -> L68
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L68
            r5.put(r6, r8)     // Catch: java.lang.Throwable -> L68
            goto L44
        L7c:
            java.util.Set r0 = r4.entrySet()     // Catch: java.lang.Throwable -> L68
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L68
            j5.i$a r1 = new j5.i$a     // Catch: java.lang.Throwable -> L68
            r1.<init>()     // Catch: java.lang.Throwable -> L68
            java.util.List r0 = p042bi.v.E0(r0, r1)     // Catch: java.lang.Throwable -> L68
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L68
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L68
            r2 = 10
            int r3 = p042bi.p.A(r0, r2)     // Catch: java.lang.Throwable -> L68
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L68
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L68
        L9c:
            boolean r3 = r0.hasNext()     // Catch: java.lang.Throwable -> L68
            if (r3 == 0) goto Lb2
            java.lang.Object r3 = r0.next()     // Catch: java.lang.Throwable -> L68
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Throwable -> L68
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L68
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L68
            r1.add(r3)     // Catch: java.lang.Throwable -> L68
            goto L9c
        Lb2:
            java.util.List r0 = p042bi.v.M0(r1)     // Catch: java.lang.Throwable -> L68
            java.util.Set r1 = r5.entrySet()     // Catch: java.lang.Throwable -> L68
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L68
            j5.i$b r3 = new j5.i$b     // Catch: java.lang.Throwable -> L68
            r3.<init>()     // Catch: java.lang.Throwable -> L68
            java.util.List r1 = p042bi.v.E0(r1, r3)     // Catch: java.lang.Throwable -> L68
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L68
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L68
            int r2 = p042bi.p.A(r1, r2)     // Catch: java.lang.Throwable -> L68
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L68
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L68
        Ld4:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L68
            if (r2 == 0) goto Lea
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L68
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L68
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L68
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L68
            r3.add(r2)     // Catch: java.lang.Throwable -> L68
            goto Ld4
        Lea:
            java.util.List r1 = p042bi.v.M0(r3)     // Catch: java.lang.Throwable -> L68
            j5.j$d r2 = new j5.j$d     // Catch: java.lang.Throwable -> L68
            r2.<init>(r13, r14, r0, r1)     // Catch: java.lang.Throwable -> L68
            r12.close()
            return r2
        Lf7:
            r12.close()
            r12 = 0
            return r12
        Lfc:
            throw r13     // Catch: java.lang.Throwable -> Lfd
        Lfd:
            r14 = move-exception
            N5.b0.b(r12, r13)
            throw r14
    }
}

package Dj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: Add missing generic type declarations: [N] */
    /* JADX INFO: renamed from: Dj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0031a<N> extends Dj.a.b<N, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l f2973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean[] f2974b;

        public C0031a(p308oi.l r1, boolean[] r2) {
                r0 = this;
                r0.<init>()
                r0.f2973a = r1
                r0.f2974b = r2
                return
        }

        @Override // Dj.a.d
        public final java.lang.Object a() {
                r1 = this;
                boolean[] r1 = r1.f2974b
                r0 = 0
                boolean r1 = r1[r0]
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }

        @Override // Dj.a.d
        public final boolean c(N r3) {
                r2 = this;
                oi.l r0 = r2.f2973a
                java.lang.Object r3 = r0.invoke(r3)
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r3 = r3.booleanValue()
                r0 = 1
                r1 = 0
                boolean[] r2 = r2.f2974b
                if (r3 == 0) goto L14
                r2[r1] = r0
            L14:
                boolean r2 = r2[r1]
                r2 = r2 ^ r0
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<N, R> implements Dj.a.d<N, R> {
        @Override // Dj.a.d
        public void b(N r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c<N> {
        java.lang.Iterable<? extends N> d(N r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d<N, R> {
        R a();

        void b(N r1);

        boolean c(N r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e<N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.HashSet f2975a;

        public e() {
                r1 = this;
                java.util.HashSet r0 = new java.util.HashSet
                r0.<init>()
                r1.<init>()
                r1.f2975a = r0
                return
        }
    }

    public static /* synthetic */ void a(int r3) {
            r0 = 3
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            switch(r3) {
                case 1: goto L25;
                case 2: goto L20;
                case 3: goto L1b;
                case 4: goto L7;
                case 5: goto L25;
                case 6: goto L1b;
                case 7: goto L7;
                case 8: goto L25;
                case 9: goto L16;
                case 10: goto L11;
                case 11: goto L25;
                case 12: goto L20;
                case 13: goto L1b;
                case 14: goto L11;
                case 15: goto L25;
                case 16: goto L20;
                case 17: goto L7;
                case 18: goto L25;
                case 19: goto L20;
                case 20: goto L7;
                case 21: goto L25;
                case 22: goto Lc;
                case 23: goto L25;
                case 24: goto L20;
                case 25: goto L1b;
                default: goto L7;
            }
        L7:
            java.lang.String r2 = "nodes"
            r0[r1] = r2
            goto L29
        Lc:
            java.lang.String r2 = "current"
            r0[r1] = r2
            goto L29
        L11:
            java.lang.String r2 = "node"
            r0[r1] = r2
            goto L29
        L16:
            java.lang.String r2 = "predicate"
            r0[r1] = r2
            goto L29
        L1b:
            java.lang.String r2 = "handler"
            r0[r1] = r2
            goto L29
        L20:
            java.lang.String r2 = "visited"
            r0[r1] = r2
            goto L29
        L25:
            java.lang.String r2 = "neighbors"
            r0[r1] = r2
        L29:
            r1 = 1
            java.lang.String r2 = "kotlin/reflect/jvm/internal/impl/utils/DFS"
            r0[r1] = r2
            r1 = 2
            switch(r3) {
                case 7: goto L46;
                case 8: goto L46;
                case 9: goto L46;
                case 10: goto L41;
                case 11: goto L41;
                case 12: goto L41;
                case 13: goto L41;
                case 14: goto L41;
                case 15: goto L41;
                case 16: goto L41;
                case 17: goto L3c;
                case 18: goto L3c;
                case 19: goto L3c;
                case 20: goto L3c;
                case 21: goto L3c;
                case 22: goto L37;
                case 23: goto L37;
                case 24: goto L37;
                case 25: goto L37;
                default: goto L32;
            }
        L32:
            java.lang.String r3 = "dfs"
            r0[r1] = r3
            goto L4a
        L37:
            java.lang.String r3 = "doDfs"
            r0[r1] = r3
            goto L4a
        L3c:
            java.lang.String r3 = "topologicalOrder"
            r0[r1] = r3
            goto L4a
        L41:
            java.lang.String r3 = "dfsFromNode"
            r0[r1] = r3
            goto L4a
        L46:
            java.lang.String r3 = "ifAny"
            r0[r1] = r3
        L4a:
            java.lang.String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            java.lang.String r3 = java.lang.String.format(r3, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r3)
            throw r0
    }

    public static java.lang.Object b(java.util.Collection r2, Dj.a.c r3, Dj.a.b r4) {
            Dj.a$e r0 = new Dj.a$e
            r0.<init>()
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L17
            java.lang.Object r1 = r2.next()
            c(r1, r3, r0, r4)
            goto L9
        L17:
            java.lang.Object r2 = r4.a()
            return r2
    }

    public static void c(java.lang.Object r2, Dj.a.c r3, Dj.a.e r4, Dj.a.b r5) {
            if (r2 == 0) goto L2c
            java.util.HashSet r0 = r4.f2975a
            boolean r0 = r0.add(r2)
            if (r0 != 0) goto Lb
            goto L11
        Lb:
            boolean r0 = r5.c(r2)
            if (r0 != 0) goto L12
        L11:
            return
        L12:
            java.lang.Iterable r0 = r3.d(r2)
            java.util.Iterator r0 = r0.iterator()
        L1a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L28
            java.lang.Object r1 = r0.next()
            c(r1, r3, r4, r5)
            goto L1a
        L28:
            r5.b(r2)
            return
        L2c:
            r2 = 22
            a(r2)
            r2 = 0
            throw r2
    }

    public static <N> java.lang.Boolean d(java.util.Collection<N> r2, Dj.a.c<N> r3, p308oi.l<N, java.lang.Boolean> r4) {
            if (r4 == 0) goto L11
            r0 = 1
            boolean[] r0 = new boolean[r0]
            Dj.a$a r1 = new Dj.a$a
            r1.<init>(r4, r0)
            java.lang.Object r2 = b(r2, r3, r1)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            return r2
        L11:
            r2 = 9
            a(r2)
            r2 = 0
            throw r2
    }
}

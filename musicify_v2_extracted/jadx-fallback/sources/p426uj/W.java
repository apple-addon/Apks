package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W extends Aj.e<p426uj.U<?>, p426uj.U<?>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final uj.W.a f77019b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p426uj.W f77020c = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Aj.C {
        public static p426uj.W j(java.util.List r1) {
                boolean r0 = r1.isEmpty()
                if (r0 == 0) goto L9
                uj.W r1 = p426uj.W.f77020c
                return r1
            L9:
                uj.W r0 = new uj.W
                r0.<init>(r1)
                return r0
        }

        public final int k(java.util.concurrent.ConcurrentHashMap r1, java.lang.String r2, Aj.B r3) {
                r0 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.Object r0 = r1.get(r2)
                java.lang.Integer r0 = (java.lang.Integer) r0
                if (r0 == 0) goto L12
                int r0 = r0.intValue()
                return r0
            L12:
                monitor-enter(r1)
                java.lang.Object r0 = r1.get(r2)     // Catch: java.lang.Throwable -> L20
                java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L20
                if (r0 == 0) goto L22
                int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L20
                goto L3a
            L20:
                r0 = move-exception
                goto L3c
            L22:
                java.lang.Object r0 = r3.invoke(r2)     // Catch: java.lang.Throwable -> L20
                r3 = r0
                java.lang.Number r3 = (java.lang.Number) r3     // Catch: java.lang.Throwable -> L20
                int r3 = r3.intValue()     // Catch: java.lang.Throwable -> L20
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L20
                r1.putIfAbsent(r2, r3)     // Catch: java.lang.Throwable -> L20
                java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L20
                int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L20
            L3a:
                monitor-exit(r1)
                return r0
            L3c:
                monitor-exit(r1)
                throw r0
        }
    }

    static {
            uj.W$a r0 = new uj.W$a
            r1 = 0
            r0.<init>(r1)
            p426uj.W.f77019b = r0
            uj.W r0 = new uj.W
            bi.x r1 = p042bi.x.f36258a
            r0.<init>(r1)
            p426uj.W.f77020c = r0
            return
    }

    public W() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public W(java.util.List<? extends p426uj.U<?>> r7) {
            r6 = this;
            Aj.l r0 = Aj.l.f523a
            java.lang.String r1 = "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>"
            kotlin.jvm.internal.l.e(r0, r1)
            r6.<init>()
            r6.f511a = r0
            java.util.Iterator r7 = r7.iterator()
        L10:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r0 = r7.next()
            uj.U r0 = (p426uj.U) r0
            vi.d r1 = r0.b()
            java.lang.String r2 = "tClass"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r1 = r1.h()
            kotlin.jvm.internal.l.d(r1)
            uj.W$a r2 = p426uj.W.f77019b
            java.lang.Object r3 = r2.f499a
            java.util.concurrent.ConcurrentHashMap r3 = (java.util.concurrent.ConcurrentHashMap) r3
            Aj.B r4 = new Aj.B
            r5 = 0
            r4.<init>(r2, r5)
            int r1 = r2.k(r3, r1, r4)
            Aj.c<T> r2 = r6.f511a
            int r2 = r2.d()
            if (r2 == 0) goto L86
            r3 = 1
            if (r2 == r3) goto L48
            goto L73
        L48:
            Aj.c<T> r2 = r6.f511a
            java.lang.String r4 = "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>"
            kotlin.jvm.internal.l.e(r2, r4)     // Catch: java.lang.ClassCastException -> L79
            r4 = r2
            Aj.r r4 = (Aj.r) r4     // Catch: java.lang.ClassCastException -> L79
            int r2 = r4.f531b     // Catch: java.lang.ClassCastException -> L79
            if (r2 != r1) goto L5e
            Aj.r r2 = new Aj.r
            r2.<init>(r1, r0)
            r6.f511a = r2
            goto L10
        L5e:
            Aj.d r3 = new Aj.d
            r5 = 20
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r3.<init>()
            r3.f507a = r5
            r5 = 0
            r3.f508b = r5
            r6.f511a = r3
            uj.U r4 = r4.f530a
            r3.e(r2, r4)
        L73:
            Aj.c<T> r2 = r6.f511a
            r2.e(r1, r0)
            goto L10
        L79:
            r6 = move-exception
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "OneElementArrayMap"
            java.lang.String r0 = Aj.e.e(r2, r3, r0)
            r7.<init>(r0, r6)
            throw r7
        L86:
            Aj.c<T> r2 = r6.f511a
            boolean r3 = r2 instanceof Aj.l
            if (r3 == 0) goto L95
            Aj.r r2 = new Aj.r
            r2.<init>(r1, r0)
            r6.f511a = r2
            goto L10
        L95:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r7 = 0
            java.lang.String r0 = "EmptyArrayMap"
            java.lang.String r7 = Aj.e.e(r2, r7, r0)
            r6.<init>(r7)
            throw r6
        La2:
            return
    }
}

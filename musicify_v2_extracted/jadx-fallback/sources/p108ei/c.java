package p108ei;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements p108ei.e, java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f57337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ei.e.a f57338b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.io.Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p108ei.e[] f57339a;

        public a(p108ei.e[] r1) {
                r0 = this;
                r0.<init>()
                r0.f57339a = r1
                return
        }

        private final java.lang.Object readResolve() {
                r4 = this;
                ei.f r0 = p108ei.f.f57341a
                ei.e[] r4 = r4.f57339a
                int r1 = r4.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L11
                r3 = r4[r2]
                ei.e r0 = r0.plus(r3)
                int r2 = r2 + 1
                goto L6
            L11:
                return r0
        }
    }

    public c(ei.e.a r2, p108ei.e r3) {
            r1 = this;
            java.lang.String r0 = "left"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f57337a = r3
            r1.f57338b = r2
            return
    }

    private final java.lang.Object writeReplace() {
            r5 = this;
            int r0 = r5.d()
            ei.e[] r1 = new p108ei.e[r0]
            kotlin.jvm.internal.D r2 = new kotlin.jvm.internal.D
            r2.<init>()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            com.apple.android.music.player2.O r4 = new com.apple.android.music.player2.O
            r4.<init>(r1, r2)
            r5.fold(r3, r4)
            int r5 = r2.f62967a
            if (r5 != r0) goto L1f
            ei.c$a r5 = new ei.c$a
            r5.<init>(r1)
            return r5
        L1f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            r5.<init>(r0)
            throw r5
    }

    public final int d() {
            r2 = this;
            r0 = 2
        L1:
            ei.e r2 = r2.f57337a
            boolean r1 = r2 instanceof p108ei.c
            if (r1 == 0) goto La
            ei.c r2 = (p108ei.c) r2
            goto Lb
        La:
            r2 = 0
        Lb:
            if (r2 != 0) goto Le
            return r0
        Le:
            int r0 = r0 + 1
            goto L1
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r3 == r4) goto L45
            boolean r0 = r4 instanceof p108ei.c
            r1 = 0
            if (r0 == 0) goto L44
            ei.c r4 = (p108ei.c) r4
            int r0 = r4.d()
            int r2 = r3.d()
            if (r0 != r2) goto L44
        L13:
            ei.e$a r0 = r3.f57338b
            ei.e$b r2 = r0.getKey()
            ei.e$a r2 = r4.get(r2)
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 != 0) goto L25
            r3 = r1
            goto L41
        L25:
            ei.e r3 = r3.f57337a
            boolean r0 = r3 instanceof p108ei.c
            if (r0 == 0) goto L2e
            ei.c r3 = (p108ei.c) r3
            goto L13
        L2e:
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element"
            kotlin.jvm.internal.l.e(r3, r0)
            ei.e$a r3 = (ei.e.a) r3
            ei.e$b r0 = r3.getKey()
            ei.e$a r4 = r4.get(r0)
            boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
        L41:
            if (r3 == 0) goto L44
            goto L45
        L44:
            return r1
        L45:
            r3 = 1
            return r3
    }

    @Override // p108ei.e
    public final <R> R fold(R r2, p308oi.p<? super R, ? super ei.e.a, ? extends R> r3) {
            r1 = this;
            ei.e r0 = r1.f57337a
            java.lang.Object r2 = r0.fold(r2, r3)
            ei.e$a r1 = r1.f57338b
            java.lang.Object r1 = r3.invoke(r2, r1)
            return r1
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
        L5:
            ei.e$a r0 = r1.f57338b
            ei.e$a r0 = r0.get(r2)
            if (r0 == 0) goto Le
            return r0
        Le:
            ei.e r1 = r1.f57337a
            boolean r0 = r1 instanceof p108ei.c
            if (r0 == 0) goto L17
            ei.c r1 = (p108ei.c) r1
            goto L5
        L17:
            ei.e$a r1 = r1.get(r2)
            return r1
    }

    public final int hashCode() {
            r1 = this;
            ei.e r0 = r1.f57337a
            int r0 = r0.hashCode()
            ei.e$a r1 = r1.f57338b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> r4) {
            r3 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r4, r0)
            ei.e$a r0 = r3.f57338b
            ei.e$a r1 = r0.get(r4)
            ei.e r2 = r3.f57337a
            if (r1 == 0) goto L10
            return r2
        L10:
            ei.e r4 = r2.minusKey(r4)
            if (r4 != r2) goto L17
            return r3
        L17:
            ei.f r3 = p108ei.f.f57341a
            if (r4 != r3) goto L1c
            return r0
        L1c:
            ei.c r3 = new ei.c
            r3.<init>(r0, r4)
            return r3
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e r3) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            ei.f r0 = p108ei.f.f57341a
            if (r3 != r0) goto La
            return r2
        La:
            X2.y r0 = new X2.y
            r1 = 2
            r0.<init>(r1)
            java.lang.Object r2 = r3.fold(r2, r0)
            ei.e r2 = (p108ei.e) r2
            return r2
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            X2.x r1 = new X2.x
            r2 = 1
            r3 = 0
            r1.<init>(r2, r3)
            java.lang.String r2 = ""
            java.lang.Object r4 = r4.fold(r2, r1)
            java.lang.String r4 = (java.lang.String) r4
            r1 = 93
            java.lang.String r4 = H.C1151a.f(r0, r4, r1)
            return r4
    }
}

package p426uj;

/* JADX INFO: renamed from: uj.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6332y implements p426uj.Y, p484xj.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p426uj.AbstractC6333z f77085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashSet<p426uj.AbstractC6333z> f77086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f77087c;

    /* JADX INFO: renamed from: uj.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements java.util.Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l f77088a;

        public a(p308oi.l r1) {
                r0 = this;
                r0.<init>()
                r0.f77088a = r1
                return
        }

        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
                r0 = this;
                uj.z r1 = (p426uj.AbstractC6333z) r1
                kotlin.jvm.internal.l.d(r1)
                oi.l r0 = r0.f77088a
                java.lang.Object r1 = r0.invoke(r1)
                java.lang.String r1 = r1.toString()
                uj.z r2 = (p426uj.AbstractC6333z) r2
                kotlin.jvm.internal.l.d(r2)
                java.lang.Object r0 = r0.invoke(r2)
                java.lang.String r0 = r0.toString()
                int r0 = com.apple.android.music.library3.librarypin.o.g(r1, r0)
                return r0
        }
    }

    public C6332y() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C6332y(java.util.AbstractCollection r2) {
            r1 = this;
            java.lang.String r0 = "typesToIntersect"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r2.isEmpty()
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>(r2)
            r1.f77086b = r0
            int r2 = r0.hashCode()
            r1.f77087c = r2
            return
    }

    @Override // p426uj.Y
    public final java.util.Collection<p426uj.AbstractC6333z> b() {
            r0 = this;
            java.util.LinkedHashSet<uj.z> r0 = r0.f77086b
            return r0
    }

    @Override // p426uj.Y
    public final Ei.InterfaceC1075h d() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p426uj.Y
    public final boolean e() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof p426uj.C6332y
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            java.util.LinkedHashSet<uj.z> r1 = r1.f77086b
            uj.y r2 = (p426uj.C6332y) r2
            java.util.LinkedHashSet<uj.z> r2 = r2.f77086b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
    }

    public final p426uj.H f() {
            r7 = this;
            uj.W$a r0 = p426uj.W.f77019b
            r0.getClass()
            uj.W r1 = p426uj.W.f77020c
            bi.x r3 = p042bi.x.f36258a
            java.util.LinkedHashSet<uj.z> r0 = r7.f77086b
            java.lang.String r2 = "member scope for intersection type"
            nj.l r5 = nj.w.a.a(r2, r0)
            Vi.F r6 = new Vi.F
            r0 = 1
            r6.<init>(r7, r0)
            r4 = 0
            r2 = r7
            uj.H r7 = p426uj.C.e(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public final java.lang.String g(p308oi.l<? super p426uj.AbstractC6333z, ? extends java.lang.Object> r7) {
            r6 = this;
            java.lang.String r0 = "getProperTypeRelatedToStringify"
            kotlin.jvm.internal.l.g(r7, r0)
            java.util.LinkedHashSet<uj.z> r6 = r6.f77086b
            uj.y$a r0 = new uj.y$a
            r0.<init>(r7)
            java.util.List r6 = p042bi.v.E0(r6, r0)
            r0 = r6
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            com.apple.android.music.library3.q r4 = new com.apple.android.music.library3.q
            r6 = 1
            r4.<init>(r7, r6)
            java.lang.String r2 = "{"
            java.lang.String r3 = "}"
            java.lang.String r1 = " & "
            r5 = 24
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            return r6
    }

    @Override // p426uj.Y
    public final java.util.List<Ei.g0> getParameters() {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f77087c
            return r0
    }

    @Override // p426uj.Y
    public final Bi.m j() {
            r1 = this;
            java.util.LinkedHashSet<uj.z> r1 = r1.f77086b
            java.util.Iterator r1 = r1.iterator()
            java.lang.Object r1 = r1.next()
            uj.z r1 = (p426uj.AbstractC6333z) r1
            uj.Y r1 = r1.n0()
            Bi.m r1 = r1.j()
            java.lang.String r0 = "getBuiltIns(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String toString() {
            r1 = this;
            uj.x r0 = p426uj.C6331x.f77084a
            java.lang.String r1 = r1.g(r0)
            return r1
    }
}

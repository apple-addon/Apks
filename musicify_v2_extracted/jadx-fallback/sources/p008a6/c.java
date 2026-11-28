package p008a6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends wk.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wk.t f28813b;

    public c(wk.t r2) {
            r1 = this;
            java.lang.String r0 = "delegate"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f28813b = r2
            return
    }

    @Override // wk.l
    public final void a(wk.z r2) throws java.io.IOException {
            r1 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.l.g(r2, r0)
            wk.t r1 = r1.f28813b
            r1.a(r2)
            return
    }

    @Override // wk.l
    public final java.util.List d(wk.z r3) throws java.io.IOException {
            r2 = this;
            java.lang.String r0 = "dir"
            kotlin.jvm.internal.l.g(r3, r0)
            wk.t r2 = r2.f28813b
            java.util.List r2 = r2.d(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L14:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r2.next()
            wk.z r0 = (wk.z) r0
            java.lang.String r1 = "path"
            kotlin.jvm.internal.l.g(r0, r1)
            r3.add(r0)
            goto L14
        L29:
            p042bi.s.O(r3)
            return r3
    }

    @Override // wk.l
    public final wk.C6721k f(wk.z r10) throws java.io.IOException {
            r9 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.l.g(r10, r0)
            wk.t r9 = r9.f28813b
            wk.k r9 = r9.f(r10)
            if (r9 != 0) goto Lf
            r9 = 0
            return r9
        Lf:
            wk.z r3 = r9.f82428c
            if (r3 != 0) goto L14
            return r9
        L14:
            java.util.Map<vi.d<?>, java.lang.Object> r8 = r9.f82433h
            java.lang.String r10 = "extras"
            kotlin.jvm.internal.l.g(r8, r10)
            wk.k r0 = new wk.k
            java.lang.Long r6 = r9.f82431f
            java.lang.Long r7 = r9.f82432g
            boolean r1 = r9.f82426a
            boolean r2 = r9.f82427b
            java.lang.Long r4 = r9.f82429d
            java.lang.Long r5 = r9.f82430e
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    @Override // wk.l
    public final wk.AbstractC6720j g(wk.z r2) throws java.io.IOException {
            r1 = this;
            java.lang.String r0 = "file"
            kotlin.jvm.internal.l.g(r2, r0)
            wk.t r1 = r1.f28813b
            wk.j r1 = r1.g(r2)
            return r1
    }

    @Override // wk.l
    public final wk.G h(wk.z r5) {
            r4 = this;
            wk.z r0 = r5.e()
            if (r0 == 0) goto L5f
            bi.l r1 = new bi.l
            r1.<init>()
        Lb:
            if (r0 == 0) goto L1b
            boolean r2 = r4.c(r0)
            if (r2 != 0) goto L1b
            r1.addFirst(r0)
            wk.z r0 = r0.e()
            goto Lb
        L1b:
            java.util.Iterator r0 = r1.iterator()
        L1f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5f
            java.lang.Object r1 = r0.next()
            wk.z r1 = (wk.z) r1
            java.lang.String r2 = "dir"
            kotlin.jvm.internal.l.g(r1, r2)
            wk.t r2 = r4.f28813b
            r2.getClass()
            java.io.File r3 = r1.o()
            boolean r3 = r3.mkdir()
            if (r3 != 0) goto L1f
            wk.k r2 = r2.f(r1)
            if (r2 == 0) goto L4b
            r3 = 1
            boolean r2 = r2.f82427b
            if (r2 != r3) goto L4b
            goto L1f
        L4b:
            java.io.IOException r4 = new java.io.IOException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "failed to create directory: "
            r5.<init>(r0)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L5f:
            wk.t r4 = r4.f28813b
            wk.G r4 = r4.h(r5)
            return r4
    }

    @Override // wk.l
    public final wk.I i(wk.z r2) throws java.io.IOException {
            r1 = this;
            java.lang.String r0 = "file"
            kotlin.jvm.internal.l.g(r2, r0)
            wk.t r1 = r1.f28813b
            wk.I r1 = r1.i(r2)
            return r1
    }

    public final void j(wk.z r2, wk.z r3) throws java.io.IOException {
            r1 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "target"
            kotlin.jvm.internal.l.g(r3, r0)
            wk.t r1 = r1.f28813b
            r1.j(r2, r3)
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r3.getClass()
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r2.b(r1)
            java.lang.String r1 = r1.i()
            r0.append(r1)
            r1 = 40
            r0.append(r1)
            wk.t r3 = r3.f28813b
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}

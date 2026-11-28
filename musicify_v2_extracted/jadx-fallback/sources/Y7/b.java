package Y7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Y7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashSet f26789a;

    public b() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.f26789a = r0
            return
    }

    @Override // Y7.a
    public final void a(Y7.f r1) {
            r0 = this;
            java.util.LinkedHashSet r0 = r0.f26789a
            r0.remove(r1)
            return
    }

    @Override // Y7.a
    public final void b(Y7.f r1) {
            r0 = this;
            java.util.LinkedHashSet r0 = r0.f26789a
            r0.add(r1)
            return
    }

    @Override // Y7.a
    public final void c() {
            r2 = this;
            java.util.LinkedHashSet r2 = r2.f26789a
            java.util.Iterator r2 = r2.iterator()
        L6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1c
            java.lang.Object r0 = r2.next()
            Y7.f r0 = (Y7.f) r0
            boolean r1 = r0.c()
            if (r1 == 0) goto L6
            r0.a()
            goto L6
        L1c:
            return
    }

    @Override // Y7.a
    public final void clear() {
            r0 = this;
            java.util.LinkedHashSet r0 = r0.f26789a
            r0.clear()
            return
    }

    @Override // Y7.a
    public final void d() {
            r2 = this;
            java.util.LinkedHashSet r2 = r2.f26789a
            java.util.Iterator r2 = r2.iterator()
        L6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1c
            java.lang.Object r0 = r2.next()
            Y7.f r0 = (Y7.f) r0
            boolean r1 = r0.c()
            if (r1 != 0) goto L6
            r0.b()
            goto L6
        L1c:
            return
    }
}

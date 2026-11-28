package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N implements androidx.glance.appwidget.protobuf.M {
    @Override // androidx.glance.appwidget.protobuf.M
    public final androidx.glance.appwidget.protobuf.L a(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            androidx.glance.appwidget.protobuf.L r1 = (androidx.glance.appwidget.protobuf.L) r1
            androidx.glance.appwidget.protobuf.L r2 = (androidx.glance.appwidget.protobuf.L) r2
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L30
            boolean r0 = r1.f31236a
            if (r0 != 0) goto L24
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L1b
            androidx.glance.appwidget.protobuf.L r0 = new androidx.glance.appwidget.protobuf.L
            r0.<init>()
        L19:
            r1 = r0
            goto L24
        L1b:
            androidx.glance.appwidget.protobuf.L r0 = new androidx.glance.appwidget.protobuf.L
            r0.<init>(r1)
            r1 = 1
            r0.f31236a = r1
            goto L19
        L24:
            r1.b()
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L30
            r1.putAll(r2)
        L30:
            return r1
    }

    @Override // androidx.glance.appwidget.protobuf.M
    public final void b(java.lang.Object r1) {
            r0 = this;
            androidx.glance.appwidget.protobuf.K r1 = (androidx.glance.appwidget.protobuf.K) r1
            r1.getClass()
            return
    }

    @Override // androidx.glance.appwidget.protobuf.M
    public final androidx.glance.appwidget.protobuf.L c(java.lang.Object r1) {
            r0 = this;
            androidx.glance.appwidget.protobuf.L r1 = (androidx.glance.appwidget.protobuf.L) r1
            return r1
    }

    @Override // androidx.glance.appwidget.protobuf.M
    public final androidx.glance.appwidget.protobuf.L d(java.lang.Object r1) {
            r0 = this;
            androidx.glance.appwidget.protobuf.L r1 = (androidx.glance.appwidget.protobuf.L) r1
            return r1
    }

    @Override // androidx.glance.appwidget.protobuf.M
    public final java.lang.Object e(java.lang.Object r2) {
            r1 = this;
            r1 = r2
            androidx.glance.appwidget.protobuf.L r1 = (androidx.glance.appwidget.protobuf.L) r1
            r0 = 0
            r1.f31236a = r0
            return r2
    }

    @Override // androidx.glance.appwidget.protobuf.M
    public final void f(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            androidx.glance.appwidget.protobuf.L r1 = (androidx.glance.appwidget.protobuf.L) r1
            androidx.glance.appwidget.protobuf.K r3 = (androidx.glance.appwidget.protobuf.K) r3
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Lb
            goto L19
        Lb:
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r0 = r0.iterator()
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto L1a
        L19:
            return
        L1a:
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            r0.getKey()
            r0.getValue()
            r3.getClass()
            androidx.glance.appwidget.protobuf.AbstractC2889l.h(r2)
            r0 = 0
            throw r0
    }

    @Override // androidx.glance.appwidget.protobuf.M
    public final boolean g(java.lang.Object r1) {
            r0 = this;
            androidx.glance.appwidget.protobuf.L r1 = (androidx.glance.appwidget.protobuf.L) r1
            boolean r0 = r1.f31236a
            r0 = r0 ^ 1
            return r0
    }

    @Override // androidx.glance.appwidget.protobuf.M
    public final androidx.glance.appwidget.protobuf.L h() {
            r1 = this;
            androidx.glance.appwidget.protobuf.L<?, ?> r1 = androidx.glance.appwidget.protobuf.L.f31235b
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Le
            androidx.glance.appwidget.protobuf.L r1 = new androidx.glance.appwidget.protobuf.L
            r1.<init>()
            return r1
        Le:
            androidx.glance.appwidget.protobuf.L r0 = new androidx.glance.appwidget.protobuf.L
            r0.<init>(r1)
            r1 = 1
            r0.f31236a = r1
            return r0
    }
}

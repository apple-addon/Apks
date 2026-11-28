package androidx.databinding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class MergedDataBinderMapper extends androidx.databinding.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashSet f30550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList f30551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList f30552c;

    public MergedDataBinderMapper() {
            r1 = this;
            r1.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.f30550a = r0
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r1.f30551b = r0
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r1.f30552c = r0
            return
    }

    public final void a(androidx.databinding.e r3) {
            r2 = this;
            java.lang.Class r0 = r3.getClass()
            java.util.HashSet r1 = r2.f30550a
            boolean r0 = r1.add(r0)
            if (r0 == 0) goto L29
            java.util.concurrent.CopyOnWriteArrayList r0 = r2.f30551b
            r0.add(r3)
            java.util.List r3 = r3.collectDependencies()
            java.util.Iterator r3 = r3.iterator()
        L19:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r3.next()
            androidx.databinding.e r0 = (androidx.databinding.e) r0
            r2.a(r0)
            goto L19
        L29:
            return
    }

    public final boolean b() {
            r6 = this;
            java.util.concurrent.CopyOnWriteArrayList r0 = r6.f30552c
            java.util.Iterator r1 = r0.iterator()
            r2 = 0
        L7:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L2d
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Class r4 = java.lang.Class.forName(r3)     // Catch: java.lang.Throwable -> L7
            java.lang.Class<androidx.databinding.e> r5 = androidx.databinding.e.class
            boolean r5 = r5.isAssignableFrom(r4)     // Catch: java.lang.Throwable -> L7
            if (r5 == 0) goto L7
            java.lang.Object r4 = r4.newInstance()     // Catch: java.lang.Throwable -> L7
            androidx.databinding.e r4 = (androidx.databinding.e) r4     // Catch: java.lang.Throwable -> L7
            r6.a(r4)     // Catch: java.lang.Throwable -> L7
            r0.remove(r3)     // Catch: java.lang.Throwable -> L7
            r2 = 1
            goto L7
        L2d:
            return r2
    }

    @Override // androidx.databinding.e
    public final java.lang.String convertBrIdToString(int r3) {
            r2 = this;
            java.util.concurrent.CopyOnWriteArrayList r0 = r2.f30551b
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L19
            java.lang.Object r1 = r0.next()
            androidx.databinding.e r1 = (androidx.databinding.e) r1
            java.lang.String r1 = r1.convertBrIdToString(r3)
            if (r1 == 0) goto L6
            return r1
        L19:
            boolean r0 = r2.b()
            if (r0 == 0) goto L24
            java.lang.String r2 = r2.convertBrIdToString(r3)
            return r2
        L24:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.e
    public final androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.f r3, android.view.View r4, int r5) {
            r2 = this;
            java.util.concurrent.CopyOnWriteArrayList r0 = r2.f30551b
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L19
            java.lang.Object r1 = r0.next()
            androidx.databinding.e r1 = (androidx.databinding.e) r1
            androidx.databinding.ViewDataBinding r1 = r1.getDataBinder(r3, r4, r5)
            if (r1 == 0) goto L6
            return r1
        L19:
            boolean r0 = r2.b()
            if (r0 == 0) goto L24
            androidx.databinding.ViewDataBinding r2 = r2.getDataBinder(r3, r4, r5)
            return r2
        L24:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.e
    public final androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.f r3, android.view.View[] r4, int r5) {
            r2 = this;
            java.util.concurrent.CopyOnWriteArrayList r0 = r2.f30551b
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L19
            java.lang.Object r1 = r0.next()
            androidx.databinding.e r1 = (androidx.databinding.e) r1
            androidx.databinding.ViewDataBinding r1 = r1.getDataBinder(r3, r4, r5)
            if (r1 == 0) goto L6
            return r1
        L19:
            boolean r0 = r2.b()
            if (r0 == 0) goto L24
            androidx.databinding.ViewDataBinding r2 = r2.getDataBinder(r3, r4, r5)
            return r2
        L24:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.e
    public final int getLayoutId(java.lang.String r3) {
            r2 = this;
            java.util.concurrent.CopyOnWriteArrayList r0 = r2.f30551b
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L19
            java.lang.Object r1 = r0.next()
            androidx.databinding.e r1 = (androidx.databinding.e) r1
            int r1 = r1.getLayoutId(r3)
            if (r1 == 0) goto L6
            return r1
        L19:
            boolean r0 = r2.b()
            if (r0 == 0) goto L24
            int r2 = r2.getLayoutId(r3)
            return r2
        L24:
            r2 = 0
            return r2
    }
}

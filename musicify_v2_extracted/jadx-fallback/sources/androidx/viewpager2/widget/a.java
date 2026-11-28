package androidx.viewpager2.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends androidx.viewpager2.widget.ViewPager2.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f33991a;

    public a() {
            r2 = this;
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 3
            r0.<init>(r1)
            r2.f33991a = r0
            return
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void a(int r2) {
            r1 = this;
            java.util.ArrayList r1 = r1.f33991a     // Catch: java.util.ConcurrentModificationException -> L17
            java.util.Iterator r1 = r1.iterator()     // Catch: java.util.ConcurrentModificationException -> L17
        L6:
            boolean r0 = r1.hasNext()     // Catch: java.util.ConcurrentModificationException -> L17
            if (r0 == 0) goto L16
            java.lang.Object r0 = r1.next()     // Catch: java.util.ConcurrentModificationException -> L17
            androidx.viewpager2.widget.ViewPager2$g r0 = (androidx.viewpager2.widget.ViewPager2.g) r0     // Catch: java.util.ConcurrentModificationException -> L17
            r0.a(r2)     // Catch: java.util.ConcurrentModificationException -> L17
            goto L6
        L16:
            return
        L17:
            r1 = move-exception
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Adding and removing callbacks during dispatch to callbacks is not supported"
            r2.<init>(r0, r1)
            throw r2
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void b(float r2, int r3, int r4) {
            r1 = this;
            java.util.ArrayList r1 = r1.f33991a     // Catch: java.util.ConcurrentModificationException -> L17
            java.util.Iterator r1 = r1.iterator()     // Catch: java.util.ConcurrentModificationException -> L17
        L6:
            boolean r0 = r1.hasNext()     // Catch: java.util.ConcurrentModificationException -> L17
            if (r0 == 0) goto L16
            java.lang.Object r0 = r1.next()     // Catch: java.util.ConcurrentModificationException -> L17
            androidx.viewpager2.widget.ViewPager2$g r0 = (androidx.viewpager2.widget.ViewPager2.g) r0     // Catch: java.util.ConcurrentModificationException -> L17
            r0.b(r2, r3, r4)     // Catch: java.util.ConcurrentModificationException -> L17
            goto L6
        L16:
            return
        L17:
            r1 = move-exception
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Adding and removing callbacks during dispatch to callbacks is not supported"
            r2.<init>(r3, r1)
            throw r2
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void c(int r2) {
            r1 = this;
            java.util.ArrayList r1 = r1.f33991a     // Catch: java.util.ConcurrentModificationException -> L17
            java.util.Iterator r1 = r1.iterator()     // Catch: java.util.ConcurrentModificationException -> L17
        L6:
            boolean r0 = r1.hasNext()     // Catch: java.util.ConcurrentModificationException -> L17
            if (r0 == 0) goto L16
            java.lang.Object r0 = r1.next()     // Catch: java.util.ConcurrentModificationException -> L17
            androidx.viewpager2.widget.ViewPager2$g r0 = (androidx.viewpager2.widget.ViewPager2.g) r0     // Catch: java.util.ConcurrentModificationException -> L17
            r0.c(r2)     // Catch: java.util.ConcurrentModificationException -> L17
            goto L6
        L16:
            return
        L17:
            r1 = move-exception
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Adding and removing callbacks during dispatch to callbacks is not supported"
            r2.<init>(r0, r1)
            throw r2
    }
}

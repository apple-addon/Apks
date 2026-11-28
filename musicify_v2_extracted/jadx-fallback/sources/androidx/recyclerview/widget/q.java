package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.p.c f33578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.p f33580c;

    public q(androidx.recyclerview.widget.p r1, androidx.recyclerview.widget.p.c r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f33580c = r1
            r0.f33578a = r2
            r0.f33579b = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            androidx.recyclerview.widget.p r0 = r6.f33580c
            androidx.recyclerview.widget.RecyclerView r1 = r0.f33548r
            if (r1 == 0) goto L4a
            boolean r1 = r1.f33159V
            if (r1 == 0) goto L4a
            androidx.recyclerview.widget.p$c r1 = r6.f33578a
            boolean r2 = r1.l
            if (r2 != 0) goto L4a
            androidx.recyclerview.widget.RecyclerView$D r1 = r1.f33570e
            int r2 = r1.b()
            r3 = -1
            if (r2 == r3) goto L4a
            androidx.recyclerview.widget.RecyclerView r2 = r0.f33548r
            androidx.recyclerview.widget.RecyclerView$k r2 = r2.getItemAnimator()
            if (r2 == 0) goto L27
            boolean r2 = r2.g()
            if (r2 != 0) goto L3a
        L27:
            java.util.ArrayList r2 = r0.f33546p
            int r3 = r2.size()
            r4 = 0
        L2e:
            if (r4 >= r3) goto L43
            java.lang.Object r5 = r2.get(r4)
            androidx.recyclerview.widget.p$f r5 = (androidx.recyclerview.widget.p.f) r5
            boolean r5 = r5.f33576x
            if (r5 != 0) goto L40
        L3a:
            androidx.recyclerview.widget.RecyclerView r0 = r0.f33548r
            r0.post(r6)
            return
        L40:
            int r4 = r4 + 1
            goto L2e
        L43:
            androidx.recyclerview.widget.p$d r0 = r0.f33543m
            int r6 = r6.f33579b
            r0.t(r1, r6)
        L4a:
            return
    }
}

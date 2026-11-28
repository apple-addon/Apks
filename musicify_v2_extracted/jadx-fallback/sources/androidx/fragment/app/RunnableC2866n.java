package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2866n implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f31101b;

    public /* synthetic */ RunnableC2866n(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f31100a = r2
            r0.f31101b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            java.lang.Object r0 = r3.f31101b
            int r3 = r3.f31100a
            switch(r3) {
                case 0: goto L31;
                default: goto L7;
            }
        L7:
            com.airbnb.epoxy.a r3 = com.airbnb.epoxy.EpoxyRecyclerView.f37379u1
            com.airbnb.epoxy.EpoxyRecyclerView r0 = (com.airbnb.epoxy.EpoxyRecyclerView) r0
            boolean r3 = r0.f37385q1
            if (r3 == 0) goto L30
            r3 = 0
            r0.f37385q1 = r3
            androidx.recyclerview.widget.RecyclerView$f r3 = r0.getAdapter()
            if (r3 == 0) goto L1f
            r1 = 0
            r2 = 1
            r0.G0(r1, r2)
            r0.f37382n1 = r3
        L1f:
            android.content.Context r3 = r0.getContext()
            boolean r3 = com.airbnb.epoxy.C3225b.a(r3)
            if (r3 == 0) goto L30
            androidx.recyclerview.widget.RecyclerView$t r3 = r0.getRecycledViewPool()
            r3.a()
        L30:
            return
        L31:
            androidx.fragment.app.o r0 = (androidx.fragment.app.ComponentCallbacksC2867o) r0
            androidx.fragment.app.ComponentCallbacksC2867o.c1(r0)
            return
    }
}

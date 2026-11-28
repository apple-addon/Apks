package p468x2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l f82802a;

        public a(p308oi.l r1) {
                r0 = this;
                r0.<init>()
                r0.f82802a = r1
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                oi.l r0 = r0.f82802a
                r0.invoke(r1)
                return
        }
    }

    public static final void a(android.view.View r1, p308oi.l<? super android.view.View, kotlin.Unit> r2) {
            boolean r0 = r1.isLaidOut()
            if (r0 == 0) goto L10
            boolean r0 = r1.isLayoutRequested()
            if (r0 != 0) goto L10
            r2.invoke(r1)
            return
        L10:
            x2.N$a r0 = new x2.N$a
            r0.<init>(r2)
            r1.addOnLayoutChangeListener(r0)
            return
    }
}

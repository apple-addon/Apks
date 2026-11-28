package A5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements android.view.View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.widget.FrameLayout f299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A5.i f300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A5.b f301c;

    public a(A5.b r1, android.widget.FrameLayout r2, A5.i r3) {
            r0 = this;
            r0.<init>()
            r0.f301c = r1
            r0.f299a = r2
            r0.f300b = r3
            return
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            r0 = this;
            android.widget.FrameLayout r1 = r0.f299a
            android.view.ViewParent r2 = r1.getParent()
            if (r2 == 0) goto L12
            r1.removeOnLayoutChangeListener(r0)
            A5.b r1 = r0.f301c
            A5.i r0 = r0.f300b
            r1.B(r0)
        L12:
            return
    }
}

package p344qf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements android.view.ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.floatingactionbutton.e f74325a;

    public e(com.google.android.material.floatingactionbutton.e r1) {
            r0 = this;
            r0.<init>()
            r0.f74325a = r1
            return
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
            r2 = this;
            com.google.android.material.floatingactionbutton.e r2 = r2.f74325a
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = r2.f54845v
            float r0 = r0.getRotation()
            float r1 = r2.f54838o
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 == 0) goto L13
            r2.f54838o = r0
            r2.p()
        L13:
            r2 = 1
            return r2
    }
}

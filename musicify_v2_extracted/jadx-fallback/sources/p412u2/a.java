package p412u2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements android.view.ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p412u2.e f76397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.View f76398b;

    public a(p412u2.e r1, android.view.View r2) {
            r0 = this;
            r0.<init>()
            r0.f76397a = r1
            r0.f76398b = r2
            return
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
            r2 = this;
            u2.e r0 = r2.f76397a
            u2.f r1 = r0.f76406b
            boolean r1 = r1.b()
            if (r1 == 0) goto Lc
            r2 = 0
            return r2
        Lc:
            android.view.View r1 = r2.f76398b
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            r1.removeOnPreDrawListener(r2)
            r0.getClass()
            r2 = 1
            return r2
    }
}

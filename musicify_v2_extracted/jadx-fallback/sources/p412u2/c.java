package p412u2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements android.view.ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p412u2.d f76401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.View f76402b;

    public c(p412u2.d r1, android.view.View r2) {
            r0 = this;
            r0.<init>()
            r0.f76401a = r1
            r0.f76402b = r2
            return
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
            r1 = this;
            u2.d r0 = r1.f76401a
            u2.f r0 = r0.f76406b
            boolean r0 = r0.b()
            if (r0 == 0) goto Lc
            r1 = 0
            return r1
        Lc:
            android.view.View r0 = r1.f76402b
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            r0.removeOnPreDrawListener(r1)
            r1 = 1
            return r1
    }
}

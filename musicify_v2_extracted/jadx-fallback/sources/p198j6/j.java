package p198j6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements android.view.ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f60230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p198j6.k<android.view.View> f60231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.view.ViewTreeObserver f60232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f60233d;

    public j(p198j6.k r1, android.view.ViewTreeObserver r2, Nj.C1709l r3) {
            r0 = this;
            r0.<init>()
            r0.f60231b = r1
            r0.f60232c = r2
            r0.f60233d = r3
            return
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
            r4 = this;
            j6.k<android.view.View> r0 = r4.f60231b
            j6.g r1 = r0.getSize()
            r2 = 1
            if (r1 == 0) goto L19
            android.view.ViewTreeObserver r3 = r4.f60232c
            r0.p(r3, r4)
            boolean r0 = r4.f60230a
            if (r0 != 0) goto L19
            r4.f60230a = r2
            Nj.l r4 = r4.f60233d
            r4.resumeWith(r1)
        L19:
            return r2
    }
}

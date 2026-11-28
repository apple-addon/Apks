package p268mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class E implements Nj.InterfaceC1688a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.view.ViewTreeObserver f65478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.View f65479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p268mh.D f65480c;

    public /* synthetic */ E(android.view.ViewTreeObserver r1, android.view.View r2, p268mh.D r3) {
            r0 = this;
            r0.<init>()
            r0.f65478a = r1
            r0.f65479b = r2
            r0.f65480c = r3
            return
    }

    @Override // Nj.InterfaceC1688a0
    public final void dispose() {
            r2 = this;
            android.view.ViewTreeObserver r0 = r2.f65478a
            boolean r1 = r0.isAlive()
            if (r1 == 0) goto L9
            goto La
        L9:
            r0 = 0
        La:
            if (r0 != 0) goto L12
            android.view.View r0 = r2.f65479b
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
        L12:
            mh.D r2 = r2.f65480c
            r0.removeOnPreDrawListener(r2)
            return
    }
}

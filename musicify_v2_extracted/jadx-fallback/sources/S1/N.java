package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19027b;

    public /* synthetic */ N(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f19026a = r2
            r0.f19027b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            int r0 = r1.f19026a
            switch(r0) {
                case 0: goto L17;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f19027b
            com.apple.android.music.social.lightidentity.a r1 = (com.apple.android.music.social.lightidentity.a) r1
            boolean r0 = r1.isAdded()
            if (r0 == 0) goto L16
            r1.h1()
            r0 = 0
            r1.showLoader(r0)
        L16:
            return
        L17:
            java.lang.Object r1 = r1.f19027b
            oi.a r1 = (p308oi.a) r1
            r1.invoke()
            return
    }
}

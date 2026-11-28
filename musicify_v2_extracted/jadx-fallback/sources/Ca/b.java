package Ca;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2106b;

    public /* synthetic */ b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2105a = r2
            r0.f2106b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            int r0 = r1.f2105a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f2106b
            com.apple.android.music.common.S0 r1 = (com.apple.android.music.common.S0) r1
            r1.h(r2)
            return
        Ld:
            r2 = 0
            java.lang.Object r1 = r1.f2106b
            com.apple.android.music.sdk.ApproveAccessFragment r1 = (com.apple.android.music.sdk.ApproveAccessFragment) r1
            r1.d1(r2)
            return
    }
}

package Qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15832b;

    public /* synthetic */ d(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f15831a = r2
            r0.f15832b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            java.lang.Object r0 = r1.f15832b
            int r1 = r1.f15831a
            switch(r1) {
                case 0: goto L10;
                default: goto L7;
            }
        L7:
            int r1 = com.apple.android.music.search.fragments.viewpager.C4063b.f48984n0
            r1 = 0
            com.apple.android.music.search.fragments.viewpager.b r0 = (com.apple.android.music.search.fragments.viewpager.C4063b) r0
            r0.onPageContentReady(r1)
            return
        L10:
            Qg.f r0 = (Qg.f) r0
            r0.a()
            return
    }
}

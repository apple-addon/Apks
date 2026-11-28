package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p4 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f18060b;

    public /* synthetic */ p4() {
            r1 = this;
            r0 = 0
            r1.f18059a = r0
            r1.<init>()
            return
    }

    public p4(com.apple.android.music.settings.fragment.e r2) {
            r1 = this;
            r0 = 1
            r1.f18059a = r0
            r1.<init>()
            r1.f18060b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            int r0 = r1.f18059a
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f18060b
            com.apple.android.music.settings.fragment.e r1 = (com.apple.android.music.settings.fragment.e) r1
            android.content.Context r1 = r1.getContext()
            android.content.Context r1 = r1.getApplicationContext()
            p379s8.j.a(r1)
            return
        L15:
            java.lang.Object r1 = r1.f18060b
            Re.I1 r1 = (Re.I1) r1
            r1.F()
            return
    }
}

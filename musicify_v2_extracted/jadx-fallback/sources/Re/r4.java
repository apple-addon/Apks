package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r4 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f18093b;

    public /* synthetic */ r4() {
            r1 = this;
            r0 = 0
            r1.f18092a = r0
            r1.<init>()
            return
    }

    public r4(com.apple.android.music.settings.fragment.e r2) {
            r1 = this;
            r0 = 1
            r1.f18092a = r0
            r1.<init>()
            r1.f18093b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f18092a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f18093b
            com.apple.android.music.settings.fragment.e r2 = (com.apple.android.music.settings.fragment.e) r2
            Ja.a r2 = r2.f49184f
            r2.g()
            return
        Lf:
            java.lang.Object r2 = r2.f18093b
            Re.q4 r2 = (Re.q4) r2
            Re.R0 r2 = r2.f18074a
            Re.z2 r2 = r2.r()
            Re.S<java.lang.Long> r0 = Re.I.f17302D
            r1 = 0
            java.lang.Object r0 = r0.a(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.p(r0)
            return
    }
}

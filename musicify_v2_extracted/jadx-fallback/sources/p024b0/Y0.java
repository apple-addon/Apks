package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34440b;

    public /* synthetic */ Y0(p024b0.InterfaceC3024m1 r2) {
            r1 = this;
            r0 = 0
            r1.f34439a = r0
            r1.<init>()
            r1.f34440b = r2
            return
    }

    public /* synthetic */ Y0(com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c r1, int r2) {
            r0 = this;
            r2 = 1
            r0.f34439a = r2
            r0.<init>()
            r0.f34440b = r1
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f34439a
            switch(r0) {
                case 0: goto L1b;
                default: goto L5;
            }
        L5:
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r1 = r1.f34440b
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$c r1 = (com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c) r1
            p221k8.C5196i1.a(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1b:
            i1.x r2 = (p173i1.x) r2
            U0.c r3 = (U0.c) r3
            long r2 = r3.f21743a
            java.lang.Object r1 = r1.f34440b
            b0.m1 r1 = (p024b0.InterfaceC3024m1) r1
            r1.e(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}

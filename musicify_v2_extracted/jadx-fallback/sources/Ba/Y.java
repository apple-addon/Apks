package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Y implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1065d;

    public /* synthetic */ Y(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f1062a = r2
            r0.f1064c = r3
            r0.f1065d = r4
            r0.f1063b = r1
            r0.<init>()
            return
    }

    public /* synthetic */ Y(Ba.j0 r1, U.L r2, int r3, int r4) {
            r0 = this;
            r4 = 0
            r0.f1062a = r4
            r0.<init>()
            r0.f1064c = r1
            r0.f1065d = r2
            r0.f1063b = r3
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            java.lang.Object r0 = r3.f1065d
            java.lang.Object r1 = r3.f1064c
            int r2 = r3.f1063b
            int r3 = r3.f1062a
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            switch(r3) {
                case 0: goto L37;
                case 1: goto L22;
                default: goto Lf;
            }
        Lf:
            r5.intValue()
            r3 = r2 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            w0.F0 r1 = (p446w0.F0) r1
            x0.M r0 = (p466x0.M) r0
            p446w0.U0.g(r1, r0, r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L22:
            r5.intValue()
            int r3 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            r3 = r2 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r1 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r1
            Sa.x r0 = (Sa.C2149x) r0
            r1.s1(r0, r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L37:
            r5.getClass()
            r3 = 385(0x181, float:5.4E-43)
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            U.L r0 = (U.L) r0
            Ba.j0 r1 = (Ba.j0) r1
            r1.f(r2, r3, r0, r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}

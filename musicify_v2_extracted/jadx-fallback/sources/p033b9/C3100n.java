package p033b9;

/* JADX INFO: renamed from: b9.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3100n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f35546b;

    public /* synthetic */ C3100n(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f35545a = r2
            r0.f35546b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            z0.t0 r0 = r2.f35546b
            java.lang.String r1 = "it"
            int r2 = r2.f35545a
            java.lang.String r3 = (java.lang.String) r3
            switch(r2) {
                case 0: goto L14;
                default: goto Lb;
            }
        Lb:
            kotlin.jvm.internal.l.g(r3, r1)
            r0.setValue(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L14:
            kotlin.jvm.internal.l.g(r3, r1)
            int r2 = com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment.f43335e
            r0.setValue(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}

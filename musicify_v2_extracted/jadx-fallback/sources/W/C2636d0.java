package W;

/* JADX INFO: renamed from: W.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2636d0 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24489b;

    public /* synthetic */ C2636d0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f24488a = r2
            r0.f24489b = r1
            r0.<init>()
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r1 = this;
            int r0 = r1.f24488a
            switch(r0) {
                case 0: goto L12;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f24489b
            w0.p2 r1 = (p446w0.DialogC6473p2) r1
            r1.dismiss()
            w0.o2 r1 = r1.f79593h
            r1.d()
            return
        L12:
            java.lang.Object r1 = r1.f24489b
            W.b0 r1 = (W.C2632b0) r1
            r0 = 1
            r1.f24473f = r0
            return
    }
}

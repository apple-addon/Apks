package I0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6954c;

    public /* synthetic */ c(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f6952a = r2
            r0.f6953b = r1
            r0.f6954c = r3
            r0.<init>()
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r1 = this;
            int r0 = r1.f6952a
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r1.f6953b
            androidx.lifecycle.C r0 = (androidx.lifecycle.C) r0
            androidx.lifecycle.u r0 = r0.getLifecycle()
            java.lang.Object r1 = r1.f6954c
            k8.g1 r1 = (p221k8.C5190g1) r1
            r0.d(r1)
            return
        L15:
            java.lang.Object r0 = r1.f6954c
            I0.b r0 = (I0.b) r0
            java.lang.Object r1 = r1.f6953b
            androidx.lifecycle.H r1 = (androidx.lifecycle.H) r1
            r1.removeObserver(r0)
            return
    }
}

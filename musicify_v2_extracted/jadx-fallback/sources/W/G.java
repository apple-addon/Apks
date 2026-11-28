package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24401b;

    public /* synthetic */ G(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f24400a = r2
            r0.f24401b = r1
            r0.<init>()
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r1 = this;
            int r0 = r1.f24400a
            switch(r0) {
                case 0: goto L1f;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f24401b
            f.a r1 = (p110f.a) r1
            h.h r1 = r1.f57439a
            if (r1 == 0) goto L13
            r1.b()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            goto L14
        L13:
            r1 = 0
        L14:
            if (r1 == 0) goto L17
            return
        L17:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Launcher has not been initialized"
            r1.<init>(r0)
            throw r1
        L1f:
            java.lang.Object r1 = r1.f24401b
            W.H$a r1 = (W.H.a) r1
            r0 = 0
            r1.f24408d = r0
            return
    }
}

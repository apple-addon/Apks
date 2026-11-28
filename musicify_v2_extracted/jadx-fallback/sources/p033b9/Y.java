package p033b9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f35460c;

    public /* synthetic */ Y(java.lang.Object r1, p308oi.a r2, int r3) {
            r0 = this;
            r0.f35458a = r3
            r0.f35459b = r1
            r0.f35460c = r2
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            oi.a r0 = r2.f35460c
            java.lang.Object r1 = r2.f35459b
            int r2 = r2.f35458a
            switch(r2) {
                case 0: goto L1c;
                default: goto L9;
            }
        L9:
            z0.w0 r1 = (p506z0.C7006w0) r1
            H0.a r2 = r1.f86201a
            int r2 = r2.get()
            if (r2 == 0) goto L14
            goto L19
        L14:
            I.q0 r0 = (I.C1260q0) r0
            r0.invoke()
        L19:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1c:
            int r2 = p033b9.Z.f35461c
            b9.Z r1 = (p033b9.Z) r1
            r1.dismissAlertDialog()
            r0.invoke()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}

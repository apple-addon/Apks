package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class P1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.I1 f17555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ android.os.Bundle f17556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f17557c;

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            Re.I1 r0 = r5.f17555a
            Re.R0 r1 = r0.f18141a
            Re.b0 r1 = r1.o()
            java.lang.String r1 = r1.q()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L1b
            r1 = 0
            android.os.Bundle r2 = r5.f17556b
            long r3 = r5.f17557c
            r0.v(r2, r1, r3)
            return
        L1b:
            Re.m0 r5 = r0.j()
            java.lang.String r0 = "Using developer consent only; google app id found"
            Re.o0 r5 = r5.l
            r5.b(r0)
            return
    }
}

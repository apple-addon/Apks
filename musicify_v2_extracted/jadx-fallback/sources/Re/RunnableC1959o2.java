package Re;

/* JADX INFO: renamed from: Re.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1959o2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18038c;

    public RunnableC1959o2(Re.I1 r2, java.lang.Boolean r3) {
            r1 = this;
            r0 = 0
            r1.f18036a = r0
            r1.<init>()
            r1.f18037b = r3
            r1.f18038c = r2
            return
    }

    public /* synthetic */ RunnableC1959o2(p038be.P r2, p146ge.C4994c r3) {
            r1 = this;
            r0 = 1
            r1.f18036a = r0
            r1.<init>()
            r1.f18037b = r2
            r1.f18038c = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            int r0 = r5.f18036a
            switch(r0) {
                case 0: goto L47;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r5.f18037b
            be.P r0 = (p038be.P) r0
            be.Q r0 = r0.f35929f
            r0.getClass()
            java.lang.Object r5 = r5.f18038c
            ge.c r5 = (p146ge.C4994c) r5
            java.lang.String r5 = r5.f58773a
            java.lang.String r1 = r0.f35948v
            boolean r1 = p146ge.C4992a.d(r5, r1)
            r2 = 0
            if (r1 != 0) goto L21
            r0.f35948v = r5
            r5 = 1
            goto L22
        L21:
            r5 = r2
        L22:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r5)
            boolean r3 = r0.f35941o
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r3}
            java.lang.String r3 = "hasChanged=%b, mFirstApplicationStatusUpdate=%b"
            ge.b r4 = p038be.Q.f35930H
            r4.a(r3, r1)
            ce.W r1 = r0.f35936E
            if (r1 == 0) goto L44
            if (r5 != 0) goto L41
            boolean r5 = r0.f35941o
            if (r5 == 0) goto L44
        L41:
            r1.onApplicationStatusChanged()
        L44:
            r0.f35941o = r2
            return
        L47:
            r0 = 1
            java.lang.Object r1 = r5.f18038c
            Re.I1 r1 = (Re.I1) r1
            java.lang.Object r5 = r5.f18037b
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r1.x(r5, r0)
            return
    }
}

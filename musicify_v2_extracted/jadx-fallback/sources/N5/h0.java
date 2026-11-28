package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f13044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13047e;

    public /* synthetic */ h0(androidx.work.c r2, boolean r3, java.lang.String r4, N5.j0 r5) {
            r1 = this;
            r0 = 0
            r1.f13043a = r0
            r1.<init>()
            r1.f13045c = r2
            r1.f13044b = r3
            r1.f13046d = r4
            r1.f13047e = r5
            return
    }

    public /* synthetic */ h0(boolean r2, p308oi.a r3, p308oi.a r4, p308oi.l r5) {
            r1 = this;
            r0 = 1
            r1.f13043a = r0
            r1.<init>()
            r1.f13044b = r2
            r1.f13045c = r3
            r1.f13046d = r4
            r1.f13047e = r5
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            int r0 = r7.f13043a
            switch(r0) {
                case 0: goto L1f;
                default: goto L5;
            }
        L5:
            r5 = r8
            w0.o4 r5 = (p446w0.EnumC6468o4) r5
            w0.n4 r1 = new w0.n4
            java.lang.Object r8 = r7.f13046d
            r4 = r8
            oi.a r4 = (p308oi.a) r4
            java.lang.Object r8 = r7.f13047e
            r6 = r8
            oi.l r6 = (p308oi.l) r6
            boolean r2 = r7.f13044b
            java.lang.Object r7 = r7.f13045c
            r3 = r7
            oi.a r3 = (p308oi.a) r3
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        L1f:
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            boolean r0 = r8 instanceof N5.d0
            if (r0 == 0) goto L30
            N5.d0 r8 = (N5.d0) r8
            int r8 = r8.f13026a
            java.lang.Object r0 = r7.f13045c
            androidx.work.c r0 = (androidx.work.c) r0
            r0.stop(r8)
        L30:
            boolean r8 = r7.f13044b
            if (r8 == 0) goto L4e
            java.lang.Object r8 = r7.f13046d
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L4e
            java.lang.Object r7 = r7.f13047e
            N5.j0 r7 = (N5.j0) r7
            androidx.work.a r0 = r7.f13056f
            M5.c r0 = r0.f34061m
            U5.z r7 = r7.f13051a
            int r7 = r7.hashCode()
            r0.getClass()
            p415u5.a.c(r7, r8)
        L4e:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}

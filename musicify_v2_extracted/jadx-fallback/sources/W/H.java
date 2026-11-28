package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L0.f f24402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F7.C1127f f24403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.K<java.lang.Object, W.H.a> f24404c;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f24405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Object f24406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f24407c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public H0.h f24408d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ W.H f24409e;

        public a(W.H r1, int r2, java.lang.Object r3, java.lang.Object r4) {
                r0 = this;
                r0.<init>()
                r0.f24409e = r1
                r0.f24405a = r3
                r0.f24406b = r4
                r0.f24407c = r2
                return
        }
    }

    public H(L0.f r1, F7.C1127f r2) {
            r0 = this;
            r0.<init>()
            r0.f24402a = r1
            r0.f24403b = r2
            F.K r1 = F.W.b()
            r0.f24404c = r1
            return
    }

    public final p308oi.p a(java.lang.Object r6, int r7, java.lang.Object r8) {
            r5 = this;
            F.K<java.lang.Object, W.H$a> r0 = r5.f24404c
            java.lang.Object r1 = r0.d(r6)
            W.H$a r1 = (W.H.a) r1
            r2 = 1
            r3 = 818252804(0x30c58c04, float:1.4373431E-9)
            if (r1 == 0) goto L2e
            int r4 = r1.f24407c
            if (r4 != r7) goto L2e
            java.lang.Object r4 = r1.f24406b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r8)
            if (r4 == 0) goto L2e
            H0.h r5 = r1.f24408d
            if (r5 != 0) goto L2d
            W.F r5 = new W.F
            W.H r6 = r1.f24409e
            r5.<init>(r6, r1)
            H0.h r6 = new H0.h
            r6.<init>(r3, r5, r2)
            r1.f24408d = r6
            return r6
        L2d:
            return r5
        L2e:
            W.H$a r1 = new W.H$a
            r1.<init>(r5, r7, r6, r8)
            r0.m(r6, r1)
            H0.h r6 = r1.f24408d
            if (r6 != 0) goto L47
            W.F r6 = new W.F
            r6.<init>(r5, r1)
            H0.h r5 = new H0.h
            r5.<init>(r3, r6, r2)
            r1.f24408d = r5
            return r5
        L47:
            return r6
    }

    public final java.lang.Object b(java.lang.Object r2) {
            r1 = this;
            if (r2 != 0) goto L3
            goto L24
        L3:
            F.K<java.lang.Object, W.H$a> r0 = r1.f24404c
            java.lang.Object r0 = r0.d(r2)
            W.H$a r0 = (W.H.a) r0
            if (r0 == 0) goto L10
            java.lang.Object r1 = r0.f24406b
            return r1
        L10:
            F7.f r1 = r1.f24403b
            java.lang.Object r1 = r1.invoke()
            W.L r1 = (W.L) r1
            int r2 = r1.b(r2)
            r0 = -1
            if (r2 == r0) goto L24
            java.lang.Object r1 = r1.d(r2)
            return r1
        L24:
            r1 = 0
            return r1
    }
}

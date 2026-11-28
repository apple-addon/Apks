package N0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f12648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f12649c;

    public /* synthetic */ g(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f12647a = r2
            r0.f12648b = r1
            r0.f12649c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r11 = this;
            r0 = 0
            java.lang.Object r1 = r11.f12649c
            java.lang.Object r2 = r11.f12648b
            int r11 = r11.f12647a
            switch(r11) {
                case 0: goto L20;
                case 1: goto L13;
                default: goto La;
            }
        La:
            androidx.lifecycle.C r2 = (androidx.lifecycle.C) r2
            com.apple.android.music.listennow.ListenNowEpoxyController r1 = (com.apple.android.music.listennow.ListenNowEpoxyController) r1
            oi.p r11 = com.apple.android.music.listennow.ListenNowEpoxyController.p(r2, r1)
            return r11
        L13:
            d1.a r2 = (p069d1.a) r2
            r2.a(r0)
            oi.a r1 = (p308oi.a) r1
            r1.invoke()
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L20:
            N0.h r2 = (N0.h) r2
            z0.q r11 = r2.f12651a
            z0.l1 r2 = r11.f86144c
            z0.k1 r3 = r2.f()
            r4 = r0
        L2b:
            int r5 = r2.f86068b     // Catch: java.lang.Throwable -> L56
            r6 = 0
            if (r4 >= r5) goto L9b
            boolean r5 = r3.l(r4)     // Catch: java.lang.Throwable -> L56
            if (r5 == 0) goto L59
            java.lang.Object r5 = r3.n(r4)     // Catch: java.lang.Throwable -> L56
            if (r5 == r1) goto L4c
            boolean r7 = r5 instanceof p506z0.C6964d1     // Catch: java.lang.Throwable -> L56
            if (r7 == 0) goto L43
            z0.d1 r5 = (p506z0.C6964d1) r5     // Catch: java.lang.Throwable -> L56
            goto L44
        L43:
            r5 = r6
        L44:
            if (r5 == 0) goto L49
            z0.c1 r5 = r5.f86007a     // Catch: java.lang.Throwable -> L56
            goto L4a
        L49:
            r5 = r6
        L4a:
            if (r5 != r1) goto L59
        L4c:
            N0.o r0 = new N0.o     // Catch: java.lang.Throwable -> L56
            r0.<init>(r4, r6)     // Catch: java.lang.Throwable -> L56
            r3.c()
            r6 = r0
            goto L9e
        L56:
            r11 = move-exception
            goto Lc7
        L59:
            int[] r5 = r3.f86050b     // Catch: java.lang.Throwable -> L56
            int r7 = p506z0.n1.c(r4, r5)     // Catch: java.lang.Throwable -> L56
            int r8 = r4 + 1
            int r9 = r3.f86051c     // Catch: java.lang.Throwable -> L56
            if (r8 >= r9) goto L6c
            int r9 = r8 * 5
            int r9 = r9 + 4
            r5 = r5[r9]     // Catch: java.lang.Throwable -> L56
            goto L6e
        L6c:
            int r5 = r3.f86053e     // Catch: java.lang.Throwable -> L56
        L6e:
            int r5 = r5 - r7
            r7 = r0
        L70:
            if (r7 >= r5) goto L99
            java.lang.Object r9 = r3.h(r4, r7)     // Catch: java.lang.Throwable -> L56
            if (r9 == r1) goto L8c
            boolean r10 = r9 instanceof p506z0.C6964d1     // Catch: java.lang.Throwable -> L56
            if (r10 == 0) goto L7f
            z0.d1 r9 = (p506z0.C6964d1) r9     // Catch: java.lang.Throwable -> L56
            goto L80
        L7f:
            r9 = r6
        L80:
            if (r9 == 0) goto L85
            z0.c1 r9 = r9.f86007a     // Catch: java.lang.Throwable -> L56
            goto L86
        L85:
            r9 = r6
        L86:
            if (r9 != r1) goto L89
            goto L8c
        L89:
            int r7 = r7 + 1
            goto L70
        L8c:
            N0.o r6 = new N0.o     // Catch: java.lang.Throwable -> L56
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L56
            r6.<init>(r4, r0)     // Catch: java.lang.Throwable -> L56
        L95:
            r3.c()
            goto L9e
        L99:
            r4 = r8
            goto L2b
        L9b:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L56
            goto L95
        L9e:
            if (r6 == 0) goto Lbf
            int r0 = r6.f12657a
            java.lang.Integer r1 = r6.f12658b
            z0.k1 r2 = r2.f()
            java.util.ArrayList r0 = N0.c.c(r2, r0, r1)     // Catch: java.lang.Throwable -> Lba
            r2.c()
            java.util.List r11 = r11.l0()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r11 = p042bi.v.u0(r11, r0)
            goto Lc1
        Lba:
            r11 = move-exception
            r2.c()
            throw r11
        Lbf:
            bi.x r11 = p042bi.x.f36258a
        Lc1:
            N0.a r0 = new N0.a
            r0.<init>(r11)
            return r0
        Lc7:
            r3.c()
            throw r11
    }
}

package Ck;

/* JADX INFO: renamed from: Ck.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1019d implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f2305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2309f;

    public /* synthetic */ C1019d(Nj.G r2, Q.k r3, p308oi.a r4, p506z0.InterfaceC7000t0 r5, p506z0.InterfaceC7000t0 r6) {
            r1 = this;
            r0 = 0
            r1.f2304a = r0
            r1.<init>()
            r1.f2306c = r4
            r1.f2305b = r5
            r1.f2307d = r6
            r1.f2308e = r2
            r1.f2309f = r3
            return
    }

    public /* synthetic */ C1019d(Rb.q r2, android.view.Surface r3, com.apple.android.music.figarometrics.events.ComponentRenderEvent r4, p308oi.l r5, p506z0.InterfaceC7000t0 r6) {
            r1 = this;
            r0 = 1
            r1.f2304a = r0
            r1.<init>()
            r1.f2306c = r2
            r1.f2307d = r3
            r1.f2308e = r4
            r1.f2309f = r5
            r1.f2305b = r6
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            java.lang.Object r0 = r11.f2309f
            java.lang.Object r1 = r11.f2308e
            java.lang.Object r2 = r11.f2307d
            java.lang.Object r3 = r11.f2306c
            int r4 = r11.f2304a
            switch(r4) {
                case 0: goto L39;
                default: goto Ld;
            }
        Ld:
            android.view.Surface r12 = (android.view.Surface) r12
            r12 = 0
            z0.t0 r11 = r11.f2305b
            r11.setValue(r12)
            Rb.q r3 = (Rb.q) r3
            android.view.Surface r2 = (android.view.Surface) r2
            r3.e(r2)
            r3.f()
            com.apple.android.music.metrics.b r11 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.ComponentRenderEvent r1 = (com.apple.android.music.figarometrics.events.ComponentRenderEvent) r1
            r1.collectData()
            com.apple.android.music.metrics.f r11 = com.apple.android.music.metrics.f.f()
            r11.d(r1)
            oi.l r0 = (p308oi.l) r0
            if (r0 == 0) goto L36
            Sb.P1 r11 = Sb.P1.Pause
            r0.invoke(r11)
        L36:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L39:
            z0.S r12 = (p506z0.S) r12
            java.lang.String r4 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r12, r4)
            Ck.j r5 = new Ck.j
            r8 = r3
            oi.a r8 = (p308oi.a) r8
            r6 = r1
            Nj.G r6 = (Nj.G) r6
            r7 = r0
            Q.k r7 = (Q.k) r7
            z0.t0 r9 = r11.f2305b
            r10 = r2
            z0.t0 r10 = (p506z0.InterfaceC7000t0) r10
            r5.<init>(r6, r7, r8, r9, r10)
            return r5
    }
}

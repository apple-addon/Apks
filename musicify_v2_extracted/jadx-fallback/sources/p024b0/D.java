package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34188c;

    public /* synthetic */ D(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f34186a = r2
            r0.f34187b = r1
            r0.f34188c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            int r0 = r5.f34186a
            switch(r0) {
                case 0: goto L35;
                case 1: goto L27;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r5.f34187b
            z0.D1 r0 = (p506z0.D1) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Object r5 = r5.f34188c
            z0.D1 r5 = (p506z0.D1) r5
            java.lang.Object r5 = r5.getValue()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            float r5 = r5 * r0
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            return r5
        L27:
            java.lang.Object r0 = r5.f34187b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r5 = r5.f34188c
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            r0.invoke(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L35:
            java.lang.Object r0 = r5.f34187b
            E1.L r0 = (E1.L) r0
            java.lang.Object r5 = r5.f34188c
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            java.lang.Object r1 = r5.getValue()
            E1.L r1 = (E1.L) r1
            long r1 = r1.f3072b
            long r3 = r0.f3072b
            boolean r1 = p507z1.W.c(r3, r1)
            if (r1 == 0) goto L5d
            java.lang.Object r1 = r5.getValue()
            E1.L r1 = (E1.L) r1
            z1.W r1 = r1.f3073c
            z1.W r2 = r0.f3073c
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 != 0) goto L60
        L5d:
            r5.setValue(r0)
        L60:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}

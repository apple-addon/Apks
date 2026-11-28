package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f36900b;

    public /* synthetic */ a1(int r1, p308oi.a r2) {
            r0 = this;
            r0.f36899a = r1
            r0.f36900b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f36899a
            switch(r0) {
                case 0: goto L1e;
                case 1: goto Lf;
                default: goto L5;
            }
        L5:
            oi.a r1 = r1.f36900b
            if (r1 == 0) goto Lc
            r1.invoke()
        Lc:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        Lf:
            oi.a r1 = r1.f36900b
            java.lang.Object r1 = r1.invoke()
            t7.b r1 = (p397t7.b) r1
            float r1 = r1.f76113d
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            return r1
        L1e:
            oi.a r1 = r1.f36900b
            r1.invoke()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}

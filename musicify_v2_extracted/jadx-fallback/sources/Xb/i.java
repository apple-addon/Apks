package Xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f26249b;

    public /* synthetic */ i(int r1, p308oi.a r2) {
            r0 = this;
            r0.f26248a = r1
            r0.f26249b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f26248a
            switch(r0) {
                case 0: goto L17;
                default: goto L5;
            }
        L5:
            z0.S r2 = (p506z0.S) r2
            java.lang.String r0 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r2, r0)
            oi.a r1 = r1.f26249b
            r1.invoke()
            la.n1$b r1 = new la.n1$b
            r1.<init>()
            return r1
        L17:
            b0.R0 r2 = (p024b0.R0) r2
            java.lang.String r0 = "$this$KeyboardActions"
            kotlin.jvm.internal.l.g(r2, r0)
            oi.a r1 = r1.f26249b
            r1.invoke()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}

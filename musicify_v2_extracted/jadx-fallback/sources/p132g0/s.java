package p132g0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f58443b;

    public /* synthetic */ s(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f58442a = r2
            r0.f58443b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f58442a
            switch(r0) {
                case 0: goto L23;
                case 1: goto L1a;
                default: goto L5;
            }
        L5:
            z0.t0 r1 = r1.f58443b
            java.lang.Object r1 = r1.getValue()
            oi.l r1 = (p308oi.l) r1
            r0 = 2131364295(0x7f0a09c7, float:1.8348423E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.invoke(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1a:
            z0.t0 r1 = r1.f58443b
            java.lang.Object r1 = r1.getValue()
            m1.A r1 = (p252m1.A) r1
            return r1
        L23:
            z0.t0 r1 = r1.f58443b
            java.lang.Object r1 = r1.getValue()
            m1.A r1 = (p252m1.A) r1
            if (r1 == 0) goto L2e
            return r1
        L2e:
            java.lang.String r1 = "Required value was null."
            R.d.d(r1)
            ai.h r1 = new ai.h
            r1.<init>()
            throw r1
    }
}

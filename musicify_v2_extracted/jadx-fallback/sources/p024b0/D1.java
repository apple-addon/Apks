package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f34191b;

    public /* synthetic */ D1(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f34190a = r2
            r0.f34191b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            z0.t0 r0 = r1.f34191b
            int r1 = r1.f34190a
            switch(r1) {
                case 0: goto L1e;
                default: goto L7;
            }
        L7:
            java.util.Date r2 = (java.util.Date) r2
            int r1 = com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment.f43318e
            java.lang.String r1 = "picked"
            kotlin.jvm.internal.l.g(r2, r1)
            long r1 = r2.getTime()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.setValue(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1e:
            U0.c r2 = (U0.c) r2
            java.lang.Object r1 = r0.getValue()
            oi.l r1 = (p308oi.l) r1
            r1.invoke(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}

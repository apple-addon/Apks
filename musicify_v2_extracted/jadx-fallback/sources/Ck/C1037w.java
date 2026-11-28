package Ck;

/* JADX INFO: renamed from: Ck.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1037w implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f2430b;

    public /* synthetic */ C1037w(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f2429a = r2
            r0.f2430b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f2429a
            switch(r0) {
                case 0: goto L1c;
                case 1: goto L12;
                default: goto L5;
            }
        L5:
            z0.t0 r2 = r2.f2430b
            java.lang.Object r2 = r2.getValue()
            Ta.a r2 = (Ta.C2376a) r2
            java.lang.Enum r2 = r2.f21256a
            Ta.e r2 = (Ta.EnumC2380e) r2
            return r2
        L12:
            Sb.T4 r0 = Sb.T4.NONE
            z0.t0 r2 = r2.f2430b
            r2.setValue(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1c:
            z0.t0 r2 = r2.f2430b
            java.lang.Object r2 = r2.getValue()
            U0.c r2 = (U0.c) r2
            long r0 = r2.f21743a
            U0.c r2 = new U0.c
            r2.<init>(r0)
            return r2
    }
}

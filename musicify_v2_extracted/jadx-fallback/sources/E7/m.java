package E7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f3235b;

    public /* synthetic */ m(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3234a = r2
            r0.f3235b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f3234a
            switch(r0) {
                case 0: goto L10;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f3235b
            yi.U r1 = (p503yi.U) r1
            java.lang.Class<?> r1 = r1.f85677b
            Ji.f r1 = Ji.f.a.a(r1)
            return r1
        L10:
            D7.c r0 = new D7.c
            java.lang.Object r1 = r1.f3235b
            java.util.List r1 = (java.util.List) r1
            r0.<init>(r1)
            return r0
    }
}

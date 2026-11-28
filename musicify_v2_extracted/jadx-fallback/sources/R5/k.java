package R5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends R5.c<java.lang.Boolean> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16943b;

    public k(S5.i<java.lang.Boolean> r2) {
            r1 = this;
            java.lang.String r0 = "tracker"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            r2 = 9
            r1.f16943b = r2
            return
    }

    @Override // R5.f
    public final boolean a(U5.z r1) {
            r0 = this;
            java.lang.String r0 = "workSpec"
            kotlin.jvm.internal.l.g(r1, r0)
            M5.e r0 = r1.f22178j
            boolean r0 = r0.f12260f
            return r0
    }

    @Override // R5.c
    public final int c() {
            r0 = this;
            int r0 = r0.f16943b
            return r0
    }

    @Override // R5.c
    public final boolean d(java.lang.Boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            r0 = r0 ^ 1
            return r0
    }
}

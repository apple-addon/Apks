package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class B extends kotlin.jvm.internal.C5267k implements p308oi.a<java.util.UUID> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Zg.B f28447a = null;

    static {
            Zg.B r0 = new Zg.B
            java.lang.String r4 = "randomUUID()Ljava/util/UUID;"
            r5 = 0
            r1 = 0
            java.lang.Class<java.util.UUID> r2 = java.util.UUID.class
            java.lang.String r3 = "randomUUID"
            r0.<init>(r1, r2, r3, r4, r5)
            Zg.B.f28447a = r0
            return
    }

    @Override // p308oi.a
    public final java.util.UUID invoke() {
            r0 = this;
            java.util.UUID r0 = java.util.UUID.randomUUID()
            return r0
    }
}

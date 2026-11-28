package Bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends Bd.n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f1259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f1260c;

    public k(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f1259b = r1
            r0.f1260c = r2
            return
    }

    @Override // Bd.n
    public final java.lang.String a(java.lang.String r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.f1259b
            r0.append(r1)
            r0.append(r3)
            java.lang.String r2 = r2.f1260c
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[PreAndSuffixTransformer('"
            r0.<init>(r1)
            java.lang.String r1 = r2.f1259b
            r0.append(r1)
            java.lang.String r1 = "','"
            r0.append(r1)
            java.lang.String r2 = r2.f1260c
            java.lang.String r1 = "')]"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}

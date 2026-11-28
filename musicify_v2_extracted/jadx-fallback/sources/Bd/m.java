package Bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m extends Bd.n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f1262b;

    public m(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f1262b = r1
            return
    }

    @Override // Bd.n
    public final java.lang.String a(java.lang.String r1) {
            r0 = this;
            java.lang.StringBuilder r1 = G3.f.c(r1)
            java.lang.String r0 = r0.f1262b
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[SuffixTransformer('"
            r0.<init>(r1)
            java.lang.String r2 = r2.f1262b
            java.lang.String r1 = "')]"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}

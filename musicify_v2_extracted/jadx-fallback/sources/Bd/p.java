package Bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements java.io.Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient Bd.j<Ad.b, p303od.r> f1266a;

    public p() {
            r3 = this;
            r3.<init>()
            Bd.j r0 = new Bd.j
            r1 = 20
            r2 = 200(0xc8, float:2.8E-43)
            r0.<init>(r1, r2)
            r3.f1266a = r0
            return
    }

    public java.lang.Object readResolve() {
            r0 = this;
            Bd.p r0 = new Bd.p
            r0.<init>()
            return r0
    }
}

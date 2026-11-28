package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E implements Ni.D {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f13488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f13489c;

    public E() {
            r2 = this;
            r2.<init>()
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r1 = 512(0x200, float:7.17E-43)
            r0.<init>(r1)
            r2.f13488b = r0
            java.io.DataOutputStream r1 = new java.io.DataOutputStream
            r1.<init>(r0)
            r2.f13489c = r1
            return
    }

    public E(java.util.Map r3) {
            r2 = this;
            r2.<init>()
            r2.f13488b = r3
            tj.c r3 = new tj.c
            java.lang.String r0 = "Java nullability annotation states"
            r3.<init>(r0)
            Di.r r0 = new Di.r
            r1 = 1
            r0.<init>(r2, r1)
            tj.c$j r3 = r3.f(r0)
            r2.f13489c = r3
            return
    }
}

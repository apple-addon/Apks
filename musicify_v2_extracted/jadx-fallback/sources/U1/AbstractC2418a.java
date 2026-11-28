package U1;

/* JADX INFO: renamed from: U1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2418a implements U1.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y1.f f21773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f21774b;

    public AbstractC2418a(Y1.f r2, int r3) {
            r1 = this;
            r1.<init>()
            r1.f21773a = r2
            java.lang.String r2 = "top"
            if (r3 == 0) goto Lf
            r0 = 1
            if (r3 == r0) goto Ld
            goto Lf
        Ld:
            java.lang.String r2 = "bottom"
        Lf:
            r1.f21774b = r2
            return
    }

    @Override // U1.z
    public final void a(U1.j.a r4, float r5, float r6) {
            r3 = this;
            int r0 = r4.f21802b
            java.lang.String r1 = "top"
            if (r0 == 0) goto Lc
            r2 = 1
            if (r0 == r2) goto La
            goto Lc
        La:
            java.lang.String r1 = "bottom"
        Lc:
            Y1.a r0 = new Y1.a
            r2 = 0
            char[] r2 = new char[r2]
            r0.<init>(r2)
            java.lang.Object r4 = r4.f21801a
            java.lang.String r4 = r4.toString()
            Y1.h r4 = Y1.h.s(r4)
            r0.s(r4)
            Y1.h r4 = Y1.h.s(r1)
            r0.s(r4)
            Y1.e r4 = new Y1.e
            r4.<init>(r5)
            r0.s(r4)
            Y1.e r4 = new Y1.e
            r4.<init>(r6)
            r0.s(r4)
            java.lang.String r4 = r3.f21774b
            Y1.f r3 = r3.f21773a
            r3.P(r4, r0)
            return
    }
}

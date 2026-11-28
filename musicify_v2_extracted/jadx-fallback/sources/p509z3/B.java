package p509z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class B extends java.io.IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f86438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86439b;

    public B(java.lang.String r1, java.lang.RuntimeException r2, boolean r3, int r4) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f86438a = r3
            r0.f86439b = r4
            return
    }

    public static p509z3.B a(java.lang.RuntimeException r2, java.lang.String r3) {
            z3.B r0 = new z3.B
            r1 = 1
            r0.<init>(r3, r2, r1, r1)
            return r0
    }

    public static p509z3.B b(java.lang.String r4) {
            z3.B r0 = new z3.B
            r1 = 1
            r2 = 4
            r3 = 0
            r0.<init>(r4, r3, r1, r2)
            return r0
    }

    public static p509z3.B c(java.lang.String r4) {
            z3.B r0 = new z3.B
            r1 = 1
            r2 = 0
            r3 = 0
            r0.<init>(r4, r2, r3, r1)
            return r0
    }

    @Override // java.lang.Throwable
    public java.lang.String getMessage() {
            r3 = this;
            java.lang.String r0 = super.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            if (r0 == 0) goto L12
            java.lang.String r2 = " "
            java.lang.String r0 = r0.concat(r2)
            goto L14
        L12:
            java.lang.String r0 = ""
        L14:
            r1.append(r0)
            java.lang.String r0 = "{contentIsMalformed="
            r1.append(r0)
            boolean r0 = r3.f86438a
            r1.append(r0)
            java.lang.String r0 = ", dataType="
            r1.append(r0)
            int r3 = r3.f86439b
            java.lang.String r0 = "}"
            java.lang.String r3 = G8.m.b(r3, r0, r1)
            return r3
    }
}

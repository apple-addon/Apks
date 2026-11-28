package p024b0;

/* JADX INFO: renamed from: b0.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2991b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f34472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f34473b;

    public C2991b1() {
            r1 = this;
            r1.<init>()
            F.K r0 = B0.b.b()
            r1.f34472a = r0
            F.K r0 = B0.b.b()
            r1.f34473b = r0
            return
    }

    public C2991b1(p024b0.C3000e1 r2) {
            r1 = this;
            r1.<init>()
            r1.f34472a = r2
            z0.A0 r2 = new z0.A0
            r0 = -1
            r2.<init>(r0)
            r1.f34473b = r2
            return
    }

    public void a(p447w1.L r1) {
            r0 = this;
            return
    }

    public void b(int r1) {
            r0 = this;
            java.lang.Object r0 = r0.f34473b
            z0.A0 r0 = (p506z0.A0) r0
            r0.f(r1)
            return
    }

    public void c(p506z0.C6993p0 r7) {
            r6 = this;
            java.lang.Object r0 = r6.f34473b
            F.K r0 = (F.K) r0
            java.lang.Object r0 = r0.d(r7)
            if (r0 == 0) goto L3d
            boolean r1 = r0 instanceof F.H
            java.lang.Object r6 = r6.f34472a
            F.K r6 = (F.K) r6
            if (r1 == 0) goto L31
            F.P r0 = (F.P) r0
            java.lang.Object[] r1 = r0.f3526a
            int r0 = r0.f3527b
            r2 = 0
        L19:
            if (r2 >= r0) goto L3d
            r3 = r1[r2]
            java.lang.String r4 = "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap"
            kotlin.jvm.internal.l.e(r3, r4)
            z0.n0 r3 = (p506z0.C6989n0) r3
            Ck.W r4 = new Ck.W
            r5 = 9
            r4.<init>(r7, r5)
            B0.b.d(r6, r3, r4)
            int r2 = r2 + 1
            goto L19
        L31:
            z0.n0 r0 = (p506z0.C6989n0) r0
            Ck.W r1 = new Ck.W
            r2 = 9
            r1.<init>(r7, r2)
            B0.b.d(r6, r0, r1)
        L3d:
            return
    }
}

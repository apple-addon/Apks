package p331q0;

/* JADX INFO: renamed from: q0.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5766j0 extends O0.i.c implements p291o1.InterfaceC5565h, p291o1.B {
    public C5766j0() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r3, p252m1.Z r4, long r5) {
            r2 = this;
            boolean r0 = r2.f14366H
            if (r0 == 0) goto L14
            z0.E1 r0 = p331q0.C5754d0.f69125a
            java.lang.Object r2 = p291o1.C5567i.a(r2, r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            long r0 = p331q0.C5754d0.f69126b
            m1.y0 r4 = r4.z(r5)
            if (r2 == 0) goto L2c
            int r5 = r4.f65019a
            float r6 = O1.h.c(r0)
            int r6 = r3.x0(r6)
            int r5 = java.lang.Math.max(r5, r6)
            goto L2e
        L2c:
            int r5 = r4.f65019a
        L2e:
            if (r2 == 0) goto L3f
            int r2 = r4.f65020b
            float r6 = O1.h.b(r0)
            int r6 = r3.x0(r6)
            int r2 = java.lang.Math.max(r2, r6)
            goto L41
        L3f:
            int r2 = r4.f65020b
        L41:
            q0.i0 r6 = new q0.i0
            r6.<init>(r5, r2, r4)
            bi.y r4 = p042bi.y.f36259a
            m1.b0 r2 = r3.G0(r5, r2, r4, r6)
            return r2
    }
}

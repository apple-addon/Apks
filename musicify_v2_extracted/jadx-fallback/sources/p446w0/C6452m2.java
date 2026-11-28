package p446w0;

/* JADX INFO: renamed from: w0.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6452m2 extends O0.i.c implements p291o1.InterfaceC5565h, p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public java.util.LinkedHashMap f79394L;

    public C6452m2() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r7, p252m1.Z r8, long r9) {
            r6 = this;
            z0.E1 r0 = p446w0.W1.f78710c
            java.lang.Object r0 = p291o1.C5567i.a(r6, r0)
            O1.f r0 = (O1.f) r0
            float r0 = r0.f14397a
            r1 = 0
            float r2 = (float) r1
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 >= 0) goto L11
            r0 = r2
        L11:
            m1.y0 r8 = r8.z(r9)
            boolean r9 = r6.f14366H
            if (r9 == 0) goto L27
            boolean r9 = java.lang.Float.isNaN(r0)
            if (r9 != 0) goto L27
            int r9 = O1.f.a(r0, r2)
            if (r9 <= 0) goto L27
            r9 = 1
            goto L28
        L27:
            r9 = r1
        L28:
            boolean r10 = java.lang.Float.isNaN(r0)
            if (r10 != 0) goto L33
            int r10 = r7.x0(r0)
            goto L34
        L33:
            r10 = r1
        L34:
            if (r9 == 0) goto L3d
            int r0 = r8.f65019a
            int r0 = java.lang.Math.max(r0, r10)
            goto L3f
        L3d:
            int r0 = r8.f65019a
        L3f:
            if (r9 == 0) goto L48
            int r2 = r8.f65020b
            int r2 = java.lang.Math.max(r2, r10)
            goto L4a
        L48:
            int r2 = r8.f65020b
        L4a:
            if (r9 == 0) goto L86
            java.util.LinkedHashMap r9 = r6.f79394L
            if (r9 != 0) goto L58
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r3 = 2
            r9.<init>(r3)
            r6.f79394L = r9
        L58:
            m1.Q0 r3 = p446w0.W1.f78709b
            int r4 = r8.f65019a
            int r4 = r10 - r4
            float r4 = (float) r4
            r5 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r5
            int r4 = java.lang.Math.round(r4)
            if (r4 >= 0) goto L69
            r4 = r1
        L69:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r9.put(r3, r4)
            m1.o r3 = p446w0.W1.f78708a
            int r4 = r8.f65020b
            int r10 = r10 - r4
            float r10 = (float) r10
            float r10 = r10 / r5
            int r10 = java.lang.Math.round(r10)
            if (r10 >= 0) goto L7e
            goto L7f
        L7e:
            r1 = r10
        L7f:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r1)
            r9.put(r3, r10)
        L86:
            java.util.LinkedHashMap r6 = r6.f79394L
            if (r6 != 0) goto L8c
            bi.y r6 = p042bi.y.f36259a
        L8c:
            w0.l2 r9 = new w0.l2
            r9.<init>(r0, r2, r8)
            m1.b0 r6 = r7.G0(r0, r2, r6, r9)
            return r6
    }
}

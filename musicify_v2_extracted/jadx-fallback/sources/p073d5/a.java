package p073d5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p073d5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p073d5.b f56574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f56575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f56576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f56577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.Object f56578e;

    public a(p073d5.b r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f56575b = r0
            r0 = -1
            r1.f56576c = r0
            r1.f56577d = r0
            r0 = 0
            r1.f56578e = r0
            r1.f56574a = r2
            return
    }

    @Override // p073d5.b
    public final void a(int r5, int r6) {
            r4 = this;
            int r0 = r4.f56575b
            r1 = 1
            if (r0 != r1) goto L19
            int r0 = r4.f56576c
            if (r5 < r0) goto L19
            int r2 = r4.f56577d
            int r3 = r0 + r2
            if (r5 > r3) goto L19
            int r2 = r2 + r6
            r4.f56577d = r2
            int r5 = java.lang.Math.min(r5, r0)
            r4.f56576c = r5
            return
        L19:
            r4.c()
            r4.f56576c = r5
            r4.f56577d = r6
            r4.f56575b = r1
            return
    }

    @Override // p073d5.b
    public final void b(int r4, int r5) {
            r3 = this;
            int r0 = r3.f56575b
            r1 = 2
            if (r0 != r1) goto L15
            int r0 = r3.f56576c
            if (r0 < r4) goto L15
            int r2 = r4 + r5
            if (r0 > r2) goto L15
            int r0 = r3.f56577d
            int r0 = r0 + r5
            r3.f56577d = r0
            r3.f56576c = r4
            return
        L15:
            r3.c()
            r3.f56576c = r4
            r3.f56577d = r5
            r3.f56575b = r1
            return
    }

    public final void c() {
            r4 = this;
            int r0 = r4.f56575b
            if (r0 != 0) goto L5
            return
        L5:
            r1 = 1
            d5.b r2 = r4.f56574a
            if (r0 == r1) goto L23
            r1 = 2
            if (r0 == r1) goto L1b
            r1 = 3
            if (r0 == r1) goto L11
            goto L2a
        L11:
            int r0 = r4.f56576c
            int r1 = r4.f56577d
            java.lang.Object r3 = r4.f56578e
            r2.d(r0, r1, r3)
            goto L2a
        L1b:
            int r0 = r4.f56576c
            int r1 = r4.f56577d
            r2.b(r0, r1)
            goto L2a
        L23:
            int r0 = r4.f56576c
            int r1 = r4.f56577d
            r2.a(r0, r1)
        L2a:
            r0 = 0
            r4.f56578e = r0
            r0 = 0
            r4.f56575b = r0
            return
    }

    @Override // p073d5.b
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final void d(int r6, int r7, java.lang.Object r8) {
            r5 = this;
            int r0 = r5.f56575b
            r1 = 3
            if (r0 != r1) goto L24
            int r0 = r5.f56576c
            int r2 = r5.f56577d
            int r2 = r2 + r0
            if (r6 > r2) goto L24
            int r3 = r6 + r7
            if (r3 < r0) goto L24
            java.lang.Object r4 = r5.f56578e
            if (r4 != r8) goto L24
            int r6 = java.lang.Math.min(r6, r0)
            r5.f56576c = r6
            int r6 = java.lang.Math.max(r2, r3)
            int r7 = r5.f56576c
            int r6 = r6 - r7
            r5.f56577d = r6
            return
        L24:
            r5.c()
            r5.f56576c = r6
            r5.f56577d = r7
            r5.f56578e = r8
            r5.f56575b = r1
            return
    }

    @Override // p073d5.b
    public final void e(int r1, int r2) {
            r0 = this;
            r0.c()
            d5.b r0 = r0.f56574a
            r0.e(r1, r2)
            return
    }
}

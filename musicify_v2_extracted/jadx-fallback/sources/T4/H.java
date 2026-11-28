package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H<T> implements p073d5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T4.g0<T> f20851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p073d5.b f20852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20857g;

    public H(T4.g0<T> r2, T4.g0<T> r3, p073d5.b r4) {
            r1 = this;
            java.lang.String r0 = "oldList"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "newList"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f20851a = r3
            r1.f20852b = r4
            int r3 = r2.f()
            r1.f20853c = r3
            int r3 = r2.n()
            r1.f20854d = r3
            int r2 = r2.d()
            r1.f20855e = r2
            r2 = 1
            r1.f20856f = r2
            r1.f20857g = r2
            return
    }

    @Override // p073d5.b
    public final void a(int r5, int r6) {
            r4 = this;
            int r0 = r4.f20855e
            d5.b r1 = r4.f20852b
            r2 = 3
            r3 = 2
            if (r5 >= r0) goto L9
            goto Ld
        L9:
            int r0 = r4.f20857g
            if (r0 != r3) goto L3e
        Ld:
            if (r5 <= 0) goto L10
            goto L14
        L10:
            int r0 = r4.f20856f
            if (r0 != r3) goto L1b
        L14:
            int r0 = r4.f20853c
            int r5 = r5 + r0
            r1.a(r5, r6)
            goto L60
        L1b:
            int r5 = r4.f20853c
            int r5 = java.lang.Math.min(r6, r5)
            if (r5 <= 0) goto L34
            r4.f20856f = r2
            int r0 = 0 - r5
            int r2 = r4.f20853c
            int r0 = r0 + r2
            T4.r r2 = T4.r.PLACEHOLDER_TO_ITEM
            r1.d(r0, r5, r2)
            int r0 = r4.f20853c
            int r0 = r0 - r5
            r4.f20853c = r0
        L34:
            int r5 = r6 - r5
            if (r5 <= 0) goto L60
            int r0 = r4.f20853c
            r1.a(r0, r5)
            goto L60
        L3e:
            int r0 = r4.f20854d
            int r0 = java.lang.Math.min(r6, r0)
            if (r0 <= 0) goto L55
            r4.f20857g = r2
            int r2 = r4.f20853c
            int r2 = r2 + r5
            T4.r r3 = T4.r.PLACEHOLDER_TO_ITEM
            r1.d(r2, r0, r3)
            int r2 = r4.f20854d
            int r2 = r2 - r0
            r4.f20854d = r2
        L55:
            int r2 = r6 - r0
            if (r2 <= 0) goto L60
            int r5 = r5 + r0
            int r0 = r4.f20853c
            int r5 = r5 + r0
            r1.a(r5, r2)
        L60:
            int r5 = r4.f20855e
            int r5 = r5 + r6
            r4.f20855e = r5
            return
    }

    @Override // p073d5.b
    public final void b(int r8, int r9) {
            r7 = this;
            int r0 = r8 + r9
            int r1 = r7.f20855e
            d5.b r2 = r7.f20852b
            r3 = 2
            T4.g0<T> r4 = r7.f20851a
            r5 = 3
            r6 = 0
            if (r0 >= r1) goto Le
            goto L12
        Le:
            int r0 = r7.f20857g
            if (r0 != r5) goto L49
        L12:
            if (r8 <= 0) goto L15
            goto L19
        L15:
            int r0 = r7.f20856f
            if (r0 != r5) goto L20
        L19:
            int r0 = r7.f20853c
            int r8 = r8 + r0
            r2.b(r8, r9)
            goto L74
        L20:
            int r8 = r4.f()
            int r0 = r7.f20853c
            int r8 = r8 - r0
            int r8 = java.lang.Math.min(r8, r9)
            if (r8 >= 0) goto L2e
            goto L2f
        L2e:
            r6 = r8
        L2f:
            int r8 = r9 - r6
            if (r8 <= 0) goto L38
            int r0 = r7.f20853c
            r2.b(r0, r8)
        L38:
            if (r6 <= 0) goto L74
            r7.f20856f = r3
            int r8 = r7.f20853c
            T4.r r0 = T4.r.ITEM_TO_PLACEHOLDER
            r2.d(r8, r6, r0)
            int r8 = r7.f20853c
            int r8 = r8 + r6
            r7.f20853c = r8
            goto L74
        L49:
            int r0 = r4.n()
            int r1 = r7.f20854d
            int r0 = r0 - r1
            int r0 = java.lang.Math.min(r0, r9)
            if (r0 >= 0) goto L57
            goto L58
        L57:
            r6 = r0
        L58:
            int r0 = r9 - r6
            if (r6 <= 0) goto L6b
            r7.f20857g = r3
            int r1 = r7.f20853c
            int r1 = r1 + r8
            T4.r r3 = T4.r.ITEM_TO_PLACEHOLDER
            r2.d(r1, r6, r3)
            int r1 = r7.f20854d
            int r1 = r1 + r6
            r7.f20854d = r1
        L6b:
            if (r0 <= 0) goto L74
            int r8 = r8 + r6
            int r1 = r7.f20853c
            int r8 = r8 + r1
            r2.b(r8, r0)
        L74:
            int r8 = r7.f20855e
            int r8 = r8 - r9
            r7.f20855e = r8
            return
    }

    @Override // p073d5.b
    public final void d(int r2, int r3, java.lang.Object r4) {
            r1 = this;
            int r0 = r1.f20853c
            int r2 = r2 + r0
            d5.b r1 = r1.f20852b
            r1.d(r2, r3, r4)
            return
    }

    @Override // p073d5.b
    public final void e(int r2, int r3) {
            r1 = this;
            int r0 = r1.f20853c
            int r2 = r2 + r0
            int r3 = r3 + r0
            d5.b r1 = r1.f20852b
            r1.e(r2, r3)
            return
    }
}

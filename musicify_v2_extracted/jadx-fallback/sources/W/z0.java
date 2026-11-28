package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z0 implements W.N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.G f24649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object[] f24650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24651c;

    public z0(p425ui.f r13, W.r<?> r14) {
            r12 = this;
            r12.<init>()
            W.y0 r14 = r14.i()
            int r0 = r13.f76976a
            if (r0 < 0) goto Lc
            goto L11
        Lc:
            java.lang.String r1 = "negative nearestRange.first"
            R.d.c(r1)
        L11:
            int r1 = r14.f24646b
            int r1 = r1 + (-1)
            int r13 = r13.f76977b
            int r13 = java.lang.Math.min(r13, r1)
            if (r13 >= r0) goto L2e
            F.G<java.lang.Object> r13 = F.O.f3525a
            java.lang.String r14 = "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>"
            kotlin.jvm.internal.l.e(r13, r14)
            r12.f24649a = r13
            r13 = 0
            java.lang.Object[] r14 = new java.lang.Object[r13]
            r12.f24650b = r14
            r12.f24651c = r13
            return
        L2e:
            int r1 = r13 - r0
            int r1 = r1 + 1
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r12.f24650b = r2
            r12.f24651c = r0
            F.G r2 = new F.G
            r2.<init>(r1)
            java.lang.String r1 = ", size "
            java.lang.String r3 = "Index "
            if (r0 < 0) goto L48
            int r4 = r14.f24646b
            if (r0 >= r4) goto L48
            goto L58
        L48:
            java.lang.StringBuilder r4 = J3.C1334e.c(r0, r3, r1)
            int r5 = r14.f24646b
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            R.d.e(r4)
        L58:
            if (r13 < 0) goto L5f
            int r4 = r14.f24646b
            if (r13 >= r4) goto L5f
            goto L6f
        L5f:
            java.lang.StringBuilder r1 = J3.C1334e.c(r13, r3, r1)
            int r3 = r14.f24646b
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            R.d.e(r1)
        L6f:
            if (r13 < r0) goto L72
            goto L90
        L72:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "toIndex ("
            r1.<init>(r3)
            r1.append(r13)
            java.lang.String r3 = ") should be not smaller than fromIndex ("
            r1.append(r3)
            r1.append(r0)
            r3 = 41
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            R.d.a(r1)
        L90:
            B0.c<W.g<T>> r14 = r14.f24645a
            int r1 = Fi.i.b(r0, r14)
            T[] r3 = r14.f755a
            r3 = r3[r1]
            W.g r3 = (W.C2641g) r3
            int r3 = r3.f24503a
        L9e:
            if (r3 > r13) goto Le8
            T[] r4 = r14.f755a
            r4 = r4[r1]
            W.g r4 = (W.C2641g) r4
            W.r$a r5 = r4.f24505c
            oi.l r5 = r5.getKey()
            int r6 = r4.f24503a
            int r7 = java.lang.Math.max(r0, r6)
            int r8 = r4.f24504b
            int r8 = r8 + r6
            int r8 = r8 + (-1)
            int r8 = java.lang.Math.min(r13, r8)
            if (r7 > r8) goto Le0
        Lbd:
            if (r5 == 0) goto Lcb
            int r9 = r7 - r6
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Object r9 = r5.invoke(r9)
            if (r9 != 0) goto Ld0
        Lcb:
            W.e r9 = new W.e
            r9.<init>(r7)
        Ld0:
            r2.h(r7, r9)
            java.lang.Object[] r10 = r12.f24650b
            int r11 = r12.f24651c
            int r11 = r7 - r11
            r10[r11] = r9
            if (r7 == r8) goto Le0
            int r7 = r7 + 1
            goto Lbd
        Le0:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            int r4 = r4.f24504b
            int r3 = r3 + r4
            int r1 = r1 + 1
            goto L9e
        Le8:
            r12.f24649a = r2
            return
    }

    public final java.lang.Object a(int r2) {
            r1 = this;
            int r0 = r1.f24651c
            int r2 = r2 - r0
            if (r2 < 0) goto Ld
            java.lang.Object[] r1 = r1.f24650b
            int r0 = r1.length
            if (r2 >= r0) goto Ld
            r1 = r1[r2]
            return r1
        Ld:
            r1 = 0
            return r1
    }

    @Override // W.N
    public final int b(java.lang.Object r1) {
            r0 = this;
            F.G r0 = r0.f24649a
            int r1 = r0.a(r1)
            if (r1 < 0) goto Ld
            int[] r0 = r0.f3522c
            r0 = r0[r1]
            return r0
        Ld:
            r0 = -1
            return r0
    }
}

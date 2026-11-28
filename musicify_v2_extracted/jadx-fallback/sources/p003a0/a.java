package p003a0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements V0.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p003a0.b f28628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p003a0.b f28629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p003a0.b f28630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p003a0.b f28631d;

    public a(p003a0.b r1, p003a0.b r2, p003a0.b r3, p003a0.b r4) {
            r0 = this;
            r0.<init>()
            r0.f28628a = r1
            r0.f28629b = r2
            r0.f28630c = r3
            r0.f28631d = r4
            return
    }

    public static /* synthetic */ p003a0.a c(p003a0.a r1, p003a0.b r2, p003a0.b r3, p003a0.b r4, p003a0.b r5, int r6) {
            r0 = r6 & 1
            if (r0 == 0) goto L6
            a0.b r2 = r1.f28628a
        L6:
            r0 = r6 & 2
            if (r0 == 0) goto Lc
            a0.b r3 = r1.f28629b
        Lc:
            r0 = r6 & 4
            if (r0 == 0) goto L12
            a0.b r4 = r1.f28630c
        L12:
            r6 = r6 & 8
            if (r6 == 0) goto L18
            a0.b r5 = r1.f28631d
        L18:
            a0.g r1 = r1.b(r2, r3, r4, r5)
            return r1
    }

    @Override // V0.f0
    public final V0.U a(long r11, O1.n r13, O1.c r14) {
            r10 = this;
            a0.b r4 = r10.f28628a
            float r4 = r4.a(r11, r14)
            a0.b r5 = r10.f28629b
            float r5 = r5.a(r11, r14)
            a0.b r6 = r10.f28630c
            float r6 = r6.a(r11, r14)
            a0.b r7 = r10.f28631d
            float r3 = r7.a(r11, r14)
            float r7 = U0.f.c(r11)
            float r8 = r4 + r3
            int r9 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r9 <= 0) goto L26
            float r8 = r7 / r8
            float r4 = r4 * r8
            float r3 = r3 * r8
        L26:
            float r8 = r5 + r6
            int r9 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r9 <= 0) goto L2f
            float r7 = r7 / r8
            float r5 = r5 * r7
            float r6 = r6 * r7
        L2f:
            r7 = 0
            int r8 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r8 < 0) goto L49
            int r8 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r8 < 0) goto L49
            int r8 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r8 < 0) goto L49
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 < 0) goto L49
        L40:
            r0 = r6
            r6 = r3
            r3 = r4
            r4 = r5
            r5 = r0
            r0 = r10
            r1 = r11
            r7 = r13
            goto L78
        L49:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Corner size in Px can't be negative(topStart = "
            r7.<init>(r8)
            r7.append(r4)
            java.lang.String r8 = ", topEnd = "
            r7.append(r8)
            r7.append(r5)
            java.lang.String r8 = ", bottomEnd = "
            r7.append(r8)
            r7.append(r6)
            java.lang.String r8 = ", bottomStart = "
            r7.append(r8)
            r7.append(r3)
            java.lang.String r8 = ")!"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            R.d.a(r7)
            goto L40
        L78:
            V0.U r0 = r0.d(r1, r3, r4, r5, r6, r7)
            return r0
    }

    public abstract p003a0.g b(p003a0.b r1, p003a0.b r2, p003a0.b r3, p003a0.b r4);

    public abstract V0.U d(long r1, float r3, float r4, float r5, float r6, O1.n r7);
}

package p507z1;

/* JADX INFO: renamed from: z1.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7036y implements p507z1.C7015c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f86422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K1.m f86423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p507z1.B f86424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K1.f f86425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f86426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f86427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final K1.n f86428i;

    public C7036y(int r1, int r2, long r3, K1.m r5, p507z1.B r6, K1.f r7, int r8, int r9, K1.n r10) {
            r0 = this;
            r0.<init>()
            r0.f86420a = r1
            r0.f86421b = r2
            r0.f86422c = r3
            r0.f86423d = r5
            r0.f86424e = r6
            r0.f86425f = r7
            r0.f86426g = r8
            r0.f86427h = r9
            r0.f86428i = r10
            long r0 = O1.p.f14409c
            boolean r0 = O1.p.a(r3, r0)
            if (r0 != 0) goto L41
            float r0 = O1.p.c(r3)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L27
            goto L41
        L27:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "lineHeight can't be negative ("
            r0.<init>(r1)
            float r1 = O1.p.c(r3)
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            F1.a.c(r0)
        L41:
            return
    }

    public C7036y(int r12, K1.m r13, int r14) {
            r11 = this;
            r0 = r14 & 1
            if (r0 == 0) goto L5
            r12 = 0
        L5:
            r1 = r12
            long r3 = O1.p.f14409c
            r12 = r14 & 8
            if (r12 == 0) goto Ld
            r13 = 0
        Ld:
            r5 = r13
            r2 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r0 = r11
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10)
            return
    }

    public final p507z1.C7036y a(p507z1.C7036y r12) {
            r11 = this;
            if (r12 != 0) goto L3
            return r11
        L3:
            int r9 = r12.f86427h
            K1.n r10 = r12.f86428i
            int r1 = r12.f86420a
            int r2 = r12.f86421b
            long r3 = r12.f86422c
            K1.m r5 = r12.f86423d
            z1.B r6 = r12.f86424e
            K1.f r7 = r12.f86425f
            int r8 = r12.f86426g
            r0 = r11
            z1.y r11 = p507z1.C7037z.a(r0, r1, r2, r3, r5, r6, r7, r8, r9, r10)
            return r11
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L59
        L3:
            boolean r0 = r5 instanceof p507z1.C7036y
            if (r0 != 0) goto L8
            goto L5b
        L8:
            z1.y r5 = (p507z1.C7036y) r5
            int r0 = r5.f86420a
            int r1 = r4.f86420a
            if (r1 != r0) goto L5b
            int r0 = r4.f86421b
            int r1 = r5.f86421b
            if (r0 != r1) goto L5b
            long r0 = r4.f86422c
            long r2 = r5.f86422c
            boolean r0 = O1.p.a(r0, r2)
            if (r0 != 0) goto L21
            goto L5b
        L21:
            K1.m r0 = r4.f86423d
            K1.m r1 = r5.f86423d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2c
            goto L5b
        L2c:
            z1.B r0 = r4.f86424e
            z1.B r1 = r5.f86424e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L37
            goto L5b
        L37:
            K1.f r0 = r4.f86425f
            K1.f r1 = r5.f86425f
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L42
            goto L5b
        L42:
            int r0 = r4.f86426g
            int r1 = r5.f86426g
            if (r0 != r1) goto L5b
            int r0 = r4.f86427h
            int r1 = r5.f86427h
            if (r0 != r1) goto L5b
            K1.n r4 = r4.f86428i
            K1.n r5 = r5.f86428i
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L59
            goto L5b
        L59:
            r4 = 1
            return r4
        L5b:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r4 = this;
            int r0 = r4.f86420a
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r4.f86421b
            int r0 = I.W.a(r2, r0, r1)
            O1.r[] r2 = O1.p.f14408b
            long r2 = r4.f86422c
            int r0 = F9.h.b(r0, r1, r2)
            r2 = 0
            K1.m r3 = r4.f86423d
            if (r3 == 0) goto L21
            int r3 = r3.hashCode()
            goto L22
        L21:
            r3 = r2
        L22:
            int r0 = r0 + r3
            int r0 = r0 * r1
            z1.B r3 = r4.f86424e
            if (r3 == 0) goto L2d
            int r3 = r3.hashCode()
            goto L2e
        L2d:
            r3 = r2
        L2e:
            int r0 = r0 + r3
            int r0 = r0 * r1
            K1.f r3 = r4.f86425f
            if (r3 == 0) goto L39
            int r3 = r3.hashCode()
            goto L3a
        L39:
            r3 = r2
        L3a:
            int r0 = r0 + r3
            int r0 = r0 * r1
            int r3 = r4.f86426g
            int r0 = I.W.a(r3, r0, r1)
            int r3 = r4.f86427h
            int r0 = I.W.a(r3, r0, r1)
            K1.n r4 = r4.f86428i
            if (r4 == 0) goto L50
            int r2 = r4.hashCode()
        L50:
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ParagraphStyle(textAlign="
            r0.<init>(r1)
            int r1 = r3.f86420a
            java.lang.String r1 = K1.h.a(r1)
            r0.append(r1)
            java.lang.String r1 = ", textDirection="
            r0.append(r1)
            int r1 = r3.f86421b
            java.lang.String r1 = K1.j.a(r1)
            r0.append(r1)
            java.lang.String r1 = ", lineHeight="
            r0.append(r1)
            long r1 = r3.f86422c
            java.lang.String r1 = O1.p.e(r1)
            r0.append(r1)
            java.lang.String r1 = ", textIndent="
            r0.append(r1)
            K1.m r1 = r3.f86423d
            r0.append(r1)
            java.lang.String r1 = ", platformStyle="
            r0.append(r1)
            z1.B r1 = r3.f86424e
            r0.append(r1)
            java.lang.String r1 = ", lineHeightStyle="
            r0.append(r1)
            K1.f r1 = r3.f86425f
            r0.append(r1)
            java.lang.String r1 = ", lineBreak="
            r0.append(r1)
            int r1 = r3.f86426g
            java.lang.String r1 = K1.e.a(r1)
            r0.append(r1)
            java.lang.String r1 = ", hyphens="
            r0.append(r1)
            int r1 = r3.f86427h
            java.lang.String r1 = K1.d.a(r1)
            r0.append(r1)
            java.lang.String r1 = ", textMotion="
            r0.append(r1)
            K1.n r3 = r3.f86428i
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}

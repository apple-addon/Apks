package p435v7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p435v7.G f77434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p507z1.X f77435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O0.e.a f77436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final S.C2057e.InterfaceC0196e f77437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f77438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f77439f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f77440g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p435v7.H f77441h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p435v7.J f77442i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p435v7.I f77443j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p435v7.s f77444k;
    public final p435v7.t l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p435v7.u f77445m;

    public F(p435v7.G r2, p507z1.X r3, O0.e.a r4, S.C2057e.InterfaceC0196e r5, float r6, float r7, float r8, p435v7.H r9, p435v7.J r10, p435v7.I r11, p435v7.s r12, p435v7.t r13, p435v7.u r14) {
            r1 = this;
            java.lang.String r0 = "mode"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "horizontalArrangement"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f77434a = r2
            r1.f77435b = r3
            r1.f77436c = r4
            r1.f77437d = r5
            r1.f77438e = r6
            r1.f77439f = r7
            r1.f77440g = r8
            r1.f77441h = r9
            r1.f77442i = r10
            r1.f77443j = r11
            r1.f77444k = r12
            r1.l = r13
            r1.f77445m = r14
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            goto L9b
        L4:
            boolean r0 = r3 instanceof p435v7.F
            if (r0 != 0) goto La
            goto L99
        La:
            v7.F r3 = (p435v7.F) r3
            v7.G r0 = r3.f77434a
            v7.G r1 = r2.f77434a
            if (r1 == r0) goto L14
            goto L99
        L14:
            z1.X r0 = r2.f77435b
            z1.X r1 = r3.f77435b
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L20
            goto L99
        L20:
            O0.e$a r0 = r2.f77436c
            O0.e$a r1 = r3.f77436c
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2c
            goto L99
        L2c:
            S.e$e r0 = r2.f77437d
            S.e$e r1 = r3.f77437d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L37
            goto L99
        L37:
            float r0 = r2.f77438e
            float r1 = r3.f77438e
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L42
            goto L99
        L42:
            float r0 = r2.f77439f
            float r1 = r3.f77439f
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L4d
            goto L99
        L4d:
            float r0 = r2.f77440g
            float r1 = r3.f77440g
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L58
            goto L99
        L58:
            v7.H r0 = r2.f77441h
            v7.H r1 = r3.f77441h
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L63
            goto L99
        L63:
            v7.J r0 = r2.f77442i
            v7.J r1 = r3.f77442i
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6e
            goto L99
        L6e:
            v7.I r0 = r2.f77443j
            v7.I r1 = r3.f77443j
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L79
            goto L99
        L79:
            v7.s r0 = r2.f77444k
            v7.s r1 = r3.f77444k
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L84
            goto L99
        L84:
            v7.t r0 = r2.l
            v7.t r1 = r3.l
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L8f
            goto L99
        L8f:
            v7.u r2 = r2.f77445m
            v7.u r3 = r3.f77445m
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L9b
        L99:
            r2 = 0
            return r2
        L9b:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            v7.G r0 = r3.f77434a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            z1.X r2 = r3.f77435b
            int r0 = J3.C.c(r0, r1, r2)
            O0.e$a r2 = r3.f77436c
            float r2 = r2.f14357a
            int r0 = F9.g.b(r2, r0, r1)
            S.e$e r2 = r3.f77437d
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            float r0 = r3.f77438e
            int r0 = F9.g.b(r0, r2, r1)
            float r2 = r3.f77439f
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f77440g
            int r0 = F9.g.b(r2, r0, r1)
            v7.H r2 = r3.f77441h
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            v7.J r0 = r3.f77442i
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            v7.I r2 = r3.f77443j
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            v7.s r0 = r3.f77444k
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            v7.t r2 = r3.l
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            v7.u r3 = r3.f77445m
            int r3 = r3.hashCode()
            int r3 = r3 + r2
            return r3
    }

    public final java.lang.String toString() {
            r5 = this;
            float r0 = r5.f77438e
            java.lang.String r0 = O1.f.g(r0)
            float r1 = r5.f77439f
            java.lang.String r1 = O1.f.g(r1)
            float r2 = r5.f77440g
            java.lang.String r2 = O1.f.g(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "CollectionHeaderLayoutConfig(mode="
            r3.<init>(r4)
            v7.G r4 = r5.f77434a
            r3.append(r4)
            java.lang.String r4 = ", captionStyle="
            r3.append(r4)
            z1.X r4 = r5.f77435b
            r3.append(r4)
            java.lang.String r4 = ", horizontalAlignment="
            r3.append(r4)
            O0.e$a r4 = r5.f77436c
            r3.append(r4)
            java.lang.String r4 = ", horizontalArrangement="
            r3.append(r4)
            S.e$e r4 = r5.f77437d
            r3.append(r4)
            java.lang.String r4 = ", edgePadding="
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = ", bottomPadding="
            r3.append(r0)
            java.lang.String r0 = ", metadataHeight="
            java.lang.String r4 = ", spacing="
            G4.A.c(r3, r1, r0, r2, r4)
            v7.H r0 = r5.f77441h
            r3.append(r0)
            java.lang.String r0 = ", title="
            r3.append(r0)
            v7.J r0 = r5.f77442i
            r3.append(r0)
            java.lang.String r0 = ", subtitle="
            r3.append(r0)
            v7.I r0 = r5.f77443j
            r3.append(r0)
            java.lang.String r0 = ", artwork="
            r3.append(r0)
            v7.s r0 = r5.f77444k
            r3.append(r0)
            java.lang.String r0 = ", buttons="
            r3.append(r0)
            v7.t r0 = r5.l
            r3.append(r0)
            java.lang.String r0 = ", divider="
            r3.append(r0)
            v7.u r5 = r5.f77445m
            r3.append(r5)
            java.lang.String r5 = ")"
            r3.append(r5)
            java.lang.String r5 = r3.toString()
            return r5
    }
}

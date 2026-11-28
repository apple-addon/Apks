package p446w0;

/* JADX INFO: renamed from: w0.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6384c4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p003a0.a f79018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p003a0.a f79019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p003a0.a f79020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p003a0.a f79021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p003a0.a f79022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p003a0.a f79023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p003a0.a f79024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p003a0.a f79025h;

    public C6384c4() {
            r9 = this;
            a0.g r1 = p446w0.C6377b4.f78953a
            a0.g r2 = p446w0.C6377b4.f78954b
            a0.g r3 = p446w0.C6377b4.f78955c
            a0.g r4 = p446w0.C6377b4.f78956d
            a0.g r5 = p446w0.C6377b4.f78958f
            a0.g r6 = p446w0.C6377b4.f78957e
            a0.g r7 = p446w0.C6377b4.f78959g
            a0.g r8 = p446w0.C6377b4.f78960h
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public C6384c4(p003a0.a r1, p003a0.a r2, p003a0.a r3, p003a0.a r4, p003a0.a r5, p003a0.a r6, p003a0.a r7, p003a0.a r8) {
            r0 = this;
            r0.<init>()
            r0.f79018a = r1
            r0.f79019b = r2
            r0.f79020c = r3
            r0.f79021d = r4
            r0.f79022e = r5
            r0.f79023f = r6
            r0.f79024g = r7
            r0.f79025h = r8
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p446w0.C6384c4
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            w0.c4 r5 = (p446w0.C6384c4) r5
            a0.a r1 = r5.f79018a
            a0.a r3 = r4.f79018a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            a0.a r1 = r4.f79019b
            a0.a r3 = r5.f79019b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            a0.a r1 = r4.f79020c
            a0.a r3 = r5.f79020c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            a0.a r1 = r4.f79021d
            a0.a r3 = r5.f79021d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            a0.a r1 = r4.f79022e
            a0.a r3 = r5.f79022e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            a0.a r1 = r4.f79023f
            a0.a r3 = r5.f79023f
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            a0.a r1 = r4.f79024g
            a0.a r3 = r5.f79024g
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            a0.a r4 = r4.f79025h
            a0.a r5 = r5.f79025h
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L64
            return r2
        L64:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            a0.a r0 = r2.f79018a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            a0.a r1 = r2.f79019b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            a0.a r0 = r2.f79020c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            a0.a r1 = r2.f79021d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            a0.a r0 = r2.f79022e
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            a0.a r1 = r2.f79023f
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            a0.a r0 = r2.f79024g
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            a0.a r2 = r2.f79025h
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Shapes(extraSmall="
            r0.<init>(r1)
            a0.a r1 = r2.f79018a
            r0.append(r1)
            java.lang.String r1 = ", small="
            r0.append(r1)
            a0.a r1 = r2.f79019b
            r0.append(r1)
            java.lang.String r1 = ", medium="
            r0.append(r1)
            a0.a r1 = r2.f79020c
            r0.append(r1)
            java.lang.String r1 = ", large="
            r0.append(r1)
            a0.a r1 = r2.f79021d
            r0.append(r1)
            java.lang.String r1 = ", largeIncreased="
            r0.append(r1)
            a0.a r1 = r2.f79023f
            r0.append(r1)
            java.lang.String r1 = ", extraLarge="
            r0.append(r1)
            a0.a r1 = r2.f79022e
            r0.append(r1)
            java.lang.String r1 = ", extralargeIncreased="
            r0.append(r1)
            a0.a r1 = r2.f79024g
            r0.append(r1)
            java.lang.String r1 = ", extraExtraLarge="
            r0.append(r1)
            a0.a r2 = r2.f79025h
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

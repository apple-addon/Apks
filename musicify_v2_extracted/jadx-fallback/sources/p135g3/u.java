package p135g3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u implements X2.s.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p135g3.s f58584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p135g3.s f58585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p135g3.s f58586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p135g3.s f58587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p135g3.s f58588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p135g3.s f58589f;

    public u() {
            r6 = this;
            r3 = 0
            r4 = 0
            r1 = 0
            r2 = 0
            r5 = 63
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public /* synthetic */ u(p135g3.s r8, p135g3.s r9, p135g3.s r10, p135g3.s r11, int r12) {
            r7 = this;
            g3.s r1 = new g3.s
            r0 = 0
            r2 = 3
            r1.<init>(r0, r2)
            r3 = r12 & 2
            if (r3 == 0) goto L10
            g3.s r8 = new g3.s
            r8.<init>(r0, r2)
        L10:
            r3 = r12 & 4
            if (r3 == 0) goto L19
            g3.s r9 = new g3.s
            r9.<init>(r0, r2)
        L19:
            r3 = r9
            g3.s r4 = new g3.s
            r4.<init>(r0, r2)
            r9 = r12 & 16
            if (r9 == 0) goto L28
            g3.s r10 = new g3.s
            r10.<init>(r0, r2)
        L28:
            r5 = r10
            r9 = r12 & 32
            if (r9 == 0) goto L32
            g3.s r11 = new g3.s
            r11.<init>(r0, r2)
        L32:
            r0 = r7
            r2 = r8
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public u(p135g3.s r1, p135g3.s r2, p135g3.s r3, p135g3.s r4, p135g3.s r5, p135g3.s r6) {
            r0 = this;
            r0.<init>()
            r0.f58584a = r1
            r0.f58585b = r2
            r0.f58586c = r3
            r0.f58587d = r4
            r0.f58588e = r5
            r0.f58589f = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p135g3.u
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            g3.u r5 = (p135g3.u) r5
            g3.s r1 = r5.f58584a
            g3.s r3 = r4.f58584a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            g3.s r1 = r4.f58585b
            g3.s r3 = r5.f58585b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            g3.s r1 = r4.f58586c
            g3.s r3 = r5.f58586c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            g3.s r1 = r4.f58587d
            g3.s r3 = r5.f58587d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            g3.s r1 = r4.f58588e
            g3.s r3 = r5.f58588e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            g3.s r4 = r4.f58589f
            g3.s r5 = r5.f58589f
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L4e
            return r2
        L4e:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            g3.s r0 = r2.f58584a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            g3.s r1 = r2.f58585b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            g3.s r0 = r2.f58586c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            g3.s r1 = r2.f58587d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            g3.s r0 = r2.f58588e
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            g3.s r2 = r2.f58589f
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PaddingModifier(left="
            r0.<init>(r1)
            g3.s r1 = r2.f58584a
            r0.append(r1)
            java.lang.String r1 = ", start="
            r0.append(r1)
            g3.s r1 = r2.f58585b
            r0.append(r1)
            java.lang.String r1 = ", top="
            r0.append(r1)
            g3.s r1 = r2.f58586c
            r0.append(r1)
            java.lang.String r1 = ", right="
            r0.append(r1)
            g3.s r1 = r2.f58587d
            r0.append(r1)
            java.lang.String r1 = ", end="
            r0.append(r1)
            g3.s r1 = r2.f58588e
            r0.append(r1)
            java.lang.String r1 = ", bottom="
            r0.append(r1)
            g3.s r2 = r2.f58589f
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f19273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f19274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f19275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f19276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f19277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f19278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.Object f19279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f19280h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.String f19281i;

    public d0(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.util.List<Sa.O> r7, java.lang.String r8, java.lang.String r9) {
            r0 = this;
            r0.<init>()
            r0.f19273a = r1
            r0.f19274b = r2
            r0.f19275c = r3
            r0.f19276d = r4
            r0.f19277e = r5
            r0.f19278f = r6
            r0.f19279g = r7
            r0.f19280h = r8
            r0.f19281i = r9
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            goto L70
        L4:
            boolean r0 = r3 instanceof Sa.d0
            if (r0 != 0) goto La
            goto L6e
        La:
            Sa.d0 r3 = (Sa.d0) r3
            java.lang.String r0 = r3.f19273a
            java.lang.String r1 = r2.f19273a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L17
            goto L6e
        L17:
            java.lang.String r0 = r2.f19274b
            java.lang.String r1 = r3.f19274b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L22
            goto L6e
        L22:
            java.lang.String r0 = r2.f19275c
            java.lang.String r1 = r3.f19275c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2d
            goto L6e
        L2d:
            java.lang.String r0 = r2.f19276d
            java.lang.String r1 = r3.f19276d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L38
            goto L6e
        L38:
            java.lang.String r0 = r2.f19277e
            java.lang.String r1 = r3.f19277e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L43
            goto L6e
        L43:
            java.lang.String r0 = r2.f19278f
            java.lang.String r1 = r3.f19278f
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L4e
            goto L6e
        L4e:
            java.lang.Object r0 = r2.f19279g
            java.lang.Object r1 = r3.f19279g
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L59
            goto L6e
        L59:
            java.lang.String r0 = r2.f19280h
            java.lang.String r1 = r3.f19280h
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L64
            goto L6e
        L64:
            java.lang.String r2 = r2.f19281i
            java.lang.String r3 = r3.f19281i
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L70
        L6e:
            r2 = 0
            return r2
        L70:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.String r1 = r3.f19273a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            java.lang.String r2 = r3.f19274b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r3.f19275c
            if (r2 != 0) goto L20
            r2 = r0
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r3.f19276d
            if (r2 != 0) goto L2d
            r2 = r0
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r3.f19277e
            if (r2 != 0) goto L3a
            r2 = r0
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r2 = r3.f19278f
            if (r2 != 0) goto L47
            r2 = r0
            goto L4b
        L47:
            int r2 = r2.hashCode()
        L4b:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Object r2 = r3.f19279g
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            int r2 = r2 * 31
            java.lang.String r1 = r3.f19280h
            if (r1 != 0) goto L5d
            r1 = r0
            goto L61
        L5d:
            int r1 = r1.hashCode()
        L61:
            int r2 = r2 + r1
            int r2 = r2 * 31
            java.lang.String r3 = r3.f19281i
            if (r3 != 0) goto L69
            goto L6d
        L69:
            int r0 = r3.hashCode()
        L6d:
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SubscriptionDetailUIData(primaryText="
            r0.<init>(r1)
            java.lang.String r1 = r2.f19273a
            r0.append(r1)
            java.lang.String r1 = ", secondaryText="
            r0.append(r1)
            java.lang.String r1 = r2.f19274b
            r0.append(r1)
            java.lang.String r1 = ", descriptionText="
            r0.append(r1)
            java.lang.String r1 = r2.f19275c
            r0.append(r1)
            java.lang.String r1 = ", tertiaryText="
            r0.append(r1)
            java.lang.String r1 = r2.f19276d
            r0.append(r1)
            java.lang.String r1 = ", explanationText="
            r0.append(r1)
            java.lang.String r1 = r2.f19277e
            r0.append(r1)
            java.lang.String r1 = ", renewalTitle="
            r0.append(r1)
            java.lang.String r1 = r2.f19278f
            r0.append(r1)
            java.lang.String r1 = ", renewalOptionUIItems="
            r0.append(r1)
            java.lang.Object r1 = r2.f19279g
            r0.append(r1)
            java.lang.String r1 = ", cancelButtonTitle="
            r0.append(r1)
            java.lang.String r1 = r2.f19280h
            r0.append(r1)
            java.lang.String r1 = ", cancelDescriptionHtml="
            r0.append(r1)
            java.lang.String r2 = r2.f19281i
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}

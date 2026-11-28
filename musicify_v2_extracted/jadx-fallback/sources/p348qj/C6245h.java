package p348qj;

/* JADX INFO: renamed from: qj.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6245h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p021aj.c f74431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Yi.b f74432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p021aj.a f74433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ei.b0 f74434d;

    public C6245h(p021aj.c r2, Yi.b r3, p021aj.a r4, Ei.b0 r5) {
            r1 = this;
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "classProto"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "metadataVersion"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "sourceElement"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f74431a = r2
            r1.f74432b = r3
            r1.f74433c = r4
            r1.f74434d = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p348qj.C6245h
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            qj.h r5 = (p348qj.C6245h) r5
            aj.c r1 = r5.f74431a
            aj.c r3 = r4.f74431a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            Yi.b r1 = r4.f74432b
            Yi.b r3 = r5.f74432b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            aj.a r1 = r4.f74433c
            aj.a r3 = r5.f74433c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            Ei.b0 r4 = r4.f74434d
            Ei.b0 r5 = r5.f74434d
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            aj.c r0 = r2.f74431a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            Yi.b r1 = r2.f74432b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            aj.a r0 = r2.f74433c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            Ei.b0 r2 = r2.f74434d
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ClassData(nameResolver="
            r0.<init>(r1)
            aj.c r1 = r2.f74431a
            r0.append(r1)
            java.lang.String r1 = ", classProto="
            r0.append(r1)
            Yi.b r1 = r2.f74432b
            r0.append(r1)
            java.lang.String r1 = ", metadataVersion="
            r0.append(r1)
            aj.a r1 = r2.f74433c
            r0.append(r1)
            java.lang.String r1 = ", sourceElement="
            r0.append(r1)
            Ei.b0 r2 = r2.f74434d
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

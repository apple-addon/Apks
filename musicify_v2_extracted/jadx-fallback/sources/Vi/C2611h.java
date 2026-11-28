package Vi;

/* JADX INFO: renamed from: Vi.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2611h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Vi.C2611h f24315e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vi.EnumC2614k f24316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Vi.EnumC2612i f24317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f24319d;

    static {
            Vi.h r0 = new Vi.h
            r1 = 0
            r2 = 0
            r0.<init>(r1, r2)
            Vi.C2611h.f24315e = r0
            return
    }

    public C2611h(Vi.EnumC2614k r1, Vi.EnumC2612i r2, boolean r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f24316a = r1
            r0.f24317b = r2
            r0.f24318c = r3
            r0.f24319d = r4
            return
    }

    public /* synthetic */ C2611h(Vi.EnumC2614k r3, boolean r4) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r1, r4, r0)
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Vi.C2611h
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Vi.h r5 = (Vi.C2611h) r5
            Vi.k r1 = r5.f24316a
            Vi.k r3 = r4.f24316a
            if (r3 == r1) goto L13
            return r2
        L13:
            Vi.i r1 = r4.f24317b
            Vi.i r3 = r5.f24317b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            boolean r1 = r4.f24318c
            boolean r3 = r5.f24318c
            if (r1 == r3) goto L21
            return r2
        L21:
            boolean r4 = r4.f24319d
            boolean r5 = r5.f24319d
            if (r4 == r5) goto L28
            return r2
        L28:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            Vi.k r1 = r4.f24316a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 31
            int r1 = r1 * r2
            Vi.i r3 = r4.f24317b
            if (r3 != 0) goto L13
            goto L17
        L13:
            int r0 = r3.hashCode()
        L17:
            int r1 = r1 + r0
            int r1 = r1 * r2
            boolean r0 = r4.f24318c
            int r0 = F9.j.b(r1, r2, r0)
            boolean r4 = r4.f24319d
            int r4 = java.lang.Boolean.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "JavaTypeQualifiers(nullability="
            r0.<init>(r1)
            Vi.k r1 = r2.f24316a
            r0.append(r1)
            java.lang.String r1 = ", mutability="
            r0.append(r1)
            Vi.i r1 = r2.f24317b
            r0.append(r1)
            java.lang.String r1 = ", definitelyNotNull="
            r0.append(r1)
            boolean r1 = r2.f24318c
            r0.append(r1)
            java.lang.String r1 = ", isNullabilityQualifierForWarning="
            r0.append(r1)
            boolean r2 = r2.f24319d
            r1 = 41
            java.lang.String r2 = I8.a.a(r0, r2, r1)
            return r2
    }
}

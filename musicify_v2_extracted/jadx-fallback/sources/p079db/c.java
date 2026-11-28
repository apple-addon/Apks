package p079db;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f56696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f56697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f56698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f56699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f56700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f56701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f56702g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f56703h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f56704i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f56705j;

    public c(java.lang.String r2, java.lang.String r3, boolean r4, java.util.List<java.lang.String> r5, boolean r6, java.lang.String r7, java.lang.String r8, boolean r9, boolean r10, boolean r11) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "handle"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f56696a = r2
            r1.f56697b = r3
            r1.f56698c = r4
            r1.f56699d = r5
            r1.f56700e = r6
            r1.f56701f = r7
            r1.f56702g = r8
            r1.f56703h = r9
            r1.f56704i = r10
            r1.f56705j = r11
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            goto L66
        L4:
            boolean r0 = r3 instanceof p079db.c
            if (r0 != 0) goto L9
            goto L64
        L9:
            db.c r3 = (p079db.c) r3
            java.lang.String r0 = r3.f56696a
            java.lang.String r1 = r2.f56696a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L16
            goto L64
        L16:
            java.lang.String r0 = r2.f56697b
            java.lang.String r1 = r3.f56697b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L21
            goto L64
        L21:
            boolean r0 = r2.f56698c
            boolean r1 = r3.f56698c
            if (r0 == r1) goto L28
            goto L64
        L28:
            java.lang.Object r0 = r2.f56699d
            java.lang.Object r1 = r3.f56699d
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L33
            goto L64
        L33:
            boolean r0 = r2.f56700e
            boolean r1 = r3.f56700e
            if (r0 == r1) goto L3a
            goto L64
        L3a:
            java.lang.String r0 = r2.f56701f
            java.lang.String r1 = r3.f56701f
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L45
            goto L64
        L45:
            java.lang.String r0 = r2.f56702g
            java.lang.String r1 = r3.f56702g
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L50
            goto L64
        L50:
            boolean r0 = r2.f56703h
            boolean r1 = r3.f56703h
            if (r0 == r1) goto L57
            goto L64
        L57:
            boolean r0 = r2.f56704i
            boolean r1 = r3.f56704i
            if (r0 == r1) goto L5e
            goto L64
        L5e:
            boolean r2 = r2.f56705j
            boolean r3 = r3.f56705j
            if (r2 == r3) goto L66
        L64:
            r2 = 0
            return r2
        L66:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f56696a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f56697b
            int r0 = J3.C.a(r0, r1, r2)
            boolean r2 = r3.f56698c
            int r0 = F9.j.b(r0, r1, r2)
            java.lang.Object r2 = r3.f56699d
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            boolean r0 = r3.f56700e
            int r0 = F9.j.b(r2, r1, r0)
            java.lang.String r2 = r3.f56701f
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.f56702g
            int r0 = J3.C.a(r0, r1, r2)
            boolean r2 = r3.f56703h
            int r0 = F9.j.b(r0, r1, r2)
            boolean r2 = r3.f56704i
            int r0 = F9.j.b(r0, r1, r2)
            boolean r3 = r3.f56705j
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EditProfileSaveRequest(name="
            r0.<init>(r1)
            java.lang.String r1 = r2.f56696a
            r0.append(r1)
            java.lang.String r1 = ", handle="
            r0.append(r1)
            java.lang.String r1 = r2.f56697b
            r0.append(r1)
            java.lang.String r1 = ", isPrivate="
            r0.append(r1)
            boolean r1 = r2.f56698c
            r0.append(r1)
            java.lang.String r1 = ", orderedSharedPlaylistIds="
            r0.append(r1)
            java.lang.Object r1 = r2.f56699d
            r0.append(r1)
            java.lang.String r1 = ", showOnProfile="
            r0.append(r1)
            boolean r1 = r2.f56700e
            r0.append(r1)
            java.lang.String r1 = ", originalName="
            r0.append(r1)
            java.lang.String r1 = r2.f56701f
            r0.append(r1)
            java.lang.String r1 = ", originalHandle="
            r0.append(r1)
            java.lang.String r1 = r2.f56702g
            r0.append(r1)
            java.lang.String r1 = ", privacyChanged="
            r0.append(r1)
            boolean r1 = r2.f56703h
            r0.append(r1)
            java.lang.String r1 = ", playlistsChanged="
            r0.append(r1)
            boolean r1 = r2.f56704i
            r0.append(r1)
            java.lang.String r1 = ", showOnProfileChanged="
            r0.append(r1)
            boolean r2 = r2.f56705j
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}

package p398t8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f76161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f76162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f76163c;

    public b(com.apple.android.music.model.BaseContentItem r4) {
            r3 = this;
            r3.<init>()
            if (r4 == 0) goto L22
            java.lang.String r0 = r4.getId()
            r3.f76162b = r0
            long r1 = r4.getPersistentId()
            r3.f76163c = r1
            r4.getContentType()
            if (r0 == 0) goto L1f
            boolean r4 = r0.isEmpty()
            if (r4 == 0) goto L1d
            goto L1f
        L1d:
            r4 = 0
            goto L20
        L1f:
            r4 = 1
        L20:
            r3.f76161a = r4
        L22:
            return
    }

    public b(java.lang.String r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f76162b = r1
            r0.f76163c = r2
            if (r1 == 0) goto L12
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L10
            goto L12
        L10:
            r1 = 0
            goto L13
        L12:
            r1 = 1
        L13:
            r0.f76161a = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L28
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<t8.b> r3 = p398t8.b.class
            if (r2 == r3) goto L10
            goto L28
        L10:
            t8.b r5 = (p398t8.b) r5
            java.lang.String r2 = r5.f76162b
            if (r2 == 0) goto L1f
            java.lang.String r3 = r4.f76162b
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L1f
            return r0
        L1f:
            long r2 = r5.f76163c
            long r4 = r4.f76163c
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L28
            return r0
        L28:
            return r1
    }

    public final java.lang.String getId() {
            r2 = this;
            boolean r0 = r2.f76161a
            if (r0 == 0) goto Lb
            long r0 = r2.f76163c
            java.lang.String r2 = java.lang.String.valueOf(r0)
            return r2
        Lb:
            java.lang.String r2 = r2.f76162b
            return r2
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f76162b
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.hashCode()
        La:
            r1 = 217(0xd9, float:3.04E-43)
            int r1 = r1 + r0
            int r1 = r1 * 31
            long r2 = r4.f76163c
            int r4 = (int) r2
            int r1 = r1 + r4
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ID : "
            r0.<init>(r1)
            java.lang.String r1 = r3.getId()
            r0.append(r1)
            java.lang.String r1 = " , pId "
            r0.append(r1)
            long r1 = r3.f76163c
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            return r3
    }
}

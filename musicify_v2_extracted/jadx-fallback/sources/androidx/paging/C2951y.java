package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2951y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.paging.C2951y f32878d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.paging.AbstractC2950x f32879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.paging.AbstractC2950x f32880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.paging.AbstractC2950x f32881c;

    /* JADX INFO: renamed from: androidx.paging.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32882a = null;

        static {
                T4.D[] r0 = T4.D.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                T4.D r1 = T4.D.APPEND     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                T4.D r1 = T4.D.PREPEND     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                T4.D r1 = T4.D.REFRESH     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.paging.C2951y.a.f32882a = r0
                return
        }
    }

    static {
            androidx.paging.y r0 = new androidx.paging.y
            androidx.paging.x$c r1 = androidx.paging.AbstractC2950x.c.f32877c
            r0.<init>(r1, r1, r1)
            androidx.paging.C2951y.f32878d = r0
            return
    }

    public C2951y(androidx.paging.AbstractC2950x r2, androidx.paging.AbstractC2950x r3, androidx.paging.AbstractC2950x r4) {
            r1 = this;
            java.lang.String r0 = "refresh"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "prepend"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "append"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f32879a = r2
            r1.f32880b = r3
            r1.f32881c = r4
            boolean r1 = r2 instanceof androidx.paging.AbstractC2950x.a
            if (r1 != 0) goto L22
            boolean r1 = r4 instanceof androidx.paging.AbstractC2950x.a
            if (r1 != 0) goto L22
            boolean r1 = r3 instanceof androidx.paging.AbstractC2950x.a
        L22:
            boolean r1 = r2 instanceof androidx.paging.AbstractC2950x.c
            if (r1 == 0) goto L2c
            boolean r1 = r4 instanceof androidx.paging.AbstractC2950x.c
            if (r1 == 0) goto L2c
            boolean r1 = r3 instanceof androidx.paging.AbstractC2950x.c
        L2c:
            return
    }

    public static androidx.paging.C2951y a(androidx.paging.C2951y r3, int r4) {
            androidx.paging.x$c r0 = androidx.paging.AbstractC2950x.c.f32877c
            r1 = r4 & 1
            if (r1 == 0) goto L9
            androidx.paging.x r1 = r3.f32879a
            goto La
        L9:
            r1 = r0
        La:
            r2 = r4 & 2
            if (r2 == 0) goto L11
            androidx.paging.x r2 = r3.f32880b
            goto L12
        L11:
            r2 = r0
        L12:
            r4 = r4 & 4
            if (r4 == 0) goto L18
            androidx.paging.x r0 = r3.f32881c
        L18:
            r3.getClass()
            java.lang.String r3 = "refresh"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "prepend"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "append"
            kotlin.jvm.internal.l.g(r0, r3)
            androidx.paging.y r3 = new androidx.paging.y
            r3.<init>(r1, r2, r0)
            return r3
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.paging.C2951y
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.paging.y r5 = (androidx.paging.C2951y) r5
            androidx.paging.x r1 = r5.f32879a
            androidx.paging.x r3 = r4.f32879a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.paging.x r1 = r4.f32880b
            androidx.paging.x r3 = r5.f32880b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            androidx.paging.x r4 = r4.f32881c
            androidx.paging.x r5 = r5.f32881c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            androidx.paging.x r0 = r2.f32879a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.paging.x r1 = r2.f32880b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            androidx.paging.x r2 = r2.f32881c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LoadStates(refresh="
            r0.<init>(r1)
            androidx.paging.x r1 = r2.f32879a
            r0.append(r1)
            java.lang.String r1 = ", prepend="
            r0.append(r1)
            androidx.paging.x r1 = r2.f32880b
            r0.append(r1)
            java.lang.String r1 = ", append="
            r0.append(r1)
            androidx.paging.x r2 = r2.f32881c
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

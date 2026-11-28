package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32834d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.paging.o0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f32835e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f32836f;

        public a(int r1, int r2, int r3, int r4, int r5, int r6) {
                r0 = this;
                r0.<init>(r3, r4, r5, r6)
                r0.f32835e = r1
                r0.f32836f = r2
                return
        }

        @Override // androidx.paging.o0
        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.paging.o0.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.paging.o0$a r5 = (androidx.paging.o0.a) r5
                int r1 = r5.f32835e
                int r3 = r4.f32835e
                if (r3 != r1) goto L31
                int r1 = r4.f32836f
                int r3 = r5.f32836f
                if (r1 != r3) goto L31
                int r1 = r5.f32831a
                int r3 = r4.f32831a
                if (r3 != r1) goto L31
                int r1 = r5.f32832b
                int r3 = r4.f32832b
                if (r3 != r1) goto L31
                int r1 = r5.f32833c
                int r3 = r4.f32833c
                if (r3 != r1) goto L31
                int r5 = r5.f32834d
                int r4 = r4.f32834d
                if (r4 != r5) goto L31
                return r0
            L31:
                return r2
        }

        @Override // androidx.paging.o0
        public final int hashCode() {
                r2 = this;
                int r0 = super.hashCode()
                int r1 = r2.f32835e
                int r1 = java.lang.Integer.hashCode(r1)
                int r1 = r1 + r0
                int r2 = r2.f32836f
                int r2 = java.lang.Integer.hashCode(r2)
                int r2 = r2 + r1
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ViewportHint.Access(\n            |    pageOffset="
                r0.<init>(r1)
                int r1 = r2.f32835e
                r0.append(r1)
                java.lang.String r1 = ",\n            |    indexInPage="
                r0.append(r1)
                int r1 = r2.f32836f
                r0.append(r1)
                java.lang.String r1 = ",\n            |    presentedItemsBefore="
                r0.append(r1)
                int r1 = r2.f32831a
                r0.append(r1)
                java.lang.String r1 = ",\n            |    presentedItemsAfter="
                r0.append(r1)
                int r1 = r2.f32832b
                r0.append(r1)
                java.lang.String r1 = ",\n            |    originalPageOffsetFirst="
                r0.append(r1)
                int r1 = r2.f32833c
                r0.append(r1)
                java.lang.String r1 = ",\n            |    originalPageOffsetLast="
                r0.append(r1)
                int r2 = r2.f32834d
                r0.append(r2)
                java.lang.String r2 = ",\n            |)"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                java.lang.String r2 = Gj.s.m(r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends androidx.paging.o0 {
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ViewportHint.Initial(\n            |    presentedItemsBefore="
                r0.<init>(r1)
                int r1 = r2.f32831a
                r0.append(r1)
                java.lang.String r1 = ",\n            |    presentedItemsAfter="
                r0.append(r1)
                int r1 = r2.f32832b
                r0.append(r1)
                java.lang.String r1 = ",\n            |    originalPageOffsetFirst="
                r0.append(r1)
                int r1 = r2.f32833c
                r0.append(r1)
                java.lang.String r1 = ",\n            |    originalPageOffsetLast="
                r0.append(r1)
                int r2 = r2.f32834d
                r0.append(r2)
                java.lang.String r2 = ",\n            |)"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                java.lang.String r2 = Gj.s.m(r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32837a = null;

        static {
                T4.D[] r0 = T4.D.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                T4.D r1 = T4.D.REFRESH     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                T4.D r1 = T4.D.PREPEND     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                T4.D r1 = T4.D.APPEND     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.paging.o0.c.f32837a = r0
                return
        }
    }

    public o0(int r1, int r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f32831a = r1
            r0.f32832b = r2
            r0.f32833c = r3
            r0.f32834d = r4
            return
    }

    public final int a(T4.D r2) {
            r1 = this;
            java.lang.String r0 = "loadType"
            kotlin.jvm.internal.l.g(r2, r0)
            int[] r0 = androidx.paging.o0.c.f32837a
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L22
            r0 = 2
            if (r2 == r0) goto L1f
            r0 = 3
            if (r2 != r0) goto L19
            int r1 = r1.f32832b
            return r1
        L19:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L1f:
            int r1 = r1.f32831a
            return r1
        L22:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Cannot get presentedItems for loadType: REFRESH"
            r1.<init>(r2)
            throw r1
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.paging.o0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.paging.o0 r5 = (androidx.paging.o0) r5
            int r1 = r5.f32831a
            int r3 = r4.f32831a
            if (r3 != r1) goto L25
            int r1 = r4.f32832b
            int r3 = r5.f32832b
            if (r1 != r3) goto L25
            int r1 = r4.f32833c
            int r3 = r5.f32833c
            if (r1 != r3) goto L25
            int r4 = r4.f32834d
            int r5 = r5.f32834d
            if (r4 != r5) goto L25
            return r0
        L25:
            return r2
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.f32831a
            int r0 = java.lang.Integer.hashCode(r0)
            int r1 = r2.f32832b
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            int r0 = r2.f32833c
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 + r1
            int r2 = r2.f32834d
            int r2 = java.lang.Integer.hashCode(r2)
            int r2 = r2 + r0
            return r2
    }
}

package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.paging.AbstractC2950x f32449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.paging.AbstractC2950x f32450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.paging.AbstractC2950x f32451c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32452a = null;

        static {
                T4.D[] r0 = T4.D.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                T4.D r1 = T4.D.REFRESH     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                T4.D r1 = T4.D.APPEND     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                T4.D r1 = T4.D.PREPEND     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.paging.B.a.f32452a = r0
                return
        }
    }

    public B() {
            r1 = this;
            r1.<init>()
            androidx.paging.x$c r0 = androidx.paging.AbstractC2950x.c.f32877c
            r1.f32449a = r0
            r1.f32450b = r0
            r1.f32451c = r0
            return
    }

    public final androidx.paging.AbstractC2950x a(T4.D r2) {
            r1 = this;
            java.lang.String r0 = "loadType"
            kotlin.jvm.internal.l.g(r2, r0)
            int[] r0 = androidx.paging.B.a.f32452a
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L22
            r0 = 2
            if (r2 == r0) goto L1f
            r0 = 3
            if (r2 != r0) goto L19
            androidx.paging.x r1 = r1.f32450b
            return r1
        L19:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L1f:
            androidx.paging.x r1 = r1.f32451c
            return r1
        L22:
            androidx.paging.x r1 = r1.f32449a
            return r1
    }

    public final void b(T4.D r2, androidx.paging.AbstractC2950x r3) {
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r3, r0)
            int[] r0 = androidx.paging.B.a.f32452a
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L27
            r0 = 2
            if (r2 == r0) goto L24
            r0 = 3
            if (r2 != r0) goto L1e
            r1.f32450b = r3
            return
        L1e:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L24:
            r1.f32451c = r3
            return
        L27:
            r1.f32449a = r3
            return
    }

    public final void c(androidx.paging.C2951y r2) {
            r1 = this;
            java.lang.String r0 = "states"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.paging.x r0 = r2.f32879a
            r1.f32449a = r0
            androidx.paging.x r0 = r2.f32881c
            r1.f32451c = r0
            androidx.paging.x r2 = r2.f32880b
            r1.f32450b = r2
            return
    }

    public final androidx.paging.C2951y d() {
            r3 = this;
            androidx.paging.y r0 = new androidx.paging.y
            androidx.paging.x r1 = r3.f32449a
            androidx.paging.x r2 = r3.f32450b
            androidx.paging.x r3 = r3.f32451c
            r0.<init>(r1, r2, r3)
            return r0
    }
}

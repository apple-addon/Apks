package Y5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y5.n.a f26778a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Y5.m {
        @Override // Y5.m
        public final int a(java.lang.Object r4) {
                r3 = this;
                boolean r3 = r4 instanceof p178i6.g
                r0 = 0
                if (r3 != 0) goto Ld
                if (r4 == 0) goto Lc
                int r3 = r4.hashCode()
                return r3
            Lc:
                return r0
            Ld:
                i6.g r4 = (p178i6.g) r4
                android.content.Context r3 = r4.f59590a
                int r3 = r3.hashCode()
                r1 = 31
                int r3 = r3 * r1
                java.lang.Object r2 = r4.f59591b
                int r2 = r2.hashCode()
                int r2 = r2 + r3
                int r2 = r2 * 29791
                java.lang.String r3 = r4.f59593d
                if (r3 == 0) goto L29
                int r0 = r3.hashCode()
            L29:
                int r2 = r2 + r0
                int r2 = r2 * r1
                android.graphics.Bitmap$Config r3 = r4.f59594e
                int r3 = r3.hashCode()
                int r3 = r3 + r2
                int r3 = r3 * 961
                java.util.List<l6.c> r0 = r4.f59596g
                int r3 = F9.i.d(r3, r1, r0)
                jk.t r0 = r4.f59598i
                java.lang.String[] r0 = r0.f61449a
                int r0 = java.util.Arrays.hashCode(r0)
                int r3 = r3 + r0
                int r3 = r3 * r1
                boolean r0 = r4.f59600k
                int r3 = F9.j.b(r3, r1, r0)
                boolean r0 = r4.l
                int r3 = F9.j.b(r3, r1, r0)
                boolean r0 = r4.f59601m
                int r3 = F9.j.b(r3, r1, r0)
                boolean r0 = r4.f59602n
                int r3 = F9.j.b(r3, r1, r0)
                i6.b r0 = r4.f59603o
                int r0 = r0.hashCode()
                int r0 = r0 + r3
                int r0 = r0 * r1
                i6.b r3 = r4.f59604p
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                int r3 = r3 * r1
                i6.b r0 = r4.f59605q
                int r0 = r0.hashCode()
                int r0 = r0 + r3
                int r0 = r0 * r1
                j6.h r3 = r4.w
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                int r3 = r3 * r1
                j6.f r0 = r4.f59611x
                int r0 = r0.hashCode()
                int r0 = r0 + r3
                int r0 = r0 * r1
                j6.c r3 = r4.f59595f
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                int r3 = r3 * r1
                i6.l r4 = r4.f59612y
                java.util.Map<java.lang.String, i6.l$b> r4 = r4.f59651a
                int r4 = r4.hashCode()
                int r4 = r4 + r3
                return r4
        }

        @Override // Y5.m
        public final boolean b(java.lang.Object r2, java.lang.Object r3) {
                r1 = this;
                if (r2 != r3) goto L4
                goto L94
            L4:
                boolean r1 = r2 instanceof p178i6.g
                if (r1 == 0) goto L98
                boolean r1 = r3 instanceof p178i6.g
                if (r1 != 0) goto Le
                goto L98
            Le:
                i6.g r2 = (p178i6.g) r2
                android.content.Context r1 = r2.f59590a
                i6.g r3 = (p178i6.g) r3
                android.content.Context r0 = r3.f59590a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
                if (r1 == 0) goto L96
                java.lang.Object r1 = r2.f59591b
                java.lang.Object r0 = r3.f59591b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
                if (r1 == 0) goto L96
                java.lang.String r1 = r2.f59593d
                java.lang.String r0 = r3.f59593d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
                if (r1 == 0) goto L96
                android.graphics.Bitmap$Config r1 = r2.f59594e
                android.graphics.Bitmap$Config r0 = r3.f59594e
                if (r1 != r0) goto L96
                java.util.List<l6.c> r1 = r2.f59596g
                java.util.List<l6.c> r0 = r3.f59596g
                boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
                if (r1 == 0) goto L96
                jk.t r1 = r2.f59598i
                jk.t r0 = r3.f59598i
                boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
                if (r1 == 0) goto L96
                boolean r1 = r2.f59600k
                boolean r0 = r3.f59600k
                if (r1 != r0) goto L96
                boolean r1 = r2.l
                boolean r0 = r3.l
                if (r1 != r0) goto L96
                boolean r1 = r2.f59601m
                boolean r0 = r3.f59601m
                if (r1 != r0) goto L96
                boolean r1 = r2.f59602n
                boolean r0 = r3.f59602n
                if (r1 != r0) goto L96
                i6.b r1 = r2.f59603o
                i6.b r0 = r3.f59603o
                if (r1 != r0) goto L96
                i6.b r1 = r2.f59604p
                i6.b r0 = r3.f59604p
                if (r1 != r0) goto L96
                i6.b r1 = r2.f59605q
                i6.b r0 = r3.f59605q
                if (r1 != r0) goto L96
                j6.h r1 = r2.w
                j6.h r0 = r3.w
                boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
                if (r1 == 0) goto L96
                j6.f r1 = r2.f59611x
                j6.f r0 = r3.f59611x
                if (r1 != r0) goto L96
                j6.c r1 = r2.f59595f
                j6.c r0 = r3.f59595f
                if (r1 != r0) goto L96
                i6.l r1 = r2.f59612y
                i6.l r2 = r3.f59612y
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 == 0) goto L96
            L94:
                r1 = 1
                return r1
            L96:
                r1 = 0
                return r1
            L98:
                boolean r1 = kotlin.jvm.internal.l.c(r2, r3)
                return r1
        }
    }

    static {
            Y5.n$a r0 = new Y5.n$a
            r0.<init>()
            Y5.n.f26778a = r0
            return
    }
}

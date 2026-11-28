package p027b3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p027b3.g {
        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L3
                goto L24
            L3:
                if (r2 == 0) goto La
                java.lang.Class r1 = r2.getClass()
                goto Lb
            La:
                r1 = 0
            Lb:
                java.lang.Class<b3.g$a> r0 = b3.g.a.class
                boolean r1 = r0.equals(r1)
                if (r1 != 0) goto L14
                goto L22
            L14:
                java.lang.String r1 = "null cannot be cast to non-null type androidx.glance.appwidget.lazy.GridCells.Adaptive"
                kotlin.jvm.internal.l.e(r2, r1)
                b3.g$a r2 = (b3.g.a) r2
                r1 = 0
                boolean r1 = O1.f.e(r1, r1)
                if (r1 != 0) goto L24
            L22:
                r1 = 0
                return r1
            L24:
                r1 = 1
                return r1
        }

        public final int hashCode() {
                r0 = this;
                r0 = 0
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p027b3.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35008a;

        public b(int r1) {
                r0 = this;
                r0.<init>()
                r0.f35008a = r1
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L23
            L3:
                if (r3 == 0) goto La
                java.lang.Class r0 = r3.getClass()
                goto Lb
            La:
                r0 = 0
            Lb:
                java.lang.Class<b3.g$b> r1 = b3.g.b.class
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L14
                goto L21
            L14:
                java.lang.String r0 = "null cannot be cast to non-null type androidx.glance.appwidget.lazy.GridCells.Fixed"
                kotlin.jvm.internal.l.e(r3, r0)
                b3.g$b r3 = (b3.g.b) r3
                int r2 = r2.f35008a
                int r3 = r3.f35008a
                if (r2 == r3) goto L23
            L21:
                r2 = 0
                return r2
            L23:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r0 = this;
                int r0 = r0.f35008a
                return r0
        }
    }
}

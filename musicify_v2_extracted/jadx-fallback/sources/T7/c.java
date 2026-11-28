package T7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p238l6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T7.c.a f21162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f21163b;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<T7.c.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ T7.c.a[] $VALUES = null;
        public static final T7.c.a BOTTOM = null;
        public static final T7.c.a CENTER = null;
        public static final T7.c.a TOP = null;

        static {
                T7.c$a r0 = new T7.c$a
                java.lang.String r1 = "TOP"
                r2 = 0
                r0.<init>(r1, r2)
                T7.c.a.TOP = r0
                T7.c$a r1 = new T7.c$a
                java.lang.String r2 = "CENTER"
                r3 = 1
                r1.<init>(r2, r3)
                T7.c.a.CENTER = r1
                T7.c$a r2 = new T7.c$a
                java.lang.String r3 = "BOTTOM"
                r4 = 2
                r2.<init>(r3, r4)
                T7.c.a.BOTTOM = r2
                T7.c$a[] r0 = new T7.c.a[]{r0, r1, r2}
                T7.c.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                T7.c.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static T7.c.a valueOf(java.lang.String r1) {
                java.lang.Class<T7.c$a> r0 = T7.c.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                T7.c$a r1 = (T7.c.a) r1
                return r1
        }

        public static T7.c.a[] values() {
                T7.c$a[] r0 = T7.c.a.$VALUES
                java.lang.Object r0 = r0.clone()
                T7.c$a[] r0 = (T7.c.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21164a = null;

        static {
                T7.c$a[] r0 = T7.c.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                T7.c$a r1 = T7.c.a.TOP     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                T7.c$a r1 = T7.c.a.CENTER     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                T7.c$a r1 = T7.c.a.BOTTOM     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                T7.c.b.f21164a = r0
                return
        }
    }

    public c() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public c(int r3) {
            r2 = this;
            T7.c$a r3 = T7.c.a.CENTER
            java.lang.String r0 = "cropType"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.f21162a = r3
            java.lang.Class<T7.c> r0 = T7.c.class
            java.lang.String r0 = r0.getName()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "-"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r2.f21163b = r3
            return
    }

    @Override // p238l6.c
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f21163b
            return r0
    }

    @Override // p238l6.c
    public final android.graphics.Bitmap b(android.graphics.Bitmap r8, p198j6.g r9) {
            r7 = this;
            j6.a r0 = r9.f60225a
            boolean r1 = r0 instanceof p198j6.a.C0719a
            if (r1 == 0) goto Lb
            j6.a$a r0 = (p198j6.a.C0719a) r0
            int r0 = r0.f60219a
            goto Lf
        Lb:
            int r0 = r8.getWidth()
        Lf:
            j6.a r9 = r9.f60226b
            boolean r1 = r9 instanceof p198j6.a.C0719a
            if (r1 == 0) goto L1a
            j6.a$a r9 = (p198j6.a.C0719a) r9
            int r9 = r9.f60219a
            goto L1e
        L1a:
            int r9 = r8.getHeight()
        L1e:
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r0, r9, r1)
            float r0 = (float) r0
            int r2 = r8.getWidth()
            float r2 = (float) r2
            float r2 = r0 / r2
            float r9 = (float) r9
            int r3 = r8.getHeight()
            float r3 = (float) r3
            float r3 = r9 / r3
            float r2 = java.lang.Math.max(r2, r3)
            int r3 = r8.getWidth()
            float r3 = (float) r3
            float r3 = r3 * r2
            int r4 = r8.getHeight()
            float r4 = (float) r4
            float r2 = r2 * r4
            float r0 = r0 - r3
            r4 = 2
            float r5 = (float) r4
            float r0 = r0 / r5
            int[] r6 = T7.c.b.f21164a
            T7.c$a r7 = r7.f21162a
            int r7 = r7.ordinal()
            r7 = r6[r7]
            r6 = 1
            if (r7 == r6) goto L65
            if (r7 == r4) goto L62
            r4 = 3
            if (r7 != r4) goto L5c
            float r9 = r9 - r2
            goto L66
        L5c:
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
        L62:
            float r9 = r9 - r2
            float r9 = r9 / r5
            goto L66
        L65:
            r9 = 0
        L66:
            android.graphics.RectF r7 = new android.graphics.RectF
            float r3 = r3 + r0
            float r2 = r2 + r9
            r7.<init>(r0, r9, r3, r2)
            android.graphics.Canvas r9 = new android.graphics.Canvas
            r9.<init>(r1)
            r0 = 0
            r9.drawBitmap(r8, r0, r7, r0)
            return r1
    }
}

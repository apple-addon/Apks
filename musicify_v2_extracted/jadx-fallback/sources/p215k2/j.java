package p215k2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Bundle f61766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.core.graphics.drawable.IconCompat f61767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p215k2.v[] f61768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f61769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f61770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @java.lang.Deprecated
    public final int f61771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.CharSequence f61772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.app.PendingIntent f61773h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.core.graphics.drawable.IconCompat f61774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.CharSequence f61775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.app.PendingIntent f61776c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f61777d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.os.Bundle f61778e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.util.ArrayList<p215k2.v> f61779f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f61780g;

        public a(int r3, android.app.PendingIntent r4, java.lang.String r5) {
                r2 = this;
                r0 = 0
                if (r3 != 0) goto L4
                goto La
            L4:
                java.lang.String r1 = ""
                androidx.core.graphics.drawable.IconCompat r0 = androidx.core.graphics.drawable.IconCompat.c(r0, r1, r3)
            La:
                android.os.Bundle r3 = new android.os.Bundle
                r3.<init>()
                r2.<init>(r0, r5, r4, r3)
                return
        }

        public a(androidx.core.graphics.drawable.IconCompat r2, java.lang.CharSequence r3, android.app.PendingIntent r4, android.os.Bundle r5) {
                r1 = this;
                r1.<init>()
                r0 = 1
                r1.f61777d = r0
                r1.f61780g = r0
                r1.f61774a = r2
                java.lang.CharSequence r2 = p215k2.m.b(r3)
                r1.f61775b = r2
                r1.f61776c = r4
                r1.f61778e = r5
                r2 = 0
                r1.f61779f = r2
                r1.f61777d = r0
                r1.f61780g = r0
                return
        }

        public final p215k2.j a() {
                r13 = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.ArrayList<k2.v> r2 = r13.f61779f
                if (r2 == 0) goto L25
                java.util.Iterator r2 = r2.iterator()
            L12:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L25
                java.lang.Object r3 = r2.next()
                k2.v r3 = (p215k2.v) r3
                r3.getClass()
                r1.add(r3)
                goto L12
            L25:
                boolean r2 = r0.isEmpty()
                r3 = 0
                if (r2 == 0) goto L2e
                r10 = r3
                goto L3b
            L2e:
                int r2 = r0.size()
                k2.v[] r2 = new p215k2.v[r2]
                java.lang.Object[] r0 = r0.toArray(r2)
                k2.v[] r0 = (p215k2.v[]) r0
                r10 = r0
            L3b:
                boolean r0 = r1.isEmpty()
                if (r0 == 0) goto L43
            L41:
                r9 = r3
                goto L51
            L43:
                int r0 = r1.size()
                k2.v[] r0 = new p215k2.v[r0]
                java.lang.Object[] r0 = r1.toArray(r0)
                r3 = r0
                k2.v[] r3 = (p215k2.v[]) r3
                goto L41
            L51:
                k2.j r4 = new k2.j
                boolean r11 = r13.f61777d
                boolean r12 = r13.f61780g
                androidx.core.graphics.drawable.IconCompat r5 = r13.f61774a
                java.lang.CharSequence r6 = r13.f61775b
                android.app.PendingIntent r7 = r13.f61776c
                android.os.Bundle r8 = r13.f61778e
                r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
                return r4
        }
    }

    public j(int r3, android.app.PendingIntent r4, java.lang.String r5) {
            r2 = this;
            r0 = 0
            if (r3 != 0) goto L4
            goto La
        L4:
            java.lang.String r1 = ""
            androidx.core.graphics.drawable.IconCompat r0 = androidx.core.graphics.drawable.IconCompat.c(r0, r1, r3)
        La:
            r2.<init>(r0, r5, r4)
            return
    }

    public j(androidx.core.graphics.drawable.IconCompat r10, java.lang.CharSequence r11, android.app.PendingIntent r12) {
            r9 = this;
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            r7 = 1
            r8 = 1
            r5 = 0
            r6 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public j(androidx.core.graphics.drawable.IconCompat r2, java.lang.CharSequence r3, android.app.PendingIntent r4, android.os.Bundle r5, p215k2.v[] r6, p215k2.v[] r7, boolean r8, boolean r9) {
            r1 = this;
            r1.<init>()
            r7 = 1
            r1.f61770e = r7
            r1.f61767b = r2
            if (r2 == 0) goto L17
            int r7 = r2.f()
            r0 = 2
            if (r7 != r0) goto L17
            int r2 = r2.d()
            r1.f61771f = r2
        L17:
            java.lang.CharSequence r2 = p215k2.m.b(r3)
            r1.f61772g = r2
            r1.f61773h = r4
            if (r5 == 0) goto L22
            goto L27
        L22:
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
        L27:
            r1.f61766a = r5
            r1.f61768c = r6
            r1.f61769d = r8
            r1.f61770e = r9
            return
    }
}

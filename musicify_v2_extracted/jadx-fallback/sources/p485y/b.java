package p485y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p485y.b f84176b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f84177a;

    static {
            r0 = 1
            r1 = 2
            int[] r0 = new int[]{r0, r1}
            y.b r1 = new y.b
            r1.<init>(r0)
            p485y.b.f84176b = r1
            return
    }

    public b(int[] r1) {
            r0 = this;
            r0.<init>()
            r0.f84177a = r1
            return
    }

    public final void a(androidx.car.app.model.CarIcon r5) {
            r4 = this;
            if (r5 == 0) goto L5d
            int r0 = r5.getType()
            r1 = 1
            if (r0 == r1) goto La
            goto L5d
        La:
            androidx.core.graphics.drawable.IconCompat r5 = r5.getIcon()
            if (r5 == 0) goto L55
            int r0 = r5.f()
            int[] r4 = r4.f84177a
            int r1 = r4.length
            r2 = 0
        L18:
            if (r2 >= r1) goto L49
            r3 = r4[r2]
            if (r0 != r3) goto L46
            r4 = 4
            if (r0 != r4) goto L5d
            android.net.Uri r4 = r5.g()
            java.lang.String r4 = r4.getScheme()
            java.lang.String r0 = "content"
            boolean r4 = r0.equalsIgnoreCase(r4)
            if (r4 == 0) goto L32
            goto L5d
        L32:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported URI scheme for: "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.<init>(r5)
            throw r4
        L46:
            int r2 = r2 + 1
            goto L18
        L49:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Custom icon type is not allowed: "
            java.lang.String r5 = F9.c.a(r0, r5)
            r4.<init>(r5)
            throw r4
        L55:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Custom icon does not have a backing IconCompat"
            r4.<init>(r5)
            throw r4
        L5d:
            return
    }
}

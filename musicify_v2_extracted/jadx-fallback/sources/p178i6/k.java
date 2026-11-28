package p178i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f59636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.graphics.Bitmap.Config f59637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.graphics.ColorSpace f59638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p198j6.g f59639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p198j6.f f59640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f59641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f59642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f59643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.String f59644i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final jk.t f59645j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p178i6.p f59646k;
    public final p178i6.l l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p178i6.b f59647m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p178i6.b f59648n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p178i6.b f59649o;

    public k(android.content.Context r1, android.graphics.Bitmap.Config r2, android.graphics.ColorSpace r3, p198j6.g r4, p198j6.f r5, boolean r6, boolean r7, boolean r8, java.lang.String r9, jk.t r10, p178i6.p r11, p178i6.l r12, p178i6.b r13, p178i6.b r14, p178i6.b r15) {
            r0 = this;
            r0.<init>()
            r0.f59636a = r1
            r0.f59637b = r2
            r0.f59638c = r3
            r0.f59639d = r4
            r0.f59640e = r5
            r0.f59641f = r6
            r0.f59642g = r7
            r0.f59643h = r8
            r0.f59644i = r9
            r0.f59645j = r10
            r0.f59646k = r11
            r0.l = r12
            r0.f59647m = r13
            r0.f59648n = r14
            r0.f59649o = r15
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p178i6.k
            if (r1 == 0) goto L81
            i6.k r4 = (p178i6.k) r4
            android.content.Context r1 = r4.f59636a
            android.content.Context r2 = r3.f59636a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L81
            android.graphics.Bitmap$Config r1 = r3.f59637b
            android.graphics.Bitmap$Config r2 = r4.f59637b
            if (r1 != r2) goto L81
            android.graphics.ColorSpace r1 = r3.f59638c
            android.graphics.ColorSpace r2 = r4.f59638c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L81
            j6.g r1 = r3.f59639d
            j6.g r2 = r4.f59639d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L81
            j6.f r1 = r3.f59640e
            j6.f r2 = r4.f59640e
            if (r1 != r2) goto L81
            boolean r1 = r3.f59641f
            boolean r2 = r4.f59641f
            if (r1 != r2) goto L81
            boolean r1 = r3.f59642g
            boolean r2 = r4.f59642g
            if (r1 != r2) goto L81
            boolean r1 = r3.f59643h
            boolean r2 = r4.f59643h
            if (r1 != r2) goto L81
            java.lang.String r1 = r3.f59644i
            java.lang.String r2 = r4.f59644i
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L81
            jk.t r1 = r3.f59645j
            jk.t r2 = r4.f59645j
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L81
            i6.p r1 = r3.f59646k
            i6.p r2 = r4.f59646k
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L81
            i6.l r1 = r3.l
            i6.l r2 = r4.l
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L81
            i6.b r1 = r3.f59647m
            i6.b r2 = r4.f59647m
            if (r1 != r2) goto L81
            i6.b r1 = r3.f59648n
            i6.b r2 = r4.f59648n
            if (r1 != r2) goto L81
            i6.b r3 = r3.f59649o
            i6.b r4 = r4.f59649o
            if (r3 != r4) goto L81
            return r0
        L81:
            r3 = 0
            return r3
    }

    public final int hashCode() {
            r4 = this;
            android.content.Context r0 = r4.f59636a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            android.graphics.Bitmap$Config r2 = r4.f59637b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            r0 = 0
            android.graphics.ColorSpace r3 = r4.f59638c
            if (r3 == 0) goto L1b
            int r3 = r3.hashCode()
            goto L1c
        L1b:
            r3 = r0
        L1c:
            int r2 = r2 + r3
            int r2 = r2 * r1
            j6.g r3 = r4.f59639d
            int r3 = r3.hashCode()
            int r3 = r3 + r2
            int r3 = r3 * r1
            j6.f r2 = r4.f59640e
            int r2 = r2.hashCode()
            int r2 = r2 + r3
            int r2 = r2 * r1
            boolean r3 = r4.f59641f
            int r2 = F9.j.b(r2, r1, r3)
            boolean r3 = r4.f59642g
            int r2 = F9.j.b(r2, r1, r3)
            boolean r3 = r4.f59643h
            int r2 = F9.j.b(r2, r1, r3)
            java.lang.String r3 = r4.f59644i
            if (r3 == 0) goto L48
            int r0 = r3.hashCode()
        L48:
            int r2 = r2 + r0
            int r2 = r2 * r1
            jk.t r0 = r4.f59645j
            java.lang.String[] r0 = r0.f61449a
            int r0 = java.util.Arrays.hashCode(r0)
            int r2 = r2 + r0
            int r2 = r2 * r1
            i6.p r0 = r4.f59646k
            java.util.Map<java.lang.Class<?>, java.lang.Object> r0 = r0.f59665a
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            i6.l r2 = r4.l
            java.util.Map<java.lang.String, i6.l$b> r2 = r2.f59651a
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            i6.b r0 = r4.f59647m
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            i6.b r2 = r4.f59648n
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            i6.b r4 = r4.f59649o
            int r4 = r4.hashCode()
            int r4 = r4 + r2
            return r4
    }
}

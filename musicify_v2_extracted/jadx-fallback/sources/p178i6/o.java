package p178i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends p178i6.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f59657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p178i6.g f59658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z5.f f59659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g6.b.a f59660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f59661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f59662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f59663g;

    public o(android.graphics.drawable.Drawable r1, p178i6.g r2, Z5.f r3, g6.b.a r4, java.lang.String r5, boolean r6, boolean r7) {
            r0 = this;
            r0.<init>()
            r0.f59657a = r1
            r0.f59658b = r2
            r0.f59659c = r3
            r0.f59660d = r4
            r0.f59661e = r5
            r0.f59662f = r6
            r0.f59663g = r7
            return
    }

    @Override // p178i6.h
    public final android.graphics.drawable.Drawable a() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f59657a
            return r0
    }

    @Override // p178i6.h
    public final p178i6.g b() {
            r0 = this;
            i6.g r0 = r0.f59658b
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p178i6.o
            if (r1 == 0) goto L45
            i6.o r4 = (p178i6.o) r4
            android.graphics.drawable.Drawable r1 = r4.f59657a
            android.graphics.drawable.Drawable r2 = r3.f59657a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L45
            i6.g r1 = r4.f59658b
            i6.g r2 = r3.f59658b
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L45
            Z5.f r1 = r3.f59659c
            Z5.f r2 = r4.f59659c
            if (r1 != r2) goto L45
            g6.b$a r1 = r3.f59660d
            g6.b$a r2 = r4.f59660d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L45
            java.lang.String r1 = r3.f59661e
            java.lang.String r2 = r4.f59661e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L45
            boolean r1 = r3.f59662f
            boolean r2 = r4.f59662f
            if (r1 != r2) goto L45
            boolean r3 = r3.f59663g
            boolean r4 = r4.f59663g
            if (r3 != r4) goto L45
            return r0
        L45:
            r3 = 0
            return r3
    }

    public final int hashCode() {
            r4 = this;
            android.graphics.drawable.Drawable r0 = r4.f59657a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            i6.g r2 = r4.f59658b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            Z5.f r0 = r4.f59659c
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            r2 = 0
            g6.b$a r3 = r4.f59660d
            if (r3 == 0) goto L23
            int r3 = r3.hashCode()
            goto L24
        L23:
            r3 = r2
        L24:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f59661e
            if (r3 == 0) goto L2e
            int r2 = r3.hashCode()
        L2e:
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r4.f59662f
            int r0 = F9.j.b(r0, r1, r2)
            boolean r4 = r4.f59663g
            int r4 = java.lang.Boolean.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }
}

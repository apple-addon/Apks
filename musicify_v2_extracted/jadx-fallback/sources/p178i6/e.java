package p178i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends p178i6.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f59580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p178i6.g f59581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Throwable f59582c;

    public e(android.graphics.drawable.Drawable r1, p178i6.g r2, java.lang.Throwable r3) {
            r0 = this;
            r0.<init>()
            r0.f59580a = r1
            r0.f59581b = r2
            r0.f59582c = r3
            return
    }

    @Override // p178i6.h
    public final android.graphics.drawable.Drawable a() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f59580a
            return r0
    }

    @Override // p178i6.h
    public final p178i6.g b() {
            r0 = this;
            i6.g r0 = r0.f59581b
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p178i6.e
            if (r1 == 0) goto L29
            i6.e r4 = (p178i6.e) r4
            android.graphics.drawable.Drawable r1 = r4.f59580a
            android.graphics.drawable.Drawable r2 = r3.f59580a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L29
            i6.g r1 = r4.f59581b
            i6.g r2 = r3.f59581b
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L29
            java.lang.Throwable r3 = r3.f59582c
            java.lang.Throwable r4 = r4.f59582c
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L29
            return r0
        L29:
            r3 = 0
            return r3
    }

    public final int hashCode() {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f59580a
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            goto La
        L9:
            r0 = 0
        La:
            int r0 = r0 * 31
            i6.g r1 = r2.f59581b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.lang.Throwable r2 = r2.f59582c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }
}

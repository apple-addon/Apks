package p052c6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends p052c6.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f36574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f36575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z5.f f36576c;

    public f(android.graphics.drawable.Drawable r1, boolean r2, Z5.f r3) {
            r0 = this;
            r0.<init>()
            r0.f36574a = r1
            r0.f36575b = r2
            r0.f36576c = r3
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p052c6.f
            if (r1 == 0) goto L21
            c6.f r4 = (p052c6.f) r4
            android.graphics.drawable.Drawable r1 = r4.f36574a
            android.graphics.drawable.Drawable r2 = r3.f36574a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L21
            boolean r1 = r3.f36575b
            boolean r2 = r4.f36575b
            if (r1 != r2) goto L21
            Z5.f r3 = r3.f36576c
            Z5.f r4 = r4.f36576c
            if (r3 != r4) goto L21
            return r0
        L21:
            r3 = 0
            return r3
    }

    public final int hashCode() {
            r3 = this;
            android.graphics.drawable.Drawable r0 = r3.f36574a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f36575b
            int r0 = F9.j.b(r0, r1, r2)
            Z5.f r3 = r3.f36576c
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }
}

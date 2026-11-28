package p198j6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements p198j6.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f60221a;

    public b(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f60221a = r1
            return
    }

    @Override // p198j6.h
    public final java.lang.Object a(X5.k r1) {
            r0 = this;
            android.content.Context r0 = r0.f60221a
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r1 = r0.widthPixels
            int r0 = r0.heightPixels
            int r0 = java.lang.Math.max(r1, r0)
            j6.a$a r1 = new j6.a$a
            r1.<init>(r0)
            j6.g r0 = new j6.g
            r0.<init>(r1, r1)
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof p198j6.b
            if (r1 == 0) goto L15
            j6.b r3 = (p198j6.b) r3
            android.content.Context r3 = r3.f60221a
            android.content.Context r2 = r2.f60221a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L15
            return r0
        L15:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r0 = this;
            android.content.Context r0 = r0.f60221a
            int r0 = r0.hashCode()
            return r0
    }
}

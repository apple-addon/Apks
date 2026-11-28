package p198j6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements p198j6.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p198j6.g f60222a;

    public d(p198j6.g r1) {
            r0 = this;
            r0.<init>()
            r0.f60222a = r1
            return
    }

    @Override // p198j6.h
    public final java.lang.Object a(X5.k r1) {
            r0 = this;
            j6.g r0 = r0.f60222a
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof p198j6.d
            if (r1 == 0) goto L15
            j6.d r3 = (p198j6.d) r3
            j6.g r3 = r3.f60222a
            j6.g r2 = r2.f60222a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L15
            return r0
        L15:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r0 = this;
            j6.g r0 = r0.f60222a
            int r0 = r0.hashCode()
            return r0
    }
}

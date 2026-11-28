package Y2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends Y2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f26606a;

    public f() {
            r1 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.<init>(r0)
            return
    }

    public f(java.util.LinkedHashMap r1) {
            r0 = this;
            r0.<init>()
            r0.f26606a = r1
            return
    }

    @Override // Y2.c
    public final java.util.Map<Y2.c.a<? extends java.lang.Object>, java.lang.Object> a() {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f26606a
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Y2.f
            if (r0 == 0) goto L12
            Y2.f r2 = (Y2.f) r2
            java.util.LinkedHashMap r2 = r2.f26606a
            java.util.LinkedHashMap r1 = r1.f26606a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f26606a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f26606a
            java.lang.String r0 = r0.toString()
            return r0
    }
}

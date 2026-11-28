package kotlin.jvm.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements kotlin.jvm.internal.InterfaceC5260d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<?> f62988a;

    public t(java.lang.Class r2) {
            r1 = this;
            java.lang.String r0 = "jClass"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f62988a = r2
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof kotlin.jvm.internal.t
            if (r0 == 0) goto L12
            kotlin.jvm.internal.t r2 = (kotlin.jvm.internal.t) r2
            java.lang.Class<?> r2 = r2.f62988a
            java.lang.Class<?> r1 = r1.f62988a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // kotlin.jvm.internal.InterfaceC5260d
    public final java.lang.Class<?> g() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f62988a
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f62988a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<?> r1 = r1.f62988a
            r0.append(r1)
            java.lang.String r1 = " (Kotlin reflection is not available)"
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }
}

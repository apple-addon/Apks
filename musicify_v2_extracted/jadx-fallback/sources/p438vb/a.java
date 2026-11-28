package p438vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("urls")
    private final java.util.Map<java.lang.String, java.lang.String> f77588a;

    public a() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f77588a = r0
            return
    }

    public final java.lang.String a(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.f77588a
            if (r1 == 0) goto L10
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            return r1
        L10:
            r1 = 0
            return r1
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p438vb.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            vb.a r4 = (p438vb.a) r4
            java.util.Map<java.lang.String, java.lang.String> r3 = r3.f77588a
            java.util.Map<java.lang.String, java.lang.String> r4 = r4.f77588a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.f77588a
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.util.Map<java.lang.String, java.lang.String> r2 = r2.f77588a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ICloudBag(urls="
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

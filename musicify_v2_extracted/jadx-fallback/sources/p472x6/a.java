package p472x6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.medialibrary.results.SVMediaError f83000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f83001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f83002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f83003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p472x6.b f83004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83005f;

    public a(com.apple.android.medialibrary.results.SVMediaError r1) {
            r0 = this;
            r0.<init>()
            r0.f83000a = r1
            java.lang.String r1 = ""
            r0.f83001b = r1
            x6.b r1 = p472x6.b.UKNOWN
            r0.f83004e = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p472x6.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            x6.a r4 = (p472x6.a) r4
            com.apple.android.medialibrary.results.SVMediaError r3 = r3.f83000a
            com.apple.android.medialibrary.results.SVMediaError r4 = r4.f83000a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            com.apple.android.medialibrary.results.SVMediaError r0 = r0.f83000a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CollaborationEvent(error="
            r0.<init>(r1)
            com.apple.android.medialibrary.results.SVMediaError r2 = r2.f83000a
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

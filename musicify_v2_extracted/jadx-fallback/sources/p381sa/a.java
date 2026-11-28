package p381sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f75500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.remoteclient.generated.Item.MediaType f75501b;

    public a(long r2, com.apple.android.music.remoteclient.generated.Item.MediaType r4) {
            r1 = this;
            java.lang.String r0 = "mediaType"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f75500a = r2
            r1.f75501b = r4
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p381sa.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            sa.a r8 = (p381sa.a) r8
            long r3 = r8.f75500a
            long r5 = r7.f75500a
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 == 0) goto L15
            return r2
        L15:
            com.apple.android.music.remoteclient.generated.Item$MediaType r7 = r7.f75501b
            com.apple.android.music.remoteclient.generated.Item$MediaType r8 = r8.f75501b
            if (r7 == r8) goto L1c
            return r2
        L1c:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f75500a
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            com.apple.android.music.remoteclient.generated.Item$MediaType r2 = r2.f75501b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InsertItemMetadata(adamId="
            r0.<init>(r1)
            long r1 = r3.f75500a
            r0.append(r1)
            java.lang.String r1 = ", mediaType="
            r0.append(r1)
            com.apple.android.music.remoteclient.generated.Item$MediaType r3 = r3.f75501b
            r0.append(r3)
            java.lang.String r3 = ")"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}

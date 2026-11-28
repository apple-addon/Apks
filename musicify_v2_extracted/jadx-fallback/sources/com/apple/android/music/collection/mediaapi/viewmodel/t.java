package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f39643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K9.a f39644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Integer f39645c;

    public t(java.lang.String r1, K9.a r2, java.lang.Integer r3) {
            r0 = this;
            r0.<init>()
            r0.f39643a = r1
            r0.f39644b = r2
            r0.f39645c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.collection.mediaapi.viewmodel.t
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.collection.mediaapi.viewmodel.t r5 = (com.apple.android.music.collection.mediaapi.viewmodel.t) r5
            java.lang.String r1 = r5.f39643a
            java.lang.String r3 = r4.f39643a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            K9.a r1 = r4.f39644b
            K9.a r3 = r5.f39644b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            java.lang.Integer r4 = r4.f39645c
            java.lang.Integer r5 = r5.f39645c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L29
            return r2
        L29:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.String r1 = r3.f39643a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            K9.a r2 = r3.f39644b
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            int r2 = r2 * 31
            java.lang.Integer r3 = r3.f39645c
            if (r3 != 0) goto L1b
            goto L1f
        L1b:
            int r0 = r3.hashCode()
        L1f:
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "QueryMetricsEvent(query="
            r0.<init>(r1)
            java.lang.String r1 = r2.f39643a
            r0.append(r1)
            java.lang.String r1 = ", action="
            r0.append(r1)
            K9.a r1 = r2.f39644b
            r0.append(r1)
            java.lang.String r1 = ", index="
            r0.append(r1)
            java.lang.Integer r2 = r2.f39645c
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

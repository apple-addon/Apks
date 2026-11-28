package p453w7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.MediaEntity f80530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G5.f f80531b;

    public p0() {
            r1 = this;
            r0 = 0
            r1.<init>(r0, r0)
            return
    }

    public p0(com.apple.android.music.mediaapi.models.MediaEntity r1, G5.f r2) {
            r0 = this;
            r0.<init>()
            r0.f80530a = r1
            r0.f80531b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof p453w7.p0
            if (r0 != 0) goto L8
            goto L1f
        L8:
            w7.p0 r3 = (p453w7.p0) r3
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.f80530a
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f80530a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L1f
        L15:
            G5.f r2 = r2.f80531b
            G5.f r3 = r3.f80531b
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L21
        L1f:
            r2 = 0
            return r2
        L21:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            r0 = 0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f80530a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            G5.f r2 = r2.f80531b
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r0 = r2.hashCode()
        L16:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SuggestionsUIData(mediaEntity="
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f80530a
            r0.append(r1)
            java.lang.String r1 = ", onClick="
            r0.append(r1)
            G5.f r2 = r2.f80531b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

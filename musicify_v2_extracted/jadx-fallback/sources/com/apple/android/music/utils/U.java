package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class U implements com.apple.android.music.utils.V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<p496yb.d, kotlin.Unit> f51188a;

    public U(p308oi.l r1) {
            r0 = this;
            r0.<init>()
            r0.f51188a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L19
        L3:
            boolean r0 = r2 instanceof com.apple.android.music.utils.U
            if (r0 != 0) goto L8
            goto L17
        L8:
            com.apple.android.music.utils.U r2 = (com.apple.android.music.utils.U) r2
            r2.getClass()
            oi.l<yb.d, kotlin.Unit> r1 = r1.f51188a
            oi.l<yb.d, kotlin.Unit> r2 = r2.f51188a
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L19
        L17:
            r1 = 0
            return r1
        L19:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r1 = this;
            oi.l<yb.d, kotlin.Unit> r1 = r1.f51188a
            int r1 = r1.hashCode()
            r0 = 1676984807(0x63f4c1e7, float:9.0299554E21)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Show(linkType=detail_page_privacy_apple_id, dialogActionCallback="
            r0.<init>(r1)
            oi.l<yb.d, kotlin.Unit> r2 = r2.f51188a
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

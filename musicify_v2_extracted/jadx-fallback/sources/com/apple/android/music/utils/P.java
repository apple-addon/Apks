package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class P implements com.apple.android.music.utils.V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p139g7.a f51161a;

    public P(p139g7.a r1) {
            r0 = this;
            r0.<init>()
            r0.f51161a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.utils.P
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.utils.P r4 = (com.apple.android.music.utils.P) r4
            g7.a r3 = r3.f51161a
            g7.a r4 = r4.f51161a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            g7.a r0 = r0.f51161a
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Show(dialogState="
            r0.<init>(r1)
            g7.a r2 = r2.f51161a
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

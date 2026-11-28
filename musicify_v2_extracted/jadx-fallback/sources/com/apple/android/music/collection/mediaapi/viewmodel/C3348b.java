package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3348b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a f39611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f39613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f39614d;

    public C3348b(com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a r2, int r3, boolean r4, boolean r5) {
            r1 = this;
            java.lang.String r0 = "iconState"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f39611a = r2
            r1.f39612b = r3
            r1.f39613c = r4
            r1.f39614d = r5
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L27
        L3:
            boolean r0 = r3 instanceof com.apple.android.music.collection.mediaapi.viewmodel.C3348b
            if (r0 != 0) goto L8
            goto L25
        L8:
            com.apple.android.music.collection.mediaapi.viewmodel.b r3 = (com.apple.android.music.collection.mediaapi.viewmodel.C3348b) r3
            com.apple.android.music.collection.mediaapi.viewmodel.a r0 = r3.f39611a
            com.apple.android.music.collection.mediaapi.viewmodel.a r1 = r2.f39611a
            if (r1 == r0) goto L11
            goto L25
        L11:
            int r0 = r2.f39612b
            int r1 = r3.f39612b
            if (r0 == r1) goto L18
            goto L25
        L18:
            boolean r0 = r2.f39613c
            boolean r1 = r3.f39613c
            if (r0 == r1) goto L1f
            goto L25
        L1f:
            boolean r2 = r2.f39614d
            boolean r3 = r3.f39614d
            if (r2 == r3) goto L27
        L25:
            r2 = 0
            return r2
        L27:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.a r0 = r3.f39611a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f39612b
            int r0 = I.W.a(r2, r0, r1)
            boolean r2 = r3.f39613c
            int r0 = F9.j.b(r0, r1, r2)
            boolean r3 = r3.f39614d
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ActionButtonState(iconState="
            r0.<init>(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.a r1 = r2.f39611a
            r0.append(r1)
            java.lang.String r1 = ", accessibilityDesc="
            r0.append(r1)
            int r1 = r2.f39612b
            r0.append(r1)
            java.lang.String r1 = ", enabled="
            r0.append(r1)
            boolean r1 = r2.f39613c
            r0.append(r1)
            java.lang.String r1 = ", visible="
            r0.append(r1)
            boolean r2 = r2.f39614d
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}

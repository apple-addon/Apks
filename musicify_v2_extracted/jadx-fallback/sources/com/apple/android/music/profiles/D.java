package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.p<com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.profiles.o0, kotlin.Unit> f47587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> f47588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> f47589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.l<java.lang.String, kotlin.Unit> f47590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f47591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f47592f;

    public D(p308oi.p<? super com.apple.android.music.mediaapi.models.MediaEntity, ? super com.apple.android.music.profiles.o0, kotlin.Unit> r2, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r3, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r4, p308oi.l<? super java.lang.String, kotlin.Unit> r5, p308oi.a<kotlin.Unit> r6, p308oi.a<kotlin.Unit> r7) {
            r1 = this;
            java.lang.String r0 = "onShelfHeaderClick"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "onLockupClicked"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "onLockupLongClicked"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "onEditorialNotesClick"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "onRetry"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "onOptionOverflowClicked"
            kotlin.jvm.internal.l.g(r7, r0)
            r1.<init>()
            r1.f47587a = r2
            r1.f47588b = r3
            r1.f47589c = r4
            r1.f47590d = r5
            r1.f47591e = r6
            r1.f47592f = r7
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.profiles.D
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.profiles.D r5 = (com.apple.android.music.profiles.D) r5
            oi.p<com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.profiles.o0, kotlin.Unit> r1 = r5.f47587a
            oi.p<com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.profiles.o0, kotlin.Unit> r3 = r4.f47587a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType, kotlin.Unit> r1 = r4.f47588b
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType, kotlin.Unit> r3 = r5.f47588b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r1 = r4.f47589c
            oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r3 = r5.f47589c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            oi.l<java.lang.String, kotlin.Unit> r1 = r4.f47590d
            oi.l<java.lang.String, kotlin.Unit> r3 = r5.f47590d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            oi.a<kotlin.Unit> r1 = r4.f47591e
            oi.a<kotlin.Unit> r3 = r5.f47591e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            oi.a<kotlin.Unit> r4 = r4.f47592f
            oi.a<kotlin.Unit> r5 = r5.f47592f
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L4e
            return r2
        L4e:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            oi.p<com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.profiles.o0, kotlin.Unit> r0 = r2.f47587a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType, kotlin.Unit> r1 = r2.f47588b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r0 = r2.f47589c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            oi.l<java.lang.String, kotlin.Unit> r1 = r2.f47590d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            oi.a<kotlin.Unit> r0 = r2.f47591e
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            oi.a<kotlin.Unit> r2 = r2.f47592f
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CuratorLabelScreenActions(onShelfHeaderClick="
            r0.<init>(r1)
            oi.p<com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.profiles.o0, kotlin.Unit> r1 = r2.f47587a
            r0.append(r1)
            java.lang.String r1 = ", onLockupClicked="
            r0.append(r1)
            oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType, kotlin.Unit> r1 = r2.f47588b
            r0.append(r1)
            java.lang.String r1 = ", onLockupLongClicked="
            r0.append(r1)
            oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r1 = r2.f47589c
            r0.append(r1)
            java.lang.String r1 = ", onEditorialNotesClick="
            r0.append(r1)
            oi.l<java.lang.String, kotlin.Unit> r1 = r2.f47590d
            r0.append(r1)
            java.lang.String r1 = ", onRetry="
            r0.append(r1)
            oi.a<kotlin.Unit> r1 = r2.f47591e
            r0.append(r1)
            java.lang.String r1 = ", onOptionOverflowClicked="
            r0.append(r1)
            oi.a<kotlin.Unit> r2 = r2.f47592f
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

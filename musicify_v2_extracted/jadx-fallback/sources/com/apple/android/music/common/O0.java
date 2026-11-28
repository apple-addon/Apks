package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public final class O0 extends com.apple.android.music.common.w0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f40605h = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.model.notifications.BannerTargetLocation f40606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.common.N0 f40607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f40608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f40609f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.model.notifications.InappPayload f40610g;

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != 0) goto L4
            goto L6b
        L4:
            boolean r0 = r3 instanceof com.apple.android.music.common.O0
            if (r0 != 0) goto La
            goto L6b
        La:
            com.apple.android.music.common.O0 r3 = (com.apple.android.music.common.O0) r3
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = r3.f40606c
            com.apple.android.music.model.notifications.BannerTargetLocation r1 = r2.f40606c
            if (r0 == r1) goto L13
            goto L6b
        L13:
            com.apple.android.music.common.N0 r0 = r3.f40607d
            if (r0 == 0) goto L1b
            com.apple.android.music.common.N0 r1 = r2.f40607d
            if (r1 != 0) goto L33
        L1b:
            if (r0 == 0) goto L26
            com.apple.android.music.common.N0 r1 = r2.f40607d
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L26
            goto L6b
        L26:
            com.apple.android.music.common.N0 r0 = r2.f40607d
            if (r0 == 0) goto L33
            com.apple.android.music.common.N0 r1 = r3.f40607d
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L33
            goto L6b
        L33:
            int r0 = r3.f40608e
            int r1 = r2.f40608e
            if (r0 == r1) goto L3a
            goto L6b
        L3a:
            boolean r0 = r3.f40609f
            boolean r1 = r2.f40609f
            if (r0 == r1) goto L41
            goto L6b
        L41:
            com.apple.android.music.model.notifications.InappPayload r0 = r3.f40610g
            if (r0 == 0) goto L49
            com.apple.android.music.model.notifications.InappPayload r1 = r2.f40610g
            if (r1 != 0) goto L61
        L49:
            if (r0 == 0) goto L54
            com.apple.android.music.model.notifications.InappPayload r1 = r2.f40610g
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L54
            goto L6b
        L54:
            com.apple.android.music.model.notifications.InappPayload r0 = r2.f40610g
            if (r0 == 0) goto L61
            com.apple.android.music.model.notifications.InappPayload r1 = r3.f40610g
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L61
            goto L6b
        L61:
            int r3 = r3.getItemCount()
            int r2 = r2.getItemCount()
            if (r3 == r2) goto L6d
        L6b:
            r2 = 0
            return r2
        L6d:
            r2 = 1
            return r2
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int r1) {
            r0 = this;
            int r0 = r0.f40608e
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            boolean r1 = r0.f40609f
            if (r1 == 0) goto L7
            com.apple.android.music.model.notifications.InappPayload r0 = r0.f40610g
            return r0
        L7:
            com.apple.android.music.common.N0 r0 = r0.f40607d
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
            r0 = this;
            boolean r0 = r0.f42691b
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }
}

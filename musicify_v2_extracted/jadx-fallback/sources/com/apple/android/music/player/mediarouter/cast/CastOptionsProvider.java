package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider;", "Lce/g;", "<init>", "()V", "Landroid/content/Context;", "context", "Lce/c;", "getCastOptions", "(Landroid/content/Context;)Lce/c;", "", "Lce/l;", "getAdditionalSessionProviders", "(Landroid/content/Context;)Ljava/util/List;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CastOptionsProvider implements p060ce.InterfaceC3207g {
    public static final int $stable = 0;
    public static final com.apple.android.music.player.mediarouter.cast.CastOptionsProvider.Companion Companion = null;
    private static final java.lang.String TAG = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "getReceiverApplicationId", "context", "Landroid/content/Context;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static final /* synthetic */ java.lang.String access$getReceiverApplicationId(com.apple.android.music.player.mediarouter.cast.CastOptionsProvider.Companion r0, android.content.Context r1) {
                java.lang.String r0 = r0.getReceiverApplicationId(r1)
                return r0
        }

        private final java.lang.String getReceiverApplicationId(android.content.Context r1) {
                r0 = this;
                r0 = 2132019239(0x7f140827, float:1.9676807E38)
                java.lang.String r0 = r1.getString(r0)
                java.lang.String r1 = "getString(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                return r0
        }
    }

    static {
            com.apple.android.music.player.mediarouter.cast.CastOptionsProvider$Companion r0 = new com.apple.android.music.player.mediarouter.cast.CastOptionsProvider$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.player.mediarouter.cast.CastOptionsProvider.Companion = r0
            java.lang.String r0 = "CastOptionsProvider"
            com.apple.android.music.player.mediarouter.cast.CastOptionsProvider.TAG = r0
            return
    }

    public CastOptionsProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p060ce.InterfaceC3207g
    public java.util.List<p060ce.AbstractC3212l> getAdditionalSessionProviders(android.content.Context r1) {
            r0 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            return r0
    }

    @Override // p060ce.InterfaceC3207g
    public p060ce.C3203c getCastOptions(android.content.Context r59) {
            r58 = this;
            r0 = r59
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.g(r0, r1)
            com.apple.android.music.player.mediarouter.cast.CastOptionsProvider$Companion r1 = com.apple.android.music.player.mediarouter.cast.CastOptionsProvider.Companion
            com.apple.android.music.player.mediarouter.cast.CastOptionsProvider.Companion.access$getReceiverApplicationId(r1, r0)
            com.google.android.gms.internal.cast.m1 r3 = p082de.C4928g.f56796k0
            int[] r4 = p082de.C4928g.f56797l0
            java.lang.String r2 = "smallIconDrawableResId"
            int r8 = p082de.C4928g.a.a(r2)
            java.lang.String r2 = "stopLiveStreamDrawableResId"
            int r9 = p082de.C4928g.a.a(r2)
            java.lang.String r2 = "pauseDrawableResId"
            int r10 = p082de.C4928g.a.a(r2)
            java.lang.String r2 = "playDrawableResId"
            int r11 = p082de.C4928g.a.a(r2)
            java.lang.String r2 = "skipNextDrawableResId"
            int r12 = p082de.C4928g.a.a(r2)
            java.lang.String r2 = "skipPrevDrawableResId"
            int r13 = p082de.C4928g.a.a(r2)
            java.lang.String r2 = "forwardDrawableResId"
            int r14 = p082de.C4928g.a.a(r2)
            java.lang.String r2 = "forward10DrawableResId"
            int r15 = p082de.C4928g.a.a(r2)
            java.lang.String r2 = "forward30DrawableResId"
            int r16 = p082de.C4928g.a.a(r2)
            java.lang.String r2 = "rewindDrawableResId"
            int r17 = p082de.C4928g.a.a(r2)
            java.lang.String r2 = "rewind10DrawableResId"
            int r18 = p082de.C4928g.a.a(r2)
            java.lang.String r2 = "rewind30DrawableResId"
            int r19 = p082de.C4928g.a.a(r2)
            java.lang.String r2 = "disconnectDrawableResId"
            int r20 = p082de.C4928g.a.a(r2)
            de.g r2 = new de.g
            java.lang.String r5 = "notificationImageSizeDimenResId"
            int r21 = p082de.C4928g.a.a(r5)
            java.lang.String r5 = "castingToDeviceStringResId"
            int r22 = p082de.C4928g.a.a(r5)
            java.lang.String r5 = "stopLiveStreamStringResId"
            int r23 = p082de.C4928g.a.a(r5)
            java.lang.String r5 = "pauseStringResId"
            int r24 = p082de.C4928g.a.a(r5)
            java.lang.String r5 = "playStringResId"
            int r25 = p082de.C4928g.a.a(r5)
            java.lang.String r5 = "skipNextStringResId"
            int r26 = p082de.C4928g.a.a(r5)
            java.lang.String r5 = "skipPrevStringResId"
            int r27 = p082de.C4928g.a.a(r5)
            java.lang.String r5 = "forwardStringResId"
            int r28 = p082de.C4928g.a.a(r5)
            java.lang.String r5 = "forward10StringResId"
            int r29 = p082de.C4928g.a.a(r5)
            java.lang.String r5 = "forward30StringResId"
            int r30 = p082de.C4928g.a.a(r5)
            java.lang.String r5 = "rewindStringResId"
            int r31 = p082de.C4928g.a.a(r5)
            java.lang.String r5 = "rewind10StringResId"
            int r32 = p082de.C4928g.a.a(r5)
            java.lang.String r5 = "rewind30StringResId"
            int r33 = p082de.C4928g.a.a(r5)
            java.lang.String r5 = "disconnectStringResId"
            int r34 = p082de.C4928g.a.a(r5)
            r7 = 0
            r35 = 0
            r5 = 10000(0x2710, double:4.9407E-320)
            r36 = 0
            r37 = 0
            r2.<init>(r3, r4, r5, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
            de.a r38 = new de.a
            r43 = 0
            r44 = 0
            java.lang.String r39 = "com.google.android.gms.cast.framework.media.MediaIntentReceiver"
            r40 = 0
            r41 = 0
            r42 = 0
            r38.<init>(r39, r40, r41, r42, r43, r44)
            java.util.ArrayList r40 = new java.util.ArrayList
            r40.<init>()
            be.h r42 = new be.h
            r42.<init>()
            java.util.ArrayList r51 = new java.util.ArrayList
            r51.<init>()
            java.lang.String r39 = com.apple.android.music.player.mediarouter.cast.CastOptionsProvider.Companion.access$getReceiverApplicationId(r1, r0)
            de.a r0 = p060ce.C3203c.f37238W
            java.lang.String r1 = "use Optional.orNull() instead of Optional.or(null)"
            com.google.android.gms.internal.cast.W0.a(r0, r1)
            ce.O r0 = p060ce.C3203c.f37236U
            com.google.android.gms.internal.cast.W0.a(r0, r1)
            ce.Q r2 = p060ce.C3203c.f37237V
            com.google.android.gms.internal.cast.W0.a(r2, r1)
            r44 = r38
            ce.c r38 = new ce.c
            r56 = 0
            r57 = 0
            r41 = 0
            r43 = 1
            r46 = 4587366580546961408(0x3fa99999a0000000, double:0.05000000074505806)
            r48 = 0
            r49 = 0
            r50 = 1
            r53 = 0
            r45 = r43
            r52 = r43
            r54 = r0
            r55 = r2
            r38.<init>(r39, r40, r41, r42, r43, r44, r45, r46, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57)
            return r38
    }
}

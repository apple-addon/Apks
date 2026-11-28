package com.apple.android.music.player.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 62\u00020\u0001:\u0003789B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\t¢\u0006\u0004\b\u000e\u0010\fJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\t¢\u0006\u0004\b\u0010\u0010\fJ\r\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\bR\u001c\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\"\u00101\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0015\"\u0004\b4\u00105¨\u0006:"}, d2 = {"Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;", "getCoverArtLiveResult", "()Landroidx/lifecycle/H;", "", "getPlayerBackgroundEnabledResult", "Landroid/util/Size;", "getPlayerSizeResult", "getPlayerSize", "()Landroid/util/Size;", "", "getPlayerAspectRatio", "()F", "isThermalThrottled", "()Z", "Landroid/graphics/Bitmap;", "resource", "LJ4/x;", "mediaBrowser", "submitBitmap", "(Landroid/graphics/Bitmap;LJ4/x;)V", "enabled", "enablePlayerBackgroundAnimation", "(Z)V", "", "width", "height", "setPlayerSize", "(II)V", "resetPlayerSize", "Landroidx/lifecycle/MutableLiveData;", "mBitmapResult", "Landroidx/lifecycle/MutableLiveData;", "mAnimationEnabledResult", "mPlayerSizeResult", "LY7/a;", "motionMgrRegistry", "LY7/a;", "getMotionMgrRegistry", "()LY7/a;", "batteryTemperature", "F", "getBatteryTemperature", "setBatteryTemperature", "(F)V", "Companion", "a", "b", "c", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerCoverArtViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.a Companion = null;
    public static final float PLAYER_ASPECT_RATIO_UNINITIALIZED = 0.0f;
    private static final android.util.Size PLAYER_SIZE_UNINITIALIZED = null;
    private float batteryTemperature;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> mAnimationEnabledResult;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.b> mBitmapResult;
    private final androidx.lifecycle.MutableLiveData<android.util.Size> mPlayerSizeResult;
    private final Y7.a motionMgrRegistry;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c f47115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.graphics.Bitmap f47116b;

        public b(com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c r2, android.graphics.Bitmap r3) {
                r1 = this;
                java.lang.String r0 = "extra"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f47115a = r2
                r1.f47116b = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c[] $VALUES = null;
        public static final com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c ALL_BLACK_BACKGROUND_REQUESTED = null;
        public static final com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c BITMAP_ACCEPTED = null;

        static {
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$c r0 = new com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$c
                java.lang.String r1 = "ALL_BLACK_BACKGROUND_REQUESTED"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c.ALL_BLACK_BACKGROUND_REQUESTED = r0
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$c r1 = new com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$c
                java.lang.String r2 = "BITMAP_ACCEPTED"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c.BITMAP_ACCEPTED = r1
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$c[] r0 = new com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c[]{r0, r1}
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c.$ENTRIES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$c> r0 = com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$c r1 = (com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c) r1
                return r1
        }

        public static com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c[] values() {
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$c[] r0 = com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$c[] r0 = (com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c[]) r0
                return r0
        }
    }

    static {
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$a r0 = new com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$a
            r0.<init>()
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.Companion = r0
            android.util.Size r0 = new android.util.Size
            r1 = 0
            r0.<init>(r1, r1)
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.PLAYER_SIZE_UNINITIALIZED = r0
            return
    }

    public PlayerCoverArtViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.mBitmapResult = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.mAnimationEnabledResult = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            android.util.Size r0 = com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.PLAYER_SIZE_UNINITIALIZED
            r2.<init>(r0)
            r1.mPlayerSizeResult = r2
            Y7.b r2 = new Y7.b
            r2.<init>()
            r1.motionMgrRegistry = r2
            return
    }

    public static final /* synthetic */ android.util.Size access$getPLAYER_SIZE_UNINITIALIZED$cp() {
            android.util.Size r0 = com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.PLAYER_SIZE_UNINITIALIZED
            return r0
    }

    public final void enablePlayerBackgroundAnimation(boolean r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.mAnimationEnabledResult
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final float getBatteryTemperature() {
            r0 = this;
            float r0 = r0.batteryTemperature
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.b> getCoverArtLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$b> r0 = r0.mBitmapResult
            return r0
    }

    public final Y7.a getMotionMgrRegistry() {
            r0 = this;
            Y7.a r0 = r0.motionMgrRegistry
            return r0
    }

    public final float getPlayerAspectRatio() {
            r1 = this;
            android.util.Size r1 = r1.getPlayerSize()
            android.util.Size r0 = com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.PLAYER_SIZE_UNINITIALIZED
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L1f
            int r0 = r1.getHeight()
            if (r0 != 0) goto L13
            goto L1f
        L13:
            int r0 = r1.getWidth()
            float r0 = (float) r0
            int r1 = r1.getHeight()
            float r1 = (float) r1
            float r0 = r0 / r1
            return r0
        L1f:
            r1 = 0
            return r1
    }

    public final androidx.lifecycle.H<java.lang.Boolean> getPlayerBackgroundEnabledResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.mAnimationEnabledResult
            return r0
    }

    public final android.util.Size getPlayerSize() {
            r0 = this;
            androidx.lifecycle.H r0 = r0.getPlayerSizeResult()
            java.lang.Object r0 = r0.getValue()
            android.util.Size r0 = (android.util.Size) r0
            if (r0 != 0) goto Le
            android.util.Size r0 = com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.PLAYER_SIZE_UNINITIALIZED
        Le:
            return r0
    }

    public final androidx.lifecycle.H<android.util.Size> getPlayerSizeResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<android.util.Size> r0 = r0.mPlayerSizeResult
            return r0
    }

    public final boolean isThermalThrottled() {
            r1 = this;
            float r1 = r1.batteryTemperature
            r0 = 1110441984(0x42300000, float:44.0)
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 < 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r2 = this;
            super.onCleared()
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$b> r0 = r2.mBitmapResult
            r1 = 0
            r0.setValue(r1)
            Y7.a r2 = r2.motionMgrRegistry
            r2.clear()
            return
    }

    public final void resetPlayerSize() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<android.util.Size> r1 = r1.mPlayerSizeResult
            android.util.Size r0 = com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.PLAYER_SIZE_UNINITIALIZED
            r1.setValue(r0)
            return
    }

    public final void setBatteryTemperature(float r1) {
            r0 = this;
            r0.batteryTemperature = r1
            return
    }

    public final void setPlayerSize(int r2, int r3) {
            r1 = this;
            androidx.lifecycle.MutableLiveData<android.util.Size> r1 = r1.mPlayerSizeResult
            android.util.Size r0 = new android.util.Size
            r0.<init>(r2, r3)
            r1.setValue(r0)
            return
    }

    public final void submitBitmap(android.graphics.Bitmap r2, J4.C1483x r3) {
            r1 = this;
            java.lang.String r0 = "resource"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 == 0) goto L25
            z3.W r0 = r3.O()
            int r0 = r0.f86692a
            if (r0 == 0) goto L25
            z3.W r3 = r3.O()
            int r3 = r3.f86693b
            if (r3 == 0) goto L25
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$b> r1 = r1.mBitmapResult
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$b r2 = new com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$b
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$c r3 = com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c.ALL_BLACK_BACKGROUND_REQUESTED
            r0 = 0
            r2.<init>(r3, r0)
            r1.setValue(r2)
            return
        L25:
            com.google.android.renderscript.Toolkit r3 = com.google.android.renderscript.Toolkit.f55374a
            int r3 = r2.getWidth()
            int r3 = r3 / 2
            int r0 = r2.getHeight()
            int r0 = r0 / 2
            android.graphics.Bitmap r2 = com.google.android.renderscript.Toolkit.b(r2, r3, r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$b> r1 = r1.mBitmapResult
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$b r3 = new com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$b
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$c r0 = com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.c.BITMAP_ACCEPTED
            r3.<init>(r0, r2)
            r1.setValue(r3)
            return
    }
}

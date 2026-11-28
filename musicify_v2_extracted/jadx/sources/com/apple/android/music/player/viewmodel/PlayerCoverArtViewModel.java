package com.apple.android.music.player.viewmodel;

import J4.C1483x;
import android.app.Application;
import android.graphics.Bitmap;
import android.util.Size;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C4609h0;
import com.google.android.renderscript.Toolkit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 62\u00020\u0001:\u0003789B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\t¢\u0006\u0004\b\u000e\u0010\fJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\t¢\u0006\u0004\b\u0010\u0010\fJ\r\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\bR\u001c\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\"\u00101\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0015\"\u0004\b4\u00105¨\u0006:"}, d2 = {"Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;", "getCoverArtLiveResult", "()Landroidx/lifecycle/H;", "", "getPlayerBackgroundEnabledResult", "Landroid/util/Size;", "getPlayerSizeResult", "getPlayerSize", "()Landroid/util/Size;", "", "getPlayerAspectRatio", "()F", "isThermalThrottled", "()Z", "Landroid/graphics/Bitmap;", "resource", "LJ4/x;", "mediaBrowser", "submitBitmap", "(Landroid/graphics/Bitmap;LJ4/x;)V", "enabled", "enablePlayerBackgroundAnimation", "(Z)V", "", "width", "height", "setPlayerSize", "(II)V", "resetPlayerSize", "Landroidx/lifecycle/MutableLiveData;", "mBitmapResult", "Landroidx/lifecycle/MutableLiveData;", "mAnimationEnabledResult", "mPlayerSizeResult", "LY7/a;", "motionMgrRegistry", "LY7/a;", "getMotionMgrRegistry", "()LY7/a;", "batteryTemperature", "F", "getBatteryTemperature", "setBatteryTemperature", "(F)V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "c", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerCoverArtViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    public static final float PLAYER_ASPECT_RATIO_UNINITIALIZED = 0.0f;
    private float batteryTemperature;
    private final MutableLiveData<Boolean> mAnimationEnabledResult;
    private final MutableLiveData<b> mBitmapResult;
    private final MutableLiveData<Size> mPlayerSizeResult;
    private final Y7.a motionMgrRegistry;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private static final Size PLAYER_SIZE_UNINITIALIZED = new Size(0, 0);

    /* JADX INFO: renamed from: com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f47115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bitmap f47116b;

        public b(c extra, Bitmap bitmap) {
            l.g(extra, "extra");
            this.f47115a = extra;
            this.f47116b = bitmap;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c ALL_BLACK_BACKGROUND_REQUESTED;
        public static final c BITMAP_ACCEPTED;

        static {
            c cVar = new c("ALL_BLACK_BACKGROUND_REQUESTED", 0);
            ALL_BLACK_BACKGROUND_REQUESTED = cVar;
            c cVar2 = new c("BITMAP_ACCEPTED", 1);
            BITMAP_ACCEPTED = cVar2;
            c[] cVarArr = {cVar, cVar2};
            $VALUES = cVarArr;
            $ENTRIES = C4609h0.e(cVarArr);
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerCoverArtViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this.mBitmapResult = new MutableLiveData<>();
        this.mAnimationEnabledResult = new MutableLiveData<>();
        this.mPlayerSizeResult = new MutableLiveData<>(PLAYER_SIZE_UNINITIALIZED);
        this.motionMgrRegistry = new Y7.b();
    }

    public final void enablePlayerBackgroundAnimation(boolean enabled) {
        this.mAnimationEnabledResult.setValue(Boolean.valueOf(enabled));
    }

    public final float getBatteryTemperature() {
        return this.batteryTemperature;
    }

    public final H<b> getCoverArtLiveResult() {
        return this.mBitmapResult;
    }

    public final Y7.a getMotionMgrRegistry() {
        return this.motionMgrRegistry;
    }

    public final float getPlayerAspectRatio() {
        Size playerSize = getPlayerSize();
        if (l.c(playerSize, PLAYER_SIZE_UNINITIALIZED) || playerSize.getHeight() == 0) {
            return 0.0f;
        }
        return playerSize.getWidth() / playerSize.getHeight();
    }

    public final H<Boolean> getPlayerBackgroundEnabledResult() {
        return this.mAnimationEnabledResult;
    }

    public final Size getPlayerSize() {
        Size value = getPlayerSizeResult().getValue();
        return value == null ? PLAYER_SIZE_UNINITIALIZED : value;
    }

    public final H<Size> getPlayerSizeResult() {
        return this.mPlayerSizeResult;
    }

    public final boolean isThermalThrottled() {
        return this.batteryTemperature >= 44.0f;
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        this.mBitmapResult.setValue(null);
        this.motionMgrRegistry.clear();
    }

    public final void resetPlayerSize() {
        this.mPlayerSizeResult.setValue(PLAYER_SIZE_UNINITIALIZED);
    }

    public final void setBatteryTemperature(float f10) {
        this.batteryTemperature = f10;
    }

    public final void setPlayerSize(int width, int height) {
        this.mPlayerSizeResult.setValue(new Size(width, height));
    }

    public final void submitBitmap(Bitmap resource, C1483x mediaBrowser) {
        l.g(resource, "resource");
        if (mediaBrowser != null && mediaBrowser.O().f86692a != 0 && mediaBrowser.O().f86693b != 0) {
            this.mBitmapResult.setValue(new b(c.ALL_BLACK_BACKGROUND_REQUESTED, null));
            return;
        }
        Toolkit toolkit = Toolkit.f55374a;
        this.mBitmapResult.setValue(new b(c.BITMAP_ACCEPTED, Toolkit.b(resource, resource.getWidth() / 2, resource.getHeight() / 2)));
    }
}

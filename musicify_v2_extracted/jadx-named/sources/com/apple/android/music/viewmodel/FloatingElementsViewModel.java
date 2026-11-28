package com.apple.android.music.viewmodel;

import android.app.Application;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.C10595U;
import com.apple.android.music.R;
import com.apple.android.music.typeadapter.ArtworkUrlBgColorTypeAdapter;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0326l0;
import p170I.C2042A0;
import p763m7.C20584c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010#R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b)\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010#R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b+\u0010'R\"\u0010-\u001a\u0010\u0012\f\u0012\n ,*\u0004\u0018\u00010\r0\r0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010#R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0$8\u0006¢\u0006\f\n\u0004\b.\u0010&\u001a\u0004\b/\u0010'R\"\u00100\u001a\u0010\u0012\f\u0012\n ,*\u0004\u0018\u00010\r0\r0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010#R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\r0$8\u0006¢\u0006\f\n\u0004\b1\u0010&\u001a\u0004\b2\u0010'R\"\u00103\u001a\u0010\u0012\f\u0012\n ,*\u0004\u0018\u00010\r0\r0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010#R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\r0$8\u0006¢\u0006\f\n\u0004\b4\u0010&\u001a\u0004\b5\u0010'R\"\u00106\u001a\u0010\u0012\f\u0012\n ,*\u0004\u0018\u00010\u00150\u00150!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010#R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u00150$8\u0006¢\u0006\f\n\u0004\b7\u0010&\u001a\u0004\b8\u0010'R\"\u00109\u001a\u0010\u0012\f\u0012\n ,*\u0004\u0018\u00010\u00190\u00190!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010#R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00190$8\u0006¢\u0006\f\n\u0004\b:\u0010&\u001a\u0004\b;\u0010'¨\u0006<"}, m26487d2 = {"Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "isVisible", "", "setPageTitleVisible", "(Z)V", "setTopGradientVisible", "setBottomGradientVisible", "", "getDefaultGradientBaseColor", "()I", ArtworkUrlBgColorTypeAdapter.FIELD_NAME_BACKGROUND_COLOR, "setContainerGradientsBaseColor", "(I)V", "setContainerTopGradientOverlayColor", "setContainerBottomGradientOverlayColor", "LBa/l0;", "colorScheme", "setFloatingElementColorScheme", "(LBa/l0;)V", "Lcom/apple/android/music/viewmodel/h;", "appearance", "setSystemBarAppearance", "(Lcom/apple/android/music/viewmodel/h;)V", "Lm7/c;", "scheme", "propagate", "(Lm7/c;)V", "Landroidx/lifecycle/MutableLiveData;", "livePageTitleVisible", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "isPageTitleVisible", "Landroidx/lifecycle/H;", "()Landroidx/lifecycle/H;", "liveTopGradientVisible", "isTopGradientVisible", "liveBottomGradientVisible", "isBottomGradientVisible", "kotlin.jvm.PlatformType", "liveContainerGradientsBaseColor", "containerGradientsBaseColor", "getContainerGradientsBaseColor", "liveContainerTopGradientOverlayColor", "containerTopGradientOverlayColor", "getContainerTopGradientOverlayColor", "liveContainerBottomGradientOverlayColor", "containerBottomGradientOverlayColor", "getContainerBottomGradientOverlayColor", "liveFloatingElementColorScheme", "floatingElementColorScheme", "getFloatingElementColorScheme", "liveSystemBarAppearance", "systemBarAppearance", "getSystemBarAppearance", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FloatingElementsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final AbstractC9138H<Integer> containerBottomGradientOverlayColor;
    private final AbstractC9138H<Integer> containerGradientsBaseColor;
    private final AbstractC9138H<Integer> containerTopGradientOverlayColor;
    private final AbstractC9138H<C0326l0> floatingElementColorScheme;
    private final AbstractC9138H<Boolean> isBottomGradientVisible;
    private final AbstractC9138H<Boolean> isPageTitleVisible;
    private final AbstractC9138H<Boolean> isTopGradientVisible;
    private final MutableLiveData<Boolean> liveBottomGradientVisible;
    private final MutableLiveData<Integer> liveContainerBottomGradientOverlayColor;
    private final MutableLiveData<Integer> liveContainerGradientsBaseColor;
    private final MutableLiveData<Integer> liveContainerTopGradientOverlayColor;
    private final MutableLiveData<C0326l0> liveFloatingElementColorScheme;
    private final MutableLiveData<Boolean> livePageTitleVisible;
    private final MutableLiveData<EnumC15621h> liveSystemBarAppearance;
    private final MutableLiveData<Boolean> liveTopGradientVisible;
    private final AbstractC9138H<EnumC15621h> systemBarAppearance;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingElementsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.livePageTitleVisible = mutableLiveData;
        this.isPageTitleVisible = mutableLiveData;
        Boolean bool = Boolean.TRUE;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>(bool);
        this.liveTopGradientVisible = mutableLiveData2;
        this.isTopGradientVisible = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>(bool);
        this.liveBottomGradientVisible = mutableLiveData3;
        this.isBottomGradientVisible = mutableLiveData3;
        MutableLiveData<Integer> mutableLiveData4 = new MutableLiveData<>(Integer.valueOf(getDefaultGradientBaseColor()));
        this.liveContainerGradientsBaseColor = mutableLiveData4;
        this.containerGradientsBaseColor = mutableLiveData4;
        MutableLiveData<Integer> mutableLiveData5 = new MutableLiveData<>(0);
        this.liveContainerTopGradientOverlayColor = mutableLiveData5;
        this.containerTopGradientOverlayColor = mutableLiveData5;
        MutableLiveData<Integer> mutableLiveData6 = new MutableLiveData<>(0);
        this.liveContainerBottomGradientOverlayColor = mutableLiveData6;
        this.containerBottomGradientOverlayColor = mutableLiveData6;
        MutableLiveData<C0326l0> mutableLiveData7 = new MutableLiveData<>(C0326l0.f1142c);
        this.liveFloatingElementColorScheme = mutableLiveData7;
        this.floatingElementColorScheme = mutableLiveData7;
        MutableLiveData<EnumC15621h> mutableLiveData8 = new MutableLiveData<>(EnumC15621h.AUTO);
        this.liveSystemBarAppearance = mutableLiveData8;
        this.systemBarAppearance = mutableLiveData8;
    }

    public final AbstractC9138H<Integer> getContainerBottomGradientOverlayColor() {
        return this.containerBottomGradientOverlayColor;
    }

    public final AbstractC9138H<Integer> getContainerGradientsBaseColor() {
        return this.containerGradientsBaseColor;
    }

    public final AbstractC9138H<Integer> getContainerTopGradientOverlayColor() {
        return this.containerTopGradientOverlayColor;
    }

    public final int getDefaultGradientBaseColor() {
        return C10595U.m15213a().getColor(R.color.background_color);
    }

    public final AbstractC9138H<C0326l0> getFloatingElementColorScheme() {
        return this.floatingElementColorScheme;
    }

    public final AbstractC9138H<EnumC15621h> getSystemBarAppearance() {
        return this.systemBarAppearance;
    }

    public final AbstractC9138H<Boolean> isBottomGradientVisible() {
        return this.isBottomGradientVisible;
    }

    public final AbstractC9138H<Boolean> isPageTitleVisible() {
        return this.isPageTitleVisible;
    }

    public final AbstractC9138H<Boolean> isTopGradientVisible() {
        return this.isTopGradientVisible;
    }

    public final void propagate(C20584c scheme) {
        C19981l.m26525g(scheme, "scheme");
        setContainerGradientsBaseColor(scheme.mo27126b());
        setFloatingElementColorScheme(new C0326l0(new C2042A0(scheme, 13), scheme.m27128d()));
        setSystemBarAppearance(scheme.m27128d() ? EnumC15621h.DARK : EnumC15621h.LIGHT);
    }

    public final void setBottomGradientVisible(boolean isVisible) {
        ExtensionsKt.m19318x(this.liveBottomGradientVisible, Boolean.valueOf(isVisible));
    }

    public final void setContainerBottomGradientOverlayColor(int bgColor) {
        ExtensionsKt.m19318x(this.liveContainerBottomGradientOverlayColor, Integer.valueOf(bgColor));
    }

    public final void setContainerGradientsBaseColor(int bgColor) {
        ExtensionsKt.m19318x(this.liveContainerGradientsBaseColor, Integer.valueOf(bgColor));
    }

    public final void setContainerTopGradientOverlayColor(int bgColor) {
        ExtensionsKt.m19318x(this.liveContainerTopGradientOverlayColor, Integer.valueOf(bgColor));
    }

    public final void setFloatingElementColorScheme(C0326l0 colorScheme) {
        C19981l.m26525g(colorScheme, "colorScheme");
        ExtensionsKt.m19318x(this.liveFloatingElementColorScheme, colorScheme);
    }

    public final void setPageTitleVisible(boolean isVisible) {
        ExtensionsKt.m19318x(this.livePageTitleVisible, Boolean.valueOf(isVisible));
    }

    public final void setSystemBarAppearance(EnumC15621h appearance) {
        C19981l.m26525g(appearance, "appearance");
        ExtensionsKt.m19318x(this.liveSystemBarAppearance, appearance);
    }

    public final void setTopGradientVisible(boolean isVisible) {
        ExtensionsKt.m19318x(this.liveTopGradientVisible, Boolean.valueOf(isVisible));
    }
}

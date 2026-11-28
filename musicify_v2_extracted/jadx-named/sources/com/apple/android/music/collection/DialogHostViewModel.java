package com.apple.android.music.collection;

import android.app.Application;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060 8F¢\u0006\u0006\u001a\u0004\b$\u0010\"R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0 8F¢\u0006\u0006\u001a\u0004\b&\u0010\"R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0 8F¢\u0006\u0006\u001a\u0004\b(\u0010\"R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0 8F¢\u0006\u0006\u001a\u0004\b*\u0010\"R\u0019\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140 8F¢\u0006\u0006\u001a\u0004\b,\u0010\"¨\u0006."}, m26487d2 = {"Lcom/apple/android/music/collection/DialogHostViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "", "notifyNegativeOptionDrawable", "(Landroid/graphics/drawable/Drawable;)V", "notifyPositiveOptionDrawable", "", "isEnabled", "notifyPositiveOptionEnabled", "(Z)V", "isVisible", "notifyPositiveOptionVisible", "isActive", "notifyActionModeActive", "", MimeTypes.BASE_TYPE_TEXT, "notifyActionModeTitle", "(Ljava/lang/String;)V", "Landroidx/lifecycle/MutableLiveData;", "negativeOptionDrawable", "Landroidx/lifecycle/MutableLiveData;", "positiveOptionDrawable", "positiveOptionEnabledLiveData", "positiveOptionVisibleLiveData", "actionModeActiveLiveData", "actionModeTitleLiveData", "Landroidx/lifecycle/H;", "getNegativeOptionDrawableLiveResult", "()Landroidx/lifecycle/H;", "negativeOptionDrawableLiveResult", "getPositiveOptionDrawableLiveResult", "positiveOptionDrawableLiveResult", "getPositiveOptionEnabledLiveResult", "positiveOptionEnabledLiveResult", "getPositiveOptionVisibleLiveResult", "positiveOptionVisibleLiveResult", "getActionModeActiveLiveResult", "actionModeActiveLiveResult", "getActionModeTitleLiveResult", "actionModeTitleLiveResult", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DialogHostViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<Boolean> actionModeActiveLiveData;
    private final MutableLiveData<String> actionModeTitleLiveData;
    private final MutableLiveData<Drawable> negativeOptionDrawable;
    private final MutableLiveData<Drawable> positiveOptionDrawable;
    private final MutableLiveData<Boolean> positiveOptionEnabledLiveData;
    private final MutableLiveData<Boolean> positiveOptionVisibleLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogHostViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.negativeOptionDrawable = new MutableLiveData<>();
        this.positiveOptionDrawable = new MutableLiveData<>();
        this.positiveOptionEnabledLiveData = new MutableLiveData<>();
        this.positiveOptionVisibleLiveData = new MutableLiveData<>();
        this.actionModeActiveLiveData = new MutableLiveData<>();
        this.actionModeTitleLiveData = new MutableLiveData<>();
    }

    public final AbstractC9138H<Boolean> getActionModeActiveLiveResult() {
        return this.actionModeActiveLiveData;
    }

    public final AbstractC9138H<String> getActionModeTitleLiveResult() {
        return this.actionModeTitleLiveData;
    }

    public final AbstractC9138H<Drawable> getNegativeOptionDrawableLiveResult() {
        return this.negativeOptionDrawable;
    }

    public final AbstractC9138H<Drawable> getPositiveOptionDrawableLiveResult() {
        return this.positiveOptionDrawable;
    }

    public final AbstractC9138H<Boolean> getPositiveOptionEnabledLiveResult() {
        return this.positiveOptionEnabledLiveData;
    }

    public final AbstractC9138H<Boolean> getPositiveOptionVisibleLiveResult() {
        return this.positiveOptionVisibleLiveData;
    }

    public final void notifyActionModeActive(boolean isActive) {
        ExtensionsKt.m19318x(this.actionModeActiveLiveData, Boolean.valueOf(isActive));
    }

    public final void notifyActionModeTitle(String text) {
        ExtensionsKt.m19318x(this.actionModeTitleLiveData, text);
    }

    public final void notifyNegativeOptionDrawable(Drawable drawable) {
        C19981l.m26525g(drawable, "drawable");
        ExtensionsKt.m19318x(this.negativeOptionDrawable, drawable);
    }

    public final void notifyPositiveOptionDrawable(Drawable drawable) {
        C19981l.m26525g(drawable, "drawable");
        ExtensionsKt.m19318x(this.positiveOptionDrawable, drawable);
    }

    public final void notifyPositiveOptionEnabled(boolean isEnabled) {
        ExtensionsKt.m19318x(this.positiveOptionEnabledLiveData, Boolean.valueOf(isEnabled));
    }

    public final void notifyPositiveOptionVisible(boolean isVisible) {
        ExtensionsKt.m19318x(this.positiveOptionVisibleLiveData, Boolean.valueOf(isVisible));
    }
}

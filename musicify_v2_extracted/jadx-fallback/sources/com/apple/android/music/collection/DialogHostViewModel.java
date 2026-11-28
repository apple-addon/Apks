package com.apple.android.music.collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060 8F¢\u0006\u0006\u001a\u0004\b$\u0010\"R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0 8F¢\u0006\u0006\u001a\u0004\b&\u0010\"R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0 8F¢\u0006\u0006\u001a\u0004\b(\u0010\"R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0 8F¢\u0006\u0006\u001a\u0004\b*\u0010\"R\u0019\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140 8F¢\u0006\u0006\u001a\u0004\b,\u0010\"¨\u0006."}, d2 = {"Lcom/apple/android/music/collection/DialogHostViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "", "notifyNegativeOptionDrawable", "(Landroid/graphics/drawable/Drawable;)V", "notifyPositiveOptionDrawable", "", "isEnabled", "notifyPositiveOptionEnabled", "(Z)V", "isVisible", "notifyPositiveOptionVisible", "isActive", "notifyActionModeActive", "", "text", "notifyActionModeTitle", "(Ljava/lang/String;)V", "Landroidx/lifecycle/MutableLiveData;", "negativeOptionDrawable", "Landroidx/lifecycle/MutableLiveData;", "positiveOptionDrawable", "positiveOptionEnabledLiveData", "positiveOptionVisibleLiveData", "actionModeActiveLiveData", "actionModeTitleLiveData", "Landroidx/lifecycle/H;", "getNegativeOptionDrawableLiveResult", "()Landroidx/lifecycle/H;", "negativeOptionDrawableLiveResult", "getPositiveOptionDrawableLiveResult", "positiveOptionDrawableLiveResult", "getPositiveOptionEnabledLiveResult", "positiveOptionEnabledLiveResult", "getPositiveOptionVisibleLiveResult", "positiveOptionVisibleLiveResult", "getActionModeActiveLiveResult", "actionModeActiveLiveResult", "getActionModeTitleLiveResult", "actionModeTitleLiveResult", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DialogHostViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> actionModeActiveLiveData;
    private final androidx.lifecycle.MutableLiveData<java.lang.String> actionModeTitleLiveData;
    private final androidx.lifecycle.MutableLiveData<android.graphics.drawable.Drawable> negativeOptionDrawable;
    private final androidx.lifecycle.MutableLiveData<android.graphics.drawable.Drawable> positiveOptionDrawable;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> positiveOptionEnabledLiveData;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> positiveOptionVisibleLiveData;

    public DialogHostViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.negativeOptionDrawable = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.positiveOptionDrawable = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.positiveOptionEnabledLiveData = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.positiveOptionVisibleLiveData = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.actionModeActiveLiveData = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.actionModeTitleLiveData = r2
            return
    }

    public final androidx.lifecycle.H<java.lang.Boolean> getActionModeActiveLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.actionModeActiveLiveData
            return r0
    }

    public final androidx.lifecycle.H<java.lang.String> getActionModeTitleLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.actionModeTitleLiveData
            return r0
    }

    public final androidx.lifecycle.H<android.graphics.drawable.Drawable> getNegativeOptionDrawableLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<android.graphics.drawable.Drawable> r0 = r0.negativeOptionDrawable
            return r0
    }

    public final androidx.lifecycle.H<android.graphics.drawable.Drawable> getPositiveOptionDrawableLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<android.graphics.drawable.Drawable> r0 = r0.positiveOptionDrawable
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Boolean> getPositiveOptionEnabledLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.positiveOptionEnabledLiveData
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Boolean> getPositiveOptionVisibleLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.positiveOptionVisibleLiveData
            return r0
    }

    public final void notifyActionModeActive(boolean r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.actionModeActiveLiveData
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            return
    }

    public final void notifyActionModeTitle(java.lang.String r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.actionModeTitleLiveData
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            return
    }

    public final void notifyNegativeOptionDrawable(android.graphics.drawable.Drawable r2) {
            r1 = this;
            java.lang.String r0 = "drawable"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.MutableLiveData<android.graphics.drawable.Drawable> r1 = r1.negativeOptionDrawable
            com.apple.android.music.utils.ExtensionsKt.x(r1, r2)
            return
    }

    public final void notifyPositiveOptionDrawable(android.graphics.drawable.Drawable r2) {
            r1 = this;
            java.lang.String r0 = "drawable"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.MutableLiveData<android.graphics.drawable.Drawable> r1 = r1.positiveOptionDrawable
            com.apple.android.music.utils.ExtensionsKt.x(r1, r2)
            return
    }

    public final void notifyPositiveOptionEnabled(boolean r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.positiveOptionEnabledLiveData
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            return
    }

    public final void notifyPositiveOptionVisible(boolean r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.positiveOptionVisibleLiveData
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            return
    }
}

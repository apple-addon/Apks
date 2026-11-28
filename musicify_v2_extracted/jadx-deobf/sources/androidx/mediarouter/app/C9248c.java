package androidx.mediarouter.app;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaRouter2;
import android.os.AsyncTask;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.View;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9008a;
import java.util.Iterator;
import java.util.WeakHashMap;
import p041Bj.C0433a;
import p257M4.C3612a;
import p278N4.C3831l;
import p278N4.C3832m;
import p278N4.C3836q;
import p821q.C21701b0;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: androidx.mediarouter.app.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C9248c extends View {
    private static final String CHOOSER_FRAGMENT_TAG = "android.support.v7.mediarouter:MediaRouteChooserDialogFragment";
    private static final int CONNECTION_STATE_CONNECTED = 2;
    private static final int CONNECTION_STATE_CONNECTING = 1;
    private static final int CONNECTION_STATE_DISCONNECTED = 0;
    private static final String CONTROLLER_FRAGMENT_TAG = "android.support.v7.mediarouter:MediaRouteControllerDialogFragment";
    private static final String TAG = "MediaRouteButton";
    private boolean mAttachedToWindow;
    private ColorStateList mButtonTint;
    private final a mCallback;
    private boolean mCheatSheetEnabled;
    private int mConnectionState;
    private C9258m mDialogFactory;
    boolean mIsFixedIcon;
    private int mLastConnectionState;
    private int mMinHeight;
    private int mMinWidth;
    private Drawable mRemoteIndicator;
    b mRemoteIndicatorLoader;
    private int mRemoteIndicatorResIdToLoad;
    private final C3832m mRouter;
    private C3831l mSelector;
    static final SparseArray<Drawable.ConstantState> sRemoteIndicatorCache = new SparseArray<>(2);
    private static final int[] CHECKED_STATE_SET = {R.attr.state_checked};
    private static final int[] CHECKABLE_STATE_SET = {R.attr.state_checkable};

    /* JADX INFO: renamed from: androidx.mediarouter.app.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends C3832m.a {
        public a() {
        }

        @Override // p278N4.C3832m.a
        public final void onProviderAdded(C3832m c3832m, C3832m.f fVar) {
            C9248c.this.refreshRoute();
        }

        @Override // p278N4.C3832m.a
        public final void onProviderChanged(C3832m c3832m, C3832m.f fVar) {
            C9248c.this.refreshRoute();
        }

        @Override // p278N4.C3832m.a
        public final void onProviderRemoved(C3832m c3832m, C3832m.f fVar) {
            C9248c.this.refreshRoute();
        }

        @Override // p278N4.C3832m.a
        public final void onRouteAdded(C3832m c3832m, C3832m.g gVar) {
            C9248c.this.refreshRoute();
        }

        @Override // p278N4.C3832m.a
        public final void onRouteChanged(C3832m c3832m, C3832m.g gVar) {
            C9248c.this.refreshRoute();
        }

        @Override // p278N4.C3832m.a
        public final void onRouteRemoved(C3832m c3832m, C3832m.g gVar) {
            C9248c.this.refreshRoute();
        }

        @Override // p278N4.C3832m.a
        public final void onRouteSelected(C3832m c3832m, C3832m.g gVar) {
            C9248c.this.refreshRoute();
        }

        @Override // p278N4.C3832m.a
        public final void onRouteUnselected(C3832m c3832m, C3832m.g gVar) {
            C9248c.this.refreshRoute();
        }

        @Override // p278N4.C3832m.a
        public final void onRouterParamsChanged(C3832m c3832m, C3836q c3836q) {
            boolean z10 = c3836q != null ? c3836q.f13043f.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
            C9248c c9248c = C9248c.this;
            if (c9248c.mIsFixedIcon != z10) {
                c9248c.mIsFixedIcon = z10;
                c9248c.refreshDrawableState();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends AsyncTask<Void, Void, Drawable> {

        /* JADX INFO: renamed from: a */
        public final int f32647a;

        /* JADX INFO: renamed from: b */
        public final Context f32648b;

        public b(int i10, Context context) {
            this.f32647a = i10;
            this.f32648b = context;
        }

        @Override // android.os.AsyncTask
        public final Drawable doInBackground(Void[] voidArr) {
            SparseArray<Drawable.ConstantState> sparseArray = C9248c.sRemoteIndicatorCache;
            int i10 = this.f32647a;
            if (sparseArray.get(i10) == null) {
                return C0433a.m810f(this.f32648b, i10);
            }
            return null;
        }

        @Override // android.os.AsyncTask
        public final void onCancelled(Drawable drawable) {
            Drawable drawable2 = drawable;
            if (drawable2 != null) {
                C9248c.sRemoteIndicatorCache.put(this.f32647a, drawable2.getConstantState());
            }
            C9248c.this.mRemoteIndicatorLoader = null;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Drawable drawable) {
            Drawable drawableNewDrawable = drawable;
            C9248c c9248c = C9248c.this;
            int i10 = this.f32647a;
            if (drawableNewDrawable != null) {
                C9248c.sRemoteIndicatorCache.put(i10, drawableNewDrawable.getConstantState());
                c9248c.mRemoteIndicatorLoader = null;
            } else {
                Drawable.ConstantState constantState = C9248c.sRemoteIndicatorCache.get(i10);
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable();
                }
                c9248c.mRemoteIndicatorLoader = null;
            }
            c9248c.setRemoteIndicatorDrawableInternal(drawableNewDrawable);
        }
    }

    public C9248c(Context context, AttributeSet attributeSet, int i10) {
        Drawable.ConstantState constantState;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, C9264s.m13099e(context));
        int iM13101g = C9264s.m13101g(contextThemeWrapper, com.apple.android.music.R.attr.mediaRouteTheme);
        super(iM13101g != 0 ? new ContextThemeWrapper(contextThemeWrapper, iM13101g) : contextThemeWrapper, attributeSet, i10);
        this.mSelector = C3831l.f12980c;
        this.mDialogFactory = C9258m.getDefault();
        Context context2 = getContext();
        int[] iArr = C3612a.f12377a;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.i.m30959b(this, context2, iArr, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        if (isInEditMode()) {
            this.mRouter = null;
            this.mCallback = null;
            this.mRemoteIndicator = C0433a.m810f(context2, typedArrayObtainStyledAttributes.getResourceId(3, 0));
            return;
        }
        this.mRouter = C3832m.m5880d(context2);
        this.mCallback = new a();
        C3832m.g gVarM5883g = C3832m.m5883g();
        int i11 = !gVarM5883g.m5901d() ? gVarM5883g.f13018i : 0;
        this.mConnectionState = i11;
        this.mLastConnectionState = i11;
        this.mButtonTint = typedArrayObtainStyledAttributes.getColorStateList(4);
        this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.mRemoteIndicatorResIdToLoad = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        typedArrayObtainStyledAttributes.recycle();
        int i12 = this.mRemoteIndicatorResIdToLoad;
        if (i12 != 0 && (constantState = sRemoteIndicatorCache.get(i12)) != null) {
            setRemoteIndicatorDrawable(constantState.newDrawable());
        }
        if (this.mRemoteIndicator == null) {
            if (resourceId != 0) {
                Drawable.ConstantState constantState2 = sRemoteIndicatorCache.get(resourceId);
                if (constantState2 != null) {
                    setRemoteIndicatorDrawableInternal(constantState2.newDrawable());
                } else {
                    b bVar = new b(resourceId, getContext());
                    this.mRemoteIndicatorLoader = bVar;
                    bVar.executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
                }
            } else {
                loadRemoteIndicatorIfNeeded();
            }
        }
        updateContentDescription();
        setClickable(true);
    }

    private Activity getActivity() {
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    private AbstractC8989G getFragmentManager() {
        Activity activity = getActivity();
        if (activity instanceof ActivityC9033t) {
            return ((ActivityC9033t) activity).m12337M();
        }
        return null;
    }

    private void loadRemoteIndicatorIfNeeded() {
        if (this.mRemoteIndicatorResIdToLoad > 0) {
            b bVar = this.mRemoteIndicatorLoader;
            if (bVar != null) {
                bVar.cancel(false);
            }
            b bVar2 = new b(this.mRemoteIndicatorResIdToLoad, getContext());
            this.mRemoteIndicatorLoader = bVar2;
            this.mRemoteIndicatorResIdToLoad = 0;
            bVar2.executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
        }
    }

    private boolean showDialogForType(int i10) {
        AbstractC8989G fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            throw new IllegalStateException("The activity must be a subclass of FragmentActivity");
        }
        this.mRouter.getClass();
        if (C3832m.m5883g().m5901d()) {
            if (fragmentManager.m12158E(CHOOSER_FRAGMENT_TAG) == null) {
                C9250e c9250eOnCreateChooserDialogFragment = this.mDialogFactory.onCreateChooserDialogFragment();
                c9250eOnCreateChooserDialogFragment.setRouteSelector(this.mSelector);
                if (i10 == 2) {
                    c9250eOnCreateChooserDialogFragment.setUseDynamicGroup(true);
                }
                C9008a c9008a = new C9008a(fragmentManager);
                c9008a.mo12268d(0, c9250eOnCreateChooserDialogFragment, CHOOSER_FRAGMENT_TAG, 1);
                c9008a.m12297h(true);
                return true;
            }
        } else if (fragmentManager.m12158E(CONTROLLER_FRAGMENT_TAG) == null) {
            C9257l c9257lOnCreateControllerDialogFragment = this.mDialogFactory.onCreateControllerDialogFragment();
            c9257lOnCreateControllerDialogFragment.setRouteSelector(this.mSelector);
            if (i10 == 2) {
                c9257lOnCreateControllerDialogFragment.setUseDynamicGroup(true);
            }
            C9008a c9008a2 = new C9008a(fragmentManager);
            c9008a2.mo12268d(0, c9257lOnCreateControllerDialogFragment, CONTROLLER_FRAGMENT_TAG, 1);
            c9008a2.m12297h(true);
            return true;
        }
        return false;
    }

    private void updateContentDescription() {
        int i10;
        int i11 = this.mConnectionState;
        if (i11 != 1) {
            i10 = i11 != 2 ? com.apple.android.music.R.string.mr_cast_button_disconnected : com.apple.android.music.R.string.mr_cast_button_connected;
        } else {
            i10 = com.apple.android.music.R.string.mr_cast_button_connecting;
        }
        String string = getContext().getString(i10);
        setContentDescription(string);
        if (!this.mCheatSheetEnabled || TextUtils.isEmpty(string)) {
            string = null;
        }
        C21701b0.m28391a(this, string);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.mRemoteIndicator != null) {
            this.mRemoteIndicator.setState(getDrawableState());
            if (this.mRemoteIndicator.getCurrent() instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) this.mRemoteIndicator.getCurrent();
                int i10 = this.mConnectionState;
                if (i10 == 1 || this.mLastConnectionState != i10) {
                    if (!animationDrawable.isRunning()) {
                        animationDrawable.start();
                    }
                } else if (i10 == 2 && !animationDrawable.isRunning()) {
                    animationDrawable.selectDrawable(animationDrawable.getNumberOfFrames() - 1);
                }
            }
            invalidate();
        }
        this.mLastConnectionState = this.mConnectionState;
    }

    @Deprecated
    public void enableDynamicGroup() {
        this.mRouter.getClass();
        C3832m.m5878b();
        C3836q c3836q = C3832m.m5879c().f12892v;
        C3836q.a aVar = c3836q == null ? new C3836q.a() : new C3836q.a(c3836q);
        aVar.f13044a = 2;
        C3832m c3832m = this.mRouter;
        C3836q c3836q2 = new C3836q(aVar);
        c3832m.getClass();
        C3832m.m5887l(c3836q2);
    }

    public C9258m getDialogFactory() {
        return this.mDialogFactory;
    }

    public C3831l getRouteSelector() {
        return this.mSelector;
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.mRemoteIndicator;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode()) {
            return;
        }
        this.mAttachedToWindow = true;
        if (!this.mSelector.m5876d()) {
            this.mRouter.m5889a(this.mSelector, this.mCallback, 0);
        }
        refreshRoute();
    }

    @Override // android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (this.mRouter != null && !this.mIsFixedIcon) {
            int i11 = this.mConnectionState;
            if (i11 == 1) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, CHECKABLE_STATE_SET);
                return iArrOnCreateDrawableState;
            }
            if (i11 == 2) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, CHECKED_STATE_SET);
                return iArrOnCreateDrawableState;
            }
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        if (!isInEditMode()) {
            this.mAttachedToWindow = false;
            if (!this.mSelector.m5876d()) {
                this.mRouter.m5890j(this.mCallback);
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mRemoteIndicator != null) {
            int paddingLeft = getPaddingLeft();
            int width = getWidth() - getPaddingRight();
            int paddingTop = getPaddingTop();
            int height = getHeight() - getPaddingBottom();
            int intrinsicWidth = this.mRemoteIndicator.getIntrinsicWidth();
            int intrinsicHeight = this.mRemoteIndicator.getIntrinsicHeight();
            int i10 = (((width - paddingLeft) - intrinsicWidth) / 2) + paddingLeft;
            int i11 = (((height - paddingTop) - intrinsicHeight) / 2) + paddingTop;
            this.mRemoteIndicator.setBounds(i10, i11, intrinsicWidth + i10, intrinsicHeight + i11);
            this.mRemoteIndicator.draw(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int paddingRight;
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int i12 = this.mMinWidth;
        Drawable drawable = this.mRemoteIndicator;
        int paddingBottom = 0;
        if (drawable != null) {
            paddingRight = getPaddingRight() + getPaddingLeft() + drawable.getIntrinsicWidth();
        } else {
            paddingRight = 0;
        }
        int iMax = Math.max(i12, paddingRight);
        int i13 = this.mMinHeight;
        Drawable drawable2 = this.mRemoteIndicator;
        if (drawable2 != null) {
            paddingBottom = getPaddingBottom() + getPaddingTop() + drawable2.getIntrinsicHeight();
        }
        int iMax2 = Math.max(i13, paddingBottom);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(size, iMax);
        } else if (mode != 1073741824) {
            size = iMax;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(size2, iMax2);
        } else if (mode2 != 1073741824) {
            size2 = iMax2;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        loadRemoteIndicatorIfNeeded();
        return showDialog() || zPerformClick;
    }

    public void refreshRoute() {
        this.mRouter.getClass();
        C3832m.g gVarM5883g = C3832m.m5883g();
        int i10 = !gVarM5883g.m5901d() ? gVarM5883g.f13018i : 0;
        if (this.mConnectionState != i10) {
            this.mConnectionState = i10;
            updateContentDescription();
            refreshDrawableState();
        }
        if (i10 == 1) {
            loadRemoteIndicatorIfNeeded();
        }
    }

    public void setCheatSheetEnabled(boolean z10) {
        if (z10 != this.mCheatSheetEnabled) {
            this.mCheatSheetEnabled = z10;
            updateContentDescription();
        }
    }

    public void setDialogFactory(C9258m c9258m) {
        if (c9258m == null) {
            throw new IllegalArgumentException("factory must not be null");
        }
        this.mDialogFactory = c9258m;
    }

    public void setRemoteIndicatorDrawable(Drawable drawable) {
        this.mRemoteIndicatorResIdToLoad = 0;
        setRemoteIndicatorDrawableInternal(drawable);
    }

    public void setRemoteIndicatorDrawableInternal(Drawable drawable) {
        b bVar = this.mRemoteIndicatorLoader;
        if (bVar != null) {
            bVar.cancel(false);
        }
        Drawable drawable2 = this.mRemoteIndicator;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.mRemoteIndicator);
        }
        if (drawable != null) {
            if (this.mButtonTint != null) {
                drawable = drawable.mutate();
                drawable.setTintList(this.mButtonTint);
            }
            drawable.setCallback(this);
            drawable.setState(getDrawableState());
            drawable.setVisible(getVisibility() == 0, false);
        }
        this.mRemoteIndicator = drawable;
        refreshDrawableState();
    }

    public void setRouteSelector(C3831l c3831l) {
        if (c3831l == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.mSelector.equals(c3831l)) {
            return;
        }
        if (this.mAttachedToWindow) {
            if (!this.mSelector.m5876d()) {
                this.mRouter.m5890j(this.mCallback);
            }
            if (!c3831l.m5876d()) {
                this.mRouter.m5889a(c3831l, this.mCallback, 0);
            }
        }
        this.mSelector = c3831l;
        refreshRoute();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        Drawable drawable = this.mRemoteIndicator;
        if (drawable != null) {
            drawable.setVisible(i10 == 0, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009b  */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    public boolean showDialog() {
        boolean zM13104a;
        ApplicationInfo applicationInfo;
        boolean z10;
        boolean z11;
        ApplicationInfo applicationInfo2;
        boolean z12 = false;
        if (!this.mAttachedToWindow) {
            return false;
        }
        this.mRouter.getClass();
        C3832m.m5878b();
        C3836q c3836q = C3832m.m5879c().f12892v;
        if (c3836q == null) {
            return showDialogForType(1);
        }
        if (c3836q.f13040c) {
            if (C3832m.f12984c == null ? false : C3832m.m5879c().m5825i()) {
                Context context = getContext();
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 34) {
                    MediaRouter2 mediaRouter2 = MediaRouter2.getInstance(context);
                    if (i10 >= 34) {
                        zM13104a = C9265t.a.m13105a(mediaRouter2);
                    } else {
                        zM13104a = false;
                    }
                } else if (i10 >= 31) {
                    Intent intentPutExtra = new Intent().setAction("com.android.systemui.action.LAUNCH_MEDIA_OUTPUT_DIALOG").setPackage("com.android.systemui").putExtra("package_name", context.getPackageName());
                    Iterator<ResolveInfo> it = context.getPackageManager().queryBroadcastReceivers(intentPutExtra, 0).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            ActivityInfo activityInfo = it.next().activityInfo;
                            if (activityInfo != null && (applicationInfo = activityInfo.applicationInfo) != null && (applicationInfo.flags & 129) != 0) {
                                context.sendBroadcast(intentPutExtra);
                            }
                        } else if (!C9265t.m13104a(context)) {
                            zM13104a = false;
                        }
                        zM13104a = true;
                    }
                } else if (i10 == 30) {
                    zM13104a = C9265t.m13104a(context);
                } else {
                    zM13104a = false;
                }
                if (zM13104a) {
                    z12 = true;
                } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                    Intent intentPutExtra2 = new Intent("android.settings.BLUETOOTH_SETTINGS").addFlags(268468224).putExtra("EXTRA_CONNECTION_ONLY", true).putExtra("android.bluetooth.devicepicker.extra.FILTER_TYPE", 1);
                    AudioDeviceInfo[] devices = ((AudioManager) context.getSystemService(AudioManager.class)).getDevices(2);
                    int length = devices.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            z10 = false;
                            break;
                        }
                        int type = devices[i11].getType();
                        if (type == 3 || type == 4 || type == 5 || type == 6 || type == 8 || type == 11 || type == 30 || type == 22 || type == 23 || type == 26 || type == 27) {
                            z10 = true;
                            break;
                        }
                        i11++;
                    }
                    Intent intentPutExtra3 = intentPutExtra2.putExtra("EXTRA_CLOSE_ON_CONNECT", !z10);
                    Iterator<ResolveInfo> it2 = context.getPackageManager().queryIntentActivities(intentPutExtra3, 0).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z11 = false;
                            break;
                        }
                        ActivityInfo activityInfo2 = it2.next().activityInfo;
                        if (activityInfo2 != null && (applicationInfo2 = activityInfo2.applicationInfo) != null && (applicationInfo2.flags & 129) != 0) {
                            intentPutExtra3.setPackage(applicationInfo2.packageName);
                            context.startActivity(intentPutExtra3);
                            z11 = true;
                            break;
                        }
                    }
                    if (z11) {
                        z12 = true;
                    }
                }
                if (z12) {
                    return true;
                }
            }
        }
        return showDialogForType(c3836q.f13038a);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mRemoteIndicator;
    }

    @Deprecated
    public void setAlwaysVisible(boolean z10) {
    }

    public C9248c(Context context) {
        this(context, null);
    }

    public C9248c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.mediaRouteButtonStyle);
    }
}

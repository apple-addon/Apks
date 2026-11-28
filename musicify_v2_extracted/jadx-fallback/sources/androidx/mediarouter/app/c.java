package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c extends android.view.View {
    private static final int[] CHECKABLE_STATE_SET = null;
    private static final int[] CHECKED_STATE_SET = null;
    private static final java.lang.String CHOOSER_FRAGMENT_TAG = "android.support.v7.mediarouter:MediaRouteChooserDialogFragment";
    private static final int CONNECTION_STATE_CONNECTED = 2;
    private static final int CONNECTION_STATE_CONNECTING = 1;
    private static final int CONNECTION_STATE_DISCONNECTED = 0;
    private static final java.lang.String CONTROLLER_FRAGMENT_TAG = "android.support.v7.mediarouter:MediaRouteControllerDialogFragment";
    private static final java.lang.String TAG = "MediaRouteButton";
    static final android.util.SparseArray<android.graphics.drawable.Drawable.ConstantState> sRemoteIndicatorCache = null;
    private boolean mAttachedToWindow;
    private android.content.res.ColorStateList mButtonTint;
    private final androidx.mediarouter.app.c.a mCallback;
    private boolean mCheatSheetEnabled;
    private int mConnectionState;
    private androidx.mediarouter.app.m mDialogFactory;
    boolean mIsFixedIcon;
    private int mLastConnectionState;
    private int mMinHeight;
    private int mMinWidth;
    private android.graphics.drawable.Drawable mRemoteIndicator;
    androidx.mediarouter.app.c.b mRemoteIndicatorLoader;
    private int mRemoteIndicatorResIdToLoad;
    private final N4.m mRouter;
    private N4.l mSelector;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends N4.m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.c f32161a;

        public a(androidx.mediarouter.app.c r1) {
                r0 = this;
                r0.f32161a = r1
                r0.<init>()
                return
        }

        @Override // N4.m.a
        public final void onProviderAdded(N4.m r1, N4.m.f r2) {
                r0 = this;
                androidx.mediarouter.app.c r0 = r0.f32161a
                r0.refreshRoute()
                return
        }

        @Override // N4.m.a
        public final void onProviderChanged(N4.m r1, N4.m.f r2) {
                r0 = this;
                androidx.mediarouter.app.c r0 = r0.f32161a
                r0.refreshRoute()
                return
        }

        @Override // N4.m.a
        public final void onProviderRemoved(N4.m r1, N4.m.f r2) {
                r0 = this;
                androidx.mediarouter.app.c r0 = r0.f32161a
                r0.refreshRoute()
                return
        }

        @Override // N4.m.a
        public final void onRouteAdded(N4.m r1, N4.m.g r2) {
                r0 = this;
                androidx.mediarouter.app.c r0 = r0.f32161a
                r0.refreshRoute()
                return
        }

        @Override // N4.m.a
        public final void onRouteChanged(N4.m r1, N4.m.g r2) {
                r0 = this;
                androidx.mediarouter.app.c r0 = r0.f32161a
                r0.refreshRoute()
                return
        }

        @Override // N4.m.a
        public final void onRouteRemoved(N4.m r1, N4.m.g r2) {
                r0 = this;
                androidx.mediarouter.app.c r0 = r0.f32161a
                r0.refreshRoute()
                return
        }

        @Override // N4.m.a
        public final void onRouteSelected(N4.m r1, N4.m.g r2) {
                r0 = this;
                androidx.mediarouter.app.c r0 = r0.f32161a
                r0.refreshRoute()
                return
        }

        @Override // N4.m.a
        public final void onRouteUnselected(N4.m r1, N4.m.g r2) {
                r0 = this;
                androidx.mediarouter.app.c r0 = r0.f32161a
                r0.refreshRoute()
                return
        }

        @Override // N4.m.a
        public final void onRouterParamsChanged(N4.m r1, N4.q r2) {
                r0 = this;
                if (r2 == 0) goto Lb
                java.lang.String r1 = "androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON"
                android.os.Bundle r2 = r2.f12883f
                boolean r1 = r2.getBoolean(r1)
                goto Lc
            Lb:
                r1 = 0
            Lc:
                androidx.mediarouter.app.c r0 = r0.f32161a
                boolean r2 = r0.mIsFixedIcon
                if (r2 == r1) goto L17
                r0.mIsFixedIcon = r1
                r0.refreshDrawableState()
            L17:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends android.os.AsyncTask<java.lang.Void, java.lang.Void, android.graphics.drawable.Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.content.Context f32163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.c f32164c;

        public b(androidx.mediarouter.app.c r1, int r2, android.content.Context r3) {
                r0 = this;
                r0.f32164c = r1
                r0.<init>()
                r0.f32162a = r2
                r0.f32163b = r3
                return
        }

        @Override // android.os.AsyncTask
        public final android.graphics.drawable.Drawable doInBackground(java.lang.Void[] r2) {
                r1 = this;
                java.lang.Void[] r2 = (java.lang.Void[]) r2
                android.util.SparseArray<android.graphics.drawable.Drawable$ConstantState> r2 = androidx.mediarouter.app.c.sRemoteIndicatorCache
                int r0 = r1.f32162a
                java.lang.Object r2 = r2.get(r0)
                android.graphics.drawable.Drawable$ConstantState r2 = (android.graphics.drawable.Drawable.ConstantState) r2
                if (r2 != 0) goto L15
                android.content.Context r1 = r1.f32163b
                android.graphics.drawable.Drawable r1 = Bj.a.f(r1, r0)
                return r1
            L15:
                r1 = 0
                return r1
        }

        @Override // android.os.AsyncTask
        public final void onCancelled(android.graphics.drawable.Drawable r3) {
                r2 = this;
                android.graphics.drawable.Drawable r3 = (android.graphics.drawable.Drawable) r3
                if (r3 == 0) goto Lf
                android.util.SparseArray<android.graphics.drawable.Drawable$ConstantState> r0 = androidx.mediarouter.app.c.sRemoteIndicatorCache
                int r1 = r2.f32162a
                android.graphics.drawable.Drawable$ConstantState r3 = r3.getConstantState()
                r0.put(r1, r3)
            Lf:
                androidx.mediarouter.app.c r2 = r2.f32164c
                r3 = 0
                r2.mRemoteIndicatorLoader = r3
                return
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(android.graphics.drawable.Drawable r5) {
                r4 = this;
                android.graphics.drawable.Drawable r5 = (android.graphics.drawable.Drawable) r5
                androidx.mediarouter.app.c r0 = r4.f32164c
                r1 = 0
                int r4 = r4.f32162a
                if (r5 == 0) goto L15
                android.util.SparseArray<android.graphics.drawable.Drawable$ConstantState> r2 = androidx.mediarouter.app.c.sRemoteIndicatorCache
                android.graphics.drawable.Drawable$ConstantState r3 = r5.getConstantState()
                r2.put(r4, r3)
                r0.mRemoteIndicatorLoader = r1
                goto L25
            L15:
                android.util.SparseArray<android.graphics.drawable.Drawable$ConstantState> r2 = androidx.mediarouter.app.c.sRemoteIndicatorCache
                java.lang.Object r4 = r2.get(r4)
                android.graphics.drawable.Drawable$ConstantState r4 = (android.graphics.drawable.Drawable.ConstantState) r4
                if (r4 == 0) goto L23
                android.graphics.drawable.Drawable r5 = r4.newDrawable()
            L23:
                r0.mRemoteIndicatorLoader = r1
            L25:
                r0.setRemoteIndicatorDrawableInternal(r5)
                return
        }
    }

    static {
            android.util.SparseArray r0 = new android.util.SparseArray
            r1 = 2
            r0.<init>(r1)
            androidx.mediarouter.app.c.sRemoteIndicatorCache = r0
            r0 = 16842912(0x10100a0, float:2.3694006E-38)
            int[] r0 = new int[]{r0}
            androidx.mediarouter.app.c.CHECKED_STATE_SET = r0
            r0 = 16842911(0x101009f, float:2.3694004E-38)
            int[] r0 = new int[]{r0}
            androidx.mediarouter.app.c.CHECKABLE_STATE_SET = r0
            return
    }

    public c(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public c(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969564(0x7f0403dc, float:1.7547813E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public c(android.content.Context r8, android.util.AttributeSet r9, int r10) {
            r7 = this;
            android.view.ContextThemeWrapper r0 = new android.view.ContextThemeWrapper
            int r1 = androidx.mediarouter.app.s.e(r8)
            r0.<init>(r8, r1)
            r8 = 2130969576(0x7f0403e8, float:1.7547838E38)
            int r8 = androidx.mediarouter.app.s.g(r0, r8)
            if (r8 == 0) goto L18
            android.view.ContextThemeWrapper r1 = new android.view.ContextThemeWrapper
            r1.<init>(r0, r8)
            r0 = r1
        L18:
            r7.<init>(r0, r9, r10)
            N4.l r8 = N4.l.f12822c
            r7.mSelector = r8
            androidx.mediarouter.app.m r8 = androidx.mediarouter.app.m.getDefault()
            r7.mDialogFactory = r8
            android.content.Context r1 = r7.getContext()
            int[] r2 = M4.a.f12226a
            r8 = 0
            android.content.res.TypedArray r4 = r1.obtainStyledAttributes(r9, r2, r10, r8)
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            r6 = 0
            r0 = r7
            r3 = r9
            r5 = r10
            x2.E.i.b(r0, r1, r2, r3, r4, r5, r6)
            boolean r7 = r0.isInEditMode()
            r9 = 3
            if (r7 == 0) goto L50
            r7 = 0
            r0.mRouter = r7
            r0.mCallback = r7
            int r7 = r4.getResourceId(r9, r8)
            android.graphics.drawable.Drawable r7 = Bj.a.f(r1, r7)
            r0.mRemoteIndicator = r7
            return
        L50:
            N4.m r7 = N4.m.d(r1)
            r0.mRouter = r7
            androidx.mediarouter.app.c$a r7 = new androidx.mediarouter.app.c$a
            r7.<init>(r0)
            r0.mCallback = r7
            N4.m$g r7 = N4.m.g()
            boolean r10 = r7.d()
            if (r10 != 0) goto L6a
            int r7 = r7.f12859i
            goto L6b
        L6a:
            r7 = r8
        L6b:
            r0.mConnectionState = r7
            r0.mLastConnectionState = r7
            r7 = 4
            android.content.res.ColorStateList r7 = r4.getColorStateList(r7)
            r0.mButtonTint = r7
            int r7 = r4.getDimensionPixelSize(r8, r8)
            r0.mMinWidth = r7
            r7 = 1
            int r10 = r4.getDimensionPixelSize(r7, r8)
            r0.mMinHeight = r10
            int r9 = r4.getResourceId(r9, r8)
            r10 = 2
            int r10 = r4.getResourceId(r10, r8)
            r0.mRemoteIndicatorResIdToLoad = r10
            r4.recycle()
            int r10 = r0.mRemoteIndicatorResIdToLoad
            if (r10 == 0) goto La6
            android.util.SparseArray<android.graphics.drawable.Drawable$ConstantState> r1 = androidx.mediarouter.app.c.sRemoteIndicatorCache
            java.lang.Object r10 = r1.get(r10)
            android.graphics.drawable.Drawable$ConstantState r10 = (android.graphics.drawable.Drawable.ConstantState) r10
            if (r10 == 0) goto La6
            android.graphics.drawable.Drawable r10 = r10.newDrawable()
            r0.setRemoteIndicatorDrawable(r10)
        La6:
            android.graphics.drawable.Drawable r10 = r0.mRemoteIndicator
            if (r10 != 0) goto Ld4
            if (r9 == 0) goto Ld1
            android.util.SparseArray<android.graphics.drawable.Drawable$ConstantState> r10 = androidx.mediarouter.app.c.sRemoteIndicatorCache
            java.lang.Object r10 = r10.get(r9)
            android.graphics.drawable.Drawable$ConstantState r10 = (android.graphics.drawable.Drawable.ConstantState) r10
            if (r10 == 0) goto Lbe
            android.graphics.drawable.Drawable r8 = r10.newDrawable()
            r0.setRemoteIndicatorDrawableInternal(r8)
            goto Ld4
        Lbe:
            androidx.mediarouter.app.c$b r10 = new androidx.mediarouter.app.c$b
            android.content.Context r1 = r0.getContext()
            r10.<init>(r0, r9, r1)
            r0.mRemoteIndicatorLoader = r10
            java.util.concurrent.Executor r9 = android.os.AsyncTask.SERIAL_EXECUTOR
            java.lang.Void[] r8 = new java.lang.Void[r8]
            r10.executeOnExecutor(r9, r8)
            goto Ld4
        Ld1:
            r0.loadRemoteIndicatorIfNeeded()
        Ld4:
            r0.updateContentDescription()
            r0.setClickable(r7)
            return
    }

    private android.app.Activity getActivity() {
            r1 = this;
            android.content.Context r1 = r1.getContext()
        L4:
            boolean r0 = r1 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L16
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto Lf
            android.app.Activity r1 = (android.app.Activity) r1
            return r1
        Lf:
            android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1
            android.content.Context r1 = r1.getBaseContext()
            goto L4
        L16:
            r1 = 0
            return r1
    }

    private androidx.fragment.app.G getFragmentManager() {
            r1 = this;
            android.app.Activity r1 = r1.getActivity()
            boolean r0 = r1 instanceof androidx.fragment.app.ActivityC2871t
            if (r0 == 0) goto Lf
            androidx.fragment.app.t r1 = (androidx.fragment.app.ActivityC2871t) r1
            androidx.fragment.app.H r1 = r1.M()
            return r1
        Lf:
            r1 = 0
            return r1
    }

    private void loadRemoteIndicatorIfNeeded() {
            r4 = this;
            int r0 = r4.mRemoteIndicatorResIdToLoad
            if (r0 <= 0) goto L22
            androidx.mediarouter.app.c$b r0 = r4.mRemoteIndicatorLoader
            r1 = 0
            if (r0 == 0) goto Lc
            r0.cancel(r1)
        Lc:
            androidx.mediarouter.app.c$b r0 = new androidx.mediarouter.app.c$b
            int r2 = r4.mRemoteIndicatorResIdToLoad
            android.content.Context r3 = r4.getContext()
            r0.<init>(r4, r2, r3)
            r4.mRemoteIndicatorLoader = r0
            r4.mRemoteIndicatorResIdToLoad = r1
            java.util.concurrent.Executor r4 = android.os.AsyncTask.SERIAL_EXECUTOR
            java.lang.Void[] r1 = new java.lang.Void[r1]
            r0.executeOnExecutor(r4, r1)
        L22:
            return
    }

    private boolean showDialogForType(int r7) {
            r6 = this;
            androidx.fragment.app.G r0 = r6.getFragmentManager()
            if (r0 == 0) goto L62
            N4.m r1 = r6.mRouter
            r1.getClass()
            N4.m$g r1 = N4.m.g()
            boolean r1 = r1.d()
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L3d
            java.lang.String r1 = "android.support.v7.mediarouter:MediaRouteChooserDialogFragment"
            androidx.fragment.app.o r5 = r0.E(r1)
            if (r5 == 0) goto L21
            goto L45
        L21:
            androidx.mediarouter.app.m r5 = r6.mDialogFactory
            androidx.mediarouter.app.e r5 = r5.onCreateChooserDialogFragment()
            N4.l r6 = r6.mSelector
            r5.setRouteSelector(r6)
            if (r7 != r2) goto L31
            r5.setUseDynamicGroup(r4)
        L31:
            androidx.fragment.app.a r6 = new androidx.fragment.app.a
            r6.<init>(r0)
            r6.d(r3, r5, r1, r4)
            r6.h(r4)
            return r4
        L3d:
            java.lang.String r1 = "android.support.v7.mediarouter:MediaRouteControllerDialogFragment"
            androidx.fragment.app.o r5 = r0.E(r1)
            if (r5 == 0) goto L46
        L45:
            return r3
        L46:
            androidx.mediarouter.app.m r5 = r6.mDialogFactory
            androidx.mediarouter.app.l r5 = r5.onCreateControllerDialogFragment()
            N4.l r6 = r6.mSelector
            r5.setRouteSelector(r6)
            if (r7 != r2) goto L56
            r5.setUseDynamicGroup(r4)
        L56:
            androidx.fragment.app.a r6 = new androidx.fragment.app.a
            r6.<init>(r0)
            r6.d(r3, r5, r1, r4)
            r6.h(r4)
            return r4
        L62:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "The activity must be a subclass of FragmentActivity"
            r6.<init>(r7)
            throw r6
    }

    private void updateContentDescription() {
            r2 = this;
            int r0 = r2.mConnectionState
            r1 = 1
            if (r0 == r1) goto L10
            r1 = 2
            if (r0 == r1) goto Lc
            r0 = 2132018952(0x7f140708, float:1.9676225E38)
            goto L13
        Lc:
            r0 = 2132018950(0x7f140706, float:1.9676221E38)
            goto L13
        L10:
            r0 = 2132018951(0x7f140707, float:1.9676223E38)
        L13:
            android.content.Context r1 = r2.getContext()
            java.lang.String r0 = r1.getString(r0)
            r2.setContentDescription(r0)
            boolean r1 = r2.mCheatSheetEnabled
            if (r1 == 0) goto L29
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L29
            goto L2a
        L29:
            r0 = 0
        L2a:
            p330q.b0.a(r2, r0)
            return
    }

    @Override // android.view.View
    public void drawableStateChanged() {
            r4 = this;
            super.drawableStateChanged()
            android.graphics.drawable.Drawable r0 = r4.mRemoteIndicator
            if (r0 == 0) goto L4a
            int[] r0 = r4.getDrawableState()
            android.graphics.drawable.Drawable r1 = r4.mRemoteIndicator
            r1.setState(r0)
            android.graphics.drawable.Drawable r0 = r4.mRemoteIndicator
            android.graphics.drawable.Drawable r0 = r0.getCurrent()
            boolean r0 = r0 instanceof android.graphics.drawable.AnimationDrawable
            if (r0 == 0) goto L47
            android.graphics.drawable.Drawable r0 = r4.mRemoteIndicator
            android.graphics.drawable.Drawable r0 = r0.getCurrent()
            android.graphics.drawable.AnimationDrawable r0 = (android.graphics.drawable.AnimationDrawable) r0
            int r1 = r4.mConnectionState
            r2 = 1
            if (r1 == r2) goto L3e
            int r3 = r4.mLastConnectionState
            if (r3 == r1) goto L2c
            goto L3e
        L2c:
            r3 = 2
            if (r1 != r3) goto L47
            boolean r1 = r0.isRunning()
            if (r1 != 0) goto L47
            int r1 = r0.getNumberOfFrames()
            int r1 = r1 - r2
            r0.selectDrawable(r1)
            goto L47
        L3e:
            boolean r1 = r0.isRunning()
            if (r1 != 0) goto L47
            r0.start()
        L47:
            r4.invalidate()
        L4a:
            int r0 = r4.mConnectionState
            r4.mLastConnectionState = r0
            return
    }

    @java.lang.Deprecated
    public void enableDynamicGroup() {
            r2 = this;
            N4.m r0 = r2.mRouter
            r0.getClass()
            N4.m.b()
            N4.a r0 = N4.m.c()
            N4.q r0 = r0.f12737v
            if (r0 != 0) goto L16
            N4.q$a r0 = new N4.q$a
            r0.<init>()
            goto L1c
        L16:
            N4.q$a r1 = new N4.q$a
            r1.<init>(r0)
            r0 = r1
        L1c:
            r1 = 2
            r0.f12884a = r1
            N4.m r2 = r2.mRouter
            N4.q r1 = new N4.q
            r1.<init>(r0)
            r2.getClass()
            N4.m.l(r1)
            return
    }

    public androidx.mediarouter.app.m getDialogFactory() {
            r0 = this;
            androidx.mediarouter.app.m r0 = r0.mDialogFactory
            return r0
    }

    public N4.l getRouteSelector() {
            r0 = this;
            N4.l r0 = r0.mSelector
            return r0
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
            r0 = this;
            super.jumpDrawablesToCurrentState()
            android.graphics.drawable.Drawable r0 = r0.mRemoteIndicator
            if (r0 == 0) goto La
            r0.jumpToCurrentState()
        La:
            return
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
            r4 = this;
            super.onAttachedToWindow()
            boolean r0 = r4.isInEditMode()
            if (r0 == 0) goto La
            return
        La:
            r0 = 1
            r4.mAttachedToWindow = r0
            N4.l r0 = r4.mSelector
            boolean r0 = r0.d()
            if (r0 != 0) goto L1f
            N4.m r0 = r4.mRouter
            N4.l r1 = r4.mSelector
            androidx.mediarouter.app.c$a r2 = r4.mCallback
            r3 = 0
            r0.a(r1, r2, r3)
        L1f:
            r4.refreshRoute()
            return
    }

    @Override // android.view.View
    public int[] onCreateDrawableState(int r3) {
            r2 = this;
            r0 = 1
            int r3 = r3 + r0
            int[] r3 = super.onCreateDrawableState(r3)
            N4.m r1 = r2.mRouter
            if (r1 != 0) goto Lb
            goto L17
        Lb:
            boolean r1 = r2.mIsFixedIcon
            if (r1 == 0) goto L10
            goto L17
        L10:
            int r2 = r2.mConnectionState
            if (r2 == r0) goto L1e
            r0 = 2
            if (r2 == r0) goto L18
        L17:
            return r3
        L18:
            int[] r2 = androidx.mediarouter.app.c.CHECKED_STATE_SET
            android.view.View.mergeDrawableStates(r3, r2)
            return r3
        L1e:
            int[] r2 = androidx.mediarouter.app.c.CHECKABLE_STATE_SET
            android.view.View.mergeDrawableStates(r3, r2)
            return r3
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
            r2 = this;
            boolean r0 = r2.isInEditMode()
            if (r0 != 0) goto L18
            r0 = 0
            r2.mAttachedToWindow = r0
            N4.l r0 = r2.mSelector
            boolean r0 = r0.d()
            if (r0 != 0) goto L18
            N4.m r0 = r2.mRouter
            androidx.mediarouter.app.c$a r1 = r2.mCallback
            r0.j(r1)
        L18:
            super.onDetachedFromWindow()
            return
    }

    @Override // android.view.View
    public void onDraw(android.graphics.Canvas r7) {
            r6 = this;
            super.onDraw(r7)
            android.graphics.drawable.Drawable r0 = r6.mRemoteIndicator
            if (r0 == 0) goto L43
            int r0 = r6.getPaddingLeft()
            int r1 = r6.getWidth()
            int r2 = r6.getPaddingRight()
            int r1 = r1 - r2
            int r2 = r6.getPaddingTop()
            int r3 = r6.getHeight()
            int r4 = r6.getPaddingBottom()
            int r3 = r3 - r4
            android.graphics.drawable.Drawable r4 = r6.mRemoteIndicator
            int r4 = r4.getIntrinsicWidth()
            android.graphics.drawable.Drawable r5 = r6.mRemoteIndicator
            int r5 = r5.getIntrinsicHeight()
            int r1 = r1 - r0
            int r1 = r1 - r4
            int r1 = r1 / 2
            int r1 = r1 + r0
            int r3 = r3 - r2
            int r3 = r3 - r5
            int r3 = r3 / 2
            int r3 = r3 + r2
            android.graphics.drawable.Drawable r0 = r6.mRemoteIndicator
            int r4 = r4 + r1
            int r5 = r5 + r3
            r0.setBounds(r1, r3, r4, r5)
            android.graphics.drawable.Drawable r6 = r6.mRemoteIndicator
            r6.draw(r7)
        L43:
            return
    }

    @Override // android.view.View
    public void onMeasure(int r7, int r8) {
            r6 = this;
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            int r7 = android.view.View.MeasureSpec.getMode(r7)
            int r8 = android.view.View.MeasureSpec.getMode(r8)
            int r2 = r6.mMinWidth
            android.graphics.drawable.Drawable r3 = r6.mRemoteIndicator
            r4 = 0
            if (r3 == 0) goto L26
            int r3 = r3.getIntrinsicWidth()
            int r5 = r6.getPaddingLeft()
            int r5 = r5 + r3
            int r3 = r6.getPaddingRight()
            int r3 = r3 + r5
            goto L27
        L26:
            r3 = r4
        L27:
            int r2 = java.lang.Math.max(r2, r3)
            int r3 = r6.mMinHeight
            android.graphics.drawable.Drawable r5 = r6.mRemoteIndicator
            if (r5 == 0) goto L3f
            int r4 = r5.getIntrinsicHeight()
            int r5 = r6.getPaddingTop()
            int r5 = r5 + r4
            int r4 = r6.getPaddingBottom()
            int r4 = r4 + r5
        L3f:
            int r3 = java.lang.Math.max(r3, r4)
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r7 == r5) goto L4d
            if (r7 == r4) goto L51
            r0 = r2
            goto L51
        L4d:
            int r0 = java.lang.Math.min(r0, r2)
        L51:
            if (r8 == r5) goto L57
            if (r8 == r4) goto L5b
            r1 = r3
            goto L5b
        L57:
            int r1 = java.lang.Math.min(r1, r3)
        L5b:
            r6.setMeasuredDimension(r0, r1)
            return
    }

    @Override // android.view.View
    public boolean performClick() {
            r2 = this;
            boolean r0 = super.performClick()
            r1 = 0
            if (r0 != 0) goto La
            r2.playSoundEffect(r1)
        La:
            r2.loadRemoteIndicatorIfNeeded()
            boolean r2 = r2.showDialog()
            if (r2 != 0) goto L17
            if (r0 == 0) goto L16
            goto L17
        L16:
            return r1
        L17:
            r2 = 1
            return r2
    }

    public void refreshRoute() {
            r2 = this;
            N4.m r0 = r2.mRouter
            r0.getClass()
            N4.m$g r0 = N4.m.g()
            boolean r1 = r0.d()
            if (r1 != 0) goto L12
            int r0 = r0.f12859i
            goto L13
        L12:
            r0 = 0
        L13:
            int r1 = r2.mConnectionState
            if (r1 == r0) goto L1f
            r2.mConnectionState = r0
            r2.updateContentDescription()
            r2.refreshDrawableState()
        L1f:
            r1 = 1
            if (r0 != r1) goto L25
            r2.loadRemoteIndicatorIfNeeded()
        L25:
            return
    }

    @java.lang.Deprecated
    public void setAlwaysVisible(boolean r1) {
            r0 = this;
            return
    }

    public void setCheatSheetEnabled(boolean r2) {
            r1 = this;
            boolean r0 = r1.mCheatSheetEnabled
            if (r2 == r0) goto L9
            r1.mCheatSheetEnabled = r2
            r1.updateContentDescription()
        L9:
            return
    }

    public void setDialogFactory(androidx.mediarouter.app.m r1) {
            r0 = this;
            if (r1 == 0) goto L5
            r0.mDialogFactory = r1
            return
        L5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "factory must not be null"
            r0.<init>(r1)
            throw r0
    }

    public void setRemoteIndicatorDrawable(android.graphics.drawable.Drawable r2) {
            r1 = this;
            r0 = 0
            r1.mRemoteIndicatorResIdToLoad = r0
            r1.setRemoteIndicatorDrawableInternal(r2)
            return
    }

    public void setRemoteIndicatorDrawableInternal(android.graphics.drawable.Drawable r4) {
            r3 = this;
            androidx.mediarouter.app.c$b r0 = r3.mRemoteIndicatorLoader
            r1 = 0
            if (r0 == 0) goto L8
            r0.cancel(r1)
        L8:
            android.graphics.drawable.Drawable r0 = r3.mRemoteIndicator
            if (r0 == 0) goto L15
            r2 = 0
            r0.setCallback(r2)
            android.graphics.drawable.Drawable r0 = r3.mRemoteIndicator
            r3.unscheduleDrawable(r0)
        L15:
            if (r4 == 0) goto L3a
            android.content.res.ColorStateList r0 = r3.mButtonTint
            if (r0 == 0) goto L24
            android.graphics.drawable.Drawable r4 = r4.mutate()
            android.content.res.ColorStateList r0 = r3.mButtonTint
            r4.setTintList(r0)
        L24:
            r4.setCallback(r3)
            int[] r0 = r3.getDrawableState()
            r4.setState(r0)
            int r0 = r3.getVisibility()
            if (r0 != 0) goto L36
            r0 = 1
            goto L37
        L36:
            r0 = r1
        L37:
            r4.setVisible(r0, r1)
        L3a:
            r3.mRemoteIndicator = r4
            r3.refreshDrawableState()
            return
    }

    public void setRouteSelector(N4.l r4) {
            r3 = this;
            if (r4 == 0) goto L31
            N4.l r0 = r3.mSelector
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L30
            boolean r0 = r3.mAttachedToWindow
            if (r0 == 0) goto L2b
            N4.l r0 = r3.mSelector
            boolean r0 = r0.d()
            if (r0 != 0) goto L1d
            N4.m r0 = r3.mRouter
            androidx.mediarouter.app.c$a r1 = r3.mCallback
            r0.j(r1)
        L1d:
            boolean r0 = r4.d()
            if (r0 != 0) goto L2b
            N4.m r0 = r3.mRouter
            androidx.mediarouter.app.c$a r1 = r3.mCallback
            r2 = 0
            r0.a(r4, r1, r2)
        L2b:
            r3.mSelector = r4
            r3.refreshRoute()
        L30:
            return
        L31:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "selector must not be null"
            r3.<init>(r4)
            throw r3
    }

    @Override // android.view.View
    public void setVisibility(int r2) {
            r1 = this;
            super.setVisibility(r2)
            android.graphics.drawable.Drawable r1 = r1.mRemoteIndicator
            if (r1 == 0) goto L10
            r0 = 0
            if (r2 != 0) goto Lc
            r2 = 1
            goto Ld
        Lc:
            r2 = r0
        Ld:
            r1.setVisible(r2, r0)
        L10:
            return
    }

    public boolean showDialog() {
            r11 = this;
            boolean r0 = r11.mAttachedToWindow
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            N4.m r0 = r11.mRouter
            r0.getClass()
            N4.m.b()
            N4.a r0 = N4.m.c()
            N4.q r0 = r0.f12737v
            r2 = 1
            if (r0 == 0) goto L151
            boolean r3 = r0.f12880c
            if (r3 == 0) goto L14a
            N4.a r3 = N4.m.f12826c
            if (r3 != 0) goto L21
            r3 = r1
            goto L29
        L21:
            N4.a r3 = N4.m.c()
            boolean r3 = r3.i()
        L29:
            if (r3 == 0) goto L14a
            android.content.Context r3 = r11.getContext()
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 30
            r6 = 34
            if (r4 < r6) goto L42
            android.media.MediaRouter2 r7 = android.media.MediaRouter2.getInstance(r3)
            if (r4 < r6) goto L9b
            boolean r4 = androidx.mediarouter.app.t.a.a(r7)
            goto L9c
        L42:
            r6 = 31
            if (r4 < r6) goto L94
            android.content.Intent r4 = new android.content.Intent
            r4.<init>()
            java.lang.String r6 = "com.android.systemui.action.LAUNCH_MEDIA_OUTPUT_DIALOG"
            android.content.Intent r4 = r4.setAction(r6)
            java.lang.String r6 = "com.android.systemui"
            android.content.Intent r4 = r4.setPackage(r6)
            java.lang.String r6 = r3.getPackageName()
            java.lang.String r7 = "package_name"
            android.content.Intent r4 = r4.putExtra(r7, r6)
            android.content.pm.PackageManager r6 = r3.getPackageManager()
            java.util.List r6 = r6.queryBroadcastReceivers(r4, r1)
            java.util.Iterator r6 = r6.iterator()
        L6d:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L8c
            java.lang.Object r7 = r6.next()
            android.content.pm.ResolveInfo r7 = (android.content.pm.ResolveInfo) r7
            android.content.pm.ActivityInfo r7 = r7.activityInfo
            if (r7 == 0) goto L6d
            android.content.pm.ApplicationInfo r7 = r7.applicationInfo
            if (r7 != 0) goto L82
            goto L6d
        L82:
            int r7 = r7.flags
            r7 = r7 & 129(0x81, float:1.81E-43)
            if (r7 == 0) goto L6d
            r3.sendBroadcast(r4)
            goto L92
        L8c:
            boolean r4 = androidx.mediarouter.app.t.a(r3)
            if (r4 == 0) goto L9b
        L92:
            r4 = r2
            goto L9c
        L94:
            if (r4 != r5) goto L9b
            boolean r4 = androidx.mediarouter.app.t.a(r3)
            goto L9c
        L9b:
            r4 = r1
        L9c:
            if (r4 == 0) goto La1
        L9e:
            r1 = r2
            goto L147
        La1:
            android.content.pm.PackageManager r4 = r3.getPackageManager()
            java.lang.String r6 = "android.hardware.type.watch"
            boolean r4 = r4.hasSystemFeature(r6)
            if (r4 == 0) goto L147
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r6 = "android.settings.BLUETOOTH_SETTINGS"
            r4.<init>(r6)
            r6 = 268468224(0x10008000, float:2.5342157E-29)
            android.content.Intent r4 = r4.addFlags(r6)
            java.lang.String r6 = "EXTRA_CONNECTION_ONLY"
            android.content.Intent r4 = r4.putExtra(r6, r2)
            java.lang.String r6 = "android.bluetooth.devicepicker.extra.FILTER_TYPE"
            android.content.Intent r4 = r4.putExtra(r6, r2)
            java.lang.Class<android.media.AudioManager> r6 = android.media.AudioManager.class
            java.lang.Object r6 = r3.getSystemService(r6)
            android.media.AudioManager r6 = (android.media.AudioManager) r6
            r7 = 2
            android.media.AudioDeviceInfo[] r6 = r6.getDevices(r7)
            int r7 = r6.length
            r8 = r1
        Ld6:
            if (r8 >= r7) goto L109
            r9 = r6[r8]
            int r9 = r9.getType()
            r10 = 3
            if (r9 == r10) goto L107
            r10 = 4
            if (r9 == r10) goto L107
            r10 = 5
            if (r9 == r10) goto L107
            r10 = 6
            if (r9 == r10) goto L107
            r10 = 8
            if (r9 == r10) goto L107
            r10 = 11
            if (r9 == r10) goto L107
            if (r9 == r5) goto L107
            r10 = 22
            if (r9 == r10) goto L107
            r10 = 23
            if (r9 == r10) goto L107
            r10 = 26
            if (r9 == r10) goto L107
            r10 = 27
            if (r9 == r10) goto L107
            int r8 = r8 + 1
            goto Ld6
        L107:
            r5 = r2
            goto L10a
        L109:
            r5 = r1
        L10a:
            r5 = r5 ^ r2
            java.lang.String r6 = "EXTRA_CLOSE_ON_CONNECT"
            android.content.Intent r4 = r4.putExtra(r6, r5)
            android.content.pm.PackageManager r5 = r3.getPackageManager()
            java.util.List r5 = r5.queryIntentActivities(r4, r1)
            java.util.Iterator r5 = r5.iterator()
        L11d:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L142
            java.lang.Object r6 = r5.next()
            android.content.pm.ResolveInfo r6 = (android.content.pm.ResolveInfo) r6
            android.content.pm.ActivityInfo r6 = r6.activityInfo
            if (r6 == 0) goto L11d
            android.content.pm.ApplicationInfo r6 = r6.applicationInfo
            if (r6 != 0) goto L132
            goto L11d
        L132:
            int r7 = r6.flags
            r7 = r7 & 129(0x81, float:1.81E-43)
            if (r7 == 0) goto L11d
            java.lang.String r5 = r6.packageName
            r4.setPackage(r5)
            r3.startActivity(r4)
            r3 = r2
            goto L143
        L142:
            r3 = r1
        L143:
            if (r3 == 0) goto L147
            goto L9e
        L147:
            if (r1 == 0) goto L14a
            return r2
        L14a:
            int r0 = r0.f12878a
            boolean r11 = r11.showDialogForType(r0)
            return r11
        L151:
            boolean r11 = r11.showDialogForType(r2)
            return r11
    }

    @Override // android.view.View
    public boolean verifyDrawable(android.graphics.drawable.Drawable r2) {
            r1 = this;
            boolean r0 = super.verifyDrawable(r2)
            if (r0 != 0) goto Ld
            android.graphics.drawable.Drawable r1 = r1.mRemoteIndicator
            if (r2 != r1) goto Lb
            goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
    }
}

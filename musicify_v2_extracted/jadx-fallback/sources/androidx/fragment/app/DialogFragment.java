package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DialogFragment extends androidx.fragment.app.ComponentCallbacksC2867o implements android.content.DialogInterface.OnCancelListener, android.content.DialogInterface.OnDismissListener {
    private static final java.lang.String SAVED_BACK_STACK_ID = "android:backStackId";
    private static final java.lang.String SAVED_CANCELABLE = "android:cancelable";
    private static final java.lang.String SAVED_DIALOG_STATE_TAG = "android:savedDialogState";
    private static final java.lang.String SAVED_INTERNAL_DIALOG_SHOWING = "android:dialogShowing";
    private static final java.lang.String SAVED_SHOWS_DIALOG = "android:showsDialog";
    private static final java.lang.String SAVED_STYLE = "android:style";
    private static final java.lang.String SAVED_THEME = "android:theme";
    public static final int STYLE_NORMAL = 0;
    public static final int STYLE_NO_FRAME = 2;
    public static final int STYLE_NO_INPUT = 3;
    public static final int STYLE_NO_TITLE = 1;
    private int mBackStackId;
    private boolean mCancelable;
    private boolean mCreatingDialog;
    private android.app.Dialog mDialog;
    private boolean mDialogCreated;
    private java.lang.Runnable mDismissRunnable;
    private boolean mDismissed;
    private android.os.Handler mHandler;
    private androidx.lifecycle.K<androidx.lifecycle.C> mObserver;
    private android.content.DialogInterface.OnCancelListener mOnCancelListener;
    private android.content.DialogInterface.OnDismissListener mOnDismissListener;
    private boolean mShownByMe;
    private boolean mShowsDialog;
    private int mStyle;
    private int mTheme;
    private boolean mViewDestroyed;


    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.DialogFragment f30855a;

        public a(androidx.fragment.app.DialogFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f30855a = r1
                return
        }

        @Override // java.lang.Runnable
        @android.annotation.SuppressLint({"SyntheticAccessor"})
        public final void run() {
                r1 = this;
                androidx.fragment.app.DialogFragment r1 = r1.f30855a
                android.content.DialogInterface$OnDismissListener r0 = androidx.fragment.app.DialogFragment.access$100(r1)
                android.app.Dialog r1 = androidx.fragment.app.DialogFragment.access$000(r1)
                r0.onDismiss(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.content.DialogInterface.OnCancelListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.DialogFragment f30856a;

        public b(androidx.fragment.app.DialogFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f30856a = r1
                return
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @android.annotation.SuppressLint({"SyntheticAccessor"})
        public final void onCancel(android.content.DialogInterface r1) {
                r0 = this;
                androidx.fragment.app.DialogFragment r0 = r0.f30856a
                android.app.Dialog r1 = androidx.fragment.app.DialogFragment.access$000(r0)
                if (r1 == 0) goto Lf
                android.app.Dialog r1 = androidx.fragment.app.DialogFragment.access$000(r0)
                r0.onCancel(r1)
            Lf:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements android.content.DialogInterface.OnDismissListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.DialogFragment f30857a;

        public c(androidx.fragment.app.DialogFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f30857a = r1
                return
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @android.annotation.SuppressLint({"SyntheticAccessor"})
        public final void onDismiss(android.content.DialogInterface r1) {
                r0 = this;
                androidx.fragment.app.DialogFragment r0 = r0.f30857a
                android.app.Dialog r1 = androidx.fragment.app.DialogFragment.access$000(r0)
                if (r1 == 0) goto Lf
                android.app.Dialog r1 = androidx.fragment.app.DialogFragment.access$000(r0)
                r0.onDismiss(r1)
            Lf:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends androidx.fragment.app.AbstractC2873v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.AbstractC2873v f30858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.DialogFragment f30859b;

        public d(androidx.fragment.app.DialogFragment r1, androidx.fragment.app.AbstractC2873v r2) {
                r0 = this;
                r0.<init>()
                r0.f30859b = r1
                r0.f30858a = r2
                return
        }

        @Override // androidx.fragment.app.AbstractC2873v
        public final android.view.View c(int r3) {
                r2 = this;
                androidx.fragment.app.v r0 = r2.f30858a
                boolean r1 = r0.f()
                if (r1 == 0) goto Ld
                android.view.View r2 = r0.c(r3)
                return r2
            Ld:
                androidx.fragment.app.DialogFragment r2 = r2.f30859b
                android.view.View r2 = r2.onFindViewById(r3)
                return r2
        }

        @Override // androidx.fragment.app.AbstractC2873v
        public final boolean f() {
                r1 = this;
                androidx.fragment.app.v r0 = r1.f30858a
                boolean r0 = r0.f()
                if (r0 != 0) goto L13
                androidx.fragment.app.DialogFragment r1 = r1.f30859b
                boolean r1 = r1.onHasView()
                if (r1 == 0) goto L11
                goto L13
            L11:
                r1 = 0
                return r1
            L13:
                r1 = 1
                return r1
        }
    }

    public DialogFragment() {
            r2 = this;
            r2.<init>()
            androidx.fragment.app.DialogFragment$a r0 = new androidx.fragment.app.DialogFragment$a
            r0.<init>(r2)
            r2.mDismissRunnable = r0
            androidx.fragment.app.DialogFragment$b r0 = new androidx.fragment.app.DialogFragment$b
            r0.<init>(r2)
            r2.mOnCancelListener = r0
            androidx.fragment.app.DialogFragment$c r0 = new androidx.fragment.app.DialogFragment$c
            r0.<init>(r2)
            r2.mOnDismissListener = r0
            r0 = 0
            r2.mStyle = r0
            r2.mTheme = r0
            r1 = 1
            r2.mCancelable = r1
            r2.mShowsDialog = r1
            r1 = -1
            r2.mBackStackId = r1
            androidx.fragment.app.DialogFragment$4 r1 = new androidx.fragment.app.DialogFragment$4
            r1.<init>(r2)
            r2.mObserver = r1
            r2.mDialogCreated = r0
            return
    }

    public DialogFragment(int r2) {
            r1 = this;
            r1.<init>(r2)
            androidx.fragment.app.DialogFragment$a r2 = new androidx.fragment.app.DialogFragment$a
            r2.<init>(r1)
            r1.mDismissRunnable = r2
            androidx.fragment.app.DialogFragment$b r2 = new androidx.fragment.app.DialogFragment$b
            r2.<init>(r1)
            r1.mOnCancelListener = r2
            androidx.fragment.app.DialogFragment$c r2 = new androidx.fragment.app.DialogFragment$c
            r2.<init>(r1)
            r1.mOnDismissListener = r2
            r2 = 0
            r1.mStyle = r2
            r1.mTheme = r2
            r0 = 1
            r1.mCancelable = r0
            r1.mShowsDialog = r0
            r0 = -1
            r1.mBackStackId = r0
            androidx.fragment.app.DialogFragment$4 r0 = new androidx.fragment.app.DialogFragment$4
            r0.<init>(r1)
            r1.mObserver = r0
            r1.mDialogCreated = r2
            return
    }

    public static /* synthetic */ android.app.Dialog access$000(androidx.fragment.app.DialogFragment r0) {
            android.app.Dialog r0 = r0.mDialog
            return r0
    }

    public static /* synthetic */ android.content.DialogInterface.OnDismissListener access$100(androidx.fragment.app.DialogFragment r0) {
            android.content.DialogInterface$OnDismissListener r0 = r0.mOnDismissListener
            return r0
    }

    public static /* synthetic */ boolean access$200(androidx.fragment.app.DialogFragment r0) {
            boolean r0 = r0.mShowsDialog
            return r0
    }

    private void dismissInternal(boolean r5, boolean r6, boolean r7) {
            r4 = this;
            boolean r0 = r4.mDismissed
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r4.mDismissed = r0
            r1 = 0
            r4.mShownByMe = r1
            android.app.Dialog r2 = r4.mDialog
            r3 = 0
            if (r2 == 0) goto L33
            r2.setOnDismissListener(r3)
            android.app.Dialog r2 = r4.mDialog
            r2.dismiss()
            if (r6 != 0) goto L33
            android.os.Looper r6 = android.os.Looper.myLooper()
            android.os.Handler r2 = r4.mHandler
            android.os.Looper r2 = r2.getLooper()
            if (r6 != r2) goto L2c
            android.app.Dialog r6 = r4.mDialog
            r4.onDismiss(r6)
            goto L33
        L2c:
            android.os.Handler r6 = r4.mHandler
            java.lang.Runnable r2 = r4.mDismissRunnable
            r6.post(r2)
        L33:
            r4.mViewDestroyed = r0
            int r6 = r4.mBackStackId
            if (r6 < 0) goto L77
            java.lang.String r6 = "Bad id: "
            if (r7 == 0) goto L56
            androidx.fragment.app.G r5 = r4.getParentFragmentManager()
            int r7 = r4.mBackStackId
            if (r7 < 0) goto L49
            r5.V(r7, r0)
            goto L69
        L49:
            r5.getClass()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = F9.c.a(r7, r6)
            r4.<init>(r5)
            throw r4
        L56:
            androidx.fragment.app.G r7 = r4.getParentFragmentManager()
            int r1 = r4.mBackStackId
            r7.getClass()
            if (r1 < 0) goto L6d
            androidx.fragment.app.G$r r6 = new androidx.fragment.app.G$r
            r6.<init>(r7, r3, r1, r0)
            r7.w(r6, r5)
        L69:
            r5 = -1
            r4.mBackStackId = r5
            return
        L6d:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = F9.c.a(r1, r6)
            r4.<init>(r5)
            throw r4
        L77:
            androidx.fragment.app.G r6 = r4.getParentFragmentManager()
            r6.getClass()
            androidx.fragment.app.a r2 = new androidx.fragment.app.a
            r2.<init>(r6)
            r2.f30993p = r0
            r2.m(r4)
            if (r7 == 0) goto L8e
            r2.i()
            return
        L8e:
            if (r5 == 0) goto L94
            r2.h(r0)
            return
        L94:
            r2.h(r1)
            return
    }

    private void prepareDialog(android.os.Bundle r4) {
            r3 = this;
            boolean r0 = r3.mShowsDialog
            if (r0 != 0) goto L5
            goto L4f
        L5:
            boolean r0 = r3.mDialogCreated
            if (r0 != 0) goto L4f
            r0 = 0
            r1 = 1
            r3.mCreatingDialog = r1     // Catch: java.lang.Throwable -> L2c
            android.app.Dialog r4 = r3.onCreateDialog(r4)     // Catch: java.lang.Throwable -> L2c
            r3.mDialog = r4     // Catch: java.lang.Throwable -> L2c
            boolean r2 = r3.mShowsDialog     // Catch: java.lang.Throwable -> L2c
            if (r2 == 0) goto L46
            int r2 = r3.mStyle     // Catch: java.lang.Throwable -> L2c
            r3.setupDialog(r4, r2)     // Catch: java.lang.Throwable -> L2c
            android.content.Context r4 = r3.getContext()     // Catch: java.lang.Throwable -> L2c
            boolean r2 = r4 instanceof android.app.Activity     // Catch: java.lang.Throwable -> L2c
            if (r2 == 0) goto L2e
            android.app.Dialog r2 = r3.mDialog     // Catch: java.lang.Throwable -> L2c
            android.app.Activity r4 = (android.app.Activity) r4     // Catch: java.lang.Throwable -> L2c
            r2.setOwnerActivity(r4)     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2c:
            r4 = move-exception
            goto L4c
        L2e:
            android.app.Dialog r4 = r3.mDialog     // Catch: java.lang.Throwable -> L2c
            boolean r2 = r3.mCancelable     // Catch: java.lang.Throwable -> L2c
            r4.setCancelable(r2)     // Catch: java.lang.Throwable -> L2c
            android.app.Dialog r4 = r3.mDialog     // Catch: java.lang.Throwable -> L2c
            android.content.DialogInterface$OnCancelListener r2 = r3.mOnCancelListener     // Catch: java.lang.Throwable -> L2c
            r4.setOnCancelListener(r2)     // Catch: java.lang.Throwable -> L2c
            android.app.Dialog r4 = r3.mDialog     // Catch: java.lang.Throwable -> L2c
            android.content.DialogInterface$OnDismissListener r2 = r3.mOnDismissListener     // Catch: java.lang.Throwable -> L2c
            r4.setOnDismissListener(r2)     // Catch: java.lang.Throwable -> L2c
            r3.mDialogCreated = r1     // Catch: java.lang.Throwable -> L2c
            goto L49
        L46:
            r4 = 0
            r3.mDialog = r4     // Catch: java.lang.Throwable -> L2c
        L49:
            r3.mCreatingDialog = r0
            return
        L4c:
            r3.mCreatingDialog = r0
            throw r4
        L4f:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public androidx.fragment.app.AbstractC2873v createFragmentContainer() {
            r2 = this;
            androidx.fragment.app.v r0 = super.createFragmentContainer()
            androidx.fragment.app.DialogFragment$d r1 = new androidx.fragment.app.DialogFragment$d
            r1.<init>(r2, r0)
            return r1
    }

    public void dismiss() {
            r1 = this;
            r0 = 0
            r1.dismissInternal(r0, r0, r0)
            return
    }

    public void dismissAllowingStateLoss() {
            r2 = this;
            r0 = 1
            r1 = 0
            r2.dismissInternal(r0, r1, r1)
            return
    }

    public void dismissNow() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.dismissInternal(r0, r0, r1)
            return
    }

    public android.app.Dialog getDialog() {
            r0 = this;
            android.app.Dialog r0 = r0.mDialog
            return r0
    }

    public boolean getShowsDialog() {
            r0 = this;
            boolean r0 = r0.mShowsDialog
            return r0
    }

    public int getTheme() {
            r0 = this;
            int r0 = r0.mTheme
            return r0
    }

    public boolean isCancelable() {
            r0 = this;
            boolean r0 = r0.mCancelable
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @java.lang.Deprecated
    public void onActivityCreated(android.os.Bundle r1) {
            r0 = this;
            super.onActivityCreated(r1)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onAttach(android.content.Context r2) {
            r1 = this;
            super.onAttach(r2)
            androidx.lifecycle.H r2 = r1.getViewLifecycleOwnerLiveData()
            androidx.lifecycle.K<androidx.lifecycle.C> r0 = r1.mObserver
            r2.observeForever(r0)
            boolean r2 = r1.mShownByMe
            if (r2 != 0) goto L13
            r2 = 0
            r1.mDismissed = r2
        L13:
            return
    }

    public void onCancel(android.content.DialogInterface r1) {
            r0 = this;
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            android.os.Handler r0 = new android.os.Handler
            r0.<init>()
            r3.mHandler = r0
            int r0 = r3.mContainerId
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L12
            r0 = r1
            goto L13
        L12:
            r0 = r2
        L13:
            r3.mShowsDialog = r0
            if (r4 == 0) goto L42
            java.lang.String r0 = "android:style"
            int r0 = r4.getInt(r0, r2)
            r3.mStyle = r0
            java.lang.String r0 = "android:theme"
            int r0 = r4.getInt(r0, r2)
            r3.mTheme = r0
            java.lang.String r0 = "android:cancelable"
            boolean r0 = r4.getBoolean(r0, r1)
            r3.mCancelable = r0
            java.lang.String r0 = "android:showsDialog"
            boolean r1 = r3.mShowsDialog
            boolean r0 = r4.getBoolean(r0, r1)
            r3.mShowsDialog = r0
            java.lang.String r0 = "android:backStackId"
            r1 = -1
            int r4 = r4.getInt(r0, r1)
            r3.mBackStackId = r4
        L42:
            return
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle r2) {
            r1 = this;
            r2 = 3
            boolean r2 = androidx.fragment.app.G.M(r2)
            if (r2 == 0) goto La
            r1.toString()
        La:
            e.m r2 = new e.m
            android.content.Context r0 = r1.requireContext()
            int r1 = r1.getTheme()
            r2.<init>(r0, r1)
            return r2
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
            r2 = this;
            super.onDestroyView()
            android.app.Dialog r0 = r2.mDialog
            if (r0 == 0) goto L21
            r1 = 1
            r2.mViewDestroyed = r1
            r1 = 0
            r0.setOnDismissListener(r1)
            android.app.Dialog r0 = r2.mDialog
            r0.dismiss()
            boolean r0 = r2.mDismissed
            if (r0 != 0) goto L1c
            android.app.Dialog r0 = r2.mDialog
            r2.onDismiss(r0)
        L1c:
            r2.mDialog = r1
            r0 = 0
            r2.mDialogCreated = r0
        L21:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onDetach() {
            r1 = this;
            super.onDetach()
            boolean r0 = r1.mShownByMe
            if (r0 != 0) goto Le
            boolean r0 = r1.mDismissed
            if (r0 != 0) goto Le
            r0 = 1
            r1.mDismissed = r0
        Le:
            androidx.lifecycle.H r0 = r1.getViewLifecycleOwnerLiveData()
            androidx.lifecycle.K<androidx.lifecycle.C> r1 = r1.mObserver
            r0.removeObserver(r1)
            return
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(android.content.DialogInterface r2) {
            r1 = this;
            boolean r2 = r1.mViewDestroyed
            if (r2 != 0) goto L13
            r2 = 3
            boolean r2 = androidx.fragment.app.G.M(r2)
            if (r2 == 0) goto Le
            r1.toString()
        Le:
            r2 = 0
            r0 = 1
            r1.dismissInternal(r0, r0, r2)
        L13:
            return
    }

    public android.view.View onFindViewById(int r1) {
            r0 = this;
            android.app.Dialog r0 = r0.mDialog
            if (r0 == 0) goto L9
            android.view.View r0 = r0.findViewById(r1)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public android.view.LayoutInflater onGetLayoutInflater(android.os.Bundle r4) {
            r3 = this;
            android.view.LayoutInflater r0 = super.onGetLayoutInflater(r4)
            boolean r1 = r3.mShowsDialog
            r2 = 2
            if (r1 == 0) goto L27
            boolean r1 = r3.mCreatingDialog
            if (r1 == 0) goto Le
            goto L27
        Le:
            r3.prepareDialog(r4)
            boolean r4 = androidx.fragment.app.G.M(r2)
            if (r4 == 0) goto L1a
            r3.toString()
        L1a:
            android.app.Dialog r3 = r3.mDialog
            if (r3 == 0) goto L37
            android.content.Context r3 = r3.getContext()
            android.view.LayoutInflater r3 = r0.cloneInContext(r3)
            return r3
        L27:
            boolean r4 = androidx.fragment.app.G.M(r2)
            if (r4 == 0) goto L37
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r1 = "getting layout inflater for DialogFragment "
            r4.<init>(r1)
            r4.append(r3)
        L37:
            return r0
    }

    public boolean onHasView() {
            r0 = this;
            boolean r0 = r0.mDialogCreated
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onSaveInstanceState(android.os.Bundle r4) {
            r3 = this;
            super.onSaveInstanceState(r4)
            android.app.Dialog r0 = r3.mDialog
            if (r0 == 0) goto L16
            android.os.Bundle r0 = r0.onSaveInstanceState()
            java.lang.String r1 = "android:dialogShowing"
            r2 = 0
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "android:savedDialogState"
            r4.putBundle(r1, r0)
        L16:
            int r0 = r3.mStyle
            if (r0 == 0) goto L1f
            java.lang.String r1 = "android:style"
            r4.putInt(r1, r0)
        L1f:
            int r0 = r3.mTheme
            if (r0 == 0) goto L28
            java.lang.String r1 = "android:theme"
            r4.putInt(r1, r0)
        L28:
            boolean r0 = r3.mCancelable
            if (r0 != 0) goto L31
            java.lang.String r1 = "android:cancelable"
            r4.putBoolean(r1, r0)
        L31:
            boolean r0 = r3.mShowsDialog
            if (r0 != 0) goto L3a
            java.lang.String r1 = "android:showsDialog"
            r4.putBoolean(r1, r0)
        L3a:
            int r3 = r3.mBackStackId
            r0 = -1
            if (r3 == r0) goto L44
            java.lang.String r0 = "android:backStackId"
            r4.putInt(r0, r3)
        L44:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onStart() {
            r2 = this;
            super.onStart()
            android.app.Dialog r0 = r2.mDialog
            if (r0 == 0) goto L20
            r1 = 0
            r2.mViewDestroyed = r1
            r0.show()
            android.app.Dialog r0 = r2.mDialog
            android.view.Window r0 = r0.getWindow()
            android.view.View r0 = r0.getDecorView()
            Jc.a.e(r0, r2)
            D1.v.k(r0, r2)
            W.K.h(r0, r2)
        L20:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onStop() {
            r0 = this;
            super.onStop()
            android.app.Dialog r0 = r0.mDialog
            if (r0 == 0) goto La
            r0.hide()
        La:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewStateRestored(android.os.Bundle r2) {
            r1 = this;
            super.onViewStateRestored(r2)
            android.app.Dialog r0 = r1.mDialog
            if (r0 == 0) goto L16
            if (r2 == 0) goto L16
            java.lang.String r0 = "android:savedDialogState"
            android.os.Bundle r2 = r2.getBundle(r0)
            if (r2 == 0) goto L16
            android.app.Dialog r1 = r1.mDialog
            r1.onRestoreInstanceState(r2)
        L16:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void performCreateView(android.view.LayoutInflater r1, android.view.ViewGroup r2, android.os.Bundle r3) {
            r0 = this;
            super.performCreateView(r1, r2, r3)
            android.view.View r1 = r0.mView
            if (r1 != 0) goto L1a
            android.app.Dialog r1 = r0.mDialog
            if (r1 == 0) goto L1a
            if (r3 == 0) goto L1a
            java.lang.String r1 = "android:savedDialogState"
            android.os.Bundle r1 = r3.getBundle(r1)
            if (r1 == 0) goto L1a
            android.app.Dialog r0 = r0.mDialog
            r0.onRestoreInstanceState(r1)
        L1a:
            return
    }

    public final p089e.m requireComponentDialog() {
            r4 = this;
            android.app.Dialog r0 = r4.requireDialog()
            boolean r1 = r0 instanceof p089e.m
            if (r1 == 0) goto Lb
            e.m r0 = (p089e.m) r0
            return r0
        Lb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "DialogFragment "
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r4 = " did not return a ComponentDialog instance from requireDialog(). The actual Dialog is "
            r2.append(r4)
            r2.append(r0)
            java.lang.String r4 = r2.toString()
            r1.<init>(r4)
            throw r1
    }

    public final android.app.Dialog requireDialog() {
            r3 = this;
            android.app.Dialog r0 = r3.getDialog()
            if (r0 == 0) goto L7
            return r0
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DialogFragment "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = " does not have a Dialog."
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public void setCancelable(boolean r1) {
            r0 = this;
            r0.mCancelable = r1
            android.app.Dialog r0 = r0.mDialog
            if (r0 == 0) goto L9
            r0.setCancelable(r1)
        L9:
            return
    }

    public void setShowsDialog(boolean r1) {
            r0 = this;
            r0.mShowsDialog = r1
            return
    }

    public void setStyle(int r3, int r4) {
            r2 = this;
            r0 = 2
            boolean r1 = androidx.fragment.app.G.M(r0)
            if (r1 == 0) goto La
            r2.toString()
        La:
            r2.mStyle = r3
            if (r3 == r0) goto L11
            r0 = 3
            if (r3 != r0) goto L16
        L11:
            r3 = 16973913(0x1030059, float:2.406115E-38)
            r2.mTheme = r3
        L16:
            if (r4 == 0) goto L1a
            r2.mTheme = r4
        L1a:
            return
    }

    public void setupDialog(android.app.Dialog r2, int r3) {
            r1 = this;
            r1 = 1
            if (r3 == r1) goto L15
            r0 = 2
            if (r3 == r0) goto L15
            r0 = 3
            if (r3 == r0) goto La
            return
        La:
            android.view.Window r3 = r2.getWindow()
            if (r3 == 0) goto L15
            r0 = 24
            r3.addFlags(r0)
        L15:
            r2.requestWindowFeature(r1)
            return
    }

    public int show(androidx.fragment.app.S r3, java.lang.String r4) {
            r2 = this;
            r0 = 0
            r2.mDismissed = r0
            r1 = 1
            r2.mShownByMe = r1
            r3.d(r0, r2, r4, r1)
            r2.mViewDestroyed = r0
            androidx.fragment.app.a r3 = (androidx.fragment.app.C2853a) r3
            int r3 = r3.h(r0)
            r2.mBackStackId = r3
            return r3
    }

    public void show(androidx.fragment.app.G r4, java.lang.String r5) {
            r3 = this;
            r0 = 0
            r3.mDismissed = r0
            r1 = 1
            r3.mShownByMe = r1
            r4.getClass()
            androidx.fragment.app.a r2 = new androidx.fragment.app.a
            r2.<init>(r4)
            r2.f30993p = r1
            r2.d(r0, r3, r5, r1)
            r2.h(r0)
            return
    }

    public void showNow(androidx.fragment.app.G r4, java.lang.String r5) {
            r3 = this;
            r0 = 0
            r3.mDismissed = r0
            r1 = 1
            r3.mShownByMe = r1
            r4.getClass()
            androidx.fragment.app.a r2 = new androidx.fragment.app.a
            r2.<init>(r4)
            r2.f30993p = r1
            r2.d(r0, r3, r5, r1)
            r2.i()
            return
    }
}

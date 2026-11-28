package androidx.fragment.app;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.AbstractC8989G.r;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import java.util.Objects;
import p067D1.C0767v;
import p118F9.C1357c;
import p204Jc.C2859a;
import p457W.C7296K;
import p609e.DialogC18202m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DialogFragment extends ComponentCallbacksC9028o implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    private static final String SAVED_BACK_STACK_ID = "android:backStackId";
    private static final String SAVED_CANCELABLE = "android:cancelable";
    private static final String SAVED_DIALOG_STATE_TAG = "android:savedDialogState";
    private static final String SAVED_INTERNAL_DIALOG_SHOWING = "android:dialogShowing";
    private static final String SAVED_SHOWS_DIALOG = "android:showsDialog";
    private static final String SAVED_STYLE = "android:style";
    private static final String SAVED_THEME = "android:theme";
    public static final int STYLE_NORMAL = 0;
    public static final int STYLE_NO_FRAME = 2;
    public static final int STYLE_NO_INPUT = 3;
    public static final int STYLE_NO_TITLE = 1;
    private int mBackStackId;
    private boolean mCancelable;
    private boolean mCreatingDialog;
    private Dialog mDialog;
    private boolean mDialogCreated;
    private Runnable mDismissRunnable;
    private boolean mDismissed;
    private Handler mHandler;
    private InterfaceC9141K<InterfaceC9131C> mObserver;
    private DialogInterface.OnCancelListener mOnCancelListener;
    private DialogInterface.OnDismissListener mOnDismissListener;
    private boolean mShownByMe;
    private boolean mShowsDialog;
    private int mStyle;
    private int mTheme;
    private boolean mViewDestroyed;

    /* JADX INFO: renamed from: androidx.fragment.app.DialogFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC8983a implements Runnable {
        public RunnableC8983a() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public final void run() {
            DialogFragment dialogFragment = DialogFragment.this;
            dialogFragment.mOnDismissListener.onDismiss(dialogFragment.mDialog);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.DialogFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public class DialogInterfaceOnCancelListenerC8984b implements DialogInterface.OnCancelListener {
        public DialogInterfaceOnCancelListenerC8984b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public final void onCancel(DialogInterface dialogInterface) {
            DialogFragment dialogFragment = DialogFragment.this;
            if (dialogFragment.mDialog != null) {
                dialogFragment.onCancel(dialogFragment.mDialog);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.DialogFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public class DialogInterfaceOnDismissListenerC8985c implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC8985c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public final void onDismiss(DialogInterface dialogInterface) {
            DialogFragment dialogFragment = DialogFragment.this;
            if (dialogFragment.mDialog != null) {
                dialogFragment.onDismiss(dialogFragment.mDialog);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.DialogFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public class C8986d extends AbstractC9035v {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC9035v f31315a;

        public C8986d(AbstractC9035v abstractC9035v) {
            this.f31315a = abstractC9035v;
        }

        @Override // androidx.fragment.app.AbstractC9035v
        /* JADX INFO: renamed from: c */
        public final View mo12146c(int i10) {
            AbstractC9035v abstractC9035v = this.f31315a;
            return abstractC9035v.mo12147f() ? abstractC9035v.mo12146c(i10) : DialogFragment.this.onFindViewById(i10);
        }

        @Override // androidx.fragment.app.AbstractC9035v
        /* JADX INFO: renamed from: f */
        public final boolean mo12147f() {
            return this.f31315a.mo12147f() || DialogFragment.this.onHasView();
        }
    }

    public DialogFragment() {
        this.mDismissRunnable = new RunnableC8983a();
        this.mOnCancelListener = new DialogInterfaceOnCancelListenerC8984b();
        this.mOnDismissListener = new DialogInterfaceOnDismissListenerC8985c();
        this.mStyle = 0;
        this.mTheme = 0;
        this.mCancelable = true;
        this.mShowsDialog = true;
        this.mBackStackId = -1;
        this.mObserver = new InterfaceC9141K<InterfaceC9131C>() { // from class: androidx.fragment.app.DialogFragment.4
            @Override // androidx.lifecycle.InterfaceC9141K
            @SuppressLint({"SyntheticAccessor"})
            public void onChanged(InterfaceC9131C interfaceC9131C) {
                if (interfaceC9131C == null || !DialogFragment.this.mShowsDialog) {
                    return;
                }
                View viewRequireView = DialogFragment.this.requireView();
                if (viewRequireView.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                }
                if (DialogFragment.this.mDialog != null) {
                    if (AbstractC8989G.m12151M(3)) {
                        toString();
                        Objects.toString(DialogFragment.this.mDialog);
                    }
                    DialogFragment.this.mDialog.setContentView(viewRequireView);
                }
            }
        };
        this.mDialogCreated = false;
    }

    private void dismissInternal(boolean z10, boolean z11, boolean z12) {
        if (this.mDismissed) {
            return;
        }
        this.mDismissed = true;
        this.mShownByMe = false;
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.mDialog.dismiss();
            if (!z11) {
                if (Looper.myLooper() == this.mHandler.getLooper()) {
                    onDismiss(this.mDialog);
                } else {
                    this.mHandler.post(this.mDismissRunnable);
                }
            }
        }
        this.mViewDestroyed = true;
        if (this.mBackStackId < 0) {
            AbstractC8989G parentFragmentManager = getParentFragmentManager();
            parentFragmentManager.getClass();
            C9008a c9008a = new C9008a(parentFragmentManager);
            c9008a.f31454p = true;
            c9008a.m12302m(this);
            if (z12) {
                c9008a.m12298i();
                return;
            } else if (z10) {
                c9008a.m12297h(true);
                return;
            } else {
                c9008a.m12297h(false);
                return;
            }
        }
        if (z12) {
            AbstractC8989G parentFragmentManager2 = getParentFragmentManager();
            int i10 = this.mBackStackId;
            if (i10 < 0) {
                parentFragmentManager2.getClass();
                throw new IllegalArgumentException(C1357c.m2282a(i10, "Bad id: "));
            }
            parentFragmentManager2.m12171V(i10, 1);
        } else {
            AbstractC8989G parentFragmentManager3 = getParentFragmentManager();
            int i11 = this.mBackStackId;
            parentFragmentManager3.getClass();
            if (i11 < 0) {
                throw new IllegalArgumentException(C1357c.m2282a(i11, "Bad id: "));
            }
            parentFragmentManager3.m12211w(parentFragmentManager3.new r(null, i11, 1), z10);
        }
        this.mBackStackId = -1;
    }

    private void prepareDialog(Bundle bundle) {
        if (this.mShowsDialog && !this.mDialogCreated) {
            try {
                this.mCreatingDialog = true;
                Dialog dialogOnCreateDialog = onCreateDialog(bundle);
                this.mDialog = dialogOnCreateDialog;
                if (this.mShowsDialog) {
                    setupDialog(dialogOnCreateDialog, this.mStyle);
                    Context context = getContext();
                    if (context instanceof Activity) {
                        this.mDialog.setOwnerActivity((Activity) context);
                    }
                    this.mDialog.setCancelable(this.mCancelable);
                    this.mDialog.setOnCancelListener(this.mOnCancelListener);
                    this.mDialog.setOnDismissListener(this.mOnDismissListener);
                    this.mDialogCreated = true;
                } else {
                    this.mDialog = null;
                }
            } finally {
                this.mCreatingDialog = false;
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public AbstractC9035v createFragmentContainer() {
        return new C8986d(super.createFragmentContainer());
    }

    public void dismiss() {
        dismissInternal(false, false, false);
    }

    public void dismissAllowingStateLoss() {
        dismissInternal(true, false, false);
    }

    public void dismissNow() {
        dismissInternal(false, false, true);
    }

    public Dialog getDialog() {
        return this.mDialog;
    }

    public boolean getShowsDialog() {
        return this.mShowsDialog;
    }

    public int getTheme() {
        return this.mTheme;
    }

    public boolean isCancelable() {
        return this.mCancelable;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onAttach(Context context) {
        super.onAttach(context);
        getViewLifecycleOwnerLiveData().observeForever(this.mObserver);
        if (this.mShownByMe) {
            return;
        }
        this.mDismissed = false;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mHandler = new Handler();
        this.mShowsDialog = this.mContainerId == 0;
        if (bundle != null) {
            this.mStyle = bundle.getInt(SAVED_STYLE, 0);
            this.mTheme = bundle.getInt(SAVED_THEME, 0);
            this.mCancelable = bundle.getBoolean(SAVED_CANCELABLE, true);
            this.mShowsDialog = bundle.getBoolean(SAVED_SHOWS_DIALOG, this.mShowsDialog);
            this.mBackStackId = bundle.getInt(SAVED_BACK_STACK_ID, -1);
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        if (AbstractC8989G.m12151M(3)) {
            toString();
        }
        return new DialogC18202m(requireContext(), getTheme());
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onDestroyView() {
        super.onDestroyView();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            this.mViewDestroyed = true;
            dialog.setOnDismissListener(null);
            this.mDialog.dismiss();
            if (!this.mDismissed) {
                onDismiss(this.mDialog);
            }
            this.mDialog = null;
            this.mDialogCreated = false;
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onDetach() {
        super.onDetach();
        if (!this.mShownByMe && !this.mDismissed) {
            this.mDismissed = true;
        }
        getViewLifecycleOwnerLiveData().removeObserver(this.mObserver);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.mViewDestroyed) {
            return;
        }
        if (AbstractC8989G.m12151M(3)) {
            toString();
        }
        dismissInternal(true, true, false);
    }

    public View onFindViewById(int i10) {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            return dialog.findViewById(i10);
        }
        return null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        if (this.mShowsDialog && !this.mCreatingDialog) {
            prepareDialog(bundle);
            if (AbstractC8989G.m12151M(2)) {
                toString();
            }
            Dialog dialog = this.mDialog;
            if (dialog != null) {
                return layoutInflaterOnGetLayoutInflater.cloneInContext(dialog.getContext());
            }
        } else if (AbstractC8989G.m12151M(2)) {
            new StringBuilder("getting layout inflater for DialogFragment ").append(this);
        }
        return layoutInflaterOnGetLayoutInflater;
    }

    public boolean onHasView() {
        return this.mDialogCreated;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean(SAVED_INTERNAL_DIALOG_SHOWING, false);
            bundle.putBundle(SAVED_DIALOG_STATE_TAG, bundleOnSaveInstanceState);
        }
        int i10 = this.mStyle;
        if (i10 != 0) {
            bundle.putInt(SAVED_STYLE, i10);
        }
        int i11 = this.mTheme;
        if (i11 != 0) {
            bundle.putInt(SAVED_THEME, i11);
        }
        boolean z10 = this.mCancelable;
        if (!z10) {
            bundle.putBoolean(SAVED_CANCELABLE, z10);
        }
        boolean z11 = this.mShowsDialog;
        if (!z11) {
            bundle.putBoolean(SAVED_SHOWS_DIALOG, z11);
        }
        int i12 = this.mBackStackId;
        if (i12 != -1) {
            bundle.putInt(SAVED_BACK_STACK_ID, i12);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onStart() {
        super.onStart();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            this.mViewDestroyed = false;
            dialog.show();
            View decorView = this.mDialog.getWindow().getDecorView();
            C2859a.m4707e(decorView, this);
            C0767v.m1399k(decorView, this);
            C7296K.m9765h(decorView, this);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onStop() {
        super.onStop();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewStateRestored(Bundle bundle) {
        Bundle bundle2;
        super.onViewStateRestored(bundle);
        if (this.mDialog == null || bundle == null || (bundle2 = bundle.getBundle(SAVED_DIALOG_STATE_TAG)) == null) {
            return;
        }
        this.mDialog.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.performCreateView(layoutInflater, viewGroup, bundle);
        if (this.mView != null || this.mDialog == null || bundle == null || (bundle2 = bundle.getBundle(SAVED_DIALOG_STATE_TAG)) == null) {
            return;
        }
        this.mDialog.onRestoreInstanceState(bundle2);
    }

    public final DialogC18202m requireComponentDialog() {
        Dialog dialogRequireDialog = requireDialog();
        if (dialogRequireDialog instanceof DialogC18202m) {
            return (DialogC18202m) dialogRequireDialog;
        }
        throw new IllegalStateException("DialogFragment " + this + " did not return a ComponentDialog instance from requireDialog(). The actual Dialog is " + dialogRequireDialog);
    }

    public final Dialog requireDialog() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            return dialog;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void setCancelable(boolean z10) {
        this.mCancelable = z10;
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.setCancelable(z10);
        }
    }

    public void setShowsDialog(boolean z10) {
        this.mShowsDialog = z10;
    }

    public void setStyle(int i10, int i11) {
        if (AbstractC8989G.m12151M(2)) {
            toString();
        }
        this.mStyle = i10;
        if (i10 == 2 || i10 == 3) {
            this.mTheme = R.style.Theme.Panel;
        }
        if (i11 != 0) {
            this.mTheme = i11;
        }
    }

    public void setupDialog(Dialog dialog, int i10) {
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void show(AbstractC8989G abstractC8989G, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        abstractC8989G.getClass();
        C9008a c9008a = new C9008a(abstractC8989G);
        c9008a.f31454p = true;
        c9008a.mo12268d(0, this, str, 1);
        c9008a.m12297h(false);
    }

    public void showNow(AbstractC8989G abstractC8989G, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        abstractC8989G.getClass();
        C9008a c9008a = new C9008a(abstractC8989G);
        c9008a.f31454p = true;
        c9008a.mo12268d(0, this, str, 1);
        c9008a.m12298i();
    }

    public int show(AbstractC9000S abstractC9000S, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        abstractC9000S.mo12268d(0, this, str, 1);
        this.mViewDestroyed = false;
        int iM12297h = ((C9008a) abstractC9000S).m12297h(false);
        this.mBackStackId = iM12297h;
        return iM12297h;
    }

    public DialogFragment(int i10) {
        super(i10);
        this.mDismissRunnable = new RunnableC8983a();
        this.mOnCancelListener = new DialogInterfaceOnCancelListenerC8984b();
        this.mOnDismissListener = new DialogInterfaceOnDismissListenerC8985c();
        this.mStyle = 0;
        this.mTheme = 0;
        this.mCancelable = true;
        this.mShowsDialog = true;
        this.mBackStackId = -1;
        this.mObserver = new InterfaceC9141K<InterfaceC9131C>() { // from class: androidx.fragment.app.DialogFragment.4
            @Override // androidx.lifecycle.InterfaceC9141K
            @SuppressLint({"SyntheticAccessor"})
            public void onChanged(InterfaceC9131C interfaceC9131C) {
                if (interfaceC9131C == null || !DialogFragment.this.mShowsDialog) {
                    return;
                }
                View viewRequireView = DialogFragment.this.requireView();
                if (viewRequireView.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                }
                if (DialogFragment.this.mDialog != null) {
                    if (AbstractC8989G.m12151M(3)) {
                        toString();
                        Objects.toString(DialogFragment.this.mDialog);
                    }
                    DialogFragment.this.mDialog.setContentView(viewRequireView);
                }
            }
        };
        this.mDialogCreated = false;
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}

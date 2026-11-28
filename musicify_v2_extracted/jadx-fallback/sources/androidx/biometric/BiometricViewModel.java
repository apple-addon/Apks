package androidx.biometric;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class BiometricViewModel extends androidx.lifecycle.b0 {
    private androidx.biometric.a mAuthenticationCallbackProvider;
    private androidx.lifecycle.MutableLiveData<androidx.biometric.b> mAuthenticationError;
    private androidx.lifecycle.MutableLiveData<java.lang.CharSequence> mAuthenticationHelpMessage;
    private androidx.lifecycle.MutableLiveData<androidx.biometric.h> mAuthenticationResult;
    private int mCanceledFrom;
    private androidx.biometric.k mCancellationSignalProvider;
    private androidx.biometric.g mClientCallback;
    private java.util.concurrent.Executor mClientExecutor;
    private androidx.biometric.i mCryptoObject;
    private androidx.lifecycle.MutableLiveData<java.lang.CharSequence> mFingerprintDialogHelpMessage;
    private int mFingerprintDialogPreviousState;
    private androidx.lifecycle.MutableLiveData<java.lang.Integer> mFingerprintDialogState;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> mIsAuthenticationFailurePending;
    private boolean mIsAwaitingResult;
    private boolean mIsConfirmingDeviceCredential;
    private boolean mIsDelayingPrompt;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> mIsFingerprintDialogCancelPending;
    private boolean mIsFingerprintDialogDismissedInstantly;
    private boolean mIsIgnoringCancel;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> mIsNegativeButtonPressPending;
    private boolean mIsPromptShowing;
    private android.content.DialogInterface.OnClickListener mNegativeButtonListener;
    private java.lang.CharSequence mNegativeButtonTextOverride;
    private androidx.biometric.j mPromptInfo;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.biometric.g {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements java.util.concurrent.Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Handler f29845a;

        public b() {
                r2 = this;
                r2.<init>()
                android.os.Handler r0 = new android.os.Handler
                android.os.Looper r1 = android.os.Looper.getMainLooper()
                r0.<init>(r1)
                r2.f29845a = r0
                return
        }

        @Override // java.util.concurrent.Executor
        public final void execute(java.lang.Runnable r1) {
                r0 = this;
                android.os.Handler r0 = r0.f29845a
                r0.post(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements android.content.DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.ref.WeakReference<androidx.biometric.BiometricViewModel> f29846a;

        public c(androidx.biometric.BiometricViewModel r2) {
                r1 = this;
                r1.<init>()
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r2)
                r1.f29846a = r0
                return
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(android.content.DialogInterface r1, int r2) {
                r0 = this;
                java.lang.ref.WeakReference<androidx.biometric.BiometricViewModel> r0 = r0.f29846a
                java.lang.Object r1 = r0.get()
                if (r1 == 0) goto L12
                java.lang.Object r0 = r0.get()
                androidx.biometric.BiometricViewModel r0 = (androidx.biometric.BiometricViewModel) r0
                r1 = 1
                r0.setNegativeButtonPressPending(r1)
            L12:
                return
        }
    }

    public BiometricViewModel() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mCanceledFrom = r0
            r1 = 1
            r2.mIsFingerprintDialogDismissedInstantly = r1
            r2.mFingerprintDialogPreviousState = r0
            return
    }

    private static <T> void updateValue(androidx.lifecycle.MutableLiveData<T> r2, T r3) {
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            java.lang.Thread r1 = r1.getThread()
            if (r0 != r1) goto L12
            r2.setValue(r3)
            return
        L12:
            r2.postValue(r3)
            return
    }

    public int getAllowedAuthenticators() {
            r0 = this;
            r0 = 0
            return r0
    }

    public androidx.biometric.a getAuthenticationCallbackProvider() {
            r2 = this;
            androidx.biometric.a r0 = r2.mAuthenticationCallbackProvider
            if (r0 != 0) goto L10
            androidx.biometric.a r0 = new androidx.biometric.a
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r2)
            r0.<init>()
            r2.mAuthenticationCallbackProvider = r0
        L10:
            androidx.biometric.a r2 = r2.mAuthenticationCallbackProvider
            return r2
    }

    public androidx.lifecycle.MutableLiveData<androidx.biometric.b> getAuthenticationError() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<androidx.biometric.b> r0 = r1.mAuthenticationError
            if (r0 != 0) goto Lb
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mAuthenticationError = r0
        Lb:
            androidx.lifecycle.MutableLiveData<androidx.biometric.b> r1 = r1.mAuthenticationError
            return r1
    }

    public androidx.lifecycle.H<java.lang.CharSequence> getAuthenticationHelpMessage() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.CharSequence> r0 = r1.mAuthenticationHelpMessage
            if (r0 != 0) goto Lb
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mAuthenticationHelpMessage = r0
        Lb:
            androidx.lifecycle.MutableLiveData<java.lang.CharSequence> r1 = r1.mAuthenticationHelpMessage
            return r1
    }

    public androidx.lifecycle.H<androidx.biometric.h> getAuthenticationResult() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<androidx.biometric.h> r0 = r1.mAuthenticationResult
            if (r0 != 0) goto Lb
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mAuthenticationResult = r0
        Lb:
            androidx.lifecycle.MutableLiveData<androidx.biometric.h> r1 = r1.mAuthenticationResult
            return r1
    }

    public int getCanceledFrom() {
            r0 = this;
            int r0 = r0.mCanceledFrom
            return r0
    }

    public androidx.biometric.k getCancellationSignalProvider() {
            r1 = this;
            androidx.biometric.k r0 = r1.mCancellationSignalProvider
            if (r0 != 0) goto Lb
            androidx.biometric.k r0 = new androidx.biometric.k
            r0.<init>()
            r1.mCancellationSignalProvider = r0
        Lb:
            androidx.biometric.k r1 = r1.mCancellationSignalProvider
            return r1
    }

    public androidx.biometric.g getClientCallback() {
            r1 = this;
            androidx.biometric.g r0 = r1.mClientCallback
            if (r0 != 0) goto Lb
            androidx.biometric.BiometricViewModel$a r0 = new androidx.biometric.BiometricViewModel$a
            r0.<init>()
            r1.mClientCallback = r0
        Lb:
            androidx.biometric.g r1 = r1.mClientCallback
            return r1
    }

    public java.util.concurrent.Executor getClientExecutor() {
            r0 = this;
            java.util.concurrent.Executor r0 = r0.mClientExecutor
            if (r0 == 0) goto L5
            return r0
        L5:
            androidx.biometric.BiometricViewModel$b r0 = new androidx.biometric.BiometricViewModel$b
            r0.<init>()
            return r0
    }

    public androidx.biometric.i getCryptoObject() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.CharSequence getDescription() {
            r0 = this;
            r0 = 0
            return r0
    }

    public androidx.lifecycle.H<java.lang.CharSequence> getFingerprintDialogHelpMessage() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.CharSequence> r0 = r1.mFingerprintDialogHelpMessage
            if (r0 != 0) goto Lb
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mFingerprintDialogHelpMessage = r0
        Lb:
            androidx.lifecycle.MutableLiveData<java.lang.CharSequence> r1 = r1.mFingerprintDialogHelpMessage
            return r1
    }

    public int getFingerprintDialogPreviousState() {
            r0 = this;
            int r0 = r0.mFingerprintDialogPreviousState
            return r0
    }

    public androidx.lifecycle.H<java.lang.Integer> getFingerprintDialogState() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r1.mFingerprintDialogState
            if (r0 != 0) goto Lb
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mFingerprintDialogState = r0
        Lb:
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r1.mFingerprintDialogState
            return r1
    }

    public int getInferredAuthenticationResultType() {
            r1 = this;
            int r1 = r1.getAllowedAuthenticators()
            r0 = r1 & 32767(0x7fff, float:4.5916E-41)
            if (r0 == 0) goto L11
            r0 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto Lf
            goto L11
        Lf:
            r1 = 2
            return r1
        L11:
            r1 = -1
            return r1
    }

    public android.content.DialogInterface.OnClickListener getNegativeButtonListener() {
            r1 = this;
            android.content.DialogInterface$OnClickListener r0 = r1.mNegativeButtonListener
            if (r0 != 0) goto Lb
            androidx.biometric.BiometricViewModel$c r0 = new androidx.biometric.BiometricViewModel$c
            r0.<init>(r1)
            r1.mNegativeButtonListener = r0
        Lb:
            android.content.DialogInterface$OnClickListener r1 = r1.mNegativeButtonListener
            return r1
    }

    public java.lang.CharSequence getNegativeButtonText() {
            r0 = this;
            java.lang.CharSequence r0 = r0.mNegativeButtonTextOverride
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 0
            return r0
    }

    public java.lang.CharSequence getSubtitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.CharSequence getTitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    public androidx.lifecycle.H<java.lang.Boolean> isAuthenticationFailurePending() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r1.mIsAuthenticationFailurePending
            if (r0 != 0) goto Lb
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mIsAuthenticationFailurePending = r0
        Lb:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.mIsAuthenticationFailurePending
            return r1
    }

    public boolean isAwaitingResult() {
            r0 = this;
            boolean r0 = r0.mIsAwaitingResult
            return r0
    }

    public boolean isConfirmationRequired() {
            r0 = this;
            r0 = 1
            return r0
    }

    public boolean isConfirmingDeviceCredential() {
            r0 = this;
            boolean r0 = r0.mIsConfirmingDeviceCredential
            return r0
    }

    public boolean isDelayingPrompt() {
            r0 = this;
            boolean r0 = r0.mIsDelayingPrompt
            return r0
    }

    public androidx.lifecycle.H<java.lang.Boolean> isFingerprintDialogCancelPending() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r1.mIsFingerprintDialogCancelPending
            if (r0 != 0) goto Lb
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mIsFingerprintDialogCancelPending = r0
        Lb:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.mIsFingerprintDialogCancelPending
            return r1
    }

    public boolean isFingerprintDialogDismissedInstantly() {
            r0 = this;
            boolean r0 = r0.mIsFingerprintDialogDismissedInstantly
            return r0
    }

    public boolean isIgnoringCancel() {
            r0 = this;
            boolean r0 = r0.mIsIgnoringCancel
            return r0
    }

    public androidx.lifecycle.H<java.lang.Boolean> isNegativeButtonPressPending() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r1.mIsNegativeButtonPressPending
            if (r0 != 0) goto Lb
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mIsNegativeButtonPressPending = r0
        Lb:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.mIsNegativeButtonPressPending
            return r1
    }

    public boolean isPromptShowing() {
            r0 = this;
            boolean r0 = r0.mIsPromptShowing
            return r0
    }

    public void resetClientCallback() {
            r1 = this;
            r0 = 0
            r1.mClientCallback = r0
            return
    }

    public void setAuthenticationError(androidx.biometric.b r2) {
            r1 = this;
            androidx.lifecycle.MutableLiveData<androidx.biometric.b> r0 = r1.mAuthenticationError
            if (r0 != 0) goto Lb
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mAuthenticationError = r0
        Lb:
            androidx.lifecycle.MutableLiveData<androidx.biometric.b> r1 = r1.mAuthenticationError
            updateValue(r1, r2)
            return
    }

    public void setAuthenticationFailurePending(boolean r2) {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r1.mIsAuthenticationFailurePending
            if (r0 != 0) goto Lb
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mIsAuthenticationFailurePending = r0
        Lb:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.mIsAuthenticationFailurePending
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            updateValue(r1, r2)
            return
    }

    public void setAuthenticationHelpMessage(java.lang.CharSequence r2) {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.CharSequence> r0 = r1.mAuthenticationHelpMessage
            if (r0 != 0) goto Lb
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mAuthenticationHelpMessage = r0
        Lb:
            androidx.lifecycle.MutableLiveData<java.lang.CharSequence> r1 = r1.mAuthenticationHelpMessage
            updateValue(r1, r2)
            return
    }

    public void setAuthenticationResult(androidx.biometric.h r2) {
            r1 = this;
            androidx.lifecycle.MutableLiveData<androidx.biometric.h> r0 = r1.mAuthenticationResult
            if (r0 != 0) goto Lb
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mAuthenticationResult = r0
        Lb:
            androidx.lifecycle.MutableLiveData<androidx.biometric.h> r1 = r1.mAuthenticationResult
            updateValue(r1, r2)
            return
    }

    public void setAwaitingResult(boolean r1) {
            r0 = this;
            r0.mIsAwaitingResult = r1
            return
    }

    public void setCanceledFrom(int r1) {
            r0 = this;
            r0.mCanceledFrom = r1
            return
    }

    public void setClientCallback(androidx.biometric.g r1) {
            r0 = this;
            r0.mClientCallback = r1
            return
    }

    public void setClientExecutor(java.util.concurrent.Executor r1) {
            r0 = this;
            r0.mClientExecutor = r1
            return
    }

    public void setConfirmingDeviceCredential(boolean r1) {
            r0 = this;
            r0.mIsConfirmingDeviceCredential = r1
            return
    }

    public void setCryptoObject(androidx.biometric.i r1) {
            r0 = this;
            return
    }

    public void setDelayingPrompt(boolean r1) {
            r0 = this;
            r0.mIsDelayingPrompt = r1
            return
    }

    public void setFingerprintDialogCancelPending(boolean r2) {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r1.mIsFingerprintDialogCancelPending
            if (r0 != 0) goto Lb
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mIsFingerprintDialogCancelPending = r0
        Lb:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.mIsFingerprintDialogCancelPending
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            updateValue(r1, r2)
            return
    }

    public void setFingerprintDialogDismissedInstantly(boolean r1) {
            r0 = this;
            r0.mIsFingerprintDialogDismissedInstantly = r1
            return
    }

    public void setFingerprintDialogHelpMessage(java.lang.CharSequence r2) {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.CharSequence> r0 = r1.mFingerprintDialogHelpMessage
            if (r0 != 0) goto Lb
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mFingerprintDialogHelpMessage = r0
        Lb:
            androidx.lifecycle.MutableLiveData<java.lang.CharSequence> r1 = r1.mFingerprintDialogHelpMessage
            updateValue(r1, r2)
            return
    }

    public void setFingerprintDialogPreviousState(int r1) {
            r0 = this;
            r0.mFingerprintDialogPreviousState = r1
            return
    }

    public void setFingerprintDialogState(int r2) {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r1.mFingerprintDialogState
            if (r0 != 0) goto Lb
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mFingerprintDialogState = r0
        Lb:
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r1.mFingerprintDialogState
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            updateValue(r1, r2)
            return
    }

    public void setIgnoringCancel(boolean r1) {
            r0 = this;
            r0.mIsIgnoringCancel = r1
            return
    }

    public void setNegativeButtonPressPending(boolean r2) {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r1.mIsNegativeButtonPressPending
            if (r0 != 0) goto Lb
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.mIsNegativeButtonPressPending = r0
        Lb:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.mIsNegativeButtonPressPending
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            updateValue(r1, r2)
            return
    }

    public void setNegativeButtonTextOverride(java.lang.CharSequence r1) {
            r0 = this;
            r0.mNegativeButtonTextOverride = r1
            return
    }

    public void setPromptInfo(androidx.biometric.j r1) {
            r0 = this;
            return
    }

    public void setPromptShowing(boolean r1) {
            r0 = this;
            r0.mIsPromptShowing = r1
            return
    }
}

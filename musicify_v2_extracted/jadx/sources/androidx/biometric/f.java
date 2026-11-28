package androidx.biometric;

import C3.C0993k;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;
import androidx.lifecycle.K;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f extends ComponentCallbacksC2867o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BiometricViewModel f29851a;

    public f() {
        new Handler(Looper.getMainLooper());
    }

    public final void d1() {
        if (getActivity() != null) {
            this.f29851a.getCryptoObject();
        }
    }

    public final void dismiss() {
        this.f29851a.setPromptShowing(false);
        this.f29851a.setPromptShowing(false);
        if (isAdded()) {
            G parentFragmentManager = getParentFragmentManager();
            l lVar = (l) parentFragmentManager.E("androidx.biometric.FingerprintDialogFragment");
            if (lVar != null) {
                if (lVar.isAdded()) {
                    lVar.dismissAllowingStateLoss();
                } else {
                    C2853a c2853a = new C2853a(parentFragmentManager);
                    c2853a.m(lVar);
                    c2853a.h(true);
                }
            }
        }
        if (!this.f29851a.isConfirmingDeviceCredential() && isAdded()) {
            G parentFragmentManager2 = getParentFragmentManager();
            parentFragmentManager2.getClass();
            C2853a c2853a2 = new C2853a(parentFragmentManager2);
            c2853a2.m(this);
            c2853a2.h(true);
        }
        if (getContext() != null) {
            String str = Build.MODEL;
        }
    }

    public final void e1(int i10, CharSequence charSequence) {
        if (!this.f29851a.isConfirmingDeviceCredential() && this.f29851a.isAwaitingResult()) {
            this.f29851a.setAwaitingResult(false);
            this.f29851a.getClientExecutor().execute(new c(this, i10, charSequence));
        }
        dismiss();
    }

    public final void f1(h hVar) {
        if (this.f29851a.isAwaitingResult()) {
            this.f29851a.setAwaitingResult(false);
            this.f29851a.getClientExecutor().execute(new e(this, hVar));
        }
        dismiss();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1) {
            this.f29851a.setConfirmingDeviceCredential(false);
            if (i11 == -1) {
                f1(new h());
            } else {
                e1(10, getString(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getActivity() == null) {
            return;
        }
        ActivityC2871t owner = getActivity();
        kotlin.jvm.internal.l.g(owner, "owner");
        f0 viewModelStore = owner.getViewModelStore();
        e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(BiometricViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        BiometricViewModel biometricViewModel = (BiometricViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        this.f29851a = biometricViewModel;
        biometricViewModel.getAuthenticationResult().observe(this, new K<h>() { // from class: androidx.biometric.BiometricFragment$1
            @Override // androidx.lifecycle.K
            public void onChanged(h hVar) {
                if (hVar != null) {
                    this.this$0.f1(hVar);
                    this.this$0.f29851a.setAuthenticationResult(null);
                }
            }
        });
        this.f29851a.getAuthenticationError().observe(this, new K<b>() { // from class: androidx.biometric.BiometricFragment$2
            @Override // androidx.lifecycle.K
            public void onChanged(b bVar) {
                if (bVar != null) {
                    f fVar = this.this$0;
                    fVar.getClass();
                    fVar.getContext();
                    fVar.d1();
                    fVar.e1(8, fVar.getString(R.string.default_error_msg) + " 8");
                    this.this$0.f29851a.setAuthenticationError(null);
                }
            }
        });
        this.f29851a.getAuthenticationHelpMessage().observe(this, new K<CharSequence>() { // from class: androidx.biometric.BiometricFragment$3
            @Override // androidx.lifecycle.K
            public void onChanged(CharSequence charSequence) {
                if (charSequence != null) {
                    this.this$0.d1();
                    this.this$0.f29851a.setAuthenticationError(null);
                }
            }
        });
        this.f29851a.isAuthenticationFailurePending().observe(this, new K<Boolean>() { // from class: androidx.biometric.BiometricFragment$4
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                if (bool.booleanValue()) {
                    f fVar = this.this$0;
                    fVar.d1();
                    if (fVar.f29851a.isAwaitingResult()) {
                        fVar.f29851a.getClientExecutor().execute(new d(fVar));
                    }
                    this.this$0.f29851a.setAuthenticationFailurePending(false);
                }
            }
        });
        this.f29851a.isNegativeButtonPressPending().observe(this, new K<Boolean>() { // from class: androidx.biometric.BiometricFragment$5
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                if (bool.booleanValue()) {
                    this.this$0.getClass();
                    f fVar = this.this$0;
                    CharSequence negativeButtonText = fVar.f29851a.getNegativeButtonText();
                    if (negativeButtonText == null) {
                        negativeButtonText = fVar.getString(R.string.default_error_msg);
                    }
                    fVar.e1(13, negativeButtonText);
                    if (!fVar.f29851a.isIgnoringCancel()) {
                        fVar.d1();
                        fVar.f29851a.getCancellationSignalProvider().getClass();
                    }
                    this.this$0.f29851a.setNegativeButtonPressPending(false);
                }
            }
        });
        this.f29851a.isFingerprintDialogCancelPending().observe(this, new K<Boolean>() { // from class: androidx.biometric.BiometricFragment$6
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                if (bool.booleanValue()) {
                    f fVar = this.this$0;
                    if (!fVar.f29851a.isIgnoringCancel()) {
                        fVar.d1();
                        fVar.f29851a.getCancellationSignalProvider().getClass();
                    }
                    this.this$0.dismiss();
                    this.this$0.f29851a.setFingerprintDialogCancelPending(false);
                }
            }
        });
    }
}

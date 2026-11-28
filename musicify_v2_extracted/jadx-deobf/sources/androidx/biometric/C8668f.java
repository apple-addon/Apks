package androidx.biometric;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.R;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p047C3.C0532k;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: androidx.biometric.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C8668f extends ComponentCallbacksC9028o {

    /* JADX INFO: renamed from: a */
    public BiometricViewModel f30288a;

    public C8668f() {
        new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: d1 */
    public final void m11380d1() {
        if (getActivity() != null) {
            this.f30288a.getCryptoObject();
        }
    }

    public final void dismiss() {
        this.f30288a.setPromptShowing(false);
        this.f30288a.setPromptShowing(false);
        if (isAdded()) {
            AbstractC8989G parentFragmentManager = getParentFragmentManager();
            C8674l c8674l = (C8674l) parentFragmentManager.m12158E("androidx.biometric.FingerprintDialogFragment");
            if (c8674l != null) {
                if (c8674l.isAdded()) {
                    c8674l.dismissAllowingStateLoss();
                } else {
                    C9008a c9008a = new C9008a(parentFragmentManager);
                    c9008a.m12302m(c8674l);
                    c9008a.m12297h(true);
                }
            }
        }
        if (!this.f30288a.isConfirmingDeviceCredential() && isAdded()) {
            AbstractC8989G parentFragmentManager2 = getParentFragmentManager();
            parentFragmentManager2.getClass();
            C9008a c9008a2 = new C9008a(parentFragmentManager2);
            c9008a2.m12302m(this);
            c9008a2.m12297h(true);
        }
        if (getContext() != null) {
            String str = Build.MODEL;
        }
    }

    /* JADX INFO: renamed from: e1 */
    public final void m11381e1(int i10, CharSequence charSequence) {
        if (!this.f30288a.isConfirmingDeviceCredential() && this.f30288a.isAwaitingResult()) {
            this.f30288a.setAwaitingResult(false);
            this.f30288a.getClientExecutor().execute(new RunnableC8665c(this, i10, charSequence));
        }
        dismiss();
    }

    /* JADX INFO: renamed from: f1 */
    public final void m11382f1(C8670h c8670h) {
        if (this.f30288a.isAwaitingResult()) {
            this.f30288a.setAwaitingResult(false);
            this.f30288a.getClientExecutor().execute(new RunnableC8667e(this, c8670h));
        }
        dismiss();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1) {
            this.f30288a.setConfirmingDeviceCredential(false);
            if (i11 == -1) {
                m11382f1(new C8670h());
            } else {
                m11381e1(10, getString(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getActivity() == null) {
            return;
        }
        ActivityC9033t owner = getActivity();
        C19981l.m26525g(owner, "owner");
        C9167f0 viewModelStore = owner.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(BiometricViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        BiometricViewModel biometricViewModel = (BiometricViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        this.f30288a = biometricViewModel;
        biometricViewModel.getAuthenticationResult().observe(this, new InterfaceC9141K<C8670h>() { // from class: androidx.biometric.BiometricFragment$1
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(C8670h c8670h) {
                if (c8670h != null) {
                    this.this$0.m11382f1(c8670h);
                    this.this$0.f30288a.setAuthenticationResult(null);
                }
            }
        });
        this.f30288a.getAuthenticationError().observe(this, new InterfaceC9141K<C8664b>() { // from class: androidx.biometric.BiometricFragment$2
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(C8664b c8664b) {
                if (c8664b != null) {
                    C8668f c8668f = this.this$0;
                    c8668f.getClass();
                    c8668f.getContext();
                    c8668f.m11380d1();
                    c8668f.m11381e1(8, c8668f.getString(R.string.default_error_msg) + " 8");
                    this.this$0.f30288a.setAuthenticationError(null);
                }
            }
        });
        this.f30288a.getAuthenticationHelpMessage().observe(this, new InterfaceC9141K<CharSequence>() { // from class: androidx.biometric.BiometricFragment$3
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(CharSequence charSequence) {
                if (charSequence != null) {
                    this.this$0.m11380d1();
                    this.this$0.f30288a.setAuthenticationError(null);
                }
            }
        });
        this.f30288a.isAuthenticationFailurePending().observe(this, new InterfaceC9141K<Boolean>() { // from class: androidx.biometric.BiometricFragment$4
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                if (bool.booleanValue()) {
                    C8668f c8668f = this.this$0;
                    c8668f.m11380d1();
                    if (c8668f.f30288a.isAwaitingResult()) {
                        c8668f.f30288a.getClientExecutor().execute(new RunnableC8666d(c8668f));
                    }
                    this.this$0.f30288a.setAuthenticationFailurePending(false);
                }
            }
        });
        this.f30288a.isNegativeButtonPressPending().observe(this, new InterfaceC9141K<Boolean>() { // from class: androidx.biometric.BiometricFragment$5
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                if (bool.booleanValue()) {
                    this.this$0.getClass();
                    C8668f c8668f = this.this$0;
                    CharSequence negativeButtonText = c8668f.f30288a.getNegativeButtonText();
                    if (negativeButtonText == null) {
                        negativeButtonText = c8668f.getString(R.string.default_error_msg);
                    }
                    c8668f.m11381e1(13, negativeButtonText);
                    if (!c8668f.f30288a.isIgnoringCancel()) {
                        c8668f.m11380d1();
                        c8668f.f30288a.getCancellationSignalProvider().getClass();
                    }
                    this.this$0.f30288a.setNegativeButtonPressPending(false);
                }
            }
        });
        this.f30288a.isFingerprintDialogCancelPending().observe(this, new InterfaceC9141K<Boolean>() { // from class: androidx.biometric.BiometricFragment$6
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                if (bool.booleanValue()) {
                    C8668f c8668f = this.this$0;
                    if (!c8668f.f30288a.isIgnoringCancel()) {
                        c8668f.m11380d1();
                        c8668f.f30288a.getCancellationSignalProvider().getClass();
                    }
                    this.this$0.dismiss();
                    this.this$0.f30288a.setFingerprintDialogCancelPending(false);
                }
            }
        });
    }
}

package androidx.biometric;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.DialogInterfaceC8598d;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.R;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import ni.C20883a;
import p047C3.C0532k;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: androidx.biometric.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C8674l extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public final Handler f30289a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    public final a f30290b = new a();

    /* JADX INFO: renamed from: c */
    public BiometricViewModel f30291c;

    /* JADX INFO: renamed from: d */
    public int f30292d;

    /* JADX INFO: renamed from: e */
    public int f30293e;

    /* JADX INFO: renamed from: f */
    public ImageView f30294f;

    /* JADX INFO: renamed from: g */
    public TextView f30295g;

    /* JADX INFO: renamed from: androidx.biometric.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C8674l c8674l = C8674l.this;
            Context context = c8674l.getContext();
            if (context == null) {
                return;
            }
            c8674l.f30291c.setFingerprintDialogState(1);
            c8674l.f30291c.setFingerprintDialogHelpMessage(context.getString(R.string.fingerprint_dialog_touch_sensor));
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            C8674l.this.f30291c.setNegativeButtonPressPending(true);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.l$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static void m11384a(Drawable drawable) {
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.l$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {
        /* JADX INFO: renamed from: a */
        public static int m11385a() {
            return R.attr.colorError;
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final int m11383d1(int i10) {
        Context context = getContext();
        ActivityC9033t activity = getActivity();
        if (context == null || activity == null) {
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(typedValue.data, new int[]{i10});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.f30291c.setFingerprintDialogCancelPending(true);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityC9033t activity = getActivity();
        if (activity != null) {
            C9167f0 viewModelStore = activity.getViewModelStore();
            C9165e0.c defaultViewModelProviderFactory = activity.getDefaultViewModelProviderFactory();
            C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, activity.getDefaultViewModelCreationExtras());
            InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(BiometricViewModel.class);
            String strMo26514h = interfaceC23815dM27454k.mo26514h();
            if (strMo26514h == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            BiometricViewModel biometricViewModel = (BiometricViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
            this.f30291c = biometricViewModel;
            biometricViewModel.getFingerprintDialogState().observe(this, new InterfaceC9141K<Integer>() { // from class: androidx.biometric.FingerprintDialogFragment$3
                @Override // androidx.lifecycle.InterfaceC9141K
                public void onChanged(Integer num) {
                    C8674l c8674l = this.this$0;
                    c8674l.f30289a.removeCallbacks(c8674l.f30290b);
                    C8674l c8674l2 = this.this$0;
                    int iIntValue = num.intValue();
                    if (c8674l2.f30294f != null) {
                        int fingerprintDialogPreviousState = c8674l2.f30291c.getFingerprintDialogPreviousState();
                        Context context = c8674l2.getContext();
                        Drawable drawable = null;
                        if (context != null) {
                            int i10 = R.drawable.fingerprint_dialog_fp_icon;
                            if (fingerprintDialogPreviousState == 0 && iIntValue == 1) {
                                drawable = context.getDrawable(i10);
                            } else {
                                if (fingerprintDialogPreviousState == 1 && iIntValue == 2) {
                                    i10 = R.drawable.fingerprint_dialog_error;
                                } else if ((fingerprintDialogPreviousState == 2 && iIntValue == 1) || (fingerprintDialogPreviousState == 1 && iIntValue == 3)) {
                                }
                                drawable = context.getDrawable(i10);
                            }
                        }
                        if (drawable != null) {
                            c8674l2.f30294f.setImageDrawable(drawable);
                            if ((fingerprintDialogPreviousState != 0 || iIntValue != 1) && ((fingerprintDialogPreviousState == 1 && iIntValue == 2) || (fingerprintDialogPreviousState == 2 && iIntValue == 1))) {
                                C8674l.c.m11384a(drawable);
                            }
                            c8674l2.f30291c.setFingerprintDialogPreviousState(iIntValue);
                        }
                    }
                    C8674l c8674l3 = this.this$0;
                    int iIntValue2 = num.intValue();
                    TextView textView = c8674l3.f30295g;
                    if (textView != null) {
                        textView.setTextColor(iIntValue2 == 2 ? c8674l3.f30292d : c8674l3.f30293e);
                    }
                    C8674l c8674l4 = this.this$0;
                    c8674l4.f30289a.postDelayed(c8674l4.f30290b, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
                }
            });
            this.f30291c.getFingerprintDialogHelpMessage().observe(this, new InterfaceC9141K<CharSequence>() { // from class: androidx.biometric.FingerprintDialogFragment$4
                @Override // androidx.lifecycle.InterfaceC9141K
                public void onChanged(CharSequence charSequence) {
                    C8674l c8674l = this.this$0;
                    c8674l.f30289a.removeCallbacks(c8674l.f30290b);
                    TextView textView = this.this$0.f30295g;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                    C8674l c8674l2 = this.this$0;
                    c8674l2.f30289a.postDelayed(c8674l2.f30290b, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
                }
            });
        }
        this.f30292d = m11383d1(d.m11385a());
        this.f30293e = m11383d1(android.R.attr.textColorSecondary);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        DialogInterfaceC8598d.a aVar = new DialogInterfaceC8598d.a(requireContext());
        aVar.setTitle(this.f30291c.getTitle());
        View viewInflate = LayoutInflater.from(aVar.getContext()).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            CharSequence subtitle = this.f30291c.getSubtitle();
            if (TextUtils.isEmpty(subtitle)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(subtitle);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            CharSequence description = this.f30291c.getDescription();
            if (TextUtils.isEmpty(description)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(description);
            }
        }
        this.f30294f = (ImageView) viewInflate.findViewById(R.id.fingerprint_icon);
        this.f30295g = (TextView) viewInflate.findViewById(R.id.fingerprint_error);
        aVar.m11193b((this.f30291c.getAllowedAuthenticators() & 32768) != 0 ? getString(R.string.confirm_device_credential_password) : this.f30291c.getNegativeButtonText(), new b());
        aVar.setView(viewInflate);
        DialogInterfaceC8598d dialogInterfaceC8598dCreate = aVar.create();
        dialogInterfaceC8598dCreate.setCanceledOnTouchOutside(false);
        return dialogInterfaceC8598dCreate;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        this.f30289a.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        this.f30291c.setFingerprintDialogPreviousState(0);
        this.f30291c.setFingerprintDialogState(1);
        this.f30291c.setFingerprintDialogHelpMessage(getString(R.string.fingerprint_dialog_touch_sensor));
    }
}

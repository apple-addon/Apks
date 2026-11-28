package androidx.biometric;

import C3.C0993k;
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
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.K;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.R;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class l extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f29852a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f29853b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BiometricViewModel f29854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f29857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f29858g;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            l lVar = l.this;
            Context context = lVar.getContext();
            if (context == null) {
                return;
            }
            lVar.f29854c.setFingerprintDialogState(1);
            lVar.f29854c.setFingerprintDialogHelpMessage(context.getString(R.string.fingerprint_dialog_touch_sensor));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            l.this.f29854c.setNegativeButtonPressPending(true);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public static void a(Drawable drawable) {
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {
        public static int a() {
            return R.attr.colorError;
        }
    }

    public final int d1(int i10) {
        Context context = getContext();
        ActivityC2871t activity = getActivity();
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
        this.f29854c.setFingerprintDialogCancelPending(true);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityC2871t activity = getActivity();
        if (activity != null) {
            f0 viewModelStore = activity.getViewModelStore();
            e0.c defaultViewModelProviderFactory = activity.getDefaultViewModelProviderFactory();
            p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, activity.getDefaultViewModelCreationExtras());
            p445vi.d dVarK = p287ni.a.k(BiometricViewModel.class);
            String strH = dVarK.h();
            if (strH == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            BiometricViewModel biometricViewModel = (BiometricViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
            this.f29854c = biometricViewModel;
            biometricViewModel.getFingerprintDialogState().observe(this, new K<Integer>() { // from class: androidx.biometric.FingerprintDialogFragment$3
                @Override // androidx.lifecycle.K
                public void onChanged(Integer num) {
                    l lVar = this.this$0;
                    lVar.f29852a.removeCallbacks(lVar.f29853b);
                    l lVar2 = this.this$0;
                    int iIntValue = num.intValue();
                    if (lVar2.f29857f != null) {
                        int fingerprintDialogPreviousState = lVar2.f29854c.getFingerprintDialogPreviousState();
                        Context context = lVar2.getContext();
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
                            lVar2.f29857f.setImageDrawable(drawable);
                            if ((fingerprintDialogPreviousState != 0 || iIntValue != 1) && ((fingerprintDialogPreviousState == 1 && iIntValue == 2) || (fingerprintDialogPreviousState == 2 && iIntValue == 1))) {
                                l.c.a(drawable);
                            }
                            lVar2.f29854c.setFingerprintDialogPreviousState(iIntValue);
                        }
                    }
                    l lVar3 = this.this$0;
                    int iIntValue2 = num.intValue();
                    TextView textView = lVar3.f29858g;
                    if (textView != null) {
                        textView.setTextColor(iIntValue2 == 2 ? lVar3.f29855d : lVar3.f29856e);
                    }
                    l lVar4 = this.this$0;
                    lVar4.f29852a.postDelayed(lVar4.f29853b, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
                }
            });
            this.f29854c.getFingerprintDialogHelpMessage().observe(this, new K<CharSequence>() { // from class: androidx.biometric.FingerprintDialogFragment$4
                @Override // androidx.lifecycle.K
                public void onChanged(CharSequence charSequence) {
                    l lVar = this.this$0;
                    lVar.f29852a.removeCallbacks(lVar.f29853b);
                    TextView textView = this.this$0.f29858g;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                    l lVar2 = this.this$0;
                    lVar2.f29852a.postDelayed(lVar2.f29853b, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
                }
            });
        }
        this.f29855d = d1(d.a());
        this.f29856e = d1(android.R.attr.textColorSecondary);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(requireContext());
        aVar.setTitle(this.f29854c.getTitle());
        View viewInflate = LayoutInflater.from(aVar.getContext()).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            CharSequence subtitle = this.f29854c.getSubtitle();
            if (TextUtils.isEmpty(subtitle)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(subtitle);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            CharSequence description = this.f29854c.getDescription();
            if (TextUtils.isEmpty(description)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(description);
            }
        }
        this.f29857f = (ImageView) viewInflate.findViewById(R.id.fingerprint_icon);
        this.f29858g = (TextView) viewInflate.findViewById(R.id.fingerprint_error);
        aVar.b((this.f29854c.getAllowedAuthenticators() & 32768) != 0 ? getString(R.string.confirm_device_credential_password) : this.f29854c.getNegativeButtonText(), new b());
        aVar.setView(viewInflate);
        androidx.appcompat.app.d dVarCreate = aVar.create();
        dVarCreate.setCanceledOnTouchOutside(false);
        return dVarCreate;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        this.f29852a.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        this.f29854c.setFingerprintDialogPreviousState(0);
        this.f29854c.setFingerprintDialogState(1);
        this.f29854c.setFingerprintDialogHelpMessage(getString(R.string.fingerprint_dialog_touch_sensor));
    }
}

package com.apple.android.music.settings.fragment;

import Ck.C1036v;
import Vb.A0;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.a0;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.amplify.AmplifyLoadingViewModel;
import com.apple.android.music.collection.mediaapi.fragment.C3301m0;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import p338q8.H5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GiftCardRedeemDialog extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageView f49145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CustomTextButton f49146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FrameLayout f49147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CustomEditText f49148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f49149e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            GiftCardRedeemDialog.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Editable text;
            GiftCardRedeemDialog giftCardRedeemDialog = GiftCardRedeemDialog.this;
            giftCardRedeemDialog.e1(true);
            CustomEditText customEditText = giftCardRedeemDialog.f49148d;
            giftCardRedeemDialog.d1().getRedeemCodeDetails((customEditText == null || (text = customEditText.getText()) == null) ? null : text.toString());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements TextView.OnEditorActionListener {
        public d() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            CustomTextButton customTextButton;
            GiftCardRedeemDialog giftCardRedeemDialog = GiftCardRedeemDialog.this;
            CustomTextButton customTextButton2 = giftCardRedeemDialog.f49146b;
            if (customTextButton2 == null || !customTextButton2.isEnabled() || (customTextButton = giftCardRedeemDialog.f49146b) == null) {
                return false;
            }
            customTextButton.callOnClick();
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return GiftCardRedeemDialog.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f49155a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(e eVar) {
            super(0);
            this.f49155a = eVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f49155a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49156a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f49156a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f49156a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49157a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p020ai.k kVar) {
            super(0);
            this.f49157a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f49157a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f49159b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p020ai.k kVar) {
            super(0);
            this.f49159b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f49159b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = GiftCardRedeemDialog.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public GiftCardRedeemDialog() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new f(new e()));
        this.f49149e = a0.a(this, G.f62970a.b(AmplifyLoadingViewModel.class), new g(kVarA), new h(kVarA), new i(kVarA));
    }

    public final AmplifyLoadingViewModel d1() {
        return (AmplifyLoadingViewModel) this.f49149e.getValue();
    }

    public final void e1(boolean z10) {
        if (z10) {
            FrameLayout frameLayout = this.f49147c;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = this.f49147c;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getResources().getBoolean(R.bool.is_tablet)) {
            setStyle(0, R.style.SignInSheet);
        } else {
            setStyle(0, R.style.WhatsNewFragmentTheme);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        CustomTextButton customTextButton;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCancelable(false);
        }
        ViewDataBinding viewDataBindingD = androidx.databinding.g.d(inflater, R.layout.gift_card_redeem_dialog_fragment, viewGroup, false, androidx.databinding.g.f30585b);
        kotlin.jvm.internal.l.f(viewDataBindingD, "inflate(...)");
        H5 h10 = (H5) viewDataBindingD;
        this.f49148d = h10.f70090a0;
        this.f49147c = h10.f70092c0;
        this.f49145a = h10.f70087X;
        CustomTextButton customTextButton2 = h10.f70089Z;
        this.f49146b = customTextButton2;
        if (customTextButton2 != null) {
            customTextButton2.setEnabled(false);
        }
        CustomTextButton customTextButton3 = this.f49146b;
        if (customTextButton3 != null) {
            customTextButton3.setClickable(false);
        }
        ImageView imageView = this.f49145a;
        if (imageView != null) {
            imageView.setOnClickListener(new a());
        }
        CustomTextButton customTextButton4 = this.f49146b;
        if (customTextButton4 != null) {
            customTextButton4.setOnClickListener(new b());
        }
        CustomEditText customEditText = this.f49148d;
        if (customEditText != null) {
            customEditText.addTextChangedListener(new c());
        }
        CustomEditText customEditText2 = this.f49148d;
        if (customEditText2 != null) {
            customEditText2.setOnEditorActionListener(new d());
        }
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("intent_fragment_redeem_code")) == null || string.length() == 0) {
            CustomEditText customEditText3 = this.f49148d;
            if (customEditText3 != null) {
                customEditText3.requestFocus();
            }
            Object systemService = requireActivity().getSystemService("input_method");
            kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).toggleSoftInput(2, 1);
        } else {
            CustomEditText customEditText4 = this.f49148d;
            if (customEditText4 != null) {
                customEditText4.setText(string);
            }
            CustomTextButton customTextButton5 = this.f49146b;
            if (customTextButton5 != null) {
                customTextButton5.setEnabled(true);
            }
            CustomTextButton customTextButton6 = this.f49146b;
            if (customTextButton6 != null) {
                customTextButton6.setClickable(true);
            }
            if (A.b.g() && (customTextButton = this.f49146b) != null) {
                customTextButton.callOnClick();
            }
        }
        return h10.f30564d;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.l.g(dialog, "dialog");
        SingleLiveEventObservable<G7.a> singleLiveEventObservable = StoreListener.f51171a;
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        StoreListener.a(viewLifecycleOwner);
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        d1().getLoadingLiveData().observe(getViewLifecycleOwner(), new com.apple.android.music.common.actionsheet.lyrics.d(this, 1));
        d1().getRedeemCodeSrvResponseLiveData().observe(getViewLifecycleOwner(), new GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0(new A0(this, 4)));
        SingleLiveEventObservable<G7.a.C0056a> singleLiveEventObservable = StoreListener.f51175e;
        if (singleLiveEventObservable != null) {
            singleLiveEventObservable.observe(getViewLifecycleOwner(), new GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0(new R4.i(this, 7)));
        }
        SingleLiveEventObservable<Boolean> singleLiveEventObservable2 = StoreListener.f51182m;
        if (singleLiveEventObservable2 != null) {
            singleLiveEventObservable2.observe(getViewLifecycleOwner(), new GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0(new L0.g(this, 6)));
        }
        d1().getCodeDetailsResponseLiveData().observe(getViewLifecycleOwner(), new GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0(new R4.j(this, 6)));
        SingleLiveEventObservable<Intent> singleLiveEventObservable3 = StoreListener.l;
        if (singleLiveEventObservable3 != null) {
            singleLiveEventObservable3.observe(getViewLifecycleOwner(), new GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0(new C1036v(this, 5)));
        }
        d1().getRedeemCodeSrvErrorResponseLiveData().observe(getViewLifecycleOwner(), new GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0(new C3301m0(this, 4)));
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements TextWatcher {
        public c() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            Editable text;
            GiftCardRedeemDialog giftCardRedeemDialog = GiftCardRedeemDialog.this;
            CustomEditText customEditText = giftCardRedeemDialog.f49148d;
            String string = (customEditText == null || (text = customEditText.getText()) == null) ? null : text.toString();
            if (string != null) {
                int length = string.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = kotlin.jvm.internal.l.h(string.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                if (string.subSequence(i10, length + 1).toString().length() != 0) {
                    CustomTextButton customTextButton = giftCardRedeemDialog.f49146b;
                    if (customTextButton != null) {
                        customTextButton.setEnabled(true);
                    }
                    CustomTextButton customTextButton2 = giftCardRedeemDialog.f49146b;
                    if (customTextButton2 != null) {
                        customTextButton2.setClickable(true);
                        return;
                    }
                    return;
                }
            }
            CustomTextButton customTextButton3 = giftCardRedeemDialog.f49146b;
            if (customTextButton3 != null) {
                customTextButton3.setEnabled(false);
            }
            CustomTextButton customTextButton4 = giftCardRedeemDialog.f49146b;
            if (customTextButton4 != null) {
                customTextButton4.setClickable(false);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}

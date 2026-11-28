package com.apple.android.music.settings.fragment;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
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
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.amplify.AmplifyLoadingViewModel;
import com.apple.android.music.collection.mediaapi.fragment.C11003m0;
import com.apple.android.music.common.actionsheet.lyrics.C11703d;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p064Ck.C0720v;
import p137G7.C1573a;
import p234L0.C3414g;
import p361R4.C5012i;
import p361R4.C5013j;
import p449Vb.C7086A0;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC21994H5;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GiftCardRedeemDialog extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public ImageView f50512a;

    /* JADX INFO: renamed from: b */
    public CustomTextButton f50513b;

    /* JADX INFO: renamed from: c */
    public FrameLayout f50514c;

    /* JADX INFO: renamed from: d */
    public CustomEditText f50515d;

    /* JADX INFO: renamed from: e */
    public final C9163d0 f50516e;

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.GiftCardRedeemDialog$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnClickListenerC14783a implements View.OnClickListener {
        public ViewOnClickListenerC14783a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            GiftCardRedeemDialog.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.GiftCardRedeemDialog$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnClickListenerC14784b implements View.OnClickListener {
        public ViewOnClickListenerC14784b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Editable text;
            GiftCardRedeemDialog giftCardRedeemDialog = GiftCardRedeemDialog.this;
            giftCardRedeemDialog.m18964e1(true);
            CustomEditText customEditText = giftCardRedeemDialog.f50515d;
            giftCardRedeemDialog.m18963d1().getRedeemCodeDetails((customEditText == null || (text = customEditText.getText()) == null) ? null : text.toString());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.GiftCardRedeemDialog$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14786d implements TextView.OnEditorActionListener {
        public C14786d() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            CustomTextButton customTextButton;
            GiftCardRedeemDialog giftCardRedeemDialog = GiftCardRedeemDialog.this;
            CustomTextButton customTextButton2 = giftCardRedeemDialog.f50513b;
            if (customTextButton2 == null || !customTextButton2.isEnabled() || (customTextButton = giftCardRedeemDialog.f50513b) == null) {
                return false;
            }
            customTextButton.callOnClick();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.GiftCardRedeemDialog$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14787e extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14787e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return GiftCardRedeemDialog.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.GiftCardRedeemDialog$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14788f extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14787e f50522a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14788f(C14787e c14787e) {
            super(0);
            this.f50522a = c14787e;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50522a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.GiftCardRedeemDialog$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14789g extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50523a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14789g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50523a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50523a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.GiftCardRedeemDialog$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14790h extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50524a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14790h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50524a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50524a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.GiftCardRedeemDialog$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14791i extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f50526b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14791i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50526b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50526b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = GiftCardRedeemDialog.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public GiftCardRedeemDialog() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14788f(new C14787e()));
        this.f50516e = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(AmplifyLoadingViewModel.class), new C14789g(interfaceC8534kM11030a), new C14790h(interfaceC8534kM11030a), new C14791i(interfaceC8534kM11030a));
    }

    /* JADX INFO: renamed from: d1 */
    public final AmplifyLoadingViewModel m18963d1() {
        return (AmplifyLoadingViewModel) this.f50516e.getValue();
    }

    /* JADX INFO: renamed from: e1 */
    public final void m18964e1(boolean z10) {
        if (z10) {
            FrameLayout frameLayout = this.f50514c;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = this.f50514c;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getResources().getBoolean(R.bool.is_tablet)) {
            setStyle(0, R.style.SignInSheet);
        } else {
            setStyle(0, R.style.WhatsNewFragmentTheme);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        CustomTextButton customTextButton;
        C19981l.m26525g(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCancelable(false);
        }
        ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(inflater, R.layout.gift_card_redeem_dialog_fragment, viewGroup, false, C8878g.f31039b);
        C19981l.m26524f(viewDataBindingM11715d, "inflate(...)");
        AbstractC21994H5 abstractC21994H5 = (AbstractC21994H5) viewDataBindingM11715d;
        this.f50515d = abstractC21994H5.f71798a0;
        this.f50514c = abstractC21994H5.f71800c0;
        this.f50512a = abstractC21994H5.f71795X;
        CustomTextButton customTextButton2 = abstractC21994H5.f71797Z;
        this.f50513b = customTextButton2;
        if (customTextButton2 != null) {
            customTextButton2.setEnabled(false);
        }
        CustomTextButton customTextButton3 = this.f50513b;
        if (customTextButton3 != null) {
            customTextButton3.setClickable(false);
        }
        ImageView imageView = this.f50512a;
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC14783a());
        }
        CustomTextButton customTextButton4 = this.f50513b;
        if (customTextButton4 != null) {
            customTextButton4.setOnClickListener(new ViewOnClickListenerC14784b());
        }
        CustomEditText customEditText = this.f50515d;
        if (customEditText != null) {
            customEditText.addTextChangedListener(new C14785c());
        }
        CustomEditText customEditText2 = this.f50515d;
        if (customEditText2 != null) {
            customEditText2.setOnEditorActionListener(new C14786d());
        }
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("intent_fragment_redeem_code")) == null || string.length() == 0) {
            CustomEditText customEditText3 = this.f50515d;
            if (customEditText3 != null) {
                customEditText3.requestFocus();
            }
            Object systemService = requireActivity().getSystemService("input_method");
            C19981l.m26523e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).toggleSoftInput(2, 1);
        } else {
            CustomEditText customEditText4 = this.f50515d;
            if (customEditText4 != null) {
                customEditText4.setText(string);
            }
            CustomTextButton customTextButton5 = this.f50513b;
            if (customTextButton5 != null) {
                customTextButton5.setEnabled(true);
            }
            CustomTextButton customTextButton6 = this.f50513b;
            if (customTextButton6 != null) {
                customTextButton6.setClickable(true);
            }
            if (C0001b.m7g() && (customTextButton = this.f50513b) != null) {
                customTextButton.callOnClick();
            }
        }
        return abstractC21994H5.f31017d;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        C19981l.m26525g(dialog, "dialog");
        SingleLiveEventObservable<C1573a> singleLiveEventObservable = StoreListener.f52551a;
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        StoreListener.m19377a(viewLifecycleOwner);
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        m18963d1().getLoadingLiveData().observe(getViewLifecycleOwner(), new C11703d(this, 1));
        m18963d1().getRedeemCodeSrvResponseLiveData().observe(getViewLifecycleOwner(), new GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0(new C7086A0(this, 4)));
        SingleLiveEventObservable<C1573a.a> singleLiveEventObservable = StoreListener.f52555e;
        if (singleLiveEventObservable != null) {
            singleLiveEventObservable.observe(getViewLifecycleOwner(), new GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0(new C5012i(this, 7)));
        }
        SingleLiveEventObservable<Boolean> singleLiveEventObservable2 = StoreListener.f52563m;
        if (singleLiveEventObservable2 != null) {
            singleLiveEventObservable2.observe(getViewLifecycleOwner(), new GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0(new C3414g(this, 6)));
        }
        m18963d1().getCodeDetailsResponseLiveData().observe(getViewLifecycleOwner(), new GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0(new C5013j(this, 6)));
        SingleLiveEventObservable<Intent> singleLiveEventObservable3 = StoreListener.f52562l;
        if (singleLiveEventObservable3 != null) {
            singleLiveEventObservable3.observe(getViewLifecycleOwner(), new GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0(new C0720v(this, 5)));
        }
        m18963d1().getRedeemCodeSrvErrorResponseLiveData().observe(getViewLifecycleOwner(), new GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0(new C11003m0(this, 4)));
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.GiftCardRedeemDialog$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14785c implements TextWatcher {
        public C14785c() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            Editable text;
            GiftCardRedeemDialog giftCardRedeemDialog = GiftCardRedeemDialog.this;
            CustomEditText customEditText = giftCardRedeemDialog.f50515d;
            String string = (customEditText == null || (text = customEditText.getText()) == null) ? null : text.toString();
            if (string != null) {
                int length = string.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = C19981l.m26526h(string.charAt(!z10 ? i10 : length), 32) <= 0;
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
                    CustomTextButton customTextButton = giftCardRedeemDialog.f50513b;
                    if (customTextButton != null) {
                        customTextButton.setEnabled(true);
                    }
                    CustomTextButton customTextButton2 = giftCardRedeemDialog.f50513b;
                    if (customTextButton2 != null) {
                        customTextButton2.setClickable(true);
                        return;
                    }
                    return;
                }
            }
            CustomTextButton customTextButton3 = giftCardRedeemDialog.f50513b;
            if (customTextButton3 != null) {
                customTextButton3.setEnabled(false);
            }
            CustomTextButton customTextButton4 = giftCardRedeemDialog.f50513b;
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

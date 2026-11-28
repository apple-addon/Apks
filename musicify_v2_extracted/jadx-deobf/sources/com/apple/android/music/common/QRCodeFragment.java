package com.apple.android.music.common;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.databinding.C8878g;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.google.android.exoplayer2.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p361R4.C5017n;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22406f5;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/common/QRCodeFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class QRCodeFragment extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public AbstractC22406f5 f41802a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f41803b;

    /* JADX INFO: renamed from: c */
    public final String f41804c;

    /* JADX INFO: renamed from: com.apple.android.music.common.QRCodeFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class DialogC11563a extends Dialog {
        @Override // android.app.Dialog
        public final boolean onTouchEvent(MotionEvent event) {
            C19981l.m26525g(event, "event");
            dismiss();
            return super.onTouchEvent(event);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.QRCodeFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11564b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C11564b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return QRCodeFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.QRCodeFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11565c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11564b f41806a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11565c(C11564b c11564b) {
            super(0);
            this.f41806a = c11564b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f41806a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.QRCodeFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11566d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41807a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11566d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41807a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f41807a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.QRCodeFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11567e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41808a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11567e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41808a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41808a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.QRCodeFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11568f extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f41810b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11568f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41810b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41810b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = QRCodeFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public QRCodeFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C11565c(new C11564b()));
        this.f41803b = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(QRCodeViewModel.class), new C11566d(interfaceC8534kM11030a), new C11567e(interfaceC8534kM11030a), new C11568f(interfaceC8534kM11030a));
        this.f41804c = QRCodeFragment.class.getSimpleName();
    }

    /* JADX INFO: renamed from: d1 */
    public final QRCodeViewModel m15839d1() {
        return (QRCodeViewModel) this.f41803b.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        DialogC11563a dialogC11563a = new DialogC11563a(requireContext(), R.style.SlideInOutDialogAnimation);
        dialogC11563a.setCanceledOnTouchOutside(true);
        Window window = dialogC11563a.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.windowAnimations = R.style.SlideInOutDialogAnimation;
        }
        dialogC11563a.setCancelable(true);
        return dialogC11563a;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        this.f41802a = (AbstractC22406f5) C8878g.m11715d(inflater, R.layout.fragment_qrcode, viewGroup, false, C8878g.f31039b);
        m15839d1().parseArguments(getArguments());
        AbstractC22406f5 abstractC22406f5 = this.f41802a;
        if (abstractC22406f5 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC22406f5.setTitle(m15839d1().getTitle());
        AbstractC22406f5 abstractC22406f6 = this.f41802a;
        if (abstractC22406f6 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC22406f6.mo28899o0(m15839d1().getSubtitle());
        AbstractC22406f5 abstractC22406f7 = this.f41802a;
        if (abstractC22406f7 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        View view = abstractC22406f7.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.qr_code_page_code_size);
        Log.m20256w(this.f41804c, C0001b.m5e("ViewModel URL - ", m15839d1().getUrl()));
        m15839d1().getBitmapLiveData().observe(getViewLifecycleOwner(), new QRCodeFragment$sam$androidx_lifecycle_Observer$0(new C5017n(this, 4)));
        m15839d1().generateQRCode(dimensionPixelSize, 6);
    }
}

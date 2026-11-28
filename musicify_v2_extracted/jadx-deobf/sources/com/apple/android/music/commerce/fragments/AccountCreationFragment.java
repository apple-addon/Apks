package com.apple.android.music.commerce.fragments;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8527d;
import ai.InterfaceC8534k;
import android.accounts.NetworkErrorException;
import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.collection.DialogHostViewModel;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.commerce.AccountCreationWebViewModel;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.commerce.jsinterface.ITunes;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.utils.C15557f1;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p468Wa.ViewOnClickListenerC7432b;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/commerce/fragments/AccountCreationFragment;", "Lcom/apple/android/music/commerce/fragments/StorePageFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountCreationFragment extends StorePageFragment {

    /* JADX INFO: renamed from: Q */
    public static final /* synthetic */ int f41227Q = 0;

    /* JADX INFO: renamed from: M */
    public final C9163d0 f41228M;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.AccountCreationFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11311a extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C11311a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return AccountCreationFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.AccountCreationFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11312b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11311a f41230a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11312b(C11311a c11311a) {
            super(0);
            this.f41230a = c11311a;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f41230a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.AccountCreationFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11313c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41231a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11313c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41231a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f41231a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.AccountCreationFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11314d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41232a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11314d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41232a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41232a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.AccountCreationFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11315e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f41234b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11315e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41234b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41234b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = AccountCreationFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public AccountCreationFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C11312b(new C11311a()));
        this.f41228M = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(AccountCreationWebViewModel.class), new C11313c(interfaceC8534kM11030a), new C11314d(interfaceC8534kM11030a), new C11315e(interfaceC8534kM11030a));
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    /* JADX INFO: renamed from: A1 */
    public final WebViewModel mo15664A1() {
        return (AccountCreationWebViewModel) this.f41228M.getValue();
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    /* JADX INFO: renamed from: C1 */
    public final void mo15665C1(Throwable th2) {
        if (th2 instanceof NetworkErrorException) {
            showLoader(false);
        }
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    /* JADX INFO: renamed from: D1 */
    public final void mo15666D1(Response response) {
        if (response == null) {
            m15709O1(0, null);
            return;
        }
        mo15664A1().setUrl(response.getRequestUrl());
        String strContentType = response.contentType();
        mo15664A1().getUrl();
        mo15664A1().setUrl(mo15664A1().getUrl());
        if (strContentType == null || !C1708A.m2849F(strContentType, "text/html", false)) {
            mo15664A1().getUrl();
        } else {
            m15702H1(response);
        }
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    /* JADX INFO: renamed from: G1 */
    public final boolean mo15667G1() {
        toString();
        return false;
    }

    @Override // com.apple.android.music.commerce.fragments.C11320F
    /* JADX INFO: renamed from: e1 */
    public final void mo15668e1() {
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.C11320F
    /* JADX INFO: renamed from: f1 */
    public final void mo15669f1() {
        View decorView;
        ViewTreeObserver viewTreeObserver;
        Dialog dialog = getDialog();
        final Window window = dialog != null ? dialog.getWindow() : null;
        Resources resources = getResources();
        C19981l.m26524f(resources, "getResources(...)");
        final int dimension = (int) resources.getDimension(R.dimen.dialog_width_tablet);
        final int i10 = resources.getDisplayMetrics().heightPixels;
        int i11 = resources.getDisplayMetrics().widthPixels;
        int iM19405i = C15557f1.m19405i(getActivity());
        if (iM19405i == 0) {
            iM19405i = ((int) resources.getDisplayMetrics().density) * 21;
        }
        final int iMin = (int) Math.min(i10 - (iM19405i * 2), (int) resources.getDimension(R.dimen.dialog_height_tablet));
        if (i10 >= i11) {
            if (window != null) {
                window.setLayout(dimension, iMin);
            }
            if (window != null) {
                window.setGravity(17);
                return;
            }
            return;
        }
        if (window != null && (decorView = window.getDecorView()) != null && (viewTreeObserver = decorView.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.apple.android.music.commerce.fragments.a
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    Window window2;
                    Rect rect = new Rect();
                    ActivityC9033t activity = this.f41392a.getActivity();
                    View decorView2 = (activity == null || (window2 = activity.getWindow()) == null) ? null : window2.getDecorView();
                    if (decorView2 != null) {
                        decorView2.getWindowVisibleDisplayFrame(rect);
                    }
                    int i12 = rect.bottom;
                    int i13 = i10;
                    int i14 = iMin;
                    int i15 = (i13 - i12) + i14;
                    Window window3 = window;
                    int i16 = dimension;
                    if (i15 >= i13) {
                        if (window3.getAttributes().height != -1) {
                            window3.setLayout(i16, -1);
                        }
                    } else if (window3.getAttributes().height != i14) {
                        window3.setLayout(i16, i14);
                    }
                }
            });
        }
        if (window != null) {
            window.setLayout(dimension, iMin);
        }
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.C11320F
    /* JADX INFO: renamed from: g1 */
    public final void mo15670g1(Error error) {
        super.mo15670g1(error);
        showLoader(false);
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    /* JADX INFO: renamed from: n1 */
    public final void mo15671n1(String str, String str2, boolean z10) {
        m15708N1(str, true, false, str2, null);
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
        if (dialogHostFragment != null) {
            dialogHostFragment.dismiss();
        }
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.C11320F, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 != 1006) {
            super.onActivityResult(i10, i11, intent);
            return;
        }
        if (i11 == -1) {
            String stringExtra = intent != null ? intent.getStringExtra("javascript_callback") : null;
            Uri data = intent != null ? intent.getData() : null;
            if (intent != null) {
                intent.getStringExtra("javascript_url_tag");
            }
            Objects.toString(data);
            if (stringExtra == null || data == null) {
                return;
            }
            m15707M1("javascript:" + stringExtra + "('" + data + "');");
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    @InterfaceC8527d
    public final boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        if (item.getItemId() != 16908332 && item.getItemId() != R.id.home) {
            return super.onOptionsItemSelected(item);
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new C11378b.d(getString(R.string.button_not_now), null));
        arrayList.add(new C11378b.d(getString(R.string.button_confirm), new ViewOnClickListenerC7432b(this, 1)));
        m15682k1(null, getString(R.string.message_confirm_exit_account_setup), arrayList, true);
        return false;
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.C11320F
    public final void onSignInCancelled() {
        showLoader(false);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        DialogHostViewModel dialogHostViewModelM15256d1;
        DialogHostViewModel dialogHostViewModelM15256d2;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.m15260c(arguments)) {
            return;
        }
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
        if (dialogHostFragment != null && (dialogHostViewModelM15256d2 = dialogHostFragment.m15256d1()) != null) {
            dialogHostViewModelM15256d2.notifyPositiveOptionVisible(false);
        }
        ComponentCallbacksC9028o parentFragment2 = getParentFragment();
        DialogHostFragment dialogHostFragment2 = parentFragment2 instanceof DialogHostFragment ? (DialogHostFragment) parentFragment2 : null;
        if (dialogHostFragment2 == null || (dialogHostViewModelM15256d1 = dialogHostFragment2.m15256d1()) == null) {
            return;
        }
        dialogHostViewModelM15256d1.notifyPositiveOptionEnabled(false);
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    /* JADX INFO: renamed from: v1 */
    public final void mo15673v1(ITunes.JSButtonsAction action, String str, String str2) {
        C19981l.m26525g(action, "action");
        action.toString();
        ITunes.JSButtons byLabel = ITunes.JSButtons.getByLabel(str);
        byLabel.setActionOnClick(str2);
        mo15664A1().setCurrentUpButton(byLabel);
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    /* JADX INFO: renamed from: w1 */
    public final int mo15674w1() {
        return 0;
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    /* JADX INFO: renamed from: x1 */
    public final int mo15675x1() {
        return R.layout.store_page_layout;
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    /* JADX INFO: renamed from: p1 */
    public final void mo15672p1() {
    }
}

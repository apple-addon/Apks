package com.apple.android.music.commerce.fragments;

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
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.collection.DialogHostViewModel;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.commerce.AccountCreationWebViewModel;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.commerce.jsinterface.ITunes;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.utils.f1;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Metadata;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/commerce/fragments/AccountCreationFragment;", "Lcom/apple/android/music/commerce/fragments/StorePageFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountCreationFragment extends StorePageFragment {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ int f40047Q = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final d0 f40048M;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return AccountCreationFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f40050a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.f40050a = aVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f40050a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40051a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f40051a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f40051a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40052a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f40052a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f40052a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f40054b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f40054b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f40054b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = AccountCreationFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public AccountCreationFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new b(new a()));
        this.f40048M = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(AccountCreationWebViewModel.class), new c(kVarA), new d(kVarA), new e(kVarA));
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final WebViewModel A1() {
        return (AccountCreationWebViewModel) this.f40048M.getValue();
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final void C1(Throwable th2) {
        if (th2 instanceof NetworkErrorException) {
            showLoader(false);
        }
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final void D1(Response response) {
        if (response == null) {
            O1(0, null);
            return;
        }
        A1().setUrl(response.getRequestUrl());
        String strContentType = response.contentType();
        A1().getUrl();
        A1().setUrl(A1().getUrl());
        if (strContentType == null || !Gj.A.F(strContentType, "text/html", false)) {
            A1().getUrl();
        } else {
            H1(response);
        }
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final boolean G1() {
        toString();
        return false;
    }

    @Override // com.apple.android.music.commerce.fragments.F
    public final void e1() {
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.F
    public final void f1() {
        View decorView;
        ViewTreeObserver viewTreeObserver;
        Dialog dialog = getDialog();
        final Window window = dialog != null ? dialog.getWindow() : null;
        Resources resources = getResources();
        kotlin.jvm.internal.l.f(resources, "getResources(...)");
        final int dimension = (int) resources.getDimension(R.dimen.dialog_width_tablet);
        final int i10 = resources.getDisplayMetrics().heightPixels;
        int i11 = resources.getDisplayMetrics().widthPixels;
        int i12 = f1.i(getActivity());
        if (i12 == 0) {
            i12 = ((int) resources.getDisplayMetrics().density) * 21;
        }
        final int iMin = (int) Math.min(i10 - (i12 * 2), (int) resources.getDimension(R.dimen.dialog_height_tablet));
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
                    ActivityC2871t activity = this.f40209a.getActivity();
                    View decorView2 = (activity == null || (window2 = activity.getWindow()) == null) ? null : window2.getDecorView();
                    if (decorView2 != null) {
                        decorView2.getWindowVisibleDisplayFrame(rect);
                    }
                    int i13 = rect.bottom;
                    int i14 = i10;
                    int i15 = iMin;
                    int i16 = (i14 - i13) + i15;
                    Window window3 = window;
                    int i17 = dimension;
                    if (i16 >= i14) {
                        if (window3.getAttributes().height != -1) {
                            window3.setLayout(i17, -1);
                        }
                    } else if (window3.getAttributes().height != i15) {
                        window3.setLayout(i17, i15);
                    }
                }
            });
        }
        if (window != null) {
            window.setLayout(dimension, iMin);
        }
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.F
    public final void g1(Error error) {
        super.g1(error);
        showLoader(false);
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final void n1(String str, String str2, boolean z10) {
        N1(str, true, false, str2, null);
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
        if (dialogHostFragment != null) {
            dialogHostFragment.dismiss();
        }
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.F, androidx.fragment.app.ComponentCallbacksC2867o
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
            M1("javascript:" + stringExtra + "('" + data + "');");
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @InterfaceC2824d
    public final boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        if (item.getItemId() != 16908332 && item.getItemId() != R.id.home) {
            return super.onOptionsItemSelected(item);
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new C3368b.d(getString(R.string.button_not_now), null));
        arrayList.add(new C3368b.d(getString(R.string.button_confirm), new Wa.b(this, 1)));
        k1(null, getString(R.string.message_confirm_exit_account_setup), arrayList, true);
        return false;
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.F
    public final void onSignInCancelled() {
        showLoader(false);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        DialogHostViewModel dialogHostViewModelD1;
        DialogHostViewModel dialogHostViewModelD2;
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.c(arguments)) {
            return;
        }
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
        if (dialogHostFragment != null && (dialogHostViewModelD2 = dialogHostFragment.d1()) != null) {
            dialogHostViewModelD2.notifyPositiveOptionVisible(false);
        }
        ComponentCallbacksC2867o parentFragment2 = getParentFragment();
        DialogHostFragment dialogHostFragment2 = parentFragment2 instanceof DialogHostFragment ? (DialogHostFragment) parentFragment2 : null;
        if (dialogHostFragment2 == null || (dialogHostViewModelD1 = dialogHostFragment2.d1()) == null) {
            return;
        }
        dialogHostViewModelD1.notifyPositiveOptionEnabled(false);
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final void v1(ITunes.JSButtonsAction action, String str, String str2) {
        kotlin.jvm.internal.l.g(action, "action");
        action.toString();
        ITunes.JSButtons byLabel = ITunes.JSButtons.getByLabel(str);
        byLabel.setActionOnClick(str2);
        A1().setCurrentUpButton(byLabel);
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final int w1() {
        return 0;
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final int x1() {
        return R.layout.store_page_layout;
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final void p1() {
    }
}

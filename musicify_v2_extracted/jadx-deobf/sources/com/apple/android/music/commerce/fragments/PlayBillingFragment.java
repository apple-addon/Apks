package com.apple.android.music.commerce.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0300X;
import p324P9.C4597i;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/commerce/fragments/PlayBillingFragment;", "Lcom/apple/android/music/commerce/fragments/p;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlayBillingFragment extends AbstractC11394p {

    /* JADX INFO: renamed from: c */
    public final String f41297c = PlayBillingFragment.class.getName();

    /* JADX INFO: renamed from: d */
    public final C9163d0 f41298d = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(GoogleBillingViewModel.class), new C11340a(), new C11341b(), new C11342c());

    /* JADX INFO: renamed from: e */
    public Loader f41299e;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.PlayBillingFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11340a extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11340a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return PlayBillingFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.PlayBillingFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11341b extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11341b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return PlayBillingFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.PlayBillingFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11342c extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11342c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = PlayBillingFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: f1 */
    public final Intent mo15683f1() {
        return m15695n1().getResultIntent(m15695n1().getSelectedOffer());
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: g1 */
    public final void mo15694g1(int i10, Bundle bundle) {
        toString();
        if (i10 != 105) {
            super.mo15694g1(i10, bundle);
            return;
        }
        if (bundle != null) {
            bundle.putBoolean("closePageOnCancelDialog", true);
        }
        super.mo15694g1(i10, bundle);
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: getLoader, reason: from getter */
    public final Loader getF41299e() {
        return this.f41299e;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: h1 */
    public final boolean mo15684h1(C4597i event) {
        C19981l.m26525g(event, "event");
        m15695n1().getPurchaseSuccessful();
        return (event.f15547b || m15695n1().getPurchaseSuccessful()) ? false : true;
    }

    /* JADX INFO: renamed from: n1 */
    public final GoogleBillingViewModel m15695n1() {
        return (GoogleBillingViewModel) this.f41298d.getValue();
    }

    /* JADX INFO: renamed from: o1 */
    public final void m15696o1() {
        Bundle arguments = getArguments();
        boolean z10 = false;
        if (arguments != null && arguments.getBoolean("skip_offers_call")) {
            z10 = true;
        }
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("sku_to_buy") : null;
        if (!z10 || string == null) {
            m15695n1().getOffersToDisplay();
        } else {
            m15695n1().getOffersToDetailsWithSkuId(string);
        }
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        MutableLiveData<FuseSkuDetailsResponse> skuDetailsLiveData = m15695n1().getSkuDetailsLiveData();
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        ExtensionsKt.m19314t(skuDetailsLiveData, viewLifecycleOwner, new C0300X(this, 4));
        boolean zIsServiceStarted = m15695n1().isServiceStarted();
        showLoader(true, false);
        if (zIsServiceStarted) {
            m15696o1();
        } else {
            m15695n1().getIsReadyLiveData().observe(getViewLifecycleOwner(), new C11400v(this, 0));
        }
        m15695n1().getPageAction().observe(getViewLifecycleOwner(), new InterfaceC9141K() { // from class: com.apple.android.music.commerce.fragments.w
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                Pair pair = (Pair) obj;
                PlayBillingFragment playBillingFragment = this.f41470a;
                String str = playBillingFragment.f41297c;
                Objects.toString(pair.getFirst());
                playBillingFragment.mo15694g1(((Number) pair.getFirst()).intValue(), (Bundle) pair.getSecond());
            }
        });
        m15695n1().getPurchaseResultLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K() { // from class: com.apple.android.music.commerce.fragments.x
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                PlayBillingFragment playBillingFragment = this.f41471a;
                if (num != null && num.intValue() == 0) {
                    playBillingFragment.showLoader(true, false);
                    playBillingFragment.m15695n1().setPurchaseSuccessful(true);
                } else if ((num != null && num.intValue() == 1) || (num != null && num.intValue() == 6)) {
                    playBillingFragment.m15730j1(false, false);
                }
            }
        });
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        View viewInflate = inflater.inflate(R.layout.apple_offers_headless, viewGroup, false);
        this.f41299e = (Loader) viewInflate.findViewById(R.id.activity_loader);
        return viewInflate;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: k1 */
    public final void mo15685k1() {
    }
}

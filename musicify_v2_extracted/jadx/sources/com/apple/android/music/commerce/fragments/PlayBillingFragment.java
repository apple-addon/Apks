package com.apple.android.music.commerce.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.R;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/commerce/fragments/PlayBillingFragment;", "Lcom/apple/android/music/commerce/fragments/p;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayBillingFragment extends AbstractC3382p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f40116c = PlayBillingFragment.class.getName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f40117d = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(GoogleBillingViewModel.class), new a(), new b(), new c());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Loader f40118e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return PlayBillingFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return PlayBillingFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = PlayBillingFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final Intent f1() {
        return n1().getResultIntent(n1().getSelectedOffer());
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final void g1(int i10, Bundle bundle) {
        toString();
        if (i10 != 105) {
            super.g1(i10, bundle);
            return;
        }
        if (bundle != null) {
            bundle.putBoolean("closePageOnCancelDialog", true);
        }
        super.g1(i10, bundle);
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    /* JADX INFO: renamed from: getLoader, reason: from getter */
    public final Loader getF40118e() {
        return this.f40118e;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final boolean h1(P9.i event) {
        kotlin.jvm.internal.l.g(event, "event");
        n1().getPurchaseSuccessful();
        return (event.f15357b || n1().getPurchaseSuccessful()) ? false : true;
    }

    public final GoogleBillingViewModel n1() {
        return (GoogleBillingViewModel) this.f40117d.getValue();
    }

    public final void o1() {
        Bundle arguments = getArguments();
        boolean z10 = false;
        if (arguments != null && arguments.getBoolean("skip_offers_call")) {
            z10 = true;
        }
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("sku_to_buy") : null;
        if (!z10 || string == null) {
            n1().getOffersToDisplay();
        } else {
            n1().getOffersToDetailsWithSkuId(string);
        }
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        MutableLiveData<FuseSkuDetailsResponse> skuDetailsLiveData = n1().getSkuDetailsLiveData();
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        ExtensionsKt.t(skuDetailsLiveData, viewLifecycleOwner, new Ba.X(this, 4));
        boolean zIsServiceStarted = n1().isServiceStarted();
        showLoader(true, false);
        if (zIsServiceStarted) {
            o1();
        } else {
            n1().getIsReadyLiveData().observe(getViewLifecycleOwner(), new C3387v(this, 0));
        }
        n1().getPageAction().observe(getViewLifecycleOwner(), new androidx.lifecycle.K() { // from class: com.apple.android.music.commerce.fragments.w
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                Pair pair = (Pair) obj;
                PlayBillingFragment playBillingFragment = this.f40287a;
                String str = playBillingFragment.f40116c;
                Objects.toString(pair.getFirst());
                playBillingFragment.g1(((Number) pair.getFirst()).intValue(), (Bundle) pair.getSecond());
            }
        });
        n1().getPurchaseResultLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K() { // from class: com.apple.android.music.commerce.fragments.x
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                PlayBillingFragment playBillingFragment = this.f40288a;
                if (num != null && num.intValue() == 0) {
                    playBillingFragment.showLoader(true, false);
                    playBillingFragment.n1().setPurchaseSuccessful(true);
                } else if ((num != null && num.intValue() == 1) || (num != null && num.intValue() == 6)) {
                    playBillingFragment.j1(false, false);
                }
            }
        });
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        View viewInflate = inflater.inflate(R.layout.apple_offers_headless, viewGroup, false);
        this.f40118e = (Loader) viewInflate.findViewById(R.id.activity_loader);
        return viewInflate;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final void k1() {
    }
}

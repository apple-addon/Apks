package com.apple.android.music.commerce.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.R;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel;
import com.apple.android.music.common.views.Loader;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;", "Lcom/apple/android/music/commerce/fragments/p;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PriceChangeFragment extends AbstractC3382p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f40122c = "PriceChangeFragment";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f40123d = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(GoogleBillingViewModel.class), new a(), new b(), new c());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Loader f40124e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return PriceChangeFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return PriceChangeFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = PriceChangeFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final Intent f1() {
        return null;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final void g1(int i10, Bundle bundle) {
        toString();
        if (i10 != 105) {
            super.g1(i10, bundle);
            return;
        }
        final String string = bundle != null ? bundle.getString("price_change_sku") : null;
        if (string == null) {
            if (bundle != null) {
                bundle.putBoolean("closePageOnCancelDialog", true);
            }
            super.g1(i10, bundle);
            return;
        }
        ArrayList<C3368b.d> arrayList = new ArrayList<>(2);
        arrayList.add(new C3368b.d(getString(R.string.cancel), new com.apple.android.music.collection.mediaapi.fragment.Q(this, 1)));
        C3368b.c cVarD = I6.P.d(arrayList, new C3368b.d(getString(R.string.pricechange_ok_button), new View.OnClickListener() { // from class: com.apple.android.music.commerce.fragments.B
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PriceChangeFragment priceChangeFragment = this.f40055a;
                priceChangeFragment.startActivity(priceChangeFragment.n1().getPlayStoreIntent(string));
                AbstractC3382p.d1(priceChangeFragment, 3);
            }
        }));
        cVarD.f40223a = getString(R.string.pricechange_title);
        cVarD.f40224b = getString(R.string.pricechange_message);
        cVarD.f40225c = arrayList;
        C3368b.e1(cVarD).show(getChildFragmentManager(), "b");
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    /* JADX INFO: renamed from: getLoader, reason: from getter */
    public final Loader getF40124e() {
        return this.f40124e;
    }

    public final GoogleBillingViewModel n1() {
        return (GoogleBillingViewModel) this.f40123d.getValue();
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (n1().isServiceStarted()) {
            n1().launchPCFlow(getArguments());
        }
        n1().getIsReadyLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K() { // from class: com.apple.android.music.commerce.fragments.y
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                PriceChangeFragment priceChangeFragment = this.f40289a;
                String str = priceChangeFragment.f40122c;
                if (((Boolean) obj).booleanValue()) {
                    priceChangeFragment.showLoader(false, false);
                    priceChangeFragment.n1().launchPCFlow(priceChangeFragment.getArguments());
                } else {
                    priceChangeFragment.showLoader(true, false);
                    priceChangeFragment.n1().restartService();
                }
            }
        });
        n1().getPageAction().observe(getViewLifecycleOwner(), new androidx.lifecycle.K() { // from class: com.apple.android.music.commerce.fragments.z
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                Pair pair = (Pair) obj;
                PriceChangeFragment priceChangeFragment = this.f40290a;
                String str = priceChangeFragment.f40122c;
                Objects.toString(pair.getFirst());
                priceChangeFragment.g1(((Number) pair.getFirst()).intValue(), (Bundle) pair.getSecond());
            }
        });
        n1().getPCResultLiveData().observe(getViewLifecycleOwner(), new A(this, 0));
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        View viewInflate = inflater.inflate(R.layout.apple_offers_headless, viewGroup, false);
        this.f40124e = (Loader) viewInflate.findViewById(R.id.activity_loader);
        return viewInflate;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final void k1() {
    }
}

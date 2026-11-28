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
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC10918Q;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel;
import com.apple.android.music.common.views.Loader;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p177I6.C2282P;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;", "Lcom/apple/android/music/commerce/fragments/p;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PriceChangeFragment extends AbstractC11394p {

    /* JADX INFO: renamed from: c */
    public final String f41303c = "PriceChangeFragment";

    /* JADX INFO: renamed from: d */
    public final C9163d0 f41304d = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(GoogleBillingViewModel.class), new C11343a(), new C11344b(), new C11345c());

    /* JADX INFO: renamed from: e */
    public Loader f41305e;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.PriceChangeFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11343a extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11343a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return PriceChangeFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.PriceChangeFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11344b extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11344b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return PriceChangeFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.PriceChangeFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11345c extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11345c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = PriceChangeFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: f1 */
    public final Intent mo15683f1() {
        return null;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: g1 */
    public final void mo15694g1(int i10, Bundle bundle) {
        toString();
        if (i10 != 105) {
            super.mo15694g1(i10, bundle);
            return;
        }
        final String string = bundle != null ? bundle.getString("price_change_sku") : null;
        if (string == null) {
            if (bundle != null) {
                bundle.putBoolean("closePageOnCancelDialog", true);
            }
            super.mo15694g1(i10, bundle);
            return;
        }
        ArrayList<C11378b.d> arrayList = new ArrayList<>(2);
        arrayList.add(new C11378b.d(getString(R.string.cancel), new ViewOnClickListenerC10918Q(this, 1)));
        C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(getString(R.string.pricechange_ok_button), new View.OnClickListener() { // from class: com.apple.android.music.commerce.fragments.B
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PriceChangeFragment priceChangeFragment = this.f41235a;
                priceChangeFragment.startActivity(priceChangeFragment.m15697n1().getPlayStoreIntent(string));
                AbstractC11394p.m15728d1(priceChangeFragment, 3);
            }
        }));
        cVarM3638d.f41406a = getString(R.string.pricechange_title);
        cVarM3638d.f41407b = getString(R.string.pricechange_message);
        cVarM3638d.f41408c = arrayList;
        C11378b.m15723e1(cVarM3638d).show(getChildFragmentManager(), "b");
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: getLoader, reason: from getter */
    public final Loader getF41305e() {
        return this.f41305e;
    }

    /* JADX INFO: renamed from: n1 */
    public final GoogleBillingViewModel m15697n1() {
        return (GoogleBillingViewModel) this.f41304d.getValue();
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (m15697n1().isServiceStarted()) {
            m15697n1().launchPCFlow(getArguments());
        }
        m15697n1().getIsReadyLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K() { // from class: com.apple.android.music.commerce.fragments.y
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                PriceChangeFragment priceChangeFragment = this.f41472a;
                String str = priceChangeFragment.f41303c;
                if (((Boolean) obj).booleanValue()) {
                    priceChangeFragment.showLoader(false, false);
                    priceChangeFragment.m15697n1().launchPCFlow(priceChangeFragment.getArguments());
                } else {
                    priceChangeFragment.showLoader(true, false);
                    priceChangeFragment.m15697n1().restartService();
                }
            }
        });
        m15697n1().getPageAction().observe(getViewLifecycleOwner(), new InterfaceC9141K() { // from class: com.apple.android.music.commerce.fragments.z
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                Pair pair = (Pair) obj;
                PriceChangeFragment priceChangeFragment = this.f41473a;
                String str = priceChangeFragment.f41303c;
                Objects.toString(pair.getFirst());
                priceChangeFragment.mo15694g1(((Number) pair.getFirst()).intValue(), (Bundle) pair.getSecond());
            }
        });
        m15697n1().getPCResultLiveData().observe(getViewLifecycleOwner(), new C11310A(this, 0));
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        View viewInflate = inflater.inflate(R.layout.apple_offers_headless, viewGroup, false);
        this.f41305e = (Loader) viewInflate.findViewById(R.id.activity_loader);
        return viewInflate;
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC11394p
    /* JADX INFO: renamed from: k1 */
    public final void mo15685k1() {
    }
}

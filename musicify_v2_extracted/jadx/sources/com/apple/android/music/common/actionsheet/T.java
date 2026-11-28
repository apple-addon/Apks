package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.f0;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.mediaapi.models.internals.Citation;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import kotlin.Metadata;
import p338q8.AbstractC5967k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/common/actionsheet/T;", "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class T extends ActionSheetDialogFragment {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final /* synthetic */ int f40876M = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40877H = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(SearchViewModel.class), new c(), new d(), new Ua.N(3));

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public b f40878L = new b();

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(Citation citation);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements a {
        public b() {
        }

        @Override // com.apple.android.music.common.actionsheet.T.a
        public final void a(Citation citation) {
            T t9 = T.this;
            Context context = t9.getContext();
            if (!t9.isRemoving() && !t9.isDetached() && t9.isAdded() && t9.getView() != null && context != null) {
                if (citation != null) {
                    citation.getUrl();
                }
                new u.a.d().a().a(context, Uri.parse(citation != null ? citation.getUrl() : null));
            }
            ExtensionsKt.w(t9);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return T.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return T.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        ViewDataBinding viewDataBindingD = androidx.databinding.g.d(inflater, R.layout.actionsheet_dialog_recyclerview_fragment, viewGroup, false, androidx.databinding.g.f30585b);
        kotlin.jvm.internal.l.f(viewDataBindingD, "inflate(...)");
        AbstractC5967k abstractC5967k = (AbstractC5967k) viewDataBindingD;
        ScrollInterceptingEpoxyRecyclerView actionSheetList = abstractC5967k.f72759X;
        kotlin.jvm.internal.l.f(actionSheetList, "actionSheetList");
        androidx.lifecycle.d0 d0Var = this.f40877H;
        Citation[] citationArr = ((SearchViewModel) d0Var.getValue()).citations;
        CitationsEpoxyViewController citationsEpoxyViewController = new CitationsEpoxyViewController(this.f40878L);
        actionSheetList.setController(citationsEpoxyViewController);
        citationsEpoxyViewController.setData(((SearchViewModel) d0Var.getValue()).citations);
        View view = abstractC5967k.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        this.f40878L = null;
    }
}

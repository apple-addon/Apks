package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.mediaapi.models.internals.Citation;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p429Ua.C6689N;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22490k;
import p865s3.AbstractC23015a;
import p886u.C23380a;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/T;", "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C11648T extends ActionSheetDialogFragment {

    /* JADX INFO: renamed from: M */
    public static final /* synthetic */ int f42067M = 0;

    /* JADX INFO: renamed from: H */
    public final C9163d0 f42068H = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SearchViewModel.class), new c(), new d(), new C6689N(3));

    /* JADX INFO: renamed from: L */
    public b f42069L = new b();

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.T$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo15904a(Citation citation);
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.T$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements a {
        public b() {
        }

        @Override // com.apple.android.music.common.actionsheet.C11648T.a
        /* JADX INFO: renamed from: a */
        public final void mo15904a(Citation citation) {
            C11648T c11648t = C11648T.this;
            Context context = c11648t.getContext();
            if (!c11648t.isRemoving() && !c11648t.isDetached() && c11648t.isAdded() && c11648t.getView() != null && context != null) {
                if (citation != null) {
                    citation.getUrl();
                }
                new C23380a.d().m29684a().m29680a(context, Uri.parse(citation != null ? citation.getUrl() : null));
            }
            ExtensionsKt.m19317w(c11648t);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.T$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return C11648T.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.T$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return C11648T.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(inflater, R.layout.actionsheet_dialog_recyclerview_fragment, viewGroup, false, C8878g.f31039b);
        C19981l.m26524f(viewDataBindingM11715d, "inflate(...)");
        AbstractC22490k abstractC22490k = (AbstractC22490k) viewDataBindingM11715d;
        ScrollInterceptingEpoxyRecyclerView actionSheetList = abstractC22490k.f74467X;
        C19981l.m26524f(actionSheetList, "actionSheetList");
        C9163d0 c9163d0 = this.f42068H;
        Citation[] citationArr = ((SearchViewModel) c9163d0.getValue()).citations;
        CitationsEpoxyViewController citationsEpoxyViewController = new CitationsEpoxyViewController(this.f42069L);
        actionSheetList.setController(citationsEpoxyViewController);
        citationsEpoxyViewController.setData(((SearchViewModel) c9163d0.getValue()).citations);
        View view = abstractC22490k.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        this.f42069L = null;
    }
}

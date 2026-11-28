package com.apple.android.music.collection.mediaapi.fragment;

import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.C8878g;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.views.CustomTextView;
import com.google.android.material.bottomsheet.C17563c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22109O1;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/c;", "Lcom/apple/android/music/collection/mediaapi/fragment/F;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CollectionNotesBottomSheetFragment extends C17563c implements InterfaceC10814F {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f39879b = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f39880a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(MainActivityViewModel.class), new C10804a(), new C10805b(), new C10806c());

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10804a extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C10804a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return CollectionNotesBottomSheetFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10805b extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C10805b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return CollectionNotesBottomSheetFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10806c extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C10806c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = CollectionNotesBottomSheetFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return R.style.NotesBottomSheetDialogTheme;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0044  */
    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String strM2970B;
        C19981l.m26525g(inflater, "inflater");
        AbstractC22109O1 abstractC22109O1 = (AbstractC22109O1) C8878g.m11715d(inflater, R.layout.collection_notes_dialog, viewGroup, false, C8878g.f31039b);
        AbstractC8989G parentFragmentManager = getParentFragmentManager();
        C19981l.m26524f(parentFragmentManager, "getParentFragmentManager(...)");
        if (m15476e(this, parentFragmentManager)) {
            CustomTextView notesText = abstractC22109O1.f72412Z;
            C19981l.m26524f(notesText, "notesText");
            Bundle arguments = getArguments();
            String string = null;
            InterfaceC10814F.a aVar = InterfaceC10814F.f39894s;
            if (arguments != null) {
                aVar.getClass();
                String string2 = arguments.getString(InterfaceC10814F.a.f39896b);
                if (string2 != null) {
                    strM2970B = C1732w.m2970B(string2, "\n", "<br />");
                } else {
                    strM2970B = null;
                }
            } else {
                strM2970B = null;
            }
            notesText.setText(Html.fromHtml(strM2970B), TextView.BufferType.SPANNABLE);
            CustomTextView notesCollectionTitle = abstractC22109O1.f72411Y;
            C19981l.m26524f(notesCollectionTitle, "notesCollectionTitle");
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                aVar.getClass();
                string = arguments2.getString(InterfaceC10814F.a.f39897c);
            }
            notesCollectionTitle.setText(string);
        }
        return abstractC22109O1.f31017d;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(final View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        if (getActivity() instanceof MainActivity) {
            final int paddingBottom = view.getPaddingBottom();
            ((MainActivityViewModel) this.f39880a.getValue()).getLiveNavBarHeight().observe(getViewLifecycleOwner(), new C10807x88a30365(new InterfaceC21233l() { // from class: com.apple.android.music.collection.mediaapi.fragment.C
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    Integer num = (Integer) obj;
                    int i10 = CollectionNotesBottomSheetFragment.f39879b;
                    C19981l.m26522d(num);
                    int iIntValue = num.intValue() + paddingBottom;
                    View view2 = view;
                    view2.setPaddingRelative(view2.getPaddingStart(), view2.getPaddingTop(), view2.getPaddingEnd(), iIntValue);
                    return Unit.f64582a;
                }
            }));
        }
    }
}

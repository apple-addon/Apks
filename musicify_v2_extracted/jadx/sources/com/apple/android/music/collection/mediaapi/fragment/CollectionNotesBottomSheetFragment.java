package com.apple.android.music.collection.mediaapi.fragment;

import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.views.CustomTextView;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/c;", "Lcom/apple/android/music/collection/mediaapi/fragment/F;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CollectionNotesBottomSheetFragment extends com.google.android.material.bottomsheet.c implements F {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f38708b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f38709a = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(MainActivityViewModel.class), new a(), new b(), new c());

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return CollectionNotesBottomSheetFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return CollectionNotesBottomSheetFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = CollectionNotesBottomSheetFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return R.style.NotesBottomSheetDialogTheme;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0044  */
    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String strB;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        p338q8.O1 o10 = (p338q8.O1) androidx.databinding.g.d(inflater, R.layout.collection_notes_dialog, viewGroup, false, androidx.databinding.g.f30585b);
        androidx.fragment.app.G parentFragmentManager = getParentFragmentManager();
        kotlin.jvm.internal.l.f(parentFragmentManager, "getParentFragmentManager(...)");
        if (e(this, parentFragmentManager)) {
            CustomTextView notesText = o10.f70704Z;
            kotlin.jvm.internal.l.f(notesText, "notesText");
            Bundle arguments = getArguments();
            String string = null;
            F.a aVar = F.f38723s;
            if (arguments != null) {
                aVar.getClass();
                String string2 = arguments.getString(F.a.f38725b);
                if (string2 != null) {
                    strB = Gj.w.B(string2, "\n", "<br />");
                } else {
                    strB = null;
                }
            } else {
                strB = null;
            }
            notesText.setText(Html.fromHtml(strB), TextView.BufferType.SPANNABLE);
            CustomTextView notesCollectionTitle = o10.f70703Y;
            kotlin.jvm.internal.l.f(notesCollectionTitle, "notesCollectionTitle");
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                aVar.getClass();
                string = arguments2.getString(F.a.f38726c);
            }
            notesCollectionTitle.setText(string);
        }
        return o10.f30564d;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(final View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        if (getActivity() instanceof MainActivity) {
            final int paddingBottom = view.getPaddingBottom();
            ((MainActivityViewModel) this.f38709a.getValue()).getLiveNavBarHeight().observe(getViewLifecycleOwner(), new CollectionNotesBottomSheetFragment$sam$androidx_lifecycle_Observer$0(new p308oi.l() { // from class: com.apple.android.music.collection.mediaapi.fragment.C
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    Integer num = (Integer) obj;
                    int i10 = CollectionNotesBottomSheetFragment.f38708b;
                    kotlin.jvm.internal.l.d(num);
                    int iIntValue = num.intValue() + paddingBottom;
                    View view2 = view;
                    view2.setPaddingRelative(view2.getPaddingStart(), view2.getPaddingTop(), view2.getPaddingEnd(), iIntValue);
                    return Unit.f62964a;
                }
            }));
        }
    }
}

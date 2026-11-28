package com.apple.android.music.player;

import J4.C1486x2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.common.actionsheet.DialogC3430v;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashSet;
import p338q8.AbstractC5900g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C0 extends com.google.android.material.bottomsheet.c {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.apple.android.music.common.r {
        public a() {
            super(C0.this.getContext(), null);
        }

        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
        public final void z(int i10, View view, CollectionItemView collectionItemView) {
            a0(collectionItemView, view, i10, null);
            ExtensionsKt.w(C0.this);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return R.style.BottomSheetDialogTheme;
    }

    @Override // com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        DialogC3430v dialogC3430v = new DialogC3430v(getContext(), R.style.BottomSheetDialogTheme);
        Window window = dialogC3430v.getWindow();
        if (window != null) {
            window.setNavigationBarColor(getResources().getColor(R.color.background_color_layer1));
        }
        return dialogC3430v;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        int i10 = AbstractC5900g.f72389i0;
        AbstractC5900g abstractC5900g = (AbstractC5900g) ViewDataBinding.w(layoutInflater, R.layout.action_sheet, viewGroup, true, androidx.databinding.g.f30585b);
        Z6.c cVar = (Z6.c) getArguments().getSerializable("dataSource");
        if (cVar != null) {
            a aVar = new a();
            Z6.d dVar = new Z6.d(context, cVar, new C3568x(R.layout.item_player_action_sheet), null);
            abstractC5900g.o0(aVar);
            dVar.z(aVar);
            int dimension = (int) context.getResources().getDimension(R.dimen.player_action_sheet_top_padding);
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = abstractC5900g.f72396d0;
            exclusiveViewPoolEpoxyRecyclerView.setPadding(0, dimension, 0, 0);
            exclusiveViewPoolEpoxyRecyclerView.setLayoutManager(new LinearLayoutManager(1));
            exclusiveViewPoolEpoxyRecyclerView.setAdapter(dVar);
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.b(exclusiveViewPoolEpoxyRecyclerView, getViewLifecycleOwner(), null, false, false);
            HashSet hashSet = new HashSet(3);
            for (int i11 = 0; i11 < cVar.getItemCount(); i11++) {
                String id2 = cVar.getItemAtIndex(i11).getId();
                if (id2 != null) {
                    hashSet.add(id2);
                }
            }
            p224kb.l.b(hashSet).i(p502yh.a.a()).j(new C1486x2(cVar, dVar), new com.apple.android.music.common.D0().a());
        }
        abstractC5900g.f72390X.setVisibility(8);
        return abstractC5900g.f30564d;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        if (com.apple.android.music.utils.f1.j(getActivity())) {
            Window window = getDialog().getWindow();
            window.setLayout(getResources().getDimensionPixelSize(R.dimen.dialog_width), window.getAttributes().height);
            window.setGravity(17);
        }
        super.onResume();
    }
}

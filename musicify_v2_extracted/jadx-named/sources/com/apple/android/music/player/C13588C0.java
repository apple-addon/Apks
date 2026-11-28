package com.apple.android.music.player;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.apple.android.music.R;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.common.actionsheet.DialogC11724v;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.material.bottomsheet.C17563c;
import java.util.HashSet;
import p196J4.C2809x2;
import p524Z6.C8236c;
import p524Z6.C8237d;
import p734kb.C19898l;
import p829q8.AbstractC22418g;
import p979yh.C25431a;

/* JADX INFO: renamed from: com.apple.android.music.player.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C13588C0 extends C17563c {

    /* JADX INFO: renamed from: com.apple.android.music.player.C0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C11931r {
        public a() {
            super(C13588C0.this.getContext(), null);
        }

        @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
        /* JADX INFO: renamed from: z */
        public final void mo2737z(int i10, View view, CollectionItemView collectionItemView) {
            m16077a0(collectionItemView, view, i10, null);
            ExtensionsKt.m19317w(C13588C0.this);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return R.style.BottomSheetDialogTheme;
    }

    @Override // com.google.android.material.bottomsheet.C17563c, p722k.C19624s, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        DialogC11724v dialogC11724v = new DialogC11724v(getContext(), R.style.BottomSheetDialogTheme);
        Window window = dialogC11724v.getWindow();
        if (window != null) {
            window.setNavigationBarColor(getResources().getColor(R.color.background_color_layer1));
        }
        return dialogC11724v;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        int i10 = AbstractC22418g.f74097i0;
        AbstractC22418g abstractC22418g = (AbstractC22418g) ViewDataBinding.m11680w(layoutInflater, R.layout.action_sheet, viewGroup, true, C8878g.f31039b);
        C8236c c8236c = (C8236c) getArguments().getSerializable("dataSource");
        if (c8236c != null) {
            a aVar = new a();
            C8237d c8237d = new C8237d(context, c8236c, new C12175x(R.layout.item_player_action_sheet), null);
            abstractC22418g.mo28911o0(aVar);
            c8237d.m10771z(aVar);
            int dimension = (int) context.getResources().getDimension(R.dimen.player_action_sheet_top_padding);
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = abstractC22418g.f74104d0;
            exclusiveViewPoolEpoxyRecyclerView.setPadding(0, dimension, 0, 0);
            exclusiveViewPoolEpoxyRecyclerView.setLayoutManager(new LinearLayoutManager(1));
            exclusiveViewPoolEpoxyRecyclerView.setAdapter(c8237d);
            C11934a.m16095b(exclusiveViewPoolEpoxyRecyclerView, getViewLifecycleOwner(), null, false, false);
            HashSet hashSet = new HashSet(3);
            for (int i11 = 0; i11 < c8236c.getItemCount(); i11++) {
                String id2 = c8236c.getItemAtIndex(i11).getId();
                if (id2 != null) {
                    hashSet.add(id2);
                }
            }
            C19898l.m26354b(hashSet).m32294i(C25431a.m31570a()).m32295j(new C2809x2(c8236c, c8237d), new C11497D0().m15767a());
        }
        abstractC22418g.f74098X.setVisibility(8);
        return abstractC22418g.f31017d;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        if (C15557f1.m19406j(getActivity())) {
            Window window = getDialog().getWindow();
            window.setLayout(getResources().getDimensionPixelSize(R.dimen.dialog_width), window.getAttributes().height);
            window.setGravity(17);
        }
        super.onResume();
    }
}

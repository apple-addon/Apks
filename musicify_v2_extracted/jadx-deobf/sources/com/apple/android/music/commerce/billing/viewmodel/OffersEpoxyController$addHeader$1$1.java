package com.apple.android.music.commerce.billing.viewmodel;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10569I0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC11023t;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J+\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m26487d2 = {"com/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$addHeader$1$1", "Lcom/airbnb/epoxy/b0;", "Lcom/apple/android/music/I0;", "Lcom/airbnb/epoxy/l$a;", "model", "view", "", "position", "", "onModelBound", "(Lcom/apple/android/music/I0;Lcom/airbnb/epoxy/l$a;I)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class OffersEpoxyController$addHeader$1$1 implements InterfaceC10411b0<C10569I0, AbstractC10432l.a> {
    final /* synthetic */ OffersEpoxyController this$0;

    public OffersEpoxyController$addHeader$1$1(OffersEpoxyController offersEpoxyController) {
        this.this$0 = offersEpoxyController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$0(OffersEpoxyController offersEpoxyController, View view) {
        offersEpoxyController.getViewModel().closePage();
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(C10569I0 model, AbstractC10432l.a view, int position) {
        ViewDataBinding viewDataBinding;
        View view2;
        View viewFindViewById;
        if (view == null || (viewDataBinding = view.f38088a) == null || (view2 = viewDataBinding.f31017d) == null || (viewFindViewById = view2.findViewById(R.id.close_button)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC11023t(this.this$0, 1));
    }
}

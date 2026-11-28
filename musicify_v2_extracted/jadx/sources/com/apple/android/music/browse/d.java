package com.apple.android.music.browse;

import M9.s;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import java.text.NumberFormat;
import java.util.Locale;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends W2 {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.apple.android.music.common.r {
        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
        public final void x(View view, CollectionItemView collectionItemView) {
            String roomUrl = collectionItemView.getRoomUrl();
            if ("135".equals(collectionItemView.getId()) && roomUrl != null) {
                roomUrl = Uri.parse(roomUrl).buildUpon().appendQueryParameter("with", "cityCharts").build().toString();
            }
            s.a aVarG = G(K(), R.id.action_top_chart_room, collectionItemView, roomUrl, view);
            boolean z10 = collectionItemView instanceof PageModule;
            Bundle bundle = aVarG.f12367a;
            if (z10) {
                bundle.putString("sectionName", ((PageModule) collectionItemView).getSectionName());
            }
            M9.p.p(Hj.d.b(view), R.id.action_top_chart_room, bundle, null, null, 12);
        }
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final R0 f(Context context, Z6.f fVar) {
        a aVar = new a(context, null);
        aVar.f41694a = fVar;
        return aVar;
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final int g() {
        return 50;
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void j(CustomTextView customTextView, int i10) {
        customTextView.setVisibility(i10 > 0 ? 0 : 8);
        if (i10 > 0) {
            NumberFormat numberFormat = NumberFormat.getInstance(Locale.getDefault());
            numberFormat.setGroupingUsed(false);
            customTextView.setText(numberFormat.format(i10));
        }
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final boolean w(PageModule pageModule) {
        return true;
    }
}

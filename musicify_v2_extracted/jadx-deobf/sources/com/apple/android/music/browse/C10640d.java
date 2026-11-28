package com.apple.android.music.browse;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import java.text.NumberFormat;
import java.util.Locale;
import p169Hj.C2038d;
import p262M9.C3671p;
import p262M9.C3674s;
import p524Z6.InterfaceC8239f;
import p829q8.C22245W2;

/* JADX INFO: renamed from: com.apple.android.music.browse.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10640d extends C22245W2 {

    /* JADX INFO: renamed from: com.apple.android.music.browse.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C11931r {
        @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
        /* JADX INFO: renamed from: x */
        public final void mo2734x(View view, CollectionItemView collectionItemView) {
            String roomUrl = collectionItemView.getRoomUrl();
            if ("135".equals(collectionItemView.getId()) && roomUrl != null) {
                roomUrl = Uri.parse(roomUrl).buildUpon().appendQueryParameter("with", "cityCharts").build().toString();
            }
            C3674s.a aVarMo16064G = mo16064G(m16067K(), R.id.action_top_chart_room, collectionItemView, roomUrl, view);
            boolean z10 = collectionItemView instanceof PageModule;
            Bundle bundle = aVarMo16064G.f12519a;
            if (z10) {
                bundle.putString("sectionName", ((PageModule) collectionItemView).getSectionName());
            }
            C3671p.m5699p(C2038d.m3383b(view), R.id.action_top_chart_room, bundle, null, null, 12);
        }
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: f */
    public final InterfaceC11571R0 mo15248f(Context context, InterfaceC8239f interfaceC8239f) {
        a aVar = new a(context, null);
        aVar.f42887a = interfaceC8239f;
        return aVar;
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: g */
    public final int mo15249g() {
        return 50;
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: j */
    public final void mo15250j(CustomTextView customTextView, int i10) {
        customTextView.setVisibility(i10 > 0 ? 0 : 8);
        if (i10 > 0) {
            NumberFormat numberFormat = NumberFormat.getInstance(Locale.getDefault());
            numberFormat.setGroupingUsed(false);
            customTextView.setText(numberFormat.format(i10));
        }
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: w */
    public final boolean mo15251w(PageModule pageModule) {
        return true;
    }
}

package com.apple.android.music.player.fragment;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8879h;
import com.apple.android.music.R;
import com.apple.android.music.player.C13638Y0;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13786k extends InterfaceC8879h.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ImageView f48067a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ImageView f48068b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f48069c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC13790m f48070d;

    public C13786k(AbstractC13790m abstractC13790m, ImageView imageView, ImageView imageView2, View view) {
        this.f48070d = abstractC13790m;
        this.f48067a = imageView;
        this.f48068b = imageView2;
        this.f48069c = view;
    }

    @Override // androidx.databinding.InterfaceC8879h.a
    /* JADX INFO: renamed from: a */
    public final void mo11701a(int i10, InterfaceC8879h interfaceC8879h) {
        if (i10 == 36 || i10 == 328 || i10 == 329) {
            AbstractC13790m abstractC13790m = this.f48070d;
            C13638Y0 c13638y0 = abstractC13790m.f48089b;
            boolean z10 = c13638y0.f47565M;
            ImageView imageView = this.f48067a;
            View view = this.f48069c;
            ImageView imageView2 = this.f48068b;
            if (!z10 && !c13638y0.f47585x && c13638y0.f47563H == 0) {
                imageView2.setVisibility(4);
                view.setVisibility(4);
                imageView.setImageResource(R.drawable.selector_nowplaying_queue);
                return;
            }
            imageView.setImageResource(R.drawable.selector_nowplaying_queue_masked);
            imageView2.setVisibility(0);
            view.setVisibility(0);
            C13638Y0 c13638y1 = abstractC13790m.f48089b;
            if (c13638y1.f47565M) {
                imageView2.setImageResource(R.drawable.ic_nowplaying_autoplay);
                return;
            }
            boolean z11 = c13638y1.f47585x;
            int i11 = R.drawable.ic_nowplaying_shuffle;
            if (z11 && c13638y1.f47563H == 0) {
                imageView2.setImageResource(R.drawable.ic_nowplaying_shuffle);
                return;
            }
            int i12 = R.drawable.ic_nowplaying_repeatone;
            if (z11) {
                if (c13638y1.f47563H == 1) {
                    i11 = R.drawable.ic_nowplaying_repeatone;
                }
                imageView2.setImageResource(i11);
            } else {
                if (c13638y1.f47563H == 2) {
                    i12 = R.drawable.ic_nowplaying_repeat;
                }
                imageView2.setImageResource(i12);
            }
        }
    }
}

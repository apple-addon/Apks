package com.apple.android.music.player.fragment;

import android.view.View;
import android.widget.ImageView;
import com.apple.android.music.R;
import com.apple.android.music.player.Y0;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3914k extends androidx.databinding.h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f46795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f46796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f46797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC3918m f46798d;

    public C3914k(AbstractC3918m abstractC3918m, ImageView imageView, ImageView imageView2, View view) {
        this.f46798d = abstractC3918m;
        this.f46795a = imageView;
        this.f46796b = imageView2;
        this.f46797c = view;
    }

    @Override // androidx.databinding.h.a
    public final void a(int i10, androidx.databinding.h hVar) {
        if (i10 == 36 || i10 == 328 || i10 == 329) {
            AbstractC3918m abstractC3918m = this.f46798d;
            Y0 y10 = abstractC3918m.f46817b;
            boolean z10 = y10.f46295M;
            ImageView imageView = this.f46795a;
            View view = this.f46797c;
            ImageView imageView2 = this.f46796b;
            if (!z10 && !y10.f46314x && y10.f46293H == 0) {
                imageView2.setVisibility(4);
                view.setVisibility(4);
                imageView.setImageResource(R.drawable.selector_nowplaying_queue);
                return;
            }
            imageView.setImageResource(R.drawable.selector_nowplaying_queue_masked);
            imageView2.setVisibility(0);
            view.setVisibility(0);
            Y0 y11 = abstractC3918m.f46817b;
            if (y11.f46295M) {
                imageView2.setImageResource(R.drawable.ic_nowplaying_autoplay);
                return;
            }
            boolean z11 = y11.f46314x;
            int i11 = R.drawable.ic_nowplaying_shuffle;
            if (z11 && y11.f46293H == 0) {
                imageView2.setImageResource(R.drawable.ic_nowplaying_shuffle);
                return;
            }
            int i12 = R.drawable.ic_nowplaying_repeatone;
            if (z11) {
                if (y11.f46293H == 1) {
                    i11 = R.drawable.ic_nowplaying_repeatone;
                }
                imageView2.setImageResource(i11);
            } else {
                if (y11.f46293H == 2) {
                    i12 = R.drawable.ic_nowplaying_repeat;
                }
                imageView2.setImageResource(i12);
            }
        }
    }
}

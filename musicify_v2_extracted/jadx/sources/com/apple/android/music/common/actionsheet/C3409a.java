package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import p338q8.W2;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3409a extends W2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f40913b;

    public C3409a(boolean z10) {
        this.f40913b = z10;
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void h(View view, CollectionItemView collectionItemView) {
        view.setVisibility(8);
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void s(TextView textView, CollectionItemView collectionItemView) {
        if (!(collectionItemView instanceof CommonHeaderCollectionItem) || ((CommonHeaderCollectionItem) collectionItemView).isEnabled()) {
            return;
        }
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.tertiary_label_color));
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void y(ImageView imageView, CollectionItemView collectionItemView) {
        Context context = imageView.getContext();
        if (context instanceof ContextWrapper) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        imageView.setVisibility(((context instanceof TopNavigationActivity) && collectionItemView.isPlayableContent() && this.f40913b) ? 0 : 8);
    }

    @Override // p338q8.W2
    public final void C(ImageView imageView, CollectionItemView collectionItemView, boolean z10) {
    }

    @Override // p338q8.W2
    public final void K(ImageView imageView, CollectionItemView collectionItemView, boolean z10, boolean z11) {
    }
}

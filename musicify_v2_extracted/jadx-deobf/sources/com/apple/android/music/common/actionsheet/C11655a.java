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
import p829q8.C22245W2;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11655a extends C22245W2 {

    /* JADX INFO: renamed from: b */
    public final boolean f42104b;

    public C11655a(boolean z10) {
        this.f42104b = z10;
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: h */
    public final void mo15908h(View view, CollectionItemView collectionItemView) {
        view.setVisibility(8);
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: s */
    public final void mo15909s(TextView textView, CollectionItemView collectionItemView) {
        if (!(collectionItemView instanceof CommonHeaderCollectionItem) || ((CommonHeaderCollectionItem) collectionItemView).isEnabled()) {
            return;
        }
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.tertiary_label_color));
    }

    @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
    /* JADX INFO: renamed from: y */
    public final void mo15910y(ImageView imageView, CollectionItemView collectionItemView) {
        Context context = imageView.getContext();
        if (context instanceof ContextWrapper) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        imageView.setVisibility(((context instanceof TopNavigationActivity) && collectionItemView.isPlayableContent() && this.f42104b) ? 0 : 8);
    }

    @Override // p829q8.C22245W2
    /* JADX INFO: renamed from: C */
    public final void mo15906C(ImageView imageView, CollectionItemView collectionItemView, boolean z10) {
    }

    @Override // p829q8.C22245W2
    /* JADX INFO: renamed from: K */
    public final void mo15907K(ImageView imageView, CollectionItemView collectionItemView, boolean z10, boolean z11) {
    }
}

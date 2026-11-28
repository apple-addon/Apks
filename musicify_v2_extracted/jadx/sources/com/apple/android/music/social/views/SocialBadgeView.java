package com.apple.android.music.social.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.apple.android.music.common.views.InterfaceC3539f0;
import com.apple.android.music.model.CollectionItemView;
import p101eb.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SocialBadgeView extends View implements InterfaceC3539f0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f50520a;

    public SocialBadgeView(Context context) {
        super(context);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar = this.f50520a;
        if (aVar != null) {
            aVar.a(canvas);
        }
        super.onDraw(canvas);
    }

    public void setBadgeContentItem(CollectionItemView collectionItemView) {
        if (collectionItemView == null || collectionItemView.getSocialProfiles() == null || collectionItemView.getSocialProfiles().isEmpty()) {
            return;
        }
        if (this.f50520a == null) {
            this.f50520a = new a(this);
        }
        this.f50520a.e(getLayoutParams().width, getLayoutParams().height, getContext(), collectionItemView);
        a aVar = this.f50520a;
        aVar.f57204e = aVar.f57203d;
    }

    public SocialBadgeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SocialBadgeView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @Override // com.apple.android.music.common.views.InterfaceC3539f0.a
    public final void c() {
    }

    @Override // com.apple.android.music.common.views.InterfaceC3539f0.a
    public final void d(Bitmap bitmap) {
    }
}

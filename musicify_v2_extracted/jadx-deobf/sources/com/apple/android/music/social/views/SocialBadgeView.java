package com.apple.android.music.social.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.apple.android.music.common.views.InterfaceC12132f0;
import com.apple.android.music.model.CollectionItemView;
import p621eb.C18265a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SocialBadgeView extends View implements InterfaceC12132f0.a {

    /* JADX INFO: renamed from: a */
    public C18265a f51891a;

    public SocialBadgeView(Context context) {
        super(context);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        C18265a c18265a = this.f51891a;
        if (c18265a != null) {
            c18265a.mo16150a(canvas);
        }
        super.onDraw(canvas);
    }

    public void setBadgeContentItem(CollectionItemView collectionItemView) {
        if (collectionItemView == null || collectionItemView.getSocialProfiles() == null || collectionItemView.getSocialProfiles().isEmpty()) {
            return;
        }
        if (this.f51891a == null) {
            this.f51891a = new C18265a(this);
        }
        this.f51891a.m24266e(getLayoutParams().width, getLayoutParams().height, getContext(), collectionItemView);
        C18265a c18265a = this.f51891a;
        c18265a.f58720e = c18265a.f58719d;
    }

    public SocialBadgeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SocialBadgeView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @Override // com.apple.android.music.common.views.InterfaceC12132f0.a
    /* JADX INFO: renamed from: c */
    public final void mo15763c() {
    }

    @Override // com.apple.android.music.common.views.InterfaceC12132f0.a
    /* JADX INFO: renamed from: d */
    public final void mo15764d(Bitmap bitmap) {
    }
}

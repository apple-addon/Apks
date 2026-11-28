package com.apple.android.music.common.views;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.P0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.f1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ContentArtDancingBarView extends N {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f42225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f42226f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f42227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f42228d;

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        f42225e = AppleMusicApplication.a.a().getResources().getColor(R.color.black);
        f42226f = AppleMusicApplication.a.a().getResources().getColor(R.color.white);
    }

    public ContentArtDancingBarView(Context context) {
        this(context, null, 0);
    }

    @Override // com.apple.android.music.common.views.N
    public final void a() {
        f1.m(this.f42406a);
        f1.m(this.f42227c);
    }

    @Override // com.apple.android.music.common.views.N
    public final void b() {
        f1.n(this.f42406a);
        f1.n(this.f42227c);
    }

    public ImageView getImageView() {
        return null;
    }

    @Override // com.apple.android.music.common.views.N
    public int getLayoutResource() {
        return com.apple.android.music.R.layout.view_content_dancing_bar_art_view;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (getParent() instanceof ConstraintLayout) {
            super.onMeasure(i10, i11);
        } else {
            Pair pairA = W7.e.a(this.f42228d, i10, i11);
            super.onMeasure(((Integer) pairA.first).intValue(), ((Integer) pairA.second).intValue());
        }
    }

    public void setAspectRatio(float f10) {
        if (f10 > 0.0f) {
            float f11 = this.f42228d;
            if (f10 > f11 || f10 < f11) {
                this.f42228d = f10;
                setBottom(0);
                forceLayout();
            }
        }
    }

    public void setContentItemForDancingBar(CollectionItemView collectionItemView) {
        String id2 = collectionItemView.getId();
        collectionItemView.getPersistentId();
        this.f42407b = id2;
    }

    public ContentArtDancingBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentArtDancingBarView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f42228d = 1.0f;
        View viewFindViewById = findViewById(com.apple.android.music.R.id.color_mask);
        this.f42227c = viewFindViewById;
        this.f42228d = context.getTheme().obtainStyledAttributes(attributeSet, P0.f38140d, i10, 0).getFloat(0, 1.0f);
        this.f42406a.setBarColor(f42226f);
        Drawable drawable = getContext().getDrawable(com.apple.android.music.R.drawable.artwork_background_rectangle);
        if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable.mutate()).setColor(com.apple.android.music.utils.F.e(0.32f, f42225e));
        }
        viewFindViewById.setBackground(drawable);
    }
}

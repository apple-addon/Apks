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
import com.apple.android.music.C10587P0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15557f1;
import p465W7.C7423e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ContentArtDancingBarView extends AbstractC12096N {

    /* JADX INFO: renamed from: e */
    public static final int f43422e;

    /* JADX INFO: renamed from: f */
    public static final int f43423f;

    /* JADX INFO: renamed from: c */
    public final View f43424c;

    /* JADX INFO: renamed from: d */
    public float f43425d;

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        f43422e = AppleMusicApplication.C10541a.m15193a().getResources().getColor(R.color.black);
        f43423f = AppleMusicApplication.C10541a.m15193a().getResources().getColor(R.color.white);
    }

    public ContentArtDancingBarView(Context context) {
        this(context, null, 0);
    }

    @Override // com.apple.android.music.common.views.AbstractC12096N
    /* JADX INFO: renamed from: a */
    public final void mo16114a() {
        C15557f1.m19409m(this.f43606a);
        C15557f1.m19409m(this.f43424c);
    }

    @Override // com.apple.android.music.common.views.AbstractC12096N
    /* JADX INFO: renamed from: b */
    public final void mo16115b() {
        C15557f1.m19410n(this.f43606a);
        C15557f1.m19410n(this.f43424c);
    }

    public ImageView getImageView() {
        return null;
    }

    @Override // com.apple.android.music.common.views.AbstractC12096N
    public int getLayoutResource() {
        return com.apple.android.music.R.layout.view_content_dancing_bar_art_view;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (getParent() instanceof ConstraintLayout) {
            super.onMeasure(i10, i11);
        } else {
            Pair pairM9872a = C7423e.m9872a(this.f43425d, i10, i11);
            super.onMeasure(((Integer) pairM9872a.first).intValue(), ((Integer) pairM9872a.second).intValue());
        }
    }

    public void setAspectRatio(float f10) {
        if (f10 > 0.0f) {
            float f11 = this.f43425d;
            if (f10 > f11 || f10 < f11) {
                this.f43425d = f10;
                setBottom(0);
                forceLayout();
            }
        }
    }

    public void setContentItemForDancingBar(CollectionItemView collectionItemView) {
        String id2 = collectionItemView.getId();
        collectionItemView.getPersistentId();
        this.f43607b = id2;
    }

    public ContentArtDancingBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentArtDancingBarView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43425d = 1.0f;
        View viewFindViewById = findViewById(com.apple.android.music.R.id.color_mask);
        this.f43424c = viewFindViewById;
        this.f43425d = context.getTheme().obtainStyledAttributes(attributeSet, C10587P0.f38765d, i10, 0).getFloat(0, 1.0f);
        this.f43606a.setBarColor(f43423f);
        Drawable drawable = getContext().getDrawable(com.apple.android.music.R.drawable.artwork_background_rectangle);
        if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable.mutate()).setColor(C15493F.m19325e(0.32f, f43422e));
        }
        viewFindViewById.setBackground(drawable);
    }
}

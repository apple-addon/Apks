package p338q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.y8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6213y8 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public R0 f73937X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f73938Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final View f73939Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final View f73940a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final View f73941b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final View f73942c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final View f73943d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public CollectionItemView f73944e0;

    public /* synthetic */ AbstractC6213y8(f fVar, View view, View view2, View view3, View view4, View view5, View view6) {
        super(fVar, view, 1);
        this.f73939Z = view2;
        this.f73940a0 = view3;
        this.f73941b0 = view4;
        this.f73942c0 = view5;
        this.f73943d0 = view6;
    }

    public AbstractC6213y8(View view, ImageView imageView, f fVar, CustomImageView customImageView, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3) {
        super(fVar, view, 1);
        this.f73940a0 = customTextView;
        this.f73939Z = customTextView2;
        this.f73941b0 = customTextView3;
        this.f73942c0 = imageView;
        this.f73943d0 = customImageView;
    }
}

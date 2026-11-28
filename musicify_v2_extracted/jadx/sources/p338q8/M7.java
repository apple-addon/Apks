package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class M7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomImageView f70526X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f70527Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public CollectionItemView f70528Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public R0 f70529a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f70530b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final View f70531c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final View f70532d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final View f70533e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final View f70534f0;

    public M7(f fVar, View view, ImageView imageView, FrameLayout frameLayout, CustomImageView customImageView, FrameLayout frameLayout2, CustomImageView customImageView2, CustomTextView customTextView) {
        super(fVar, view, 1);
        this.f70531c0 = imageView;
        this.f70532d0 = frameLayout;
        this.f70526X = customImageView;
        this.f70533e0 = frameLayout2;
        this.f70534f0 = customImageView2;
        this.f70527Y = customTextView;
    }

    public M7(View view, View view2, f fVar, CustomImageView customImageView, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3, CustomTextView customTextView4) {
        super(fVar, view, 1);
        this.f70527Y = customTextView;
        this.f70531c0 = customTextView2;
        this.f70534f0 = view2;
        this.f70526X = customImageView;
        this.f70532d0 = customTextView3;
        this.f70533e0 = customTextView4;
    }
}

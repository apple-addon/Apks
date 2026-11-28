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
public abstract class F7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final View f69924X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f69925Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public CollectionItemView f69926Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public R0 f69927a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f69928b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f69929c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f69930d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final View f69931e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final View f69932f0;

    public F7(f fVar, View view, View view2, ImageView imageView, CustomTextView customTextView, FrameLayout frameLayout) {
        super(fVar, view, 1);
        this.f69924X = view2;
        this.f69925Y = imageView;
        this.f69931e0 = customTextView;
        this.f69932f0 = frameLayout;
    }

    public F7(f fVar, View view, View view2, ImageView imageView, CustomImageView customImageView, View view3) {
        super(fVar, view, 1);
        this.f69924X = view2;
        this.f69925Y = imageView;
        this.f69932f0 = customImageView;
        this.f69931e0 = view3;
    }
}

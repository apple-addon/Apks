package p338q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.u7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6144u7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomCheckBox f73620X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public CollectionItemView f73621Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f73622Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public R0 f73623a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f73624b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final View f73625c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final View f73626d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Object f73627e0;

    public AbstractC6144u7(f fVar, View view, ImageView imageView, CustomTextView customTextView, CustomCheckBox customCheckBox, ImageView imageView2) {
        super(fVar, view, 1);
        this.f73625c0 = imageView;
        this.f73626d0 = customTextView;
        this.f73620X = customCheckBox;
        this.f73627e0 = imageView2;
    }

    public AbstractC6144u7(f fVar, View view, View view2, CustomCheckBox customCheckBox, CustomImageView customImageView) {
        super(fVar, view, 1);
        this.f73625c0 = view2;
        this.f73620X = customCheckBox;
        this.f73626d0 = customImageView;
    }
}

package p338q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class U3 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextButton f71222X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f71223Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ImageView f71224Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f71225a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public CollectionItemView f71226b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f71227c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f71228d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public R0 f71229e0;

    public U3(View view, ImageView imageView, f fVar, CustomTextButton customTextButton, CustomTextView customTextView, CustomTextView customTextView2) {
        super(fVar, view, 1);
        this.f71222X = customTextButton;
        this.f71223Y = customTextView;
        this.f71224Z = imageView;
        this.f71225a0 = customTextView2;
    }
}

package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.apple.android.music.model.BaseShow;

/* JADX INFO: renamed from: q8.v6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6160v6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f73682X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f73683Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final FrameLayout f73684Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f73685a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final View f73686b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomImageView f73687c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ImageView f73688d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final ExpandCollapseTextView f73689e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public R0 f73690f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public BaseShow f73691g0;

    public AbstractC6160v6(f fVar, View view, CustomTextView customTextView, CustomTextView customTextView2, FrameLayout frameLayout, CustomTextView customTextView3, View view2, CustomImageView customImageView, ImageView imageView, ExpandCollapseTextView expandCollapseTextView) {
        super(fVar, view, 2);
        this.f73682X = customTextView;
        this.f73683Y = customTextView2;
        this.f73684Z = frameLayout;
        this.f73685a0 = customTextView3;
        this.f73686b0 = view2;
        this.f73687c0 = customImageView;
        this.f73688d0 = imageView;
        this.f73689e0 = expandCollapseTextView;
    }
}

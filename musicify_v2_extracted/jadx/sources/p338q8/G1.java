package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SwitchCompat;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class G1 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f69980X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final View f69981Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public CollectionItemView f69982Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public R0 f69983a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f69984b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final View f69985c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final View f69986d0;

    public G1(f fVar, View view, View view2, CustomTextView customTextView, SwitchCompat switchCompat, CustomTextView customTextView2) {
        super(fVar, view, 1);
        this.f69981Y = view2;
        this.f69980X = customTextView;
        this.f69985c0 = switchCompat;
        this.f69986d0 = customTextView2;
    }

    public G1(f fVar, View view, View view2, LinearLayout linearLayout, TintableImageView tintableImageView, CustomTextView customTextView) {
        super(fVar, view, 1);
        this.f69981Y = view2;
        this.f69985c0 = linearLayout;
        this.f69986d0 = tintableImageView;
        this.f69980X = customTextView;
    }

    public G1(f fVar, View view, CustomTextView customTextView, View view2, CustomImageView customImageView, CustomTextView customTextView2) {
        super(fVar, view, 1);
        this.f69980X = customTextView;
        this.f69981Y = view2;
        this.f69985c0 = customImageView;
        this.f69986d0 = customTextView2;
    }
}

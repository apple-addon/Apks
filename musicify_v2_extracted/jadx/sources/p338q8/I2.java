package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class I2 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final View f70140X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Serializable f70141Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final View f70142Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Object f70143a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Object f70144b0;

    public /* synthetic */ I2(f fVar, View view, View view2, Object obj, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f70142Z = view2;
        this.f70143a0 = obj;
        this.f70140X = customTextView;
    }

    public I2(f fVar, View view, CustomImageView customImageView, CustomTextView customTextView) {
        super(fVar, view, 0);
        this.f70142Z = customImageView;
        this.f70140X = customTextView;
    }

    public I2(f fVar, View view, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3) {
        super(fVar, view, 1);
        this.f70140X = customTextView;
        this.f70142Z = customTextView2;
        this.f70143a0 = customTextView3;
    }

    public I2(f fVar, View view, LinearLayout linearLayout, CustomImageView customImageView, CustomImageView customImageView2) {
        super(fVar, view, 2);
        this.f70142Z = linearLayout;
        this.f70143a0 = customImageView;
        this.f70140X = customImageView2;
    }
}

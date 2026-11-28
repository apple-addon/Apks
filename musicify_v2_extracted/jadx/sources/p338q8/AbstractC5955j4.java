package p338q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.j4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5955j4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomTextView f72700X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f72701Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ImageView f72702Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextButton f72703a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f72704b0;

    public AbstractC5955j4(View view, ImageView imageView, f fVar, CustomTextButton customTextButton, CustomTextView customTextView, CustomTextView customTextView2) {
        super(fVar, view, 0);
        this.f72700X = customTextView;
        this.f72701Y = customTextView2;
        this.f72702Z = imageView;
        this.f72703a0 = customTextButton;
    }

    public abstract void o0(boolean z10);
}

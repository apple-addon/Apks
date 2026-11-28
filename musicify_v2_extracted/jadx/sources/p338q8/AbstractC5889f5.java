package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;

/* JADX INFO: renamed from: q8.f5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5889f5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final Loader f72310X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ConstraintLayout f72311Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomImageView f72312Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f72313a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f72314b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public String f72315c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f72316d0;

    public AbstractC5889f5(f fVar, View view, Loader loader, ConstraintLayout constraintLayout, CustomImageView customImageView, CustomTextView customTextView, CustomTextView customTextView2) {
        super(fVar, view, 0);
        this.f72310X = loader;
        this.f72311Y = constraintLayout;
        this.f72312Z = customImageView;
        this.f72313a0 = customTextView;
        this.f72314b0 = customTextView2;
    }

    public abstract void o0(String str);

    public abstract void setTitle(String str);
}

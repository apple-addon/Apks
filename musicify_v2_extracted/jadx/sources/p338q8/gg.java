package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gg extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final TintableImageView f72487X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public BaseContentItem f72488Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public R0 f72489Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f72490a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f72491b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f72492c0;

    public gg(f fVar, View view, TintableImageView tintableImageView) {
        super(fVar, view, 1);
        this.f72487X = tintableImageView;
    }

    public abstract void o0(boolean z10);

    public abstract void p0(R0 r10);

    public abstract void q0(boolean z10);

    public abstract void r0(BaseContentItem baseContentItem);

    public abstract void setProgress(float f10);
}

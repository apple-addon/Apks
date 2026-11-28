package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class O3 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final View f70706X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f70707Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f70708Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final FrameLayout f70709a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public CollectionItemView f70710b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public R0 f70711c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f70712d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f70713e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Boolean f70714f0;

    public O3(f fVar, View view, View view2, ImageView imageView, CustomTextView customTextView, FrameLayout frameLayout) {
        super(fVar, view, 1);
        this.f70706X = view2;
        this.f70707Y = imageView;
        this.f70708Z = customTextView;
        this.f70709a0 = frameLayout;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(R0 r10);
}

package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.download.views.DownloadProgressButton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class E1 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final View f69831X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Object f69832Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f69833Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final View f69834a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Object f69835b0;

    public /* synthetic */ E1(f fVar, View view, View view2, View view3) {
        super(fVar, view, 1);
        this.f69831X = view2;
        this.f69834a0 = view3;
    }

    public /* synthetic */ E1(f fVar, View view, View view2, CustomTextView customTextView) {
        super(fVar, view, 1);
        this.f69834a0 = view2;
        this.f69831X = customTextView;
    }

    public E1(f fVar, View view, LinearLayout linearLayout, LinearLayout linearLayout2, TintableImageView tintableImageView, DownloadProgressButton downloadProgressButton) {
        super(fVar, view, 0);
        this.f69834a0 = linearLayout;
        this.f69831X = linearLayout2;
        this.f69835b0 = tintableImageView;
        this.f69832Y = downloadProgressButton;
    }
}

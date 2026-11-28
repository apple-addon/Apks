package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class R1 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ConstraintLayout f70977X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f70978Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ImageView f70979Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final FrameLayout f70980a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomSearchView f70981b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f70982c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f70983d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public String f70984e0;

    public R1(f fVar, View view, ConstraintLayout constraintLayout, CustomTextView customTextView, ImageView imageView, FrameLayout frameLayout, CustomSearchView customSearchView) {
        super(fVar, view, 0);
        this.f70977X = constraintLayout;
        this.f70978Y = customTextView;
        this.f70979Z = imageView;
        this.f70980a0 = frameLayout;
        this.f70981b0 = customSearchView;
    }

    public abstract void o0(boolean z10);

    public abstract void p0(int i10);

    public abstract void q0(String str);
}

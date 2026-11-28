package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Q6 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final View f70885X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f70886Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f70887Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f70888a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public CollectionItemView f70889b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f70890c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public R0 f70891d0;

    public Q6(f fVar, View view, View view2, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3) {
        super(fVar, view, 1);
        this.f70885X = view2;
        this.f70886Y = customTextView;
        this.f70887Z = customTextView2;
        this.f70888a0 = customTextView3;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(R0 r10);
}

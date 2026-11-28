package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.a7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5806a7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final View f71827X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f71828Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f71829Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f71830a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public CollectionItemView f71831b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f71832c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public R0 f71833d0;

    public AbstractC5806a7(f fVar, View view, View view2, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3) {
        super(fVar, view, 1);
        this.f71827X = view2;
        this.f71828Y = customTextView;
        this.f71829Z = customTextView2;
        this.f71830a0 = customTextView3;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(R0 r10);
}

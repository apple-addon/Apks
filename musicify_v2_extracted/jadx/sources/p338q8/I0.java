package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class I0 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ConstraintLayout f70132X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final T0 f70133Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final T0 f70134Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ScrollInterceptingEpoxyRecyclerView f70135a0;

    public I0(f fVar, View view, ConstraintLayout constraintLayout, T0 t9, T0 t10, ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView) {
        super(fVar, view, 2);
        this.f70132X = constraintLayout;
        this.f70133Y = t9;
        this.f70134Z = t10;
        this.f70135a0 = scrollInterceptingEpoxyRecyclerView;
    }
}

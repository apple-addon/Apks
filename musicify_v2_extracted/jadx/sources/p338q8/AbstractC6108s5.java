package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;

/* JADX INFO: renamed from: q8.s5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6108s5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ScrollInterceptingEpoxyRecyclerView f73422X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final AbstractC6145u8 f73423Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ConstraintLayout f73424Z;

    public AbstractC6108s5(f fVar, View view, ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView, AbstractC6145u8 abstractC6145u8, ConstraintLayout constraintLayout) {
        super(fVar, view, 1);
        this.f73422X = scrollInterceptingEpoxyRecyclerView;
        this.f73423Y = abstractC6145u8;
        this.f73424Z = constraintLayout;
    }
}

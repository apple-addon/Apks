package p338q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class D5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ScrollInterceptingEpoxyRecyclerView f69760X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final R1 f69761Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ConstraintLayout f69762Z;

    public D5(f fVar, View view, ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView, R1 r10, ConstraintLayout constraintLayout) {
        super(fVar, view, 1);
        this.f69760X = scrollInterceptingEpoxyRecyclerView;
        this.f69761Y = r10;
        this.f69762Z = constraintLayout;
    }
}

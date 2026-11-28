package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class B5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final RecyclerView f69609X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final FrameLayout f69610Y;

    public B5(View view, FrameLayout frameLayout, f fVar, RecyclerView recyclerView) {
        super(fVar, view, 0);
        this.f69609X = recyclerView;
        this.f69610Y = frameLayout;
    }
}

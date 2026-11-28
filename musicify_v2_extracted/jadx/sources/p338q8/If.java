package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class If extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final FrameLayout f70202X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final RecyclerView f70203Y;

    public If(View view, FrameLayout frameLayout, f fVar, RecyclerView recyclerView) {
        super(fVar, view, 0);
        this.f70202X = frameLayout;
        this.f70203Y = recyclerView;
    }
}

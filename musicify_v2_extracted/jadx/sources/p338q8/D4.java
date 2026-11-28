package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class D4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final FrameLayout f69758X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ScrollInterceptingEpoxyRecyclerView f69759Y;

    public D4(f fVar, View view, FrameLayout frameLayout, ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView) {
        super(fVar, view, 0);
        this.f69758X = frameLayout;
        this.f69759Y = scrollInterceptingEpoxyRecyclerView;
    }
}

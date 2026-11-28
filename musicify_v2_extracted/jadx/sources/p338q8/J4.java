package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class J4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final FrameLayout f70250X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ScrollInterceptingEpoxyRecyclerView f70251Y;

    public J4(f fVar, View view, FrameLayout frameLayout, ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView) {
        super(fVar, view, 0);
        this.f70250X = frameLayout;
        this.f70251Y = scrollInterceptingEpoxyRecyclerView;
    }
}

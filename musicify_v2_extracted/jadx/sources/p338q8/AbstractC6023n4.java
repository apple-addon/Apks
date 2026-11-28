package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import eightbitlab.com.blurview.BlurTarget;

/* JADX INFO: renamed from: q8.n4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6023n4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final FrameLayout f73035X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final BlurTarget f73036Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ComposeView f73037Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ExclusiveViewPoolEpoxyRecyclerView f73038a0;

    public AbstractC6023n4(f fVar, View view, FrameLayout frameLayout, BlurTarget blurTarget, ComposeView composeView, ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView) {
        super(fVar, view, 0);
        this.f73035X = frameLayout;
        this.f73036Y = blurTarget;
        this.f73037Z = composeView;
        this.f73038a0 = exclusiveViewPoolEpoxyRecyclerView;
    }
}

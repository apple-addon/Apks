package p338q8;

import android.view.View;
import android.widget.Space;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class B4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final BlurTarget f69598X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ComposeView f69599Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final AbstractC5997lc f69600Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final BlurView f69601a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ExclusiveViewPoolEpoxyRecyclerView f69602b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ConstraintLayout f69603c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final AbstractC6082qc f69604d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final Space f69605e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final S8 f69606f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public H<Integer> f69607g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f69608h0;

    public B4(f fVar, View view, BlurTarget blurTarget, ComposeView composeView, AbstractC5997lc abstractC5997lc, BlurView blurView, ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView, ConstraintLayout constraintLayout, AbstractC6082qc abstractC6082qc, Space space, S8 s10) {
        super(fVar, view, 4);
        this.f69598X = blurTarget;
        this.f69599Y = composeView;
        this.f69600Z = abstractC5997lc;
        this.f69601a0 = blurView;
        this.f69602b0 = exclusiveViewPoolEpoxyRecyclerView;
        this.f69603c0 = constraintLayout;
        this.f69604d0 = abstractC6082qc;
        this.f69605e0 = space;
        this.f69606f0 = s10;
    }

    public abstract void o0(boolean z10);

    public abstract void p0(H<Integer> h3);
}
